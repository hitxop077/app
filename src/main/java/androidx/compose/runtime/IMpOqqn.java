package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IMpOqqn {
    public static final Object aXYSYCVY(ANa7XE aNa7XE, XR9Xco xR9Xco) {
        Intrinsics.checkNotNull(xR9Xco, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object objEszJ2B0a = aNa7XE.get(xR9Xco);
        if (objEszJ2B0a == null) {
            objEszJ2B0a = xR9Xco.eszJ2B0a();
        }
        return ((JmDWKvbs) objEszJ2B0a).eszJ2B0a(aNa7XE);
    }

    public static final ANa7XE eLbhX59K(HTDmd[] hTDmdArr, ANa7XE aNa7XE, ANa7XE aNa7XE2) {
        androidx.compose.runtime.internal.N1vNRFSd.MY3jR mY3jRRJCQt16 = androidx.compose.runtime.internal.XbU7b.eszJ2B0a().builder();
        for (HTDmd hTDmd : hTDmdArr) {
            XR9Xco xR9XcoAXYSYCVY = hTDmd.aXYSYCVY();
            Intrinsics.checkNotNull(xR9XcoAXYSYCVY, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            HUx1xD hUx1xD = (HUx1xD) xR9XcoAXYSYCVY;
            if (hTDmd.eszJ2B0a() || !eszJ2B0a(aNa7XE, hUx1xD)) {
                JmDWKvbs jmDWKvbs = (JmDWKvbs) aNa7XE2.get(hUx1xD);
                Intrinsics.checkNotNull(hTDmd, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                mY3jRRJCQt16.put(hUx1xD, hUx1xD.aXYSYCVY(hTDmd, jmDWKvbs));
            }
        }
        return mY3jRRJCQt16.build();
    }

    public static final boolean eszJ2B0a(ANa7XE aNa7XE, XR9Xco xR9Xco) {
        Intrinsics.checkNotNull(xR9Xco, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return aNa7XE.containsKey(xR9Xco);
    }

    public static /* synthetic */ ANa7XE zDWsfFRp(HTDmd[] hTDmdArr, ANa7XE aNa7XE, ANa7XE aNa7XE2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aNa7XE2 = androidx.compose.runtime.internal.XbU7b.eszJ2B0a();
        }
        return eLbhX59K(hTDmdArr, aNa7XE, aNa7XE2);
    }
}
