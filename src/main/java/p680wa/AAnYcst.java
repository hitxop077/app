package p680wa;

import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import p591tb.Gyx10a;
import p591tb.MY3jR;
import p591tb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static /* synthetic */ String aXYSYCVY(CharsetDecoder charsetDecoder, Gyx10a gyx10a, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = IntCompanionObject.MAX_VALUE;
        }
        return eszJ2B0a(charsetDecoder, gyx10a, i10);
    }

    public static final Gyx10a eLbhX59K(CharsetEncoder charsetEncoder, CharSequence input, int i10, int i11) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        MY3jR mY3jR = new MY3jR();
        ivfTYNl(charsetEncoder, mY3jR, input, i10, i11);
        return mY3jR;
    }

    public static final String eszJ2B0a(CharsetDecoder charsetDecoder, Gyx10a input, int i10) {
        Intrinsics.checkNotNullParameter(charsetDecoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb2 = new StringBuilder((int) Math.min(i10, input.zDWsfFRp().rjljd6i()));
        MY3jR.eszJ2B0a(charsetDecoder, input, sb2, i10);
        return sb2.toString();
    }

    public static final void ivfTYNl(CharsetEncoder charsetEncoder, VI3TfJlk destination, CharSequence input, int i10, int i11) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(input, "input");
        if (i10 >= i11) {
            return;
        }
        do {
            int iAXYSYCVY = MY3jR.aXYSYCVY(charsetEncoder, input, i10, i11, destination);
            if (iAXYSYCVY < 0) {
                throw new IllegalStateException("Check failed.");
            }
            i10 += iAXYSYCVY;
        } while (i10 < i11);
    }

    public static /* synthetic */ Gyx10a zDWsfFRp(CharsetEncoder charsetEncoder, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        return eLbhX59K(charsetEncoder, charSequence, i10, i11);
    }
}
