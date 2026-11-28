package coil.disk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import p090cr.FsJiNjAN;
import p090cr.N1vNRFSd;
import p090cr.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends SFMiYa {
    public final Function1 njNibPNp;
    public boolean vo5p9AUA;

    public RFQ3AA8(FsJiNjAN fsJiNjAN, Function1 function1) {
        super(fsJiNjAN);
        this.njNibPNp = function1;
    }

    @Override // p090cr.SFMiYa, p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.vo5p9AUA = true;
            this.njNibPNp.invoke(e10);
        }
    }

    @Override // p090cr.SFMiYa, p090cr.FsJiNjAN, java.io.Flushable
    public void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.vo5p9AUA = true;
            this.njNibPNp.invoke(e10);
        }
    }

    @Override // p090cr.SFMiYa, p090cr.FsJiNjAN
    public void write(N1vNRFSd n1vNRFSd, long j10) throws EOFException {
        if (this.vo5p9AUA) {
            n1vNRFSd.skip(j10);
            return;
        }
        try {
            super.write(n1vNRFSd, j10);
        } catch (IOException e10) {
            this.vo5p9AUA = true;
            this.njNibPNp.invoke(e10);
        }
    }
}
