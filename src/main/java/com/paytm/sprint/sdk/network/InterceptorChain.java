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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/network/InterceptorChain;", "", "<init>", "()V", "domainInterceptors", "", "Lcom/paytm/sprint/sdk/network/SprintDomainRequestInterceptor;", "regularInterceptors", "Lcom/paytm/sprint/sdk/network/SprintRequestInterceptor;", "addDomainInterceptor", "", "interceptor", "addInterceptor", "apply", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "request", "isEmpty", "", "size", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterceptorChain {
    public static final int $stable = 8;
    private final List<SprintDomainRequestInterceptor> domainInterceptors = new ArrayList();
    private final List<SprintRequestInterceptor> regularInterceptors = new ArrayList();

    public final void addDomainInterceptor(SprintDomainRequestInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.domainInterceptors.add(interceptor);
    }

    public final void addInterceptor(SprintRequestInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.regularInterceptors.add(interceptor);
    }

    public final NetworkRequest apply(NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.domainInterceptors.isEmpty() && this.regularInterceptors.isEmpty()) {
            return request;
        }
        long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        NetworkRequest networkRequestIntercept = request;
        for (SprintDomainRequestInterceptor sprintDomainRequestInterceptor : this.domainInterceptors) {
            if (sprintDomainRequestInterceptor.matches(networkRequestIntercept.getUrl())) {
                networkRequestIntercept = sprintDomainRequestInterceptor.intercept(networkRequestIntercept);
                String simpleName = Reflection.getOrCreateKotlinClass(sprintDomainRequestInterceptor.getClass()).getSimpleName();
                if (simpleName == null) {
                    simpleName = "DomainInterceptor";
                }
                arrayList.add(simpleName);
            }
        }
        NetworkRequest networkRequestIntercept2 = networkRequestIntercept;
        for (SprintRequestInterceptor sprintRequestInterceptor : this.regularInterceptors) {
            networkRequestIntercept2 = sprintRequestInterceptor.intercept(networkRequestIntercept2);
            String simpleName2 = Reflection.getOrCreateKotlinClass(sprintRequestInterceptor.getClass()).getSimpleName();
            if (simpleName2 == null) {
                simpleName2 = "Interceptor";
            }
            arrayList.add(simpleName2);
        }
        if (!arrayList.isEmpty()) {
            long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis() - jCurrentTimeMillis;
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.INFO;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, WarningsSnapshotBuilder.TAG_INTERCEPTOR, "request interceptors ran=[" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + "] urlHash=" + request.getUrl().hashCode() + " durationMs=" + jCurrentTimeMillis2);
            }
        }
        return networkRequestIntercept2;
    }

    public final boolean isEmpty() {
        return this.domainInterceptors.isEmpty() && this.regularInterceptors.isEmpty();
    }

    public final int size() {
        return this.domainInterceptors.size() + this.regularInterceptors.size();
    }
}
