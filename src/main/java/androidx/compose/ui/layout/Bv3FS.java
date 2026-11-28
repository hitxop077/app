package androidx.compose.ui.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final float dUI84(long j10, long j11) {
        return Math.min(oZ7qYn(j10, j11), ivfTYNl(j10, j11));
    }

    public static final float ivfTYNl(long j10, long j11) {
        return fu36n3.VVpVRy.dUI84(j11) / fu36n3.VVpVRy.dUI84(j10);
    }

    public static final float oZ7qYn(long j10, long j11) {
        return fu36n3.VVpVRy.rjljd6i(j11) / fu36n3.VVpVRy.rjljd6i(j10);
    }

    public static final float osx7Pl0E(long j10, long j11) {
        return Math.max(oZ7qYn(j10, j11), ivfTYNl(j10, j11));
    }
}
