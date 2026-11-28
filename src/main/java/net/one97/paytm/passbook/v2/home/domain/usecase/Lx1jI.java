package net.one97.paytm.passbook.v2.home.domain.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public final MY3jR aXYSYCVY;
    public final VVpVRy eLbhX59K;
    public final JQAVH eszJ2B0a;
    public final RFQ3AA8 ivfTYNl;
    public final net.one97.paytm.passbook.v2.util.RFQ3AA8 zDWsfFRp;

    public Lx1jI(JQAVH passbookAccountUseCase, MY3jR accountFallbackUseCase, VVpVRy sendPulseUseCase, net.one97.paytm.passbook.v2.util.RFQ3AA8 contextUseCase, RFQ3AA8 audioDownloadUseCase) {
        Intrinsics.checkNotNullParameter(passbookAccountUseCase, "passbookAccountUseCase");
        Intrinsics.checkNotNullParameter(accountFallbackUseCase, "accountFallbackUseCase");
        Intrinsics.checkNotNullParameter(sendPulseUseCase, "sendPulseUseCase");
        Intrinsics.checkNotNullParameter(contextUseCase, "contextUseCase");
        Intrinsics.checkNotNullParameter(audioDownloadUseCase, "audioDownloadUseCase");
        this.eszJ2B0a = passbookAccountUseCase;
        this.aXYSYCVY = accountFallbackUseCase;
        this.eLbhX59K = sendPulseUseCase;
        this.zDWsfFRp = contextUseCase;
        this.ivfTYNl = audioDownloadUseCase;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final net.one97.paytm.passbook.v2.util.RFQ3AA8 eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lx1jI.ivfTYNl);
    }

    public final MY3jR eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final VVpVRy ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "PassbookAccountUseCaseCollection(passbookAccountUseCase=" + this.eszJ2B0a + ", accountFallbackUseCase=" + this.aXYSYCVY + ", sendPulseUseCase=" + this.eLbhX59K + ", contextUseCase=" + this.zDWsfFRp + ", audioDownloadUseCase=" + this.ivfTYNl + ")";
    }

    public final JQAVH zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
