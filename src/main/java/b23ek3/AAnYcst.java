package b23ek3;

import android.text.Editable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends Editable.Factory {
    public static volatile Editable.Factory aXYSYCVY;
    public static Class eLbhX59K;
    public static final Object eszJ2B0a = new Object();

    public AAnYcst() {
        try {
            eLbhX59K = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, AAnYcst.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (aXYSYCVY == null) {
            synchronized (eszJ2B0a) {
                try {
                    if (aXYSYCVY == null) {
                        aXYSYCVY = new AAnYcst();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return aXYSYCVY;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = eLbhX59K;
        return cls != null ? jprnsn9.GU39Hcg.eLbhX59K(cls, charSequence) : super.newEditable(charSequence);
    }
}
