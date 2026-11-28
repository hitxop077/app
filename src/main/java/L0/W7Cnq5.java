package L0;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.MF0hzK;
import com.google.android.gms.internal.mlkit_vision_text_common.U8IuGi0;
import com.google.android.gms.internal.mlkit_vision_text_common.zzd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements U080F {
    public final zzp aXYSYCVY = new zzp(null);
    public boolean eLbhX59K;
    public final Context eszJ2B0a;
    public MF0hzK zDWsfFRp;

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
    }

    @Override // L0.U080F
    public final K0.MY3jR aXYSYCVY(I0.MY3jR mY3jR) throws p699x0.MY3jR {
        Bitmap bitmapIvfTYNl;
        int iEszJ2B0a;
        if (this.zDWsfFRp == null) {
            zzb();
        }
        if (this.zDWsfFRp == null) {
            throw new p699x0.MY3jR("Waiting for the text recognition module to be downloaded. Please wait.", 14);
        }
        if (mY3jR.oZ7qYn() == -1) {
            bitmapIvfTYNl = mY3jR.ivfTYNl();
            iEszJ2B0a = J0.AAnYcst.eszJ2B0a(mY3jR.q1ORKN());
        } else {
            bitmapIvfTYNl = J0.RFQ3AA8.osx7Pl0E().ivfTYNl(mY3jR);
            iEszJ2B0a = 0;
        }
        int i10 = iEszJ2B0a;
        try {
            return VVpVRy.eszJ2B0a(((MF0hzK) f5zilcb.VVpVRy.uTIfLNK0(this.zDWsfFRp)).ahxwvx7(i19vi2zz.RFQ3AA8.ahxwvx7(bitmapIvfTYNl), new zzd(mY3jR.uTIfLNK0(), mY3jR.rjljd6i(), 0, 0L, i10)), mY3jR.dUI84());
        } catch (RemoteException e10) {
            throw new p699x0.MY3jR("Failed to run legacy text recognizer.", 13, e10);
        }
    }

    @Override // L0.U080F
    public final void eszJ2B0a() {
        MF0hzK mF0hzK = this.zDWsfFRp;
        if (mF0hzK != null) {
            try {
                mF0hzK.aXYSYCVY();
            } catch (RemoteException unused) {
            }
            this.zDWsfFRp = null;
        }
    }

    @Override // L0.U080F
    public final void zzb() throws p699x0.MY3jR {
        if (this.zDWsfFRp != null) {
            return;
        }
        try {
            MF0hzK mF0hzKLLajV96G = U8IuGi0.m8rcW6(DynamiteModule.ivfTYNl(this.eszJ2B0a, DynamiteModule.aXYSYCVY, "com.google.android.gms.vision.dynamite").zDWsfFRp("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator")).lLajV96G(i19vi2zz.RFQ3AA8.ahxwvx7(this.eszJ2B0a), this.aXYSYCVY);
            this.zDWsfFRp = mF0hzKLLajV96G;
            if (mF0hzKLLajV96G != null || this.eLbhX59K) {
                return;
            }
            B0.Bv3FS.eLbhX59K(this.eszJ2B0a, "ocr");
            this.eLbhX59K = true;
        } catch (RemoteException e10) {
            throw new p699x0.MY3jR("Failed to create legacy text recognizer.", 13, e10);
        } catch (DynamiteModule.MY3jR e11) {
            throw new p699x0.MY3jR("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }
}
