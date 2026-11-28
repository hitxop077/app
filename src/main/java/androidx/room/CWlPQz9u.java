package androidx.room;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u {
    public final Function1 aXYSYCVY;
    public final String eszJ2B0a;

    public CWlPQz9u(String sql, final Function1 onBindStatement) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(onBindStatement, "onBindStatement");
        this.eszJ2B0a = sql;
        this.aXYSYCVY = new Function1() { // from class: androidx.room.YcaGN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CWlPQz9u.aXYSYCVY(onBindStatement, (subv8.LNd998w) obj);
            }
        };
    }

    public static final Unit aXYSYCVY(Function1 function1, subv8.LNd998w it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(new RFQ3AA8(it2));
        return Unit.INSTANCE;
    }

    public final Function1 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
