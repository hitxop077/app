package p005a1;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Comparable {
    public final Drawable gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    public MY3jR(String str, String str2, Drawable drawable) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = drawable;
    }

    public String dUI84() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MY3jR) {
            return this.vo5p9AUA.equals(((MY3jR) obj).vo5p9AUA);
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MY3jR mY3jR) {
        return this.vo5p9AUA.compareTo(mY3jR.vo5p9AUA);
    }

    public int hashCode() {
        return this.vo5p9AUA.hashCode();
    }

    public Drawable osx7Pl0E() {
        return this.gmzPK;
    }

    public String toString() {
        return this.vo5p9AUA;
    }
}
