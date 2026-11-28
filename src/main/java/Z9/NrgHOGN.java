package Z9;

import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NrgHOGN extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NrgHOGN(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        List<String> groupValues;
        String str;
        int jitCount = NativeInteractor.INSTANCE.getJitCount();
        LogUtil logUtil = LogUtil.INSTANCE;
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        logUtil.getClass();
        String strSgXstV = ANa7XE.sgXstV();
        Integer numValueOf = null;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("Links: (\\d+)"), tf9n8a5.Jg4Z0Io9.aXYSYCVY("stat /debug_ramdisk", true), 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        }
        boolean z10 = numValueOf != null && numValueOf.intValue() > 2;
        if (jitCount == 0 && strSgXstV.length() <= 0 && !z10) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        if (strSgXstV.length() == 0) {
            strSgXstV = "G";
        }
        Ncz6mJ.xAepMXB(rule, "linksOfRamdisk:" + numValueOf + "||JIT_COUNT:-" + jitCount + "||ExceptionRes:-" + ((Object) strSgXstV) + "|" + Ncz6mJ.wZvYQ());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NrgHOGN(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NrgHOGN(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final Rule rule = this.zhrt;
                Runnable runnable = new Runnable() { // from class: Z9.XyHtCm
                    @Override // java.lang.Runnable
                    public final void run() {
                        NrgHOGN.ihueSqAL(rule);
                    }
                };
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                Rule rule2 = this.zhrt;
                this.ihueSqAL = 1;
                if (aNa7XE.uTIfLNK0(rule2, runnable, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
