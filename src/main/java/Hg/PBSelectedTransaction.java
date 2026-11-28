package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.NUIvmoc, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJd\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b,\u0010\u000f¨\u0006-"}, d2 = {"LHg/NUIvmoc;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "sourceTxnId", "txnId", "", "amount", "", "txnDate", "displayedName", "nameInitials", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LHg/NUIvmoc;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSourceTxnId", "getTxnId", "Ljava/lang/Double;", "getAmount", "Ljava/lang/Long;", "getTxnDate", "getDisplayedName", "getNameInitials", "getImage", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PBSelectedTransaction extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("amount")
    private final Double amount;

    @SerializedName("displayedName")
    private final String displayedName;

    @SerializedName("image")
    private final String image;

    @SerializedName("nameInitials")
    private final String nameInitials;

    @SerializedName("sourceTxnId")
    private final String sourceTxnId;

    @SerializedName("txnDate")
    private final Long txnDate;

    @SerializedName("txnId")
    private final String txnId;

    public PBSelectedTransaction(String str, String str2, Double d10, Long l10, String str3, String str4, String str5) {
        this.sourceTxnId = str;
        this.txnId = str2;
        this.amount = d10;
        this.txnDate = l10;
        this.displayedName = str3;
        this.nameInitials = str4;
        this.image = str5;
    }

    public static /* synthetic */ PBSelectedTransaction copy$default(PBSelectedTransaction pBSelectedTransaction, String str, String str2, Double d10, Long l10, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pBSelectedTransaction.sourceTxnId;
        }
        if ((i10 & 2) != 0) {
            str2 = pBSelectedTransaction.txnId;
        }
        if ((i10 & 4) != 0) {
            d10 = pBSelectedTransaction.amount;
        }
        if ((i10 & 8) != 0) {
            l10 = pBSelectedTransaction.txnDate;
        }
        if ((i10 & 16) != 0) {
            str3 = pBSelectedTransaction.displayedName;
        }
        if ((i10 & 32) != 0) {
            str4 = pBSelectedTransaction.nameInitials;
        }
        if ((i10 & 64) != 0) {
            str5 = pBSelectedTransaction.image;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Double d11 = d10;
        return pBSelectedTransaction.copy(str, str2, d11, l10, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayedName() {
        return this.displayedName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNameInitials() {
        return this.nameInitials;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final PBSelectedTransaction copy(String sourceTxnId, String txnId, Double amount, Long txnDate, String displayedName, String nameInitials, String image) {
        return new PBSelectedTransaction(sourceTxnId, txnId, amount, txnDate, displayedName, nameInitials, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PBSelectedTransaction)) {
            return false;
        }
        PBSelectedTransaction pBSelectedTransaction = (PBSelectedTransaction) other;
        return Intrinsics.areEqual(this.sourceTxnId, pBSelectedTransaction.sourceTxnId) && Intrinsics.areEqual(this.txnId, pBSelectedTransaction.txnId) && Intrinsics.areEqual((Object) this.amount, (Object) pBSelectedTransaction.amount) && Intrinsics.areEqual(this.txnDate, pBSelectedTransaction.txnDate) && Intrinsics.areEqual(this.displayedName, pBSelectedTransaction.displayedName) && Intrinsics.areEqual(this.nameInitials, pBSelectedTransaction.nameInitials) && Intrinsics.areEqual(this.image, pBSelectedTransaction.image);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getDisplayedName() {
        return this.displayedName;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getNameInitials() {
        return this.nameInitials;
    }

    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    public final Long getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public int hashCode() {
        String str = this.sourceTxnId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.txnId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d10 = this.amount;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Long l10 = this.txnDate;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.displayedName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nameInitials;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.image;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PBSelectedTransaction(sourceTxnId=" + this.sourceTxnId + ", txnId=" + this.txnId + ", amount=" + this.amount + ", txnDate=" + this.txnDate + ", displayedName=" + this.displayedName + ", nameInitials=" + this.nameInitials + ", image=" + this.image + ")";
    }
}
