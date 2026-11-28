package H0;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.AYbzSm;
import com.google.android.gms.internal.mlkit_vision_barcode.EglOoPQ;
import com.google.android.gms.internal.mlkit_vision_barcode.MBkY20;
import com.google.android.gms.internal.mlkit_vision_barcode.NwDeEAw;
import com.google.android.gms.internal.mlkit_vision_barcode.TDJqxgsH;
import com.google.android.gms.internal.mlkit_vision_barcode.ZIAa4n;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F implements VVpVRy {
    public static final ZIAa4n oZ7qYn = ZIAa4n.zzh("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");
    public boolean aXYSYCVY;
    public TDJqxgsH dUI84;
    public boolean eLbhX59K;
    public boolean eszJ2B0a;
    public final D0.AAnYcst ivfTYNl;
    public final AYbzSm osx7Pl0E;
    public final Context zDWsfFRp;

    public U080F(Context context, D0.AAnYcst aAnYcst, AYbzSm aYbzSm) {
        this.zDWsfFRp = context;
        this.ivfTYNl = aAnYcst;
        this.osx7Pl0E = aYbzSm;
    }

    public static boolean eLbhX59K(Context context) {
        return DynamiteModule.eszJ2B0a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // H0.VVpVRy
    public final List aXYSYCVY(I0.MY3jR mY3jR) throws p699x0.MY3jR {
        if (this.dUI84 == null) {
            eszJ2B0a();
        }
        TDJqxgsH tDJqxgsH = (TDJqxgsH) f5zilcb.VVpVRy.uTIfLNK0(this.dUI84);
        if (!this.eszJ2B0a) {
            try {
                tDJqxgsH.eLbhX59K();
                this.eszJ2B0a = true;
            } catch (RemoteException e10) {
                throw new p699x0.MY3jR("Failed to init barcode scanner.", 13, e10);
            }
        }
        int iUTIfLNK0 = mY3jR.uTIfLNK0();
        if (mY3jR.oZ7qYn() == 35) {
            iUTIfLNK0 = ((Image.Plane[]) f5zilcb.VVpVRy.uTIfLNK0(mY3jR.qLLw0g()))[0].getRowStride();
        }
        try {
            List listAhxwvx7 = tDJqxgsH.ahxwvx7(J0.LNd998w.aXYSYCVY().eszJ2B0a(mY3jR), new zzyu(mY3jR.oZ7qYn(), iUTIfLNK0, mY3jR.rjljd6i(), J0.AAnYcst.eszJ2B0a(mY3jR.q1ORKN()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listAhxwvx7.iterator();
            while (it2.hasNext()) {
                arrayList.add(new F0.MY3jR(new SFMiYa((zzyb) it2.next()), mY3jR.dUI84()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new p699x0.MY3jR("Failed to run barcode scanner.", 13, e11);
        }
    }

    @Override // H0.VVpVRy
    public final boolean eszJ2B0a() throws p699x0.MY3jR {
        if (this.dUI84 != null) {
            return this.aXYSYCVY;
        }
        if (eLbhX59K(this.zDWsfFRp)) {
            this.aXYSYCVY = true;
            try {
                this.dUI84 = zDWsfFRp(DynamiteModule.eLbhX59K, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e10) {
                throw new p699x0.MY3jR("Failed to create thick barcode scanner.", 13, e10);
            } catch (DynamiteModule.MY3jR e11) {
                throw new p699x0.MY3jR("Failed to load the bundled barcode module.", 13, e11);
            }
        } else {
            this.aXYSYCVY = false;
            if (!B0.Bv3FS.eszJ2B0a(this.zDWsfFRp, oZ7qYn)) {
                if (!this.eLbhX59K) {
                    B0.Bv3FS.zDWsfFRp(this.zDWsfFRp, ZIAa4n.zzh("barcode", "tflite_dynamite"));
                    this.eLbhX59K = true;
                }
                AAnYcst.ivfTYNl(this.osx7Pl0E, NwDeEAw.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new p699x0.MY3jR("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.dUI84 = zDWsfFRp(DynamiteModule.aXYSYCVY, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.MY3jR e12) {
                AAnYcst.ivfTYNl(this.osx7Pl0E, NwDeEAw.OPTIONAL_MODULE_INIT_ERROR);
                throw new p699x0.MY3jR("Failed to create thin barcode scanner.", 13, e12);
            }
        }
        AAnYcst.ivfTYNl(this.osx7Pl0E, NwDeEAw.NO_ERROR);
        return this.aXYSYCVY;
    }

    public final TDJqxgsH zDWsfFRp(DynamiteModule.AAnYcst aAnYcst, String str, String str2) {
        MBkY20 mBkY20M8rcW6 = EglOoPQ.m8rcW6(DynamiteModule.ivfTYNl(this.zDWsfFRp, aAnYcst, str).zDWsfFRp(str2));
        D0.AAnYcst aAnYcst2 = this.ivfTYNl;
        i19vi2zz.AAnYcst aAnYcstAhxwvx7 = i19vi2zz.RFQ3AA8.ahxwvx7(this.zDWsfFRp);
        int iEszJ2B0a = aAnYcst2.eszJ2B0a();
        boolean z10 = true;
        if (!aAnYcst2.zDWsfFRp() && this.ivfTYNl.aXYSYCVY() == null) {
            z10 = false;
        }
        return mBkY20M8rcW6.qCP0O(aAnYcstAhxwvx7, new zzyd(iEszJ2B0a, z10));
    }

    @Override // H0.VVpVRy
    public final void zzb() {
        TDJqxgsH tDJqxgsH = this.dUI84;
        if (tDJqxgsH != null) {
            try {
                tDJqxgsH.zDWsfFRp();
            } catch (RemoteException unused) {
            }
            this.dUI84 = null;
            this.eszJ2B0a = false;
        }
    }
}
