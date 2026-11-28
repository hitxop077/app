package hzs2qn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wtq3v5k.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public final List eszJ2B0a = new ArrayList();
    public final Map aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Class aXYSYCVY;
        public final Lx1jI eLbhX59K;
        public final Class eszJ2B0a;

        public MY3jR(Class cls, Class cls2, Lx1jI lx1jI) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = cls2;
            this.eLbhX59K = lx1jI;
        }

        public boolean eszJ2B0a(Class cls, Class cls2) {
            return this.eszJ2B0a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.aXYSYCVY);
        }
    }

    public synchronized List aXYSYCVY(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            List<MY3jR> list = (List) this.aXYSYCVY.get((String) it2.next());
            if (list != null) {
                for (MY3jR mY3jR : list) {
                    if (mY3jR.eszJ2B0a(cls, cls2)) {
                        arrayList.add(mY3jR.eLbhX59K);
                    }
                }
            }
        }
        return arrayList;
    }

    public final synchronized List eLbhX59K(String str) {
        List arrayList;
        try {
            if (!this.eszJ2B0a.contains(str)) {
                this.eszJ2B0a.add(str);
            }
            arrayList = (List) this.aXYSYCVY.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.aXYSYCVY.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public synchronized void eszJ2B0a(String str, Lx1jI lx1jI, Class cls, Class cls2) {
        eLbhX59K(str).add(new MY3jR(cls, cls2, lx1jI));
    }

    public synchronized void ivfTYNl(String str, Lx1jI lx1jI, Class cls, Class cls2) {
        eLbhX59K(str).add(0, new MY3jR(cls, cls2, lx1jI));
    }

    public synchronized void osx7Pl0E(List list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.eszJ2B0a);
            this.eszJ2B0a.clear();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.eszJ2B0a.add((String) it2.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.eszJ2B0a.add(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized List zDWsfFRp(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            List<MY3jR> list = (List) this.aXYSYCVY.get((String) it2.next());
            if (list != null) {
                for (MY3jR mY3jR : list) {
                    if (mY3jR.eszJ2B0a(cls, cls2) && !arrayList.contains(mY3jR.aXYSYCVY)) {
                        arrayList.add(mY3jR.aXYSYCVY);
                    }
                }
            }
        }
        return arrayList;
    }
}
