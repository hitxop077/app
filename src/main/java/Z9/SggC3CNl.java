package Z9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SggC3CNl extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SggC3CNl(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SggC3CNl(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new SggC3CNl(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (N5ObrQe.lDX89 == null) {
            LogUtil.INSTANCE.getClass();
            return Unit.INSTANCE;
        }
        if (!Au.Bv3FS.eszJ2B0a(NVYHbAY.yDLVZ(), "ai.protectt.app.runtime.module.cfg")) {
            LogUtil.INSTANCE.getClass();
            return Unit.INSTANCE;
        }
        Au.JQAVH jqavh = Au.XbU7b.eszJ2B0a;
        Au.XbU7b.eLbhX59K(NVYHbAY.yDLVZ(), this.ihueSqAL, Au.VVpVRy.XFILE_ONLY);
        return Unit.INSTANCE;
    }
}
