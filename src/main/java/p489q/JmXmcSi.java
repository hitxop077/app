package p489q;

import M.AAnYcst;
import M.LNd998w;
import M.MY3jR;
import M.RFQ3AA8;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JmXmcSi implements LNd998w, RFQ3AA8 {
    public final Executor eLbhX59K;
    public final Map eszJ2B0a = new HashMap();
    public Queue aXYSYCVY = new ArrayDeque();

    public JmXmcSi(Executor executor) {
        this.eLbhX59K = executor;
    }

    @Override // M.LNd998w
    public void aXYSYCVY(Class cls, AAnYcst aAnYcst) {
        eszJ2B0a(cls, this.eLbhX59K, aAnYcst);
    }

    @Override // M.LNd998w
    public synchronized void eszJ2B0a(Class cls, Executor executor, AAnYcst aAnYcst) {
        try {
            ItX6BnZf.aXYSYCVY(cls);
            ItX6BnZf.aXYSYCVY(aAnYcst);
            ItX6BnZf.aXYSYCVY(executor);
            if (!this.eszJ2B0a.containsKey(cls)) {
                this.eszJ2B0a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.eszJ2B0a.get(cls)).put(aAnYcst, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized Set ivfTYNl(MY3jR mY3jR) {
        throw null;
    }

    public void osx7Pl0E(final MY3jR mY3jR) {
        ItX6BnZf.aXYSYCVY(mY3jR);
        synchronized (this) {
            try {
                Queue queue = this.aXYSYCVY;
                if (queue != null) {
                    queue.add(mY3jR);
                    return;
                }
                for (final Map.Entry entry : ivfTYNl(mY3jR)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, mY3jR) { // from class: q.AXWzg4r
                        public final /* synthetic */ Map.Entry njNibPNp;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((AAnYcst) this.njNibPNp.getKey()).eszJ2B0a(null);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void zDWsfFRp() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.aXYSYCVY;
                if (queue != null) {
                    this.aXYSYCVY = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (queue != null) {
            Iterator it2 = queue.iterator();
            while (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                osx7Pl0E(null);
            }
        }
    }
}
