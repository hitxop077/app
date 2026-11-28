package osy4tr7p;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy extends XR9Xco {
    public final XR9Xco.AAnYcst aXYSYCVY;
    public final XR9Xco.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XR9Xco.MY3jR {
        public XR9Xco.AAnYcst aXYSYCVY;
        public XR9Xco.RFQ3AA8 eszJ2B0a;

        @Override // osy4tr7p.XR9Xco.MY3jR
        public XR9Xco.MY3jR aXYSYCVY(XR9Xco.AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
            return this;
        }

        @Override // osy4tr7p.XR9Xco.MY3jR
        public XR9Xco.MY3jR eLbhX59K(XR9Xco.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
            return this;
        }

        @Override // osy4tr7p.XR9Xco.MY3jR
        public XR9Xco eszJ2B0a() {
            return new VVpVRy(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    @Override // osy4tr7p.XR9Xco
    public XR9Xco.AAnYcst aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // osy4tr7p.XR9Xco
    public XR9Xco.RFQ3AA8 eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof XR9Xco) {
            XR9Xco xR9Xco = (XR9Xco) obj;
            XR9Xco.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            if (rfq3aa8 != null ? rfq3aa8.equals(xR9Xco.eLbhX59K()) : xR9Xco.eLbhX59K() == null) {
                XR9Xco.AAnYcst aAnYcst = this.aXYSYCVY;
                if (aAnYcst != null ? aAnYcst.equals(xR9Xco.aXYSYCVY()) : xR9Xco.aXYSYCVY() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        XR9Xco.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        int iHashCode = ((rfq3aa8 == null ? 0 : rfq3aa8.hashCode()) ^ 1000003) * 1000003;
        XR9Xco.AAnYcst aAnYcst = this.aXYSYCVY;
        return iHashCode ^ (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.eszJ2B0a + ", mobileSubtype=" + this.aXYSYCVY + "}";
    }

    public VVpVRy(XR9Xco.RFQ3AA8 rfq3aa8, XR9Xco.AAnYcst aAnYcst) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = aAnYcst;
    }
}
