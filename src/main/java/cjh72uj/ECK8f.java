package cjh72uj;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f extends SQLiteOpenHelper {
    public static final List ca3iT;
    public static final MY3jR dNE3s;
    public static final MY3jR fdmP9GD;
    public static final MY3jR i2VlO;
    public static final MY3jR pz7TsV;
    public static final MY3jR vskcqLTQ;
    public static final MY3jR xINpNt2d;
    public static final MY3jR zigsCJW;
    public final int njNibPNp;
    public boolean vo5p9AUA;
    public static final String gmzPK = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";
    public static int zYD7SXW6 = 7;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        MY3jR mY3jR = new MY3jR() { // from class: cjh72uj.O0DWnU
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                ECK8f.eszJ2B0a(sQLiteDatabase);
            }
        };
        xINpNt2d = mY3jR;
        MY3jR mY3jR2 = new MY3jR() { // from class: cjh72uj.QLaNltKD
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                ECK8f.rjljd6i(sQLiteDatabase);
            }
        };
        fdmP9GD = mY3jR2;
        MY3jR mY3jR3 = new MY3jR() { // from class: cjh72uj.YcaGN
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        vskcqLTQ = mY3jR3;
        MY3jR mY3jR4 = new MY3jR() { // from class: cjh72uj.CWlPQz9u
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                ECK8f.zPJpxWz(sQLiteDatabase);
            }
        };
        pz7TsV = mY3jR4;
        MY3jR mY3jR5 = new MY3jR() { // from class: cjh72uj.BgOcqi
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                ECK8f.dUI84(sQLiteDatabase);
            }
        };
        dNE3s = mY3jR5;
        MY3jR mY3jR6 = new MY3jR() { // from class: cjh72uj.FsJiNjAN
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        i2VlO = mY3jR6;
        MY3jR mY3jR7 = new MY3jR() { // from class: cjh72uj.Kuh1mAB7
            @Override // cjh72uj.ECK8f.MY3jR
            public final void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
                ECK8f.ivfTYNl(sQLiteDatabase);
            }
        };
        zigsCJW = mY3jR7;
        ca3iT = Arrays.asList(mY3jR, mY3jR2, mY3jR3, mY3jR4, mY3jR5, mY3jR6, mY3jR7);
    }

    public ECK8f(Context context, String str, int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.vo5p9AUA = false;
        this.njNibPNp = i10;
    }

    public static /* synthetic */ void dUI84(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(gmzPK);
    }

    public static /* synthetic */ void eszJ2B0a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void ivfTYNl(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void rjljd6i(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    public static /* synthetic */ void zPJpxWz(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.vo5p9AUA = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        q1ORKN(sQLiteDatabase, this.njNibPNp);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        q1ORKN(sQLiteDatabase, i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        qLLw0g(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        qLLw0g(sQLiteDatabase);
        uTIfLNK0(sQLiteDatabase, i10, i11);
    }

    public final void q1ORKN(SQLiteDatabase sQLiteDatabase, int i10) {
        qLLw0g(sQLiteDatabase);
        uTIfLNK0(sQLiteDatabase, 0, i10);
    }

    public final void qLLw0g(SQLiteDatabase sQLiteDatabase) {
        if (this.vo5p9AUA) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    public final void uTIfLNK0(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        List list = ca3iT;
        if (i11 <= list.size()) {
            while (i10 < i11) {
                ((MY3jR) ca3iT.get(i10)).eszJ2B0a(sQLiteDatabase);
                i10++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i10 + " to " + i11 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }
}
