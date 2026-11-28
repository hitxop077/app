package com.paytm.sprint.sdk.navigation;

import com.paytm.sprint.sdk.platform.PlatformContext;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegateCallback;", "Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegate;", "<init>", "()V", "handleDeeplink", "", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "url", "", "callback", "Lcom/paytm/sprint/sdk/navigation/NavigationCallback;", "", "(Lcom/paytm/sprint/sdk/platform/PlatformContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SprintNavigationDelegateCallback implements SprintNavigationDelegate {
    public static final int $stable = 0;

    public static /* synthetic */ Object handleDeeplink$suspendImpl(SprintNavigationDelegateCallback sprintNavigationDelegateCallback, PlatformContext platformContext, String str, Continuation<? super Boolean> continuation) throws Throwable {
        final VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        sprintNavigationDelegateCallback.handleDeeplink(platformContext, str, new NavigationCallback() { // from class: com.paytm.sprint.sdk.navigation.SprintNavigationDelegateCallback$handleDeeplink$2$1
            @Override // com.paytm.sprint.sdk.navigation.NavigationCallback
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (vI3TfJlk.isActive()) {
                    SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
                }
            }

            @Override // com.paytm.sprint.sdk.navigation.NavigationCallback
            public void onSuccess(boolean handled) {
                if (vI3TfJlk.isActive()) {
                    vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.valueOf(handled)));
                }
            }
        });
        vI3TfJlk.wtGiK9b(new Function1<Throwable, Unit>() { // from class: com.paytm.sprint.sdk.navigation.SprintNavigationDelegateCallback$handleDeeplink$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }
        });
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // com.paytm.sprint.sdk.navigation.SprintNavigationDelegate
    public Object handleDeeplink(PlatformContext platformContext, String str, Continuation<? super Boolean> continuation) {
        return handleDeeplink$suspendImpl(this, platformContext, str, continuation);
    }

    public abstract void handleDeeplink(PlatformContext context, String url, NavigationCallback callback);
}
