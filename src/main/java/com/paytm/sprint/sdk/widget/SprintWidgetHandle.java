package com.paytm.sprint.sdk.widget;

import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/widget/SprintWidgetHandle;", "", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "sourceTag", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;)V", "getComponent$sprint_sdk_release", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSourceTag", "()Ljava/lang/String;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintWidgetHandle {
    public static final int $stable = 0;
    private final LayoutComponent component;
    private final String sourceTag;

    public SprintWidgetHandle(LayoutComponent component, String str) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
        this.sourceTag = str;
    }

    /* JADX INFO: renamed from: getComponent$sprint_sdk_release, reason: from getter */
    public final LayoutComponent getComponent() {
        return this.component;
    }

    public final String getSourceTag() {
        return this.sourceTag;
    }
}
