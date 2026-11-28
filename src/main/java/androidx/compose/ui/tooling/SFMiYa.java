package androidx.compose.ui.tooling;

import fxz8mb.VI3TfJlk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public final int aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final String eszJ2B0a;
    public final List ivfTYNl;
    public final Object osx7Pl0E;
    public final tmwql.JQAVH zDWsfFRp;

    public SFMiYa(String str, int i10, VI3TfJlk vI3TfJlk, tmwql.JQAVH jqavh, List list, Object obj) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = jqavh;
        this.ivfTYNl = list;
        this.osx7Pl0E = obj;
    }

    public final VI3TfJlk aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final tmwql.JQAVH dUI84() {
        return this.zDWsfFRp;
    }

    public final List eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sFMiYa.eszJ2B0a) && this.aXYSYCVY == sFMiYa.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, sFMiYa.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, sFMiYa.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, sFMiYa.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, sFMiYa.osx7Pl0E);
    }

    public final List eszJ2B0a() {
        List list = this.ivfTYNl;
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((SFMiYa) it2.next()).eszJ2B0a());
        }
        return CollectionsKt.plus((Collection) list2, (Iterable) arrayList);
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
        tmwql.JQAVH jqavh = this.zDWsfFRp;
        int iHashCode2 = (((iHashCode + (jqavh == null ? 0 : jqavh.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31;
        Object obj = this.osx7Pl0E;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final Object ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean oZ7qYn() {
        return (this.eLbhX59K.zDWsfFRp() == 0 || this.eLbhX59K.dUI84() == 0) ? false : true;
    }

    public final int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x005f  */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(this.eszJ2B0a);
        sb2.append(':');
        sb2.append(this.aXYSYCVY);
        sb2.append(",\n            |bounds=(top=");
        sb2.append(this.eLbhX59K.rjljd6i());
        sb2.append(", left=");
        sb2.append(this.eLbhX59K.osx7Pl0E());
        sb2.append(",\n            |location=");
        tmwql.JQAVH jqavh = this.zDWsfFRp;
        if (jqavh != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('(');
            sb3.append(jqavh.eLbhX59K());
            sb3.append('L');
            sb3.append(jqavh.eszJ2B0a());
            string = sb3.toString();
            if (string == null) {
                string = "<none>";
            }
        } else {
            string = "<none>";
        }
        sb2.append(string);
        sb2.append("\n            |bottom=");
        sb2.append(this.eLbhX59K.zDWsfFRp());
        sb2.append(", right=");
        sb2.append(this.eLbhX59K.dUI84());
        sb2.append("),\n            |childrenCount=");
        sb2.append(this.ivfTYNl.size());
        sb2.append(')');
        return StringsKt.trimMargin$default(sb2.toString(), null, 1, null);
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
