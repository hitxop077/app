package com.paytm.sprint.sdk.motion;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0015\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\u009d\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001J\u0013\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001a¨\u00060"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintRiveParams;", "", SFMiYa.SOURCE_PARAM, "", "artboard", "stateMachines", "", "fit", "alignment", SFConstants.AUTO_PLAY, "", "inputs", "", "textRuns", "dataBinding", "hardwareBitmap", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V", "getSrc", "()Ljava/lang/String;", "getArtboard", "getStateMachines", "()Ljava/util/List;", "getFit", "getAlignment", "getAutoplay", "()Z", "getInputs", "()Ljava/util/Map;", "getTextRuns", "getDataBinding", "getHardwareBitmap", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintRiveParams {
    public static final int $stable = 8;
    private final String alignment;
    private final String artboard;
    private final boolean autoplay;
    private final Map<String, String> dataBinding;
    private final String fit;
    private final boolean hardwareBitmap;
    private final Map<String, String> inputs;
    private final String src;
    private final List<String> stateMachines;
    private final Map<String, String> textRuns;

    public SprintRiveParams(String src, String str, List<String> stateMachines, String str2, String str3, boolean z10, Map<String, String> inputs, Map<String, String> textRuns, Map<String, String> dataBinding, boolean z11) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(stateMachines, "stateMachines");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(textRuns, "textRuns");
        Intrinsics.checkNotNullParameter(dataBinding, "dataBinding");
        this.src = src;
        this.artboard = str;
        this.stateMachines = stateMachines;
        this.fit = str2;
        this.alignment = str3;
        this.autoplay = z10;
        this.inputs = inputs;
        this.textRuns = textRuns;
        this.dataBinding = dataBinding;
        this.hardwareBitmap = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SprintRiveParams copy$default(SprintRiveParams sprintRiveParams, String str, String str2, List list, String str3, String str4, boolean z10, Map map, Map map2, Map map3, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sprintRiveParams.src;
        }
        if ((i10 & 2) != 0) {
            str2 = sprintRiveParams.artboard;
        }
        if ((i10 & 4) != 0) {
            list = sprintRiveParams.stateMachines;
        }
        if ((i10 & 8) != 0) {
            str3 = sprintRiveParams.fit;
        }
        if ((i10 & 16) != 0) {
            str4 = sprintRiveParams.alignment;
        }
        if ((i10 & 32) != 0) {
            z10 = sprintRiveParams.autoplay;
        }
        if ((i10 & 64) != 0) {
            map = sprintRiveParams.inputs;
        }
        if ((i10 & 128) != 0) {
            map2 = sprintRiveParams.textRuns;
        }
        if ((i10 & 256) != 0) {
            map3 = sprintRiveParams.dataBinding;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z11 = sprintRiveParams.hardwareBitmap;
        }
        Map map4 = map3;
        boolean z12 = z11;
        Map map5 = map;
        Map map6 = map2;
        String str5 = str4;
        boolean z13 = z10;
        return sprintRiveParams.copy(str, str2, list, str3, str5, z13, map5, map6, map4, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getHardwareBitmap() {
        return this.hardwareBitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArtboard() {
        return this.artboard;
    }

    public final List<String> component3() {
        return this.stateMachines;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFit() {
        return this.fit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final Map<String, String> component7() {
        return this.inputs;
    }

    public final Map<String, String> component8() {
        return this.textRuns;
    }

    public final Map<String, String> component9() {
        return this.dataBinding;
    }

    public final SprintRiveParams copy(String src, String artboard, List<String> stateMachines, String fit, String alignment, boolean autoplay, Map<String, String> inputs, Map<String, String> textRuns, Map<String, String> dataBinding, boolean hardwareBitmap) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(stateMachines, "stateMachines");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(textRuns, "textRuns");
        Intrinsics.checkNotNullParameter(dataBinding, "dataBinding");
        return new SprintRiveParams(src, artboard, stateMachines, fit, alignment, autoplay, inputs, textRuns, dataBinding, hardwareBitmap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintRiveParams)) {
            return false;
        }
        SprintRiveParams sprintRiveParams = (SprintRiveParams) other;
        return Intrinsics.areEqual(this.src, sprintRiveParams.src) && Intrinsics.areEqual(this.artboard, sprintRiveParams.artboard) && Intrinsics.areEqual(this.stateMachines, sprintRiveParams.stateMachines) && Intrinsics.areEqual(this.fit, sprintRiveParams.fit) && Intrinsics.areEqual(this.alignment, sprintRiveParams.alignment) && this.autoplay == sprintRiveParams.autoplay && Intrinsics.areEqual(this.inputs, sprintRiveParams.inputs) && Intrinsics.areEqual(this.textRuns, sprintRiveParams.textRuns) && Intrinsics.areEqual(this.dataBinding, sprintRiveParams.dataBinding) && this.hardwareBitmap == sprintRiveParams.hardwareBitmap;
    }

    public final String getAlignment() {
        return this.alignment;
    }

    public final String getArtboard() {
        return this.artboard;
    }

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final Map<String, String> getDataBinding() {
        return this.dataBinding;
    }

    public final String getFit() {
        return this.fit;
    }

    public final boolean getHardwareBitmap() {
        return this.hardwareBitmap;
    }

    public final Map<String, String> getInputs() {
        return this.inputs;
    }

    public final String getSrc() {
        return this.src;
    }

    public final List<String> getStateMachines() {
        return this.stateMachines;
    }

    public final Map<String, String> getTextRuns() {
        return this.textRuns;
    }

    public int hashCode() {
        int iHashCode = this.src.hashCode() * 31;
        String str = this.artboard;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.stateMachines.hashCode()) * 31;
        String str2 = this.fit;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.alignment;
        return ((((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.autoplay)) * 31) + this.inputs.hashCode()) * 31) + this.textRuns.hashCode()) * 31) + this.dataBinding.hashCode()) * 31) + Boolean.hashCode(this.hardwareBitmap);
    }

    public String toString() {
        return "SprintRiveParams(src=" + this.src + ", artboard=" + this.artboard + ", stateMachines=" + this.stateMachines + ", fit=" + this.fit + ", alignment=" + this.alignment + ", autoplay=" + this.autoplay + ", inputs=" + this.inputs + ", textRuns=" + this.textRuns + ", dataBinding=" + this.dataBinding + ", hardwareBitmap=" + this.hardwareBitmap + ")";
    }
}
