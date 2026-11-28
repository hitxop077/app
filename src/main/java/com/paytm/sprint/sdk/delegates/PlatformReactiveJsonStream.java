package com.paytm.sprint.sdk.delegates;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonElement;", "", "onEach", "Lkotlinx/coroutines/IDClkQ0;", "startCollect", "(Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/IDClkQ0;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PlatformReactiveJsonStream {
    IDClkQ0 startCollect(QLaNltKD scope, Function1<? super JsonElement, Unit> onEach);
}
