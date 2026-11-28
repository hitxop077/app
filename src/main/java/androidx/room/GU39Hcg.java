package androidx.room;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public abstract void bind(subv8.LNd998w lNd998w, Object obj);

    public abstract String createQuery();

    public final int handle(subv8.AAnYcst connection, Object obj) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (obj == null) {
            return 0;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            bind(lNd998wIqeJCB, obj);
            lNd998wIqeJCB.iQJlO();
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return androidx.room.util.Bv3FS.aXYSYCVY(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(subv8.AAnYcst connection, Iterable<Object> iterable) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        int iAXYSYCVY = 0;
        if (iterable == null) {
            return 0;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(lNd998wIqeJCB, obj);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    iAXYSYCVY += androidx.room.util.Bv3FS.aXYSYCVY(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return iAXYSYCVY;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(subv8.AAnYcst connection, Object[] objArr) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        int iAXYSYCVY = 0;
        if (objArr == null) {
            return 0;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            Iterator it2 = ArrayIteratorKt.iterator(objArr);
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next != null) {
                    bind(lNd998wIqeJCB, next);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    iAXYSYCVY += androidx.room.util.Bv3FS.aXYSYCVY(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return iAXYSYCVY;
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
