import { importShared } from './__federation_fn_import-DZuLCupa.js';

const _export_sfc = (sfc, props) => {
  const target = sfc.__vccOpts || sfc;
  for (const [key, val] of props) {
    target[key] = val;
  }
  return target;
};

const {createElementVNode:_createElementVNode,createTextVNode:_createTextVNode,vModelText:_vModelText,withDirectives:_withDirectives,renderList:_renderList,Fragment:_Fragment,openBlock:_openBlock,createElementBlock:_createElementBlock,toDisplayString:_toDisplayString,vModelSelect:_vModelSelect,createCommentVNode:_createCommentVNode,Transition:_Transition,withCtx:_withCtx,createVNode:_createVNode} = await importShared('vue');


const _hoisted_1 = { class: "conversor-wrap" };
const _hoisted_2 = { class: "form-card" };
const _hoisted_3 = { class: "form-grid" };
const _hoisted_4 = { class: "field full" };
const _hoisted_5 = { class: "field full" };
const _hoisted_6 = { class: "amount-wrap" };
const _hoisted_7 = { class: "currency-row" };
const _hoisted_8 = { class: "field currency-field" };
const _hoisted_9 = { class: "select-wrap" };
const _hoisted_10 = ["value"];
const _hoisted_11 = { class: "flag" };
const _hoisted_12 = { class: "field currency-field" };
const _hoisted_13 = { class: "select-wrap" };
const _hoisted_14 = ["value"];
const _hoisted_15 = { class: "flag" };
const _hoisted_16 = ["disabled"];
const _hoisted_17 = {
  key: 0,
  class: "spinner"
};
const _hoisted_18 = {
  key: 1,
  class: "btn-icon"
};
const _hoisted_19 = {
  key: 0,
  class: "alert-error"
};
const _hoisted_20 = {
  key: 0,
  class: "result-card"
};
const _hoisted_21 = { class: "result-user" };
const _hoisted_22 = { class: "user-avatar" };
const _hoisted_23 = { class: "user-meta" };
const _hoisted_24 = { class: "user-name" };
const _hoisted_25 = { class: "user-id" };
const _hoisted_26 = { class: "result-date" };
const _hoisted_27 = { class: "result-conversion" };
const _hoisted_28 = { class: "amount-block from" };
const _hoisted_29 = { class: "amount-big" };
const _hoisted_30 = { class: "currency-badge" };
const _hoisted_31 = { class: "conversion-arrow" };
const _hoisted_32 = { class: "arrow-rate" };
const _hoisted_33 = { class: "rate-val" };
const _hoisted_34 = { class: "amount-block to" };
const _hoisted_35 = { class: "amount-big gold" };
const _hoisted_36 = { class: "currency-badge gold-badge" };
const _hoisted_37 = {
  key: 0,
  class: "history-card"
};
const _hoisted_38 = { class: "history-header" };
const _hoisted_39 = { class: "history-count" };
const _hoisted_40 = { class: "history-list" };
const _hoisted_41 = { class: "hi-avatar" };
const _hoisted_42 = { class: "hi-user" };
const _hoisted_43 = { class: "hi-from" };
const _hoisted_44 = { class: "hi-amount" };
const _hoisted_45 = { class: "hi-currency" };
const _hoisted_46 = { class: "hi-to" };
const _hoisted_47 = { class: "hi-amount gold" };
const _hoisted_48 = { class: "hi-currency gold" };
const _hoisted_49 = { class: "hi-rate" };

const {ref,computed} = await importShared('vue');


const API_BASE = 'http://localhost:8080/api';


const _sfc_main = {
  __name: 'ConversorApp',
  setup(__props) {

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

return (_ctx, _cache) => {
  return (_openBlock(), _createElementBlock("div", _hoisted_1, [
    _cache[21] || (_cache[21] = _createElementVNode("div", { class: "hero-card" }, [
      _createElementVNode("div", { class: "hero-icon" }, "💱"),
      _createElementVNode("div", { class: "hero-text" }, [
        _createElementVNode("h2", null, "Conversor de Moneda"),
        _createElementVNode("p", null, "Tasas en tiempo real · Banco Pichincha")
      ])
    ], -1)),
    _createElementVNode("div", _hoisted_2, [
      _createElementVNode("div", _hoisted_3, [
        _createElementVNode("div", _hoisted_4, [
          _cache[4] || (_cache[4] = _createElementVNode("label", { class: "field-label" }, [
            _createElementVNode("span", { class: "label-icon" }, "👤"),
            _createTextVNode(" ID de Usuario GoRest ")
          ], -1)),
          _withDirectives(_createElementVNode("input", {
            class: "field-input",
            type: "number",
            "onUpdate:modelValue": _cache[0] || (_cache[0] = $event => ((userId).value = $event)),
            placeholder: "ej: 8512080",
            min: "1"
          }, null, 512), [
            [
              _vModelText,
              userId.value,
              void 0,
              { number: true }
            ]
          ]),
          _cache[5] || (_cache[5] = _createElementVNode("span", { class: "field-hint" }, "Ingresa un ID válido de GoRest para auditoría", -1))
        ]),
        _createElementVNode("div", _hoisted_5, [
          _cache[7] || (_cache[7] = _createElementVNode("label", { class: "field-label" }, [
            _createElementVNode("span", { class: "label-icon" }, "💰"),
            _createTextVNode(" Monto a Convertir ")
          ], -1)),
          _createElementVNode("div", _hoisted_6, [
            _cache[6] || (_cache[6] = _createElementVNode("span", { class: "amount-prefix" }, "$", -1)),
            _withDirectives(_createElementVNode("input", {
              class: "field-input amount-input",
              type: "number",
              "onUpdate:modelValue": _cache[1] || (_cache[1] = $event => ((monto).value = $event)),
              placeholder: "0.00",
              min: "0.01",
              step: "0.01"
            }, null, 512), [
              [
                _vModelText,
                monto.value,
                void 0,
                { number: true }
              ]
            ])
          ])
        ]),
        _createElementVNode("div", _hoisted_7, [
          _createElementVNode("div", _hoisted_8, [
            _cache[8] || (_cache[8] = _createElementVNode("label", { class: "field-label" }, "Moneda Origen", -1)),
            _createElementVNode("div", _hoisted_9, [
              _withDirectives(_createElementVNode("select", {
                class: "field-select",
                "onUpdate:modelValue": _cache[2] || (_cache[2] = $event => ((monedaOrigen).value = $event))
              }, [
                (_openBlock(), _createElementBlock(_Fragment, null, _renderList(monedas, (c) => {
                  return _createElementVNode("option", {
                    key: c,
                    value: c
                  }, _toDisplayString(c), 9, _hoisted_10)
                }), 64))
              ], 512), [
                [_vModelSelect, monedaOrigen.value]
              ]),
              _createElementVNode("span", _hoisted_11, _toDisplayString(flagOf(monedaOrigen.value)), 1)
            ])
          ]),
          _createElementVNode("button", {
            class: "swap-btn",
            onClick: swap,
            title: "Intercambiar monedas"
          }, [...(_cache[9] || (_cache[9] = [
            _createElementVNode("svg", {
              width: "20",
              height: "20",
              viewBox: "0 0 24 24",
              fill: "none"
            }, [
              _createElementVNode("path", {
                d: "M7 16L3 12m0 0l4-4M3 12h18M17 8l4 4m0 0l-4 4M21 12H3",
                stroke: "currentColor",
                "stroke-width": "2",
                "stroke-linecap": "round",
                "stroke-linejoin": "round"
              })
            ], -1)
          ]))]),
          _createElementVNode("div", _hoisted_12, [
            _cache[10] || (_cache[10] = _createElementVNode("label", { class: "field-label" }, "Moneda Destino", -1)),
            _createElementVNode("div", _hoisted_13, [
              _withDirectives(_createElementVNode("select", {
                class: "field-select",
                "onUpdate:modelValue": _cache[3] || (_cache[3] = $event => ((monedaDestino).value = $event))
              }, [
                (_openBlock(), _createElementBlock(_Fragment, null, _renderList(monedas, (c) => {
                  return _createElementVNode("option", {
                    key: c,
                    value: c
                  }, _toDisplayString(c), 9, _hoisted_14)
                }), 64))
              ], 512), [
                [_vModelSelect, monedaDestino.value]
              ]),
              _createElementVNode("span", _hoisted_15, _toDisplayString(flagOf(monedaDestino.value)), 1)
            ])
          ])
        ])
      ]),
      _createElementVNode("button", {
        class: "cta-btn",
        disabled: loading.value || !canSubmit.value,
        onClick: realizar
      }, [
        (loading.value)
          ? (_openBlock(), _createElementBlock("span", _hoisted_17))
          : (_openBlock(), _createElementBlock("span", _hoisted_18, "⇄")),
        _createTextVNode(" " + _toDisplayString(loading.value ? 'Procesando...' : 'Realizar Tipo de Cambio'), 1)
      ], 8, _hoisted_16),
      (error.value)
        ? (_openBlock(), _createElementBlock("div", _hoisted_19, [
            _cache[11] || (_cache[11] = _createElementVNode("span", null, "⚠️", -1)),
            _createTextVNode(" " + _toDisplayString(error.value), 1)
          ]))
        : _createCommentVNode("", true)
    ]),
    _createVNode(_Transition, { name: "slide-up" }, {
      default: _withCtx(() => [
        (resultado.value)
          ? (_openBlock(), _createElementBlock("div", _hoisted_20, [
              _cache[18] || (_cache[18] = _createElementVNode("div", { class: "result-badge" }, [
                _createElementVNode("span", { class: "check-icon" }, "✓"),
                _createElementVNode("span", null, "Operación registrada exitosamente")
              ], -1)),
              _createElementVNode("div", _hoisted_21, [
                _createElementVNode("div", _hoisted_22, _toDisplayString(resultado.value.nombreUsuario.charAt(0).toUpperCase()), 1),
                _createElementVNode("div", _hoisted_23, [
                  _createElementVNode("span", _hoisted_24, _toDisplayString(resultado.value.nombreUsuario), 1),
                  _createElementVNode("span", _hoisted_25, "GoRest #" + _toDisplayString(resultado.value.userId), 1)
                ]),
                _createElementVNode("div", _hoisted_26, [
                  _cache[12] || (_cache[12] = _createElementVNode("span", { class: "date-icon" }, "🗓", -1)),
                  _createTextVNode(" " + _toDisplayString(formatDate(resultado.value.fechaProceso)), 1)
                ])
              ]),
              _createElementVNode("div", _hoisted_27, [
                _createElementVNode("div", _hoisted_28, [
                  _cache[13] || (_cache[13] = _createElementVNode("span", { class: "amount-label" }, "Monto Inicial", -1)),
                  _createElementVNode("span", _hoisted_29, _toDisplayString(formatMonto(resultado.value.montoInicial)), 1),
                  _createElementVNode("span", _hoisted_30, _toDisplayString(resultado.value.monedaOrigen), 1)
                ]),
                _createElementVNode("div", _hoisted_31, [
                  _cache[15] || (_cache[15] = _createElementVNode("div", { class: "arrow-line" }, null, -1)),
                  _createElementVNode("div", _hoisted_32, [
                    _createElementVNode("span", null, "1 " + _toDisplayString(resultado.value.monedaOrigen), 1),
                    _cache[14] || (_cache[14] = _createElementVNode("span", { class: "rate-eq" }, "=", -1)),
                    _createElementVNode("span", _hoisted_33, _toDisplayString(resultado.value.tipoCambio), 1),
                    _createElementVNode("span", null, _toDisplayString(resultado.value.monedaDestino), 1)
                  ]),
                  _cache[16] || (_cache[16] = _createElementVNode("div", { class: "arrow-icon" }, "→", -1))
                ]),
                _createElementVNode("div", _hoisted_34, [
                  _cache[17] || (_cache[17] = _createElementVNode("span", { class: "amount-label" }, "Monto Final", -1)),
                  _createElementVNode("span", _hoisted_35, _toDisplayString(formatMonto(resultado.value.montoFinal)), 1),
                  _createElementVNode("span", _hoisted_36, _toDisplayString(resultado.value.monedaDestino), 1)
                ])
              ])
            ]))
          : _createCommentVNode("", true)
      ]),
      _: 1
    }),
    (historial.value.length > 0)
      ? (_openBlock(), _createElementBlock("div", _hoisted_37, [
          _createElementVNode("div", _hoisted_38, [
            _cache[19] || (_cache[19] = _createElementVNode("span", { class: "history-title" }, "Operaciones de esta sesión", -1)),
            _createElementVNode("span", _hoisted_39, _toDisplayString(historial.value.length), 1)
          ]),
          _createElementVNode("div", _hoisted_40, [
            (_openBlock(true), _createElementBlock(_Fragment, null, _renderList(historial.value, (op, i) => {
              return (_openBlock(), _createElementBlock("div", {
                key: i,
                class: "history-item"
              }, [
                _createElementVNode("div", _hoisted_41, _toDisplayString(op.nombreUsuario.charAt(0).toUpperCase()), 1),
                _createElementVNode("div", _hoisted_42, _toDisplayString(op.nombreUsuario), 1),
                _createElementVNode("div", _hoisted_43, [
                  _createElementVNode("span", _hoisted_44, _toDisplayString(formatMonto(op.montoInicial)), 1),
                  _createElementVNode("span", _hoisted_45, _toDisplayString(op.monedaOrigen), 1)
                ]),
                _cache[20] || (_cache[20] = _createElementVNode("div", { class: "hi-arrow" }, "→", -1)),
                _createElementVNode("div", _hoisted_46, [
                  _createElementVNode("span", _hoisted_47, _toDisplayString(formatMonto(op.montoFinal)), 1),
                  _createElementVNode("span", _hoisted_48, _toDisplayString(op.monedaDestino), 1)
                ]),
                _createElementVNode("div", _hoisted_49, "x" + _toDisplayString(op.tipoCambio), 1)
              ]))
            }), 128))
          ])
        ]))
      : _createCommentVNode("", true)
  ]))
}
}

};
const ConversorApp = /*#__PURE__*/_export_sfc(_sfc_main, [['__scopeId',"data-v-2e01659b"]]);

const {createApp} = await importShared('vue');

function mount(el) {
  const app = createApp(ConversorApp);
  app.mount(el);
}

export { mount };
