package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BgOcqi implements QLaNltKD {
    private final Typeface ivfTYNl(String str, ZKBAd zKBAd, int i10) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceZDWsfFRp = zDWsfFRp(str, zKBAd, i10);
        if (Intrinsics.areEqual(typefaceZDWsfFRp, Typeface.create(Typeface.DEFAULT, XbU7b.eLbhX59K(zKBAd, i10))) || Intrinsics.areEqual(typefaceZDWsfFRp, zDWsfFRp(null, zKBAd, i10))) {
            return null;
        }
        return typefaceZDWsfFRp;
    }

    @Override // androidx.compose.ui.text.font.QLaNltKD
    public Typeface aXYSYCVY(ZKBAd zKBAd, int i10) {
        return zDWsfFRp(null, zKBAd, i10);
    }

    @Override // androidx.compose.ui.text.font.QLaNltKD
    public Typeface eLbhX59K(String str, ZKBAd zKBAd, int i10, GMtmhHQ gMtmhHQ, Context context) {
        Typeface typefaceEszJ2B0a;
        VI3TfJlk.MY3jR mY3jR = VI3TfJlk.vo5p9AUA;
        if (Intrinsics.areEqual(str, mY3jR.zDWsfFRp().yxejkub())) {
            typefaceEszJ2B0a = eszJ2B0a(mY3jR.zDWsfFRp(), zKBAd, i10);
        } else if (Intrinsics.areEqual(str, mY3jR.ivfTYNl().yxejkub())) {
            typefaceEszJ2B0a = eszJ2B0a(mY3jR.ivfTYNl(), zKBAd, i10);
        } else if (Intrinsics.areEqual(str, mY3jR.eLbhX59K().yxejkub())) {
            typefaceEszJ2B0a = eszJ2B0a(mY3jR.eLbhX59K(), zKBAd, i10);
        } else {
            typefaceEszJ2B0a = Intrinsics.areEqual(str, mY3jR.eszJ2B0a().yxejkub()) ? eszJ2B0a(mY3jR.eszJ2B0a(), zKBAd, i10) : ivfTYNl(str, zKBAd, i10);
        }
        return FsJiNjAN.eLbhX59K(typefaceEszJ2B0a, gMtmhHQ, context);
    }

    @Override // androidx.compose.ui.text.font.QLaNltKD
    public Typeface eszJ2B0a(RNKsLmd rNKsLmd, ZKBAd zKBAd, int i10) {
        Typeface typefaceIvfTYNl = ivfTYNl(FsJiNjAN.aXYSYCVY(rNKsLmd.yxejkub(), zKBAd), zKBAd, i10);
        return typefaceIvfTYNl == null ? zDWsfFRp(rNKsLmd.yxejkub(), zKBAd, i10) : typefaceIvfTYNl;
    }

    public final Typeface zDWsfFRp(String str, ZKBAd zKBAd, int i10) {
        if (IMpOqqn.osx7Pl0E(i10, IMpOqqn.aXYSYCVY.aXYSYCVY()) && Intrinsics.areEqual(zKBAd, ZKBAd.vo5p9AUA.dUI84()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iELbhX59K = XbU7b.eLbhX59K(zKBAd, i10);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iELbhX59K) : Typeface.create(str, iELbhX59K);
    }
}
