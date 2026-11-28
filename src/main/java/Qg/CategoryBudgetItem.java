package Qg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: renamed from: Qg.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"LQg/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", Item.KEY_TAG, "", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/lang/Double;)LQg/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTag", "Ljava/lang/Double;", "getAmount", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CategoryBudgetItem extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("amount")
    private final Double amount;

    @SerializedName(Item.KEY_TAG)
    private final String tag;

    public CategoryBudgetItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CategoryBudgetItem copy$default(CategoryBudgetItem categoryBudgetItem, String str, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = categoryBudgetItem.tag;
        }
        if ((i10 & 2) != 0) {
            d10 = categoryBudgetItem.amount;
        }
        return categoryBudgetItem.copy(str, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    public final CategoryBudgetItem copy(String tag, Double amount) {
        return new CategoryBudgetItem(tag, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryBudgetItem)) {
            return false;
        }
        CategoryBudgetItem categoryBudgetItem = (CategoryBudgetItem) other;
        return Intrinsics.areEqual(this.tag, categoryBudgetItem.tag) && Intrinsics.areEqual((Object) this.amount, (Object) categoryBudgetItem.amount);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.amount;
        return iHashCode + (d10 != null ? d10.hashCode() : 0);
    }

    public String toString() {
        return "CategoryBudgetItem(tag=" + this.tag + ", amount=" + this.amount + ")";
    }

    public /* synthetic */ CategoryBudgetItem(String str, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : d10);
    }

    public CategoryBudgetItem(String str, Double d10) {
        this.tag = str;
        this.amount = d10;
    }
}
