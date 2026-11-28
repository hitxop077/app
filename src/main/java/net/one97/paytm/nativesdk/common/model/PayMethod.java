package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PayMethod;", "", "consentText", "", "convertToAddNPayCheckBox", "", "convertToAddNPayDefaultValue", "payChannelOption", SDKConstants.PAY_METHOD, "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getConsentText", "()Ljava/lang/String;", "getConvertToAddNPayCheckBox", "()Z", "getConvertToAddNPayDefaultValue", "getPayChannelOption", "getPayMethod", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayMethod {
    public static final int $stable = 0;
    private final String consentText;
    private final boolean convertToAddNPayCheckBox;
    private final boolean convertToAddNPayDefaultValue;
    private final String payChannelOption;
    private final String payMethod;

    public PayMethod(String consentText, boolean z10, boolean z11, String payChannelOption, String payMethod) {
        Intrinsics.checkNotNullParameter(consentText, "consentText");
        Intrinsics.checkNotNullParameter(payChannelOption, "payChannelOption");
        Intrinsics.checkNotNullParameter(payMethod, "payMethod");
        this.consentText = consentText;
        this.convertToAddNPayCheckBox = z10;
        this.convertToAddNPayDefaultValue = z11;
        this.payChannelOption = payChannelOption;
        this.payMethod = payMethod;
    }

    public static /* synthetic */ PayMethod copy$default(PayMethod payMethod, String str, boolean z10, boolean z11, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = payMethod.consentText;
        }
        if ((i10 & 2) != 0) {
            z10 = payMethod.convertToAddNPayCheckBox;
        }
        if ((i10 & 4) != 0) {
            z11 = payMethod.convertToAddNPayDefaultValue;
        }
        if ((i10 & 8) != 0) {
            str2 = payMethod.payChannelOption;
        }
        if ((i10 & 16) != 0) {
            str3 = payMethod.payMethod;
        }
        String str4 = str3;
        boolean z12 = z11;
        return payMethod.copy(str, z10, z12, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConsentText() {
        return this.consentText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConvertToAddNPayCheckBox() {
        return this.convertToAddNPayCheckBox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getConvertToAddNPayDefaultValue() {
        return this.convertToAddNPayDefaultValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayChannelOption() {
        return this.payChannelOption;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayMethod() {
        return this.payMethod;
    }

    public final PayMethod copy(String consentText, boolean convertToAddNPayCheckBox, boolean convertToAddNPayDefaultValue, String payChannelOption, String payMethod) {
        Intrinsics.checkNotNullParameter(consentText, "consentText");
        Intrinsics.checkNotNullParameter(payChannelOption, "payChannelOption");
        Intrinsics.checkNotNullParameter(payMethod, "payMethod");
        return new PayMethod(consentText, convertToAddNPayCheckBox, convertToAddNPayDefaultValue, payChannelOption, payMethod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayMethod)) {
            return false;
        }
        PayMethod payMethod = (PayMethod) other;
        return Intrinsics.areEqual(this.consentText, payMethod.consentText) && this.convertToAddNPayCheckBox == payMethod.convertToAddNPayCheckBox && this.convertToAddNPayDefaultValue == payMethod.convertToAddNPayDefaultValue && Intrinsics.areEqual(this.payChannelOption, payMethod.payChannelOption) && Intrinsics.areEqual(this.payMethod, payMethod.payMethod);
    }

    public final String getConsentText() {
        return this.consentText;
    }

    public final boolean getConvertToAddNPayCheckBox() {
        return this.convertToAddNPayCheckBox;
    }

    public final boolean getConvertToAddNPayDefaultValue() {
        return this.convertToAddNPayDefaultValue;
    }

    public final String getPayChannelOption() {
        return this.payChannelOption;
    }

    public final String getPayMethod() {
        return this.payMethod;
    }

    public int hashCode() {
        return (((((((this.consentText.hashCode() * 31) + Boolean.hashCode(this.convertToAddNPayCheckBox)) * 31) + Boolean.hashCode(this.convertToAddNPayDefaultValue)) * 31) + this.payChannelOption.hashCode()) * 31) + this.payMethod.hashCode();
    }

    public String toString() {
        return "PayMethod(consentText=" + this.consentText + ", convertToAddNPayCheckBox=" + this.convertToAddNPayCheckBox + ", convertToAddNPayDefaultValue=" + this.convertToAddNPayDefaultValue + ", payChannelOption=" + this.payChannelOption + ", payMethod=" + this.payMethod + ")";
    }
}
