package ry9sq;

import android.util.SparseArray;
import java.util.HashMap;
import qszy7qz.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static HashMap aXYSYCVY;
    public static SparseArray eszJ2B0a = new SparseArray();

    static {
        HashMap map = new HashMap();
        aXYSYCVY = map;
        map.put(XbU7b.DEFAULT, 0);
        aXYSYCVY.put(XbU7b.VERY_LOW, 1);
        aXYSYCVY.put(XbU7b.HIGHEST, 2);
        for (XbU7b xbU7b : aXYSYCVY.keySet()) {
            eszJ2B0a.append(((Integer) aXYSYCVY.get(xbU7b)).intValue(), xbU7b);
        }
    }

    public static XbU7b aXYSYCVY(int i10) {
        XbU7b xbU7b = (XbU7b) eszJ2B0a.get(i10);
        if (xbU7b != null) {
            return xbU7b;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }

    public static int eszJ2B0a(XbU7b xbU7b) {
        Integer num = (Integer) aXYSYCVY.get(xbU7b);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + xbU7b);
    }
}
