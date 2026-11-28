package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.SecurityShield;
import net.one97.paytm.common.entity.wallet.TwoFADetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BÏ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010W\u001a\u00020\u0010HÆ\u0003J\t\u0010X\u001a\u00020\u0010HÆ\u0003JÖ\u0001\u0010Y\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u0010ZJ\u0013\u0010[\u001a\u00020\u00102\b\u0010\\\u001a\u0004\u0018\u00010]HÖ\u0003J\t\u0010^\u001a\u00020_HÖ\u0001J\t\u0010`\u001a\u00020\u0006HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\"\"\u0004\b#\u0010$R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010)\"\u0004\b*\u0010+R \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\"\"\u0004\b/\u0010$R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b\u000f\u00102\"\u0004\b3\u00104R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R \u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\"\"\u0004\b;\u0010$R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010D\"\u0004\bE\u0010FR\u001e\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010D\"\u0004\bG\u0010F¨\u0006a"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/PayChannelOptionsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "hasLowSuccess", "Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;", "isHybridDisabled", "", "balanceInfo", "Lnet/one97/paytm/scanner/models/singleapi/BalanceInfoV2;", "isDisabled", "Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", SDKConstants.ICON_URL, "bankLogoUrl", "channelCode", "channelName", "isSelected", "", "minAmount", "Lnet/one97/paytm/scanner/models/singleapi/AmountV2;", "maxAmount", "emiType", "templateId", SDKConstants.TWOFA_CONFIG, "Lnet/one97/paytm/common/entity/wallet/TwoFADetails;", "deviceBinding", "Lnet/one97/paytm/common/entity/wallet/SecurityShield;", "isWhitelisted", "isOnboarded", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/BalanceInfoV2;Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/scanner/models/singleapi/AmountV2;Lnet/one97/paytm/scanner/models/singleapi/AmountV2;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/TwoFADetails;Lnet/one97/paytm/common/entity/wallet/SecurityShield;ZZ)V", "getHasLowSuccess", "()Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;", "setHasLowSuccess", "(Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;)V", "()Ljava/lang/String;", "setHybridDisabled", "(Ljava/lang/String;)V", "getBalanceInfo", "()Lnet/one97/paytm/scanner/models/singleapi/BalanceInfoV2;", "setBalanceInfo", "(Lnet/one97/paytm/scanner/models/singleapi/BalanceInfoV2;)V", "()Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", "setDisabled", "(Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;)V", "getIconUrl", "setIconUrl", "getBankLogoUrl", "setBankLogoUrl", "getChannelCode", "getChannelName", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMinAmount", "()Lnet/one97/paytm/scanner/models/singleapi/AmountV2;", "getMaxAmount", "getEmiType", "getTemplateId", "setTemplateId", "getTwoFAConfig", "()Lnet/one97/paytm/common/entity/wallet/TwoFADetails;", "setTwoFAConfig", "(Lnet/one97/paytm/common/entity/wallet/TwoFADetails;)V", "getDeviceBinding", "()Lnet/one97/paytm/common/entity/wallet/SecurityShield;", "setDeviceBinding", "(Lnet/one97/paytm/common/entity/wallet/SecurityShield;)V", "()Z", "setWhitelisted", "(Z)V", "setOnboarded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/BalanceInfoV2;Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/scanner/models/singleapi/AmountV2;Lnet/one97/paytm/scanner/models/singleapi/AmountV2;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/TwoFADetails;Lnet/one97/paytm/common/entity/wallet/SecurityShield;ZZ)Lnet/one97/paytm/scanner/models/singleapi/PayChannelOptionsV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayChannelOptionsV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("balanceInfo")
    private BalanceInfoV2 balanceInfo;

    @SerializedName("bankLogoUrl")
    private String bankLogoUrl;

    @SerializedName("channelCode")
    private final String channelCode;

    @SerializedName("channelName")
    private final String channelName;

    @SerializedName("deviceBinding")
    private SecurityShield deviceBinding;

    @SerializedName("emiType")
    private final String emiType;

    @SerializedName("hasLowSuccess")
    private HasLowSuccessV2 hasLowSuccess;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("isDisabled")
    private IsDisabledV2 isDisabled;

    @SerializedName("isHybridDisabled")
    private String isHybridDisabled;

    @SerializedName("isOnboarded")
    private boolean isOnboarded;

    @SerializedName("isSelected")
    private Boolean isSelected;

    @SerializedName("isWhitelisted")
    private boolean isWhitelisted;

    @SerializedName("maxAmount")
    private final AmountV2 maxAmount;

    @SerializedName("minAmount")
    private final AmountV2 minAmount;

    @SerializedName("templateId")
    private String templateId;

    @SerializedName(SDKConstants.TWOFA_CONFIG)
    private TwoFADetails twoFAConfig;

    public PayChannelOptionsV2() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 131071, null);
    }

    public static /* synthetic */ PayChannelOptionsV2 copy$default(PayChannelOptionsV2 payChannelOptionsV2, HasLowSuccessV2 hasLowSuccessV2, String str, BalanceInfoV2 balanceInfoV2, IsDisabledV2 isDisabledV2, String str2, String str3, String str4, String str5, Boolean bool, AmountV2 amountV2, AmountV2 amountV3, String str6, String str7, TwoFADetails twoFADetails, SecurityShield securityShield, boolean z10, boolean z11, int i10, Object obj) {
        boolean z12;
        boolean z13;
        HasLowSuccessV2 hasLowSuccessV3 = (i10 & 1) != 0 ? payChannelOptionsV2.hasLowSuccess : hasLowSuccessV2;
        String str8 = (i10 & 2) != 0 ? payChannelOptionsV2.isHybridDisabled : str;
        BalanceInfoV2 balanceInfoV3 = (i10 & 4) != 0 ? payChannelOptionsV2.balanceInfo : balanceInfoV2;
        IsDisabledV2 isDisabledV3 = (i10 & 8) != 0 ? payChannelOptionsV2.isDisabled : isDisabledV2;
        String str9 = (i10 & 16) != 0 ? payChannelOptionsV2.iconUrl : str2;
        String str10 = (i10 & 32) != 0 ? payChannelOptionsV2.bankLogoUrl : str3;
        String str11 = (i10 & 64) != 0 ? payChannelOptionsV2.channelCode : str4;
        String str12 = (i10 & 128) != 0 ? payChannelOptionsV2.channelName : str5;
        Boolean bool2 = (i10 & 256) != 0 ? payChannelOptionsV2.isSelected : bool;
        AmountV2 amountV4 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? payChannelOptionsV2.minAmount : amountV2;
        AmountV2 amountV5 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? payChannelOptionsV2.maxAmount : amountV3;
        String str13 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? payChannelOptionsV2.emiType : str6;
        String str14 = (i10 & 4096) != 0 ? payChannelOptionsV2.templateId : str7;
        TwoFADetails twoFADetails2 = (i10 & 8192) != 0 ? payChannelOptionsV2.twoFAConfig : twoFADetails;
        HasLowSuccessV2 hasLowSuccessV4 = hasLowSuccessV3;
        SecurityShield securityShield2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? payChannelOptionsV2.deviceBinding : securityShield;
        boolean z14 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? payChannelOptionsV2.isWhitelisted : z10;
        if ((i10 & 65536) != 0) {
            z13 = z14;
            z12 = payChannelOptionsV2.isOnboarded;
        } else {
            z12 = z11;
            z13 = z14;
        }
        return payChannelOptionsV2.copy(hasLowSuccessV4, str8, balanceInfoV3, isDisabledV3, str9, str10, str11, str12, bool2, amountV4, amountV5, str13, str14, twoFADetails2, securityShield2, z13, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HasLowSuccessV2 getHasLowSuccess() {
        return this.hasLowSuccess;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AmountV2 getMinAmount() {
        return this.minAmount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AmountV2 getMaxAmount() {
        return this.maxAmount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEmiType() {
        return this.emiType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TwoFADetails getTwoFAConfig() {
        return this.twoFAConfig;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SecurityShield getDeviceBinding() {
        return this.deviceBinding;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsWhitelisted() {
        return this.isWhitelisted;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIsHybridDisabled() {
        return this.isHybridDisabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BalanceInfoV2 getBalanceInfo() {
        return this.balanceInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IsDisabledV2 getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsSelected() {
        return this.isSelected;
    }

    public final PayChannelOptionsV2 copy(HasLowSuccessV2 hasLowSuccess, String isHybridDisabled, BalanceInfoV2 balanceInfo, IsDisabledV2 isDisabled, String iconUrl, String bankLogoUrl, String channelCode, String channelName, Boolean isSelected, AmountV2 minAmount, AmountV2 maxAmount, String emiType, String templateId, TwoFADetails twoFAConfig, SecurityShield deviceBinding, boolean isWhitelisted, boolean isOnboarded) {
        return new PayChannelOptionsV2(hasLowSuccess, isHybridDisabled, balanceInfo, isDisabled, iconUrl, bankLogoUrl, channelCode, channelName, isSelected, minAmount, maxAmount, emiType, templateId, twoFAConfig, deviceBinding, isWhitelisted, isOnboarded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayChannelOptionsV2)) {
            return false;
        }
        PayChannelOptionsV2 payChannelOptionsV2 = (PayChannelOptionsV2) other;
        return Intrinsics.areEqual(this.hasLowSuccess, payChannelOptionsV2.hasLowSuccess) && Intrinsics.areEqual(this.isHybridDisabled, payChannelOptionsV2.isHybridDisabled) && Intrinsics.areEqual(this.balanceInfo, payChannelOptionsV2.balanceInfo) && Intrinsics.areEqual(this.isDisabled, payChannelOptionsV2.isDisabled) && Intrinsics.areEqual(this.iconUrl, payChannelOptionsV2.iconUrl) && Intrinsics.areEqual(this.bankLogoUrl, payChannelOptionsV2.bankLogoUrl) && Intrinsics.areEqual(this.channelCode, payChannelOptionsV2.channelCode) && Intrinsics.areEqual(this.channelName, payChannelOptionsV2.channelName) && Intrinsics.areEqual(this.isSelected, payChannelOptionsV2.isSelected) && Intrinsics.areEqual(this.minAmount, payChannelOptionsV2.minAmount) && Intrinsics.areEqual(this.maxAmount, payChannelOptionsV2.maxAmount) && Intrinsics.areEqual(this.emiType, payChannelOptionsV2.emiType) && Intrinsics.areEqual(this.templateId, payChannelOptionsV2.templateId) && Intrinsics.areEqual(this.twoFAConfig, payChannelOptionsV2.twoFAConfig) && Intrinsics.areEqual(this.deviceBinding, payChannelOptionsV2.deviceBinding) && this.isWhitelisted == payChannelOptionsV2.isWhitelisted && this.isOnboarded == payChannelOptionsV2.isOnboarded;
    }

    public final BalanceInfoV2 getBalanceInfo() {
        return this.balanceInfo;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final SecurityShield getDeviceBinding() {
        return this.deviceBinding;
    }

    public final String getEmiType() {
        return this.emiType;
    }

    public final HasLowSuccessV2 getHasLowSuccess() {
        return this.hasLowSuccess;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final AmountV2 getMaxAmount() {
        return this.maxAmount;
    }

    public final AmountV2 getMinAmount() {
        return this.minAmount;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final TwoFADetails getTwoFAConfig() {
        return this.twoFAConfig;
    }

    public int hashCode() {
        HasLowSuccessV2 hasLowSuccessV2 = this.hasLowSuccess;
        int iHashCode = (hasLowSuccessV2 == null ? 0 : hasLowSuccessV2.hashCode()) * 31;
        String str = this.isHybridDisabled;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        BalanceInfoV2 balanceInfoV2 = this.balanceInfo;
        int iHashCode3 = (iHashCode2 + (balanceInfoV2 == null ? 0 : balanceInfoV2.hashCode())) * 31;
        IsDisabledV2 isDisabledV2 = this.isDisabled;
        int iHashCode4 = (iHashCode3 + (isDisabledV2 == null ? 0 : isDisabledV2.hashCode())) * 31;
        String str2 = this.iconUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bankLogoUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channelCode;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.channelName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isSelected;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        AmountV2 amountV2 = this.minAmount;
        int iHashCode10 = (iHashCode9 + (amountV2 == null ? 0 : amountV2.hashCode())) * 31;
        AmountV2 amountV3 = this.maxAmount;
        int iHashCode11 = (iHashCode10 + (amountV3 == null ? 0 : amountV3.hashCode())) * 31;
        String str6 = this.emiType;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.templateId;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        TwoFADetails twoFADetails = this.twoFAConfig;
        int iHashCode14 = (iHashCode13 + (twoFADetails == null ? 0 : twoFADetails.hashCode())) * 31;
        SecurityShield securityShield = this.deviceBinding;
        return ((((iHashCode14 + (securityShield != null ? securityShield.hashCode() : 0)) * 31) + Boolean.hashCode(this.isWhitelisted)) * 31) + Boolean.hashCode(this.isOnboarded);
    }

    public final IsDisabledV2 isDisabled() {
        return this.isDisabled;
    }

    public final String isHybridDisabled() {
        return this.isHybridDisabled;
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    public final Boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isWhitelisted() {
        return this.isWhitelisted;
    }

    public final void setBalanceInfo(BalanceInfoV2 balanceInfoV2) {
        this.balanceInfo = balanceInfoV2;
    }

    public final void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public final void setDeviceBinding(SecurityShield securityShield) {
        this.deviceBinding = securityShield;
    }

    public final void setDisabled(IsDisabledV2 isDisabledV2) {
        this.isDisabled = isDisabledV2;
    }

    public final void setHasLowSuccess(HasLowSuccessV2 hasLowSuccessV2) {
        this.hasLowSuccess = hasLowSuccessV2;
    }

    public final void setHybridDisabled(String str) {
        this.isHybridDisabled = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setOnboarded(boolean z10) {
        this.isOnboarded = z10;
    }

    public final void setSelected(Boolean bool) {
        this.isSelected = bool;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTwoFAConfig(TwoFADetails twoFADetails) {
        this.twoFAConfig = twoFADetails;
    }

    public final void setWhitelisted(boolean z10) {
        this.isWhitelisted = z10;
    }

    public String toString() {
        return "PayChannelOptionsV2(hasLowSuccess=" + this.hasLowSuccess + ", isHybridDisabled=" + this.isHybridDisabled + ", balanceInfo=" + this.balanceInfo + ", isDisabled=" + this.isDisabled + ", iconUrl=" + this.iconUrl + ", bankLogoUrl=" + this.bankLogoUrl + ", channelCode=" + this.channelCode + ", channelName=" + this.channelName + ", isSelected=" + this.isSelected + ", minAmount=" + this.minAmount + ", maxAmount=" + this.maxAmount + ", emiType=" + this.emiType + ", templateId=" + this.templateId + ", twoFAConfig=" + this.twoFAConfig + ", deviceBinding=" + this.deviceBinding + ", isWhitelisted=" + this.isWhitelisted + ", isOnboarded=" + this.isOnboarded + ")";
    }

    public /* synthetic */ PayChannelOptionsV2(HasLowSuccessV2 hasLowSuccessV2, String str, BalanceInfoV2 balanceInfoV2, IsDisabledV2 isDisabledV2, String str2, String str3, String str4, String str5, Boolean bool, AmountV2 amountV2, AmountV2 amountV3, String str6, String str7, TwoFADetails twoFADetails, SecurityShield securityShield, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : hasLowSuccessV2, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : balanceInfoV2, (i10 & 8) != 0 ? null : isDisabledV2, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? Boolean.FALSE : bool, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : amountV2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : amountV3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : twoFADetails, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : securityShield, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z10, (i10 & 65536) != 0 ? false : z11);
    }

    public PayChannelOptionsV2(HasLowSuccessV2 hasLowSuccessV2, String str, BalanceInfoV2 balanceInfoV2, IsDisabledV2 isDisabledV2, String str2, String str3, String str4, String str5, Boolean bool, AmountV2 amountV2, AmountV2 amountV3, String str6, String str7, TwoFADetails twoFADetails, SecurityShield securityShield, boolean z10, boolean z11) {
        this.hasLowSuccess = hasLowSuccessV2;
        this.isHybridDisabled = str;
        this.balanceInfo = balanceInfoV2;
        this.isDisabled = isDisabledV2;
        this.iconUrl = str2;
        this.bankLogoUrl = str3;
        this.channelCode = str4;
        this.channelName = str5;
        this.isSelected = bool;
        this.minAmount = amountV2;
        this.maxAmount = amountV3;
        this.emiType = str6;
        this.templateId = str7;
        this.twoFAConfig = twoFADetails;
        this.deviceBinding = securityShield;
        this.isWhitelisted = z10;
        this.isOnboarded = z11;
    }
}
