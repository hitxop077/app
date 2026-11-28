package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import java.util.Collections;
import kotlin.jvm.internal.ByteCompanionObject;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a implements VVpVRy {
    public String aXYSYCVY;
    public l1vhbl.LksRT6 eLbhX59K;
    public final ItX6BnZf eszJ2B0a;
    public boolean ivfTYNl;
    public long q1ORKN;
    public MY3jR zDWsfFRp;
    public final boolean[] osx7Pl0E = new boolean[3];
    public final JmXmcSi dUI84 = new JmXmcSi(32, 128);
    public final JmXmcSi oZ7qYn = new JmXmcSi(33, 128);
    public final JmXmcSi rjljd6i = new JmXmcSi(34, 128);
    public final JmXmcSi zPJpxWz = new JmXmcSi(39, 128);
    public final JmXmcSi qLLw0g = new JmXmcSi(40, 128);
    public long uTIfLNK0 = -9223372036854775807L;
    public final t3jmd7k.ZKBAd uYRSwDm = new t3jmd7k.ZKBAd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY;
        public boolean dUI84;
        public boolean eLbhX59K;
        public final l1vhbl.LksRT6 eszJ2B0a;
        public long ivfTYNl;
        public boolean oZ7qYn;
        public boolean osx7Pl0E;
        public long q1ORKN;
        public long qLLw0g;
        public boolean rjljd6i;
        public boolean uTIfLNK0;
        public int zDWsfFRp;
        public boolean zPJpxWz;

        public MY3jR(l1vhbl.LksRT6 lksRT6) {
            this.eszJ2B0a = lksRT6;
        }

        public static boolean aXYSYCVY(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        public static boolean eLbhX59K(int i10) {
            return i10 < 32 || i10 == 40;
        }

        public void dUI84(long j10, int i10, int i11, long j11, boolean z10) {
            this.dUI84 = false;
            this.oZ7qYn = false;
            this.ivfTYNl = j11;
            this.zDWsfFRp = 0;
            this.aXYSYCVY = j10;
            if (!eLbhX59K(i11)) {
                if (this.rjljd6i && !this.zPJpxWz) {
                    if (z10) {
                        zDWsfFRp(i10);
                    }
                    this.rjljd6i = false;
                }
                if (aXYSYCVY(i11)) {
                    this.oZ7qYn = !this.zPJpxWz;
                    this.zPJpxWz = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.eLbhX59K = z11;
            this.osx7Pl0E = z11 || i11 <= 9;
        }

        public void eszJ2B0a(long j10, int i10, boolean z10) {
            if (this.zPJpxWz && this.dUI84) {
                this.uTIfLNK0 = this.eLbhX59K;
                this.zPJpxWz = false;
            } else if (this.oZ7qYn || this.dUI84) {
                if (z10 && this.rjljd6i) {
                    zDWsfFRp(i10 + ((int) (j10 - this.aXYSYCVY)));
                }
                this.qLLw0g = this.aXYSYCVY;
                this.q1ORKN = this.ivfTYNl;
                this.uTIfLNK0 = this.eLbhX59K;
                this.rjljd6i = true;
            }
        }

        public void ivfTYNl(byte[] bArr, int i10, int i11) {
            if (this.osx7Pl0E) {
                int i12 = this.zDWsfFRp;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.zDWsfFRp = i12 + (i11 - i10);
                } else {
                    this.dUI84 = (bArr[i13] & ByteCompanionObject.MIN_VALUE) != 0;
                    this.osx7Pl0E = false;
                }
            }
        }

        public void osx7Pl0E() {
            this.osx7Pl0E = false;
            this.dUI84 = false;
            this.oZ7qYn = false;
            this.rjljd6i = false;
            this.zPJpxWz = false;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void zDWsfFRp(int i10) {
            long j10 = this.q1ORKN;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.uTIfLNK0;
            this.eszJ2B0a.osx7Pl0E(j10, z10 ? 1 : 0, (int) (this.aXYSYCVY - this.qLLw0g), i10, null);
        }
    }

    public Gyx10a(ItX6BnZf itX6BnZf) {
        this.eszJ2B0a = itX6BnZf;
    }

    private void aXYSYCVY() {
        t3jmd7k.MY3jR.oZ7qYn(this.eLbhX59K);
        YcaGN.zPJpxWz(this.zDWsfFRp);
    }

    private void dUI84(long j10, int i10, int i11, long j11) {
        this.zDWsfFRp.eszJ2B0a(j10, i10, this.ivfTYNl);
        if (!this.ivfTYNl) {
            this.dUI84.aXYSYCVY(i11);
            this.oZ7qYn.aXYSYCVY(i11);
            this.rjljd6i.aXYSYCVY(i11);
            if (this.dUI84.eLbhX59K() && this.oZ7qYn.eLbhX59K() && this.rjljd6i.eLbhX59K()) {
                this.eLbhX59K.aXYSYCVY(rjljd6i(this.aXYSYCVY, this.dUI84, this.oZ7qYn, this.rjljd6i));
                this.ivfTYNl = true;
            }
        }
        if (this.zPJpxWz.aXYSYCVY(i11)) {
            JmXmcSi jmXmcSi = this.zPJpxWz;
            this.uYRSwDm.ydGaB1bU(this.zPJpxWz.zDWsfFRp, t3jmd7k.H8UuVVi.rJCQt16(jmXmcSi.zDWsfFRp, jmXmcSi.ivfTYNl));
            this.uYRSwDm.sVizei(5);
            this.eszJ2B0a.eszJ2B0a(j11, this.uYRSwDm);
        }
        if (this.qLLw0g.aXYSYCVY(i11)) {
            JmXmcSi jmXmcSi2 = this.qLLw0g;
            this.uYRSwDm.ydGaB1bU(this.qLLw0g.zDWsfFRp, t3jmd7k.H8UuVVi.rJCQt16(jmXmcSi2.zDWsfFRp, jmXmcSi2.ivfTYNl));
            this.uYRSwDm.sVizei(5);
            this.eszJ2B0a.eszJ2B0a(j11, this.uYRSwDm);
        }
    }

    private void oZ7qYn(byte[] bArr, int i10, int i11) {
        this.zDWsfFRp.ivfTYNl(bArr, i10, i11);
        if (!this.ivfTYNl) {
            this.dUI84.eszJ2B0a(bArr, i10, i11);
            this.oZ7qYn.eszJ2B0a(bArr, i10, i11);
            this.rjljd6i.eszJ2B0a(bArr, i10, i11);
        }
        this.zPJpxWz.eszJ2B0a(bArr, i10, i11);
        this.qLLw0g.eszJ2B0a(bArr, i10, i11);
    }

    public static void qLLw0g(t3jmd7k.EY5bX eY5bX) {
        int iOZ7qYn = eY5bX.oZ7qYn();
        boolean zZDWsfFRp = false;
        int i10 = 0;
        for (int i11 = 0; i11 < iOZ7qYn; i11++) {
            if (i11 != 0) {
                zZDWsfFRp = eY5bX.zDWsfFRp();
            }
            if (zZDWsfFRp) {
                eY5bX.qLLw0g();
                eY5bX.oZ7qYn();
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (eY5bX.zDWsfFRp()) {
                        eY5bX.qLLw0g();
                    }
                }
            } else {
                int iOZ7qYn2 = eY5bX.oZ7qYn();
                int iOZ7qYn3 = eY5bX.oZ7qYn();
                int i13 = iOZ7qYn2 + iOZ7qYn3;
                for (int i14 = 0; i14 < iOZ7qYn2; i14++) {
                    eY5bX.oZ7qYn();
                    eY5bX.qLLw0g();
                }
                for (int i15 = 0; i15 < iOZ7qYn3; i15++) {
                    eY5bX.oZ7qYn();
                    eY5bX.qLLw0g();
                }
                i10 = i13;
            }
        }
    }

    public static LzHtV rjljd6i(String str, JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2, JmXmcSi jmXmcSi3) {
        int i10 = jmXmcSi.ivfTYNl;
        byte[] bArr = new byte[jmXmcSi2.ivfTYNl + i10 + jmXmcSi3.ivfTYNl];
        System.arraycopy(jmXmcSi.zDWsfFRp, 0, bArr, 0, i10);
        System.arraycopy(jmXmcSi2.zDWsfFRp, 0, bArr, jmXmcSi.ivfTYNl, jmXmcSi2.ivfTYNl);
        System.arraycopy(jmXmcSi3.zDWsfFRp, 0, bArr, jmXmcSi.ivfTYNl + jmXmcSi2.ivfTYNl, jmXmcSi3.ivfTYNl);
        t3jmd7k.EY5bX eY5bX = new t3jmd7k.EY5bX(jmXmcSi2.zDWsfFRp, 0, jmXmcSi2.ivfTYNl);
        eY5bX.q1ORKN(44);
        int iIvfTYNl = eY5bX.ivfTYNl(3);
        eY5bX.qLLw0g();
        int iIvfTYNl2 = eY5bX.ivfTYNl(2);
        boolean zZDWsfFRp = eY5bX.zDWsfFRp();
        int iIvfTYNl3 = eY5bX.ivfTYNl(5);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= 32) {
                break;
            }
            if (eY5bX.zDWsfFRp()) {
                i12 |= 1 << i11;
            }
            i11++;
        }
        int i13 = i12;
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = eY5bX.ivfTYNl(8);
        }
        int iIvfTYNl4 = eY5bX.ivfTYNl(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iIvfTYNl; i16++) {
            if (eY5bX.zDWsfFRp()) {
                i15 += 89;
            }
            if (eY5bX.zDWsfFRp()) {
                i15 += 8;
            }
        }
        eY5bX.q1ORKN(i15);
        if (iIvfTYNl > 0) {
            eY5bX.q1ORKN((8 - iIvfTYNl) * 2);
        }
        eY5bX.oZ7qYn();
        int iOZ7qYn = eY5bX.oZ7qYn();
        if (iOZ7qYn == 3) {
            eY5bX.qLLw0g();
        }
        int iOZ7qYn2 = eY5bX.oZ7qYn();
        int iOZ7qYn3 = eY5bX.oZ7qYn();
        if (eY5bX.zDWsfFRp()) {
            int iOZ7qYn4 = eY5bX.oZ7qYn();
            int iOZ7qYn5 = eY5bX.oZ7qYn();
            int iOZ7qYn6 = eY5bX.oZ7qYn();
            int iOZ7qYn7 = eY5bX.oZ7qYn();
            iOZ7qYn2 -= ((iOZ7qYn == 1 || iOZ7qYn == 2) ? 2 : 1) * (iOZ7qYn4 + iOZ7qYn5);
            iOZ7qYn3 -= (iOZ7qYn == 1 ? 2 : 1) * (iOZ7qYn6 + iOZ7qYn7);
        }
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        int iOZ7qYn8 = eY5bX.oZ7qYn();
        for (int i17 = eY5bX.zDWsfFRp() ? 0 : iIvfTYNl; i17 <= iIvfTYNl; i17++) {
            eY5bX.oZ7qYn();
            eY5bX.oZ7qYn();
            eY5bX.oZ7qYn();
        }
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        if (eY5bX.zDWsfFRp() && eY5bX.zDWsfFRp()) {
            zPJpxWz(eY5bX);
        }
        eY5bX.q1ORKN(2);
        if (eY5bX.zDWsfFRp()) {
            eY5bX.q1ORKN(8);
            eY5bX.oZ7qYn();
            eY5bX.oZ7qYn();
            eY5bX.qLLw0g();
        }
        qLLw0g(eY5bX);
        if (eY5bX.zDWsfFRp()) {
            for (int i18 = 0; i18 < eY5bX.oZ7qYn(); i18++) {
                eY5bX.q1ORKN(iOZ7qYn8 + 5);
            }
        }
        eY5bX.q1ORKN(2);
        float f10 = 1.0f;
        if (eY5bX.zDWsfFRp()) {
            if (eY5bX.zDWsfFRp()) {
                int iIvfTYNl5 = eY5bX.ivfTYNl(8);
                if (iIvfTYNl5 == 255) {
                    int iIvfTYNl6 = eY5bX.ivfTYNl(16);
                    int iIvfTYNl7 = eY5bX.ivfTYNl(16);
                    if (iIvfTYNl6 != 0 && iIvfTYNl7 != 0) {
                        f10 = iIvfTYNl6 / iIvfTYNl7;
                    }
                } else {
                    float[] fArr = t3jmd7k.H8UuVVi.aXYSYCVY;
                    if (iIvfTYNl5 < fArr.length) {
                        f10 = fArr[iIvfTYNl5];
                    } else {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Unexpected aspect_ratio_idc value: ");
                        sb2.append(iIvfTYNl5);
                        t3jmd7k.O5Z56VT6.rjljd6i("H265Reader", sb2.toString());
                    }
                }
            }
            if (eY5bX.zDWsfFRp()) {
                eY5bX.qLLw0g();
            }
            if (eY5bX.zDWsfFRp()) {
                eY5bX.q1ORKN(4);
                if (eY5bX.zDWsfFRp()) {
                    eY5bX.q1ORKN(24);
                }
            }
            if (eY5bX.zDWsfFRp()) {
                eY5bX.oZ7qYn();
                eY5bX.oZ7qYn();
            }
            eY5bX.qLLw0g();
            if (eY5bX.zDWsfFRp()) {
                iOZ7qYn3 *= 2;
            }
        }
        return new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("video/hevc").ceTXybVl(t3jmd7k.N1vNRFSd.eLbhX59K(iIvfTYNl2, zZDWsfFRp, iIvfTYNl3, i13, iArr, iIvfTYNl4)).supclA(iOZ7qYn2).sVizei(iOZ7qYn3).akPTh9t(f10).hOK23P5(Collections.singletonList(bArr)).gA0EO();
    }

    public static void zPJpxWz(t3jmd7k.EY5bX eY5bX) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (eY5bX.zDWsfFRp()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        eY5bX.dUI84();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        eY5bX.dUI84();
                    }
                } else {
                    eY5bX.oZ7qYn();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.q1ORKN = 0L;
        this.uTIfLNK0 = -9223372036854775807L;
        t3jmd7k.H8UuVVi.eszJ2B0a(this.osx7Pl0E);
        this.dUI84.zDWsfFRp();
        this.oZ7qYn.zDWsfFRp();
        this.rjljd6i.zDWsfFRp();
        this.zPJpxWz.zDWsfFRp();
        this.qLLw0g.zDWsfFRp();
        MY3jR mY3jR = this.zDWsfFRp;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E();
        }
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        aXYSYCVY();
        while (zKBAd.eszJ2B0a() > 0) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int iOsx7Pl0E = zKBAd.osx7Pl0E();
            byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
            this.q1ORKN += (long) zKBAd.eszJ2B0a();
            this.eLbhX59K.eLbhX59K(zKBAd, zKBAd.eszJ2B0a());
            while (iIvfTYNl < iOsx7Pl0E) {
                int iELbhX59K = t3jmd7k.H8UuVVi.eLbhX59K(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E, this.osx7Pl0E);
                if (iELbhX59K == iOsx7Pl0E) {
                    oZ7qYn(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E);
                    return;
                }
                int iIvfTYNl2 = t3jmd7k.H8UuVVi.ivfTYNl(bArrZDWsfFRp, iELbhX59K);
                int i10 = iELbhX59K - iIvfTYNl;
                if (i10 > 0) {
                    oZ7qYn(bArrZDWsfFRp, iIvfTYNl, iELbhX59K);
                }
                int i11 = iOsx7Pl0E - iELbhX59K;
                long j10 = this.q1ORKN - ((long) i11);
                dUI84(j10, i11, i10 < 0 ? -i10 : 0, this.uTIfLNK0);
                q1ORKN(j10, i11, iIvfTYNl2, this.uTIfLNK0);
                iIvfTYNl = iELbhX59K + 3;
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.aXYSYCVY = lNd998w.aXYSYCVY();
        l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 2);
        this.eLbhX59K = lksRT6RJCQt16;
        this.zDWsfFRp = new MY3jR(lksRT6RJCQt16);
        this.eszJ2B0a.aXYSYCVY(jqavh, lNd998w);
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.uTIfLNK0 = j10;
        }
    }

    public final void q1ORKN(long j10, int i10, int i11, long j11) {
        this.zDWsfFRp.dUI84(j10, i10, i11, j11, this.ivfTYNl);
        if (!this.ivfTYNl) {
            this.dUI84.ivfTYNl(i11);
            this.oZ7qYn.ivfTYNl(i11);
            this.rjljd6i.ivfTYNl(i11);
        }
        this.zPJpxWz.ivfTYNl(i11);
        this.qLLw0g.ivfTYNl(i11);
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
