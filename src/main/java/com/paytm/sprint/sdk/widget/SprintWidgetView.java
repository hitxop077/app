package com.paytm.sprint.sdk.widget;

import android.content.Context;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.AbstractComposeView;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import fxz8mb.GU39Hcg;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0014\u001a\u00020\n2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0016¢\u0006\u0004\b\u0014\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0019\u0010\u001aR/\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\fR/\u0010&\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0010R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/paytm/sprint/sdk/widget/SprintWidgetView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "", "loaderHeightDp", "<init>", "(Landroid/content/Context;I)V", "Lcom/paytm/sprint/sdk/widget/SprintWidgetHandle;", "handle", "", "setHandle", "(Lcom/paytm/sprint/sdk/widget/SprintWidgetHandle;)V", "", "dataJson", "bind", "(Ljava/lang/String;)V", "key", "", "value", "setState", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "values", "(Ljava/util/Map;)V", "Content", "(Landroidx/compose/runtime/SFMiYa;I)V", "<set-?>", "handleState$delegate", "Landroidx/compose/runtime/FjjWA4N;", "getHandleState", "()Lcom/paytm/sprint/sdk/widget/SprintWidgetHandle;", "setHandleState", "handleState", "dataState$delegate", "getDataState", "()Ljava/lang/String;", "setDataState", "dataState", "Lfxz8mb/GU39Hcg;", "loaderHeight", "F", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "Lkotlin/Function0;", "loader", "Lkotlin/jvm/functions/Function2;", "getLoader", "()Lkotlin/jvm/functions/Function2;", "setLoader", "(Lkotlin/jvm/functions/Function2;)V", "", "animateHeightChanges", "Z", "getAnimateHeightChanges", "()Z", "setAnimateHeightChanges", "(Z)V", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintWidgetView extends AbstractComposeView {
    public static final int $stable = 8;
    private boolean animateHeightChanges;

    /* JADX INFO: renamed from: dataState$delegate, reason: from kotlin metadata */
    private final FjjWA4N dataState;

    /* JADX INFO: renamed from: handleState$delegate, reason: from kotlin metadata */
    private final FjjWA4N handleState;
    private Function2<? super SFMiYa, ? super Integer, Unit> loader;
    private final float loaderHeight;
    private final DefaultStateProvider stateProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintWidgetView(Context context, int i10) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handleState = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.dataState = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.loaderHeight = GU39Hcg.qLLw0g(i10);
        this.stateProvider = new DefaultStateProvider();
        setViewCompositionStrategy(A1EmNsWL.RFQ3AA8.aXYSYCVY);
    }

    private final String getDataState() {
        return (String) this.dataState.getValue();
    }

    private final SprintWidgetHandle getHandleState() {
        return (SprintWidgetHandle) this.handleState.getValue();
    }

    private final void setDataState(String str) {
        this.dataState.setValue(str);
    }

    private final void setHandleState(SprintWidgetHandle sprintWidgetHandle) {
        this.handleState.setValue(sprintWidgetHandle);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1173319431);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1173319431, i10, -1, "com.paytm.sprint.sdk.widget.SprintWidgetView.Content (SprintWidgetView.kt:75)");
        }
        SprintWidgetComposableKt.m418SprintWidgetAFY4PWA(getHandleState(), getDataState(), this.loaderHeight, null, this.animateHeightChanges, this.loader, this.stateProvider, sFMiYa, 0, 8);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final void bind(String dataJson) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        setDataState(dataJson);
    }

    public final boolean getAnimateHeightChanges() {
        return this.animateHeightChanges;
    }

    public final Function2<SFMiYa, Integer, Unit> getLoader() {
        return this.loader;
    }

    public final void setAnimateHeightChanges(boolean z10) {
        this.animateHeightChanges = z10;
    }

    public final void setHandle(SprintWidgetHandle handle) {
        setHandleState(handle);
    }

    public final void setLoader(Function2<? super SFMiYa, ? super Integer, Unit> function2) {
        this.loader = function2;
    }

    public final void setState(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.stateProvider.setValue(key, value);
    }

    public final void setState(Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
            this.stateProvider.setValue(entry.getKey(), entry.getValue());
        }
    }
}
