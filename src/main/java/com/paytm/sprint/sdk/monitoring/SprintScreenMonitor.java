package com.paytm.sprint.sdk.monitoring;

import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J*\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H&J(\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/monitoring/SprintScreenMonitor;", "", "onCacheCycleStart", "", "onCacheCycleComplete", "success", "", "durationMs", "", "onNetworkCycleStart", "onNetworkCycleComplete", "onRenderComplete", "cycle", "Lcom/paytm/sprint/sdk/monitoring/RenderCycle;", "logCacheFetch", "url", "", "cacheType", "Lcom/paytm/sprint/sdk/cache/CacheType;", "logNetworkFetch", "logRenderCycle", "componentCount", "", "onPrefetchComplete", "requested", DataTraceBuffer.STATUS_SEEDED, "failed", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintScreenMonitor {
    void logCacheFetch(String url, boolean success, long durationMs, CacheType cacheType);

    void logNetworkFetch(String url, boolean success, long durationMs);

    void logRenderCycle(RenderCycle cycle, int componentCount);

    void onCacheCycleComplete(boolean success, long durationMs);

    void onCacheCycleStart();

    void onNetworkCycleComplete(boolean success, long durationMs);

    void onNetworkCycleStart();

    void onPrefetchComplete(int requested, int seeded, int failed, long durationMs);

    void onRenderComplete(RenderCycle cycle);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onPrefetchComplete(SprintScreenMonitor sprintScreenMonitor, int i10, int i11, int i12, long j10) {
        }
    }
}
