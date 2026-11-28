package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends lf2n1xp.AAnYcst {
    public static final U080F eszJ2B0a = new U080F();

    public U080F() {
        super(7, 8);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.qTUhfZ("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
