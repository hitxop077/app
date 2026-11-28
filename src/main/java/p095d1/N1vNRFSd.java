package p095d1;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public int aXYSYCVY;
    public Integer dUI84;
    public final String eLbhX59K;
    public final byte[] eszJ2B0a;
    public final String ivfTYNl;
    public Object oZ7qYn;
    public Integer osx7Pl0E;
    public final int rjljd6i;
    public final List zDWsfFRp;
    public final int zPJpxWz;

    public N1vNRFSd(byte[] bArr, String str, List list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public int dUI84() {
        return this.zPJpxWz;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public List eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public byte[] ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String oZ7qYn() {
        return this.eLbhX59K;
    }

    public int osx7Pl0E() {
        return this.rjljd6i;
    }

    public void q1ORKN(int i10) {
        this.aXYSYCVY = i10;
    }

    public void qLLw0g(Integer num) {
        this.osx7Pl0E = num;
    }

    public boolean rjljd6i() {
        return this.rjljd6i >= 0 && this.zPJpxWz >= 0;
    }

    public void uTIfLNK0(Object obj) {
        this.oZ7qYn = obj;
    }

    public Object zDWsfFRp() {
        return this.oZ7qYn;
    }

    public void zPJpxWz(Integer num) {
        this.dUI84 = num;
    }

    public N1vNRFSd(byte[] bArr, String str, List list, String str2, int i10, int i11) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = bArr == null ? 0 : bArr.length * 8;
        this.eLbhX59K = str;
        this.zDWsfFRp = list;
        this.ivfTYNl = str2;
        this.rjljd6i = i11;
        this.zPJpxWz = i10;
    }
}
