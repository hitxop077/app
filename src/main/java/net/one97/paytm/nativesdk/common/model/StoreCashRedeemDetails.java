package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003JD\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "points", "", "amount", "Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;", "rules", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemRules;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;Ljava/util/ArrayList;)V", "getPoints", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmount", "()Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;", "getRules", "()Ljava/util/ArrayList;", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;Ljava/util/ArrayList;)Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StoreCashRedeemDetails extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private final StoreCashAmount amount;

    @SerializedName("points")
    private final Double points;

    @SerializedName("rule")
    private final ArrayList<StoreCashRedeemRules> rules;

    public StoreCashRedeemDetails(Double d10, StoreCashAmount storeCashAmount, ArrayList<StoreCashRedeemRules> arrayList) {
        this.points = d10;
        this.amount = storeCashAmount;
        this.rules = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreCashRedeemDetails copy$default(StoreCashRedeemDetails storeCashRedeemDetails, Double d10, StoreCashAmount storeCashAmount, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = storeCashRedeemDetails.points;
        }
        if ((i10 & 2) != 0) {
            storeCashAmount = storeCashRedeemDetails.amount;
        }
        if ((i10 & 4) != 0) {
            arrayList = storeCashRedeemDetails.rules;
        }
        return storeCashRedeemDetails.copy(d10, storeCashAmount, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getPoints() {
        return this.points;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreCashAmount getAmount() {
        return this.amount;
    }

    public final ArrayList<StoreCashRedeemRules> component3() {
        return this.rules;
    }

    public final StoreCashRedeemDetails copy(Double points, StoreCashAmount amount, ArrayList<StoreCashRedeemRules> rules) {
        return new StoreCashRedeemDetails(points, amount, rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreCashRedeemDetails)) {
            return false;
        }
        StoreCashRedeemDetails storeCashRedeemDetails = (StoreCashRedeemDetails) other;
        return Intrinsics.areEqual((Object) this.points, (Object) storeCashRedeemDetails.points) && Intrinsics.areEqual(this.amount, storeCashRedeemDetails.amount) && Intrinsics.areEqual(this.rules, storeCashRedeemDetails.rules);
    }

    public final StoreCashAmount getAmount() {
        return this.amount;
    }

    public final Double getPoints() {
        return this.points;
    }

    public final ArrayList<StoreCashRedeemRules> getRules() {
        return this.rules;
    }

    public int hashCode() {
        Double d10 = this.points;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        StoreCashAmount storeCashAmount = this.amount;
        int iHashCode2 = (iHashCode + (storeCashAmount == null ? 0 : storeCashAmount.hashCode())) * 31;
        ArrayList<StoreCashRedeemRules> arrayList = this.rules;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "StoreCashRedeemDetails(points=" + this.points + ", amount=" + this.amount + ", rules=" + this.rules + ")";
    }
}
