package com.paytm.notification;

import android.content.Context;
import androidx.room.Qq2TyU2J;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/paytm/notification/PushAppDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "LY5/MY3jR;", "eImdmIyv", "()LY5/MY3jR;", "LY5/JQAVH;", "mK94T", "()LY5/JQAVH;", "eszJ2B0a", "GU39Hcg", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PushAppDatabase extends Qq2TyU2J {
    public static PushAppDatabase aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final lf2n1xp.AAnYcst eLbhX59K = new AAnYcst();
    public static final lf2n1xp.AAnYcst zDWsfFRp = new RFQ3AA8();
    public static final lf2n1xp.AAnYcst ivfTYNl = new LNd998w();
    public static final lf2n1xp.AAnYcst osx7Pl0E = new N1vNRFSd();
    public static final lf2n1xp.AAnYcst dUI84 = new XbU7b();
    public static final lf2n1xp.AAnYcst oZ7qYn = new W7Cnq5();
    public static final lf2n1xp.AAnYcst rjljd6i = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends lf2n1xp.AAnYcst {
        public AAnYcst() {
            super(3, 4);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("ALTER TABLE 'FlashData' ADD COLUMN 'position' TEXT");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.paytm.notification.PushAppDatabase$GU39Hcg, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.notification.PushAppDatabase$GU39Hcg$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Qq2TyU2J.AAnYcst {
            public final int eszJ2B0a = p497q7.Lx1jI.iqeJCB();

            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(subv8.AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + this.eszJ2B0a);
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final lf2n1xp.AAnYcst aXYSYCVY() {
            return PushAppDatabase.rjljd6i;
        }

        public final lf2n1xp.AAnYcst eLbhX59K() {
            return PushAppDatabase.oZ7qYn;
        }

        public final PushAppDatabase eszJ2B0a(Context context) {
            PushAppDatabase pushAppDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            PushAppDatabase pushAppDatabase2 = PushAppDatabase.aXYSYCVY;
            if (pushAppDatabase2 != null) {
                return pushAppDatabase2;
            }
            synchronized (this) {
                pushAppDatabase = PushAppDatabase.aXYSYCVY;
                if (pushAppDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Qq2TyU2J.MY3jR mY3jRAXYSYCVY = androidx.room.H8UuVVi.eszJ2B0a(applicationContext, PushAppDatabase.class, "PaytmMessageDatabase").aXYSYCVY(PushAppDatabase.eLbhX59K).aXYSYCVY(PushAppDatabase.zDWsfFRp).aXYSYCVY(PushAppDatabase.ivfTYNl).aXYSYCVY(PushAppDatabase.osx7Pl0E).aXYSYCVY(PushAppDatabase.dUI84);
                    Companion companion = PushAppDatabase.INSTANCE;
                    Qq2TyU2J qq2TyU2JZDWsfFRp = mY3jRAXYSYCVY.aXYSYCVY(companion.eLbhX59K()).aXYSYCVY(companion.aXYSYCVY()).ivfTYNl().eszJ2B0a(new MY3jR()).zDWsfFRp();
                    PushAppDatabase.aXYSYCVY = (PushAppDatabase) qq2TyU2JZDWsfFRp;
                    pushAppDatabase = (PushAppDatabase) qq2TyU2JZDWsfFRp;
                }
            }
            return pushAppDatabase;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends lf2n1xp.AAnYcst {
        public LNd998w() {
            super(6, 7);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("DROP TABLE 'InboxData'");
                database.qTUhfZ("DROP TABLE 'FlashData'");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends lf2n1xp.AAnYcst {
        public MY3jR() {
            super(10, 11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'push_group_id' TEXT");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends lf2n1xp.AAnYcst {
        public N1vNRFSd() {
            super(7, 8);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'notificationClient' TEXT");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends lf2n1xp.AAnYcst {
        public RFQ3AA8() {
            super(4, 5);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'messageId' TEXT");
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'senderId' TEXT");
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'sendTime' TEXT");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends lf2n1xp.AAnYcst {
        public W7Cnq5() {
            super(9, 10);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'push_context' TEXT");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends lf2n1xp.AAnYcst {
        public XbU7b() {
            super(8, 9);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            try {
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'campaign_type' TEXT");
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'cohort' TEXT");
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'key_1' TEXT");
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'key_2' TEXT");
                database.qTUhfZ("ALTER TABLE 'NotificationData' ADD COLUMN 'key_3' TEXT");
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    public abstract Y5.MY3jR eImdmIyv();

    public abstract Y5.JQAVH mK94T();
}
