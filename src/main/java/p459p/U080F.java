package p459p;

import a4dh7ol.HicDZW;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.appindexing.internal.zzz;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F {
    public final HicDZW aXYSYCVY = new HicDZW();
    public final /* synthetic */ VI3TfJlk eLbhX59K;
    public final zzz eszJ2B0a;

    public U080F(VI3TfJlk vI3TfJlk, zzz zzzVar) {
        this.eLbhX59K = vI3TfJlk;
        this.eszJ2B0a = zzzVar;
    }

    public final void aXYSYCVY() {
        synchronized (this.eLbhX59K.gmzPK) {
            VVpVRy.rJCQt16(this.eLbhX59K.zYD7SXW6 == 0);
            this.eLbhX59K.zYD7SXW6 = 1;
        }
        this.eLbhX59K.njNibPNp.oyaOvpOs(new SFMiYa(this, null)).osx7Pl0E(this.eLbhX59K, new OnFailureListener(this) { // from class: p.Bv3FS
            public final U080F eszJ2B0a;

            {
                this.eszJ2B0a = this;
            }

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.eszJ2B0a.eLbhX59K(exc);
            }
        });
    }

    public final /* synthetic */ void eLbhX59K(Exception exc) {
        U080F u080f;
        synchronized (this.eLbhX59K.gmzPK) {
            try {
                if (this.eLbhX59K.gmzPK.peek() == this) {
                    this.eLbhX59K.gmzPK.remove();
                    this.eLbhX59K.zYD7SXW6 = 0;
                    u080f = (U080F) this.eLbhX59K.gmzPK.peek();
                } else {
                    u080f = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.aXYSYCVY.zDWsfFRp(exc);
        if (u080f != null) {
            u080f.aXYSYCVY();
        }
    }

    public final Task eszJ2B0a() {
        return this.aXYSYCVY.eszJ2B0a();
    }
}
