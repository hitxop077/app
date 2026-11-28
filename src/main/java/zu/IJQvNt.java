package zu;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class IJQvNt implements BgOcqi {
    public final /* synthetic */ List aXYSYCVY;
    public final /* synthetic */ AL02fFI eszJ2B0a;

    public IJQvNt(AL02fFI aL02fFI, List list) {
        this.eszJ2B0a = aL02fFI;
        this.aXYSYCVY = list;
    }

    @Override // zu.BgOcqi
    public final void aXYSYCVY(int i10, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtil logUtil = LogUtil.INSTANCE;
        String str = this.eszJ2B0a.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        LogUtil.error$default(logUtil, str, "callSkipAlertApi onTokenFailed Error:-" + error, null, 4, null);
    }

    @Override // zu.BgOcqi
    public final void eszJ2B0a() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FtRxP0tp(this.aXYSYCVY, null, this.eszJ2B0a), 2, null);
    }
}
