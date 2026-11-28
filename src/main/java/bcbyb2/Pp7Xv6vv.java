package bcbyb2;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzp;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Pp7Xv6vv implements Runnable {
    public final /* synthetic */ boolean fdmP9GD;
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ Eu8HaRy vskcqLTQ;
    public final /* synthetic */ zzp xINpNt2d;
    public final /* synthetic */ String zYD7SXW6;

    public Pp7Xv6vv(Eu8HaRy eu8HaRy, AtomicReference atomicReference, String str, String str2, String str3, zzp zzpVar, boolean z10) {
        this.njNibPNp = atomicReference;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = zzpVar;
        this.fdmP9GD = z10;
        this.vskcqLTQ = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.njNibPNp) {
            try {
                try {
                    Rdh1Vb rdh1Vb = this.vskcqLTQ.zDWsfFRp;
                    if (rdh1Vb == null) {
                        this.vskcqLTQ.dUI84().gA0EO().zDWsfFRp("(legacy) Failed to get user properties; not connected to service", O4dWSEah.oyaOvpOs(this.vo5p9AUA), this.gmzPK, this.zYD7SXW6);
                        this.njNibPNp.set(Collections.EMPTY_LIST);
                        this.njNibPNp.notify();
                    } else {
                        if (TextUtils.isEmpty(this.vo5p9AUA)) {
                            f5zilcb.VVpVRy.uTIfLNK0(this.xINpNt2d);
                            this.njNibPNp.set(rdh1Vb.rJZoEBN(this.gmzPK, this.zYD7SXW6, this.fdmP9GD, this.xINpNt2d));
                        } else {
                            this.njNibPNp.set(rdh1Vb.mK94T(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.fdmP9GD));
                        }
                        this.vskcqLTQ.cn2fu();
                        this.njNibPNp.notify();
                    }
                } catch (RemoteException e10) {
                    this.vskcqLTQ.dUI84().gA0EO().zDWsfFRp("(legacy) Failed to get user properties; remote exception", O4dWSEah.oyaOvpOs(this.vo5p9AUA), this.gmzPK, e10);
                    this.njNibPNp.set(Collections.EMPTY_LIST);
                    this.njNibPNp.notify();
                }
            } catch (Throwable th2) {
                this.njNibPNp.notify();
                throw th2;
            }
        }
    }
}
