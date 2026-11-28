package Z9;

import klo.yui.bnm.NativeInteractor;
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
public final class WNxFDvX extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WNxFDvX(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WNxFDvX(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new WNxFDvX(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (Intrinsics.areEqual(nativeInteractor.getDetectIsFridaRunning(), nativeInteractor.getStrF1())) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.zhrt, nativeInteractor.getDetectIsFridaRunning() + "|-|" + Ncz6mJ.wZvYQ());
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.y6h7upOh) {
                Rule fridaRuleObject = this.zhrt;
                Intrinsics.checkNotNullParameter(fridaRuleObject, "fridaRuleObject");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new WNxFDvX(fridaRuleObject, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", ">>>>>>>>>>>> loadFridalib: Error: " + e10, e10);
        } catch (UnsatisfiedLinkError e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
            LogUtil.error$default(logUtil2, "ScanUtils", ">>>>>>>>>>>> loadFridalib: Error: " + e11, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
