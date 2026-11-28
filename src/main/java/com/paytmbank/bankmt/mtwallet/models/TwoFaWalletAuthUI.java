package com.paytmbank.bankmt.mtwallet.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0014\u0010\u0013¨\u0006 "}, d2 = {"Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthUI;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "title", "", "descp", "isBiometricRequired", "", "isForgetPasscodeFlowRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDescp", "setDescp", "()Z", "setBiometricRequired", "(Z)V", "setForgetPasscodeFlowRequired", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TwoFaWalletAuthUI implements IJRDataModel {
    private String descp;
    private boolean isBiometricRequired;
    private boolean isForgetPasscodeFlowRequired;
    private String title;

    public TwoFaWalletAuthUI(String title, String descp, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(descp, "descp");
        this.title = title;
        this.descp = descp;
        this.isBiometricRequired = z10;
        this.isForgetPasscodeFlowRequired = z11;
    }

    public static /* synthetic */ TwoFaWalletAuthUI copy$default(TwoFaWalletAuthUI twoFaWalletAuthUI, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = twoFaWalletAuthUI.title;
        }
        if ((i10 & 2) != 0) {
            str2 = twoFaWalletAuthUI.descp;
        }
        if ((i10 & 4) != 0) {
            z10 = twoFaWalletAuthUI.isBiometricRequired;
        }
        if ((i10 & 8) != 0) {
            z11 = twoFaWalletAuthUI.isForgetPasscodeFlowRequired;
        }
        return twoFaWalletAuthUI.copy(str, str2, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescp() {
        return this.descp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsBiometricRequired() {
        return this.isBiometricRequired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsForgetPasscodeFlowRequired() {
        return this.isForgetPasscodeFlowRequired;
    }

    public final TwoFaWalletAuthUI copy(String title, String descp, boolean isBiometricRequired, boolean isForgetPasscodeFlowRequired) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(descp, "descp");
        return new TwoFaWalletAuthUI(title, descp, isBiometricRequired, isForgetPasscodeFlowRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TwoFaWalletAuthUI)) {
            return false;
        }
        TwoFaWalletAuthUI twoFaWalletAuthUI = (TwoFaWalletAuthUI) other;
        return Intrinsics.areEqual(this.title, twoFaWalletAuthUI.title) && Intrinsics.areEqual(this.descp, twoFaWalletAuthUI.descp) && this.isBiometricRequired == twoFaWalletAuthUI.isBiometricRequired && this.isForgetPasscodeFlowRequired == twoFaWalletAuthUI.isForgetPasscodeFlowRequired;
    }

    public final String getDescp() {
        return this.descp;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.descp.hashCode()) * 31) + Boolean.hashCode(this.isBiometricRequired)) * 31) + Boolean.hashCode(this.isForgetPasscodeFlowRequired);
    }

    public final boolean isBiometricRequired() {
        return this.isBiometricRequired;
    }

    public final boolean isForgetPasscodeFlowRequired() {
        return this.isForgetPasscodeFlowRequired;
    }

    public final void setBiometricRequired(boolean z10) {
        this.isBiometricRequired = z10;
    }

    public final void setDescp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.descp = str;
    }

    public final void setForgetPasscodeFlowRequired(boolean z10) {
        this.isForgetPasscodeFlowRequired = z10;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "TwoFaWalletAuthUI(title=" + this.title + ", descp=" + this.descp + ", isBiometricRequired=" + this.isBiometricRequired + ", isForgetPasscodeFlowRequired=" + this.isForgetPasscodeFlowRequired + ")";
    }

    public /* synthetic */ TwoFaWalletAuthUI(String str, String str2, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? true : z11);
    }
}
