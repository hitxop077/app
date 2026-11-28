package p550s0;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public final N1vNRFSd eszJ2B0a;
    public final int ivfTYNl;
    public final ArrayList aXYSYCVY = new ArrayList();
    public final HashMap eLbhX59K = new HashMap();
    public final HashMap zDWsfFRp = new HashMap();
    public boolean osx7Pl0E = false;
    public Comparator dUI84 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public final double eLbhX59K = Double.MIN_VALUE;
        public final int eszJ2B0a;
        public int ivfTYNl;
        public long zDWsfFRp;

        public AAnYcst(int i10, int i11, int i12, long j10) {
            this.ivfTYNl = i10;
            this.eszJ2B0a = i11;
            this.aXYSYCVY = i12;
            this.zDWsfFRp = j10;
        }

        public static int oZ7qYn(int i10, int i11, long j10, int i12, int i13) {
            if (p550s0.AAnYcst.rjljd6i(i10)) {
                return i11;
            }
            for (int i14 = 1; i14 <= 32; i14 *= 2) {
                int iQLLw0g = RFQ3AA8.qLLw0g(((long) ((zPJpxWz(i12, i14) + i12) + (i13 * i14))) - j10);
                if ((1 << iQLLw0g) == i14) {
                    return iQLLw0g;
                }
            }
            return 3;
        }

        public static AAnYcst osx7Pl0E(int i10, int i11, int i12, int i13) {
            return new AAnYcst(i10, i12, i13, i11);
        }

        public static byte rjljd6i(int i10, int i11) {
            return (byte) (i10 | (i11 << 2));
        }

        public static int zPJpxWz(int i10, int i11) {
            return ((~i10) + 1) & (i11 - 1);
        }

        public final int dUI84(int i10, int i11) {
            return oZ7qYn(this.eszJ2B0a, this.aXYSYCVY, this.zDWsfFRp, i10, i11);
        }

        public final byte q1ORKN(int i10) {
            return rjljd6i(uTIfLNK0(i10), this.eszJ2B0a);
        }

        public final byte qLLw0g() {
            return q1ORKN(0);
        }

        public final int uTIfLNK0(int i10) {
            return p550s0.AAnYcst.rjljd6i(this.eszJ2B0a) ? Math.max(this.aXYSYCVY, i10) : this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        public MY3jR() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
            byte b10;
            byte b11;
            int i10 = aAnYcst.ivfTYNl;
            int i11 = aAnYcst2.ivfTYNl;
            do {
                b10 = RFQ3AA8.this.eszJ2B0a.get(i10);
                b11 = RFQ3AA8.this.eszJ2B0a.get(i11);
                if (b10 == 0) {
                    return b10 - b11;
                }
                i10++;
                i11++;
            } while (b10 == b11);
            return b10 - b11;
        }
    }

    public RFQ3AA8(N1vNRFSd n1vNRFSd, int i10) {
        this.eszJ2B0a = n1vNRFSd;
        this.ivfTYNl = i10;
    }

    public static int qLLw0g(long j10) {
        if (j10 <= s0.AAnYcst.JQAVH.eszJ2B0a((byte) -1)) {
            return 0;
        }
        if (j10 <= s0.AAnYcst.JQAVH.eLbhX59K((short) -1)) {
            return 1;
        }
        return j10 <= s0.AAnYcst.JQAVH.aXYSYCVY(-1) ? 2 : 3;
    }

    public final int aXYSYCVY(int i10) {
        int i11 = 1 << i10;
        int iZPJpxWz = AAnYcst.zPJpxWz(this.eszJ2B0a.eLbhX59K(), i11);
        while (true) {
            int i12 = iZPJpxWz - 1;
            if (iZPJpxWz == 0) {
                return i11;
            }
            this.eszJ2B0a.ivfTYNl((byte) 0);
            iZPJpxWz = i12;
        }
    }

    public N1vNRFSd dUI84() {
        return this.eszJ2B0a;
    }

    public final AAnYcst eLbhX59K(int i10, int i11) {
        long j10 = i11;
        int iMax = Math.max(0, qLLw0g(j10));
        int i12 = i10;
        while (i12 < this.aXYSYCVY.size()) {
            int i13 = i12 + 1;
            iMax = Math.max(iMax, AAnYcst.oZ7qYn(4, 0, ((AAnYcst) this.aXYSYCVY.get(i12)).ivfTYNl, this.eszJ2B0a.eLbhX59K(), i13));
            i12 = i13;
        }
        int iAXYSYCVY = aXYSYCVY(iMax);
        yxejkub(j10, iAXYSYCVY);
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        while (i10 < this.aXYSYCVY.size()) {
            int i14 = ((AAnYcst) this.aXYSYCVY.get(i10)).ivfTYNl;
            mTWLV(((AAnYcst) this.aXYSYCVY.get(i10)).ivfTYNl, iAXYSYCVY);
            i10++;
        }
        return new AAnYcst(-1, p550s0.AAnYcst.mTWLV(4, 0), iMax, iELbhX59K);
    }

    public int ivfTYNl(String str, int i10) {
        int iOZ7qYn = oZ7qYn(str);
        ArrayList arrayList = this.aXYSYCVY;
        Collections.sort(arrayList.subList(i10, arrayList.size()), this.dUI84);
        AAnYcst aAnYcstZDWsfFRp = zDWsfFRp(iOZ7qYn, i10, this.aXYSYCVY.size() - i10, false, false, eLbhX59K(i10, this.aXYSYCVY.size() - i10));
        while (this.aXYSYCVY.size() > i10) {
            ArrayList arrayList2 = this.aXYSYCVY;
            arrayList2.remove(arrayList2.size() - 1);
        }
        this.aXYSYCVY.add(aAnYcstZDWsfFRp);
        return (int) aAnYcstZDWsfFRp.zDWsfFRp;
    }

    public final void mTWLV(long j10, int i10) {
        yxejkub((int) (((long) this.eszJ2B0a.eLbhX59K()) - j10), i10);
    }

    public final int oZ7qYn(String str) {
        if (str == null) {
            return -1;
        }
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        if ((this.ivfTYNl & 1) == 0) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.eszJ2B0a.qLLw0g(bytes, 0, bytes.length);
            this.eszJ2B0a.ivfTYNl((byte) 0);
            this.eLbhX59K.put(str, Integer.valueOf(iELbhX59K));
            return iELbhX59K;
        }
        Integer num = (Integer) this.eLbhX59K.get(str);
        if (num != null) {
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        this.eszJ2B0a.qLLw0g(bytes2, 0, bytes2.length);
        this.eszJ2B0a.ivfTYNl((byte) 0);
        this.eLbhX59K.put(str, Integer.valueOf(iELbhX59K));
        return iELbhX59K;
    }

    public ByteBuffer osx7Pl0E() {
        int iAXYSYCVY = aXYSYCVY(((AAnYcst) this.aXYSYCVY.get(0)).dUI84(this.eszJ2B0a.eLbhX59K(), 0));
        q1ORKN((AAnYcst) this.aXYSYCVY.get(0), iAXYSYCVY);
        this.eszJ2B0a.ivfTYNl(((AAnYcst) this.aXYSYCVY.get(0)).qLLw0g());
        this.eszJ2B0a.ivfTYNl((byte) iAXYSYCVY);
        this.osx7Pl0E = true;
        return ByteBuffer.wrap(this.eszJ2B0a.aXYSYCVY(), 0, this.eszJ2B0a.eLbhX59K());
    }

    public final void q1ORKN(AAnYcst aAnYcst, int i10) {
        int i11 = aAnYcst.eszJ2B0a;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                uYRSwDm(aAnYcst.eLbhX59K, i10);
                return;
            } else if (i11 != 26) {
                mTWLV(aAnYcst.zDWsfFRp, i10);
                return;
            }
        }
        yxejkub(aAnYcst.zDWsfFRp, i10);
    }

    public final AAnYcst rJCQt16(int i10, String str) {
        return uTIfLNK0(i10, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    public int rjljd6i(String str, String str2) {
        int iOZ7qYn = oZ7qYn(str);
        if ((this.ivfTYNl & 2) == 0) {
            AAnYcst aAnYcstRJCQt16 = rJCQt16(iOZ7qYn, str2);
            this.aXYSYCVY.add(aAnYcstRJCQt16);
            return (int) aAnYcstRJCQt16.zDWsfFRp;
        }
        Integer num = (Integer) this.zDWsfFRp.get(str2);
        if (num != null) {
            this.aXYSYCVY.add(AAnYcst.osx7Pl0E(iOZ7qYn, num.intValue(), 5, qLLw0g(str2.length())));
            return num.intValue();
        }
        AAnYcst aAnYcstRJCQt17 = rJCQt16(iOZ7qYn, str2);
        this.zDWsfFRp.put(str2, Integer.valueOf((int) aAnYcstRJCQt17.zDWsfFRp));
        this.aXYSYCVY.add(aAnYcstRJCQt17);
        return (int) aAnYcstRJCQt17.zDWsfFRp;
    }

    public final AAnYcst uTIfLNK0(int i10, byte[] bArr, int i11, boolean z10) {
        int iQLLw0g = qLLw0g(bArr.length);
        yxejkub(bArr.length, aXYSYCVY(iQLLw0g));
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        this.eszJ2B0a.qLLw0g(bArr, 0, bArr.length);
        if (z10) {
            this.eszJ2B0a.ivfTYNl((byte) 0);
        }
        return AAnYcst.osx7Pl0E(i10, iELbhX59K, i11, iQLLw0g);
    }

    public final void uYRSwDm(double d10, int i10) {
        if (i10 == 4) {
            this.eszJ2B0a.zDWsfFRp((float) d10);
        } else if (i10 == 8) {
            this.eszJ2B0a.oZ7qYn(d10);
        }
    }

    public final void yxejkub(long j10, int i10) {
        if (i10 == 1) {
            this.eszJ2B0a.ivfTYNl((byte) j10);
            return;
        }
        if (i10 == 2) {
            this.eszJ2B0a.zPJpxWz((short) j10);
        } else if (i10 == 4) {
            this.eszJ2B0a.osx7Pl0E((int) j10);
        } else {
            if (i10 != 8) {
                return;
            }
            this.eszJ2B0a.dUI84(j10);
        }
    }

    public final AAnYcst zDWsfFRp(int i10, int i11, int i12, boolean z10, boolean z11, AAnYcst aAnYcst) {
        int i13;
        int iMTWLV;
        if (z11 && (!z10)) {
            throw new UnsupportedOperationException("Untyped fixed vector is not supported");
        }
        int i14 = i12;
        long j10 = i14;
        int iMax = Math.max(0, qLLw0g(j10));
        if (aAnYcst != null) {
            iMax = Math.max(iMax, aAnYcst.dUI84(this.eszJ2B0a.eLbhX59K(), 0));
            i13 = 3;
        } else {
            i13 = 1;
        }
        int i15 = 4;
        int iMax2 = iMax;
        for (int i16 = i11; i16 < this.aXYSYCVY.size(); i16++) {
            iMax2 = Math.max(iMax2, ((AAnYcst) this.aXYSYCVY.get(i16)).dUI84(this.eszJ2B0a.eLbhX59K(), i16 + i13));
            if (z10 && i16 == i11) {
                i15 = ((AAnYcst) this.aXYSYCVY.get(i16)).eszJ2B0a;
                if (!p550s0.AAnYcst.qLLw0g(i15)) {
                    throw new p550s0.AAnYcst.C2227AAnYcst("TypedVector does not support this element type");
                }
            }
        }
        int i17 = i11;
        int iAXYSYCVY = aXYSYCVY(iMax2);
        if (aAnYcst != null) {
            mTWLV(aAnYcst.zDWsfFRp, iAXYSYCVY);
            yxejkub(1 << aAnYcst.aXYSYCVY, iAXYSYCVY);
        }
        if (!z11) {
            yxejkub(j10, iAXYSYCVY);
        }
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        for (int i18 = i17; i18 < this.aXYSYCVY.size(); i18++) {
            q1ORKN((AAnYcst) this.aXYSYCVY.get(i18), iAXYSYCVY);
        }
        if (!z10) {
            while (i17 < this.aXYSYCVY.size()) {
                this.eszJ2B0a.ivfTYNl(((AAnYcst) this.aXYSYCVY.get(i17)).q1ORKN(iMax2));
                i17++;
            }
        }
        if (aAnYcst != null) {
            iMTWLV = 9;
        } else if (z10) {
            if (!z11) {
                i14 = 0;
            }
            iMTWLV = p550s0.AAnYcst.mTWLV(i15, i14);
        } else {
            iMTWLV = 10;
        }
        return new AAnYcst(i10, iMTWLV, iMax2, iELbhX59K);
    }

    public int zPJpxWz() {
        return this.aXYSYCVY.size();
    }
}
