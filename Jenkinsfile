pipeline {
    agent any

    environment {
        // 도커 허브 레포지토리 정보 업데이트
        DOCKER_REGISTRY = "shinukang"
        IMAGE_NAME = "final-test-back"
        IMAGE_TAG = "${BUILD_NUMBER}"
        KUBECONFIG_CREDENTIAL_ID = 'kubeconfig-id' 
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build JAR') {
            steps {
                dir('backend') {
                    sh './gradlew clean build -x test'
                }
            }
        }

        stage('Build & Push Docker Image') {
            steps {
                script {
                    docker.withRegistry('', 'docker-hub-credentials') { // 'docker-hub-credentials'는 Jenkins 자격 증명 ID
                        def customImage = docker.build("${DOCKER_REGISTRY}/${IMAGE_NAME}:${IMAGE_TAG}", "-f backend/Dockerfile backend/")
                        customImage.push()
                        customImage.push("latest")
                    }
                }
            }
        }

        stage('Deploy to K8s') {
            steps {
                withKubeConfig([credentialsId: "${KUBECONFIG_CREDENTIAL_ID}"]) {
                    // 배포 YAML의 이미지명을 현재 빌드된 태그로 업데이트하여 적용
                    sh """
                    sed -i "s|shinukang/final-test-back:latest|${DOCKER_REGISTRY}/${IMAGE_NAME}:${IMAGE_TAG}|g" k8s/backend-deploy.yaml
                    kubectl apply -f k8s/backend-deploy.yaml
                    """
                }
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
