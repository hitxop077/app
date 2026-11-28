package zu;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.SignalDto;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class C7hy1o implements BgOcqi {
    public final /* synthetic */ SignalDto aXYSYCVY;
    public final /* synthetic */ AL02fFI eszJ2B0a;

    public C7hy1o(AL02fFI aL02fFI, SignalDto signalDto) {
        this.eszJ2B0a = aL02fFI;
        this.aXYSYCVY = signalDto;
    }

    @Override // zu.BgOcqi
    public final void aXYSYCVY(int i10, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(this.eszJ2B0a.aXYSYCVY, "access$getTAG$p(...)");
        logUtil.getClass();
    }

    @Override // zu.BgOcqi
    public final void eszJ2B0a() {
        AL02fFI aL02fFI = this.eszJ2B0a;
        SignalDto signalDto = this.aXYSYCVY;
        Intrinsics.checkNotNullParameter(signalDto, "signalDto");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new UjGBKKw(signalDto, aL02fFI, null), 2, null);
    }
}
