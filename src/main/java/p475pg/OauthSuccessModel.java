package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.Qq2TyU2J;

/* JADX INFO: renamed from: pg.Jg4Z0Io9, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b\u0006\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b(\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b*\u0010\u000f¨\u0006+"}, d2 = {"Lpg/Jg4Z0Io9;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "mobileNumber", "authCodeOrStateToken", "", "isSignUp", "Lnet/one97/paytm/oauth/utils/Qq2TyU2J;", "flowType", "previousScreen", "countryCode", "isoCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/oauth/utils/Qq2TyU2J;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Lnet/one97/paytm/oauth/utils/Qq2TyU2J;", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/oauth/utils/Qq2TyU2J;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpg/Jg4Z0Io9;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMobileNumber", "getAuthCodeOrStateToken", "Z", "Lnet/one97/paytm/oauth/utils/Qq2TyU2J;", "getFlowType", "getPreviousScreen", "getCountryCode", "getIsoCode", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OauthSuccessModel extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("authCodeOrStateToken")
    private final String authCodeOrStateToken;

    @SerializedName("countryCode")
    private final String countryCode;

    @SerializedName("flowType")
    private final Qq2TyU2J flowType;

    @SerializedName("isSignUp")
    private final boolean isSignUp;

    @SerializedName("isoCode")
    private final String isoCode;

    @SerializedName("mobileNumber")
    private final String mobileNumber;

    @SerializedName("previousScreen")
    private final String previousScreen;

    public OauthSuccessModel(String mobileNumber, String authCodeOrStateToken, boolean z10, Qq2TyU2J flowType, String previousScreen, String countryCode, String isoCode) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(authCodeOrStateToken, "authCodeOrStateToken");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        this.mobileNumber = mobileNumber;
        this.authCodeOrStateToken = authCodeOrStateToken;
        this.isSignUp = z10;
        this.flowType = flowType;
        this.previousScreen = previousScreen;
        this.countryCode = countryCode;
        this.isoCode = isoCode;
    }

    public static /* synthetic */ OauthSuccessModel copy$default(OauthSuccessModel oauthSuccessModel, String str, String str2, boolean z10, Qq2TyU2J qq2TyU2J, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = oauthSuccessModel.mobileNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = oauthSuccessModel.authCodeOrStateToken;
        }
        if ((i10 & 4) != 0) {
            z10 = oauthSuccessModel.isSignUp;
        }
        if ((i10 & 8) != 0) {
            qq2TyU2J = oauthSuccessModel.flowType;
        }
        if ((i10 & 16) != 0) {
            str3 = oauthSuccessModel.previousScreen;
        }
        if ((i10 & 32) != 0) {
            str4 = oauthSuccessModel.countryCode;
        }
        if ((i10 & 64) != 0) {
            str5 = oauthSuccessModel.isoCode;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        boolean z11 = z10;
        return oauthSuccessModel.copy(str, str2, z11, qq2TyU2J, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthCodeOrStateToken() {
        return this.authCodeOrStateToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSignUp() {
        return this.isSignUp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Qq2TyU2J getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPreviousScreen() {
        return this.previousScreen;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIsoCode() {
        return this.isoCode;
    }

    public final OauthSuccessModel copy(String mobileNumber, String authCodeOrStateToken, boolean isSignUp, Qq2TyU2J flowType, String previousScreen, String countryCode, String isoCode) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(authCodeOrStateToken, "authCodeOrStateToken");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        return new OauthSuccessModel(mobileNumber, authCodeOrStateToken, isSignUp, flowType, previousScreen, countryCode, isoCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OauthSuccessModel)) {
            return false;
        }
        OauthSuccessModel oauthSuccessModel = (OauthSuccessModel) other;
        return Intrinsics.areEqual(this.mobileNumber, oauthSuccessModel.mobileNumber) && Intrinsics.areEqual(this.authCodeOrStateToken, oauthSuccessModel.authCodeOrStateToken) && this.isSignUp == oauthSuccessModel.isSignUp && this.flowType == oauthSuccessModel.flowType && Intrinsics.areEqual(this.previousScreen, oauthSuccessModel.previousScreen) && Intrinsics.areEqual(this.countryCode, oauthSuccessModel.countryCode) && Intrinsics.areEqual(this.isoCode, oauthSuccessModel.isoCode);
    }

    public final String getAuthCodeOrStateToken() {
        return this.authCodeOrStateToken;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Qq2TyU2J getFlowType() {
        return this.flowType;
    }

    public final String getIsoCode() {
        return this.isoCode;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final String getPreviousScreen() {
        return this.previousScreen;
    }

    public int hashCode() {
        return (((((((((((this.mobileNumber.hashCode() * 31) + this.authCodeOrStateToken.hashCode()) * 31) + Boolean.hashCode(this.isSignUp)) * 31) + this.flowType.hashCode()) * 31) + this.previousScreen.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.isoCode.hashCode();
    }

    public final boolean isSignUp() {
        return this.isSignUp;
    }

    public String toString() {
        return "OauthSuccessModel(mobileNumber=" + this.mobileNumber + ", authCodeOrStateToken=" + this.authCodeOrStateToken + ", isSignUp=" + this.isSignUp + ", flowType=" + this.flowType + ", previousScreen=" + this.previousScreen + ", countryCode=" + this.countryCode + ", isoCode=" + this.isoCode + ")";
    }
}
