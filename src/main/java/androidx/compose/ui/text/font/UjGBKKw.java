package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw implements MY3jR.InterfaceC0543MY3jR {
    public static final UjGBKKw eszJ2B0a = new UjGBKKw();

    @Override // androidx.compose.ui.text.font.MY3jR.InterfaceC0543MY3jR
    public Object aXYSYCVY(Context context, MY3jR mY3jR, Continuation continuation) {
        throw new UnsupportedOperationException("All preloaded fonts are optional local.");
    }

    @Override // androidx.compose.ui.text.font.MY3jR.InterfaceC0543MY3jR
    public Typeface eszJ2B0a(Context context, MY3jR mY3jR) {
        Bv3FS bv3FS = mY3jR instanceof Bv3FS ? (Bv3FS) mY3jR : null;
        if (bv3FS != null) {
            return bv3FS.osx7Pl0E(context);
        }
        return null;
    }
}
