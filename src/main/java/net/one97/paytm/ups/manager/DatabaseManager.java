package net.one97.paytm.ups.manager;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.ups.db.UpsDb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/one97/paytm/ups/manager/DatabaseManager;", "", "<init>", "()V", "database", "Lnet/one97/paytm/ups/db/UpsDb;", "initDone", "", "initDatabase", "", "context", "Landroid/content/Context;", "getDatabase", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DatabaseManager {
    public static final DatabaseManager INSTANCE = new DatabaseManager();
    private static UpsDb database;
    private static boolean initDone;

    private DatabaseManager() {
    }

    public final UpsDb getDatabase() {
        UpsDb upsDb = database;
        if (upsDb != null) {
            return upsDb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("database");
        return null;
    }

    public final synchronized void initDatabase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (initDone) {
            return;
        }
        initDone = true;
        database = UpsDb.INSTANCE.getDbInstance(context);
    }
}
