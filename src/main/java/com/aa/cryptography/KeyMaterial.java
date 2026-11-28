package com.aa.cryptography;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/aa/cryptography/KeyMaterial;", "", "DHPublicKey", "Lcom/aa/cryptography/DHPublicKey;", "Nonce", "", "cryptoAlg", "curve", "params", "(Lcom/aa/cryptography/DHPublicKey;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDHPublicKey", "()Lcom/aa/cryptography/DHPublicKey;", "getNonce", "()Ljava/lang/String;", "getCryptoAlg", "getCurve", "getParams", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class KeyMaterial {
    private final DHPublicKey DHPublicKey;
    private final String Nonce;
    private final String cryptoAlg;
    private final String curve;
    private final String params;

    public KeyMaterial(DHPublicKey DHPublicKey, String Nonce, String cryptoAlg, String curve, String params) {
        Intrinsics.checkNotNullParameter(DHPublicKey, "DHPublicKey");
        Intrinsics.checkNotNullParameter(Nonce, "Nonce");
        Intrinsics.checkNotNullParameter(cryptoAlg, "cryptoAlg");
        Intrinsics.checkNotNullParameter(curve, "curve");
        Intrinsics.checkNotNullParameter(params, "params");
        this.DHPublicKey = DHPublicKey;
        this.Nonce = Nonce;
        this.cryptoAlg = cryptoAlg;
        this.curve = curve;
        this.params = params;
    }

    public static /* synthetic */ KeyMaterial copy$default(KeyMaterial keyMaterial, DHPublicKey dHPublicKey, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dHPublicKey = keyMaterial.DHPublicKey;
        }
        if ((i10 & 2) != 0) {
            str = keyMaterial.Nonce;
        }
        if ((i10 & 4) != 0) {
            str2 = keyMaterial.cryptoAlg;
        }
        if ((i10 & 8) != 0) {
            str3 = keyMaterial.curve;
        }
        if ((i10 & 16) != 0) {
            str4 = keyMaterial.params;
        }
        String str5 = str4;
        String str6 = str2;
        return keyMaterial.copy(dHPublicKey, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DHPublicKey getDHPublicKey() {
        return this.DHPublicKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.Nonce;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCryptoAlg() {
        return this.cryptoAlg;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurve() {
        return this.curve;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParams() {
        return this.params;
    }

    public final KeyMaterial copy(DHPublicKey DHPublicKey, String Nonce, String cryptoAlg, String curve, String params) {
        Intrinsics.checkNotNullParameter(DHPublicKey, "DHPublicKey");
        Intrinsics.checkNotNullParameter(Nonce, "Nonce");
        Intrinsics.checkNotNullParameter(cryptoAlg, "cryptoAlg");
        Intrinsics.checkNotNullParameter(curve, "curve");
        Intrinsics.checkNotNullParameter(params, "params");
        return new KeyMaterial(DHPublicKey, Nonce, cryptoAlg, curve, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyMaterial)) {
            return false;
        }
        KeyMaterial keyMaterial = (KeyMaterial) other;
        return Intrinsics.areEqual(this.DHPublicKey, keyMaterial.DHPublicKey) && Intrinsics.areEqual(this.Nonce, keyMaterial.Nonce) && Intrinsics.areEqual(this.cryptoAlg, keyMaterial.cryptoAlg) && Intrinsics.areEqual(this.curve, keyMaterial.curve) && Intrinsics.areEqual(this.params, keyMaterial.params);
    }

    public final String getCryptoAlg() {
        return this.cryptoAlg;
    }

    public final String getCurve() {
        return this.curve;
    }

    public final DHPublicKey getDHPublicKey() {
        return this.DHPublicKey;
    }

    public final String getNonce() {
        return this.Nonce;
    }

    public final String getParams() {
        return this.params;
    }

    public int hashCode() {
        return (((((((this.DHPublicKey.hashCode() * 31) + this.Nonce.hashCode()) * 31) + this.cryptoAlg.hashCode()) * 31) + this.curve.hashCode()) * 31) + this.params.hashCode();
    }

    public String toString() {
        return "KeyMaterial(DHPublicKey=" + this.DHPublicKey + ", Nonce=" + this.Nonce + ", cryptoAlg=" + this.cryptoAlg + ", curve=" + this.curve + ", params=" + this.params + ')';
    }
}
