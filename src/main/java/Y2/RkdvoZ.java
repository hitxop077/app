package Y2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public RkdvoZ(String noteTitle, String ctaLbl, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(noteTitle, "noteTitle");
        Intrinsics.checkNotNullParameter(ctaLbl, "ctaLbl");
        this.eszJ2B0a = noteTitle;
        this.aXYSYCVY = ctaLbl;
        this.eLbhX59K = z10;
        this.zDWsfFRp = str;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rkdvoZ.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rkdvoZ.aXYSYCVY) && this.eLbhX59K == rkdvoZ.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rkdvoZ.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        String str = this.zDWsfFRp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ShowDormantUserNote(noteTitle=" + this.eszJ2B0a + ", ctaLbl=" + this.aXYSYCVY + ", ctaVisibility=" + this.eLbhX59K + ", receiverMobileNumber=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
