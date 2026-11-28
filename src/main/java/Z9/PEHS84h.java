package Z9;

import com.google.android.play.core.integrity.IntegrityTokenResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PEHS84h extends Lambda implements Function1 {
    public static final PEHS84h ihueSqAL = new PEHS84h();

    public PEHS84h() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        IntegrityTokenResponse integrityTokenResponse1 = (IntegrityTokenResponse) obj;
        Intrinsics.checkNotNullParameter(integrityTokenResponse1, "integrityTokenResponse1");
        try {
            String strEszJ2B0a = integrityTokenResponse1.eszJ2B0a();
            ANa7XE.bsO5Vo = false;
            zu.AL02fFI aL02fFI = N5ObrQe.hVQe;
            if (aL02fFI != null) {
                Intrinsics.checkNotNull(strEszJ2B0a);
                aL02fFI.eLbhX59K(strEszJ2B0a);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
