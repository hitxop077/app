package p090cr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p119dr.AAnYcst;
import p119dr.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GU39Hcg implements Serializable, Comparable {
    public static final MY3jR Companion = new MY3jR(null);
    public static final GU39Hcg EMPTY = new GU39Hcg(new byte[0]);
    private static final long serialVersionUID = 1;
    private final byte[] data;
    private transient int hashCode;
    private transient String utf8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GU39Hcg oZ7qYn(MY3jR mY3jR, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = AAnYcst.eLbhX59K();
            }
            return mY3jR.dUI84(bArr, i10, i11);
        }

        public final GU39Hcg aXYSYCVY(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((RFQ3AA8.aXYSYCVY(str.charAt(i11)) << 4) + RFQ3AA8.aXYSYCVY(str.charAt(i11 + 1)));
            }
            return new GU39Hcg(bArr);
        }

        public final GU39Hcg dUI84(byte[] bArr, int i10, int i11) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int iOsx7Pl0E = AAnYcst.osx7Pl0E(bArr, i11);
            AAnYcst.aXYSYCVY(bArr.length, i10, iOsx7Pl0E);
            return new GU39Hcg(ArraysKt.copyOfRange(bArr, i10, iOsx7Pl0E + i10));
        }

        public final GU39Hcg eLbhX59K(String str, Charset charset) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new GU39Hcg(bytes);
        }

        public final GU39Hcg eszJ2B0a(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bArrEszJ2B0a = p090cr.MY3jR.eszJ2B0a(str);
            if (bArrEszJ2B0a != null) {
                return new GU39Hcg(bArrEszJ2B0a);
            }
            return null;
        }

        public final GU39Hcg ivfTYNl(ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new GU39Hcg(bArr);
        }

        public final GU39Hcg osx7Pl0E(byte... data) {
            Intrinsics.checkNotNullParameter(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return new GU39Hcg(bArrCopyOf);
        }

        public final GU39Hcg rjljd6i(InputStream inputStream, int i10) throws IOException {
            Intrinsics.checkNotNullParameter(inputStream, "<this>");
            if (i10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i10).toString());
            }
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStream.read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    throw new EOFException();
                }
                i11 += i12;
            }
            return new GU39Hcg(bArr);
        }

        public final GU39Hcg zDWsfFRp(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            GU39Hcg gU39Hcg = new GU39Hcg(AL02fFI.eszJ2B0a(str));
            gU39Hcg.setUtf8$okio(str);
            return gU39Hcg;
        }

        public MY3jR() {
        }
    }

    public GU39Hcg(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public static /* synthetic */ void copyInto$default(GU39Hcg gU39Hcg, int i10, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        gU39Hcg.copyInto(i10, bArr, i11, i12);
    }

    @JvmStatic
    public static final GU39Hcg decodeBase64(String str) {
        return Companion.eszJ2B0a(str);
    }

    @JvmStatic
    public static final GU39Hcg decodeHex(String str) {
        return Companion.aXYSYCVY(str);
    }

    @JvmStatic
    public static final GU39Hcg encodeString(String str, Charset charset) {
        return Companion.eLbhX59K(str, charset);
    }

    @JvmStatic
    public static final GU39Hcg encodeUtf8(String str) {
        return Companion.zDWsfFRp(str);
    }

    public static /* synthetic */ int indexOf$default(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return gU39Hcg.indexOf(gU39Hcg2, i10);
    }

    public static /* synthetic */ int lastIndexOf$default(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = AAnYcst.eLbhX59K();
        }
        return gU39Hcg.lastIndexOf(gU39Hcg2, i10);
    }

    @JvmStatic
    public static final GU39Hcg of(ByteBuffer byteBuffer) {
        return Companion.ivfTYNl(byteBuffer);
    }

    @JvmStatic
    public static final GU39Hcg read(InputStream inputStream, int i10) throws IOException {
        return Companion.rjljd6i(inputStream, i10);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        GU39Hcg gU39HcgRjljd6i = Companion.rjljd6i(objectInputStream, objectInputStream.readInt());
        Field declaredField = GU39Hcg.class.getDeclaredField("data");
        declaredField.setAccessible(true);
        declaredField.set(this, gU39HcgRjljd6i.data);
    }

    public static /* synthetic */ GU39Hcg substring$default(GU39Hcg gU39Hcg, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = AAnYcst.eLbhX59K();
        }
        return gU39Hcg.substring(i10, i11);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}))
    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m419deprecated_getByte(int i10) {
        return getByte(i10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m420deprecated_size() {
        return size();
    }

    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    public String base64() {
        return p090cr.MY3jR.eLbhX59K(getData$okio(), null, 1, null);
    }

    public String base64Url() {
        return p090cr.MY3jR.aXYSYCVY(getData$okio(), p090cr.MY3jR.zDWsfFRp());
    }

    public void copyInto(int i10, byte[] target, int i11, int i12) {
        Intrinsics.checkNotNullParameter(target, "target");
        ArraysKt.copyInto(getData$okio(), target, i11, i10, i12 + i10);
    }

    public GU39Hcg digest$okio(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, size());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new GU39Hcg(bArrDigest);
    }

    public final boolean endsWith(GU39Hcg suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return rangeEquals(size() - suffix.size(), suffix, 0, suffix.size());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (gU39Hcg.size() == getData$okio().length && gU39Hcg.rangeEquals(0, getData$okio(), 0, getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte getByte(int i10) {
        return internalGet$okio(i10);
    }

    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.hashCode;
    }

    public int getSize$okio() {
        return getData$okio().length;
    }

    public final String getUtf8$okio() {
        return this.utf8;
    }

    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(getData$okio());
        setHashCode$okio(iHashCode);
        return iHashCode;
    }

    public String hex() {
        char[] cArr = new char[getData$okio().length * 2];
        int i10 = 0;
        for (byte b10 : getData$okio()) {
            int i11 = i10 + 1;
            cArr[i10] = AAnYcst.zDWsfFRp()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = AAnYcst.zDWsfFRp()[b10 & 15];
        }
        return StringsKt.concatToString(cArr);
    }

    public GU39Hcg hmac$okio(String algorithm, GU39Hcg key) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            byte[] bArrDoFinal = mac.doFinal(this.data);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new GU39Hcg(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public GU39Hcg hmacSha1(GU39Hcg key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return hmac$okio("HmacSHA1", key);
    }

    public GU39Hcg hmacSha256(GU39Hcg key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return hmac$okio("HmacSHA256", key);
    }

    public GU39Hcg hmacSha512(GU39Hcg key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return hmac$okio("HmacSHA512", key);
    }

    public final int indexOf(GU39Hcg other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return indexOf$default(this, other, 0, 2, (Object) null);
    }

    public byte[] internalArray$okio() {
        return getData$okio();
    }

    public byte internalGet$okio(int i10) {
        return getData$okio()[i10];
    }

    public final int lastIndexOf(GU39Hcg other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return lastIndexOf$default(this, other, 0, 2, (Object) null);
    }

    public final GU39Hcg md5() {
        return digest$okio("MD5");
    }

    public boolean rangeEquals(int i10, GU39Hcg other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.rangeEquals(i11, getData$okio(), i10, i12);
    }

    public final void setHashCode$okio(int i10) {
        this.hashCode = i10;
    }

    public final void setUtf8$okio(String str) {
        this.utf8 = str;
    }

    public final GU39Hcg sha1() {
        return digest$okio("SHA-1");
    }

    public final GU39Hcg sha256() {
        return digest$okio("SHA-256");
    }

    public final GU39Hcg sha512() {
        return digest$okio("SHA-512");
    }

    public final int size() {
        return getSize$okio();
    }

    public final boolean startsWith(GU39Hcg prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.size());
    }

    public String string(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(this.data, charset);
    }

    public final GU39Hcg substring() {
        return substring$default(this, 0, 0, 3, null);
    }

    public GU39Hcg toAsciiLowercase() {
        for (int i10 = 0; i10 < getData$okio().length; i10++) {
            byte b10 = getData$okio()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] data$okio = getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new GU39Hcg(bArrCopyOf);
            }
        }
        return this;
    }

    public GU39Hcg toAsciiUppercase() {
        for (int i10 = 0; i10 < getData$okio().length; i10++) {
            byte b10 = getData$okio()[i10];
            if (b10 >= 97 && b10 <= 122) {
                byte[] data$okio = getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 - 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 97 && b11 <= 122) {
                        bArrCopyOf[i11] = (byte) (b11 - 32);
                    }
                }
                return new GU39Hcg(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] toByteArray() {
        byte[] data$okio = getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public String toString() {
        if (getData$okio().length == 0) {
            return "[size=0]";
        }
        int iAXYSYCVY = AAnYcst.aXYSYCVY(getData$okio(), 64);
        if (iAXYSYCVY != -1) {
            String strUtf8 = utf8();
            String strSubstring = strUtf8.substring(0, iAXYSYCVY);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strSubstring, "\\", "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null);
            if (iAXYSYCVY >= strUtf8.length()) {
                return "[text=" + strReplace$default + ']';
            }
            return "[size=" + getData$okio().length + " text=" + strReplace$default + "…]";
        }
        if (getData$okio().length <= 64) {
            return "[hex=" + hex() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(getData$okio().length);
        sb2.append(" hex=");
        int iIvfTYNl = AAnYcst.ivfTYNl(this, 64);
        if (iIvfTYNl <= getData$okio().length) {
            if (iIvfTYNl < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb2.append((iIvfTYNl == getData$okio().length ? this : new GU39Hcg(ArraysKt.copyOfRange(getData$okio(), 0, iIvfTYNl))).hex());
            sb2.append("…]");
            return sb2.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
    }

    public String utf8() {
        String utf8$okio = getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String strELbhX59K = AL02fFI.eLbhX59K(internalArray$okio());
        setUtf8$okio(strELbhX59K);
        return strELbhX59K;
    }

    public void write(OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        out.write(this.data);
    }

    public void write$okio(N1vNRFSd buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        AAnYcst.eLbhX59K(this, buffer, i10, i11);
    }

    public static /* synthetic */ int indexOf$default(GU39Hcg gU39Hcg, byte[] bArr, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return gU39Hcg.indexOf(bArr, i10);
    }

    @JvmStatic
    public static final GU39Hcg of(byte... bArr) {
        return Companion.osx7Pl0E(bArr);
    }

    @Override // java.lang.Comparable
    public int compareTo(GU39Hcg other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int size = size();
        int size2 = other.size();
        int iMin = Math.min(size, size2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = getByte(i10) & UByte.MAX_VALUE;
            int i12 = other.getByte(i10) & UByte.MAX_VALUE;
            if (i11 != i12) {
                return i11 < i12 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public final boolean endsWith(byte[] suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return rangeEquals(size() - suffix.length, suffix, 0, suffix.length);
    }

    public final int indexOf(byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return indexOf$default(this, other, 0, 2, (Object) null);
    }

    public final int lastIndexOf(byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return lastIndexOf$default(this, other, 0, 2, (Object) null);
    }

    public boolean rangeEquals(int i10, byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        return i10 >= 0 && i10 <= getData$okio().length - i12 && i11 >= 0 && i11 <= other.length - i12 && AAnYcst.eszJ2B0a(getData$okio(), i10, other, i11, i12);
    }

    public final boolean startsWith(byte[] prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.length);
    }

    public final GU39Hcg substring(int i10) {
        return substring$default(this, i10, 0, 2, null);
    }

    public static /* synthetic */ int lastIndexOf$default(GU39Hcg gU39Hcg, byte[] bArr, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = AAnYcst.eLbhX59K();
        }
        return gU39Hcg.lastIndexOf(bArr, i10);
    }

    @JvmStatic
    public static final GU39Hcg of(byte[] bArr, int i10, int i11) {
        return Companion.dUI84(bArr, i10, i11);
    }

    public final int indexOf(GU39Hcg other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        return indexOf(other.internalArray$okio(), i10);
    }

    public final int lastIndexOf(GU39Hcg other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        return lastIndexOf(other.internalArray$okio(), i10);
    }

    public GU39Hcg substring(int i10, int i11) {
        int iIvfTYNl = AAnYcst.ivfTYNl(this, i11);
        if (i10 >= 0) {
            if (iIvfTYNl <= getData$okio().length) {
                if (iIvfTYNl - i10 >= 0) {
                    return (i10 == 0 && iIvfTYNl == getData$okio().length) ? this : new GU39Hcg(ArraysKt.copyOfRange(getData$okio(), i10, iIvfTYNl));
                }
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public int indexOf(byte[] other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        int length = getData$okio().length - other.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!AAnYcst.eszJ2B0a(getData$okio(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public int lastIndexOf(byte[] other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int iMin = Math.min(AAnYcst.ivfTYNl(this, i10), getData$okio().length - other.length); -1 < iMin; iMin--) {
            if (AAnYcst.eszJ2B0a(getData$okio(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }
}
