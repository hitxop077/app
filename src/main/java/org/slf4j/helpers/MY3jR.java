package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR implements ku.RFQ3AA8, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;
    protected String name;

    private void handle2ArgsCall(org.slf4j.event.RFQ3AA8 rfq3aa8, ku.XbU7b xbU7b, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            handleNormalizedLoggingCall(rfq3aa8, xbU7b, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            handleNormalizedLoggingCall(rfq3aa8, xbU7b, str, new Object[]{obj, obj2}, null);
        }
    }

    private void handleArgArrayCall(org.slf4j.event.RFQ3AA8 rfq3aa8, ku.XbU7b xbU7b, String str, Object[] objArr) {
        Throwable thEszJ2B0a = N1vNRFSd.eszJ2B0a(objArr);
        if (thEszJ2B0a != null) {
            handleNormalizedLoggingCall(rfq3aa8, xbU7b, str, N1vNRFSd.aXYSYCVY(objArr), thEszJ2B0a);
        } else {
            handleNormalizedLoggingCall(rfq3aa8, xbU7b, str, objArr, null);
        }
    }

    private void handle_0ArgsCall(org.slf4j.event.RFQ3AA8 rfq3aa8, ku.XbU7b xbU7b, String str, Throwable th2) {
        handleNormalizedLoggingCall(rfq3aa8, xbU7b, str, null, th2);
    }

    private void handle_1ArgsCall(org.slf4j.event.RFQ3AA8 rfq3aa8, ku.XbU7b xbU7b, String str, Object obj) {
        handleNormalizedLoggingCall(rfq3aa8, xbU7b, str, new Object[]{obj}, null);
    }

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
    public void debug(String str) {
        if (isDebugEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, null, str, null);
        }
    }

    @Override // ku.RFQ3AA8
    public void error(String str) {
        if (isErrorEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, null, str, null);
        }
    }

    public abstract String getFullyQualifiedCallerName();

    @Override // ku.RFQ3AA8
    public String getName() {
        return this.name;
    }

    public abstract void handleNormalizedLoggingCall(org.slf4j.event.RFQ3AA8 rfq3aa8, ku.XbU7b xbU7b, String str, Object[] objArr, Throwable th2);

    @Override // ku.RFQ3AA8
    public void info(String str) {
        if (isInfoEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.INFO, null, str, null);
        }
    }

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
    public void trace(String str) {
        if (isTraceEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, null, str, null);
        }
    }

    @Override // ku.RFQ3AA8
    public void warn(String str) {
        if (isWarnEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.WARN, null, str, null);
        }
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Object obj) {
        if (isDebugEnabled()) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, null, str, obj);
        }
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Object obj) {
        if (isErrorEnabled()) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, null, str, obj);
        }
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Object obj) {
        if (isInfoEnabled()) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.INFO, null, str, obj);
        }
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Object obj) {
        if (isTraceEnabled()) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, null, str, obj);
        }
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Object obj) {
        if (isWarnEnabled()) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.WARN, null, str, obj);
        }
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Object obj, Object obj2) {
        if (isDebugEnabled()) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, null, str, obj, obj2);
        }
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Object obj, Object obj2) {
        if (isErrorEnabled()) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, null, str, obj, obj2);
        }
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Object obj, Object obj2) {
        if (isInfoEnabled()) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.INFO, null, str, obj, obj2);
        }
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Object obj, Object obj2) {
        if (isTraceEnabled()) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, null, str, obj, obj2);
        }
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Object obj, Object obj2) {
        if (isWarnEnabled()) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.WARN, null, str, obj, obj2);
        }
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Object... objArr) {
        if (isDebugEnabled()) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.DEBUG, null, str, objArr);
        }
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Object... objArr) {
        if (isErrorEnabled()) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.ERROR, null, str, objArr);
        }
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Object... objArr) {
        if (isInfoEnabled()) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.INFO, null, str, objArr);
        }
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Object... objArr) {
        if (isTraceEnabled()) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.TRACE, null, str, objArr);
        }
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Object... objArr) {
        if (isWarnEnabled()) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.WARN, null, str, objArr);
        }
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Throwable th2) {
        if (isDebugEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, null, str, th2);
        }
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Throwable th2) {
        if (isErrorEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, null, str, th2);
        }
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Throwable th2) {
        if (isInfoEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.INFO, null, str, th2);
        }
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Throwable th2) {
        if (isTraceEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, null, str, th2);
        }
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Throwable th2) {
        if (isWarnEnabled()) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.WARN, null, str, th2);
        }
    }

    public void debug(ku.XbU7b xbU7b, String str) {
        if (isDebugEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, xbU7b, str, null);
        }
    }

    public void error(ku.XbU7b xbU7b, String str) {
        if (isErrorEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, xbU7b, str, null);
        }
    }

    public void info(ku.XbU7b xbU7b, String str) {
        if (isInfoEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.INFO, xbU7b, str, null);
        }
    }

    public void trace(ku.XbU7b xbU7b, String str) {
        if (isTraceEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, xbU7b, str, null);
        }
    }

    public void warn(ku.XbU7b xbU7b, String str) {
        if (isWarnEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.WARN, xbU7b, str, null);
        }
    }

    public void debug(ku.XbU7b xbU7b, String str, Object obj) {
        if (isDebugEnabled(xbU7b)) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, xbU7b, str, obj);
        }
    }

    public void error(ku.XbU7b xbU7b, String str, Object obj) {
        if (isErrorEnabled(xbU7b)) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, xbU7b, str, obj);
        }
    }

    public void info(ku.XbU7b xbU7b, String str, Object obj) {
        if (isInfoEnabled(xbU7b)) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.INFO, xbU7b, str, obj);
        }
    }

    public void trace(ku.XbU7b xbU7b, String str, Object obj) {
        if (isTraceEnabled(xbU7b)) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, xbU7b, str, obj);
        }
    }

    public void warn(ku.XbU7b xbU7b, String str, Object obj) {
        if (isWarnEnabled(xbU7b)) {
            handle_1ArgsCall(org.slf4j.event.RFQ3AA8.WARN, xbU7b, str, obj);
        }
    }

    public void debug(ku.XbU7b xbU7b, String str, Object obj, Object obj2) {
        if (isDebugEnabled(xbU7b)) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, xbU7b, str, obj, obj2);
        }
    }

    public void error(ku.XbU7b xbU7b, String str, Object obj, Object obj2) {
        if (isErrorEnabled(xbU7b)) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, xbU7b, str, obj, obj2);
        }
    }

    public void info(ku.XbU7b xbU7b, String str, Object obj, Object obj2) {
        if (isInfoEnabled(xbU7b)) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.INFO, xbU7b, str, obj, obj2);
        }
    }

    public void trace(ku.XbU7b xbU7b, String str, Object obj, Object obj2) {
        if (isTraceEnabled(xbU7b)) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, xbU7b, str, obj, obj2);
        }
    }

    public void warn(ku.XbU7b xbU7b, String str, Object obj, Object obj2) {
        if (isWarnEnabled(xbU7b)) {
            handle2ArgsCall(org.slf4j.event.RFQ3AA8.WARN, xbU7b, str, obj, obj2);
        }
    }

    public void debug(ku.XbU7b xbU7b, String str, Object... objArr) {
        if (isDebugEnabled(xbU7b)) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.DEBUG, xbU7b, str, objArr);
        }
    }

    public void error(ku.XbU7b xbU7b, String str, Object... objArr) {
        if (isErrorEnabled(xbU7b)) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.ERROR, xbU7b, str, objArr);
        }
    }

    public void info(ku.XbU7b xbU7b, String str, Object... objArr) {
        if (isInfoEnabled(xbU7b)) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.INFO, xbU7b, str, objArr);
        }
    }

    public void trace(ku.XbU7b xbU7b, String str, Object... objArr) {
        if (isTraceEnabled(xbU7b)) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.TRACE, xbU7b, str, objArr);
        }
    }

    public void warn(ku.XbU7b xbU7b, String str, Object... objArr) {
        if (isWarnEnabled(xbU7b)) {
            handleArgArrayCall(org.slf4j.event.RFQ3AA8.WARN, xbU7b, str, objArr);
        }
    }

    public void debug(ku.XbU7b xbU7b, String str, Throwable th2) {
        if (isDebugEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.DEBUG, xbU7b, str, th2);
        }
    }

    public void error(ku.XbU7b xbU7b, String str, Throwable th2) {
        if (isErrorEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.ERROR, xbU7b, str, th2);
        }
    }

    public void info(ku.XbU7b xbU7b, String str, Throwable th2) {
        if (isInfoEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.INFO, xbU7b, str, th2);
        }
    }

    public void trace(ku.XbU7b xbU7b, String str, Throwable th2) {
        if (isTraceEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.TRACE, xbU7b, str, th2);
        }
    }

    public void warn(ku.XbU7b xbU7b, String str, Throwable th2) {
        if (isWarnEnabled(xbU7b)) {
            handle_0ArgsCall(org.slf4j.event.RFQ3AA8.WARN, xbU7b, str, th2);
        }
    }
}
