package androidx.room.driver;

import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import pg42gf77.W7Cnq5;
import pg42gf77.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd implements subv8.LNd998w {
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public boolean gmzPK;
    public final pg42gf77.RFQ3AA8 njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public static final MY3jR zigsCJW = new MY3jR(null);
        public byte[][] dNE3s;
        public long[] fdmP9GD;
        public Cursor i2VlO;
        public String[] pz7TsV;
        public double[] vskcqLTQ;
        public int[] xINpNt2d;

        /* JADX INFO: renamed from: androidx.room.driver.N1vNRFSd$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0699AAnYcst implements XbU7b {
            public C0699AAnYcst() {
            }

            @Override // pg42gf77.XbU7b
            public int eszJ2B0a() {
                return AAnYcst.this.xINpNt2d.length;
            }

            @Override // pg42gf77.XbU7b
            public String ivfTYNl() {
                return AAnYcst.this.ivfTYNl();
            }

            @Override // pg42gf77.XbU7b
            public void osx7Pl0E(pg42gf77.N1vNRFSd statement) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                int length = AAnYcst.this.xINpNt2d.length;
                for (int i10 = 1; i10 < length; i10++) {
                    int i11 = AAnYcst.this.xINpNt2d[i10];
                    if (i11 == 1) {
                        statement.sMxPLer(i10, AAnYcst.this.fdmP9GD[i10]);
                    } else if (i11 == 2) {
                        statement.fk0tr(i10, AAnYcst.this.vskcqLTQ[i10]);
                    } else if (i11 == 3) {
                        String str = AAnYcst.this.pz7TsV[i10];
                        Intrinsics.checkNotNull(str);
                        statement.oG3PNj(i10, str);
                    } else if (i11 == 4) {
                        byte[] bArr = AAnYcst.this.dNE3s[i10];
                        Intrinsics.checkNotNull(bArr);
                        statement.c1pvtY(i10, bArr);
                    } else if (i11 == 5) {
                        statement.eImdmIyv(i10);
                    }
                }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(pg42gf77.RFQ3AA8 db2, String sql) {
            super(db2, sql, null);
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.xINpNt2d = new int[0];
            this.fdmP9GD = new long[0];
            this.vskcqLTQ = new double[0];
            this.pz7TsV = new String[0];
            this.dNE3s = new byte[0][];
        }

        @Override // subv8.LNd998w
        public void c1pvtY(int i10, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            dUI84();
            uYRSwDm(4, i10);
            this.xINpNt2d[i10] = 4;
            this.dNE3s[i10] = value;
        }

        @Override // subv8.LNd998w, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                uTIfLNK0();
                reset();
            }
            osx7Pl0E(true);
        }

        @Override // subv8.LNd998w
        public void eImdmIyv(int i10) {
            dUI84();
            uYRSwDm(5, i10);
            this.xINpNt2d[i10] = 5;
        }

        @Override // subv8.LNd998w
        public void fk0tr(int i10, double d10) {
            dUI84();
            uYRSwDm(2, i10);
            this.xINpNt2d[i10] = 2;
            this.vskcqLTQ[i10] = d10;
        }

        @Override // subv8.LNd998w
        public byte[] getBlob(int i10) {
            dUI84();
            Cursor cursorJAM6dcNA = jAM6dcNA();
            rJCQt16(cursorJAM6dcNA, i10);
            byte[] blob = cursorJAM6dcNA.getBlob(i10);
            Intrinsics.checkNotNullExpressionValue(blob, "getBlob(...)");
            return blob;
        }

        @Override // subv8.LNd998w
        public int getColumnCount() {
            dUI84();
            yxejkub();
            Cursor cursor = this.i2VlO;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // subv8.LNd998w
        public String getColumnName(int i10) {
            dUI84();
            yxejkub();
            Cursor cursor = this.i2VlO;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            rJCQt16(cursor, i10);
            String columnName = cursor.getColumnName(i10);
            Intrinsics.checkNotNullExpressionValue(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // subv8.LNd998w
        public double getDouble(int i10) {
            dUI84();
            Cursor cursorJAM6dcNA = jAM6dcNA();
            rJCQt16(cursorJAM6dcNA, i10);
            return cursorJAM6dcNA.getDouble(i10);
        }

        @Override // subv8.LNd998w
        public long getLong(int i10) {
            dUI84();
            Cursor cursorJAM6dcNA = jAM6dcNA();
            rJCQt16(cursorJAM6dcNA, i10);
            return cursorJAM6dcNA.getLong(i10);
        }

        @Override // subv8.LNd998w
        public boolean iQJlO() {
            dUI84();
            yxejkub();
            Cursor cursor = this.i2VlO;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // subv8.LNd998w
        public boolean isNull(int i10) {
            dUI84();
            Cursor cursorJAM6dcNA = jAM6dcNA();
            rJCQt16(cursorJAM6dcNA, i10);
            return cursorJAM6dcNA.isNull(i10);
        }

        public final Cursor jAM6dcNA() {
            Cursor cursor = this.i2VlO;
            if (cursor != null) {
                return cursor;
            }
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public void mdZSo(int i10, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            dUI84();
            uYRSwDm(3, i10);
            this.xINpNt2d[i10] = 3;
            this.pz7TsV[i10] = value;
        }

        public final void rJCQt16(Cursor cursor, int i10) {
            if (i10 < 0 || i10 >= cursor.getColumnCount()) {
                subv8.MY3jR.aXYSYCVY(25, "column index out of range");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public void reset() {
            dUI84();
            Cursor cursor = this.i2VlO;
            if (cursor != null) {
                cursor.close();
            }
            this.i2VlO = null;
        }

        @Override // subv8.LNd998w
        public void sMxPLer(int i10, long j10) {
            dUI84();
            uYRSwDm(1, i10);
            this.xINpNt2d[i10] = 1;
            this.fdmP9GD[i10] = j10;
        }

        public void uTIfLNK0() {
            dUI84();
            this.xINpNt2d = new int[0];
            this.fdmP9GD = new long[0];
            this.vskcqLTQ = new double[0];
            this.pz7TsV = new String[0];
            this.dNE3s = new byte[0][];
        }

        public final void uYRSwDm(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.xINpNt2d;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                this.xINpNt2d = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.fdmP9GD;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                    this.fdmP9GD = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.vskcqLTQ;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
                    this.vskcqLTQ = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.pz7TsV;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.pz7TsV = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.dNE3s;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
                this.dNE3s = (byte[][]) objArrCopyOf2;
            }
        }

        @Override // subv8.LNd998w
        public String xtQACAHT(int i10) {
            dUI84();
            Cursor cursorJAM6dcNA = jAM6dcNA();
            rJCQt16(cursorJAM6dcNA, i10);
            String string = cursorJAM6dcNA.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public final void yxejkub() {
            if (this.i2VlO == null) {
                this.i2VlO = eszJ2B0a().n40GqHTQ(new C0699AAnYcst());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            int iELbhX59K = eLbhX59K(sql);
            if (iELbhX59K < 0 || iELbhX59K > sql.length()) {
                return null;
            }
            String strSubstring = sql.substring(iELbhX59K, Math.min(iELbhX59K + 3, sql.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        public final int eLbhX59K(String str) {
            String str2;
            int i10;
            int length = str.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i11 = 0;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                if (Intrinsics.compare((int) cCharAt, 32) <= 0) {
                    i11++;
                } else {
                    if (cCharAt != '-') {
                        str2 = str;
                        if (cCharAt == '/') {
                            int iIndexOf$default = i11 + 1;
                            if (str2.charAt(iIndexOf$default) == '*') {
                                do {
                                    String str3 = str2;
                                    iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '*', iIndexOf$default + 1, false, 4, (Object) null);
                                    str2 = str3;
                                    if (iIndexOf$default >= 0) {
                                        i10 = iIndexOf$default + 1;
                                        if (i10 >= length) {
                                            break;
                                        }
                                    } else {
                                        return -1;
                                    }
                                } while (str2.charAt(i10) != '/');
                                i11 = iIndexOf$default + 2;
                                str = str2;
                            }
                        }
                        return i11;
                    }
                    if (str.charAt(i11 + 1) != '-') {
                        return i11;
                    }
                    str2 = str;
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str2, '\n', i11 + 2, false, 4, (Object) null);
                    if (iIndexOf$default2 < 0) {
                        return -1;
                    }
                    i11 = iIndexOf$default2 + 1;
                    str = str2;
                }
            }
            return -1;
        }

        public final N1vNRFSd eszJ2B0a(pg42gf77.RFQ3AA8 db2, String sql) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            String upperCase = StringsKt.trim((CharSequence) sql).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strAXYSYCVY = aXYSYCVY(upperCase);
            if (strAXYSYCVY == null) {
                return new RFQ3AA8(db2, sql);
            }
            return zDWsfFRp(strAXYSYCVY) ? new AAnYcst(db2, sql) : new RFQ3AA8(db2, sql);
        }

        public final boolean zDWsfFRp(String str) {
            int iHashCode = str.hashCode();
            if (iHashCode == 79487) {
                return str.equals("PRA");
            }
            if (iHashCode != 81978) {
                return iHashCode == 85954 && str.equals("WIT");
            }
            return str.equals("SEL");
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(pg42gf77.RFQ3AA8 rfq3aa8, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(rfq3aa8, str);
    }

    public final void dUI84() {
        if (this.gmzPK) {
            subv8.MY3jR.aXYSYCVY(21, "statement is closed");
            throw new KotlinNothingValueException();
        }
    }

    public final pg42gf77.RFQ3AA8 eszJ2B0a() {
        return this.njNibPNp;
    }

    public final boolean isClosed() {
        return this.gmzPK;
    }

    public final String ivfTYNl() {
        return this.vo5p9AUA;
    }

    public final void osx7Pl0E(boolean z10) {
        this.gmzPK = z10;
    }

    public N1vNRFSd(pg42gf77.RFQ3AA8 rfq3aa8, String str) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = str;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends N1vNRFSd {
        public final W7Cnq5 xINpNt2d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(pg42gf77.RFQ3AA8 db2, String sql) {
            super(db2, sql, null);
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.xINpNt2d = db2.m8rcW6(sql);
        }

        @Override // subv8.LNd998w
        public void c1pvtY(int i10, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            dUI84();
            this.xINpNt2d.c1pvtY(i10, value);
        }

        @Override // subv8.LNd998w, java.lang.AutoCloseable
        public void close() throws IOException {
            this.xINpNt2d.close();
            osx7Pl0E(true);
        }

        @Override // subv8.LNd998w
        public void eImdmIyv(int i10) {
            dUI84();
            this.xINpNt2d.eImdmIyv(i10);
        }

        @Override // subv8.LNd998w
        public void fk0tr(int i10, double d10) {
            dUI84();
            this.xINpNt2d.fk0tr(i10, d10);
        }

        @Override // subv8.LNd998w
        public byte[] getBlob(int i10) {
            dUI84();
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public int getColumnCount() {
            dUI84();
            return 0;
        }

        @Override // subv8.LNd998w
        public String getColumnName(int i10) {
            dUI84();
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public double getDouble(int i10) {
            dUI84();
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public long getLong(int i10) {
            dUI84();
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public boolean iQJlO() {
            dUI84();
            this.xINpNt2d.execute();
            return false;
        }

        @Override // subv8.LNd998w
        public boolean isNull(int i10) {
            dUI84();
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public void mdZSo(int i10, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            dUI84();
            this.xINpNt2d.oG3PNj(i10, value);
        }

        @Override // subv8.LNd998w
        public void sMxPLer(int i10, long j10) {
            dUI84();
            this.xINpNt2d.sMxPLer(i10, j10);
        }

        @Override // subv8.LNd998w
        public String xtQACAHT(int i10) {
            dUI84();
            subv8.MY3jR.aXYSYCVY(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public void reset() {
        }
    }
}
