package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g {
    public final QLaNltKD eszJ2B0a = FsJiNjAN.eszJ2B0a();

    public B7egvu eszJ2B0a(ZnYtB8l znYtB8l, UvR31Td uvR31Td, Function1 function1, Function1 function2) {
        Typeface typefaceEszJ2B0a;
        VI3TfJlk vI3TfJlkELbhX59K = znYtB8l.eLbhX59K();
        if (vI3TfJlkELbhX59K == null ? true : vI3TfJlkELbhX59K instanceof JQAVH) {
            typefaceEszJ2B0a = this.eszJ2B0a.aXYSYCVY(znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp());
        } else if (vI3TfJlkELbhX59K instanceof RNKsLmd) {
            typefaceEszJ2B0a = this.eszJ2B0a.eszJ2B0a((RNKsLmd) znYtB8l.eLbhX59K(), znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp());
        } else {
            if (!(vI3TfJlkELbhX59K instanceof I1KGSb0S)) {
                return null;
            }
            ZTkvew3 zTkvew3Yxejkub = ((I1KGSb0S) znYtB8l.eLbhX59K()).yxejkub();
            Intrinsics.checkNotNull(zTkvew3Yxejkub, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidTypeface");
            typefaceEszJ2B0a = ((androidx.compose.ui.text.platform.HicDZW) zTkvew3Yxejkub).eszJ2B0a(znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp(), znYtB8l.ivfTYNl());
        }
        return new B7egvu.AAnYcst(typefaceEszJ2B0a, false, 2, null);
    }
}
