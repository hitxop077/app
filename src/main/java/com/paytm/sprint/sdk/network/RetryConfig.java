package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/network/RetryConfig;", "", "maxAttempts", "", "delayMs", "", "backoffMultiplier", "", "<init>", "(IJD)V", "getMaxAttempts", "()I", "getDelayMs", "()J", "getBackoffMultiplier", "()D", "getDelayForAttempt", "attemptNumber", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RetryConfig {
    public static final int $stable = 0;
    private final double backoffMultiplier;
    private final long delayMs;
    private final int maxAttempts;

    public RetryConfig() {
        this(0, 0L, 0.0d, 7, null);
    }

    public static /* synthetic */ RetryConfig copy$default(RetryConfig retryConfig, int i10, long j10, double d10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = retryConfig.maxAttempts;
        }
        if ((i11 & 2) != 0) {
            j10 = retryConfig.delayMs;
        }
        if ((i11 & 4) != 0) {
            d10 = retryConfig.backoffMultiplier;
        }
        return retryConfig.copy(i10, j10, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDelayMs() {
        return this.delayMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getBackoffMultiplier() {
        return this.backoffMultiplier;
    }

    public final RetryConfig copy(int maxAttempts, long delayMs, double backoffMultiplier) {
        return new RetryConfig(maxAttempts, delayMs, backoffMultiplier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryConfig)) {
            return false;
        }
        RetryConfig retryConfig = (RetryConfig) other;
        return this.maxAttempts == retryConfig.maxAttempts && this.delayMs == retryConfig.delayMs && Double.compare(this.backoffMultiplier, retryConfig.backoffMultiplier) == 0;
    }

    public final double getBackoffMultiplier() {
        return this.backoffMultiplier;
    }

    public final long getDelayForAttempt(int attemptNumber) {
        if (attemptNumber > 0) {
            return (long) (this.delayMs * Math.pow(this.backoffMultiplier, attemptNumber - 1));
        }
        throw new IllegalArgumentException(("attemptNumber must be positive, got: " + attemptNumber).toString());
    }

    public final long getDelayMs() {
        return this.delayMs;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.maxAttempts) * 31) + Long.hashCode(this.delayMs)) * 31) + Double.hashCode(this.backoffMultiplier);
    }

    public String toString() {
        return "RetryConfig(maxAttempts=" + this.maxAttempts + ", delayMs=" + this.delayMs + ", backoffMultiplier=" + this.backoffMultiplier + ")";
    }

    public RetryConfig(int i10, long j10, double d10) {
        this.maxAttempts = i10;
        this.delayMs = j10;
        this.backoffMultiplier = d10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("maxAttempts must be positive, got: " + i10).toString());
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("delayMs must be non-negative, got: " + j10).toString());
        }
        if (d10 > 0.0d) {
            return;
        }
        throw new IllegalArgumentException(("backoffMultiplier must be positive, got: " + d10).toString());
    }

    public /* synthetic */ RetryConfig(int i10, long j10, double d10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 3 : i10, (i11 & 2) != 0 ? 1000L : j10, (i11 & 4) != 0 ? 2.0d : d10);
    }
}
