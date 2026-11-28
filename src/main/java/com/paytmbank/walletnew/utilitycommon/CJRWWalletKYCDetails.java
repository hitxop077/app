package com.paytmbank.walletnew.utilitycommon;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.MYv3LMK;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ@\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u0003\u0010\f\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010!¨\u0006("}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRWWalletKYCDetails;", "Lcom/paytmbank/walletnew/MYv3LMK;", "", "isActive", "", CJRWWalletKYCDetailsKeys.FREEZE_CODE, "", CJRWWalletKYCDetailsKeys.FREEZE_STATUS, "walletRbiState", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/paytmbank/walletnew/utilitycommon/CJRWWalletKYCDetails;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "setActive", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getFreezeCode", "setFreezeCode", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getFreezeStatus", "setFreezeStatus", "(Ljava/lang/Integer;)V", "getWalletRbiState", "setWalletRbiState", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRWWalletKYCDetails extends MYv3LMK {
    private String freezeCode;
    private Integer freezeStatus;
    private Boolean isActive;
    private String walletRbiState;

    public CJRWWalletKYCDetails(Boolean bool, String str, Integer num, String str2) {
        this.isActive = bool;
        this.freezeCode = str;
        this.freezeStatus = num;
        this.walletRbiState = str2;
    }

    public static /* synthetic */ CJRWWalletKYCDetails copy$default(CJRWWalletKYCDetails cJRWWalletKYCDetails, Boolean bool, String str, Integer num, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = cJRWWalletKYCDetails.isActive;
        }
        if ((i10 & 2) != 0) {
            str = cJRWWalletKYCDetails.freezeCode;
        }
        if ((i10 & 4) != 0) {
            num = cJRWWalletKYCDetails.freezeStatus;
        }
        if ((i10 & 8) != 0) {
            str2 = cJRWWalletKYCDetails.walletRbiState;
        }
        return cJRWWalletKYCDetails.copy(bool, str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFreezeCode() {
        return this.freezeCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getFreezeStatus() {
        return this.freezeStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWalletRbiState() {
        return this.walletRbiState;
    }

    public final CJRWWalletKYCDetails copy(Boolean isActive, String freezeCode, Integer freezeStatus, String walletRbiState) {
        return new CJRWWalletKYCDetails(isActive, freezeCode, freezeStatus, walletRbiState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRWWalletKYCDetails)) {
            return false;
        }
        CJRWWalletKYCDetails cJRWWalletKYCDetails = (CJRWWalletKYCDetails) other;
        return Intrinsics.areEqual(this.isActive, cJRWWalletKYCDetails.isActive) && Intrinsics.areEqual(this.freezeCode, cJRWWalletKYCDetails.freezeCode) && Intrinsics.areEqual(this.freezeStatus, cJRWWalletKYCDetails.freezeStatus) && Intrinsics.areEqual(this.walletRbiState, cJRWWalletKYCDetails.walletRbiState);
    }

    public final String getFreezeCode() {
        return this.freezeCode;
    }

    public final Integer getFreezeStatus() {
        return this.freezeStatus;
    }

    public final String getWalletRbiState() {
        return this.walletRbiState;
    }

    public int hashCode() {
        Boolean bool = this.isActive;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.freezeCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.freezeStatus;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.walletRbiState;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Boolean isActive() {
        return this.isActive;
    }

    public final void setActive(Boolean bool) {
        this.isActive = bool;
    }

    public final void setFreezeCode(String str) {
        this.freezeCode = str;
    }

    public final void setFreezeStatus(Integer num) {
        this.freezeStatus = num;
    }

    public final void setWalletRbiState(String str) {
        this.walletRbiState = str;
    }

    public String toString() {
        return "CJRWWalletKYCDetails(isActive=" + this.isActive + ", freezeCode=" + this.freezeCode + ", freezeStatus=" + this.freezeStatus + ", walletRbiState=" + this.walletRbiState + ")";
    }
}
