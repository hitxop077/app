package zu;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.I4CCheckResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class EfnyevO extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ I4CCheckResponse jy5Wq;
    public final /* synthetic */ AL02fFI qrcgs;
    public final /* synthetic */ Rule xqdx76rP;
    public final /* synthetic */ List yDLVZ;
    public final /* synthetic */ Gb.VI3TfJlk zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EfnyevO(Gb.VI3TfJlk vI3TfJlk, List list, I4CCheckResponse i4CCheckResponse, Rule rule, AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.zhrt = vI3TfJlk;
        this.yDLVZ = list;
        this.jy5Wq = i4CCheckResponse;
        this.xqdx76rP = rule;
        this.qrcgs = aL02fFI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EfnyevO(this.zhrt, this.yDLVZ, this.jy5Wq, this.xqdx76rP, this.qrcgs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EfnyevO) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Gb.VI3TfJlk vI3TfJlk = this.zhrt;
                List list = this.yDLVZ;
                List<String> listOfPackageName = this.jy5Wq.getListOfPackageName();
                Rule rule = this.xqdx76rP;
                this.ihueSqAL = 1;
                Object objEszJ2B0a = vI3TfJlk.eszJ2B0a.aXYSYCVY.eszJ2B0a.eszJ2B0a(list, listOfPackageName, rule, this);
                if (objEszJ2B0a != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEszJ2B0a = Unit.INSTANCE;
                }
                if (objEszJ2B0a != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEszJ2B0a = Unit.INSTANCE;
                }
                if (objEszJ2B0a != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEszJ2B0a = Unit.INSTANCE;
                }
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.qrcgs.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, "callI4CServerConfig: Error: =====>>:: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
