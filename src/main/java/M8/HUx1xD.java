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
public final class HUx1xD extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f307b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HUx1xD(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f307b = vxC6IxVA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HUx1xD(this.f307b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new HUx1xD(this.f307b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f306a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.f307b.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
            IvVqPzQ ivVqPzQ = new IvVqPzQ(this.f307b, null);
            this.f306a = 1;
            if (androidx.lifecycle.YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, ivVqPzQ, this) == coroutine_suspended) {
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
