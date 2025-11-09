document.getElementById('prescriptionForm')?.addEventListener('submit', function(e){
  const form = e.target;
  const name = form.querySelector('[name="patientName"]').value.trim();
  const age = form.querySelector('[name="patientAge"]').value;
  if (!name){ alert('Patient name required'); e.preventDefault(); return; }
  const a = Number(age);
  if (Number.isNaN(a) || a < 0 || a > 120){ alert('Enter valid age (0-120)'); e.preventDefault(); return; }
});
