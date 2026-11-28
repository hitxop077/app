package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.KPH7ZX6;
import androidx.camera.core.impl.S104V;
import androidx.camera.core.impl.S9Hj6Bxi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements S104V {
    public static final KPH7ZX6 eszJ2B0a = dUI84();
    public static final KPH7ZX6 aXYSYCVY = oZ7qYn();
    public static final Set eLbhX59K = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));
    public static final Set zDWsfFRp = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));

    public static KPH7ZX6 dUI84() {
        KPH7ZX6 kph7zx6 = new KPH7ZX6();
        S9Hj6Bxi.LNd998w lNd998w = S9Hj6Bxi.LNd998w.YUV;
        kph7zx6.eszJ2B0a(S9Hj6Bxi.eLbhX59K(lNd998w, S9Hj6Bxi.AAnYcst.VGA));
        kph7zx6.eszJ2B0a(S9Hj6Bxi.eLbhX59K(S9Hj6Bxi.LNd998w.PRIV, S9Hj6Bxi.AAnYcst.PREVIEW));
        kph7zx6.eszJ2B0a(S9Hj6Bxi.eLbhX59K(lNd998w, S9Hj6Bxi.AAnYcst.MAXIMUM));
        return kph7zx6;
    }

    public static KPH7ZX6 oZ7qYn() {
        KPH7ZX6 kph7zx6 = new KPH7ZX6();
        S9Hj6Bxi.LNd998w lNd998w = S9Hj6Bxi.LNd998w.PRIV;
        kph7zx6.eszJ2B0a(S9Hj6Bxi.eLbhX59K(lNd998w, S9Hj6Bxi.AAnYcst.PREVIEW));
        kph7zx6.eszJ2B0a(S9Hj6Bxi.eLbhX59K(lNd998w, S9Hj6Bxi.AAnYcst.VGA));
        kph7zx6.eszJ2B0a(S9Hj6Bxi.eLbhX59K(S9Hj6Bxi.LNd998w.YUV, S9Hj6Bxi.AAnYcst.MAXIMUM));
        return kph7zx6;
    }

    public static boolean q1ORKN() {
        return qLLw0g() || uTIfLNK0() || uYRSwDm();
    }

    public static boolean qLLw0g() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    public static boolean uTIfLNK0() {
        if (!SFMiYa.GOOGLE.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return eLbhX59K.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean uYRSwDm() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it2 = zDWsfFRp.iterator();
        while (it2.hasNext()) {
            if (upperCase.startsWith((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public List rjljd6i(String str) {
        if (qLLw0g()) {
            return zPJpxWz(str);
        }
        return (uTIfLNK0() || uYRSwDm()) ? Collections.singletonList(aXYSYCVY) : Collections.EMPTY_LIST;
    }

    public final List zPJpxWz(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(eszJ2B0a);
        }
        return arrayList;
    }
}
