package com.airbnb.lottie;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW {
    public List dUI84;
    public Map eLbhX59K;
    public float ivfTYNl;
    public int jAM6dcNA;
    public androidx.collection.AL02fFI oZ7qYn;
    public Map osx7Pl0E;
    public float q1ORKN;
    public Rect qLLw0g;
    public int rJCQt16;
    public androidx.collection.Jg4Z0Io9 rjljd6i;
    public float uTIfLNK0;
    public float uYRSwDm;
    public boolean yxejkub;
    public Map zDWsfFRp;
    public List zPJpxWz;
    public final ZQB7k eszJ2B0a = new ZQB7k();
    public final HashSet aXYSYCVY = new HashSet();
    public int mTWLV = 0;

    public Rect aXYSYCVY() {
        return this.qLLw0g;
    }

    public qj7xas.N1vNRFSd bsO5Vo(long j10) {
        return (qj7xas.N1vNRFSd) this.rjljd6i.zDWsfFRp(j10);
    }

    public void c1pvtY(boolean z10) {
        this.eszJ2B0a.aXYSYCVY(z10);
    }

    public Map dUI84() {
        return this.osx7Pl0E;
    }

    public androidx.collection.AL02fFI eLbhX59K() {
        return this.oZ7qYn;
    }

    public void eszJ2B0a(String str) {
        j05nfv3.XbU7b.eLbhX59K(str);
        this.aXYSYCVY.add(str);
    }

    public float ivfTYNl() {
        return this.uTIfLNK0 - this.q1ORKN;
    }

    public boolean jAM6dcNA() {
        return this.yxejkub;
    }

    public float mTWLV() {
        return this.q1ORKN;
    }

    public void n84TFkA9(Rect rect, float f10, float f11, float f12, List list, androidx.collection.Jg4Z0Io9 jg4Z0Io9, Map map, Map map2, float f13, androidx.collection.AL02fFI aL02fFI, Map map3, List list2, int i10, int i11) {
        this.qLLw0g = rect;
        this.q1ORKN = f10;
        this.uTIfLNK0 = f11;
        this.uYRSwDm = f12;
        this.zPJpxWz = list;
        this.rjljd6i = jg4Z0Io9;
        this.eLbhX59K = map;
        this.zDWsfFRp = map2;
        this.ivfTYNl = f13;
        this.oZ7qYn = aL02fFI;
        this.osx7Pl0E = map3;
        this.dUI84 = list2;
        this.rJCQt16 = i10;
        this.jAM6dcNA = i11;
    }

    public float oZ7qYn(float f10) {
        return j05nfv3.Lx1jI.rjljd6i(this.q1ORKN, this.uTIfLNK0, f10);
    }

    public float osx7Pl0E() {
        return this.uTIfLNK0;
    }

    public void oyaOvpOs(int i10) {
        this.mTWLV += i10;
    }

    public h7sblt.GU39Hcg q1ORKN(String str) {
        int size = this.dUI84.size();
        for (int i10 = 0; i10 < size; i10++) {
            h7sblt.GU39Hcg gU39Hcg = (h7sblt.GU39Hcg) this.dUI84.get(i10);
            if (gU39Hcg.eszJ2B0a(str)) {
                return gU39Hcg;
            }
        }
        return null;
    }

    public List qLLw0g() {
        return this.zPJpxWz;
    }

    public ArrayList rJCQt16() {
        HashSet hashSet = this.aXYSYCVY;
        return new ArrayList(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    public float rjljd6i() {
        return this.uYRSwDm;
    }

    public boolean rtsRj() {
        return !this.zDWsfFRp.isEmpty();
    }

    public void sMxPLer(boolean z10) {
        this.yxejkub = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it2 = this.zPJpxWz.iterator();
        while (it2.hasNext()) {
            sb2.append(((qj7xas.N1vNRFSd) it2.next()).mK94T("\t"));
        }
        return sb2.toString();
    }

    public int uTIfLNK0() {
        return this.mTWLV;
    }

    public ZQB7k uYRSwDm() {
        return this.eszJ2B0a;
    }

    public List yxejkub(String str) {
        return (List) this.eLbhX59K.get(str);
    }

    public float zDWsfFRp() {
        return (long) ((ivfTYNl() / this.uYRSwDm) * 1000.0f);
    }

    public Map zPJpxWz() {
        float fIvfTYNl = j05nfv3.Bv3FS.ivfTYNl();
        if (fIvfTYNl != this.ivfTYNl) {
            for (Map.Entry entry : this.zDWsfFRp.entrySet()) {
                this.zDWsfFRp.put((String) entry.getKey(), ((QLaNltKD) entry.getValue()).eszJ2B0a(this.ivfTYNl / fIvfTYNl));
            }
        }
        this.ivfTYNl = fIvfTYNl;
        return this.zDWsfFRp;
    }
}
