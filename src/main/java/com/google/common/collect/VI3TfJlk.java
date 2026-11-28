package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends TYys0Y implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.GU39Hcg function;
    final TYys0Y ordering;

    public VI3TfJlk(com.google.common.base.GU39Hcg gU39Hcg, TYys0Y tYys0Y) {
        this.function = (com.google.common.base.GU39Hcg) com.google.common.base.O5Z56VT6.uYRSwDm(gU39Hcg);
        this.ordering = (TYys0Y) com.google.common.base.O5Z56VT6.uYRSwDm(tYys0Y);
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.ordering.compare(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof VI3TfJlk) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            if (this.function.equals(vI3TfJlk.function) && this.ordering.equals(vI3TfJlk.ordering)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.VVpVRy.aXYSYCVY(this.function, this.ordering);
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
