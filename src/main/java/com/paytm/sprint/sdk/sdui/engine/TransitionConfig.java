package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u0001B½\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010>\u001a\u00020\u0012HÆ\u0003J\t\u0010?\u001a\u00020\u0014HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010E\u001a\u00020\u001cHÆ\u0003JÁ\u0001\u0010F\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u001cHÆ\u0001J\u0013\u0010G\u001a\u00020\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\u0014HÖ\u0001J\t\u0010J\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u0016\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006K"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;", "", "properties", "", "Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;", "trigger", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;", "spec", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "values", "Lkotlinx/serialization/json/JsonPrimitive;", "keyframes", "Lcom/paytm/sprint/sdk/sdui/engine/Keyframe;", "interpolator", "Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;", "numberFormat", "", SFConstants.LOOP, "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "delayMs", "", "staggerIndex", "target", "id", "onFinish", "Lkotlinx/serialization/json/JsonElement;", "skipWhen", "respectReducedMotion", "", "<init>", "(Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Z)V", "getProperties", "()Ljava/util/List;", "getTrigger", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;", "getSpec", "()Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "getValues", "getKeyframes", "getInterpolator", "()Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;", "getNumberFormat", "()Ljava/lang/String;", "getLoop", "()Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "getDelayMs", "()I", "getStaggerIndex", "getTarget", "getId", "getOnFinish", "()Lkotlinx/serialization/json/JsonElement;", "getSkipWhen", "getRespectReducedMotion", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransitionConfig {
    public static final int $stable = 0;
    private final int delayMs;
    private final String id;
    private final TextInterpolator interpolator;
    private final List<Keyframe> keyframes;
    private final LoopConfig loop;
    private final String numberFormat;
    private final JsonElement onFinish;
    private final List<AnimatableProperty> properties;
    private final boolean respectReducedMotion;
    private final String skipWhen;
    private final TransitionSpec spec;
    private final String staggerIndex;
    private final String target;
    private final TransitionTrigger trigger;
    private final List<JsonPrimitive> values;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionConfig(List<? extends AnimatableProperty> properties, TransitionTrigger trigger, TransitionSpec transitionSpec, List<? extends JsonPrimitive> list, List<Keyframe> list2, TextInterpolator interpolator, String str, LoopConfig loop, int i10, String str2, String target, String str3, JsonElement jsonElement, String str4, boolean z10) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(target, "target");
        this.properties = properties;
        this.trigger = trigger;
        this.spec = transitionSpec;
        this.values = list;
        this.keyframes = list2;
        this.interpolator = interpolator;
        this.numberFormat = str;
        this.loop = loop;
        this.delayMs = i10;
        this.staggerIndex = str2;
        this.target = target;
        this.id = str3;
        this.onFinish = jsonElement;
        this.skipWhen = str4;
        this.respectReducedMotion = z10;
    }

    public final List<AnimatableProperty> component1() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStaggerIndex() {
        return this.staggerIndex;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final JsonElement getOnFinish() {
        return this.onFinish;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSkipWhen() {
        return this.skipWhen;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getRespectReducedMotion() {
        return this.respectReducedMotion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TransitionTrigger getTrigger() {
        return this.trigger;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TransitionSpec getSpec() {
        return this.spec;
    }

    public final List<JsonPrimitive> component4() {
        return this.values;
    }

    public final List<Keyframe> component5() {
        return this.keyframes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextInterpolator getInterpolator() {
        return this.interpolator;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNumberFormat() {
        return this.numberFormat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LoopConfig getLoop() {
        return this.loop;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getDelayMs() {
        return this.delayMs;
    }

    public final TransitionConfig copy(List<? extends AnimatableProperty> properties, TransitionTrigger trigger, TransitionSpec spec, List<? extends JsonPrimitive> values, List<Keyframe> keyframes, TextInterpolator interpolator, String numberFormat, LoopConfig loop, int delayMs, String staggerIndex, String target, String id2, JsonElement onFinish, String skipWhen, boolean respectReducedMotion) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(target, "target");
        return new TransitionConfig(properties, trigger, spec, values, keyframes, interpolator, numberFormat, loop, delayMs, staggerIndex, target, id2, onFinish, skipWhen, respectReducedMotion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransitionConfig)) {
            return false;
        }
        TransitionConfig transitionConfig = (TransitionConfig) other;
        return Intrinsics.areEqual(this.properties, transitionConfig.properties) && this.trigger == transitionConfig.trigger && Intrinsics.areEqual(this.spec, transitionConfig.spec) && Intrinsics.areEqual(this.values, transitionConfig.values) && Intrinsics.areEqual(this.keyframes, transitionConfig.keyframes) && this.interpolator == transitionConfig.interpolator && Intrinsics.areEqual(this.numberFormat, transitionConfig.numberFormat) && Intrinsics.areEqual(this.loop, transitionConfig.loop) && this.delayMs == transitionConfig.delayMs && Intrinsics.areEqual(this.staggerIndex, transitionConfig.staggerIndex) && Intrinsics.areEqual(this.target, transitionConfig.target) && Intrinsics.areEqual(this.id, transitionConfig.id) && Intrinsics.areEqual(this.onFinish, transitionConfig.onFinish) && Intrinsics.areEqual(this.skipWhen, transitionConfig.skipWhen) && this.respectReducedMotion == transitionConfig.respectReducedMotion;
    }

    public final int getDelayMs() {
        return this.delayMs;
    }

    public final String getId() {
        return this.id;
    }

    public final TextInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final List<Keyframe> getKeyframes() {
        return this.keyframes;
    }

    public final LoopConfig getLoop() {
        return this.loop;
    }

    public final String getNumberFormat() {
        return this.numberFormat;
    }

    public final JsonElement getOnFinish() {
        return this.onFinish;
    }

    public final List<AnimatableProperty> getProperties() {
        return this.properties;
    }

    public final boolean getRespectReducedMotion() {
        return this.respectReducedMotion;
    }

    public final String getSkipWhen() {
        return this.skipWhen;
    }

    public final TransitionSpec getSpec() {
        return this.spec;
    }

    public final String getStaggerIndex() {
        return this.staggerIndex;
    }

    public final String getTarget() {
        return this.target;
    }

    public final TransitionTrigger getTrigger() {
        return this.trigger;
    }

    public final List<JsonPrimitive> getValues() {
        return this.values;
    }

    public int hashCode() {
        int iHashCode = ((this.properties.hashCode() * 31) + this.trigger.hashCode()) * 31;
        TransitionSpec transitionSpec = this.spec;
        int iHashCode2 = (iHashCode + (transitionSpec == null ? 0 : transitionSpec.hashCode())) * 31;
        List<JsonPrimitive> list = this.values;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Keyframe> list2 = this.keyframes;
        int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.interpolator.hashCode()) * 31;
        String str = this.numberFormat;
        int iHashCode5 = (((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.loop.hashCode()) * 31) + Integer.hashCode(this.delayMs)) * 31;
        String str2 = this.staggerIndex;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.target.hashCode()) * 31;
        String str3 = this.id;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JsonElement jsonElement = this.onFinish;
        int iHashCode8 = (iHashCode7 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str4 = this.skipWhen;
        return ((iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.respectReducedMotion);
    }

    public String toString() {
        return "TransitionConfig(properties=" + this.properties + ", trigger=" + this.trigger + ", spec=" + this.spec + ", values=" + this.values + ", keyframes=" + this.keyframes + ", interpolator=" + this.interpolator + ", numberFormat=" + this.numberFormat + ", loop=" + this.loop + ", delayMs=" + this.delayMs + ", staggerIndex=" + this.staggerIndex + ", target=" + this.target + ", id=" + this.id + ", onFinish=" + this.onFinish + ", skipWhen=" + this.skipWhen + ", respectReducedMotion=" + this.respectReducedMotion + ")";
    }

    public /* synthetic */ TransitionConfig(List list, TransitionTrigger transitionTrigger, TransitionSpec transitionSpec, List list2, List list3, TextInterpolator textInterpolator, String str, LoopConfig loopConfig, int i10, String str2, String str3, String str4, JsonElement jsonElement, String str5, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? TransitionTrigger.OnBindingChange : transitionTrigger, (i11 & 4) != 0 ? null : transitionSpec, (i11 & 8) != 0 ? null : list2, (i11 & 16) != 0 ? null : list3, (i11 & 32) != 0 ? TextInterpolator.None : textInterpolator, (i11 & 64) != 0 ? null : str, (i11 & 128) != 0 ? LoopConfig.None.INSTANCE : loopConfig, (i11 & 256) != 0 ? 0 : i10, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str2, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "self" : str3, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i11 & 4096) != 0 ? null : jsonElement, (i11 & 8192) == 0 ? str5 : null, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? true : z10);
    }
}
