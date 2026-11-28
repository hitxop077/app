package p249i3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final GU39Hcg zDWsfFRp;

    public W7Cnq5(RFQ3AA8 chatType, boolean z10, boolean z11, GU39Hcg vpaFlavor) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(vpaFlavor, "vpaFlavor");
        this.eszJ2B0a = chatType;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = vpaFlavor;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && this.aXYSYCVY == w7Cnq5.aXYSYCVY && this.eLbhX59K == w7Cnq5.eLbhX59K && this.zDWsfFRp == w7Cnq5.zDWsfFRp;
    }

    public final RFQ3AA8 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "MaskingInput(chatType=" + this.eszJ2B0a + ", saved=" + this.aXYSYCVY + ", entered=" + this.eLbhX59K + ", vpaFlavor=" + this.zDWsfFRp + ")";
    }

    public final GU39Hcg zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
