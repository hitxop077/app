package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.AjKBk;
import i19vi2zz.RFQ3AA8;
import uchv3v.IMpOqqn;
import uchv3v.Qq2TyU2J;
import uchv3v.RkdvoZ;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new Qq2TyU2J();
    public final boolean gmzPK;
    public final String njNibPNp;
    public final RkdvoZ vo5p9AUA;
    public final boolean zYD7SXW6;

    public zzt(String str, RkdvoZ rkdvoZ, boolean z10, boolean z11) {
        this.njNibPNp = str;
        this.vo5p9AUA = rkdvoZ;
        this.gmzPK = z10;
        this.zYD7SXW6 = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, str, false);
        RkdvoZ rkdvoZ = this.vo5p9AUA;
        if (rkdvoZ == null) {
            rkdvoZ = null;
        }
        AAnYcst.uYRSwDm(parcel, 2, rkdvoZ, false);
        AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        AAnYcst.eLbhX59K(parcel, 4, this.zYD7SXW6);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzt(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.njNibPNp = str;
        IMpOqqn iMpOqqn = null;
        if (iBinder != null) {
            try {
                i19vi2zz.AAnYcst aAnYcstAXYSYCVY = AjKBk.ouycaSm(iBinder).aXYSYCVY();
                byte[] bArr = aAnYcstAXYSYCVY == null ? null : (byte[]) RFQ3AA8.jcL6PiUV(aAnYcstAXYSYCVY);
                if (bArr != null) {
                    iMpOqqn = new IMpOqqn(bArr);
                }
            } catch (RemoteException unused) {
            }
        }
        this.vo5p9AUA = iMpOqqn;
        this.gmzPK = z10;
        this.zYD7SXW6 = z11;
    }
}
