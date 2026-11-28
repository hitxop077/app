package n71byuu;

import androidx.camera.core.impl.Ncz6mJ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static Integer aXYSYCVY(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    public static Integer eLbhX59K(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    public static AfGFIA eszJ2B0a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        AfGFIA afGFIA = (AfGFIA) list.get(0);
        Integer numValueOf = Integer.valueOf(afGFIA.aXYSYCVY());
        Integer numValueOf2 = Integer.valueOf(afGFIA.eszJ2B0a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            AfGFIA afGFIA2 = (AfGFIA) list.get(i10);
            numValueOf = eLbhX59K(numValueOf, Integer.valueOf(afGFIA2.aXYSYCVY()));
            numValueOf2 = aXYSYCVY(numValueOf2, Integer.valueOf(afGFIA2.eszJ2B0a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new AfGFIA(numValueOf.intValue(), numValueOf2.intValue());
    }

    public static AfGFIA zDWsfFRp(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Ncz6mJ) it2.next()).c1pvtY());
        }
        return eszJ2B0a(arrayList);
    }
}
