package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GJpNs6 extends TYys0Y implements Serializable {
    private static final long serialVersionUID = 0;
    final QeEV5ji rankMap;

    public GJpNs6(List<Object> list) {
        this(IWF8xU2q.osx7Pl0E(list));
    }

    private int rank(Object obj) {
        Integer num = (Integer) this.rankMap.get(obj);
        if (num != null) {
            return num.intValue();
        }
        throw new TYys0Y.RFQ3AA8(obj);
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return rank(obj) - rank(obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof GJpNs6) {
            return this.rankMap.equals(((GJpNs6) obj).rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.rankMap.keySet() + ")";
    }

    public GJpNs6(QeEV5ji qeEV5ji) {
        this.rankMap = qeEV5ji;
    }
}
