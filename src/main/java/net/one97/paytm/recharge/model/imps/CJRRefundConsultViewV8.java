package net.one97.paytm.recharge.model.imps;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR&\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\t¨\u0006#"}, d2 = {"Lnet/one97/paytm/recharge/model/imps/CJRRefundConsultViewV8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "destination", "", "getDestination", "()Ljava/lang/String;", "setDestination", "(Ljava/lang/String;)V", "destinationText", "getDestinationText", "setDestinationText", "destinationSubText", "getDestinationSubText", "setDestinationSubText", "enableStatus", "getEnableStatus", "setEnableStatus", "disableReason", "getDisableReason", "setDisableReason", "disableReasonText", "getDisableReasonText", "setDisableReasonText", "refundAllocatedInfos", "", "Lnet/one97/paytm/recharge/model/imps/CJRRefundAllocatedInfoV8;", "getRefundAllocatedInfos", "()Ljava/util/List;", "setRefundAllocatedInfos", "(Ljava/util/List;)V", "bankImageUrl", "getBankImageUrl", "setBankImageUrl", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRefundConsultViewV8 extends IJRPaytmDataModel {

    @SerializedName("iconImageUrl")
    private String bankImageUrl;

    @SerializedName("destination")
    private String destination;

    @SerializedName("destinationSubText")
    private String destinationSubText;

    @SerializedName("destinationText")
    private String destinationText;

    @SerializedName("disableReason")
    private String disableReason;

    @SerializedName("disableReasonText")
    private String disableReasonText;

    @SerializedName("enableStatus")
    private String enableStatus;

    @SerializedName("refundAllocatedInfos")
    private List<CJRRefundAllocatedInfoV8> refundAllocatedInfos;

    public final String getBankImageUrl() {
        return this.bankImageUrl;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final String getDestinationSubText() {
        return this.destinationSubText;
    }

    public final String getDestinationText() {
        return this.destinationText;
    }

    public final String getDisableReason() {
        return this.disableReason;
    }

    public final String getDisableReasonText() {
        return this.disableReasonText;
    }

    public final String getEnableStatus() {
        return this.enableStatus;
    }

    public final List<CJRRefundAllocatedInfoV8> getRefundAllocatedInfos() {
        return this.refundAllocatedInfos;
    }

    public final void setBankImageUrl(String str) {
        this.bankImageUrl = str;
    }

    public final void setDestination(String str) {
        this.destination = str;
    }

    public final void setDestinationSubText(String str) {
        this.destinationSubText = str;
    }

    public final void setDestinationText(String str) {
        this.destinationText = str;
    }

    public final void setDisableReason(String str) {
        this.disableReason = str;
    }

    public final void setDisableReasonText(String str) {
        this.disableReasonText = str;
    }

    public final void setEnableStatus(String str) {
        this.enableStatus = str;
    }

    public final void setRefundAllocatedInfos(List<CJRRefundAllocatedInfoV8> list) {
        this.refundAllocatedInfos = list;
    }
}
