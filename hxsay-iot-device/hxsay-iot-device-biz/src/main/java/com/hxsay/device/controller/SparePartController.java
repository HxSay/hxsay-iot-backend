package com.hxsay.device.controller;

import com.hxsay.device.service.ISparePartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
@RestController
@RequestMapping("/sparePart")
public class SparePartController {
    @Autowired
    private ISparePartService sparePartService;

}
