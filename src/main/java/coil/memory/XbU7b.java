package coil.memory;

import android.graphics.Bitmap;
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
public final class XbU7b implements GU39Hcg {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public int aXYSYCVY;
    public final LinkedHashMap eszJ2B0a = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final WeakReference aXYSYCVY;
        public final Map eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public AAnYcst(int i10, WeakReference weakReference, Map map, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = weakReference;
            this.eLbhX59K = map;
            this.zDWsfFRp = i11;
        }

        public final Map aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final WeakReference eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public final int zDWsfFRp() {
            return this.zDWsfFRp;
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

    @Override // coil.memory.GU39Hcg
    public synchronized MemoryCache.AAnYcst aXYSYCVY(MemoryCache.Key key) {
        try {
            ArrayList arrayList = (ArrayList) this.eszJ2B0a.get(key);
            MemoryCache.AAnYcst aAnYcst = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                AAnYcst aAnYcst2 = (AAnYcst) arrayList.get(i10);
                Bitmap bitmap = (Bitmap) aAnYcst2.eszJ2B0a().get();
                MemoryCache.AAnYcst aAnYcst3 = bitmap != null ? new MemoryCache.AAnYcst(bitmap, aAnYcst2.aXYSYCVY()) : null;
                if (aAnYcst3 != null) {
                    aAnYcst = aAnYcst3;
                    break;
                }
            }
            ivfTYNl();
            return aAnYcst;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // coil.memory.GU39Hcg
    public synchronized void eLbhX59K(MemoryCache.Key key, Bitmap bitmap, Map map, int i10) {
        try {
            LinkedHashMap linkedHashMap = this.eszJ2B0a;
            Object arrayList = linkedHashMap.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(key, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            AAnYcst aAnYcst = new AAnYcst(iIdentityHashCode, new WeakReference(bitmap), map, i10);
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    arrayList2.add(aAnYcst);
                    break;
                }
                AAnYcst aAnYcst2 = (AAnYcst) arrayList2.get(i11);
                if (i10 >= aAnYcst2.zDWsfFRp()) {
                    if (aAnYcst2.eLbhX59K() != iIdentityHashCode || aAnYcst2.eszJ2B0a().get() != bitmap) {
                        arrayList2.add(i11, aAnYcst);
                        break;
                    } else {
                        arrayList2.set(i11, aAnYcst);
                        break;
                    }
                }
                i11++;
            }
            ivfTYNl();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // coil.memory.GU39Hcg
    public synchronized void eszJ2B0a(int i10) {
        if (i10 >= 10 && i10 != 20) {
            zDWsfFRp();
        }
    }

    public final void ivfTYNl() {
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        if (i10 >= 10) {
            zDWsfFRp();
        }
    }

    public final void zDWsfFRp() {
        WeakReference weakReferenceEszJ2B0a;
        this.aXYSYCVY = 0;
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            ArrayList arrayList = (ArrayList) it2.next();
            if (arrayList.size() <= 1) {
                AAnYcst aAnYcst = (AAnYcst) CollectionsKt.firstOrNull((List) arrayList);
                if (((aAnYcst == null || (weakReferenceEszJ2B0a = aAnYcst.eszJ2B0a()) == null) ? null : (Bitmap) weakReferenceEszJ2B0a.get()) == null) {
                    it2.remove();
                }
            } else {
                int size = arrayList.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (((AAnYcst) arrayList.get(i12)).eszJ2B0a().get() == null) {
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
}
