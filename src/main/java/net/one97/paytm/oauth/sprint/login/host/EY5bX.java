package net.one97.paytm.oauth.sprint.login.host;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class EY5bX {
    public static volatile Map aXYSYCVY;
    public static final EY5bX eszJ2B0a = new EY5bX();
    public static final int eLbhX59K = 8;

    public final List aXYSYCVY(Function0 hostActivity) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Map map = aXYSYCVY;
        return map == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new net.one97.paytm.oauth.sprint.login.action.LNd998w(hostActivity, map));
    }

    public final void eLbhX59K() {
        aXYSYCVY = null;
    }

    public final void eszJ2B0a(Map handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        aXYSYCVY = handlers;
    }
}
