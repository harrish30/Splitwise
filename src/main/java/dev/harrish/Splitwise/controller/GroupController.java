package dev.harrish.Splitwise.controller;

import dev.harrish.Splitwise.entity.SettlementTransaction;
import dev.harrish.Splitwise.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class GroupController
{
    @Autowired
    private GroupService groupService;

    @GetMapping("/settleup/{groupId}")
    public ResponseEntity settleUp(@PathVariable("groupId") int groupId)
    {
        List<SettlementTransaction> settlementTransactionList = groupService.settleUp(groupId);
        return ResponseEntity.ok(settlementTransactionList);
    }
}
