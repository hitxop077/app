package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ANa7XE extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Activity yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANa7XE(Rule rule, Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
        this.yDLVZ = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ANa7XE(this.zhrt, this.yDLVZ, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ANa7XE) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Context context = this.ihueSqAL;
            Intrinsics.checkNotNullParameter(context, "context");
            p104db.UjGBKKw.aXYSYCVY = context;
            if (p104db.UjGBKKw.eszJ2B0a == null) {
                p104db.UjGBKKw.eszJ2B0a = new p104db.UjGBKKw(context);
            }
            p104db.UjGBKKw ujGBKKw = p104db.UjGBKKw.eszJ2B0a;
            Intrinsics.checkNotNull(ujGBKKw);
            ujGBKKw.eszJ2B0a(this.zhrt, this.yDLVZ, this.ihueSqAL);
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            logUtil.error("ExCuter", ">>>>>>>>>>>> isMockLocationEnabled: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
