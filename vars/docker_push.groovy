def call(String Project, String ImageTag, String dockerHubUser){
  withCredentials([usernamePassword(
    credentialsId: 'dockerHubCred', 
    passwordVariable: 'dockerHubPass', 
    usernameVariable: 'dockerHubUser'
  )]){
 sh '''
            echo "$dockerHubPass" | docker login -u "$dockerHubUser" --password-stdin
            docker push "$dockerHubUser/notes-app:latest"
        '''
    }
}
