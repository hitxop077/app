package H0;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.AYbzSm;
import com.google.android.gms.internal.mlkit_vision_barcode.NwDeEAw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a implements VVpVRy {
    public final Context aXYSYCVY;
    public final zzah eLbhX59K;
    public boolean eszJ2B0a;
    public com.google.android.gms.internal.mlkit_vision_barcode.JQAVH ivfTYNl;
    public final AYbzSm zDWsfFRp;

    public Gyx10a(Context context, D0.AAnYcst aAnYcst, AYbzSm aYbzSm) {
        zzah zzahVar = new zzah();
        this.eLbhX59K = zzahVar;
        this.aXYSYCVY = context;
        zzahVar.njNibPNp = aAnYcst.eszJ2B0a();
        this.zDWsfFRp = aYbzSm;
    }

    @Override // H0.VVpVRy
    public final List aXYSYCVY(I0.MY3jR mY3jR) throws p699x0.MY3jR {
        zzu[] zzuVarArrMnnFu;
        if (this.ivfTYNl == null) {
            eszJ2B0a();
        }
        com.google.android.gms.internal.mlkit_vision_barcode.JQAVH jqavh = this.ivfTYNl;
        if (jqavh == null) {
            throw new p699x0.MY3jR("Error initializing the legacy barcode scanner.", 14);
        }
        com.google.android.gms.internal.mlkit_vision_barcode.JQAVH jqavh2 = (com.google.android.gms.internal.mlkit_vision_barcode.JQAVH) f5zilcb.VVpVRy.uTIfLNK0(jqavh);
        zzan zzanVar = new zzan(mY3jR.uTIfLNK0(), mY3jR.rjljd6i(), 0, 0L, J0.AAnYcst.eszJ2B0a(mY3jR.q1ORKN()));
        try {
            int iOZ7qYn = mY3jR.oZ7qYn();
            if (iOZ7qYn == -1) {
                zzuVarArrMnnFu = jqavh2.mnnFu(i19vi2zz.RFQ3AA8.ahxwvx7(mY3jR.ivfTYNl()), zzanVar);
            } else if (iOZ7qYn == 17) {
                zzuVarArrMnnFu = jqavh2.ahxwvx7(i19vi2zz.RFQ3AA8.ahxwvx7(mY3jR.osx7Pl0E()), zzanVar);
            } else if (iOZ7qYn == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) f5zilcb.VVpVRy.uTIfLNK0(mY3jR.qLLw0g());
                zzanVar.njNibPNp = planeArr[0].getRowStride();
                zzuVarArrMnnFu = jqavh2.ahxwvx7(i19vi2zz.RFQ3AA8.ahxwvx7(planeArr[0].getBuffer()), zzanVar);
            } else {
                if (iOZ7qYn != 842094169) {
                    throw new p699x0.MY3jR("Unsupported image format: " + mY3jR.oZ7qYn(), 3);
                }
                zzuVarArrMnnFu = jqavh2.ahxwvx7(i19vi2zz.RFQ3AA8.ahxwvx7(J0.RFQ3AA8.osx7Pl0E().zDWsfFRp(mY3jR, false)), zzanVar);
            }
            ArrayList arrayList = new ArrayList();
            for (zzu zzuVar : zzuVarArrMnnFu) {
                arrayList.add(new F0.MY3jR(new VI3TfJlk(zzuVar), mY3jR.dUI84()));
            }
            return arrayList;
        } catch (RemoteException e10) {
            throw new p699x0.MY3jR("Failed to detect with legacy barcode detector", 13, e10);
        }
    }

    @Override // H0.VVpVRy
    public final boolean eszJ2B0a() throws p699x0.MY3jR {
        if (this.ivfTYNl != null) {
            return false;
        }
        try {
            com.google.android.gms.internal.mlkit_vision_barcode.JQAVH jqavhYeAakhkZ = com.google.android.gms.internal.mlkit_vision_barcode.Bv3FS.m8rcW6(DynamiteModule.ivfTYNl(this.aXYSYCVY, DynamiteModule.aXYSYCVY, "com.google.android.gms.vision.dynamite").zDWsfFRp("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).yeAakhkZ(i19vi2zz.RFQ3AA8.ahxwvx7(this.aXYSYCVY), this.eLbhX59K);
            this.ivfTYNl = jqavhYeAakhkZ;
            if (jqavhYeAakhkZ == null && !this.eszJ2B0a) {
                B0.Bv3FS.eLbhX59K(this.aXYSYCVY, "barcode");
                this.eszJ2B0a = true;
                AAnYcst.ivfTYNl(this.zDWsfFRp, NwDeEAw.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new p699x0.MY3jR("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            AAnYcst.ivfTYNl(this.zDWsfFRp, NwDeEAw.NO_ERROR);
            return false;
        } catch (RemoteException e10) {
            throw new p699x0.MY3jR("Failed to create legacy barcode detector.", 13, e10);
        } catch (DynamiteModule.MY3jR e11) {
            throw new p699x0.MY3jR("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }

    @Override // H0.VVpVRy
    public final void zzb() {
        com.google.android.gms.internal.mlkit_vision_barcode.JQAVH jqavh = this.ivfTYNl;
        if (jqavh != null) {
            try {
                jqavh.aXYSYCVY();
            } catch (RemoteException unused) {
            }
            this.ivfTYNl = null;
        }
    }
}
