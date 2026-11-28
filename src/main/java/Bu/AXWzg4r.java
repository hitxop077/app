package Bu;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.main.Y0c5LQM;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AXWzg4r extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;
    public final /* synthetic */ List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(N5ObrQe n5ObrQe, List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
        this.zhrt = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AXWzg4r(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AXWzg4r(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.ihueSqAL;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            this.zhrt.size();
            logUtil.getClass();
            N5ObrQe.o5piwL4 = false;
            N5ObrQe n5ObrQe2 = this.ihueSqAL;
            List list = this.zhrt;
            n5ObrQe2.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(tf9n8a5.QChIE25g.njNibPNp, null, null, new Y0c5LQM(n5ObrQe2, list, null), 3, null);
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe3 = this.ihueSqAL;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe3.getClass();
            logUtil2.error("AppProtecttInteractor", ">>>>>>>>>>>> startScanPreFilterProcess: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
