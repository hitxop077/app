package Z9;

import android.content.Context;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class KpPYc30 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KpPYc30(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KpPYc30(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.ihueSqAL;
        return new KpPYc30(this.zhrt, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String packageName = this.ihueSqAL.getPackageName();
        UWNdZ28P uWNdZ28PEszJ2B0a = EY5bX.eszJ2B0a(this.ihueSqAL, CollectionsKt.listOf((Object[]) new String[]{packageName + "/klo.yui.bnm.SEService", packageName + "/klo.yui.bnm.IsolatedService", packageName + "/klo.yui.bnm.LoggingService"}));
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(uWNdZ28PEszJ2B0a);
        logUtil.getClass();
        if (uWNdZ28PEszJ2B0a.aXYSYCVY) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.xAepMXB(this.zhrt, "Services: " + uWNdZ28PEszJ2B0a.eszJ2B0a);
        }
        return Unit.INSTANCE;
    }
}
