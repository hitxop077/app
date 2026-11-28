package Z9;

import android.app.Activity;
import klo.yui.bnm.NativeInteractor;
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
/* JADX INFO: loaded from: classes11.dex */
public final class ZzUok5 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Activity ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZzUok5(Activity activity, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = activity;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZzUok5(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ZzUok5(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String[] strArrKnownUnsecuredAppsPackages = NativeInteractor.INSTANCE.knownUnsecuredAppsPackages();
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        Activity activity = this.ihueSqAL;
        try {
            for (String str : strArrKnownUnsecuredAppsPackages) {
                try {
                    activity.getPackageManager().getPackageInfo(str, 0);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                    logUtil.getClass();
                    return Unit.INSTANCE;
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
                }
            }
            tf9n8a5.SFMiYa sFMiYa = tf9n8a5.SFMiYa.eszJ2B0a;
            Object[] requiredDetails = {this.ihueSqAL, String.valueOf(this.zhrt.getRuleaction()), String.valueOf(this.zhrt.getRedirecturl())};
            Intrinsics.checkNotNullParameter(requiredDetails, "requiredDetails");
            Intrinsics.checkNotNullParameter("YWN0aXZpdHlPbkNyZWF0ZWQ", "method");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new tf9n8a5.GAJbYy(requiredDetails, "YWN0aXZpdHlPbkNyZWF0ZWQ", null), 2, null);
        } catch (Exception e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil2, "ScanCore", "An error occurred in activityLogger: " + e11.getMessage(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
