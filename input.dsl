load patients from "patient_recovery.csv";
load procedures from "procedures.csv";

define pathway AppendectomyPath {
  from procedures where procedure_id == "PROC03";
}

apply pathway AppendectomyPath to patients;

rule CriticalRule {
  check required_stages: all;
  if rehab == false then warn "Rehab stage missing for appendectomy!";
}

audit pathway AppendectomyPath {
  use rule CriticalRule;
}
