package androidx.compose.ui.text;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZQB7k {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fxz8mb.AXWzg4r.values().length];
            try {
                iArr[fxz8mb.AXWzg4r.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fxz8mb.AXWzg4r.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final GMtmhHQ aXYSYCVY(ItX6BnZf itX6BnZf, AliKj1I aliKj1I) {
        if (itX6BnZf == null && aliKj1I == null) {
            return null;
        }
        return RFQ3AA8.eszJ2B0a(itX6BnZf, aliKj1I);
    }

    public static final ZTkvew3 eLbhX59K(ZTkvew3 zTkvew3, ZTkvew3 zTkvew4, float f10) {
        return new ZTkvew3(Qq2TyU2J.eLbhX59K(zTkvew3.fIz14cTt(), zTkvew4.fIz14cTt(), f10), RkdvoZ.aXYSYCVY(zTkvew3.aNB31q(), zTkvew4.aNB31q(), f10));
    }

    public static final int ivfTYNl(fxz8mb.AXWzg4r aXWzg4r, int i10) {
        androidx.compose.ui.text.style.Bv3FS.MY3jR mY3jR = androidx.compose.ui.text.style.Bv3FS.aXYSYCVY;
        if (androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.eszJ2B0a())) {
            int i11 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
            if (i11 == 1) {
                return mY3jR.aXYSYCVY();
            }
            if (i11 == 2) {
                return mY3jR.eLbhX59K();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.osx7Pl0E())) {
            return i10;
        }
        int i12 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i12 == 1) {
            return mY3jR.zDWsfFRp();
        }
        if (i12 == 2) {
            return mY3jR.ivfTYNl();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final ZTkvew3 zDWsfFRp(ZTkvew3 zTkvew3, fxz8mb.AXWzg4r aXWzg4r) {
        return new ZTkvew3(Qq2TyU2J.oZ7qYn(zTkvew3.eTQUrp()), RkdvoZ.ivfTYNl(zTkvew3.c1pvtY(), aXWzg4r), zTkvew3.eImdmIyv());
    }
}
