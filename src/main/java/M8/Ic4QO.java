package M8;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Ic4QO extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f315b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ic4QO(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f315b = vxC6IxVA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Ic4QO(this.f315b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Ic4QO(this.f315b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f314a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.f315b.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
            BB13E1gA bB13E1gA = new BB13E1gA(this.f315b, null);
            this.f314a = 1;
            if (androidx.lifecycle.YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, bB13E1gA, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
