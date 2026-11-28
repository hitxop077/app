package kotlinx.coroutines;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MNBnd extends UjGBKKw {
    public abstract MNBnd cn2fu();

    public final String qCP0O() {
        MNBnd mNBndCn2fu;
        MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
        if (this == mNBndELbhX59K) {
            return "Dispatchers.Main";
        }
        try {
            mNBndCn2fu = mNBndELbhX59K.cn2fu();
        } catch (UnsupportedOperationException unused) {
            mNBndCn2fu = null;
        }
        if (this == mNBndCn2fu) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        String strQCP0O = qCP0O();
        if (strQCP0O != null) {
            return strQCP0O;
        }
        return FsJiNjAN.eszJ2B0a(this) + '@' + FsJiNjAN.aXYSYCVY(this);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public UjGBKKw zlPyDfl(int i10, String str) {
        p257ib.SFMiYa.eszJ2B0a(i10);
        return p257ib.SFMiYa.aXYSYCVY(this, str);
    }
}
