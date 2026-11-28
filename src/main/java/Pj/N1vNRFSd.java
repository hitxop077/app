package Pj;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd implements Serializable {
    public static final int $stable = 8;
    private long currentTraceStartResumeTime;
    private HashMap<String, Object> eventsMap;
    private long traceEndTime;
    private long traceStartTime;
    private long traceTime;

    public N1vNRFSd(HashMap<String, Object> eventsMap) {
        Intrinsics.checkNotNullParameter(eventsMap, "eventsMap");
        this.eventsMap = eventsMap;
    }

    public final long getCurrentTraceStartResumeTime() {
        return this.currentTraceStartResumeTime;
    }

    public final HashMap<String, Object> getEventsMap() {
        return this.eventsMap;
    }

    public final long getTraceEndTime() {
        return this.traceEndTime;
    }

    public final long getTraceStartTime() {
        return this.traceStartTime;
    }

    public final long getTraceTime() {
        return this.traceTime;
    }

    public final void pauseTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.traceTime += jCurrentTimeMillis - this.currentTraceStartResumeTime;
        O0DWnU.zDWsfFRp("MT_SDK", "Hawk-eye trace is paused with traceName  pause time " + jCurrentTimeMillis);
    }

    public final void putAttribute(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String simpleName = N1vNRFSd.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        O0DWnU.zDWsfFRp(simpleName, "attribute is received with key " + key + " value " + value);
        this.eventsMap.put(key, value);
    }

    public final void resumeTrace() {
        this.currentTraceStartResumeTime = System.currentTimeMillis();
        O0DWnU.zDWsfFRp("MT_SDK", "Hawk-eye trace is resumed with traceName  resume time " + System.currentTimeMillis());
    }

    public final void setCurrentTraceStartResumeTime(long j10) {
        this.currentTraceStartResumeTime = j10;
    }

    public final void setEventsMap(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventsMap = map;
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
        D7.LNd998w lNd998wEszJ2B0a = D7.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            this.traceStartTime = jCurrentTimeMillis - lNd998wEszJ2B0a.getAppSessionTime();
        }
        this.currentTraceStartResumeTime = jCurrentTimeMillis;
        O0DWnU.zDWsfFRp("MT_SDK", "Hawk-eye trace is started with trace " + this);
    }

    public final void stopTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        D7.LNd998w lNd998wEszJ2B0a = D7.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            this.traceEndTime = jCurrentTimeMillis - lNd998wEszJ2B0a.getAppSessionTime();
        }
        this.traceTime += jCurrentTimeMillis - this.currentTraceStartResumeTime;
        this.traceEndTime = System.currentTimeMillis();
        O0DWnU.zDWsfFRp("MT_SDK", "Hawk-eye trace is stopped with traceName  stop time " + this);
    }
}
