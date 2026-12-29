import org.apache.spark.streaming._
import org.apache.spark.streaming.kafka.KafkaUtils
import _root_.kafka.serializer.StringDecoder

val ssc = new StreamingContext(sc, Seconds(1))
val params = Map("metadata.broker.list" -> "localhost:9092")
val stream = KafkaUtils.createDirectStream[String, String, StringDecoder, StringDecoder](ssc, params, Set("sensor-readings"))

stream.foreachRDD { rdd =>
  rdd.map(_._2).collect.foreach { x =>
    val critique = """"vibration":([0-9.]+)""".r.findFirstMatchIn(x).exists(_.group(1).toDouble > 50)
    if (critique) println(Console.RED + "CRITIQUE " + x + Console.RESET)
    else println("normal   " + x)
  }
}
ssc.start()
ssc.awaitTermination()
