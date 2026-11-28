package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final List aXYSYCVY;
    public final boolean eLbhX59K;
    public Bundle eszJ2B0a;

    public N1vNRFSd(List list, boolean z10) {
        this.aXYSYCVY = list == null ? Collections.EMPTY_LIST : list;
        this.eLbhX59K = z10;
    }

    public static N1vNRFSd aXYSYCVY(Bundle bundle) {
        ArrayList arrayList = null;
        if (bundle == null) {
            return null;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            int size = parcelableArrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList2.add(RFQ3AA8.ivfTYNl((Bundle) parcelableArrayList.get(i10)));
            }
            arrayList = arrayList2;
        }
        return new N1vNRFSd(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public Bundle eszJ2B0a() {
        Bundle bundle = this.eszJ2B0a;
        if (bundle != null) {
            return bundle;
        }
        this.eszJ2B0a = new Bundle();
        List list = this.aXYSYCVY;
        if (list != null && !list.isEmpty()) {
            int size = this.aXYSYCVY.size();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((RFQ3AA8) this.aXYSYCVY.get(i10)).eszJ2B0a());
            }
            this.eszJ2B0a.putParcelableArrayList("routes", arrayList);
        }
        this.eszJ2B0a.putBoolean("supportsDynamicGroupRoute", this.eLbhX59K);
        return this.eszJ2B0a;
    }

    public boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "MediaRouteProviderDescriptor{ routes=" + Arrays.toString(eLbhX59K().toArray()) + ", isValid=" + zDWsfFRp() + " }";
    }

    public boolean zDWsfFRp() {
        int size = eLbhX59K().size();
        for (int i10 = 0; i10 < size; i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(i10);
            if (rfq3aa8 == null || !rfq3aa8.eImdmIyv()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public List eszJ2B0a;

        public MY3jR() {
            this.aXYSYCVY = false;
        }

        public MY3jR aXYSYCVY(Collection collection) {
            if (collection == null) {
                throw new IllegalArgumentException("routes must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    eszJ2B0a((RFQ3AA8) it2.next());
                }
            }
            return this;
        }

        public N1vNRFSd eLbhX59K() {
            return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY);
        }

        public MY3jR eszJ2B0a(RFQ3AA8 rfq3aa8) {
            if (rfq3aa8 == null) {
                throw new IllegalArgumentException("route must not be null");
            }
            List list = this.eszJ2B0a;
            if (list == null) {
                this.eszJ2B0a = new ArrayList();
            } else if (list.contains(rfq3aa8)) {
                throw new IllegalArgumentException("route descriptor already added");
            }
            this.eszJ2B0a.add(rfq3aa8);
            return this;
        }

        public MY3jR ivfTYNl(boolean z10) {
            this.aXYSYCVY = z10;
            return this;
        }

        public MY3jR zDWsfFRp(Collection collection) {
            if (collection == null || collection.isEmpty()) {
                this.eszJ2B0a = null;
                return this;
            }
            this.eszJ2B0a = new ArrayList(collection);
            return this;
        }

        public MY3jR(N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY = false;
            if (n1vNRFSd != null) {
                this.eszJ2B0a = n1vNRFSd.aXYSYCVY;
                this.aXYSYCVY = n1vNRFSd.eLbhX59K;
                return;
            }
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }
}
