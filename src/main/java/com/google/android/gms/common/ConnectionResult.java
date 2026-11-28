package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import net.one97.paytm.nativesdk.common.model.SdkException;
import uchv3v.Gyx10a;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {
    public final PendingIntent gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final Integer xINpNt2d;
    public final String zYD7SXW6;
    public static final ConnectionResult fdmP9GD = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new Gyx10a();

    public ConnectionResult(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = pendingIntent;
        this.zYD7SXW6 = str;
        this.xINpNt2d = num;
    }

    public static String aB0u11(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return SdkException.NETWORK_ERROR;
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i10);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public PendingIntent egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.vo5p9AUA == connectionResult.vo5p9AUA && Lx1jI.eszJ2B0a(this.gmzPK, connectionResult.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, connectionResult.zYD7SXW6) && Lx1jI.eszJ2B0a(this.xINpNt2d, connectionResult.xINpNt2d);
    }

    public boolean fIz14cTt() {
        return (this.vo5p9AUA == 0 || this.gmzPK == null) ? false : true;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.vo5p9AUA), this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public Integer qLLw0g() {
        return this.xINpNt2d;
    }

    public String toString() {
        Lx1jI.MY3jR mY3jRELbhX59K = Lx1jI.eLbhX59K(this);
        mY3jRELbhX59K.eszJ2B0a("statusCode", aB0u11(this.vo5p9AUA));
        mY3jRELbhX59K.eszJ2B0a("resolution", this.gmzPK);
        mY3jRELbhX59K.eszJ2B0a("message", this.zYD7SXW6);
        mY3jRELbhX59K.eszJ2B0a("clientMethodKey", this.xINpNt2d);
        return mY3jRELbhX59K.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.yxejkub(parcel, 2, q1ORKN());
        AAnYcst.c1pvtY(parcel, 3, egsKh(), i10, false);
        AAnYcst.mK94T(parcel, 4, yxejkub(), false);
        AAnYcst.jAM6dcNA(parcel, 5, qLLw0g(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.zYD7SXW6;
    }

    public boolean zlPyDfl() {
        return this.vo5p9AUA == 0;
    }

    public ConnectionResult(int i10) {
        this(i10, null, null);
    }

    public ConnectionResult(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public ConnectionResult(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }
}
