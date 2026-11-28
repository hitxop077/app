package z4yzqcs;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class U080F implements kh5243.N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends MY3jR implements ScheduledFuture {
        public AAnYcst(Throwable th2) {
            super(th2);
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends U080F {
        public final Throwable njNibPNp;

        public MY3jR(Throwable th2) {
            this.njNibPNp = th2;
        }

        @Override // z4yzqcs.U080F, java.util.concurrent.Future
        public Object get() throws ExecutionException {
            throw new ExecutionException(this.njNibPNp);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.njNibPNp + "]]";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends U080F {
        public static final U080F vo5p9AUA = new RFQ3AA8(null);
        public final Object njNibPNp;

        public RFQ3AA8(Object obj) {
            this.njNibPNp = obj;
        }

        @Override // z4yzqcs.U080F, java.util.concurrent.Future
        public Object get() {
            return this.njNibPNp;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.njNibPNp + "]]";
        }
    }

    public static kh5243.N1vNRFSd rJCQt16() {
        return RFQ3AA8.vo5p9AUA;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract Object get();

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        wodoxfe.HicDZW.dUI84(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    @Override // kh5243.N1vNRFSd
    public void yxejkub(Runnable runnable, Executor executor) {
        wodoxfe.HicDZW.dUI84(runnable);
        wodoxfe.HicDZW.dUI84(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            BcXKTU.zDWsfFRp("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }
}
