import org.apache.spark.streaming._
import org.apache.spark.streaming.kafka.KafkaUtils
import _root_.kafka.serializer.StringDecoder

val ssc = new StreamingContext(sc, Seconds(1))
val params = Map("metadata.broker.list" -> "localhost:9092")
val stream = KafkaUtils.createDirectStream[String, String, StringDecoder, StringDecoder](ssc, params, Set("sensor-readings"))

stream.foreachRDD { (rdd, t) =>
  val critiques = rdd.map(_._2).filter(j => """"vibration":([0-9.]+)""".r.findFirstMatchIn(j).exists(_.group(1).toDouble > 50)).cache
  val n = critiques.count
  println("=== Critiques : " + n + " ===")
  if (n > 0) {
    critiques.collect().foreach{x => println(Console.RED + "CRITIQUE " + x + Console.RESET); Thread.sleep(1000)}
    critiques.saveAsTextFile("/data/curated/streaming/critiques/" + t.milliseconds)
  }
}
ssc.start()
ssc.awaitTermination()
