package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends OhhnIqrf.RFQ3AA8 {
    public final String aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int rjljd6i;
    public final int zDWsfFRp;
    public final int zPJpxWz;

    public Bv3FS(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.eszJ2B0a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.aXYSYCVY = str;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = i13;
        this.osx7Pl0E = i14;
        this.dUI84 = i15;
        this.oZ7qYn = i16;
        this.rjljd6i = i17;
        this.zPJpxWz = i18;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int aXYSYCVY() {
        return this.oZ7qYn;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int dUI84() {
        return this.zPJpxWz;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OhhnIqrf.RFQ3AA8) {
            OhhnIqrf.RFQ3AA8 rfq3aa8 = (OhhnIqrf.RFQ3AA8) obj;
            if (this.eszJ2B0a == rfq3aa8.ivfTYNl() && this.aXYSYCVY.equals(rfq3aa8.rjljd6i()) && this.eLbhX59K == rfq3aa8.eLbhX59K() && this.zDWsfFRp == rfq3aa8.osx7Pl0E() && this.ivfTYNl == rfq3aa8.q1ORKN() && this.osx7Pl0E == rfq3aa8.oZ7qYn() && this.dUI84 == rfq3aa8.zPJpxWz() && this.oZ7qYn == rfq3aa8.aXYSYCVY() && this.rjljd6i == rfq3aa8.zDWsfFRp() && this.zPJpxWz == rfq3aa8.dUI84()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn) * 1000003) ^ this.rjljd6i) * 1000003) ^ this.zPJpxWz;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int ivfTYNl() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int oZ7qYn() {
        return this.osx7Pl0E;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int osx7Pl0E() {
        return this.zDWsfFRp;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int q1ORKN() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public String rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "VideoProfileProxy{codec=" + this.eszJ2B0a + ", mediaType=" + this.aXYSYCVY + ", bitrate=" + this.eLbhX59K + ", frameRate=" + this.zDWsfFRp + ", width=" + this.ivfTYNl + ", height=" + this.osx7Pl0E + ", profile=" + this.dUI84 + ", bitDepth=" + this.oZ7qYn + ", chromaSubsampling=" + this.rjljd6i + ", hdrFormat=" + this.zPJpxWz + "}";
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int zDWsfFRp() {
        return this.rjljd6i;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.RFQ3AA8
    public int zPJpxWz() {
        return this.dUI84;
    }
}
