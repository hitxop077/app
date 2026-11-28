package Z9;

import android.content.Intent;
import java.util.HashMap;
import klo.yui.bnm.IsolatedService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ArqY6z extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArqY6z(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (NVYHbAY.yDLVZ().bindService(new Intent(NVYHbAY.yDLVZ(), (Class<?>) IsolatedService.class), ANa7XE.eImdmIyv, 1)) {
                return;
            }
            ANa7XE.zDWsfFRp();
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter("ISOLATED SERVICE BIND FAILED", "reason");
            Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "ISOLATED SERVICE BIND FAILED");
            N5ObrQe n5ObrQe = N5ObrQe.jEgI;
            if (n5ObrQe != null) {
                n5ObrQe.qrcgs(response);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            logUtil.error("ScanCore", e10.toString(), e10);
            ANa7XE.zDWsfFRp();
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter("ISOLATED SERVICE BIND FAILED", "reason");
            Response response2 = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "ISOLATED SERVICE BIND FAILED");
            N5ObrQe n5ObrQe2 = N5ObrQe.jEgI;
            if (n5ObrQe2 != null) {
                n5ObrQe2.qrcgs(response2);
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ArqY6z(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ArqY6z(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (!Au.Bv3FS.eszJ2B0a(NVYHbAY.yDLVZ(), "ai.protectt.app.runtime.module.iop")) {
                    Rule rule = this.zhrt;
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    Intrinsics.checkNotNullParameter("ISOLATED SERVICE DISABLED", "reason");
                    Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "ISOLATED SERVICE DISABLED");
                    N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                    if (n5ObrQe != null) {
                        n5ObrQe.qrcgs(response);
                    }
                    return Unit.INSTANCE;
                }
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.getClass();
                final Rule rule2 = this.zhrt;
                Runnable runnable = new Runnable() { // from class: Z9.DuA2vx
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArqY6z.ihueSqAL(rule2);
                    }
                };
                HashMap map = MwFCYRl.aXYSYCVY;
                WK4bFH.aXYSYCVY(219);
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                Rule rule3 = this.zhrt;
                this.ihueSqAL = 1;
                if (aNa7XE2.uTIfLNK0(rule3, runnable, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            logUtil2.error("ScanCore", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
