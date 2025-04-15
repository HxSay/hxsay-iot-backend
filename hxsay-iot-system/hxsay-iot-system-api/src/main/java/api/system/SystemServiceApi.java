package api.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "hxsay-iot-system", path = "/system")
public interface SystemServiceApi {
    @GetMapping("/feignTest")
    String feignTest();
}
