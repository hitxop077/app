package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface ArqY6z extends D4KLUvX {
    @Override // androidx.camera.core.impl.D4KLUvX
    default void aXYSYCVY(String str, D4KLUvX.AAnYcst aAnYcst) {
        getConfig().aXYSYCVY(str, aAnYcst);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    default Set dUI84() {
        return getConfig().dUI84();
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    default Set eLbhX59K(D4KLUvX.MY3jR mY3jR) {
        return getConfig().eLbhX59K(mY3jR);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    default Object eszJ2B0a(D4KLUvX.MY3jR mY3jR) {
        return getConfig().eszJ2B0a(mY3jR);
    }

    D4KLUvX getConfig();

    @Override // androidx.camera.core.impl.D4KLUvX
    default boolean ivfTYNl(D4KLUvX.MY3jR mY3jR) {
        return getConfig().ivfTYNl(mY3jR);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    default D4KLUvX.RFQ3AA8 oZ7qYn(D4KLUvX.MY3jR mY3jR) {
        return getConfig().oZ7qYn(mY3jR);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    default Object osx7Pl0E(D4KLUvX.MY3jR mY3jR, D4KLUvX.RFQ3AA8 rfq3aa8) {
        return getConfig().osx7Pl0E(mY3jR, rfq3aa8);
    }

    @Override // androidx.camera.core.impl.D4KLUvX
    default Object zDWsfFRp(D4KLUvX.MY3jR mY3jR, Object obj) {
        return getConfig().zDWsfFRp(mY3jR, obj);
    }
}
