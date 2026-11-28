package osy4tr7p;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends NUIvmoc {
    public final Integer eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends NUIvmoc.MY3jR {
        public Integer eszJ2B0a;

        @Override // osy4tr7p.NUIvmoc.MY3jR
        public NUIvmoc.MY3jR aXYSYCVY(Integer num) {
            this.eszJ2B0a = num;
            return this;
        }

        @Override // osy4tr7p.NUIvmoc.MY3jR
        public NUIvmoc eszJ2B0a() {
            return new GU39Hcg(this.eszJ2B0a);
        }
    }

    @Override // osy4tr7p.NUIvmoc
    public Integer aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        Integer num = this.eszJ2B0a;
        Integer numAXYSYCVY = ((NUIvmoc) obj).aXYSYCVY();
        if (num == null) {
            return numAXYSYCVY == null;
        }
        return num.equals(numAXYSYCVY);
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.eszJ2B0a + "}";
    }

    public GU39Hcg(Integer num) {
        this.eszJ2B0a = num;
    }
}
