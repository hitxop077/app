package zu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DoAffirmationResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class PNhZ1c extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;
    public final /* synthetic */ DoAffirmationResponse yDLVZ;
    public final /* synthetic */ CommonRequest zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNhZ1c(AL02fFI aL02fFI, CommonRequest commonRequest, DoAffirmationResponse doAffirmationResponse, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
        this.zhrt = commonRequest;
        this.yDLVZ = doAffirmationResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PNhZ1c(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PNhZ1c) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(this.ihueSqAL.aXYSYCVY, "access$getTAG$p(...)");
            DeviceDetails deviceDetails = this.zhrt.getDeviceDetails();
            Intrinsics.checkNotNull(deviceDetails);
            deviceDetails.getRootStatus();
            this.yDLVZ.getRootStatus();
            this.yDLVZ.getIsblacklisting();
            logUtil.getClass();
            AL02fFI aL02fFI = this.ihueSqAL;
            CommonRequest commonRequest = this.zhrt;
            DoAffirmationResponse response = this.yDLVZ;
            Intrinsics.checkNotNullExpressionValue(response, "$response");
            AL02fFI.osx7Pl0E(aL02fFI, commonRequest, response);
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String str = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            LogUtil.error$default(logUtil2, str, e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
