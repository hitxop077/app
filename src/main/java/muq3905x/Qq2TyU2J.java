package muq3905x;

import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.S9Hj6Bxi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements LksRT6, LksRT6.MY3jR {
    public Kuh1mAB7 dNE3s;
    public LksRT6.MY3jR fdmP9GD;
    public final HicDZW gmzPK;
    public final LksRT6[] njNibPNp;
    public Db8eU7XV vskcqLTQ;
    public final ArrayList zYD7SXW6 = new ArrayList();
    public final HashMap xINpNt2d = new HashMap();
    public final IdentityHashMap vo5p9AUA = new IdentityHashMap();
    public LksRT6[] pz7TsV = new LksRT6[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LksRT6, LksRT6.MY3jR {
        public LksRT6.MY3jR gmzPK;
        public final LksRT6 njNibPNp;
        public final long vo5p9AUA;

        public AAnYcst(LksRT6 lksRT6, long j10) {
            this.njNibPNp = lksRT6;
            this.vo5p9AUA = j10;
        }

        @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
        public long aXYSYCVY() {
            long jAXYSYCVY = this.njNibPNp.aXYSYCVY();
            if (jAXYSYCVY == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return jAXYSYCVY + this.vo5p9AUA;
        }

        @Override // muq3905x.LksRT6.MY3jR
        public void dUI84(LksRT6 lksRT6) {
            ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.gmzPK)).dUI84(this);
        }

        @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
        public void eLbhX59K(long j10) {
            this.njNibPNp.eLbhX59K(j10 - this.vo5p9AUA);
        }

        @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
        public boolean eszJ2B0a(long j10) {
            return this.njNibPNp.eszJ2B0a(j10 - this.vo5p9AUA);
        }

        @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
        public boolean ivfTYNl() {
            return this.njNibPNp.ivfTYNl();
        }

        @Override // muq3905x.LksRT6
        public Db8eU7XV mTWLV() {
            return this.njNibPNp.mTWLV();
        }

        @Override // muq3905x.LksRT6
        public void n84TFkA9(long j10, boolean z10) {
            this.njNibPNp.n84TFkA9(j10 - this.vo5p9AUA, z10);
        }

        @Override // muq3905x.LksRT6
        public void oZ7qYn(LksRT6.MY3jR mY3jR, long j10) {
            this.gmzPK = mY3jR;
            this.njNibPNp.oZ7qYn(this, j10 - this.vo5p9AUA);
        }

        @Override // muq3905x.LksRT6
        public void oyaOvpOs() {
            this.njNibPNp.oyaOvpOs();
        }

        @Override // muq3905x.Kuh1mAB7.MY3jR
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public void osx7Pl0E(LksRT6 lksRT6) {
            ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.gmzPK)).osx7Pl0E(this);
        }

        @Override // muq3905x.LksRT6
        public long qLLw0g() {
            long jQLLw0g = this.njNibPNp.qLLw0g();
            if (jQLLw0g == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return jQLLw0g + this.vo5p9AUA;
        }

        @Override // muq3905x.LksRT6
        public long rjljd6i(long j10) {
            return this.njNibPNp.rjljd6i(j10 - this.vo5p9AUA) + this.vo5p9AUA;
        }

        @Override // muq3905x.LksRT6
        public long rtsRj(long j10, S9Hj6Bxi s9Hj6Bxi) {
            return this.njNibPNp.rtsRj(j10 - this.vo5p9AUA, s9Hj6Bxi) + this.vo5p9AUA;
        }

        @Override // muq3905x.LksRT6
        public long yxejkub(nr8mxeqi.Gyx10a[] gyx10aArr, boolean[] zArr, FsJiNjAN[] fsJiNjANArr, boolean[] zArr2, long j10) {
            FsJiNjAN[] fsJiNjANArr2 = new FsJiNjAN[fsJiNjANArr.length];
            int i10 = 0;
            while (true) {
                FsJiNjAN fsJiNjANIvfTYNl = null;
                if (i10 >= fsJiNjANArr.length) {
                    break;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) fsJiNjANArr[i10];
                if (rfq3aa8 != null) {
                    fsJiNjANIvfTYNl = rfq3aa8.ivfTYNl();
                }
                fsJiNjANArr2[i10] = fsJiNjANIvfTYNl;
                i10++;
            }
            long jYxejkub = this.njNibPNp.yxejkub(gyx10aArr, zArr, fsJiNjANArr2, zArr2, j10 - this.vo5p9AUA);
            for (int i11 = 0; i11 < fsJiNjANArr.length; i11++) {
                FsJiNjAN fsJiNjAN = fsJiNjANArr2[i11];
                if (fsJiNjAN == null) {
                    fsJiNjANArr[i11] = null;
                } else {
                    FsJiNjAN fsJiNjAN2 = fsJiNjANArr[i11];
                    if (fsJiNjAN2 == null || ((RFQ3AA8) fsJiNjAN2).ivfTYNl() != fsJiNjAN) {
                        fsJiNjANArr[i11] = new RFQ3AA8(fsJiNjAN, this.vo5p9AUA);
                    }
                }
            }
            return jYxejkub + this.vo5p9AUA;
        }

        @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
        public long zDWsfFRp() {
            long jZDWsfFRp = this.njNibPNp.zDWsfFRp();
            if (jZDWsfFRp == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return jZDWsfFRp + this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements nr8mxeqi.Gyx10a {
        public final DrXCNOo9 aXYSYCVY;
        public final nr8mxeqi.Gyx10a eszJ2B0a;

        public MY3jR(nr8mxeqi.Gyx10a gyx10a, DrXCNOo9 drXCNOo9) {
            this.eszJ2B0a = gyx10a;
            this.aXYSYCVY = drXCNOo9;
        }

        @Override // nr8mxeqi.AXWzg4r
        public int aXYSYCVY(int i10) {
            return this.eszJ2B0a.aXYSYCVY(i10);
        }

        @Override // nr8mxeqi.Gyx10a
        public void dUI84() {
            this.eszJ2B0a.dUI84();
        }

        @Override // nr8mxeqi.Gyx10a
        public void eLbhX59K() {
            this.eszJ2B0a.eLbhX59K();
        }

        @Override // nr8mxeqi.AXWzg4r
        public int ivfTYNl(int i10) {
            return this.eszJ2B0a.ivfTYNl(i10);
        }

        @Override // nr8mxeqi.AXWzg4r
        public int length() {
            return this.eszJ2B0a.length();
        }

        @Override // nr8mxeqi.Gyx10a
        public LzHtV oZ7qYn() {
            return this.eszJ2B0a.oZ7qYn();
        }

        @Override // nr8mxeqi.AXWzg4r
        public DrXCNOo9 osx7Pl0E() {
            return this.aXYSYCVY;
        }

        @Override // nr8mxeqi.Gyx10a
        public void q1ORKN(boolean z10) {
            this.eszJ2B0a.q1ORKN(z10);
        }

        @Override // nr8mxeqi.Gyx10a
        public void qLLw0g(float f10) {
            this.eszJ2B0a.qLLw0g(f10);
        }

        @Override // nr8mxeqi.Gyx10a
        public void rjljd6i() {
            this.eszJ2B0a.rjljd6i();
        }

        @Override // nr8mxeqi.Gyx10a
        public void zDWsfFRp() {
            this.eszJ2B0a.zDWsfFRp();
        }

        @Override // nr8mxeqi.AXWzg4r
        public LzHtV zPJpxWz(int i10) {
            return this.eszJ2B0a.zPJpxWz(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements FsJiNjAN {
        public final long aXYSYCVY;
        public final FsJiNjAN eszJ2B0a;

        public RFQ3AA8(FsJiNjAN fsJiNjAN, long j10) {
            this.eszJ2B0a = fsJiNjAN;
            this.aXYSYCVY = j10;
        }

        @Override // muq3905x.FsJiNjAN
        public void aXYSYCVY() {
            this.eszJ2B0a.aXYSYCVY();
        }

        @Override // muq3905x.FsJiNjAN
        public int eLbhX59K(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i10) {
            int iELbhX59K = this.eszJ2B0a.eLbhX59K(aNa7XE, w7Cnq5, i10);
            if (iELbhX59K == -4) {
                w7Cnq5.xINpNt2d = Math.max(0L, w7Cnq5.xINpNt2d + this.aXYSYCVY);
            }
            return iELbhX59K;
        }

        @Override // muq3905x.FsJiNjAN
        public boolean eszJ2B0a() {
            return this.eszJ2B0a.eszJ2B0a();
        }

        public FsJiNjAN ivfTYNl() {
            return this.eszJ2B0a;
        }

        @Override // muq3905x.FsJiNjAN
        public int zDWsfFRp(long j10) {
            return this.eszJ2B0a.zDWsfFRp(j10 - this.aXYSYCVY);
        }
    }

    public Qq2TyU2J(HicDZW hicDZW, long[] jArr, LksRT6... lksRT6Arr) {
        this.gmzPK = hicDZW;
        this.njNibPNp = lksRT6Arr;
        this.dNE3s = hicDZW.eszJ2B0a(new Kuh1mAB7[0]);
        for (int i10 = 0; i10 < lksRT6Arr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.njNibPNp[i10] = new AAnYcst(lksRT6Arr[i10], j10);
            }
        }
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long aXYSYCVY() {
        return this.dNE3s.aXYSYCVY();
    }

    @Override // muq3905x.LksRT6.MY3jR
    public void dUI84(LksRT6 lksRT6) {
        this.zYD7SXW6.remove(lksRT6);
        if (!this.zYD7SXW6.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (LksRT6 lksRT7 : this.njNibPNp) {
            i10 += lksRT7.mTWLV().njNibPNp;
        }
        DrXCNOo9[] drXCNOo9Arr = new DrXCNOo9[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            LksRT6[] lksRT6Arr = this.njNibPNp;
            if (i11 >= lksRT6Arr.length) {
                this.vskcqLTQ = new Db8eU7XV(drXCNOo9Arr);
                ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.fdmP9GD)).dUI84(this);
                return;
            }
            Db8eU7XV db8eU7XVMTWLV = lksRT6Arr[i11].mTWLV();
            int i13 = db8eU7XVMTWLV.njNibPNp;
            int i14 = 0;
            while (i14 < i13) {
                DrXCNOo9 drXCNOo9AXYSYCVY = db8eU7XVMTWLV.aXYSYCVY(i14);
                String str = drXCNOo9AXYSYCVY.vo5p9AUA;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12);
                sb2.append(i11);
                sb2.append(p497q7.SFMiYa.COLON);
                sb2.append(str);
                DrXCNOo9 drXCNOo9AXYSYCVY2 = drXCNOo9AXYSYCVY.aXYSYCVY(sb2.toString());
                this.xINpNt2d.put(drXCNOo9AXYSYCVY2, drXCNOo9AXYSYCVY);
                drXCNOo9Arr[i12] = drXCNOo9AXYSYCVY2;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public void eLbhX59K(long j10) {
        this.dNE3s.eLbhX59K(j10);
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean eszJ2B0a(long j10) {
        if (this.zYD7SXW6.isEmpty()) {
            return this.dNE3s.eszJ2B0a(j10);
        }
        int size = this.zYD7SXW6.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((LksRT6) this.zYD7SXW6.get(i10)).eszJ2B0a(j10);
        }
        return false;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean ivfTYNl() {
        return this.dNE3s.ivfTYNl();
    }

    @Override // muq3905x.LksRT6
    public Db8eU7XV mTWLV() {
        return (Db8eU7XV) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ);
    }

    @Override // muq3905x.LksRT6
    public void n84TFkA9(long j10, boolean z10) {
        for (LksRT6 lksRT6 : this.pz7TsV) {
            lksRT6.n84TFkA9(j10, z10);
        }
    }

    @Override // muq3905x.LksRT6
    public void oZ7qYn(LksRT6.MY3jR mY3jR, long j10) {
        this.fdmP9GD = mY3jR;
        Collections.addAll(this.zYD7SXW6, this.njNibPNp);
        for (LksRT6 lksRT6 : this.njNibPNp) {
            lksRT6.oZ7qYn(this, j10);
        }
    }

    @Override // muq3905x.LksRT6
    public void oyaOvpOs() {
        for (LksRT6 lksRT6 : this.njNibPNp) {
            lksRT6.oyaOvpOs();
        }
    }

    @Override // muq3905x.Kuh1mAB7.MY3jR
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void osx7Pl0E(LksRT6 lksRT6) {
        ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.fdmP9GD)).osx7Pl0E(this);
    }

    @Override // muq3905x.LksRT6
    public long qLLw0g() {
        long j10 = -9223372036854775807L;
        for (LksRT6 lksRT6 : this.pz7TsV) {
            long jQLLw0g = lksRT6.qLLw0g();
            if (jQLLw0g == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && lksRT6.rjljd6i(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (LksRT6 lksRT7 : this.pz7TsV) {
                    if (lksRT7 == lksRT6) {
                        break;
                    }
                    if (lksRT7.rjljd6i(jQLLw0g) != jQLLw0g) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = jQLLw0g;
            } else if (jQLLw0g != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // muq3905x.LksRT6
    public long rjljd6i(long j10) {
        long jRjljd6i = this.pz7TsV[0].rjljd6i(j10);
        int i10 = 1;
        while (true) {
            LksRT6[] lksRT6Arr = this.pz7TsV;
            if (i10 >= lksRT6Arr.length) {
                return jRjljd6i;
            }
            if (lksRT6Arr[i10].rjljd6i(jRjljd6i) != jRjljd6i) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // muq3905x.LksRT6
    public long rtsRj(long j10, S9Hj6Bxi s9Hj6Bxi) {
        LksRT6[] lksRT6Arr = this.pz7TsV;
        return (lksRT6Arr.length > 0 ? lksRT6Arr[0] : this.njNibPNp[0]).rtsRj(j10, s9Hj6Bxi);
    }

    @Override // muq3905x.LksRT6
    public long yxejkub(nr8mxeqi.Gyx10a[] gyx10aArr, boolean[] zArr, FsJiNjAN[] fsJiNjANArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[gyx10aArr.length];
        int[] iArr2 = new int[gyx10aArr.length];
        for (int i10 = 0; i10 < gyx10aArr.length; i10++) {
            FsJiNjAN fsJiNjAN = fsJiNjANArr[i10];
            Integer num = fsJiNjAN == null ? null : (Integer) this.vo5p9AUA.get(fsJiNjAN);
            iArr[i10] = num == null ? -1 : num.intValue();
            iArr2[i10] = -1;
            nr8mxeqi.Gyx10a gyx10a = gyx10aArr[i10];
            if (gyx10a != null) {
                DrXCNOo9 drXCNOo9 = (DrXCNOo9) t3jmd7k.MY3jR.ivfTYNl((DrXCNOo9) this.xINpNt2d.get(gyx10a.osx7Pl0E()));
                int i11 = 0;
                while (true) {
                    LksRT6[] lksRT6Arr = this.njNibPNp;
                    if (i11 >= lksRT6Arr.length) {
                        break;
                    }
                    if (lksRT6Arr[i11].mTWLV().eLbhX59K(drXCNOo9) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
        }
        this.vo5p9AUA.clear();
        int length = gyx10aArr.length;
        FsJiNjAN[] fsJiNjANArr2 = new FsJiNjAN[length];
        FsJiNjAN[] fsJiNjANArr3 = new FsJiNjAN[gyx10aArr.length];
        nr8mxeqi.Gyx10a[] gyx10aArr2 = new nr8mxeqi.Gyx10a[gyx10aArr.length];
        ArrayList arrayList = new ArrayList(this.njNibPNp.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.njNibPNp.length) {
            for (int i13 = 0; i13 < gyx10aArr.length; i13++) {
                fsJiNjANArr3[i13] = iArr[i13] == i12 ? fsJiNjANArr[i13] : null;
                if (iArr2[i13] == i12) {
                    nr8mxeqi.Gyx10a gyx10a2 = (nr8mxeqi.Gyx10a) t3jmd7k.MY3jR.ivfTYNl(gyx10aArr[i13]);
                    gyx10aArr2[i13] = new MY3jR(gyx10a2, (DrXCNOo9) t3jmd7k.MY3jR.ivfTYNl((DrXCNOo9) this.xINpNt2d.get(gyx10a2.osx7Pl0E())));
                } else {
                    gyx10aArr2[i13] = null;
                }
            }
            int i14 = i12;
            long jYxejkub = this.njNibPNp[i12].yxejkub(gyx10aArr2, zArr, fsJiNjANArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jYxejkub;
            } else if (jYxejkub != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < gyx10aArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    FsJiNjAN fsJiNjAN2 = (FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(fsJiNjANArr3[i15]);
                    fsJiNjANArr2[i15] = fsJiNjANArr3[i15];
                    this.vo5p9AUA.put(fsJiNjAN2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    t3jmd7k.MY3jR.osx7Pl0E(fsJiNjANArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(this.njNibPNp[i14]);
            }
            i12 = i14 + 1;
        }
        System.arraycopy(fsJiNjANArr2, 0, fsJiNjANArr, 0, length);
        LksRT6[] lksRT6Arr2 = (LksRT6[]) arrayList.toArray(new LksRT6[0]);
        this.pz7TsV = lksRT6Arr2;
        this.dNE3s = this.gmzPK.eszJ2B0a(lksRT6Arr2);
        return j11;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long zDWsfFRp() {
        return this.dNE3s.zDWsfFRp();
    }

    public LksRT6 zPJpxWz(int i10) {
        LksRT6 lksRT6 = this.njNibPNp[i10];
        return lksRT6 instanceof AAnYcst ? ((AAnYcst) lksRT6).njNibPNp : lksRT6;
    }
}
