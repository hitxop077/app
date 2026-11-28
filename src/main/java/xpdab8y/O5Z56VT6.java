package xpdab8y;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.paytm.network.utils.RedirectTrail;
import java.util.Collections;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements VVpVRy {
    public final t3jmd7k.ZKBAd aXYSYCVY;
    public int dUI84;
    public final t3jmd7k.GMtmhHQ eLbhX59K;
    public final String eszJ2B0a;
    public String ivfTYNl;
    public int jAM6dcNA;
    public boolean mTWLV;
    public String n84TFkA9;
    public int oZ7qYn;
    public LzHtV osx7Pl0E;
    public int oyaOvpOs;
    public boolean q1ORKN;
    public long qLLw0g;
    public long rJCQt16;
    public int rjljd6i;
    public long rtsRj;
    public int uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public l1vhbl.LksRT6 zDWsfFRp;
    public int zPJpxWz;

    public O5Z56VT6(String str) {
        this.eszJ2B0a = str;
        t3jmd7k.ZKBAd zKBAd = new t3jmd7k.ZKBAd(RedirectTrail.MAX_SERIALIZED_LEN);
        this.aXYSYCVY = zKBAd;
        this.eLbhX59K = new t3jmd7k.GMtmhHQ(zKBAd.zDWsfFRp());
        this.qLLw0g = -9223372036854775807L;
    }

    public static long aXYSYCVY(t3jmd7k.GMtmhHQ gMtmhHQ) {
        return gMtmhHQ.oZ7qYn((gMtmhHQ.oZ7qYn(2) + 1) * 8);
    }

    public final void dUI84(t3jmd7k.GMtmhHQ gMtmhHQ) throws IGWlX {
        if (!gMtmhHQ.dUI84()) {
            this.q1ORKN = true;
            q1ORKN(gMtmhHQ);
        } else if (!this.q1ORKN) {
            return;
        }
        if (this.uTIfLNK0 != 0) {
            throw IGWlX.createForMalformedContainer(null, null);
        }
        if (this.uYRSwDm != 0) {
            throw IGWlX.createForMalformedContainer(null, null);
        }
        qLLw0g(gMtmhHQ, zPJpxWz(gMtmhHQ));
        if (this.mTWLV) {
            gMtmhHQ.jAM6dcNA((int) this.rJCQt16);
        }
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.dUI84 = 0;
        this.qLLw0g = -9223372036854775807L;
        this.q1ORKN = false;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) throws IGWlX {
        t3jmd7k.MY3jR.oZ7qYn(this.zDWsfFRp);
        while (zKBAd.eszJ2B0a() > 0) {
            int i10 = this.dUI84;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iJdF33N = zKBAd.jdF33N();
                    if ((iJdF33N & 224) == 224) {
                        this.zPJpxWz = iJdF33N;
                        this.dUI84 = 2;
                    } else if (iJdF33N != 86) {
                        this.dUI84 = 0;
                    }
                } else if (i10 == 2) {
                    int iJdF33N2 = ((this.zPJpxWz & (-225)) << 8) | zKBAd.jdF33N();
                    this.rjljd6i = iJdF33N2;
                    if (iJdF33N2 > this.aXYSYCVY.zDWsfFRp().length) {
                        uTIfLNK0(this.rjljd6i);
                    }
                    this.oZ7qYn = 0;
                    this.dUI84 = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(zKBAd.eszJ2B0a(), this.rjljd6i - this.oZ7qYn);
                    zKBAd.zPJpxWz(this.eLbhX59K.eszJ2B0a, this.oZ7qYn, iMin);
                    int i11 = this.oZ7qYn + iMin;
                    this.oZ7qYn = i11;
                    if (i11 == this.rjljd6i) {
                        this.eLbhX59K.mTWLV(0);
                        dUI84(this.eLbhX59K);
                        this.dUI84 = 0;
                    }
                }
            } else if (zKBAd.jdF33N() == 86) {
                this.dUI84 = 1;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.zDWsfFRp = jqavh.rJCQt16(lNd998w.eLbhX59K(), 1);
        this.ivfTYNl = lNd998w.aXYSYCVY();
    }

    public final int oZ7qYn(t3jmd7k.GMtmhHQ gMtmhHQ) throws IGWlX {
        int iAXYSYCVY = gMtmhHQ.aXYSYCVY();
        q57uv07c.MY3jR.AAnYcst aAnYcstZDWsfFRp = q57uv07c.MY3jR.zDWsfFRp(gMtmhHQ, true);
        this.n84TFkA9 = aAnYcstZDWsfFRp.eLbhX59K;
        this.jAM6dcNA = aAnYcstZDWsfFRp.eszJ2B0a;
        this.oyaOvpOs = aAnYcstZDWsfFRp.aXYSYCVY;
        return iAXYSYCVY - gMtmhHQ.aXYSYCVY();
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.qLLw0g = j10;
        }
    }

    public final void q1ORKN(t3jmd7k.GMtmhHQ gMtmhHQ) throws IGWlX {
        boolean zDUI84;
        int iOZ7qYn = gMtmhHQ.oZ7qYn(1);
        int iOZ7qYn2 = iOZ7qYn == 1 ? gMtmhHQ.oZ7qYn(1) : 0;
        this.uTIfLNK0 = iOZ7qYn2;
        if (iOZ7qYn2 != 0) {
            throw IGWlX.createForMalformedContainer(null, null);
        }
        if (iOZ7qYn == 1) {
            aXYSYCVY(gMtmhHQ);
        }
        if (!gMtmhHQ.dUI84()) {
            throw IGWlX.createForMalformedContainer(null, null);
        }
        this.uYRSwDm = gMtmhHQ.oZ7qYn(6);
        int iOZ7qYn3 = gMtmhHQ.oZ7qYn(4);
        int iOZ7qYn4 = gMtmhHQ.oZ7qYn(3);
        if (iOZ7qYn3 != 0 || iOZ7qYn4 != 0) {
            throw IGWlX.createForMalformedContainer(null, null);
        }
        if (iOZ7qYn == 0) {
            int iIvfTYNl = gMtmhHQ.ivfTYNl();
            int iOZ7qYn5 = oZ7qYn(gMtmhHQ);
            gMtmhHQ.mTWLV(iIvfTYNl);
            byte[] bArr = new byte[(iOZ7qYn5 + 7) / 8];
            gMtmhHQ.rjljd6i(bArr, 0, iOZ7qYn5);
            LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().rrOpSI(this.ivfTYNl).pXVfQS("audio/mp4a-latm").ceTXybVl(this.n84TFkA9).egsKh(this.oyaOvpOs).baBvqf(this.jAM6dcNA).hOK23P5(Collections.singletonList(bArr)).gOqrBax(this.eszJ2B0a).gA0EO();
            if (!lzHtVGA0EO.equals(this.osx7Pl0E)) {
                this.osx7Pl0E = lzHtVGA0EO;
                this.rtsRj = 1024000000 / ((long) lzHtVGA0EO.unpHX);
                this.zDWsfFRp.aXYSYCVY(lzHtVGA0EO);
            }
        } else {
            gMtmhHQ.jAM6dcNA(((int) aXYSYCVY(gMtmhHQ)) - oZ7qYn(gMtmhHQ));
        }
        rjljd6i(gMtmhHQ);
        boolean zDUI85 = gMtmhHQ.dUI84();
        this.mTWLV = zDUI85;
        this.rJCQt16 = 0L;
        if (zDUI85) {
            if (iOZ7qYn == 1) {
                this.rJCQt16 = aXYSYCVY(gMtmhHQ);
            } else {
                do {
                    zDUI84 = gMtmhHQ.dUI84();
                    this.rJCQt16 = (this.rJCQt16 << 8) + ((long) gMtmhHQ.oZ7qYn(8));
                } while (zDUI84);
            }
        }
        if (gMtmhHQ.dUI84()) {
            gMtmhHQ.jAM6dcNA(8);
        }
    }

    public final void qLLw0g(t3jmd7k.GMtmhHQ gMtmhHQ, int i10) {
        int iIvfTYNl = gMtmhHQ.ivfTYNl();
        if ((iIvfTYNl & 7) == 0) {
            this.aXYSYCVY.fIz14cTt(iIvfTYNl >> 3);
        } else {
            gMtmhHQ.rjljd6i(this.aXYSYCVY.zDWsfFRp(), 0, i10 * 8);
            this.aXYSYCVY.fIz14cTt(0);
        }
        this.zDWsfFRp.eLbhX59K(this.aXYSYCVY, i10);
        long j10 = this.qLLw0g;
        if (j10 != -9223372036854775807L) {
            this.zDWsfFRp.osx7Pl0E(j10, 1, i10, 0, null);
            this.qLLw0g += this.rtsRj;
        }
    }

    public final void rjljd6i(t3jmd7k.GMtmhHQ gMtmhHQ) {
        int iOZ7qYn = gMtmhHQ.oZ7qYn(3);
        this.yxejkub = iOZ7qYn;
        if (iOZ7qYn == 0) {
            gMtmhHQ.jAM6dcNA(8);
            return;
        }
        if (iOZ7qYn == 1) {
            gMtmhHQ.jAM6dcNA(9);
            return;
        }
        if (iOZ7qYn == 3 || iOZ7qYn == 4 || iOZ7qYn == 5) {
            gMtmhHQ.jAM6dcNA(6);
        } else {
            if (iOZ7qYn != 6 && iOZ7qYn != 7) {
                throw new IllegalStateException();
            }
            gMtmhHQ.jAM6dcNA(1);
        }
    }

    public final void uTIfLNK0(int i10) {
        this.aXYSYCVY.myMyVU(i10);
        this.eLbhX59K.uYRSwDm(this.aXYSYCVY.zDWsfFRp());
    }

    public final int zPJpxWz(t3jmd7k.GMtmhHQ gMtmhHQ) throws IGWlX {
        int iOZ7qYn;
        if (this.yxejkub != 0) {
            throw IGWlX.createForMalformedContainer(null, null);
        }
        int i10 = 0;
        do {
            iOZ7qYn = gMtmhHQ.oZ7qYn(8);
            i10 += iOZ7qYn;
        } while (iOZ7qYn == 255);
        return i10;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
