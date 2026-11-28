package p269io.netty.util.internal.logging;

import ku.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy extends MY3jR {
    private static final long serialVersionUID = 108038972685130825L;
    private final transient RFQ3AA8 logger;

    public VVpVRy(RFQ3AA8 rfq3aa8) {
        super(rfq3aa8.getName());
        this.logger = rfq3aa8;
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str) {
        this.logger.debug(str);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str) {
        this.logger.error(str);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str) {
        this.logger.info(str);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isErrorEnabled() {
        return this.logger.isErrorEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isInfoEnabled() {
        return this.logger.isInfoEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isTraceEnabled() {
        return this.logger.isTraceEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public boolean isWarnEnabled() {
        return this.logger.isWarnEnabled();
    }

    @Override // p269io.netty.util.internal.logging.MY3jR
    public void trace(String str) {
        this.logger.trace(str);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str) {
        this.logger.warn(str);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Object obj) {
        this.logger.debug(str, obj);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Object obj) {
        this.logger.error(str, obj);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR
    public void info(String str, Object obj) {
        this.logger.info(str, obj);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void trace(String str, Object obj) {
        this.logger.trace(str, obj);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Object obj) {
        this.logger.warn(str, obj);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Object obj, Object obj2) {
        this.logger.debug(str, obj, obj2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Object obj, Object obj2) {
        this.logger.error(str, obj, obj2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str, Object obj, Object obj2) {
        this.logger.info(str, obj, obj2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void trace(String str, Object obj, Object obj2) {
        this.logger.trace(str, obj, obj2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Object... objArr) {
        this.logger.warn(str, objArr);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Object... objArr) {
        this.logger.debug(str, objArr);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Object... objArr) {
        this.logger.error(str, objArr);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str, Object... objArr) {
        this.logger.info(str, objArr);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR
    public void trace(String str, Object... objArr) {
        this.logger.trace(str, objArr);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Object obj, Object obj2) {
        this.logger.warn(str, obj, obj2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void debug(String str, Throwable th2) {
        this.logger.debug(str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void error(String str, Throwable th2) {
        this.logger.error(str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void info(String str, Throwable th2) {
        this.logger.info(str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void trace(String str, Throwable th2) {
        this.logger.trace(str, th2);
    }

    @Override // p269io.netty.util.internal.logging.MY3jR, p269io.netty.util.internal.logging.LNd998w
    public void warn(String str, Throwable th2) {
        this.logger.warn(str, th2);
    }
}
