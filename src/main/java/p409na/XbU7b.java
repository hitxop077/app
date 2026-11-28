package p409na;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import p591tb.Gyx10a;
import p591tb.MY3jR;
import p680wa.AAnYcst;
import p709xa.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static final Set aXYSYCVY;
    public static final List dUI84;
    public static final Set eLbhX59K;
    public static final Set eszJ2B0a;
    public static final Set ivfTYNl;
    public static final Set osx7Pl0E;
    public static final List zDWsfFRp;

    static {
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9'));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it2 = listPlus.iterator();
        while (it2.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        eszJ2B0a = CollectionsKt.toSet(arrayList);
        aXYSYCVY = CollectionsKt.toSet(CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9')));
        eLbhX59K = CollectionsKt.toSet(CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'f'), (Iterable) new CharRange('A', 'F')), (Iterable) new CharRange('0', '9')));
        Set of2 = SetsKt.setOf((Object[]) new Character[]{':', '/', '?', '#', '[', ']', '@', '!', Character.valueOf(Typography.dollar), Character.valueOf(Typography.amp), '\'', '(', ')', '*', ',', ';', '=', '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(of2, 10));
        Iterator it3 = of2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        zDWsfFRp = arrayList2;
        ivfTYNl = SetsKt.setOf((Object[]) new Character[]{':', '@', '!', Character.valueOf(Typography.dollar), Character.valueOf(Typography.amp), '\'', '(', ')', '*', '+', ',', ';', '=', '-', '.', '_', '~'});
        osx7Pl0E = SetsKt.plus(aXYSYCVY, (Iterable) SetsKt.setOf((Object[]) new Character[]{'!', '#', Character.valueOf(Typography.dollar), Character.valueOf(Typography.amp), '+', '-', '.', '^', '_', '`', '|', '~'}));
        List listListOf = CollectionsKt.listOf((Object[]) new Character[]{'-', '.', '_', '~'});
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it4 = listListOf.iterator();
        while (it4.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it4.next()).charValue()));
        }
        dUI84 = arrayList3;
    }

    public static final Unit bsO5Vo(boolean z10, StringBuilder sb2, boolean z11, byte b10) {
        if (b10 == 32) {
            if (z10) {
                sb2.append('+');
            } else {
                sb2.append("%20");
            }
        } else if (eszJ2B0a.contains(Byte.valueOf(b10)) || (!z11 && zDWsfFRp.contains(Byte.valueOf(b10)))) {
            sb2.append((char) b10);
        } else {
            sb2.append(mK94T(b10));
        }
        return Unit.INSTANCE;
    }

    public static final boolean c1pvtY(Function1 function1, MY3jR buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        while (p709xa.MY3jR.eszJ2B0a(buffer)) {
            function1.invoke(Byte.valueOf(buffer.readByte()));
        }
        return true;
    }

    public static final String dUI84(String str, int i10, int i11, boolean z10, Charset charset) {
        for (int i12 = i10; i12 < i11; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '%' || (z10 && cCharAt == '+')) {
                return osx7Pl0E(str, i10, i11, i12, z10, charset);
            }
        }
        if (i10 == 0 && i11 == str.length()) {
            return str.toString();
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final char eImdmIyv(int i10) {
        return (char) ((i10 < 0 || i10 >= 10) ? ((char) (i10 + 65)) - '\n' : i10 + 48);
    }

    public static final int ivfTYNl(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        if ('a' > c10 || c10 >= 'g') {
            return -1;
        }
        return c10 - 'W';
    }

    public static final Unit jAM6dcNA(StringBuilder sb2, byte b10) {
        sb2.append(mK94T(b10));
        return Unit.INSTANCE;
    }

    public static final String mK94T(byte b10) {
        return StringsKt.concatToString(new char[]{'%', eImdmIyv((b10 & UByte.MAX_VALUE) >> 4), eImdmIyv(b10 & 15)});
    }

    public static final String mTWLV(String str, boolean z10, boolean z11) {
        int i10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        final StringBuilder sb2 = new StringBuilder();
        Charset charset = Charsets.UTF_8;
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if ((!z10 && cCharAt == '/') || aXYSYCVY.contains(Character.valueOf(cCharAt)) || ivfTYNl.contains(Character.valueOf(cCharAt))) {
                sb2.append(cCharAt);
                i11++;
            } else {
                if (!z11 && cCharAt == '%' && (i10 = i11 + 2) < str.length()) {
                    Set set = eLbhX59K;
                    int i12 = i11 + 1;
                    if (set.contains(Character.valueOf(str.charAt(i12))) && set.contains(Character.valueOf(str.charAt(i10)))) {
                        sb2.append(cCharAt);
                        sb2.append(str.charAt(i12));
                        sb2.append(str.charAt(i10));
                        i11 += 3;
                    }
                }
                int i13 = CharsKt.isSurrogate(cCharAt) ? 2 : 1;
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
                int i14 = i13 + i11;
                sMxPLer(AAnYcst.eLbhX59K(charsetEncoderNewEncoder, str, i11, i14), new Function1() { // from class: na.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return XbU7b.jAM6dcNA(sb2, ((Byte) obj).byteValue());
                    }
                });
                i11 = i14;
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String n84TFkA9(String str, boolean z10, boolean z11, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            charset = Charsets.UTF_8;
        }
        return oyaOvpOs(str, z10, z11, charset);
    }

    public static final String oZ7qYn(String str, int i10, int i11, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return dUI84(str, i10, i11, false, charset);
    }

    public static final String osx7Pl0E(CharSequence charSequence, int i10, int i11, int i12, boolean z10, Charset charset) throws O0DWnU {
        int i13;
        int i14 = i11 - i10;
        if (i14 > 255) {
            i14 /= 3;
        }
        StringBuilder sb2 = new StringBuilder(i14);
        if (i12 > i10) {
            sb2.append(charSequence, i10, i12);
        }
        byte[] bArr = null;
        while (i12 < i11) {
            char cCharAt = charSequence.charAt(i12);
            if (z10 && cCharAt == '+') {
                sb2.append(' ');
            } else if (cCharAt == '%') {
                if (bArr == null) {
                    bArr = new byte[(i11 - i12) / 3];
                }
                byte[] bArr2 = bArr;
                int i15 = 0;
                while (true) {
                    i13 = i15;
                    if (i12 >= i11 || charSequence.charAt(i12) != '%') {
                        break;
                    }
                    int i16 = i12 + 2;
                    if (i16 >= i11) {
                        throw new O0DWnU("Incomplete trailing HEX escape: " + charSequence.subSequence(i12, charSequence.length()).toString() + ", in " + ((Object) charSequence) + " at " + i12);
                    }
                    int i17 = i12 + 1;
                    int iIvfTYNl = ivfTYNl(charSequence.charAt(i17));
                    int iIvfTYNl2 = ivfTYNl(charSequence.charAt(i16));
                    if (iIvfTYNl == -1 || iIvfTYNl2 == -1) {
                        throw new O0DWnU("Wrong HEX escape: %" + charSequence.charAt(i17) + charSequence.charAt(i16) + ", in " + ((Object) charSequence) + ", at " + i12);
                    }
                    i15 = i13 + 1;
                    bArr2[i13] = (byte) ((iIvfTYNl * 16) + iIvfTYNl2);
                    i12 += 3;
                }
                sb2.append(StringsKt.decodeToString$default(bArr2, 0, i13, false, 4, null));
                bArr = bArr2;
            } else {
                sb2.append(cCharAt);
            }
            i12++;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String oyaOvpOs(String str, final boolean z10, final boolean z11, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final StringBuilder sb2 = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
        sMxPLer(AAnYcst.zDWsfFRp(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1() { // from class: na.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.bsO5Vo(z11, sb2, z10, ((Byte) obj).byteValue());
            }
        });
        return sb2.toString();
    }

    public static final String q1ORKN(String str, final boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        final StringBuilder sb2 = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
        sMxPLer(AAnYcst.zDWsfFRp(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1() { // from class: na.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.uYRSwDm(sb2, z10, ((Byte) obj).byteValue());
            }
        });
        return sb2.toString();
    }

    public static /* synthetic */ String qLLw0g(String str, int i10, int i11, boolean z10, Charset charset, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        return zPJpxWz(str, i10, i11, z10, charset);
    }

    public static /* synthetic */ String rJCQt16(String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return mTWLV(str, z10, z11);
    }

    public static /* synthetic */ String rjljd6i(String str, int i10, int i11, Charset charset, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            charset = Charsets.UTF_8;
        }
        return oZ7qYn(str, i10, i11, charset);
    }

    public static final String rtsRj(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return rJCQt16(str, true, false, 2, null);
    }

    public static final void sMxPLer(Gyx10a gyx10a, final Function1 function1) {
        N1vNRFSd.eLbhX59K(gyx10a, new Function1() { // from class: na.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.c1pvtY(function1, (MY3jR) obj));
            }
        });
    }

    public static /* synthetic */ String uTIfLNK0(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return q1ORKN(str, z10);
    }

    public static final Unit uYRSwDm(StringBuilder sb2, boolean z10, byte b10) {
        if (eszJ2B0a.contains(Byte.valueOf(b10)) || dUI84.contains(Byte.valueOf(b10))) {
            sb2.append((char) b10);
        } else if (z10 && b10 == 32) {
            sb2.append('+');
        } else {
            sb2.append(mK94T(b10));
        }
        return Unit.INSTANCE;
    }

    public static final String yxejkub(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return q1ORKN(str, true);
    }

    public static final String zPJpxWz(String str, int i10, int i11, boolean z10, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return dUI84(str, i10, i11, z10, charset);
    }
}
