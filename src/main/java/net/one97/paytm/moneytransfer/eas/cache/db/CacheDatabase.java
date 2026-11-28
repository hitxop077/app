package net.one97.paytm.moneytransfer.eas.cache.db;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import p497q7.Lx1jI;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/cache/db/CacheDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "LSe/MY3jR;", "rtsRj", "()LSe/MY3jR;", "eszJ2B0a", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CacheDatabase extends Qq2TyU2J {
    public static CacheDatabase aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.cache.db.CacheDatabase$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.cache.db.CacheDatabase$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1648MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + Lx1jI.iqeJCB());
                } catch (Exception e10) {
                    ZKBAd.zDWsfFRp(e10);
                    HicDZW.zDWsfFRp(e10);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized CacheDatabase eszJ2B0a(Context ctx) {
            CacheDatabase cacheDatabase;
            try {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                if (CacheDatabase.aXYSYCVY == null) {
                    Context applicationContext = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    CacheDatabase.aXYSYCVY = (CacheDatabase) H8UuVVi.eszJ2B0a(applicationContext, CacheDatabase.class, "cache_database").aXYSYCVY(Se.HicDZW.eszJ2B0a()).ivfTYNl().eszJ2B0a(new C1648MY3jR()).zDWsfFRp();
                }
                cacheDatabase = CacheDatabase.aXYSYCVY;
                Intrinsics.checkNotNull(cacheDatabase);
            } catch (Throwable th2) {
                throw th2;
            }
            return cacheDatabase;
        }

        public Companion() {
        }
    }

    public abstract Se.MY3jR rtsRj();
}
