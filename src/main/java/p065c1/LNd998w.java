package p065c1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends Gyx10a {
    public final String[] aXYSYCVY;
    public final String[] dUI84;
    public final String[] eLbhX59K;
    public final String[] ivfTYNl;
    public final String[] mTWLV;
    public final String[] oZ7qYn;
    public final String[] osx7Pl0E;
    public final String[] q1ORKN;
    public final String[] qLLw0g;
    public final String[] rJCQt16;
    public final String rjljd6i;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final String yxejkub;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public LNd998w(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(NUIvmoc.ADDRESSBOOK);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        }
        if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        }
        if (strArr7 != null && strArr8 != null && strArr7.length != strArr8.length) {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
        this.aXYSYCVY = strArr;
        this.eLbhX59K = strArr2;
        this.zDWsfFRp = str;
        this.ivfTYNl = strArr3;
        this.osx7Pl0E = strArr4;
        this.dUI84 = strArr5;
        this.oZ7qYn = strArr6;
        this.rjljd6i = str2;
        this.zPJpxWz = str3;
        this.qLLw0g = strArr7;
        this.q1ORKN = strArr8;
        this.uTIfLNK0 = str4;
        this.uYRSwDm = str5;
        this.yxejkub = str6;
        this.mTWLV = strArr9;
        this.rJCQt16 = strArr10;
    }

    public String dUI84() {
        return this.uYRSwDm;
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(100);
        Gyx10a.zDWsfFRp(this.aXYSYCVY, sb2);
        Gyx10a.zDWsfFRp(this.eLbhX59K, sb2);
        Gyx10a.eLbhX59K(this.zDWsfFRp, sb2);
        Gyx10a.eLbhX59K(this.yxejkub, sb2);
        Gyx10a.eLbhX59K(this.uTIfLNK0, sb2);
        Gyx10a.zDWsfFRp(this.qLLw0g, sb2);
        Gyx10a.zDWsfFRp(this.ivfTYNl, sb2);
        Gyx10a.zDWsfFRp(this.dUI84, sb2);
        Gyx10a.eLbhX59K(this.rjljd6i, sb2);
        Gyx10a.zDWsfFRp(this.mTWLV, sb2);
        Gyx10a.eLbhX59K(this.uYRSwDm, sb2);
        Gyx10a.zDWsfFRp(this.rJCQt16, sb2);
        Gyx10a.eLbhX59K(this.zPJpxWz, sb2);
        return sb2.toString();
    }

    public String[] ivfTYNl() {
        return this.q1ORKN;
    }

    public String jAM6dcNA() {
        return this.zDWsfFRp;
    }

    public String[] mTWLV() {
        return this.ivfTYNl;
    }

    public String[] oZ7qYn() {
        return this.oZ7qYn;
    }

    public String[] osx7Pl0E() {
        return this.qLLw0g;
    }

    public String[] oyaOvpOs() {
        return this.mTWLV;
    }

    public String[] q1ORKN() {
        return this.aXYSYCVY;
    }

    public String qLLw0g() {
        return this.rjljd6i;
    }

    public String[] rJCQt16() {
        return this.osx7Pl0E;
    }

    public String[] rjljd6i() {
        return this.dUI84;
    }

    public String rtsRj() {
        return this.yxejkub;
    }

    public String[] uTIfLNK0() {
        return this.eLbhX59K;
    }

    public String uYRSwDm() {
        return this.zPJpxWz;
    }

    public String yxejkub() {
        return this.uTIfLNK0;
    }

    public String[] zPJpxWz() {
        return this.rJCQt16;
    }
}
