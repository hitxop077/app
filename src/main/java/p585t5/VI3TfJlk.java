package p585t5;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function2 zzzipaaa;
    public final /* synthetic */ boolean zzzipaab;
    public final /* synthetic */ String zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(Function2 function2, boolean z10, String str, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = function2;
        this.zzzipaab = z10;
        this.zzzipaac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VI3TfJlk(this.zzzipaaa, this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VI3TfJlk) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zzzipaaa.invoke(Boxing.boxBoolean(this.zzzipaab), this.zzzipaac);
        return Unit.INSTANCE;
    }
}
