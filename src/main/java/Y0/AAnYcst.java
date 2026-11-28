package Y0;

import com.google.zxing.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final VI3TfJlk eszJ2B0a;

    public AAnYcst(VI3TfJlk vI3TfJlk, String str, String str2) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
    }

    public VI3TfJlk aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.aXYSYCVY;
        if (str == null || str.isEmpty()) {
            sb2.append(this.eszJ2B0a.osx7Pl0E());
        } else {
            sb2.append(this.aXYSYCVY);
        }
        String str2 = this.eLbhX59K;
        if (str2 != null && !str2.isEmpty()) {
            sb2.append(" : ");
            sb2.append(this.eLbhX59K);
        }
        return sb2.toString();
    }
}
