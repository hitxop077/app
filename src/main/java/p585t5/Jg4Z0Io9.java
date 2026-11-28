package p585t5;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 extends ContinuationImpl {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ RFQ3AA8 zzzipaab;
    public int zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(RFQ3AA8 rfq3aa8, Continuation continuation) {
        super(continuation);
        this.zzzipaab = rfq3aa8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzzipaaa = obj;
        this.zzzipaac |= Integer.MIN_VALUE;
        return this.zzzipaab.rtsRj(null, null, null, this);
    }
}
