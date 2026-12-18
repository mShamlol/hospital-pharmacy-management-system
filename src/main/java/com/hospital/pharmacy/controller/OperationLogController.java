
package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.service.OperationLogService;

@Controller
@RequestMapping("/logs")
public class OperationLogController {

    private final OperationLogService operationLogService;

    public OperationLogController(OperationLogService operationLogService) {
        this.operationLogService = operationLogService;
    }

    @GetMapping
    public String showOperationLogs(Model model) {
        model.addAttribute("loglist", operationLogService.getAllOperationLogs());
        return "operation-logs";
    }
}
