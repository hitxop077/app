package lf2n1xp;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends AAnYcst {
    public final Function1 eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(int i10, int i11, Function1 migrateCallback) {
        super(i10, i11);
        Intrinsics.checkNotNullParameter(migrateCallback, "migrateCallback");
        this.eszJ2B0a = migrateCallback;
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        this.eszJ2B0a.invoke(db2);
    }
}
