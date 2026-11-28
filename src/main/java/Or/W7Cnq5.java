package Or;

/* JADX INFO: loaded from: classes5.dex */
public abstract class W7Cnq5 extends AAnYcst {
    public JQAVH vo5p9AUA;

    public W7Cnq5(boolean z10, JQAVH jqavh) {
        super(z10);
        this.vo5p9AUA = jqavh;
    }

    public JQAVH aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        JQAVH jqavh = this.vo5p9AUA;
        JQAVH jqavhAXYSYCVY = ((W7Cnq5) obj).aXYSYCVY();
        if (jqavh == null) {
            return jqavhAXYSYCVY == null;
        }
        return jqavh.equals(jqavhAXYSYCVY);
    }

    public int hashCode() {
        int i10 = !eszJ2B0a() ? 1 : 0;
        JQAVH jqavh = this.vo5p9AUA;
        return jqavh != null ? i10 ^ jqavh.hashCode() : i10;
    }
}
