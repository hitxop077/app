package com.google.protobuf;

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
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZnYtB8l extends GU39Hcg.HicDZW {
    private final ByteBuffer buffer;

    public ZnYtB8l(ByteBuffer byteBuffer) {
        RkdvoZ.aXYSYCVY(byteBuffer, "buffer");
        this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private Object writeReplace() {
        return GU39Hcg.copyFrom(this.buffer.slice());
    }

    @Override // com.google.protobuf.GU39Hcg
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.GU39Hcg
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.GU39Hcg
    public byte byteAt(int i10) {
        try {
            return this.buffer.get(i10);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // com.google.protobuf.GU39Hcg
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    @Override // com.google.protobuf.GU39Hcg
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        ByteBuffer byteBufferSlice = this.buffer.slice();
        ItX6BnZf.eLbhX59K(byteBufferSlice, i10);
        byteBufferSlice.get(bArr, i11, i12);
    }

    @Override // com.google.protobuf.GU39Hcg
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
        if (obj instanceof ZnYtB8l) {
            return this.buffer.equals(((ZnYtB8l) obj).buffer);
        }
        return obj instanceof D4KLUvX ? obj.equals(this) : this.buffer.equals(gU39Hcg.asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.GU39Hcg.HicDZW
    public boolean equalsRange(GU39Hcg gU39Hcg, int i10, int i11) {
        return substring(0, i11).equals(gU39Hcg.substring(i10, i11 + i10));
    }

    @Override // com.google.protobuf.GU39Hcg
    public byte internalByteAt(int i10) {
        return byteAt(i10);
    }

    @Override // com.google.protobuf.GU39Hcg
    public boolean isValidUtf8() {
        return OhhnIqrf.jAM6dcNA(this.buffer);
    }

    @Override // com.google.protobuf.GU39Hcg
    public HicDZW newCodedInput() {
        return HicDZW.rjljd6i(this.buffer, true);
    }

    @Override // com.google.protobuf.GU39Hcg
    public InputStream newInput() {
        return new MY3jR();
    }

    @Override // com.google.protobuf.GU39Hcg
    public int partialHash(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.buffer.get(i13);
        }
        return i10;
    }

    @Override // com.google.protobuf.GU39Hcg
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        return OhhnIqrf.n84TFkA9(i10, this.buffer, i11, i12 + i11);
    }

    @Override // com.google.protobuf.GU39Hcg
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.protobuf.GU39Hcg
    public GU39Hcg substring(int i10, int i11) {
        try {
            return new ZnYtB8l(slice(i10, i11));
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // com.google.protobuf.GU39Hcg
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

    @Override // com.google.protobuf.GU39Hcg
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    @Override // com.google.protobuf.GU39Hcg
    public void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
        if (!this.buffer.hasArray()) {
            XbU7b.dUI84(slice(i10, i11 + i10), outputStream);
        } else {
            outputStream.write(this.buffer.array(), this.buffer.arrayOffset() + this.buffer.position() + i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends InputStream {
        public final ByteBuffer njNibPNp;

        public MY3jR() {
            this.njNibPNp = ZnYtB8l.this.buffer.slice();
        }

        @Override // java.io.InputStream
        public int available() {
            return this.njNibPNp.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            ItX6BnZf.aXYSYCVY(this.njNibPNp);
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
                ItX6BnZf.zDWsfFRp(this.njNibPNp);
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

    private ByteBuffer slice(int i10, int i11) {
        if (i10 < this.buffer.position() || i11 > this.buffer.limit() || i10 > i11) {
            throw new IllegalArgumentException(String.format(YiyAhAFssd.TvBzD, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        ByteBuffer byteBufferSlice = this.buffer.slice();
        ItX6BnZf.eLbhX59K(byteBufferSlice, i10 - this.buffer.position());
        ItX6BnZf.eszJ2B0a(byteBufferSlice, i11 - this.buffer.position());
        return byteBufferSlice;
    }

    @Override // com.google.protobuf.GU39Hcg
    public void writeTo(W7Cnq5 w7Cnq5) throws IOException {
        w7Cnq5.eszJ2B0a(this.buffer.slice());
    }
}
