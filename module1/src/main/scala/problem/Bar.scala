package problem

import pureconfig.ConfigReader
import pureconfig.module.magnolia.auto.reader.exportReader

case class Bar(
    list: List[String]
)

object Bar {
  val barConfigReader: ConfigReader[Bar] = ConfigReader[Bar]
}
