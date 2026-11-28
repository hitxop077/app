package qszy7qz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final String eszJ2B0a;

    public RFQ3AA8(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.eszJ2B0a = str;
    }

    public static RFQ3AA8 aXYSYCVY(String str) {
        return new RFQ3AA8(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RFQ3AA8) {
            return this.eszJ2B0a.equals(((RFQ3AA8) obj).eszJ2B0a);
        }
        return false;
    }

    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.eszJ2B0a + "\"}";
    }
}
