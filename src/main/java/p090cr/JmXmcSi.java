package p090cr;

import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JmXmcSi extends JQAVH {
    public final RandomAccessFile xINpNt2d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(boolean z10, RandomAccessFile randomAccessFile) {
        super(z10);
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.xINpNt2d = randomAccessFile;
    }

    @Override // p090cr.JQAVH
    public synchronized long qLLw0g() {
        return this.xINpNt2d.length();
    }

    @Override // p090cr.JQAVH
    public synchronized void rjljd6i() {
        this.xINpNt2d.close();
    }

    @Override // p090cr.JQAVH
    public synchronized int zPJpxWz(long j10, byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.xINpNt2d.seek(j10);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = this.xINpNt2d.read(array, i10, i11 - i12);
            if (i13 == -1) {
                if (i12 != 0) {
                    break;
                }
                return -1;
            }
            i12 += i13;
        }
        return i12;
    }
}
