package bcbyb2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BKEAPb implements ServiceConnection, f5zilcb.RFQ3AA8.MY3jR, f5zilcb.RFQ3AA8.AAnYcst {
    public final /* synthetic */ Eu8HaRy gmzPK;
    public volatile boolean njNibPNp;
    public volatile SSStvurU vo5p9AUA;

    public BKEAPb(Eu8HaRy eu8HaRy) {
        this.gmzPK = eu8HaRy;
    }

    public final void aXYSYCVY(Intent intent) {
        this.gmzPK.q1ORKN();
        Context contextZza = this.gmzPK.zza();
        e6fh2.AAnYcst aAnYcstAXYSYCVY = e6fh2.AAnYcst.aXYSYCVY();
        synchronized (this) {
            try {
                if (this.njNibPNp) {
                    this.gmzPK.dUI84().ceTXybVl().eszJ2B0a("Connection attempt already in progress");
                    return;
                }
                this.gmzPK.dUI84().ceTXybVl().eszJ2B0a("Using local app measurement service");
                this.njNibPNp = true;
                aAnYcstAXYSYCVY.eszJ2B0a(contextZza, intent, this.gmzPK.eLbhX59K, 129);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eszJ2B0a() {
        this.gmzPK.q1ORKN();
        Context contextZza = this.gmzPK.zza();
        synchronized (this) {
            try {
                if (this.njNibPNp) {
                    this.gmzPK.dUI84().ceTXybVl().eszJ2B0a("Connection attempt already in progress");
                    return;
                }
                if (this.vo5p9AUA != null && (this.vo5p9AUA.ivfTYNl() || this.vo5p9AUA.eszJ2B0a())) {
                    this.gmzPK.dUI84().ceTXybVl().eszJ2B0a("Already awaiting connection attempt");
                    return;
                }
                this.vo5p9AUA = new SSStvurU(contextZza, Looper.getMainLooper(), this, this);
                this.gmzPK.dUI84().ceTXybVl().eszJ2B0a("Connecting to remote service");
                this.njNibPNp = true;
                f5zilcb.VVpVRy.uTIfLNK0(this.vo5p9AUA);
                this.vo5p9AUA.bsO5Vo();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f5zilcb.RFQ3AA8.MY3jR
    public final void onConnected(Bundle bundle) {
        f5zilcb.VVpVRy.osx7Pl0E("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                f5zilcb.VVpVRy.uTIfLNK0(this.vo5p9AUA);
                this.gmzPK.qLLw0g().nyeBEo(new KWmkxbj(this, (Rdh1Vb) this.vo5p9AUA.ceTXybVl()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.vo5p9AUA = null;
                this.njNibPNp = false;
            }
        }
    }

    @Override // f5zilcb.RFQ3AA8.AAnYcst
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        f5zilcb.VVpVRy.osx7Pl0E("MeasurementServiceConnection.onConnectionFailed");
        O4dWSEah o4dWSEahWtGiK9b = this.gmzPK.eszJ2B0a.wtGiK9b();
        if (o4dWSEahWtGiK9b != null) {
            o4dWSEahWtGiK9b.d3penA().aXYSYCVY("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.njNibPNp = false;
            this.vo5p9AUA = null;
        }
        this.gmzPK.qLLw0g().nyeBEo(new ZVXB15(this));
    }

    @Override // f5zilcb.RFQ3AA8.MY3jR
    public final void onConnectionSuspended(int i10) {
        f5zilcb.VVpVRy.osx7Pl0E("MeasurementServiceConnection.onConnectionSuspended");
        this.gmzPK.dUI84().jdF33N().eszJ2B0a("Service connection suspended");
        this.gmzPK.qLLw0g().nyeBEo(new VvCWING(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f5zilcb.VVpVRy.osx7Pl0E("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.njNibPNp = false;
                this.gmzPK.dUI84().gA0EO().eszJ2B0a("Service connected with null binder");
                return;
            }
            Rdh1Vb nkLCk = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    nkLCk = iInterfaceQueryLocalInterface instanceof Rdh1Vb ? (Rdh1Vb) iInterfaceQueryLocalInterface : new NkLCk(iBinder);
                    this.gmzPK.dUI84().ceTXybVl().eszJ2B0a("Bound to IMeasurementService interface");
                } else {
                    this.gmzPK.dUI84().gA0EO().aXYSYCVY("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.gmzPK.dUI84().gA0EO().eszJ2B0a("Service connect failed to get IMeasurementService");
            }
            if (nkLCk == null) {
                this.njNibPNp = false;
                try {
                    e6fh2.AAnYcst.aXYSYCVY().eLbhX59K(this.gmzPK.zza(), this.gmzPK.eLbhX59K);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.gmzPK.qLLw0g().nyeBEo(new PH21eun(this, nkLCk));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f5zilcb.VVpVRy.osx7Pl0E("MeasurementServiceConnection.onServiceDisconnected");
        this.gmzPK.dUI84().jdF33N().eszJ2B0a("Service disconnected");
        this.gmzPK.qLLw0g().nyeBEo(new I4xWns(this, componentName));
    }

    public final void zDWsfFRp() {
        if (this.vo5p9AUA != null && (this.vo5p9AUA.eszJ2B0a() || this.vo5p9AUA.ivfTYNl())) {
            this.vo5p9AUA.aXYSYCVY();
        }
        this.vo5p9AUA = null;
    }
}
