package vs2fq;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI implements pg42gf77.N1vNRFSd {
    public final SQLiteProgram njNibPNp;

    public Lx1jI(SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.njNibPNp = delegate;
    }

    @Override // pg42gf77.N1vNRFSd
    public void c1pvtY(int i10, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.njNibPNp.bindBlob(i10, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.close();
    }

    @Override // pg42gf77.N1vNRFSd
    public void eImdmIyv(int i10) {
        this.njNibPNp.bindNull(i10);
    }

    @Override // pg42gf77.N1vNRFSd
    public void fk0tr(int i10, double d10) {
        this.njNibPNp.bindDouble(i10, d10);
    }

    @Override // pg42gf77.N1vNRFSd
    public void oG3PNj(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.njNibPNp.bindString(i10, value);
    }

    @Override // pg42gf77.N1vNRFSd
    public void sMxPLer(int i10, long j10) {
        this.njNibPNp.bindLong(i10, j10);
    }
}
