package com.paytm.sprint.sdk.navigation;

import com.paytm.sprint.sdk.platform.PlatformContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegate;", "", "handleDeeplink", "", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "url", "", "(Lcom/paytm/sprint/sdk/platform/PlatformContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintNavigationDelegate {
    Object handleDeeplink(PlatformContext platformContext, String str, Continuation<? super Boolean> continuation);
}
