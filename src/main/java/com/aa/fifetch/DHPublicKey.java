package com.aa.fifetch;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/aa/fifetch/DHPublicKey;", "", "KeyValue", "", "Parameters", "expiry", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getKeyValue", "()Ljava/lang/String;", "getParameters", "()Ljava/lang/Object;", "getExpiry", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DHPublicKey {
    private final String KeyValue;
    private final Object Parameters;
    private final String expiry;

    public DHPublicKey(String KeyValue, Object Parameters, String expiry) {
        Intrinsics.checkNotNullParameter(KeyValue, "KeyValue");
        Intrinsics.checkNotNullParameter(Parameters, "Parameters");
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        this.KeyValue = KeyValue;
        this.Parameters = Parameters;
        this.expiry = expiry;
    }

    public static /* synthetic */ DHPublicKey copy$default(DHPublicKey dHPublicKey, String str, Object obj, String str2, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = dHPublicKey.KeyValue;
        }
        if ((i10 & 2) != 0) {
            obj = dHPublicKey.Parameters;
        }
        if ((i10 & 4) != 0) {
            str2 = dHPublicKey.expiry;
        }
        return dHPublicKey.copy(str, obj, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyValue() {
        return this.KeyValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getParameters() {
        return this.Parameters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpiry() {
        return this.expiry;
    }

    public final DHPublicKey copy(String KeyValue, Object Parameters, String expiry) {
        Intrinsics.checkNotNullParameter(KeyValue, "KeyValue");
        Intrinsics.checkNotNullParameter(Parameters, "Parameters");
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        return new DHPublicKey(KeyValue, Parameters, expiry);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) other;
        return Intrinsics.areEqual(this.KeyValue, dHPublicKey.KeyValue) && Intrinsics.areEqual(this.Parameters, dHPublicKey.Parameters) && Intrinsics.areEqual(this.expiry, dHPublicKey.expiry);
    }

    public final String getExpiry() {
        return this.expiry;
    }

    public final String getKeyValue() {
        return this.KeyValue;
    }

    public final Object getParameters() {
        return this.Parameters;
    }

    public int hashCode() {
        return (((this.KeyValue.hashCode() * 31) + this.Parameters.hashCode()) * 31) + this.expiry.hashCode();
    }

    public String toString() {
        return "DHPublicKey(KeyValue=" + this.KeyValue + ", Parameters=" + this.Parameters + ", expiry=" + this.expiry + ')';
    }
}
