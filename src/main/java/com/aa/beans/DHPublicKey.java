package com.aa.beans;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/aa/beans/DHPublicKey;", "", "expiry", "Ljava/util/Date;", "KeyValue", "", "Parameters", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "getKeyValue", "()Ljava/lang/String;", "getParameters", "getExpiry", "()Ljava/util/Date;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DHPublicKey {
    private final String KeyValue;
    private final String Parameters;
    private final Date expiry;

    public DHPublicKey(Date expiry, String KeyValue, String Parameters) {
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        Intrinsics.checkNotNullParameter(KeyValue, "KeyValue");
        Intrinsics.checkNotNullParameter(Parameters, "Parameters");
        this.expiry = expiry;
        this.KeyValue = KeyValue;
        this.Parameters = Parameters;
    }

    public static /* synthetic */ DHPublicKey copy$default(DHPublicKey dHPublicKey, Date date, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            date = dHPublicKey.expiry;
        }
        if ((i10 & 2) != 0) {
            str = dHPublicKey.KeyValue;
        }
        if ((i10 & 4) != 0) {
            str2 = dHPublicKey.Parameters;
        }
        return dHPublicKey.copy(date, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getExpiry() {
        return this.expiry;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKeyValue() {
        return this.KeyValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParameters() {
        return this.Parameters;
    }

    public final DHPublicKey copy(Date expiry, String KeyValue, String Parameters) {
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        Intrinsics.checkNotNullParameter(KeyValue, "KeyValue");
        Intrinsics.checkNotNullParameter(Parameters, "Parameters");
        return new DHPublicKey(expiry, KeyValue, Parameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) other;
        return Intrinsics.areEqual(this.expiry, dHPublicKey.expiry) && Intrinsics.areEqual(this.KeyValue, dHPublicKey.KeyValue) && Intrinsics.areEqual(this.Parameters, dHPublicKey.Parameters);
    }

    public final Date getExpiry() {
        return this.expiry;
    }

    public final String getKeyValue() {
        return this.KeyValue;
    }

    public final String getParameters() {
        return this.Parameters;
    }

    public int hashCode() {
        return (((this.expiry.hashCode() * 31) + this.KeyValue.hashCode()) * 31) + this.Parameters.hashCode();
    }

    public String toString() {
        return "DHPublicKey(expiry=" + this.expiry + ", KeyValue=" + this.KeyValue + ", Parameters=" + this.Parameters + ')';
    }
}
