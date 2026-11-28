package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.H8UuVVi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B÷\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u001cJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010\u001cJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010\u001cJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u001cJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b.\u0010\u001cJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010\u001cJ\u0012\u00100\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b0\u0010-J\u0080\u0002\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b3\u0010\u001cJ\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00109\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010;\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u0010>R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010;\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010>R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010;\u001a\u0004\bA\u0010\u001c\"\u0004\bB\u0010>R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010;\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010>R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010;\u001a\u0004\bE\u0010\u001c\"\u0004\bF\u0010>R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010;\u001a\u0004\bG\u0010\u001c\"\u0004\bH\u0010>R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010;\u001a\u0004\bI\u0010\u001c\"\u0004\bJ\u0010>R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010;\u001a\u0004\bK\u0010\u001c\"\u0004\bL\u0010>R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010;\u001a\u0004\bM\u0010\u001c\"\u0004\bN\u0010>R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\bO\u0010\u001c\"\u0004\bP\u0010>R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010;\u001a\u0004\bQ\u0010\u001c\"\u0004\bR\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\bS\u0010\u001c\"\u0004\bT\u0010>R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010;\u001a\u0004\bU\u0010\u001c\"\u0004\bV\u0010>R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010;\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u0010>R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010;\u001a\u0004\bY\u0010\u001c\"\u0004\bZ\u0010>R$\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010;\u001a\u0004\b[\u0010\u001c\"\u0004\b\\\u0010>R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010]\u001a\u0004\b\u0015\u0010-\"\u0004\b^\u0010_R$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010;\u001a\u0004\b`\u0010\u001c\"\u0004\ba\u0010>R$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010;\u001a\u0004\bb\u0010\u001c\"\u0004\bc\u0010>R$\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010]\u001a\u0004\bd\u0010-\"\u0004\be\u0010_¨\u0006f"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "name", p497q7.SFMiYa.KEY_PICTURE, "phoneNumber", p497q7.SFMiYa.KEY_KYC_STATE, "accountNumber", "accountIfsc", "custId", "cmId", "vpa", "primaryBankDetail", "type", "displayNameOnChat", "userType", "contactName", "receiverMaxLimit", "receiverLimitBreachMsg", "", "isUnverifiedPopup", "channelId", SDKConstants.KEY_MERCHANT_ID, "verifiedTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Ljava/lang/Boolean;", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getPicture", "setPicture", "getPhoneNumber", "setPhoneNumber", "getKycState", "setKycState", "getAccountNumber", "setAccountNumber", "getAccountIfsc", "setAccountIfsc", "getCustId", "setCustId", "getCmId", "setCmId", "getVpa", "setVpa", "getPrimaryBankDetail", "setPrimaryBankDetail", "getType", "setType", "getDisplayNameOnChat", "setDisplayNameOnChat", "getUserType", "setUserType", "getContactName", "setContactName", "getReceiverMaxLimit", "setReceiverMaxLimit", "getReceiverLimitBreachMsg", "setReceiverLimitBreachMsg", "Ljava/lang/Boolean;", "setUnverifiedPopup", "(Ljava/lang/Boolean;)V", "getChannelId", "setChannelId", "getMerchantId", "setMerchantId", "getVerifiedTag", "setVerifiedTag", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReceiverInfo extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("accountIfsc")
    private String accountIfsc;

    @SerializedName("accountNumber")
    private String accountNumber;

    @SerializedName("channelId")
    private String channelId;

    @SerializedName("cmId")
    private String cmId;

    @SerializedName("contactName")
    private String contactName;

    @SerializedName("custId")
    private String custId;

    @SerializedName("displayNameOnChat")
    private String displayNameOnChat;

    @SerializedName("isUnverifiedPopup")
    private Boolean isUnverifiedPopup;

    @SerializedName(p497q7.SFMiYa.KEY_KYC_STATE)
    private String kycState;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("name")
    private String name;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName(alternate = {"logoUrl"}, value = p497q7.SFMiYa.KEY_PICTURE)
    private String picture;

    @SerializedName("primaryDetailsDisplayMessage")
    private String primaryBankDetail;

    @SerializedName("receiverLimitBreachMsg")
    private String receiverLimitBreachMsg;

    @SerializedName("receiverMaxLimit")
    private String receiverMaxLimit;

    @SerializedName("type")
    private String type;
    private String userType;

    @SerializedName("verifiedTag")
    private Boolean verifiedTag;

    @SerializedName("vpa")
    private String vpa;

    public ReceiverInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ ReceiverInfo copy$default(ReceiverInfo receiverInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, String str17, String str18, Boolean bool2, int i10, Object obj) {
        Boolean bool3;
        String str19;
        String str20 = (i10 & 1) != 0 ? receiverInfo.name : str;
        String str21 = (i10 & 2) != 0 ? receiverInfo.picture : str2;
        String str22 = (i10 & 4) != 0 ? receiverInfo.phoneNumber : str3;
        String str23 = (i10 & 8) != 0 ? receiverInfo.kycState : str4;
        String str24 = (i10 & 16) != 0 ? receiverInfo.accountNumber : str5;
        String str25 = (i10 & 32) != 0 ? receiverInfo.accountIfsc : str6;
        String str26 = (i10 & 64) != 0 ? receiverInfo.custId : str7;
        String str27 = (i10 & 128) != 0 ? receiverInfo.cmId : str8;
        String str28 = (i10 & 256) != 0 ? receiverInfo.vpa : str9;
        String str29 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? receiverInfo.primaryBankDetail : str10;
        String str30 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? receiverInfo.type : str11;
        String str31 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? receiverInfo.displayNameOnChat : str12;
        String str32 = (i10 & 4096) != 0 ? receiverInfo.userType : str13;
        String str33 = (i10 & 8192) != 0 ? receiverInfo.contactName : str14;
        String str34 = str20;
        String str35 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? receiverInfo.receiverMaxLimit : str15;
        String str36 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? receiverInfo.receiverLimitBreachMsg : str16;
        Boolean bool4 = (i10 & 65536) != 0 ? receiverInfo.isUnverifiedPopup : bool;
        String str37 = (i10 & 131072) != 0 ? receiverInfo.channelId : str17;
        String str38 = (i10 & 262144) != 0 ? receiverInfo.merchantId : str18;
        if ((i10 & 524288) != 0) {
            str19 = str38;
            bool3 = receiverInfo.verifiedTag;
        } else {
            bool3 = bool2;
            str19 = str38;
        }
        return receiverInfo.copy(str34, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str35, str36, bool4, str37, str19, bool3);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrimaryBankDetail() {
        return this.primaryBankDetail;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisplayNameOnChat() {
        return this.displayNameOnChat;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getReceiverMaxLimit() {
        return this.receiverMaxLimit;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getReceiverLimitBreachMsg() {
        return this.receiverLimitBreachMsg;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getIsUnverifiedPopup() {
        return this.isUnverifiedPopup;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPicture() {
        return this.picture;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getVerifiedTag() {
        return this.verifiedTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getKycState() {
        return this.kycState;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccountIfsc() {
        return this.accountIfsc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustId() {
        return this.custId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCmId() {
        return this.cmId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    public final ReceiverInfo copy(String name, String picture, String phoneNumber, String kycState, String accountNumber, String accountIfsc, String custId, String cmId, String vpa, String primaryBankDetail, String type, String displayNameOnChat, String userType, String contactName, String receiverMaxLimit, String receiverLimitBreachMsg, Boolean isUnverifiedPopup, String channelId, String merchantId, Boolean verifiedTag) {
        return new ReceiverInfo(name, picture, phoneNumber, kycState, accountNumber, accountIfsc, custId, cmId, vpa, primaryBankDetail, type, displayNameOnChat, userType, contactName, receiverMaxLimit, receiverLimitBreachMsg, isUnverifiedPopup, channelId, merchantId, verifiedTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiverInfo)) {
            return false;
        }
        ReceiverInfo receiverInfo = (ReceiverInfo) other;
        return Intrinsics.areEqual(this.name, receiverInfo.name) && Intrinsics.areEqual(this.picture, receiverInfo.picture) && Intrinsics.areEqual(this.phoneNumber, receiverInfo.phoneNumber) && Intrinsics.areEqual(this.kycState, receiverInfo.kycState) && Intrinsics.areEqual(this.accountNumber, receiverInfo.accountNumber) && Intrinsics.areEqual(this.accountIfsc, receiverInfo.accountIfsc) && Intrinsics.areEqual(this.custId, receiverInfo.custId) && Intrinsics.areEqual(this.cmId, receiverInfo.cmId) && Intrinsics.areEqual(this.vpa, receiverInfo.vpa) && Intrinsics.areEqual(this.primaryBankDetail, receiverInfo.primaryBankDetail) && Intrinsics.areEqual(this.type, receiverInfo.type) && Intrinsics.areEqual(this.displayNameOnChat, receiverInfo.displayNameOnChat) && Intrinsics.areEqual(this.userType, receiverInfo.userType) && Intrinsics.areEqual(this.contactName, receiverInfo.contactName) && Intrinsics.areEqual(this.receiverMaxLimit, receiverInfo.receiverMaxLimit) && Intrinsics.areEqual(this.receiverLimitBreachMsg, receiverInfo.receiverLimitBreachMsg) && Intrinsics.areEqual(this.isUnverifiedPopup, receiverInfo.isUnverifiedPopup) && Intrinsics.areEqual(this.channelId, receiverInfo.channelId) && Intrinsics.areEqual(this.merchantId, receiverInfo.merchantId) && Intrinsics.areEqual(this.verifiedTag, receiverInfo.verifiedTag);
    }

    public final String getAccountIfsc() {
        return this.accountIfsc;
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final String getCustId() {
        return this.custId;
    }

    public final String getDisplayNameOnChat() {
        return this.displayNameOnChat;
    }

    public final String getKycState() {
        return this.kycState;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPicture() {
        return this.picture;
    }

    public final String getPrimaryBankDetail() {
        return this.primaryBankDetail;
    }

    public final String getReceiverLimitBreachMsg() {
        return this.receiverLimitBreachMsg;
    }

    public final String getReceiverMaxLimit() {
        return this.receiverMaxLimit;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserType() {
        return this.userType;
    }

    public final Boolean getVerifiedTag() {
        return this.verifiedTag;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.picture;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.kycState;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accountNumber;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accountIfsc;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.custId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cmId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vpa;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.primaryBankDetail;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.type;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.displayNameOnChat;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.userType;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.contactName;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.receiverMaxLimit;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.receiverLimitBreachMsg;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool = this.isUnverifiedPopup;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str17 = this.channelId;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.merchantId;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool2 = this.verifiedTag;
        return iHashCode19 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isUnverifiedPopup() {
        return this.isUnverifiedPopup;
    }

    public final void setAccountIfsc(String str) {
        this.accountIfsc = str;
    }

    public final void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setContactName(String str) {
        this.contactName = str;
    }

    public final void setCustId(String str) {
        this.custId = str;
    }

    public final void setDisplayNameOnChat(String str) {
        this.displayNameOnChat = str;
    }

    public final void setKycState(String str) {
        this.kycState = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setPicture(String str) {
        this.picture = str;
    }

    public final void setPrimaryBankDetail(String str) {
        this.primaryBankDetail = str;
    }

    public final void setReceiverLimitBreachMsg(String str) {
        this.receiverLimitBreachMsg = str;
    }

    public final void setReceiverMaxLimit(String str) {
        this.receiverMaxLimit = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUnverifiedPopup(Boolean bool) {
        this.isUnverifiedPopup = bool;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public final void setVerifiedTag(Boolean bool) {
        this.verifiedTag = bool;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "ReceiverInfo(name=" + this.name + ", picture=" + this.picture + ", phoneNumber=" + this.phoneNumber + ", kycState=" + this.kycState + ", accountNumber=" + this.accountNumber + ", accountIfsc=" + this.accountIfsc + ", custId=" + this.custId + ", cmId=" + this.cmId + ", vpa=" + this.vpa + ", primaryBankDetail=" + this.primaryBankDetail + ", type=" + this.type + ", displayNameOnChat=" + this.displayNameOnChat + ", userType=" + this.userType + ", contactName=" + this.contactName + ", receiverMaxLimit=" + this.receiverMaxLimit + ", receiverLimitBreachMsg=" + this.receiverLimitBreachMsg + ", isUnverifiedPopup=" + this.isUnverifiedPopup + ", channelId=" + this.channelId + ", merchantId=" + this.merchantId + ", verifiedTag=" + this.verifiedTag + ")";
    }

    public /* synthetic */ ReceiverInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, String str17, String str18, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str16, (i10 & 65536) != 0 ? Boolean.FALSE : bool, (i10 & 131072) != 0 ? null : str17, (i10 & 262144) != 0 ? null : str18, (i10 & 524288) != 0 ? Boolean.FALSE : bool2);
    }

    public ReceiverInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, String str17, String str18, Boolean bool2) {
        this.name = str;
        this.picture = str2;
        this.phoneNumber = str3;
        this.kycState = str4;
        this.accountNumber = str5;
        this.accountIfsc = str6;
        this.custId = str7;
        this.cmId = str8;
        this.vpa = str9;
        this.primaryBankDetail = str10;
        this.type = str11;
        this.displayNameOnChat = str12;
        this.userType = str13;
        this.contactName = str14;
        this.receiverMaxLimit = str15;
        this.receiverLimitBreachMsg = str16;
        this.isUnverifiedPopup = bool;
        this.channelId = str17;
        this.merchantId = str18;
        this.verifiedTag = bool2;
    }
}
