import {
  Component, OnInit, OnDestroy, ElementRef, ViewChild,
  signal, computed, inject
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import * as THREE from 'three';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit, OnDestroy {

  @ViewChild('robotCanvas', { static: true }) canvasRef!: ElementRef<HTMLCanvasElement>;

  private auth = inject(AuthService);
  private router = inject(Router);

  username = signal('');
  password = signal('');
  loading = signal(false);
  error = signal('');

  canSubmit = computed(() => this.username().trim() && this.password().trim() && !this.loading());

  private renderer!: THREE.WebGLRenderer;
  private scene!: THREE.Scene;
  private camera!: THREE.PerspectiveCamera;
  private robot!: THREE.Group;
  private animationId = 0;
  private clock = new THREE.Clock();

  ngOnInit(): void {
    this.initThree();
    this.buildRobot();
    this.animate();
  }

  ngOnDestroy(): void {
    cancelAnimationFrame(this.animationId);
    this.renderer.dispose();
  }

  onUsernameChange(v: string): void { this.username.set(v); }
  onPasswordChange(v: string): void { this.password.set(v); }

  submit(): void {
    if (!this.canSubmit()) return;
    this.loading.set(true);
    this.error.set('');

    this.auth.login(this.username(), this.password()).subscribe({
      next: () => this.router.navigate(['/dashboard']),
      error: () => {
        this.error.set('Credenciales incorrectas. Intenta con yheremir/Pichincha2024!');
        this.loading.set(false);
      }
    });
  }

  private initThree(): void {
    const canvas = this.canvasRef.nativeElement;
    this.renderer = new THREE.WebGLRenderer({ canvas, antialias: true, alpha: true });
    this.renderer.setSize(400, 400);
    this.renderer.setPixelRatio(window.devicePixelRatio);

    this.scene = new THREE.Scene();

    this.camera = new THREE.PerspectiveCamera(45, 1, 0.1, 100);
    this.camera.position.set(0, 1, 5);

    const ambient = new THREE.AmbientLight(0xffffff, 0.6);
    const dirLight = new THREE.DirectionalLight(0xC8A400, 1.2);
    dirLight.position.set(3, 4, 5);
    this.scene.add(ambient, dirLight);
  }

  private buildRobot(): void {
    this.robot = new THREE.Group();

    const primary = new THREE.MeshPhongMaterial({ color: 0x0D1F3C });
    const accent  = new THREE.MeshPhongMaterial({ color: 0xC8A400 });
    const dark    = new THREE.MeshPhongMaterial({ color: 0x071428 });
    const eye     = new THREE.MeshPhongMaterial({ color: 0xC8A400, emissive: 0xC8A400, emissiveIntensity: 0.6 });

    // body
    const body = new THREE.Mesh(new THREE.BoxGeometry(1.2, 1.4, 0.7), primary);
    body.position.y = 0;
    this.robot.add(body);

    // chest stripe
    const stripe = new THREE.Mesh(new THREE.BoxGeometry(0.9, 0.15, 0.71), accent);
    stripe.position.y = 0.1;
    this.robot.add(stripe);

    // head
    const head = new THREE.Mesh(new THREE.BoxGeometry(0.9, 0.8, 0.65), primary);
    head.position.y = 1.2;
    this.robot.add(head);

    // visor
    const visor = new THREE.Mesh(new THREE.BoxGeometry(0.7, 0.25, 0.66), dark);
    visor.position.y = 1.25;
    this.robot.add(visor);

    // eyes
    const eyeGeo = new THREE.SphereGeometry(0.09, 12, 12);
    const eyeL = new THREE.Mesh(eyeGeo, eye);
    eyeL.position.set(-0.18, 1.25, 0.35);
    const eyeR = new THREE.Mesh(eyeGeo, eye);
    eyeR.position.set(0.18, 1.25, 0.35);
    this.robot.add(eyeL, eyeR);

    // antenna
    const antStick = new THREE.Mesh(new THREE.CylinderGeometry(0.04, 0.04, 0.35, 8), accent);
    antStick.position.y = 1.78;
    const antBall = new THREE.Mesh(new THREE.SphereGeometry(0.1, 12, 12), accent);
    antBall.position.y = 1.98;
    this.robot.add(antStick, antBall);

    // arms
    const armGeo = new THREE.BoxGeometry(0.28, 0.9, 0.28);
    const armL = new THREE.Mesh(armGeo, primary);
    armL.position.set(-0.8, 0, 0);
    const armR = new THREE.Mesh(armGeo, primary);
    armR.position.set(0.8, 0, 0);
    this.robot.add(armL, armR);

    // arm accents
    const bracelet = new THREE.Mesh(new THREE.CylinderGeometry(0.16, 0.16, 0.1, 16), accent);
    bracelet.position.set(-0.8, -0.35, 0);
    const braceletR = bracelet.clone();
    braceletR.position.set(0.8, -0.35, 0);
    this.robot.add(bracelet, braceletR);

    // legs
    const legGeo = new THREE.BoxGeometry(0.35, 0.8, 0.35);
    const legL = new THREE.Mesh(legGeo, dark);
    legL.position.set(-0.3, -1.15, 0);
    const legR = new THREE.Mesh(legGeo, dark);
    legR.position.set(0.3, -1.15, 0);
    this.robot.add(legL, legR);

    // feet
    const footGeo = new THREE.BoxGeometry(0.42, 0.2, 0.52);
    const footL = new THREE.Mesh(footGeo, primary);
    footL.position.set(-0.3, -1.65, 0.08);
    const footR = new THREE.Mesh(footGeo, primary);
    footR.position.set(0.3, -1.65, 0.08);
    this.robot.add(footL, footR);

    this.robot.position.y = 0.2;
    this.scene.add(this.robot);
  }

  private animate(): void {
    this.animationId = requestAnimationFrame(() => this.animate());
    const t = this.clock.getElapsedTime();

    this.robot.rotation.y = Math.sin(t * 0.6) * 0.4;
    this.robot.position.y = 0.2 + Math.sin(t * 1.2) * 0.08;

    this.renderer.render(this.scene, this.camera);
  }
}
