#!/usr/bin/env bash
set -euo pipefail

API_BASE_URL="${API_BASE_URL:-http://localhost:8080}"
TOKEN="${TOKEN:-dev-ana}"
AUTH_HEADER="Authorization: Bearer ${TOKEN}"

require_cmd() {
  if ! command -v "$1" >/dev/null 2>&1; then
    echo "Comando obrigatório não encontrado: $1"
    exit 1
  fi
}

json_field() {
  local json="$1"
  local field="$2"
  python3 - "$field" <<'PY' <<<"${json}"
import json
import sys

field = sys.argv[1]
data = json.load(sys.stdin)
print(data[field])
PY
}

call_api() {
  local method="$1"
  local path="$2"
  local body="${3:-}"
  local url="${API_BASE_URL}${path}"

  if [[ -n "${body}" ]]; then
    curl -fsS -X "${method}" \
      -H "${AUTH_HEADER}" \
      -H "Content-Type: application/json" \
      -d "${body}" \
      "${url}"
  else
    curl -fsS -X "${method}" \
      -H "${AUTH_HEADER}" \
      "${url}"
  fi
}

main() {
  require_cmd curl
  require_cmd python3

  echo "Verificando API em ${API_BASE_URL}/api ..."
  call_api GET "/api" >/dev/null

  now_consult="2025-07-10T09:30:00Z"
  now_symptom="2025-07-10T12:00:00Z"
  now_record="2025-07-10T14:00:00Z"

  patient_payload='{"displayName":"Paciente Seed - Ana"}'
  patient_json="$(call_api POST "/api/patients" "${patient_payload}")"
  patient_id="$(json_field "${patient_json}" "id")"
  echo "Paciente criado: ${patient_id}"

  consultation_payload="$(cat <<EOF
{"patientId":"${patient_id}","occurredOn":"${now_consult}","status":"FINAL","visitType":"IN_PERSON","reason":"Consulta de rotina seed","instructions":"Hidratação e repouso","requestedExams":"Hemograma","nextSteps":"Reavaliar em 15 dias","professional":"Dr. Seed","specialty":"Clínico Geral"}
EOF
)"
  consultation_json="$(call_api POST "/api/consultations" "${consultation_payload}")"
  consultation_id="$(json_field "${consultation_json}" "id")"
  echo "Consulta criada: ${consultation_id}"

  symptom_payload="$(cat <<EOF
{"observedAt":"${now_symptom}","name":"Dor de cabeça","severity":4,"notes":"Intermitente no período da tarde"}
EOF
)"
  symptom_json="$(call_api POST "/api/patients/${patient_id}/symptoms" "${symptom_payload}")"
  symptom_id="$(json_field "${symptom_json}" "id")"
  echo "Symptom criado: ${symptom_id}"

  record_payload="$(cat <<EOF
{"recordedAt":"${now_record}","type":"NOTE","title":"Nota clínica seed","content":"Paciente evolui estável após orientação inicial."}
EOF
)"
  record_json="$(call_api POST "/api/patients/${patient_id}/records" "${record_payload}")"
  record_id="$(json_field "${record_json}" "id")"
  echo "Record criado: ${record_id}"

  timeline_json="$(call_api GET "/api/patients/${patient_id}/timeline")"
  timeline_count="$(python3 - <<'PY' <<<"${timeline_json}"
import json,sys
data=json.load(sys.stdin)
print(len(data))
PY
)"
  echo "Timeline para ${patient_id}: ${timeline_count} eventos"

  echo
  echo "Seed concluído com sucesso."
  echo "Patient ID: ${patient_id}"
  echo "Consultation ID: ${consultation_id}"
  echo "Symptom ID: ${symptom_id}"
  echo "Record ID: ${record_id}"
}

main "$@"
