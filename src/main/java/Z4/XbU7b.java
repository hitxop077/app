package Z4;

import android.content.Context;
import com.paytm.erroranalytics.data.datasource.dao.sqlite.AppDataBase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements AAnYcst {
    public Context aXYSYCVY;
    public AppDataBase eszJ2B0a;

    @Override // Z4.AAnYcst
    public Class aXYSYCVY() {
        return MY3jR.class;
    }

    @Override // Z4.AAnYcst
    public N1vNRFSd eLbhX59K() {
        Context context = this.aXYSYCVY;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return new W4.MY3jR(new p069c5.LNd998w(context));
    }

    @Override // Z4.AAnYcst
    public RFQ3AA8 eszJ2B0a() {
        AppDataBase appDataBase = this.eszJ2B0a;
        if (appDataBase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appDataBase");
            appDataBase = null;
        }
        return new LNd998w(appDataBase.rJCQt16());
    }

    @Override // Z4.AAnYcst
    public void zDWsfFRp(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = context;
        this.eszJ2B0a = AppDataBase.jAM6dcNA(context, i10);
    }
}
