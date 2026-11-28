package Or;

/* JADX INFO: loaded from: classes5.dex */
public abstract class I1KGSb0S extends AAnYcst {
    public UjGBKKw vo5p9AUA;

    public I1KGSb0S(boolean z10, UjGBKKw ujGBKKw) {
        super(z10);
        this.vo5p9AUA = ujGBKKw;
    }

    public UjGBKKw aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof I1KGSb0S)) {
            return false;
        }
        UjGBKKw ujGBKKw = this.vo5p9AUA;
        UjGBKKw ujGBKKwAXYSYCVY = ((I1KGSb0S) obj).aXYSYCVY();
        if (ujGBKKw == null) {
            return ujGBKKwAXYSYCVY == null;
        }
        return ujGBKKw.equals(ujGBKKwAXYSYCVY);
    }

    public int hashCode() {
        UjGBKKw ujGBKKw = this.vo5p9AUA;
        if (ujGBKKw != null) {
            return ujGBKKw.hashCode();
        }
        return 0;
    }
}
