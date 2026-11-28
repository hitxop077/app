package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.LksRT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/paytmbank/walletnew/LksRT6;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/RyQme;", "responseBody", "", "statusCode", "statusMessage", "<init>", "(Lcom/paytmbank/walletnew/RyQme;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/walletnew/RyQme;", "()Lcom/paytmbank/walletnew/RyQme;", "b", "Ljava/lang/String;", "getStatusCode", "c", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubscriptionStatusModel extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("response")
    private final SubscriptionResponseBody responseBody;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusCode")
    private final String statusCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusMessage")
    private final String statusMessage;

    public SubscriptionStatusModel() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SubscriptionResponseBody getResponseBody() {
        return this.responseBody;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionStatusModel)) {
            return false;
        }
        SubscriptionStatusModel subscriptionStatusModel = (SubscriptionStatusModel) other;
        return Intrinsics.areEqual(this.responseBody, subscriptionStatusModel.responseBody) && Intrinsics.areEqual(this.statusCode, subscriptionStatusModel.statusCode) && Intrinsics.areEqual(this.statusMessage, subscriptionStatusModel.statusMessage);
    }

    public int hashCode() {
        SubscriptionResponseBody subscriptionResponseBody = this.responseBody;
        int iHashCode = (subscriptionResponseBody == null ? 0 : subscriptionResponseBody.hashCode()) * 31;
        String str = this.statusCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusMessage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionStatusModel(responseBody=" + this.responseBody + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ")";
    }

    public /* synthetic */ SubscriptionStatusModel(SubscriptionResponseBody subscriptionResponseBody, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : subscriptionResponseBody, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public SubscriptionStatusModel(SubscriptionResponseBody subscriptionResponseBody, String str, String str2) {
        this.responseBody = subscriptionResponseBody;
        this.statusCode = str;
        this.statusMessage = str2;
    }
}
