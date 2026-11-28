package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.RkdvoZ;
import androidx.compose.foundation.gestures.Qq2TyU2J;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements AAnYcst {
    public final RkdvoZ eszJ2B0a;

    public RFQ3AA8(RkdvoZ rkdvoZ) {
        this.eszJ2B0a = rkdvoZ;
    }

    public Object aXYSYCVY(Qq2TyU2J qq2TyU2J, float f10, float f11, Function1 function1, Continuation continuation) {
        Object objOsx7Pl0E = HicDZW.osx7Pl0E(qq2TyU2J, f10, androidx.compose.animation.core.Bv3FS.eLbhX59K(0.0f, f11, 0L, 0L, false, 28, null), this.eszJ2B0a, function1, continuation);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : (MY3jR) objOsx7Pl0E;
    }

    @Override // androidx.compose.foundation.gestures.snapping.AAnYcst
    public /* bridge */ /* synthetic */ Object eszJ2B0a(Qq2TyU2J qq2TyU2J, Object obj, Object obj2, Function1 function1, Continuation continuation) {
        return aXYSYCVY(qq2TyU2J, ((Number) obj).floatValue(), ((Number) obj2).floatValue(), function1, continuation);
    }
}
