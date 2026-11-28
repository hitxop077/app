package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class OTtpwH {
    public static List aXYSYCVY(IMpOqqn iMpOqqn, nuw20tz.JmXmcSi jmXmcSi, List list) throws nuw20tz.ROakya {
        String strEszJ2B0a;
        try {
            ArrayList arrayList = new ArrayList();
            if (jmXmcSi == null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) it2.next());
                }
            } else {
                try {
                    strEszJ2B0a = eszJ2B0a(iMpOqqn.eszJ2B0a(), jmXmcSi.zDWsfFRp(), list);
                } catch (IllegalStateException unused) {
                    strEszJ2B0a = null;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (!str.equals(strEszJ2B0a)) {
                        arrayList2.add(iMpOqqn.oZ7qYn(str));
                    }
                }
                Iterator it4 = jmXmcSi.aXYSYCVY(arrayList2).iterator();
                while (it4.hasNext()) {
                    arrayList.add(((androidx.camera.core.impl.UjGBKKw) ((nuw20tz.AXWzg4r) it4.next())).ivfTYNl());
                }
            }
            return arrayList;
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw new nuw20tz.ROakya(S104V.eszJ2B0a(e10));
        } catch (nuw20tz.XR9Xco e11) {
            throw new nuw20tz.ROakya(e11);
        }
    }

    public static String eszJ2B0a(androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9u, Integer num, List list) {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) cWlPQz9u.eLbhX59K("0").eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) cWlPQz9u.eLbhX59K("1").eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }
}
