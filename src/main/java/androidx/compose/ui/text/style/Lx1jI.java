package androidx.compose.ui.text.style;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final Lx1jI eLbhX59K = new Lx1jI(0);
    public static final Lx1jI zDWsfFRp = new Lx1jI(1);
    public static final Lx1jI ivfTYNl = new Lx1jI(2);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI aXYSYCVY() {
            return Lx1jI.ivfTYNl;
        }

        public final Lx1jI eLbhX59K() {
            return Lx1jI.eLbhX59K;
        }

        public final Lx1jI eszJ2B0a(List list) {
            Integer numValueOf = 0;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                numValueOf = Integer.valueOf(numValueOf.intValue() | ((Lx1jI) list.get(i10)).ivfTYNl());
            }
            return new Lx1jI(numValueOf.intValue());
        }

        public final Lx1jI zDWsfFRp() {
            return Lx1jI.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public Lx1jI(int i10) {
        this.eszJ2B0a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Lx1jI) && this.eszJ2B0a == ((Lx1jI) obj).eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a;
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        if (this.eszJ2B0a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.eszJ2B0a & zDWsfFRp.eszJ2B0a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.eszJ2B0a & ivfTYNl.eszJ2B0a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + bz1me5.MY3jR.ivfTYNl(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }

    public final boolean zDWsfFRp(Lx1jI lx1jI) {
        int i10 = this.eszJ2B0a;
        return (lx1jI.eszJ2B0a | i10) == i10;
    }
}
