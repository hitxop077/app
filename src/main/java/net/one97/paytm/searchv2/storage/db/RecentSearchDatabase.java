package net.one97.paytm.searchv2.storage.db;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.searchv2.storage.db.RecentSearchDatabase;
import p497q7.Lx1jI;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lnet/one97/paytm/searchv2/storage/db/RecentSearchDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "LXm/AAnYcst;", "bsO5Vo", "()LXm/AAnYcst;", "eszJ2B0a", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RecentSearchDatabase extends Qq2TyU2J {
    public static volatile RecentSearchDatabase eLbhX59K;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Xm.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(RecentSearchDatabase.n84TFkA9());
        }
    });
    public static final Object zDWsfFRp = new Object();

    /* JADX INFO: renamed from: net.one97.paytm.searchv2.storage.db.RecentSearchDatabase$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.searchv2.storage.db.RecentSearchDatabase$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2009MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    Companion companion = RecentSearchDatabase.INSTANCE;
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
            return ((Number) RecentSearchDatabase.aXYSYCVY.getValue()).intValue();
        }

        public final RecentSearchDatabase eLbhX59K(Context context) {
            RecentSearchDatabase recentSearchDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            RecentSearchDatabase recentSearchDatabase2 = RecentSearchDatabase.eLbhX59K;
            if (recentSearchDatabase2 != null) {
                return recentSearchDatabase2;
            }
            synchronized (RecentSearchDatabase.zDWsfFRp) {
                recentSearchDatabase = RecentSearchDatabase.eLbhX59K;
                if (recentSearchDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    recentSearchDatabase = (RecentSearchDatabase) H8UuVVi.eszJ2B0a(context, RecentSearchDatabase.class, "search_db").eszJ2B0a(new C2009MY3jR()).zDWsfFRp();
                    RecentSearchDatabase.eLbhX59K = recentSearchDatabase;
                }
            }
            return recentSearchDatabase;
        }

        public Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n84TFkA9() {
        return Lx1jI.iqeJCB();
    }

    public abstract Xm.AAnYcst bsO5Vo();
}
