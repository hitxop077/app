package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ViewportHolder;", "", "<init>", "()V", "", "<set-?>", "topPx$delegate", "Landroidx/compose/runtime/FjjWA4N;", "getTopPx", "()F", "setTopPx", "(F)V", "topPx", "", "heightPx$delegate", "getHeightPx", "()I", "setHeightPx", "(I)V", "heightPx", "", "positioned$delegate", "getPositioned", "()Z", "setPositioned", "(Z)V", "positioned", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewportHolder {

    /* JADX INFO: renamed from: topPx$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.FjjWA4N topPx = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Float.valueOf(0.0f), null, 2, null);

    /* JADX INFO: renamed from: heightPx$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.FjjWA4N heightPx = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);

    /* JADX INFO: renamed from: positioned$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.FjjWA4N positioned = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);

    public final int getHeightPx() {
        return ((Number) this.heightPx.getValue()).intValue();
    }

    public final boolean getPositioned() {
        return ((Boolean) this.positioned.getValue()).booleanValue();
    }

    public final float getTopPx() {
        return ((Number) this.topPx.getValue()).floatValue();
    }

    public final void setHeightPx(int i10) {
        this.heightPx.setValue(Integer.valueOf(i10));
    }

    public final void setPositioned(boolean z10) {
        this.positioned.setValue(Boolean.valueOf(z10));
    }

    public final void setTopPx(float f10) {
        this.topPx.setValue(Float.valueOf(f10));
    }
}
