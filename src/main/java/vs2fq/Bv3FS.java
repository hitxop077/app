package vs2fq;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends Lx1jI implements pg42gf77.W7Cnq5 {
    public final SQLiteStatement vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.vo5p9AUA = delegate;
    }

    @Override // pg42gf77.W7Cnq5
    public void execute() {
        this.vo5p9AUA.execute();
    }

    @Override // pg42gf77.W7Cnq5
    public int hOK23P5() {
        return this.vo5p9AUA.executeUpdateDelete();
    }

    @Override // pg42gf77.W7Cnq5
    public long rOicYIrx() {
        return this.vo5p9AUA.executeInsert();
    }
}
