def call(String Project, String ImageTag, String dockerHubUser){
  withCredentials([usernamePassword(credentialsId: 'dockerHubCred', passwordVariable: 'dockerHubPass', usernameVariable: 'dockerHubUser')])
  sh "docker push ${dockerHubUser} -p $(dockerHubPass}"
}
sh "docker push ${dockerHubUser}/${Project}:${ImageTag}"
}
