package G8;

import android.content.Context;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class IGWlX {
    public String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements OhhnIqrf {
        public final /* synthetic */ EzDLb aXYSYCVY;
        public final /* synthetic */ DuA2vx eszJ2B0a;

        public MY3jR(DuA2vx duA2vx, EzDLb ezDLb) {
            this.eszJ2B0a = duA2vx;
            this.aXYSYCVY = ezDLb;
        }

        @Override // G8.OhhnIqrf
        public void a(PBNetworkDataModel pBNetworkDataModel) {
            DuA2vx duA2vx = this.eszJ2B0a;
            Intrinsics.checkNotNull(pBNetworkDataModel);
            duA2vx.onResponse(pBNetworkDataModel);
        }

        @Override // G8.OhhnIqrf
        public void eszJ2B0a(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.aXYSYCVY.onErrorResponse(i10, pBNetworkDataModel, pBNetworkCustomError);
        }
    }

    public final CpUzy eszJ2B0a(Context context, String str, DuA2vx listener, EzDLb errorListener, PBNetworkDataModel pBNetworkDataModel, Map map, List list) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        this.eszJ2B0a = str;
        CpUzy cpUzy = new CpUzy();
        cpUzy.setContext(context).setUrl(str).setRequestHeaders(map).setModel(pBNetworkDataModel).setDefaultParamsNeeded(false);
        CpUzy cpUzyEszJ2B0a = ItX6BnZf.eszJ2B0a.eszJ2B0a(cpUzy, new MY3jR(listener, errorListener));
        Intrinsics.checkNotNull(cpUzyEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        return cpUzyEszJ2B0a;
    }
}
