package com.paytmbank.contactDiscovery.contacts.db;

import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lf2n1xp.AAnYcst;
import p072c8.ANdw3bYe;
import p072c8.C7hy1o;
import p072c8.IDClkQ0;
import p072c8.Sk4GIh;
import p072c8.VaiTyLF;
import p497q7.Lx1jI;
import pg42gf77.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/contactDiscovery/contacts/db/PBContactDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lc8/C7hy1o;", "c1pvtY", "()Lc8/C7hy1o;", "payeeMetaInfoDao", "Lc8/Sk4GIh;", "eImdmIyv", "()Lc8/Sk4GIh;", "paymentInstrumentDetailsDao", "Lcom/paytmbank/contactDiscovery/RFQ3AA8;", "n84TFkA9", "()Lcom/paytmbank/contactDiscovery/RFQ3AA8;", "batchOperation", "Lc8/VaiTyLF;", "bsO5Vo", "()Lc8/VaiTyLF;", "nonExistedContacts", "Lc8/IDClkQ0;", "sMxPLer", "()Lc8/IDClkQ0;", "payeeInfoDetailsDao", "Lc8/ANdw3bYe;", "mK94T", "()Lc8/ANdw3bYe;", "recentPayeeDetailsDAO", "eszJ2B0a", "AAnYcst", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PBContactDatabase extends Qq2TyU2J {
    public static volatile PBContactDatabase aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: e8.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(PBContactDatabase.oyaOvpOs());
        }
    });
    public static final AAnYcst zDWsfFRp = new MY3jR();

    /* JADX INFO: renamed from: com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(subv8.AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + PBContactDatabase.INSTANCE.eszJ2B0a());
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PBContactDatabase eLbhX59K(Context context) {
            PBContactDatabase pBContactDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (this) {
                pBContactDatabase = PBContactDatabase.aXYSYCVY;
                if (pBContactDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    pBContactDatabase = (PBContactDatabase) H8UuVVi.eszJ2B0a(applicationContext, PBContactDatabase.class, "pb_contact_database").ivfTYNl().eszJ2B0a(new MY3jR()).zDWsfFRp();
                    PBContactDatabase.aXYSYCVY = pBContactDatabase;
                }
            }
            return pBContactDatabase;
        }

        public final int eszJ2B0a() {
            return ((Number) PBContactDatabase.eLbhX59K.getValue()).intValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public MY3jR() {
            super(10, 11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("update pb_configuration_table set timestamp=0");
            database.qTUhfZ("delete  from beneficiary_meta_details");
            database.qTUhfZ("delete from pb_payment_instrument_details");
            database.qTUhfZ("delete from pb_payee_info_table where type=2");
            database.qTUhfZ("ALTER TABLE pb_payee_meta_info ADD COLUMN custId TEXT");
            database.qTUhfZ("ALTER TABLE pb_payee_meta_info ADD COLUMN hasInstruments Int");
        }
    }

    public static final int oyaOvpOs() {
        return Lx1jI.iqeJCB();
    }

    public abstract VaiTyLF bsO5Vo();

    public abstract C7hy1o c1pvtY();

    public abstract Sk4GIh eImdmIyv();

    public abstract ANdw3bYe mK94T();

    public abstract com.paytmbank.contactDiscovery.RFQ3AA8 n84TFkA9();

    public abstract IDClkQ0 sMxPLer();
}
