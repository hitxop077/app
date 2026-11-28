package Gq;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JQAVH {
    public final MY3jR eszJ2B0a() {
        MY3jR mY3jR;
        MY3jR mY3jR2 = MY3jR.ivfTYNl;
        if (mY3jR2 != null) {
            return mY3jR2;
        }
        synchronized (this) {
            mY3jR = MY3jR.ivfTYNl;
            if (mY3jR == null) {
                mY3jR = new MY3jR();
                MY3jR.ivfTYNl = mY3jR;
            }
        }
        return mY3jR;
    }
}
