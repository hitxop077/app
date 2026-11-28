package androidx.compose.material3;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface HTDmd {
    static /* synthetic */ Object zDWsfFRp(HTDmd hTDmd, androidx.compose.foundation.ZQB7k zQB7k, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i10 & 1) != 0) {
            zQB7k = androidx.compose.foundation.ZQB7k.Default;
        }
        return hTDmd.eLbhX59K(zQB7k, continuation);
    }

    void aXYSYCVY();

    void dismiss();

    Object eLbhX59K(androidx.compose.foundation.ZQB7k zQB7k, Continuation continuation);

    androidx.compose.animation.core.Kuh1mAB7 eszJ2B0a();

    boolean isVisible();
}
