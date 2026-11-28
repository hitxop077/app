package androidx.compose.material3.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F implements GU39Hcg {
    public final Map eszJ2B0a;

    public U080F(Map map) {
        this.eszJ2B0a = map;
    }

    @Override // androidx.compose.material3.internal.GU39Hcg
    public Object aXYSYCVY(float f10) {
        Object next;
        Iterator it2 = this.eszJ2B0a.entrySet().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float fAbs = Math.abs(f10 - ((Number) ((Map.Entry) next).getValue()).floatValue());
                do {
                    Object next2 = it2.next();
                    float fAbs2 = Math.abs(f10 - ((Number) ((Map.Entry) next2).getValue()).floatValue());
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    @Override // androidx.compose.material3.internal.GU39Hcg
    public boolean eLbhX59K(Object obj) {
        return this.eszJ2B0a.containsKey(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof U080F) {
            return Intrinsics.areEqual(this.eszJ2B0a, ((U080F) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // androidx.compose.material3.internal.GU39Hcg
    public Object eszJ2B0a(float f10, boolean z10) {
        Object next;
        Iterator it2 = this.eszJ2B0a.entrySet().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float fFloatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                float f11 = z10 ? fFloatValue - f10 : f10 - fFloatValue;
                if (f11 < 0.0f) {
                    f11 = Float.POSITIVE_INFINITY;
                }
                do {
                    Object next2 = it2.next();
                    float fFloatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    float f12 = z10 ? fFloatValue2 - f10 : f10 - fFloatValue2;
                    if (f12 < 0.0f) {
                        f12 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f11, f12) > 0) {
                        next = next2;
                        f11 = f12;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() * 31;
    }

    @Override // androidx.compose.material3.internal.GU39Hcg
    public float ivfTYNl(Object obj) {
        Float f10 = (Float) this.eszJ2B0a.get(obj);
        if (f10 != null) {
            return f10.floatValue();
        }
        return Float.NaN;
    }

    @Override // androidx.compose.material3.internal.GU39Hcg
    public float osx7Pl0E() {
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) this.eszJ2B0a.values());
        if (fMaxOrNull != null) {
            return fMaxOrNull.floatValue();
        }
        return Float.NaN;
    }

    public String toString() {
        return "MapDraggableAnchors(" + this.eszJ2B0a + ')';
    }

    @Override // androidx.compose.material3.internal.GU39Hcg
    public float zDWsfFRp() {
        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) this.eszJ2B0a.values());
        if (fMinOrNull != null) {
            return fMinOrNull.floatValue();
        }
        return Float.NaN;
    }
}
