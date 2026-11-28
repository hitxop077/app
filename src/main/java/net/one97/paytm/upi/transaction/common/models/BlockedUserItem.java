package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ2\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u001aR$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\t\"\u0004\b!\u0010\u001aR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\tR\u001c\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\t¨\u0006&"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "payeeVPA", "payeeName", "date", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayeeVPA", "setPayeeVPA", "(Ljava/lang/String;)V", "getPayeeName", "setPayeeName", "getDate", "setDate", "payerVPA", "getPayerVPA", "setPayerVPA", "payerPspName", "getPayerPspName", "payerDefaultAccRefId", "getPayerDefaultAccRefId", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlockedUserItem extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("date")
    private String date;

    @SerializedName("payeeName")
    private String payeeName;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private String payeeVPA;

    @SerializedName("payerDefaultAccRefId")
    private final String payerDefaultAccRefId;

    @SerializedName("payerPspName")
    private final String payerPspName;

    @SerializedName(SDKConstants.PAYER_VPA)
    private String payerVPA;

    public BlockedUserItem(String payeeVPA, String str, String str2) {
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        this.payeeVPA = payeeVPA;
        this.payeeName = str;
        this.date = str2;
    }

    public static /* synthetic */ BlockedUserItem copy$default(BlockedUserItem blockedUserItem, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = blockedUserItem.payeeVPA;
        }
        if ((i10 & 2) != 0) {
            str2 = blockedUserItem.payeeName;
        }
        if ((i10 & 4) != 0) {
            str3 = blockedUserItem.date;
        }
        return blockedUserItem.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayeeVPA() {
        return this.payeeVPA;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public final BlockedUserItem copy(String payeeVPA, String payeeName, String date) {
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        return new BlockedUserItem(payeeVPA, payeeName, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockedUserItem)) {
            return false;
        }
        BlockedUserItem blockedUserItem = (BlockedUserItem) other;
        return Intrinsics.areEqual(this.payeeVPA, blockedUserItem.payeeVPA) && Intrinsics.areEqual(this.payeeName, blockedUserItem.payeeName) && Intrinsics.areEqual(this.date, blockedUserItem.date);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeVPA() {
        return this.payeeVPA;
    }

    public final String getPayerDefaultAccRefId() {
        return this.payerDefaultAccRefId;
    }

    public final String getPayerPspName() {
        return this.payerPspName;
    }

    public final String getPayerVPA() {
        return this.payerVPA;
    }

    public int hashCode() {
        int iHashCode = this.payeeVPA.hashCode() * 31;
        String str = this.payeeName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.date;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final void setPayeeName(String str) {
        this.payeeName = str;
    }

    public final void setPayeeVPA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payeeVPA = str;
    }

    public final void setPayerVPA(String str) {
        this.payerVPA = str;
    }

    public String toString() {
        return "BlockedUserItem(payeeVPA=" + this.payeeVPA + ", payeeName=" + this.payeeName + ", date=" + this.date + ")";
    }
}
