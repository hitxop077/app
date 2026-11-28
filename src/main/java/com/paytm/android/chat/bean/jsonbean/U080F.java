package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p217h2.Db8eU7XV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b1\b\u0007\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012(\b\u0002\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102RB\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b=\u0010 \"\u0004\b>\u0010\"R$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b?\u0010 \"\u0004\b@\u0010\"R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/paytm/android/chat/bean/jsonbean/U080F;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "updateNotRequired", "", "bankSubtitle", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "phoneNumber", "customerCreationText", "LI2/RFQ3AA8;", "userPaymentDataModel", "", "cacheTTL", "Ljava/util/HashMap;", "Lh2/SFMiYa;", "Lkotlin/collections/HashMap;", "userExtraDataMap", "Lh2/Db8eU7XV;", "metadata", "countryCode", "mobileNumberHash", "", "accRefIdType", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LI2/RFQ3AA8;Ljava/lang/Long;Ljava/util/HashMap;Lh2/Db8eU7XV;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getUpdateNotRequired", "()Ljava/lang/Boolean;", "setUpdateNotRequired", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getBankSubtitle", "()Ljava/lang/String;", "setBankSubtitle", "(Ljava/lang/String;)V", "getImageUrl", "setImageUrl", "getPhoneNumber", "setPhoneNumber", "getCustomerCreationText", "setCustomerCreationText", "LI2/RFQ3AA8;", "getUserPaymentDataModel", "()LI2/RFQ3AA8;", "setUserPaymentDataModel", "(LI2/RFQ3AA8;)V", "Ljava/lang/Long;", "getCacheTTL", "()Ljava/lang/Long;", "setCacheTTL", "(Ljava/lang/Long;)V", "Ljava/util/HashMap;", "getUserExtraDataMap", "()Ljava/util/HashMap;", "setUserExtraDataMap", "(Ljava/util/HashMap;)V", "Lh2/Db8eU7XV;", "getMetadata", "()Lh2/Db8eU7XV;", "setMetadata", "(Lh2/Db8eU7XV;)V", "getCountryCode", "setCountryCode", "getMobileNumberHash", "setMobileNumberHash", "Ljava/lang/Integer;", "getAccRefIdType", "()Ljava/lang/Integer;", "setAccRefIdType", "(Ljava/lang/Integer;)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U080F extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("accRefIdType")
    private Integer accRefIdType;

    @SerializedName("bankSubtitle")
    private String bankSubtitle;

    @SerializedName("cacheTTL")
    private Long cacheTTL;

    @SerializedName("countryCode")
    private String countryCode;

    @SerializedName("customerCreationText")
    private String customerCreationText;

    @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("metadata")
    private Db8eU7XV metadata;

    @SerializedName("mobileNumHash")
    private String mobileNumberHash;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName("updateNotRequired")
    private Boolean updateNotRequired;

    @SerializedName("userExtraDataMap")
    private HashMap<String, p217h2.SFMiYa> userExtraDataMap;

    @SerializedName("userPaymentData")
    private I2.RFQ3AA8 userPaymentDataModel;

    public U080F() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public final Integer getAccRefIdType() {
        return this.accRefIdType;
    }

    public final String getBankSubtitle() {
        return this.bankSubtitle;
    }

    public final Long getCacheTTL() {
        return this.cacheTTL;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCustomerCreationText() {
        return this.customerCreationText;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Db8eU7XV getMetadata() {
        return this.metadata;
    }

    public final String getMobileNumberHash() {
        return this.mobileNumberHash;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final Boolean getUpdateNotRequired() {
        return this.updateNotRequired;
    }

    public final HashMap<String, p217h2.SFMiYa> getUserExtraDataMap() {
        return this.userExtraDataMap;
    }

    public final I2.RFQ3AA8 getUserPaymentDataModel() {
        return this.userPaymentDataModel;
    }

    public final void setAccRefIdType(Integer num) {
        this.accRefIdType = num;
    }

    public final void setBankSubtitle(String str) {
        this.bankSubtitle = str;
    }

    public final void setCacheTTL(Long l10) {
        this.cacheTTL = l10;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setCustomerCreationText(String str) {
        this.customerCreationText = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setMetadata(Db8eU7XV db8eU7XV) {
        this.metadata = db8eU7XV;
    }

    public final void setMobileNumberHash(String str) {
        this.mobileNumberHash = str;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setUpdateNotRequired(Boolean bool) {
        this.updateNotRequired = bool;
    }

    public final void setUserExtraDataMap(HashMap<String, p217h2.SFMiYa> map) {
        this.userExtraDataMap = map;
    }

    public final void setUserPaymentDataModel(I2.RFQ3AA8 rfq3aa8) {
        this.userPaymentDataModel = rfq3aa8;
    }

    public /* synthetic */ U080F(Boolean bool, String str, String str2, String str3, String str4, I2.RFQ3AA8 rfq3aa8, Long l10, HashMap map, Db8eU7XV db8eU7XV, String str5, String str6, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : rfq3aa8, (i10 & 64) != 0 ? null : l10, (i10 & 128) != 0 ? null : map, (i10 & 256) != 0 ? null : db8eU7XV, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num);
    }

    public U080F(Boolean bool, String str, String str2, String str3, String str4, I2.RFQ3AA8 rfq3aa8, Long l10, HashMap<String, p217h2.SFMiYa> map, Db8eU7XV db8eU7XV, String str5, String str6, Integer num) {
        this.updateNotRequired = bool;
        this.bankSubtitle = str;
        this.imageUrl = str2;
        this.phoneNumber = str3;
        this.customerCreationText = str4;
        this.userPaymentDataModel = rfq3aa8;
        this.cacheTTL = l10;
        this.userExtraDataMap = map;
        this.metadata = db8eU7XV;
        this.countryCode = str5;
        this.mobileNumberHash = str6;
        this.accRefIdType = num;
    }
}
