package com.paytmbank.networkmodule;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FjjWA4N {
    public static final FjjWA4N aXYSYCVY = new FjjWA4N();
    public final ConnectionPool eszJ2B0a;

    public FjjWA4N() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new ConnectionPool();
        }
    }

    public final ConnectionPool eszJ2B0a() {
        ConnectionPool connectionPool = this.eszJ2B0a;
        if (connectionPool == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionPool");
            connectionPool = null;
        }
        connectionPool.connectionCount();
        ConnectionPool connectionPool2 = this.eszJ2B0a;
        if (connectionPool2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionPool");
            connectionPool2 = null;
        }
        connectionPool2.idleConnectionCount();
        ConnectionPool connectionPool3 = this.eszJ2B0a;
        if (connectionPool3 != null) {
            return connectionPool3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectionPool");
        return null;
    }
}
