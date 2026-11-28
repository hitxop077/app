package uchv3v;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA {
    public String eszJ2B0a = null;
    public Boolean aXYSYCVY = null;
    public Boolean eLbhX59K = null;

    public /* synthetic */ AfGFIA(byte[] bArr) {
    }

    public final AfGFIA aXYSYCVY(boolean z10) {
        this.aXYSYCVY = Boolean.valueOf(z10);
        return this;
    }

    public final AfGFIA eLbhX59K(boolean z10) {
        this.eLbhX59K = Boolean.valueOf(z10);
        return this;
    }

    public final AfGFIA eszJ2B0a(String str) {
        this.eszJ2B0a = str;
        return this;
    }

    public final RNKsLmd zDWsfFRp() {
        Boolean bool = this.aXYSYCVY;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.eLbhX59K != null) {
            return new RNKsLmd(this.eszJ2B0a, bool.booleanValue(), false, false, this.eLbhX59K.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
