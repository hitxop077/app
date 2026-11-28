package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/AnimationConfig;", "", "enter", "", "exit", "duration", "", "delay", "easing", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getEnter", "()Ljava/lang/String;", "getExit", "getDuration", "()I", "getDelay", "getEasing", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnimationConfig {
    public static final int $stable = 0;
    private final int delay;
    private final int duration;
    private final String easing;
    private final String enter;
    private final String exit;

    public AnimationConfig() {
        this(null, null, 0, 0, null, 31, null);
    }

    public static /* synthetic */ AnimationConfig copy$default(AnimationConfig animationConfig, String str, String str2, int i10, int i11, String str3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = animationConfig.enter;
        }
        if ((i12 & 2) != 0) {
            str2 = animationConfig.exit;
        }
        if ((i12 & 4) != 0) {
            i10 = animationConfig.duration;
        }
        if ((i12 & 8) != 0) {
            i11 = animationConfig.delay;
        }
        if ((i12 & 16) != 0) {
            str3 = animationConfig.easing;
        }
        String str4 = str3;
        int i13 = i10;
        return animationConfig.copy(str, str2, i13, i11, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnter() {
        return this.enter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExit() {
        return this.exit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDelay() {
        return this.delay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEasing() {
        return this.easing;
    }

    public final AnimationConfig copy(String enter, String exit, int duration, int delay, String easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        return new AnimationConfig(enter, exit, duration, delay, easing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimationConfig)) {
            return false;
        }
        AnimationConfig animationConfig = (AnimationConfig) other;
        return Intrinsics.areEqual(this.enter, animationConfig.enter) && Intrinsics.areEqual(this.exit, animationConfig.exit) && this.duration == animationConfig.duration && this.delay == animationConfig.delay && Intrinsics.areEqual(this.easing, animationConfig.easing);
    }

    public final int getDelay() {
        return this.delay;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getEasing() {
        return this.easing;
    }

    public final String getEnter() {
        return this.enter;
    }

    public final String getExit() {
        return this.exit;
    }

    public int hashCode() {
        String str = this.enter;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.exit;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.duration)) * 31) + Integer.hashCode(this.delay)) * 31) + this.easing.hashCode();
    }

    public String toString() {
        return "AnimationConfig(enter=" + this.enter + ", exit=" + this.exit + ", duration=" + this.duration + ", delay=" + this.delay + ", easing=" + this.easing + ")";
    }

    public AnimationConfig(String str, String str2, int i10, int i11, String easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        this.enter = str;
        this.exit = str2;
        this.duration = i10;
        this.delay = i11;
        this.easing = easing;
    }

    public /* synthetic */ AnimationConfig(String str, String str2, int i10, int i11, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? 300 : i10, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? "easeInOut" : str3);
    }
}
