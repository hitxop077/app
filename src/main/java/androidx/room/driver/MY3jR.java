package androidx.room.driver;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements subv8.AAnYcst {
    public final pg42gf77.RFQ3AA8 njNibPNp;

    public MY3jR(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        this.njNibPNp = db2;
    }

    @Override // subv8.AAnYcst, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    public final pg42gf77.RFQ3AA8 eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // subv8.AAnYcst
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd iqeJCB(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return N1vNRFSd.zYD7SXW6.eszJ2B0a(this.njNibPNp, sql);
    }
}
