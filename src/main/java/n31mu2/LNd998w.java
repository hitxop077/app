package n31mu2;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final Map aXYSYCVY;
    public static final Map eszJ2B0a;

    static {
        HashMap map = new HashMap();
        eszJ2B0a = map;
        HashMap map2 = new HashMap();
        aXYSYCVY = map2;
        AfGFIA afGFIA = AfGFIA.zDWsfFRp;
        map.put(1L, afGFIA);
        map2.put(afGFIA, Collections.singletonList(1L));
        map.put(2L, AfGFIA.osx7Pl0E);
        map2.put((AfGFIA) map.get(2L), Collections.singletonList(2L));
        AfGFIA afGFIA2 = AfGFIA.dUI84;
        map.put(4L, afGFIA2);
        map2.put(afGFIA2, Collections.singletonList(4L));
        AfGFIA afGFIA3 = AfGFIA.oZ7qYn;
        map.put(8L, afGFIA3);
        map2.put(afGFIA3, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it2 = listAsList.iterator();
        while (it2.hasNext()) {
            eszJ2B0a.put((Long) it2.next(), AfGFIA.rjljd6i);
        }
        aXYSYCVY.put(AfGFIA.rjljd6i, listAsList);
        List listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it3 = listAsList2.iterator();
        while (it3.hasNext()) {
            eszJ2B0a.put((Long) it3.next(), AfGFIA.zPJpxWz);
        }
        aXYSYCVY.put(AfGFIA.zPJpxWz, listAsList2);
    }

    public static AfGFIA aXYSYCVY(long j10) {
        return (AfGFIA) eszJ2B0a.get(Long.valueOf(j10));
    }

    public static Long eszJ2B0a(AfGFIA afGFIA, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) aXYSYCVY.get(afGFIA);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }
}
