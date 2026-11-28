package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import xfksue.GU39Hcg;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new GU39Hcg();
    public final int njNibPNp;
    public final boolean vo5p9AUA;

    public ModuleInstallResponse(int i10) {
        this(i10, false);
    }

    public int q1ORKN() {
        return this.njNibPNp;
    }

    public boolean qLLw0g() {
        return this.njNibPNp == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, q1ORKN());
        AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final boolean yxejkub() {
        return this.vo5p9AUA;
    }

    public ModuleInstallResponse(int i10, boolean z10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
    }
}
