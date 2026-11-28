package net.one97.paytm.moneytransfer.sprint.bioauth;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Jg4Z0Io9 {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(String slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (StringsKt.isBlank(slot)) {
            return;
        }
        aXYSYCVY.remove(slot);
    }

    public final String eLbhX59K(String slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (StringsKt.isBlank(slot)) {
            return null;
        }
        return (String) aXYSYCVY.get(slot);
    }

    public final void eszJ2B0a(String slot, String requestKey) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        if (StringsKt.isBlank(slot) || StringsKt.isBlank(requestKey)) {
            return;
        }
        aXYSYCVY.put(slot, requestKey);
    }
}
