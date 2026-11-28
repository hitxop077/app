package L0;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.IRrwwG;
import com.google.android.gms.internal.mlkit_vision_text_common.IWz0xF;
import com.google.android.gms.internal.mlkit_vision_text_common.RxOSikXE;
import com.google.android.gms.internal.mlkit_vision_text_common.U9qpao;
import com.google.android.gms.internal.mlkit_vision_text_common.Xn3EJLX;
import com.google.android.gms.internal.mlkit_vision_text_common.zzuq;
import com.google.android.gms.internal.mlkit_vision_text_common.zzvh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements U080F {
    public final K0.LNd998w aXYSYCVY;
    public boolean eLbhX59K;
    public final Context eszJ2B0a;
    public final U9qpao ivfTYNl;
    public Xn3EJLX osx7Pl0E;
    public boolean zDWsfFRp;

    public XbU7b(Context context, K0.LNd998w lNd998w, U9qpao u9qpao) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = lNd998w;
        this.ivfTYNl = u9qpao;
    }

    public static zzvh eLbhX59K(K0.LNd998w lNd998w, String str) {
        int i10;
        String strELbhX59K = lNd998w.eLbhX59K();
        String strDUI84 = lNd998w.dUI84();
        switch (lNd998w.osx7Pl0E()) {
            case 1:
                i10 = 2;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 9;
                break;
            default:
                i10 = 1;
                break;
        }
        return new zzvh(strELbhX59K, strDUI84, str, true, i10 - 1, lNd998w.ivfTYNl(), false);
    }

    @Override // L0.U080F
    public final K0.MY3jR aXYSYCVY(I0.MY3jR mY3jR) throws p699x0.MY3jR {
        if (this.osx7Pl0E == null) {
            zzb();
        }
        Xn3EJLX xn3EJLX = (Xn3EJLX) f5zilcb.VVpVRy.uTIfLNK0(this.osx7Pl0E);
        if (!this.eLbhX59K) {
            try {
                xn3EJLX.eLbhX59K();
                this.eLbhX59K = true;
            } catch (RemoteException e10) {
                throw new p699x0.MY3jR("Failed to init text recognizer ".concat(String.valueOf(this.aXYSYCVY.aXYSYCVY())), 13, e10);
            }
        }
        try {
            return new K0.MY3jR(xn3EJLX.ahxwvx7(J0.LNd998w.aXYSYCVY().eszJ2B0a(mY3jR), new zzuq(mY3jR.oZ7qYn(), mY3jR.uTIfLNK0(), mY3jR.rjljd6i(), J0.AAnYcst.eszJ2B0a(mY3jR.q1ORKN()), SystemClock.elapsedRealtime())), mY3jR.dUI84());
        } catch (RemoteException e11) {
            throw new p699x0.MY3jR("Failed to run text recognizer ".concat(String.valueOf(this.aXYSYCVY.aXYSYCVY())), 13, e11);
        }
    }

    @Override // L0.U080F
    public final void eszJ2B0a() {
        Xn3EJLX xn3EJLX = this.osx7Pl0E;
        if (xn3EJLX != null) {
            try {
                xn3EJLX.zDWsfFRp();
            } catch (RemoteException unused) {
                "Failed to release text recognizer ".concat(String.valueOf(this.aXYSYCVY.aXYSYCVY()));
            }
            this.osx7Pl0E = null;
        }
        this.eLbhX59K = false;
    }

    @Override // L0.U080F
    public final void zzb() throws p699x0.MY3jR {
        Xn3EJLX xn3EJLXVZ7b2;
        if (this.osx7Pl0E != null) {
            return;
        }
        try {
            if (this.aXYSYCVY.zDWsfFRp()) {
                xn3EJLXVZ7b2 = IWz0xF.m8rcW6(DynamiteModule.ivfTYNl(this.eszJ2B0a, DynamiteModule.eLbhX59K, this.aXYSYCVY.rjljd6i()).zDWsfFRp("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator")).iqeJCB(i19vi2zz.RFQ3AA8.ahxwvx7(this.eszJ2B0a), eLbhX59K(this.aXYSYCVY, null));
            } else {
                IRrwwG iRrwwGM8rcW6 = IWz0xF.m8rcW6(DynamiteModule.ivfTYNl(this.eszJ2B0a, DynamiteModule.aXYSYCVY, this.aXYSYCVY.rjljd6i()).zDWsfFRp("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator"));
                xn3EJLXVZ7b2 = this.aXYSYCVY.osx7Pl0E() == 1 ? iRrwwGM8rcW6.vZ7b2(i19vi2zz.RFQ3AA8.ahxwvx7(this.eszJ2B0a)) : iRrwwGM8rcW6.iqeJCB(i19vi2zz.RFQ3AA8.ahxwvx7(this.eszJ2B0a), eLbhX59K(this.aXYSYCVY, null));
            }
            this.osx7Pl0E = xn3EJLXVZ7b2;
            MY3jR.aXYSYCVY(this.ivfTYNl, this.aXYSYCVY.zDWsfFRp(), RxOSikXE.NO_ERROR);
        } catch (RemoteException e10) {
            MY3jR.aXYSYCVY(this.ivfTYNl, this.aXYSYCVY.zDWsfFRp(), RxOSikXE.OPTIONAL_MODULE_INIT_ERROR);
            throw new p699x0.MY3jR("Failed to create text recognizer ".concat(String.valueOf(this.aXYSYCVY.aXYSYCVY())), 13, e10);
        } catch (DynamiteModule.MY3jR e11) {
            MY3jR.aXYSYCVY(this.ivfTYNl, this.aXYSYCVY.zDWsfFRp(), RxOSikXE.OPTIONAL_MODULE_NOT_AVAILABLE);
            if (this.aXYSYCVY.zDWsfFRp()) {
                throw new p699x0.MY3jR(String.format("Failed to load text module %s. %s", this.aXYSYCVY.aXYSYCVY(), e11.getMessage()), 13, e11);
            }
            if (!this.zDWsfFRp) {
                B0.Bv3FS.ivfTYNl(this.eszJ2B0a, AAnYcst.eszJ2B0a(this.aXYSYCVY));
                this.zDWsfFRp = true;
            }
            throw new p699x0.MY3jR("Waiting for the text optional module to be downloaded. Please wait.", 14);
        }
    }
}
