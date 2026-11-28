package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class WEiZIW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ Function1<Object, Unit> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function1<Object, Unit> function1) {
            super(2);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(obj, (Unit) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(Object obj, Unit unit) {
            this.$block.invoke(obj);
        }
    }

    public static final void aXYSYCVY(SFMiYa sFMiYa, Function1 function1) {
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.eLbhX59K(Unit.INSTANCE, new MY3jR(function1));
        }
    }

    public static final void eLbhX59K(SFMiYa sFMiYa, Object obj, Function2 function2) {
        if (sFMiYa.eImdmIyv() || !Intrinsics.areEqual(sFMiYa.sgXstV(), obj)) {
            sFMiYa.z3luKc(obj);
            sFMiYa.eLbhX59K(obj, function2);
        }
    }

    public static SFMiYa eszJ2B0a(SFMiYa sFMiYa) {
        return sFMiYa;
    }
}
