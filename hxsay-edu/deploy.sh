echo "---deploy start---"
scp -r D:/src/ctcs-tools-cloud/crsc-module-unitool/crsc-module-unitool-biz/target/crsc-module-unitool-biz.jar root@192.168.0.119:/root/web/crsc-unitool
echo "---scp finish---"
ssh root@192.168.0.119 'if [ $(docker ps -aq  --filter name=crsc-unitool) ]; then docker rm -f crsc-unitool; fi '
echo "---docker remove success---"
ssh root@192.168.0.119 'docker run -d --name crsc-unitool -v /root/web/crsc-unitool/crsc-module-unitool-biz.jar:/app/app.jar -p 48098:48098  meddream/jdk17 java -Dfile.encoding=UTF-8 -jar /app/app.jar'
echo "---finish!---"