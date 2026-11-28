package f5zilcb;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf implements Handler.Callback {
    public final AliKj1I njNibPNp;
    public final Handler pz7TsV;
    public final ArrayList vo5p9AUA = new ArrayList();
    public final ArrayList gmzPK = new ArrayList();
    public final ArrayList zYD7SXW6 = new ArrayList();
    public volatile boolean xINpNt2d = false;
    public final AtomicInteger fdmP9GD = new AtomicInteger(0);
    public boolean vskcqLTQ = false;
    public final Object dNE3s = new Object();

    public ItX6BnZf(Looper looper, AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
        this.pz7TsV = new ir9vwy.VVpVRy(looper, this);
    }

    public final void aXYSYCVY() {
        this.xINpNt2d = true;
    }

    public final void dUI84(com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        VVpVRy.uTIfLNK0(rfq3aa8);
        synchronized (this.dNE3s) {
            try {
                if (this.zYD7SXW6.contains(rfq3aa8)) {
                    String.valueOf(rfq3aa8);
                } else {
                    this.zYD7SXW6.add(rfq3aa8);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eLbhX59K(ConnectionResult connectionResult) {
        VVpVRy.ivfTYNl(this.pz7TsV, "onConnectionFailure must only be called on the Handler thread");
        this.pz7TsV.removeMessages(1);
        synchronized (this.dNE3s) {
            try {
                ArrayList<com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8> arrayList = new ArrayList(this.zYD7SXW6);
                int i10 = this.fdmP9GD.get();
                for (com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8 : arrayList) {
                    if (this.xINpNt2d && this.fdmP9GD.get() == i10) {
                        if (this.zYD7SXW6.contains(rfq3aa8)) {
                            rfq3aa8.onConnectionFailed(connectionResult);
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eszJ2B0a() {
        this.xINpNt2d = false;
        this.fdmP9GD.incrementAndGet();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            new Exception();
            return false;
        }
        com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst = (com.google.android.gms.common.api.N1vNRFSd.AAnYcst) message.obj;
        synchronized (this.dNE3s) {
            try {
                if (this.xINpNt2d && this.njNibPNp.eszJ2B0a() && this.vo5p9AUA.contains(aAnYcst)) {
                    aAnYcst.onConnected(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public final void ivfTYNl(int i10) {
        VVpVRy.ivfTYNl(this.pz7TsV, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.pz7TsV.removeMessages(1);
        synchronized (this.dNE3s) {
            try {
                this.vskcqLTQ = true;
                ArrayList<com.google.android.gms.common.api.N1vNRFSd.AAnYcst> arrayList = new ArrayList(this.vo5p9AUA);
                int i11 = this.fdmP9GD.get();
                for (com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst : arrayList) {
                    if (!this.xINpNt2d || this.fdmP9GD.get() != i11) {
                        break;
                        break;
                    } else if (this.vo5p9AUA.contains(aAnYcst)) {
                        aAnYcst.onConnectionSuspended(i10);
                    }
                }
                this.gmzPK.clear();
                this.vskcqLTQ = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oZ7qYn(com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst) {
        VVpVRy.uTIfLNK0(aAnYcst);
        synchronized (this.dNE3s) {
            try {
                if (!this.vo5p9AUA.remove(aAnYcst)) {
                    String.valueOf(aAnYcst);
                } else if (this.vskcqLTQ) {
                    this.gmzPK.add(aAnYcst);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void osx7Pl0E(com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst) {
        VVpVRy.uTIfLNK0(aAnYcst);
        synchronized (this.dNE3s) {
            try {
                if (this.vo5p9AUA.contains(aAnYcst)) {
                    String.valueOf(aAnYcst);
                } else {
                    this.vo5p9AUA.add(aAnYcst);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.njNibPNp.eszJ2B0a()) {
            Handler handler = this.pz7TsV;
            handler.sendMessage(handler.obtainMessage(1, aAnYcst));
        }
    }

    public final void rjljd6i(com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        VVpVRy.uTIfLNK0(rfq3aa8);
        synchronized (this.dNE3s) {
            try {
                if (!this.zYD7SXW6.remove(rfq3aa8)) {
                    String.valueOf(rfq3aa8);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zDWsfFRp(Bundle bundle) {
        VVpVRy.ivfTYNl(this.pz7TsV, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.dNE3s) {
            try {
                VVpVRy.rJCQt16(!this.vskcqLTQ);
                this.pz7TsV.removeMessages(1);
                this.vskcqLTQ = true;
                VVpVRy.rJCQt16(this.gmzPK.isEmpty());
                ArrayList<com.google.android.gms.common.api.N1vNRFSd.AAnYcst> arrayList = new ArrayList(this.vo5p9AUA);
                int i10 = this.fdmP9GD.get();
                for (com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst : arrayList) {
                    if (!this.xINpNt2d || !this.njNibPNp.eszJ2B0a() || this.fdmP9GD.get() != i10) {
                        break;
                        break;
                        break;
                    } else if (!this.gmzPK.contains(aAnYcst)) {
                        aAnYcst.onConnected(bundle);
                    }
                }
                this.gmzPK.clear();
                this.vskcqLTQ = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
