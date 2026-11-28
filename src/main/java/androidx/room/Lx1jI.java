package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI extends ZQB7k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Qq2TyU2J database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    public abstract void bind(pg42gf77.W7Cnq5 w7Cnq5, Object obj);

    public final void insert(Object obj) {
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            bind(w7Cnq5Acquire, obj);
            w7Cnq5Acquire.rOicYIrx();
        } finally {
            release(w7Cnq5Acquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            bind(w7Cnq5Acquire, obj);
            return w7Cnq5Acquire.rOicYIrx();
        } finally {
            release(w7Cnq5Acquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            long[] jArr = new long[entities.size()];
            int i10 = 0;
            for (Object obj : entities) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                bind(w7Cnq5Acquire, obj);
                jArr[i10] = w7Cnq5Acquire.rOicYIrx();
                i10 = i11;
            }
            return jArr;
        } finally {
            release(w7Cnq5Acquire);
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        Iterator<Object> it2 = entities.iterator();
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                bind(w7Cnq5Acquire, it2.next());
                lArr[i10] = Long.valueOf(w7Cnq5Acquire.rOicYIrx());
            }
            release(w7Cnq5Acquire);
            return lArr;
        } catch (Throwable th2) {
            release(w7Cnq5Acquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            for (Object obj : entities) {
                bind(w7Cnq5Acquire, obj);
                listCreateListBuilder.add(Long.valueOf(w7Cnq5Acquire.rOicYIrx()));
            }
            return CollectionsKt.build(listCreateListBuilder);
        } finally {
            release(w7Cnq5Acquire);
        }
    }

    public final void insert(Object[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            for (Object obj : entities) {
                bind(w7Cnq5Acquire, obj);
                w7Cnq5Acquire.rOicYIrx();
            }
            release(w7Cnq5Acquire);
        } catch (Throwable th2) {
            release(w7Cnq5Acquire);
            throw th2;
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            long[] jArr = new long[entities.length];
            int length = entities.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                bind(w7Cnq5Acquire, entities[i10]);
                jArr[i11] = w7Cnq5Acquire.rOicYIrx();
                i10++;
                i11 = i12;
            }
            release(w7Cnq5Acquire);
            return jArr;
        } catch (Throwable th2) {
            release(w7Cnq5Acquire);
            throw th2;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        Iterator it2 = ArrayIteratorKt.iterator(entities);
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                bind(w7Cnq5Acquire, it2.next());
                lArr[i10] = Long.valueOf(w7Cnq5Acquire.rOicYIrx());
            }
            release(w7Cnq5Acquire);
            return lArr;
        } catch (Throwable th2) {
            release(w7Cnq5Acquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Iterator<T> it2 = entities.iterator();
            while (it2.hasNext()) {
                bind(w7Cnq5Acquire, it2.next());
                listCreateListBuilder.add(Long.valueOf(w7Cnq5Acquire.rOicYIrx()));
            }
            return CollectionsKt.build(listCreateListBuilder);
        } finally {
            release(w7Cnq5Acquire);
        }
    }

    public final void insert(Iterable<Object> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            Iterator<Object> it2 = entities.iterator();
            while (it2.hasNext()) {
                bind(w7Cnq5Acquire, it2.next());
                w7Cnq5Acquire.rOicYIrx();
            }
            release(w7Cnq5Acquire);
        } catch (Throwable th2) {
            release(w7Cnq5Acquire);
            throw th2;
        }
    }
}
