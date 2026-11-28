package vu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JmXmcSi extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JmXmcSi(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JmXmcSi(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        androidx.datastore.core.HicDZW hicDZW = XbU7b.aXYSYCVY;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.ENTITY_TYPE_STORE);
            hicDZW = null;
        }
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this.zhrt, null);
        this.ihueSqAL = 1;
        Object objEszJ2B0a = androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZW, vI3TfJlk, this);
        return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
    }
}
