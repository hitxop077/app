package p090cr;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import p119dr.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class BgOcqi extends GU39Hcg {
    private final transient int[] directory;
    private final transient byte[][] segments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgOcqi(byte[][] segments, int[] directory) {
        super(GU39Hcg.EMPTY.getData$okio());
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final GU39Hcg toByteString() {
        return new GU39Hcg(toByteArray());
    }

    private final Object writeReplace() {
        GU39Hcg byteString = toByteString();
        Intrinsics.checkNotNull(byteString, "null cannot be cast to non-null type java.lang.Object");
        return byteString;
    }

    @Override // p090cr.GU39Hcg
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // p090cr.GU39Hcg
    public String base64() {
        return toByteString().base64();
    }

    @Override // p090cr.GU39Hcg
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // p090cr.GU39Hcg
    public void copyInto(int i10, byte[] target, int i11, int i12) {
        Intrinsics.checkNotNullParameter(target, "target");
        long j10 = i12;
        AAnYcst.aXYSYCVY(size(), i10, j10);
        AAnYcst.aXYSYCVY(target.length, i11, j10);
        int i13 = i12 + i10;
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, i10);
        while (i10 < i13) {
            int i14 = iAXYSYCVY == 0 ? 0 : getDirectory$okio()[iAXYSYCVY - 1];
            int i15 = getDirectory$okio()[iAXYSYCVY] - i14;
            int i16 = getDirectory$okio()[getSegments$okio().length + iAXYSYCVY];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = i16 + (i10 - i14);
            ArraysKt.copyInto(getSegments$okio()[iAXYSYCVY], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iAXYSYCVY++;
        }
    }

    @Override // p090cr.GU39Hcg
    public GU39Hcg digest$okio(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = getDirectory$okio()[length + i10];
            int i13 = getDirectory$okio()[i10];
            messageDigest.update(getSegments$okio()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new GU39Hcg(bArrDigest);
    }

    @Override // p090cr.GU39Hcg
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (gU39Hcg.size() == size() && rangeEquals(0, gU39Hcg, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public final int[] getDirectory$okio() {
        return this.directory;
    }

    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    @Override // p090cr.GU39Hcg
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // p090cr.GU39Hcg
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory$okio()[length + i10];
            int i14 = getDirectory$okio()[i10];
            byte[] bArr = getSegments$okio()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        setHashCode$okio(i11);
        return i11;
    }

    @Override // p090cr.GU39Hcg
    public String hex() {
        return toByteString().hex();
    }

    @Override // p090cr.GU39Hcg
    public GU39Hcg hmac$okio(String algorithm, GU39Hcg key) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            int length = getSegments$okio().length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = getDirectory$okio()[length + i10];
                int i13 = getDirectory$okio()[i10];
                mac.update(getSegments$okio()[i10], i12, i13 - i11);
                i10++;
                i11 = i13;
            }
            byte[] bArrDoFinal = mac.doFinal();
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new GU39Hcg(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // p090cr.GU39Hcg
    public int indexOf(byte[] other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toByteString().indexOf(other, i10);
    }

    @Override // p090cr.GU39Hcg
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // p090cr.GU39Hcg
    public byte internalGet$okio(int i10) {
        AAnYcst.aXYSYCVY(getDirectory$okio()[getSegments$okio().length - 1], i10, 1L);
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, i10);
        return getSegments$okio()[iAXYSYCVY][(i10 - (iAXYSYCVY == 0 ? 0 : getDirectory$okio()[iAXYSYCVY - 1])) + getDirectory$okio()[getSegments$okio().length + iAXYSYCVY]];
    }

    @Override // p090cr.GU39Hcg
    public int lastIndexOf(byte[] other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toByteString().lastIndexOf(other, i10);
    }

    @Override // p090cr.GU39Hcg
    public boolean rangeEquals(int i10, GU39Hcg other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > size() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, i10);
        while (i10 < i13) {
            int i14 = iAXYSYCVY == 0 ? 0 : getDirectory$okio()[iAXYSYCVY - 1];
            int i15 = getDirectory$okio()[iAXYSYCVY] - i14;
            int i16 = getDirectory$okio()[getSegments$okio().length + iAXYSYCVY];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.rangeEquals(i11, getSegments$okio()[iAXYSYCVY], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iAXYSYCVY++;
        }
        return true;
    }

    @Override // p090cr.GU39Hcg
    public String string(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // p090cr.GU39Hcg
    public GU39Hcg substring(int i10, int i11) {
        int iIvfTYNl = AAnYcst.ivfTYNl(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i10 + " < 0").toString());
        }
        if (iIvfTYNl > size()) {
            throw new IllegalArgumentException(("endIndex=" + iIvfTYNl + " > length(" + size() + ')').toString());
        }
        int i12 = iIvfTYNl - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iIvfTYNl + " < beginIndex=" + i10).toString());
        }
        if (i10 == 0 && iIvfTYNl == size()) {
            return this;
        }
        if (i10 == iIvfTYNl) {
            return GU39Hcg.EMPTY;
        }
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, i10);
        int iAXYSYCVY2 = W7Cnq5.aXYSYCVY(this, iIvfTYNl - 1);
        byte[][] bArr = (byte[][]) ArraysKt.copyOfRange(getSegments$okio(), iAXYSYCVY, iAXYSYCVY2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iAXYSYCVY <= iAXYSYCVY2) {
            int i13 = iAXYSYCVY;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(getDirectory$okio()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i13];
                if (i13 == iAXYSYCVY2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iAXYSYCVY != 0 ? getDirectory$okio()[iAXYSYCVY - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i10 - i16);
        return new BgOcqi(bArr, iArr);
    }

    @Override // p090cr.GU39Hcg
    public GU39Hcg toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // p090cr.GU39Hcg
    public GU39Hcg toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // p090cr.GU39Hcg
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory$okio()[length + i10];
            int i14 = getDirectory$okio()[i10];
            int i15 = i14 - i11;
            ArraysKt.copyInto(getSegments$okio()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // p090cr.GU39Hcg
    public String toString() {
        return toByteString().toString();
    }

    @Override // p090cr.GU39Hcg
    public void write(OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        int length = getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = getDirectory$okio()[length + i10];
            int i13 = getDirectory$okio()[i10];
            out.write(getSegments$okio()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
    }

    @Override // p090cr.GU39Hcg
    public void write$okio(N1vNRFSd buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i12 = i10 + i11;
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, i10);
        while (i10 < i12) {
            int i13 = iAXYSYCVY == 0 ? 0 : getDirectory$okio()[iAXYSYCVY - 1];
            int i14 = getDirectory$okio()[iAXYSYCVY] - i13;
            int i15 = getDirectory$okio()[getSegments$okio().length + iAXYSYCVY];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            YcaGN ycaGN = new YcaGN(getSegments$okio()[iAXYSYCVY], i16, i16 + iMin, true, false);
            YcaGN ycaGN2 = buffer.njNibPNp;
            if (ycaGN2 == null) {
                ycaGN.dUI84 = ycaGN;
                ycaGN.osx7Pl0E = ycaGN;
                buffer.njNibPNp = ycaGN;
            } else {
                Intrinsics.checkNotNull(ycaGN2);
                YcaGN ycaGN3 = ycaGN2.dUI84;
                Intrinsics.checkNotNull(ycaGN3);
                ycaGN3.eLbhX59K(ycaGN);
            }
            i10 += iMin;
            iAXYSYCVY++;
        }
        buffer.z3luKc(buffer.size() + ((long) i11));
    }

    @Override // p090cr.GU39Hcg
    public boolean rangeEquals(int i10, byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > size() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, i10);
        while (i10 < i13) {
            int i14 = iAXYSYCVY == 0 ? 0 : getDirectory$okio()[iAXYSYCVY - 1];
            int i15 = getDirectory$okio()[iAXYSYCVY] - i14;
            int i16 = getDirectory$okio()[getSegments$okio().length + iAXYSYCVY];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!AAnYcst.eszJ2B0a(getSegments$okio()[iAXYSYCVY], i16 + (i10 - i14), other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iAXYSYCVY++;
        }
        return true;
    }
}
