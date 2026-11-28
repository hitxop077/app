package net.one97.paytm.gtm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class N1vNRFSd {
    public static Map aXYSYCVY(Object... objArr) {
        if (objArr.length % 2 != 0) {
            throw new IllegalArgumentException("expected even number of key-value pairs");
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < objArr.length; i10 += 2) {
            Object obj = objArr[i10];
            if (!(obj instanceof String)) {
                String strValueOf = String.valueOf(obj);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21);
                sb2.append("key is not a string: ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
            map.put(obj, objArr[i10 + 1]);
        }
        return map;
    }

    public static List eszJ2B0a(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(obj);
        }
        return arrayList;
    }
}
