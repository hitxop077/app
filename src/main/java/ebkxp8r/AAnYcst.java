package ebkxp8r;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public RFQ3AA8 eszJ2B0a;

    public AAnYcst(String str, int i10, int i11) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.eszJ2B0a = new N1vNRFSd(str, i10, i11);
        } else {
            this.eszJ2B0a = new XbU7b(str, i10, i11);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AAnYcst) {
            return this.eszJ2B0a.equals(((AAnYcst) obj).eszJ2B0a);
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }
}
