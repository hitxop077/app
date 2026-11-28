package androidx.room;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final C0690MY3jR eLbhX59K = new C0690MY3jR(null);
    public boolean aXYSYCVY;
    public boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public final class AAnYcst implements subv8.RFQ3AA8 {
        public final /* synthetic */ MY3jR aXYSYCVY;
        public final subv8.RFQ3AA8 eszJ2B0a;

        /* JADX INFO: renamed from: androidx.room.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0689MY3jR implements Function1 {
            public final /* synthetic */ String njNibPNp;

            public C0689MY3jR(String str) {
                this.njNibPNp = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                throw new IllegalStateException("Unable to open database '" + this.njNibPNp + "'. Was a proper path / name used in Room's database builder?", error);
            }
        }

        public AAnYcst(MY3jR mY3jR, subv8.RFQ3AA8 actual) {
            Intrinsics.checkNotNullParameter(actual, "actual");
            this.aXYSYCVY = mY3jR;
            this.eszJ2B0a = actual;
        }

        public static final subv8.AAnYcst zDWsfFRp(MY3jR mY3jR, AAnYcst aAnYcst, String str) {
            if (mY3jR.aXYSYCVY) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            subv8.AAnYcst aAnYcstEszJ2B0a = aAnYcst.eszJ2B0a.eszJ2B0a(str);
            if (mY3jR.eszJ2B0a) {
                mY3jR.dUI84(aAnYcstEszJ2B0a);
                return aAnYcstEszJ2B0a;
            }
            try {
                mY3jR.aXYSYCVY = true;
                mY3jR.rjljd6i(aAnYcstEszJ2B0a);
                return aAnYcstEszJ2B0a;
            } finally {
                mY3jR.aXYSYCVY = false;
            }
        }

        public final subv8.AAnYcst eLbhX59K(final String str) {
            rw06e.AAnYcst aAnYcst = new rw06e.AAnYcst(str, (this.aXYSYCVY.eszJ2B0a || this.aXYSYCVY.aXYSYCVY || Intrinsics.areEqual(str, ":memory:")) ? false : true);
            final MY3jR mY3jR = this.aXYSYCVY;
            return (subv8.AAnYcst) aAnYcst.aXYSYCVY(new Function0() { // from class: androidx.room.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MY3jR.AAnYcst.zDWsfFRp(mY3jR, this, str);
                }
            }, new C0689MY3jR(str));
        }

        @Override // subv8.RFQ3AA8
        public subv8.AAnYcst eszJ2B0a(String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return eLbhX59K(this.aXYSYCVY.eTQUrp(fileName));
        }
    }

    /* JADX INFO: renamed from: androidx.room.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0690MY3jR {
        public /* synthetic */ C0690MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0690MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Qq2TyU2J.LNd998w.values().length];
            try {
                iArr[Qq2TyU2J.LNd998w.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Qq2TyU2J.LNd998w.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final void bsO5Vo(subv8.AAnYcst aAnYcst) {
        Iterator it2 = uYRSwDm().iterator();
        while (it2.hasNext()) {
            ((Qq2TyU2J.AAnYcst) it2.next()).onDestructiveMigration(aAnYcst);
        }
    }

    public final void c1pvtY(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        boolean zRtsRj = rtsRj(connection);
        jAM6dcNA().createAllTables(connection);
        if (!zRtsRj) {
            UvR31Td.MY3jR mY3jROnValidateSchema = jAM6dcNA().onValidateSchema(connection);
            if (!mY3jROnValidateSchema.eszJ2B0a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + mY3jROnValidateSchema.aXYSYCVY).toString());
            }
        }
        nyeBEo(connection);
        jAM6dcNA().onCreate(connection);
        n84TFkA9(connection);
    }

    public final void dUI84(subv8.AAnYcst aAnYcst) {
        qLLw0g(aAnYcst);
        oZ7qYn(aAnYcst);
        jAM6dcNA().onOpen(aAnYcst);
    }

    public final void eImdmIyv(subv8.AAnYcst connection, int i10, int i11) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List listAXYSYCVY = androidx.room.util.GU39Hcg.aXYSYCVY(yxejkub().zDWsfFRp, i10, i11);
        if (listAXYSYCVY == null) {
            if (!androidx.room.util.GU39Hcg.zDWsfFRp(yxejkub(), i10, i11)) {
                uTIfLNK0(connection);
                bsO5Vo(connection);
                jAM6dcNA().createAllTables(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        jAM6dcNA().onPreMigrate(connection);
        Iterator it2 = listAXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((lf2n1xp.AAnYcst) it2.next()).migrate(connection);
        }
        UvR31Td.MY3jR mY3jROnValidateSchema = jAM6dcNA().onValidateSchema(connection);
        if (mY3jROnValidateSchema.eszJ2B0a) {
            jAM6dcNA().onPostMigrate(connection);
            nyeBEo(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + mY3jROnValidateSchema.aXYSYCVY).toString());
        }
    }

    public abstract String eTQUrp(String str);

    public abstract UvR31Td jAM6dcNA();

    public final void mK94T(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        osx7Pl0E(connection);
        jAM6dcNA().onOpen(connection);
        sMxPLer(connection);
        this.eszJ2B0a = true;
    }

    public final int mTWLV(Qq2TyU2J.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        int i10 = RFQ3AA8.eszJ2B0a[lNd998w.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + lNd998w + '\'').toString());
    }

    public final void n84TFkA9(subv8.AAnYcst aAnYcst) {
        Iterator it2 = uYRSwDm().iterator();
        while (it2.hasNext()) {
            ((Qq2TyU2J.AAnYcst) it2.next()).onCreate(aAnYcst);
        }
    }

    public final void nyeBEo(subv8.AAnYcst aAnYcst) {
        q1ORKN(aAnYcst);
        subv8.MY3jR.eszJ2B0a(aAnYcst, QChIE25g.eszJ2B0a(jAM6dcNA().getIdentityHash()));
    }

    public final void oZ7qYn(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("PRAGMA busy_timeout");
        try {
            lNd998wIqeJCB.iQJlO();
            long j10 = lNd998wIqeJCB.getLong(0);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            if (j10 < p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final void osx7Pl0E(subv8.AAnYcst aAnYcst) throws Throwable {
        Object objM429constructorimpl;
        if (oyaOvpOs(aAnYcst)) {
            subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strXtQACAHT = lNd998wIqeJCB.iQJlO() ? lNd998wIqeJCB.xtQACAHT(0) : null;
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
                if (Intrinsics.areEqual(jAM6dcNA().getIdentityHash(), strXtQACAHT) || Intrinsics.areEqual(jAM6dcNA().getLegacyIdentityHash(), strXtQACAHT)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + jAM6dcNA().getIdentityHash() + ", found: " + strXtQACAHT).toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                    throw th3;
                }
            }
        }
        subv8.MY3jR.eszJ2B0a(aAnYcst, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            Result.Companion companion = Result.INSTANCE;
            UvR31Td.MY3jR mY3jROnValidateSchema = jAM6dcNA().onValidateSchema(aAnYcst);
            if (!mY3jROnValidateSchema.eszJ2B0a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + mY3jROnValidateSchema.aXYSYCVY).toString());
            }
            jAM6dcNA().onPostMigrate(aAnYcst);
            nyeBEo(aAnYcst);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            if (Result.m436isSuccessimpl(objM429constructorimpl)) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "END TRANSACTION");
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl == null) {
                Result.m428boximpl(objM429constructorimpl);
            } else {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "ROLLBACK TRANSACTION");
                throw thM432exceptionOrNullimpl;
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th4));
        }
    }

    public final boolean oyaOvpOs(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = false;
            if (lNd998wIqeJCB.iQJlO() && lNd998wIqeJCB.getLong(0) != 0) {
                z10 = true;
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return z10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final void q1ORKN(subv8.AAnYcst aAnYcst) {
        subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    public final void qLLw0g(subv8.AAnYcst aAnYcst) {
        if (yxejkub().dUI84 == Qq2TyU2J.LNd998w.WRITE_AHEAD_LOGGING) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA synchronous = NORMAL");
        } else {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA synchronous = FULL");
        }
    }

    public final int rJCQt16(Qq2TyU2J.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        int i10 = RFQ3AA8.eszJ2B0a[lNd998w.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + lNd998w + '\'').toString());
    }

    public final void rjljd6i(subv8.AAnYcst aAnYcst) throws Throwable {
        Object objM429constructorimpl;
        zPJpxWz(aAnYcst);
        qLLw0g(aAnYcst);
        oZ7qYn(aAnYcst);
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("PRAGMA user_version");
        try {
            lNd998wIqeJCB.iQJlO();
            int i10 = (int) lNd998wIqeJCB.getLong(0);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            if (i10 != jAM6dcNA().getVersion()) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (i10 == 0) {
                        c1pvtY(aAnYcst);
                    } else {
                        eImdmIyv(aAnYcst, i10, jAM6dcNA().getVersion());
                    }
                    subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA user_version = " + jAM6dcNA().getVersion());
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m436isSuccessimpl(objM429constructorimpl)) {
                    subv8.MY3jR.eszJ2B0a(aAnYcst, "END TRANSACTION");
                }
                Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                if (thM432exceptionOrNullimpl != null) {
                    subv8.MY3jR.eszJ2B0a(aAnYcst, "ROLLBACK TRANSACTION");
                    throw thM432exceptionOrNullimpl;
                }
            }
            mK94T(aAnYcst);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th3);
                throw th4;
            }
        }
    }

    public final boolean rtsRj(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (lNd998wIqeJCB.iQJlO() && lNd998wIqeJCB.getLong(0) == 0) {
                z10 = true;
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return z10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final void sMxPLer(subv8.AAnYcst aAnYcst) {
        Iterator it2 = uYRSwDm().iterator();
        while (it2.hasNext()) {
            ((Qq2TyU2J.AAnYcst) it2.next()).onOpen(aAnYcst);
        }
    }

    public final void uTIfLNK0(subv8.AAnYcst aAnYcst) {
        if (!yxejkub().rtsRj) {
            jAM6dcNA().dropAllTables(aAnYcst);
            return;
        }
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(0);
                if (!StringsKt.startsWith$default(strXtQACAHT, "sqlite_", false, 2, (Object) null) && !Intrinsics.areEqual(strXtQACAHT, "android_metadata")) {
                    listCreateListBuilder.add(TuplesKt.to(strXtQACAHT, Boolean.valueOf(Intrinsics.areEqual(lNd998wIqeJCB.xtQACAHT(1), SFConstants.VIEW))));
                }
            }
            List<Pair> listBuild = CollectionsKt.build(listCreateListBuilder);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            for (Pair pair : listBuild) {
                String str = (String) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP VIEW IF EXISTS " + str);
                } else {
                    subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS " + str);
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public abstract List uYRSwDm();

    public abstract XbU7b yxejkub();

    public final void zPJpxWz(subv8.AAnYcst aAnYcst) {
        if (yxejkub().dUI84 == Qq2TyU2J.LNd998w.WRITE_AHEAD_LOGGING) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA journal_mode = WAL");
        } else {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA journal_mode = TRUNCATE");
        }
    }
}
