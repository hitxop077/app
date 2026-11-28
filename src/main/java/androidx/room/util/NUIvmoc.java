package androidx.room.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public static final AAnYcst ivfTYNl = new AAnYcst(null);
    public final Map aXYSYCVY;
    public final Set eLbhX59K;
    public final String eszJ2B0a;
    public final Set zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc aXYSYCVY(subv8.AAnYcst connection, String tableName) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            return VI3TfJlk.dUI84(connection, tableName);
        }

        public final NUIvmoc eszJ2B0a(pg42gf77.RFQ3AA8 database, String tableName) {
            Intrinsics.checkNotNullParameter(database, "database");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            return aXYSYCVY(new androidx.room.driver.MY3jR(database), tableName);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final MY3jR ivfTYNl = new MY3jR(null);
        public final boolean aXYSYCVY;
        public final List eLbhX59K;
        public final String eszJ2B0a;
        public List zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public LNd998w(String name, boolean z10, List columns, List orders) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            Intrinsics.checkNotNullParameter(orders, "orders");
            this.eszJ2B0a = name;
            this.aXYSYCVY = z10;
            this.eLbhX59K = columns;
            this.zDWsfFRp = orders;
            List arrayList = orders;
            if (arrayList.isEmpty()) {
                int size = columns.size();
                arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add("ASC");
                }
            }
            this.zDWsfFRp = (List) arrayList;
        }

        public boolean equals(Object obj) {
            return O5Z56VT6.ivfTYNl(this, obj);
        }

        public int hashCode() {
            return O5Z56VT6.zPJpxWz(this);
        }

        public String toString() {
            return O5Z56VT6.mTWLV(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C0709MY3jR oZ7qYn = new C0709MY3jR(null);
        public final String aXYSYCVY;
        public final int dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final int osx7Pl0E;
        public final int zDWsfFRp;

        /* JADX INFO: renamed from: androidx.room.util.NUIvmoc$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0709MY3jR {
            public /* synthetic */ C0709MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0709MY3jR() {
            }
        }

        public MY3jR(String name, String type, boolean z10, int i10, String str, int i11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            this.eszJ2B0a = name;
            this.aXYSYCVY = type;
            this.eLbhX59K = z10;
            this.zDWsfFRp = i10;
            this.ivfTYNl = str;
            this.osx7Pl0E = i11;
            this.dUI84 = VI3TfJlk.eszJ2B0a(type);
        }

        public boolean equals(Object obj) {
            return O5Z56VT6.eLbhX59K(this, obj);
        }

        public final boolean eszJ2B0a() {
            return this.zDWsfFRp > 0;
        }

        public int hashCode() {
            return O5Z56VT6.oZ7qYn(this);
        }

        public String toString() {
            return O5Z56VT6.uYRSwDm(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final List ivfTYNl;
        public final List zDWsfFRp;

        public RFQ3AA8(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
            Intrinsics.checkNotNullParameter(referenceTable, "referenceTable");
            Intrinsics.checkNotNullParameter(onDelete, "onDelete");
            Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
            Intrinsics.checkNotNullParameter(columnNames, "columnNames");
            Intrinsics.checkNotNullParameter(referenceColumnNames, "referenceColumnNames");
            this.eszJ2B0a = referenceTable;
            this.aXYSYCVY = onDelete;
            this.eLbhX59K = onUpdate;
            this.zDWsfFRp = columnNames;
            this.ivfTYNl = referenceColumnNames;
        }

        public boolean equals(Object obj) {
            return O5Z56VT6.zDWsfFRp(this, obj);
        }

        public int hashCode() {
            return O5Z56VT6.rjljd6i(this);
        }

        public String toString() {
            return O5Z56VT6.yxejkub(this);
        }
    }

    public NUIvmoc(String name, Map columns, Set foreignKeys, Set set) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
        this.eszJ2B0a = name;
        this.aXYSYCVY = columns;
        this.eLbhX59K = foreignKeys;
        this.zDWsfFRp = set;
    }

    public static final NUIvmoc aXYSYCVY(subv8.AAnYcst aAnYcst, String str) {
        return ivfTYNl.aXYSYCVY(aAnYcst, str);
    }

    public static final NUIvmoc eszJ2B0a(pg42gf77.RFQ3AA8 rfq3aa8, String str) {
        return ivfTYNl.eszJ2B0a(rfq3aa8, str);
    }

    public boolean equals(Object obj) {
        return O5Z56VT6.osx7Pl0E(this, obj);
    }

    public int hashCode() {
        return O5Z56VT6.qLLw0g(this);
    }

    public String toString() {
        return O5Z56VT6.rJCQt16(this);
    }
}
