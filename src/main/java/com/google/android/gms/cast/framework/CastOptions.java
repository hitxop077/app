package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.cast.LaunchOptions;
import com.google.android.gms.cast.framework.media.CastMediaOptions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n6gcj6.JmXmcSi;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CastOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CastOptions> CREATOR = new JmXmcSi();
    public final boolean dNE3s;
    public final CastMediaOptions fdmP9GD;
    public boolean gmzPK;
    public final boolean i2VlO;
    public String njNibPNp;
    public final double pz7TsV;
    public final List vo5p9AUA;
    public final boolean vskcqLTQ;
    public final boolean xINpNt2d;
    public LaunchOptions zYD7SXW6;
    public final boolean zigsCJW;

    public CastOptions(String str, List list, boolean z10, LaunchOptions launchOptions, boolean z11, CastMediaOptions castMediaOptions, boolean z12, double d10, boolean z13, boolean z14, boolean z15) {
        this.njNibPNp = true == TextUtils.isEmpty(str) ? "" : str;
        int size = list == null ? 0 : list.size();
        ArrayList arrayList = new ArrayList(size);
        this.vo5p9AUA = arrayList;
        if (size > 0) {
            arrayList.addAll(list);
        }
        this.gmzPK = z10;
        this.zYD7SXW6 = launchOptions == null ? new LaunchOptions() : launchOptions;
        this.xINpNt2d = z11;
        this.fdmP9GD = castMediaOptions;
        this.vskcqLTQ = z12;
        this.pz7TsV = d10;
        this.dNE3s = z13;
        this.i2VlO = z14;
        this.zigsCJW = z15;
    }

    public List aB0u11() {
        return Collections.unmodifiableList(this.vo5p9AUA);
    }

    public String egsKh() {
        return this.njNibPNp;
    }

    public boolean fIz14cTt() {
        return this.xINpNt2d;
    }

    public boolean q1ORKN() {
        return this.vskcqLTQ;
    }

    public CastMediaOptions qLLw0g() {
        return this.fdmP9GD;
    }

    public double vY04b() {
        return this.pz7TsV;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, egsKh(), false);
        AAnYcst.nyeBEo(parcel, 3, aB0u11(), false);
        AAnYcst.eLbhX59K(parcel, 4, zlPyDfl());
        AAnYcst.c1pvtY(parcel, 5, yxejkub(), i10, false);
        AAnYcst.eLbhX59K(parcel, 6, fIz14cTt());
        AAnYcst.c1pvtY(parcel, 7, qLLw0g(), i10, false);
        AAnYcst.eLbhX59K(parcel, 8, q1ORKN());
        AAnYcst.rjljd6i(parcel, 9, vY04b());
        AAnYcst.eLbhX59K(parcel, 10, this.dNE3s);
        AAnYcst.eLbhX59K(parcel, 11, this.i2VlO);
        AAnYcst.eLbhX59K(parcel, 12, this.zigsCJW);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public LaunchOptions yxejkub() {
        return this.zYD7SXW6;
    }

    public boolean zlPyDfl() {
        return this.gmzPK;
    }
}
