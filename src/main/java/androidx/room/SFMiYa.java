package androidx.room;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa {
    public final Set aXYSYCVY;
    public final Qq2TyU2J eszJ2B0a;

    public SFMiYa(Qq2TyU2J database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.eszJ2B0a = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.aXYSYCVY = setNewSetFromMap;
    }

    public final androidx.lifecycle.ZKBAd aXYSYCVY(String[] tableNames, boolean z10, Function1 lambdaFunction) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(lambdaFunction, "lambdaFunction");
        return new UjGBKKw(this.eszJ2B0a, this, z10, tableNames, lambdaFunction);
    }

    public final void eLbhX59K(androidx.lifecycle.ZKBAd liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        this.aXYSYCVY.add(liveData);
    }

    public final androidx.lifecycle.ZKBAd eszJ2B0a(String[] tableNames, boolean z10, Callable callableFunction) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callableFunction, "callableFunction");
        return new LksRT6(this.eszJ2B0a, this, z10, tableNames, callableFunction);
    }

    public final void zDWsfFRp(androidx.lifecycle.ZKBAd liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        this.aXYSYCVY.remove(liveData);
    }
}
