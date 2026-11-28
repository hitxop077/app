package vdo29;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends pefphh2.MY3jR implements jcwfs78.NUIvmoc {
    public final Set mTWLV;
    public final Semaphore yxejkub;

    public XbU7b(Context context, Set set) {
        super(context);
        this.yxejkub = new Semaphore(0);
        this.mTWLV = set;
    }

    @Override // pefphh2.MY3jR
    public final /* bridge */ /* synthetic */ Object fk0tr() {
        Iterator it2 = this.mTWLV.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (((com.google.android.gms.common.api.N1vNRFSd) it2.next()).uYRSwDm(this)) {
                i10++;
            }
        }
        try {
            this.yxejkub.tryAcquire(i10, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // pefphh2.RFQ3AA8
    public final void jAM6dcNA() {
        this.yxejkub.drainPermits();
        oZ7qYn();
    }

    @Override // jcwfs78.NUIvmoc
    public final void onComplete() {
        this.yxejkub.release();
    }
}
