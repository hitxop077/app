package p767za;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ServiceLoader;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 {
    public static volatile W7Cnq5 aXYSYCVY;
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(W7Cnq5.class);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends W7Cnq5 {
        public AAnYcst() {
            super();
        }

        @Override // p767za.W7Cnq5
        public Collection aXYSYCVY(ClassLoader classLoader) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends W7Cnq5 {
        public final boolean eLbhX59K;
        public Collection ivfTYNl;
        public WeakReference zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements Comparator {
            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                android.support.v4.media.MY3jR.eszJ2B0a(obj);
                android.support.v4.media.MY3jR.eszJ2B0a(obj2);
                return eszJ2B0a(null, null);
            }

            public int eszJ2B0a(XbU7b xbU7b, XbU7b xbU7b2) {
                throw null;
            }
        }

        public RFQ3AA8(boolean z10) {
            super();
            this.eLbhX59K = z10;
        }

        public static Collection zDWsfFRp(boolean z10, ClassLoader classLoader) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ServiceLoader.load(XbU7b.class, classLoader).iterator();
            while (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                arrayList.add(null);
            }
            if (arrayList.isEmpty()) {
                W7Cnq5.eszJ2B0a.debug("ServiceLoader {}(s) {}: []", XbU7b.class.getSimpleName(), z10 ? "registered" : "detected");
                return Collections.EMPTY_LIST;
            }
            Collections.sort(arrayList, new MY3jR());
            W7Cnq5.eszJ2B0a.info("ServiceLoader {}(s) {}: {}", XbU7b.class.getSimpleName(), z10 ? "registered" : "detected", arrayList);
            return Collections.unmodifiableList(arrayList);
        }

        @Override // p767za.W7Cnq5
        public synchronized Collection aXYSYCVY(ClassLoader classLoader) {
            WeakReference weakReference = this.zDWsfFRp;
            ClassLoader classLoader2 = weakReference == null ? null : (ClassLoader) weakReference.get();
            if (classLoader2 == null || classLoader2 != classLoader) {
                Collection collectionZDWsfFRp = zDWsfFRp(this.eLbhX59K, classLoader);
                this.zDWsfFRp = new WeakReference(classLoader);
                if (!this.eLbhX59K) {
                    collectionZDWsfFRp = Collections.EMPTY_LIST;
                }
                this.ivfTYNl = collectionZDWsfFRp;
            }
            return this.ivfTYNl;
        }
    }

    public static W7Cnq5 eLbhX59K() {
        W7Cnq5 rfq3aa8;
        W7Cnq5 w7Cnq5 = aXYSYCVY;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        synchronized (W7Cnq5.class) {
            try {
                W7Cnq5 w7Cnq6 = aXYSYCVY;
                if (w7Cnq6 != null) {
                    return w7Cnq6;
                }
                String strAXYSYCVY = LksRT6.aXYSYCVY("io.netty.bootstrap.extensions");
                eszJ2B0a.debug("-Dio.netty.bootstrap.extensions: {}", strAXYSYCVY);
                if ("serviceload".equalsIgnoreCase(strAXYSYCVY)) {
                    rfq3aa8 = new RFQ3AA8(true);
                } else {
                    rfq3aa8 = "log".equalsIgnoreCase(strAXYSYCVY) ? new RFQ3AA8(false) : new AAnYcst();
                }
                aXYSYCVY = rfq3aa8;
                return rfq3aa8;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Collection aXYSYCVY(ClassLoader classLoader);

    public W7Cnq5() {
    }
}
