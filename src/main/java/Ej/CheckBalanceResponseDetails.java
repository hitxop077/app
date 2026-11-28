package Ej;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Ej.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0012¨\u0006)"}, d2 = {"LEj/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "LEj/RFQ3AA8;", "pollConfig", "", "totalBal", PayUtility.AVAILABLE_BALANCE, "", "", "pollIntervalList", "<init>", "(LEj/RFQ3AA8;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()LEj/RFQ3AA8;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "copy", "(LEj/RFQ3AA8;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LEj/AAnYcst;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LEj/RFQ3AA8;", "getPollConfig", "setPollConfig", "(LEj/RFQ3AA8;)V", "Ljava/lang/String;", "getTotalBal", "setTotalBal", "(Ljava/lang/String;)V", "getAvailableBalance", "setAvailableBalance", "Ljava/util/List;", "getPollIntervalList", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckBalanceResponseDetails extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName(PayUtility.AVAILABLE_BALANCE)
    private String availableBalance;

    @SerializedName("pollConfig")
    private PollConfig pollConfig;

    @SerializedName("pollIntervalList")
    private final List<Integer> pollIntervalList;

    @SerializedName("totalBalance")
    private String totalBal;

    public CheckBalanceResponseDetails() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckBalanceResponseDetails copy$default(CheckBalanceResponseDetails checkBalanceResponseDetails, PollConfig pollConfig, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pollConfig = checkBalanceResponseDetails.pollConfig;
        }
        if ((i10 & 2) != 0) {
            str = checkBalanceResponseDetails.totalBal;
        }
        if ((i10 & 4) != 0) {
            str2 = checkBalanceResponseDetails.availableBalance;
        }
        if ((i10 & 8) != 0) {
            list = checkBalanceResponseDetails.pollIntervalList;
        }
        return checkBalanceResponseDetails.copy(pollConfig, str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PollConfig getPollConfig() {
        return this.pollConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalBal() {
        return this.totalBal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvailableBalance() {
        return this.availableBalance;
    }

    public final List<Integer> component4() {
        return this.pollIntervalList;
    }

    public final CheckBalanceResponseDetails copy(PollConfig pollConfig, String totalBal, String availableBalance, List<Integer> pollIntervalList) {
        return new CheckBalanceResponseDetails(pollConfig, totalBal, availableBalance, pollIntervalList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckBalanceResponseDetails)) {
            return false;
        }
        CheckBalanceResponseDetails checkBalanceResponseDetails = (CheckBalanceResponseDetails) other;
        return Intrinsics.areEqual(this.pollConfig, checkBalanceResponseDetails.pollConfig) && Intrinsics.areEqual(this.totalBal, checkBalanceResponseDetails.totalBal) && Intrinsics.areEqual(this.availableBalance, checkBalanceResponseDetails.availableBalance) && Intrinsics.areEqual(this.pollIntervalList, checkBalanceResponseDetails.pollIntervalList);
    }

    public final String getAvailableBalance() {
        return this.availableBalance;
    }

    public final PollConfig getPollConfig() {
        return this.pollConfig;
    }

    public final List<Integer> getPollIntervalList() {
        return this.pollIntervalList;
    }

    public final String getTotalBal() {
        return this.totalBal;
    }

    public int hashCode() {
        PollConfig pollConfig = this.pollConfig;
        int iHashCode = (pollConfig == null ? 0 : pollConfig.hashCode()) * 31;
        String str = this.totalBal;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.availableBalance;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.pollIntervalList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setAvailableBalance(String str) {
        this.availableBalance = str;
    }

    public final void setPollConfig(PollConfig pollConfig) {
        this.pollConfig = pollConfig;
    }

    public final void setTotalBal(String str) {
        this.totalBal = str;
    }

    public String toString() {
        return "CheckBalanceResponseDetails(pollConfig=" + this.pollConfig + ", totalBal=" + this.totalBal + ", availableBalance=" + this.availableBalance + ", pollIntervalList=" + this.pollIntervalList + ")";
    }

    public /* synthetic */ CheckBalanceResponseDetails(PollConfig pollConfig, String str, String str2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : pollConfig, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : list);
    }

    public CheckBalanceResponseDetails(PollConfig pollConfig, String str, String str2, List<Integer> list) {
        this.pollConfig = pollConfig;
        this.totalBal = str;
        this.availableBalance = str2;
        this.pollIntervalList = list;
    }
}
