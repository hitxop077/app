package com.paytm.sprint.sdk.debug;

import Ac.RFQ3AA8;
import Jk.lHPv.dmEsJK;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import p176fn.XDu.zkhTrzmEWKTQ;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002%&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0001J\r\u0010\u0017\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010\"\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010#\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eJ\"\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0$H\u0086\bø\u0001\u0000J\"\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0$H\u0086\bø\u0001\u0000J\"\u0010\"\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0$H\u0086\bø\u0001\u0000J\"\u0010#\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0$H\u0086\bø\u0001\u0000R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'"}, d2 = {"Lcom/paytm/sprint/sdk/debug/SprintLogger;", "", "<init>", "()V", "value", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "getEnabled", "()Z", "sinks", "", "Lcom/paytm/sprint/sdk/debug/SprintLogger$DebugSink;", "init", "", "enableLogging", "registerDebugSink", "owner", "sink", "unregisterDebugSink", "debugSinkCount", "", "getDebugSinkCount", "()I", "resetForTest", "resetForTest$sprint_sdk_release", "isEnabled", "level", "Lcom/paytm/sprint/sdk/debug/SprintLogger$Level;", "log", Item.KEY_TAG, "", "message", "d", "i", "w", "e", "Lkotlin/Function0;", "Level", "DebugSink", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintLogger {
    private static volatile boolean enabled;
    public static final SprintLogger INSTANCE = new SprintLogger();
    private static volatile Map<Object, ? extends DebugSink> sinks = MapsKt.emptyMap();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/debug/SprintLogger$DebugSink;", "", "onLog", "", "level", "Lcom/paytm/sprint/sdk/debug/SprintLogger$Level;", Item.KEY_TAG, "", "message", "timestampMs", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DebugSink {
        void onLog(Level level, String tag, String message, long timestampMs);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/debug/SprintLogger$Level;", "", "<init>", "(Ljava/lang/String;I)V", "DEBUG", RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_INFO, "WARN", "ERROR", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Level {
        DEBUG,
        INFO,
        WARN,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }
    }

    private SprintLogger() {
    }

    public final void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log(Level.DEBUG, tag, message);
    }

    public final void e(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, dmEsJK.tlJPAEXFuemmqx);
        log(Level.ERROR, tag, message);
    }

    public final int getDebugSinkCount() {
        return sinks.size();
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final void i(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log(Level.INFO, tag, message);
    }

    public final void init(boolean enableLogging) {
        enabled = enableLogging;
    }

    public final boolean isEnabled(Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        if (enabled) {
            return true;
        }
        return level.compareTo(Level.INFO) >= 0 && !sinks.isEmpty();
    }

    public final void log(Level level, String tag, String message) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Map<Object, ? extends DebugSink> map = sinks;
        if (enabled || (level.compareTo(Level.INFO) >= 0 && !map.isEmpty())) {
            if (enabled) {
                SprintLoggerPlatform_androidKt.platformLog(level, tag, message);
            }
            if (level.compareTo(Level.INFO) < 0 || map.isEmpty()) {
                return;
            }
            long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
            Iterator<T> it2 = map.values().iterator();
            while (it2.hasNext()) {
                ((DebugSink) it2.next()).onLog(level, tag, message, jCurrentTimeMillis);
            }
        }
    }

    public final void registerDebugSink(Object owner, DebugSink sink) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sink, "sink");
        sinks = MapsKt.plus(sinks, TuplesKt.to(owner, sink));
    }

    public final void resetForTest$sprint_sdk_release() {
        enabled = false;
        sinks = MapsKt.emptyMap();
    }

    public final void w(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log(Level.WARN, tag, message);
    }

    public final void d(String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Level level = Level.DEBUG;
        if (isEnabled(level)) {
            log(level, tag, message.invoke());
        }
    }

    public final void e(String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Level level = Level.ERROR;
        if (isEnabled(level)) {
            log(level, tag, message.invoke());
        }
    }

    public final void i(String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Level level = Level.INFO;
        if (isEnabled(level)) {
            log(level, tag, message.invoke());
        }
    }

    public final void unregisterDebugSink(Object owner) {
        Intrinsics.checkNotNullParameter(owner, zkhTrzmEWKTQ.fvaGSM);
        if (sinks.containsKey(owner)) {
            sinks = MapsKt.minus((Map<? extends Object, ? extends V>) sinks, owner);
        }
    }

    public final void w(String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Level level = Level.WARN;
        if (isEnabled(level)) {
            log(level, tag, message.invoke());
        }
    }
}
