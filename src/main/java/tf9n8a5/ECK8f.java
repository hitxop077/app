package tf9n8a5;

import Z9.MwFCYRl;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECK8f(List list, Continuation continuation) {
        super(2, continuation);
        this.zhrt = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ECK8f eCK8f = new ECK8f(this.zhrt, continuation);
        eCK8f.ihueSqAL = obj;
        return eCK8f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ECK8f eCK8f = new ECK8f(this.zhrt, (Continuation) obj2);
        eCK8f.ihueSqAL = (kotlinx.coroutines.QLaNltKD) obj;
        return eCK8f.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM429constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List list = this.zhrt;
        try {
            Result.Companion companion = Result.INSTANCE;
            HashMap map = MwFCYRl.aXYSYCVY;
            Z9.WK4bFH.eszJ2B0a().getClass();
            objM429constructorimpl = Result.m429constructorimpl(MwFCYRl.aXYSYCVY(list));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil.error$default(LogUtil.INSTANCE, "FeatureFileDecrypt", "processRuleConfigListAndSave failed: " + thM432exceptionOrNullimpl.getMessage(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
