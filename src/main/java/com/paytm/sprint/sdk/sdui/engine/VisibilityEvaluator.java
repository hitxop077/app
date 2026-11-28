package com.paytm.sprint.sdk.sdui.engine;

import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.paytm.sprint.sdk.sdui.actions.ExpressionEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/VisibilityEvaluator;", "", "<init>", "()V", "evaluateConditionVisibility", "", "visibility", "Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "shouldShowLazyListScrollIndicator", "config", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "listItemCount", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisibilityEvaluator {
    public static final int $stable = 0;
    public static final VisibilityEvaluator INSTANCE = new VisibilityEvaluator();

    private VisibilityEvaluator() {
    }

    public final boolean shouldShowLazyListScrollIndicator(LayoutComponent.LazyListScrollIndicator config, BindsValue bindValue, int listItemCount) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        VisibilityConfig visibility = config.getVisibility();
        if (visibility == null) {
            return true;
        }
        return evaluateConditionVisibility(visibility, bindValue.withLazyListScrollIndicatorContext(listItemCount));
    }

    public final boolean evaluateConditionVisibility(VisibilityConfig visibility, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (visibility == null) {
            return true;
        }
        String condition = visibility.getCondition();
        if (StringsKt.equals(condition, "true", true)) {
            return true;
        }
        if (StringsKt.equals(condition, SDKConstants.FALSE, true)) {
            return false;
        }
        ExpressionEvaluator expressionEvaluator = ExpressionEvaluator.INSTANCE;
        if (expressionEvaluator.hasTemplates(condition)) {
            return ExpressionEvaluator.evaluate$default(expressionEvaluator, condition, bindValue, (String) null, 4, (Object) null);
        }
        String strResolveString = bindValue.resolveString(condition);
        if (StringsKt.contains$default((CharSequence) strResolveString, (CharSequence) lOwuPvixBgDWa.YMxEpFXOXL, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strResolveString, (CharSequence) "}", false, 2, (Object) null)) {
            return false;
        }
        if (StringsKt.equals(strResolveString, "true", true)) {
            return true;
        }
        return (StringsKt.equals(strResolveString, SDKConstants.FALSE, true) || StringsKt.isBlank(strResolveString) || Intrinsics.areEqual(strResolveString, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) || Intrinsics.areEqual(strResolveString, "0")) ? false : true;
    }
}
