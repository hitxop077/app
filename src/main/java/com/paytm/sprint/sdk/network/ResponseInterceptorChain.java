package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.debug.WarningsSnapshotBuilder;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/network/ResponseInterceptorChain;", "", "<init>", "()V", "interceptors", "", "Lcom/paytm/sprint/sdk/network/SprintResponseInterceptor;", "add", "", "interceptor", "apply", "Lkotlinx/serialization/json/JsonElement;", "document", "context", "Lcom/paytm/sprint/sdk/network/SprintResponseContext;", "isEmpty", "", "size", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponseInterceptorChain {
    public static final int $stable = 8;
    private final List<SprintResponseInterceptor> interceptors = new ArrayList();

    public final void add(SprintResponseInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptors.add(interceptor);
    }

    public final JsonElement apply(JsonElement document, SprintResponseContext context) {
        JsonElement jsonElementIntercept;
        JsonElement document2 = document;
        Intrinsics.checkNotNullParameter(document2, "document");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.interceptors.isEmpty()) {
            return document2;
        }
        long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (SprintResponseInterceptor sprintResponseInterceptor : this.interceptors) {
            if (sprintResponseInterceptor.appliesTo(context)) {
                try {
                    jsonElementIntercept = sprintResponseInterceptor.intercept(document2, context);
                } catch (Exception unused) {
                    jsonElementIntercept = document2;
                }
                String simpleName = Reflection.getOrCreateKotlinClass(sprintResponseInterceptor.getClass()).getSimpleName();
                if (simpleName == null) {
                    simpleName = "ResponseInterceptor";
                }
                arrayList.add(simpleName);
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.INFO;
                if (sprintLogger.isEnabled(level) && jsonElementIntercept != document2 && sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, WarningsSnapshotBuilder.TAG_INTERCEPTOR, "response " + Reflection.getOrCreateKotlinClass(sprintResponseInterceptor.getClass()).getSimpleName() + " transformed payload docType=" + context.getDocumentType() + " hashBefore=" + document2.hashCode() + " hashAfter=" + jsonElementIntercept.hashCode());
                }
                document2 = jsonElementIntercept;
            }
        }
        if (!arrayList.isEmpty()) {
            long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis() - jCurrentTimeMillis;
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.INFO;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, WarningsSnapshotBuilder.TAG_INTERCEPTOR, "response interceptors ran=[" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + "] docType=" + context.getDocumentType() + " durationMs=" + jCurrentTimeMillis2);
            }
        }
        return document2;
    }

    public final boolean isEmpty() {
        return this.interceptors.isEmpty();
    }

    public final int size() {
        return this.interceptors.size();
    }
}
