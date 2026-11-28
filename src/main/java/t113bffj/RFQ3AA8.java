package t113bffj;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import n6gcj6.sMYe.vCeOCsg;
import wjvz9nzo.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RFQ3AA8 {
    public final Map eszJ2B0a = new HashMap();
    public final AAnYcst aXYSYCVY = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class AAnYcst {
        public final Queue eszJ2B0a = new ArrayDeque();

        public void aXYSYCVY(MY3jR mY3jR) {
            synchronized (this.eszJ2B0a) {
                try {
                    if (this.eszJ2B0a.size() < 10) {
                        this.eszJ2B0a.offer(mY3jR);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public MY3jR eszJ2B0a() {
            MY3jR mY3jR;
            synchronized (this.eszJ2B0a) {
                mY3jR = (MY3jR) this.eszJ2B0a.poll();
            }
            return mY3jR == null ? new MY3jR() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class MY3jR {
        public int aXYSYCVY;
        public final Lock eszJ2B0a = new ReentrantLock();
    }

    public void aXYSYCVY(String str) {
        MY3jR mY3jR;
        synchronized (this) {
            try {
                mY3jR = (MY3jR) Lx1jI.zDWsfFRp(this.eszJ2B0a.get(str));
                int i10 = mY3jR.aXYSYCVY;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + vCeOCsg.uGQOlZMeJVMk + mY3jR.aXYSYCVY);
                }
                int i11 = i10 - 1;
                mY3jR.aXYSYCVY = i11;
                if (i11 == 0) {
                    MY3jR mY3jR2 = (MY3jR) this.eszJ2B0a.remove(str);
                    if (!mY3jR2.equals(mY3jR)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + mY3jR + ", but actually removed: " + mY3jR2 + ", safeKey: " + str);
                    }
                    this.aXYSYCVY.aXYSYCVY(mY3jR2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mY3jR.eszJ2B0a.unlock();
    }

    public void eszJ2B0a(String str) {
        MY3jR mY3jREszJ2B0a;
        synchronized (this) {
            try {
                mY3jREszJ2B0a = (MY3jR) this.eszJ2B0a.get(str);
                if (mY3jREszJ2B0a == null) {
                    mY3jREszJ2B0a = this.aXYSYCVY.eszJ2B0a();
                    this.eszJ2B0a.put(str, mY3jREszJ2B0a);
                }
                mY3jREszJ2B0a.aXYSYCVY++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mY3jREszJ2B0a.eszJ2B0a.lock();
    }
}
