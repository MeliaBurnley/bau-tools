package bautools

import bautools.clients.GithubClient

class GetDependencyPrs{
  fun main(args: Array<String>) {
    val ghClient = GithubClient()
    val repos = args[0].split(",")
    ghClient.dependabotPrs(repos)
  }
}

fun main(args: Array<String>) = GetDependencyPrs().main(args)

