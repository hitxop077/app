package Y9;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 {
    public static volatile RFQ3AA8 mTWLV;
    public final Map aXYSYCVY;
    public final Y9.MY3jR dUI84;
    public final Map eLbhX59K;
    public final Map eszJ2B0a;
    public final XbU7b ivfTYNl;
    public final Lx1jI oZ7qYn;
    public final Y9.AAnYcst osx7Pl0E;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final ExecutorService rjljd6i;
    public final boolean uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean yxejkub;
    public final ThreadLocal zDWsfFRp;
    public final boolean zPJpxWz;
    public static final LNd998w rJCQt16 = new LNd998w();
    public static final Map jAM6dcNA = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VVpVRy.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[VVpVRy.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[VVpVRy.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[VVpVRy.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[VVpVRy.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        public MY3jR() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public C0242RFQ3AA8 initialValue() {
            return new C0242RFQ3AA8();
        }
    }

    /* JADX INFO: renamed from: Y9.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0242RFQ3AA8 {
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public final List eszJ2B0a = new ArrayList();
        public boolean ivfTYNl;
        public Object zDWsfFRp;
    }

    public RFQ3AA8() {
        this(rJCQt16);
    }

    public static RFQ3AA8 aXYSYCVY() {
        if (mTWLV == null) {
            synchronized (RFQ3AA8.class) {
                try {
                    if (mTWLV == null) {
                        mTWLV = new RFQ3AA8();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mTWLV;
    }

    public static void eszJ2B0a(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                eszJ2B0a(list, cls.getInterfaces());
            }
        }
    }

    public final boolean dUI84(Object obj, C0242RFQ3AA8 c0242rfq3aa8, Class cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.eszJ2B0a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            c0242rfq3aa8.zDWsfFRp = obj;
            try {
                rjljd6i(null, obj, c0242rfq3aa8.eLbhX59K);
                boolean z10 = c0242rfq3aa8.ivfTYNl;
                c0242rfq3aa8.zDWsfFRp = null;
                c0242rfq3aa8.ivfTYNl = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th2) {
                c0242rfq3aa8.zDWsfFRp = null;
                c0242rfq3aa8.ivfTYNl = false;
                throw th2;
            }
        }
        return true;
    }

    public void eLbhX59K(GU39Hcg gU39Hcg) {
        Object obj = gU39Hcg.eszJ2B0a;
        GU39Hcg.eszJ2B0a(gU39Hcg);
        throw null;
    }

    public void ivfTYNl(Object obj) {
        C0242RFQ3AA8 c0242rfq3aa8 = (C0242RFQ3AA8) this.zDWsfFRp.get();
        List list = c0242rfq3aa8.eszJ2B0a;
        list.add(obj);
        if (c0242rfq3aa8.aXYSYCVY) {
            return;
        }
        c0242rfq3aa8.eLbhX59K = Looper.getMainLooper() == Looper.myLooper();
        c0242rfq3aa8.aXYSYCVY = true;
        if (c0242rfq3aa8.ivfTYNl) {
            throw new N1vNRFSd("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                osx7Pl0E(list.remove(0), c0242rfq3aa8);
            } catch (Throwable th2) {
                c0242rfq3aa8.aXYSYCVY = false;
                c0242rfq3aa8.eLbhX59K = false;
                throw th2;
            }
        }
        c0242rfq3aa8.aXYSYCVY = false;
        c0242rfq3aa8.eLbhX59K = false;
    }

    public void oZ7qYn(Object obj) {
        synchronized (this.eLbhX59K) {
            this.eLbhX59K.put(obj.getClass(), obj);
        }
        ivfTYNl(obj);
    }

    public final void osx7Pl0E(Object obj, C0242RFQ3AA8 c0242rfq3aa8) {
        boolean zDUI84;
        Class<?> cls = obj.getClass();
        if (this.yxejkub) {
            List listZDWsfFRp = zDWsfFRp(cls);
            int size = listZDWsfFRp.size();
            zDUI84 = false;
            for (int i10 = 0; i10 < size; i10++) {
                zDUI84 |= dUI84(obj, c0242rfq3aa8, (Class) listZDWsfFRp.get(i10));
            }
        } else {
            zDUI84 = dUI84(obj, c0242rfq3aa8, cls);
        }
        if (zDUI84) {
            return;
        }
        if (this.q1ORKN) {
            cls.toString();
        }
        if (!this.uYRSwDm || cls == W7Cnq5.class || cls == JQAVH.class) {
            return;
        }
        ivfTYNl(new W7Cnq5(this, obj));
    }

    public final void rjljd6i(Bv3FS bv3FS, Object obj, boolean z10) {
        int[] iArr = AAnYcst.eszJ2B0a;
        throw null;
    }

    public final List zDWsfFRp(Class cls) {
        List arrayList;
        Map map = jAM6dcNA;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        eszJ2B0a(arrayList, superclass.getInterfaces());
                    }
                    jAM6dcNA.put(cls, arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    public RFQ3AA8(LNd998w lNd998w) {
        this.zDWsfFRp = new MY3jR();
        this.eszJ2B0a = new HashMap();
        this.aXYSYCVY = new HashMap();
        this.eLbhX59K = new ConcurrentHashMap();
        this.ivfTYNl = new XbU7b(this, Looper.getMainLooper(), 10);
        this.osx7Pl0E = new Y9.AAnYcst(this);
        this.dUI84 = new Y9.MY3jR(this);
        this.oZ7qYn = new Lx1jI(lNd998w.oZ7qYn);
        this.qLLw0g = lNd998w.eszJ2B0a;
        this.q1ORKN = lNd998w.aXYSYCVY;
        this.uTIfLNK0 = lNd998w.eLbhX59K;
        this.uYRSwDm = lNd998w.zDWsfFRp;
        this.zPJpxWz = lNd998w.ivfTYNl;
        this.yxejkub = lNd998w.osx7Pl0E;
        this.rjljd6i = lNd998w.dUI84;
    }
}
