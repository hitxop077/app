package p269io.netty.util.internal.logging;

import java.io.ObjectStreamException;
import java.io.Serializable;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements LNd998w, Serializable {
    static final String EXCEPTION_MESSAGE = "Unexpected exception:";
    private static final long serialVersionUID = -6382972526573193470L;
    private final String name;

    /* JADX INFO: renamed from: io.netty.util.internal.logging.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C1444MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[RFQ3AA8.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[RFQ3AA8.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[RFQ3AA8.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MY3jR(String str) {
        this.name = (String) VVpVRy.eLbhX59K(str, "name");
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void debug(String str);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void debug(String str, Throwable th2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    public void debug(Throwable th2) {
        debug(EXCEPTION_MESSAGE, th2);
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void error(String str);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void error(String str, Throwable th2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void error(String str, Object... objArr);

    public void error(Throwable th2) {
        error(EXCEPTION_MESSAGE, th2);
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void info(String str);

    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void info(String str, Throwable th2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void info(String str, Object... objArr);

    public void info(Throwable th2) {
        info(EXCEPTION_MESSAGE, th2);
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ boolean isDebugEnabled();

    public boolean isEnabled(RFQ3AA8 rfq3aa8) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            return isTraceEnabled();
        }
        if (i10 == 2) {
            return isDebugEnabled();
        }
        if (i10 == 3) {
            return isInfoEnabled();
        }
        if (i10 == 4) {
            return isWarnEnabled();
        }
        if (i10 == 5) {
            return isErrorEnabled();
        }
        throw new Error();
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ boolean isWarnEnabled();

    public void log(RFQ3AA8 rfq3aa8, String str, Throwable th2) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            trace(str, th2);
            return;
        }
        if (i10 == 2) {
            debug(str, th2);
            return;
        }
        if (i10 == 3) {
            info(str, th2);
        } else if (i10 == 4) {
            warn(str, th2);
        } else {
            if (i10 != 5) {
                throw new Error();
            }
            error(str, th2);
        }
    }

    public String name() {
        return this.name;
    }

    public Object readResolve() throws ObjectStreamException {
        return N1vNRFSd.eLbhX59K(name());
    }

    public String toString() {
        return H8UuVVi.rjljd6i(this) + '(' + name() + ')';
    }

    public abstract /* synthetic */ void trace(String str);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void trace(String str, Throwable th2);

    public abstract /* synthetic */ void trace(String str, Object... objArr);

    public void trace(Throwable th2) {
        trace(EXCEPTION_MESSAGE, th2);
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void warn(String str);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void warn(String str, Throwable th2);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    @Override // p269io.netty.util.internal.logging.LNd998w
    public void warn(Throwable th2) {
        warn(EXCEPTION_MESSAGE, th2);
    }

    public void log(RFQ3AA8 rfq3aa8, Throwable th2) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            trace(th2);
            return;
        }
        if (i10 == 2) {
            debug(th2);
            return;
        }
        if (i10 == 3) {
            info(th2);
        } else if (i10 == 4) {
            warn(th2);
        } else {
            if (i10 == 5) {
                error(th2);
                return;
            }
            throw new Error();
        }
    }

    public void log(RFQ3AA8 rfq3aa8, String str) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            trace(str);
            return;
        }
        if (i10 == 2) {
            debug(str);
            return;
        }
        if (i10 == 3) {
            info(str);
        } else if (i10 == 4) {
            warn(str);
        } else {
            if (i10 == 5) {
                error(str);
                return;
            }
            throw new Error();
        }
    }

    public void log(RFQ3AA8 rfq3aa8, String str, Object obj) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            trace(str, obj);
            return;
        }
        if (i10 == 2) {
            debug(str, obj);
            return;
        }
        if (i10 == 3) {
            info(str, obj);
        } else if (i10 == 4) {
            warn(str, obj);
        } else {
            if (i10 == 5) {
                error(str, obj);
                return;
            }
            throw new Error();
        }
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public void log(RFQ3AA8 rfq3aa8, String str, Object obj, Object obj2) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            trace(str, obj, obj2);
            return;
        }
        if (i10 == 2) {
            debug(str, obj, obj2);
            return;
        }
        if (i10 == 3) {
            info(str, obj, obj2);
        } else if (i10 == 4) {
            warn(str, obj, obj2);
        } else {
            if (i10 == 5) {
                error(str, obj, obj2);
                return;
            }
            throw new Error();
        }
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public void log(RFQ3AA8 rfq3aa8, String str, Object... objArr) {
        int i10 = C1444MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            trace(str, objArr);
            return;
        }
        if (i10 == 2) {
            debug(str, objArr);
            return;
        }
        if (i10 == 3) {
            info(str, objArr);
        } else if (i10 == 4) {
            warn(str, objArr);
        } else {
            if (i10 == 5) {
                error(str, objArr);
                return;
            }
            throw new Error();
        }
    }
}
