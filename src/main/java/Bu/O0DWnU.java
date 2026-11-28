package Bu;

import Z9.Ncz6mJ;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class O0DWnU extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;
    public final /* synthetic */ N5ObrQe zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(String str, N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
        this.zhrt = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new O0DWnU(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new O0DWnU(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (StringsKt.contains$default((CharSequence) this.ihueSqAL, (CharSequence) "No Internet", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) this.ihueSqAL, (CharSequence) "OfflineSDK", false, 2, (Object) null)) {
            N5ObrQe.w0jNEBUB = true;
        }
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        Ncz6mJ.zlPyDfl(this.ihueSqAL);
        LogUtil logUtil = LogUtil.INSTANCE;
        N5ObrQe n5ObrQe = this.zhrt;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        n5ObrQe.getClass();
        logUtil.getClass();
        this.zhrt.zhrt();
        this.zhrt.ihueSqAL(true);
        try {
            NativeInteractor.INSTANCE.tb63lq();
        } catch (Throwable th2) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            this.zhrt.getClass();
            LogUtil.error$default(logUtil2, "AppProtecttInteractor", "tb63lq: " + th2, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
