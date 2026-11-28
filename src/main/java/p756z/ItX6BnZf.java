package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf extends EY5bX.AAnYcst {
    public final String aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final String rjljd6i;
    public final long zDWsfFRp;

    public ItX6BnZf(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.eszJ2B0a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.aXYSYCVY = str;
        this.eLbhX59K = i11;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.osx7Pl0E = z10;
        this.dUI84 = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.oZ7qYn = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.rjljd6i = str3;
    }

    @Override // z.EY5bX.AAnYcst
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.EY5bX.AAnYcst
    public String dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EY5bX.AAnYcst) {
            EY5bX.AAnYcst aAnYcst = (EY5bX.AAnYcst) obj;
            if (this.eszJ2B0a == aAnYcst.eszJ2B0a() && this.aXYSYCVY.equals(aAnYcst.dUI84()) && this.eLbhX59K == aAnYcst.aXYSYCVY() && this.zDWsfFRp == aAnYcst.zPJpxWz() && this.ivfTYNl == aAnYcst.zDWsfFRp() && this.osx7Pl0E == aAnYcst.ivfTYNl() && this.dUI84 == aAnYcst.rjljd6i() && this.oZ7qYn.equals(aAnYcst.osx7Pl0E()) && this.rjljd6i.equals(aAnYcst.oZ7qYn())) {
                return true;
            }
        }
        return false;
    }

    @Override // z.EY5bX.AAnYcst
    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = (((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K) * 1000003;
        long j10 = this.zDWsfFRp;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.ivfTYNl;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.osx7Pl0E ? 1231 : 1237)) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn.hashCode()) * 1000003) ^ this.rjljd6i.hashCode();
    }

    @Override // z.EY5bX.AAnYcst
    public boolean ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // z.EY5bX.AAnYcst
    public String oZ7qYn() {
        return this.rjljd6i;
    }

    @Override // z.EY5bX.AAnYcst
    public String osx7Pl0E() {
        return this.oZ7qYn;
    }

    @Override // z.EY5bX.AAnYcst
    public int rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "DeviceData{arch=" + this.eszJ2B0a + ", model=" + this.aXYSYCVY + ", availableProcessors=" + this.eLbhX59K + ", totalRam=" + this.zDWsfFRp + ", diskSpace=" + this.ivfTYNl + ", isEmulator=" + this.osx7Pl0E + ", state=" + this.dUI84 + ", manufacturer=" + this.oZ7qYn + ", modelClass=" + this.rjljd6i + "}";
    }

    @Override // z.EY5bX.AAnYcst
    public long zDWsfFRp() {
        return this.ivfTYNl;
    }

    @Override // z.EY5bX.AAnYcst
    public long zPJpxWz() {
        return this.zDWsfFRp;
    }
}
