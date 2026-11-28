package com.google.android.gms.cast.framework.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import uted8rvi.Jg4Z0Io9;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NotificationAction extends AbstractSafeParcelable {
    public static final Parcelable.Creator<NotificationAction> CREATOR = new Jg4Z0Io9();
    public final String gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;

    public NotificationAction(String str, int i10, String str2) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = str2;
    }

    public String q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        AAnYcst.yxejkub(parcel, 3, yxejkub());
        AAnYcst.mK94T(parcel, 4, q1ORKN(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.vo5p9AUA;
    }
}
