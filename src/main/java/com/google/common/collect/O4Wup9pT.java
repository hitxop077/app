package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O4Wup9pT extends TYys0Y implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<Object> elementOrder;

    public O4Wup9pT(Comparator<Object> comparator) {
        this.elementOrder = comparator;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O4Wup9pT) {
            return this.elementOrder.equals(((O4Wup9pT) obj).elementOrder);
        }
        return false;
    }

    public int hashCode() {
        return this.elementOrder.hashCode() ^ 2075626741;
    }

    public String toString() {
        return this.elementOrder + ".lexicographical()";
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Iterable<Object> iterable, Iterable<Object> iterable2) {
        Iterator<Object> it2 = iterable.iterator();
        Iterator<Object> it3 = iterable2.iterator();
        while (it2.hasNext()) {
            if (!it3.hasNext()) {
                return 1;
            }
            int iCompare = this.elementOrder.compare(it2.next(), it3.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it3.hasNext() ? -1 : 0;
    }
}
