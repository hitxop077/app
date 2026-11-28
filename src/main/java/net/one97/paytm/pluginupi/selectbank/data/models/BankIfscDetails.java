package net.one97.paytm.pluginupi.selectbank.data.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.data.models.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJb\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0016R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", Constants.EVENTS_BANK_NAME, "state", "city", "branch", "branchAddress", "ifscCode", "", "impsSupported", "bankLogoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBankName", "getState", "getCity", "getBranch", "getBranchAddress", "getIfscCode", "Ljava/lang/Boolean;", "getImpsSupported", "getBankLogoUrl", "setBankLogoUrl", "(Ljava/lang/String;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankIfscDetails extends SFMiYa {
    public static final int $stable = 8;
    private String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private final String bankName;

    @SerializedName("branch")
    private final String branch;

    @SerializedName("branchAddress")
    private final String branchAddress;

    @SerializedName("city")
    private final String city;

    @SerializedName("ifscCode")
    private final String ifscCode;

    @SerializedName("impsSupported")
    private final Boolean impsSupported;

    @SerializedName("state")
    private final String state;

    public /* synthetic */ BankIfscDetails(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, bool, (i10 & 128) != 0 ? "" : str7);
    }

    public static /* synthetic */ BankIfscDetails copy$default(BankIfscDetails bankIfscDetails, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankIfscDetails.bankName;
        }
        if ((i10 & 2) != 0) {
            str2 = bankIfscDetails.state;
        }
        if ((i10 & 4) != 0) {
            str3 = bankIfscDetails.city;
        }
        if ((i10 & 8) != 0) {
            str4 = bankIfscDetails.branch;
        }
        if ((i10 & 16) != 0) {
            str5 = bankIfscDetails.branchAddress;
        }
        if ((i10 & 32) != 0) {
            str6 = bankIfscDetails.ifscCode;
        }
        if ((i10 & 64) != 0) {
            bool = bankIfscDetails.impsSupported;
        }
        if ((i10 & 128) != 0) {
            str7 = bankIfscDetails.bankLogoUrl;
        }
        Boolean bool2 = bool;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return bankIfscDetails.copy(str, str2, str3, str4, str9, str10, bool2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBranch() {
        return this.branch;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBranchAddress() {
        return this.branchAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIfscCode() {
        return this.ifscCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getImpsSupported() {
        return this.impsSupported;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final BankIfscDetails copy(String bankName, String state, String city, String branch, String branchAddress, String ifscCode, Boolean impsSupported, String bankLogoUrl) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(branchAddress, "branchAddress");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
        return new BankIfscDetails(bankName, state, city, branch, branchAddress, ifscCode, impsSupported, bankLogoUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankIfscDetails)) {
            return false;
        }
        BankIfscDetails bankIfscDetails = (BankIfscDetails) other;
        return Intrinsics.areEqual(this.bankName, bankIfscDetails.bankName) && Intrinsics.areEqual(this.state, bankIfscDetails.state) && Intrinsics.areEqual(this.city, bankIfscDetails.city) && Intrinsics.areEqual(this.branch, bankIfscDetails.branch) && Intrinsics.areEqual(this.branchAddress, bankIfscDetails.branchAddress) && Intrinsics.areEqual(this.ifscCode, bankIfscDetails.ifscCode) && Intrinsics.areEqual(this.impsSupported, bankIfscDetails.impsSupported) && Intrinsics.areEqual(this.bankLogoUrl, bankIfscDetails.bankLogoUrl);
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBranch() {
        return this.branch;
    }

    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public final Boolean getImpsSupported() {
        return this.impsSupported;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.bankName.hashCode() * 31) + this.state.hashCode()) * 31) + this.city.hashCode()) * 31) + this.branch.hashCode()) * 31) + this.branchAddress.hashCode()) * 31) + this.ifscCode.hashCode()) * 31;
        Boolean bool = this.impsSupported;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.bankLogoUrl.hashCode();
    }

    public final void setBankLogoUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bankLogoUrl = str;
    }

    public String toString() {
        return "BankIfscDetails(bankName=" + this.bankName + ", state=" + this.state + ", city=" + this.city + ", branch=" + this.branch + ", branchAddress=" + this.branchAddress + ", ifscCode=" + this.ifscCode + ", impsSupported=" + this.impsSupported + ", bankLogoUrl=" + this.bankLogoUrl + ")";
    }

    public BankIfscDetails(String bankName, String state, String city, String branch, String branchAddress, String ifscCode, Boolean bool, String bankLogoUrl) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(branchAddress, "branchAddress");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
        this.bankName = bankName;
        this.state = state;
        this.city = city;
        this.branch = branch;
        this.branchAddress = branchAddress;
        this.ifscCode = ifscCode;
        this.impsSupported = bool;
        this.bankLogoUrl = bankLogoUrl;
    }
}
