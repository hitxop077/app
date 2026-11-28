package sw8h7mi;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public sw8h7mi.AAnYcst.C2251AAnYcst aXYSYCVY;
    public final s5pabs.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        Bundle eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        void eszJ2B0a(JQAVH jqavh);
    }

    public W7Cnq5(s5pabs.AAnYcst impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.eszJ2B0a = impl;
    }

    public final AAnYcst aXYSYCVY(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.zDWsfFRp(key);
    }

    public final void eLbhX59K(String key, AAnYcst provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.eszJ2B0a.zPJpxWz(key, provider);
    }

    public final Bundle eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.eLbhX59K(key);
    }

    public final void ivfTYNl(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.qLLw0g(key);
    }

    public final void zDWsfFRp(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.eszJ2B0a.ivfTYNl()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        sw8h7mi.AAnYcst.C2251AAnYcst c2251AAnYcst = this.aXYSYCVY;
        if (c2251AAnYcst == null) {
            c2251AAnYcst = new sw8h7mi.AAnYcst.C2251AAnYcst(this);
        }
        this.aXYSYCVY = c2251AAnYcst;
        try {
            clazz.getDeclaredConstructor(null);
            sw8h7mi.AAnYcst.C2251AAnYcst c2251AAnYcst2 = this.aXYSYCVY;
            if (c2251AAnYcst2 != null) {
                String name = clazz.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                c2251AAnYcst2.aXYSYCVY(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
