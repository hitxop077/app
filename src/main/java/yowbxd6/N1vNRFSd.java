package yowbxd6;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static Class eLbhX59K;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final String aXYSYCVY = N1vNRFSd.class.getCanonicalName();

    public static final void eszJ2B0a() {
        zDWsfFRp("UnityFacebookSDKPlugin", "CaptureViewHierarchy", "");
    }

    public static final void zDWsfFRp(String str, String str2, String str3) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = eszJ2B0a.aXYSYCVY();
            }
            Class cls = eLbhX59K;
            if (cls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unityPlayer");
                throw null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls2 = eLbhX59K;
            if (cls2 != null) {
                method.invoke(cls2, str, str2, str3);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("unityPlayer");
                throw null;
            }
        } catch (Exception unused) {
        }
    }

    public final Class aXYSYCVY() throws ClassNotFoundException {
        Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
        Intrinsics.checkNotNullExpressionValue(cls, "forName(UNITY_PLAYER_CLASS)");
        return cls;
    }

    public static final void eLbhX59K(String str) {
        zDWsfFRp(pJAFbdR.WEDCsBSKTlJ, "OnReceiveMapping", str);
    }
}
