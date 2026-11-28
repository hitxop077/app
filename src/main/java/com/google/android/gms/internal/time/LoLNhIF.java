package com.google.android.gms.internal.time;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LoLNhIF extends EcP69 {
    public final Map aXYSYCVY;

    public /* synthetic */ LoLNhIF(XVd5q xVd5q, XVd5q xVd5q2, SUkpKn2 sUkpKn2) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ivfTYNl(linkedHashMap, xVd5q);
        ivfTYNl(linkedHashMap, xVd5q2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((MkXy0K3) entry.getKey()).rjljd6i()) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.aXYSYCVY = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void ivfTYNl(Map map, XVd5q xVd5q) {
        for (int i10 = 0; i10 < xVd5q.eszJ2B0a(); i10++) {
            MkXy0K3 mkXy0K3AXYSYCVY = xVd5q.aXYSYCVY(i10);
            Object obj = map.get(mkXy0K3AXYSYCVY);
            if (mkXy0K3AXYSYCVY.rjljd6i()) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(mkXy0K3AXYSYCVY, arrayList);
                }
                arrayList.add(mkXy0K3AXYSYCVY.ivfTYNl(xVd5q.zDWsfFRp(i10)));
            } else {
                map.put(mkXy0K3AXYSYCVY, mkXy0K3AXYSYCVY.ivfTYNl(xVd5q.zDWsfFRp(i10)));
            }
        }
    }

    @Override // com.google.android.gms.internal.time.EcP69
    public final Set aXYSYCVY() {
        return this.aXYSYCVY.keySet();
    }

    @Override // com.google.android.gms.internal.time.EcP69
    public final void eLbhX59K(Pjwub pjwub, Object obj) {
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            MkXy0K3 mkXy0K3 = (MkXy0K3) entry.getKey();
            Object value = entry.getValue();
            if (mkXy0K3.rjljd6i()) {
                pjwub.aXYSYCVY(mkXy0K3, ((List) value).iterator(), obj);
            } else {
                pjwub.eszJ2B0a(mkXy0K3, value, obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.time.EcP69
    public final int eszJ2B0a() {
        return this.aXYSYCVY.size();
    }
}
