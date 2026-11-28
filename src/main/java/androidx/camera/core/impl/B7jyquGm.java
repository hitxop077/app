package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class B7jyquGm extends OTtpwH implements MkXy0K3 {
    public static final D4KLUvX.RFQ3AA8 rrOpSI = D4KLUvX.RFQ3AA8.OPTIONAL;

    public B7jyquGm(TreeMap treeMap) {
        super(treeMap);
    }

    public static B7jyquGm oFBLnx7(D4KLUvX d4KLUvX) {
        TreeMap treeMap = new TreeMap(OTtpwH.sVizei);
        for (D4KLUvX.MY3jR mY3jR : d4KLUvX.dUI84()) {
            Set<D4KLUvX.RFQ3AA8> setELbhX59K = d4KLUvX.eLbhX59K(mY3jR);
            ArrayMap arrayMap = new ArrayMap();
            for (D4KLUvX.RFQ3AA8 rfq3aa8 : setELbhX59K) {
                arrayMap.put(rfq3aa8, d4KLUvX.osx7Pl0E(mY3jR, rfq3aa8));
            }
            treeMap.put(mY3jR, arrayMap);
        }
        return new B7jyquGm(treeMap);
    }

    public static B7jyquGm zlPyDfl() {
        return new B7jyquGm(new TreeMap(OTtpwH.sVizei));
    }

    @Override // androidx.camera.core.impl.MkXy0K3
    public void f4bPf(D4KLUvX.MY3jR mY3jR, Object obj) {
        uYRSwDm(mY3jR, rrOpSI, obj);
    }

    public Object gbFHS2(D4KLUvX.MY3jR mY3jR) {
        return this.fIz14cTt.remove(mY3jR);
    }

    @Override // androidx.camera.core.impl.MkXy0K3
    public void uYRSwDm(D4KLUvX.MY3jR mY3jR, D4KLUvX.RFQ3AA8 rfq3aa8, Object obj) {
        Map map = (Map) this.fIz14cTt.get(mY3jR);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.fIz14cTt.put(mY3jR, arrayMap);
            arrayMap.put(rfq3aa8, obj);
            return;
        }
        D4KLUvX.RFQ3AA8 rfq3aa9 = (D4KLUvX.RFQ3AA8) Collections.min(map.keySet());
        if (Objects.equals(map.get(rfq3aa9), obj) || !D4KLUvX.m7KrVcu(rfq3aa9, rfq3aa8)) {
            map.put(rfq3aa8, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + mY3jR.eLbhX59K() + ", existing value (" + rfq3aa9 + ")=" + map.get(rfq3aa9) + ", conflicting (" + rfq3aa8 + ")=" + obj);
    }
}
