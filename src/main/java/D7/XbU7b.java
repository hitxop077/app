package D7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b extends AAnYcst {
    public static final int $stable = 8;
    private long maxTraceLimit;
    private String vertical;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(String traceGroupName, String str, String flowName, String traceName, long j10, String str2) {
        super(traceGroupName, str, flowName, traceName);
        Intrinsics.checkNotNullParameter(traceGroupName, "traceGroupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        this.maxTraceLimit = j10;
        this.vertical = str2;
    }

    public final long getMaxTraceLimit() {
        return this.maxTraceLimit;
    }

    public final String getVertical() {
        return this.vertical;
    }

    @Override // D7.AAnYcst
    public void pauseTrace() {
        throw new UnsupportedOperationException("Pause Trace is not yet supported in Pulse Instrumentation!");
    }

    @Override // D7.AAnYcst
    public void pushTrace$android_module_utilityCommon_paytmRelease() {
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            lNd998wEszJ2B0a.eszJ2B0a(this);
        }
    }

    @Override // D7.AAnYcst
    public void resumeTrace() {
        throw new UnsupportedOperationException("Resume Trace is not yet supported in Pulse Instrumentation!");
    }

    public final void setMaxTraceLimit(long j10) {
        this.maxTraceLimit = j10;
    }

    public final void setVertical(String str) {
        this.vertical = str;
    }

    @Override // D7.AAnYcst
    public void stopTrace(boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            setTraceEndTime(jCurrentTimeMillis - lNd998wEszJ2B0a.getAppSessionTime());
        }
        setTraceTime(getTraceTime() + (jCurrentTimeMillis - getCurrentTraceStartResumeTime()));
        getTraceName();
        getTraceTime();
        if (z10) {
            if (getTraceTime() < this.maxTraceLimit) {
                pushTrace$android_module_utilityCommon_paytmRelease();
                return;
            }
            setTraceName(getTraceName() + "_after_max");
            pushTrace$android_module_utilityCommon_paytmRelease();
        }
    }
}
