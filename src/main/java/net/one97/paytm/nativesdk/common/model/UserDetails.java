package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/UserDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "email", "", "postpaidCreditLimit", "paytmCCEnabled", "", "isUserEligibleForPostPaidOnBoarding", "kyc", "username", "mobile", "postpaidOnBoardingStageMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPostpaidCreditLimit", "getPaytmCCEnabled", "()Z", "getKyc", "getUsername", "getMobile", "getPostpaidOnBoardingStageMsg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserDetails extends BaseDataModel {
    public static final int $stable = 0;

    @SerializedName("email")
    private final String email;

    @SerializedName("userEligibileForPostPaidOnboarding")
    private final boolean isUserEligibleForPostPaidOnBoarding;

    @SerializedName("kyc")
    private final boolean kyc;

    @SerializedName("mobile")
    private final String mobile;

    @SerializedName("paytmCCEnabled")
    private final boolean paytmCCEnabled;

    @SerializedName("postpaidCreditLimit")
    private final String postpaidCreditLimit;

    @SerializedName("postpaidOnboardingStageMsg")
    private final String postpaidOnBoardingStageMsg;

    @SerializedName("username")
    private final String username;

    public UserDetails(String str, String str2, boolean z10, boolean z11, boolean z12, String str3, String mobile, String str4) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.email = str;
        this.postpaidCreditLimit = str2;
        this.paytmCCEnabled = z10;
        this.isUserEligibleForPostPaidOnBoarding = z11;
        this.kyc = z12;
        this.username = str3;
        this.mobile = mobile;
        this.postpaidOnBoardingStageMsg = str4;
    }

    public static /* synthetic */ UserDetails copy$default(UserDetails userDetails, String str, String str2, boolean z10, boolean z11, boolean z12, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userDetails.email;
        }
        if ((i10 & 2) != 0) {
            str2 = userDetails.postpaidCreditLimit;
        }
        if ((i10 & 4) != 0) {
            z10 = userDetails.paytmCCEnabled;
        }
        if ((i10 & 8) != 0) {
            z11 = userDetails.isUserEligibleForPostPaidOnBoarding;
        }
        if ((i10 & 16) != 0) {
            z12 = userDetails.kyc;
        }
        if ((i10 & 32) != 0) {
            str3 = userDetails.username;
        }
        if ((i10 & 64) != 0) {
            str4 = userDetails.mobile;
        }
        if ((i10 & 128) != 0) {
            str5 = userDetails.postpaidOnBoardingStageMsg;
        }
        String str6 = str4;
        String str7 = str5;
        boolean z13 = z12;
        String str8 = str3;
        return userDetails.copy(str, str2, z10, z11, z13, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPostpaidCreditLimit() {
        return this.postpaidCreditLimit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPaytmCCEnabled() {
        return this.paytmCCEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsUserEligibleForPostPaidOnBoarding() {
        return this.isUserEligibleForPostPaidOnBoarding;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getKyc() {
        return this.kyc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostpaidOnBoardingStageMsg() {
        return this.postpaidOnBoardingStageMsg;
    }

    public final UserDetails copy(String email, String postpaidCreditLimit, boolean paytmCCEnabled, boolean isUserEligibleForPostPaidOnBoarding, boolean kyc, String username, String mobile, String postpaidOnBoardingStageMsg) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        return new UserDetails(email, postpaidCreditLimit, paytmCCEnabled, isUserEligibleForPostPaidOnBoarding, kyc, username, mobile, postpaidOnBoardingStageMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDetails)) {
            return false;
        }
        UserDetails userDetails = (UserDetails) other;
        return Intrinsics.areEqual(this.email, userDetails.email) && Intrinsics.areEqual(this.postpaidCreditLimit, userDetails.postpaidCreditLimit) && this.paytmCCEnabled == userDetails.paytmCCEnabled && this.isUserEligibleForPostPaidOnBoarding == userDetails.isUserEligibleForPostPaidOnBoarding && this.kyc == userDetails.kyc && Intrinsics.areEqual(this.username, userDetails.username) && Intrinsics.areEqual(this.mobile, userDetails.mobile) && Intrinsics.areEqual(this.postpaidOnBoardingStageMsg, userDetails.postpaidOnBoardingStageMsg);
    }

    public final String getEmail() {
        return this.email;
    }

    public final boolean getKyc() {
        return this.kyc;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final boolean getPaytmCCEnabled() {
        return this.paytmCCEnabled;
    }

    public final String getPostpaidCreditLimit() {
        return this.postpaidCreditLimit;
    }

    public final String getPostpaidOnBoardingStageMsg() {
        return this.postpaidOnBoardingStageMsg;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.postpaidCreditLimit;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.paytmCCEnabled)) * 31) + Boolean.hashCode(this.isUserEligibleForPostPaidOnBoarding)) * 31) + Boolean.hashCode(this.kyc)) * 31;
        String str3 = this.username;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.mobile.hashCode()) * 31;
        String str4 = this.postpaidOnBoardingStageMsg;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isUserEligibleForPostPaidOnBoarding() {
        return this.isUserEligibleForPostPaidOnBoarding;
    }

    public String toString() {
        return "UserDetails(email=" + this.email + ", postpaidCreditLimit=" + this.postpaidCreditLimit + ", paytmCCEnabled=" + this.paytmCCEnabled + ", isUserEligibleForPostPaidOnBoarding=" + this.isUserEligibleForPostPaidOnBoarding + ", kyc=" + this.kyc + ", username=" + this.username + ", mobile=" + this.mobile + ", postpaidOnBoardingStageMsg=" + this.postpaidOnBoardingStageMsg + ")";
    }
}
