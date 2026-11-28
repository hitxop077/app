package J1;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements AAnYcst.MY3jR {
    public final ThreadPoolExecutor aXYSYCVY;
    public final BlockingQueue eszJ2B0a;
    public final ArrayDeque eLbhX59K = new ArrayDeque();
    public AAnYcst zDWsfFRp = null;

    public RFQ3AA8() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.eszJ2B0a = linkedBlockingQueue;
        this.aXYSYCVY = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    public final void aXYSYCVY() {
        AAnYcst aAnYcst = (AAnYcst) this.eLbhX59K.poll();
        this.zDWsfFRp = aAnYcst;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K(this.aXYSYCVY);
        }
    }

    public void eLbhX59K(AAnYcst aAnYcst) {
        aAnYcst.eszJ2B0a(this);
        this.eLbhX59K.add(aAnYcst);
        if (this.zDWsfFRp == null) {
            aXYSYCVY();
        }
    }

    @Override // J1.AAnYcst.MY3jR
    public void eszJ2B0a(AAnYcst aAnYcst) {
        this.zDWsfFRp = null;
        aXYSYCVY();
    }
}
