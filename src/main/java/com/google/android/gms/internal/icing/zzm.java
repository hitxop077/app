package com.google.android.gms.internal.icing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new KPH7ZX6();
    public final int njNibPNp;
    public final Bundle vo5p9AUA;

    public zzm(int i10, Bundle bundle) {
        this.njNibPNp = i10;
        this.vo5p9AUA = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        if (this.njNibPNp != zzmVar.njNibPNp) {
            return false;
        }
        Bundle bundle = this.vo5p9AUA;
        if (bundle == null) {
            return zzmVar.vo5p9AUA == null;
        }
        if (zzmVar.vo5p9AUA == null || bundle.size() != zzmVar.vo5p9AUA.size()) {
            return false;
        }
        for (String str : this.vo5p9AUA.keySet()) {
            if (!zzmVar.vo5p9AUA.containsKey(str) || !f5zilcb.Lx1jI.eszJ2B0a(this.vo5p9AUA.getString(str), zzmVar.vo5p9AUA.getString(str))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.njNibPNp));
        Bundle bundle = this.vo5p9AUA;
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                arrayList.add(str);
                String string = this.vo5p9AUA.getString(str);
                if (string != null) {
                    arrayList.add(string);
                }
            }
        }
        return f5zilcb.Lx1jI.aXYSYCVY(arrayList.toArray(new Object[0]));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.ivfTYNl(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
