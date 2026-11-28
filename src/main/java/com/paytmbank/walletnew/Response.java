package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.LQxb1W8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR2\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/paytmbank/walletnew/LQxb1W8;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/Xgs0cU;", "distribution", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/HDuQFWO;", "Lkotlin/collections/ArrayList;", "subDistrubution", "<init>", "(Lcom/paytmbank/walletnew/Xgs0cU;Ljava/util/ArrayList;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/walletnew/Xgs0cU;", "()Lcom/paytmbank/walletnew/Xgs0cU;", "setDistribution", "(Lcom/paytmbank/walletnew/Xgs0cU;)V", "b", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setSubDistrubution", "(Ljava/util/ArrayList;)V", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Response extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("dist")
    private SpendAnalyticsDistribution distribution;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("subDis")
    private ArrayList<Subdistribution> subDistrubution;

    public /* synthetic */ Response(SpendAnalyticsDistribution spendAnalyticsDistribution, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(spendAnalyticsDistribution, (i10 & 2) != 0 ? new ArrayList() : arrayList);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SpendAnalyticsDistribution getDistribution() {
        return this.distribution;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getSubDistrubution() {
        return this.subDistrubution;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return Intrinsics.areEqual(this.distribution, response.distribution) && Intrinsics.areEqual(this.subDistrubution, response.subDistrubution);
    }

    public int hashCode() {
        return (this.distribution.hashCode() * 31) + this.subDistrubution.hashCode();
    }

    public String toString() {
        return "Response(distribution=" + this.distribution + ", subDistrubution=" + this.subDistrubution + ")";
    }

    public Response(SpendAnalyticsDistribution distribution, ArrayList subDistrubution) {
        Intrinsics.checkNotNullParameter(distribution, "distribution");
        Intrinsics.checkNotNullParameter(subDistrubution, "subDistrubution");
        this.distribution = distribution;
        this.subDistrubution = subDistrubution;
    }
}
