package pu9bv6dy;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final List eszJ2B0a = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Class aXYSYCVY;
        public final N1vNRFSd eLbhX59K;
        public final Class eszJ2B0a;

        public MY3jR(Class cls, Class cls2, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = cls2;
            this.eLbhX59K = n1vNRFSd;
        }

        public boolean eszJ2B0a(Class cls, Class cls2) {
            return this.eszJ2B0a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.aXYSYCVY);
        }
    }

    public synchronized List aXYSYCVY(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (MY3jR mY3jR : this.eszJ2B0a) {
            if (mY3jR.eszJ2B0a(cls, cls2) && !arrayList.contains(mY3jR.aXYSYCVY)) {
                arrayList.add(mY3jR.aXYSYCVY);
            }
        }
        return arrayList;
    }

    public synchronized void eLbhX59K(Class cls, Class cls2, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a.add(new MY3jR(cls, cls2, n1vNRFSd));
    }

    public synchronized N1vNRFSd eszJ2B0a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return W7Cnq5.aXYSYCVY();
        }
        for (MY3jR mY3jR : this.eszJ2B0a) {
            if (mY3jR.eszJ2B0a(cls, cls2)) {
                return mY3jR.eLbhX59K;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }
}
