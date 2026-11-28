package Qg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Qg.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"LQg/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "monthlyBudgetAmount", "", "LQg/RFQ3AA8;", "categoryBudget", "<init>", "(Ljava/lang/Double;Ljava/util/List;)V", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Double;Ljava/util/List;)LQg/AAnYcst;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getMonthlyBudgetAmount", "Ljava/util/List;", "getCategoryBudget", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BudgetPayload extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("categoryBudget")
    private final List<CategoryBudgetItem> categoryBudget;

    @SerializedName("monthlyBudgetAmount")
    private final Double monthlyBudgetAmount;

    public BudgetPayload() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BudgetPayload copy$default(BudgetPayload budgetPayload, Double d10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = budgetPayload.monthlyBudgetAmount;
        }
        if ((i10 & 2) != 0) {
            list = budgetPayload.categoryBudget;
        }
        return budgetPayload.copy(d10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getMonthlyBudgetAmount() {
        return this.monthlyBudgetAmount;
    }

    public final List<CategoryBudgetItem> component2() {
        return this.categoryBudget;
    }

    public final BudgetPayload copy(Double monthlyBudgetAmount, List<CategoryBudgetItem> categoryBudget) {
        return new BudgetPayload(monthlyBudgetAmount, categoryBudget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetPayload)) {
            return false;
        }
        BudgetPayload budgetPayload = (BudgetPayload) other;
        return Intrinsics.areEqual((Object) this.monthlyBudgetAmount, (Object) budgetPayload.monthlyBudgetAmount) && Intrinsics.areEqual(this.categoryBudget, budgetPayload.categoryBudget);
    }

    public final List<CategoryBudgetItem> getCategoryBudget() {
        return this.categoryBudget;
    }

    public final Double getMonthlyBudgetAmount() {
        return this.monthlyBudgetAmount;
    }

    public int hashCode() {
        Double d10 = this.monthlyBudgetAmount;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        List<CategoryBudgetItem> list = this.categoryBudget;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "BudgetPayload(monthlyBudgetAmount=" + this.monthlyBudgetAmount + ", categoryBudget=" + this.categoryBudget + ")";
    }

    public /* synthetic */ BudgetPayload(Double d10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : list);
    }

    public BudgetPayload(Double d10, List<CategoryBudgetItem> list) {
        this.monthlyBudgetAmount = d10;
        this.categoryBudget = list;
    }
}
