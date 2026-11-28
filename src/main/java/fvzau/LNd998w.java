package fvzau;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends j0ovot.AAnYcst {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public final int dUI84;
    public final AAnYcst oZ7qYn = AAnYcst.IMAGE_FORMAT;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LNd998w(int i10) {
        this.dUI84 = i10;
    }

    public final String dUI84() {
        int i10 = this.dUI84;
        if (i10 == 0) {
            return "JPEG";
        }
        if (i10 == 1) {
            return "JPEG_R";
        }
        return "UNDEFINED(" + this.dUI84 + ')';
    }

    @Override // j0ovot.AAnYcst
    public AAnYcst eLbhX59K() {
        return this.oZ7qYn;
    }

    public final int osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        return "ImageFormatFeature(imageCaptureOutputFormat=" + dUI84() + ')';
    }
}
