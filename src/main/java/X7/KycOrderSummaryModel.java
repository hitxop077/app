package X7;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: X7.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ:\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010#¨\u0006&"}, d2 = {"LX7/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCIJRPaytmBankDataModel;", "", RFQ3AA8.GTM_FLIGHT_ORDER_SUMMARU_STATUS, "grandtotal", "", "id", "created_at", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(IILjava/lang/String;Ljava/lang/String;)LX7/MY3jR;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getOrder_status", "setOrder_status", "(I)V", "getGrandtotal", "setGrandtotal", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getCreated_at", "setCreated_at", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KycOrderSummaryModel extends IJRPaytmDataModel {

    @SerializedName("created_at")
    private String created_at;

    @SerializedName("grandtotal")
    private int grandtotal;

    @SerializedName("id")
    private String id;

    @SerializedName(RFQ3AA8.GTM_FLIGHT_ORDER_SUMMARU_STATUS)
    private int order_status;

    public KycOrderSummaryModel() {
        this(0, 0, null, null, 15, null);
    }

    public static /* synthetic */ KycOrderSummaryModel copy$default(KycOrderSummaryModel kycOrderSummaryModel, int i10, int i11, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = kycOrderSummaryModel.order_status;
        }
        if ((i12 & 2) != 0) {
            i11 = kycOrderSummaryModel.grandtotal;
        }
        if ((i12 & 4) != 0) {
            str = kycOrderSummaryModel.id;
        }
        if ((i12 & 8) != 0) {
            str2 = kycOrderSummaryModel.created_at;
        }
        return kycOrderSummaryModel.copy(i10, i11, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOrder_status() {
        return this.order_status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGrandtotal() {
        return this.grandtotal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreated_at() {
        return this.created_at;
    }

    public final KycOrderSummaryModel copy(int order_status, int grandtotal, String id2, String created_at) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new KycOrderSummaryModel(order_status, grandtotal, id2, created_at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KycOrderSummaryModel)) {
            return false;
        }
        KycOrderSummaryModel kycOrderSummaryModel = (KycOrderSummaryModel) other;
        return this.order_status == kycOrderSummaryModel.order_status && this.grandtotal == kycOrderSummaryModel.grandtotal && Intrinsics.areEqual(this.id, kycOrderSummaryModel.id) && Intrinsics.areEqual(this.created_at, kycOrderSummaryModel.created_at);
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final int getGrandtotal() {
        return this.grandtotal;
    }

    public final String getId() {
        return this.id;
    }

    public final int getOrder_status() {
        return this.order_status;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.order_status) * 31) + Integer.hashCode(this.grandtotal)) * 31) + this.id.hashCode()) * 31;
        String str = this.created_at;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setCreated_at(String str) {
        this.created_at = str;
    }

    public final void setGrandtotal(int i10) {
        this.grandtotal = i10;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setOrder_status(int i10) {
        this.order_status = i10;
    }

    public String toString() {
        return "KycOrderSummaryModel(order_status=" + this.order_status + ", grandtotal=" + this.grandtotal + ", id=" + this.id + ", created_at=" + this.created_at + ")";
    }

    public /* synthetic */ KycOrderSummaryModel(int i10, int i11, String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? "" : str, (i12 & 8) != 0 ? null : str2);
    }

    public KycOrderSummaryModel(int i10, int i11, String id2, String str) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.order_status = i10;
        this.grandtotal = i11;
        this.id = id2;
        this.created_at = str;
    }
}
