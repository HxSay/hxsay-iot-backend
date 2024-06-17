package hxsay.iot.common.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DeptEnum {
    /**
     * 部门根节点
     */
    ROOT(0L);
    private final Long id;
}
