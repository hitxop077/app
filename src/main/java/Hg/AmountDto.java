package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: Hg.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010JH\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b%\u0010&R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b\b\u0010\u0010\"\u0004\b'\u0010&¨\u0006("}, d2 = {"LHg/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "amount", "label", PayUtility.CURRENCY, "", "isDashedLineEnabled", "isTextBold", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)LHg/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAmount", "setAmount", "(Ljava/lang/String;)V", "getLabel", "setLabel", "getCurrency", "setCurrency", "Z", "setDashedLineEnabled", "(Z)V", "setTextBold", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AmountDto extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private String amount;

    @SerializedName(PayUtility.CURRENCY)
    private String currency;
    private boolean isDashedLineEnabled;
    private boolean isTextBold;

    @SerializedName("label")
    private String label;

    public AmountDto() {
        this(null, null, null, false, false, 31, null);
    }

    public static /* synthetic */ AmountDto copy$default(AmountDto amountDto, String str, String str2, String str3, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = amountDto.amount;
        }
        if ((i10 & 2) != 0) {
            str2 = amountDto.label;
        }
        if ((i10 & 4) != 0) {
            str3 = amountDto.currency;
        }
        if ((i10 & 8) != 0) {
            z10 = amountDto.isDashedLineEnabled;
        }
        if ((i10 & 16) != 0) {
            z11 = amountDto.isTextBold;
        }
        boolean z12 = z11;
        String str4 = str3;
        return amountDto.copy(str, str2, str4, z10, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDashedLineEnabled() {
        return this.isDashedLineEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsTextBold() {
        return this.isTextBold;
    }

    public final AmountDto copy(String amount, String label, String currency, boolean isDashedLineEnabled, boolean isTextBold) {
        return new AmountDto(amount, label, currency, isDashedLineEnabled, isTextBold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmountDto)) {
            return false;
        }
        AmountDto amountDto = (AmountDto) other;
        return Intrinsics.areEqual(this.amount, amountDto.amount) && Intrinsics.areEqual(this.label, amountDto.label) && Intrinsics.areEqual(this.currency, amountDto.currency) && this.isDashedLineEnabled == amountDto.isDashedLineEnabled && this.isTextBold == amountDto.isTextBold;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currency;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isDashedLineEnabled)) * 31) + Boolean.hashCode(this.isTextBold);
    }

    public final boolean isDashedLineEnabled() {
        return this.isDashedLineEnabled;
    }

    public final boolean isTextBold() {
        return this.isTextBold;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setDashedLineEnabled(boolean z10) {
        this.isDashedLineEnabled = z10;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setTextBold(boolean z10) {
        this.isTextBold = z10;
    }

    public String toString() {
        return "AmountDto(amount=" + this.amount + ", label=" + this.label + ", currency=" + this.currency + ", isDashedLineEnabled=" + this.isDashedLineEnabled + ", isTextBold=" + this.isTextBold + ")";
    }

    public /* synthetic */ AmountDto(String str, String str2, String str3, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
    }

    public AmountDto(String str, String str2, String str3, boolean z10, boolean z11) {
        this.amount = str;
        this.label = str2;
        this.currency = str3;
        this.isDashedLineEnabled = z10;
        this.isTextBold = z11;
    }
}
