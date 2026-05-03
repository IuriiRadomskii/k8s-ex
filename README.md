For Win11 PowerShell

```shell
Set-Alias -Name gradle -Value ./gradlew
```
```shell
gradle build "-Dquarkus.native.enabled=true" "-Dquarkus.native.container-build=true" "-Dquarkus.package.jar.enabled=false"
```
```shell
docker build -f src/main/docker/Dockerfile.native-micro -t iuriiradomskii/k8s-ex:2.0.3 -t iuriiradomskii/k8s-ex:latest .
```
Tag the new image as latest
```shell
docker tag iuriiradomskii/k8s-ex:2.0.3 iuriiradomskii/k8s-ex:latest 
```

```shell
 docker push iuriiradomskii/k8s-ex
```

For wsl bash
```shell
kubectl apply -f configs.yaml -f service.yaml -f deployment.yaml
```

```shell
kubectl rollout restart deployment q-ex-app
```

