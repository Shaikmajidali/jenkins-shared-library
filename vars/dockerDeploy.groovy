def call(String containerName, String imageName, String ports = '8000:8000') {
    if (!containerName?.trim() || !imageName?.trim()) {
        error 'Container name and image name are required'
    }

    echo "Deploying ${containerName}..."
    sh "docker rm -f ${containerName} || true"
    sh "docker run -d --name ${containerName} -p ${ports} ${imageName}"
    echo 'Application deployed successfully'
}
