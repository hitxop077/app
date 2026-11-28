package androidx.room.util;

import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {
    public static final int aXYSYCVY(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB("SELECT changes()");
        try {
            lNd998wIqeJCB.iQJlO();
            int i10 = (int) lNd998wIqeJCB.getLong(0);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public static final long eszJ2B0a(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (aXYSYCVY(connection) == 0) {
            return -1L;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB("SELECT last_insert_rowid()");
        try {
            lNd998wIqeJCB.iQJlO();
            long j10 = lNd998wIqeJCB.getLong(0);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return j10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }
}
