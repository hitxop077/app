package Z9;

import android.app.Activity;
import android.content.Context;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B56B0 extends SuspendLambda implements Function2 {
    public Object ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ Context yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B56B0(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = context;
        this.jy5Wq = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new B56B0(this.jy5Wq, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.yDLVZ;
        return new B56B0(this.jy5Wq, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e7 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:31:0x00aa, B:33:0x00c8, B:35:0x00d6, B:36:0x00e7, B:37:0x0108, B:39:0x010c, B:40:0x010f, B:13:0x0021, B:24:0x007b, B:16:0x0028, B:18:0x002c, B:21:0x0034, B:42:0x0112), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010c A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:31:0x00aa, B:33:0x00c8, B:35:0x00d6, B:36:0x00e7, B:37:0x0108, B:39:0x010c, B:40:0x010f, B:13:0x0021, B:24:0x007b, B:16:0x0028, B:18:0x002c, B:21:0x0034, B:42:0x0112), top: B:49:0x0009 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00e7, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Rule rule;
        String string;
        NativeInteractor nativeInteractor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = N5ObrQe.oj9tly;
                if (str != null && str.length() != 0) {
                    tf9n8a5.SFMiYa.eszJ2B0a.zDWsfFRp(this.yDLVZ);
                    AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                    Activity currentActivity = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                    String str2 = N5ObrQe.oj9tly;
                    Intrinsics.checkNotNull(str2);
                    Object[] objArr = {currentActivity, boolBoxBoolean, str2 + "||" + companion.getBaseAppFlavors()};
                    tf9n8a5.H8UuVVi h8UuVVi = tf9n8a5.H8UuVVi.eszJ2B0a;
                    String strStr44 = NativeInteractor.INSTANCE.str44();
                    this.zhrt = 1;
                    obj = h8UuVVi.eszJ2B0a(strStr44, objArr, null, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                return Unit.INSTANCE;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            if (obj2 != null && obj != null) {
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                obj2.toString();
                obj.toString();
                logUtil.getClass();
                string = obj2.toString();
                nativeInteractor = NativeInteractor.INSTANCE;
                if (Intrinsics.areEqual(string, nativeInteractor.ps(7)) || !Intrinsics.areEqual(obj.toString(), nativeInteractor.ps(7))) {
                    String str3 = "A:-" + obj2 + "#" + obj;
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.jy5Wq, str3);
                } else {
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
                    obj2.toString();
                }
                return Unit.INSTANCE;
            }
            rule = this.jy5Wq;
            if (rule != null) {
                V9.U080F.aXYSYCVY(rule);
            }
            return Unit.INSTANCE;
            AppProtecttInteractor.Companion companion2 = AppProtecttInteractor.INSTANCE;
            Activity currentActivity2 = companion2.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            Object[] objArr2 = {currentActivity2, Boxing.boxBoolean(true), companion2.getBaseAppFlavors()};
            tf9n8a5.H8UuVVi h8UuVVi2 = tf9n8a5.H8UuVVi.eszJ2B0a;
            String strStr41 = NativeInteractor.INSTANCE.str41();
            this.ihueSqAL = obj;
            this.zhrt = 2;
            Object objEszJ2B0a = h8UuVVi2.eszJ2B0a(strStr41, objArr2, null, this);
            if (objEszJ2B0a != coroutine_suspended) {
                obj2 = obj;
                obj = objEszJ2B0a;
                if (obj2 != null) {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                    obj2.toString();
                    obj.toString();
                    logUtil2.getClass();
                    string = obj2.toString();
                    nativeInteractor = NativeInteractor.INSTANCE;
                    if (Intrinsics.areEqual(string, nativeInteractor.ps(7))) {
                        String str4 = "A:-" + obj2 + "#" + obj;
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.jy5Wq, str4);
                    } else {
                        String str5 = "A:-" + obj2 + "#" + obj;
                        Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.jy5Wq, str5);
                    }
                    return Unit.INSTANCE;
                }
                rule = this.jy5Wq;
                if (rule != null) {
                    V9.U080F.aXYSYCVY(rule);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(RkpDetection.RKP_TAG, ">>>>>>>>>>>> appDebugging: Error: " + e10, e10);
            Rule rule2 = this.jy5Wq;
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
