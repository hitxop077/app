package Xe;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w implements IJRDataModel {
    public static final int $stable = 8;
    private String descp;
    private boolean isBiometricRequired;
    private boolean isForgetPasscodeFlowRequired;
    private String title;

    public LNd998w(String title, String descp, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(descp, "descp");
        this.title = title;
        this.descp = descp;
        this.isBiometricRequired = z10;
        this.isForgetPasscodeFlowRequired = z11;
    }

    public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.title;
        }
        if ((i10 & 2) != 0) {
            str2 = lNd998w.descp;
        }
        if ((i10 & 4) != 0) {
            z10 = lNd998w.isBiometricRequired;
        }
        if ((i10 & 8) != 0) {
            z11 = lNd998w.isForgetPasscodeFlowRequired;
        }
        return lNd998w.copy(str, str2, z10, z11);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.descp;
    }

    public final boolean component3() {
        return this.isBiometricRequired;
    }

    public final boolean component4() {
        return this.isForgetPasscodeFlowRequired;
    }

    public final LNd998w copy(String title, String descp, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(descp, "descp");
        return new LNd998w(title, descp, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.title, lNd998w.title) && Intrinsics.areEqual(this.descp, lNd998w.descp) && this.isBiometricRequired == lNd998w.isBiometricRequired && this.isForgetPasscodeFlowRequired == lNd998w.isForgetPasscodeFlowRequired;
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

    public /* synthetic */ LNd998w(String str, String str2, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? true : z11);
    }
}
