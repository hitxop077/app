package Pt;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LNd998w {
    public boolean aXYSYCVY;
    public byte[] eLbhX59K;
    public byte eszJ2B0a;
    public boolean zDWsfFRp;

    public LNd998w(byte b10, boolean z10, byte[] bArr) {
        this.zDWsfFRp = false;
        this.eszJ2B0a = b10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = (byte[]) bArr.clone();
    }

    public static void aXYSYCVY(ByteBuffer byteBuffer, int i10, boolean z10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Length cannot be negative");
        }
        int i11 = z10 ? -128 : 0;
        if (i10 <= 65535) {
            if (i10 < 126) {
                byteBuffer.put((byte) (i10 | i11));
                return;
            }
            byteBuffer.put((byte) (i11 | 126));
            byteBuffer.put((byte) (i10 >> 8));
            byteBuffer.put((byte) (i10 & 255));
            return;
        }
        byteBuffer.put((byte) (i11 | 127));
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) ((i10 >> 24) & 255));
        byteBuffer.put((byte) ((i10 >> 16) & 255));
        byteBuffer.put((byte) ((i10 >> 8) & 255));
        byteBuffer.put((byte) (i10 & 255));
    }

    public static void eLbhX59K(ByteBuffer byteBuffer, int i10, byte[] bArr) {
        if (bArr == null) {
            aXYSYCVY(byteBuffer, i10, false);
        } else {
            aXYSYCVY(byteBuffer, i10, true);
            byteBuffer.put(bArr);
        }
    }

    public static void eszJ2B0a(ByteBuffer byteBuffer, byte b10, boolean z10) {
        byteBuffer.put((byte) ((b10 & 15) | (z10 ? (byte) 128 : (byte) 0)));
    }

    public static byte[] ivfTYNl() {
        SecureRandom secureRandom = new SecureRandom();
        return new byte[]{(byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255)};
    }

    public boolean dUI84() {
        return this.zDWsfFRp;
    }

    public final void oZ7qYn(byte b10) {
        this.aXYSYCVY = (b10 & ByteCompanionObject.MIN_VALUE) != 0;
        this.eszJ2B0a = (byte) (b10 & 15);
    }

    public byte[] osx7Pl0E() {
        return this.eLbhX59K;
    }

    public byte[] zDWsfFRp() {
        byte[] bArr = this.eLbhX59K;
        int length = bArr.length;
        int i10 = length + 6;
        if (bArr.length > 65535) {
            i10 = length + 14;
        } else if (bArr.length >= 126) {
            i10 = length + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        eszJ2B0a(byteBufferAllocate, this.eszJ2B0a, this.aXYSYCVY);
        byte[] bArrIvfTYNl = ivfTYNl();
        eLbhX59K(byteBufferAllocate, this.eLbhX59K.length, bArrIvfTYNl);
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.eLbhX59K;
            if (i11 >= bArr2.length) {
                byteBufferAllocate.flip();
                return byteBufferAllocate.array();
            }
            byte b10 = (byte) (bArr2[i11] ^ bArrIvfTYNl[i11 % 4]);
            bArr2[i11] = b10;
            byteBufferAllocate.put(b10);
            i11++;
        }
    }

    public LNd998w(InputStream inputStream) throws IOException {
        byte[] bArr;
        int i10 = 0;
        this.zDWsfFRp = false;
        oZ7qYn((byte) inputStream.read());
        byte b10 = this.eszJ2B0a;
        int i11 = 8;
        if (b10 != 2) {
            if (b10 == 8) {
                this.zDWsfFRp = true;
                return;
            } else {
                throw new IOException("Invalid Frame: Opcode: " + ((int) this.eszJ2B0a));
            }
        }
        byte b11 = (byte) inputStream.read();
        boolean z10 = (b11 & ByteCompanionObject.MIN_VALUE) != 0;
        int i12 = (byte) (b11 & ByteCompanionObject.MAX_VALUE);
        if (i12 != 127) {
            i11 = i12 == 126 ? 2 : 0;
        }
        i12 = i11 > 0 ? 0 : i12;
        while (true) {
            i11--;
            if (i11 < 0) {
                break;
            } else {
                i12 |= (((byte) inputStream.read()) & UByte.MAX_VALUE) << (i11 * 8);
            }
        }
        if (z10) {
            bArr = new byte[4];
            inputStream.read(bArr, 0, 4);
        } else {
            bArr = null;
        }
        this.eLbhX59K = new byte[i12];
        int i13 = 0;
        int i14 = i12;
        while (i13 != i12) {
            int i15 = inputStream.read(this.eLbhX59K, i13, i14);
            i13 += i15;
            i14 -= i15;
        }
        if (!z10) {
            return;
        }
        while (true) {
            byte[] bArr2 = this.eLbhX59K;
            if (i10 >= bArr2.length) {
                return;
            }
            bArr2[i10] = (byte) (bArr2[i10] ^ bArr[i10 % 4]);
            i10++;
        }
    }
}
