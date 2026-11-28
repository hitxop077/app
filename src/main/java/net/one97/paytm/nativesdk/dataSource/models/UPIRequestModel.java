package net.one97.paytm.nativesdk.dataSource.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.instruments.upipush.model.BaseVpaDetail;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/models/UPIRequestModel;", "Lnet/one97/paytm/nativesdk/dataSource/models/PaymentRequestModel;", SFMiYa.KEY_PIN, "", "flowType", "Lnet/one97/paytm/nativesdk/dataSource/utils/PaymentUtility$FlowType;", "paymentFlow", "sequenceNo", "deviceId", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/BaseVpaDetail;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/dataSource/utils/PaymentUtility$FlowType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/BaseVpaDetail;)V", "getPin", "()Ljava/lang/String;", "getFlowType", "()Lnet/one97/paytm/nativesdk/dataSource/utils/PaymentUtility$FlowType;", "getSequenceNo", "getDeviceId", "getVpaDetail", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/BaseVpaDetail;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPIRequestModel extends PaymentRequestModel {
    public static final int $stable = 0;
    private final String deviceId;
    private final PaymentUtility.FlowType flowType;
    private final String pin;
    private final String sequenceNo;
    private final BaseVpaDetail vpaDetail;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UPIRequestModel(String pin, PaymentUtility.FlowType flowType, String paymentFlow, String sequenceNo, String deviceId, BaseVpaDetail vpaDetail) {
        super(paymentFlow);
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(sequenceNo, "sequenceNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(vpaDetail, "vpaDetail");
        this.pin = pin;
        this.flowType = flowType;
        this.sequenceNo = sequenceNo;
        this.deviceId = deviceId;
        this.vpaDetail = vpaDetail;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final PaymentUtility.FlowType getFlowType() {
        return this.flowType;
    }

    public final String getPin() {
        return this.pin;
    }

    public final String getSequenceNo() {
        return this.sequenceNo;
    }

    public final BaseVpaDetail getVpaDetail() {
        return this.vpaDetail;
    }
}
