package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public abstract void bind(subv8.LNd998w lNd998w, Object obj);

    public abstract String createQuery();

    public final void insert(subv8.AAnYcst connection, Object obj) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (obj == null) {
            return;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            bind(lNd998wIqeJCB, obj);
            lNd998wIqeJCB.iQJlO();
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final long insertAndReturnId(subv8.AAnYcst connection, Object obj) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (obj == null) {
            return -1L;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            bind(lNd998wIqeJCB, obj);
            lNd998wIqeJCB.iQJlO();
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return androidx.room.util.Bv3FS.eszJ2B0a(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final long[] insertAndReturnIdsArray(subv8.AAnYcst connection, Collection<Object> collection) {
        long jEszJ2B0a;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            int size = collection.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objElementAt = CollectionsKt.elementAt(collection, i10);
                if (objElementAt != null) {
                    bind(lNd998wIqeJCB, objElementAt);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    jEszJ2B0a = androidx.room.util.Bv3FS.eszJ2B0a(connection);
                } else {
                    jEszJ2B0a = -1;
                }
                jArr[i10] = jEszJ2B0a;
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(subv8.AAnYcst connection, Collection<Object> collection) {
        long jEszJ2B0a;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objElementAt = CollectionsKt.elementAt(collection, i10);
                if (objElementAt != null) {
                    bind(lNd998wIqeJCB, objElementAt);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    jEszJ2B0a = androidx.room.util.Bv3FS.eszJ2B0a(connection);
                } else {
                    jEszJ2B0a = -1;
                }
                lArr[i10] = Long.valueOf(jEszJ2B0a);
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(subv8.AAnYcst connection, Object[] objArr) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (objArr == null) {
            return CollectionsKt.emptyList();
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            for (Object obj : objArr) {
                if (obj != null) {
                    bind(lNd998wIqeJCB, obj);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    listCreateListBuilder.add(Long.valueOf(androidx.room.util.Bv3FS.eszJ2B0a(connection)));
                } else {
                    listCreateListBuilder.add(-1L);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return CollectionsKt.build(listCreateListBuilder);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final void insert(subv8.AAnYcst connection, Object[] objArr) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (objArr == null) {
            return;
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
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final long[] insertAndReturnIdsArray(subv8.AAnYcst connection, Object[] objArr) {
        long jEszJ2B0a;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (objArr == null) {
            return new long[0];
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            int length = objArr.length;
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = objArr[i10];
                if (obj != null) {
                    bind(lNd998wIqeJCB, obj);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    jEszJ2B0a = androidx.room.util.Bv3FS.eszJ2B0a(connection);
                } else {
                    jEszJ2B0a = -1;
                }
                jArr[i10] = jEszJ2B0a;
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(subv8.AAnYcst connection, Object[] objArr) {
        long jEszJ2B0a;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (objArr == null) {
            return new Long[0];
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = objArr[i10];
                if (obj != null) {
                    bind(lNd998wIqeJCB, obj);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    jEszJ2B0a = androidx.room.util.Bv3FS.eszJ2B0a(connection);
                } else {
                    jEszJ2B0a = -1;
                }
                lArr[i10] = Long.valueOf(jEszJ2B0a);
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final void insert(subv8.AAnYcst connection, Iterable<Object> iterable) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (iterable == null) {
            return;
        }
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(lNd998wIqeJCB, obj);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(subv8.AAnYcst connection, Collection<Object> collection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (collection == null) {
            return CollectionsKt.emptyList();
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB(createQuery());
        try {
            for (Object obj : collection) {
                if (obj != null) {
                    bind(lNd998wIqeJCB, obj);
                    lNd998wIqeJCB.iQJlO();
                    lNd998wIqeJCB.reset();
                    listCreateListBuilder.add(Long.valueOf(androidx.room.util.Bv3FS.eszJ2B0a(connection)));
                } else {
                    listCreateListBuilder.add(-1L);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return CollectionsKt.build(listCreateListBuilder);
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
