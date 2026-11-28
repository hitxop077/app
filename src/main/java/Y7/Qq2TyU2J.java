package Y7;

import com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase;
import com.paytmbank.commontools.utils.PBLogs;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Qq2TyU2J {
    public final BankAppManagerDatabase eszJ2B0a;

    public Qq2TyU2J(BankAppManagerDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.eszJ2B0a = database;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(ContinuationImpl continuationImpl) {
        ZKBAd zKBAd;
        Qq2TyU2J qq2TyU2J;
        if (continuationImpl instanceof ZKBAd) {
            zKBAd = (ZKBAd) continuationImpl;
            int i10 = zKBAd.f578d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zKBAd.f578d = i10 - Integer.MIN_VALUE;
            } else {
                zKBAd = new ZKBAd(this, continuationImpl);
            }
        } else {
            zKBAd = new ZKBAd(this, continuationImpl);
        }
        Object objELbhX59K = zKBAd.f576b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = zKBAd.f578d;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            ZnYtB8l znYtB8lJAM6dcNA = this.eszJ2B0a.jAM6dcNA();
            zKBAd.f575a = this;
            zKBAd.f578d = 1;
            objELbhX59K = ((CuakH3s9) znYtB8lJAM6dcNA).eLbhX59K(zKBAd);
            if (objELbhX59K == coroutine_suspended) {
                return coroutine_suspended;
            }
            qq2TyU2J = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qq2TyU2J = zKBAd.f575a;
            ResultKt.throwOnFailure(objELbhX59K);
        }
        List list = (List) objELbhX59K;
        PBLogs pBLogs = PBLogs.INSTANCE;
        qq2TyU2J.getClass();
        pBLogs.d("AppManagerLocalDataSource", "getSuccessfulAppMangerApiResponse: response = " + list.size());
        return list;
    }
}
