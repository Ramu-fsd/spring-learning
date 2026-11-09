package com.ram.fintech.production.cache;


import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class MerchantProfileService {
    private final Map<String, MerchantProfile> source = new ConcurrentHashMap<>();

    public MerchantProfileService() {
        source.put("MER-1001", new MerchantProfile("MER-1001", "Northstar Retail", "GOLD"));
        source.put("MER-1002", new MerchantProfile("MER-1002", "BluePeak Travel", "SILVER"));
    }

    @Cacheable(cacheNames = "merchantProfiles", key = "#merchantId")
    public MerchantProfile find(String merchantId) {
        return source.get(merchantId);
    }

    @CacheEvict(cacheNames = "merchantProfiles", key = "#profile.merchantId")
    public MerchantProfile update(MerchantProfile profile) {
        source.put(profile.merchantId(), profile);
        return profile;
    }
}
