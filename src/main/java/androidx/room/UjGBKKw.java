package androidx.room;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends Kuh1mAB7 {
    public final Function1 rjljd6i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(Qq2TyU2J database, SFMiYa container, boolean z10, String[] tableNames, Function1 lambdaFunction) {
        super(database, container, z10, tableNames, null);
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(lambdaFunction, "lambdaFunction");
        this.rjljd6i = lambdaFunction;
    }

    @Override // androidx.room.Kuh1mAB7
    public Object ivfTYNl(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(osx7Pl0E(), true, dUI84(), this.rjljd6i, continuation);
    }
}
