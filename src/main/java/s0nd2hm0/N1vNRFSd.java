package s0nd2hm0;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.Collections;
import java.util.List;
import vdo29.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR {
    @Override // com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR
    public final /* synthetic */ com.google.android.gms.common.api.MY3jR.XbU7b eLbhX59K(Context context, Looper looper, f5zilcb.LNd998w lNd998w, Object obj, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        return new GU39Hcg(context, looper, lNd998w, (GoogleSignInOptions) obj, aAnYcst, rfq3aa8);
    }

    @Override // com.google.android.gms.common.api.MY3jR.N1vNRFSd
    public final /* bridge */ /* synthetic */ List eszJ2B0a(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.EMPTY_LIST : googleSignInOptions.egsKh();
    }
}
