package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FgkUs1 implements NUIvmoc {
    public static final FgkUs1 njNibPNp = new MY3jR();
    public static final NUIvmoc.MY3jR vo5p9AUA = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.XVd5q
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return FgkUs1.aXYSYCVY(bundle);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements NUIvmoc {
        public static final NUIvmoc.MY3jR pz7TsV = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.TEyEX
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return FgkUs1.AAnYcst.eLbhX59K(bundle);
            }
        };
        public boolean fdmP9GD;
        public int gmzPK;
        public Object njNibPNp;
        public Object vo5p9AUA;
        public p7ui0u6.RFQ3AA8 vskcqLTQ = p7ui0u6.RFQ3AA8.vskcqLTQ;
        public long xINpNt2d;
        public long zYD7SXW6;

        public static AAnYcst eLbhX59K(Bundle bundle) {
            int i10 = bundle.getInt(n84TFkA9(0), 0);
            long j10 = bundle.getLong(n84TFkA9(1), -9223372036854775807L);
            long j11 = bundle.getLong(n84TFkA9(2), 0L);
            boolean z10 = bundle.getBoolean(n84TFkA9(3));
            Bundle bundle2 = bundle.getBundle(n84TFkA9(4));
            p7ui0u6.RFQ3AA8 rfq3aa8 = bundle2 != null ? (p7ui0u6.RFQ3AA8) p7ui0u6.RFQ3AA8.dNE3s.eszJ2B0a(bundle2) : p7ui0u6.RFQ3AA8.vskcqLTQ;
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.sMxPLer(null, null, i10, j10, j11, rfq3aa8, z10);
            return aAnYcst;
        }

        private static String n84TFkA9(int i10) {
            return Integer.toString(i10, 36);
        }

        public AAnYcst bsO5Vo(Object obj, Object obj2, int i10, long j10, long j11) {
            return sMxPLer(obj, obj2, i10, j10, j11, p7ui0u6.RFQ3AA8.vskcqLTQ, false);
        }

        public int dUI84(long j10) {
            return this.vskcqLTQ.zDWsfFRp(j10, this.zYD7SXW6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AAnYcst.class.equals(obj.getClass())) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (t3jmd7k.YcaGN.eLbhX59K(this.njNibPNp, aAnYcst.njNibPNp) && t3jmd7k.YcaGN.eLbhX59K(this.vo5p9AUA, aAnYcst.vo5p9AUA) && this.gmzPK == aAnYcst.gmzPK && this.zYD7SXW6 == aAnYcst.zYD7SXW6 && this.xINpNt2d == aAnYcst.xINpNt2d && this.fdmP9GD == aAnYcst.fdmP9GD && t3jmd7k.YcaGN.eLbhX59K(this.vskcqLTQ, aAnYcst.vskcqLTQ)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.njNibPNp;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.vo5p9AUA;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.gmzPK) * 31;
            long j10 = this.zYD7SXW6;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.xINpNt2d;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.fdmP9GD ? 1 : 0)) * 31) + this.vskcqLTQ.hashCode();
        }

        public long ivfTYNl(int i10, int i11) {
            p7ui0u6.RFQ3AA8.MY3jR mY3jRELbhX59K = this.vskcqLTQ.eLbhX59K(i10);
            if (mY3jRELbhX59K.vo5p9AUA != -1) {
                return mY3jRELbhX59K.xINpNt2d[i11];
            }
            return -9223372036854775807L;
        }

        public int jAM6dcNA() {
            return this.vskcqLTQ.xINpNt2d;
        }

        public long mTWLV() {
            return t3jmd7k.YcaGN.rD35B(this.xINpNt2d);
        }

        public int oZ7qYn(long j10) {
            return this.vskcqLTQ.ivfTYNl(j10, this.zYD7SXW6);
        }

        public int osx7Pl0E() {
            return this.vskcqLTQ.vo5p9AUA;
        }

        public boolean oyaOvpOs(int i10) {
            return this.vskcqLTQ.eLbhX59K(i10).vskcqLTQ;
        }

        public long q1ORKN(int i10) {
            return this.vskcqLTQ.eLbhX59K(i10).fdmP9GD;
        }

        public int qLLw0g(int i10, int i11) {
            p7ui0u6.RFQ3AA8.MY3jR mY3jRELbhX59K = this.vskcqLTQ.eLbhX59K(i10);
            if (mY3jRELbhX59K.vo5p9AUA != -1) {
                return mY3jRELbhX59K.zYD7SXW6[i11];
            }
            return 0;
        }

        public long rJCQt16() {
            return this.xINpNt2d;
        }

        public long rjljd6i(int i10) {
            return this.vskcqLTQ.eLbhX59K(i10).njNibPNp;
        }

        public boolean rtsRj(int i10) {
            return !this.vskcqLTQ.eLbhX59K(i10).dUI84();
        }

        public AAnYcst sMxPLer(Object obj, Object obj2, int i10, long j10, long j11, p7ui0u6.RFQ3AA8 rfq3aa8, boolean z10) {
            this.njNibPNp = obj;
            this.vo5p9AUA = obj2;
            this.gmzPK = i10;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = j11;
            this.vskcqLTQ = rfq3aa8;
            this.fdmP9GD = z10;
            return this;
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(n84TFkA9(0), this.gmzPK);
            bundle.putLong(n84TFkA9(1), this.zYD7SXW6);
            bundle.putLong(n84TFkA9(2), this.xINpNt2d);
            bundle.putBoolean(n84TFkA9(3), this.fdmP9GD);
            bundle.putBundle(n84TFkA9(4), this.vskcqLTQ.toBundle());
            return bundle;
        }

        public long uTIfLNK0() {
            return this.zYD7SXW6;
        }

        public int uYRSwDm(int i10) {
            return this.vskcqLTQ.eLbhX59K(i10).ivfTYNl();
        }

        public int yxejkub(int i10, int i11) {
            return this.vskcqLTQ.eLbhX59K(i10).osx7Pl0E(i11);
        }

        public int zDWsfFRp(int i10) {
            return this.vskcqLTQ.eLbhX59K(i10).vo5p9AUA;
        }

        public long zPJpxWz() {
            return this.vskcqLTQ.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements NUIvmoc {
        public long bBHqyf;
        public int cOkM2;
        public boolean ca3iT;
        public boolean dNE3s;
        public long fdmP9GD;
        public boolean i2VlO;
        public boolean pz7TsV;
        public int sRtu3PUY;
        public Object vo5p9AUA;
        public long vskcqLTQ;
        public long xINpNt2d;
        public long xnFvJEz;
        public long ytgMq;
        public Object zYD7SXW6;
        public HUx1xD.W7Cnq5 zigsCJW;
        public static final Object lw3QOa = new Object();
        public static final Object qLTwSRg = new Object();
        public static final HUx1xD kEFka3 = new HUx1xD.RFQ3AA8().zDWsfFRp("com.google.android.exoplayer2.Timeline").dUI84(Uri.EMPTY).eszJ2B0a();
        public static final NUIvmoc.MY3jR nhkrxQ = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.IWF8xU2q
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return FgkUs1.LNd998w.eLbhX59K(bundle);
            }
        };
        public Object njNibPNp = lw3QOa;
        public HUx1xD gmzPK = kEFka3;

        public static LNd998w eLbhX59K(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(zPJpxWz(1));
            HUx1xD hUx1xD = bundle2 != null ? (HUx1xD) HUx1xD.dNE3s.eszJ2B0a(bundle2) : null;
            long j10 = bundle.getLong(zPJpxWz(2), -9223372036854775807L);
            long j11 = bundle.getLong(zPJpxWz(3), -9223372036854775807L);
            long j12 = bundle.getLong(zPJpxWz(4), -9223372036854775807L);
            boolean z10 = bundle.getBoolean(zPJpxWz(5), false);
            boolean z11 = bundle.getBoolean(zPJpxWz(6), false);
            Bundle bundle3 = bundle.getBundle(zPJpxWz(7));
            HUx1xD.W7Cnq5 w7Cnq5 = bundle3 != null ? (HUx1xD.W7Cnq5) HUx1xD.W7Cnq5.vskcqLTQ.eszJ2B0a(bundle3) : null;
            boolean z12 = bundle.getBoolean(zPJpxWz(8), false);
            long j13 = bundle.getLong(zPJpxWz(9), 0L);
            long j14 = bundle.getLong(zPJpxWz(10), -9223372036854775807L);
            int i10 = bundle.getInt(zPJpxWz(11), 0);
            int i11 = bundle.getInt(zPJpxWz(12), 0);
            long j15 = bundle.getLong(zPJpxWz(13), 0L);
            LNd998w lNd998w = new LNd998w();
            lNd998w.qLLw0g(qLTwSRg, hUx1xD, null, j10, j11, j12, z10, z11, w7Cnq5, j13, j14, i10, i11, j15);
            lNd998w.ca3iT = z12;
            return lNd998w;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle q1ORKN(boolean z10) {
            Bundle bundle = new Bundle();
            bundle.putBundle(zPJpxWz(1), (z10 ? HUx1xD.pz7TsV : this.gmzPK).toBundle());
            bundle.putLong(zPJpxWz(2), this.xINpNt2d);
            bundle.putLong(zPJpxWz(3), this.fdmP9GD);
            bundle.putLong(zPJpxWz(4), this.vskcqLTQ);
            bundle.putBoolean(zPJpxWz(5), this.pz7TsV);
            bundle.putBoolean(zPJpxWz(6), this.dNE3s);
            HUx1xD.W7Cnq5 w7Cnq5 = this.zigsCJW;
            if (w7Cnq5 != null) {
                bundle.putBundle(zPJpxWz(7), w7Cnq5.toBundle());
            }
            bundle.putBoolean(zPJpxWz(8), this.ca3iT);
            bundle.putLong(zPJpxWz(9), this.bBHqyf);
            bundle.putLong(zPJpxWz(10), this.xnFvJEz);
            bundle.putInt(zPJpxWz(11), this.cOkM2);
            bundle.putInt(zPJpxWz(12), this.sRtu3PUY);
            bundle.putLong(zPJpxWz(13), this.ytgMq);
            return bundle;
        }

        private static String zPJpxWz(int i10) {
            return Integer.toString(i10, 36);
        }

        public long dUI84() {
            return t3jmd7k.YcaGN.rD35B(this.xnFvJEz);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && LNd998w.class.equals(obj.getClass())) {
                LNd998w lNd998w = (LNd998w) obj;
                if (t3jmd7k.YcaGN.eLbhX59K(this.njNibPNp, lNd998w.njNibPNp) && t3jmd7k.YcaGN.eLbhX59K(this.gmzPK, lNd998w.gmzPK) && t3jmd7k.YcaGN.eLbhX59K(this.zYD7SXW6, lNd998w.zYD7SXW6) && t3jmd7k.YcaGN.eLbhX59K(this.zigsCJW, lNd998w.zigsCJW) && this.xINpNt2d == lNd998w.xINpNt2d && this.fdmP9GD == lNd998w.fdmP9GD && this.vskcqLTQ == lNd998w.vskcqLTQ && this.pz7TsV == lNd998w.pz7TsV && this.dNE3s == lNd998w.dNE3s && this.ca3iT == lNd998w.ca3iT && this.bBHqyf == lNd998w.bBHqyf && this.xnFvJEz == lNd998w.xnFvJEz && this.cOkM2 == lNd998w.cOkM2 && this.sRtu3PUY == lNd998w.sRtu3PUY && this.ytgMq == lNd998w.ytgMq) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.njNibPNp.hashCode()) * 31) + this.gmzPK.hashCode()) * 31;
            Object obj = this.zYD7SXW6;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            HUx1xD.W7Cnq5 w7Cnq5 = this.zigsCJW;
            int iHashCode3 = (iHashCode2 + (w7Cnq5 != null ? w7Cnq5.hashCode() : 0)) * 31;
            long j10 = this.xINpNt2d;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.fdmP9GD;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.vskcqLTQ;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.pz7TsV ? 1 : 0)) * 31) + (this.dNE3s ? 1 : 0)) * 31) + (this.ca3iT ? 1 : 0)) * 31;
            long j13 = this.bBHqyf;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.xnFvJEz;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.cOkM2) * 31) + this.sRtu3PUY) * 31;
            long j15 = this.ytgMq;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public long ivfTYNl() {
            return t3jmd7k.YcaGN.rD35B(this.bBHqyf);
        }

        public long oZ7qYn() {
            return this.ytgMq;
        }

        public long osx7Pl0E() {
            return this.bBHqyf;
        }

        public LNd998w qLLw0g(Object obj, HUx1xD hUx1xD, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, HUx1xD.W7Cnq5 w7Cnq5, long j13, long j14, int i10, int i11, long j15) {
            HUx1xD.GU39Hcg gU39Hcg;
            this.njNibPNp = obj;
            this.gmzPK = hUx1xD != null ? hUx1xD : kEFka3;
            this.vo5p9AUA = (hUx1xD == null || (gU39Hcg = hUx1xD.vo5p9AUA) == null) ? null : gU39Hcg.oZ7qYn;
            this.zYD7SXW6 = obj2;
            this.xINpNt2d = j10;
            this.fdmP9GD = j11;
            this.vskcqLTQ = j12;
            this.pz7TsV = z10;
            this.dNE3s = z11;
            this.i2VlO = w7Cnq5 != null;
            this.zigsCJW = w7Cnq5;
            this.bBHqyf = j13;
            this.xnFvJEz = j14;
            this.cOkM2 = i10;
            this.sRtu3PUY = i11;
            this.ytgMq = j15;
            this.ca3iT = false;
            return this;
        }

        public boolean rjljd6i() {
            t3jmd7k.MY3jR.osx7Pl0E(this.i2VlO == (this.zigsCJW != null));
            return this.zigsCJW != null;
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            return q1ORKN(false);
        }

        public long zDWsfFRp() {
            return t3jmd7k.YcaGN.gOqrBax(this.vskcqLTQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends FgkUs1 {
        @Override // com.google.android.exoplayer2.FgkUs1
        public int osx7Pl0E(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int oyaOvpOs() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public AAnYcst qLLw0g(int i10, AAnYcst aAnYcst, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public Object rJCQt16(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public LNd998w rtsRj(int i10, LNd998w lNd998w, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int uTIfLNK0() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends FgkUs1 {
        public final int[] fdmP9GD;
        public final com.google.common.collect.UhFXwfhx gmzPK;
        public final int[] xINpNt2d;
        public final com.google.common.collect.UhFXwfhx zYD7SXW6;

        public RFQ3AA8(com.google.common.collect.UhFXwfhx uhFXwfhx, com.google.common.collect.UhFXwfhx uhFXwfhx2, int[] iArr) {
            t3jmd7k.MY3jR.eszJ2B0a(uhFXwfhx.size() == iArr.length);
            this.gmzPK = uhFXwfhx;
            this.zYD7SXW6 = uhFXwfhx2;
            this.xINpNt2d = iArr;
            this.fdmP9GD = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.fdmP9GD[iArr[i10]] = i10;
            }
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int dUI84(boolean z10) {
            if (n84TFkA9()) {
                return -1;
            }
            return z10 ? this.xINpNt2d[oyaOvpOs() - 1] : oyaOvpOs() - 1;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int ivfTYNl(boolean z10) {
            if (n84TFkA9()) {
                return -1;
            }
            if (z10) {
                return this.xINpNt2d[0];
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int mTWLV(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != ivfTYNl(z10)) {
                return z10 ? this.xINpNt2d[this.fdmP9GD[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return dUI84(z10);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int osx7Pl0E(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int oyaOvpOs() {
            return this.gmzPK.size();
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public AAnYcst qLLw0g(int i10, AAnYcst aAnYcst, boolean z10) {
            AAnYcst aAnYcst2 = (AAnYcst) this.zYD7SXW6.get(i10);
            aAnYcst.sMxPLer(aAnYcst2.njNibPNp, aAnYcst2.vo5p9AUA, aAnYcst2.gmzPK, aAnYcst2.zYD7SXW6, aAnYcst2.xINpNt2d, aAnYcst2.vskcqLTQ, aAnYcst2.fdmP9GD);
            return aAnYcst;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public Object rJCQt16(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int rjljd6i(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != dUI84(z10)) {
                return z10 ? this.xINpNt2d[this.fdmP9GD[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return ivfTYNl(z10);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public LNd998w rtsRj(int i10, LNd998w lNd998w, long j10) {
            LNd998w lNd998w2 = (LNd998w) this.gmzPK.get(i10);
            lNd998w.qLLw0g(lNd998w2.njNibPNp, lNd998w2.gmzPK, lNd998w2.zYD7SXW6, lNd998w2.xINpNt2d, lNd998w2.fdmP9GD, lNd998w2.vskcqLTQ, lNd998w2.pz7TsV, lNd998w2.dNE3s, lNd998w2.zigsCJW, lNd998w2.bBHqyf, lNd998w2.xnFvJEz, lNd998w2.cOkM2, lNd998w2.sRtu3PUY, lNd998w2.ytgMq);
            lNd998w.ca3iT = lNd998w2.ca3iT;
            return lNd998w;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int uTIfLNK0() {
            return this.zYD7SXW6.size();
        }
    }

    public static FgkUs1 aXYSYCVY(Bundle bundle) {
        com.google.common.collect.UhFXwfhx uhFXwfhxELbhX59K = eLbhX59K(LNd998w.nhkrxQ, t3jmd7k.AAnYcst.eszJ2B0a(bundle, sMxPLer(0)));
        com.google.common.collect.UhFXwfhx uhFXwfhxELbhX59K2 = eLbhX59K(AAnYcst.pz7TsV, t3jmd7k.AAnYcst.eszJ2B0a(bundle, sMxPLer(1)));
        int[] intArray = bundle.getIntArray(sMxPLer(2));
        if (intArray == null) {
            intArray = zDWsfFRp(uhFXwfhxELbhX59K.size());
        }
        return new RFQ3AA8(uhFXwfhxELbhX59K, uhFXwfhxELbhX59K2, intArray);
    }

    public static com.google.common.collect.UhFXwfhx eLbhX59K(NUIvmoc.MY3jR mY3jR, IBinder iBinder) {
        if (iBinder == null) {
            return com.google.common.collect.UhFXwfhx.of();
        }
        com.google.common.collect.UhFXwfhx.MY3jR mY3jR2 = new com.google.common.collect.UhFXwfhx.MY3jR();
        com.google.common.collect.UhFXwfhx uhFXwfhxEszJ2B0a = Gyx10a.eszJ2B0a(iBinder);
        for (int i10 = 0; i10 < uhFXwfhxEszJ2B0a.size(); i10++) {
            mY3jR2.eszJ2B0a(mY3jR.eszJ2B0a((Bundle) uhFXwfhxEszJ2B0a.get(i10)));
        }
        return mY3jR2.ivfTYNl();
    }

    private static String sMxPLer(int i10) {
        return Integer.toString(i10, 36);
    }

    public static int[] zDWsfFRp(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public final boolean bsO5Vo(int i10, AAnYcst aAnYcst, LNd998w lNd998w, int i11, boolean z10) {
        return oZ7qYn(i10, aAnYcst, lNd998w, i11, z10) == -1;
    }

    public final Bundle c1pvtY(boolean z10) {
        ArrayList arrayList = new ArrayList();
        int iOyaOvpOs = oyaOvpOs();
        LNd998w lNd998w = new LNd998w();
        for (int i10 = 0; i10 < iOyaOvpOs; i10++) {
            arrayList.add(rtsRj(i10, lNd998w, 0L).q1ORKN(z10));
        }
        ArrayList arrayList2 = new ArrayList();
        int iUTIfLNK0 = uTIfLNK0();
        AAnYcst aAnYcst = new AAnYcst();
        for (int i11 = 0; i11 < iUTIfLNK0; i11++) {
            arrayList2.add(qLLw0g(i11, aAnYcst, false).toBundle());
        }
        int[] iArr = new int[iOyaOvpOs];
        if (iOyaOvpOs > 0) {
            iArr[0] = ivfTYNl(true);
        }
        for (int i12 = 1; i12 < iOyaOvpOs; i12++) {
            iArr[i12] = rjljd6i(iArr[i12 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        t3jmd7k.AAnYcst.eLbhX59K(bundle, sMxPLer(0), new Gyx10a(arrayList));
        t3jmd7k.AAnYcst.eLbhX59K(bundle, sMxPLer(1), new Gyx10a(arrayList2));
        bundle.putIntArray(sMxPLer(2), iArr);
        return bundle;
    }

    public int dUI84(boolean z10) {
        if (n84TFkA9()) {
            return -1;
        }
        return oyaOvpOs() - 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FgkUs1)) {
            return false;
        }
        FgkUs1 fgkUs1 = (FgkUs1) obj;
        if (fgkUs1.oyaOvpOs() != oyaOvpOs() || fgkUs1.uTIfLNK0() != uTIfLNK0()) {
            return false;
        }
        LNd998w lNd998w = new LNd998w();
        AAnYcst aAnYcst = new AAnYcst();
        LNd998w lNd998w2 = new LNd998w();
        AAnYcst aAnYcst2 = new AAnYcst();
        for (int i10 = 0; i10 < oyaOvpOs(); i10++) {
            if (!jAM6dcNA(i10, lNd998w).equals(fgkUs1.jAM6dcNA(i10, lNd998w2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < uTIfLNK0(); i11++) {
            if (!qLLw0g(i11, aAnYcst, true).equals(fgkUs1.qLLw0g(i11, aAnYcst2, true))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        LNd998w lNd998w = new LNd998w();
        AAnYcst aAnYcst = new AAnYcst();
        int iOyaOvpOs = 217 + oyaOvpOs();
        for (int i10 = 0; i10 < oyaOvpOs(); i10++) {
            iOyaOvpOs = (iOyaOvpOs * 31) + jAM6dcNA(i10, lNd998w).hashCode();
        }
        int iUTIfLNK0 = (iOyaOvpOs * 31) + uTIfLNK0();
        for (int i11 = 0; i11 < uTIfLNK0(); i11++) {
            iUTIfLNK0 = (iUTIfLNK0 * 31) + qLLw0g(i11, aAnYcst, true).hashCode();
        }
        return iUTIfLNK0;
    }

    public int ivfTYNl(boolean z10) {
        return n84TFkA9() ? -1 : 0;
    }

    public final LNd998w jAM6dcNA(int i10, LNd998w lNd998w) {
        return rtsRj(i10, lNd998w, 0L);
    }

    public int mTWLV(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == ivfTYNl(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == ivfTYNl(z10) ? dUI84(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public final boolean n84TFkA9() {
        return oyaOvpOs() == 0;
    }

    public final int oZ7qYn(int i10, AAnYcst aAnYcst, LNd998w lNd998w, int i11, boolean z10) {
        int i12 = zPJpxWz(i10, aAnYcst).gmzPK;
        if (jAM6dcNA(i12, lNd998w).sRtu3PUY != i10) {
            return i10 + 1;
        }
        int iRjljd6i = rjljd6i(i12, i11, z10);
        if (iRjljd6i == -1) {
            return -1;
        }
        return jAM6dcNA(iRjljd6i, lNd998w).cOkM2;
    }

    public abstract int osx7Pl0E(Object obj);

    public abstract int oyaOvpOs();

    public AAnYcst q1ORKN(Object obj, AAnYcst aAnYcst) {
        return qLLw0g(osx7Pl0E(obj), aAnYcst, true);
    }

    public abstract AAnYcst qLLw0g(int i10, AAnYcst aAnYcst, boolean z10);

    public abstract Object rJCQt16(int i10);

    public int rjljd6i(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == dUI84(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == dUI84(z10) ? ivfTYNl(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public abstract LNd998w rtsRj(int i10, LNd998w lNd998w, long j10);

    @Override // com.google.android.exoplayer2.NUIvmoc
    public final Bundle toBundle() {
        return c1pvtY(false);
    }

    public abstract int uTIfLNK0();

    public final Pair uYRSwDm(LNd998w lNd998w, AAnYcst aAnYcst, int i10, long j10) {
        return (Pair) t3jmd7k.MY3jR.ivfTYNl(yxejkub(lNd998w, aAnYcst, i10, j10, 0L));
    }

    public final Pair yxejkub(LNd998w lNd998w, AAnYcst aAnYcst, int i10, long j10, long j11) {
        t3jmd7k.MY3jR.eLbhX59K(i10, 0, oyaOvpOs());
        rtsRj(i10, lNd998w, j11);
        if (j10 == -9223372036854775807L) {
            j10 = lNd998w.osx7Pl0E();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = lNd998w.cOkM2;
        zPJpxWz(i11, aAnYcst);
        while (i11 < lNd998w.sRtu3PUY && aAnYcst.xINpNt2d != j10) {
            int i12 = i11 + 1;
            if (zPJpxWz(i12, aAnYcst).xINpNt2d > j10) {
                break;
            }
            i11 = i12;
        }
        qLLw0g(i11, aAnYcst, true);
        long jMin = j10 - aAnYcst.xINpNt2d;
        long j12 = aAnYcst.zYD7SXW6;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(t3jmd7k.MY3jR.ivfTYNl(aAnYcst.vo5p9AUA), Long.valueOf(Math.max(0L, jMin)));
    }

    public final AAnYcst zPJpxWz(int i10, AAnYcst aAnYcst) {
        return qLLw0g(i10, aAnYcst, false);
    }
}
