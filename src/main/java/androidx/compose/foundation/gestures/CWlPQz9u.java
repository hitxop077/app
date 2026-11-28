package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface CWlPQz9u extends H8UuVVi {
    static /* synthetic */ Object eLbhX59K(CWlPQz9u cWlPQz9u, Qq2TyU2J qq2TyU2J, float f10, Continuation continuation) {
        return cWlPQz9u.aXYSYCVY(qq2TyU2J, f10, BgOcqi.eszJ2B0a, continuation);
    }

    Object aXYSYCVY(Qq2TyU2J qq2TyU2J, float f10, Function1 function1, Continuation continuation);

    @Override // androidx.compose.foundation.gestures.H8UuVVi
    default Object eszJ2B0a(Qq2TyU2J qq2TyU2J, float f10, Continuation continuation) {
        return eLbhX59K(this, qq2TyU2J, f10, continuation);
    }
}
