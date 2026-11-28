package Se;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HicDZW {
    public static final lf2n1xp.AAnYcst eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends lf2n1xp.AAnYcst {
        public MY3jR() {
            super(1, 2);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE cache_table ADD COLUMN is_verified_merchant INTEGER DEFAULT 0");
        }
    }

    public static final lf2n1xp.AAnYcst eszJ2B0a() {
        return eszJ2B0a;
    }
}
