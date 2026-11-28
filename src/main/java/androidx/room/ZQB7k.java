package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZQB7k {
    private final Qq2TyU2J database;
    private final AtomicBoolean lock;
    private final Lazy stmt$delegate;

    public ZQB7k(Qq2TyU2J database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.database = database;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = LazyKt.lazy(new Function0() { // from class: androidx.room.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZQB7k.ivfTYNl(this.njNibPNp);
            }
        });
    }

    public static final pg42gf77.W7Cnq5 ivfTYNl(ZQB7k zQB7k) {
        return zQB7k.aXYSYCVY();
    }

    public final pg42gf77.W7Cnq5 aXYSYCVY() {
        return this.database.compileStatement(createQuery());
    }

    public pg42gf77.W7Cnq5 acquire() {
        assertNotMainThread();
        return zDWsfFRp(this.lock.compareAndSet(false, true));
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public final pg42gf77.W7Cnq5 eLbhX59K() {
        return (pg42gf77.W7Cnq5) this.stmt$delegate.getValue();
    }

    public void release(pg42gf77.W7Cnq5 statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == eLbhX59K()) {
            this.lock.set(false);
        }
    }

    public final pg42gf77.W7Cnq5 zDWsfFRp(boolean z10) {
        return z10 ? eLbhX59K() : aXYSYCVY();
    }
}
