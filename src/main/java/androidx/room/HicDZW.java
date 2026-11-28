package androidx.room;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW extends ZQB7k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Qq2TyU2J database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    public abstract void bind(pg42gf77.W7Cnq5 w7Cnq5, Object obj);

    public final int osx7Pl0E(Object obj) {
        pg42gf77.W7Cnq5 w7Cnq5Acquire = acquire();
        try {
            bind(w7Cnq5Acquire, obj);
            return w7Cnq5Acquire.hOK23P5();
        } finally {
            release(w7Cnq5Acquire);
        }
    }
}
