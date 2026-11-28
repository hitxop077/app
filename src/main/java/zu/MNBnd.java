package zu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MNBnd extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MNBnd(AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MNBnd(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MNBnd(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (!N5ObrQe.pCIH4 && vu.U080F.aXYSYCVY("", "app_protectt_custRefIdAPI").toString().length() > 0) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new GJpNs6(this.ihueSqAL, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, ">>>>>>>>>>>> generateAndEncryptKey: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
