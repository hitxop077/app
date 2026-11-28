package androidx.room.util;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class RFQ3AA8 {
    public static final void eszJ2B0a(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (lNd998wIqeJCB.iQJlO()) {
            try {
                listCreateListBuilder.add(lNd998wIqeJCB.xtQACAHT(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                    throw th3;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
        for (String str : CollectionsKt.build(listCreateListBuilder)) {
            if (StringsKt.startsWith$default(str, "room_fts_content_sync_", false, 2, (Object) null)) {
                subv8.MY3jR.eszJ2B0a(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
