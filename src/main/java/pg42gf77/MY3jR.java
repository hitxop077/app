package pg42gf77;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements XbU7b {
    public static final C2187MY3jR gmzPK = new C2187MY3jR(null);
    public final String njNibPNp;
    public final Object[] vo5p9AUA;

    /* JADX INFO: renamed from: pg42gf77.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2187MY3jR {
        public /* synthetic */ C2187MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(N1vNRFSd statement, Object[] objArr) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                eszJ2B0a(statement, i10, obj);
            }
        }

        public final void eszJ2B0a(N1vNRFSd n1vNRFSd, int i10, Object obj) {
            if (obj == null) {
                n1vNRFSd.eImdmIyv(i10);
                return;
            }
            if (obj instanceof byte[]) {
                n1vNRFSd.c1pvtY(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                n1vNRFSd.fk0tr(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                n1vNRFSd.fk0tr(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                n1vNRFSd.sMxPLer(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                n1vNRFSd.sMxPLer(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                n1vNRFSd.sMxPLer(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                n1vNRFSd.sMxPLer(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                n1vNRFSd.oG3PNj(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                n1vNRFSd.sMxPLer(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public C2187MY3jR() {
        }
    }

    public MY3jR(String query, Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.njNibPNp = query;
        this.vo5p9AUA = objArr;
    }

    @Override // pg42gf77.XbU7b
    public int eszJ2B0a() {
        Object[] objArr = this.vo5p9AUA;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @Override // pg42gf77.XbU7b
    public String ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // pg42gf77.XbU7b
    public void osx7Pl0E(N1vNRFSd statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        gmzPK.aXYSYCVY(statement, this.vo5p9AUA);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MY3jR(String query) {
        this(query, null);
        Intrinsics.checkNotNullParameter(query, "query");
    }
}
