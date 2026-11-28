package com.paytmbank.ppssdk.model;

import M8.G3aFYR0;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPPSMetaInfo;", "Landroid/os/Parcelable;", "label", "", "bankPPSCTA", "Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "<init>", "(Ljava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSCTA;)V", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getBankPPSCTA", "()Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "component1", "component2", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPPSMetaInfo implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPPSMetaInfo> CREATOR = new G3aFYR0();
    private final BankPPSCTA bankPPSCTA;
    private String label;

    public BankPPPSMetaInfo(String str, BankPPSCTA bankPPSCTA) {
        this.label = str;
        this.bankPPSCTA = bankPPSCTA;
    }

    public static /* synthetic */ BankPPPSMetaInfo copy$default(BankPPPSMetaInfo bankPPPSMetaInfo, String str, BankPPSCTA bankPPSCTA, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPPSMetaInfo.label;
        }
        if ((i10 & 2) != 0) {
            bankPPSCTA = bankPPPSMetaInfo.bankPPSCTA;
        }
        return bankPPPSMetaInfo.copy(str, bankPPSCTA);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BankPPSCTA getBankPPSCTA() {
        return this.bankPPSCTA;
    }

    public final BankPPPSMetaInfo copy(String label, BankPPSCTA bankPPSCTA) {
        return new BankPPPSMetaInfo(label, bankPPSCTA);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPPSMetaInfo)) {
            return false;
        }
        BankPPPSMetaInfo bankPPPSMetaInfo = (BankPPPSMetaInfo) other;
        return Intrinsics.areEqual(this.label, bankPPPSMetaInfo.label) && Intrinsics.areEqual(this.bankPPSCTA, bankPPPSMetaInfo.bankPPSCTA);
    }

    public final BankPPSCTA getBankPPSCTA() {
        return this.bankPPSCTA;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BankPPSCTA bankPPSCTA = this.bankPPSCTA;
        return iHashCode + (bankPPSCTA != null ? bankPPSCTA.hashCode() : 0);
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public String toString() {
        return "BankPPPSMetaInfo(label=" + this.label + ", bankPPSCTA=" + this.bankPPSCTA + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.label);
        BankPPSCTA bankPPSCTA = this.bankPPSCTA;
        if (bankPPSCTA == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSCTA.writeToParcel(dest, flags);
        }
    }
}
