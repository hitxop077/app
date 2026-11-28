package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class A1EmNsWL {
    public final n31mu2.XbU7b aXYSYCVY;
    public final boolean eLbhX59K;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public static nuw20tz.AfGFIA eszJ2B0a(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
            Long l10 = (Long) gMtmhHQ.eszJ2B0a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return n31mu2.LNd998w.aXYSYCVY(l10.longValue());
            }
            return null;
        }
    }

    public A1EmNsWL(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = n31mu2.XbU7b.eszJ2B0a(gMtmhHQ);
        int[] iArr = (int[]) gMtmhHQ.eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 18) {
                    z10 = true;
                    break;
                }
            }
        }
        this.eLbhX59K = z10;
    }

    public static boolean aXYSYCVY(nuw20tz.AfGFIA afGFIA, nuw20tz.AfGFIA afGFIA2, Set set) {
        if (set.contains(afGFIA2)) {
            return eszJ2B0a(afGFIA, afGFIA2);
        }
        nuw20tz.BcXKTU.eszJ2B0a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", afGFIA, afGFIA2));
        return false;
    }

    public static nuw20tz.AfGFIA eLbhX59K(nuw20tz.AfGFIA afGFIA, Collection collection, Set set) {
        if (afGFIA.aXYSYCVY() == 1) {
            return null;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            nuw20tz.AfGFIA afGFIA2 = (nuw20tz.AfGFIA) it2.next();
            wodoxfe.HicDZW.oZ7qYn(afGFIA2, "Fully specified DynamicRange cannot be null.");
            int iAXYSYCVY = afGFIA2.aXYSYCVY();
            wodoxfe.HicDZW.zPJpxWz(afGFIA2.ivfTYNl(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iAXYSYCVY != 1 && aXYSYCVY(afGFIA, afGFIA2, set)) {
                return afGFIA2;
            }
        }
        return null;
    }

    public static boolean eszJ2B0a(nuw20tz.AfGFIA afGFIA, nuw20tz.AfGFIA afGFIA2) {
        wodoxfe.HicDZW.zPJpxWz(afGFIA2.ivfTYNl(), "Fully specified range is not actually fully specified.");
        if (afGFIA.aXYSYCVY() == 2 && afGFIA2.aXYSYCVY() == 1) {
            return false;
        }
        if (afGFIA.aXYSYCVY() == 2 || afGFIA.aXYSYCVY() == 0 || afGFIA.aXYSYCVY() == afGFIA2.aXYSYCVY()) {
            return afGFIA.eszJ2B0a() == 0 || afGFIA.eszJ2B0a() == afGFIA2.eszJ2B0a();
        }
        return false;
    }

    public static boolean ivfTYNl(nuw20tz.AfGFIA afGFIA) {
        return Objects.equals(afGFIA, nuw20tz.AfGFIA.eLbhX59K);
    }

    public static boolean osx7Pl0E(nuw20tz.AfGFIA afGFIA) {
        if (afGFIA.aXYSYCVY() == 2) {
            return true;
        }
        if (afGFIA.aXYSYCVY() == 0 || afGFIA.eszJ2B0a() != 0) {
            return afGFIA.aXYSYCVY() == 0 && afGFIA.eszJ2B0a() != 0;
        }
        return true;
    }

    public static void zPJpxWz(Set set, nuw20tz.AfGFIA afGFIA, n31mu2.XbU7b xbU7b) {
        wodoxfe.HicDZW.zPJpxWz(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set setAXYSYCVY = xbU7b.aXYSYCVY(afGFIA);
        if (setAXYSYCVY.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setAXYSYCVY);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", afGFIA, TextUtils.join("\n  ", setAXYSYCVY), TextUtils.join("\n  ", hashSet)));
        }
    }

    public Map dUI84(List list, List list2, List list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((androidx.camera.core.impl.XbU7b) it2.next()).eLbhX59K());
        }
        Set setELbhX59K = this.aXYSYCVY.eLbhX59K();
        HashSet hashSet = new HashSet(setELbhX59K);
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            zPJpxWz(hashSet, (nuw20tz.AfGFIA) it3.next(), this.aXYSYCVY);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = list3.iterator();
        while (it4.hasNext()) {
            androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) list2.get(((Integer) it4.next()).intValue());
            nuw20tz.AfGFIA afGFIAC1pvtY = ncz6mJ.c1pvtY();
            if (ivfTYNl(afGFIAC1pvtY)) {
                arrayList3.add(ncz6mJ);
            } else if (osx7Pl0E(afGFIAC1pvtY)) {
                arrayList2.add(ncz6mJ);
            } else {
                arrayList.add(ncz6mJ);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<androidx.camera.core.impl.Ncz6mJ> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (androidx.camera.core.impl.Ncz6mJ ncz6mJ2 : arrayList4) {
            nuw20tz.AfGFIA afGFIARjljd6i = rjljd6i(setELbhX59K, linkedHashSet, linkedHashSet2, ncz6mJ2, hashSet);
            map.put(ncz6mJ2, afGFIARjljd6i);
            if (!linkedHashSet.contains(afGFIARjljd6i)) {
                linkedHashSet2.add(afGFIARjljd6i);
            }
        }
        return map;
    }

    public final nuw20tz.AfGFIA oZ7qYn(nuw20tz.AfGFIA afGFIA, Set set, Set set2, Set set3, String str) {
        nuw20tz.AfGFIA afGFIAEszJ2B0a;
        if (afGFIA.ivfTYNl()) {
            if (set.contains(afGFIA)) {
                return afGFIA;
            }
            return null;
        }
        int iAXYSYCVY = afGFIA.aXYSYCVY();
        int iEszJ2B0a = afGFIA.eszJ2B0a();
        if (iAXYSYCVY == 1 && iEszJ2B0a == 0) {
            nuw20tz.AfGFIA afGFIA2 = nuw20tz.AfGFIA.zDWsfFRp;
            if (set.contains(afGFIA2)) {
                return afGFIA2;
            }
            return null;
        }
        nuw20tz.AfGFIA afGFIAELbhX59K = eLbhX59K(afGFIA, set2, set);
        if (afGFIAELbhX59K != null) {
            nuw20tz.BcXKTU.eszJ2B0a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, afGFIA, afGFIAELbhX59K));
            return afGFIAELbhX59K;
        }
        nuw20tz.AfGFIA afGFIAELbhX59K2 = eLbhX59K(afGFIA, set3, set);
        if (afGFIAELbhX59K2 != null) {
            nuw20tz.BcXKTU.eszJ2B0a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, afGFIA, afGFIAELbhX59K2));
            return afGFIAELbhX59K2;
        }
        nuw20tz.AfGFIA afGFIA3 = nuw20tz.AfGFIA.zDWsfFRp;
        if (aXYSYCVY(afGFIA, afGFIA3, set)) {
            nuw20tz.BcXKTU.eszJ2B0a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, afGFIA, afGFIA3));
            return afGFIA3;
        }
        if (iAXYSYCVY == 2 && (iEszJ2B0a == 10 || iEszJ2B0a == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                afGFIAEszJ2B0a = MY3jR.eszJ2B0a(this.eszJ2B0a);
                if (afGFIAEszJ2B0a != null) {
                    linkedHashSet.add(afGFIAEszJ2B0a);
                }
            } else {
                afGFIAEszJ2B0a = null;
            }
            linkedHashSet.add(nuw20tz.AfGFIA.osx7Pl0E);
            nuw20tz.AfGFIA afGFIAELbhX59K3 = eLbhX59K(afGFIA, linkedHashSet, set);
            if (afGFIAELbhX59K3 != null) {
                nuw20tz.BcXKTU.eszJ2B0a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, afGFIAELbhX59K3.equals(afGFIAEszJ2B0a) ? "recommended" : "required", afGFIA, afGFIAELbhX59K3));
                return afGFIAELbhX59K3;
            }
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            nuw20tz.AfGFIA afGFIA4 = (nuw20tz.AfGFIA) it2.next();
            wodoxfe.HicDZW.zPJpxWz(afGFIA4.ivfTYNl(), "Candidate dynamic range must be fully specified.");
            if (!afGFIA4.equals(nuw20tz.AfGFIA.zDWsfFRp) && eszJ2B0a(afGFIA, afGFIA4)) {
                nuw20tz.BcXKTU.eszJ2B0a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, afGFIA, afGFIA4));
                return afGFIA4;
            }
        }
        return null;
    }

    public final nuw20tz.AfGFIA rjljd6i(Set set, Set set2, Set set3, androidx.camera.core.impl.Ncz6mJ ncz6mJ, Set set4) {
        nuw20tz.AfGFIA afGFIAC1pvtY = ncz6mJ.c1pvtY();
        nuw20tz.AfGFIA afGFIAOZ7qYn = oZ7qYn(afGFIAC1pvtY, set4, set2, set3, ncz6mJ.jdF33N());
        if (afGFIAOZ7qYn == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", ncz6mJ.jdF33N(), afGFIAC1pvtY, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        zPJpxWz(set4, afGFIAOZ7qYn, this.aXYSYCVY);
        return afGFIAOZ7qYn;
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K;
    }
}
