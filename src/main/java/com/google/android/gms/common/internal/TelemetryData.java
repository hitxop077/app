package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.AXWzg4r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new AXWzg4r();
    public final int njNibPNp;
    public List vo5p9AUA;

    public TelemetryData(int i10, List list) {
        this.njNibPNp = i10;
        this.vo5p9AUA = list;
    }

    public final List q1ORKN() {
        return this.vo5p9AUA;
    }

    public final int qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.jdF33N(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final void yxejkub(MethodInvocation methodInvocation) {
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new ArrayList();
        }
        this.vo5p9AUA.add(methodInvocation);
    }
}
