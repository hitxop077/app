package qkwfhx;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends f5zilcb.N1vNRFSd implements g0f7s.N1vNRFSd {
    public static final /* synthetic */ int kTQyJgB = 0;
    public final f5zilcb.LNd998w iAc5tE;
    public final Bundle jjhZYMmG;
    public final boolean mmRtg;
    public final Integer xDFeab8G;

    public MY3jR(Context context, Looper looper, boolean z10, f5zilcb.LNd998w lNd998w, Bundle bundle, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        super(context, looper, 44, lNd998w, aAnYcst, rfq3aa8);
        this.mmRtg = true;
        this.iAc5tE = lNd998w;
        this.jjhZYMmG = bundle;
        this.xDFeab8G = lNd998w.rjljd6i();
    }

    public static Bundle pGHyP(f5zilcb.LNd998w lNd998w) {
        lNd998w.oZ7qYn();
        Integer numRjljd6i = lNd998w.rjljd6i();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", lNd998w.eszJ2B0a());
        if (numRjljd6i != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numRjljd6i.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof XbU7b ? (XbU7b) iInterfaceQueryLocalInterface : new XbU7b(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // f5zilcb.RFQ3AA8, com.google.android.gms.common.api.MY3jR.XbU7b
    public final boolean dUI84() {
        return this.mmRtg;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Bundle fk0tr() {
        if (!jdF33N().getPackageName().equals(this.iAc5tE.osx7Pl0E())) {
            this.jjhZYMmG.putString("com.google.android.gms.signin.internal.realClientPackageName", this.iAc5tE.osx7Pl0E());
        }
        return this.jjhZYMmG;
    }

    @Override // g0f7s.N1vNRFSd
    public final void oZ7qYn() {
        oyaOvpOs(new f5zilcb.RFQ3AA8.LNd998w(this));
    }

    @Override // g0f7s.N1vNRFSd
    public final void osx7Pl0E() {
        try {
            ((XbU7b) ceTXybVl()).mnnFu(((Integer) VVpVRy.uTIfLNK0(this.xDFeab8G)).intValue());
        } catch (RemoteException unused) {
        }
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12451000;
    }

    @Override // g0f7s.N1vNRFSd
    public final void uTIfLNK0(com.google.android.gms.common.internal.AAnYcst aAnYcst, boolean z10) {
        try {
            ((XbU7b) ceTXybVl()).mbqfW(aAnYcst, ((Integer) VVpVRy.uTIfLNK0(this.xDFeab8G)).intValue(), z10);
        } catch (RemoteException unused) {
        }
    }

    @Override // g0f7s.N1vNRFSd
    public final void yxejkub(N1vNRFSd n1vNRFSd) {
        VVpVRy.uYRSwDm(n1vNRFSd, "Expecting a valid ISignInCallbacks");
        try {
            try {
                Account accountELbhX59K = this.iAc5tE.eLbhX59K();
                ((XbU7b) ceTXybVl()).aJzbOa5L(new zai(1, new zat(accountELbhX59K, ((Integer) VVpVRy.uTIfLNK0(this.xDFeab8G)).intValue(), "<<default account>>".equals(accountELbhX59K.name) ? vdo29.AAnYcst.aXYSYCVY(jdF33N()).eLbhX59K() : null)), n1vNRFSd);
            } catch (RemoteException unused) {
            }
        } catch (RemoteException unused2) {
            n1vNRFSd.k85yoboL(new zak(1, new ConnectionResult(8, null), null));
        }
    }
}
