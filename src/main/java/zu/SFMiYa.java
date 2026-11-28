package zu;

import Z9.KeEzd6Yp;
import Z9.Ncz6mJ;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class SFMiYa extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SFMiYa(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new SFMiYa(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            boolean zPGHyP = Ncz6mJ.pGHyP(NVYHbAY.yDLVZ());
            boolean zQCP0O = Ncz6mJ.qCP0O(NVYHbAY.yDLVZ());
            boolean z10 = Ncz6mJ.sVizei(NVYHbAY.yDLVZ()) == 1;
            String str = zPGHyP + "|" + zQCP0O + "|" + z10 + "|" + Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ());
            if (N5ObrQe.k5fMb4) {
                if (CPitRVD.q1ORKN(this.ihueSqAL)) {
                    CPitRVD.eLbhX59K(39, this.zhrt, str);
                } else {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    boolean z11 = KeEzd6Yp.eszJ2B0a;
                    logUtil.getClass();
                    if (!CPitRVD.q1ORKN(this.ihueSqAL)) {
                        CPitRVD.eLbhX59K(1035, this.zhrt, str);
                    }
                }
            } else if (Intrinsics.areEqual(KeEzd6Yp.oZ7qYn, Boxing.boxBoolean(true)) && CPitRVD.q1ORKN(this.ihueSqAL)) {
                CPitRVD.eLbhX59K(39, this.zhrt, str);
            } else {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                boolean z12 = KeEzd6Yp.eszJ2B0a;
                logUtil2.getClass();
                if (!CPitRVD.q1ORKN(this.ihueSqAL)) {
                    CPitRVD.eLbhX59K(1035, this.zhrt, str);
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
