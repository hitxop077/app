package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ROakya extends PNhZ1c {
    public void hFmLjv(long j10, VaiTyLF.RFQ3AA8 rfq3aa8) {
        Kuh1mAB7.pz7TsV.vY04b(j10, rfq3aa8);
    }

    public final void jQ1un5PA() {
        Thread threadSxIF4R1 = sxIF4R1();
        if (Thread.currentThread() != threadSxIF4R1) {
            RFQ3AA8.eszJ2B0a();
            LockSupport.unpark(threadSxIF4R1);
        }
    }

    public abstract Thread sxIF4R1();
}
