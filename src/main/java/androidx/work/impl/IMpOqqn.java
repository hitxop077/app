package androidx.work.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface IMpOqqn {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public static /* synthetic */ IMpOqqn eLbhX59K(MY3jR mY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            return mY3jR.aXYSYCVY(z10);
        }

        public final IMpOqqn aXYSYCVY(boolean z10) {
            PGzD6265 pGzD6265 = new PGzD6265();
            return z10 ? new AliKj1I(pGzD6265) : pGzD6265;
        }

        public final IMpOqqn eszJ2B0a() {
            return eLbhX59K(this, false, 1, null);
        }
    }

    static IMpOqqn create() {
        return eszJ2B0a.eszJ2B0a();
    }

    static IMpOqqn ivfTYNl(boolean z10) {
        return eszJ2B0a.aXYSYCVY(z10);
    }

    default RkdvoZ aXYSYCVY(weea2.JmXmcSi spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return eLbhX59K(weea2.RkdvoZ.eszJ2B0a(spec));
    }

    RkdvoZ eLbhX59K(weea2.VVpVRy vVpVRy);

    boolean eszJ2B0a(weea2.VVpVRy vVpVRy);

    List remove(String str);

    RkdvoZ zDWsfFRp(weea2.VVpVRy vVpVRy);
}
