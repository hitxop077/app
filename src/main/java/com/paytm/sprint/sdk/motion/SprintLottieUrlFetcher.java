package com.paytm.sprint.sdk.motion;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintLottieUrlFetcher;", "", "<init>", "()V", "fetchUrlBytes", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintLottieUrlFetcher {
    public static final int $stable = 0;
    public static final SprintLottieUrlFetcher INSTANCE = new SprintLottieUrlFetcher();

    private SprintLottieUrlFetcher() {
    }

    public final Object fetchUrlBytes(String str, Continuation<? super byte[]> continuation) {
        return SprintMotionUrlFetcher.INSTANCE.fetchUrlBytes(str, continuation);
    }
}
