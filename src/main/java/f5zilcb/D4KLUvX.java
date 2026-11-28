package f5zilcb;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class D4KLUvX implements Parcelable.Creator {
    public static void eszJ2B0a(GetServiceRequest getServiceRequest, Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, getServiceRequest.njNibPNp);
        yp21t1.AAnYcst.yxejkub(parcel, 2, getServiceRequest.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, getServiceRequest.gmzPK);
        yp21t1.AAnYcst.mK94T(parcel, 4, getServiceRequest.zYD7SXW6, false);
        yp21t1.AAnYcst.uYRSwDm(parcel, 5, getServiceRequest.xINpNt2d, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 6, getServiceRequest.fdmP9GD, i10, false);
        yp21t1.AAnYcst.ivfTYNl(parcel, 7, getServiceRequest.vskcqLTQ, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 8, getServiceRequest.pz7TsV, i10, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 10, getServiceRequest.dNE3s, i10, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 11, getServiceRequest.i2VlO, i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 12, getServiceRequest.zigsCJW);
        yp21t1.AAnYcst.yxejkub(parcel, 13, getServiceRequest.ca3iT);
        yp21t1.AAnYcst.eLbhX59K(parcel, 14, getServiceRequest.bBHqyf);
        yp21t1.AAnYcst.mK94T(parcel, 15, getServiceRequest.qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        Scope[] scopeArr = GetServiceRequest.cOkM2;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.sRtu3PUY;
        Feature[] featureArr2 = featureArr;
        String strRJCQt16 = null;
        IBinder iBinderFk0tr = null;
        Account account = null;
        String strRJCQt17 = null;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        boolean zC1pvtY = false;
        int iZ3luKc4 = 0;
        boolean zC1pvtY2 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 3:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 6:
                    scopeArr = (Scope[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, Scope.CREATOR);
                    break;
                case 7:
                    bundle = yp21t1.MY3jR.osx7Pl0E(parcel, iGA0EO);
                    break;
                case 8:
                    account = (Account) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Account.CREATOR);
                    break;
                case 9:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 10:
                    featureArr = (Feature[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, Feature.CREATOR);
                    break;
                case 12:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 13:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 14:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 15:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new GetServiceRequest(iZ3luKc, iZ3luKc2, iZ3luKc3, strRJCQt16, iBinderFk0tr, scopeArr, bundle, account, featureArr, featureArr2, zC1pvtY, iZ3luKc4, zC1pvtY2, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GetServiceRequest[i10];
    }
}
