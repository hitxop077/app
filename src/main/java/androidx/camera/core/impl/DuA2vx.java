package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class DuA2vx {
    public final List eszJ2B0a;

    public DuA2vx(List list) {
        this.eszJ2B0a = new ArrayList(list);
    }

    public static String zDWsfFRp(DuA2vx duA2vx) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = duA2vx.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList.add(((S104V) it2.next()).getClass().getSimpleName());
        }
        return p021ai.protectt.app.security.attestation.U080F.eszJ2B0a(" | ", arrayList);
    }

    public S104V aXYSYCVY(Class cls) {
        for (S104V s104v : this.eszJ2B0a) {
            if (s104v.getClass() == cls) {
                return s104v;
            }
        }
        return null;
    }

    public List eLbhX59K(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (S104V s104v : this.eszJ2B0a) {
            if (cls.isAssignableFrom(s104v.getClass())) {
                arrayList.add(s104v);
            }
        }
        return arrayList;
    }

    public boolean eszJ2B0a(Class cls) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            if (cls.isAssignableFrom(((S104V) it2.next()).getClass())) {
                return true;
            }
        }
        return false;
    }
}
