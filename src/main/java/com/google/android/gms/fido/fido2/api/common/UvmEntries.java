package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.HashSet;
import java.util.List;
import yyn8q.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UvmEntries extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UvmEntries> CREATOR = new AXWzg4r();
    public final List njNibPNp;

    public UvmEntries(List list) {
        this.njNibPNp = list;
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof UvmEntries)) {
            return false;
        }
        UvmEntries uvmEntries = (UvmEntries) obj;
        List list2 = this.njNibPNp;
        if (list2 == null && uvmEntries.njNibPNp == null) {
            return true;
        }
        return list2 != null && (list = uvmEntries.njNibPNp) != null && list2.containsAll(list) && uvmEntries.njNibPNp.containsAll(this.njNibPNp);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(new HashSet(this.njNibPNp));
    }

    public List qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.jdF33N(parcel, 1, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
