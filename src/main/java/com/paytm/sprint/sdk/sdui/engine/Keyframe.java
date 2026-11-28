package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/Keyframe;", "", "at", "", "value", "Lkotlinx/serialization/json/JsonPrimitive;", "easing", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "<init>", "(FLkotlinx/serialization/json/JsonPrimitive;Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;)V", "getAt", "()F", "getValue", "()Lkotlinx/serialization/json/JsonPrimitive;", "getEasing", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Keyframe {
    public static final int $stable = 0;
    private final float at;
    private final TransitionEasing easing;
    private final JsonPrimitive value;

    public Keyframe(float f10, JsonPrimitive value, TransitionEasing transitionEasing) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.at = f10;
        this.value = value;
        this.easing = transitionEasing;
    }

    public static /* synthetic */ Keyframe copy$default(Keyframe keyframe, float f10, JsonPrimitive jsonPrimitive, TransitionEasing transitionEasing, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = keyframe.at;
        }
        if ((i10 & 2) != 0) {
            jsonPrimitive = keyframe.value;
        }
        if ((i10 & 4) != 0) {
            transitionEasing = keyframe.easing;
        }
        return keyframe.copy(f10, jsonPrimitive, transitionEasing);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonPrimitive getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TransitionEasing getEasing() {
        return this.easing;
    }

    public final Keyframe copy(float at2, JsonPrimitive value, TransitionEasing easing) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Keyframe(at2, value, easing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Keyframe)) {
            return false;
        }
        Keyframe keyframe = (Keyframe) other;
        return Float.compare(this.at, keyframe.at) == 0 && Intrinsics.areEqual(this.value, keyframe.value) && this.easing == keyframe.easing;
    }

    public final float getAt() {
        return this.at;
    }

    public final TransitionEasing getEasing() {
        return this.easing;
    }

    public final JsonPrimitive getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.at) * 31) + this.value.hashCode()) * 31;
        TransitionEasing transitionEasing = this.easing;
        return iHashCode + (transitionEasing == null ? 0 : transitionEasing.hashCode());
    }

    public String toString() {
        return "Keyframe(at=" + this.at + ", value=" + this.value + ", easing=" + this.easing + ")";
    }

    public /* synthetic */ Keyframe(float f10, JsonPrimitive jsonPrimitive, TransitionEasing transitionEasing, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, jsonPrimitive, (i10 & 4) != 0 ? null : transitionEasing);
    }
}
