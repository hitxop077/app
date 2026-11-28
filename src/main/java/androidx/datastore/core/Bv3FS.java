package androidx.datastore.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS {
    public final kotlinx.coroutines.flow.ItX6BnZf eszJ2B0a;

    public Bv3FS() {
        Qq2TyU2J qq2TyU2J = Qq2TyU2J.aXYSYCVY;
        Intrinsics.checkNotNull(qq2TyU2J, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.eszJ2B0a = FsJiNjAN.eszJ2B0a(qq2TyU2J);
    }

    public final kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final ItX6BnZf eLbhX59K(ItX6BnZf newState) {
        Object value;
        ItX6BnZf itX6BnZf;
        Intrinsics.checkNotNullParameter(newState, "newState");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = this.eszJ2B0a;
        do {
            value = itX6BnZf2.getValue();
            itX6BnZf = (ItX6BnZf) value;
            if (itX6BnZf instanceof H8UuVVi ? true : Intrinsics.areEqual(itX6BnZf, Qq2TyU2J.aXYSYCVY)) {
                itX6BnZf = newState;
            } else if (itX6BnZf instanceof XbU7b) {
                if (newState.eszJ2B0a() > itX6BnZf.eszJ2B0a()) {
                    itX6BnZf = newState;
                }
            } else if (!(itX6BnZf instanceof NUIvmoc)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!itX6BnZf2.compareAndSet(value, itX6BnZf));
        return itX6BnZf;
    }

    public final ItX6BnZf eszJ2B0a() {
        return (ItX6BnZf) this.eszJ2B0a.getValue();
    }
}
