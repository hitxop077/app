package com.paytm.network;

import okhttp3.ConnectionPool;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PaymentPoolProvider {
    private static final PaymentPoolProvider ourInstance = new PaymentPoolProvider();
    private ConnectionPool connectionPool;

    private PaymentPoolProvider() {
        if (this.connectionPool == null) {
            createAPool();
        }
    }

    private void createAPool() {
        this.connectionPool = new ConnectionPool();
    }

    public static PaymentPoolProvider getInstance() {
        return ourInstance;
    }

    public ConnectionPool getConnectionPool() {
        this.connectionPool.connectionCount();
        this.connectionPool.idleConnectionCount();
        return this.connectionPool;
    }
}
