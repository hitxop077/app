package dqrdahh;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements Executor {
    public final Executor vo5p9AUA;
    public final Deque njNibPNp = new ArrayDeque();
    public final AAnYcst gmzPK = new AAnYcst();
    public RFQ3AA8 zYD7SXW6 = RFQ3AA8.IDLE;
    public long xINpNt2d = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0034 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            if (r1 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        
            nuw20tz.BcXKTU.zDWsfFRp("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void eszJ2B0a() {
            /*
                r9 = this;
                r0 = 0
                r1 = r0
            L2:
                dqrdahh.W7Cnq5 r2 = dqrdahh.W7Cnq5.this     // Catch: java.lang.Throwable -> L49
                java.util.Deque r2 = r2.njNibPNp     // Catch: java.lang.Throwable -> L49
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L49
                if (r0 != 0) goto L28
                dqrdahh.W7Cnq5 r0 = dqrdahh.W7Cnq5.this     // Catch: java.lang.Throwable -> L1c
                dqrdahh.W7Cnq5$RFQ3AA8 r3 = r0.zYD7SXW6     // Catch: java.lang.Throwable -> L1c
                dqrdahh.W7Cnq5$RFQ3AA8 r4 = dqrdahh.W7Cnq5.RFQ3AA8.RUNNING     // Catch: java.lang.Throwable -> L1c
                if (r3 != r4) goto L1e
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                if (r1 == 0) goto L3e
            L14:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                goto L3e
            L1c:
                r0 = move-exception
                goto L63
            L1e:
                long r5 = r0.xINpNt2d     // Catch: java.lang.Throwable -> L1c
                r7 = 1
                long r5 = r5 + r7
                r0.xINpNt2d = r5     // Catch: java.lang.Throwable -> L1c
                r0.zYD7SXW6 = r4     // Catch: java.lang.Throwable -> L1c
                r0 = 1
            L28:
                dqrdahh.W7Cnq5 r3 = dqrdahh.W7Cnq5.this     // Catch: java.lang.Throwable -> L1c
                java.util.Deque r3 = r3.njNibPNp     // Catch: java.lang.Throwable -> L1c
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L1c
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L1c
                if (r3 != 0) goto L3f
                dqrdahh.W7Cnq5 r0 = dqrdahh.W7Cnq5.this     // Catch: java.lang.Throwable -> L1c
                dqrdahh.W7Cnq5$RFQ3AA8 r3 = dqrdahh.W7Cnq5.RFQ3AA8.IDLE     // Catch: java.lang.Throwable -> L1c
                r0.zYD7SXW6 = r3     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                if (r1 == 0) goto L3e
                goto L14
            L3e:
                return
            L3f:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L49
                r1 = r1 | r2
                r3.run()     // Catch: java.lang.Throwable -> L49 java.lang.RuntimeException -> L4b
                goto L2
            L49:
                r0 = move-exception
                goto L65
            L4b:
                r2 = move-exception
                java.lang.String r4 = "SequentialExecutor"
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
                r5.<init>()     // Catch: java.lang.Throwable -> L49
                java.lang.String r6 = "Exception while executing runnable "
                r5.append(r6)     // Catch: java.lang.Throwable -> L49
                r5.append(r3)     // Catch: java.lang.Throwable -> L49
                java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L49
                nuw20tz.BcXKTU.zDWsfFRp(r4, r3, r2)     // Catch: java.lang.Throwable -> L49
                goto L2
            L63:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                throw r0     // Catch: java.lang.Throwable -> L49
            L65:
                if (r1 == 0) goto L6e
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L6e:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: dqrdahh.W7Cnq5.AAnYcst.eszJ2B0a():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                eszJ2B0a();
            } catch (Error e10) {
                synchronized (W7Cnq5.this.njNibPNp) {
                    W7Cnq5.this.zYD7SXW6 = RFQ3AA8.IDLE;
                    throw e10;
                }
            }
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public W7Cnq5(Executor executor) {
        this.vo5p9AUA = (Executor) HicDZW.dUI84(executor);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        RFQ3AA8 rfq3aa8;
        boolean z10;
        HicDZW.dUI84(runnable);
        synchronized (this.njNibPNp) {
            RFQ3AA8 rfq3aa9 = this.zYD7SXW6;
            if (rfq3aa9 != RFQ3AA8.RUNNING && rfq3aa9 != (rfq3aa8 = RFQ3AA8.QUEUED)) {
                long j10 = this.xINpNt2d;
                MY3jR mY3jR = new MY3jR(runnable);
                this.njNibPNp.add(mY3jR);
                RFQ3AA8 rfq3aa10 = RFQ3AA8.QUEUING;
                this.zYD7SXW6 = rfq3aa10;
                try {
                    this.vo5p9AUA.execute(this.gmzPK);
                    if (this.zYD7SXW6 != rfq3aa10) {
                        return;
                    }
                    synchronized (this.njNibPNp) {
                        try {
                            if (this.xINpNt2d == j10 && this.zYD7SXW6 == rfq3aa10) {
                                this.zYD7SXW6 = rfq3aa8;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.njNibPNp) {
                        try {
                            RFQ3AA8 rfq3aa11 = this.zYD7SXW6;
                            if (rfq3aa11 != RFQ3AA8.IDLE && rfq3aa11 != RFQ3AA8.QUEUING) {
                                z10 = false;
                            } else if (this.njNibPNp.removeLastOccurrence(mY3jR)) {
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
            this.njNibPNp.add(runnable);
        }
    }
}
