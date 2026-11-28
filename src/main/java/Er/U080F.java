package Er;

import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class U080F implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI {
    public static final long[] mTWLV = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};
    public byte[] aXYSYCVY;
    public long dUI84;
    public int eLbhX59K;
    public final org.bouncycastle.crypto.SFMiYa eszJ2B0a;
    public long ivfTYNl;
    public long oZ7qYn;
    public long osx7Pl0E;
    public long q1ORKN;
    public long qLLw0g;
    public long rjljd6i;
    public long uTIfLNK0;
    public long[] uYRSwDm;
    public int yxejkub;
    public long zDWsfFRp;
    public long zPJpxWz;

    public U080F() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    public final long dUI84(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    public final long eLbhX59K(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 128;
    }

    public final long ivfTYNl(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    public final long oZ7qYn(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    public final long osx7Pl0E(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    public void q1ORKN() {
        rjljd6i();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.uYRSwDm;
            long jOsx7Pl0E = osx7Pl0E(jArr[i10 - 2]);
            long[] jArr2 = this.uYRSwDm;
            jArr[i10] = jOsx7Pl0E + jArr2[i10 - 7] + ivfTYNl(jArr2[i10 - 15]) + this.uYRSwDm[i10 - 16];
        }
        long j10 = this.osx7Pl0E;
        long j11 = this.dUI84;
        long j12 = this.oZ7qYn;
        long j13 = this.rjljd6i;
        long j14 = this.zPJpxWz;
        long j15 = j13;
        long j16 = this.qLLw0g;
        int i11 = 0;
        int i12 = 0;
        long j17 = j12;
        long j18 = this.q1ORKN;
        long j19 = this.uTIfLNK0;
        long jDUI84 = j10;
        long j20 = j14;
        long j21 = j11;
        while (i11 < 10) {
            long j22 = j16;
            long j23 = j20;
            long j24 = j18;
            long jOZ7qYn = oZ7qYn(j20) + eLbhX59K(j20, j22, j18);
            long[] jArr3 = mTWLV;
            int i13 = i12 + 1;
            long j25 = j19 + jOZ7qYn + jArr3[i12] + this.uYRSwDm[i12];
            long j26 = j15 + j25;
            long j27 = jDUI84;
            long j28 = j21;
            long j29 = j17;
            long jDUI85 = j25 + dUI84(jDUI84) + zDWsfFRp(j27, j28, j29);
            int i14 = i12 + 2;
            long jOZ7qYn2 = j24 + oZ7qYn(j26) + eLbhX59K(j26, j23, j22) + jArr3[i13] + this.uYRSwDm[i13];
            long j30 = j29 + jOZ7qYn2;
            long jDUI86 = jOZ7qYn2 + dUI84(jDUI85) + zDWsfFRp(jDUI85, j27, j28);
            int i15 = i12 + 3;
            long jOZ7qYn3 = j22 + oZ7qYn(j30) + eLbhX59K(j30, j26, j23) + jArr3[i14] + this.uYRSwDm[i14];
            long j31 = j28 + jOZ7qYn3;
            long jDUI87 = jOZ7qYn3 + dUI84(jDUI86) + zDWsfFRp(jDUI86, jDUI85, j27);
            int i16 = i12 + 4;
            long jOZ7qYn4 = j23 + oZ7qYn(j31) + eLbhX59K(j31, j30, j26) + jArr3[i15] + this.uYRSwDm[i15];
            long j32 = j27 + jOZ7qYn4;
            long jDUI88 = jOZ7qYn4 + dUI84(jDUI87) + zDWsfFRp(jDUI87, jDUI86, jDUI85);
            int i17 = i12 + 5;
            long jOZ7qYn5 = j26 + oZ7qYn(j32) + eLbhX59K(j32, j31, j30) + jArr3[i16] + this.uYRSwDm[i16];
            long j33 = jDUI85 + jOZ7qYn5;
            long jDUI89 = jOZ7qYn5 + dUI84(jDUI88) + zDWsfFRp(jDUI88, jDUI87, jDUI86);
            int i18 = i12 + 6;
            long jOZ7qYn6 = j30 + oZ7qYn(j33) + eLbhX59K(j33, j32, j31) + jArr3[i17] + this.uYRSwDm[i17];
            long j34 = jDUI86 + jOZ7qYn6;
            long jDUI810 = jOZ7qYn6 + dUI84(jDUI89) + zDWsfFRp(jDUI89, jDUI88, jDUI87);
            int i19 = i12 + 7;
            long jOZ7qYn7 = j31 + oZ7qYn(j34) + eLbhX59K(j34, j33, j32) + jArr3[i18] + this.uYRSwDm[i18];
            long j35 = jDUI87 + jOZ7qYn7;
            long jDUI811 = jOZ7qYn7 + dUI84(jDUI810) + zDWsfFRp(jDUI810, jDUI89, jDUI88);
            i12 += 8;
            long jOZ7qYn8 = j32 + oZ7qYn(j35) + eLbhX59K(j35, j34, j33) + jArr3[i19] + this.uYRSwDm[i19];
            long j36 = jDUI88 + jOZ7qYn8;
            jDUI84 = jOZ7qYn8 + dUI84(jDUI811) + zDWsfFRp(jDUI811, jDUI810, jDUI89);
            i11++;
            j21 = jDUI811;
            j20 = j36;
            j17 = jDUI810;
            j19 = j33;
            j16 = j35;
            j18 = j34;
            j15 = jDUI89;
        }
        this.osx7Pl0E += jDUI84;
        this.dUI84 += j21;
        this.oZ7qYn += j17;
        this.rjljd6i += j15;
        this.zPJpxWz += j20;
        this.qLLw0g += j16;
        this.q1ORKN += j18;
        this.uTIfLNK0 += j19;
        this.yxejkub = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.uYRSwDm[i20] = 0;
        }
    }

    public void qLLw0g() {
        rjljd6i();
        long j10 = this.zDWsfFRp << 3;
        long j11 = this.ivfTYNl;
        byte b10 = ByteCompanionObject.MIN_VALUE;
        while (true) {
            update(b10);
            if (this.eLbhX59K == 0) {
                uTIfLNK0(j10, j11);
                q1ORKN();
                return;
            }
            b10 = 0;
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.zDWsfFRp = 0L;
        this.ivfTYNl = 0L;
        int i10 = 0;
        this.eLbhX59K = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.aXYSYCVY;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.yxejkub = 0;
        while (true) {
            long[] jArr = this.uYRSwDm;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    public final void rjljd6i() {
        long j10 = this.zDWsfFRp;
        if (j10 > 2305843009213693951L) {
            this.ivfTYNl += j10 >>> 61;
            this.zDWsfFRp = j10 & 2305843009213693951L;
        }
    }

    public void uTIfLNK0(long j10, long j11) {
        if (this.yxejkub > 14) {
            q1ORKN();
        }
        long[] jArr = this.uYRSwDm;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    public void uYRSwDm(byte[] bArr, int i10) {
        this.uYRSwDm[this.yxejkub] = wt.SFMiYa.eLbhX59K(bArr, i10);
        int i11 = this.yxejkub + 1;
        this.yxejkub = i11;
        if (i11 == 16) {
            q1ORKN();
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArr = this.aXYSYCVY;
        int i10 = this.eLbhX59K;
        int i11 = i10 + 1;
        this.eLbhX59K = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            uYRSwDm(bArr, 0);
            this.eLbhX59K = 0;
        }
        this.zDWsfFRp++;
    }

    public final long zDWsfFRp(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    public void zPJpxWz(U080F u080f) {
        byte[] bArr = u080f.aXYSYCVY;
        System.arraycopy(bArr, 0, this.aXYSYCVY, 0, bArr.length);
        this.eLbhX59K = u080f.eLbhX59K;
        this.zDWsfFRp = u080f.zDWsfFRp;
        this.ivfTYNl = u080f.ivfTYNl;
        this.osx7Pl0E = u080f.osx7Pl0E;
        this.dUI84 = u080f.dUI84;
        this.oZ7qYn = u080f.oZ7qYn;
        this.rjljd6i = u080f.rjljd6i;
        this.zPJpxWz = u080f.zPJpxWz;
        this.qLLw0g = u080f.qLLw0g;
        this.q1ORKN = u080f.q1ORKN;
        this.uTIfLNK0 = u080f.uTIfLNK0;
        long[] jArr = u080f.uYRSwDm;
        System.arraycopy(jArr, 0, this.uYRSwDm, 0, jArr.length);
        this.yxejkub = u080f.yxejkub;
    }

    public U080F(U080F u080f) {
        this.aXYSYCVY = new byte[8];
        this.uYRSwDm = new long[80];
        this.eszJ2B0a = u080f.eszJ2B0a;
        zPJpxWz(u080f);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        while (this.eLbhX59K != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 >= this.aXYSYCVY.length) {
            uYRSwDm(bArr, i10);
            byte[] bArr2 = this.aXYSYCVY;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.zDWsfFRp += (long) bArr2.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public U080F(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.aXYSYCVY = new byte[8];
        this.uYRSwDm = new long[80];
        this.eszJ2B0a = sFMiYa;
        this.eLbhX59K = 0;
        reset();
    }
}
