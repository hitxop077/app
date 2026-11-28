package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0083\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SprintRipple;", "Landroidx/compose/foundation/Kuh1mAB7;", "", "bounded", "Lfxz8mb/GU39Hcg;", "radius", "Landroidx/compose/ui/graphics/ANa7XE;", "color", "", "alpha", "<init>", "(ZFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Z", "component2-D9Ej5fM", "()F", "component2", "component3-0d7_KjU", "()J", "component3", "component4", "Landroidx/compose/foundation/interaction/Lx1jI;", "interactionSource", "Landroidx/compose/ui/node/JQAVH;", "create", "(Landroidx/compose/foundation/interaction/Lx1jI;)Landroidx/compose/ui/node/JQAVH;", "copy-xT4_qwU", "(ZFJF)Lcom/paytm/sprint/sdk/sdui/engine/SprintRipple;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "F", "J", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class SprintRipple implements androidx.compose.foundation.Kuh1mAB7 {
    private final float alpha;
    private final boolean bounded;
    private final long color;
    private final float radius;

    public /* synthetic */ SprintRipple(boolean z10, float f10, long j10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, j10, f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final boolean getBounded() {
        return this.bounded;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    private final float getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    private final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: copy-xT4_qwU$default, reason: not valid java name */
    public static /* synthetic */ SprintRipple m375copyxT4_qwU$default(SprintRipple sprintRipple, boolean z10, float f10, long j10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = sprintRipple.bounded;
        }
        if ((i10 & 2) != 0) {
            f10 = sprintRipple.radius;
        }
        if ((i10 & 4) != 0) {
            j10 = sprintRipple.color;
        }
        if ((i10 & 8) != 0) {
            f11 = sprintRipple.alpha;
        }
        float f12 = f11;
        return sprintRipple.m376copyxT4_qwU(z10, f10, j10, f12);
    }

    /* JADX INFO: renamed from: copy-xT4_qwU, reason: not valid java name */
    public final SprintRipple m376copyxT4_qwU(boolean bounded, float radius, long color, float alpha) {
        return new SprintRipple(bounded, radius, color, alpha, null);
    }

    @Override // androidx.compose.foundation.Kuh1mAB7
    public androidx.compose.ui.node.JQAVH create(androidx.compose.foundation.interaction.Lx1jI interactionSource) {
        Intrinsics.checkNotNullParameter(interactionSource, "interactionSource");
        androidx.compose.ui.graphics.IDClkQ0 iDClkQ0 = new androidx.compose.ui.graphics.IDClkQ0() { // from class: com.paytm.sprint.sdk.sdui.engine.SprintRipple$create$producer$1
            @Override // androidx.compose.ui.graphics.IDClkQ0
            /* JADX INFO: renamed from: invoke-0d7_KjU */
            public final long mo143invoke0d7_KjU() {
                return this.this$0.color;
            }
        };
        float f10 = this.alpha;
        final androidx.compose.material.ripple.W7Cnq5 w7Cnq5 = new androidx.compose.material.ripple.W7Cnq5(f10, f10, f10, f10);
        return androidx.compose.material.ripple.SFMiYa.eLbhX59K(interactionSource, this.bounded, this.radius, iDClkQ0, new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.GYgUjW6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SprintRipple.create$lambda$0(w7Cnq5);
            }
        });
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintRipple)) {
            return false;
        }
        SprintRipple sprintRipple = (SprintRipple) other;
        return this.bounded == sprintRipple.bounded && fxz8mb.GU39Hcg.uTIfLNK0(this.radius, sprintRipple.radius) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.color, sprintRipple.color) && Float.compare(this.alpha, sprintRipple.alpha) == 0;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.bounded) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.radius)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.color)) * 31) + Float.hashCode(this.alpha);
    }

    @Override // androidx.compose.foundation.QLaNltKD
    @Deprecated(level = DeprecationLevel.ERROR, message = "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com")
    public /* bridge */ /* synthetic */ androidx.compose.foundation.YcaGN rememberUpdatedInstance(androidx.compose.foundation.interaction.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        return super.rememberUpdatedInstance(lx1jI, sFMiYa, i10);
    }

    public String toString() {
        return "SprintRipple(bounded=" + this.bounded + ", radius=" + fxz8mb.GU39Hcg.yxejkub(this.radius) + ", color=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.color) + ", alpha=" + this.alpha + ")";
    }

    private SprintRipple(boolean z10, float f10, long j10, float f11) {
        this.bounded = z10;
        this.radius = f10;
        this.color = j10;
        this.alpha = f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.material.ripple.W7Cnq5 create$lambda$0(androidx.compose.material.ripple.W7Cnq5 w7Cnq5) {
        return w7Cnq5;
    }
}
