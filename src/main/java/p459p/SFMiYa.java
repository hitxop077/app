package p459p;

import a4dh7ol.HicDZW;
import com.google.android.gms.common.api.MY3jR;
import com.google.firebase.appindexing.internal.zzg;
import f5zilcb.VVpVRy;
import jcwfs78.JmXmcSi;
import p399n.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends JmXmcSi {
    public final /* synthetic */ U080F zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SFMiYa(U080F u080f, JQAVH jqavh) {
        super(null, false, 9002);
        this.zDWsfFRp = u080f;
    }

    @Override // jcwfs78.JmXmcSi
    public final /* bridge */ /* synthetic */ void zDWsfFRp(MY3jR.AAnYcst aAnYcst, HicDZW hicDZW) {
        zzg zzgVarAhxwvx7 = ((XR9Xco) ((GU39Hcg) aAnYcst).ceTXybVl()).ahxwvx7(new VVpVRy(this, hicDZW), this.zDWsfFRp.eszJ2B0a);
        int i10 = zzgVarAhxwvx7 == null ? 2 : zzgVarAhxwvx7.njNibPNp;
        boolean z10 = true;
        U080F u080f = null;
        if (i10 == 3) {
            H8UuVVi.aXYSYCVY(4);
            if (hicDZW.ivfTYNl(null)) {
                synchronized (this.zDWsfFRp.eLbhX59K.gmzPK) {
                    try {
                        if (this.zDWsfFRp.eLbhX59K.zYD7SXW6 == 0) {
                            u080f = (U080F) this.zDWsfFRp.eLbhX59K.gmzPK.peek();
                            VVpVRy.rJCQt16(u080f == this.zDWsfFRp);
                        } else {
                            this.zDWsfFRp.eLbhX59K.zYD7SXW6 = 2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            if (i10 != 1) {
                H8UuVVi.aXYSYCVY(6);
                if (hicDZW.ivfTYNl(null)) {
                    this.zDWsfFRp.aXYSYCVY.aXYSYCVY(new LNd998w("Indexing error."));
                }
            }
            synchronized (this.zDWsfFRp.eLbhX59K.gmzPK) {
                if (((U080F) this.zDWsfFRp.eLbhX59K.gmzPK.poll()) != this.zDWsfFRp) {
                    z10 = false;
                }
                VVpVRy.rJCQt16(z10);
                u080f = (U080F) this.zDWsfFRp.eLbhX59K.gmzPK.peek();
                this.zDWsfFRp.eLbhX59K.zYD7SXW6 = 0;
            }
        }
        if (u080f != null) {
            u080f.aXYSYCVY();
        }
    }
}
