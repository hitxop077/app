package Er;

import Gr.DrXCNOo9;
import Or.VaiTyLF;
import easypay.manager.Constants;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class AfGFIA implements wt.Lx1jI {
    public static final Hashtable zPJpxWz = new Hashtable();
    public final int aXYSYCVY;
    public AAnYcst[] dUI84;
    public long[] eLbhX59K;
    public final DrXCNOo9 eszJ2B0a;
    public byte[] ivfTYNl;
    public final RFQ3AA8 oZ7qYn;
    public AAnYcst[] osx7Pl0E;
    public final byte[] rjljd6i;
    public long[] zDWsfFRp;

    public static class AAnYcst {
        public byte[] aXYSYCVY;
        public int eszJ2B0a;

        public AAnYcst(int i10, byte[] bArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = bArr;
        }

        public byte[] aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static class LNd998w {
        public boolean aXYSYCVY;
        public long[] eszJ2B0a = new long[2];

        public LNd998w() {
            osx7Pl0E();
        }

        public int aXYSYCVY() {
            return (int) ((this.eszJ2B0a[1] >>> 56) & 63);
        }

        public void dUI84(LNd998w lNd998w) {
            this.eszJ2B0a = wt.MY3jR.uTIfLNK0(lNd998w.eszJ2B0a, this.eszJ2B0a);
            this.aXYSYCVY = lNd998w.aXYSYCVY;
        }

        public long[] eLbhX59K() {
            return this.eszJ2B0a;
        }

        public void eszJ2B0a(int i10) {
            if (!this.aXYSYCVY) {
                long[] jArr = this.eszJ2B0a;
                long j10 = jArr[0] + ((long) i10);
                jArr[0] = j10;
                if (j10 > 9223372034707292160L) {
                    this.aXYSYCVY = true;
                    return;
                }
                return;
            }
            long[] jArr2 = new long[3];
            long[] jArr3 = this.eszJ2B0a;
            jArr2[0] = jArr3[0] & 4294967295L;
            jArr2[1] = (jArr3[0] >>> 32) & 4294967295L;
            jArr2[2] = jArr3[1] & 4294967295L;
            long j11 = i10;
            for (int i11 = 0; i11 < 3; i11++) {
                long j12 = j11 + jArr2[i11];
                jArr2[i11] = j12;
                j11 = j12 >>> 32;
            }
            long[] jArr4 = this.eszJ2B0a;
            jArr4[0] = ((jArr2[1] & 4294967295L) << 32) | (jArr2[0] & 4294967295L);
            jArr4[1] = (jArr2[2] & 4294967295L) | (jArr4[1] & (-4294967296L));
        }

        public boolean ivfTYNl() {
            return (this.eszJ2B0a[1] & 4611686018427387904L) != 0;
        }

        public void oZ7qYn(boolean z10) {
            if (z10) {
                long[] jArr = this.eszJ2B0a;
                jArr[1] = jArr[1] | Long.MIN_VALUE;
            } else {
                long[] jArr2 = this.eszJ2B0a;
                jArr2[1] = jArr2[1] & LongCompanionObject.MAX_VALUE;
            }
        }

        public void osx7Pl0E() {
            long[] jArr = this.eszJ2B0a;
            jArr[0] = 0;
            jArr[1] = 0;
            this.aXYSYCVY = false;
            rjljd6i(true);
        }

        public void rjljd6i(boolean z10) {
            if (z10) {
                long[] jArr = this.eszJ2B0a;
                jArr[1] = jArr[1] | 4611686018427387904L;
            } else {
                long[] jArr2 = this.eszJ2B0a;
                jArr2[1] = jArr2[1] & (-4611686018427387905L);
            }
        }

        public String toString() {
            return aXYSYCVY() + " first: " + ivfTYNl() + ", final: " + zDWsfFRp();
        }

        public boolean zDWsfFRp() {
            return (this.eszJ2B0a[1] & Long.MIN_VALUE) != 0;
        }

        public void zPJpxWz(int i10) {
            long[] jArr = this.eszJ2B0a;
            jArr[1] = (jArr[1] & (-274877906944L)) | ((((long) i10) & 63) << 56);
        }
    }

    public static class MY3jR {
        public byte[] eszJ2B0a;

        public MY3jR(long j10) {
            byte[] bArr = new byte[32];
            this.eszJ2B0a = bArr;
            bArr[0] = 83;
            bArr[1] = 72;
            bArr[2] = 65;
            bArr[3] = 51;
            bArr[4] = 1;
            bArr[5] = 0;
            wt.SFMiYa.c1pvtY(j10, bArr, 8);
        }

        public byte[] eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public class RFQ3AA8 {
        public byte[] aXYSYCVY;
        public int eLbhX59K;
        public final LNd998w eszJ2B0a = new LNd998w();
        public long[] zDWsfFRp;

        public RFQ3AA8(int i10) {
            byte[] bArr = new byte[i10];
            this.aXYSYCVY = bArr;
            this.zDWsfFRp = new long[bArr.length / 8];
        }

        public final void aXYSYCVY(long[] jArr) {
            AfGFIA afGFIA = AfGFIA.this;
            afGFIA.eszJ2B0a.rjljd6i(true, afGFIA.eLbhX59K, this.eszJ2B0a.eLbhX59K());
            wt.SFMiYa.jAM6dcNA(this.aXYSYCVY, 0, this.zDWsfFRp);
            AfGFIA.this.eszJ2B0a.zPJpxWz(this.zDWsfFRp, jArr);
            for (int i10 = 0; i10 < jArr.length; i10++) {
                jArr[i10] = jArr[i10] ^ this.zDWsfFRp[i10];
            }
        }

        public void eLbhX59K(int i10) {
            this.eszJ2B0a.osx7Pl0E();
            this.eszJ2B0a.zPJpxWz(i10);
            this.eLbhX59K = 0;
        }

        public void eszJ2B0a(long[] jArr) {
            int i10 = this.eLbhX59K;
            while (true) {
                byte[] bArr = this.aXYSYCVY;
                if (i10 >= bArr.length) {
                    this.eszJ2B0a.oZ7qYn(true);
                    aXYSYCVY(jArr);
                    return;
                } else {
                    bArr[i10] = 0;
                    i10++;
                }
            }
        }

        public void ivfTYNl(byte[] bArr, int i10, int i11, long[] jArr) {
            int i12 = 0;
            while (i11 > i12) {
                if (this.eLbhX59K == this.aXYSYCVY.length) {
                    aXYSYCVY(jArr);
                    this.eszJ2B0a.rjljd6i(false);
                    this.eLbhX59K = 0;
                }
                int iMin = Math.min(i11 - i12, this.aXYSYCVY.length - this.eLbhX59K);
                System.arraycopy(bArr, i10 + i12, this.aXYSYCVY, this.eLbhX59K, iMin);
                i12 += iMin;
                this.eLbhX59K += iMin;
                this.eszJ2B0a.eszJ2B0a(iMin);
            }
        }

        public void zDWsfFRp(RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = wt.MY3jR.rjljd6i(rfq3aa8.aXYSYCVY, this.aXYSYCVY);
            this.eLbhX59K = rfq3aa8.eLbhX59K;
            this.zDWsfFRp = wt.MY3jR.uTIfLNK0(rfq3aa8.zDWsfFRp, this.zDWsfFRp);
            this.eszJ2B0a.dUI84(rfq3aa8.eszJ2B0a);
        }
    }

    static {
        qLLw0g(256, 128, new long[]{-2228972824489528736L, -8629553674646093540L, 1155188648486244218L, -3677226592081559102L});
        qLLw0g(256, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, new long[]{1450197650740764312L, 3081844928540042640L, -3136097061834271170L, 3301952811952417661L});
        qLLw0g(256, 224, new long[]{-4176654842910610933L, -8688192972455077604L, -7364642305011795836L, 4056579644589979102L});
        qLLw0g(256, 256, new long[]{-243853671043386295L, 3443677322885453875L, -5531612722399640561L, 7662005193972177513L});
        qLLw0g(ConstantsKt.MINIMUM_BLOCK_SIZE, 128, new long[]{-6288014694233956526L, 2204638249859346602L, 3502419045458743507L, -4829063503441264548L, 983504137758028059L, 1880512238245786339L, -6715892782214108542L, 7602827311880509485L});
        qLLw0g(ConstantsKt.MINIMUM_BLOCK_SIZE, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, new long[]{2934123928682216849L, -4399710721982728305L, 1684584802963255058L, 5744138295201861711L, 2444857010922934358L, -2807833639722848072L, -5121587834665610502L, 118355523173251694L});
        qLLw0g(ConstantsKt.MINIMUM_BLOCK_SIZE, 224, new long[]{-3688341020067007964L, -3772225436291745297L, -8300862168937575580L, 4146387520469897396L, 1106145742801415120L, 7455425944880474941L, -7351063101234211863L, -7048981346965512457L});
        qLLw0g(ConstantsKt.MINIMUM_BLOCK_SIZE, 384, new long[]{-6631894876634615969L, -5692838220127733084L, -7099962856338682626L, -2911352911530754598L, 2000907093792408677L, 9140007292425499655L, 6093301768906360022L, 2769176472213098488L});
        qLLw0g(ConstantsKt.MINIMUM_BLOCK_SIZE, ConstantsKt.MINIMUM_BLOCK_SIZE, new long[]{5261240102383538638L, 978932832955457283L, -8083517948103779378L, -7339365279355032399L, 6752626034097301424L, -1531723821829733388L, -7417126464950782685L, -5901786942805128141L});
    }

    public AfGFIA(int i10, int i11) {
        this.rjljd6i = new byte[1];
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("Output size must be a multiple of 8 bits. :" + i11);
        }
        this.aXYSYCVY = i11 / 8;
        DrXCNOo9 drXCNOo9 = new DrXCNOo9(i10);
        this.eszJ2B0a = drXCNOo9;
        this.oZ7qYn = new RFQ3AA8(drXCNOo9.eszJ2B0a());
    }

    public static AAnYcst[] eLbhX59K(AAnYcst[] aAnYcstArr, AAnYcst[] aAnYcstArr2) {
        if (aAnYcstArr == null) {
            return null;
        }
        if (aAnYcstArr2 == null || aAnYcstArr2.length != aAnYcstArr.length) {
            aAnYcstArr2 = new AAnYcst[aAnYcstArr.length];
        }
        System.arraycopy(aAnYcstArr, 0, aAnYcstArr2, 0, aAnYcstArr2.length);
        return aAnYcstArr2;
    }

    public static Integer oyaOvpOs(int i10, int i11) {
        return wt.HicDZW.ivfTYNl(i10 | (i11 << 16));
    }

    public static void qLLw0g(int i10, int i11, long[] jArr) {
        zPJpxWz.put(oyaOvpOs(i10 / 8, i11 / 8), jArr);
    }

    public static void uYRSwDm(AAnYcst[] aAnYcstArr) {
        if (aAnYcstArr == null) {
            return;
        }
        for (int i10 = 1; i10 < aAnYcstArr.length; i10++) {
            AAnYcst aAnYcst = aAnYcstArr[i10];
            int i11 = i10;
            while (i11 > 0) {
                int i12 = i11 - 1;
                if (aAnYcst.eszJ2B0a() >= aAnYcstArr[i12].eszJ2B0a()) {
                    break;
                }
                aAnYcstArr[i11] = aAnYcstArr[i12];
                i11 = i12;
            }
            aAnYcstArr[i11] = aAnYcst;
        }
    }

    public final void aXYSYCVY() {
        if (this.oZ7qYn == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new AfGFIA(this);
    }

    public int dUI84() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        AfGFIA afGFIA = (AfGFIA) lx1jI;
        if (dUI84() != afGFIA.dUI84() || this.aXYSYCVY != afGFIA.aXYSYCVY) {
            throw new IllegalArgumentException("Incompatible parameters in provided SkeinEngine.");
        }
        zDWsfFRp(afGFIA);
    }

    public final void ivfTYNl() {
        long[] jArr = (long[]) zPJpxWz.get(oyaOvpOs(dUI84(), oZ7qYn()));
        int i10 = 0;
        if (this.ivfTYNl != null || jArr == null) {
            this.eLbhX59K = new long[dUI84() / 8];
            byte[] bArr = this.ivfTYNl;
            if (bArr != null) {
                yxejkub(0, bArr);
            }
            yxejkub(4, new MY3jR(this.aXYSYCVY * 8).eszJ2B0a());
        } else {
            this.eLbhX59K = wt.MY3jR.q1ORKN(jArr);
        }
        if (this.osx7Pl0E != null) {
            while (true) {
                AAnYcst[] aAnYcstArr = this.osx7Pl0E;
                if (i10 >= aAnYcstArr.length) {
                    break;
                }
                AAnYcst aAnYcst = aAnYcstArr[i10];
                yxejkub(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY());
                i10++;
            }
        }
        this.zDWsfFRp = wt.MY3jR.q1ORKN(this.eLbhX59K);
    }

    public void jAM6dcNA(byte b10) {
        byte[] bArr = this.rjljd6i;
        bArr[0] = b10;
        rtsRj(bArr, 0, 1);
    }

    public final void mTWLV() {
        this.oZ7qYn.eszJ2B0a(this.eLbhX59K);
    }

    public int oZ7qYn() {
        return this.aXYSYCVY;
    }

    public int osx7Pl0E(byte[] bArr, int i10) {
        aXYSYCVY();
        if (bArr.length < this.aXYSYCVY + i10) {
            throw new org.bouncycastle.crypto.AfGFIA("Output buffer is too short to hold output");
        }
        mTWLV();
        if (this.dUI84 != null) {
            int i11 = 0;
            while (true) {
                AAnYcst[] aAnYcstArr = this.dUI84;
                if (i11 >= aAnYcstArr.length) {
                    break;
                }
                AAnYcst aAnYcst = aAnYcstArr[i11];
                yxejkub(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY());
                i11++;
            }
        }
        int iDUI84 = dUI84();
        int i12 = ((this.aXYSYCVY + iDUI84) - 1) / iDUI84;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * iDUI84;
            q1ORKN(i13, bArr, i10 + i14, Math.min(iDUI84, this.aXYSYCVY - i14));
        }
        uTIfLNK0();
        return this.aXYSYCVY;
    }

    public final void q1ORKN(long j10, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        wt.SFMiYa.c1pvtY(j10, bArr2, 0);
        long[] jArr = new long[this.eLbhX59K.length];
        rJCQt16(63);
        this.oZ7qYn.ivfTYNl(bArr2, 0, 8, jArr);
        this.oZ7qYn.eszJ2B0a(jArr);
        int i12 = (i11 + 7) / 8;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 8;
            int iMin = Math.min(8, i11 - i14);
            if (iMin == 8) {
                wt.SFMiYa.c1pvtY(jArr[i13], bArr, i14 + i10);
            } else {
                wt.SFMiYa.c1pvtY(jArr[i13], bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i14 + i10, iMin);
            }
        }
    }

    public final void rJCQt16(int i10) {
        this.oZ7qYn.eLbhX59K(i10);
    }

    public void rjljd6i(VaiTyLF vaiTyLF) {
        this.eLbhX59K = null;
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.dUI84 = null;
        if (vaiTyLF != null) {
            if (vaiTyLF.eszJ2B0a().length < 16) {
                throw new IllegalArgumentException("Skein key must be at least 128 bits.");
            }
            zPJpxWz(vaiTyLF.aXYSYCVY());
        }
        ivfTYNl();
        rJCQt16(48);
    }

    public void rtsRj(byte[] bArr, int i10, int i11) {
        aXYSYCVY();
        this.oZ7qYn.ivfTYNl(bArr, i10, i11, this.eLbhX59K);
    }

    public void uTIfLNK0() {
        long[] jArr = this.zDWsfFRp;
        long[] jArr2 = this.eLbhX59K;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        rJCQt16(48);
    }

    public final void yxejkub(int i10, byte[] bArr) {
        rJCQt16(i10);
        this.oZ7qYn.ivfTYNl(bArr, 0, bArr.length, this.eLbhX59K);
        mTWLV();
    }

    public final void zDWsfFRp(AfGFIA afGFIA) {
        this.oZ7qYn.zDWsfFRp(afGFIA.oZ7qYn);
        this.eLbhX59K = wt.MY3jR.uTIfLNK0(afGFIA.eLbhX59K, this.eLbhX59K);
        this.zDWsfFRp = wt.MY3jR.uTIfLNK0(afGFIA.zDWsfFRp, this.zDWsfFRp);
        this.ivfTYNl = wt.MY3jR.rjljd6i(afGFIA.ivfTYNl, this.ivfTYNl);
        this.osx7Pl0E = eLbhX59K(afGFIA.osx7Pl0E, this.osx7Pl0E);
        this.dUI84 = eLbhX59K(afGFIA.dUI84, this.dUI84);
    }

    public final void zPJpxWz(Hashtable hashtable) {
        Enumeration enumerationKeys = hashtable.keys();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            byte[] bArr = (byte[]) hashtable.get(num);
            if (num.intValue() == 0) {
                this.ivfTYNl = bArr;
            } else if (num.intValue() < 48) {
                vector.addElement(new AAnYcst(num.intValue(), bArr));
            } else {
                vector2.addElement(new AAnYcst(num.intValue(), bArr));
            }
        }
        AAnYcst[] aAnYcstArr = new AAnYcst[vector.size()];
        this.osx7Pl0E = aAnYcstArr;
        vector.copyInto(aAnYcstArr);
        uYRSwDm(this.osx7Pl0E);
        AAnYcst[] aAnYcstArr2 = new AAnYcst[vector2.size()];
        this.dUI84 = aAnYcstArr2;
        vector2.copyInto(aAnYcstArr2);
        uYRSwDm(this.dUI84);
    }

    public AfGFIA(AfGFIA afGFIA) {
        this(afGFIA.dUI84() * 8, afGFIA.oZ7qYn() * 8);
        zDWsfFRp(afGFIA);
    }
}
