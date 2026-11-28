package bcbyb2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class T7aDR extends com.google.android.gms.internal.measurement.CPitRVD {
    public final /* synthetic */ Acgsei njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T7aDR(Acgsei acgsei, Context context, String str) {
        super(context, str, null, 1);
        this.njNibPNp = acgsei;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e10) {
            throw e10;
        } catch (SQLiteException unused) {
            this.njNibPNp.dUI84().gA0EO().eszJ2B0a("Opening the local database failed, dropping and recreating it");
            if (!this.njNibPNp.zza().getDatabasePath("google_app_measurement_local.db").delete()) {
                this.njNibPNp.dUI84().gA0EO().aXYSYCVY("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e11) {
                this.njNibPNp.dUI84().gA0EO().aXYSYCVY("Failed to open local database. Events will bypass local storage", e11);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AXWzg4r.aXYSYCVY(this.njNibPNp.dUI84(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        AXWzg4r.eLbhX59K(this.njNibPNp.dUI84(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", null);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
