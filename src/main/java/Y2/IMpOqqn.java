package Y2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class IMpOqqn {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    public IMpOqqn(String mid, String noteTitle, String ctaLbl, boolean z10) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(noteTitle, "noteTitle");
        Intrinsics.checkNotNullParameter(ctaLbl, "ctaLbl");
        this.eszJ2B0a = mid;
        this.aXYSYCVY = noteTitle;
        this.eLbhX59K = ctaLbl;
        this.zDWsfFRp = z10;
    }

    public final boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMpOqqn)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, iMpOqqn.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, iMpOqqn.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, iMpOqqn.eLbhX59K) && this.zDWsfFRp == iMpOqqn.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "ShowGoToBusinessAcNote(mid=" + this.eszJ2B0a + ", noteTitle=" + this.aXYSYCVY + ", ctaLbl=" + this.eLbhX59K + ", ctaVisibility=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
