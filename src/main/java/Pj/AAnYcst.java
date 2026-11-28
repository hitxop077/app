package Pj;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements Serializable {
    public static final int $stable = 8;
    private HashMap<String, Object> eventsMap;
    private final String name;
    private Stack<Long> traceChunks;
    private long traceEndTime;
    private long traceInitialTime;
    private long traceStartTime;
    private long traceTime;

    public AAnYcst(HashMap<String, Object> eventsMap, String name) {
        Intrinsics.checkNotNullParameter(eventsMap, "eventsMap");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eventsMap = eventsMap;
        this.name = name;
        this.traceChunks = new Stack<>();
    }

    public final HashMap<String, Object> getEventsMap() {
        return this.eventsMap;
    }

    public final String getName() {
        return this.name;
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
        this.traceChunks.push(Long.valueOf(System.currentTimeMillis() - this.traceInitialTime));
        O0DWnU.zDWsfFRp("UPI_SDK", "Hawk-eye " + this.name + " trace is paused with elapsed time as " + this.traceChunks.peek());
    }

    public final void putAttribute(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        O0DWnU.zDWsfFRp("UPI_SDK", this.name + " attribute is received with key " + key + " value " + value);
        this.eventsMap.put(key, value);
    }

    public final void resumeTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.traceInitialTime = jCurrentTimeMillis;
        O0DWnU.zDWsfFRp("UPI_SDK", "Hawk-eye " + this.name + " trace is resumed at " + jCurrentTimeMillis);
    }

    public final void setEventsMap(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventsMap = map;
    }

    public final void startTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.traceStartTime = jCurrentTimeMillis;
        this.traceInitialTime = jCurrentTimeMillis;
        O0DWnU.zDWsfFRp("UPI_SDK", "Hawk-eye " + this.name + " trace is started at  " + jCurrentTimeMillis);
    }

    public final void stopTrace() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.traceEndTime = jCurrentTimeMillis;
        this.traceChunks.push(Long.valueOf(jCurrentTimeMillis - this.traceInitialTime));
        if (!this.traceChunks.isEmpty()) {
            Iterator<Long> it2 = this.traceChunks.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Long next = it2.next();
                long j10 = this.traceTime;
                Intrinsics.checkNotNull(next);
                long jLongValue = j10 + next.longValue();
                this.traceTime = jLongValue;
                O0DWnU.zDWsfFRp("UPI_SDK", this.name + " trace time in chunks " + next + " elapsed time : " + jLongValue);
            }
        }
        O0DWnU.zDWsfFRp("UPI_SDK", "Hawk-eye " + this.name + " trace is stopped with traceEndTime time " + this.traceEndTime + " starttime : " + this.traceInitialTime);
        O0DWnU.zDWsfFRp("UPI_SDK", "Hawk-eye " + this.name + " trace is stopped with elapsed time " + this.traceTime);
    }
}
