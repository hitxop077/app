package Z9;

import android.os.Build;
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
public final class JmXmcSi extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JmXmcSi(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JmXmcSi(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                int sCTiChek = NativeInteractor.INSTANCE.getSCTiChek();
                LogUtil logUtil = LogUtil.INSTANCE;
                B7jyquGm b7jyquGm = B7jyquGm.eszJ2B0a;
                logUtil.getClass();
                if (sCTiChek != 0) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.ihueSqAL, sCTiChek + "|" + Ncz6mJ.wZvYQ());
                } else {
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            B7jyquGm b7jyquGm2 = B7jyquGm.eszJ2B0a;
            LogUtil.error$default(logUtil2, "TimeDetector", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
