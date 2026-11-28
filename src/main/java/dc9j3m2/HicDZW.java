package dc9j3m2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW implements Closeable, AutoCloseable {
    public final int njNibPNp = 1179403647;
    public final FileChannel vo5p9AUA;

    public HicDZW(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.vo5p9AUA = new FileInputStream(file).getChannel();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.vo5p9AUA.close();
    }

    public void dUI84(ByteBuffer byteBuffer, long j10, int i10) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        long j11 = 0;
        while (j11 < i10) {
            int i11 = this.vo5p9AUA.read(byteBuffer, j10 + j11);
            if (i11 == -1) {
                throw new EOFException();
            }
            j11 += (long) i11;
        }
        byteBuffer.position(0);
    }

    public final long eszJ2B0a(LNd998w lNd998w, long j10, long j11) {
        for (long j12 = 0; j12 < j10; j12++) {
            N1vNRFSd n1vNRFSdAXYSYCVY = lNd998w.aXYSYCVY(j12);
            if (n1vNRFSdAXYSYCVY.eszJ2B0a == 1) {
                long j13 = n1vNRFSdAXYSYCVY.eLbhX59K;
                if (j13 <= j11 && j11 <= n1vNRFSdAXYSYCVY.zDWsfFRp + j13) {
                    return (j11 - j13) + n1vNRFSdAXYSYCVY.aXYSYCVY;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public LNd998w ivfTYNl() throws IOException {
        this.vo5p9AUA.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (q1ORKN(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sOZ7qYn = oZ7qYn(byteBufferAllocate, 4L);
        boolean z10 = oZ7qYn(byteBufferAllocate, 5L) == 2;
        if (sOZ7qYn == 1) {
            return new W7Cnq5(z10, this);
        }
        if (sOZ7qYn == 2) {
            return new GU39Hcg(z10, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public short oZ7qYn(ByteBuffer byteBuffer, long j10) throws IOException {
        dUI84(byteBuffer, j10, 1);
        return (short) (byteBuffer.get() & UByte.MAX_VALUE);
    }

    public List osx7Pl0E() throws IOException {
        long j10;
        long j11;
        this.vo5p9AUA.position(0L);
        ArrayList arrayList = new ArrayList();
        LNd998w lNd998wIvfTYNl = ivfTYNl();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(lNd998wIvfTYNl.eszJ2B0a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j12 = lNd998wIvfTYNl.osx7Pl0E;
        int i10 = 0;
        if (j12 == 65535) {
            j12 = lNd998wIvfTYNl.eLbhX59K(0).eszJ2B0a;
        }
        long j13 = 0;
        while (true) {
            j10 = 1;
            if (j13 >= j12) {
                j11 = 0;
                break;
            }
            N1vNRFSd n1vNRFSdAXYSYCVY = lNd998wIvfTYNl.aXYSYCVY(j13);
            if (n1vNRFSdAXYSYCVY.eszJ2B0a == 2) {
                j11 = n1vNRFSdAXYSYCVY.aXYSYCVY;
                break;
            }
            j13++;
        }
        if (j11 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j14 = 0;
        while (true) {
            RFQ3AA8 rfq3aa8EszJ2B0a = lNd998wIvfTYNl.eszJ2B0a(j11, i10);
            long j15 = j10;
            long j16 = rfq3aa8EszJ2B0a.eszJ2B0a;
            if (j16 == j15) {
                arrayList2.add(Long.valueOf(rfq3aa8EszJ2B0a.aXYSYCVY));
            } else if (j16 == 5) {
                j14 = rfq3aa8EszJ2B0a.aXYSYCVY;
            }
            i10++;
            if (rfq3aa8EszJ2B0a.eszJ2B0a == 0) {
                break;
            }
            j10 = j15;
            j12 = j12;
        }
        if (j14 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jEszJ2B0a = eszJ2B0a(lNd998wIvfTYNl, j12, j14);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList.add(qLLw0g(byteBufferAllocate, ((Long) it2.next()).longValue() + jEszJ2B0a));
        }
        return arrayList;
    }

    public long q1ORKN(ByteBuffer byteBuffer, long j10) throws IOException {
        dUI84(byteBuffer, j10, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public String qLLw0g(ByteBuffer byteBuffer, long j10) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short sOZ7qYn = oZ7qYn(byteBuffer, j10);
            if (sOZ7qYn == 0) {
                return sb2.toString();
            }
            sb2.append((char) sOZ7qYn);
            j10 = j11;
        }
    }

    public int rjljd6i(ByteBuffer byteBuffer, long j10) throws IOException {
        dUI84(byteBuffer, j10, 2);
        return byteBuffer.getShort() & UShort.MAX_VALUE;
    }

    public long zPJpxWz(ByteBuffer byteBuffer, long j10) throws IOException {
        dUI84(byteBuffer, j10, 8);
        return byteBuffer.getLong();
    }
}
