package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends lf2n1xp.AAnYcst {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public GU39Hcg() {
        super(12, 13);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.qTUhfZ("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.qTUhfZ("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
