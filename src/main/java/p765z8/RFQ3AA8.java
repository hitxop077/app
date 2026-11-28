package p765z8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final String zDWsfFRp;

    public RFQ3AA8(String workflowId, String workflowStep, String vmn, String ssId, String verificationCode, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(workflowId, "workflowId");
        Intrinsics.checkNotNullParameter(workflowStep, "workflowStep");
        Intrinsics.checkNotNullParameter(vmn, "vmn");
        Intrinsics.checkNotNullParameter(ssId, "ssId");
        Intrinsics.checkNotNullParameter(verificationCode, "verificationCode");
        this.eszJ2B0a = workflowId;
        this.aXYSYCVY = workflowStep;
        this.eLbhX59K = vmn;
        this.zDWsfFRp = ssId;
        this.ivfTYNl = verificationCode;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
        this.oZ7qYn = z12;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final boolean dUI84() {
        return this.oZ7qYn;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && this.osx7Pl0E == rfq3aa8.osx7Pl0E && this.dUI84 == rfq3aa8.dUI84 && this.oZ7qYn == rfq3aa8.oZ7qYn;
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean oZ7qYn() {
        return this.dUI84;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "DeBExecuteRequestData(workflowId=" + this.eszJ2B0a + ", workflowStep=" + this.aXYSYCVY + ", vmn=" + this.eLbhX59K + ", ssId=" + this.zDWsfFRp + ", verificationCode=" + this.ivfTYNl + ", isIntervene=" + this.osx7Pl0E + ", isSmsSentCheck=" + this.dUI84 + ", isOutboxChecked=" + this.oZ7qYn + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
