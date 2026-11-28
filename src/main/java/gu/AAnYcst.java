package gu;

import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends AssertionError {
    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1;
    private String fActual;
    private String fExpected;

    /* JADX INFO: renamed from: gu.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1388AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;

        /* JADX INFO: renamed from: gu.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            public String aXYSYCVY() {
                if (this.eszJ2B0a.length() <= C1388AAnYcst.this.eszJ2B0a) {
                    return this.eszJ2B0a;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(SFMiYa.ELLIPSIZE);
                String str = this.eszJ2B0a;
                sb2.append(str.substring(str.length() - C1388AAnYcst.this.eszJ2B0a));
                return sb2.toString();
            }

            public String eLbhX59K() {
                if (this.aXYSYCVY.length() <= C1388AAnYcst.this.eszJ2B0a) {
                    return this.aXYSYCVY;
                }
                return this.aXYSYCVY.substring(0, C1388AAnYcst.this.eszJ2B0a) + SFMiYa.ELLIPSIZE;
            }

            public String eszJ2B0a() {
                return ivfTYNl(C1388AAnYcst.this.eLbhX59K);
            }

            public final String ivfTYNl(String str) {
                return "[" + str.substring(this.eszJ2B0a.length(), str.length() - this.aXYSYCVY.length()) + "]";
            }

            public String zDWsfFRp() {
                return ivfTYNl(C1388AAnYcst.this.aXYSYCVY);
            }

            public MY3jR() {
                String strDUI84 = C1388AAnYcst.this.dUI84();
                this.eszJ2B0a = strDUI84;
                this.aXYSYCVY = C1388AAnYcst.this.oZ7qYn(strDUI84);
            }
        }

        public C1388AAnYcst(int i10, String str, String str2) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        public final String dUI84() {
            int iMin = Math.min(this.aXYSYCVY.length(), this.eLbhX59K.length());
            for (int i10 = 0; i10 < iMin; i10++) {
                if (this.aXYSYCVY.charAt(i10) != this.eLbhX59K.charAt(i10)) {
                    return this.aXYSYCVY.substring(0, i10);
                }
            }
            return this.aXYSYCVY.substring(0, iMin);
        }

        public final String oZ7qYn(String str) {
            int iMin = Math.min(this.aXYSYCVY.length() - str.length(), this.eLbhX59K.length() - str.length()) - 1;
            int i10 = 0;
            while (i10 <= iMin) {
                String str2 = this.aXYSYCVY;
                char cCharAt = str2.charAt((str2.length() - 1) - i10);
                String str3 = this.eLbhX59K;
                if (cCharAt != str3.charAt((str3.length() - 1) - i10)) {
                    break;
                }
                i10++;
            }
            String str4 = this.aXYSYCVY;
            return str4.substring(str4.length() - i10);
        }

        public String osx7Pl0E(String str) {
            String str2;
            String str3 = this.aXYSYCVY;
            if (str3 == null || (str2 = this.eLbhX59K) == null || str3.equals(str2)) {
                return gu.MY3jR.yxejkub(str, this.aXYSYCVY, this.eLbhX59K);
            }
            MY3jR mY3jR = new MY3jR();
            String strAXYSYCVY = mY3jR.aXYSYCVY();
            String strELbhX59K = mY3jR.eLbhX59K();
            return gu.MY3jR.yxejkub(str, strAXYSYCVY + mY3jR.zDWsfFRp() + strELbhX59K, strAXYSYCVY + mY3jR.eszJ2B0a() + strELbhX59K);
        }
    }

    public AAnYcst(String str, String str2, String str3) {
        super(str);
        this.fExpected = str2;
        this.fActual = str3;
    }

    public String getActual() {
        return this.fActual;
    }

    public String getExpected() {
        return this.fExpected;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new C1388AAnYcst(20, this.fExpected, this.fActual).osx7Pl0E(super.getMessage());
    }
}
