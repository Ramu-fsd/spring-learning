package com.ram.fintech.production.cache;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/merchants")
public class MerchantController {
    private final MerchantProfileService service;
    public MerchantController(MerchantProfileService service) { this.service = service; }

    @GetMapping("/{id}")
    public MerchantProfile find(@PathVariable String id) { return service.find(id); }

    @PutMapping
    public MerchantProfile update(@RequestBody MerchantProfile profile) {
        return service.update(profile);
    }
}
