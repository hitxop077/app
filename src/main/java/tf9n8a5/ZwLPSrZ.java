package tf9n8a5;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZwLPSrZ implements androidx.lifecycle.N1vNRFSd {
    public static boolean gmzPK;
    public static final ZwLPSrZ njNibPNp = new ZwLPSrZ();
    public static Boolean vo5p9AUA;
    public static Bu.Qq2TyU2J zYD7SXW6;

    @Override // androidx.lifecycle.N1vNRFSd
    public final void onStart(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!gmzPK) {
            gmzPK = true;
            Bu.Qq2TyU2J qq2TyU2J = zYD7SXW6;
            if (qq2TyU2J != null) {
                qq2TyU2J.eszJ2B0a();
            }
        }
        if (Intrinsics.areEqual(vo5p9AUA, Boolean.TRUE)) {
            vo5p9AUA = Boolean.FALSE;
            Bu.Qq2TyU2J qq2TyU2J2 = zYD7SXW6;
            if (qq2TyU2J2 != null) {
                LogUtil logUtil = LogUtil.INSTANCE;
                qq2TyU2J2.eszJ2B0a.getClass();
                logUtil.getClass();
                O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
                O4Wup9pT.eLbhX59K = null;
                N5ObrQe.xgRk6.set(true);
                kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
                O5Z56VT6.osx7Pl0E(XVd5q.ihueSqAL);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Bu.ItX6BnZf(qq2TyU2J2.eszJ2B0a, null), 2, null);
                N5ObrQe.y6h7upOh = true;
            }
        }
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public final void onStop(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        vo5p9AUA = Boolean.TRUE;
        Bu.Qq2TyU2J qq2TyU2J = zYD7SXW6;
        if (qq2TyU2J != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            qq2TyU2J.eszJ2B0a.getClass();
            logUtil.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Bu.IMpOqqn(qq2TyU2J.eszJ2B0a, null), 2, null);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            N5ObrQe.y6h7upOh = false;
        }
    }
}
