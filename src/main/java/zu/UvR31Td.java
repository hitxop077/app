package zu;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class UvR31Td implements BgOcqi {
    public final /* synthetic */ List aXYSYCVY;
    public final /* synthetic */ Gb.VI3TfJlk eLbhX59K;
    public final /* synthetic */ AL02fFI eszJ2B0a;
    public final /* synthetic */ Rule zDWsfFRp;

    public UvR31Td(AL02fFI aL02fFI, List list, Gb.VI3TfJlk vI3TfJlk, Rule rule) {
        this.eszJ2B0a = aL02fFI;
        this.aXYSYCVY = list;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = rule;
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
        List installedApps = this.aXYSYCVY;
        Gb.VI3TfJlk appScanUseCase = this.eLbhX59K;
        Rule rule = this.zDWsfFRp;
        Intrinsics.checkNotNullParameter(installedApps, "installedApps");
        Intrinsics.checkNotNullParameter(appScanUseCase, "appScanUseCase");
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ItX6BnZf(installedApps, aL02fFI, appScanUseCase, rule, null), 2, null);
    }
}
