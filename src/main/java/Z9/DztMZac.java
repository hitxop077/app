package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DztMZac extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DztMZac(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DztMZac(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new DztMZac(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                if (ANa7XE.aNB31q(this.zhrt)) {
                    this.ihueSqAL = 1;
                    obj = aNa7XE.jAM6dcNA(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    String scanWithContext = NativeInteractor.INSTANCE.getScanWithContext();
                    LogUtil logUtil = LogUtil.INSTANCE;
                    B7jyquGm b7jyquGm = B7jyquGm.eszJ2B0a;
                    logUtil.getClass();
                    if (StringsKt.isBlank(scanWithContext) || scanWithContext.length() <= 0) {
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                    } else {
                        Rule rule = this.zhrt;
                        String resultInfo = scanWithContext + "|" + Ncz6mJ.wZvYQ();
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                String scanWithContext2 = NativeInteractor.INSTANCE.getScanWithContext();
                LogUtil logUtil2 = LogUtil.INSTANCE;
                B7jyquGm b7jyquGm2 = B7jyquGm.eszJ2B0a;
                logUtil2.getClass();
                if (StringsKt.isBlank(scanWithContext2) || scanWithContext2.length() <= 0) {
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                } else {
                    Rule rule2 = this.zhrt;
                    String resultInfo2 = scanWithContext2 + "|" + Ncz6mJ.wZvYQ();
                    Intrinsics.checkNotNullParameter(rule2, "rule");
                    Intrinsics.checkNotNullParameter(resultInfo2, "resultInfo");
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule2, resultInfo2, null), 2, null);
                }
            } else {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            B7jyquGm b7jyquGm3 = B7jyquGm.eszJ2B0a;
            LogUtil.error$default(logUtil3, "TimeDetector", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
