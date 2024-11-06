echo "---deploy start---"
scp -r D:/src/hxsay-iot-backend/hxsay-edu/hxsay-edu-biz/target/hxsay-edu-biz-1.0.0-snapshot.jar root@192.168.0.119:/root/web/hxsay
echo "---scp finish---"
ssh root@192.168.0.119 'if [ $(docker ps -aq  --filter name=hxsay-edu) ]; then docker rm -f hxsay-edu; fi '
echo "---docker remove success---"
ssh root@192.168.0.119 'docker run -d --name hxsay-edu --restart=always -v /root/web/hxsay/hxsay-edu-biz-1.0.0-snapshot.jar:/app/app.jar -p 18098:48080  meddream/jdk17 java -Dfile.encoding=UTF-8 -jar /app/app.jar'
echo "---finish!---"