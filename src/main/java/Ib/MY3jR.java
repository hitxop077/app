package Ib;

import Z9.Ncz6mJ;
import android.os.Build;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p497q7.SFMiYa;
import vu.U080F;
import zu.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements AppProtecttInteractorContract.LocationPermissionCallBack {
    public static final void eszJ2B0a(MY3jR mY3jR) {
        try {
            if (N5ObrQe.trFkvRJ != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    LogUtil.INSTANCE.getClass();
                    return;
                }
                if (!N5ObrQe.rlMzNOjN.equals(SFMiYa.DEBIT_BANK) || Ncz6mJ.dUI84) {
                    return;
                }
                Rule rule = new Rule();
                rule.setRuleid(43);
                rule.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
                rule.setSkipTimeStamp(String.valueOf(System.currentTimeMillis()));
                rule.setPermissionStatus(N5ObrQe.rlMzNOjN);
                ArrayList dataHaveToSend = vu.MY3jR.eLbhX59K;
                dataHaveToSend.addAll(vu.MY3jR.osx7Pl0E());
                dataHaveToSend.add(rule);
                vu.MY3jR.zPJpxWz(dataHaveToSend);
                AL02fFI aL02fFI = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                aL02fFI.getClass();
                Intrinsics.checkNotNullParameter(dataHaveToSend, "dataHaveToSend");
                aL02fFI.ivfTYNl(dataHaveToSend, true);
                Ncz6mJ.dUI84 = true;
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "LocationPermission", e10.toString(), null, 4, null);
        }
    }

    @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.LocationPermissionCallBack
    public final void onDeny() {
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new AAnYcst(this, null), 2, null);
    }

    @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.LocationPermissionCallBack
    public final void onGranted() {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter("S", "status");
        Intrinsics.checkNotNullParameter("S", "<set-?>");
        N5ObrQe.rlMzNOjN = "S";
    }
}
