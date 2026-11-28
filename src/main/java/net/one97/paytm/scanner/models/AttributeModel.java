package net.one97.paytm.scanner.models;

import kotlin.Metadata;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/scanner/models/AttributeModel;", "", "homePageItem", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "isDeviceIdValidateOnly", "", "isH5", "isScanOnly", ScanNPayPaymentsConstants.DISMISS_KEYBOARD_ON_PAY, "isAutoFlashTxn", "upiInternationRegex", "", "<init>", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;ZZZZZLjava/lang/String;)V", "getHomePageItem", "()Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "()Z", "getDismissKeyboardOnPay", "getUpiInternationRegex", "()Ljava/lang/String;", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttributeModel {
    private final boolean dismissKeyboardOnPay;
    private final CJRHomePageItem homePageItem;
    private final boolean isAutoFlashTxn;
    private final boolean isDeviceIdValidateOnly;
    private final boolean isH5;
    private final boolean isScanOnly;
    private final String upiInternationRegex;

    public AttributeModel(CJRHomePageItem cJRHomePageItem, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str) {
        this.homePageItem = cJRHomePageItem;
        this.isDeviceIdValidateOnly = z10;
        this.isH5 = z11;
        this.isScanOnly = z12;
        this.dismissKeyboardOnPay = z13;
        this.isAutoFlashTxn = z14;
        this.upiInternationRegex = str;
    }

    public final boolean getDismissKeyboardOnPay() {
        return this.dismissKeyboardOnPay;
    }

    public final CJRHomePageItem getHomePageItem() {
        return this.homePageItem;
    }

    public final String getUpiInternationRegex() {
        return this.upiInternationRegex;
    }

    /* JADX INFO: renamed from: isAutoFlashTxn, reason: from getter */
    public final boolean getIsAutoFlashTxn() {
        return this.isAutoFlashTxn;
    }

    /* JADX INFO: renamed from: isDeviceIdValidateOnly, reason: from getter */
    public final boolean getIsDeviceIdValidateOnly() {
        return this.isDeviceIdValidateOnly;
    }

    /* JADX INFO: renamed from: isH5, reason: from getter */
    public final boolean getIsH5() {
        return this.isH5;
    }

    /* JADX INFO: renamed from: isScanOnly, reason: from getter */
    public final boolean getIsScanOnly() {
        return this.isScanOnly;
    }
}
