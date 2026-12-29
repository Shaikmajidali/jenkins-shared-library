def call(String url, String branch = 'main') {
    echo "Cloning branch '${branch}' from ${url}"
    git url: url, branch: branch
    echo 'Repository cloned successfully'
}
