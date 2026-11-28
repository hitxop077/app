package fxz8mb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements zjdtht.MY3jR {
    public final float eszJ2B0a;

    public JmXmcSi(float f10) {
        this.eszJ2B0a = f10;
    }

    @Override // zjdtht.MY3jR
    public float aXYSYCVY(float f10) {
        return f10 * this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JmXmcSi) && Float.compare(this.eszJ2B0a, ((JmXmcSi) obj).eszJ2B0a) == 0;
    }

    @Override // zjdtht.MY3jR
    public float eszJ2B0a(float f10) {
        return f10 / this.eszJ2B0a;
    }

    public int hashCode() {
        return Float.hashCode(this.eszJ2B0a);
    }

    public String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.eszJ2B0a + ')';
    }
}
