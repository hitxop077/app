package zu;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 implements BgOcqi {
    public final /* synthetic */ String aXYSYCVY;
    public final /* synthetic */ AL02fFI eszJ2B0a;

    public W7Cnq5(AL02fFI aL02fFI, String str) {
        this.eszJ2B0a = aL02fFI;
        this.aXYSYCVY = str;
    }

    @Override // zu.BgOcqi
    public final void aXYSYCVY(int i10, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtil logUtil = LogUtil.INSTANCE;
        String str = this.eszJ2B0a.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        LogUtil.error$default(logUtil, str, error, null, 4, null);
    }

    @Override // zu.BgOcqi
    public final void eszJ2B0a() {
        this.eszJ2B0a.eLbhX59K(this.aXYSYCVY);
    }
}
