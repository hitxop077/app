package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 extends BcXKTU {
    public static final int zDWsfFRp = 0;
    public final androidx.compose.runtime.FjjWA4N aXYSYCVY;
    public final androidx.compose.runtime.FjjWA4N eLbhX59K;

    public Kuh1mAB7(Object obj) {
        super(null);
        this.aXYSYCVY = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
        this.eLbhX59K = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
    }

    @Override // androidx.compose.animation.core.BcXKTU
    public Object aXYSYCVY() {
        return this.eLbhX59K.getValue();
    }

    @Override // androidx.compose.animation.core.BcXKTU
    public Object eszJ2B0a() {
        return this.aXYSYCVY.getValue();
    }

    public void oZ7qYn(Object obj) {
        this.eLbhX59K.setValue(obj);
    }

    @Override // androidx.compose.animation.core.BcXKTU
    public void zDWsfFRp(Object obj) {
        this.aXYSYCVY.setValue(obj);
    }

    @Override // androidx.compose.animation.core.BcXKTU
    public void dUI84() {
    }

    @Override // androidx.compose.animation.core.BcXKTU
    public void osx7Pl0E(ROakya rOakya) {
    }
}
