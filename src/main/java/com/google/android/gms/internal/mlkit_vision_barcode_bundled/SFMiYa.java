package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        byte[] bArrDUI84 = null;
        Point[] pointArr = null;
        zzar zzarVar = null;
        zzau zzauVar = null;
        zzav zzavVar = null;
        zzax zzaxVar = null;
        zzaw zzawVar = null;
        zzas zzasVar = null;
        zzao zzaoVar = null;
        zzap zzapVar = null;
        zzaq zzaqVar = null;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 5:
                    pointArr = (Point[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, Point.CREATOR);
                    break;
                case 6:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    zzarVar = (zzar) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzar.CREATOR);
                    break;
                case 8:
                    zzauVar = (zzau) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzau.CREATOR);
                    break;
                case 9:
                    zzavVar = (zzav) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzav.CREATOR);
                    break;
                case 10:
                    zzaxVar = (zzax) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzax.CREATOR);
                    break;
                case 11:
                    zzawVar = (zzaw) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzaw.CREATOR);
                    break;
                case 12:
                    zzasVar = (zzas) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzas.CREATOR);
                    break;
                case 13:
                    zzaoVar = (zzao) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzao.CREATOR);
                    break;
                case 14:
                    zzapVar = (zzap) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzap.CREATOR);
                    break;
                case 15:
                    zzaqVar = (zzaq) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzaq.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzay(iZ3luKc, strRJCQt16, strRJCQt17, bArrDUI84, pointArr, iZ3luKc2, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzay[i10];
    }
}
