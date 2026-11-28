package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZQB7k extends HicDZW.AbstractC0882HicDZW {
    private final ByteBuffer buffer;

    public ZQB7k(ByteBuffer byteBuffer) {
        IMpOqqn.aXYSYCVY(byteBuffer, "buffer");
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
        byteBufferSlice.position(i10 - this.buffer.position());
        byteBufferSlice.limit(i11 - this.buffer.position());
        return byteBufferSlice;
    }

    private Object writeReplace() {
        return HicDZW.copyFrom(this.buffer.slice());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public byte byteAt(int i10) {
        try {
            return this.buffer.get(i10);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        ByteBuffer byteBufferSlice = this.buffer.slice();
        byteBufferSlice.position(i10);
        byteBufferSlice.get(bArr, i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        if (size() != hicDZW.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof ZQB7k) {
            return this.buffer.equals(((ZQB7k) obj).buffer);
        }
        return obj instanceof Q5YIo ? obj.equals(this) : this.buffer.equals(hicDZW.asReadOnlyByteBuffer());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW.AbstractC0882HicDZW
    public boolean equalsRange(HicDZW hicDZW, int i10, int i11) {
        return substring(0, i11).equals(hicDZW.substring(i10, i11 + i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public byte internalByteAt(int i10) {
        return byteAt(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public boolean isValidUtf8() {
        return Wg91SLQ.jAM6dcNA(this.buffer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public JQAVH newCodedInput() {
        return JQAVH.oZ7qYn(this.buffer, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public InputStream newInput() {
        return new MY3jR();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public int partialHash(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.buffer.get(i13);
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        return Wg91SLQ.n84TFkA9(i10, this.buffer, i11, i12 + i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public HicDZW substring(int i10, int i11) {
        try {
            return new ZQB7k(slice(i10, i11));
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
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

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
        if (!this.buffer.hasArray()) {
            W7Cnq5.dUI84(slice(i10, i11 + i10), outputStream);
        } else {
            outputStream.write(this.buffer.array(), this.buffer.arrayOffset() + this.buffer.position() + i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends InputStream {
        public final ByteBuffer njNibPNp;

        public MY3jR() {
            this.njNibPNp = ZQB7k.this.buffer.slice();
        }

        @Override // java.io.InputStream
        public int available() {
            return this.njNibPNp.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.njNibPNp.mark();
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
                this.njNibPNp.reset();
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

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void writeTo(GU39Hcg gU39Hcg) throws IOException {
        gU39Hcg.eszJ2B0a(this.buffer.slice());
    }
}
