package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HUx1xD implements NUIvmoc {
    public final LNd998w fdmP9GD;
    public final HicDZW gmzPK;
    public final String njNibPNp;
    public final GU39Hcg vo5p9AUA;
    public final N1vNRFSd vskcqLTQ;
    public final FOuNY xINpNt2d;
    public final W7Cnq5 zYD7SXW6;
    public static final HUx1xD pz7TsV = new RFQ3AA8().eszJ2B0a();
    public static final NUIvmoc.MY3jR dNE3s = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.FtzTzIH2
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return HUx1xD.eLbhX59K(bundle);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg {
        public final String aXYSYCVY;
        public final List dUI84;
        public final XbU7b eLbhX59K;
        public final Uri eszJ2B0a;
        public final String ivfTYNl;
        public final Object oZ7qYn;
        public final com.google.common.collect.UhFXwfhx osx7Pl0E;
        public final List zDWsfFRp;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return this.eszJ2B0a.equals(gU39Hcg.eszJ2B0a) && t3jmd7k.YcaGN.eLbhX59K(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && t3jmd7k.YcaGN.eLbhX59K(this.eLbhX59K, gU39Hcg.eLbhX59K) && t3jmd7k.YcaGN.eLbhX59K(null, null) && this.zDWsfFRp.equals(gU39Hcg.zDWsfFRp) && t3jmd7k.YcaGN.eLbhX59K(this.ivfTYNl, gU39Hcg.ivfTYNl) && this.osx7Pl0E.equals(gU39Hcg.osx7Pl0E) && t3jmd7k.YcaGN.eLbhX59K(this.oZ7qYn, gU39Hcg.oZ7qYn);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            XbU7b xbU7b = this.eLbhX59K;
            int iHashCode3 = (((iHashCode2 + (xbU7b == null ? 0 : xbU7b.hashCode())) * 961) + this.zDWsfFRp.hashCode()) * 31;
            String str2 = this.ivfTYNl;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.osx7Pl0E.hashCode()) * 31;
            Object obj = this.oZ7qYn;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }

        public GU39Hcg(Uri uri, String str, XbU7b xbU7b, AAnYcst aAnYcst, List list, String str2, com.google.common.collect.UhFXwfhx uhFXwfhx, Object obj) {
            this.eszJ2B0a = uri;
            this.aXYSYCVY = str;
            this.eLbhX59K = xbU7b;
            this.zDWsfFRp = list;
            this.ivfTYNl = str2;
            this.osx7Pl0E = uhFXwfhx;
            com.google.common.collect.UhFXwfhx.MY3jR mY3jRBuilder = com.google.common.collect.UhFXwfhx.builder();
            for (int i10 = 0; i10 < uhFXwfhx.size(); i10++) {
                mY3jRBuilder.eszJ2B0a(((Lx1jI) uhFXwfhx.get(i10)).eszJ2B0a().aXYSYCVY());
            }
            this.dUI84 = mY3jRBuilder.ivfTYNl();
            this.oZ7qYn = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends GU39Hcg {
        public HicDZW(Uri uri, String str, XbU7b xbU7b, AAnYcst aAnYcst, List list, String str2, com.google.common.collect.UhFXwfhx uhFXwfhx, Object obj) {
            super(uri, str, xbU7b, aAnYcst, list, str2, uhFXwfhx, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lx1jI {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements NUIvmoc {
        public static final LNd998w fdmP9GD = new MY3jR().osx7Pl0E();
        public static final NUIvmoc.MY3jR vskcqLTQ = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.HTDmd
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return new HUx1xD.LNd998w.MY3jR().qLLw0g(bundle.getLong(HUx1xD.LNd998w.eLbhX59K(0), 0L)).oZ7qYn(bundle.getLong(HUx1xD.LNd998w.eLbhX59K(1), Long.MIN_VALUE)).zPJpxWz(bundle.getBoolean(HUx1xD.LNd998w.eLbhX59K(2), false)).rjljd6i(bundle.getBoolean(HUx1xD.LNd998w.eLbhX59K(3), false)).q1ORKN(bundle.getBoolean(HUx1xD.LNd998w.eLbhX59K(4), false)).dUI84();
            }
        };
        public final boolean gmzPK;
        public final long njNibPNp;
        public final long vo5p9AUA;
        public final boolean xINpNt2d;
        public final boolean zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public long aXYSYCVY;
            public boolean eLbhX59K;
            public long eszJ2B0a;
            public boolean ivfTYNl;
            public boolean zDWsfFRp;

            public N1vNRFSd dUI84() {
                return new N1vNRFSd(this);
            }

            public MY3jR oZ7qYn(long j10) {
                t3jmd7k.MY3jR.eszJ2B0a(j10 == Long.MIN_VALUE || j10 >= 0);
                this.aXYSYCVY = j10;
                return this;
            }

            public LNd998w osx7Pl0E() {
                return dUI84();
            }

            public MY3jR q1ORKN(boolean z10) {
                this.ivfTYNl = z10;
                return this;
            }

            public MY3jR qLLw0g(long j10) {
                t3jmd7k.MY3jR.eszJ2B0a(j10 >= 0);
                this.eszJ2B0a = j10;
                return this;
            }

            public MY3jR rjljd6i(boolean z10) {
                this.zDWsfFRp = z10;
                return this;
            }

            public MY3jR zPJpxWz(boolean z10) {
                this.eLbhX59K = z10;
                return this;
            }

            public MY3jR() {
                this.aXYSYCVY = Long.MIN_VALUE;
            }

            public MY3jR(LNd998w lNd998w) {
                this.eszJ2B0a = lNd998w.njNibPNp;
                this.aXYSYCVY = lNd998w.vo5p9AUA;
                this.eLbhX59K = lNd998w.gmzPK;
                this.zDWsfFRp = lNd998w.zYD7SXW6;
                this.ivfTYNl = lNd998w.xINpNt2d;
            }
        }

        private static String eLbhX59K(int i10) {
            return Integer.toString(i10, 36);
        }

        public MY3jR aXYSYCVY() {
            return new MY3jR();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return this.njNibPNp == lNd998w.njNibPNp && this.vo5p9AUA == lNd998w.vo5p9AUA && this.gmzPK == lNd998w.gmzPK && this.zYD7SXW6 == lNd998w.zYD7SXW6 && this.xINpNt2d == lNd998w.xINpNt2d;
        }

        public int hashCode() {
            long j10 = this.njNibPNp;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.vo5p9AUA;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.gmzPK ? 1 : 0)) * 31) + (this.zYD7SXW6 ? 1 : 0)) * 31) + (this.xINpNt2d ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(eLbhX59K(0), this.njNibPNp);
            bundle.putLong(eLbhX59K(1), this.vo5p9AUA);
            bundle.putBoolean(eLbhX59K(2), this.gmzPK);
            bundle.putBoolean(eLbhX59K(3), this.zYD7SXW6);
            bundle.putBoolean(eLbhX59K(4), this.xINpNt2d);
            return bundle;
        }

        public LNd998w(MY3jR mY3jR) {
            this.njNibPNp = mY3jR.eszJ2B0a;
            this.vo5p9AUA = mY3jR.aXYSYCVY;
            this.gmzPK = mY3jR.eLbhX59K;
            this.zYD7SXW6 = mY3jR.zDWsfFRp;
            this.xINpNt2d = mY3jR.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final Uri eszJ2B0a;
        public final int ivfTYNl;
        public final String osx7Pl0E;
        public final int zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public abstract JQAVH aXYSYCVY();
        }

        public abstract MY3jR eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends LNd998w {
        public static final N1vNRFSd pz7TsV = new LNd998w.MY3jR().dUI84();

        public N1vNRFSd(LNd998w.MY3jR mY3jR) {
            super(mY3jR);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public Uri aXYSYCVY;
        public String dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public XbU7b.MY3jR ivfTYNl;
        public com.google.common.collect.UhFXwfhx oZ7qYn;
        public List osx7Pl0E;
        public W7Cnq5.MY3jR qLLw0g;
        public Object rjljd6i;
        public LNd998w.MY3jR zDWsfFRp;
        public FOuNY zPJpxWz;

        public RFQ3AA8 aXYSYCVY(String str) {
            this.dUI84 = str;
            return this;
        }

        public RFQ3AA8 dUI84(Uri uri) {
            this.aXYSYCVY = uri;
            return this;
        }

        public RFQ3AA8 eLbhX59K(W7Cnq5 w7Cnq5) {
            this.qLLw0g = w7Cnq5.aXYSYCVY();
            return this;
        }

        public HUx1xD eszJ2B0a() {
            HicDZW hicDZW;
            t3jmd7k.MY3jR.osx7Pl0E(this.ivfTYNl.aXYSYCVY == null || this.ivfTYNl.eszJ2B0a != null);
            Uri uri = this.aXYSYCVY;
            if (uri != null) {
                hicDZW = new HicDZW(uri, this.eLbhX59K, this.ivfTYNl.eszJ2B0a != null ? this.ivfTYNl.rjljd6i() : null, null, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
            } else {
                hicDZW = null;
            }
            String str = this.eszJ2B0a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            N1vNRFSd n1vNRFSdDUI84 = this.zDWsfFRp.dUI84();
            W7Cnq5 w7Cnq5Osx7Pl0E = this.qLLw0g.osx7Pl0E();
            FOuNY fOuNY = this.zPJpxWz;
            if (fOuNY == null) {
                fOuNY = FOuNY.gWHlGdCk;
            }
            return new HUx1xD(str2, n1vNRFSdDUI84, hicDZW, w7Cnq5Osx7Pl0E, fOuNY);
        }

        public RFQ3AA8 ivfTYNl(List list) {
            this.oZ7qYn = com.google.common.collect.UhFXwfhx.copyOf((Collection) list);
            return this;
        }

        public RFQ3AA8 oZ7qYn(String str) {
            return dUI84(str == null ? null : Uri.parse(str));
        }

        public RFQ3AA8 osx7Pl0E(Object obj) {
            this.rjljd6i = obj;
            return this;
        }

        public RFQ3AA8 zDWsfFRp(String str) {
            this.eszJ2B0a = (String) t3jmd7k.MY3jR.ivfTYNl(str);
            return this;
        }

        public RFQ3AA8() {
            this.zDWsfFRp = new LNd998w.MY3jR();
            this.ivfTYNl = new XbU7b.MY3jR();
            this.osx7Pl0E = Collections.EMPTY_LIST;
            this.oZ7qYn = com.google.common.collect.UhFXwfhx.of();
            this.qLLw0g = new W7Cnq5.MY3jR();
        }

        public RFQ3AA8(HUx1xD hUx1xD) {
            XbU7b.MY3jR mY3jR;
            this();
            this.zDWsfFRp = hUx1xD.fdmP9GD.aXYSYCVY();
            this.eszJ2B0a = hUx1xD.njNibPNp;
            this.zPJpxWz = hUx1xD.xINpNt2d;
            this.qLLw0g = hUx1xD.zYD7SXW6.aXYSYCVY();
            GU39Hcg gU39Hcg = hUx1xD.vo5p9AUA;
            if (gU39Hcg != null) {
                this.dUI84 = gU39Hcg.ivfTYNl;
                this.eLbhX59K = gU39Hcg.aXYSYCVY;
                this.aXYSYCVY = gU39Hcg.eszJ2B0a;
                this.osx7Pl0E = gU39Hcg.zDWsfFRp;
                this.oZ7qYn = gU39Hcg.osx7Pl0E;
                this.rjljd6i = gU39Hcg.oZ7qYn;
                XbU7b xbU7b = gU39Hcg.eLbhX59K;
                if (xbU7b != null) {
                    mY3jR = xbU7b.aXYSYCVY();
                } else {
                    mY3jR = new XbU7b.MY3jR();
                }
                this.ivfTYNl = mY3jR;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements NUIvmoc {
        public static final W7Cnq5 fdmP9GD = new MY3jR().osx7Pl0E();
        public static final NUIvmoc.MY3jR vskcqLTQ = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.GJpNs6
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return HUx1xD.W7Cnq5.eszJ2B0a(bundle);
            }
        };
        public final long gmzPK;
        public final long njNibPNp;
        public final long vo5p9AUA;
        public final float xINpNt2d;
        public final float zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public long aXYSYCVY;
            public long eLbhX59K;
            public long eszJ2B0a;
            public float ivfTYNl;
            public float zDWsfFRp;

            public MY3jR dUI84(long j10) {
                this.eLbhX59K = j10;
                return this;
            }

            public MY3jR oZ7qYn(float f10) {
                this.ivfTYNl = f10;
                return this;
            }

            public W7Cnq5 osx7Pl0E() {
                return new W7Cnq5(this);
            }

            public MY3jR qLLw0g(long j10) {
                this.eszJ2B0a = j10;
                return this;
            }

            public MY3jR rjljd6i(long j10) {
                this.aXYSYCVY = j10;
                return this;
            }

            public MY3jR zPJpxWz(float f10) {
                this.zDWsfFRp = f10;
                return this;
            }

            public MY3jR() {
                this.eszJ2B0a = -9223372036854775807L;
                this.aXYSYCVY = -9223372036854775807L;
                this.eLbhX59K = -9223372036854775807L;
                this.zDWsfFRp = -3.4028235E38f;
                this.ivfTYNl = -3.4028235E38f;
            }

            public MY3jR(W7Cnq5 w7Cnq5) {
                this.eszJ2B0a = w7Cnq5.njNibPNp;
                this.aXYSYCVY = w7Cnq5.vo5p9AUA;
                this.eLbhX59K = w7Cnq5.gmzPK;
                this.zDWsfFRp = w7Cnq5.zYD7SXW6;
                this.ivfTYNl = w7Cnq5.xINpNt2d;
            }
        }

        private static String eLbhX59K(int i10) {
            return Integer.toString(i10, 36);
        }

        public static /* synthetic */ W7Cnq5 eszJ2B0a(Bundle bundle) {
            return new W7Cnq5(bundle.getLong(eLbhX59K(0), -9223372036854775807L), bundle.getLong(eLbhX59K(1), -9223372036854775807L), bundle.getLong(eLbhX59K(2), -9223372036854775807L), bundle.getFloat(eLbhX59K(3), -3.4028235E38f), bundle.getFloat(eLbhX59K(4), -3.4028235E38f));
        }

        public MY3jR aXYSYCVY() {
            return new MY3jR();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return this.njNibPNp == w7Cnq5.njNibPNp && this.vo5p9AUA == w7Cnq5.vo5p9AUA && this.gmzPK == w7Cnq5.gmzPK && this.zYD7SXW6 == w7Cnq5.zYD7SXW6 && this.xINpNt2d == w7Cnq5.xINpNt2d;
        }

        public int hashCode() {
            long j10 = this.njNibPNp;
            long j11 = this.vo5p9AUA;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.gmzPK;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.zYD7SXW6;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.xINpNt2d;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(eLbhX59K(0), this.njNibPNp);
            bundle.putLong(eLbhX59K(1), this.vo5p9AUA);
            bundle.putLong(eLbhX59K(2), this.gmzPK);
            bundle.putFloat(eLbhX59K(3), this.zYD7SXW6);
            bundle.putFloat(eLbhX59K(4), this.xINpNt2d);
            return bundle;
        }

        public W7Cnq5(MY3jR mY3jR) {
            this(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, mY3jR.eLbhX59K, mY3jR.zDWsfFRp, mY3jR.ivfTYNl);
        }

        public W7Cnq5(long j10, long j11, long j12, float f10, float f11) {
            this.njNibPNp = j10;
            this.vo5p9AUA = j11;
            this.gmzPK = j12;
            this.zYD7SXW6 = f10;
            this.xINpNt2d = f11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public final UUID aXYSYCVY;
        public final boolean dUI84;
        public final Uri eLbhX59K;
        public final UUID eszJ2B0a;
        public final com.google.common.collect.QeEV5ji ivfTYNl;
        public final boolean oZ7qYn;
        public final boolean osx7Pl0E;
        public final byte[] qLLw0g;
        public final com.google.common.collect.UhFXwfhx rjljd6i;
        public final com.google.common.collect.QeEV5ji zDWsfFRp;
        public final com.google.common.collect.UhFXwfhx zPJpxWz;

        public MY3jR aXYSYCVY() {
            return new MY3jR();
        }

        public byte[] eLbhX59K() {
            byte[] bArr = this.qLLw0g;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return this.eszJ2B0a.equals(xbU7b.eszJ2B0a) && t3jmd7k.YcaGN.eLbhX59K(this.eLbhX59K, xbU7b.eLbhX59K) && t3jmd7k.YcaGN.eLbhX59K(this.ivfTYNl, xbU7b.ivfTYNl) && this.osx7Pl0E == xbU7b.osx7Pl0E && this.oZ7qYn == xbU7b.oZ7qYn && this.dUI84 == xbU7b.dUI84 && this.zPJpxWz.equals(xbU7b.zPJpxWz) && Arrays.equals(this.qLLw0g, xbU7b.qLLw0g);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Uri uri = this.eLbhX59K;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.ivfTYNl.hashCode()) * 31) + (this.osx7Pl0E ? 1 : 0)) * 31) + (this.oZ7qYn ? 1 : 0)) * 31) + (this.dUI84 ? 1 : 0)) * 31) + this.zPJpxWz.hashCode()) * 31) + Arrays.hashCode(this.qLLw0g);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public Uri aXYSYCVY;
            public com.google.common.collect.UhFXwfhx dUI84;
            public com.google.common.collect.QeEV5ji eLbhX59K;
            public UUID eszJ2B0a;
            public boolean ivfTYNl;
            public byte[] oZ7qYn;
            public boolean osx7Pl0E;
            public boolean zDWsfFRp;

            public XbU7b rjljd6i() {
                return new XbU7b(this);
            }

            public MY3jR() {
                this.eLbhX59K = com.google.common.collect.QeEV5ji.of();
                this.dUI84 = com.google.common.collect.UhFXwfhx.of();
            }

            public MY3jR(XbU7b xbU7b) {
                this.eszJ2B0a = xbU7b.eszJ2B0a;
                this.aXYSYCVY = xbU7b.eLbhX59K;
                this.eLbhX59K = xbU7b.ivfTYNl;
                this.zDWsfFRp = xbU7b.osx7Pl0E;
                this.ivfTYNl = xbU7b.dUI84;
                this.osx7Pl0E = xbU7b.oZ7qYn;
                this.dUI84 = xbU7b.zPJpxWz;
                this.oZ7qYn = xbU7b.qLLw0g;
            }
        }

        public XbU7b(MY3jR mY3jR) {
            t3jmd7k.MY3jR.osx7Pl0E((mY3jR.osx7Pl0E && mY3jR.aXYSYCVY == null) ? false : true);
            UUID uuid = (UUID) t3jmd7k.MY3jR.ivfTYNl(mY3jR.eszJ2B0a);
            this.eszJ2B0a = uuid;
            this.aXYSYCVY = uuid;
            this.eLbhX59K = mY3jR.aXYSYCVY;
            this.zDWsfFRp = mY3jR.eLbhX59K;
            this.ivfTYNl = mY3jR.eLbhX59K;
            this.osx7Pl0E = mY3jR.zDWsfFRp;
            this.oZ7qYn = mY3jR.osx7Pl0E;
            this.dUI84 = mY3jR.ivfTYNl;
            this.rjljd6i = mY3jR.dUI84;
            this.zPJpxWz = mY3jR.dUI84;
            this.qLLw0g = mY3jR.oZ7qYn != null ? Arrays.copyOf(mY3jR.oZ7qYn, mY3jR.oZ7qYn.length) : null;
        }
    }

    public static HUx1xD eLbhX59K(Bundle bundle) {
        String str = (String) t3jmd7k.MY3jR.ivfTYNl(bundle.getString(osx7Pl0E(0), ""));
        Bundle bundle2 = bundle.getBundle(osx7Pl0E(1));
        W7Cnq5 w7Cnq5 = bundle2 == null ? W7Cnq5.fdmP9GD : (W7Cnq5) W7Cnq5.vskcqLTQ.eszJ2B0a(bundle2);
        Bundle bundle3 = bundle.getBundle(osx7Pl0E(2));
        FOuNY fOuNY = bundle3 == null ? FOuNY.gWHlGdCk : (FOuNY) FOuNY.mmRtg.eszJ2B0a(bundle3);
        Bundle bundle4 = bundle.getBundle(osx7Pl0E(3));
        return new HUx1xD(str, bundle4 == null ? N1vNRFSd.pz7TsV : (N1vNRFSd) LNd998w.vskcqLTQ.eszJ2B0a(bundle4), null, w7Cnq5, fOuNY);
    }

    public static HUx1xD ivfTYNl(String str) {
        return new RFQ3AA8().oZ7qYn(str).eszJ2B0a();
    }

    private static String osx7Pl0E(int i10) {
        return Integer.toString(i10, 36);
    }

    public static HUx1xD zDWsfFRp(Uri uri) {
        return new RFQ3AA8().dUI84(uri).eszJ2B0a();
    }

    public RFQ3AA8 aXYSYCVY() {
        return new RFQ3AA8();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HUx1xD)) {
            return false;
        }
        HUx1xD hUx1xD = (HUx1xD) obj;
        return t3jmd7k.YcaGN.eLbhX59K(this.njNibPNp, hUx1xD.njNibPNp) && this.fdmP9GD.equals(hUx1xD.fdmP9GD) && t3jmd7k.YcaGN.eLbhX59K(this.vo5p9AUA, hUx1xD.vo5p9AUA) && t3jmd7k.YcaGN.eLbhX59K(this.zYD7SXW6, hUx1xD.zYD7SXW6) && t3jmd7k.YcaGN.eLbhX59K(this.xINpNt2d, hUx1xD.xINpNt2d);
    }

    public int hashCode() {
        int iHashCode = this.njNibPNp.hashCode() * 31;
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        return ((((((iHashCode + (gU39Hcg != null ? gU39Hcg.hashCode() : 0)) * 31) + this.zYD7SXW6.hashCode()) * 31) + this.fdmP9GD.hashCode()) * 31) + this.xINpNt2d.hashCode();
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(osx7Pl0E(0), this.njNibPNp);
        bundle.putBundle(osx7Pl0E(1), this.zYD7SXW6.toBundle());
        bundle.putBundle(osx7Pl0E(2), this.xINpNt2d.toBundle());
        bundle.putBundle(osx7Pl0E(3), this.fdmP9GD.toBundle());
        return bundle;
    }

    public HUx1xD(String str, N1vNRFSd n1vNRFSd, HicDZW hicDZW, W7Cnq5 w7Cnq5, FOuNY fOuNY) {
        this.njNibPNp = str;
        this.vo5p9AUA = hicDZW;
        this.gmzPK = hicDZW;
        this.zYD7SXW6 = w7Cnq5;
        this.xINpNt2d = fOuNY;
        this.fdmP9GD = n1vNRFSd;
        this.vskcqLTQ = n1vNRFSd;
    }
}
