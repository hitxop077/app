package com.paytm.network;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/paytm/network/CommonPoolProvider;", "", "<init>", "()V", "connectionPool", "Lokhttp3/ConnectionPool;", "createAPool", "", "getConnectionPool", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonPoolProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CommonPoolProvider ourInstance = new CommonPoolProvider();
    private ConnectionPool connectionPool;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytm/network/CommonPoolProvider$Companion;", "", "<init>", "()V", "ourInstance", "Lcom/paytm/network/CommonPoolProvider;", "getInstance", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final CommonPoolProvider getInstance() {
            return CommonPoolProvider.ourInstance;
        }

        private Companion() {
        }
    }

    private CommonPoolProvider() {
        if (this.connectionPool == null) {
            createAPool();
        }
    }

    private final void createAPool() {
        this.connectionPool = new ConnectionPool();
    }

    @JvmStatic
    public static final CommonPoolProvider getInstance() {
        return INSTANCE.getInstance();
    }

    public final ConnectionPool getConnectionPool() {
        ConnectionPool connectionPool = this.connectionPool;
        if (connectionPool == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionPool");
            connectionPool = null;
        }
        connectionPool.connectionCount();
        ConnectionPool connectionPool2 = this.connectionPool;
        if (connectionPool2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionPool");
            connectionPool2 = null;
        }
        connectionPool2.idleConnectionCount();
        ConnectionPool connectionPool3 = this.connectionPool;
        if (connectionPool3 != null) {
            return connectionPool3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectionPool");
        return null;
    }
}
