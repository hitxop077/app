package p521r1;

import com.google.zxing.Bv3FS;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends HicDZW {
    public final String eLbhX59K;
    public final String zDWsfFRp;

    public N1vNRFSd(MY3jR mY3jR, String str, String str2) {
        super(mY3jR);
        this.eLbhX59K = str2;
        this.zDWsfFRp = str;
    }

    @Override // p521r1.HicDZW
    public void oZ7qYn(StringBuilder sb2, int i10) {
        sb2.append('(');
        sb2.append(this.zDWsfFRp);
        sb2.append(i10 / 100000);
        sb2.append(')');
    }

    public final void qLLw0g(StringBuilder sb2, int i10) {
        int iOsx7Pl0E = aXYSYCVY().osx7Pl0E(i10, 16);
        if (iOsx7Pl0E == 38400) {
            return;
        }
        sb2.append('(');
        sb2.append(this.eLbhX59K);
        sb2.append(')');
        int i11 = iOsx7Pl0E % 32;
        int i12 = iOsx7Pl0E / 32;
        int i13 = (i12 % 12) + 1;
        int i14 = i12 / 12;
        if (i14 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i14);
        if (i13 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i13);
        if (i11 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i11);
    }

    @Override // p521r1.HicDZW
    public int rjljd6i(int i10) {
        return i10 % 100000;
    }

    @Override // p521r1.JQAVH
    public String zDWsfFRp() throws Bv3FS {
        if (eLbhX59K().uYRSwDm() != 84) {
            throw Bv3FS.getNotFoundInstance();
        }
        StringBuilder sb2 = new StringBuilder();
        osx7Pl0E(sb2, 8);
        zPJpxWz(sb2, 48, 20);
        qLLw0g(sb2, 68);
        return sb2.toString();
    }
}
