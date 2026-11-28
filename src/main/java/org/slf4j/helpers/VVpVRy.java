package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements ku.RFQ3AA8 {
    public final Queue fdmP9GD;
    public Boolean gmzPK;
    public final String njNibPNp;
    public volatile ku.RFQ3AA8 vo5p9AUA;
    public final boolean vskcqLTQ;
    public org.slf4j.event.AAnYcst xINpNt2d;
    public Method zYD7SXW6;

    public VVpVRy(String str, Queue queue, boolean z10) {
        this.njNibPNp = str;
        this.fdmP9GD = queue;
        this.vskcqLTQ = z10;
    }

    public final ku.RFQ3AA8 aXYSYCVY() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new org.slf4j.event.AAnYcst(this, this.fdmP9GD);
        }
        return this.xINpNt2d;
    }

    public void dUI84(ku.RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = rfq3aa8;
    }

    @Override // ku.RFQ3AA8
    public void debug(String str) {
        eszJ2B0a().debug(str);
    }

    public boolean eLbhX59K() {
        Boolean bool = this.gmzPK;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.zYD7SXW6 = this.vo5p9AUA.getClass().getMethod("log", org.slf4j.event.LNd998w.class);
            this.gmzPK = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.gmzPK = Boolean.FALSE;
        }
        return this.gmzPK.booleanValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.njNibPNp.equals(((VVpVRy) obj).njNibPNp);
    }

    @Override // ku.RFQ3AA8
    public void error(String str) {
        eszJ2B0a().error(str);
    }

    public ku.RFQ3AA8 eszJ2B0a() {
        if (this.vo5p9AUA != null) {
            return this.vo5p9AUA;
        }
        return this.vskcqLTQ ? XbU7b.NOP_LOGGER : aXYSYCVY();
    }

    @Override // ku.RFQ3AA8
    public String getName() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // ku.RFQ3AA8
    public void info(String str) {
        eszJ2B0a().info(str);
    }

    @Override // ku.RFQ3AA8
    public boolean isDebugEnabled() {
        return eszJ2B0a().isDebugEnabled();
    }

    @Override // ku.RFQ3AA8
    public boolean isEnabledForLevel(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return eszJ2B0a().isEnabledForLevel(rfq3aa8);
    }

    @Override // ku.RFQ3AA8
    public boolean isErrorEnabled() {
        return eszJ2B0a().isErrorEnabled();
    }

    @Override // ku.RFQ3AA8
    public boolean isInfoEnabled() {
        return eszJ2B0a().isInfoEnabled();
    }

    @Override // ku.RFQ3AA8
    public boolean isTraceEnabled() {
        return eszJ2B0a().isTraceEnabled();
    }

    @Override // ku.RFQ3AA8
    public boolean isWarnEnabled() {
        return eszJ2B0a().isWarnEnabled();
    }

    public boolean ivfTYNl() {
        return this.vo5p9AUA == null;
    }

    @Override // ku.RFQ3AA8
    public lu.AAnYcst makeLoggingEventBuilder(org.slf4j.event.RFQ3AA8 rfq3aa8) {
        return eszJ2B0a().makeLoggingEventBuilder(rfq3aa8);
    }

    public void osx7Pl0E(org.slf4j.event.LNd998w lNd998w) {
        if (eLbhX59K()) {
            try {
                this.zYD7SXW6.invoke(this.vo5p9AUA, lNd998w);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // ku.RFQ3AA8
    public void trace(String str) {
        eszJ2B0a().trace(str);
    }

    @Override // ku.RFQ3AA8
    public void warn(String str) {
        eszJ2B0a().warn(str);
    }

    public boolean zDWsfFRp() {
        return this.vo5p9AUA instanceof XbU7b;
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Object obj) {
        eszJ2B0a().debug(str, obj);
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Object obj) {
        eszJ2B0a().error(str, obj);
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Object obj) {
        eszJ2B0a().info(str, obj);
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Object obj) {
        eszJ2B0a().trace(str, obj);
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Object obj) {
        eszJ2B0a().warn(str, obj);
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Object obj, Object obj2) {
        eszJ2B0a().debug(str, obj, obj2);
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Object obj, Object obj2) {
        eszJ2B0a().error(str, obj, obj2);
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Object obj, Object obj2) {
        eszJ2B0a().info(str, obj, obj2);
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Object obj, Object obj2) {
        eszJ2B0a().trace(str, obj, obj2);
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Object obj, Object obj2) {
        eszJ2B0a().warn(str, obj, obj2);
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Object... objArr) {
        eszJ2B0a().debug(str, objArr);
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Object... objArr) {
        eszJ2B0a().error(str, objArr);
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Object... objArr) {
        eszJ2B0a().info(str, objArr);
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Object... objArr) {
        eszJ2B0a().trace(str, objArr);
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Object... objArr) {
        eszJ2B0a().warn(str, objArr);
    }

    @Override // ku.RFQ3AA8
    public void debug(String str, Throwable th2) {
        eszJ2B0a().debug(str, th2);
    }

    @Override // ku.RFQ3AA8
    public void error(String str, Throwable th2) {
        eszJ2B0a().error(str, th2);
    }

    @Override // ku.RFQ3AA8
    public void info(String str, Throwable th2) {
        eszJ2B0a().info(str, th2);
    }

    @Override // ku.RFQ3AA8
    public void trace(String str, Throwable th2) {
        eszJ2B0a().trace(str, th2);
    }

    @Override // ku.RFQ3AA8
    public void warn(String str, Throwable th2) {
        eszJ2B0a().warn(str, th2);
    }
}
