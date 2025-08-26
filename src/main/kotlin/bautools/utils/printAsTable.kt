package bautools.utils

fun printAsTable(rows: List<List<String>>) {
  if (rows.isEmpty()) return
  val cols = rows[0].count()
  val colWidths = MutableList(cols) { 0 }
  for (row in rows) {
    row.forEachIndexed { i, col ->
      colWidths[i] = if (colWidths[i] > col.length) colWidths[i] else col.length
    }
  }

  for (row in rows) {
    val rowOutput = mutableListOf<String>()
    row.forEachIndexed { i, col ->
      rowOutput.add(col.padEnd(colWidths[i], ' '))
    }
    println(rowOutput.joinToString(" | "))
  }
}
