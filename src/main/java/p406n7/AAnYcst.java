package p406n7;

import androidx.work.XbU7b;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p222h7.MY3jR;
import p222h7.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: n7.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AAnYcst.ivfTYNl());
        }
    });

    public static final boolean ivfTYNl() {
        RFQ3AA8 rfq3aa8AXYSYCVY = MY3jR.eszJ2B0a.aXYSYCVY();
        if (rfq3aa8AXYSYCVY != null) {
            return rfq3aa8AXYSYCVY.aXYSYCVY();
        }
        return false;
    }

    public final void aXYSYCVY(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (eLbhX59K()) {
            block.invoke();
        }
    }

    public final boolean eLbhX59K() {
        return ((Boolean) aXYSYCVY.getValue()).booleanValue();
    }

    public final XbU7b.MY3jR zDWsfFRp(XbU7b.MY3jR mY3jR, Function0 block) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (eszJ2B0a.eLbhX59K()) {
            Pair pair = (Pair) block.invoke();
            Objects.toString(pair);
            if (pair != null) {
                mY3jR.aXYSYCVY((String) pair.getFirst(), pair.getSecond());
            }
        }
        return mY3jR;
    }
}
