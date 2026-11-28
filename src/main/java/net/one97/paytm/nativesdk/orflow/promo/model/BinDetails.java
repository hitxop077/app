package net.one97.paytm.nativesdk.orflow.promo.model;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b4\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0012\"\u0004\b)\u0010\u0014¨\u0006>"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/BinDetails;", "Ljava/io/Serializable;", "bin", "", "issuingBank", "issuingBankCode", "paymentMode", "channelName", "channelCode", "cnMin", "cnMax", "cvvR", "cvvL", "expR", "isActive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBin", "()Ljava/lang/String;", "setBin", "(Ljava/lang/String;)V", "getIssuingBank", "setIssuingBank", "getIssuingBankCode", "setIssuingBankCode", "getPaymentMode", "setPaymentMode", "getChannelName", "setChannelName", "getChannelCode", "setChannelCode", "getCnMin", "setCnMin", "getCnMax", "setCnMax", "getCvvR", "setCvvR", "getCvvL", "setCvvL", "getExpR", "setExpR", "setActive", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BinDetails implements Serializable {
    public static final int $stable = 8;
    private String bin;
    private String channelCode;
    private String channelName;
    private String cnMax;
    private String cnMin;
    private String cvvL;
    private String cvvR;
    private String expR;
    private String isActive;
    private String issuingBank;
    private String issuingBankCode;
    private String paymentMode;

    public BinDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ BinDetails copy$default(BinDetails binDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = binDetails.bin;
        }
        if ((i10 & 2) != 0) {
            str2 = binDetails.issuingBank;
        }
        if ((i10 & 4) != 0) {
            str3 = binDetails.issuingBankCode;
        }
        if ((i10 & 8) != 0) {
            str4 = binDetails.paymentMode;
        }
        if ((i10 & 16) != 0) {
            str5 = binDetails.channelName;
        }
        if ((i10 & 32) != 0) {
            str6 = binDetails.channelCode;
        }
        if ((i10 & 64) != 0) {
            str7 = binDetails.cnMin;
        }
        if ((i10 & 128) != 0) {
            str8 = binDetails.cnMax;
        }
        if ((i10 & 256) != 0) {
            str9 = binDetails.cvvR;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = binDetails.cvvL;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str11 = binDetails.expR;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str12 = binDetails.isActive;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return binDetails.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCvvL() {
        return this.cvvL;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExpR() {
        return this.expR;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIssuingBank() {
        return this.issuingBank;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIssuingBankCode() {
        return this.issuingBankCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCnMin() {
        return this.cnMin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCnMax() {
        return this.cnMax;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCvvR() {
        return this.cvvR;
    }

    public final BinDetails copy(String bin, String issuingBank, String issuingBankCode, String paymentMode, String channelName, String channelCode, String cnMin, String cnMax, String cvvR, String cvvL, String expR, String isActive) {
        return new BinDetails(bin, issuingBank, issuingBankCode, paymentMode, channelName, channelCode, cnMin, cnMax, cvvR, cvvL, expR, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BinDetails)) {
            return false;
        }
        BinDetails binDetails = (BinDetails) other;
        return Intrinsics.areEqual(this.bin, binDetails.bin) && Intrinsics.areEqual(this.issuingBank, binDetails.issuingBank) && Intrinsics.areEqual(this.issuingBankCode, binDetails.issuingBankCode) && Intrinsics.areEqual(this.paymentMode, binDetails.paymentMode) && Intrinsics.areEqual(this.channelName, binDetails.channelName) && Intrinsics.areEqual(this.channelCode, binDetails.channelCode) && Intrinsics.areEqual(this.cnMin, binDetails.cnMin) && Intrinsics.areEqual(this.cnMax, binDetails.cnMax) && Intrinsics.areEqual(this.cvvR, binDetails.cvvR) && Intrinsics.areEqual(this.cvvL, binDetails.cvvL) && Intrinsics.areEqual(this.expR, binDetails.expR) && Intrinsics.areEqual(this.isActive, binDetails.isActive);
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getCnMax() {
        return this.cnMax;
    }

    public final String getCnMin() {
        return this.cnMin;
    }

    public final String getCvvL() {
        return this.cvvL;
    }

    public final String getCvvR() {
        return this.cvvR;
    }

    public final String getExpR() {
        return this.expR;
    }

    public final String getIssuingBank() {
        return this.issuingBank;
    }

    public final String getIssuingBankCode() {
        return this.issuingBankCode;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public int hashCode() {
        String str = this.bin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.issuingBank;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.issuingBankCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentMode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.channelName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.channelCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cnMin;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cnMax;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cvvR;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.cvvL;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.expR;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.isActive;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String isActive() {
        return this.isActive;
    }

    public final void setActive(String str) {
        this.isActive = str;
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setChannelCode(String str) {
        this.channelCode = str;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setCnMax(String str) {
        this.cnMax = str;
    }

    public final void setCnMin(String str) {
        this.cnMin = str;
    }

    public final void setCvvL(String str) {
        this.cvvL = str;
    }

    public final void setCvvR(String str) {
        this.cvvR = str;
    }

    public final void setExpR(String str) {
        this.expR = str;
    }

    public final void setIssuingBank(String str) {
        this.issuingBank = str;
    }

    public final void setIssuingBankCode(String str) {
        this.issuingBankCode = str;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public String toString() {
        return "BinDetails(bin=" + this.bin + ", issuingBank=" + this.issuingBank + ", issuingBankCode=" + this.issuingBankCode + ", paymentMode=" + this.paymentMode + ", channelName=" + this.channelName + ", channelCode=" + this.channelCode + ", cnMin=" + this.cnMin + ", cnMax=" + this.cnMax + ", cvvR=" + this.cvvR + ", cvvL=" + this.cvvL + ", expR=" + this.expR + ", isActive=" + this.isActive + ")";
    }

    public BinDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.bin = str;
        this.issuingBank = str2;
        this.issuingBankCode = str3;
        this.paymentMode = str4;
        this.channelName = str5;
        this.channelCode = str6;
        this.cnMin = str7;
        this.cnMax = str8;
        this.cvvR = str9;
        this.cvvL = str10;
        this.expR = str11;
        this.isActive = str12;
    }

    public /* synthetic */ BinDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12);
    }
}
