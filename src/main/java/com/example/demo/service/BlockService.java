package com.example.demo.service;

import com.example.demo.model.Block;
import com.example.demo.repository.BlockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlockService {

    private final BlockRepository repo;

    public BlockService(BlockRepository repo) {
        this.repo = repo;
    }

    // ➕ Add Block
    public Block addBlock(Block block) {
        return repo.save(block);
    }

    // 📋 Get All Blocks
    public List<Block> getAllBlocks() {
        return repo.findAll();
    }

    // ❌ Delete Block
    public String deleteBlock(String blockName) {
        repo.deleteById(blockName);
        return "Block deleted successfully";
    }
}
