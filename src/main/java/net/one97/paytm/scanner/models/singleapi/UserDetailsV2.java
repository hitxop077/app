package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0016\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/UserDetailsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "email", "", "paytmCCEnabled", "", "kyc", "username", "mobile", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPaytmCCEnabled", "()Z", "setPaytmCCEnabled", "(Z)V", "getKyc", "setKyc", "getUsername", "getMobile", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserDetailsV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("email")
    private final String email;

    @SerializedName("kyc")
    private boolean kyc;

    @SerializedName("mobile")
    private final String mobile;

    @SerializedName("paytmCCEnabled")
    private boolean paytmCCEnabled;

    @SerializedName("username")
    private final String username;

    public /* synthetic */ UserDetailsV2(String str, boolean z10, boolean z11, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, str2, str3);
    }

    public final String getEmail() {
        return this.email;
    }

    public final boolean getKyc() {
        return this.kyc;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final boolean getPaytmCCEnabled() {
        return this.paytmCCEnabled;
    }

    public final String getUsername() {
        return this.username;
    }

    public final void setKyc(boolean z10) {
        this.kyc = z10;
    }

    public final void setPaytmCCEnabled(boolean z10) {
        this.paytmCCEnabled = z10;
    }

    public UserDetailsV2(String email, boolean z10, boolean z11, String username, String mobile) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.email = email;
        this.paytmCCEnabled = z10;
        this.kyc = z11;
        this.username = username;
        this.mobile = mobile;
    }
}
