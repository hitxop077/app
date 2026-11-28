package com.paytm.sprint.sdk.network;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/network/SprintResponseInterceptor;", "", "appliesTo", "", "context", "Lcom/paytm/sprint/sdk/network/SprintResponseContext;", "intercept", "Lkotlinx/serialization/json/JsonElement;", "document", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintResponseInterceptor {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean appliesTo(SprintResponseInterceptor sprintResponseInterceptor, SprintResponseContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return true;
        }
    }

    boolean appliesTo(SprintResponseContext context);

    JsonElement intercept(JsonElement document, SprintResponseContext context);
}
