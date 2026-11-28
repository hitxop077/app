package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u0002Bo\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001cR\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001c¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/MerchantDetailsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "merchantVpa", "", "mcc", "merchantName", "merchantLogo", "merchantDisplayName", "merchantBankName", "isAppInvokeAllowed", "", "autoAppInvokeAllowed", "verifiedMerchant", "isOnus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "getMerchantVpa", "()Ljava/lang/String;", "setMerchantVpa", "(Ljava/lang/String;)V", "getMcc", "setMcc", "getMerchantName", "setMerchantName", "getMerchantLogo", "getMerchantDisplayName", "getMerchantBankName", "()Z", "getAutoAppInvokeAllowed", "getVerifiedMerchant", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantDetailsV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("autoAppInvokeAllowed")
    private final boolean autoAppInvokeAllowed;

    @SerializedName("isAppInvokeAllowed")
    private final boolean isAppInvokeAllowed;

    @SerializedName("isOnus")
    private final boolean isOnus;

    @SerializedName("mcc")
    private String mcc;

    @SerializedName("merchantBankName")
    private final String merchantBankName;

    @SerializedName("merchantDisplayName")
    private final String merchantDisplayName;

    @SerializedName("merchantLogo")
    private final String merchantLogo;

    @SerializedName("merchantName")
    private String merchantName;

    @SerializedName("merchantVpa")
    private String merchantVpa;

    @SerializedName("verifiedMerchant")
    private final boolean verifiedMerchant;

    public /* synthetic */ MerchantDetailsV2(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, z10, z11, z12, z13);
    }

    public final boolean getAutoAppInvokeAllowed() {
        return this.autoAppInvokeAllowed;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getMerchantBankName() {
        return this.merchantBankName;
    }

    public final String getMerchantDisplayName() {
        return this.merchantDisplayName;
    }

    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getMerchantVpa() {
        return this.merchantVpa;
    }

    public final boolean getVerifiedMerchant() {
        return this.verifiedMerchant;
    }

    /* JADX INFO: renamed from: isAppInvokeAllowed, reason: from getter */
    public final boolean getIsAppInvokeAllowed() {
        return this.isAppInvokeAllowed;
    }

    /* JADX INFO: renamed from: isOnus, reason: from getter */
    public final boolean getIsOnus() {
        return this.isOnus;
    }

    public final void setMcc(String str) {
        this.mcc = str;
    }

    public final void setMerchantName(String str) {
        this.merchantName = str;
    }

    public final void setMerchantVpa(String str) {
        this.merchantVpa = str;
    }

    public MerchantDetailsV2(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.merchantVpa = str;
        this.mcc = str2;
        this.merchantName = str3;
        this.merchantLogo = str4;
        this.merchantDisplayName = str5;
        this.merchantBankName = str6;
        this.isAppInvokeAllowed = z10;
        this.autoAppInvokeAllowed = z11;
        this.verifiedMerchant = z12;
        this.isOnus = z13;
    }
}
