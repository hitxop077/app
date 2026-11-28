package com.paytmbank.walletnew.walletlanding.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRSubWallet;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006$"}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;", "Lnet/one97/paytm/common/entity/wallet/CJRSubWallet;", "Lcom/paytmbank/walletnew/walletlibalias/BaseCJRSubWallet;", "status", "", "message", "", AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID, "ppiDetailsId", "", "isValid", "", "count", "<init>", "(ILjava/lang/String;Ljava/lang/String;JZI)V", "getStatus", "()I", "getMessage", "()Ljava/lang/String;", "getIssuerId", "getPpiDetailsId", "()J", "()Z", "getCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AMSubWallet extends CJRSubWallet {

    @SerializedName("count")
    private final int count;

    @SerializedName("isValid")
    private final boolean isValid;

    @SerializedName(AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID)
    private final String issuerId;

    @SerializedName("message")
    private final String message;

    @SerializedName("ppiDetailsId")
    private final long ppiDetailsId;

    @SerializedName("status")
    private final int status;

    public AMSubWallet(int i10, String message, String issuerId, long j10, boolean z10, int i11) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(issuerId, "issuerId");
        this.status = i10;
        this.message = message;
        this.issuerId = issuerId;
        this.ppiDetailsId = j10;
        this.isValid = z10;
        this.count = i11;
    }

    public static /* synthetic */ AMSubWallet copy$default(AMSubWallet aMSubWallet, int i10, String str, String str2, long j10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = aMSubWallet.status;
        }
        if ((i12 & 2) != 0) {
            str = aMSubWallet.message;
        }
        if ((i12 & 4) != 0) {
            str2 = aMSubWallet.issuerId;
        }
        if ((i12 & 8) != 0) {
            j10 = aMSubWallet.ppiDetailsId;
        }
        if ((i12 & 16) != 0) {
            z10 = aMSubWallet.isValid;
        }
        if ((i12 & 32) != 0) {
            i11 = aMSubWallet.count;
        }
        long j11 = j10;
        String str3 = str2;
        return aMSubWallet.copy(i10, str, str3, j11, z10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIssuerId() {
        return this.issuerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPpiDetailsId() {
        return this.ppiDetailsId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final AMSubWallet copy(int status, String message, String issuerId, long ppiDetailsId, boolean isValid, int count) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(issuerId, "issuerId");
        return new AMSubWallet(status, message, issuerId, ppiDetailsId, isValid, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AMSubWallet)) {
            return false;
        }
        AMSubWallet aMSubWallet = (AMSubWallet) other;
        return this.status == aMSubWallet.status && Intrinsics.areEqual(this.message, aMSubWallet.message) && Intrinsics.areEqual(this.issuerId, aMSubWallet.issuerId) && this.ppiDetailsId == aMSubWallet.ppiDetailsId && this.isValid == aMSubWallet.isValid && this.count == aMSubWallet.count;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getIssuerId() {
        return this.issuerId;
    }

    public final String getMessage() {
        return this.message;
    }

    public final long getPpiDetailsId() {
        return this.ppiDetailsId;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.status) * 31) + this.message.hashCode()) * 31) + this.issuerId.hashCode()) * 31) + Long.hashCode(this.ppiDetailsId)) * 31) + Boolean.hashCode(this.isValid)) * 31) + Integer.hashCode(this.count);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    @Override // net.one97.paytm.common.entity.wallet.CJRSubWallet
    public String toString() {
        return "AMSubWallet(status=" + this.status + ", message=" + this.message + ", issuerId=" + this.issuerId + ", ppiDetailsId=" + this.ppiDetailsId + ", isValid=" + this.isValid + ", count=" + this.count + ")";
    }
}
