package dyzrs;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public final JQAVH aXYSYCVY;
    public final List eszJ2B0a;

    public U080F(List list, JQAVH jqavh) {
        wodoxfe.HicDZW.aXYSYCVY((list.isEmpty() && jqavh == JQAVH.eszJ2B0a) ? false : true, "No preferred quality and fallback strategy.");
        this.eszJ2B0a = Collections.unmodifiableList(new ArrayList(list));
        this.aXYSYCVY = jqavh;
    }

    public static void aXYSYCVY(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Bv3FS bv3FS = (Bv3FS) it2.next();
            wodoxfe.HicDZW.aXYSYCVY(Bv3FS.eszJ2B0a(bv3FS), "qualities contain invalid quality: " + bv3FS);
        }
    }

    public static U080F eLbhX59K(List list, JQAVH jqavh) {
        wodoxfe.HicDZW.oZ7qYn(list, "qualities cannot be null");
        wodoxfe.HicDZW.oZ7qYn(jqavh, "fallbackStrategy cannot be null");
        wodoxfe.HicDZW.aXYSYCVY(!list.isEmpty(), "qualities cannot be empty");
        aXYSYCVY(list);
        return new U080F(list, jqavh);
    }

    public static Size ivfTYNl(uek85m.GU39Hcg gU39Hcg) {
        return gU39Hcg.qLLw0g().qLLw0g();
    }

    public static Map osx7Pl0E(RNKsLmd rNKsLmd, nuw20tz.AfGFIA afGFIA) {
        HashMap map = new HashMap();
        for (Bv3FS bv3FS : rNKsLmd.ivfTYNl(afGFIA)) {
            uek85m.GU39Hcg gU39HcgZDWsfFRp = rNKsLmd.zDWsfFRp(bv3FS, afGFIA);
            Objects.requireNonNull(gU39HcgZDWsfFRp);
            map.put(bv3FS, ivfTYNl(gU39HcgZDWsfFRp));
        }
        return map;
    }

    public final void eszJ2B0a(List list, Set set) {
        if (list.isEmpty() || set.containsAll(list)) {
            return;
        }
        BcXKTU.eszJ2B0a("QualitySelector", "Select quality by fallbackStrategy = " + this.aXYSYCVY);
        JQAVH jqavh = this.aXYSYCVY;
        if (jqavh == JQAVH.eszJ2B0a) {
            return;
        }
        wodoxfe.HicDZW.zPJpxWz(jqavh instanceof JQAVH.AAnYcst, "Currently only support type RuleStrategy");
        JQAVH.AAnYcst aAnYcst = (JQAVH.AAnYcst) this.aXYSYCVY;
        List listAXYSYCVY = Bv3FS.aXYSYCVY();
        Bv3FS bv3FSAXYSYCVY = aAnYcst.aXYSYCVY() == Bv3FS.osx7Pl0E ? (Bv3FS) listAXYSYCVY.get(0) : aAnYcst.aXYSYCVY() == Bv3FS.ivfTYNl ? (Bv3FS) listAXYSYCVY.get(listAXYSYCVY.size() - 1) : aAnYcst.aXYSYCVY();
        wodoxfe.HicDZW.rjljd6i(listAXYSYCVY.indexOf(bv3FSAXYSYCVY) != -1);
        ArrayList arrayList = new ArrayList();
        for (int i10 = r4 - 1; i10 >= 0; i10--) {
            Bv3FS bv3FS = (Bv3FS) listAXYSYCVY.get(i10);
            if (list.contains(bv3FS)) {
                arrayList.add(bv3FS);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = r4 + 1; i11 < listAXYSYCVY.size(); i11++) {
            Bv3FS bv3FS2 = (Bv3FS) listAXYSYCVY.get(i11);
            if (list.contains(bv3FS2)) {
                arrayList2.add(bv3FS2);
            }
        }
        BcXKTU.eszJ2B0a("QualitySelector", "sizeSortedQualities = " + listAXYSYCVY + ", fallback quality = " + bv3FSAXYSYCVY + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
        int iELbhX59K = aAnYcst.eLbhX59K();
        if (iELbhX59K != 0) {
            if (iELbhX59K == 1) {
                set.addAll(arrayList);
                set.addAll(arrayList2);
                return;
            }
            if (iELbhX59K == 2) {
                set.addAll(arrayList);
                return;
            }
            if (iELbhX59K != 3) {
                if (iELbhX59K == 4) {
                    set.addAll(arrayList2);
                    return;
                }
                throw new AssertionError("Unhandled fallback strategy: " + this.aXYSYCVY);
            }
            set.addAll(arrayList2);
            set.addAll(arrayList);
        }
    }

    public String toString() {
        return "QualitySelector{preferredQualities=" + this.eszJ2B0a + ", fallbackStrategy=" + this.aXYSYCVY + "}";
    }

    public List zDWsfFRp(List list) {
        if (list.isEmpty()) {
            BcXKTU.q1ORKN("QualitySelector", "No supported quality on the device.");
            return new ArrayList();
        }
        BcXKTU.eszJ2B0a("QualitySelector", "supportedQualities = " + list);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Bv3FS bv3FS : this.eszJ2B0a) {
            if (bv3FS == Bv3FS.osx7Pl0E) {
                linkedHashSet.addAll(list);
                break;
            }
            if (bv3FS == Bv3FS.ivfTYNl) {
                ArrayList arrayList = new ArrayList(list);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            }
            if (list.contains(bv3FS)) {
                linkedHashSet.add(bv3FS);
            } else {
                BcXKTU.q1ORKN("QualitySelector", "quality is not supported and will be ignored: " + bv3FS);
            }
        }
        eszJ2B0a(list, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }
}
