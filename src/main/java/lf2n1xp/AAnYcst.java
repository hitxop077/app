package lf2n1xp;

import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public final int endVersion;
    public final int startVersion;

    public AAnYcst(int i10, int i11) {
        this.startVersion = i10;
        this.endVersion = i11;
    }

    public abstract void migrate(pg42gf77.RFQ3AA8 rfq3aa8);

    public void migrate(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!(connection instanceof androidx.room.driver.MY3jR)) {
            throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        migrate(((androidx.room.driver.MY3jR) connection).eszJ2B0a());
    }
}
