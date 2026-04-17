package com.example.demo.controller;

import com.example.demo.model.Block;
import com.example.demo.service.BlockService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/blocks")
@CrossOrigin
public class BlockController {

    private final BlockService service;

    public BlockController(BlockService service) {
        this.service = service;
    }

    // ➕ Add Block
    @PostMapping
    public Block addBlock(@RequestBody Block block) {
        return service.addBlock(block);
    }

    // 📋 Get All Blocks
    @GetMapping
    public List<Block> getAllBlocks() {
        return service.getAllBlocks();
    }

    // ❌ Delete Block
    @DeleteMapping("/{blockName}")
    public String deleteBlock(@PathVariable String blockName) {
        return service.deleteBlock(blockName);
    }
}
