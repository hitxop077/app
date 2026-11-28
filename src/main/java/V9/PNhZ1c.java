package V9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PNhZ1c implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

    public PNhZ1c(kotlinx.coroutines.flow.JQAVH jqavh) {
        this.njNibPNp = jqavh;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        ROakya rOakya;
        if (continuation instanceof ROakya) {
            rOakya = (ROakya) continuation;
            int i10 = rOakya.zhrt;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rOakya.zhrt = i10 - Integer.MIN_VALUE;
            } else {
                rOakya = new ROakya(this, continuation);
            }
        } else {
            rOakya = new ROakya(this, continuation);
        }
        Object obj2 = rOakya.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rOakya.zhrt;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
            if (obj instanceof Ctz0A) {
                rOakya.zhrt = 1;
                if (jqavh.emit(obj, rOakya) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
