package tf9n8a5;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GJpNs6 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GJpNs6(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GJpNs6(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new GJpNs6(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
            Rule rule = this.zhrt;
            this.ihueSqAL = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new Z9.IvVqPzQ(rule, null), this);
            if (objDUI84 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objDUI84 = Unit.INSTANCE;
            }
            if (objDUI84 == coroutine_suspended) {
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
