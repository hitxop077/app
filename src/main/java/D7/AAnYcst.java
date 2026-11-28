package D7;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst implements Serializable {
    public static final int $stable = 8;
    private transient long currentTraceStartResumeTime;
    private final String flowName;
    private final HashMap<String, String> traceDynamicAttributes;
    private long traceEndTime;
    private final String traceGroupName;
    private String traceName;
    private final String traceSessionId;
    private long traceStartTime;
    private long traceTime;

    public AAnYcst(String traceGroupName, String str, String flowName, String traceName) {
        Intrinsics.checkNotNullParameter(traceGroupName, "traceGroupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        this.traceGroupName = traceGroupName;
        this.traceSessionId = str;
        this.flowName = flowName;
        this.traceName = traceName;
        this.traceDynamicAttributes = new HashMap<>();
    }

    public final long getCurrentTraceStartResumeTime() {
        return this.currentTraceStartResumeTime;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final HashMap<String, String> getTraceDynamicAttributes() {
        return this.traceDynamicAttributes;
    }

    public final long getTraceEndTime() {
        return this.traceEndTime;
    }

    public final String getTraceGroupName() {
        return this.traceGroupName;
    }

    public final String getTraceName() {
        return this.traceName;
    }

    public final String getTraceSessionId() {
        return this.traceSessionId;
    }

    public final long getTraceStartTime() {
        return this.traceStartTime;
    }

    public final long getTraceTime() {
        return this.traceTime;
    }

    public void pauseTrace() {
        this.traceTime += System.currentTimeMillis() - this.currentTraceStartResumeTime;
    }

    public void pushTrace$android_module_utilityCommon_paytmRelease() {
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            lNd998wEszJ2B0a.aXYSYCVY(this);
        }
    }

    public final void putAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.traceDynamicAttributes.put(key, value);
    }

    public void resumeTrace() {
        this.currentTraceStartResumeTime = System.currentTimeMillis();
        System.currentTimeMillis();
    }

    public final void setCurrentTraceStartResumeTime(long j10) {
        this.currentTraceStartResumeTime = j10;
    }

    public final void setTraceEndTime(long j10) {
        this.traceEndTime = j10;
    }

    public final void setTraceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.traceName = str;
    }

    public final void setTraceStartTime(long j10) {
        this.traceStartTime = j10;
    }

    public final void setTraceTime(long j10) {
        this.traceTime = j10;
    }

    public final void startTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            this.traceStartTime = jCurrentTimeMillis - lNd998wEszJ2B0a.getAppSessionTime();
        }
        this.currentTraceStartResumeTime = jCurrentTimeMillis;
        toString();
    }

    public final void stopParentTrace(long j10, boolean z10) {
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            this.traceEndTime = System.currentTimeMillis() - lNd998wEszJ2B0a.getAppSessionTime();
        }
        this.traceTime = j10;
        if (z10) {
            pushTrace$android_module_utilityCommon_paytmRelease();
        }
    }

    public void stopTrace(boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            this.traceEndTime = jCurrentTimeMillis - lNd998wEszJ2B0a.getAppSessionTime();
        }
        this.traceTime += jCurrentTimeMillis - this.currentTraceStartResumeTime;
        if (z10) {
            pushTrace$android_module_utilityCommon_paytmRelease();
        }
    }
}
