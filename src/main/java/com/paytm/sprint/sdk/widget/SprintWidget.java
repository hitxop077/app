package com.paytm.sprint.sdk.widget;

import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.engine.LayoutParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/widget/SprintWidget;", "", "<init>", "()V", "prepare", "Lcom/paytm/sprint/sdk/widget/SprintWidgetHandle;", "layoutJson", "", "sourceTag", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintWidget {
    public static final int $stable = 0;
    public static final SprintWidget INSTANCE = new SprintWidget();

    private SprintWidget() {
    }

    public static /* synthetic */ SprintWidgetHandle prepare$default(SprintWidget sprintWidget, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return sprintWidget.prepare(str, str2);
    }

    public final SprintWidgetHandle prepare(String layoutJson, String sourceTag) {
        Intrinsics.checkNotNullParameter(layoutJson, "layoutJson");
        try {
            LayoutComponent layoutComponentCreateLayoutComponent = LayoutParser.INSTANCE.createLayoutComponent(layoutJson);
            if (layoutComponentCreateLayoutComponent != null) {
                return new SprintWidgetHandle(layoutComponentCreateLayoutComponent, sourceTag);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
