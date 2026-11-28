package p664vo;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.PCError;

/* JADX INFO: renamed from: vo.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u001cR$\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u001cR$\u0010&\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u001cR$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lvo/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "receiverDetail", "<init>", "(Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;)V", "component1", "()Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "copy", "(Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;)Lvo/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "getReceiverDetail", "accountNumber", "Ljava/lang/String;", "getAccountNumber", "setAccountNumber", "(Ljava/lang/String;)V", "ifsc", "getIfsc", "setIfsc", Constants.EVENTS_BANK_NAME, "getBankName", "setBankName", "displayImageUrl", "getDisplayImageUrl", "setDisplayImageUrl", "vpaType", "getVpaType", "setVpaType", "Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "PCError", "Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "getPCError", "()Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "setPCError", "(Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MTRequesterWrapper extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("PCError")
    private PCError PCError;

    @SerializedName("accountNumber")
    private String accountNumber;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("displayImageUrl")
    private String displayImageUrl;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("receiverDetail")
    private final MTSDKReceiverDetail receiverDetail;

    @SerializedName("vpaType")
    private String vpaType;

    public MTRequesterWrapper(MTSDKReceiverDetail receiverDetail) {
        Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
        this.receiverDetail = receiverDetail;
    }

    public static /* synthetic */ MTRequesterWrapper copy$default(MTRequesterWrapper mTRequesterWrapper, MTSDKReceiverDetail mTSDKReceiverDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mTSDKReceiverDetail = mTRequesterWrapper.receiverDetail;
        }
        return mTRequesterWrapper.copy(mTSDKReceiverDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MTSDKReceiverDetail getReceiverDetail() {
        return this.receiverDetail;
    }

    public final MTRequesterWrapper copy(MTSDKReceiverDetail receiverDetail) {
        Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
        return new MTRequesterWrapper(receiverDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MTRequesterWrapper) && Intrinsics.areEqual(this.receiverDetail, ((MTRequesterWrapper) other).receiverDetail);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getDisplayImageUrl() {
        return this.displayImageUrl;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final PCError getPCError() {
        return this.PCError;
    }

    public final MTSDKReceiverDetail getReceiverDetail() {
        return this.receiverDetail;
    }

    public final String getVpaType() {
        return this.vpaType;
    }

    public int hashCode() {
        return this.receiverDetail.hashCode();
    }

    public final void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setDisplayImageUrl(String str) {
        this.displayImageUrl = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setPCError(PCError pCError) {
        this.PCError = pCError;
    }

    public final void setVpaType(String str) {
        this.vpaType = str;
    }

    public String toString() {
        return "MTRequesterWrapper(receiverDetail=" + this.receiverDetail + ")";
    }
}
