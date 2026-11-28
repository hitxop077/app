package androidx.compose.material;

import easypay.manager.Constants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EY5bX {
    public static final androidx.compose.animation.core.AjKBk eszJ2B0a = new androidx.compose.animation.core.AjKBk(120, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
    public static final androidx.compose.animation.core.AjKBk aXYSYCVY = new androidx.compose.animation.core.AjKBk(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, new androidx.compose.animation.core.H8UuVVi(0.4f, 0.0f, 0.6f, 1.0f), 2, null);
    public static final androidx.compose.animation.core.AjKBk eLbhX59K = new androidx.compose.animation.core.AjKBk(120, 0, new androidx.compose.animation.core.H8UuVVi(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    public static final Object zDWsfFRp(androidx.compose.animation.core.MY3jR mY3jR, float f10, androidx.compose.foundation.interaction.JQAVH jqavh, androidx.compose.foundation.interaction.JQAVH jqavh2, Continuation continuation) {
        androidx.compose.animation.core.HicDZW hicDZWAXYSYCVY;
        if (jqavh2 != null) {
            hicDZWAXYSYCVY = ZKBAd.eszJ2B0a.eszJ2B0a(jqavh2);
        } else {
            hicDZWAXYSYCVY = jqavh != null ? ZKBAd.eszJ2B0a.aXYSYCVY(jqavh) : null;
        }
        androidx.compose.animation.core.HicDZW hicDZW = hicDZWAXYSYCVY;
        if (hicDZW != null) {
            Object objOsx7Pl0E = androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fxz8mb.GU39Hcg.oZ7qYn(f10), hicDZW, null, null, continuation, 12, null);
            return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
        }
        Object objN84TFkA9 = mY3jR.n84TFkA9(fxz8mb.GU39Hcg.oZ7qYn(f10), continuation);
        return objN84TFkA9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN84TFkA9 : Unit.INSTANCE;
    }
}
