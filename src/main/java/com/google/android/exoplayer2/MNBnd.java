package com.google.android.exoplayer2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MNBnd {
    public final long aXYSYCVY;
    public final boolean dUI84;
    public final long eLbhX59K;
    public final muq3905x.IMpOqqn.AAnYcst eszJ2B0a;
    public final long ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean rjljd6i;
    public final long zDWsfFRp;

    public MNBnd(muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        t3jmd7k.MY3jR.eszJ2B0a(!z13 || z11);
        t3jmd7k.MY3jR.eszJ2B0a(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        t3jmd7k.MY3jR.eszJ2B0a(z14);
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = j12;
        this.ivfTYNl = j13;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
        this.oZ7qYn = z12;
        this.rjljd6i = z13;
    }

    public MNBnd aXYSYCVY(long j10) {
        return j10 == this.aXYSYCVY ? this : new MNBnd(this.eszJ2B0a, j10, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MNBnd.class == obj.getClass()) {
            MNBnd mNBnd = (MNBnd) obj;
            if (this.aXYSYCVY == mNBnd.aXYSYCVY && this.eLbhX59K == mNBnd.eLbhX59K && this.zDWsfFRp == mNBnd.zDWsfFRp && this.ivfTYNl == mNBnd.ivfTYNl && this.osx7Pl0E == mNBnd.osx7Pl0E && this.dUI84 == mNBnd.dUI84 && this.oZ7qYn == mNBnd.oZ7qYn && this.rjljd6i == mNBnd.rjljd6i && t3jmd7k.YcaGN.eLbhX59K(this.eszJ2B0a, mNBnd.eszJ2B0a)) {
                return true;
            }
        }
        return false;
    }

    public MNBnd eszJ2B0a(long j10) {
        return j10 == this.eLbhX59K ? this : new MNBnd(this.eszJ2B0a, this.aXYSYCVY, j10, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.eszJ2B0a.hashCode()) * 31) + ((int) this.aXYSYCVY)) * 31) + ((int) this.eLbhX59K)) * 31) + ((int) this.zDWsfFRp)) * 31) + ((int) this.ivfTYNl)) * 31) + (this.osx7Pl0E ? 1 : 0)) * 31) + (this.dUI84 ? 1 : 0)) * 31) + (this.oZ7qYn ? 1 : 0)) * 31) + (this.rjljd6i ? 1 : 0);
    }
}
