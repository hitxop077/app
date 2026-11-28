package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a2\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"dispatchSimpleNudgeActionDeeplinkIfPresent", "", "dispatcher", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "deeplinkTemplate", "", "componentPath", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SimpleNudgeActionDispatchKt {
    public static final Object dispatchSimpleNudgeActionDeeplinkIfPresent(ActionDispatcher actionDispatcher, BindsValue bindsValue, String str, String str2, Continuation<? super Unit> continuation) {
        if (actionDispatcher == null || str == null || StringsKt.isBlank(str)) {
            return Unit.INSTANCE;
        }
        String string = StringsKt.trim((CharSequence) bindsValue.resolveString(str)).toString();
        if (string.length() == 0) {
            return Unit.INSTANCE;
        }
        Object objDispatch$default = ActionDispatcher.dispatch$default(actionDispatcher, new Action.OpenSprintDeeplink(string, (String) null, (List) null, (List) null, 14, (DefaultConstructorMarker) null), null, str2, null, bindsValue, continuation, 10, null);
        return objDispatch$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDispatch$default : Unit.INSTANCE;
    }
}
