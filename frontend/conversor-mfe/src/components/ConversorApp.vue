<template>
  <div class="conversor-wrap">

    <!-- Header card -->
    <div class="hero-card">
      <div class="hero-icon">💱</div>
      <div class="hero-text">
        <h2>Conversor de Moneda</h2>
        <p>Tasas en tiempo real · Banco Pichincha</p>
      </div>
    </div>

    <!-- Main form card -->
    <div class="form-card">
      <div class="form-grid">

        <!-- User ID -->
        <div class="field full">
          <label class="field-label">
            <span class="label-icon">👤</span> ID de Usuario GoRest
          </label>
          <input
            class="field-input"
            type="number"
            v-model.number="userId"
            placeholder="ej: 8512080"
            min="1"
          />
          <span class="field-hint">Ingresa un ID válido de GoRest para auditoría</span>
        </div>

        <!-- Amount -->
        <div class="field full">
          <label class="field-label">
            <span class="label-icon">💰</span> Monto a Convertir
          </label>
          <div class="amount-wrap">
            <span class="amount-prefix">$</span>
            <input
              class="field-input amount-input"
              type="number"
              v-model.number="monto"
              placeholder="0.00"
              min="0.01"
              step="0.01"
            />
          </div>
        </div>

        <!-- Currency pair row -->
        <div class="currency-row">
          <div class="field currency-field">
            <label class="field-label">Moneda Origen</label>
            <div class="select-wrap">
              <select class="field-select" v-model="monedaOrigen">
                <option v-for="c in monedas" :key="c" :value="c">{{ c }}</option>
              </select>
              <span class="flag">{{ flagOf(monedaOrigen) }}</span>
            </div>
          </div>

          <button class="swap-btn" @click="swap" title="Intercambiar monedas">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none">
              <path d="M7 16L3 12m0 0l4-4M3 12h18M17 8l4 4m0 0l-4 4M21 12H3" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
            </svg>
          </button>

          <div class="field currency-field">
            <label class="field-label">Moneda Destino</label>
            <div class="select-wrap">
              <select class="field-select" v-model="monedaDestino">
                <option v-for="c in monedas" :key="c" :value="c">{{ c }}</option>
              </select>
              <span class="flag">{{ flagOf(monedaDestino) }}</span>
            </div>
          </div>
        </div>

      </div>

      <!-- CTA button -->
      <button
        class="cta-btn"
        :disabled="loading || !canSubmit"
        @click="realizar"
      >
        <span v-if="loading" class="spinner"></span>
        <span v-else class="btn-icon">⇄</span>
        {{ loading ? 'Procesando...' : 'Realizar Tipo de Cambio' }}
      </button>

      <!-- Error -->
      <div v-if="error" class="alert-error">
        <span>⚠️</span> {{ error }}
      </div>
    </div>

    <!-- Result card -->
    <transition name="slide-up">
      <div v-if="resultado" class="result-card">
        <div class="result-badge">
          <span class="check-icon">✓</span>
          <span>Operación registrada exitosamente</span>
        </div>

        <div class="result-user">
          <div class="user-avatar">{{ resultado.nombreUsuario.charAt(0).toUpperCase() }}</div>
          <div class="user-meta">
            <span class="user-name">{{ resultado.nombreUsuario }}</span>
            <span class="user-id">GoRest #{{ resultado.userId }}</span>
          </div>
          <div class="result-date">
            <span class="date-icon">🗓</span>
            {{ formatDate(resultado.fechaProceso) }}
          </div>
        </div>

        <div class="result-conversion">
          <div class="amount-block from">
            <span class="amount-label">Monto Inicial</span>
            <span class="amount-big">{{ formatMonto(resultado.montoInicial) }}</span>
            <span class="currency-badge">{{ resultado.monedaOrigen }}</span>
          </div>

          <div class="conversion-arrow">
            <div class="arrow-line"></div>
            <div class="arrow-rate">
              <span>1 {{ resultado.monedaOrigen }}</span>
              <span class="rate-eq">=</span>
              <span class="rate-val">{{ resultado.tipoCambio }}</span>
              <span>{{ resultado.monedaDestino }}</span>
            </div>
            <div class="arrow-icon">→</div>
          </div>

          <div class="amount-block to">
            <span class="amount-label">Monto Final</span>
            <span class="amount-big gold">{{ formatMonto(resultado.montoFinal) }}</span>
            <span class="currency-badge gold-badge">{{ resultado.monedaDestino }}</span>
          </div>
        </div>
      </div>
    </transition>

    <!-- History -->
    <div v-if="historial.length > 0" class="history-card">
      <div class="history-header">
        <span class="history-title">Operaciones de esta sesión</span>
        <span class="history-count">{{ historial.length }}</span>
      </div>
      <div class="history-list">
        <div v-for="(op, i) in historial" :key="i" class="history-item">
          <div class="hi-avatar">{{ op.nombreUsuario.charAt(0).toUpperCase() }}</div>
          <div class="hi-user">{{ op.nombreUsuario }}</div>
          <div class="hi-from">
            <span class="hi-amount">{{ formatMonto(op.montoInicial) }}</span>
            <span class="hi-currency">{{ op.monedaOrigen }}</span>
          </div>
          <div class="hi-arrow">→</div>
          <div class="hi-to">
            <span class="hi-amount gold">{{ formatMonto(op.montoFinal) }}</span>
            <span class="hi-currency gold">{{ op.monedaDestino }}</span>
          </div>
          <div class="hi-rate">x{{ op.tipoCambio }}</div>
        </div>
      </div>
    </div>

  </div>
</template>

<script setup>
import { ref, computed } from 'vue';

const API_BASE = 'http://localhost:8080/api';

const monedas = ['USD', 'PEN', 'EUR', 'COP', 'MXN', 'BRL', 'GBP'];

const flags = {
  USD: '🇺🇸', PEN: '🇵🇪', EUR: '🇪🇺', COP: '🇨🇴',
  MXN: '🇲🇽', BRL: '🇧🇷', GBP: '🇬🇧'
};

const flagOf = (code) => flags[code] || '🌐';

const userId        = ref(8512080);
const monto         = ref(100);
const monedaOrigen  = ref('USD');
const monedaDestino = ref('PEN');
const loading       = ref(false);
const error         = ref('');
const resultado     = ref(null);
const historial     = ref([]);

const canSubmit = computed(() =>
  userId.value > 0 && monto.value > 0 && monedaOrigen.value !== monedaDestino.value
);

function swap() {
  [monedaOrigen.value, monedaDestino.value] = [monedaDestino.value, monedaOrigen.value];
}

function formatMonto(val) {
  return Number(val).toLocaleString('es-EC', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function formatDate(val) {
  if (!val) return '';
  const d = new Date(val);
  if (isNaN(d.getTime())) return val;
  return d.toLocaleDateString('es-EC', { day: '2-digit', month: 'short', year: 'numeric' })
    + ' ' + d.toLocaleTimeString('es-EC', { hour: '2-digit', minute: '2-digit' });
}

function getToken() {
  return localStorage.getItem('pb_token') || '';
}

async function realizar() {
  if (!canSubmit.value) return;

  loading.value = true;
  error.value = '';
  resultado.value = null;

  try {
    const res = await fetch(`${API_BASE}/tipo-cambio`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${getToken()}`
      },
      body: JSON.stringify({
        userId: userId.value,
        monto: monto.value,
        monedaOrigen: monedaOrigen.value,
        monedaDestino: monedaDestino.value
      })
    });

    const json = await res.json();

    if (!res.ok || !json.success) {
      throw new Error(json.message || 'Error al realizar el tipo de cambio');
    }

    resultado.value = json.data;
    historial.value.unshift(json.data);
    if (historial.value.length > 5) historial.value.pop();

  } catch (e) {
    error.value = e.message || 'Error de conexión con el servidor';
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
/* ── Variables ── */
:root {
  --bp-dark: #0D1F3C;
  --bp-gold: #C8A400;
}

.conversor-wrap {
  padding: 0 4px 24px;
  display: flex;
  flex-direction: column;
  gap: 16px;
  max-width: 680px;
}

/* ── Hero ── */
.hero-card {
  display: flex;
  align-items: center;
  gap: 14px;
  background: linear-gradient(135deg, #0D1F3C 0%, #1a3560 100%);
  border-radius: 16px;
  padding: 20px 24px;
  color: white;
}

.hero-icon { font-size: 36px; line-height: 1; }

.hero-text h2 {
  font-size: 20px;
  font-weight: 700;
  margin: 0 0 3px;
  color: #fff;
}

.hero-text p {
  font-size: 13px;
  color: rgba(255,255,255,0.6);
  margin: 0;
}

/* ── Form card ── */
.form-card {
  background: #fff;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 24px rgba(13,31,60,0.08);
  border: 1px solid #f0f2f5;
}

.form-grid {
  display: flex;
  flex-direction: column;
  gap: 18px;
  margin-bottom: 20px;
}

.field { display: flex; flex-direction: column; gap: 6px; }
.field.full { width: 100%; }

.field-label {
  font-size: 12px;
  font-weight: 700;
  color: #374151;
  text-transform: uppercase;
  letter-spacing: 0.6px;
  display: flex;
  align-items: center;
  gap: 5px;
}

.label-icon { font-size: 13px; }

.field-hint {
  font-size: 11px;
  color: #9ca3af;
  margin-top: 2px;
}

.field-input {
  padding: 12px 16px;
  border: 1.5px solid #e5e7eb;
  border-radius: 10px;
  font-size: 15px;
  font-family: inherit;
  outline: none;
  transition: border-color 0.2s, box-shadow 0.2s;
  background: #fafafa;
  color: #111827;
  width: 100%;
  box-sizing: border-box;
}

.field-input:focus {
  border-color: #0D1F3C;
  background: #fff;
  box-shadow: 0 0 0 3px rgba(13,31,60,0.08);
}

.amount-wrap {
  position: relative;
  display: flex;
  align-items: center;
}

.amount-prefix {
  position: absolute;
  left: 14px;
  font-size: 16px;
  font-weight: 600;
  color: #6b7280;
  pointer-events: none;
}

.amount-input { padding-left: 30px; }

/* ── Currency row ── */
.currency-row {
  display: grid;
  grid-template-columns: 1fr auto 1fr;
  align-items: flex-end;
  gap: 12px;
}

.currency-field { position: relative; }

.select-wrap {
  position: relative;
  display: flex;
  align-items: center;
}

.field-select {
  width: 100%;
  padding: 12px 40px 12px 16px;
  border: 1.5px solid #e5e7eb;
  border-radius: 10px;
  font-size: 15px;
  font-weight: 600;
  font-family: inherit;
  outline: none;
  background: #fafafa;
  appearance: none;
  cursor: pointer;
  transition: border-color 0.2s;
  color: #0D1F3C;
}

.field-select:focus {
  border-color: #0D1F3C;
  background: #fff;
}

.flag {
  position: absolute;
  right: 12px;
  font-size: 18px;
  pointer-events: none;
}

.swap-btn {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  background: #0D1F3C;
  color: white;
  border: none;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s;
  flex-shrink: 0;
  margin-bottom: 1px;
}

.swap-btn:hover {
  background: #C8A400;
  transform: rotate(180deg);
}

/* ── CTA button ── */
.cta-btn {
  width: 100%;
  padding: 15px;
  background: linear-gradient(135deg, #0D1F3C 0%, #1a3560 100%);
  color: white;
  border: none;
  border-radius: 12px;
  font-size: 15px;
  font-weight: 700;
  font-family: inherit;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  transition: all 0.2s;
  letter-spacing: 0.3px;
}

.cta-btn:hover:not(:disabled) {
  background: linear-gradient(135deg, #1a3560 0%, #243f73 100%);
  transform: translateY(-1px);
  box-shadow: 0 6px 20px rgba(13,31,60,0.3);
}

.cta-btn:disabled {
  opacity: 0.45;
  cursor: not-allowed;
  transform: none;
}

.btn-icon { font-size: 18px; }

.spinner {
  width: 18px;
  height: 18px;
  border: 2.5px solid rgba(255,255,255,0.3);
  border-top-color: white;
  border-radius: 50%;
  animation: spin 0.7s linear infinite;
  flex-shrink: 0;
}

@keyframes spin { to { transform: rotate(360deg); } }

/* ── Error ── */
.alert-error {
  margin-top: 12px;
  background: #fef2f2;
  border: 1px solid #fca5a5;
  color: #dc2626;
  padding: 12px 16px;
  border-radius: 10px;
  font-size: 13px;
  display: flex;
  align-items: center;
  gap: 8px;
}

/* ── Result card ── */
.result-card {
  background: #fff;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 24px rgba(13,31,60,0.10);
  border: 1px solid #e5e7eb;
}

.result-badge {
  background: linear-gradient(135deg, #0D1F3C 0%, #1a3560 100%);
  color: #C8A400;
  padding: 14px 24px;
  font-size: 14px;
  font-weight: 700;
  display: flex;
  align-items: center;
  gap: 10px;
  letter-spacing: 0.3px;
}

.check-icon {
  width: 22px;
  height: 22px;
  background: #C8A400;
  color: #0D1F3C;
  border-radius: 50%;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  font-weight: 900;
  flex-shrink: 0;
}

.result-user {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 16px 24px;
  border-bottom: 1px solid #f3f4f6;
}

.user-avatar {
  width: 40px;
  height: 40px;
  background: #0D1F3C;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  font-weight: 700;
  flex-shrink: 0;
}

.user-meta {
  display: flex;
  flex-direction: column;
  gap: 2px;
  flex: 1;
}

.user-name {
  font-size: 15px;
  font-weight: 700;
  color: #111827;
}

.user-id {
  font-size: 12px;
  color: #6b7280;
}

.result-date {
  font-size: 12px;
  color: #6b7280;
  display: flex;
  align-items: center;
  gap: 4px;
  white-space: nowrap;
}

/* ── Conversion display ── */
.result-conversion {
  display: grid;
  grid-template-columns: 1fr auto 1fr;
  align-items: center;
  gap: 16px;
  padding: 24px;
}

.amount-block {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.amount-block.from { align-items: flex-start; }
.amount-block.to   { align-items: flex-end; }

.amount-label {
  font-size: 11px;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.8px;
  color: #6b7280;
}

.amount-big {
  font-size: 28px;
  font-weight: 800;
  color: #0D1F3C;
  line-height: 1;
}

.amount-big.gold { color: #C8A400; }

.currency-badge {
  display: inline-block;
  padding: 3px 10px;
  background: #f3f4f6;
  border-radius: 20px;
  font-size: 12px;
  font-weight: 700;
  color: #374151;
}

.gold-badge {
  background: rgba(200,164,0,0.12);
  color: #92400e;
}

.conversion-arrow {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
}

.arrow-line {
  width: 2px;
  height: 16px;
  background: #e5e7eb;
}

.arrow-rate {
  background: #f9fafb;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 6px 10px;
  font-size: 11px;
  color: #6b7280;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2px;
  text-align: center;
  white-space: nowrap;
}

.rate-eq { color: #9ca3af; font-size: 10px; }
.rate-val { font-size: 13px; font-weight: 700; color: #0D1F3C; }

.arrow-icon {
  font-size: 20px;
  color: #C8A400;
  font-weight: 700;
}

/* ── History ── */
.history-card {
  background: #fff;
  border-radius: 16px;
  padding: 20px 24px;
  box-shadow: 0 4px 24px rgba(13,31,60,0.06);
  border: 1px solid #f0f2f5;
}

.history-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 14px;
}

.history-title {
  font-size: 13px;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.6px;
  color: #374151;
}

.history-count {
  background: #0D1F3C;
  color: white;
  font-size: 11px;
  font-weight: 700;
  width: 22px;
  height: 22px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.history-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.history-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 14px;
  background: #f9fafb;
  border-radius: 10px;
  border: 1px solid #f3f4f6;
  transition: background 0.15s;
}

.history-item:hover { background: #f3f4f6; }

.hi-avatar {
  width: 30px;
  height: 30px;
  background: #0D1F3C;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 700;
  flex-shrink: 0;
}

.hi-user {
  font-size: 13px;
  font-weight: 600;
  color: #374151;
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.hi-from, .hi-to {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 1px;
}

.hi-amount {
  font-size: 13px;
  font-weight: 700;
  color: #1f2937;
}

.hi-amount.gold { color: #C8A400; }

.hi-currency {
  font-size: 10px;
  font-weight: 700;
  color: #9ca3af;
}

.hi-currency.gold { color: #C8A400; }

.hi-arrow {
  color: #9ca3af;
  font-size: 14px;
  flex-shrink: 0;
}

.hi-rate {
  font-size: 11px;
  color: #9ca3af;
  background: #e5e7eb;
  border-radius: 6px;
  padding: 2px 7px;
  flex-shrink: 0;
}

/* ── Transition ── */
.slide-up-enter-active {
  transition: all 0.35s cubic-bezier(0.16, 1, 0.3, 1);
}

.slide-up-enter-from {
  opacity: 0;
  transform: translateY(12px);
}
</style>
