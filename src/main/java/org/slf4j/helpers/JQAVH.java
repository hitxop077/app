package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH implements ku.RFQ3AA8, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atDebug() {
        return super.atDebug();
    }

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atError() {
        return super.atError();
    }

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atInfo() {
        return super.atInfo();
    }

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atLevel(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return super.atLevel(rfq3aa8);
    }

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atTrace() {
        return super.atTrace();
    }

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atWarn() {
        return super.atWarn();
    }

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void debug(String str);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void debug(String str, Throwable th2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    public abstract /* synthetic */ void debug(ku.XbU7b xbU7b, String str);

    public abstract /* synthetic */ void debug(ku.XbU7b xbU7b, String str, Object obj);

    public abstract /* synthetic */ void debug(ku.XbU7b xbU7b, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void debug(ku.XbU7b xbU7b, String str, Throwable th2);

    public abstract /* synthetic */ void debug(ku.XbU7b xbU7b, String str, Object... objArr);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void error(String str);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void error(String str, Throwable th2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void error(String str, Object... objArr);

    public abstract /* synthetic */ void error(ku.XbU7b xbU7b, String str);

    public abstract /* synthetic */ void error(ku.XbU7b xbU7b, String str, Object obj);

    public abstract /* synthetic */ void error(ku.XbU7b xbU7b, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void error(ku.XbU7b xbU7b, String str, Throwable th2);

    public abstract /* synthetic */ void error(ku.XbU7b xbU7b, String str, Object... objArr);

    @Override // ku.RFQ3AA8
    public String getName() {
        return this.name;
    }

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void info(String str);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void info(String str, Throwable th2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void info(String str, Object... objArr);

    public abstract /* synthetic */ void info(ku.XbU7b xbU7b, String str);

    public abstract /* synthetic */ void info(ku.XbU7b xbU7b, String str, Object obj);

    public abstract /* synthetic */ void info(ku.XbU7b xbU7b, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void info(ku.XbU7b xbU7b, String str, Throwable th2);

    public abstract /* synthetic */ void info(ku.XbU7b xbU7b, String str, Object... objArr);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ boolean isDebugEnabled();

    public abstract /* synthetic */ boolean isDebugEnabled(ku.XbU7b xbU7b);

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return super.isEnabledForLevel(rfq3aa8);
    }

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ boolean isErrorEnabled();

    public abstract /* synthetic */ boolean isErrorEnabled(ku.XbU7b xbU7b);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ boolean isInfoEnabled();

    public abstract /* synthetic */ boolean isInfoEnabled(ku.XbU7b xbU7b);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ boolean isTraceEnabled();

    public abstract /* synthetic */ boolean isTraceEnabled(ku.XbU7b xbU7b);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ boolean isWarnEnabled();

    public abstract /* synthetic */ boolean isWarnEnabled(ku.XbU7b xbU7b);

    @Override // ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return super.makeLoggingEventBuilder(rfq3aa8);
    }

    public Object readResolve() throws ObjectStreamException {
        return ku.N1vNRFSd.q1ORKN(getName());
    }

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void trace(String str);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void trace(String str, Throwable th2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    public abstract /* synthetic */ void trace(ku.XbU7b xbU7b, String str);

    public abstract /* synthetic */ void trace(ku.XbU7b xbU7b, String str, Object obj);

    public abstract /* synthetic */ void trace(ku.XbU7b xbU7b, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void trace(ku.XbU7b xbU7b, String str, Throwable th2);

    public abstract /* synthetic */ void trace(ku.XbU7b xbU7b, String str, Object... objArr);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void warn(String str);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void warn(String str, Throwable th2);

    @Override // ku.RFQ3AA8
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    public abstract /* synthetic */ void warn(ku.XbU7b xbU7b, String str);

    public abstract /* synthetic */ void warn(ku.XbU7b xbU7b, String str, Object obj);

    public abstract /* synthetic */ void warn(ku.XbU7b xbU7b, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void warn(ku.XbU7b xbU7b, String str, Throwable th2);

    public abstract /* synthetic */ void warn(ku.XbU7b xbU7b, String str, Object... objArr);
}
