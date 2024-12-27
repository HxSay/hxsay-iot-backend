@echo off
echo "---deploy start---"

rem 传输文件到远程服务器
pscp -r D:\src\hxsay-iot-backend\hxsay-edu\hxsay-edu-biz\target\hxsay-edu-biz-1.0.0-snapshot.jar root@172.168.41.210:/root/web/hxsay

echo "---scp finish---"

rem 检查并移除已存在的容器
plink root@172.168.41.210 "if [ $(docker ps -aq --filter name=hxsay-edu) ]; then docker rm -f hxsay-edu; fi"

echo "---docker remove success---"

rem 启动新的 Docker 容器
plink root@172.168.41.210 "docker run -d --name hxsay-edu --restart=always -v /root/web/hxsay/hxsay-edu-biz-1.0.0-snapshot.jar:/app/app.jar -p 28098:48080 meddream/jdk17 java -Dfile.encoding=UTF-8 -jar /app/app.jar"

echo "---finish!---"