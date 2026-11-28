package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class J4GSBH implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        double dETQUrp = 0.0d;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        boolean zC1pvtY = false;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        Point[] pointArr = null;
        zzn zznVar = null;
        zzq zzqVar = null;
        zzr zzrVar = null;
        zzt zztVar = null;
        zzs zzsVar = null;
        zzo zzoVar = null;
        zzk zzkVar = null;
        zzl zzlVar = null;
        zzm zzmVar = null;
        byte[] bArrDUI84 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    pointArr = (Point[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, Point.CREATOR);
                    break;
                case 7:
                    zznVar = (zzn) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzn.CREATOR);
                    break;
                case 8:
                    zzqVar = (zzq) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzq.CREATOR);
                    break;
                case 9:
                    zzrVar = (zzr) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzr.CREATOR);
                    break;
                case 10:
                    zztVar = (zzt) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzt.CREATOR);
                    break;
                case 11:
                    zzsVar = (zzs) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzs.CREATOR);
                    break;
                case 12:
                    zzoVar = (zzo) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzo.CREATOR);
                    break;
                case 13:
                    zzkVar = (zzk) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzk.CREATOR);
                    break;
                case 14:
                    zzlVar = (zzl) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzl.CREATOR);
                    break;
                case 15:
                    zzmVar = (zzm) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzm.CREATOR);
                    break;
                case 16:
                    bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 17:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 18:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzu(iZ3luKc, strRJCQt16, strRJCQt17, iZ3luKc2, pointArr, zznVar, zzqVar, zzrVar, zztVar, zzsVar, zzoVar, zzkVar, zzlVar, zzmVar, bArrDUI84, zC1pvtY, dETQUrp);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzu[i10];
    }
}
