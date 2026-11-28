package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import com.paytm.network.utils.RedirectTrail;
import java.util.Arrays;
import java.util.Collections;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements VVpVRy {
    public static final byte[] bsO5Vo = {73, 68, 51};
    public final t3jmd7k.GMtmhHQ aXYSYCVY;
    public l1vhbl.LksRT6 dUI84;
    public final t3jmd7k.ZKBAd eLbhX59K;
    public final boolean eszJ2B0a;
    public String ivfTYNl;
    public int jAM6dcNA;
    public boolean mTWLV;
    public long n84TFkA9;
    public int oZ7qYn;
    public l1vhbl.LksRT6 osx7Pl0E;
    public l1vhbl.LksRT6 oyaOvpOs;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public long rJCQt16;
    public int rjljd6i;
    public long rtsRj;
    public int uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public final String zDWsfFRp;
    public int zPJpxWz;

    public HicDZW(boolean z10) {
        this(z10, null);
    }

    private boolean rjljd6i(t3jmd7k.ZKBAd zKBAd, byte[] bArr, int i10) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), i10 - this.rjljd6i);
        zKBAd.zPJpxWz(bArr, this.rjljd6i, iMin);
        int i11 = this.rjljd6i + iMin;
        this.rjljd6i = i11;
        return i11 == i10;
    }

    public static boolean uTIfLNK0(int i10) {
        return (i10 & 65526) == 65520;
    }

    public final void aXYSYCVY() {
        t3jmd7k.MY3jR.ivfTYNl(this.osx7Pl0E);
        YcaGN.zPJpxWz(this.oyaOvpOs);
        YcaGN.zPJpxWz(this.dUI84);
    }

    public final void bsO5Vo(l1vhbl.LksRT6 lksRT6, long j10, int i10, int i11) {
        this.oZ7qYn = 4;
        this.rjljd6i = i10;
        this.oyaOvpOs = lksRT6;
        this.n84TFkA9 = j10;
        this.jAM6dcNA = i11;
    }

    public final void dUI84(t3jmd7k.ZKBAd zKBAd) {
        if (zKBAd.eszJ2B0a() == 0) {
            return;
        }
        this.aXYSYCVY.eszJ2B0a[0] = zKBAd.zDWsfFRp()[zKBAd.ivfTYNl()];
        this.aXYSYCVY.mTWLV(2);
        int iOZ7qYn = this.aXYSYCVY.oZ7qYn(4);
        int i10 = this.uYRSwDm;
        if (i10 != -1 && iOZ7qYn != i10) {
            rJCQt16();
            return;
        }
        if (!this.q1ORKN) {
            this.q1ORKN = true;
            this.uTIfLNK0 = this.yxejkub;
            this.uYRSwDm = iOZ7qYn;
        }
        oyaOvpOs();
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.rtsRj = -9223372036854775807L;
        rJCQt16();
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        aXYSYCVY();
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.oZ7qYn;
            if (i10 == 0) {
                zPJpxWz(zKBAd);
            } else if (i10 == 1) {
                dUI84(zKBAd);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (rjljd6i(zKBAd, this.aXYSYCVY.eszJ2B0a, this.qLLw0g ? 7 : 5)) {
                        uYRSwDm();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    mTWLV(zKBAd);
                }
            } else if (rjljd6i(zKBAd, this.eLbhX59K.zDWsfFRp(), 10)) {
                yxejkub();
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.ivfTYNl = lNd998w.aXYSYCVY();
        l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 1);
        this.osx7Pl0E = lksRT6RJCQt16;
        this.oyaOvpOs = lksRT6RJCQt16;
        if (!this.eszJ2B0a) {
            this.dUI84 = new l1vhbl.W7Cnq5();
            return;
        }
        lNd998w.eszJ2B0a();
        l1vhbl.LksRT6 lksRT6RJCQt17 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 5);
        this.dUI84 = lksRT6RJCQt17;
        lksRT6RJCQt17.aXYSYCVY(new LzHtV.AAnYcst().rrOpSI(lNd998w.aXYSYCVY()).pXVfQS("application/id3").gA0EO());
    }

    public final void jAM6dcNA() {
        this.oZ7qYn = 1;
        this.rjljd6i = 0;
    }

    public final void mTWLV(t3jmd7k.ZKBAd zKBAd) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), this.jAM6dcNA - this.rjljd6i);
        this.oyaOvpOs.eLbhX59K(zKBAd, iMin);
        int i10 = this.rjljd6i + iMin;
        this.rjljd6i = i10;
        int i11 = this.jAM6dcNA;
        if (i10 == i11) {
            long j10 = this.rtsRj;
            if (j10 != -9223372036854775807L) {
                this.oyaOvpOs.osx7Pl0E(j10, 1, i11, 0, null);
                this.rtsRj += this.n84TFkA9;
            }
            rtsRj();
        }
    }

    public final void n84TFkA9() {
        this.oZ7qYn = 2;
        this.rjljd6i = bsO5Vo.length;
        this.jAM6dcNA = 0;
        this.eLbhX59K.fIz14cTt(0);
    }

    public final boolean oZ7qYn(t3jmd7k.ZKBAd zKBAd, int i10) {
        zKBAd.fIz14cTt(i10 + 1);
        if (!sMxPLer(zKBAd, this.aXYSYCVY.eszJ2B0a, 1)) {
            return false;
        }
        this.aXYSYCVY.mTWLV(4);
        int iOZ7qYn = this.aXYSYCVY.oZ7qYn(1);
        int i11 = this.uTIfLNK0;
        if (i11 != -1 && iOZ7qYn != i11) {
            return false;
        }
        if (this.uYRSwDm != -1) {
            if (!sMxPLer(zKBAd, this.aXYSYCVY.eszJ2B0a, 1)) {
                return true;
            }
            this.aXYSYCVY.mTWLV(2);
            if (this.aXYSYCVY.oZ7qYn(4) != this.uYRSwDm) {
                return false;
            }
            zKBAd.fIz14cTt(i10 + 2);
        }
        if (!sMxPLer(zKBAd, this.aXYSYCVY.eszJ2B0a, 4)) {
            return true;
        }
        this.aXYSYCVY.mTWLV(14);
        int iOZ7qYn2 = this.aXYSYCVY.oZ7qYn(13);
        if (iOZ7qYn2 < 7) {
            return false;
        }
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        int i12 = i10 + iOZ7qYn2;
        if (i12 >= iOsx7Pl0E) {
            return true;
        }
        byte b10 = bArrZDWsfFRp[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iOsx7Pl0E) {
                return true;
            }
            return q1ORKN((byte) -1, bArrZDWsfFRp[i13]) && ((bArrZDWsfFRp[i13] & 8) >> 3) == iOZ7qYn;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iOsx7Pl0E) {
            return true;
        }
        if (bArrZDWsfFRp[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iOsx7Pl0E || bArrZDWsfFRp[i15] == 51;
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.rtsRj = j10;
        }
    }

    public final void oyaOvpOs() {
        this.oZ7qYn = 3;
        this.rjljd6i = 0;
    }

    public final boolean q1ORKN(byte b10, byte b11) {
        return uTIfLNK0(((b10 & UByte.MAX_VALUE) << 8) | (b11 & UByte.MAX_VALUE));
    }

    public long qLLw0g() {
        return this.rJCQt16;
    }

    public final void rJCQt16() {
        this.q1ORKN = false;
        rtsRj();
    }

    public final void rtsRj() {
        this.oZ7qYn = 0;
        this.rjljd6i = 0;
        this.zPJpxWz = 256;
    }

    public final boolean sMxPLer(t3jmd7k.ZKBAd zKBAd, byte[] bArr, int i10) {
        if (zKBAd.eszJ2B0a() < i10) {
            return false;
        }
        zKBAd.zPJpxWz(bArr, 0, i10);
        return true;
    }

    public final void uYRSwDm() {
        this.aXYSYCVY.mTWLV(0);
        if (this.mTWLV) {
            this.aXYSYCVY.jAM6dcNA(10);
        } else {
            int i10 = 2;
            int iOZ7qYn = this.aXYSYCVY.oZ7qYn(2) + 1;
            if (iOZ7qYn != 2) {
                StringBuilder sb2 = new StringBuilder(61);
                sb2.append("Detected audio object type: ");
                sb2.append(iOZ7qYn);
                sb2.append(", but assuming AAC LC.");
                t3jmd7k.O5Z56VT6.rjljd6i("AdtsReader", sb2.toString());
            } else {
                i10 = iOZ7qYn;
            }
            this.aXYSYCVY.jAM6dcNA(5);
            byte[] bArrEszJ2B0a = q57uv07c.MY3jR.eszJ2B0a(i10, this.uYRSwDm, this.aXYSYCVY.oZ7qYn(3));
            q57uv07c.MY3jR.AAnYcst aAnYcstIvfTYNl = q57uv07c.MY3jR.ivfTYNl(bArrEszJ2B0a);
            LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().rrOpSI(this.ivfTYNl).pXVfQS("audio/mp4a-latm").ceTXybVl(aAnYcstIvfTYNl.eLbhX59K).egsKh(aAnYcstIvfTYNl.aXYSYCVY).baBvqf(aAnYcstIvfTYNl.eszJ2B0a).hOK23P5(Collections.singletonList(bArrEszJ2B0a)).gOqrBax(this.zDWsfFRp).gA0EO();
            this.rJCQt16 = 1024000000 / ((long) lzHtVGA0EO.unpHX);
            this.osx7Pl0E.aXYSYCVY(lzHtVGA0EO);
            this.mTWLV = true;
        }
        this.aXYSYCVY.jAM6dcNA(4);
        int iOZ7qYn2 = this.aXYSYCVY.oZ7qYn(13);
        int i11 = iOZ7qYn2 - 7;
        if (this.qLLw0g) {
            i11 = iOZ7qYn2 - 9;
        }
        bsO5Vo(this.osx7Pl0E, this.rJCQt16, 0, i11);
    }

    public final void yxejkub() {
        this.dUI84.eLbhX59K(this.eLbhX59K, 10);
        this.eLbhX59K.fIz14cTt(6);
        bsO5Vo(this.dUI84, 0L, 10, this.eLbhX59K.wtGiK9b() + 10);
    }

    public final void zPJpxWz(t3jmd7k.ZKBAd zKBAd) {
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        while (iIvfTYNl < iOsx7Pl0E) {
            int i10 = iIvfTYNl + 1;
            byte b10 = bArrZDWsfFRp[iIvfTYNl];
            int i11 = b10 & UByte.MAX_VALUE;
            if (this.zPJpxWz == 512 && q1ORKN((byte) -1, (byte) i11) && (this.q1ORKN || oZ7qYn(zKBAd, iIvfTYNl - 1))) {
                this.yxejkub = (b10 & 8) >> 3;
                this.qLLw0g = (b10 & 1) == 0;
                if (this.q1ORKN) {
                    oyaOvpOs();
                } else {
                    jAM6dcNA();
                }
                zKBAd.fIz14cTt(i10);
                return;
            }
            int i12 = this.zPJpxWz;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.zPJpxWz = 768;
            } else if (i13 == 511) {
                this.zPJpxWz = ConstantsKt.MINIMUM_BLOCK_SIZE;
            } else if (i13 == 836) {
                this.zPJpxWz = RedirectTrail.MAX_SERIALIZED_LEN;
            } else if (i13 == 1075) {
                n84TFkA9();
                zKBAd.fIz14cTt(i10);
                return;
            } else if (i12 != 256) {
                this.zPJpxWz = 256;
            }
            iIvfTYNl = i10;
        }
        zKBAd.fIz14cTt(iIvfTYNl);
    }

    public HicDZW(boolean z10, String str) {
        this.aXYSYCVY = new t3jmd7k.GMtmhHQ(new byte[7]);
        this.eLbhX59K = new t3jmd7k.ZKBAd(Arrays.copyOf(bsO5Vo, 10));
        rtsRj();
        this.uTIfLNK0 = -1;
        this.uYRSwDm = -1;
        this.rJCQt16 = -9223372036854775807L;
        this.rtsRj = -9223372036854775807L;
        this.eszJ2B0a = z10;
        this.zDWsfFRp = str;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
