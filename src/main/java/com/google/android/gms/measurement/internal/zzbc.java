package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import bcbyb2.GMtmhHQ;
import bcbyb2.ItX6BnZf;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Iterator;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbc extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbc> CREATOR = new ItX6BnZf();
    public final Bundle njNibPNp;

    public zzbc(Bundle bundle) {
        this.njNibPNp = bundle;
    }

    public final String aB0u11(String str) {
        return this.njNibPNp.getString(str);
    }

    public final Bundle egsKh() {
        return new Bundle(this.njNibPNp);
    }

    public final Long fIz14cTt(String str) {
        return Long.valueOf(this.njNibPNp.getLong(str));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new GMtmhHQ(this);
    }

    public final int qLLw0g() {
        return this.njNibPNp.size();
    }

    public final String toString() {
        return this.njNibPNp.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.ivfTYNl(parcel, 2, egsKh(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final Double yxejkub(String str) {
        return Double.valueOf(this.njNibPNp.getDouble(str));
    }

    public final Object zlPyDfl(String str) {
        return this.njNibPNp.get(str);
    }
}
