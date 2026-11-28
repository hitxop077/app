package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.util.List;
import yerlmh.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AccountChangeEventsResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEventsResponse> CREATOR = new RFQ3AA8();
    public final int njNibPNp;
    public final List vo5p9AUA;

    public AccountChangeEventsResponse(int i10, List list) {
        this.njNibPNp = i10;
        this.vo5p9AUA = (List) VVpVRy.uTIfLNK0(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.jdF33N(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
