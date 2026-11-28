package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "", "<init>", "()V", "None", "Forever", "ReverseInfinite", "Count", "ReverseCount", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$Count;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$Forever;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$None;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$ReverseCount;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$ReverseInfinite;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LoopConfig {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$Count;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "n", "", "<init>", "(I)V", "getN", "()I", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Count extends LoopConfig {
        public static final int $stable = 0;
        private final int n;

        public Count(int i10) {
            super(null);
            this.n = i10;
        }

        public static /* synthetic */ Count copy$default(Count count, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = count.n;
            }
            return count.copy(i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getN() {
            return this.n;
        }

        public final Count copy(int n10) {
            return new Count(n10);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Count) && this.n == ((Count) other).n;
        }

        public final int getN() {
            return this.n;
        }

        public int hashCode() {
            return Integer.hashCode(this.n);
        }

        public String toString() {
            return "Count(n=" + this.n + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$Forever;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "<init>", "()V", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Forever extends LoopConfig {
        public static final int $stable = 0;
        public static final Forever INSTANCE = new Forever();

        private Forever() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$None;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "<init>", "()V", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None extends LoopConfig {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$ReverseCount;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "n", "", "<init>", "(I)V", "getN", "()I", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReverseCount extends LoopConfig {
        public static final int $stable = 0;
        private final int n;

        public ReverseCount(int i10) {
            super(null);
            this.n = i10;
        }

        public static /* synthetic */ ReverseCount copy$default(ReverseCount reverseCount, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = reverseCount.n;
            }
            return reverseCount.copy(i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getN() {
            return this.n;
        }

        public final ReverseCount copy(int n10) {
            return new ReverseCount(n10);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReverseCount) && this.n == ((ReverseCount) other).n;
        }

        public final int getN() {
            return this.n;
        }

        public int hashCode() {
            return Integer.hashCode(this.n);
        }

        public String toString() {
            return "ReverseCount(n=" + this.n + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig$ReverseInfinite;", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "<init>", "()V", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ReverseInfinite extends LoopConfig {
        public static final int $stable = 0;
        public static final ReverseInfinite INSTANCE = new ReverseInfinite();

        private ReverseInfinite() {
            super(null);
        }
    }

    public /* synthetic */ LoopConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LoopConfig() {
    }
}
