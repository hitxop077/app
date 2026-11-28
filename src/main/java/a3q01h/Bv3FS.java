package a3q01h;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements wz8j2kn.AAnYcst {
    public final p134eb.MY3jR aXYSYCVY;
    public final p134eb.MY3jR eLbhX59K;

    public Bv3FS(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mY3jR2;
    }

    public static Lx1jI eLbhX59K(Context context, Object obj) {
        return new Lx1jI(context, (HicDZW) obj);
    }

    public static Bv3FS eszJ2B0a(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2) {
        return new Bv3FS(mY3jR, mY3jR2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Lx1jI get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), this.eLbhX59K.get());
    }
}
