package vs2fq;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XbU7b implements pg42gf77.RFQ3AA8 {
    public static final Lazy fdmP9GD;
    public static final Lazy xINpNt2d;
    public final SQLiteDatabase njNibPNp;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final String[] gmzPK = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] zYD7SXW6 = new String[0];

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Method eLbhX59K() {
            return (Method) XbU7b.fdmP9GD.getValue();
        }

        public final Method zDWsfFRp() {
            return (Method) XbU7b.xINpNt2d.getValue();
        }

        public MY3jR() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        xINpNt2d = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: vs2fq.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.uTIfLNK0();
            }
        });
        fdmP9GD = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: vs2fq.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.qLLw0g();
            }
        });
    }

    public XbU7b(SQLiteDatabase delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.njNibPNp = delegate;
    }

    public static final Cursor jAM6dcNA(Function4 function4, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) function4.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    public static final Method qLLw0g() {
        Class<?> returnType;
        try {
            Method methodZDWsfFRp = vo5p9AUA.zDWsfFRp();
            if (methodZDWsfFRp == null || (returnType = methodZDWsfFRp.getReturnType()) == null) {
                return null;
            }
            Class cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final SQLiteCursor rJCQt16(pg42gf77.XbU7b xbU7b, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNull(sQLiteQuery);
        xbU7b.osx7Pl0E(new Lx1jI(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    public static final Cursor rtsRj(pg42gf77.XbU7b xbU7b, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNull(sQLiteQuery);
        xbU7b.osx7Pl0E(new Lx1jI(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    public static final Method uTIfLNK0() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // pg42gf77.RFQ3AA8
    public void cSo0B() throws IllegalAccessException, InvocationTargetException {
        uYRSwDm(null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.close();
    }

    @Override // pg42gf77.RFQ3AA8
    public void dhljW() {
        this.njNibPNp.beginTransactionNonExclusive();
    }

    @Override // pg42gf77.RFQ3AA8
    public String getPath() {
        return this.njNibPNp.getPath();
    }

    @Override // pg42gf77.RFQ3AA8
    public void i8UtiT() {
        this.njNibPNp.setTransactionSuccessful();
    }

    @Override // pg42gf77.RFQ3AA8
    public boolean isOpen() {
        return this.njNibPNp.isOpen();
    }

    @Override // pg42gf77.RFQ3AA8
    public boolean jG8vLKI() {
        return this.njNibPNp.inTransaction();
    }

    @Override // pg42gf77.RFQ3AA8
    public pg42gf77.W7Cnq5 m8rcW6(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.njNibPNp.compileStatement(sql);
        Intrinsics.checkNotNullExpressionValue(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new Bv3FS(sQLiteStatementCompileStatement);
    }

    @Override // pg42gf77.RFQ3AA8
    public Cursor mnnFu(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return n40GqHTQ(new pg42gf77.MY3jR(query));
    }

    @Override // pg42gf77.RFQ3AA8
    public Cursor n40GqHTQ(final pg42gf77.XbU7b query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final Function4 function4 = new Function4() { // from class: vs2fq.AAnYcst
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return XbU7b.rJCQt16(query, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
            }
        };
        Cursor cursorRawQueryWithFactory = this.njNibPNp.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: vs2fq.RFQ3AA8
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return XbU7b.jAM6dcNA(function4, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.ivfTYNl(), zYD7SXW6, null);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // pg42gf77.RFQ3AA8
    public int o8XBpFs(String table, int i10, ContentValues values, String str, Object[] objArr) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE ");
        sb2.append(gmzPK[i10]);
        sb2.append(table);
        sb2.append(" SET ");
        int i11 = 0;
        for (String str2 : values.keySet()) {
            sb2.append(i11 > 0 ? "," : "");
            sb2.append(str2);
            objArr2[i11] = values.get(str2);
            sb2.append("=?");
            i11++;
        }
        if (objArr != null) {
            for (int i12 = size; i12 < length; i12++) {
                objArr2[i12] = objArr[i12 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        pg42gf77.W7Cnq5 w7Cnq5M8rcW6 = m8rcW6(sb2.toString());
        pg42gf77.MY3jR.gmzPK.aXYSYCVY(w7Cnq5M8rcW6, objArr2);
        return w7Cnq5M8rcW6.hOK23P5();
    }

    @Override // pg42gf77.RFQ3AA8
    public Cursor oFBLnx7(final pg42gf77.XbU7b query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        SQLiteDatabase sQLiteDatabase = this.njNibPNp;
        SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: vs2fq.MY3jR
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return XbU7b.rtsRj(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        String strIvfTYNl = query.ivfTYNl();
        String[] strArr = zYD7SXW6;
        Intrinsics.checkNotNull(cancellationSignal);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, strIvfTYNl, strArr, null, cancellationSignal);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // pg42gf77.RFQ3AA8
    public void pYrsb() {
        this.njNibPNp.endTransaction();
    }

    public void q1ORKN(SQLiteTransactionListener transactionListener) {
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        this.njNibPNp.beginTransactionWithListener(transactionListener);
    }

    @Override // pg42gf77.RFQ3AA8
    public void qTUhfZ(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        this.njNibPNp.execSQL(sql);
    }

    @Override // pg42gf77.RFQ3AA8
    public boolean roOlr() {
        return this.njNibPNp.isWriteAheadLoggingEnabled();
    }

    @Override // pg42gf77.RFQ3AA8
    public List sVizei() {
        return this.njNibPNp.getAttachedDbs();
    }

    public final void uYRSwDm(SQLiteTransactionListener sQLiteTransactionListener) throws IllegalAccessException, InvocationTargetException {
        MY3jR mY3jR = vo5p9AUA;
        if (mY3jR.eLbhX59K() == null || mY3jR.zDWsfFRp() == null) {
            if (sQLiteTransactionListener != null) {
                q1ORKN(sQLiteTransactionListener);
                return;
            } else {
                ydGaB1bU();
                return;
            }
        }
        Method methodELbhX59K = mY3jR.eLbhX59K();
        Intrinsics.checkNotNull(methodELbhX59K);
        Method methodZDWsfFRp = mY3jR.zDWsfFRp();
        Intrinsics.checkNotNull(methodZDWsfFRp);
        Object objInvoke = methodZDWsfFRp.invoke(this.njNibPNp, null);
        if (objInvoke == null) {
            throw new IllegalStateException("Required value was null.");
        }
        methodELbhX59K.invoke(objInvoke, 0, sQLiteTransactionListener, 0, null);
    }

    @Override // pg42gf77.RFQ3AA8
    public void vZ7b2(String sql, Object[] bindArgs) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        this.njNibPNp.execSQL(sql, bindArgs);
    }

    @Override // pg42gf77.RFQ3AA8
    public void ydGaB1bU() {
        this.njNibPNp.beginTransaction();
    }

    public final boolean yxejkub(SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, DxFIWmn.eGG);
        return Intrinsics.areEqual(this.njNibPNp, sQLiteDatabase);
    }
}
