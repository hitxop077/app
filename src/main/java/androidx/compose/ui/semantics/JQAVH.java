package androidx.compose.ui.semantics;

import androidx.compose.ui.platform.ANa7XE;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements XR9Xco, Iterable, KMappedMarker {
    public boolean gmzPK;
    public final Map njNibPNp = new LinkedHashMap();
    public boolean vo5p9AUA;

    public final boolean c1pvtY() {
        return this.gmzPK;
    }

    public final boolean dUI84(Jg4Z0Io9 jg4Z0Io9) {
        return this.njNibPNp.containsKey(jg4Z0Io9);
    }

    public final boolean eImdmIyv() {
        return this.vo5p9AUA;
    }

    @Override // androidx.compose.ui.semantics.XR9Xco
    public void eLbhX59K(Jg4Z0Io9 jg4Z0Io9, Object obj) {
        if (!(obj instanceof MY3jR) || !dUI84(jg4Z0Io9)) {
            this.njNibPNp.put(jg4Z0Io9, obj);
            return;
        }
        Object obj2 = this.njNibPNp.get(jg4Z0Io9);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        MY3jR mY3jR = (MY3jR) obj2;
        Map map = this.njNibPNp;
        MY3jR mY3jR2 = (MY3jR) obj;
        String strAXYSYCVY = mY3jR2.aXYSYCVY();
        if (strAXYSYCVY == null) {
            strAXYSYCVY = mY3jR.aXYSYCVY();
        }
        Function functionEszJ2B0a = mY3jR2.eszJ2B0a();
        if (functionEszJ2B0a == null) {
            functionEszJ2B0a = mY3jR.eszJ2B0a();
        }
        map.put(jg4Z0Io9, new MY3jR(strAXYSYCVY, functionEszJ2B0a));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.njNibPNp, jqavh.njNibPNp) && this.vo5p9AUA == jqavh.vo5p9AUA && this.gmzPK == jqavh.gmzPK;
    }

    public final void fk0tr(boolean z10) {
        this.vo5p9AUA = z10;
    }

    public int hashCode() {
        return (((this.njNibPNp.hashCode() * 31) + Boolean.hashCode(this.vo5p9AUA)) * 31) + Boolean.hashCode(this.gmzPK);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.njNibPNp.entrySet().iterator();
    }

    public final void ivfTYNl(JQAVH jqavh) {
        if (jqavh.vo5p9AUA) {
            this.vo5p9AUA = true;
        }
        if (jqavh.gmzPK) {
            this.gmzPK = true;
        }
        for (Map.Entry entry : jqavh.njNibPNp.entrySet()) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) entry.getKey();
            Object value = entry.getValue();
            if (!this.njNibPNp.containsKey(jg4Z0Io9)) {
                this.njNibPNp.put(jg4Z0Io9, value);
            } else if (value instanceof MY3jR) {
                Object obj = this.njNibPNp.get(jg4Z0Io9);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                MY3jR mY3jR = (MY3jR) obj;
                Map map = this.njNibPNp;
                String strAXYSYCVY = mY3jR.aXYSYCVY();
                if (strAXYSYCVY == null) {
                    strAXYSYCVY = ((MY3jR) value).aXYSYCVY();
                }
                Function functionEszJ2B0a = mY3jR.eszJ2B0a();
                if (functionEszJ2B0a == null) {
                    functionEszJ2B0a = ((MY3jR) value).eszJ2B0a();
                }
                map.put(jg4Z0Io9, new MY3jR(strAXYSYCVY, functionEszJ2B0a));
            }
        }
    }

    public final Object mTWLV(Jg4Z0Io9 jg4Z0Io9, Function0 function0) {
        Object obj = this.njNibPNp.get(jg4Z0Io9);
        return obj == null ? function0.invoke() : obj;
    }

    public final void nyeBEo(JQAVH jqavh) {
        for (Map.Entry entry : jqavh.njNibPNp.entrySet()) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) entry.getKey();
            Object value = entry.getValue();
            Object obj = this.njNibPNp.get(jg4Z0Io9);
            Intrinsics.checkNotNull(jg4Z0Io9, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
            Object objELbhX59K = jg4Z0Io9.eLbhX59K(obj, value);
            if (objELbhX59K != null) {
                this.njNibPNp.put(jg4Z0Io9, objELbhX59K);
            }
        }
    }

    public final JQAVH q1ORKN() {
        JQAVH jqavh = new JQAVH();
        jqavh.vo5p9AUA = this.vo5p9AUA;
        jqavh.gmzPK = this.gmzPK;
        jqavh.njNibPNp.putAll(this.njNibPNp);
        return jqavh;
    }

    public final boolean qLLw0g() {
        Set setKeySet = this.njNibPNp.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            if (((Jg4Z0Io9) it2.next()).aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public final Object sMxPLer(Jg4Z0Io9 jg4Z0Io9, Function0 function0) {
        Object obj = this.njNibPNp.get(jg4Z0Io9);
        return obj == null ? function0.invoke() : obj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        if (this.vo5p9AUA) {
            sb2.append("");
            sb2.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.gmzPK) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.njNibPNp.entrySet()) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) entry.getKey();
            Object value = entry.getValue();
            sb2.append(str);
            sb2.append(jg4Z0Io9.eszJ2B0a());
            sb2.append(" : ");
            sb2.append(value);
            str = ", ";
        }
        return ANa7XE.eszJ2B0a(this, null) + "{ " + ((Object) sb2) + " }";
    }

    public final void wtGiK9b(boolean z10) {
        this.gmzPK = z10;
    }

    public final Object yxejkub(Jg4Z0Io9 jg4Z0Io9) {
        Object obj = this.njNibPNp.get(jg4Z0Io9);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + jg4Z0Io9 + " - consider getOrElse or getOrNull");
    }
}
