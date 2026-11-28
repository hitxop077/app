package fn9tk1;

import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    public AAnYcst(int i10, int i11, int i12, int i13, int i14) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.ivfTYNl = i14;
    }

    public static AAnYcst eszJ2B0a(String str) {
        t3jmd7k.MY3jR.eszJ2B0a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(strArrSplit[i14].trim());
            strIvfTYNl.getClass();
            switch (strIvfTYNl) {
                case "end":
                    i11 = i14;
                    break;
                case "text":
                    i13 = i14;
                    break;
                case "start":
                    i10 = i14;
                    break;
                case "style":
                    i12 = i14;
                    break;
            }
        }
        if (i10 == -1 || i11 == -1 || i13 == -1) {
            return null;
        }
        return new AAnYcst(i10, i11, i12, i13, strArrSplit.length);
    }
}
