package p219h4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b8\b\u0007\u0018\u0000 82\u00020\u0001:\u00019BÇ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u0010\u0019¨\u0006:"}, d2 = {"Lh4/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "title", "subText", "subText2", "vpa", "cmId", "ifsc", "mobileNo", "custId", "logoUrl", "verifiedName", "label", "receiverType", SDKConstants.KEY_MERCHANT_ID, "profileLogoUrl", "receiverUserState", "subTextLogoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubText", "setSubText", "getSubText2", "setSubText2", "getVpa", "setVpa", "getCmId", "setCmId", "getIfsc", "setIfsc", "getMobileNo", "setMobileNo", "getCustId", "setCustId", "getLogoUrl", "setLogoUrl", "getVerifiedName", "setVerifiedName", "getLabel", "setLabel", "getReceiverType", "setReceiverType", "getMerchantId", "setMerchantId", "getProfileLogoUrl", "setProfileLogoUrl", "getReceiverUserState", "setReceiverUserState", "getSubTextLogoUrl", "setSubTextLogoUrl", "Companion", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends IJRPaytmDataModel {
    public static final String TYPE_MERCHANT = "MERCHANT";
    public static final String TYPE_PERSON = "PERSON";

    @SerializedName("cmId")
    private String cmId;

    @SerializedName("custId")
    private String custId;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("label")
    private String label;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("mobileNo")
    private String mobileNo;

    @SerializedName("profileLogoUrl")
    private String profileLogoUrl;

    @SerializedName("receiverType")
    private String receiverType;

    @SerializedName("receiverUserState")
    private String receiverUserState;

    @SerializedName("subText")
    private String subText;

    @SerializedName("subText2")
    private String subText2;

    @SerializedName("subTextLogoUrl")
    private String subTextLogoUrl;

    @SerializedName("title")
    private String title;

    @SerializedName("verifiedName")
    private String verifiedName;

    @SerializedName("vpa")
    private String vpa;
    public static final int $stable = 8;

    public RFQ3AA8() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final String getCustId() {
        return this.custId;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMobileNo() {
        return this.mobileNo;
    }

    public final String getProfileLogoUrl() {
        return this.profileLogoUrl;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final String getReceiverUserState() {
        return this.receiverUserState;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getSubText2() {
        return this.subText2;
    }

    public final String getSubTextLogoUrl() {
        return this.subTextLogoUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVerifiedName() {
        return this.verifiedName;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setCustId(String str) {
        this.custId = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMobileNo(String str) {
        this.mobileNo = str;
    }

    public final void setProfileLogoUrl(String str) {
        this.profileLogoUrl = str;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setReceiverUserState(String str) {
        this.receiverUserState = str;
    }

    public final void setSubText(String str) {
        this.subText = str;
    }

    public final void setSubText2(String str) {
        this.subText2 = str;
    }

    public final void setSubTextLogoUrl(String str) {
        this.subTextLogoUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVerifiedName(String str) {
        this.verifiedName = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str16);
    }

    public RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.title = str;
        this.subText = str2;
        this.subText2 = str3;
        this.vpa = str4;
        this.cmId = str5;
        this.ifsc = str6;
        this.mobileNo = str7;
        this.custId = str8;
        this.logoUrl = str9;
        this.verifiedName = str10;
        this.label = str11;
        this.receiverType = str12;
        this.merchantId = str13;
        this.profileLogoUrl = str14;
        this.receiverUserState = str15;
        this.subTextLogoUrl = str16;
    }
}
