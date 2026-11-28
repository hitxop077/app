package com.bumptech.glide.load.data;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public static final N1vNRFSd.MY3jR aXYSYCVY = new MY3jR();
    public final Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements N1vNRFSd.MY3jR {
        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        public N1vNRFSd aXYSYCVY(Object obj) {
            return new AAnYcst(obj);
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        public Class eszJ2B0a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    public synchronized void aXYSYCVY(N1vNRFSd.MY3jR mY3jR) {
        this.eszJ2B0a.put(mY3jR.eszJ2B0a(), mY3jR);
    }

    public synchronized N1vNRFSd eszJ2B0a(Object obj) {
        N1vNRFSd.MY3jR mY3jR;
        try {
            wjvz9nzo.Lx1jI.zDWsfFRp(obj);
            mY3jR = (N1vNRFSd.MY3jR) this.eszJ2B0a.get(obj.getClass());
            if (mY3jR == null) {
                for (N1vNRFSd.MY3jR mY3jR2 : this.eszJ2B0a.values()) {
                    if (mY3jR2.eszJ2B0a().isAssignableFrom(obj.getClass())) {
                        mY3jR = mY3jR2;
                        break;
                    }
                }
            }
            if (mY3jR == null) {
                mY3jR = aXYSYCVY;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mY3jR.aXYSYCVY(obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements N1vNRFSd {
        public final Object eszJ2B0a;

        public AAnYcst(Object obj) {
            this.eszJ2B0a = obj;
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd
        public Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd
        public void cleanup() {
        }
    }
}
