package wjevkne;

import com.bumptech.glide.JQAVH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final MY3jR aXYSYCVY;
    public final com.bumptech.glide.load.model.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Map eszJ2B0a = new HashMap();

        /* JADX INFO: renamed from: wjevkne.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2320MY3jR {
            public final List eszJ2B0a;

            public C2320MY3jR(List list) {
                this.eszJ2B0a = list;
            }
        }

        public List aXYSYCVY(Class cls) {
            C2320MY3jR c2320MY3jR = (C2320MY3jR) this.eszJ2B0a.get(cls);
            if (c2320MY3jR == null) {
                return null;
            }
            return c2320MY3jR.eszJ2B0a;
        }

        public void eLbhX59K(Class cls, List list) {
            if (((C2320MY3jR) this.eszJ2B0a.put(cls, new C2320MY3jR(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }

        public void eszJ2B0a() {
            this.eszJ2B0a.clear();
        }
    }

    public GU39Hcg(wodoxfe.XbU7b xbU7b) {
        this(new com.bumptech.glide.load.model.LNd998w(xbU7b));
    }

    public static Class aXYSYCVY(Object obj) {
        return obj.getClass();
    }

    public final void dUI84(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((W7Cnq5) it2.next()).teardown();
        }
    }

    public synchronized List eLbhX59K(Class cls) {
        return this.eszJ2B0a.dUI84(cls);
    }

    public synchronized void eszJ2B0a(Class cls, Class cls2, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a.aXYSYCVY(cls, cls2, w7Cnq5);
        this.aXYSYCVY.eszJ2B0a();
    }

    public final synchronized List ivfTYNl(Class cls) {
        List listAXYSYCVY;
        listAXYSYCVY = this.aXYSYCVY.aXYSYCVY(cls);
        if (listAXYSYCVY == null) {
            listAXYSYCVY = Collections.unmodifiableList(this.eszJ2B0a.ivfTYNl(cls));
            this.aXYSYCVY.eLbhX59K(cls, listAXYSYCVY);
        }
        return listAXYSYCVY;
    }

    public synchronized void osx7Pl0E(Class cls, Class cls2, W7Cnq5 w7Cnq5) {
        dUI84(this.eszJ2B0a.zPJpxWz(cls, cls2, w7Cnq5));
        this.aXYSYCVY.eszJ2B0a();
    }

    public List zDWsfFRp(Object obj) {
        List listIvfTYNl = ivfTYNl(aXYSYCVY(obj));
        if (listIvfTYNl.isEmpty()) {
            throw new JQAVH.RFQ3AA8(obj);
        }
        int size = listIvfTYNl.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            com.bumptech.glide.load.model.AAnYcst aAnYcst = (com.bumptech.glide.load.model.AAnYcst) listIvfTYNl.get(i10);
            if (aAnYcst.aXYSYCVY(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i10);
                    z10 = false;
                }
                arrayList.add(aAnYcst);
            }
        }
        if (arrayList.isEmpty()) {
            throw new JQAVH.RFQ3AA8(obj, (List<com.bumptech.glide.load.model.AAnYcst>) listIvfTYNl);
        }
        return arrayList;
    }

    public GU39Hcg(com.bumptech.glide.load.model.LNd998w lNd998w) {
        this.aXYSYCVY = new MY3jR();
        this.eszJ2B0a = lNd998w;
    }
}
