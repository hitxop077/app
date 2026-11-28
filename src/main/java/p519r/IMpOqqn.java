package p519r;

import f5zilcb.VVpVRy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements Executor {
    public static final Logger fdmP9GD = Logger.getLogger(IMpOqqn.class.getName());
    public final Executor njNibPNp;
    public final Deque vo5p9AUA = new ArrayDeque();
    public RFQ3AA8 gmzPK = RFQ3AA8.IDLE;
    public long zYD7SXW6 = 0;
    public final AAnYcst xINpNt2d = new AAnYcst(this, null);

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Runnable {
        public Runnable njNibPNp;

        public AAnYcst() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.njNibPNp.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            p519r.IMpOqqn.fdmP9GD.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.njNibPNp, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.njNibPNp = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void eszJ2B0a() {
            /*
                r8 = this;
                r0 = 0
                r1 = r0
            L2:
                r.IMpOqqn r2 = p519r.IMpOqqn.this     // Catch: java.lang.Throwable -> L58
                java.util.Deque r2 = p519r.IMpOqqn.eszJ2B0a(r2)     // Catch: java.lang.Throwable -> L58
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L2d
                r.IMpOqqn r0 = p519r.IMpOqqn.this     // Catch: java.lang.Throwable -> L20
                r.IMpOqqn$RFQ3AA8 r0 = p519r.IMpOqqn.aXYSYCVY(r0)     // Catch: java.lang.Throwable -> L20
                r.IMpOqqn$RFQ3AA8 r3 = r.IMpOqqn.RFQ3AA8.RUNNING     // Catch: java.lang.Throwable -> L20
                if (r0 != r3) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
            L18:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                goto L48
            L20:
                r0 = move-exception
                goto L7d
            L22:
                r.IMpOqqn r0 = p519r.IMpOqqn.this     // Catch: java.lang.Throwable -> L20
                p519r.IMpOqqn.zDWsfFRp(r0)     // Catch: java.lang.Throwable -> L20
                r.IMpOqqn r0 = p519r.IMpOqqn.this     // Catch: java.lang.Throwable -> L20
                p519r.IMpOqqn.eLbhX59K(r0, r3)     // Catch: java.lang.Throwable -> L20
                r0 = 1
            L2d:
                r.IMpOqqn r3 = p519r.IMpOqqn.this     // Catch: java.lang.Throwable -> L20
                java.util.Deque r3 = p519r.IMpOqqn.eszJ2B0a(r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
                r8.njNibPNp = r3     // Catch: java.lang.Throwable -> L20
                if (r3 != 0) goto L49
                r.IMpOqqn r0 = p519r.IMpOqqn.this     // Catch: java.lang.Throwable -> L20
                r.IMpOqqn$RFQ3AA8 r3 = r.IMpOqqn.RFQ3AA8.IDLE     // Catch: java.lang.Throwable -> L20
                p519r.IMpOqqn.eLbhX59K(r0, r3)     // Catch: java.lang.Throwable -> L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
                goto L18
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.njNibPNp     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
                r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            L55:
                r8.njNibPNp = r2     // Catch: java.lang.Throwable -> L58
                goto L2
            L58:
                r0 = move-exception
                goto L7f
            L5a:
                r0 = move-exception
                goto L7a
            L5c:
                r3 = move-exception
                java.util.logging.Logger r4 = p519r.IMpOqqn.ivfTYNl()     // Catch: java.lang.Throwable -> L5a
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
                r6.<init>()     // Catch: java.lang.Throwable -> L5a
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.Runnable r7 = r8.njNibPNp     // Catch: java.lang.Throwable -> L5a
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
                goto L55
            L7a:
                r8.njNibPNp = r2     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L7d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                throw r0     // Catch: java.lang.Throwable -> L58
            L7f:
                if (r1 == 0) goto L88
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L88:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: r.IMpOqqn.AAnYcst.eszJ2B0a():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                eszJ2B0a();
            } catch (Error e10) {
                synchronized (IMpOqqn.this.vo5p9AUA) {
                    IMpOqqn.this.gmzPK = RFQ3AA8.IDLE;
                    throw e10;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.njNibPNp;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + IMpOqqn.this.gmzPK + "}";
        }

        public /* synthetic */ AAnYcst(IMpOqqn iMpOqqn, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Runnable njNibPNp;

        public MY3jR(Runnable runnable) {
            this.njNibPNp = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.run();
        }

        public String toString() {
            return this.njNibPNp.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public IMpOqqn(Executor executor) {
        this.njNibPNp = (Executor) VVpVRy.uTIfLNK0(executor);
    }

    public static /* synthetic */ long zDWsfFRp(IMpOqqn iMpOqqn) {
        long j10 = iMpOqqn.zYD7SXW6;
        iMpOqqn.zYD7SXW6 = 1 + j10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        RFQ3AA8 rfq3aa8;
        boolean z10;
        VVpVRy.uTIfLNK0(runnable);
        synchronized (this.vo5p9AUA) {
            RFQ3AA8 rfq3aa9 = this.gmzPK;
            if (rfq3aa9 != RFQ3AA8.RUNNING && rfq3aa9 != (rfq3aa8 = RFQ3AA8.QUEUED)) {
                long j10 = this.zYD7SXW6;
                MY3jR mY3jR = new MY3jR(runnable);
                this.vo5p9AUA.add(mY3jR);
                RFQ3AA8 rfq3aa10 = RFQ3AA8.QUEUING;
                this.gmzPK = rfq3aa10;
                try {
                    this.njNibPNp.execute(this.xINpNt2d);
                    if (this.gmzPK != rfq3aa10) {
                        return;
                    }
                    synchronized (this.vo5p9AUA) {
                        try {
                            if (this.zYD7SXW6 == j10 && this.gmzPK == rfq3aa10) {
                                this.gmzPK = rfq3aa8;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.vo5p9AUA) {
                        try {
                            RFQ3AA8 rfq3aa11 = this.gmzPK;
                            if (rfq3aa11 != RFQ3AA8.IDLE && rfq3aa11 != RFQ3AA8.QUEUING) {
                                z10 = false;
                            } else if (this.vo5p9AUA.removeLastOccurrence(mY3jR)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
            }
            this.vo5p9AUA.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.njNibPNp + "}";
    }
}
