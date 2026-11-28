package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JdrFMi extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JdrFMi(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JdrFMi(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JdrFMi(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            String strAXYSYCVY = tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop | grep ro.rising", true);
            String strAXYSYCVY2 = tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop | grep ro.lineage", true);
            String strAXYSYCVY3 = tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop | grep ro.blackiron", true);
            String strAXYSYCVY4 = tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop | grep ro.evolution", true);
            if (strAXYSYCVY.length() <= 0 && strAXYSYCVY2.length() <= 0 && strAXYSYCVY3.length() <= 0 && strAXYSYCVY4.length() <= 0) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.getClass();
            } else {
                LogUtil.INSTANCE.getClass();
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.ihueSqAL, strAXYSYCVY + "||" + strAXYSYCVY2 + "||" + strAXYSYCVY3 + "||" + strAXYSYCVY4 + "||" + NativeInteractor.INSTANCE.getKeVersion());
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            e10.toString();
            logUtil2.getClass();
        }
        return Unit.INSTANCE;
    }
}
