package nuw20tz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi {
    public static final JmXmcSi eLbhX59K = new MY3jR().aXYSYCVY(0).eszJ2B0a();
    public static final JmXmcSi zDWsfFRp = new MY3jR().aXYSYCVY(1).eszJ2B0a();
    public final String aXYSYCVY;
    public final LinkedHashSet eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public final LinkedHashSet eszJ2B0a = new LinkedHashSet();

        public MY3jR aXYSYCVY(int i10) {
            wodoxfe.HicDZW.zPJpxWz(i10 != -1, "The specified lens facing is invalid.");
            this.eszJ2B0a.add(new androidx.camera.core.impl.HTDmd(i10));
            return this;
        }

        public JmXmcSi eszJ2B0a() {
            return new JmXmcSi(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    public JmXmcSi(LinkedHashSet linkedHashSet, String str) {
        this.eszJ2B0a = linkedHashSet;
        this.aXYSYCVY = str;
    }

    public List aXYSYCVY(List list) {
        List arrayList = new ArrayList(list);
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList = ((NUIvmoc) it2.next()).aXYSYCVY(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public androidx.camera.core.impl.QChIE25g dUI84(LinkedHashSet linkedHashSet) {
        Iterator it2 = eszJ2B0a(linkedHashSet).iterator();
        if (it2.hasNext()) {
            return (androidx.camera.core.impl.QChIE25g) it2.next();
        }
        throw new IllegalArgumentException(String.format("No available camera can be found. %s %s", ivfTYNl(linkedHashSet), osx7Pl0E()));
    }

    public LinkedHashSet eLbhX59K() {
        return this.eszJ2B0a;
    }

    public LinkedHashSet eszJ2B0a(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((androidx.camera.core.impl.QChIE25g) it2.next()).aXYSYCVY());
        }
        List listAXYSYCVY = aXYSYCVY(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.QChIE25g qChIE25g = (androidx.camera.core.impl.QChIE25g) it3.next();
            if (listAXYSYCVY.contains(qChIE25g.aXYSYCVY())) {
                linkedHashSet2.add(qChIE25g);
            }
        }
        return linkedHashSet2;
    }

    public final String ivfTYNl(Set set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cams:");
        sb2.append(set.size());
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.UjGBKKw ujGBKKwOsx7Pl0E = ((androidx.camera.core.impl.QChIE25g) it2.next()).osx7Pl0E();
            sb2.append(String.format(" Id:%s  Lens:%s", ujGBKKwOsx7Pl0E.ivfTYNl(), Integer.valueOf(ujGBKKwOsx7Pl0E.eszJ2B0a())));
        }
        return sb2.toString();
    }

    public final String osx7Pl0E() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("PhyId:%s  Filters:%s", this.aXYSYCVY, Integer.valueOf(this.eszJ2B0a.size())));
        for (NUIvmoc nUIvmoc : this.eszJ2B0a) {
            sb2.append(" Id:");
            sb2.append(nUIvmoc.eszJ2B0a());
            if (nUIvmoc instanceof androidx.camera.core.impl.HTDmd) {
                sb2.append(" LensFilter:");
                sb2.append(((androidx.camera.core.impl.HTDmd) nUIvmoc).eLbhX59K());
            }
        }
        return sb2.toString();
    }

    public Integer zDWsfFRp() {
        Integer num = null;
        for (NUIvmoc nUIvmoc : this.eszJ2B0a) {
            if (nUIvmoc instanceof androidx.camera.core.impl.HTDmd) {
                Integer numValueOf = Integer.valueOf(((androidx.camera.core.impl.HTDmd) nUIvmoc).eLbhX59K());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }
}
