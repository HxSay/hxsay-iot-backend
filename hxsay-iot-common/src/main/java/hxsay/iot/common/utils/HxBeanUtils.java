package hxsay.iot.common.utils;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import org.springframework.beans.BeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HxBeanUtils {
    private static final Logger log = LoggerFactory.getLogger(BeanUtil.class);


    /**
     * 安全Bean拷贝方法，catch住异常，同时根据反射创建并返回所需要的类
     * @param src
     * @param clazz
     * @return
     * @param <T>
     */
    public static <T> T safeCopyBean(Object src, Class<T> clazz) {
        T dest = null;
        try {
            dest = clazz.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(src, dest);
        } catch (Exception e) {
            log.error("BeanCopyError: " + e.getMessage());
        }
        return dest;
    }
}
