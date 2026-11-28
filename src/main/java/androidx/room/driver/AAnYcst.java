package androidx.room.driver;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements androidx.room.coroutines.AAnYcst {
    public final RFQ3AA8 njNibPNp;

    public AAnYcst(RFQ3AA8 supportDriver) {
        Intrinsics.checkNotNullParameter(supportDriver, "supportDriver");
        this.njNibPNp = supportDriver;
    }

    @Override // androidx.room.coroutines.AAnYcst, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.aXYSYCVY().close();
    }

    public final LNd998w eszJ2B0a() {
        String databaseName = this.njNibPNp.aXYSYCVY().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return new LNd998w(this.njNibPNp.eszJ2B0a(databaseName));
    }

    @Override // androidx.room.coroutines.AAnYcst
    public Object iH2Sq1o7(boolean z10, Function2 function2, Continuation continuation) {
        return function2.invoke(eszJ2B0a(), continuation);
    }

    public final RFQ3AA8 ivfTYNl() {
        return this.njNibPNp;
    }
}
