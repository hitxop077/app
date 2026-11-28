package com.google.android.gms.cast.framework.media;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i19vi2zz.RFQ3AA8;
import mo6arccs.AAnYcst;
import uted8rvi.MY3jR;
import uted8rvi.N1vNRFSd;
import uted8rvi.VVpVRy;
import uted8rvi.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CastMediaOptions extends AbstractSafeParcelable {
    public final boolean fdmP9GD;
    public final VVpVRy gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final boolean xINpNt2d;
    public final NotificationOptions zYD7SXW6;
    public static final AAnYcst vskcqLTQ = new AAnYcst("CastMediaOptions");
    public static final Parcelable.Creator<CastMediaOptions> CREATOR = new N1vNRFSd();

    public CastMediaOptions(String str, String str2, IBinder iBinder, NotificationOptions notificationOptions, boolean z10, boolean z11) {
        VVpVRy w7Cnq5;
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        if (iBinder == null) {
            w7Cnq5 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            w7Cnq5 = iInterfaceQueryLocalInterface instanceof VVpVRy ? (VVpVRy) iInterfaceQueryLocalInterface : new W7Cnq5(iBinder);
        }
        this.gmzPK = w7Cnq5;
        this.zYD7SXW6 = notificationOptions;
        this.xINpNt2d = z10;
        this.fdmP9GD = z11;
    }

    public boolean egsKh() {
        return this.fdmP9GD;
    }

    public NotificationOptions fIz14cTt() {
        return this.zYD7SXW6;
    }

    public MY3jR q1ORKN() {
        VVpVRy vVpVRy = this.gmzPK;
        if (vVpVRy != null) {
            try {
                android.support.v4.media.MY3jR.eszJ2B0a(RFQ3AA8.jcL6PiUV(vVpVRy.ivfTYNl()));
                return null;
            } catch (RemoteException e10) {
                vskcqLTQ.aXYSYCVY(e10, "Unable to call %s on %s.", "getWrappedClientObject", VVpVRy.class.getSimpleName());
            }
        }
        return null;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, qLLw0g(), false);
        VVpVRy vVpVRy = this.gmzPK;
        yp21t1.AAnYcst.uYRSwDm(parcel, 4, vVpVRy == null ? null : vVpVRy.asBinder(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 5, fIz14cTt(), i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 6, this.xINpNt2d);
        yp21t1.AAnYcst.eLbhX59K(parcel, 7, egsKh());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.njNibPNp;
    }
}
