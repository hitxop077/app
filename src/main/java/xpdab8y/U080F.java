package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import java.util.Arrays;
import java.util.Collections;
import kotlin.UByte;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F implements VVpVRy {
    public static final float[] q1ORKN = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final t3jmd7k.ZKBAd aXYSYCVY;
    public long dUI84;
    public final I1KGSb0S eszJ2B0a;
    public final JmXmcSi ivfTYNl;
    public String oZ7qYn;
    public AAnYcst osx7Pl0E;
    public l1vhbl.LksRT6 rjljd6i;
    public boolean zPJpxWz;
    public final boolean[] eLbhX59K = new boolean[4];
    public final MY3jR zDWsfFRp = new MY3jR(128);
    public long qLLw0g = -9223372036854775807L;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public boolean aXYSYCVY;
        public long dUI84;
        public boolean eLbhX59K;
        public final l1vhbl.LksRT6 eszJ2B0a;
        public int ivfTYNl;
        public long oZ7qYn;
        public int osx7Pl0E;
        public boolean zDWsfFRp;

        public AAnYcst(l1vhbl.LksRT6 lksRT6) {
            this.eszJ2B0a = lksRT6;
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
        public void aXYSYCVY(long j10, int i10, boolean z10) {
            if (this.ivfTYNl == 182 && z10 && this.aXYSYCVY) {
                long j11 = this.oZ7qYn;
                if (j11 != -9223372036854775807L) {
                    this.eszJ2B0a.osx7Pl0E(j11, this.zDWsfFRp ? 1 : 0, (int) (j10 - this.dUI84), i10, null);
                }
            }
            if (this.ivfTYNl != 179) {
                this.dUI84 = j10;
            }
        }

        public void eLbhX59K(int i10, long j10) {
            this.ivfTYNl = i10;
            this.zDWsfFRp = false;
            this.aXYSYCVY = i10 == 182 || i10 == 179;
            this.eLbhX59K = i10 == 182;
            this.osx7Pl0E = 0;
            this.oZ7qYn = j10;
        }

        public void eszJ2B0a(byte[] bArr, int i10, int i11) {
            if (this.eLbhX59K) {
                int i12 = this.osx7Pl0E;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.osx7Pl0E = i12 + (i11 - i10);
                } else {
                    this.zDWsfFRp = ((bArr[i13] & 192) >> 6) == 0;
                    this.eLbhX59K = false;
                }
            }
        }

        public void zDWsfFRp() {
            this.aXYSYCVY = false;
            this.eLbhX59K = false;
            this.zDWsfFRp = false;
            this.ivfTYNl = -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final byte[] osx7Pl0E = {0, 0, 1};
        public int aXYSYCVY;
        public int eLbhX59K;
        public boolean eszJ2B0a;
        public byte[] ivfTYNl;
        public int zDWsfFRp;

        public MY3jR(int i10) {
            this.ivfTYNl = new byte[i10];
        }

        public boolean aXYSYCVY(int i10, int i11) {
            int i12 = this.aXYSYCVY;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.eLbhX59K -= i11;
                                this.eszJ2B0a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Unexpected start code value");
                            eLbhX59K();
                        } else {
                            this.zDWsfFRp = this.eLbhX59K;
                            this.aXYSYCVY = 4;
                        }
                    } else if (i10 > 31) {
                        t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Unexpected start code value");
                        eLbhX59K();
                    } else {
                        this.aXYSYCVY = 3;
                    }
                } else if (i10 != 181) {
                    t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Unexpected start code value");
                    eLbhX59K();
                } else {
                    this.aXYSYCVY = 2;
                }
            } else if (i10 == 176) {
                this.aXYSYCVY = 1;
                this.eszJ2B0a = true;
            }
            byte[] bArr = osx7Pl0E;
            eszJ2B0a(bArr, 0, bArr.length);
            return false;
        }

        public void eLbhX59K() {
            this.eszJ2B0a = false;
            this.eLbhX59K = 0;
            this.aXYSYCVY = 0;
        }

        public void eszJ2B0a(byte[] bArr, int i10, int i11) {
            if (this.eszJ2B0a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.ivfTYNl;
                int length = bArr2.length;
                int i13 = this.eLbhX59K;
                if (length < i13 + i12) {
                    this.ivfTYNl = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.ivfTYNl, this.eLbhX59K, i12);
                this.eLbhX59K += i12;
            }
        }
    }

    public U080F(I1KGSb0S i1KGSb0S) {
        this.eszJ2B0a = i1KGSb0S;
        if (i1KGSb0S != null) {
            this.ivfTYNl = new JmXmcSi(178, 128);
            this.aXYSYCVY = new t3jmd7k.ZKBAd();
        } else {
            this.ivfTYNl = null;
            this.aXYSYCVY = null;
        }
    }

    public static LzHtV aXYSYCVY(MY3jR mY3jR, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(mY3jR.ivfTYNl, mY3jR.eLbhX59K);
        t3jmd7k.GMtmhHQ gMtmhHQ = new t3jmd7k.GMtmhHQ(bArrCopyOf);
        gMtmhHQ.rtsRj(i10);
        gMtmhHQ.rtsRj(4);
        gMtmhHQ.rJCQt16();
        gMtmhHQ.jAM6dcNA(8);
        if (gMtmhHQ.dUI84()) {
            gMtmhHQ.jAM6dcNA(4);
            gMtmhHQ.jAM6dcNA(3);
        }
        int iOZ7qYn = gMtmhHQ.oZ7qYn(4);
        float f10 = 1.0f;
        if (iOZ7qYn == 15) {
            int iOZ7qYn2 = gMtmhHQ.oZ7qYn(8);
            int iOZ7qYn3 = gMtmhHQ.oZ7qYn(8);
            if (iOZ7qYn3 == 0) {
                t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iOZ7qYn2 / iOZ7qYn3;
            }
        } else {
            float[] fArr = q1ORKN;
            if (iOZ7qYn < fArr.length) {
                f10 = fArr[iOZ7qYn];
            } else {
                t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (gMtmhHQ.dUI84()) {
            gMtmhHQ.jAM6dcNA(2);
            gMtmhHQ.jAM6dcNA(1);
            if (gMtmhHQ.dUI84()) {
                gMtmhHQ.jAM6dcNA(15);
                gMtmhHQ.rJCQt16();
                gMtmhHQ.jAM6dcNA(15);
                gMtmhHQ.rJCQt16();
                gMtmhHQ.jAM6dcNA(15);
                gMtmhHQ.rJCQt16();
                gMtmhHQ.jAM6dcNA(3);
                gMtmhHQ.jAM6dcNA(11);
                gMtmhHQ.rJCQt16();
                gMtmhHQ.jAM6dcNA(15);
                gMtmhHQ.rJCQt16();
            }
        }
        if (gMtmhHQ.oZ7qYn(2) != 0) {
            t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Unhandled video object layer shape");
        }
        gMtmhHQ.rJCQt16();
        int iOZ7qYn4 = gMtmhHQ.oZ7qYn(16);
        gMtmhHQ.rJCQt16();
        if (gMtmhHQ.dUI84()) {
            if (iOZ7qYn4 == 0) {
                t3jmd7k.O5Z56VT6.rjljd6i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iOZ7qYn4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                gMtmhHQ.jAM6dcNA(i11);
            }
        }
        gMtmhHQ.rJCQt16();
        int iOZ7qYn5 = gMtmhHQ.oZ7qYn(13);
        gMtmhHQ.rJCQt16();
        int iOZ7qYn6 = gMtmhHQ.oZ7qYn(13);
        gMtmhHQ.rJCQt16();
        gMtmhHQ.rJCQt16();
        return new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("video/mp4v-es").supclA(iOZ7qYn5).sVizei(iOZ7qYn6).akPTh9t(f10).hOK23P5(Collections.singletonList(bArrCopyOf)).gA0EO();
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        t3jmd7k.H8UuVVi.eszJ2B0a(this.eLbhX59K);
        this.zDWsfFRp.eLbhX59K();
        AAnYcst aAnYcst = this.osx7Pl0E;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp();
        }
        JmXmcSi jmXmcSi = this.ivfTYNl;
        if (jmXmcSi != null) {
            jmXmcSi.zDWsfFRp();
        }
        this.dUI84 = 0L;
        this.qLLw0g = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        t3jmd7k.MY3jR.oZ7qYn(this.osx7Pl0E);
        t3jmd7k.MY3jR.oZ7qYn(this.rjljd6i);
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        this.dUI84 += (long) zKBAd.eszJ2B0a();
        this.rjljd6i.eLbhX59K(zKBAd, zKBAd.eszJ2B0a());
        while (true) {
            int iELbhX59K = t3jmd7k.H8UuVVi.eLbhX59K(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E, this.eLbhX59K);
            if (iELbhX59K == iOsx7Pl0E) {
                break;
            }
            int i10 = iELbhX59K + 3;
            int i11 = zKBAd.zDWsfFRp()[i10] & UByte.MAX_VALUE;
            int i12 = iELbhX59K - iIvfTYNl;
            int i13 = 0;
            if (!this.zPJpxWz) {
                if (i12 > 0) {
                    this.zDWsfFRp.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iELbhX59K);
                }
                if (this.zDWsfFRp.aXYSYCVY(i11, i12 < 0 ? -i12 : 0)) {
                    l1vhbl.LksRT6 lksRT6 = this.rjljd6i;
                    MY3jR mY3jR = this.zDWsfFRp;
                    lksRT6.aXYSYCVY(aXYSYCVY(mY3jR, mY3jR.zDWsfFRp, (String) t3jmd7k.MY3jR.ivfTYNl(this.oZ7qYn)));
                    this.zPJpxWz = true;
                }
            }
            this.osx7Pl0E.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iELbhX59K);
            JmXmcSi jmXmcSi = this.ivfTYNl;
            if (jmXmcSi != null) {
                if (i12 > 0) {
                    jmXmcSi.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iELbhX59K);
                } else {
                    i13 = -i12;
                }
                if (this.ivfTYNl.aXYSYCVY(i13)) {
                    JmXmcSi jmXmcSi2 = this.ivfTYNl;
                    ((t3jmd7k.ZKBAd) YcaGN.zPJpxWz(this.aXYSYCVY)).ydGaB1bU(this.ivfTYNl.zDWsfFRp, t3jmd7k.H8UuVVi.rJCQt16(jmXmcSi2.zDWsfFRp, jmXmcSi2.ivfTYNl));
                    ((I1KGSb0S) YcaGN.zPJpxWz(this.eszJ2B0a)).eszJ2B0a(this.qLLw0g, this.aXYSYCVY);
                }
                if (i11 == 178 && zKBAd.zDWsfFRp()[iELbhX59K + 2] == 1) {
                    this.ivfTYNl.ivfTYNl(i11);
                }
            }
            int i14 = iOsx7Pl0E - iELbhX59K;
            this.osx7Pl0E.aXYSYCVY(this.dUI84 - ((long) i14), i14, this.zPJpxWz);
            this.osx7Pl0E.eLbhX59K(i11, this.qLLw0g);
            iIvfTYNl = i10;
        }
        if (!this.zPJpxWz) {
            this.zDWsfFRp.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E);
        }
        this.osx7Pl0E.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E);
        JmXmcSi jmXmcSi3 = this.ivfTYNl;
        if (jmXmcSi3 != null) {
            jmXmcSi3.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E);
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.oZ7qYn = lNd998w.aXYSYCVY();
        l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 2);
        this.rjljd6i = lksRT6RJCQt16;
        this.osx7Pl0E = new AAnYcst(lksRT6RJCQt16);
        I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        if (i1KGSb0S != null) {
            i1KGSb0S.aXYSYCVY(jqavh, lNd998w);
        }
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.qLLw0g = j10;
        }
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
