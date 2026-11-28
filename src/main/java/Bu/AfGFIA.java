package Bu;

import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AfGFIA extends TimerTask {
    public final /* synthetic */ N5ObrQe njNibPNp;
    public final /* synthetic */ long vo5p9AUA;

    public AfGFIA(N5ObrQe n5ObrQe, long j10) {
        this.njNibPNp = n5ObrQe;
        this.vo5p9AUA = j10;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            this.njNibPNp.getClass();
            logUtil.getClass();
            if (N5ObrQe.zEOlKnWY || N5ObrQe.w0jNEBUB) {
                return;
            }
            N5ObrQe n5ObrQe = this.njNibPNp;
            String info = "DoAffirmation Not happen in " + this.vo5p9AUA;
            n5ObrQe.getClass();
            Intrinsics.checkNotNullParameter(info, "info");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new O0DWnU(info, n5ObrQe, null), 2, null);
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            this.njNibPNp.getClass();
            logUtil2.error("AppProtecttInteractor", String.valueOf(e10), e10);
        }
    }
}
