package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn {
    public final GMtmhHQ aXYSYCVY;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eszJ2B0a;

        public AAnYcst(boolean z10, boolean z11) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
        }

        public final boolean aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final androidx.compose.ui.layout.CuakH3s9 aXYSYCVY;
        public final long eLbhX59K;
        public final androidx.compose.ui.layout.QChIE25g eszJ2B0a;
        public boolean zDWsfFRp;

        public /* synthetic */ MY3jR(androidx.compose.ui.layout.QChIE25g qChIE25g, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, long j10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(qChIE25g, cuakH3s9, j10, z10);
        }

        public final long aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final androidx.compose.ui.layout.QChIE25g eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final void ivfTYNl(boolean z10) {
            this.zDWsfFRp = z10;
        }

        public final androidx.compose.ui.layout.CuakH3s9 zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public MY3jR(androidx.compose.ui.layout.QChIE25g qChIE25g, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, long j10, boolean z10) {
            this.eszJ2B0a = qChIE25g;
            this.aXYSYCVY = cuakH3s9;
            this.eLbhX59K = j10;
            this.zDWsfFRp = z10;
        }

        public /* synthetic */ MY3jR(androidx.compose.ui.layout.QChIE25g qChIE25g, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, long j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(qChIE25g, cuakH3s9, j10, (i10 & 8) != 0 ? true : z10, null);
        }
    }

    public /* synthetic */ IMpOqqn(int i10, GMtmhHQ gMtmhHQ, long j10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, gMtmhHQ, j10, i11, i12, i13);
    }

    public final AAnYcst aXYSYCVY(boolean z10, int i10, long j10, androidx.collection.Bv3FS bv3FS, int i11, int i12, int i13, boolean z11, boolean z12) {
        int i14 = i12 + i13;
        if (bv3FS == null) {
            return new AAnYcst(true, true);
        }
        if (this.aXYSYCVY.rjljd6i() != ItX6BnZf.MY3jR.Visible && (i11 >= this.zDWsfFRp || androidx.collection.Bv3FS.osx7Pl0E(j10) - androidx.collection.Bv3FS.osx7Pl0E(bv3FS.rjljd6i()) < 0)) {
            return new AAnYcst(true, true);
        }
        if (i10 != 0 && (i10 >= this.eszJ2B0a || androidx.collection.Bv3FS.ivfTYNl(j10) - androidx.collection.Bv3FS.ivfTYNl(bv3FS.rjljd6i()) < 0)) {
            return z11 ? new AAnYcst(true, true) : new AAnYcst(true, aXYSYCVY(z10, 0, androidx.collection.Bv3FS.aXYSYCVY(fxz8mb.AAnYcst.q1ORKN(this.eLbhX59K), (androidx.collection.Bv3FS.osx7Pl0E(j10) - this.osx7Pl0E) - i13), androidx.collection.Bv3FS.eszJ2B0a(androidx.collection.Bv3FS.aXYSYCVY(androidx.collection.Bv3FS.ivfTYNl(bv3FS.rjljd6i()) - this.ivfTYNl, androidx.collection.Bv3FS.osx7Pl0E(bv3FS.rjljd6i()))), i11 + 1, i14, 0, true, false).eszJ2B0a());
        }
        int iMax = i12 + Math.max(i13, androidx.collection.Bv3FS.osx7Pl0E(bv3FS.rjljd6i()));
        androidx.collection.Bv3FS bv3FSOsx7Pl0E = z12 ? null : this.aXYSYCVY.osx7Pl0E(z10, i11, iMax);
        if (bv3FSOsx7Pl0E != null) {
            bv3FSOsx7Pl0E.rjljd6i();
            if (i10 + 1 >= this.eszJ2B0a || ((androidx.collection.Bv3FS.ivfTYNl(j10) - androidx.collection.Bv3FS.ivfTYNl(bv3FS.rjljd6i())) - this.ivfTYNl) - androidx.collection.Bv3FS.ivfTYNl(bv3FSOsx7Pl0E.rjljd6i()) < 0) {
                if (z12) {
                    return new AAnYcst(true, true);
                }
                AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(false, 0, androidx.collection.Bv3FS.aXYSYCVY(fxz8mb.AAnYcst.q1ORKN(this.eLbhX59K), (androidx.collection.Bv3FS.osx7Pl0E(j10) - this.osx7Pl0E) - Math.max(i13, androidx.collection.Bv3FS.osx7Pl0E(bv3FS.rjljd6i()))), bv3FSOsx7Pl0E, i11 + 1, iMax, 0, true, true);
                return new AAnYcst(aAnYcstAXYSYCVY.eszJ2B0a(), aAnYcstAXYSYCVY.eszJ2B0a());
            }
        }
        return new AAnYcst(false, false);
    }

    public final MY3jR eszJ2B0a(AAnYcst aAnYcst, boolean z10, int i10, int i11, int i12, int i13) {
        MY3jR mY3jRIvfTYNl;
        if (!aAnYcst.eszJ2B0a() || (mY3jRIvfTYNl = this.aXYSYCVY.ivfTYNl(z10, i10, i11)) == null) {
            return null;
        }
        mY3jRIvfTYNl.ivfTYNl(i10 >= 0 && (i13 == 0 || (i12 - androidx.collection.Bv3FS.ivfTYNl(mY3jRIvfTYNl.aXYSYCVY()) >= 0 && i13 < this.eszJ2B0a)));
        return mY3jRIvfTYNl;
    }

    public IMpOqqn(int i10, GMtmhHQ gMtmhHQ, long j10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = gMtmhHQ;
        this.eLbhX59K = j10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.osx7Pl0E = i13;
    }
}
