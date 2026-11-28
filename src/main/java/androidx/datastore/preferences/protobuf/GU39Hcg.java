package androidx.datastore.preferences.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg implements Iterable, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final GU39Hcg EMPTY = new JQAVH(RkdvoZ.zDWsfFRp);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<GU39Hcg> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final XbU7b byteArrayCopier;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            W7Cnq5 it2 = gU39Hcg.iterator();
            W7Cnq5 it3 = gU39Hcg2.iterator();
            while (it2.hasNext() && it3.hasNext()) {
                int iCompareTo = Integer.valueOf(GU39Hcg.toInt(it2.nextByte())).compareTo(Integer.valueOf(GU39Hcg.toInt(it3.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(gU39Hcg.size()).compareTo(Integer.valueOf(gU39Hcg2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C0594GU39Hcg {
        public final byte[] aXYSYCVY;
        public final androidx.datastore.preferences.protobuf.Lx1jI eszJ2B0a;

        public /* synthetic */ C0594GU39Hcg(int i10, MY3jR mY3jR) {
            this(i10);
        }

        public C0594GU39Hcg(int i10) {
            byte[] bArr = new byte[i10];
            this.aXYSYCVY = bArr;
            this.eszJ2B0a = androidx.datastore.preferences.protobuf.Lx1jI.akPTh9t(bArr);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class HicDZW extends GU39Hcg {
        private static final long serialVersionUID = 1;

        public /* synthetic */ HicDZW(MY3jR mY3jR) {
            this();
        }

        public abstract boolean equalsRange(GU39Hcg gU39Hcg, int i10, int i11);

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final int getTreeDepth() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final boolean isBalanced() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void writeToReverse(androidx.datastore.preferences.protobuf.W7Cnq5 w7Cnq5) throws IOException {
            writeTo(w7Cnq5);
        }

        private HicDZW() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends HicDZW {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        public JQAVH(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.bytes = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public byte byteAt(int i10) {
            return this.bytes[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final void copyTo(ByteBuffer byteBuffer) {
            byteBuffer.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GU39Hcg) || size() != ((GU39Hcg) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return obj.equals(this);
            }
            JQAVH jqavh = (JQAVH) obj;
            int iPeekCachedHashCode = peekCachedHashCode();
            int iPeekCachedHashCode2 = jqavh.peekCachedHashCode();
            if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
                return equalsRange(jqavh, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.HicDZW
        public final boolean equalsRange(GU39Hcg gU39Hcg, int i10, int i11) {
            if (i11 > gU39Hcg.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > gU39Hcg.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + gU39Hcg.size());
            }
            if (!(gU39Hcg instanceof JQAVH)) {
                return gU39Hcg.substring(i10, i12).equals(substring(0, i11));
            }
            JQAVH jqavh = (JQAVH) gU39Hcg;
            byte[] bArr = this.bytes;
            byte[] bArr2 = jqavh.bytes;
            int offsetIntoBytes = getOffsetIntoBytes() + i11;
            int offsetIntoBytes2 = getOffsetIntoBytes();
            int offsetIntoBytes3 = jqavh.getOffsetIntoBytes() + i10;
            while (offsetIntoBytes2 < offsetIntoBytes) {
                if (bArr[offsetIntoBytes2] != bArr2[offsetIntoBytes3]) {
                    return false;
                }
                offsetIntoBytes2++;
                offsetIntoBytes3++;
            }
            return true;
        }

        public int getOffsetIntoBytes() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public byte internalByteAt(int i10) {
            return this.bytes[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final boolean isValidUtf8() {
            int offsetIntoBytes = getOffsetIntoBytes();
            return FjjWA4N.rtsRj(this.bytes, offsetIntoBytes, size() + offsetIntoBytes);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final androidx.datastore.preferences.protobuf.HicDZW newCodedInput() {
            return androidx.datastore.preferences.protobuf.HicDZW.uTIfLNK0(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final int partialHash(int i10, int i11, int i12) {
            return RkdvoZ.dUI84(i10, this.bytes, getOffsetIntoBytes() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final int partialIsValidUtf8(int i10, int i11, int i12) {
            int offsetIntoBytes = getOffsetIntoBytes() + i11;
            return FjjWA4N.n84TFkA9(i10, this.bytes, offsetIntoBytes, i12 + offsetIntoBytes);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public int size() {
            return this.bytes.length;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final GU39Hcg substring(int i10, int i11) {
            int iCheckRange = GU39Hcg.checkRange(i10, i11, size());
            return iCheckRange == 0 ? GU39Hcg.EMPTY : new N1vNRFSd(this.bytes, getOffsetIntoBytes() + i10, iCheckRange);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final String toStringInternal(Charset charset) {
            return new String(this.bytes, getOffsetIntoBytes(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
            outputStream.write(this.bytes, getOffsetIntoBytes() + i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public final void writeTo(androidx.datastore.preferences.protobuf.W7Cnq5 w7Cnq5) throws IOException {
            w7Cnq5.aXYSYCVY(this.bytes, getOffsetIntoBytes(), size());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class LNd998w implements XbU7b {
        public LNd998w() {
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.XbU7b
        public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        public /* synthetic */ LNd998w(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Lx1jI extends HicDZW {
        private final ByteBuffer buffer;

        public Lx1jI(ByteBuffer byteBuffer) {
            super(null);
            RkdvoZ.aXYSYCVY(byteBuffer, "buffer");
            this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        private ByteBuffer slice(int i10, int i11) {
            if (i10 < this.buffer.position() || i11 > this.buffer.limit() || i10 > i11) {
                throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            ByteBuffer byteBufferSlice = this.buffer.slice();
            AliKj1I.eLbhX59K(byteBufferSlice, i10 - this.buffer.position());
            AliKj1I.eszJ2B0a(byteBufferSlice, i11 - this.buffer.position());
            return byteBufferSlice;
        }

        private Object writeReplace() {
            return GU39Hcg.copyFrom(this.buffer.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public ByteBuffer asReadOnlyByteBuffer() {
            return this.buffer.asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public byte byteAt(int i10) {
            try {
                return this.buffer.get(i10);
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw e10;
            } catch (IndexOutOfBoundsException e11) {
                throw new ArrayIndexOutOfBoundsException(e11.getMessage());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void copyTo(ByteBuffer byteBuffer) {
            byteBuffer.put(this.buffer.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            ByteBuffer byteBufferSlice = this.buffer.slice();
            AliKj1I.eLbhX59K(byteBufferSlice, i10);
            byteBufferSlice.get(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (size() != gU39Hcg.size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (obj instanceof Lx1jI) {
                return this.buffer.equals(((Lx1jI) obj).buffer);
            }
            return obj instanceof IJQvNt ? obj.equals(this) : this.buffer.equals(gU39Hcg.asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.HicDZW
        public boolean equalsRange(GU39Hcg gU39Hcg, int i10, int i11) {
            return substring(0, i11).equals(gU39Hcg.substring(i10, i11 + i10));
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public byte internalByteAt(int i10) {
            return byteAt(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public boolean isValidUtf8() {
            return FjjWA4N.jAM6dcNA(this.buffer);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public androidx.datastore.preferences.protobuf.HicDZW newCodedInput() {
            return androidx.datastore.preferences.protobuf.HicDZW.zPJpxWz(this.buffer, true);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public InputStream newInput() {
            return new MY3jR();
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public int partialHash(int i10, int i11, int i12) {
            for (int i13 = i11; i13 < i11 + i12; i13++) {
                i10 = (i10 * 31) + this.buffer.get(i13);
            }
            return i10;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public int partialIsValidUtf8(int i10, int i11, int i12) {
            return FjjWA4N.oyaOvpOs(i10, this.buffer, i11, i12 + i11);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public int size() {
            return this.buffer.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public GU39Hcg substring(int i10, int i11) {
            try {
                return new Lx1jI(slice(i10, i11));
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw e10;
            } catch (IndexOutOfBoundsException e11) {
                throw new ArrayIndexOutOfBoundsException(e11.getMessage());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public String toStringInternal(Charset charset) {
            byte[] byteArray;
            int length;
            int iArrayOffset;
            if (this.buffer.hasArray()) {
                byteArray = this.buffer.array();
                iArrayOffset = this.buffer.arrayOffset() + this.buffer.position();
                length = this.buffer.remaining();
            } else {
                byteArray = toByteArray();
                length = byteArray.length;
                iArrayOffset = 0;
            }
            return new String(byteArray, iArrayOffset, length, charset);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
            if (!this.buffer.hasArray()) {
                androidx.datastore.preferences.protobuf.XbU7b.dUI84(slice(i10, i11 + i10), outputStream);
            } else {
                outputStream.write(this.buffer.array(), this.buffer.arrayOffset() + this.buffer.position() + i10, i11);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends InputStream {
            public final ByteBuffer njNibPNp;

            public MY3jR() {
                this.njNibPNp = Lx1jI.this.buffer.slice();
            }

            @Override // java.io.InputStream
            public int available() {
                return this.njNibPNp.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int i10) {
                AliKj1I.aXYSYCVY(this.njNibPNp);
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public int read() {
                if (this.njNibPNp.hasRemaining()) {
                    return this.njNibPNp.get() & UByte.MAX_VALUE;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public void reset() throws IOException {
                try {
                    AliKj1I.zDWsfFRp(this.njNibPNp);
                } catch (InvalidMarkException e10) {
                    throw new IOException(e10);
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) {
                if (!this.njNibPNp.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i11, this.njNibPNp.remaining());
                this.njNibPNp.get(bArr, i10, iMin);
                return iMin;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg
        public void writeTo(androidx.datastore.preferences.protobuf.W7Cnq5 w7Cnq5) throws IOException {
            w7Cnq5.eszJ2B0a(this.buffer.slice());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR extends RFQ3AA8 {
        public int njNibPNp = 0;
        public final int vo5p9AUA;

        public MY3jR() {
            this.vo5p9AUA = GU39Hcg.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < this.vo5p9AUA;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.W7Cnq5
        public byte nextByte() {
            int i10 = this.njNibPNp;
            if (i10 >= this.vo5p9AUA) {
                throw new NoSuchElementException();
            }
            this.njNibPNp = i10 + 1;
            return GU39Hcg.this.internalByteAt(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd extends JQAVH {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        public N1vNRFSd(byte[] bArr, int i10, int i11) {
            super(bArr);
            GU39Hcg.checkRange(i10, i10 + i11, bArr.length);
            this.bytesOffset = i10;
            this.bytesLength = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.JQAVH, androidx.datastore.preferences.protobuf.GU39Hcg
        public byte byteAt(int i10) {
            GU39Hcg.checkIndex(i10, size());
            return this.bytes[this.bytesOffset + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.JQAVH, androidx.datastore.preferences.protobuf.GU39Hcg
        public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, getOffsetIntoBytes() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.JQAVH
        public int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.JQAVH, androidx.datastore.preferences.protobuf.GU39Hcg
        public byte internalByteAt(int i10) {
            return this.bytes[this.bytesOffset + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.JQAVH, androidx.datastore.preferences.protobuf.GU39Hcg
        public int size() {
            return this.bytesLength;
        }

        public Object writeReplace() {
            return GU39Hcg.wrap(toByteArray());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class RFQ3AA8 implements W7Cnq5 {
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements XbU7b {
        public VVpVRy() {
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.XbU7b
        public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        public /* synthetic */ VVpVRy(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface W7Cnq5 extends Iterator {
        byte nextByte();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        byte[] eszJ2B0a(byte[] bArr, int i10, int i11);
    }

    static {
        MY3jR mY3jR = null;
        byteArrayCopier = androidx.datastore.preferences.protobuf.LNd998w.eLbhX59K() ? new VVpVRy(mY3jR) : new LNd998w(mY3jR);
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new AAnYcst();
    }

    private static GU39Hcg balancedConcat(Iterator<GU39Hcg> it2, int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
        }
        if (i10 == 1) {
            return it2.next();
        }
        int i11 = i10 >>> 1;
        return balancedConcat(it2, i11).concat(balancedConcat(it2, i10 - i11));
    }

    public static void checkIndex(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    public static int checkRange(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static GU39Hcg copyFrom(byte[] bArr, int i10, int i11) {
        checkRange(i10, i10 + i11, bArr.length);
        return new JQAVH(byteArrayCopier.eszJ2B0a(bArr, i10, i11));
    }

    public static GU39Hcg copyFromUtf8(String str) {
        return new JQAVH(str.getBytes(RkdvoZ.aXYSYCVY));
    }

    public static final GU39Hcg empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String str, int i10) {
        int iHexDigit = hexDigit(str.charAt(i10));
        if (iHexDigit != -1) {
            return iHexDigit;
        }
        throw new NumberFormatException("Invalid hexString " + str + " must only contain [0-9a-fA-F] but contained " + str.charAt(i10) + " at index " + i10);
    }

    public static GU39Hcg fromHex(String str) {
        if (str.length() % 2 != 0) {
            throw new NumberFormatException("Invalid hexString " + str + " of length " + str.length() + " must be even.");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (extractHexDigit(str, i11 + 1) | (extractHexDigit(str, i11) << 4));
        }
        return new JQAVH(bArr);
    }

    private static int hexDigit(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'A' && c10 <= 'F') {
            return c10 - '7';
        }
        if (c10 < 'a' || c10 > 'f') {
            return -1;
        }
        return c10 - 'W';
    }

    public static C0594GU39Hcg newCodedBuilder(int i10) {
        return new C0594GU39Hcg(i10, null);
    }

    public static Bv3FS newOutput(int i10) {
        return new Bv3FS(i10);
    }

    public static GU39Hcg nioByteString(ByteBuffer byteBuffer) {
        return new Lx1jI(byteBuffer);
    }

    private static GU39Hcg readChunk(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                break;
            }
            i11 += i12;
        }
        if (i11 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i11);
    }

    public static GU39Hcg readFrom(InputStream inputStream) throws IOException {
        return readFrom(inputStream, MIN_READ_FROM_CHUNK_SIZE, 8192);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte b10) {
        return b10 & UByte.MAX_VALUE;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return ROakya.eszJ2B0a(this);
        }
        return ROakya.eszJ2B0a(substring(0, 47)) + p497q7.SFMiYa.ELLIPSIZE;
    }

    public static Comparator<GU39Hcg> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public static GU39Hcg wrap(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new Lx1jI(byteBuffer);
        }
        return wrap(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i10);

    public final GU39Hcg concat(GU39Hcg gU39Hcg) {
        if (IntCompanionObject.MAX_VALUE - size() >= gU39Hcg.size()) {
            return IJQvNt.concatenate(this, gU39Hcg);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + ku.XbU7b.ANY_NON_NULL_MARKER + gU39Hcg.size());
    }

    public abstract void copyTo(ByteBuffer byteBuffer);

    public void copyTo(byte[] bArr, int i10) {
        copyTo(bArr, 0, i10, size());
    }

    public abstract void copyToInternal(byte[] bArr, int i10, int i11, int i12);

    public final boolean endsWith(GU39Hcg gU39Hcg) {
        return size() >= gU39Hcg.size() && substring(size() - gU39Hcg.size()).equals(gU39Hcg);
    }

    public abstract boolean equals(Object obj);

    public abstract int getTreeDepth();

    public final int hashCode() {
        int iPartialHash = this.hash;
        if (iPartialHash == 0) {
            int size = size();
            iPartialHash = partialHash(size, 0, size);
            if (iPartialHash == 0) {
                iPartialHash = 1;
            }
            this.hash = iPartialHash;
        }
        return iPartialHash;
    }

    public abstract byte internalByteAt(int i10);

    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public abstract androidx.datastore.preferences.protobuf.HicDZW newCodedInput();

    public abstract InputStream newInput();

    public abstract int partialHash(int i10, int i11, int i12);

    public abstract int partialIsValidUtf8(int i10, int i11, int i12);

    public final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(GU39Hcg gU39Hcg) {
        return size() >= gU39Hcg.size() && substring(0, gU39Hcg.size()).equals(gU39Hcg);
    }

    public final GU39Hcg substring(int i10) {
        return substring(i10, size());
    }

    public abstract GU39Hcg substring(int i10, int i11);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return RkdvoZ.zDWsfFRp;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString(String str) throws UnsupportedEncodingException {
        try {
            return toString(Charset.forName(str));
        } catch (UnsupportedCharsetException e10) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e10);
            throw unsupportedEncodingException;
        }
    }

    public abstract String toStringInternal(Charset charset);

    public final String toStringUtf8() {
        return toString(RkdvoZ.aXYSYCVY);
    }

    public abstract void writeTo(androidx.datastore.preferences.protobuf.W7Cnq5 w7Cnq5) throws IOException;

    public abstract void writeTo(OutputStream outputStream) throws IOException;

    public final void writeTo(OutputStream outputStream, int i10, int i11) throws IOException {
        checkRange(i10, i10 + i11, size());
        if (i11 > 0) {
            writeToInternal(outputStream, i10, i11);
        }
    }

    public abstract void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException;

    public abstract void writeToReverse(androidx.datastore.preferences.protobuf.W7Cnq5 w7Cnq5) throws IOException;

    public static Bv3FS newOutput() {
        return new Bv3FS(128);
    }

    public static GU39Hcg readFrom(InputStream inputStream, int i10) throws IOException {
        return readFrom(inputStream, i10, i10);
    }

    @Deprecated
    public final void copyTo(byte[] bArr, int i10, int i11, int i12) {
        checkRange(i10, i10 + i12, size());
        checkRange(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            copyToInternal(bArr, i10, i11, i12);
        }
    }

    @Override // java.lang.Iterable
    public W7Cnq5 iterator() {
        return new MY3jR();
    }

    public static GU39Hcg copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static GU39Hcg readFrom(InputStream inputStream, int i10, int i11) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            GU39Hcg chunk = readChunk(inputStream, i10);
            if (chunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(chunk);
            i10 = Math.min(i10 * 2, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Bv3FS extends OutputStream {
        public static final byte[] fdmP9GD = new byte[0];
        public int gmzPK;
        public final int njNibPNp;
        public final ArrayList vo5p9AUA;
        public int xINpNt2d;
        public byte[] zYD7SXW6;

        public Bv3FS(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.njNibPNp = i10;
            this.vo5p9AUA = new ArrayList();
            this.zYD7SXW6 = new byte[i10];
        }

        public final void eszJ2B0a(int i10) {
            this.vo5p9AUA.add(new JQAVH(this.zYD7SXW6));
            int length = this.gmzPK + this.zYD7SXW6.length;
            this.gmzPK = length;
            this.zYD7SXW6 = new byte[Math.max(this.njNibPNp, Math.max(i10, length >>> 1))];
            this.xINpNt2d = 0;
        }

        public synchronized int ivfTYNl() {
            return this.gmzPK + this.xINpNt2d;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(ivfTYNl()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.xINpNt2d == this.zYD7SXW6.length) {
                    eszJ2B0a(1);
                }
                byte[] bArr = this.zYD7SXW6;
                int i11 = this.xINpNt2d;
                this.xINpNt2d = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.zYD7SXW6;
                int length = bArr2.length;
                int i12 = this.xINpNt2d;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.xINpNt2d += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    eszJ2B0a(i13);
                    System.arraycopy(bArr, i10 + length2, this.zYD7SXW6, 0, i13);
                    this.xINpNt2d = i13;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static GU39Hcg copyFrom(ByteBuffer byteBuffer, int i10) {
        checkRange(0, i10, byteBuffer.remaining());
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        return new JQAVH(bArr);
    }

    public static GU39Hcg wrap(byte[] bArr) {
        return new JQAVH(bArr);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    public static GU39Hcg wrap(byte[] bArr, int i10, int i11) {
        return new N1vNRFSd(bArr, i10, i11);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay());
    }

    public static GU39Hcg copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static GU39Hcg copyFrom(String str, String str2) throws UnsupportedEncodingException {
        return new JQAVH(str.getBytes(str2));
    }

    public static GU39Hcg copyFrom(String str, Charset charset) {
        return new JQAVH(str.getBytes(charset));
    }

    public static GU39Hcg copyFrom(Iterable<GU39Hcg> iterable) {
        int size;
        if (!(iterable instanceof Collection)) {
            Iterator<GU39Hcg> it2 = iterable.iterator();
            size = 0;
            while (it2.hasNext()) {
                it2.next();
                size++;
            }
        } else {
            size = ((Collection) iterable).size();
        }
        if (size == 0) {
            return EMPTY;
        }
        return balancedConcat(iterable.iterator(), size);
    }
}
