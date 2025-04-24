package hxsay.iot.common.utils;

import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import lombok.Data;

import java.util.Arrays;
import java.util.List;

@Data
public class HxStringUtils {
    /**
     * 将idListStr转换成List<Long>
     * @param idListStr
     * @return
     */
    public static List<Long> stringToLongList(String idListStr){
        //进行idListStr得格式校验，格式为1,2,3,...不符合格式抛出异常
        if (idListStr == null || idListStr.isEmpty() || !idListStr.matches("^\\d+(,\\d+)*$")){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INVALID_PARAM_ID_LIST);
        }
        String[] ids = idListStr.split(",");
        List<Long> idsLong =  Arrays.stream(ids).map(Long::parseLong).toList();
        return idsLong;
    }
}
