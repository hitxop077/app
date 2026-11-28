package p658vi;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public boolean zDWsfFRp;

    public W7Cnq5(String str, int i10, int i11, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z10;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY && this.eLbhX59K == w7Cnq5.eLbhX59K && this.zDWsfFRp == w7Cnq5.zDWsfFRp;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public final void ivfTYNl(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public String toString() {
        return "TotalBalanceData(totalBalance=" + this.eszJ2B0a + ", totalAccounts=" + this.aXYSYCVY + ", addedAccounts=" + this.eLbhX59K + ", totalBalChange=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
