package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.MerchantInfo;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.U080F, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0094\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010*\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010-R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b0\u0010\u0013\"\u0004\b1\u0010-R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010*\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u0010-R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010*\u001a\u0004\b4\u0010\u0013\"\u0004\b5\u0010-R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010*\u001a\u0004\b6\u0010\u0013\"\u0004\b7\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b8\u0010\u0013\"\u0004\b9\u0010-R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b:\u0010\u0013\"\u0004\b;\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010*\u001a\u0004\b<\u0010\u0013\"\u0004\b=\u0010-R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010AR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010B\u001a\u0004\b\u000f\u0010\u001f\"\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/U080F;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "name", "custId", "vpa", Constants.EVENTS_BANK_NAME, "phoneNumber", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "accountNo", "ifsc", "refId", "Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;", "merchantInfo", "", "isInviteUser", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;", "component11", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;Ljava/lang/Boolean;)Lnet/one97/paytm/upi/transaction/common/models/U080F;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getCustId", "setCustId", "getVpa", "setVpa", "getBankName", "setBankName", "getPhoneNumber", "setPhoneNumber", "getImageUrl", "setImageUrl", "getAccountNo", "setAccountNo", "getIfsc", "setIfsc", "getRefId", "setRefId", "Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;", "getMerchantInfo", "setMerchantInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;)V", "Ljava/lang/Boolean;", "setInviteUser", "(Ljava/lang/Boolean;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginReceiversDetail extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("accountNo")
    private String accountNo;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("custId")
    private String custId;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("isInviteUser")
    private Boolean isInviteUser;

    @SerializedName("merchantInfo")
    private MerchantInfo merchantInfo;

    @SerializedName("name")
    private String name;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName("refId")
    private String refId;

    @SerializedName("vpa")
    private String vpa;

    public UpiPluginReceiversDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ UpiPluginReceiversDetail copy$default(UpiPluginReceiversDetail upiPluginReceiversDetail, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, MerchantInfo merchantInfo, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginReceiversDetail.name;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginReceiversDetail.custId;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginReceiversDetail.vpa;
        }
        if ((i10 & 8) != 0) {
            str4 = upiPluginReceiversDetail.bankName;
        }
        if ((i10 & 16) != 0) {
            str5 = upiPluginReceiversDetail.phoneNumber;
        }
        if ((i10 & 32) != 0) {
            str6 = upiPluginReceiversDetail.imageUrl;
        }
        if ((i10 & 64) != 0) {
            str7 = upiPluginReceiversDetail.accountNo;
        }
        if ((i10 & 128) != 0) {
            str8 = upiPluginReceiversDetail.ifsc;
        }
        if ((i10 & 256) != 0) {
            str9 = upiPluginReceiversDetail.refId;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            merchantInfo = upiPluginReceiversDetail.merchantInfo;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool = upiPluginReceiversDetail.isInviteUser;
        }
        MerchantInfo merchantInfo2 = merchantInfo;
        Boolean bool2 = bool;
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return upiPluginReceiversDetail.copy(str, str2, str15, str4, str14, str12, str13, str10, str11, merchantInfo2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsInviteUser() {
        return this.isInviteUser;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustId() {
        return this.custId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAccountNo() {
        return this.accountNo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    public final UpiPluginReceiversDetail copy(String name, String custId, String vpa, String bankName, String phoneNumber, String imageUrl, String accountNo, String ifsc, String refId, MerchantInfo merchantInfo, Boolean isInviteUser) {
        return new UpiPluginReceiversDetail(name, custId, vpa, bankName, phoneNumber, imageUrl, accountNo, ifsc, refId, merchantInfo, isInviteUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginReceiversDetail)) {
            return false;
        }
        UpiPluginReceiversDetail upiPluginReceiversDetail = (UpiPluginReceiversDetail) other;
        return Intrinsics.areEqual(this.name, upiPluginReceiversDetail.name) && Intrinsics.areEqual(this.custId, upiPluginReceiversDetail.custId) && Intrinsics.areEqual(this.vpa, upiPluginReceiversDetail.vpa) && Intrinsics.areEqual(this.bankName, upiPluginReceiversDetail.bankName) && Intrinsics.areEqual(this.phoneNumber, upiPluginReceiversDetail.phoneNumber) && Intrinsics.areEqual(this.imageUrl, upiPluginReceiversDetail.imageUrl) && Intrinsics.areEqual(this.accountNo, upiPluginReceiversDetail.accountNo) && Intrinsics.areEqual(this.ifsc, upiPluginReceiversDetail.ifsc) && Intrinsics.areEqual(this.refId, upiPluginReceiversDetail.refId) && Intrinsics.areEqual(this.merchantInfo, upiPluginReceiversDetail.merchantInfo) && Intrinsics.areEqual(this.isInviteUser, upiPluginReceiversDetail.isInviteUser);
    }

    public final String getAccountNo() {
        return this.accountNo;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getCustId() {
        return this.custId;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.custId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vpa;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bankName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phoneNumber;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accountNo;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ifsc;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.refId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        MerchantInfo merchantInfo = this.merchantInfo;
        int iHashCode10 = (iHashCode9 + (merchantInfo == null ? 0 : merchantInfo.hashCode())) * 31;
        Boolean bool = this.isInviteUser;
        return iHashCode10 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isInviteUser() {
        return this.isInviteUser;
    }

    public final void setAccountNo(String str) {
        this.accountNo = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCustId(String str) {
        this.custId = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInviteUser(Boolean bool) {
        this.isInviteUser = bool;
    }

    public final void setMerchantInfo(MerchantInfo merchantInfo) {
        this.merchantInfo = merchantInfo;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setRefId(String str) {
        this.refId = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "UpiPluginReceiversDetail(name=" + this.name + ", custId=" + this.custId + ", vpa=" + this.vpa + ", bankName=" + this.bankName + ", phoneNumber=" + this.phoneNumber + ", imageUrl=" + this.imageUrl + ", accountNo=" + this.accountNo + ", ifsc=" + this.ifsc + ", refId=" + this.refId + ", merchantInfo=" + this.merchantInfo + ", isInviteUser=" + this.isInviteUser + ")";
    }

    public /* synthetic */ UpiPluginReceiversDetail(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, MerchantInfo merchantInfo, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : merchantInfo, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.FALSE : bool);
    }

    public UpiPluginReceiversDetail(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, MerchantInfo merchantInfo, Boolean bool) {
        this.name = str;
        this.custId = str2;
        this.vpa = str3;
        this.bankName = str4;
        this.phoneNumber = str5;
        this.imageUrl = str6;
        this.accountNo = str7;
        this.ifsc = str8;
        this.refId = str9;
        this.merchantInfo = merchantInfo;
        this.isInviteUser = bool;
    }
}
