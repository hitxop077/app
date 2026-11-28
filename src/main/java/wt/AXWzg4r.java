package wt;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Vector;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AXWzg4r {
    public static String eszJ2B0a;

    public static class AAnYcst extends ArrayList implements O5Z56VT6 {
        private AAnYcst() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List, wt.O5Z56VT6
        public /* bridge */ /* synthetic */ String get(int i10) {
            return (String) super.get(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public String[] toStringArray() {
            int size = size();
            String[] strArr = new String[size];
            for (int i10 = 0; i10 != size; i10++) {
                strArr[i10] = (String) get(i10);
            }
            return strArr;
        }

        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public void add(int i10, String str) {
            super.add(i10, str);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public String set(int i10, String str) {
            return (String) super.set(i10, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public String[] toStringArray(int i10, int i11) {
            String[] strArr = new String[i11 - i10];
            for (int i12 = i10; i12 != size() && i12 != i11; i12++) {
                strArr[i12 - i10] = (String) get(i12);
            }
            return strArr;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(String str) {
            return super.add(str);
        }
    }

    public static class MY3jR implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                eszJ2B0a = (String) AccessController.doPrivileged(new MY3jR());
            } catch (Exception unused) {
                eszJ2B0a = "\n";
            }
        } catch (Exception unused2) {
            eszJ2B0a = String.format("%n", new Object[0]);
        }
    }

    public static String aXYSYCVY(byte[] bArr) {
        return new String(eszJ2B0a(bArr));
    }

    public static byte[] dUI84(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }

    public static String eLbhX59K(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        int iELbhX59K = xt.GU39Hcg.eLbhX59K(bArr, cArr);
        if (iELbhX59K >= 0) {
            return new String(cArr, 0, iELbhX59K);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    public static char[] eszJ2B0a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & UByte.MAX_VALUE);
        }
        return cArr;
    }

    public static O5Z56VT6 ivfTYNl() {
        return new AAnYcst(null);
    }

    public static String oZ7qYn(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('A' <= c10 && 'Z' >= c10) {
                charArray[i10] = (char) (c10 + ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    public static String[] osx7Pl0E(String str, char c10) {
        int i10;
        Vector vector = new Vector();
        boolean z10 = true;
        while (true) {
            if (!z10) {
                break;
            }
            int iIndexOf = str.indexOf(c10);
            if (iIndexOf > 0) {
                vector.addElement(str.substring(0, iIndexOf));
                str = str.substring(iIndexOf + 1);
            } else {
                vector.addElement(str);
                z10 = false;
            }
        }
        int size = vector.size();
        String[] strArr = new String[size];
        for (i10 = 0; i10 != size; i10++) {
            strArr[i10] = (String) vector.elementAt(i10);
        }
        return strArr;
    }

    public static String q1ORKN(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('a' <= c10 && 'z' >= c10) {
                charArray[i10] = (char) (c10 - ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    public static byte[] qLLw0g(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            rjljd6i(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    public static void rjljd6i(char[] cArr, OutputStream outputStream) throws IOException {
        int i10;
        int i11;
        int i12 = 0;
        while (i12 < cArr.length) {
            char c10 = cArr[i12];
            int i13 = c10;
            if (c10 >= 128) {
                if (c10 < 2048) {
                    i10 = (c10 >> 6) | 192;
                } else {
                    if (c10 < 55296 || c10 > 57343) {
                        outputStream.write((c10 >> '\f') | 224);
                        i10 = ((c10 >> 6) & 63) | 128;
                    } else {
                        i12++;
                        if (i12 >= cArr.length) {
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                        char c11 = cArr[i12];
                        if (c10 > 56319) {
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                        int i14 = (((c10 & 1023) << 10) | (c11 & 1023)) + 65536;
                        outputStream.write((i14 >> 18) | 240);
                        outputStream.write(((i14 >> 12) & 63) | 128);
                        outputStream.write(((i14 >> 6) & 63) | 128);
                        i11 = i14;
                    }
                    i13 = (i11 & 63) | 128;
                }
                outputStream.write(i10);
                i11 = c10;
                i13 = (i11 & 63) | 128;
            }
            outputStream.write(i13);
            i12++;
        }
    }

    public static String zDWsfFRp() {
        return eszJ2B0a;
    }

    public static byte[] zPJpxWz(String str) {
        return qLLw0g(str.toCharArray());
    }
}
