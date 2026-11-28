package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NnlU3j2H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        byte[] bArrDUI84 = null;
        Point[] pointArr = null;
        zzxu zzxuVar = null;
        zzxx zzxxVar = null;
        zzxy zzxyVar = null;
        zzya zzyaVar = null;
        zzxz zzxzVar = null;
        zzxv zzxvVar = null;
        zzxr zzxrVar = null;
        zzxs zzxsVar = null;
        zzxt zzxtVar = null;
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
                    zzxuVar = (zzxu) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxu.CREATOR);
                    break;
                case 8:
                    zzxxVar = (zzxx) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxx.CREATOR);
                    break;
                case 9:
                    zzxyVar = (zzxy) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxy.CREATOR);
                    break;
                case 10:
                    zzyaVar = (zzya) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzya.CREATOR);
                    break;
                case 11:
                    zzxzVar = (zzxz) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxz.CREATOR);
                    break;
                case 12:
                    zzxvVar = (zzxv) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxv.CREATOR);
                    break;
                case 13:
                    zzxrVar = (zzxr) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxr.CREATOR);
                    break;
                case 14:
                    zzxsVar = (zzxs) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxs.CREATOR);
                    break;
                case 15:
                    zzxtVar = (zzxt) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxt.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzyb(iZ3luKc, strRJCQt16, strRJCQt17, bArrDUI84, pointArr, iZ3luKc2, zzxuVar, zzxxVar, zzxyVar, zzyaVar, zzxzVar, zzxvVar, zzxrVar, zzxsVar, zzxtVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzyb[i10];
    }
}
