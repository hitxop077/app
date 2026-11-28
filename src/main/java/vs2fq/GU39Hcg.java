package vs2fq;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements pg42gf77.LNd998w {
    public static final MY3jR pz7TsV = new MY3jR(null);
    public final Lazy fdmP9GD;
    public final pg42gf77.LNd998w.MY3jR gmzPK;
    public final Context njNibPNp;
    public final String vo5p9AUA;
    public boolean vskcqLTQ;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public XbU7b eszJ2B0a;

        public AAnYcst(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        public final void aXYSYCVY(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        public final XbU7b eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class RFQ3AA8 extends SQLiteOpenHelper implements AutoCloseable {
        public static final C2301RFQ3AA8 pz7TsV = new C2301RFQ3AA8(null);
        public final wksovz6.MY3jR fdmP9GD;
        public final pg42gf77.LNd998w.MY3jR gmzPK;
        public final Context njNibPNp;
        public final AAnYcst vo5p9AUA;
        public boolean vskcqLTQ;
        public boolean xINpNt2d;
        public final boolean zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public enum AAnYcst {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<AAnYcst> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public /* synthetic */ class LNd998w {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[AAnYcst.values().length];
                try {
                    iArr[AAnYcst.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AAnYcst.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AAnYcst.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AAnYcst.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AAnYcst.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class MY3jR extends RuntimeException {
            private final AAnYcst callbackName;
            private final Throwable cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst callbackName, Throwable cause) {
                super(cause);
                Intrinsics.checkNotNullParameter(callbackName, "callbackName");
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.callbackName = callbackName;
                this.cause = cause;
            }

            public final AAnYcst getCallbackName() {
                return this.callbackName;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: vs2fq.GU39Hcg$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class C2301RFQ3AA8 {
            public /* synthetic */ C2301RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final XbU7b eszJ2B0a(AAnYcst refHolder, SQLiteDatabase sqLiteDatabase) {
                Intrinsics.checkNotNullParameter(refHolder, "refHolder");
                Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                XbU7b xbU7bEszJ2B0a = refHolder.eszJ2B0a();
                if (xbU7bEszJ2B0a != null && xbU7bEszJ2B0a.yxejkub(sqLiteDatabase)) {
                    return xbU7bEszJ2B0a;
                }
                XbU7b xbU7b = new XbU7b(sqLiteDatabase);
                refHolder.aXYSYCVY(xbU7b);
                return xbU7b;
            }

            public C2301RFQ3AA8() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, String str, final AAnYcst dbRef, final pg42gf77.LNd998w.MY3jR callback, boolean z10) {
            String string;
            super(context, str, null, callback.eszJ2B0a, new DatabaseErrorHandler() { // from class: vs2fq.HicDZW
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    GU39Hcg.RFQ3AA8.ivfTYNl(callback, dbRef, sQLiteDatabase);
                }
            });
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dbRef, "dbRef");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.njNibPNp = context;
            this.vo5p9AUA = dbRef;
            this.gmzPK = callback;
            this.zYD7SXW6 = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = str;
            }
            this.fdmP9GD = new wksovz6.MY3jR(string, context.getCacheDir(), false);
        }

        public static final void ivfTYNl(pg42gf77.LNd998w.MY3jR mY3jR, AAnYcst aAnYcst, SQLiteDatabase sQLiteDatabase) {
            C2301RFQ3AA8 c2301rfq3aa8 = pz7TsV;
            Intrinsics.checkNotNull(sQLiteDatabase);
            mY3jR.eLbhX59K(c2301rfq3aa8.eszJ2B0a(aAnYcst, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                wksovz6.MY3jR.eLbhX59K(this.fdmP9GD, false, 1, null);
                super.close();
                this.vo5p9AUA.aXYSYCVY(null);
                this.vskcqLTQ = false;
            } finally {
                this.fdmP9GD.zDWsfFRp();
            }
        }

        public final XbU7b dUI84(SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            return pz7TsV.eszJ2B0a(this.vo5p9AUA, sqLiteDatabase);
        }

        public final SQLiteDatabase oZ7qYn(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                Intrinsics.checkNotNull(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            Intrinsics.checkNotNull(readableDatabase);
            return readableDatabase;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.xINpNt2d && this.gmzPK.eszJ2B0a != db2.getVersion()) {
                db2.setMaxSqlCacheSize(1);
            }
            try {
                this.gmzPK.aXYSYCVY(dUI84(db2));
            } catch (Throwable th2) {
                throw new MY3jR(AAnYcst.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.gmzPK.zDWsfFRp(dUI84(sqLiteDatabase));
            } catch (Throwable th2) {
                throw new MY3jR(AAnYcst.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.xINpNt2d) {
                try {
                    this.gmzPK.osx7Pl0E(dUI84(db2));
                } catch (Throwable th2) {
                    throw new MY3jR(AAnYcst.ON_OPEN, th2);
                }
            }
            this.vskcqLTQ = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            this.xINpNt2d = true;
            try {
                this.gmzPK.dUI84(dUI84(sqLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new MY3jR(AAnYcst.ON_UPGRADE, th2);
            }
        }

        public final pg42gf77.RFQ3AA8 osx7Pl0E(boolean z10) {
            pg42gf77.RFQ3AA8 rfq3aa8DUI84;
            try {
                this.fdmP9GD.aXYSYCVY((this.vskcqLTQ || getDatabaseName() == null) ? false : true);
                this.xINpNt2d = false;
                SQLiteDatabase sQLiteDatabaseRjljd6i = rjljd6i(z10);
                if (this.xINpNt2d) {
                    close();
                    rfq3aa8DUI84 = osx7Pl0E(z10);
                } else {
                    rfq3aa8DUI84 = dUI84(sQLiteDatabaseRjljd6i);
                }
                return rfq3aa8DUI84;
            } finally {
                this.fdmP9GD.zDWsfFRp();
            }
        }

        public final SQLiteDatabase rjljd6i(boolean z10) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.vskcqLTQ;
            if (databaseName != null && !z11 && (parentFile = this.njNibPNp.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    parentFile.toString();
                }
            }
            try {
                return oZ7qYn(z10);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return oZ7qYn(z10);
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof MY3jR) {
                        MY3jR mY3jR = (MY3jR) th;
                        Throwable cause = mY3jR.getCause();
                        int i10 = LNd998w.eszJ2B0a[mY3jR.getCallbackName().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                            throw cause;
                        }
                        if (i10 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.zYD7SXW6) {
                        throw th;
                    }
                    this.njNibPNp.deleteDatabase(databaseName);
                    try {
                        return oZ7qYn(z10);
                    } catch (MY3jR e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, aOrlEQzSQza.vrrbXgRASCefas);
            this.xINpNt2d = true;
            try {
                this.gmzPK.ivfTYNl(dUI84(sQLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new MY3jR(AAnYcst.ON_DOWNGRADE, th2);
            }
        }
    }

    public GU39Hcg(Context context, String str, pg42gf77.LNd998w.MY3jR callback, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = context;
        this.vo5p9AUA = str;
        this.gmzPK = callback;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z11;
        this.fdmP9GD = LazyKt.lazy(new Function0() { // from class: vs2fq.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.osx7Pl0E(this.njNibPNp);
            }
        });
    }

    public static final RFQ3AA8 osx7Pl0E(GU39Hcg gU39Hcg) {
        RFQ3AA8 rfq3aa8;
        if (gU39Hcg.vo5p9AUA == null || !gU39Hcg.zYD7SXW6) {
            rfq3aa8 = new RFQ3AA8(gU39Hcg.njNibPNp, gU39Hcg.vo5p9AUA, new AAnYcst(null), gU39Hcg.gmzPK, gU39Hcg.xINpNt2d);
        } else {
            rfq3aa8 = new RFQ3AA8(gU39Hcg.njNibPNp, new File(pg42gf77.AAnYcst.eszJ2B0a(gU39Hcg.njNibPNp), gU39Hcg.vo5p9AUA).getAbsolutePath(), new AAnYcst(null), gU39Hcg.gmzPK, gU39Hcg.xINpNt2d);
        }
        rfq3aa8.setWriteAheadLoggingEnabled(gU39Hcg.vskcqLTQ);
        return rfq3aa8;
    }

    @Override // pg42gf77.LNd998w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.fdmP9GD.isInitialized()) {
            ivfTYNl().close();
        }
    }

    @Override // pg42gf77.LNd998w
    public pg42gf77.RFQ3AA8 elpzZmY() {
        return ivfTYNl().osx7Pl0E(true);
    }

    @Override // pg42gf77.LNd998w
    public String getDatabaseName() {
        return this.vo5p9AUA;
    }

    public final RFQ3AA8 ivfTYNl() {
        return (RFQ3AA8) this.fdmP9GD.getValue();
    }

    @Override // pg42gf77.LNd998w
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.fdmP9GD.isInitialized()) {
            ivfTYNl().setWriteAheadLoggingEnabled(z10);
        }
        this.vskcqLTQ = z10;
    }
}
