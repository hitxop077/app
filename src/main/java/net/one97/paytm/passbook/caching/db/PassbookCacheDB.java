package net.one97.paytm.passbook.caching.db;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8;
import p497q7.Lx1jI;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/passbook/caching/db/PassbookCacheDB;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lnet/one97/paytm/passbook/caching/db/searchSuggestions/RFQ3AA8;", "sMxPLer", "()Lnet/one97/paytm/passbook/caching/db/searchSuggestions/RFQ3AA8;", "Lnet/one97/paytm/passbook/caching/db/upiSearchSuggestions/RFQ3AA8;", "c1pvtY", "()Lnet/one97/paytm/passbook/caching/db/upiSearchSuggestions/RFQ3AA8;", "Lnet/one97/paytm/passbook/caching/db/uthListing/RFQ3AA8;", "bsO5Vo", "()Lnet/one97/paytm/passbook/caching/db/uthListing/RFQ3AA8;", "Lnet/one97/paytm/passbook/caching/db/uthDetailsFeedback/MY3jR;", "n84TFkA9", "()Lnet/one97/paytm/passbook/caching/db/uthDetailsFeedback/MY3jR;", "eszJ2B0a", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PassbookCacheDB extends Qq2TyU2J {
    public static volatile PassbookCacheDB aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Xg.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(PassbookCacheDB.oyaOvpOs());
        }
    });

    /* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.PassbookCacheDB$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.PassbookCacheDB$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1729MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    Companion companion = PassbookCacheDB.INSTANCE;
                    companion.aXYSYCVY();
                    MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + companion.aXYSYCVY());
                } catch (Exception e10) {
                    HicDZW.zDWsfFRp(e10);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return ((Number) PassbookCacheDB.eLbhX59K.getValue()).intValue();
        }

        public final PassbookCacheDB eLbhX59K(Context context) {
            PassbookCacheDB passbookCacheDB;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (PassbookCacheDB.aXYSYCVY != null) {
                    return PassbookCacheDB.aXYSYCVY;
                }
                synchronized (Reflection.getOrCreateKotlinClass(PassbookCacheDB.class)) {
                    passbookCacheDB = PassbookCacheDB.aXYSYCVY;
                    if (passbookCacheDB == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        Qq2TyU2J.MY3jR mY3jREszJ2B0a = H8UuVVi.eszJ2B0a(applicationContext, PassbookCacheDB.class, "passbook.db");
                        lf2n1xp.AAnYcst[] aAnYcstArrEszJ2B0a = Xg.MY3jR.eszJ2B0a.eszJ2B0a();
                        passbookCacheDB = (PassbookCacheDB) mY3jREszJ2B0a.aXYSYCVY((lf2n1xp.AAnYcst[]) Arrays.copyOf(aAnYcstArrEszJ2B0a, aAnYcstArrEszJ2B0a.length)).ivfTYNl().eszJ2B0a(new C1729MY3jR()).zDWsfFRp();
                        PassbookCacheDB.aXYSYCVY = passbookCacheDB;
                    }
                }
                return passbookCacheDB;
            } catch (Exception e10) {
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
                return PassbookCacheDB.aXYSYCVY;
            }
        }

        public Companion() {
        }
    }

    public static final int oyaOvpOs() {
        return Lx1jI.iqeJCB();
    }

    public abstract RFQ3AA8 bsO5Vo();

    public abstract net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8 c1pvtY();

    public abstract net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR n84TFkA9();

    public abstract net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 sMxPLer();
}
