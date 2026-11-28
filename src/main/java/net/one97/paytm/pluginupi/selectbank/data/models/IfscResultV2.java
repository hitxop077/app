package net.one97.paytm.pluginupi.selectbank.data.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.data.models.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015Jd\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", Constants.EVENTS_BANK_NAME, "state", "city", "branch", "branchAddress", "ifscCode", "", "impsSupported", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/pluginupi/selectbank/data/models/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBankName", "getState", "getCity", "getBranch", "getBranchAddress", "getIfscCode", "Ljava/lang/Boolean;", "getImpsSupported", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class IfscResultV2 extends SFMiYa {
    public static final int $stable = 0;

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

    public IfscResultV2(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        this.bankName = str;
        this.state = str2;
        this.city = str3;
        this.branch = str4;
        this.branchAddress = str5;
        this.ifscCode = str6;
        this.impsSupported = bool;
    }

    public static /* synthetic */ IfscResultV2 copy$default(IfscResultV2 ifscResultV2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ifscResultV2.bankName;
        }
        if ((i10 & 2) != 0) {
            str2 = ifscResultV2.state;
        }
        if ((i10 & 4) != 0) {
            str3 = ifscResultV2.city;
        }
        if ((i10 & 8) != 0) {
            str4 = ifscResultV2.branch;
        }
        if ((i10 & 16) != 0) {
            str5 = ifscResultV2.branchAddress;
        }
        if ((i10 & 32) != 0) {
            str6 = ifscResultV2.ifscCode;
        }
        if ((i10 & 64) != 0) {
            bool = ifscResultV2.impsSupported;
        }
        String str7 = str6;
        Boolean bool2 = bool;
        String str8 = str5;
        String str9 = str3;
        return ifscResultV2.copy(str, str2, str9, str4, str8, str7, bool2);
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

    public final IfscResultV2 copy(String bankName, String state, String city, String branch, String branchAddress, String ifscCode, Boolean impsSupported) {
        return new IfscResultV2(bankName, state, city, branch, branchAddress, ifscCode, impsSupported);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IfscResultV2)) {
            return false;
        }
        IfscResultV2 ifscResultV2 = (IfscResultV2) other;
        return Intrinsics.areEqual(this.bankName, ifscResultV2.bankName) && Intrinsics.areEqual(this.state, ifscResultV2.state) && Intrinsics.areEqual(this.city, ifscResultV2.city) && Intrinsics.areEqual(this.branch, ifscResultV2.branch) && Intrinsics.areEqual(this.branchAddress, ifscResultV2.branchAddress) && Intrinsics.areEqual(this.ifscCode, ifscResultV2.ifscCode) && Intrinsics.areEqual(this.impsSupported, ifscResultV2.impsSupported);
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
        String str = this.bankName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.state;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.branch;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.branchAddress;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ifscCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.impsSupported;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "IfscResultV2(bankName=" + this.bankName + ", state=" + this.state + ", city=" + this.city + ", branch=" + this.branch + ", branchAddress=" + this.branchAddress + ", ifscCode=" + this.ifscCode + ", impsSupported=" + this.impsSupported + ")";
    }
}
