package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements Bv3FS, ReflectedParcelable {
    public final PendingIntent gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public final ConnectionResult zYD7SXW6;
    public static final Status xINpNt2d = new Status(-1);
    public static final Status fdmP9GD = new Status(0);
    public static final Status vskcqLTQ = new Status(14);
    public static final Status pz7TsV = new Status(8);
    public static final Status dNE3s = new Status(15);
    public static final Status i2VlO = new Status(16);
    public static final Status zigsCJW = new Status(17);
    public static final Status ca3iT = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new Jg4Z0Io9();

    public Status(int i10, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = pendingIntent;
        this.zYD7SXW6 = connectionResult;
    }

    public void aB0u11(Activity activity, int i10) throws IntentSender.SendIntentException {
        if (fIz14cTt()) {
            Bundle bundle = an89d.U080F.yxejkub() ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            PendingIntent pendingIntent = this.gmzPK;
            f5zilcb.VVpVRy.uTIfLNK0(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0, bundle);
        }
    }

    public String egsKh() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.njNibPNp == status.njNibPNp && f5zilcb.Lx1jI.eszJ2B0a(this.vo5p9AUA, status.vo5p9AUA) && f5zilcb.Lx1jI.eszJ2B0a(this.gmzPK, status.gmzPK) && f5zilcb.Lx1jI.eszJ2B0a(this.zYD7SXW6, status.zYD7SXW6);
    }

    public boolean fIz14cTt() {
        return this.gmzPK != null;
    }

    public int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public PendingIntent q1ORKN() {
        return this.gmzPK;
    }

    public ConnectionResult qLLw0g() {
        return this.zYD7SXW6;
    }

    public String toString() {
        f5zilcb.Lx1jI.MY3jR mY3jRELbhX59K = f5zilcb.Lx1jI.eLbhX59K(this);
        mY3jRELbhX59K.eszJ2B0a("statusCode", vY04b());
        mY3jRELbhX59K.eszJ2B0a("resolution", this.gmzPK);
        return mY3jRELbhX59K.toString();
    }

    public final String vY04b() {
        String str = this.vo5p9AUA;
        return str != null ? str : AAnYcst.eszJ2B0a(this.njNibPNp);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, yxejkub());
        yp21t1.AAnYcst.mK94T(parcel, 2, egsKh(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, qLLw0g(), i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.njNibPNp;
    }

    public boolean zlPyDfl() {
        return this.njNibPNp <= 0;
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    public Status(ConnectionResult connectionResult, String str, int i10) {
        this(i10, str, connectionResult.egsKh(), connectionResult);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public Status ivfTYNl() {
        return this;
    }
}
