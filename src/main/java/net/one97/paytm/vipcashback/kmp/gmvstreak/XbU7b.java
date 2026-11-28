package net.one97.paytm.vipcashback.kmp.gmvstreak;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public static boolean zDWsfFRp;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final HashMap aXYSYCVY = new HashMap();
    public static final HashMap eLbhX59K = new HashMap();

    public final void aXYSYCVY() {
        aXYSYCVY.clear();
        eLbhX59K.clear();
    }

    public final void dUI84(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        aXYSYCVY.remove(tag);
        eLbhX59K.remove(tag);
    }

    public final String eLbhX59K(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (String) aXYSYCVY.get(tag);
    }

    public final void eszJ2B0a() {
        aXYSYCVY();
        zDWsfFRp = false;
    }

    public final boolean ivfTYNl(String tag, long j10, long j11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Long l10 = (Long) eLbhX59K.get(tag);
        if (l10 != null) {
            long jLongValue = l10.longValue();
            CharSequence charSequence = (CharSequence) aXYSYCVY.get(tag);
            if (charSequence != null && charSequence.length() != 0 && j10 - jLongValue < j11) {
                return true;
            }
        }
        return false;
    }

    public final void oZ7qYn(boolean z10) {
        zDWsfFRp = z10;
    }

    public final void osx7Pl0E(String tag, String json, long j10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(json, "json");
        aXYSYCVY.put(tag, json);
        eLbhX59K.put(tag, Long.valueOf(j10));
    }

    public final boolean zDWsfFRp() {
        return zDWsfFRp;
    }
}
