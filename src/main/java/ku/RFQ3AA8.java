package ku;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface RFQ3AA8 {
    default lu.AAnYcst atDebug() {
        return isDebugEnabled() ? makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8.DEBUG) : lu.LNd998w.eszJ2B0a();
    }

    default lu.AAnYcst atError() {
        return isErrorEnabled() ? makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8.ERROR) : lu.LNd998w.eszJ2B0a();
    }

    default lu.AAnYcst atInfo() {
        return isInfoEnabled() ? makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8.INFO) : lu.LNd998w.eszJ2B0a();
    }

    default lu.AAnYcst atLevel(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return isEnabledForLevel(rfq3aa8) ? makeLoggingEventBuilder(rfq3aa8) : lu.LNd998w.eszJ2B0a();
    }

    default lu.AAnYcst atTrace() {
        return isTraceEnabled() ? makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8.TRACE) : lu.LNd998w.eszJ2B0a();
    }

    default lu.AAnYcst atWarn() {
        return isWarnEnabled() ? makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8.WARN) : lu.LNd998w.eszJ2B0a();
    }

    void debug(String str);

    void debug(String str, Object obj);

    void debug(String str, Object obj, Object obj2);

    void debug(String str, Throwable th2);

    void debug(String str, Object... objArr);

    void error(String str);

    void error(String str, Object obj);

    void error(String str, Object obj, Object obj2);

    void error(String str, Throwable th2);

    void error(String str, Object... objArr);

    String getName();

    void info(String str);

    void info(String str, Object obj);

    void info(String str, Object obj, Object obj2);

    void info(String str, Throwable th2);

    void info(String str, Object... objArr);

    boolean isDebugEnabled();

    default boolean isEnabledForLevel(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        int i10 = rfq3aa8.toInt();
        if (i10 == 0) {
            return isTraceEnabled();
        }
        if (i10 == 10) {
            return isDebugEnabled();
        }
        if (i10 == 20) {
            return isInfoEnabled();
        }
        if (i10 == 30) {
            return isWarnEnabled();
        }
        if (i10 == 40) {
            return isErrorEnabled();
        }
        throw new IllegalArgumentException("Level [" + rfq3aa8 + "] not recognized.");
    }

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    default lu.AAnYcst makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return new lu.MY3jR(this, rfq3aa8);
    }

    void trace(String str);

    void trace(String str, Object obj);

    void trace(String str, Object obj, Object obj2);

    void trace(String str, Throwable th2);

    void trace(String str, Object... objArr);

    void warn(String str);

    void warn(String str, Object obj);

    void warn(String str, Object obj, Object obj2);

    void warn(String str, Throwable th2);

    void warn(String str, Object... objArr);
}
