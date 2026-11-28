package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: pg.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bû\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0010\u0010+\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0010\u0010,\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b,\u0010(J\u0010\u0010-\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b-\u0010(J\u0010\u0010.\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b.\u0010(J\u0010\u0010/\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b/\u0010(J\u0010\u00100\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b0\u0010(J\u0010\u00101\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b1\u0010(J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0010\u00103\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b3\u0010(J\u0010\u00104\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b4\u0010(J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010#J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0010\u00108\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b8\u0010(J\u0010\u00109\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b9\u0010(J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u0010#J\u0010\u0010;\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b;\u0010(J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u0010#J\u0010\u0010=\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b=\u0010#J\u0010\u0010>\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b>\u0010#J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010#J¸\u0002\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010#J\u0010\u0010D\u001a\u00020CHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010H\u001a\u00020\u00072\b\u0010G\u001a\u0004\u0018\u00010FHÖ\u0003¢\u0006\u0004\bH\u0010IR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010J\u001a\u0004\bK\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010J\u001a\u0004\bL\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bM\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010J\u001a\u0004\bN\u0010#R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010O\u001a\u0004\b\b\u0010(R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010O\u001a\u0004\b\t\u0010(R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bP\u0010#R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010O\u001a\u0004\bQ\u0010(R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010O\u001a\u0004\bR\u0010(R\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010O\u001a\u0004\bS\u0010(R\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bT\u0010(R\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010O\u001a\u0004\bU\u0010(R\u001a\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010O\u001a\u0004\bV\u0010(R\u001a\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\b\u0011\u0010(R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bW\u0010#R\u001a\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010O\u001a\u0004\b\u0013\u0010(R\u001a\u0010\u0014\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010O\u001a\u0004\b\u0014\u0010(R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\bX\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010J\u001a\u0004\bY\u0010#R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010J\u001a\u0004\bZ\u0010#R\u001a\u0010\u0018\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010O\u001a\u0004\b\u0018\u0010(R\u001a\u0010\u0019\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010O\u001a\u0004\b[\u0010(R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010J\u001a\u0004\b\\\u0010#R\u001a\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010O\u001a\u0004\b\u001b\u0010(R\u001a\u0010\u001c\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010J\u001a\u0004\b]\u0010#R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\b^\u0010#R\u001a\u0010\u001e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010J\u001a\u0004\b_\u0010#R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010J\u001a\u0004\b`\u0010#¨\u0006a"}, d2 = {"Lpg/JmXmcSi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "authorization", "termsAndConditionUrl", "privacyPolicyUrl", "forgotPasswordIVRNumber", "", "isSkipValidateMobile", "isStaging", "smsAppHash", "disableDeviceBinding", "hideChooseLanguageOption", "hideBackButton", "hideSkipButton", "hideNeedHelpButton", "hideUpsConsentCheckbox", "isSmsPermissionRequired", "additionalTextOnPasswordScreen", "isPhoneStatePermissionRequired", "isLocationPermissionRequired", "stateTokenKey", "loginMobile", SFMiYa.KEY_SOCIAL_LOGIN_TYPE, "isSignup", "redirectToOtpScreen", "h5RedirectionType", "isManualOtpAllowed", "countryIsoCode", "countryIsdCode", "previousScreenName", "referralLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZZZZZZZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZZZZZZZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpg/JmXmcSi;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAuthorization", "getTermsAndConditionUrl", "getPrivacyPolicyUrl", "getForgotPasswordIVRNumber", "Z", "getSmsAppHash", "getDisableDeviceBinding", "getHideChooseLanguageOption", "getHideBackButton", "getHideSkipButton", "getHideNeedHelpButton", "getHideUpsConsentCheckbox", "getAdditionalTextOnPasswordScreen", "getStateTokenKey", "getLoginMobile", "getLoginType", "getRedirectToOtpScreen", "getH5RedirectionType", "getCountryIsoCode", "getCountryIsdCode", "getPreviousScreenName", "getReferralLink", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OauthModuleConfigModelForH5 extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("additionalTextOnPasswordScreen")
    private final String additionalTextOnPasswordScreen;

    @SerializedName("authorization")
    private final String authorization;

    @SerializedName("country_isd_code")
    private final String countryIsdCode;

    @SerializedName("country_iso_code")
    private final String countryIsoCode;

    @SerializedName("disableDeviceBinding")
    private final boolean disableDeviceBinding;

    @SerializedName("forgotPasswordIVRNumber")
    private final String forgotPasswordIVRNumber;

    @SerializedName("h5_redirection_type")
    private final String h5RedirectionType;

    @SerializedName("hideBackButton")
    private final boolean hideBackButton;

    @SerializedName("hideChooseLanguageOption")
    private final boolean hideChooseLanguageOption;

    @SerializedName("hideNeedHelpButton")
    private final boolean hideNeedHelpButton;

    @SerializedName("hideSkipButton")
    private final boolean hideSkipButton;

    @SerializedName("hideUpsConsentCheckbox")
    private final boolean hideUpsConsentCheckbox;

    @SerializedName("isLocationPermissionRequired")
    private final boolean isLocationPermissionRequired;

    @SerializedName("isManualOtpAllowed")
    private final boolean isManualOtpAllowed;

    @SerializedName("isPhoneStatePermissionRequired")
    private final boolean isPhoneStatePermissionRequired;

    @SerializedName("is_signup")
    private final boolean isSignup;

    @SerializedName("isSkipValidateMobile")
    private final boolean isSkipValidateMobile;

    @SerializedName("isSmsPermissionRequired")
    private final boolean isSmsPermissionRequired;

    @SerializedName("isStaging")
    private final boolean isStaging;

    @SerializedName("login_mobile")
    private final String loginMobile;

    @SerializedName(SFMiYa.LOGIN_TYPE)
    private final String loginType;

    @SerializedName(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME)
    private final String previousScreenName;

    @SerializedName("privacyPolicyUrl")
    private final String privacyPolicyUrl;

    @SerializedName("redirectToOtpScreen")
    private final boolean redirectToOtpScreen;

    @SerializedName("referralLink")
    private final String referralLink;

    @SerializedName("smsAppHash")
    private final String smsAppHash;

    @SerializedName("state_token")
    private final String stateTokenKey;

    @SerializedName("termsAndConditionUrl")
    private final String termsAndConditionUrl;

    public /* synthetic */ OauthModuleConfigModelForH5(String str, String str2, String str3, String str4, boolean z10, boolean z11, String str5, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, String str6, boolean z19, boolean z20, String str7, String str8, String str9, boolean z21, boolean z22, String str10, boolean z23, String str11, String str12, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z10, z11, str5, z12, z13, z14, z15, z16, z17, z18, str6, z19, z20, str7, str8, str9, z21, z22, str10, z23, str11, str12, (i10 & 67108864) != 0 ? "" : str13, (i10 & 134217728) != 0 ? null : str14);
    }

    public static /* synthetic */ OauthModuleConfigModelForH5 copy$default(OauthModuleConfigModelForH5 oauthModuleConfigModelForH5, String str, String str2, String str3, String str4, boolean z10, boolean z11, String str5, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, String str6, boolean z19, boolean z20, String str7, String str8, String str9, boolean z21, boolean z22, String str10, boolean z23, String str11, String str12, String str13, String str14, int i10, Object obj) {
        String str15;
        String str16;
        String str17 = (i10 & 1) != 0 ? oauthModuleConfigModelForH5.authorization : str;
        String str18 = (i10 & 2) != 0 ? oauthModuleConfigModelForH5.termsAndConditionUrl : str2;
        String str19 = (i10 & 4) != 0 ? oauthModuleConfigModelForH5.privacyPolicyUrl : str3;
        String str20 = (i10 & 8) != 0 ? oauthModuleConfigModelForH5.forgotPasswordIVRNumber : str4;
        boolean z24 = (i10 & 16) != 0 ? oauthModuleConfigModelForH5.isSkipValidateMobile : z10;
        boolean z25 = (i10 & 32) != 0 ? oauthModuleConfigModelForH5.isStaging : z11;
        String str21 = (i10 & 64) != 0 ? oauthModuleConfigModelForH5.smsAppHash : str5;
        boolean z26 = (i10 & 128) != 0 ? oauthModuleConfigModelForH5.disableDeviceBinding : z12;
        boolean z27 = (i10 & 256) != 0 ? oauthModuleConfigModelForH5.hideChooseLanguageOption : z13;
        boolean z28 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? oauthModuleConfigModelForH5.hideBackButton : z14;
        boolean z29 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? oauthModuleConfigModelForH5.hideSkipButton : z15;
        boolean z30 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? oauthModuleConfigModelForH5.hideNeedHelpButton : z16;
        boolean z31 = (i10 & 4096) != 0 ? oauthModuleConfigModelForH5.hideUpsConsentCheckbox : z17;
        boolean z32 = (i10 & 8192) != 0 ? oauthModuleConfigModelForH5.isSmsPermissionRequired : z18;
        String str22 = str17;
        String str23 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? oauthModuleConfigModelForH5.additionalTextOnPasswordScreen : str6;
        boolean z33 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? oauthModuleConfigModelForH5.isPhoneStatePermissionRequired : z19;
        boolean z34 = (i10 & 65536) != 0 ? oauthModuleConfigModelForH5.isLocationPermissionRequired : z20;
        String str24 = (i10 & 131072) != 0 ? oauthModuleConfigModelForH5.stateTokenKey : str7;
        String str25 = (i10 & 262144) != 0 ? oauthModuleConfigModelForH5.loginMobile : str8;
        String str26 = (i10 & 524288) != 0 ? oauthModuleConfigModelForH5.loginType : str9;
        boolean z35 = (i10 & 1048576) != 0 ? oauthModuleConfigModelForH5.isSignup : z21;
        boolean z36 = (i10 & 2097152) != 0 ? oauthModuleConfigModelForH5.redirectToOtpScreen : z22;
        String str27 = (i10 & 4194304) != 0 ? oauthModuleConfigModelForH5.h5RedirectionType : str10;
        boolean z37 = (i10 & 8388608) != 0 ? oauthModuleConfigModelForH5.isManualOtpAllowed : z23;
        String str28 = (i10 & 16777216) != 0 ? oauthModuleConfigModelForH5.countryIsoCode : str11;
        String str29 = (i10 & 33554432) != 0 ? oauthModuleConfigModelForH5.countryIsdCode : str12;
        String str30 = (i10 & 67108864) != 0 ? oauthModuleConfigModelForH5.previousScreenName : str13;
        if ((i10 & 134217728) != 0) {
            str16 = str30;
            str15 = oauthModuleConfigModelForH5.referralLink;
        } else {
            str15 = str14;
            str16 = str30;
        }
        return oauthModuleConfigModelForH5.copy(str22, str18, str19, str20, z24, z25, str21, z26, z27, z28, z29, z30, z31, z32, str23, z33, z34, str24, str25, str26, z35, z36, str27, z37, str28, str29, str16, str15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthorization() {
        return this.authorization;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getHideBackButton() {
        return this.hideBackButton;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHideSkipButton() {
        return this.hideSkipButton;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHideNeedHelpButton() {
        return this.hideNeedHelpButton;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getHideUpsConsentCheckbox() {
        return this.hideUpsConsentCheckbox;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsSmsPermissionRequired() {
        return this.isSmsPermissionRequired;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAdditionalTextOnPasswordScreen() {
        return this.additionalTextOnPasswordScreen;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsPhoneStatePermissionRequired() {
        return this.isPhoneStatePermissionRequired;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsLocationPermissionRequired() {
        return this.isLocationPermissionRequired;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getStateTokenKey() {
        return this.stateTokenKey;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getLoginMobile() {
        return this.loginMobile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTermsAndConditionUrl() {
        return this.termsAndConditionUrl;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getLoginType() {
        return this.loginType;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsSignup() {
        return this.isSignup;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getRedirectToOtpScreen() {
        return this.redirectToOtpScreen;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getH5RedirectionType() {
        return this.h5RedirectionType;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getIsManualOtpAllowed() {
        return this.isManualOtpAllowed;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getCountryIsoCode() {
        return this.countryIsoCode;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getCountryIsdCode() {
        return this.countryIsdCode;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPreviousScreenName() {
        return this.previousScreenName;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getReferralLink() {
        return this.referralLink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrivacyPolicyUrl() {
        return this.privacyPolicyUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getForgotPasswordIVRNumber() {
        return this.forgotPasswordIVRNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSkipValidateMobile() {
        return this.isSkipValidateMobile;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsStaging() {
        return this.isStaging;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSmsAppHash() {
        return this.smsAppHash;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getDisableDeviceBinding() {
        return this.disableDeviceBinding;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getHideChooseLanguageOption() {
        return this.hideChooseLanguageOption;
    }

    public final OauthModuleConfigModelForH5 copy(String authorization, String termsAndConditionUrl, String privacyPolicyUrl, String forgotPasswordIVRNumber, boolean isSkipValidateMobile, boolean isStaging, String smsAppHash, boolean disableDeviceBinding, boolean hideChooseLanguageOption, boolean hideBackButton, boolean hideSkipButton, boolean hideNeedHelpButton, boolean hideUpsConsentCheckbox, boolean isSmsPermissionRequired, String additionalTextOnPasswordScreen, boolean isPhoneStatePermissionRequired, boolean isLocationPermissionRequired, String stateTokenKey, String loginMobile, String loginType, boolean isSignup, boolean redirectToOtpScreen, String h5RedirectionType, boolean isManualOtpAllowed, String countryIsoCode, String countryIsdCode, String previousScreenName, String referralLink) {
        Intrinsics.checkNotNullParameter(authorization, "authorization");
        Intrinsics.checkNotNullParameter(smsAppHash, "smsAppHash");
        Intrinsics.checkNotNullParameter(h5RedirectionType, "h5RedirectionType");
        Intrinsics.checkNotNullParameter(countryIsoCode, "countryIsoCode");
        Intrinsics.checkNotNullParameter(countryIsdCode, "countryIsdCode");
        Intrinsics.checkNotNullParameter(previousScreenName, "previousScreenName");
        return new OauthModuleConfigModelForH5(authorization, termsAndConditionUrl, privacyPolicyUrl, forgotPasswordIVRNumber, isSkipValidateMobile, isStaging, smsAppHash, disableDeviceBinding, hideChooseLanguageOption, hideBackButton, hideSkipButton, hideNeedHelpButton, hideUpsConsentCheckbox, isSmsPermissionRequired, additionalTextOnPasswordScreen, isPhoneStatePermissionRequired, isLocationPermissionRequired, stateTokenKey, loginMobile, loginType, isSignup, redirectToOtpScreen, h5RedirectionType, isManualOtpAllowed, countryIsoCode, countryIsdCode, previousScreenName, referralLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OauthModuleConfigModelForH5)) {
            return false;
        }
        OauthModuleConfigModelForH5 oauthModuleConfigModelForH5 = (OauthModuleConfigModelForH5) other;
        return Intrinsics.areEqual(this.authorization, oauthModuleConfigModelForH5.authorization) && Intrinsics.areEqual(this.termsAndConditionUrl, oauthModuleConfigModelForH5.termsAndConditionUrl) && Intrinsics.areEqual(this.privacyPolicyUrl, oauthModuleConfigModelForH5.privacyPolicyUrl) && Intrinsics.areEqual(this.forgotPasswordIVRNumber, oauthModuleConfigModelForH5.forgotPasswordIVRNumber) && this.isSkipValidateMobile == oauthModuleConfigModelForH5.isSkipValidateMobile && this.isStaging == oauthModuleConfigModelForH5.isStaging && Intrinsics.areEqual(this.smsAppHash, oauthModuleConfigModelForH5.smsAppHash) && this.disableDeviceBinding == oauthModuleConfigModelForH5.disableDeviceBinding && this.hideChooseLanguageOption == oauthModuleConfigModelForH5.hideChooseLanguageOption && this.hideBackButton == oauthModuleConfigModelForH5.hideBackButton && this.hideSkipButton == oauthModuleConfigModelForH5.hideSkipButton && this.hideNeedHelpButton == oauthModuleConfigModelForH5.hideNeedHelpButton && this.hideUpsConsentCheckbox == oauthModuleConfigModelForH5.hideUpsConsentCheckbox && this.isSmsPermissionRequired == oauthModuleConfigModelForH5.isSmsPermissionRequired && Intrinsics.areEqual(this.additionalTextOnPasswordScreen, oauthModuleConfigModelForH5.additionalTextOnPasswordScreen) && this.isPhoneStatePermissionRequired == oauthModuleConfigModelForH5.isPhoneStatePermissionRequired && this.isLocationPermissionRequired == oauthModuleConfigModelForH5.isLocationPermissionRequired && Intrinsics.areEqual(this.stateTokenKey, oauthModuleConfigModelForH5.stateTokenKey) && Intrinsics.areEqual(this.loginMobile, oauthModuleConfigModelForH5.loginMobile) && Intrinsics.areEqual(this.loginType, oauthModuleConfigModelForH5.loginType) && this.isSignup == oauthModuleConfigModelForH5.isSignup && this.redirectToOtpScreen == oauthModuleConfigModelForH5.redirectToOtpScreen && Intrinsics.areEqual(this.h5RedirectionType, oauthModuleConfigModelForH5.h5RedirectionType) && this.isManualOtpAllowed == oauthModuleConfigModelForH5.isManualOtpAllowed && Intrinsics.areEqual(this.countryIsoCode, oauthModuleConfigModelForH5.countryIsoCode) && Intrinsics.areEqual(this.countryIsdCode, oauthModuleConfigModelForH5.countryIsdCode) && Intrinsics.areEqual(this.previousScreenName, oauthModuleConfigModelForH5.previousScreenName) && Intrinsics.areEqual(this.referralLink, oauthModuleConfigModelForH5.referralLink);
    }

    public final String getAdditionalTextOnPasswordScreen() {
        return this.additionalTextOnPasswordScreen;
    }

    public final String getAuthorization() {
        return this.authorization;
    }

    public final String getCountryIsdCode() {
        return this.countryIsdCode;
    }

    public final String getCountryIsoCode() {
        return this.countryIsoCode;
    }

    public final boolean getDisableDeviceBinding() {
        return this.disableDeviceBinding;
    }

    public final String getForgotPasswordIVRNumber() {
        return this.forgotPasswordIVRNumber;
    }

    public final String getH5RedirectionType() {
        return this.h5RedirectionType;
    }

    public final boolean getHideBackButton() {
        return this.hideBackButton;
    }

    public final boolean getHideChooseLanguageOption() {
        return this.hideChooseLanguageOption;
    }

    public final boolean getHideNeedHelpButton() {
        return this.hideNeedHelpButton;
    }

    public final boolean getHideSkipButton() {
        return this.hideSkipButton;
    }

    public final boolean getHideUpsConsentCheckbox() {
        return this.hideUpsConsentCheckbox;
    }

    public final String getLoginMobile() {
        return this.loginMobile;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final String getPreviousScreenName() {
        return this.previousScreenName;
    }

    public final String getPrivacyPolicyUrl() {
        return this.privacyPolicyUrl;
    }

    public final boolean getRedirectToOtpScreen() {
        return this.redirectToOtpScreen;
    }

    public final String getReferralLink() {
        return this.referralLink;
    }

    public final String getSmsAppHash() {
        return this.smsAppHash;
    }

    public final String getStateTokenKey() {
        return this.stateTokenKey;
    }

    public final String getTermsAndConditionUrl() {
        return this.termsAndConditionUrl;
    }

    public int hashCode() {
        int iHashCode = this.authorization.hashCode() * 31;
        String str = this.termsAndConditionUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.privacyPolicyUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.forgotPasswordIVRNumber;
        int iHashCode4 = (((((((((((((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isSkipValidateMobile)) * 31) + Boolean.hashCode(this.isStaging)) * 31) + this.smsAppHash.hashCode()) * 31) + Boolean.hashCode(this.disableDeviceBinding)) * 31) + Boolean.hashCode(this.hideChooseLanguageOption)) * 31) + Boolean.hashCode(this.hideBackButton)) * 31) + Boolean.hashCode(this.hideSkipButton)) * 31) + Boolean.hashCode(this.hideNeedHelpButton)) * 31) + Boolean.hashCode(this.hideUpsConsentCheckbox)) * 31) + Boolean.hashCode(this.isSmsPermissionRequired)) * 31;
        String str4 = this.additionalTextOnPasswordScreen;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isPhoneStatePermissionRequired)) * 31) + Boolean.hashCode(this.isLocationPermissionRequired)) * 31;
        String str5 = this.stateTokenKey;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.loginMobile;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.loginType;
        int iHashCode8 = (((((((((((((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.isSignup)) * 31) + Boolean.hashCode(this.redirectToOtpScreen)) * 31) + this.h5RedirectionType.hashCode()) * 31) + Boolean.hashCode(this.isManualOtpAllowed)) * 31) + this.countryIsoCode.hashCode()) * 31) + this.countryIsdCode.hashCode()) * 31) + this.previousScreenName.hashCode()) * 31;
        String str8 = this.referralLink;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isLocationPermissionRequired() {
        return this.isLocationPermissionRequired;
    }

    public final boolean isManualOtpAllowed() {
        return this.isManualOtpAllowed;
    }

    public final boolean isPhoneStatePermissionRequired() {
        return this.isPhoneStatePermissionRequired;
    }

    public final boolean isSignup() {
        return this.isSignup;
    }

    public final boolean isSkipValidateMobile() {
        return this.isSkipValidateMobile;
    }

    public final boolean isSmsPermissionRequired() {
        return this.isSmsPermissionRequired;
    }

    public final boolean isStaging() {
        return this.isStaging;
    }

    public String toString() {
        return "OauthModuleConfigModelForH5(authorization=" + this.authorization + ", termsAndConditionUrl=" + this.termsAndConditionUrl + ", privacyPolicyUrl=" + this.privacyPolicyUrl + ", forgotPasswordIVRNumber=" + this.forgotPasswordIVRNumber + ", isSkipValidateMobile=" + this.isSkipValidateMobile + ", isStaging=" + this.isStaging + ", smsAppHash=" + this.smsAppHash + ", disableDeviceBinding=" + this.disableDeviceBinding + ", hideChooseLanguageOption=" + this.hideChooseLanguageOption + ", hideBackButton=" + this.hideBackButton + ", hideSkipButton=" + this.hideSkipButton + ", hideNeedHelpButton=" + this.hideNeedHelpButton + ", hideUpsConsentCheckbox=" + this.hideUpsConsentCheckbox + ", isSmsPermissionRequired=" + this.isSmsPermissionRequired + ", additionalTextOnPasswordScreen=" + this.additionalTextOnPasswordScreen + ", isPhoneStatePermissionRequired=" + this.isPhoneStatePermissionRequired + ", isLocationPermissionRequired=" + this.isLocationPermissionRequired + ", stateTokenKey=" + this.stateTokenKey + ", loginMobile=" + this.loginMobile + ", loginType=" + this.loginType + ", isSignup=" + this.isSignup + ", redirectToOtpScreen=" + this.redirectToOtpScreen + ", h5RedirectionType=" + this.h5RedirectionType + ", isManualOtpAllowed=" + this.isManualOtpAllowed + ", countryIsoCode=" + this.countryIsoCode + ", countryIsdCode=" + this.countryIsdCode + ", previousScreenName=" + this.previousScreenName + ", referralLink=" + this.referralLink + ")";
    }

    public OauthModuleConfigModelForH5(String authorization, String str, String str2, String str3, boolean z10, boolean z11, String smsAppHash, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, String str4, boolean z19, boolean z20, String str5, String str6, String str7, boolean z21, boolean z22, String h5RedirectionType, boolean z23, String countryIsoCode, String countryIsdCode, String previousScreenName, String str8) {
        Intrinsics.checkNotNullParameter(authorization, "authorization");
        Intrinsics.checkNotNullParameter(smsAppHash, "smsAppHash");
        Intrinsics.checkNotNullParameter(h5RedirectionType, "h5RedirectionType");
        Intrinsics.checkNotNullParameter(countryIsoCode, "countryIsoCode");
        Intrinsics.checkNotNullParameter(countryIsdCode, "countryIsdCode");
        Intrinsics.checkNotNullParameter(previousScreenName, "previousScreenName");
        this.authorization = authorization;
        this.termsAndConditionUrl = str;
        this.privacyPolicyUrl = str2;
        this.forgotPasswordIVRNumber = str3;
        this.isSkipValidateMobile = z10;
        this.isStaging = z11;
        this.smsAppHash = smsAppHash;
        this.disableDeviceBinding = z12;
        this.hideChooseLanguageOption = z13;
        this.hideBackButton = z14;
        this.hideSkipButton = z15;
        this.hideNeedHelpButton = z16;
        this.hideUpsConsentCheckbox = z17;
        this.isSmsPermissionRequired = z18;
        this.additionalTextOnPasswordScreen = str4;
        this.isPhoneStatePermissionRequired = z19;
        this.isLocationPermissionRequired = z20;
        this.stateTokenKey = str5;
        this.loginMobile = str6;
        this.loginType = str7;
        this.isSignup = z21;
        this.redirectToOtpScreen = z22;
        this.h5RedirectionType = h5RedirectionType;
        this.isManualOtpAllowed = z23;
        this.countryIsoCode = countryIsoCode;
        this.countryIsdCode = countryIsdCode;
        this.previousScreenName = previousScreenName;
        this.referralLink = str8;
    }
}
