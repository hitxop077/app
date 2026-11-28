package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public final WorkDatabase eszJ2B0a;

    public U080F(WorkDatabase workDatabase) {
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        this.eszJ2B0a = workDatabase;
    }

    public static final Integer osx7Pl0E(U080F u080f, int i10, int i11) {
        int iZDWsfFRp = VI3TfJlk.zDWsfFRp(u080f.eszJ2B0a, "next_job_scheduler_id");
        if (i10 > iZDWsfFRp || iZDWsfFRp > i11) {
            VI3TfJlk.ivfTYNl(u080f.eszJ2B0a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iZDWsfFRp;
        }
        return Integer.valueOf(i10);
    }

    public static final Integer zDWsfFRp(U080F u080f) {
        return Integer.valueOf(VI3TfJlk.zDWsfFRp(u080f.eszJ2B0a, "next_alarm_manager_id"));
    }

    public final int eLbhX59K() {
        Object objRunInTransaction = this.eszJ2B0a.runInTransaction((Callable<Object>) new Callable() { // from class: androidx.work.impl.utils.VVpVRy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return U080F.zDWsfFRp(this.njNibPNp);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        return ((Number) objRunInTransaction).intValue();
    }

    public final int ivfTYNl(final int i10, final int i11) {
        Object objRunInTransaction = this.eszJ2B0a.runInTransaction((Callable<Object>) new Callable() { // from class: androidx.work.impl.utils.SFMiYa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return U080F.osx7Pl0E(this.njNibPNp, i10, i11);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…d\n            }\n        )");
        return ((Number) objRunInTransaction).intValue();
    }
}
