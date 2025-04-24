package api.system;

import hxsay.iot.common.domain.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "hxsay-iot-system")
public interface SystemServiceApi {
    @GetMapping("/feignTest")
    String feignTest();

    @GetMapping("/user/selectUserById")
    User selectUserById(Long id);

    @GetMapping("/user/checkUserExist")
    void checkUserExist(Long userId);
}
