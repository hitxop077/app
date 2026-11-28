package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/TwoFADetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "twoFaEnabled", "", "amount", "", "isPassCodeExist", SDKConstants.POSTPAID_AUTH_TOKEN, "securityShield", "Lnet/one97/paytm/common/entity/wallet/SecurityShield;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/SecurityShield;)V", "getTwoFaEnabled", "()Ljava/lang/Boolean;", "setTwoFaEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAmount", "()Ljava/lang/String;", "setAmount", "(Ljava/lang/String;)V", "setPassCodeExist", "getAuthToken", "setAuthToken", "getSecurityShield", "()Lnet/one97/paytm/common/entity/wallet/SecurityShield;", "setSecurityShield", "(Lnet/one97/paytm/common/entity/wallet/SecurityShield;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/SecurityShield;)Lnet/one97/paytm/common/entity/wallet/TwoFADetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TwoFADetails implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName(SDKConstants.POSTPAID_AUTH_TOKEN)
    private String authToken;

    @SerializedName(alternate = {"passCodeExist"}, value = "isPassCodeExist")
    private Boolean isPassCodeExist;

    @SerializedName("securityShield")
    private SecurityShield securityShield;

    @SerializedName(alternate = {"twoFAEnabled"}, value = "twoFaEnabled")
    private Boolean twoFaEnabled;

    public TwoFADetails() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TwoFADetails copy$default(TwoFADetails twoFADetails, Boolean bool, String str, Boolean bool2, String str2, SecurityShield securityShield, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = twoFADetails.twoFaEnabled;
        }
        if ((i10 & 2) != 0) {
            str = twoFADetails.amount;
        }
        if ((i10 & 4) != 0) {
            bool2 = twoFADetails.isPassCodeExist;
        }
        if ((i10 & 8) != 0) {
            str2 = twoFADetails.authToken;
        }
        if ((i10 & 16) != 0) {
            securityShield = twoFADetails.securityShield;
        }
        SecurityShield securityShield2 = securityShield;
        Boolean bool3 = bool2;
        return twoFADetails.copy(bool, str, bool3, str2, securityShield2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getTwoFaEnabled() {
        return this.twoFaEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsPassCodeExist() {
        return this.isPassCodeExist;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SecurityShield getSecurityShield() {
        return this.securityShield;
    }

    public final TwoFADetails copy(Boolean twoFaEnabled, String amount, Boolean isPassCodeExist, String authToken, SecurityShield securityShield) {
        return new TwoFADetails(twoFaEnabled, amount, isPassCodeExist, authToken, securityShield);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TwoFADetails)) {
            return false;
        }
        TwoFADetails twoFADetails = (TwoFADetails) other;
        return Intrinsics.areEqual(this.twoFaEnabled, twoFADetails.twoFaEnabled) && Intrinsics.areEqual(this.amount, twoFADetails.amount) && Intrinsics.areEqual(this.isPassCodeExist, twoFADetails.isPassCodeExist) && Intrinsics.areEqual(this.authToken, twoFADetails.authToken) && Intrinsics.areEqual(this.securityShield, twoFADetails.securityShield);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final SecurityShield getSecurityShield() {
        return this.securityShield;
    }

    public final Boolean getTwoFaEnabled() {
        return this.twoFaEnabled;
    }

    public int hashCode() {
        Boolean bool = this.twoFaEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.amount;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.isPassCodeExist;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.authToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SecurityShield securityShield = this.securityShield;
        return iHashCode4 + (securityShield != null ? securityShield.hashCode() : 0);
    }

    public final Boolean isPassCodeExist() {
        return this.isPassCodeExist;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setAuthToken(String str) {
        this.authToken = str;
    }

    public final void setPassCodeExist(Boolean bool) {
        this.isPassCodeExist = bool;
    }

    public final void setSecurityShield(SecurityShield securityShield) {
        this.securityShield = securityShield;
    }

    public final void setTwoFaEnabled(Boolean bool) {
        this.twoFaEnabled = bool;
    }

    public String toString() {
        return "TwoFADetails(twoFaEnabled=" + this.twoFaEnabled + ", amount=" + this.amount + ", isPassCodeExist=" + this.isPassCodeExist + ", authToken=" + this.authToken + ", securityShield=" + this.securityShield + ")";
    }

    public TwoFADetails(Boolean bool, String str, Boolean bool2, String str2, SecurityShield securityShield) {
        this.twoFaEnabled = bool;
        this.amount = str;
        this.isPassCodeExist = bool2;
        this.authToken = str2;
        this.securityShield = securityShield;
    }

    public /* synthetic */ TwoFADetails(Boolean bool, String str, Boolean bool2, String str2, SecurityShield securityShield, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : securityShield);
    }
}
