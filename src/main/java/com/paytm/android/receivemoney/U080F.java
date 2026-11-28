package com.paytm.android.receivemoney;

import E4.ReceiveMoneyTooltipConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F implements SFMiYa {
    public final K3.MY3jR aXYSYCVY;
    public final ReceiveMoneyTooltipConfig eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        U080F eszJ2B0a(ReceiveMoneyTooltipConfig receiveMoneyTooltipConfig);
    }

    public U080F(ReceiveMoneyTooltipConfig config, K3.MY3jR prefs) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.eszJ2B0a = config;
        this.aXYSYCVY = prefs;
    }

    @Override // com.paytm.android.receivemoney.SFMiYa
    public boolean invoke() {
        if (this.eszJ2B0a.getEnabled() == null || !this.eszJ2B0a.getEnabled().booleanValue() || this.eszJ2B0a.getNudgeInterval() == null || this.eszJ2B0a.getAutoDismissDuration() == null) {
            return false;
        }
        Long lSMxPLer = this.aXYSYCVY.sMxPLer();
        if (lSMxPLer != null) {
            return System.currentTimeMillis() - lSMxPLer.longValue() >= (this.eszJ2B0a.getNudgeInterval().longValue() * ((long) 60)) * ((long) 1000);
        }
        return true;
    }
}
