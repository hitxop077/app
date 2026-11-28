package net.one97.storefront.room;

import android.content.Context;
import androidx.room.Qq2TyU2J;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0003¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/room/CacheItemDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lnet/one97/storefront/room/CacheItemDao;", "cacheItemDao", "()Lnet/one97/storefront/room/CacheItemDao;", "Lnet/one97/storefront/room/CTItemDao;", "ctItemDao", "()Lnet/one97/storefront/room/CTItemDao;", "Lnet/one97/storefront/room/SFVerticalCacheDataDao;", "sfVerticalCacheDataDao", "()Lnet/one97/storefront/room/SFVerticalCacheDataDao;", "Lnet/one97/storefront/room/SFRecentCacheItemDao;", "sfRecentCacheItemDao", "()Lnet/one97/storefront/room/SFRecentCacheItemDao;", "", "closeDB", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CacheItemDatabase extends Qq2TyU2J {
    public static final int $stable = 0;
    private static volatile CacheItemDatabase INSTANCE = null;
    public static final String MIGRATION_1_2_CHANGE = "CREATE TABLE IF NOT EXISTS sf_ct_item_table (pageid INTEGER PRIMARY KEY NOT NULL, items TEXT NOT NULL)";
    public static final String MIGRATION_2_3_CHANGE = "CREATE TABLE IF NOT EXISTS sf_v_cache_table (dataKey TEXT PRIMARY KEY NOT NULL, dataValue TEXT NOT NULL, isPersistent INTEGER NOT NULL)";
    public static final String MIGRATION_3_4_CHANGE = "CREATE TABLE IF NOT EXISTS sf_recent_cache_item_table (uniqueId TEXT PRIMARY KEY NOT NULL, item TEXT NOT NULL, pageId TEXT, eventPriority INTEGER NOT NULL, dueDate INTEGER, expiryDate INTEGER NOT NULL, value1 TEXT, value2 TEXT, value3 TEXT)";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object LOCK = new Object();
    private static final Lazy<Integer> busyTimeout$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.room.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(p497q7.Lx1jI.iqeJCB());
        }
    });
    private static final lf2n1xp.AAnYcst MIGRATION_1_2 = new lf2n1xp.AAnYcst() { // from class: net.one97.storefront.room.CacheItemDatabase$Companion$MIGRATION_1_2$1
        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ(CacheItemDatabase.MIGRATION_1_2_CHANGE);
        }
    };
    private static final lf2n1xp.AAnYcst MIGRATION_2_3 = new lf2n1xp.AAnYcst() { // from class: net.one97.storefront.room.CacheItemDatabase$Companion$MIGRATION_2_3$1
        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ(CacheItemDatabase.MIGRATION_2_3_CHANGE);
        }
    };
    private static final lf2n1xp.AAnYcst MIGRATION_3_4 = new lf2n1xp.AAnYcst() { // from class: net.one97.storefront.room.CacheItemDatabase$Companion$MIGRATION_3_4$1
        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ(CacheItemDatabase.MIGRATION_3_4_CHANGE);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lnet/one97/storefront/room/CacheItemDatabase$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lnet/one97/storefront/room/CacheItemDatabase;", "getInstance", "(Landroid/content/Context;)Lnet/one97/storefront/room/CacheItemDatabase;", "", "deleteAllTables", "(Landroid/content/Context;)V", "", "busyTimeout$delegate", "Lkotlin/Lazy;", "getBusyTimeout", "()I", "busyTimeout", "LOCK", "Ljava/lang/Object;", "INSTANCE", "Lnet/one97/storefront/room/CacheItemDatabase;", "", "MIGRATION_1_2_CHANGE", "Ljava/lang/String;", "MIGRATION_2_3_CHANGE", "MIGRATION_3_4_CHANGE", "Llf2n1xp/AAnYcst;", "MIGRATION_1_2", "Llf2n1xp/AAnYcst;", "MIGRATION_2_3", "MIGRATION_3_4", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getBusyTimeout() {
            return ((Number) CacheItemDatabase.busyTimeout$delegate.getValue()).intValue();
        }

        public final void deleteAllTables(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            getInstance(context).clearAllTables();
        }

        public final CacheItemDatabase getInstance(Context context) {
            CacheItemDatabase cacheItemDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            CacheItemDatabase cacheItemDatabase2 = CacheItemDatabase.INSTANCE;
            if (cacheItemDatabase2 != null) {
                return cacheItemDatabase2;
            }
            synchronized (CacheItemDatabase.LOCK) {
                cacheItemDatabase = CacheItemDatabase.INSTANCE;
                if (cacheItemDatabase == null) {
                    Qq2TyU2J qq2TyU2JZDWsfFRp = androidx.room.H8UuVVi.eszJ2B0a(context, CacheItemDatabase.class, SFConstants.STOREFRONT_ITEM_DB).aXYSYCVY(CacheItemDatabase.MIGRATION_1_2, CacheItemDatabase.MIGRATION_2_3, CacheItemDatabase.MIGRATION_3_4).eszJ2B0a(new Qq2TyU2J.AAnYcst() { // from class: net.one97.storefront.room.CacheItemDatabase$Companion$getInstance$1$1
                        @Override // androidx.room.Qq2TyU2J.AAnYcst
                        public void onOpen(subv8.AAnYcst connection) {
                            Intrinsics.checkNotNullParameter(connection, "connection");
                            try {
                                CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
                                companion.getBusyTimeout();
                                subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + companion.getBusyTimeout());
                            } catch (Exception e10) {
                                Ac.HicDZW.zDWsfFRp(e10);
                            }
                        }
                    }).zDWsfFRp();
                    CacheItemDatabase.INSTANCE = (CacheItemDatabase) qq2TyU2JZDWsfFRp;
                    cacheItemDatabase = (CacheItemDatabase) qq2TyU2JZDWsfFRp;
                }
            }
            return cacheItemDatabase;
        }

        private Companion() {
        }
    }

    public abstract CacheItemDao cacheItemDao();

    public final void closeDB() {
        synchronized (LOCK) {
            try {
                CacheItemDatabase cacheItemDatabase = INSTANCE;
                if (cacheItemDatabase != null) {
                    cacheItemDatabase.close();
                    if (INSTANCE == cacheItemDatabase) {
                        INSTANCE = null;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract CTItemDao ctItemDao();

    public abstract SFRecentCacheItemDao sfRecentCacheItemDao();

    public abstract SFVerticalCacheDataDao sfVerticalCacheDataDao();
}
