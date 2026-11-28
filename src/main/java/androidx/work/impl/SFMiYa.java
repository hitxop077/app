package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa extends lf2n1xp.AAnYcst {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public SFMiYa() {
        super(6, 7);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.qTUhfZ("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
