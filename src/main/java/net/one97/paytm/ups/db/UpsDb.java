package net.one97.paytm.ups.db;

import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lnet/one97/paytm/ups/db/UpsDb;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lnet/one97/paytm/ups/db/UpsDao;", "getUpsDao", "()Lnet/one97/paytm/ups/db/UpsDao;", "upsDao", "Companion", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class UpsDb extends Qq2TyU2J {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile UpsDb INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/ups/db/UpsDb$Companion;", "", "<init>", "()V", "INSTANCE", "Lnet/one97/paytm/ups/db/UpsDb;", "getDbInstance", "context", "Landroid/content/Context;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized UpsDb getDbInstance(Context context) {
            UpsDb upsDb;
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (UpsDb.INSTANCE == null) {
                    UpsDb.INSTANCE = (UpsDb) H8UuVVi.eszJ2B0a(context, UpsDb.class, "ups_database").zDWsfFRp();
                }
                upsDb = UpsDb.INSTANCE;
                Intrinsics.checkNotNull(upsDb);
            } catch (Throwable th2) {
                throw th2;
            }
            return upsDb;
        }

        private Companion() {
        }
    }

    public abstract UpsDao getUpsDao();
}
