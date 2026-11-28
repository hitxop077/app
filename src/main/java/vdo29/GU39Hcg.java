package vdo29;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends f5zilcb.N1vNRFSd {
    public final GoogleSignInOptions mmRtg;

    public GU39Hcg(Context context, Looper looper, f5zilcb.LNd998w lNd998w, GoogleSignInOptions googleSignInOptions, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        super(context, looper, 91, lNd998w, aAnYcst, rfq3aa8);
        GoogleSignInOptions.MY3jR mY3jR = googleSignInOptions != null ? new GoogleSignInOptions.MY3jR(googleSignInOptions) : new GoogleSignInOptions.MY3jR();
        mY3jR.oZ7qYn(t1e0723.Bv3FS.eszJ2B0a());
        if (!lNd998w.zDWsfFRp().isEmpty()) {
            Iterator it2 = lNd998w.zDWsfFRp().iterator();
            while (it2.hasNext()) {
                mY3jR.ivfTYNl((Scope) it2.next(), new Scope[0]);
            }
        }
        this.mmRtg = mY3jR.eszJ2B0a();
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof AXWzg4r ? (AXWzg4r) iInterfaceQueryLocalInterface : new AXWzg4r(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // f5zilcb.RFQ3AA8, com.google.android.gms.common.api.MY3jR.XbU7b
    public final boolean eLbhX59K() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    public final GoogleSignInOptions pGHyP() {
        return this.mmRtg;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12451000;
    }

    @Override // f5zilcb.RFQ3AA8, com.google.android.gms.common.api.MY3jR.XbU7b
    public final Intent uYRSwDm() {
        return SFMiYa.eLbhX59K(jdF33N(), this.mmRtg);
    }
}
