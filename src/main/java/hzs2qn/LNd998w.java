package hzs2qn;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import wjvz9nzo.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final AtomicReference eszJ2B0a = new AtomicReference();
    public final androidx.collection.MY3jR aXYSYCVY = new androidx.collection.MY3jR();

    public void aXYSYCVY(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.aXYSYCVY) {
            this.aXYSYCVY.put(new JQAVH(cls, cls2, cls3), list);
        }
    }

    public List eszJ2B0a(Class cls, Class cls2, Class cls3) {
        List list;
        JQAVH jqavh = (JQAVH) this.eszJ2B0a.getAndSet(null);
        if (jqavh == null) {
            jqavh = new JQAVH(cls, cls2, cls3);
        } else {
            jqavh.eszJ2B0a(cls, cls2, cls3);
        }
        synchronized (this.aXYSYCVY) {
            list = (List) this.aXYSYCVY.get(jqavh);
        }
        this.eszJ2B0a.set(jqavh);
        return list;
    }
}
