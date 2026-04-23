package org.acme.util;

import io.quarkus.redis.datasource.RedisDataSource;
import io.quarkus.redis.datasource.value.ValueCommands;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;

@ApplicationScoped
public class RedisService {

    private final ValueCommands<String, BigDecimal> countCommands;

    public RedisService(RedisDataSource ds) {
        // Menggunakan ValueCommands untuk tipe data sederhana (Key-Value)
        this.countCommands = ds.value(BigDecimal.class);
    }

    public BigDecimal getCachedBalance(String accNumber) {
        return countCommands.get("balance:" + accNumber);
    }

    public void setCachedBalance(String accNumber, BigDecimal balance) {
        // Simpan saldo dengan masa berlaku (TTL) 10 menit agar data tidak basi
        countCommands.setex("balance:" + accNumber, 600, balance);
    }

    public void evictBalance(String accNumber) {
        // Hapus cache jika ada transaksi (agar saldo tetap akurat)
        countCommands.getdel("balance:" + accNumber);
    }
}
