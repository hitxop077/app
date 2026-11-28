package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EY5bX extends MY3jR {
    public final Function2 njNibPNp;

    public EY5bX(Function2 function2) {
        this.njNibPNp = function2;
    }

    @Override // kotlinx.coroutines.flow.MY3jR
    public Object osx7Pl0E(JQAVH jqavh, Continuation continuation) {
        Object objInvoke = this.njNibPNp.invoke(jqavh, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }
}
