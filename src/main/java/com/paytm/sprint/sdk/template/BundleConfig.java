package com.paytm.sprint.sdk.template;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleConfig;", "", "source", "Lcom/paytm/sprint/sdk/template/BundleSource;", "timeoutMs", "", "<init>", "(Lcom/paytm/sprint/sdk/template/BundleSource;J)V", "getSource", "()Lcom/paytm/sprint/sdk/template/BundleSource;", "getTimeoutMs", "()J", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "Builder", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleConfig {
    public static final long DEFAULT_TIMEOUT_MS = 10000;
    private final BundleSource source;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleConfig$Builder;", "", "source", "Lcom/paytm/sprint/sdk/template/BundleSource;", "<init>", "(Lcom/paytm/sprint/sdk/template/BundleSource;)V", "timeoutMs", "", "value", "build", "Lcom/paytm/sprint/sdk/template/BundleConfig;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private final BundleSource source;
        private long timeoutMs;

        public Builder(BundleSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            this.timeoutMs = 10000L;
        }

        public final BundleConfig build() {
            return new BundleConfig(this.source, this.timeoutMs, null);
        }

        public final Builder timeoutMs(long value) {
            if (value > 0) {
                this.timeoutMs = value;
                return this;
            }
            throw new IllegalArgumentException(("BundleConfig.timeoutMs must be positive (got " + value + ")").toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleConfig$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "builder", "Lcom/paytm/sprint/sdk/template/BundleConfig$Builder;", "source", "Lcom/paytm/sprint/sdk/template/BundleSource;", "default", "Lcom/paytm/sprint/sdk/template/BundleConfig;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Builder builder(BundleSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new Builder(source);
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final BundleConfig m417default(BundleSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new Builder(source).build();
        }

        private Companion() {
        }
    }

    public /* synthetic */ BundleConfig(BundleSource bundleSource, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bundleSource, j10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleConfig)) {
            return false;
        }
        BundleConfig bundleConfig = (BundleConfig) other;
        return Intrinsics.areEqual(this.source, bundleConfig.source) && this.timeoutMs == bundleConfig.timeoutMs;
    }

    public final BundleSource getSource() {
        return this.source;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + Long.hashCode(this.timeoutMs);
    }

    public String toString() {
        return "BundleConfig(source=" + this.source + ", timeoutMs=" + this.timeoutMs + ")";
    }

    private BundleConfig(BundleSource bundleSource, long j10) {
        this.source = bundleSource;
        this.timeoutMs = j10;
    }
}
