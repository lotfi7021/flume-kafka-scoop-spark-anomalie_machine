H="hdfs dfs -cat /data/raw/mysql/machine_events/part-m-*"
for x in "failure 11 composant" "error 13 type_erreur" "failure 9 modele"; do
  set -- $x
  echo; printf "%-12s %6s\n" $3 nombre
  $H | awk -F, -v t=$1 -v c=$2 '$2==t{n[$c]++} END{for(k in n) printf "%-12s %6d\n",k,n[k]}' | sort -k2 -nr
done
echo; printf "%-12s %8s %9s %9s %9s\n" periode tension rotation pression vibration
TZ=UTC awk -F, '
function ms(s, d){split(s,d,/[\/ :]/); return mktime(d[3]" "d[1]" "d[2]" "d[4]" "d[5]" 0")}
NR==FNR{if($2=="failure") p[$8+0, ms($4)]=1; next}
$1!="event_time"{t=ms($1); k="Normal"
  for(h=1;h<=24;h++) if(($2+0, t+h*3600) in p){k="Avant_panne"; break}
  n[k]++; v[k]+=$3; r[k]+=$4; q[k]+=$5; b[k]+=$6}
END{for(k in n) printf "%-12s %8.2f %9.2f %9.2f %9.2f\n",k,v[k]/n[k],r[k]/n[k],q[k]/n[k],b[k]/n[k]}
' <($H) <(hdfs dfs -cat /data/raw/sensors/sensor_stream.csv | tr -d '\r')
