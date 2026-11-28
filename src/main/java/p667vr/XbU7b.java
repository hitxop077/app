package p667vr;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b {
    public final char aXYSYCVY;
    public int eLbhX59K;
    public final String eszJ2B0a;

    public XbU7b(String str) {
        this(str, ',');
    }

    public String aXYSYCVY() {
        if (this.eLbhX59K >= this.eszJ2B0a.length()) {
            return null;
        }
        int i10 = this.eLbhX59K + 1;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            int i11 = this.eLbhX59K + 1;
            this.eLbhX59K = i11;
            if (i11 >= this.eszJ2B0a.length()) {
                if (!z10 && !z11) {
                    break;
                }
                throw new IllegalArgumentException("badly formatted directory string");
            }
            char cCharAt = this.eszJ2B0a.charAt(this.eLbhX59K);
            if (z10) {
                z10 = false;
            } else if (cCharAt == '\"') {
                z11 = !z11;
            } else if (z11) {
                continue;
            } else if (cCharAt == '\\') {
                z10 = true;
            } else if (cCharAt == this.aXYSYCVY) {
                break;
            }
        }
        return this.eszJ2B0a.substring(i10, this.eLbhX59K);
    }

    public boolean eszJ2B0a() {
        return this.eLbhX59K < this.eszJ2B0a.length();
    }

    public XbU7b(String str, char c10) {
        str.getClass();
        if (c10 == '\"' || c10 == '\\') {
            throw new IllegalArgumentException("reserved separator character");
        }
        this.eszJ2B0a = str;
        this.aXYSYCVY = c10;
        this.eLbhX59K = str.length() < 1 ? 0 : -1;
    }
}
