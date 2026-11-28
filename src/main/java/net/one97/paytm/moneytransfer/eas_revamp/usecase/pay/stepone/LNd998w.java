package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone;

import java.util.NavigableMap;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import p199gf.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final RFQ3AA8 aXYSYCVY;
    public final N1vNRFSd eszJ2B0a;

    public LNd998w(N1vNRFSd validateAmountUseCase, RFQ3AA8 newUserOnboardingUseCase) {
        Intrinsics.checkNotNullParameter(validateAmountUseCase, "validateAmountUseCase");
        Intrinsics.checkNotNullParameter(newUserOnboardingUseCase, "newUserOnboardingUseCase");
        this.eszJ2B0a = validateAmountUseCase;
        this.aXYSYCVY = newUserOnboardingUseCase;
    }

    public final VI3TfJlk eszJ2B0a(String str, String str2, double d10, double d11, double d12, boolean z10, boolean z11, boolean z12, double d13, String str3, NavigableMap suffixes, boolean z13) {
        Intrinsics.checkNotNullParameter(suffixes, "suffixes");
        Fe.AAnYcst.eszJ2B0a.aXYSYCVY("ProceedToInstruments", "proceed_to_instruments_invoked", TuplesKt.to("amount", Double.valueOf(d10)), TuplesKt.to("preSelectionType", str), TuplesKt.to("isDeeplink", Boolean.valueOf(z10)));
        return this.aXYSYCVY.eszJ2B0a(str) ? VI3TfJlk.Bv3FS.eszJ2B0a : this.eszJ2B0a.aXYSYCVY(1, str2, d10, d11, d12, z10, z11, z12, d13, str3, suffixes, z13);
    }
}
