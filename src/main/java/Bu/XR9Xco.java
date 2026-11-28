package Bu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XR9Xco extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XR9Xco(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XR9Xco(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            for (String str : CollectionsKt.listOf((Object[]) new String[]{"AdaptiveDB", "RuleConfigDB_v2", "RuleConfigDB", "VulnerabilityFoundDB_v2", "VulnerabilityFoundDB", "AppListDB_v2", "AppListDB", "AddParamDB_v2", "AddParamDB", "SkipRuleDB"})) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (NVYHbAY.yDLVZ().getDatabasePath(str).exists()) {
                    NVYHbAY.yDLVZ().deleteDatabase(str);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.ihueSqAL;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e10);
            LogUtil.error$default(logUtil, "AppProtecttInteractor", sb2.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
