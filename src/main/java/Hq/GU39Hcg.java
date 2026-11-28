package Hq;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import p090cr.Bv3FS;
import p090cr.FsJiNjAN;
import p090cr.RNKsLmd;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GU39Hcg {
    public static final RNKsLmd aXYSYCVY;
    public static final byte[] eszJ2B0a = new byte[0];

    static {
        RNKsLmd.MY3jR mY3jR = RNKsLmd.gmzPK;
        cr.GU39Hcg.MY3jR mY3jR2 = p090cr.GU39Hcg.Companion;
        aXYSYCVY = mY3jR.zDWsfFRp(mY3jR2.aXYSYCVY("efbbbf"), mY3jR2.aXYSYCVY("feff"), mY3jR2.aXYSYCVY("fffe0000"), mY3jR2.aXYSYCVY("fffe"), mY3jR2.aXYSYCVY("0000feff"));
    }

    public static final int aXYSYCVY(byte b10, int i10) {
        return b10 & i10;
    }

    public static final List bsO5Vo(Iterable a10, Iterable b10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        Iterator it2 = a10.iterator();
        Iterator it3 = b10.iterator();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        while (true) {
            if (!it2.hasNext() && !it3.hasNext()) {
                return CollectionsKt.build(listCreateListBuilder);
            }
            if (it2.hasNext()) {
                listCreateListBuilder.add(it2.next());
            }
            if (it3.hasNext()) {
                listCreateListBuilder.add(it3.next());
            }
        }
    }

    public static final String[] dUI84(String[] strArr, String value) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[ArraysKt.getLastIndex(strArr2)] = value;
        return strArr2;
    }

    public static final boolean eImdmIyv(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.equals(name, "Authorization", true) || StringsKt.equals(name, "Cookie", true) || StringsKt.equals(name, "Proxy-Authorization", true) || StringsKt.equals(name, "Set-Cookie", true);
    }

    public static final int eLbhX59K(short s10, int i10) {
        return s10 & i10;
    }

    public static final int eTQUrp(p090cr.W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        return aXYSYCVY(w7Cnq5.readByte(), 255) | (aXYSYCVY(w7Cnq5.readByte(), 255) << 16) | (aXYSYCVY(w7Cnq5.readByte(), 255) << 8);
    }

    public static final void egsKh(p090cr.XbU7b xbU7b, int i10) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        xbU7b.bJd1xA((i10 >>> 16) & 255);
        xbU7b.bJd1xA((i10 >>> 8) & 255);
        xbU7b.bJd1xA(i10 & 255);
    }

    public static final void eszJ2B0a(List list, Object obj) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    public static /* synthetic */ String fk0tr(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return gA0EO(str, i10, i11);
    }

    public static final String gA0EO(String str, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iRJCQt16 = rJCQt16(str, i10, i11);
        String strSubstring = str.substring(iRJCQt16, rtsRj(str, iRJCQt16, i11));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void ivfTYNl(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("length=" + j10 + ", offset=" + j11 + ", count=" + j11);
        }
    }

    public static /* synthetic */ int jAM6dcNA(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return rJCQt16(str, i10, i11);
    }

    public static final int jdF33N(String str, int i10) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 > 2147483647L) {
                    return IntCompanionObject.MAX_VALUE;
                }
                if (j10 < 0) {
                    return 0;
                }
                return (int) j10;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final int mK94T(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final int mTWLV(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Intrinsics.compare((int) cCharAt, 31) <= 0 || Intrinsics.compare((int) cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int n84TFkA9(String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static final int nyeBEo(p090cr.N1vNRFSd n1vNRFSd, byte b10) throws EOFException {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        int i10 = 0;
        while (!n1vNRFSd.d3penA() && n1vNRFSd.uYRSwDm(0L) == b10) {
            i10++;
            n1vNRFSd.readByte();
        }
        return i10;
    }

    public static final void oZ7qYn(Bv3FS bv3FS, UjGBKKw directory) throws IOException {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        Intrinsics.checkNotNullParameter(directory, "directory");
        try {
            IOException iOException = null;
            for (UjGBKKw ujGBKKw : bv3FS.uYRSwDm(directory)) {
                try {
                    if (bv3FS.yxejkub(ujGBKKw).osx7Pl0E()) {
                        oZ7qYn(bv3FS, ujGBKKw);
                    }
                    bv3FS.qLLw0g(ujGBKKw);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void osx7Pl0E(Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ int oyaOvpOs(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return rtsRj(str, i10, i11);
    }

    public static /* synthetic */ int q1ORKN(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return zPJpxWz(str, c10, i10, i11);
    }

    public static final int qLLw0g(String str, String delimiters, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        while (i10 < i11) {
            if (StringsKt.contains$default((CharSequence) delimiters, str.charAt(i10), false, 2, (Object) null)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int rJCQt16(String str, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final void rjljd6i(Bv3FS bv3FS, UjGBKKw path) {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            bv3FS.qLLw0g(path);
        } catch (FileNotFoundException unused) {
        }
    }

    public static final int rtsRj(String str, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 == i10) {
                    break;
                }
                i12--;
            }
        }
        return i10;
    }

    public static final String[] sMxPLer(String[] strArr, String[] other, Comparator comparator) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final RNKsLmd uTIfLNK0() {
        return aXYSYCVY;
    }

    public static final boolean uYRSwDm(String[] strArr, String[] strArr2, Comparator comparator) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator it2 = ArrayIteratorKt.iterator(strArr2);
                while (it2.hasNext()) {
                    if (comparator.compare(str, (String) it2.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long wtGiK9b(String str, long j10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final int yxejkub(String[] strArr, String value, Comparator comparator) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], value) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final Throwable z3luKc(Exception exc, List suppressed) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Intrinsics.checkNotNullParameter(suppressed, "suppressed");
        Iterator it2 = suppressed.iterator();
        while (it2.hasNext()) {
            ExceptionsKt.addSuppressed(exc, (Exception) it2.next());
        }
        return exc;
    }

    public static final long zDWsfFRp(int i10, long j10) {
        return ((long) i10) & j10;
    }

    public static final int zPJpxWz(String str, char c10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0034  */
    /* JADX WARN: Code duplicated, block: B:26:0x0039  */
    public static final boolean c1pvtY(Bv3FS bv3FS, UjGBKKw ujGBKKw) throws Throwable {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        Intrinsics.checkNotNullParameter(ujGBKKw, RMYshdd.GUpJJGIKv);
        FsJiNjAN fsJiNjANRtsRj = bv3FS.rtsRj(ujGBKKw);
        try {
            try {
                bv3FS.qLLw0g(ujGBKKw);
                if (fsJiNjANRtsRj != null) {
                    try {
                        fsJiNjANRtsRj.close();
                    } catch (Throwable unused) {
                    }
                }
                return true;
            } catch (IOException unused2) {
                Unit unit = Unit.INSTANCE;
                if (fsJiNjANRtsRj != null) {
                    try {
                        fsJiNjANRtsRj.close();
                    } catch (Throwable th2) {
                        th = th2;
                        if (th != null) {
                            throw th;
                        }
                        bv3FS.qLLw0g(ujGBKKw);
                        return false;
                    }
                }
                th = null;
                if (th != null) {
                    throw th;
                }
                bv3FS.qLLw0g(ujGBKKw);
                return false;
            }
        } catch (Throwable th3) {
            if (fsJiNjANRtsRj != null) {
                try {
                    fsJiNjANRtsRj.close();
                } catch (Throwable th4) {
                    ExceptionsKt.addSuppressed(th3, th4);
                }
            }
            th = th3;
            if (th != null) {
                throw th;
            }
            bv3FS.qLLw0g(ujGBKKw);
            return false;
        }
    }
}
