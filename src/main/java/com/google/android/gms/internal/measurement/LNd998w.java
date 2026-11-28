package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public N1vNRFSd aXYSYCVY;
    public List eLbhX59K;
    public N1vNRFSd eszJ2B0a;

    public LNd998w() {
        this.eszJ2B0a = new N1vNRFSd("", 0L, null);
        this.aXYSYCVY = new N1vNRFSd("", 0L, null);
        this.eLbhX59K = new ArrayList();
    }

    public final void aXYSYCVY(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = (N1vNRFSd) n1vNRFSd.clone();
        this.eLbhX59K.clear();
    }

    public final /* synthetic */ Object clone() {
        LNd998w lNd998w = new LNd998w((N1vNRFSd) this.eszJ2B0a.clone());
        Iterator it2 = this.eLbhX59K.iterator();
        while (it2.hasNext()) {
            lNd998w.eLbhX59K.add((N1vNRFSd) ((N1vNRFSd) it2.next()).clone());
        }
        return lNd998w;
    }

    public final void eLbhX59K(String str, long j10, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, N1vNRFSd.eLbhX59K(str2, this.eszJ2B0a.aXYSYCVY(str2), map.get(str2)));
        }
        this.eLbhX59K.add(new N1vNRFSd(str, j10, map2));
    }

    public final N1vNRFSd eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final void ivfTYNl(N1vNRFSd n1vNRFSd) {
        this.aXYSYCVY = n1vNRFSd;
    }

    public final List osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final N1vNRFSd zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public LNd998w(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = (N1vNRFSd) n1vNRFSd.clone();
        this.eLbhX59K = new ArrayList();
    }
}
