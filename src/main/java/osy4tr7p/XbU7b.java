package osy4tr7p;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends VI3TfJlk {
    public final VI3TfJlk.AAnYcst aXYSYCVY;
    public final O5Z56VT6 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends VI3TfJlk.MY3jR {
        public VI3TfJlk.AAnYcst aXYSYCVY;
        public O5Z56VT6 eszJ2B0a;

        @Override // osy4tr7p.VI3TfJlk.MY3jR
        public VI3TfJlk.MY3jR aXYSYCVY(O5Z56VT6 o5z56vt6) {
            this.eszJ2B0a = o5z56vt6;
            return this;
        }

        @Override // osy4tr7p.VI3TfJlk.MY3jR
        public VI3TfJlk.MY3jR eLbhX59K(VI3TfJlk.AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
            return this;
        }

        @Override // osy4tr7p.VI3TfJlk.MY3jR
        public VI3TfJlk eszJ2B0a() {
            return new XbU7b(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    @Override // osy4tr7p.VI3TfJlk
    public O5Z56VT6 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // osy4tr7p.VI3TfJlk
    public VI3TfJlk.AAnYcst eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof VI3TfJlk) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            O5Z56VT6 o5z56vt6 = this.eszJ2B0a;
            if (o5z56vt6 != null ? o5z56vt6.equals(vI3TfJlk.aXYSYCVY()) : vI3TfJlk.aXYSYCVY() == null) {
                VI3TfJlk.AAnYcst aAnYcst = this.aXYSYCVY;
                if (aAnYcst != null ? aAnYcst.equals(vI3TfJlk.eLbhX59K()) : vI3TfJlk.eLbhX59K() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        O5Z56VT6 o5z56vt6 = this.eszJ2B0a;
        int iHashCode = ((o5z56vt6 == null ? 0 : o5z56vt6.hashCode()) ^ 1000003) * 1000003;
        VI3TfJlk.AAnYcst aAnYcst = this.aXYSYCVY;
        return iHashCode ^ (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.eszJ2B0a + ", productIdOrigin=" + this.aXYSYCVY + "}";
    }

    public XbU7b(O5Z56VT6 o5z56vt6, VI3TfJlk.AAnYcst aAnYcst) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = aAnYcst;
    }
}
