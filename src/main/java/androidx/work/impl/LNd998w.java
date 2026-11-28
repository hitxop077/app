package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends androidx.room.Qq2TyU2J.AAnYcst {
    public final androidx.work.AAnYcst eszJ2B0a;

    public LNd998w(androidx.work.AAnYcst clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.eszJ2B0a = clock;
    }

    public final String aXYSYCVY() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + eszJ2B0a() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a.currentTimeMillis() - AfGFIA.eszJ2B0a;
    }

    @Override // androidx.room.Qq2TyU2J.AAnYcst
    public void onOpen(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.onOpen(db2);
        db2.ydGaB1bU();
        try {
            db2.qTUhfZ(aXYSYCVY());
            db2.i8UtiT();
        } finally {
            db2.pYrsb();
        }
    }
}
