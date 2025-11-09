async function loadRxNav(){
  try {
    const resp = await fetch('https://rxnav.nlm.nih.gov/REST/interaction/interaction.json?rxcui=341248');
    const json = await resp.json();
    document.getElementById('rxnavPre').textContent = JSON.stringify(json,null,2);
  } catch(e){
    document.getElementById('rxnavPre').textContent = 'Failed to fetch RxNav: ' + e;
  }
}
document.addEventListener('DOMContentLoaded', loadRxNav);
