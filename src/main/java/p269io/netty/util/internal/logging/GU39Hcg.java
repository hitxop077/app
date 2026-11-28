package p269io.netty.util.internal.logging;

import java.security.AccessController;
import java.security.PrivilegedAction;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.spi.ExtendedLogger;
import org.apache.logging.log4j.spi.ExtendedLoggerWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GU39Hcg extends ExtendedLoggerWrapper implements LNd998w {
    public static final boolean njNibPNp = ((Boolean) AccessController.doPrivileged(new MY3jR())).booleanValue();

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[RFQ3AA8.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[RFQ3AA8.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[RFQ3AA8.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean run() {
            try {
                Logger.class.getMethod("debug", String.class, Object.class);
                return Boolean.FALSE;
            } catch (NoSuchMethodException unused) {
                return Boolean.TRUE;
            } catch (SecurityException unused2) {
                return Boolean.FALSE;
            }
        }
    }

    public GU39Hcg(Logger logger) {
        super((ExtendedLogger) logger, logger.getName(), logger.getMessageFactory());
        if (njNibPNp) {
            throw new UnsupportedOperationException("Log4J2 version mismatch");
        }
    }

    public static Level eszJ2B0a(RFQ3AA8 rfq3aa8) {
        int i10 = AAnYcst.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            return Level.INFO;
        }
        if (i10 == 2) {
            return Level.DEBUG;
        }
        if (i10 == 3) {
            return Level.WARN;
        }
        if (i10 == 4) {
            return Level.ERROR;
        }
        if (i10 == 5) {
            return Level.TRACE;
        }
        throw new Error();
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public void log(RFQ3AA8 rfq3aa8, String str, Object obj, Object obj2) {
        log(eszJ2B0a(rfq3aa8), str, obj, obj2);
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public void log(RFQ3AA8 rfq3aa8, String str, Object... objArr) {
        log(eszJ2B0a(rfq3aa8), str, objArr);
    }

    @Override // p269io.netty.util.internal.logging.LNd998w
    public void warn(Throwable th2) {
        log(Level.WARN, gVZkz.TbQaRTshbLWJ, th2);
    }
}
