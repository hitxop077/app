package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b'\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010&R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b2\u0010\u000e\"\u0004\b3\u0010&¨\u00064"}, d2 = {"LHg/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LHg/LNd998w;", "splitBill", SDKConstants.CTA_ID_CHECK_BALANCE, "location", "chatProfile", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "manageAutomaticPayment", "manageUpiCircle", "cstNeedHelp", "<init>", "(LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;)V", "component1", "()LHg/LNd998w;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;)LHg/N1vNRFSd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LHg/LNd998w;", "getSplitBill", "setSplitBill", "(LHg/LNd998w;)V", "getCheckBalance", "getLocation", "setLocation", "getChatProfile", "setChatProfile", "getDescription", "setDescription", "getManageAutomaticPayment", "setManageAutomaticPayment", "getManageUpiCircle", "setManageUpiCircle", "getCstNeedHelp", "setCstNeedHelp", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CtasMap extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("CHAT_PROFILE")
    private CtaMap chatProfile;

    @SerializedName("CHECK_BALANCE")
    private final CtaMap checkBalance;

    @SerializedName("CST_NEED_HELP")
    private CtaMap cstNeedHelp;

    @SerializedName(CJRQRScanResultModel.DESCRIPTION)
    private CtaMap description;

    @SerializedName("LOCATION")
    private CtaMap location;

    @SerializedName("MANAGE_AUTOMATIC_PAYMENT")
    private CtaMap manageAutomaticPayment;

    @SerializedName("MANAGE_UPI_CIRCLE")
    private CtaMap manageUpiCircle;

    @SerializedName("SPLIT_BILL")
    private CtaMap splitBill;

    public CtasMap() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CtasMap copy$default(CtasMap ctasMap, CtaMap lNd998w, CtaMap lNd998w2, CtaMap lNd998w3, CtaMap lNd998w4, CtaMap lNd998w5, CtaMap lNd998w6, CtaMap lNd998w7, CtaMap lNd998w8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lNd998w = ctasMap.splitBill;
        }
        if ((i10 & 2) != 0) {
            lNd998w2 = ctasMap.checkBalance;
        }
        if ((i10 & 4) != 0) {
            lNd998w3 = ctasMap.location;
        }
        if ((i10 & 8) != 0) {
            lNd998w4 = ctasMap.chatProfile;
        }
        if ((i10 & 16) != 0) {
            lNd998w5 = ctasMap.description;
        }
        if ((i10 & 32) != 0) {
            lNd998w6 = ctasMap.manageAutomaticPayment;
        }
        if ((i10 & 64) != 0) {
            lNd998w7 = ctasMap.manageUpiCircle;
        }
        if ((i10 & 128) != 0) {
            lNd998w8 = ctasMap.cstNeedHelp;
        }
        CtaMap lNd998w9 = lNd998w7;
        CtaMap lNd998w10 = lNd998w8;
        CtaMap lNd998w11 = lNd998w5;
        CtaMap lNd998w12 = lNd998w6;
        return ctasMap.copy(lNd998w, lNd998w2, lNd998w3, lNd998w4, lNd998w11, lNd998w12, lNd998w9, lNd998w10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CtaMap getSplitBill() {
        return this.splitBill;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CtaMap getCheckBalance() {
        return this.checkBalance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CtaMap getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CtaMap getChatProfile() {
        return this.chatProfile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CtaMap getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CtaMap getManageAutomaticPayment() {
        return this.manageAutomaticPayment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CtaMap getManageUpiCircle() {
        return this.manageUpiCircle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CtaMap getCstNeedHelp() {
        return this.cstNeedHelp;
    }

    public final CtasMap copy(CtaMap splitBill, CtaMap checkBalance, CtaMap location, CtaMap chatProfile, CtaMap description, CtaMap manageAutomaticPayment, CtaMap manageUpiCircle, CtaMap cstNeedHelp) {
        return new CtasMap(splitBill, checkBalance, location, chatProfile, description, manageAutomaticPayment, manageUpiCircle, cstNeedHelp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtasMap)) {
            return false;
        }
        CtasMap ctasMap = (CtasMap) other;
        return Intrinsics.areEqual(this.splitBill, ctasMap.splitBill) && Intrinsics.areEqual(this.checkBalance, ctasMap.checkBalance) && Intrinsics.areEqual(this.location, ctasMap.location) && Intrinsics.areEqual(this.chatProfile, ctasMap.chatProfile) && Intrinsics.areEqual(this.description, ctasMap.description) && Intrinsics.areEqual(this.manageAutomaticPayment, ctasMap.manageAutomaticPayment) && Intrinsics.areEqual(this.manageUpiCircle, ctasMap.manageUpiCircle) && Intrinsics.areEqual(this.cstNeedHelp, ctasMap.cstNeedHelp);
    }

    public final CtaMap getChatProfile() {
        return this.chatProfile;
    }

    public final CtaMap getCheckBalance() {
        return this.checkBalance;
    }

    public final CtaMap getCstNeedHelp() {
        return this.cstNeedHelp;
    }

    public final CtaMap getDescription() {
        return this.description;
    }

    public final CtaMap getLocation() {
        return this.location;
    }

    public final CtaMap getManageAutomaticPayment() {
        return this.manageAutomaticPayment;
    }

    public final CtaMap getManageUpiCircle() {
        return this.manageUpiCircle;
    }

    public final CtaMap getSplitBill() {
        return this.splitBill;
    }

    public int hashCode() {
        CtaMap lNd998w = this.splitBill;
        int iHashCode = (lNd998w == null ? 0 : lNd998w.hashCode()) * 31;
        CtaMap lNd998w2 = this.checkBalance;
        int iHashCode2 = (iHashCode + (lNd998w2 == null ? 0 : lNd998w2.hashCode())) * 31;
        CtaMap lNd998w3 = this.location;
        int iHashCode3 = (iHashCode2 + (lNd998w3 == null ? 0 : lNd998w3.hashCode())) * 31;
        CtaMap lNd998w4 = this.chatProfile;
        int iHashCode4 = (iHashCode3 + (lNd998w4 == null ? 0 : lNd998w4.hashCode())) * 31;
        CtaMap lNd998w5 = this.description;
        int iHashCode5 = (iHashCode4 + (lNd998w5 == null ? 0 : lNd998w5.hashCode())) * 31;
        CtaMap lNd998w6 = this.manageAutomaticPayment;
        int iHashCode6 = (iHashCode5 + (lNd998w6 == null ? 0 : lNd998w6.hashCode())) * 31;
        CtaMap lNd998w7 = this.manageUpiCircle;
        int iHashCode7 = (iHashCode6 + (lNd998w7 == null ? 0 : lNd998w7.hashCode())) * 31;
        CtaMap lNd998w8 = this.cstNeedHelp;
        return iHashCode7 + (lNd998w8 != null ? lNd998w8.hashCode() : 0);
    }

    public final void setChatProfile(CtaMap lNd998w) {
        this.chatProfile = lNd998w;
    }

    public final void setCstNeedHelp(CtaMap lNd998w) {
        this.cstNeedHelp = lNd998w;
    }

    public final void setDescription(CtaMap lNd998w) {
        this.description = lNd998w;
    }

    public final void setLocation(CtaMap lNd998w) {
        this.location = lNd998w;
    }

    public final void setManageAutomaticPayment(CtaMap lNd998w) {
        this.manageAutomaticPayment = lNd998w;
    }

    public final void setManageUpiCircle(CtaMap lNd998w) {
        this.manageUpiCircle = lNd998w;
    }

    public final void setSplitBill(CtaMap lNd998w) {
        this.splitBill = lNd998w;
    }

    public String toString() {
        return "CtasMap(splitBill=" + this.splitBill + ", checkBalance=" + this.checkBalance + ", location=" + this.location + ", chatProfile=" + this.chatProfile + ", description=" + this.description + ", manageAutomaticPayment=" + this.manageAutomaticPayment + ", manageUpiCircle=" + this.manageUpiCircle + ", cstNeedHelp=" + this.cstNeedHelp + ")";
    }

    public /* synthetic */ CtasMap(CtaMap lNd998w, CtaMap lNd998w2, CtaMap lNd998w3, CtaMap lNd998w4, CtaMap lNd998w5, CtaMap lNd998w6, CtaMap lNd998w7, CtaMap lNd998w8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : lNd998w, (i10 & 2) != 0 ? null : lNd998w2, (i10 & 4) != 0 ? null : lNd998w3, (i10 & 8) != 0 ? null : lNd998w4, (i10 & 16) != 0 ? null : lNd998w5, (i10 & 32) != 0 ? null : lNd998w6, (i10 & 64) != 0 ? null : lNd998w7, (i10 & 128) != 0 ? null : lNd998w8);
    }

    public CtasMap(CtaMap lNd998w, CtaMap lNd998w2, CtaMap lNd998w3, CtaMap lNd998w4, CtaMap lNd998w5, CtaMap lNd998w6, CtaMap lNd998w7, CtaMap lNd998w8) {
        this.splitBill = lNd998w;
        this.checkBalance = lNd998w2;
        this.location = lNd998w3;
        this.chatProfile = lNd998w4;
        this.description = lNd998w5;
        this.manageAutomaticPayment = lNd998w6;
        this.manageUpiCircle = lNd998w7;
        this.cstNeedHelp = lNd998w8;
    }
}
