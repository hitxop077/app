package androidx.room.support;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements pg42gf77.LNd998w, androidx.room.W7Cnq5 {
    public final MY3jR gmzPK;
    public final pg42gf77.LNd998w njNibPNp;
    public final androidx.room.support.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst implements pg42gf77.W7Cnq5 {
        public static final MY3jR pz7TsV = new MY3jR(null);
        public String[] fdmP9GD;
        public int[] gmzPK;
        public final String njNibPNp;
        public final androidx.room.support.AAnYcst vo5p9AUA;
        public byte[][] vskcqLTQ;
        public double[] xINpNt2d;
        public long[] zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public AAnYcst(String sql, androidx.room.support.AAnYcst autoCloser) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.njNibPNp = sql;
            this.vo5p9AUA = autoCloser;
            this.gmzPK = new int[0];
            this.zYD7SXW6 = new long[0];
            this.xINpNt2d = new double[0];
            this.fdmP9GD = new String[0];
            this.vskcqLTQ = new byte[0][];
        }

        private final void oZ7qYn(pg42gf77.N1vNRFSd n1vNRFSd) {
            int length = this.gmzPK.length;
            for (int i10 = 1; i10 < length; i10++) {
                int i11 = this.gmzPK[i10];
                if (i11 == 1) {
                    n1vNRFSd.sMxPLer(i10, this.zYD7SXW6[i10]);
                } else if (i11 == 2) {
                    n1vNRFSd.fk0tr(i10, this.xINpNt2d[i10]);
                } else if (i11 == 3) {
                    String str = this.fdmP9GD[i10];
                    Intrinsics.checkNotNull(str);
                    n1vNRFSd.oG3PNj(i10, str);
                } else if (i11 == 4) {
                    byte[] bArr = this.vskcqLTQ[i10];
                    Intrinsics.checkNotNull(bArr);
                    n1vNRFSd.c1pvtY(i10, bArr);
                } else if (i11 == 5) {
                    n1vNRFSd.eImdmIyv(i10);
                }
            }
        }

        public static final long q1ORKN(pg42gf77.W7Cnq5 obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            return obj.rOicYIrx();
        }

        public static final Unit qLLw0g(pg42gf77.W7Cnq5 statement) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            statement.execute();
            return Unit.INSTANCE;
        }

        public static final int uTIfLNK0(pg42gf77.W7Cnq5 obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            return obj.hOK23P5();
        }

        public static final Object yxejkub(AAnYcst aAnYcst, Function1 function1, pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            pg42gf77.W7Cnq5 w7Cnq5M8rcW6 = db2.m8rcW6(aAnYcst.njNibPNp);
            aAnYcst.oZ7qYn(w7Cnq5M8rcW6);
            return function1.invoke(w7Cnq5M8rcW6);
        }

        @Override // pg42gf77.N1vNRFSd
        public void c1pvtY(int i10, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            zPJpxWz(4, i10);
            this.gmzPK[i10] = 4;
            this.vskcqLTQ[i10] = value;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            rjljd6i();
        }

        @Override // pg42gf77.N1vNRFSd
        public void eImdmIyv(int i10) {
            zPJpxWz(5, i10);
            this.gmzPK[i10] = 5;
        }

        @Override // pg42gf77.W7Cnq5
        public void execute() {
            uYRSwDm(new Function1() { // from class: androidx.room.support.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.AAnYcst.qLLw0g((pg42gf77.W7Cnq5) obj);
                }
            });
        }

        @Override // pg42gf77.N1vNRFSd
        public void fk0tr(int i10, double d10) {
            zPJpxWz(2, i10);
            this.gmzPK[i10] = 2;
            this.xINpNt2d[i10] = d10;
        }

        @Override // pg42gf77.W7Cnq5
        public int hOK23P5() {
            return ((Number) uYRSwDm(new Function1() { // from class: androidx.room.support.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(W7Cnq5.AAnYcst.uTIfLNK0((pg42gf77.W7Cnq5) obj));
                }
            })).intValue();
        }

        @Override // pg42gf77.N1vNRFSd
        public void oG3PNj(int i10, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            zPJpxWz(3, i10);
            this.gmzPK[i10] = 3;
            this.fdmP9GD[i10] = value;
        }

        @Override // pg42gf77.W7Cnq5
        public long rOicYIrx() {
            return ((Number) uYRSwDm(new Function1() { // from class: androidx.room.support.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(W7Cnq5.AAnYcst.q1ORKN((pg42gf77.W7Cnq5) obj));
                }
            })).longValue();
        }

        public void rjljd6i() {
            this.gmzPK = new int[0];
            this.zYD7SXW6 = new long[0];
            this.xINpNt2d = new double[0];
            this.fdmP9GD = new String[0];
            this.vskcqLTQ = new byte[0][];
        }

        @Override // pg42gf77.N1vNRFSd
        public void sMxPLer(int i10, long j10) {
            zPJpxWz(1, i10);
            this.gmzPK[i10] = 1;
            this.zYD7SXW6[i10] = j10;
        }

        public final Object uYRSwDm(final Function1 function1) {
            return this.vo5p9AUA.oZ7qYn(new Function1() { // from class: androidx.room.support.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.AAnYcst.yxejkub(this.njNibPNp, function1, (pg42gf77.RFQ3AA8) obj);
                }
            });
        }

        public final void zPJpxWz(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.gmzPK;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                this.gmzPK = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.zYD7SXW6;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                    this.zYD7SXW6 = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.xINpNt2d;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
                    this.xINpNt2d = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.fdmP9GD;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.fdmP9GD = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.vskcqLTQ;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
                this.vskcqLTQ = (byte[][]) objArrCopyOf2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR implements pg42gf77.RFQ3AA8 {
        public final androidx.room.support.AAnYcst njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
            public static final AAnYcst INSTANCE = new AAnYcst();

            public AAnYcst() {
                super(1, pg42gf77.RFQ3AA8.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(pg42gf77.RFQ3AA8 p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                return Boolean.valueOf(p10.jG8vLKI());
            }
        }

        public MY3jR(androidx.room.support.AAnYcst autoCloser) {
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.njNibPNp = autoCloser;
        }

        public static final Unit oZ7qYn(String str, pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ(str);
            return Unit.INSTANCE;
        }

        public static final int q1ORKN(String str, int i10, ContentValues contentValues, String str2, Object[] objArr, pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            return db2.o8XBpFs(str, i10, contentValues, str2, objArr);
        }

        public static final Object qLLw0g(pg42gf77.RFQ3AA8 it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return null;
        }

        public static final Unit rjljd6i(String str, Object[] objArr, pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.vZ7b2(str, objArr);
            return Unit.INSTANCE;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.njNibPNp.osx7Pl0E();
        }

        @Override // pg42gf77.RFQ3AA8
        public void dhljW() {
            try {
                this.njNibPNp.zPJpxWz().dhljW();
            } catch (Throwable th2) {
                this.njNibPNp.dUI84();
                throw th2;
            }
        }

        @Override // pg42gf77.RFQ3AA8
        public String getPath() {
            return (String) this.njNibPNp.oZ7qYn(new PropertyReference1Impl() { // from class: androidx.room.support.W7Cnq5.MY3jR.LNd998w
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((pg42gf77.RFQ3AA8) obj).getPath();
                }
            });
        }

        @Override // pg42gf77.RFQ3AA8
        public void i8UtiT() {
            pg42gf77.RFQ3AA8 rfq3aa8Rjljd6i = this.njNibPNp.rjljd6i();
            Intrinsics.checkNotNull(rfq3aa8Rjljd6i);
            rfq3aa8Rjljd6i.i8UtiT();
        }

        @Override // pg42gf77.RFQ3AA8
        public boolean isOpen() {
            pg42gf77.RFQ3AA8 rfq3aa8Rjljd6i = this.njNibPNp.rjljd6i();
            if (rfq3aa8Rjljd6i != null) {
                return rfq3aa8Rjljd6i.isOpen();
            }
            return false;
        }

        @Override // pg42gf77.RFQ3AA8
        public boolean jG8vLKI() {
            if (this.njNibPNp.rjljd6i() == null) {
                return false;
            }
            return ((Boolean) this.njNibPNp.oZ7qYn(AAnYcst.INSTANCE)).booleanValue();
        }

        @Override // pg42gf77.RFQ3AA8
        public pg42gf77.W7Cnq5 m8rcW6(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return new AAnYcst(sql, this.njNibPNp);
        }

        @Override // pg42gf77.RFQ3AA8
        public Cursor mnnFu(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new RFQ3AA8(this.njNibPNp.zPJpxWz().mnnFu(query), this.njNibPNp);
            } catch (Throwable th2) {
                this.njNibPNp.dUI84();
                throw th2;
            }
        }

        @Override // pg42gf77.RFQ3AA8
        public Cursor n40GqHTQ(pg42gf77.XbU7b query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new RFQ3AA8(this.njNibPNp.zPJpxWz().n40GqHTQ(query), this.njNibPNp);
            } catch (Throwable th2) {
                this.njNibPNp.dUI84();
                throw th2;
            }
        }

        @Override // pg42gf77.RFQ3AA8
        public int o8XBpFs(final String table, final int i10, final ContentValues values, final String str, final Object[] objArr) {
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            return ((Number) this.njNibPNp.oZ7qYn(new Function1() { // from class: androidx.room.support.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(W7Cnq5.MY3jR.q1ORKN(table, i10, values, str, objArr, (pg42gf77.RFQ3AA8) obj));
                }
            })).intValue();
        }

        @Override // pg42gf77.RFQ3AA8
        public Cursor oFBLnx7(pg42gf77.XbU7b query, CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new RFQ3AA8(this.njNibPNp.zPJpxWz().oFBLnx7(query, cancellationSignal), this.njNibPNp);
            } catch (Throwable th2) {
                this.njNibPNp.dUI84();
                throw th2;
            }
        }

        @Override // pg42gf77.RFQ3AA8
        public void pYrsb() {
            try {
                pg42gf77.RFQ3AA8 rfq3aa8Rjljd6i = this.njNibPNp.rjljd6i();
                Intrinsics.checkNotNull(rfq3aa8Rjljd6i);
                rfq3aa8Rjljd6i.pYrsb();
            } finally {
                this.njNibPNp.dUI84();
            }
        }

        @Override // pg42gf77.RFQ3AA8
        public void qTUhfZ(final String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.njNibPNp.oZ7qYn(new Function1() { // from class: androidx.room.support.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.MY3jR.oZ7qYn(sql, (pg42gf77.RFQ3AA8) obj);
                }
            });
        }

        @Override // pg42gf77.RFQ3AA8
        public boolean roOlr() {
            return ((Boolean) this.njNibPNp.oZ7qYn(new PropertyReference1Impl() { // from class: androidx.room.support.W7Cnq5.MY3jR.RFQ3AA8
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((pg42gf77.RFQ3AA8) obj).roOlr());
                }
            })).booleanValue();
        }

        @Override // pg42gf77.RFQ3AA8
        public List sVizei() {
            return (List) this.njNibPNp.oZ7qYn(new PropertyReference1Impl() { // from class: androidx.room.support.W7Cnq5.MY3jR.MY3jR
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((pg42gf77.RFQ3AA8) obj).sVizei();
                }
            });
        }

        @Override // pg42gf77.RFQ3AA8
        public void vZ7b2(final String sql, final Object[] bindArgs) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
            this.njNibPNp.oZ7qYn(new Function1() { // from class: androidx.room.support.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.MY3jR.rjljd6i(sql, bindArgs, (pg42gf77.RFQ3AA8) obj);
                }
            });
        }

        @Override // pg42gf77.RFQ3AA8
        public void ydGaB1bU() {
            try {
                this.njNibPNp.zPJpxWz().ydGaB1bU();
            } catch (Throwable th2) {
                this.njNibPNp.dUI84();
                throw th2;
            }
        }

        public final void zPJpxWz() {
            this.njNibPNp.oZ7qYn(new Function1() { // from class: androidx.room.support.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.MY3jR.qLLw0g((pg42gf77.RFQ3AA8) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 implements Cursor, AutoCloseable {
        public final Cursor njNibPNp;
        public final androidx.room.support.AAnYcst vo5p9AUA;

        public RFQ3AA8(Cursor delegate, androidx.room.support.AAnYcst autoCloser) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.njNibPNp = delegate;
            this.vo5p9AUA = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.njNibPNp.close();
            this.vo5p9AUA.dUI84();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.njNibPNp.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.njNibPNp.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.njNibPNp.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.njNibPNp.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.njNibPNp.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.njNibPNp.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.njNibPNp.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.njNibPNp.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.njNibPNp.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.njNibPNp.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.njNibPNp.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.njNibPNp.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.njNibPNp.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.njNibPNp.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.njNibPNp.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.njNibPNp.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.njNibPNp.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.njNibPNp.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.njNibPNp.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.njNibPNp.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.njNibPNp.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.njNibPNp.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.njNibPNp.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.njNibPNp.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.njNibPNp.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.njNibPNp.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.njNibPNp.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.njNibPNp.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.njNibPNp.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.njNibPNp.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.njNibPNp.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.njNibPNp.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.njNibPNp.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.njNibPNp.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.njNibPNp.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.njNibPNp.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.njNibPNp.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.njNibPNp.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.njNibPNp.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.njNibPNp.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public W7Cnq5(pg42gf77.LNd998w delegate, androidx.room.support.AAnYcst autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.njNibPNp = delegate;
        this.vo5p9AUA = autoCloser;
        this.gmzPK = new MY3jR(autoCloser);
        autoCloser.q1ORKN(getDelegate());
    }

    @Override // pg42gf77.LNd998w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.gmzPK.close();
    }

    @Override // pg42gf77.LNd998w
    public pg42gf77.RFQ3AA8 elpzZmY() {
        this.gmzPK.zPJpxWz();
        return this.gmzPK;
    }

    public final androidx.room.support.AAnYcst eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // pg42gf77.LNd998w
    public String getDatabaseName() {
        return this.njNibPNp.getDatabaseName();
    }

    @Override // androidx.room.W7Cnq5
    public pg42gf77.LNd998w getDelegate() {
        return this.njNibPNp;
    }

    @Override // pg42gf77.LNd998w
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.njNibPNp.setWriteAheadLoggingEnabled(z10);
    }
}
