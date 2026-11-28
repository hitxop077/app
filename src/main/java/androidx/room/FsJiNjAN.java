package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FsJiNjAN implements pg42gf77.XbU7b, pg42gf77.N1vNRFSd {
    public static final MY3jR dNE3s = new MY3jR(null);
    public static final TreeMap i2VlO = new TreeMap();
    public final byte[][] fdmP9GD;
    public final long[] gmzPK;
    public final int njNibPNp;
    public int pz7TsV;
    public volatile String vo5p9AUA;
    public final int[] vskcqLTQ;
    public final String[] xINpNt2d;
    public final double[] zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.room.FsJiNjAN$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0686MY3jR implements pg42gf77.N1vNRFSd {
            public final /* synthetic */ FsJiNjAN njNibPNp;

            public C0686MY3jR(FsJiNjAN fsJiNjAN) {
                this.njNibPNp = fsJiNjAN;
            }

            @Override // pg42gf77.N1vNRFSd
            public void c1pvtY(int i10, byte[] value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.njNibPNp.c1pvtY(i10, value);
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.njNibPNp.close();
            }

            @Override // pg42gf77.N1vNRFSd
            public void eImdmIyv(int i10) {
                this.njNibPNp.eImdmIyv(i10);
            }

            @Override // pg42gf77.N1vNRFSd
            public void fk0tr(int i10, double d10) {
                this.njNibPNp.fk0tr(i10, d10);
            }

            @Override // pg42gf77.N1vNRFSd
            public void oG3PNj(int i10, String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.njNibPNp.oG3PNj(i10, value);
            }

            @Override // pg42gf77.N1vNRFSd
            public void sMxPLer(int i10, long j10) {
                this.njNibPNp.sMxPLer(i10, j10);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FsJiNjAN aXYSYCVY(pg42gf77.XbU7b supportSQLiteQuery) {
            Intrinsics.checkNotNullParameter(supportSQLiteQuery, "supportSQLiteQuery");
            FsJiNjAN fsJiNjANEszJ2B0a = eszJ2B0a(supportSQLiteQuery.ivfTYNl(), supportSQLiteQuery.eszJ2B0a());
            supportSQLiteQuery.osx7Pl0E(new C0686MY3jR(fsJiNjANEszJ2B0a));
            return fsJiNjANEszJ2B0a;
        }

        public final void eLbhX59K() {
            TreeMap treeMap = FsJiNjAN.i2VlO;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it2 = treeMap.descendingKeySet().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    return;
                }
                it2.next();
                it2.remove();
                size = i10;
            }
        }

        public final FsJiNjAN eszJ2B0a(String query, int i10) {
            Intrinsics.checkNotNullParameter(query, "query");
            TreeMap treeMap = FsJiNjAN.i2VlO;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    FsJiNjAN fsJiNjAN = new FsJiNjAN(i10, null);
                    fsJiNjAN.qLLw0g(query, i10);
                    return fsJiNjAN;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                FsJiNjAN fsJiNjAN2 = (FsJiNjAN) entryCeilingEntry.getValue();
                fsJiNjAN2.qLLw0g(query, i10);
                Intrinsics.checkNotNull(fsJiNjAN2);
                return fsJiNjAN2;
            }
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ FsJiNjAN(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static final FsJiNjAN oZ7qYn(String str, int i10) {
        return dNE3s.eszJ2B0a(str, i10);
    }

    public static final Unit uYRSwDm(FsJiNjAN fsJiNjAN, subv8.LNd998w it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        fsJiNjAN.rjljd6i(it2);
        return Unit.INSTANCE;
    }

    public static final FsJiNjAN zPJpxWz(pg42gf77.XbU7b xbU7b) {
        return dNE3s.aXYSYCVY(xbU7b);
    }

    @Override // pg42gf77.N1vNRFSd
    public void c1pvtY(int i10, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.vskcqLTQ[i10] = 5;
        this.fdmP9GD[i10] = value;
    }

    @Override // pg42gf77.N1vNRFSd
    public void eImdmIyv(int i10) {
        this.vskcqLTQ[i10] = 1;
    }

    @Override // pg42gf77.XbU7b
    public int eszJ2B0a() {
        return this.pz7TsV;
    }

    @Override // pg42gf77.N1vNRFSd
    public void fk0tr(int i10, double d10) {
        this.vskcqLTQ[i10] = 3;
        this.zYD7SXW6[i10] = d10;
    }

    @Override // pg42gf77.XbU7b
    public String ivfTYNl() {
        String str = this.vo5p9AUA;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void mdZSo(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        oG3PNj(i10, value);
    }

    @Override // pg42gf77.N1vNRFSd
    public void oG3PNj(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.vskcqLTQ[i10] = 4;
        this.xINpNt2d[i10] = value;
    }

    @Override // pg42gf77.XbU7b
    public void osx7Pl0E(pg42gf77.N1vNRFSd statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int iEszJ2B0a = eszJ2B0a();
        if (1 > iEszJ2B0a) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.vskcqLTQ[i10];
            if (i11 == 1) {
                statement.eImdmIyv(i10);
            } else if (i11 == 2) {
                statement.sMxPLer(i10, this.gmzPK[i10]);
            } else if (i11 == 3) {
                statement.fk0tr(i10, this.zYD7SXW6[i10]);
            } else if (i11 == 4) {
                String str = this.xINpNt2d[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.oG3PNj(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.fdmP9GD[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.c1pvtY(i10, bArr);
            }
            if (i10 == iEszJ2B0a) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void q1ORKN() {
        TreeMap treeMap = i2VlO;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.njNibPNp), this);
            dNE3s.eLbhX59K();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void qLLw0g(String query, int i10) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.vo5p9AUA = query;
        this.pz7TsV = i10;
    }

    public final void rjljd6i(subv8.LNd998w statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int iEszJ2B0a = eszJ2B0a();
        if (1 > iEszJ2B0a) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.vskcqLTQ[i10];
            if (i11 == 1) {
                statement.eImdmIyv(i10);
            } else if (i11 == 2) {
                statement.sMxPLer(i10, this.gmzPK[i10]);
            } else if (i11 == 3) {
                statement.fk0tr(i10, this.zYD7SXW6[i10]);
            } else if (i11 == 4) {
                String str = this.xINpNt2d[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mdZSo(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.fdmP9GD[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.c1pvtY(i10, bArr);
            }
            if (i10 == iEszJ2B0a) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // pg42gf77.N1vNRFSd
    public void sMxPLer(int i10, long j10) {
        this.vskcqLTQ[i10] = 2;
        this.gmzPK[i10] = j10;
    }

    public final CWlPQz9u uTIfLNK0() {
        return new CWlPQz9u(ivfTYNl(), new Function1() { // from class: androidx.room.BgOcqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FsJiNjAN.uYRSwDm(this.njNibPNp, (subv8.LNd998w) obj);
            }
        });
    }

    public FsJiNjAN(int i10) {
        this.njNibPNp = i10;
        int i11 = i10 + 1;
        this.vskcqLTQ = new int[i11];
        this.gmzPK = new long[i11];
        this.zYD7SXW6 = new double[i11];
        this.xINpNt2d = new String[i11];
        this.fdmP9GD = new byte[i11][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
