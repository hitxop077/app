package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DrXCNOo9 implements TPlO3 {
    public static final DrXCNOo9 eszJ2B0a = new DrXCNOo9();

    @Override // androidx.compose.foundation.TPlO3
    public androidx.compose.ui.JQAVH aXYSYCVY() {
        return androidx.compose.ui.JQAVH.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.TPlO3
    public long eLbhX59K(long j10, int i10, Function1 function1) {
        return ((fu36n3.W7Cnq5) function1.invoke(fu36n3.W7Cnq5.zDWsfFRp(j10))).bsO5Vo();
    }

    @Override // androidx.compose.foundation.TPlO3
    public boolean eszJ2B0a() {
        return false;
    }

    @Override // androidx.compose.foundation.TPlO3
    public Object zDWsfFRp(long j10, Function2 function2, Continuation continuation) {
        Object objInvoke = function2.invoke(fxz8mb.LksRT6.aXYSYCVY(j10), continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }
}
