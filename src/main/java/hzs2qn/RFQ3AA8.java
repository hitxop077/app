package hzs2qn;

import d14g6x.AXWzg4r;
import d14g6x.HicDZW;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import pu9bv6dy.W7Cnq5;
import wjvz9nzo.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public static final AXWzg4r eLbhX59K = new AXWzg4r(Object.class, Object.class, Object.class, Collections.singletonList(new HicDZW(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new W7Cnq5(), null)), null);
    public final androidx.collection.MY3jR eszJ2B0a = new androidx.collection.MY3jR();
    public final AtomicReference aXYSYCVY = new AtomicReference();

    public final JQAVH aXYSYCVY(Class cls, Class cls2, Class cls3) {
        JQAVH jqavh = (JQAVH) this.aXYSYCVY.getAndSet(null);
        if (jqavh == null) {
            jqavh = new JQAVH();
        }
        jqavh.eszJ2B0a(cls, cls2, cls3);
        return jqavh;
    }

    public boolean eLbhX59K(AXWzg4r aXWzg4r) {
        return eLbhX59K.equals(aXWzg4r);
    }

    public AXWzg4r eszJ2B0a(Class cls, Class cls2, Class cls3) {
        AXWzg4r aXWzg4r;
        JQAVH jqavhAXYSYCVY = aXYSYCVY(cls, cls2, cls3);
        synchronized (this.eszJ2B0a) {
            aXWzg4r = (AXWzg4r) this.eszJ2B0a.get(jqavhAXYSYCVY);
        }
        this.aXYSYCVY.set(jqavhAXYSYCVY);
        return aXWzg4r;
    }

    public void zDWsfFRp(Class cls, Class cls2, Class cls3, AXWzg4r aXWzg4r) {
        synchronized (this.eszJ2B0a) {
            androidx.collection.MY3jR mY3jR = this.eszJ2B0a;
            JQAVH jqavh = new JQAVH(cls, cls2, cls3);
            if (aXWzg4r == null) {
                aXWzg4r = eLbhX59K;
            }
            mY3jR.put(jqavh, aXWzg4r);
        }
    }
}
