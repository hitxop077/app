package osy4tr7p;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends O5Z56VT6 {
    public final NUIvmoc eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends O5Z56VT6.MY3jR {
        public NUIvmoc eszJ2B0a;

        @Override // osy4tr7p.O5Z56VT6.MY3jR
        public O5Z56VT6.MY3jR aXYSYCVY(NUIvmoc nUIvmoc) {
            this.eszJ2B0a = nUIvmoc;
            return this;
        }

        @Override // osy4tr7p.O5Z56VT6.MY3jR
        public O5Z56VT6 eszJ2B0a() {
            return new HicDZW(this.eszJ2B0a);
        }
    }

    @Override // osy4tr7p.O5Z56VT6
    public NUIvmoc aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        NUIvmoc nUIvmoc = this.eszJ2B0a;
        NUIvmoc nUIvmocAXYSYCVY = ((O5Z56VT6) obj).aXYSYCVY();
        if (nUIvmoc == null) {
            return nUIvmocAXYSYCVY == null;
        }
        return nUIvmoc.equals(nUIvmocAXYSYCVY);
    }

    public int hashCode() {
        NUIvmoc nUIvmoc = this.eszJ2B0a;
        return (nUIvmoc == null ? 0 : nUIvmoc.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.eszJ2B0a + "}";
    }

    public HicDZW(NUIvmoc nUIvmoc) {
        this.eszJ2B0a = nUIvmoc;
    }
}
