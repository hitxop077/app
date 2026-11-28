package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LksRT6 extends U080F implements RkdvoZ {
    public LksRT6() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.U080F
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            aXYSYCVY();
            parcel2.writeNoException();
        } else if (i10 == 2) {
            zDWsfFRp();
            parcel2.writeNoException();
        } else if (i10 == 3) {
            i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
            zzcc zzccVar = (zzcc) RNKsLmd.eszJ2B0a(parcel, zzcc.CREATOR);
            RNKsLmd.aXYSYCVY(parcel);
            List listN40GqHTQ = n40GqHTQ(aAnYcstOuycaSm, zzccVar);
            parcel2.writeNoException();
            parcel2.writeTypedList(listN40GqHTQ);
        } else if (i10 == 4) {
            i19vi2zz.AAnYcst aAnYcstOuycaSm2 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
            zzcc zzccVar2 = (zzcc) RNKsLmd.eszJ2B0a(parcel, zzcc.CREATOR);
            zzbc zzbcVar = (zzbc) RNKsLmd.eszJ2B0a(parcel, zzbc.CREATOR);
            RNKsLmd.aXYSYCVY(parcel);
            List listKsKCnVS = ksKCnVS(aAnYcstOuycaSm2, zzccVar2, zzbcVar);
            parcel2.writeNoException();
            parcel2.writeTypedList(listKsKCnVS);
        } else {
            if (i10 != 5) {
                return false;
            }
            zzbe zzbeVar = (zzbe) RNKsLmd.eszJ2B0a(parcel, zzbe.CREATOR);
            RNKsLmd.aXYSYCVY(parcel);
            aNB31q(zzbeVar);
            parcel2.writeNoException();
        }
        return true;
    }
}
