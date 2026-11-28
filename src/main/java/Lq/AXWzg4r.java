package Lq;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Route;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r {
    public final Set eszJ2B0a = new LinkedHashSet();

    public final synchronized void aXYSYCVY(Route failedRoute) {
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        this.eszJ2B0a.add(failedRoute);
    }

    public final synchronized boolean eLbhX59K(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.eszJ2B0a.contains(route);
    }

    public final synchronized void eszJ2B0a(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.eszJ2B0a.remove(route);
    }
}
