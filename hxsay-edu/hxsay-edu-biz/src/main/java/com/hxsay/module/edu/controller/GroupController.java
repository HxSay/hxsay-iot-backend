package com.hxsay.module.edu.controller;

import com.hxsay.module.edu.domain.Group;
import com.hxsay.module.edu.service.IGroupService;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2025-01-16
 */
@RestController
@RequestMapping("/group")
public class GroupController {
    @Autowired
    IGroupService groupService;
    @RequestMapping("/list")
    public CommonResult<List<Group>>  list() {
        return CommonResult.success(groupService.list());
    }
    @RequestMapping("/add")
    public boolean add(@RequestBody Group group) {
        return groupService.save(group);
    }
}
