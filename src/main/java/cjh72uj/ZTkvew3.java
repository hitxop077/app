package cjh72uj;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZTkvew3 implements wz8j2kn.AAnYcst {
    public final p134eb.MY3jR aXYSYCVY;
    public final p134eb.MY3jR eLbhX59K;
    public final p134eb.MY3jR zDWsfFRp;

    public ZTkvew3(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2, p134eb.MY3jR mY3jR3) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mY3jR2;
        this.zDWsfFRp = mY3jR3;
    }

    public static ECK8f eLbhX59K(Context context, String str, int i10) {
        return new ECK8f(context, str, i10);
    }

    public static ZTkvew3 eszJ2B0a(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2, p134eb.MY3jR mY3jR3) {
        return new ZTkvew3(mY3jR, mY3jR2, mY3jR3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ECK8f get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (String) this.eLbhX59K.get(), ((Integer) this.zDWsfFRp.get()).intValue());
    }
}
