package rw06e;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final Map zDWsfFRp = new LinkedHashMap();
    public final RFQ3AA8 aXYSYCVY;
    public final ReentrantLock eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eLbhX59K(String str) {
            return new RFQ3AA8(str);
        }

        public final ReentrantLock zDWsfFRp(String str) {
            ReentrantLock reentrantLock;
            synchronized (this) {
                try {
                    Map map = AAnYcst.zDWsfFRp;
                    Object reentrantLock2 = map.get(str);
                    if (reentrantLock2 == null) {
                        reentrantLock2 = new ReentrantLock();
                        map.put(str, reentrantLock2);
                    }
                    reentrantLock = (ReentrantLock) reentrantLock2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return reentrantLock;
        }

        public MY3jR() {
        }
    }

    public AAnYcst(String filename, boolean z10) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        MY3jR mY3jR = eLbhX59K;
        this.eszJ2B0a = mY3jR.zDWsfFRp(filename);
        this.aXYSYCVY = z10 ? mY3jR.eLbhX59K(filename) : null;
    }

    public final Object aXYSYCVY(Function0 onLocked, Function1 onLockError) {
        Intrinsics.checkNotNullParameter(onLocked, "onLocked");
        Intrinsics.checkNotNullParameter(onLockError, "onLockError");
        this.eszJ2B0a.lock();
        boolean z10 = false;
        try {
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a();
            }
            z10 = true;
            try {
                Object objInvoke = onLocked.invoke();
                RFQ3AA8 rfq3aa9 = this.aXYSYCVY;
                if (rfq3aa9 != null) {
                    rfq3aa9.aXYSYCVY();
                }
                this.eszJ2B0a.unlock();
                return objInvoke;
            } catch (Throwable th2) {
                RFQ3AA8 rfq3aa10 = this.aXYSYCVY;
                if (rfq3aa10 != null) {
                    rfq3aa10.aXYSYCVY();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (z10) {
                    throw th3;
                }
                onLockError.invoke(th3);
                throw new KotlinNothingValueException();
            } catch (Throwable th4) {
                this.eszJ2B0a.unlock();
                throw th4;
            }
        }
    }
}
