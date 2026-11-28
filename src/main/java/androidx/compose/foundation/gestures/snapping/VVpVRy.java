package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Qq2TyU2J;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements AAnYcst {
    public final androidx.compose.animation.core.HicDZW eszJ2B0a;

    public VVpVRy(androidx.compose.animation.core.HicDZW hicDZW) {
        this.eszJ2B0a = hicDZW;
    }

    public Object aXYSYCVY(Qq2TyU2J qq2TyU2J, float f10, float f11, Function1 function1, Continuation continuation) {
        Object objOZ7qYn = HicDZW.oZ7qYn(qq2TyU2J, Math.abs(f10) * Math.signum(f11), f10, androidx.compose.animation.core.Bv3FS.eLbhX59K(0.0f, f11, 0L, 0L, false, 28, null), this.eszJ2B0a, function1, continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : (MY3jR) objOZ7qYn;
    }

    @Override // androidx.compose.foundation.gestures.snapping.AAnYcst
    public /* bridge */ /* synthetic */ Object eszJ2B0a(Qq2TyU2J qq2TyU2J, Object obj, Object obj2, Function1 function1, Continuation continuation) {
        return aXYSYCVY(qq2TyU2J, ((Number) obj).floatValue(), ((Number) obj2).floatValue(), function1, continuation);
    }
}
