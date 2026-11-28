package androidx.room;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 extends Kuh1mAB7 {
    public final Callable rjljd6i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(Qq2TyU2J database, SFMiYa container, boolean z10, String[] tableNames, Callable callableFunction) {
        super(database, container, z10, tableNames, null);
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callableFunction, "callableFunction");
        this.rjljd6i = callableFunction;
    }

    @Override // androidx.room.Kuh1mAB7
    public Object ivfTYNl(Continuation continuation) {
        return this.rjljd6i.call();
    }
}
