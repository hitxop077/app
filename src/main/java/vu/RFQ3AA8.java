package vu;

import com.google.gson.Gson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 extends SuspendLambda implements Function2 {
    public final /* synthetic */ BlackListAppInfo ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(BlackListAppInfo blackListAppInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = blackListAppInfo;
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RFQ3AA8(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RFQ3AA8(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            String json = new Gson().toJson(this.ihueSqAL);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            XbU7b.q1ORKN("abl:" + this.zhrt, json);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PrefRepository", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
