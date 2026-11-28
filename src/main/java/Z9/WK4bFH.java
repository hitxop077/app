package Z9;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class WK4bFH {
    public static void aXYSYCVY(int i10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(MwFCYRl.zDWsfFRp, null, null, new H6jfjr(i10, null), 3, null);
        try {
            AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
            if (eventNotified != null) {
                eventNotified.initEvents(i10);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DataHelper", e10.toString(), null, 4, null);
        }
    }

    public static MwFCYRl eszJ2B0a() {
        if (MwFCYRl.eLbhX59K == null) {
            MwFCYRl.eLbhX59K = new MwFCYRl();
        }
        MwFCYRl mwFCYRl = MwFCYRl.eLbhX59K;
        Intrinsics.checkNotNull(mwFCYRl);
        return mwFCYRl;
    }
}
