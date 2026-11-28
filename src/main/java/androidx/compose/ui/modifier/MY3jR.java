package androidx.compose.ui.modifier;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends W7Cnq5 {
    public JQAVH eszJ2B0a;

    public MY3jR(JQAVH jqavh) {
        super(null);
        this.eszJ2B0a = jqavh;
    }

    @Override // androidx.compose.ui.modifier.W7Cnq5
    public Object aXYSYCVY(RFQ3AA8 rfq3aa8) {
        if (!(rfq3aa8 == this.eszJ2B0a.getKey())) {
            hery3p.MY3jR.aXYSYCVY("Check failed.");
        }
        return this.eszJ2B0a.getValue();
    }

    @Override // androidx.compose.ui.modifier.W7Cnq5
    public void eLbhX59K(RFQ3AA8 rfq3aa8, Object obj) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    @Override // androidx.compose.ui.modifier.W7Cnq5
    public boolean eszJ2B0a(RFQ3AA8 rfq3aa8) {
        return rfq3aa8 == this.eszJ2B0a.getKey();
    }

    public final void zDWsfFRp(JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
    }
}
