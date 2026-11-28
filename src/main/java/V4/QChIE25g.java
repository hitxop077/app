package V4;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QChIE25g extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ RNKsLmd zzzipaab;
    public final /* synthetic */ Context zzzipaac;
    public final /* synthetic */ O0DWnU zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QChIE25g(RNKsLmd rNKsLmd, Context context, O0DWnU o0DWnU, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = rNKsLmd;
        this.zzzipaac = context;
        this.zzzipaad = o0DWnU;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QChIE25g(this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QChIE25g) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        RNKsLmd rNKsLmd = this.zzzipaab;
        Context context = this.zzzipaac;
        UjGBKKw ujGBKKw = this.zzzipaad.eszJ2B0a;
        this.zzzipaaa = 1;
        Boolean boolEszJ2B0a = rNKsLmd.eszJ2B0a(context, ujGBKKw);
        return boolEszJ2B0a == coroutine_suspended ? coroutine_suspended : boolEszJ2B0a;
    }
}
