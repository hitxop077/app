package Z9;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C5n1dZn extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5n1dZn(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C5n1dZn(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C5n1dZn(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                Object[] objArr = {currentActivity, Boxing.boxLong(N5ObrQe.m4aa5ctU), ""};
                tf9n8a5.H8UuVVi h8UuVVi = tf9n8a5.H8UuVVi.eszJ2B0a;
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                this.ihueSqAL = 1;
                obj = h8UuVVi.eszJ2B0a("isTimeDateManipulated", objArr, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj == null) {
                Rule rule = this.zhrt;
                if (rule != null) {
                    V9.U080F.aXYSYCVY(rule);
                }
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(obj, "SAFE")) {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(41, this.zhrt);
            } else {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.zhrt, obj.toString());
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", ">>>>>>>>>>>> detectTimeManipulation: Error: " + e10, e10);
            Rule rule2 = this.zhrt;
            Intrinsics.checkNotNullParameter(rule2, "rule");
            Intrinsics.checkNotNullParameter("ACTIVITY UNAVAILABLE", "reason");
            Response response = new Response(Integer.valueOf(rule2.getRuleid()), "ERROR", rule2.getTitle(), "ACTIVITY UNAVAILABLE");
            N5ObrQe n5ObrQe = N5ObrQe.jEgI;
            if (n5ObrQe != null) {
                n5ObrQe.qrcgs(response);
            }
        }
    }
}
