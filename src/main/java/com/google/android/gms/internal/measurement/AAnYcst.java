package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final TreeMap eszJ2B0a = new TreeMap();
    public final TreeMap aXYSYCVY = new TreeMap();

    public static int eszJ2B0a(ZSCv5 zSCv5, AXWzg4r aXWzg4r, O5Z56VT6 o5z56vt6) {
        O5Z56VT6 o5z56vt6Osx7Pl0E = aXWzg4r.osx7Pl0E(zSCv5, Collections.singletonList(o5z56vt6));
        if (o5z56vt6Osx7Pl0E instanceof Lx1jI) {
            return NkLCk.rjljd6i(o5z56vt6Osx7Pl0E.eLbhX59K().doubleValue());
        }
        return -1;
    }

    public final void aXYSYCVY(ZSCv5 zSCv5, LNd998w lNd998w) {
        W9gcuLk w9gcuLk = new W9gcuLk(lNd998w);
        for (Integer num : this.eszJ2B0a.keySet()) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) lNd998w.zDWsfFRp().clone();
            int iEszJ2B0a = eszJ2B0a(zSCv5, (AXWzg4r) this.eszJ2B0a.get(num), w9gcuLk);
            if (iEszJ2B0a == 2 || iEszJ2B0a == -1) {
                lNd998w.ivfTYNl(n1vNRFSd);
            }
        }
        Iterator it2 = this.aXYSYCVY.keySet().iterator();
        while (it2.hasNext()) {
            eszJ2B0a(zSCv5, (AXWzg4r) this.aXYSYCVY.get((Integer) it2.next()), w9gcuLk);
        }
    }

    public final void eLbhX59K(String str, int i10, AXWzg4r aXWzg4r, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.aXYSYCVY;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: " + str2);
            }
            treeMap = this.eszJ2B0a;
        }
        if (treeMap.containsKey(Integer.valueOf(i10))) {
            i10 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i10), aXWzg4r);
    }
}
