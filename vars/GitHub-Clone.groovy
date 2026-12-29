def call(String url, String branch = 'main') {
    if (!url?.trim()) {
        error 'Git repository URL is required'
    }

    echo "Cloning branch '${branch}' from ${url}"
    git url: url, branch: branch
    echo 'Repository cloned successfully'
}
