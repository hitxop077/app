package androidx.room;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QLaNltKD extends pg42gf77.LNd998w.MY3jR {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public final String dUI84;
    public XbU7b eLbhX59K;
    public final AAnYcst ivfTYNl;
    public final String osx7Pl0E;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public final int version;

        public AAnYcst(int i10) {
            this.version = i10;
        }

        public abstract void createAllTables(pg42gf77.RFQ3AA8 rfq3aa8);

        public abstract void dropAllTables(pg42gf77.RFQ3AA8 rfq3aa8);

        public abstract void onCreate(pg42gf77.RFQ3AA8 rfq3aa8);

        public abstract void onOpen(pg42gf77.RFQ3AA8 rfq3aa8);

        public abstract void onPostMigrate(pg42gf77.RFQ3AA8 rfq3aa8);

        public abstract void onPreMigrate(pg42gf77.RFQ3AA8 rfq3aa8);

        public abstract RFQ3AA8 onValidateSchema(pg42gf77.RFQ3AA8 rfq3aa8);

        @Deprecated(message = "Use [onValidateSchema(SupportSQLiteDatabase)]")
        public void validateMigration(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMnnFu = db2.mnnFu("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z10 = false;
                if (cursorMnnFu.moveToFirst() && cursorMnnFu.getInt(0) == 0) {
                    z10 = true;
                }
                CloseableKt.closeFinally(cursorMnnFu, null);
                return z10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorMnnFu, th2);
                    throw th3;
                }
            }
        }

        public final boolean eLbhX59K(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMnnFu = db2.mnnFu("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z10 = false;
                if (cursorMnnFu.moveToFirst() && cursorMnnFu.getInt(0) != 0) {
                    z10 = true;
                }
                CloseableKt.closeFinally(cursorMnnFu, null);
                return z10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorMnnFu, th2);
                    throw th3;
                }
            }
        }

        public final void eszJ2B0a(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMnnFu = db2.mnnFu("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                while (cursorMnnFu.moveToNext()) {
                    String string = cursorMnnFu.getString(0);
                    Intrinsics.checkNotNull(string);
                    if (!StringsKt.startsWith$default(string, "sqlite_", false, 2, (Object) null) && !Intrinsics.areEqual(string, "android_metadata")) {
                        listCreateListBuilder.add(TuplesKt.to(string, Boolean.valueOf(Intrinsics.areEqual(cursorMnnFu.getString(1), SFConstants.VIEW))));
                    }
                }
                List<Pair> listBuild = CollectionsKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorMnnFu, null);
                for (Pair pair : listBuild) {
                    String str = (String) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        db2.qTUhfZ("DROP VIEW IF EXISTS " + str);
                    } else {
                        db2.qTUhfZ("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorMnnFu, th2);
                    throw th3;
                }
            }
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public final String aXYSYCVY;
        public final boolean eszJ2B0a;

        public RFQ3AA8(boolean z10, String str) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(XbU7b configuration, AAnYcst delegate, String identityHash, String legacyHash) {
        super(delegate.version);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
        this.zDWsfFRp = configuration.ivfTYNl;
        this.eLbhX59K = configuration;
        this.ivfTYNl = delegate;
        this.osx7Pl0E = identityHash;
        this.dUI84 = legacyHash;
    }

    @Override // pg42gf77.LNd998w.MY3jR
    public void aXYSYCVY(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.aXYSYCVY(db2);
    }

    @Override // pg42gf77.LNd998w.MY3jR
    public void dUI84(pg42gf77.RFQ3AA8 db2, int i10, int i11) {
        List listZDWsfFRp;
        Intrinsics.checkNotNullParameter(db2, "db");
        XbU7b xbU7b = this.eLbhX59K;
        if (xbU7b != null && (listZDWsfFRp = xbU7b.zDWsfFRp.zDWsfFRp(i10, i11)) != null) {
            this.ivfTYNl.onPreMigrate(db2);
            Iterator it2 = listZDWsfFRp.iterator();
            while (it2.hasNext()) {
                ((lf2n1xp.AAnYcst) it2.next()).migrate(new androidx.room.driver.MY3jR(db2));
            }
            RFQ3AA8 rfq3aa8OnValidateSchema = this.ivfTYNl.onValidateSchema(db2);
            if (rfq3aa8OnValidateSchema.eszJ2B0a) {
                this.ivfTYNl.onPostMigrate(db2);
                zPJpxWz(db2);
                return;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + rfq3aa8OnValidateSchema.aXYSYCVY);
            }
        }
        XbU7b xbU7b2 = this.eLbhX59K;
        if (xbU7b2 == null || xbU7b2.ivfTYNl(i10, i11)) {
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (xbU7b2.rtsRj) {
            oZ7qYn.eszJ2B0a(db2);
        } else {
            this.ivfTYNl.dropAllTables(db2);
        }
        List list = this.zDWsfFRp;
        if (list != null) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ((Qq2TyU2J.AAnYcst) it3.next()).onDestructiveMigration(db2);
            }
        }
        this.ivfTYNl.createAllTables(db2);
    }

    @Override // pg42gf77.LNd998w.MY3jR
    public void ivfTYNl(pg42gf77.RFQ3AA8 db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        dUI84(db2, i10, i11);
    }

    public final void oZ7qYn(pg42gf77.RFQ3AA8 rfq3aa8) {
        if (!oZ7qYn.eLbhX59K(rfq3aa8)) {
            RFQ3AA8 rfq3aa8OnValidateSchema = this.ivfTYNl.onValidateSchema(rfq3aa8);
            if (rfq3aa8OnValidateSchema.eszJ2B0a) {
                this.ivfTYNl.onPostMigrate(rfq3aa8);
                zPJpxWz(rfq3aa8);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + rfq3aa8OnValidateSchema.aXYSYCVY);
            }
        }
        Cursor cursorN40GqHTQ = rfq3aa8.n40GqHTQ(new pg42gf77.MY3jR("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorN40GqHTQ.moveToFirst() ? cursorN40GqHTQ.getString(0) : null;
            CloseableKt.closeFinally(cursorN40GqHTQ, null);
            if (Intrinsics.areEqual(this.osx7Pl0E, string) || Intrinsics.areEqual(this.dUI84, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.osx7Pl0E + ", found: " + string);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(cursorN40GqHTQ, th2);
                throw th3;
            }
        }
    }

    @Override // pg42gf77.LNd998w.MY3jR
    public void osx7Pl0E(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.osx7Pl0E(db2);
        oZ7qYn(db2);
        this.ivfTYNl.onOpen(db2);
        List list = this.zDWsfFRp;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((Qq2TyU2J.AAnYcst) it2.next()).onOpen(db2);
            }
        }
        this.eLbhX59K = null;
    }

    public final void rjljd6i(pg42gf77.RFQ3AA8 rfq3aa8) {
        rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    @Override // pg42gf77.LNd998w.MY3jR
    public void zDWsfFRp(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        boolean zAXYSYCVY = oZ7qYn.aXYSYCVY(db2);
        this.ivfTYNl.createAllTables(db2);
        if (!zAXYSYCVY) {
            RFQ3AA8 rfq3aa8OnValidateSchema = this.ivfTYNl.onValidateSchema(db2);
            if (!rfq3aa8OnValidateSchema.eszJ2B0a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + rfq3aa8OnValidateSchema.aXYSYCVY);
            }
        }
        zPJpxWz(db2);
        this.ivfTYNl.onCreate(db2);
        List list = this.zDWsfFRp;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((Qq2TyU2J.AAnYcst) it2.next()).onCreate(db2);
            }
        }
    }

    public final void zPJpxWz(pg42gf77.RFQ3AA8 rfq3aa8) {
        rjljd6i(rfq3aa8);
        rfq3aa8.qTUhfZ(QChIE25g.eszJ2B0a(this.osx7Pl0E));
    }
}
