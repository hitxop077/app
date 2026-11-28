package Pt;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends ByteArrayOutputStream {
    public final W7Cnq5 njNibPNp;
    public final JQAVH vo5p9AUA;

    public AAnYcst(W7Cnq5 w7Cnq5) {
        this.njNibPNp = w7Cnq5;
        this.vo5p9AUA = null;
    }

    public OutputStream eszJ2B0a() {
        W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            return w7Cnq5.osx7Pl0E();
        }
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh != null) {
            return jqavh.zPJpxWz();
        }
        return null;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        ByteBuffer byteBufferWrap;
        synchronized (this) {
            byteBufferWrap = ByteBuffer.wrap(toByteArray());
            reset();
        }
        eszJ2B0a().write(new LNd998w((byte) 2, true, byteBufferWrap.array()).zDWsfFRp());
        eszJ2B0a().flush();
    }

    public AAnYcst(JQAVH jqavh) {
        this.njNibPNp = null;
        this.vo5p9AUA = jqavh;
    }
}
