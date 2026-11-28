package kotlinx.serialization.json.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static final char aXYSYCVY(int i10) {
        if (i10 < 117) {
            return VVpVRy.aXYSYCVY[i10];
        }
        return (char) 0;
    }

    public static final String eLbhX59K(byte b10) {
        if (b10 == 1) {
            return "quotation mark '\"'";
        }
        if (b10 == 2) {
            return "string escape sequence '\\'";
        }
        if (b10 == 4) {
            return "comma ','";
        }
        if (b10 == 5) {
            return "colon ':'";
        }
        if (b10 == 6) {
            return "start of the object '{'";
        }
        if (b10 == 7) {
            return "end of the object '}'";
        }
        if (b10 == 8) {
            return "start of the array '['";
        }
        if (b10 == 9) {
            return "end of the array ']'";
        }
        if (b10 == 10) {
            return "end of the input";
        }
        return b10 == 127 ? "invalid token" : "valid token";
    }

    public static final byte eszJ2B0a(char c10) {
        if (c10 < '~') {
            return VVpVRy.eLbhX59K[c10];
        }
        return (byte) 0;
    }
}
