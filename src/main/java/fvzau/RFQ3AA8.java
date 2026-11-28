package fvzau;

import android.util.Range;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends j0ovot.AAnYcst {
    public final int dUI84;
    public final int oZ7qYn;
    public final AAnYcst rjljd6i = AAnYcst.FPS_RANGE;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final Range qLLw0g = new Range(30, 30);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(int i10, int i11) {
        this.dUI84 = i10;
        this.oZ7qYn = i11;
    }

    public final int dUI84() {
        return this.dUI84;
    }

    @Override // j0ovot.AAnYcst
    public AAnYcst eLbhX59K() {
        return this.rjljd6i;
    }

    public final int osx7Pl0E() {
        return this.oZ7qYn;
    }

    public String toString() {
        return "FpsRangeFeature(minFps=" + this.dUI84 + ", maxFps=" + this.oZ7qYn + ')';
    }
}
