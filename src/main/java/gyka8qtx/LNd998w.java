package gyka8qtx;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w {
    public HashMap eszJ2B0a = new HashMap();

    public void aXYSYCVY(Object obj, String str, int i10, float f10) {
        if (!this.eszJ2B0a.containsKey(obj)) {
            HashMap map = new HashMap();
            float[] fArr = new float[i10 + 1];
            fArr[i10] = f10;
            map.put(str, fArr);
            this.eszJ2B0a.put(obj, map);
            return;
        }
        HashMap map2 = (HashMap) this.eszJ2B0a.get(obj);
        if (map2 == null) {
            map2 = new HashMap();
        }
        if (!map2.containsKey(str)) {
            float[] fArr2 = new float[i10 + 1];
            fArr2[i10] = f10;
            map2.put(str, fArr2);
            this.eszJ2B0a.put(obj, map2);
            return;
        }
        float[] fArrCopyOf = (float[]) map2.get(str);
        if (fArrCopyOf == null) {
            fArrCopyOf = new float[0];
        }
        if (fArrCopyOf.length <= i10) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i10 + 1);
        }
        fArrCopyOf[i10] = f10;
        map2.put(str, fArrCopyOf);
    }

    public float eszJ2B0a(Object obj, String str, int i10) {
        HashMap map;
        float[] fArr;
        if (this.eszJ2B0a.containsKey(obj) && (map = (HashMap) this.eszJ2B0a.get(obj)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > i10) {
            return fArr[i10];
        }
        return Float.NaN;
    }
}
