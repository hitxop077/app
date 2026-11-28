package net.one97.paytm.cllibsdk.model;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/cllibsdk/model/PoweredByLogoGTMJsonModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "paytm", "", "upi", "upi_rupay", "paytm_colored", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaytm", "()Ljava/lang/String;", "setPaytm", "(Ljava/lang/String;)V", "getUpi", "setUpi", "getUpi_rupay", "setUpi_rupay", "getPaytm_colored", "setPaytm_colored", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PoweredByLogoGTMJsonModel extends IJRPaytmDataModel {
    private String paytm;
    private String paytm_colored;
    private String upi;
    private String upi_rupay;

    public PoweredByLogoGTMJsonModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PoweredByLogoGTMJsonModel copy$default(PoweredByLogoGTMJsonModel poweredByLogoGTMJsonModel, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = poweredByLogoGTMJsonModel.paytm;
        }
        if ((i10 & 2) != 0) {
            str2 = poweredByLogoGTMJsonModel.upi;
        }
        if ((i10 & 4) != 0) {
            str3 = poweredByLogoGTMJsonModel.upi_rupay;
        }
        if ((i10 & 8) != 0) {
            str4 = poweredByLogoGTMJsonModel.paytm_colored;
        }
        return poweredByLogoGTMJsonModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaytm() {
        return this.paytm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUpi() {
        return this.upi;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpi_rupay() {
        return this.upi_rupay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaytm_colored() {
        return this.paytm_colored;
    }

    public final PoweredByLogoGTMJsonModel copy(String paytm, String upi, String upi_rupay, String paytm_colored) {
        return new PoweredByLogoGTMJsonModel(paytm, upi, upi_rupay, paytm_colored);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoweredByLogoGTMJsonModel)) {
            return false;
        }
        PoweredByLogoGTMJsonModel poweredByLogoGTMJsonModel = (PoweredByLogoGTMJsonModel) other;
        return Intrinsics.areEqual(this.paytm, poweredByLogoGTMJsonModel.paytm) && Intrinsics.areEqual(this.upi, poweredByLogoGTMJsonModel.upi) && Intrinsics.areEqual(this.upi_rupay, poweredByLogoGTMJsonModel.upi_rupay) && Intrinsics.areEqual(this.paytm_colored, poweredByLogoGTMJsonModel.paytm_colored);
    }

    public final String getPaytm() {
        return this.paytm;
    }

    public final String getPaytm_colored() {
        return this.paytm_colored;
    }

    public final String getUpi() {
        return this.upi;
    }

    public final String getUpi_rupay() {
        return this.upi_rupay;
    }

    public int hashCode() {
        String str = this.paytm;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.upi;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.upi_rupay;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paytm_colored;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setPaytm(String str) {
        this.paytm = str;
    }

    public final void setPaytm_colored(String str) {
        this.paytm_colored = str;
    }

    public final void setUpi(String str) {
        this.upi = str;
    }

    public final void setUpi_rupay(String str) {
        this.upi_rupay = str;
    }

    public String toString() {
        return "PoweredByLogoGTMJsonModel(paytm=" + this.paytm + ", upi=" + this.upi + ", upi_rupay=" + this.upi_rupay + ", paytm_colored=" + this.paytm_colored + ")";
    }

    public /* synthetic */ PoweredByLogoGTMJsonModel(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public PoweredByLogoGTMJsonModel(String str, String str2, String str3, String str4) {
        this.paytm = str;
        this.upi = str2;
        this.upi_rupay = str3;
        this.paytm_colored = str4;
    }
}
