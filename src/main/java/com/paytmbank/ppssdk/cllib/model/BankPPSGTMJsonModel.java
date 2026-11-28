package com.paytmbank.ppssdk.cllib.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/ppssdk/cllib/model/BankPPSGTMJsonModel;", "", "ppbl", "", "ppbl_upi", "ppbl_upi_rupay", "ppbl_colored", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPpbl", "()Ljava/lang/String;", "setPpbl", "(Ljava/lang/String;)V", "getPpbl_upi", "setPpbl_upi", "getPpbl_upi_rupay", "setPpbl_upi_rupay", "getPpbl_colored", "setPpbl_colored", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSGTMJsonModel {
    public static final int $stable = 8;
    private String ppbl;
    private String ppbl_colored;
    private String ppbl_upi;
    private String ppbl_upi_rupay;

    public BankPPSGTMJsonModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BankPPSGTMJsonModel copy$default(BankPPSGTMJsonModel bankPPSGTMJsonModel, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSGTMJsonModel.ppbl;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSGTMJsonModel.ppbl_upi;
        }
        if ((i10 & 4) != 0) {
            str3 = bankPPSGTMJsonModel.ppbl_upi_rupay;
        }
        if ((i10 & 8) != 0) {
            str4 = bankPPSGTMJsonModel.ppbl_colored;
        }
        return bankPPSGTMJsonModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPpbl() {
        return this.ppbl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPpbl_upi() {
        return this.ppbl_upi;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPpbl_upi_rupay() {
        return this.ppbl_upi_rupay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPpbl_colored() {
        return this.ppbl_colored;
    }

    public final BankPPSGTMJsonModel copy(String ppbl, String ppbl_upi, String ppbl_upi_rupay, String ppbl_colored) {
        return new BankPPSGTMJsonModel(ppbl, ppbl_upi, ppbl_upi_rupay, ppbl_colored);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSGTMJsonModel)) {
            return false;
        }
        BankPPSGTMJsonModel bankPPSGTMJsonModel = (BankPPSGTMJsonModel) other;
        return Intrinsics.areEqual(this.ppbl, bankPPSGTMJsonModel.ppbl) && Intrinsics.areEqual(this.ppbl_upi, bankPPSGTMJsonModel.ppbl_upi) && Intrinsics.areEqual(this.ppbl_upi_rupay, bankPPSGTMJsonModel.ppbl_upi_rupay) && Intrinsics.areEqual(this.ppbl_colored, bankPPSGTMJsonModel.ppbl_colored);
    }

    public final String getPpbl() {
        return this.ppbl;
    }

    public final String getPpbl_colored() {
        return this.ppbl_colored;
    }

    public final String getPpbl_upi() {
        return this.ppbl_upi;
    }

    public final String getPpbl_upi_rupay() {
        return this.ppbl_upi_rupay;
    }

    public int hashCode() {
        String str = this.ppbl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ppbl_upi;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ppbl_upi_rupay;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ppbl_colored;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setPpbl(String str) {
        this.ppbl = str;
    }

    public final void setPpbl_colored(String str) {
        this.ppbl_colored = str;
    }

    public final void setPpbl_upi(String str) {
        this.ppbl_upi = str;
    }

    public final void setPpbl_upi_rupay(String str) {
        this.ppbl_upi_rupay = str;
    }

    public String toString() {
        return "BankPPSGTMJsonModel(ppbl=" + this.ppbl + ", ppbl_upi=" + this.ppbl_upi + ", ppbl_upi_rupay=" + this.ppbl_upi_rupay + ", ppbl_colored=" + this.ppbl_colored + ")";
    }

    public BankPPSGTMJsonModel(String str, String str2, String str3, String str4) {
        this.ppbl = str;
        this.ppbl_upi = str2;
        this.ppbl_upi_rupay = str3;
        this.ppbl_colored = str4;
    }

    public /* synthetic */ BankPPSGTMJsonModel(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
