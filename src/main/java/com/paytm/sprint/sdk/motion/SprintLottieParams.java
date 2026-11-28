package com.paytm.sprint.sdk.motion;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintLottieParams;", "", SFMiYa.SOURCE_PARAM, "", SFConstants.AUTO_PLAY, "", SFConstants.LOOP, "speed", "", "fit", "<init>", "(Ljava/lang/String;ZZFLjava/lang/String;)V", "getSrc", "()Ljava/lang/String;", "getAutoplay", "()Z", "getLoop", "getSpeed", "()F", "getFit", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintLottieParams {
    public static final int $stable = 0;
    private final boolean autoplay;
    private final String fit;
    private final boolean loop;
    private final float speed;
    private final String src;

    public SprintLottieParams(String src, boolean z10, boolean z11, float f10, String str) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.src = src;
        this.autoplay = z10;
        this.loop = z11;
        this.speed = f10;
        this.fit = str;
    }

    public static /* synthetic */ SprintLottieParams copy$default(SprintLottieParams sprintLottieParams, String str, boolean z10, boolean z11, float f10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sprintLottieParams.src;
        }
        if ((i10 & 2) != 0) {
            z10 = sprintLottieParams.autoplay;
        }
        if ((i10 & 4) != 0) {
            z11 = sprintLottieParams.loop;
        }
        if ((i10 & 8) != 0) {
            f10 = sprintLottieParams.speed;
        }
        if ((i10 & 16) != 0) {
            str2 = sprintLottieParams.fit;
        }
        String str3 = str2;
        boolean z12 = z11;
        return sprintLottieParams.copy(str, z10, z12, f10, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAutoplay() {
        return this.autoplay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLoop() {
        return this.loop;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFit() {
        return this.fit;
    }

    public final SprintLottieParams copy(String src, boolean autoplay, boolean loop, float speed, String fit) {
        Intrinsics.checkNotNullParameter(src, "src");
        return new SprintLottieParams(src, autoplay, loop, speed, fit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintLottieParams)) {
            return false;
        }
        SprintLottieParams sprintLottieParams = (SprintLottieParams) other;
        return Intrinsics.areEqual(this.src, sprintLottieParams.src) && this.autoplay == sprintLottieParams.autoplay && this.loop == sprintLottieParams.loop && Float.compare(this.speed, sprintLottieParams.speed) == 0 && Intrinsics.areEqual(this.fit, sprintLottieParams.fit);
    }

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final String getFit() {
        return this.fit;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final String getSrc() {
        return this.src;
    }

    public int hashCode() {
        int iHashCode = ((((((this.src.hashCode() * 31) + Boolean.hashCode(this.autoplay)) * 31) + Boolean.hashCode(this.loop)) * 31) + Float.hashCode(this.speed)) * 31;
        String str = this.fit;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SprintLottieParams(src=" + this.src + ", autoplay=" + this.autoplay + ", loop=" + this.loop + ", speed=" + this.speed + ", fit=" + this.fit + ")";
    }
}
