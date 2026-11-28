package androidx.room;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn extends androidx.room.MY3jR {
    public final androidx.room.coroutines.AAnYcst dUI84;
    public final UvR31Td ivfTYNl;
    public pg42gf77.RFQ3AA8 oZ7qYn;
    public final List osx7Pl0E;
    public final XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends pg42gf77.LNd998w.MY3jR {
        public AAnYcst(int i10) {
            super(i10);
        }

        @Override // pg42gf77.LNd998w.MY3jR
        public void dUI84(pg42gf77.RFQ3AA8 db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            IMpOqqn.this.eImdmIyv(new androidx.room.driver.MY3jR(db2), i10, i11);
        }

        @Override // pg42gf77.LNd998w.MY3jR
        public void ivfTYNl(pg42gf77.RFQ3AA8 db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            dUI84(db2, i10, i11);
        }

        @Override // pg42gf77.LNd998w.MY3jR
        public void osx7Pl0E(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            IMpOqqn.this.mK94T(new androidx.room.driver.MY3jR(db2));
            IMpOqqn.this.oZ7qYn = db2;
        }

        @Override // pg42gf77.LNd998w.MY3jR
        public void zDWsfFRp(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            IMpOqqn.this.c1pvtY(new androidx.room.driver.MY3jR(db2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends UvR31Td {
        public MY3jR() {
            super(-1, "", "");
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Qq2TyU2J.AAnYcst {
        public final /* synthetic */ Function1 eszJ2B0a;

        public RFQ3AA8(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // androidx.room.Qq2TyU2J.AAnYcst
        public void onOpen(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            this.eszJ2B0a.invoke(db2);
        }
    }

    public IMpOqqn(XbU7b config, UvR31Td openDelegate) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(openDelegate, "openDelegate");
        this.zDWsfFRp = config;
        this.ivfTYNl = openDelegate;
        List list = config.ivfTYNl;
        this.osx7Pl0E = list == null ? CollectionsKt.emptyList() : list;
        subv8.RFQ3AA8 rfq3aa8 = config.oyaOvpOs;
        if (rfq3aa8 != null) {
            this.dUI84 = config.aXYSYCVY == null ? androidx.room.coroutines.GU39Hcg.aXYSYCVY(new androidx.room.MY3jR.AAnYcst(this, rfq3aa8), ":memory:") : androidx.room.coroutines.GU39Hcg.eszJ2B0a(new androidx.room.MY3jR.AAnYcst(this, rfq3aa8), config.aXYSYCVY, mTWLV(config.dUI84), rJCQt16(config.dUI84));
        } else {
            if (config.eLbhX59K == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            this.dUI84 = new androidx.room.driver.AAnYcst(new androidx.room.driver.RFQ3AA8(config.eLbhX59K.eszJ2B0a(pg42gf77.LNd998w.AAnYcst.osx7Pl0E.eszJ2B0a(config.eszJ2B0a).zDWsfFRp(config.aXYSYCVY).eLbhX59K(new AAnYcst(openDelegate.getVersion())).aXYSYCVY())));
        }
        egsKh();
    }

    public static final Unit jdF33N(IMpOqqn iMpOqqn, pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        iMpOqqn.oZ7qYn = db2;
        return Unit.INSTANCE;
    }

    public final XbU7b ceTXybVl(XbU7b xbU7b, Function1 function1) {
        List listEmptyList = xbU7b.ivfTYNl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return XbU7b.aXYSYCVY(xbU7b, null, null, null, null, CollectionsKt.plus((Collection<? extends RFQ3AA8>) listEmptyList, new RFQ3AA8(function1)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    public final boolean d3penA() {
        pg42gf77.RFQ3AA8 rfq3aa8 = this.oZ7qYn;
        if (rfq3aa8 != null) {
            return rfq3aa8.isOpen();
        }
        return false;
    }

    @Override // androidx.room.MY3jR
    public String eTQUrp(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (Intrinsics.areEqual(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = yxejkub().eszJ2B0a.getDatabasePath(fileName).getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    public final void egsKh() {
        boolean z10 = yxejkub().dUI84 == Qq2TyU2J.LNd998w.WRITE_AHEAD_LOGGING;
        pg42gf77.LNd998w lNd998wZ3luKc = z3luKc();
        if (lNd998wZ3luKc != null) {
            lNd998wZ3luKc.setWriteAheadLoggingEnabled(z10);
        }
    }

    public Object f4bPf(boolean z10, Function2 function2, Continuation continuation) {
        return this.dUI84.iH2Sq1o7(z10, function2, continuation);
    }

    public final void fk0tr() {
        this.dUI84.close();
    }

    @Override // androidx.room.MY3jR
    public UvR31Td jAM6dcNA() {
        return this.ivfTYNl;
    }

    @Override // androidx.room.MY3jR
    public List uYRSwDm() {
        return this.osx7Pl0E;
    }

    @Override // androidx.room.MY3jR
    public XbU7b yxejkub() {
        return this.zDWsfFRp;
    }

    public final pg42gf77.LNd998w z3luKc() {
        androidx.room.driver.RFQ3AA8 rfq3aa8IvfTYNl;
        androidx.room.coroutines.AAnYcst aAnYcst = this.dUI84;
        androidx.room.driver.AAnYcst aAnYcst2 = aAnYcst instanceof androidx.room.driver.AAnYcst ? (androidx.room.driver.AAnYcst) aAnYcst : null;
        if (aAnYcst2 == null || (rfq3aa8IvfTYNl = aAnYcst2.ivfTYNl()) == null) {
            return null;
        }
        return rfq3aa8IvfTYNl.aXYSYCVY();
    }

    public IMpOqqn(XbU7b config, Function1 supportOpenHelperFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportOpenHelperFactory");
        this.zDWsfFRp = config;
        this.ivfTYNl = new MY3jR();
        List list = config.ivfTYNl;
        this.osx7Pl0E = list == null ? CollectionsKt.emptyList() : list;
        this.dUI84 = new androidx.room.driver.AAnYcst(new androidx.room.driver.RFQ3AA8((pg42gf77.LNd998w) supportOpenHelperFactory.invoke(ceTXybVl(config, new Function1() { // from class: androidx.room.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IMpOqqn.jdF33N(this.njNibPNp, (pg42gf77.RFQ3AA8) obj);
            }
        }))));
        egsKh();
    }
}
