package net.one97.paytm.pluginupi.common.repository;

import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel);

        void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(SFMiYa sFMiYa);

        void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);
    }

    void aXYSYCVY(List list, MY3jR mY3jR, String str, String str2);

    void eLbhX59K(AAnYcst aAnYcst, String str, String str2);

    void eszJ2B0a(List list, MY3jR mY3jR, String str, String str2);
}
