cd /root/projet/curated
tableau() {
  echo; echo "$1"
  awk -F, '
    function ligne(   i) { for(i=1;i<=n;i++) printf "+-------------"; print "+" }
    function rang(   i) { for(i=1;i<=n;i++) printf "|%12s ", $i; print "|" }
    NR==1 { n=NF; ligne(); rang(); ligne(); next }
    { rang() }
    END { ligne() }'
}
{ echo "machine,vibration,tension,erreurs,pannes"; sort -t, -k1 -n kpi_machines/part-00000 | awk -F, '{printf "%d,%.2f,%.2f,%d,%d\n",$1,$2,$3,$4,$5}'; } | tableau "KPI PAR MACHINE"
{ echo "composant,pannes"; cat kpi_composants/part-00000; } | tableau "PANNES PAR COMPOSANT"
{ echo "erreur,nombre"; cat kpi_erreurs/part-00000; } | tableau "ERREURS PAR TYPE"
{ echo "modele,pannes"; cat kpi_modeles/part-00000; } | tableau "PANNES PAR MODELE"
{ echo "periode,tension,rotation,pression,vibration"; cat kpi_capteurs/part-00000; } | tableau "CAPTEURS AVANT PANNE"
