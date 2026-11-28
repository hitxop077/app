package androidx.work.impl.utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.lifecycle.RNKsLmd {
        public final /* synthetic */ Object gmzPK;
        public Object njNibPNp = null;
        public final /* synthetic */ k5en3m.AAnYcst vo5p9AUA;
        public final /* synthetic */ androidx.lifecycle.EY5bX xINpNt2d;
        public final /* synthetic */ cep38wc.MY3jR zYD7SXW6;

        /* JADX INFO: renamed from: androidx.work.impl.utils.Gyx10a$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC0741MY3jR implements Runnable {
            public final /* synthetic */ Object njNibPNp;

            public RunnableC0741MY3jR(Object obj) {
                this.njNibPNp = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (MY3jR.this.gmzPK) {
                    try {
                        Object objApply = MY3jR.this.zYD7SXW6.apply(this.njNibPNp);
                        MY3jR mY3jR = MY3jR.this;
                        Object obj = mY3jR.njNibPNp;
                        if (obj == null && objApply != null) {
                            mY3jR.njNibPNp = objApply;
                            mY3jR.xINpNt2d.postValue(objApply);
                        } else if (obj != null && !obj.equals(objApply)) {
                            MY3jR mY3jR2 = MY3jR.this;
                            mY3jR2.njNibPNp = objApply;
                            mY3jR2.xINpNt2d.postValue(objApply);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public MY3jR(k5en3m.AAnYcst aAnYcst, Object obj, cep38wc.MY3jR mY3jR, androidx.lifecycle.EY5bX eY5bX) {
            this.vo5p9AUA = aAnYcst;
            this.gmzPK = obj;
            this.zYD7SXW6 = mY3jR;
            this.xINpNt2d = eY5bX;
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object obj) {
            this.vo5p9AUA.aXYSYCVY(new RunnableC0741MY3jR(obj));
        }
    }

    public static androidx.lifecycle.ZKBAd eszJ2B0a(androidx.lifecycle.ZKBAd zKBAd, cep38wc.MY3jR mY3jR, k5en3m.AAnYcst aAnYcst) {
        Object obj = new Object();
        androidx.lifecycle.EY5bX eY5bX = new androidx.lifecycle.EY5bX();
        eY5bX.addSource(zKBAd, new MY3jR(aAnYcst, obj, mY3jR, eY5bX));
        return eY5bX;
    }
}
