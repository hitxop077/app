package Z9;

import android.app.Activity;
import android.content.Context;
import easypay.manager.Constants;
import java.util.ArrayList;
import klo.yui.bnm.NativeInteractor;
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
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Db8eU7XV extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ Activity yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Db8eU7XV(Rule rule, Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = activity;
        this.jy5Wq = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Context context = this.zhrt;
        return new Db8eU7XV(this.jy5Wq, this.yDLVZ, context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Db8eU7XV) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        Rule ruleGA0EO = null;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                tf9n8a5.SFMiYa.eszJ2B0a.zDWsfFRp(this.zhrt);
                Object[] objArr = {this.yDLVZ, Boxing.boxBoolean(true), AppProtecttInteractor.INSTANCE.getBaseAppFlavors()};
                tf9n8a5.H8UuVVi h8UuVVi = tf9n8a5.H8UuVVi.eszJ2B0a;
                String strStr500 = NativeInteractor.INSTANCE.str500();
                this.ihueSqAL = 1;
                obj = h8UuVVi.eszJ2B0a(strStr500, objArr, null, this);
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
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Rule rule = this.jy5Wq;
                if (rule != null) {
                    ruleGA0EO = rule;
                } else if (N5ObrQe.b21f != null) {
                    ruleGA0EO = Ic4QO.gA0EO(Constants.EASY_PAY_GENERIC_CALLBACK);
                }
                if (ruleGA0EO != null) {
                    V9.U080F.aXYSYCVY(ruleGA0EO);
                }
                return Unit.INSTANCE;
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            obj.toString();
            logUtil.getClass();
            String string = obj.toString();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (!Intrinsics.areEqual(string, nativeInteractor.ps(7)) || Intrinsics.areEqual(nativeInteractor.str19(this.zhrt, this.yDLVZ), nativeInteractor.str20())) {
                ArrayList arrayListYxejkub = Ncz6mJ.yxejkub(this.zhrt, this.yDLVZ);
                boolean zIsEmpty = arrayListYxejkub.isEmpty();
                Object obj2 = arrayListYxejkub;
                if (zIsEmpty) {
                    obj2 = "G";
                }
                String str = obj2 + "#" + obj;
                Rule rule2 = this.jy5Wq;
                if (rule2 != null) {
                    ruleGA0EO = rule2;
                } else if (N5ObrQe.b21f != null) {
                    ruleGA0EO = Ic4QO.gA0EO(Constants.EASY_PAY_GENERIC_CALLBACK);
                }
                if (ruleGA0EO != null) {
                    Ncz6mJ.xAepMXB(ruleGA0EO, str);
                }
            } else {
                obj.toString();
                Rule rule3 = this.jy5Wq;
                if (rule3 != null) {
                    Ncz6mJ.oyaOvpOs(rule3.getRuleid(), this.jy5Wq);
                }
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
            logUtil2.error("ScanUtils", e10.toString(), e10);
        }
    }
}
