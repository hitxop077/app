package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u0013\u0010%\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u0013\u0010'\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0013\u0010)\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010¨\u0006="}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DisplayFields;", "Ljava/io/Serializable;", "amount", "", "descriptionText", "descriptionTextRegional", "headerText", "headerTextRegional", "orderId", Constants.EVENTS_BANK_NAME, "bankNameRegional", "bankLogo", "otpLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "setAmount", "(Ljava/lang/String;)V", "getDescriptionText", "setDescriptionText", "getDescriptionTextRegional", "setDescriptionTextRegional", "getHeaderText", "setHeaderText", "getHeaderTextRegional", "setHeaderTextRegional", "getOrderId", "setOrderId", "getBankName", "setBankName", "getBankNameRegional", "setBankNameRegional", "getBankLogo", "setBankLogo", "getOtpLength", "setOtpLength", "bankNameRegionalSafe", "getBankNameRegionalSafe", "headerTextRegionalSafe", "getHeaderTextRegionalSafe", "descriptionTextRegionalSafe", "getDescriptionTextRegionalSafe", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DisplayFields implements Serializable {
    public static final int $stable = 8;
    private String amount;
    private String bankLogo;
    private String bankName;
    private String bankNameRegional;
    private String descriptionText;
    private String descriptionTextRegional;
    private String headerText;
    private String headerTextRegional;
    private String orderId;
    private String otpLength;

    public DisplayFields(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.amount = str;
        this.descriptionText = str2;
        this.descriptionTextRegional = str3;
        this.headerText = str4;
        this.headerTextRegional = str5;
        this.orderId = str6;
        this.bankName = str7;
        this.bankNameRegional = str8;
        this.bankLogo = str9;
        this.otpLength = str10;
    }

    public static /* synthetic */ DisplayFields copy$default(DisplayFields displayFields, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = displayFields.amount;
        }
        if ((i10 & 2) != 0) {
            str2 = displayFields.descriptionText;
        }
        if ((i10 & 4) != 0) {
            str3 = displayFields.descriptionTextRegional;
        }
        if ((i10 & 8) != 0) {
            str4 = displayFields.headerText;
        }
        if ((i10 & 16) != 0) {
            str5 = displayFields.headerTextRegional;
        }
        if ((i10 & 32) != 0) {
            str6 = displayFields.orderId;
        }
        if ((i10 & 64) != 0) {
            str7 = displayFields.bankName;
        }
        if ((i10 & 128) != 0) {
            str8 = displayFields.bankNameRegional;
        }
        if ((i10 & 256) != 0) {
            str9 = displayFields.bankLogo;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = displayFields.otpLength;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return displayFields.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOtpLength() {
        return this.otpLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionTextRegional() {
        return this.descriptionTextRegional;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeaderTextRegional() {
        return this.headerTextRegional;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBankNameRegional() {
        return this.bankNameRegional;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBankLogo() {
        return this.bankLogo;
    }

    public final DisplayFields copy(String amount, String descriptionText, String descriptionTextRegional, String headerText, String headerTextRegional, String orderId, String bankName, String bankNameRegional, String bankLogo, String otpLength) {
        return new DisplayFields(amount, descriptionText, descriptionTextRegional, headerText, headerTextRegional, orderId, bankName, bankNameRegional, bankLogo, otpLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayFields)) {
            return false;
        }
        DisplayFields displayFields = (DisplayFields) other;
        return Intrinsics.areEqual(this.amount, displayFields.amount) && Intrinsics.areEqual(this.descriptionText, displayFields.descriptionText) && Intrinsics.areEqual(this.descriptionTextRegional, displayFields.descriptionTextRegional) && Intrinsics.areEqual(this.headerText, displayFields.headerText) && Intrinsics.areEqual(this.headerTextRegional, displayFields.headerTextRegional) && Intrinsics.areEqual(this.orderId, displayFields.orderId) && Intrinsics.areEqual(this.bankName, displayFields.bankName) && Intrinsics.areEqual(this.bankNameRegional, displayFields.bankNameRegional) && Intrinsics.areEqual(this.bankLogo, displayFields.bankLogo) && Intrinsics.areEqual(this.otpLength, displayFields.otpLength);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBankLogo() {
        return this.bankLogo;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBankNameRegional() {
        return this.bankNameRegional;
    }

    public final String getBankNameRegionalSafe() {
        String str = this.bankNameRegional;
        return (str == null || str.length() == 0) ? this.bankName : this.bankNameRegional;
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getDescriptionTextRegional() {
        return this.descriptionTextRegional;
    }

    public final String getDescriptionTextRegionalSafe() {
        String str = this.descriptionTextRegional;
        return (str == null || str.length() == 0) ? this.descriptionText : this.descriptionTextRegional;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getHeaderTextRegional() {
        return this.headerTextRegional;
    }

    public final String getHeaderTextRegionalSafe() {
        String str = this.headerTextRegional;
        return (str == null || str.length() == 0) ? this.headerText : this.headerTextRegional;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getOtpLength() {
        return this.otpLength;
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descriptionTextRegional;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headerText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.headerTextRegional;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.orderId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bankName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bankNameRegional;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bankLogo;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.otpLength;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setBankLogo(String str) {
        this.bankLogo = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setBankNameRegional(String str) {
        this.bankNameRegional = str;
    }

    public final void setDescriptionText(String str) {
        this.descriptionText = str;
    }

    public final void setDescriptionTextRegional(String str) {
        this.descriptionTextRegional = str;
    }

    public final void setHeaderText(String str) {
        this.headerText = str;
    }

    public final void setHeaderTextRegional(String str) {
        this.headerTextRegional = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setOtpLength(String str) {
        this.otpLength = str;
    }

    public String toString() {
        return "DisplayFields(amount=" + this.amount + ", descriptionText=" + this.descriptionText + ", descriptionTextRegional=" + this.descriptionTextRegional + ", headerText=" + this.headerText + ", headerTextRegional=" + this.headerTextRegional + ", orderId=" + this.orderId + ", bankName=" + this.bankName + ", bankNameRegional=" + this.bankNameRegional + ", bankLogo=" + this.bankLogo + ", otpLength=" + this.otpLength + ")";
    }
}
