package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.RyQme, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/walletnew/RyQme;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/CadWAic;", "addMoneyDetail", "Lcom/paytmbank/walletnew/FQDev1;", "subscriptionDetail", "<init>", "(Lcom/paytmbank/walletnew/CadWAic;Lcom/paytmbank/walletnew/FQDev1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/walletnew/CadWAic;", "()Lcom/paytmbank/walletnew/CadWAic;", "b", "Lcom/paytmbank/walletnew/FQDev1;", "()Lcom/paytmbank/walletnew/FQDev1;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubscriptionResponseBody extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("addMoneyDetail")
    private final AddMoneyDetail addMoneyDetail;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("subscriptionDetail")
    private final SubscriptionDetail subscriptionDetail;

    public SubscriptionResponseBody() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddMoneyDetail getAddMoneyDetail() {
        return this.addMoneyDetail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SubscriptionDetail getSubscriptionDetail() {
        return this.subscriptionDetail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionResponseBody)) {
            return false;
        }
        SubscriptionResponseBody subscriptionResponseBody = (SubscriptionResponseBody) other;
        return Intrinsics.areEqual(this.addMoneyDetail, subscriptionResponseBody.addMoneyDetail) && Intrinsics.areEqual(this.subscriptionDetail, subscriptionResponseBody.subscriptionDetail);
    }

    public int hashCode() {
        AddMoneyDetail addMoneyDetail = this.addMoneyDetail;
        int iHashCode = (addMoneyDetail == null ? 0 : addMoneyDetail.hashCode()) * 31;
        SubscriptionDetail subscriptionDetail = this.subscriptionDetail;
        return iHashCode + (subscriptionDetail != null ? subscriptionDetail.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionResponseBody(addMoneyDetail=" + this.addMoneyDetail + ", subscriptionDetail=" + this.subscriptionDetail + ")";
    }

    public /* synthetic */ SubscriptionResponseBody(AddMoneyDetail addMoneyDetail, SubscriptionDetail subscriptionDetail, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : addMoneyDetail, (i10 & 2) != 0 ? null : subscriptionDetail);
    }

    public SubscriptionResponseBody(AddMoneyDetail addMoneyDetail, SubscriptionDetail subscriptionDetail) {
        this.addMoneyDetail = addMoneyDetail;
        this.subscriptionDetail = subscriptionDetail;
    }
}
