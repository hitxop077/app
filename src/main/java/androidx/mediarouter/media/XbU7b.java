package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final XbU7b eLbhX59K = new XbU7b(new Bundle(), null);
    public List aXYSYCVY;
    public final Bundle eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public ArrayList eszJ2B0a;

        public MY3jR() {
        }

        public MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new IllegalArgumentException("category must not be null");
            }
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new ArrayList();
            }
            if (!this.eszJ2B0a.contains(str)) {
                this.eszJ2B0a.add(str);
            }
            return this;
        }

        public MY3jR eLbhX59K(XbU7b xbU7b) {
            if (xbU7b == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            eszJ2B0a(xbU7b.ivfTYNl());
            return this;
        }

        public MY3jR eszJ2B0a(Collection collection) {
            if (collection == null) {
                throw new IllegalArgumentException("categories must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    aXYSYCVY((String) it2.next());
                }
            }
            return this;
        }

        public XbU7b zDWsfFRp() {
            if (this.eszJ2B0a == null) {
                return XbU7b.eLbhX59K;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", this.eszJ2B0a);
            return new XbU7b(bundle, this.eszJ2B0a);
        }

        public MY3jR(XbU7b xbU7b) {
            if (xbU7b == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            xbU7b.eLbhX59K();
            if (xbU7b.aXYSYCVY.isEmpty()) {
                return;
            }
            this.eszJ2B0a = new ArrayList(xbU7b.aXYSYCVY);
        }
    }

    public XbU7b(Bundle bundle, List list) {
        this.eszJ2B0a = bundle;
        this.aXYSYCVY = list;
    }

    public static XbU7b zDWsfFRp(Bundle bundle) {
        if (bundle != null) {
            return new XbU7b(bundle, null);
        }
        return null;
    }

    public boolean aXYSYCVY(XbU7b xbU7b) {
        if (xbU7b == null) {
            return false;
        }
        eLbhX59K();
        xbU7b.eLbhX59K();
        return this.aXYSYCVY.containsAll(xbU7b.aXYSYCVY);
    }

    public boolean dUI84() {
        eLbhX59K();
        return !this.aXYSYCVY.contains(null);
    }

    public void eLbhX59K() {
        if (this.aXYSYCVY == null) {
            ArrayList<String> stringArrayList = this.eszJ2B0a.getStringArrayList("controlCategories");
            this.aXYSYCVY = stringArrayList;
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                this.aXYSYCVY = Collections.EMPTY_LIST;
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        eLbhX59K();
        xbU7b.eLbhX59K();
        return this.aXYSYCVY.equals(xbU7b.aXYSYCVY);
    }

    public Bundle eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        eLbhX59K();
        return this.aXYSYCVY.hashCode();
    }

    public List ivfTYNl() {
        eLbhX59K();
        return this.aXYSYCVY;
    }

    public boolean oZ7qYn(List list) {
        if (list != null) {
            eLbhX59K();
            int size = this.aXYSYCVY.size();
            if (size != 0) {
                int size2 = list.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    IntentFilter intentFilter = (IntentFilter) list.get(i10);
                    if (intentFilter != null) {
                        for (int i11 = 0; i11 < size; i11++) {
                            if (intentFilter.hasCategory((String) this.aXYSYCVY.get(i11))) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean osx7Pl0E() {
        eLbhX59K();
        return this.aXYSYCVY.isEmpty();
    }

    public String toString() {
        return "MediaRouteSelector{ controlCategories=" + Arrays.toString(ivfTYNl().toArray()) + " }";
    }
}
