package azd8af;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final Bitmap.Config aXYSYCVY;
    public final boolean dUI84;
    public final ColorSpace eLbhX59K;
    public final Context eszJ2B0a;
    public final l2hxr7s.W7Cnq5 ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final Bv3FS q1ORKN;
    public final Gyx10a qLLw0g;
    public final String rjljd6i;
    public final AAnYcst uTIfLNK0;
    public final AAnYcst uYRSwDm;
    public final AAnYcst yxejkub;
    public final l2hxr7s.GU39Hcg zDWsfFRp;
    public final Headers zPJpxWz;

    public Lx1jI(Context context, Bitmap.Config config, ColorSpace colorSpace, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq5, boolean z10, boolean z11, boolean z12, String str, Headers headers, Gyx10a gyx10a, Bv3FS bv3FS, AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = config;
        this.eLbhX59K = colorSpace;
        this.zDWsfFRp = gU39Hcg;
        this.ivfTYNl = w7Cnq5;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
        this.oZ7qYn = z12;
        this.rjljd6i = str;
        this.zPJpxWz = headers;
        this.qLLw0g = gyx10a;
        this.q1ORKN = bv3FS;
        this.uTIfLNK0 = aAnYcst;
        this.uYRSwDm = aAnYcst2;
        this.yxejkub = aAnYcst3;
    }

    public final Context dUI84() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        if (Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && this.aXYSYCVY == lx1jI.aXYSYCVY) {
            return (Build.VERSION.SDK_INT < 26 || Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K)) && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp) && this.ivfTYNl == lx1jI.ivfTYNl && this.osx7Pl0E == lx1jI.osx7Pl0E && this.dUI84 == lx1jI.dUI84 && this.oZ7qYn == lx1jI.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, lx1jI.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, lx1jI.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, lx1jI.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, lx1jI.q1ORKN) && this.uTIfLNK0 == lx1jI.uTIfLNK0 && this.uYRSwDm == lx1jI.uYRSwDm && this.yxejkub == lx1jI.yxejkub;
        }
        return false;
    }

    public final Lx1jI eszJ2B0a(Context context, Bitmap.Config config, ColorSpace colorSpace, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq5, boolean z10, boolean z11, boolean z12, String str, Headers headers, Gyx10a gyx10a, Bv3FS bv3FS, AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3) {
        return new Lx1jI(context, config, colorSpace, gU39Hcg, w7Cnq5, z10, z11, z12, str, headers, gyx10a, bv3FS, aAnYcst, aAnYcst2, aAnYcst3);
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        ColorSpace colorSpace = this.eLbhX59K;
        int iHashCode2 = (((((((((((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31;
        String str = this.rjljd6i;
        return ((((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.zPJpxWz.hashCode()) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode();
    }

    public final ColorSpace ivfTYNl() {
        return this.eLbhX59K;
    }

    public final Gyx10a mTWLV() {
        return this.qLLw0g;
    }

    public final String oZ7qYn() {
        return this.rjljd6i;
    }

    public final Bitmap.Config osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final Bv3FS q1ORKN() {
        return this.q1ORKN;
    }

    public final AAnYcst qLLw0g() {
        return this.yxejkub;
    }

    public final AAnYcst rjljd6i() {
        return this.uYRSwDm;
    }

    public final boolean uTIfLNK0() {
        return this.oZ7qYn;
    }

    public final l2hxr7s.W7Cnq5 uYRSwDm() {
        return this.ivfTYNl;
    }

    public final l2hxr7s.GU39Hcg yxejkub() {
        return this.zDWsfFRp;
    }

    public final boolean zDWsfFRp() {
        return this.dUI84;
    }

    public final Headers zPJpxWz() {
        return this.zPJpxWz;
    }
}
