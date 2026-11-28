package p269io.netty.util.internal.logging;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JQAVH extends MY3jR {
    static final String FQCN = "io.netty.util.internal.logging.JQAVH";
    private static final long serialVersionUID = 2851357342488183058L;
    private final transient Logger logger;
    final boolean traceCapable;

    public JQAVH(Logger logger) {
        super(logger.getName());
        this.logger = logger;
        this.traceCapable = isTraceCapable();
    }

    private boolean isTraceCapable() {
        try {
            this.logger.isTraceEnabled();
            return true;
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str) {
        this.logger.log(FQCN, Level.DEBUG, str, (Throwable) null);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str) {
        this.logger.log(FQCN, Level.ERROR, str, (Throwable) null);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str) {
        this.logger.log(FQCN, Level.INFO, str, (Throwable) null);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isErrorEnabled() {
        return this.logger.isEnabledFor(Level.ERROR);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isInfoEnabled() {
        return this.logger.isInfoEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isTraceEnabled() {
        return this.traceCapable ? this.logger.isTraceEnabled() : this.logger.isDebugEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isWarnEnabled() {
        return this.logger.isEnabledFor(Level.WARN);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR
    public void trace(String str) {
        this.logger.log(FQCN, this.traceCapable ? Level.TRACE : Level.DEBUG, str, (Throwable) null);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str) {
        this.logger.log(FQCN, Level.WARN, str, (Throwable) null);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Object obj) {
        if (this.logger.isDebugEnabled()) {
            AAnYcst aAnYcstOZ7qYn = Bv3FS.oZ7qYn(str, obj);
            this.logger.log(FQCN, Level.DEBUG, aAnYcstOZ7qYn.eszJ2B0a(), aAnYcstOZ7qYn.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Object obj) {
        if (this.logger.isEnabledFor(Level.ERROR)) {
            AAnYcst aAnYcstOZ7qYn = Bv3FS.oZ7qYn(str, obj);
            this.logger.log(FQCN, Level.ERROR, aAnYcstOZ7qYn.eszJ2B0a(), aAnYcstOZ7qYn.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR
    public void info(String str, Object obj) {
        if (this.logger.isInfoEnabled()) {
            AAnYcst aAnYcstOZ7qYn = Bv3FS.oZ7qYn(str, obj);
            this.logger.log(FQCN, Level.INFO, aAnYcstOZ7qYn.eszJ2B0a(), aAnYcstOZ7qYn.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void trace(String str, Object obj) {
        if (isTraceEnabled()) {
            AAnYcst aAnYcstOZ7qYn = Bv3FS.oZ7qYn(str, obj);
            this.logger.log(FQCN, this.traceCapable ? Level.TRACE : Level.DEBUG, aAnYcstOZ7qYn.eszJ2B0a(), aAnYcstOZ7qYn.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Object obj) {
        if (this.logger.isEnabledFor(Level.WARN)) {
            AAnYcst aAnYcstOZ7qYn = Bv3FS.oZ7qYn(str, obj);
            this.logger.log(FQCN, Level.WARN, aAnYcstOZ7qYn.eszJ2B0a(), aAnYcstOZ7qYn.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Object obj, Object obj2) {
        if (this.logger.isDebugEnabled()) {
            AAnYcst aAnYcstRjljd6i = Bv3FS.rjljd6i(str, obj, obj2);
            this.logger.log(FQCN, Level.DEBUG, aAnYcstRjljd6i.eszJ2B0a(), aAnYcstRjljd6i.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Object obj, Object obj2) {
        if (this.logger.isEnabledFor(Level.ERROR)) {
            AAnYcst aAnYcstRjljd6i = Bv3FS.rjljd6i(str, obj, obj2);
            this.logger.log(FQCN, Level.ERROR, aAnYcstRjljd6i.eszJ2B0a(), aAnYcstRjljd6i.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str, Object obj, Object obj2) {
        if (this.logger.isInfoEnabled()) {
            AAnYcst aAnYcstRjljd6i = Bv3FS.rjljd6i(str, obj, obj2);
            this.logger.log(FQCN, Level.INFO, aAnYcstRjljd6i.eszJ2B0a(), aAnYcstRjljd6i.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Object obj, Object obj2) {
        if (this.logger.isEnabledFor(Level.WARN)) {
            AAnYcst aAnYcstRjljd6i = Bv3FS.rjljd6i(str, obj, obj2);
            this.logger.log(FQCN, Level.WARN, aAnYcstRjljd6i.eszJ2B0a(), aAnYcstRjljd6i.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void trace(String str, Object obj, Object obj2) {
        if (isTraceEnabled()) {
            AAnYcst aAnYcstRjljd6i = Bv3FS.rjljd6i(str, obj, obj2);
            this.logger.log(FQCN, this.traceCapable ? Level.TRACE : Level.DEBUG, aAnYcstRjljd6i.eszJ2B0a(), aAnYcstRjljd6i.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Object... objArr) {
        if (this.logger.isDebugEnabled()) {
            AAnYcst aAnYcstEszJ2B0a = Bv3FS.eszJ2B0a(str, objArr);
            this.logger.log(FQCN, Level.DEBUG, aAnYcstEszJ2B0a.eszJ2B0a(), aAnYcstEszJ2B0a.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Object... objArr) {
        if (this.logger.isEnabledFor(Level.ERROR)) {
            AAnYcst aAnYcstEszJ2B0a = Bv3FS.eszJ2B0a(str, objArr);
            this.logger.log(FQCN, Level.ERROR, aAnYcstEszJ2B0a.eszJ2B0a(), aAnYcstEszJ2B0a.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str, Object... objArr) {
        if (this.logger.isInfoEnabled()) {
            AAnYcst aAnYcstEszJ2B0a = Bv3FS.eszJ2B0a(str, objArr);
            this.logger.log(FQCN, Level.INFO, aAnYcstEszJ2B0a.eszJ2B0a(), aAnYcstEszJ2B0a.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Object... objArr) {
        if (this.logger.isEnabledFor(Level.WARN)) {
            AAnYcst aAnYcstEszJ2B0a = Bv3FS.eszJ2B0a(str, objArr);
            this.logger.log(FQCN, Level.WARN, aAnYcstEszJ2B0a.eszJ2B0a(), aAnYcstEszJ2B0a.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Throwable th2) {
        this.logger.log(FQCN, Level.DEBUG, str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Throwable th2) {
        this.logger.log(FQCN, Level.ERROR, str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str, Throwable th2) {
        this.logger.log(FQCN, Level.INFO, str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Throwable th2) {
        this.logger.log(FQCN, Level.WARN, str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR
    public void trace(String str, Object... objArr) {
        if (isTraceEnabled()) {
            AAnYcst aAnYcstEszJ2B0a = Bv3FS.eszJ2B0a(str, objArr);
            this.logger.log(FQCN, this.traceCapable ? Level.TRACE : Level.DEBUG, aAnYcstEszJ2B0a.eszJ2B0a(), aAnYcstEszJ2B0a.aXYSYCVY());
        }
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void trace(String str, Throwable th2) {
        this.logger.log(FQCN, this.traceCapable ? Level.TRACE : Level.DEBUG, str, th2);
    }
}
