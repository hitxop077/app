package p313k6;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import com.paytm.paicommon.data.SignalAppDataBase;
import kotlin.jvm.internal.Intrinsics;
import p282j6.RFQ3AA8;
import p466p6.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public LNd998w.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Qq2TyU2J.AAnYcst {
        public final /* synthetic */ int eszJ2B0a;

        public AAnYcst(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // androidx.room.Qq2TyU2J.AAnYcst
        public void onOpen(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            try {
                subv8.MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + this.eszJ2B0a);
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.MY3jR.values().length];
            try {
                iArr[LNd998w.MY3jR.PUSH_SIGNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.MY3jR.BANK_SIGNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public GU39Hcg(LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = sdkType;
    }

    public final SignalAppDataBase aXYSYCVY(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        int iIqeJCB = Lx1jI.iqeJCB();
        int i10 = MY3jR.eszJ2B0a[this.eszJ2B0a.ordinal()];
        if (i10 != 1) {
            str = i10 != 2 ? "pai_signal" : "bank_signal";
        } else {
            str = "pai_push_signal";
        }
        return (SignalAppDataBase) H8UuVVi.eszJ2B0a(context, SignalAppDataBase.class, str).eszJ2B0a(new AAnYcst(iIqeJCB)).zDWsfFRp();
    }

    public final com.paytm.paicommon.provider.MY3jR eLbhX59K(Context context, RFQ3AA8 configPreferenceStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configPreferenceStore, "configPreferenceStore");
        return new com.paytm.paicommon.provider.MY3jR(configPreferenceStore, context, this.eszJ2B0a);
    }

    public final p282j6.MY3jR eszJ2B0a(Context context, SignalAppDataBase signalAppDatabase, RFQ3AA8 configPreferenceStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signalAppDatabase, "signalAppDatabase");
        Intrinsics.checkNotNullParameter(configPreferenceStore, "configPreferenceStore");
        return new p282j6.AAnYcst(signalAppDatabase.rJCQt16(), configPreferenceStore, this.eszJ2B0a);
    }

    public final com.paytm.paicommon.provider.AAnYcst ivfTYNl(Context context, com.paytm.paicommon.provider.MY3jR configProvider, com.paytm.paicommon.schedulers.MY3jR jobScheduler, p282j6.MY3jR analyticsEventRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        Intrinsics.checkNotNullParameter(analyticsEventRepository, "analyticsEventRepository");
        return new com.paytm.paicommon.provider.AAnYcst(configProvider, jobScheduler, analyticsEventRepository);
    }

    public final com.paytm.paicommon.schedulers.MY3jR zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.paytm.paicommon.schedulers.MY3jR(context, this.eszJ2B0a);
    }
}
