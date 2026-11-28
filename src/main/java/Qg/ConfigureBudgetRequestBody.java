package Qg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: Qg.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"LQg/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "monthlyBudgetAmount", "", "LQg/RFQ3AA8;", "categoryBudget", "<init>", "(DLjava/util/List;)V", "component1", "()D", "component2", "()Ljava/util/List;", "copy", "(DLjava/util/List;)LQg/LNd998w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", SFMiYa.DEBIT_BANK, "getMonthlyBudgetAmount", "Ljava/util/List;", "getCategoryBudget", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConfigureBudgetRequestBody extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("categoryBudget")
    private final List<CategoryBudgetItem> categoryBudget;

    @SerializedName("monthlyBudgetAmount")
    private final double monthlyBudgetAmount;

    public /* synthetic */ ConfigureBudgetRequestBody(double d10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, (i10 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigureBudgetRequestBody copy$default(ConfigureBudgetRequestBody configureBudgetRequestBody, double d10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = configureBudgetRequestBody.monthlyBudgetAmount;
        }
        if ((i10 & 2) != 0) {
            list = configureBudgetRequestBody.categoryBudget;
        }
        return configureBudgetRequestBody.copy(d10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getMonthlyBudgetAmount() {
        return this.monthlyBudgetAmount;
    }

    public final List<CategoryBudgetItem> component2() {
        return this.categoryBudget;
    }

    public final ConfigureBudgetRequestBody copy(double monthlyBudgetAmount, List<CategoryBudgetItem> categoryBudget) {
        return new ConfigureBudgetRequestBody(monthlyBudgetAmount, categoryBudget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigureBudgetRequestBody)) {
            return false;
        }
        ConfigureBudgetRequestBody configureBudgetRequestBody = (ConfigureBudgetRequestBody) other;
        return Double.compare(this.monthlyBudgetAmount, configureBudgetRequestBody.monthlyBudgetAmount) == 0 && Intrinsics.areEqual(this.categoryBudget, configureBudgetRequestBody.categoryBudget);
    }

    public final List<CategoryBudgetItem> getCategoryBudget() {
        return this.categoryBudget;
    }

    public final double getMonthlyBudgetAmount() {
        return this.monthlyBudgetAmount;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.monthlyBudgetAmount) * 31;
        List<CategoryBudgetItem> list = this.categoryBudget;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ConfigureBudgetRequestBody(monthlyBudgetAmount=" + this.monthlyBudgetAmount + ", categoryBudget=" + this.categoryBudget + ")";
    }

    public ConfigureBudgetRequestBody(double d10, List<CategoryBudgetItem> list) {
        this.monthlyBudgetAmount = d10;
        this.categoryBudget = list;
    }
}
