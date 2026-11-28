package p550s0;

import kotlin.UByte;
import kotlin.UShort;
import kotlin.text.Typography;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final p550s0.LNd998w eszJ2B0a = new p550s0.MY3jR(new byte[]{0}, 1);

    /* JADX INFO: renamed from: s0.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class C2227AAnYcst extends RuntimeException {
        public C2227AAnYcst(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg extends XbU7b {
        public final int zDWsfFRp;

        public GU39Hcg(p550s0.LNd998w lNd998w, int i10, int i11) {
            super(lNd998w, i10, i11);
            this.zDWsfFRp = (int) AAnYcst.yxejkub(this.eszJ2B0a, i10 - i11, i11);
        }

        public int aXYSYCVY() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends Lx1jI {
        public static final HicDZW dUI84 = new HicDZW(AAnYcst.eszJ2B0a, 1, 1, 1);
        public final int osx7Pl0E;

        public HicDZW(p550s0.LNd998w lNd998w, int i10, int i11, int i12) {
            super(lNd998w, i10, i11);
            this.osx7Pl0E = i12;
        }

        @Override // s0.AAnYcst.Lx1jI
        public W7Cnq5 zDWsfFRp(int i10) {
            if (i10 >= aXYSYCVY()) {
                return W7Cnq5.osx7Pl0E;
            }
            return new W7Cnq5(this.eszJ2B0a, this.aXYSYCVY + (i10 * this.eLbhX59K), this.eLbhX59K, 1, this.osx7Pl0E);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH {
        public static long aXYSYCVY(int i10) {
            return ((long) i10) & 4294967295L;
        }

        public static int eLbhX59K(short s10) {
            return s10 & UShort.MAX_VALUE;
        }

        public static int eszJ2B0a(byte b10) {
            return b10 & UByte.MAX_VALUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final HicDZW eszJ2B0a;

        public LNd998w(HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
        }

        public int aXYSYCVY() {
            return this.eszJ2B0a.aXYSYCVY();
        }

        public RFQ3AA8 eszJ2B0a(int i10) {
            if (i10 >= aXYSYCVY()) {
                return RFQ3AA8.zDWsfFRp;
            }
            HicDZW hicDZW = this.eszJ2B0a;
            int i11 = hicDZW.aXYSYCVY + (i10 * hicDZW.eLbhX59K);
            HicDZW hicDZW2 = this.eszJ2B0a;
            p550s0.LNd998w lNd998w = hicDZW2.eszJ2B0a;
            return new RFQ3AA8(lNd998w, AAnYcst.oZ7qYn(lNd998w, i11, hicDZW2.eLbhX59K), 1);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (int i10 = 0; i10 < this.eszJ2B0a.aXYSYCVY(); i10++) {
                this.eszJ2B0a.zDWsfFRp(i10).jAM6dcNA(sb2);
                if (i10 != this.eszJ2B0a.aXYSYCVY() - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("]");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends GU39Hcg {
        public static final Lx1jI ivfTYNl = new Lx1jI(AAnYcst.eszJ2B0a, 1, 1);

        public Lx1jI(p550s0.LNd998w lNd998w, int i10, int i11) {
            super(lNd998w, i10, i11);
        }

        public static Lx1jI eLbhX59K() {
            return ivfTYNl;
        }

        @Override // s0.AAnYcst.GU39Hcg
        public /* bridge */ /* synthetic */ int aXYSYCVY() {
            return super.aXYSYCVY();
        }

        @Override // s0.AAnYcst.XbU7b
        public StringBuilder eszJ2B0a(StringBuilder sb2) {
            sb2.append("[ ");
            int iAXYSYCVY = aXYSYCVY();
            for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
                zDWsfFRp(i10).jAM6dcNA(sb2);
                if (i10 != iAXYSYCVY - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(" ]");
            return sb2;
        }

        @Override // s0.AAnYcst.XbU7b
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        public W7Cnq5 zDWsfFRp(int i10) {
            long jAXYSYCVY = aXYSYCVY();
            long j10 = i10;
            if (j10 >= jAXYSYCVY) {
                return W7Cnq5.osx7Pl0E;
            }
            return new W7Cnq5(this.eszJ2B0a, this.aXYSYCVY + (i10 * this.eLbhX59K), this.eLbhX59K, JQAVH.eszJ2B0a(this.eszJ2B0a.get((int) (((long) this.aXYSYCVY) + (jAXYSYCVY * ((long) this.eLbhX59K)) + j10))));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR extends GU39Hcg {
        public static final MY3jR ivfTYNl = new MY3jR(AAnYcst.eszJ2B0a, 1, 1);

        public MY3jR(p550s0.LNd998w lNd998w, int i10, int i11) {
            super(lNd998w, i10, i11);
        }

        public static MY3jR eLbhX59K() {
            return ivfTYNl;
        }

        @Override // s0.AAnYcst.GU39Hcg
        public /* bridge */ /* synthetic */ int aXYSYCVY() {
            return super.aXYSYCVY();
        }

        @Override // s0.AAnYcst.XbU7b
        public StringBuilder eszJ2B0a(StringBuilder sb2) {
            sb2.append(Typography.quote);
            sb2.append(this.eszJ2B0a.rjljd6i(this.aXYSYCVY, aXYSYCVY()));
            sb2.append(Typography.quote);
            return sb2;
        }

        @Override // s0.AAnYcst.XbU7b
        public String toString() {
            return this.eszJ2B0a.rjljd6i(this.aXYSYCVY, aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends Lx1jI {
        public static final N1vNRFSd dUI84 = new N1vNRFSd(AAnYcst.eszJ2B0a, 1, 1);
        public final byte[] osx7Pl0E;

        public N1vNRFSd(p550s0.LNd998w lNd998w, int i10, int i11) {
            super(lNd998w, i10, i11);
            this.osx7Pl0E = new byte[4];
        }

        public static N1vNRFSd dUI84() {
            return dUI84;
        }

        @Override // s0.AAnYcst.Lx1jI, s0.AAnYcst.XbU7b
        public StringBuilder eszJ2B0a(StringBuilder sb2) {
            sb2.append("{ ");
            LNd998w lNd998wRjljd6i = rjljd6i();
            int iAXYSYCVY = aXYSYCVY();
            Lx1jI lx1jIZPJpxWz = zPJpxWz();
            for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
                sb2.append(Typography.quote);
                sb2.append(lNd998wRjljd6i.eszJ2B0a(i10).toString());
                sb2.append("\" : ");
                sb2.append(lx1jIZPJpxWz.zDWsfFRp(i10).toString());
                if (i10 != iAXYSYCVY - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(" }");
            return sb2;
        }

        public final int ivfTYNl(CharSequence charSequence) {
            int i10 = this.zDWsfFRp - 1;
            int i11 = this.aXYSYCVY;
            int i12 = this.eLbhX59K;
            int i13 = i11 - (i12 * 3);
            int iOZ7qYn = AAnYcst.oZ7qYn(this.eszJ2B0a, i13, i12);
            p550s0.LNd998w lNd998w = this.eszJ2B0a;
            int i14 = this.eLbhX59K;
            int iUTIfLNK0 = AAnYcst.uTIfLNK0(lNd998w, i13 + i14, i14);
            int i15 = 0;
            while (i15 <= i10) {
                int i16 = (i15 + i10) >>> 1;
                int iOsx7Pl0E = osx7Pl0E(AAnYcst.oZ7qYn(this.eszJ2B0a, (i16 * iUTIfLNK0) + iOZ7qYn, iUTIfLNK0), charSequence);
                if (iOsx7Pl0E < 0) {
                    i15 = i16 + 1;
                } else {
                    if (iOsx7Pl0E <= 0) {
                        return i16;
                    }
                    i10 = i16 - 1;
                }
            }
            return -(i15 + 1);
        }

        public W7Cnq5 oZ7qYn(String str) {
            int iIvfTYNl = ivfTYNl(str);
            return (iIvfTYNl < 0 || iIvfTYNl >= this.zDWsfFRp) ? W7Cnq5.osx7Pl0E : zDWsfFRp(iIvfTYNl);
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
        public final int osx7Pl0E(int i10, CharSequence charSequence) {
            int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            int length = charSequence.length();
            int i11 = 0;
            while (i11 < length) {
                byte bCharAt = charSequence.charAt(i11);
                if (bCharAt >= 128) {
                    break;
                }
                byte b10 = this.eszJ2B0a.get(i10);
                if (b10 == 0) {
                    return -bCharAt;
                }
                if (b10 < 0) {
                    break;
                }
                if (((char) b10) != bCharAt) {
                    return b10 - bCharAt;
                }
                i10++;
                i11++;
            }
            while (i10 < iEszJ2B0a) {
                int iEszJ2B0a2 = p550s0.XbU7b.eszJ2B0a(charSequence, i11, this.osx7Pl0E);
                if (iEszJ2B0a2 == 0) {
                    return this.eszJ2B0a.get(i10);
                }
                int i12 = 0;
                while (i12 < iEszJ2B0a2) {
                    int i13 = i10 + 1;
                    byte b11 = this.eszJ2B0a.get(i10);
                    byte b12 = this.osx7Pl0E[i12];
                    if (b11 == 0) {
                        return -b12;
                    }
                    if (b11 != b12) {
                        return b11 - b12;
                    }
                    i12++;
                    i10 = i13;
                }
                i11 += iEszJ2B0a2 == 4 ? 2 : 1;
            }
            return 0;
        }

        public LNd998w rjljd6i() {
            int i10 = this.aXYSYCVY - (this.eLbhX59K * 3);
            p550s0.LNd998w lNd998w = this.eszJ2B0a;
            int iOZ7qYn = AAnYcst.oZ7qYn(lNd998w, i10, this.eLbhX59K);
            p550s0.LNd998w lNd998w2 = this.eszJ2B0a;
            int i11 = this.eLbhX59K;
            return new LNd998w(new HicDZW(lNd998w, iOZ7qYn, AAnYcst.uTIfLNK0(lNd998w2, i10 + i11, i11), 4));
        }

        public Lx1jI zPJpxWz() {
            return new Lx1jI(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends XbU7b {
        public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(AAnYcst.eszJ2B0a, 0, 0);

        public RFQ3AA8(p550s0.LNd998w lNd998w, int i10, int i11) {
            super(lNd998w, i10, i11);
        }

        public static RFQ3AA8 eLbhX59K() {
            return zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return rfq3aa8.aXYSYCVY == this.aXYSYCVY && rfq3aa8.eLbhX59K == this.eLbhX59K;
        }

        @Override // s0.AAnYcst.XbU7b
        public StringBuilder eszJ2B0a(StringBuilder sb2) {
            sb2.append(toString());
            return sb2;
        }

        public int hashCode() {
            return this.aXYSYCVY ^ this.eLbhX59K;
        }

        @Override // s0.AAnYcst.XbU7b
        public String toString() {
            int i10 = this.aXYSYCVY;
            while (this.eszJ2B0a.get(i10) != 0) {
                i10++;
            }
            int i11 = this.aXYSYCVY;
            return this.eszJ2B0a.rjljd6i(i11, i10 - i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public static final W7Cnq5 osx7Pl0E = new W7Cnq5(AAnYcst.eszJ2B0a, 0, 1, 0);
        public int aXYSYCVY;
        public int eLbhX59K;
        public p550s0.LNd998w eszJ2B0a;
        public int ivfTYNl;
        public int zDWsfFRp;

        public W7Cnq5(p550s0.LNd998w lNd998w, int i10, int i11, int i12) {
            this(lNd998w, i10, i11, 1 << (i12 & 3), i12 >> 2);
        }

        public MY3jR aXYSYCVY() {
            if (!qLLw0g() && !mTWLV()) {
                return MY3jR.eLbhX59K();
            }
            p550s0.LNd998w lNd998w = this.eszJ2B0a;
            return new MY3jR(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
        }

        public N1vNRFSd dUI84() {
            if (!uYRSwDm()) {
                return N1vNRFSd.dUI84();
            }
            p550s0.LNd998w lNd998w = this.eszJ2B0a;
            return new N1vNRFSd(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
        }

        public boolean eLbhX59K() {
            if (q1ORKN()) {
                return this.eszJ2B0a.get(this.aXYSYCVY) != 0;
            }
            return rjljd6i() != 0;
        }

        public RFQ3AA8 ivfTYNl() {
            if (!uTIfLNK0()) {
                return RFQ3AA8.eLbhX59K();
            }
            p550s0.LNd998w lNd998w = this.eszJ2B0a;
            return new RFQ3AA8(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
        }

        public StringBuilder jAM6dcNA(StringBuilder sb2) {
            int i10 = this.ivfTYNl;
            if (i10 != 36) {
                switch (i10) {
                    case 0:
                        sb2.append(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
                        return sb2;
                    case 1:
                    case 6:
                        sb2.append(osx7Pl0E());
                        return sb2;
                    case 2:
                    case 7:
                        sb2.append(rjljd6i());
                        return sb2;
                    case 3:
                    case 8:
                        sb2.append(zDWsfFRp());
                        return sb2;
                    case 4:
                        RFQ3AA8 rfq3aa8IvfTYNl = ivfTYNl();
                        sb2.append(Typography.quote);
                        StringBuilder sbEszJ2B0a = rfq3aa8IvfTYNl.eszJ2B0a(sb2);
                        sbEszJ2B0a.append(Typography.quote);
                        return sbEszJ2B0a;
                    case 5:
                        sb2.append(Typography.quote);
                        sb2.append(oZ7qYn());
                        sb2.append(Typography.quote);
                        return sb2;
                    case 9:
                        return dUI84().eszJ2B0a(sb2);
                    case 10:
                        return zPJpxWz().eszJ2B0a(sb2);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new C2227AAnYcst("not_implemented:" + this.ivfTYNl);
                    case 25:
                        return aXYSYCVY().eszJ2B0a(sb2);
                    case 26:
                        sb2.append(eLbhX59K());
                        return sb2;
                    default:
                        return sb2;
                }
            }
            sb2.append(zPJpxWz());
            return sb2;
        }

        public boolean mTWLV() {
            return this.ivfTYNl == 5;
        }

        public String oZ7qYn() {
            if (mTWLV()) {
                int iOZ7qYn = AAnYcst.oZ7qYn(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
                p550s0.LNd998w lNd998w = this.eszJ2B0a;
                int i10 = this.zDWsfFRp;
                return this.eszJ2B0a.rjljd6i(iOZ7qYn, (int) AAnYcst.yxejkub(lNd998w, iOZ7qYn - i10, i10));
            }
            if (!uTIfLNK0()) {
                return "";
            }
            int iOZ7qYn2 = AAnYcst.oZ7qYn(this.eszJ2B0a, this.aXYSYCVY, this.zDWsfFRp);
            int i11 = iOZ7qYn2;
            while (this.eszJ2B0a.get(i11) != 0) {
                i11++;
            }
            return this.eszJ2B0a.rjljd6i(iOZ7qYn2, i11 - iOZ7qYn2);
        }

        public long osx7Pl0E() {
            int i10 = this.ivfTYNl;
            if (i10 == 1) {
                return AAnYcst.uYRSwDm(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 2) {
                return AAnYcst.yxejkub(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 3) {
                return (long) AAnYcst.q1ORKN(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 5) {
                try {
                    return Long.parseLong(oZ7qYn());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i10 == 6) {
                p550s0.LNd998w lNd998w = this.eszJ2B0a;
                return AAnYcst.uYRSwDm(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
            }
            if (i10 == 7) {
                p550s0.LNd998w lNd998w2 = this.eszJ2B0a;
                return AAnYcst.yxejkub(lNd998w2, AAnYcst.oZ7qYn(lNd998w2, this.aXYSYCVY, this.eLbhX59K), this.eLbhX59K);
            }
            if (i10 == 8) {
                p550s0.LNd998w lNd998w3 = this.eszJ2B0a;
                return (long) AAnYcst.q1ORKN(lNd998w3, AAnYcst.oZ7qYn(lNd998w3, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
            }
            if (i10 == 10) {
                return zPJpxWz().aXYSYCVY();
            }
            if (i10 != 26) {
                return 0L;
            }
            return AAnYcst.uTIfLNK0(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public boolean q1ORKN() {
            return this.ivfTYNl == 26;
        }

        public boolean qLLw0g() {
            return this.ivfTYNl == 25;
        }

        public boolean rJCQt16() {
            int i10 = this.ivfTYNl;
            return i10 == 10 || i10 == 9;
        }

        public long rjljd6i() {
            int i10 = this.ivfTYNl;
            if (i10 == 2) {
                return AAnYcst.yxejkub(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 1) {
                return AAnYcst.uYRSwDm(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 3) {
                return (long) AAnYcst.q1ORKN(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 10) {
                return zPJpxWz().aXYSYCVY();
            }
            if (i10 == 26) {
                return AAnYcst.uTIfLNK0(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 5) {
                return Long.parseLong(oZ7qYn());
            }
            if (i10 == 6) {
                p550s0.LNd998w lNd998w = this.eszJ2B0a;
                return AAnYcst.uYRSwDm(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
            }
            if (i10 == 7) {
                p550s0.LNd998w lNd998w2 = this.eszJ2B0a;
                return AAnYcst.yxejkub(lNd998w2, AAnYcst.oZ7qYn(lNd998w2, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
            }
            if (i10 != 8) {
                return 0L;
            }
            p550s0.LNd998w lNd998w3 = this.eszJ2B0a;
            return (long) AAnYcst.q1ORKN(lNd998w3, AAnYcst.oZ7qYn(lNd998w3, this.aXYSYCVY, this.eLbhX59K), this.eLbhX59K);
        }

        public String toString() {
            return jAM6dcNA(new StringBuilder(128)).toString();
        }

        public boolean uTIfLNK0() {
            return this.ivfTYNl == 4;
        }

        public boolean uYRSwDm() {
            return this.ivfTYNl == 9;
        }

        public boolean yxejkub() {
            return this.ivfTYNl == 0;
        }

        public double zDWsfFRp() {
            int i10 = this.ivfTYNl;
            if (i10 == 3) {
                return AAnYcst.q1ORKN(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 == 1) {
                return AAnYcst.uTIfLNK0(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            if (i10 != 2) {
                if (i10 == 5) {
                    return Double.parseDouble(oZ7qYn());
                }
                if (i10 == 6) {
                    p550s0.LNd998w lNd998w = this.eszJ2B0a;
                    return AAnYcst.uTIfLNK0(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
                }
                if (i10 == 7) {
                    p550s0.LNd998w lNd998w2 = this.eszJ2B0a;
                    return AAnYcst.yxejkub(lNd998w2, AAnYcst.oZ7qYn(lNd998w2, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
                }
                if (i10 == 8) {
                    p550s0.LNd998w lNd998w3 = this.eszJ2B0a;
                    return AAnYcst.q1ORKN(lNd998w3, AAnYcst.oZ7qYn(lNd998w3, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
                }
                if (i10 == 10) {
                    return zPJpxWz().aXYSYCVY();
                }
                if (i10 != 26) {
                    return 0.0d;
                }
            }
            return AAnYcst.yxejkub(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public Lx1jI zPJpxWz() {
            if (rJCQt16()) {
                p550s0.LNd998w lNd998w = this.eszJ2B0a;
                return new Lx1jI(lNd998w, AAnYcst.oZ7qYn(lNd998w, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp);
            }
            int i10 = this.ivfTYNl;
            if (i10 == 15) {
                p550s0.LNd998w lNd998w2 = this.eszJ2B0a;
                return new HicDZW(lNd998w2, AAnYcst.oZ7qYn(lNd998w2, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp, 4);
            }
            if (!AAnYcst.zPJpxWz(i10)) {
                return Lx1jI.eLbhX59K();
            }
            p550s0.LNd998w lNd998w3 = this.eszJ2B0a;
            return new HicDZW(lNd998w3, AAnYcst.oZ7qYn(lNd998w3, this.aXYSYCVY, this.eLbhX59K), this.zDWsfFRp, AAnYcst.rJCQt16(this.ivfTYNl));
        }

        public W7Cnq5(p550s0.LNd998w lNd998w, int i10, int i11, int i12, int i13) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = i13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public int aXYSYCVY;
        public int eLbhX59K;
        public p550s0.LNd998w eszJ2B0a;

        public XbU7b(p550s0.LNd998w lNd998w, int i10, int i11) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        public abstract StringBuilder eszJ2B0a(StringBuilder sb2);

        public String toString() {
            return eszJ2B0a(new StringBuilder(128)).toString();
        }
    }

    public static W7Cnq5 dUI84(p550s0.LNd998w lNd998w) {
        int iEszJ2B0a = lNd998w.eszJ2B0a();
        byte b10 = lNd998w.get(iEszJ2B0a - 1);
        int i10 = iEszJ2B0a - 2;
        return new W7Cnq5(lNd998w, i10 - b10, b10, JQAVH.eszJ2B0a(lNd998w.get(i10)));
    }

    public static int mTWLV(int i10, int i11) {
        if (i11 == 0) {
            return i10 + 10;
        }
        if (i11 == 2) {
            return i10 + 15;
        }
        if (i11 == 3) {
            return i10 + 18;
        }
        if (i11 != 4) {
            return 0;
        }
        return i10 + 21;
    }

    public static int oZ7qYn(p550s0.LNd998w lNd998w, int i10, int i11) {
        return (int) (((long) i10) - yxejkub(lNd998w, i10, i11));
    }

    public static double q1ORKN(p550s0.LNd998w lNd998w, int i10, int i11) {
        if (i11 == 4) {
            return lNd998w.getFloat(i10);
        }
        if (i11 != 8) {
            return -1.0d;
        }
        return lNd998w.getDouble(i10);
    }

    public static boolean qLLw0g(int i10) {
        return (i10 >= 1 && i10 <= 4) || i10 == 26;
    }

    public static int rJCQt16(int i10) {
        return i10 - 10;
    }

    public static boolean rjljd6i(int i10) {
        return i10 <= 3 || i10 == 26;
    }

    public static int uTIfLNK0(p550s0.LNd998w lNd998w, int i10, int i11) {
        return (int) uYRSwDm(lNd998w, i10, i11);
    }

    public static long uYRSwDm(p550s0.LNd998w lNd998w, int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = lNd998w.get(i10);
        } else if (i11 == 2) {
            i12 = lNd998w.getShort(i10);
        } else {
            if (i11 != 4) {
                if (i11 != 8) {
                    return -1L;
                }
                return lNd998w.getLong(i10);
            }
            i12 = lNd998w.getInt(i10);
        }
        return i12;
    }

    public static long yxejkub(p550s0.LNd998w lNd998w, int i10, int i11) {
        if (i11 == 1) {
            return JQAVH.eszJ2B0a(lNd998w.get(i10));
        }
        if (i11 == 2) {
            return JQAVH.eLbhX59K(lNd998w.getShort(i10));
        }
        if (i11 == 4) {
            return JQAVH.aXYSYCVY(lNd998w.getInt(i10));
        }
        if (i11 != 8) {
            return -1L;
        }
        return lNd998w.getLong(i10);
    }

    public static boolean zPJpxWz(int i10) {
        return (i10 >= 11 && i10 <= 15) || i10 == 36;
    }
}
