For PowerShell

```shell
Set-Alias -Name gradle -Value ./gradlew
```
```shell
gradle build "-Dquarkus.native.enabled=true" "-Dquarkus.native.container-build=true" "-Dquarkus.package.jar.enabled=false"
```
```shell
docker build -f src/main/docker/Dockerfile.native-micro -t iuriiradomskii/k8s-ex:3.0.0 -t iuriiradomskii/k8s-ex:latest .
```
```shell
 docker push iuriiradomskii/k8s-ex
```