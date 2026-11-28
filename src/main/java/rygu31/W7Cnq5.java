package rygu31;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 extends XbU7b {
    public int uTIfLNK0;

    public W7Cnq5(VI3TfJlk vI3TfJlk) {
        super(vI3TfJlk);
        if (vI3TfJlk instanceof Bv3FS) {
            this.ivfTYNl = XbU7b.MY3jR.HORIZONTAL_DIMENSION;
        } else {
            this.ivfTYNl = XbU7b.MY3jR.VERTICAL_DIMENSION;
        }
    }

    @Override // rygu31.XbU7b
    public void zDWsfFRp(int i10) {
        if (this.zPJpxWz) {
            return;
        }
        this.zPJpxWz = true;
        this.dUI84 = i10;
        for (LNd998w lNd998w : this.qLLw0g) {
            lNd998w.eszJ2B0a(lNd998w);
        }
    }
}
