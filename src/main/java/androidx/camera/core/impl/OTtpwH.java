package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class OTtpwH implements D4KLUvX {
    public static final OTtpwH m7KrVcu;
    public static final Comparator sVizei;
    public final TreeMap fIz14cTt;

    static {
        Comparator comparator = new Comparator() { // from class: androidx.camera.core.impl.UhFXwfhx
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((D4KLUvX.MY3jR) obj).eLbhX59K().compareTo(((D4KLUvX.MY3jR) obj2).eLbhX59K());
            }
        };
        sVizei = comparator;
        m7KrVcu = new OTtpwH(new TreeMap(comparator));
    }

    public OTtpwH(TreeMap treeMap) {
        this.fIz14cTt = treeMap;
    }

    public static OTtpwH baBvqf(D4KLUvX d4KLUvX) {
        if (OTtpwH.class.equals(d4KLUvX.getClass())) {
            return (OTtpwH) d4KLUvX;
        }
        TreeMap treeMap = new TreeMap(sVizei);
        for (D4KLUvX.MY3jR mY3jR : d4KLUvX.dUI84()) {
            Set<D4KLUvX.RFQ3AA8> setELbhX59K = d4KLUvX.eLbhX59K(mY3jR);
            ArrayMap arrayMap = new ArrayMap();
            for (D4KLUvX.RFQ3AA8 rfq3aa8 : setELbhX59K) {
                arrayMap.put(rfq3aa8, d4KLUvX.osx7Pl0E(mY3jR, rfq3aa8));
            }
            treeMap.put(mY3jR, arrayMap);
        }
        return new OTtpwH(treeMap);
    }

    public static OTtpwH pXVfQS() {
        return m7KrVcu;
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public void aXYSYCVY(String str, D4KLUvX.AAnYcst aAnYcst) {
        for (Map.Entry entry : this.fIz14cTt.tailMap(D4KLUvX.MY3jR.eszJ2B0a(str, Void.class)).entrySet()) {
            if (!((D4KLUvX.MY3jR) entry.getKey()).eLbhX59K().startsWith(str) || !aAnYcst.eszJ2B0a((D4KLUvX.MY3jR) entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public Set dUI84() {
        return Collections.unmodifiableSet(this.fIz14cTt.keySet());
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public Set eLbhX59K(D4KLUvX.MY3jR mY3jR) {
        Map map = (Map) this.fIz14cTt.get(mY3jR);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public Object eszJ2B0a(D4KLUvX.MY3jR mY3jR) {
        Map map = (Map) this.fIz14cTt.get(mY3jR);
        if (map != null) {
            return map.get((D4KLUvX.RFQ3AA8) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + mY3jR);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public boolean ivfTYNl(D4KLUvX.MY3jR mY3jR) {
        return this.fIz14cTt.containsKey(mY3jR);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public D4KLUvX.RFQ3AA8 oZ7qYn(D4KLUvX.MY3jR mY3jR) {
        Map map = (Map) this.fIz14cTt.get(mY3jR);
        if (map != null) {
            return (D4KLUvX.RFQ3AA8) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + mY3jR);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public Object osx7Pl0E(D4KLUvX.MY3jR mY3jR, D4KLUvX.RFQ3AA8 rfq3aa8) {
        Map map = (Map) this.fIz14cTt.get(mY3jR);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + mY3jR);
        }
        if (map.containsKey(rfq3aa8)) {
            return map.get(rfq3aa8);
        }
        throw new IllegalArgumentException("Option does not exist: " + mY3jR + " with priority=" + rfq3aa8);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    public Object zDWsfFRp(D4KLUvX.MY3jR mY3jR, Object obj) {
        Map map = (Map) this.fIz14cTt.get(mY3jR);
        return map == null ? obj : map.get((D4KLUvX.RFQ3AA8) Collections.min(map.keySet()));
    }
}
