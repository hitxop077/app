package a3q01h;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements wz8j2kn.AAnYcst {
    public final p134eb.MY3jR aXYSYCVY;
    public final p134eb.MY3jR eLbhX59K;
    public final p134eb.MY3jR zDWsfFRp;

    public JQAVH(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2, p134eb.MY3jR mY3jR3) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mY3jR2;
        this.zDWsfFRp = mY3jR3;
    }

    public static HicDZW eLbhX59K(Context context, ksex6.MY3jR mY3jR, ksex6.MY3jR mY3jR2) {
        return new HicDZW(context, mY3jR, mY3jR2);
    }

    public static JQAVH eszJ2B0a(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2, p134eb.MY3jR mY3jR3) {
        return new JQAVH(mY3jR, mY3jR2, mY3jR3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public HicDZW get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (ksex6.MY3jR) this.eLbhX59K.get(), (ksex6.MY3jR) this.zDWsfFRp.get());
    }
}
