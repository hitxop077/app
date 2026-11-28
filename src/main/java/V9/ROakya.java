package V9;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ROakya extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ PNhZ1c yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ROakya(PNhZ1c pNhZ1c, Continuation continuation) {
        super(continuation);
        this.yDLVZ = pNhZ1c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.zhrt |= Integer.MIN_VALUE;
        return this.yDLVZ.emit(null, this);
    }
}
