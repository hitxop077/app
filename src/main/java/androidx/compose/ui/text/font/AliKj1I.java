package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AliKj1I {
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    public static final Object eszJ2B0a(int i10, Object obj, U080F u080f, ZKBAd zKBAd, int i11) {
        boolean z10;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z11 = false;
        if (!PGzD6265.qLLw0g(i10) || Intrinsics.areEqual(u080f.aXYSYCVY(), zKBAd)) {
            z10 = false;
        } else {
            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
            if (zKBAd.compareTo(XbU7b.eszJ2B0a(mY3jR)) < 0 || u080f.aXYSYCVY().compareTo(XbU7b.eszJ2B0a(mY3jR)) >= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        boolean z12 = PGzD6265.zPJpxWz(i10) && !IMpOqqn.osx7Pl0E(i11, u080f.eLbhX59K());
        if (!z12 && !z10) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return VX4rr.eszJ2B0a.eszJ2B0a((Typeface) obj, z10 ? zKBAd.n84TFkA9() : u080f.aXYSYCVY().n84TFkA9(), z12 ? IMpOqqn.osx7Pl0E(i11, IMpOqqn.aXYSYCVY.eszJ2B0a()) : IMpOqqn.osx7Pl0E(u080f.eLbhX59K(), IMpOqqn.aXYSYCVY.eszJ2B0a()));
        }
        if (z12 && IMpOqqn.osx7Pl0E(i11, IMpOqqn.aXYSYCVY.eszJ2B0a())) {
            z11 = true;
        }
        return Typeface.create((Typeface) obj, XbU7b.aXYSYCVY(z10, z11));
    }
}
