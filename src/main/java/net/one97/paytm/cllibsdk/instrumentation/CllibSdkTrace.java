package net.one97.paytm.cllibsdk.instrumentation;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p531rc.MY3jR;
import wndzh.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\u001d\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bJ\u001d\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b \u0010\u001dR\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\"\u0010)\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\"\u0010,\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R3\u00101\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020/j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`08\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lnet/one97/paytm/cllibsdk/instrumentation/CllibSdkTrace;", "Ljava/io/Serializable;", "", "traceGroupName", "traceSessionId", "flowName", "traceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "startTrace", "()V", "", "pushToServer", "stopTrace", "(Z)V", "pauseTrace", "resumeTrace", "key", "value", "putAttribute", "(Ljava/lang/String;Ljava/lang/String;)V", "pushTrace", "", "traceTime", "stopParentTrace", "(JZ)V", "Ljava/lang/String;", "getTraceGroupName", "()Ljava/lang/String;", "getTraceSessionId", "getFlowName", "getTraceName", "J", "getTraceTime", "()J", "setTraceTime", "(J)V", "traceStartTime", "getTraceStartTime", "setTraceStartTime", "traceEndTime", "getTraceEndTime", "setTraceEndTime", "currentTraceStartResumeTime", "getCurrentTraceStartResumeTime", "setCurrentTraceStartResumeTime", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "traceDynamicAttributes", "Ljava/util/HashMap;", "getTraceDynamicAttributes", "()Ljava/util/HashMap;", "Companion", "MY3jR", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CllibSdkTrace implements Serializable {
    private static final String TAG = "CllibSdkTrace";
    private transient long currentTraceStartResumeTime;
    private final String flowName;
    private final HashMap<String, String> traceDynamicAttributes;
    private long traceEndTime;
    private final String traceGroupName;
    private final String traceName;
    private final String traceSessionId;
    private long traceStartTime;
    private long traceTime;

    public CllibSdkTrace(String traceGroupName, String str, String flowName, String traceName) {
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

    public final void pauseTrace() {
        this.traceTime = (System.currentTimeMillis() - this.currentTraceStartResumeTime) + this.traceTime;
    }

    public final void pushTrace() throws RFQ3AA8 {
        CllibSdkTraceCommunicator cllibSdkTraceCommunicatorEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a();
        if (cllibSdkTraceCommunicatorEszJ2B0a != null) {
            cllibSdkTraceCommunicatorEszJ2B0a.pushTracesToHawkeye(this);
            return;
        }
        throw new RFQ3AA8("Trace communicator not initialized — trace '" + this.traceName + "' was not pushed");
    }

    public final void putAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.traceDynamicAttributes.put(key, value);
    }

    public final void resumeTrace() {
        this.currentTraceStartResumeTime = System.currentTimeMillis();
    }

    public final void setCurrentTraceStartResumeTime(long j10) {
        this.currentTraceStartResumeTime = j10;
    }

    public final void setTraceEndTime(long j10) {
        this.traceEndTime = j10;
    }

    public final void setTraceStartTime(long j10) {
        this.traceStartTime = j10;
    }

    public final void setTraceTime(long j10) {
        this.traceTime = j10;
    }

    public final void startTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CllibSdkTraceCommunicator cllibSdkTraceCommunicatorEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a();
        if (cllibSdkTraceCommunicatorEszJ2B0a != null) {
            this.traceStartTime = jCurrentTimeMillis - cllibSdkTraceCommunicatorEszJ2B0a.getAppSessionTime();
        }
        this.currentTraceStartResumeTime = jCurrentTimeMillis;
    }

    public final void stopParentTrace(long traceTime, boolean pushToServer) throws RFQ3AA8 {
        CllibSdkTraceCommunicator cllibSdkTraceCommunicatorEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a();
        if (cllibSdkTraceCommunicatorEszJ2B0a != null) {
            this.traceEndTime = System.currentTimeMillis() - cllibSdkTraceCommunicatorEszJ2B0a.getAppSessionTime();
        }
        this.traceTime = traceTime;
        if (pushToServer) {
            pushTrace();
        }
    }

    public final void stopTrace(boolean pushToServer) throws RFQ3AA8 {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CllibSdkTraceCommunicator cllibSdkTraceCommunicatorEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a();
        if (cllibSdkTraceCommunicatorEszJ2B0a != null) {
            this.traceEndTime = jCurrentTimeMillis - cllibSdkTraceCommunicatorEszJ2B0a.getAppSessionTime();
        }
        this.traceTime = (jCurrentTimeMillis - this.currentTraceStartResumeTime) + this.traceTime;
        if (pushToServer) {
            pushTrace();
        }
    }
}
