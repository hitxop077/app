package b0p387t;

import coil3.SFMiYa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements JQAVH {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public int aXYSYCVY;
    public final LinkedHashMap eszJ2B0a = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Map aXYSYCVY;
        public final long eLbhX59K;
        public final WeakReference eszJ2B0a;

        public AAnYcst(WeakReference weakReference, Map map, long j10) {
            this.eszJ2B0a = weakReference;
            this.aXYSYCVY = map;
            this.eLbhX59K = j10;
        }

        public final WeakReference aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final long eLbhX59K() {
            return this.eLbhX59K;
        }

        public final Map eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void aXYSYCVY() {
        WeakReference weakReferenceAXYSYCVY;
        this.aXYSYCVY = 0;
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            ArrayList arrayList = (ArrayList) it2.next();
            if (arrayList.size() <= 1) {
                AAnYcst aAnYcst = (AAnYcst) CollectionsKt.firstOrNull((List) arrayList);
                if (((aAnYcst == null || (weakReferenceAXYSYCVY = aAnYcst.aXYSYCVY()) == null) ? null : (SFMiYa) weakReferenceAXYSYCVY.get()) == null) {
                    it2.remove();
                }
            } else {
                int size = arrayList.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (((AAnYcst) arrayList.get(i12)).aXYSYCVY().get() == null) {
                        arrayList.remove(i12);
                        i10++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it2.remove();
                }
            }
        }
    }

    @Override // b0p387t.JQAVH
    public void clear() {
        this.aXYSYCVY = 0;
        this.eszJ2B0a.clear();
    }

    @Override // b0p387t.JQAVH
    public void eLbhX59K(LNd998w.AAnYcst aAnYcst, SFMiYa sFMiYa, Map map, long j10) {
        LinkedHashMap linkedHashMap = this.eszJ2B0a;
        Object arrayList = linkedHashMap.get(aAnYcst);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(aAnYcst, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        AAnYcst aAnYcst2 = new AAnYcst(new WeakReference(sFMiYa), map, j10);
        if (arrayList2.isEmpty()) {
            arrayList2.add(aAnYcst2);
        } else {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                AAnYcst aAnYcst3 = (AAnYcst) arrayList2.get(i10);
                if (j10 >= aAnYcst3.eLbhX59K()) {
                    if (aAnYcst3.aXYSYCVY().get() == sFMiYa) {
                        arrayList2.set(i10, aAnYcst2);
                        break;
                    } else {
                        arrayList2.add(i10, aAnYcst2);
                        break;
                    }
                }
            }
        }
        zDWsfFRp();
    }

    @Override // b0p387t.JQAVH
    public LNd998w.RFQ3AA8 eszJ2B0a(LNd998w.AAnYcst aAnYcst) {
        ArrayList arrayList = (ArrayList) this.eszJ2B0a.get(aAnYcst);
        LNd998w.RFQ3AA8 rfq3aa8 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AAnYcst aAnYcst2 = (AAnYcst) arrayList.get(i10);
            SFMiYa sFMiYa = (SFMiYa) aAnYcst2.aXYSYCVY().get();
            LNd998w.RFQ3AA8 rfq3aa9 = sFMiYa != null ? new LNd998w.RFQ3AA8(sFMiYa, aAnYcst2.eszJ2B0a()) : null;
            if (rfq3aa9 != null) {
                rfq3aa8 = rfq3aa9;
                break;
            }
        }
        zDWsfFRp();
        return rfq3aa8;
    }

    @Override // b0p387t.JQAVH
    public boolean ivfTYNl(LNd998w.AAnYcst aAnYcst) {
        return this.eszJ2B0a.remove(aAnYcst) != null;
    }

    public final void zDWsfFRp() {
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        if (i10 >= 10) {
            aXYSYCVY();
        }
    }
}
