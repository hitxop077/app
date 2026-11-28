package com.paytmbank.walletnew.passbook.caching.db;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import com.paytmbank.walletnew.CpZ3BeBD;
import com.paytmbank.walletnew.passbook.caching.db.PassbookCacheDB;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p497q7.Lx1jI;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/paytmbank/walletnew/passbook/caching/db/PassbookCacheDB;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lcom/paytmbank/walletnew/CpZ3BeBD;", "n84TFkA9", "()Lcom/paytmbank/walletnew/CpZ3BeBD;", "eszJ2B0a", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PassbookCacheDB extends Qq2TyU2J {
    public static volatile PassbookCacheDB aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: a9.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(PassbookCacheDB.oyaOvpOs());
        }
    });

    /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.caching.db.PassbookCacheDB$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.caching.db.PassbookCacheDB$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1293MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + PassbookCacheDB.INSTANCE.eszJ2B0a());
                } catch (Exception e10) {
                    HicDZW.zDWsfFRp(e10);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
                        passbookCacheDB = (PassbookCacheDB) H8UuVVi.eszJ2B0a(applicationContext, PassbookCacheDB.class, "passbook.db").ivfTYNl().eszJ2B0a(new C1293MY3jR()).zDWsfFRp();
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

        public final int eszJ2B0a() {
            return ((Number) PassbookCacheDB.eLbhX59K.getValue()).intValue();
        }

        public Companion() {
        }
    }

    public static final int oyaOvpOs() {
        return Lx1jI.iqeJCB();
    }

    public abstract CpZ3BeBD n84TFkA9();
}
