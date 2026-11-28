package com.google.android.gms.internal.time;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class C7hy1o {
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    public final Object aXYSYCVY(FOuNY fOuNY, XVd5q xVd5q) {
        Object obj = this.eszJ2B0a.get(fOuNY);
        if (obj != null) {
            return obj;
        }
        Object objEszJ2B0a = eszJ2B0a();
        Object objPutIfAbsent = this.eszJ2B0a.putIfAbsent(fOuNY, objEszJ2B0a);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iEszJ2B0a = xVd5q.eszJ2B0a();
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            if (FtzTzIH2.osx7Pl0E.equals(xVd5q.aXYSYCVY(i10))) {
                xVd5q.zDWsfFRp(i10);
            }
        }
        return objEszJ2B0a;
    }

    public abstract Object eszJ2B0a();
}
