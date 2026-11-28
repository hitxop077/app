package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static final Object eszJ2B0a = new Object();

    public static final void dUI84(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }

    public static final Void ivfTYNl() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    public static final Void osx7Pl0E() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }
}
