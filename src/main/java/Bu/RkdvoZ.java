package Bu;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RkdvoZ extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RkdvoZ(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RkdvoZ(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RkdvoZ(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (pu.MY3jR.eLbhX59K == null) {
                pu.MY3jR.eLbhX59K = new pu.MY3jR();
            }
            pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
            Intrinsics.checkNotNull(mY3jR);
            List rules = mY3jR.aXYSYCVY();
            if (rules.isEmpty()) {
                return Unit.INSTANCE;
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(rules, "rules");
            this.ihueSqAL.yDLVZ(CollectionsKt.sortedWith(rules, ComparisonsKt.compareBy(AAnYcst.ihueSqAL, YcaGN.ihueSqAL)));
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.ihueSqAL;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            e10.toString();
            logUtil.getClass();
        }
    }
}
