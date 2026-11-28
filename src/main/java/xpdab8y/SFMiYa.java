package xpdab8y;

import android.util.Pair;
import com.google.android.exoplayer2.LzHtV;
import java.util.Arrays;
import java.util.Collections;
import kotlin.UByte;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa implements VVpVRy {
    public static final double[] rJCQt16 = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public l1vhbl.LksRT6 aXYSYCVY;
    public final MY3jR dUI84;
    public final I1KGSb0S eLbhX59K;
    public String eszJ2B0a;
    public final JmXmcSi ivfTYNl;
    public boolean mTWLV;
    public long oZ7qYn;
    public final boolean[] osx7Pl0E;
    public long q1ORKN;
    public long qLLw0g;
    public boolean rjljd6i;
    public long uTIfLNK0;
    public long uYRSwDm;
    public boolean yxejkub;
    public final t3jmd7k.ZKBAd zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final byte[] ivfTYNl = {0, 0, 1};
        public int aXYSYCVY;
        public int eLbhX59K;
        public boolean eszJ2B0a;
        public byte[] zDWsfFRp;

        public MY3jR(int i10) {
            this.zDWsfFRp = new byte[i10];
        }

        public boolean aXYSYCVY(int i10, int i11) {
            if (this.eszJ2B0a) {
                int i12 = this.aXYSYCVY - i11;
                this.aXYSYCVY = i12;
                if (this.eLbhX59K != 0 || i10 != 181) {
                    this.eszJ2B0a = false;
                    return true;
                }
                this.eLbhX59K = i12;
            } else if (i10 == 179) {
                this.eszJ2B0a = true;
            }
            byte[] bArr = ivfTYNl;
            eszJ2B0a(bArr, 0, bArr.length);
            return false;
        }

        public void eLbhX59K() {
            this.eszJ2B0a = false;
            this.aXYSYCVY = 0;
            this.eLbhX59K = 0;
        }

        public void eszJ2B0a(byte[] bArr, int i10, int i11) {
            if (this.eszJ2B0a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.zDWsfFRp;
                int length = bArr2.length;
                int i13 = this.aXYSYCVY;
                if (length < i13 + i12) {
                    this.zDWsfFRp = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.zDWsfFRp, this.aXYSYCVY, i12);
                this.aXYSYCVY += i12;
            }
        }
    }

    public SFMiYa() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    public static Pair aXYSYCVY(MY3jR mY3jR, String str) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(mY3jR.zDWsfFRp, mY3jR.aXYSYCVY);
        int i14 = bArrCopyOf[4] & UByte.MAX_VALUE;
        byte b10 = bArrCopyOf[5];
        int i15 = (i14 << 4) | ((b10 & UByte.MAX_VALUE) >> 4);
        int i16 = ((b10 & 15) << 8) | (bArrCopyOf[6] & UByte.MAX_VALUE);
        int i17 = (bArrCopyOf[7] & 240) >> 4;
        if (i17 == 2) {
            f10 = i16 * 4;
            i10 = i15 * 3;
        } else {
            if (i17 != 3) {
                if (i17 != 4) {
                    f11 = 1.0f;
                } else {
                    f10 = i16 * 121;
                    i10 = i15 * 100;
                }
                LzHtV lzHtVGA0EO = new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("video/mpeg2").supclA(i15).sVizei(i16).akPTh9t(f11).hOK23P5(Collections.singletonList(bArrCopyOf)).gA0EO();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = rJCQt16;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[mY3jR.eLbhX59K + 9];
                        i12 = (b11 & 96) >> 5;
                        i13 = b11 & 31;
                        if (i12 != i13) {
                            d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                return Pair.create(lzHtVGA0EO, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        LzHtV lzHtVGA0EO2 = new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("video/mpeg2").supclA(i15).sVizei(i16).akPTh9t(f11).hOK23P5(Collections.singletonList(bArrCopyOf)).gA0EO();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = rJCQt16;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[mY3jR.eLbhX59K + 9];
                i12 = (b12 & 96) >> 5;
                i13 = b12 & 31;
                if (i12 != i13) {
                    d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                }
                j10 = (long) (1000000.0d / d10);
            } else {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return Pair.create(lzHtVGA0EO2, Long.valueOf(j10));
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        t3jmd7k.H8UuVVi.eszJ2B0a(this.osx7Pl0E);
        this.dUI84.eLbhX59K();
        JmXmcSi jmXmcSi = this.ivfTYNl;
        if (jmXmcSi != null) {
            jmXmcSi.zDWsfFRp();
        }
        this.oZ7qYn = 0L;
        this.rjljd6i = false;
        this.q1ORKN = -9223372036854775807L;
        this.uYRSwDm = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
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
    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        boolean z10;
        int i10;
        t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY);
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        this.oZ7qYn += (long) zKBAd.eszJ2B0a();
        this.aXYSYCVY.eLbhX59K(zKBAd, zKBAd.eszJ2B0a());
        while (true) {
            int iELbhX59K = t3jmd7k.H8UuVVi.eLbhX59K(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E, this.osx7Pl0E);
            if (iELbhX59K == iOsx7Pl0E) {
                break;
            }
            int i11 = iELbhX59K + 3;
            int i12 = zKBAd.zDWsfFRp()[i11] & UByte.MAX_VALUE;
            int i13 = iELbhX59K - iIvfTYNl;
            if (!this.zPJpxWz) {
                if (i13 > 0) {
                    this.dUI84.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iELbhX59K);
                }
                if (this.dUI84.aXYSYCVY(i12, i13 < 0 ? -i13 : 0)) {
                    Pair pairAXYSYCVY = aXYSYCVY(this.dUI84, (String) t3jmd7k.MY3jR.ivfTYNl(this.eszJ2B0a));
                    this.aXYSYCVY.aXYSYCVY((LzHtV) pairAXYSYCVY.first);
                    this.qLLw0g = ((Long) pairAXYSYCVY.second).longValue();
                    this.zPJpxWz = true;
                }
            }
            JmXmcSi jmXmcSi = this.ivfTYNl;
            if (jmXmcSi != null) {
                if (i13 > 0) {
                    jmXmcSi.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iELbhX59K);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.ivfTYNl.aXYSYCVY(i10)) {
                    JmXmcSi jmXmcSi2 = this.ivfTYNl;
                    ((t3jmd7k.ZKBAd) YcaGN.zPJpxWz(this.zDWsfFRp)).ydGaB1bU(this.ivfTYNl.zDWsfFRp, t3jmd7k.H8UuVVi.rJCQt16(jmXmcSi2.zDWsfFRp, jmXmcSi2.ivfTYNl));
                    ((I1KGSb0S) YcaGN.zPJpxWz(this.eLbhX59K)).eszJ2B0a(this.uYRSwDm, this.zDWsfFRp);
                }
                if (i12 == 178 && zKBAd.zDWsfFRp()[iELbhX59K + 2] == 1) {
                    this.ivfTYNl.ivfTYNl(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iOsx7Pl0E - iELbhX59K;
                if (this.mTWLV && this.zPJpxWz) {
                    long j10 = this.uYRSwDm;
                    if (j10 != -9223372036854775807L) {
                        this.aXYSYCVY.osx7Pl0E(j10, this.yxejkub ? 1 : 0, ((int) (this.oZ7qYn - this.uTIfLNK0)) - i14, i14, null);
                    }
                }
                if (!this.rjljd6i || this.mTWLV) {
                    this.uTIfLNK0 = this.oZ7qYn - ((long) i14);
                    long j11 = this.q1ORKN;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.uYRSwDm;
                        j11 = j12 != -9223372036854775807L ? j12 + this.qLLw0g : -9223372036854775807L;
                    }
                    this.uYRSwDm = j11;
                    this.yxejkub = false;
                    this.q1ORKN = -9223372036854775807L;
                    z10 = true;
                    this.rjljd6i = true;
                } else {
                    z10 = true;
                }
                this.mTWLV = i12 == 0 ? z10 : false;
            } else {
                if (i12 == 184) {
                    this.yxejkub = true;
                }
                iOsx7Pl0E = iOsx7Pl0E;
            }
            iOsx7Pl0E = iOsx7Pl0E;
            iIvfTYNl = i11;
        }
        if (!this.zPJpxWz) {
            this.dUI84.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E);
        }
        JmXmcSi jmXmcSi3 = this.ivfTYNl;
        if (jmXmcSi3 != null) {
            jmXmcSi3.eszJ2B0a(bArrZDWsfFRp, iIvfTYNl, iOsx7Pl0E);
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        this.eszJ2B0a = lNd998w.aXYSYCVY();
        this.aXYSYCVY = jqavh.rJCQt16(lNd998w.eLbhX59K(), 2);
        I1KGSb0S i1KGSb0S = this.eLbhX59K;
        if (i1KGSb0S != null) {
            i1KGSb0S.aXYSYCVY(jqavh, lNd998w);
        }
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        this.q1ORKN = j10;
    }

    public SFMiYa(I1KGSb0S i1KGSb0S) {
        this.eLbhX59K = i1KGSb0S;
        this.osx7Pl0E = new boolean[4];
        this.dUI84 = new MY3jR(128);
        if (i1KGSb0S != null) {
            this.ivfTYNl = new JmXmcSi(178, 128);
            this.zDWsfFRp = new t3jmd7k.ZKBAd();
        } else {
            this.ivfTYNl = null;
            this.zDWsfFRp = null;
        }
        this.q1ORKN = -9223372036854775807L;
        this.uYRSwDm = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
    }
}
