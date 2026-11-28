package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "", "<init>", "()V", "Tween", "Spring", "Decay", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Decay;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Spring;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Tween;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TransitionSpec {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Decay;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "initialVelocity", "", "<init>", "(Ljava/lang/Float;)V", "getInitialVelocity", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "copy", "(Ljava/lang/Float;)Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Decay;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Decay extends TransitionSpec {
        public static final int $stable = 0;
        private final Float initialVelocity;

        public Decay() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Decay copy$default(Decay decay, Float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = decay.initialVelocity;
            }
            return decay.copy(f10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getInitialVelocity() {
            return this.initialVelocity;
        }

        public final Decay copy(Float initialVelocity) {
            return new Decay(initialVelocity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Decay) && Intrinsics.areEqual((Object) this.initialVelocity, (Object) ((Decay) other).initialVelocity);
        }

        public final Float getInitialVelocity() {
            return this.initialVelocity;
        }

        public int hashCode() {
            Float f10 = this.initialVelocity;
            if (f10 == null) {
                return 0;
            }
            return f10.hashCode();
        }

        public String toString() {
            return "Decay(initialVelocity=" + this.initialVelocity + ")";
        }

        public /* synthetic */ Decay(Float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : f10);
        }

        public Decay(Float f10) {
            super(null);
            this.initialVelocity = f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Spring;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "dampingRatio", "", "stiffness", "initialVelocity", "<init>", "(FFLjava/lang/Float;)V", "getDampingRatio", "()F", "getStiffness", "getInitialVelocity", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(FFLjava/lang/Float;)Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Spring;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Spring extends TransitionSpec {
        public static final int $stable = 0;
        private final float dampingRatio;
        private final Float initialVelocity;
        private final float stiffness;

        public Spring() {
            this(0.0f, 0.0f, null, 7, null);
        }

        public static /* synthetic */ Spring copy$default(Spring spring, float f10, float f11, Float f12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = spring.dampingRatio;
            }
            if ((i10 & 2) != 0) {
                f11 = spring.stiffness;
            }
            if ((i10 & 4) != 0) {
                f12 = spring.initialVelocity;
            }
            return spring.copy(f10, f11, f12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getDampingRatio() {
            return this.dampingRatio;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getStiffness() {
            return this.stiffness;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getInitialVelocity() {
            return this.initialVelocity;
        }

        public final Spring copy(float dampingRatio, float stiffness, Float initialVelocity) {
            return new Spring(dampingRatio, stiffness, initialVelocity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Spring)) {
                return false;
            }
            Spring spring = (Spring) other;
            return Float.compare(this.dampingRatio, spring.dampingRatio) == 0 && Float.compare(this.stiffness, spring.stiffness) == 0 && Intrinsics.areEqual((Object) this.initialVelocity, (Object) spring.initialVelocity);
        }

        public final float getDampingRatio() {
            return this.dampingRatio;
        }

        public final Float getInitialVelocity() {
            return this.initialVelocity;
        }

        public final float getStiffness() {
            return this.stiffness;
        }

        public int hashCode() {
            int iHashCode = ((Float.hashCode(this.dampingRatio) * 31) + Float.hashCode(this.stiffness)) * 31;
            Float f10 = this.initialVelocity;
            return iHashCode + (f10 == null ? 0 : f10.hashCode());
        }

        public String toString() {
            return "Spring(dampingRatio=" + this.dampingRatio + ", stiffness=" + this.stiffness + ", initialVelocity=" + this.initialVelocity + ")";
        }

        public /* synthetic */ Spring(float f10, float f11, Float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0.75f : f10, (i10 & 2) != 0 ? 380.0f : f11, (i10 & 4) != 0 ? null : f12);
        }

        public Spring(float f10, float f11, Float f12) {
            super(null);
            this.dampingRatio = f10;
            this.stiffness = f11;
            this.initialVelocity = f12;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec$Tween;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "durationMs", "", "delayMs", "easing", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "<init>", "(IILcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;)V", "getDurationMs", "()I", "getDelayMs", "getEasing", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tween extends TransitionSpec {
        public static final int $stable = 0;
        private final int delayMs;
        private final int durationMs;
        private final TransitionEasing easing;

        public Tween() {
            this(0, 0, null, 7, null);
        }

        public static /* synthetic */ Tween copy$default(Tween tween, int i10, int i11, TransitionEasing transitionEasing, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = tween.durationMs;
            }
            if ((i12 & 2) != 0) {
                i11 = tween.delayMs;
            }
            if ((i12 & 4) != 0) {
                transitionEasing = tween.easing;
            }
            return tween.copy(i10, i11, transitionEasing);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDelayMs() {
            return this.delayMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TransitionEasing getEasing() {
            return this.easing;
        }

        public final Tween copy(int durationMs, int delayMs, TransitionEasing easing) {
            Intrinsics.checkNotNullParameter(easing, "easing");
            return new Tween(durationMs, delayMs, easing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tween)) {
                return false;
            }
            Tween tween = (Tween) other;
            return this.durationMs == tween.durationMs && this.delayMs == tween.delayMs && this.easing == tween.easing;
        }

        public final int getDelayMs() {
            return this.delayMs;
        }

        public final int getDurationMs() {
            return this.durationMs;
        }

        public final TransitionEasing getEasing() {
            return this.easing;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.durationMs) * 31) + Integer.hashCode(this.delayMs)) * 31) + this.easing.hashCode();
        }

        public String toString() {
            return "Tween(durationMs=" + this.durationMs + ", delayMs=" + this.delayMs + ", easing=" + this.easing + ")";
        }

        public /* synthetic */ Tween(int i10, int i11, TransitionEasing transitionEasing, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? TransitionEasing.EaseInOut : transitionEasing);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Tween(int i10, int i11, TransitionEasing easing) {
            super(null);
            Intrinsics.checkNotNullParameter(easing, "easing");
            this.durationMs = i10;
            this.delayMs = i11;
            this.easing = easing;
        }
    }

    public /* synthetic */ TransitionSpec(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TransitionSpec() {
    }
}
