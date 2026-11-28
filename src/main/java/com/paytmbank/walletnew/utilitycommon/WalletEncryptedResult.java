package com.paytmbank.walletnew.utilitycommon;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/WalletEncryptedResult;", "", "payload", "", "keyHex", "ivHex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPayload", "()Ljava/lang/String;", "setPayload", "(Ljava/lang/String;)V", "getKeyHex", "setKeyHex", "getIvHex", "setIvHex", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletEncryptedResult {
    private String ivHex;
    private String keyHex;
    private String payload;

    public WalletEncryptedResult(String payload, String keyHex, String ivHex) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        Intrinsics.checkNotNullParameter(ivHex, "ivHex");
        this.payload = payload;
        this.keyHex = keyHex;
        this.ivHex = ivHex;
    }

    public static /* synthetic */ WalletEncryptedResult copy$default(WalletEncryptedResult walletEncryptedResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletEncryptedResult.payload;
        }
        if ((i10 & 2) != 0) {
            str2 = walletEncryptedResult.keyHex;
        }
        if ((i10 & 4) != 0) {
            str3 = walletEncryptedResult.ivHex;
        }
        return walletEncryptedResult.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKeyHex() {
        return this.keyHex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIvHex() {
        return this.ivHex;
    }

    public final WalletEncryptedResult copy(String payload, String keyHex, String ivHex) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        Intrinsics.checkNotNullParameter(ivHex, "ivHex");
        return new WalletEncryptedResult(payload, keyHex, ivHex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletEncryptedResult)) {
            return false;
        }
        WalletEncryptedResult walletEncryptedResult = (WalletEncryptedResult) other;
        return Intrinsics.areEqual(this.payload, walletEncryptedResult.payload) && Intrinsics.areEqual(this.keyHex, walletEncryptedResult.keyHex) && Intrinsics.areEqual(this.ivHex, walletEncryptedResult.ivHex);
    }

    public final String getIvHex() {
        return this.ivHex;
    }

    public final String getKeyHex() {
        return this.keyHex;
    }

    public final String getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return (((this.payload.hashCode() * 31) + this.keyHex.hashCode()) * 31) + this.ivHex.hashCode();
    }

    public final void setIvHex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ivHex = str;
    }

    public final void setKeyHex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyHex = str;
    }

    public final void setPayload(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payload = str;
    }

    public String toString() {
        return "WalletEncryptedResult(payload=" + this.payload + ", keyHex=" + this.keyHex + ", ivHex=" + this.ivHex + ")";
    }
}
