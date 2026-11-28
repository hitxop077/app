package irvr1b;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends FilterOutputStream {
    public final OutputStream njNibPNp;
    public ByteOrder vo5p9AUA;

    public AAnYcst(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.njNibPNp = outputStream;
        this.vo5p9AUA = byteOrder;
    }

    public void dUI84(short s10) throws IOException {
        ByteOrder byteOrder = this.vo5p9AUA;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.njNibPNp.write(s10 & 255);
            this.njNibPNp.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.njNibPNp.write((s10 >>> 8) & 255);
            this.njNibPNp.write(s10 & 255);
        }
    }

    public void eszJ2B0a(ByteOrder byteOrder) {
        this.vo5p9AUA = byteOrder;
    }

    public void ivfTYNl(int i10) throws IOException {
        this.njNibPNp.write(i10);
    }

    public void oZ7qYn(long j10) throws IOException {
        osx7Pl0E((int) j10);
    }

    public void osx7Pl0E(int i10) throws IOException {
        ByteOrder byteOrder = this.vo5p9AUA;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.njNibPNp.write(i10 & 255);
            this.njNibPNp.write((i10 >>> 8) & 255);
            this.njNibPNp.write((i10 >>> 16) & 255);
            this.njNibPNp.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.njNibPNp.write((i10 >>> 24) & 255);
            this.njNibPNp.write((i10 >>> 16) & 255);
            this.njNibPNp.write((i10 >>> 8) & 255);
            this.njNibPNp.write(i10 & 255);
        }
    }

    public void rjljd6i(int i10) throws IOException {
        dUI84((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.njNibPNp.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.njNibPNp.write(bArr, i10, i11);
    }
}
