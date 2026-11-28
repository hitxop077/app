package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Qq2TyU2J implements EY5bX {
    public final androidx.compose.runtime.W7Cnq5 njNibPNp = new androidx.compose.runtime.W7Cnq5(0);

    public final void gA0EO(int i10) {
        int iEszJ2B0a;
        do {
            iEszJ2B0a = W7Cnq5.eszJ2B0a(this.njNibPNp.get());
            if ((iEszJ2B0a & i10) != 0) {
                return;
            }
        } while (!this.njNibPNp.compareAndSet(iEszJ2B0a, W7Cnq5.eszJ2B0a(iEszJ2B0a | i10)));
    }

    public final boolean jdF33N(int i10) {
        return (i10 & W7Cnq5.eszJ2B0a(this.njNibPNp.get())) != 0;
    }
}
