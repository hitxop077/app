package vdo29;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public int eszJ2B0a = 1;

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final MY3jR eLbhX59K(boolean z10) {
        this.eszJ2B0a = (this.eszJ2B0a * 31) + (z10 ? 1 : 0);
        return this;
    }

    public MY3jR eszJ2B0a(Object obj) {
        this.eszJ2B0a = (this.eszJ2B0a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }
}
