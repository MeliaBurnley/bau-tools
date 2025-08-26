package bautools.clients

import bautools.utils.printAsTable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

class GithubClient {
  fun dependabotPrs(repos: List<String>) {
    val script: MutableList<String> = mutableListOf(
      "gh", "search", "prs", "--state=open", "--json=title,url,repository", "--label=dependencies"
    )

    repos.forEach { repo -> script.add("--repo=$repo") }

    val command = Runtime.getRuntime().exec(script.toTypedArray())

    val output = command.inputStream.bufferedReader().readText().trim()
    val errorOutput = command.errorStream.bufferedReader().readText().trim()
    val exitValue = command.waitFor()

    if(exitValue == 0) {
      val jsonOutput = Json.parseToJsonElement(output)
      val mappedOutput = jsonOutput.jsonArray.groupBy { it.jsonObject["repository"]!!.jsonObject["name"]!!.jsonPrimitive.content }

      mappedOutput.forEach { (k, v) ->
        println(k)
        println("--------------")
        printAsTable(v.map { pr ->
          listOf(
            pr.jsonObject["title"]!!.jsonPrimitive.content,
            pr.jsonObject["url"]!!.jsonPrimitive.content
          )
        })
        println()
        println()
      }
    } else {
      println(errorOutput)
    }
  }
}
