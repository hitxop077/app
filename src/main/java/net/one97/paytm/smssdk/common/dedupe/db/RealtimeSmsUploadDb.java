package net.one97.paytm.smssdk.common.dedupe.db;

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
import net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb;
import p497q7.Lx1jI;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lnet/one97/paytm/smssdk/common/dedupe/db/RealtimeSmsUploadDb;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lfn/MY3jR;", "n84TFkA9", "()Lfn/MY3jR;", "eszJ2B0a", "MY3jR", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RealtimeSmsUploadDb extends Qq2TyU2J {
    public static RealtimeSmsUploadDb eLbhX59K;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: fn.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(RealtimeSmsUploadDb.oyaOvpOs());
        }
    });

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2023MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    Companion companion = RealtimeSmsUploadDb.INSTANCE;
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
            return ((Number) RealtimeSmsUploadDb.aXYSYCVY.getValue()).intValue();
        }

        public final RealtimeSmsUploadDb eLbhX59K(Context context) {
            RealtimeSmsUploadDb realtimeSmsUploadDb;
            Intrinsics.checkNotNullParameter(context, "context");
            RealtimeSmsUploadDb realtimeSmsUploadDb2 = RealtimeSmsUploadDb.eLbhX59K;
            if (realtimeSmsUploadDb2 != null) {
                return realtimeSmsUploadDb2;
            }
            synchronized (RealtimeSmsUploadDb.class) {
                realtimeSmsUploadDb = RealtimeSmsUploadDb.eLbhX59K;
                if (realtimeSmsUploadDb == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Qq2TyU2J qq2TyU2JZDWsfFRp = H8UuVVi.eszJ2B0a(applicationContext, RealtimeSmsUploadDb.class, "RealtimeSmsUploadDb").eszJ2B0a(new C2023MY3jR()).zDWsfFRp();
                    RealtimeSmsUploadDb.eLbhX59K = (RealtimeSmsUploadDb) qq2TyU2JZDWsfFRp;
                    realtimeSmsUploadDb = (RealtimeSmsUploadDb) qq2TyU2JZDWsfFRp;
                }
            }
            return realtimeSmsUploadDb;
        }

        public final p176fn.MY3jR zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return eLbhX59K(context).n84TFkA9();
        }

        public Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int oyaOvpOs() {
        return Lx1jI.iqeJCB();
    }

    public abstract p176fn.MY3jR n84TFkA9();
}
