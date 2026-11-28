package Z9;

import java.util.List;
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
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EknO3 extends SuspendLambda implements Function2 {
    public long ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ Rule xqdx76rP;
    public Gb.VI3TfJlk yDLVZ;
    public long zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EknO3(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.xqdx76rP = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EknO3(this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new EknO3(this.xqdx76rP, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Gb.VI3TfJlk appScanUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.jy5Wq;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            System.currentTimeMillis();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Gb.VI3TfJlk vI3TfJlk = new Gb.VI3TfJlk(NVYHbAY.yDLVZ());
            LogUtil logUtil = LogUtil.INSTANCE;
            System.currentTimeMillis();
            logUtil.getClass();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Rule rule = this.xqdx76rP;
            this.yDLVZ = vI3TfJlk;
            this.ihueSqAL = jCurrentTimeMillis;
            this.zhrt = jCurrentTimeMillis2;
            this.jy5Wq = 1;
            Object objEszJ2B0a = vI3TfJlk.eszJ2B0a.eszJ2B0a(rule, this);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            appScanUseCase = vI3TfJlk;
            obj = objEszJ2B0a;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gb.VI3TfJlk vI3TfJlk2 = this.yDLVZ;
            ResultKt.throwOnFailure(obj);
            appScanUseCase = vI3TfJlk2;
        }
        List installedApps = (List) obj;
        LogUtil logUtil2 = LogUtil.INSTANCE;
        System.currentTimeMillis();
        installedApps.size();
        logUtil2.getClass();
        if (!installedApps.isEmpty()) {
            System.currentTimeMillis();
            zu.AL02fFI aL02fFI = N5ObrQe.hVQe;
            if (aL02fFI != null) {
                Rule rule2 = this.xqdx76rP;
                Intrinsics.checkNotNullParameter(installedApps, "installedApps");
                Intrinsics.checkNotNullParameter(appScanUseCase, "appScanUseCase");
                Intrinsics.checkNotNullParameter(rule2, "rule");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new zu.ItX6BnZf(installedApps, aL02fFI, appScanUseCase, rule2, null), 2, null);
            }
            System.currentTimeMillis();
        }
        System.currentTimeMillis();
        return Unit.INSTANCE;
    }
}
