package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;
import ugtyy0.LNd998w;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new LNd998w();
    public final List njNibPNp;
    public final List vo5p9AUA;

    public zzal(List list, List list2) {
        this.njNibPNp = Collections.unmodifiableList(list);
        this.vo5p9AUA = Collections.unmodifiableList(list2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, this.njNibPNp, false);
        AAnYcst.jdF33N(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
