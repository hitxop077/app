package androidx.room;

import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Object eLbhX59K(Callable callable, subv8.AAnYcst it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return callable.call();
        }

        public final kotlinx.coroutines.flow.HicDZW aXYSYCVY(Qq2TyU2J db2, boolean z10, String[] tableNames, final Callable callable) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            Intrinsics.checkNotNullParameter(callable, "callable");
            return androidx.room.coroutines.JQAVH.eszJ2B0a(db2, z10, tableNames, new Function1() { // from class: androidx.room.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return N1vNRFSd.MY3jR.eLbhX59K(callable, (subv8.AAnYcst) obj);
                }
            });
        }

        public MY3jR() {
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(Qq2TyU2J qq2TyU2J, boolean z10, String[] strArr, Callable callable) {
        return eszJ2B0a.aXYSYCVY(qq2TyU2J, z10, strArr, callable);
    }
}
