import org.apache.spark.streaming._
import org.apache.spark.streaming.kafka.KafkaUtils
import _root_.kafka.serializer.StringDecoder
val ssc = new StreamingContext(sc, Seconds(5))
val params = Map("metadata.broker.list" -> "localhost:9092")
val stream = KafkaUtils.createDirectStream[String, String, StringDecoder, StringDecoder](ssc, params, Set("sensor-readings"))
stream.foreachRDD { (rdd, t) =>
  val mesures = rdd.map(_._2).cache
  val n = mesures.count
  if (n > 0) {
    val alertes = mesures.filter(j => """"vibration":([0-9.]+)""".r.findFirstMatchIn(j).exists(_.group(1).toDouble > 45))
    alertes.collect().foreach{x => println("ALERTE " + x); Thread.sleep(1000)}
    mesures.saveAsTextFile("/data/curated/streaming/mesures/" + t.milliseconds)
    alertes.saveAsTextFile("/data/curated/streaming/alertes/" + t.milliseconds)
  }
}
ssc.start()
ssc.awaitTermination()
