package net.one97.paytm.nativesdk.common.view.proceedButton;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b&\b\u0007\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0013R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0013R\u001e\u0010%\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u001e¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;", "", "isDisabled", "", "bottomText", "", "proceedButtonText", "convFee", "", "instantDiscount", "platformFee", "showBioAuthUI", "<init>", "(ZLjava/lang/String;Ljava/lang/String;DDDLjava/lang/Boolean;)V", "()Z", "getBottomText", "()Ljava/lang/String;", "getProceedButtonText", "setProceedButtonText", "(Ljava/lang/String;)V", "getConvFee", "()D", "getInstantDiscount", "getPlatformFee", "getShowBioAuthUI", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "enableLockDrawable", "getEnableLockDrawable", "setEnableLockDrawable", "(Z)V", SDKConstants.KEY_BANK_CODE, "getBankCode", "setBankCode", ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "getPaymentType", "setPaymentType", "emiAmount", "getEmiAmount", "()Ljava/lang/Double;", "setEmiAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "walletReactivate", "getWalletReactivate", "setWalletReactivate", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProceedButtonState {
    public static final int $stable = 8;
    private String bankCode;
    private final String bottomText;
    private final double convFee;
    private Double emiAmount;
    private boolean enableLockDrawable;
    private final double instantDiscount;
    private final boolean isDisabled;
    private String paymentType;
    private final double platformFee;
    private String proceedButtonText;
    private final Boolean showBioAuthUI;
    private boolean walletReactivate;

    public ProceedButtonState() {
        this(false, null, null, 0.0d, 0.0d, 0.0d, null, 127, null);
    }

    public final String getBankCode() {
        return this.bankCode;
    }

    public final String getBottomText() {
        return this.bottomText;
    }

    public final double getConvFee() {
        return this.convFee;
    }

    public final Double getEmiAmount() {
        return this.emiAmount;
    }

    public final boolean getEnableLockDrawable() {
        return this.enableLockDrawable;
    }

    public final double getInstantDiscount() {
        return this.instantDiscount;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final double getPlatformFee() {
        return this.platformFee;
    }

    public final String getProceedButtonText() {
        return this.proceedButtonText;
    }

    public final Boolean getShowBioAuthUI() {
        return this.showBioAuthUI;
    }

    public final boolean getWalletReactivate() {
        return this.walletReactivate;
    }

    /* JADX INFO: renamed from: isDisabled, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    public final void setBankCode(String str) {
        this.bankCode = str;
    }

    public final void setEmiAmount(Double d10) {
        this.emiAmount = d10;
    }

    public final void setEnableLockDrawable(boolean z10) {
        this.enableLockDrawable = z10;
    }

    public final void setPaymentType(String str) {
        this.paymentType = str;
    }

    public final void setProceedButtonText(String str) {
        this.proceedButtonText = str;
    }

    public final void setWalletReactivate(boolean z10) {
        this.walletReactivate = z10;
    }

    public ProceedButtonState(boolean z10) {
        this(z10, null, null, 0.0d, 0.0d, 0.0d, null, 126, null);
    }

    public ProceedButtonState(boolean z10, String str) {
        this(z10, str, null, 0.0d, 0.0d, 0.0d, null, 124, null);
    }

    public ProceedButtonState(boolean z10, String str, String str2) {
        this(z10, str, str2, 0.0d, 0.0d, 0.0d, null, 120, null);
    }

    public ProceedButtonState(boolean z10, String str, String str2, double d10) {
        this(z10, str, str2, d10, 0.0d, 0.0d, null, 112, null);
    }

    public ProceedButtonState(boolean z10, String str, String str2, double d10, double d11) {
        this(z10, str, str2, d10, d11, 0.0d, null, 96, null);
    }

    public ProceedButtonState(boolean z10, String str, String str2, double d10, double d11, double d12) {
        this(z10, str, str2, d10, d11, d12, null, 64, null);
    }

    public ProceedButtonState(boolean z10, String str, String str2, double d10, double d11, double d12, Boolean bool) {
        this.isDisabled = z10;
        this.bottomText = str;
        this.proceedButtonText = str2;
        this.convFee = d10;
        this.instantDiscount = d11;
        this.platformFee = d12;
        this.showBioAuthUI = bool;
    }

    public /* synthetic */ ProceedButtonState(boolean z10, String str, String str2, double d10, double d11, double d12, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? 0.0d : d10, (i10 & 16) != 0 ? 0.0d : d11, (i10 & 32) != 0 ? 0.0d : d12, (i10 & 64) != 0 ? null : bool);
    }
}
