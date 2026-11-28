package androidx.lifecycle;

import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TPlO3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final ZKBAd aXYSYCVY(ZKBAd zKBAd, final Function1 transform) {
        Intrinsics.checkNotNullParameter(zKBAd, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        final EY5bX eY5bX = zKBAd.isInitialized() ? new EY5bX(transform.invoke(zKBAd.getValue())) : new EY5bX();
        eY5bX.addSource(zKBAd, new MY3jR(new Function1() { // from class: androidx.lifecycle.Db8eU7XV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.eLbhX59K(eY5bX, transform, obj);
            }
        }));
        return eY5bX;
    }

    public static final Unit eLbhX59K(EY5bX eY5bX, Function1 function1, Object obj) {
        eY5bX.setValue(function1.invoke(obj));
        return Unit.INSTANCE;
    }
}
