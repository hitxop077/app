package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BcXKTU {
    public final androidx.compose.runtime.FjjWA4N eszJ2B0a;

    public /* synthetic */ BcXKTU(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Object aXYSYCVY();

    public abstract void dUI84();

    public final boolean eLbhX59K() {
        return ((Boolean) this.eszJ2B0a.getValue()).booleanValue();
    }

    public abstract Object eszJ2B0a();

    public final void ivfTYNl(boolean z10) {
        this.eszJ2B0a.setValue(Boolean.valueOf(z10));
    }

    public abstract void osx7Pl0E(ROakya rOakya);

    public abstract void zDWsfFRp(Object obj);

    public BcXKTU() {
        this.eszJ2B0a = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
    }
}
