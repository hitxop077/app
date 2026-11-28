package Y2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class PGzD6265 {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public PGzD6265(String noteTitle, String ctaLbl, boolean z10, String str) {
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
        if (!(obj instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, pGzD6265.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, pGzD6265.aXYSYCVY) && this.eLbhX59K == pGzD6265.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, pGzD6265.zDWsfFRp);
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
        return "ShowMapperInviteUserNote(noteTitle=" + this.eszJ2B0a + ", ctaLbl=" + this.aXYSYCVY + ", ctaVisibility=" + this.eLbhX59K + ", whatsappMessage=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
