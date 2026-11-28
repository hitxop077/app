package net.one97.paytm.recharge.model.automatic;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lnet/one97/paytm/recharge/model/automatic/AutomaticProductInfo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SDKConstants.CARD_NUMBER, "", SFMiYa.AUTOMATIC_SAVED_CARD_ID, "bankLogo", "maskedAccountNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardNumber", "()Ljava/lang/String;", "setCardNumber", "(Ljava/lang/String;)V", "getSavedCardId", "setSavedCardId", "getBankLogo", "setBankLogo", "getMaskedAccountNumber", "setMaskedAccountNumber", "getFirstFourDigits", "getLastFourDigits", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AutomaticProductInfo implements IJRDataModel {

    @SerializedName("bank_logo")
    private String bankLogo;

    @SerializedName("card_number")
    private String cardNumber;

    @SerializedName("masked_account_no")
    private String maskedAccountNumber;

    @SerializedName("saved_card_id")
    private String savedCardId;

    public AutomaticProductInfo(String cardNumber, String savedCardId, String bankLogo, String maskedAccountNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(savedCardId, "savedCardId");
        Intrinsics.checkNotNullParameter(bankLogo, "bankLogo");
        Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
        this.cardNumber = cardNumber;
        this.savedCardId = savedCardId;
        this.bankLogo = bankLogo;
        this.maskedAccountNumber = maskedAccountNumber;
    }

    public static /* synthetic */ AutomaticProductInfo copy$default(AutomaticProductInfo automaticProductInfo, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = automaticProductInfo.cardNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = automaticProductInfo.savedCardId;
        }
        if ((i10 & 4) != 0) {
            str3 = automaticProductInfo.bankLogo;
        }
        if ((i10 & 8) != 0) {
            str4 = automaticProductInfo.maskedAccountNumber;
        }
        return automaticProductInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSavedCardId() {
        return this.savedCardId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankLogo() {
        return this.bankLogo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final AutomaticProductInfo copy(String cardNumber, String savedCardId, String bankLogo, String maskedAccountNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(savedCardId, "savedCardId");
        Intrinsics.checkNotNullParameter(bankLogo, "bankLogo");
        Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
        return new AutomaticProductInfo(cardNumber, savedCardId, bankLogo, maskedAccountNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticProductInfo)) {
            return false;
        }
        AutomaticProductInfo automaticProductInfo = (AutomaticProductInfo) other;
        return Intrinsics.areEqual(this.cardNumber, automaticProductInfo.cardNumber) && Intrinsics.areEqual(this.savedCardId, automaticProductInfo.savedCardId) && Intrinsics.areEqual(this.bankLogo, automaticProductInfo.bankLogo) && Intrinsics.areEqual(this.maskedAccountNumber, automaticProductInfo.maskedAccountNumber);
    }

    public final String getBankLogo() {
        return this.bankLogo;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final String getFirstFourDigits() {
        if (TextUtils.isEmpty(this.cardNumber)) {
            return "";
        }
        String strReplace$default = StringsKt.replace$default(this.cardNumber, " ", "", false, 4, (Object) null);
        if (strReplace$default.length() <= 3) {
            return "";
        }
        String strSubstring = strReplace$default.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getLastFourDigits() {
        if (TextUtils.isEmpty(this.cardNumber)) {
            return "";
        }
        String strReplace$default = StringsKt.replace$default(this.cardNumber, " ", "", false, 4, (Object) null);
        if (strReplace$default.length() <= 3) {
            return "";
        }
        String strSubstring = strReplace$default.substring(strReplace$default.length() - 4, strReplace$default.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getSavedCardId() {
        return this.savedCardId;
    }

    public int hashCode() {
        return (((((this.cardNumber.hashCode() * 31) + this.savedCardId.hashCode()) * 31) + this.bankLogo.hashCode()) * 31) + this.maskedAccountNumber.hashCode();
    }

    public final void setBankLogo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bankLogo = str;
    }

    public final void setCardNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardNumber = str;
    }

    public final void setMaskedAccountNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maskedAccountNumber = str;
    }

    public final void setSavedCardId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.savedCardId = str;
    }

    public String toString() {
        return "AutomaticProductInfo(cardNumber=" + this.cardNumber + ", savedCardId=" + this.savedCardId + ", bankLogo=" + this.bankLogo + ", maskedAccountNumber=" + this.maskedAccountNumber + ")";
    }
}
