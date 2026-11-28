package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.List;
import yhxg440f.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SaveAccountLinkingTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new W7Cnq5();
    public final int fdmP9GD;
    public final String gmzPK;
    public final PendingIntent njNibPNp;
    public final String vo5p9AUA;
    public final String xINpNt2d;
    public final List zYD7SXW6;

    public SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, List list, String str3, int i10) {
        this.njNibPNp = pendingIntent;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = list;
        this.xINpNt2d = str3;
        this.fdmP9GD = i10;
    }

    public String egsKh() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        return this.zYD7SXW6.size() == saveAccountLinkingTokenRequest.zYD7SXW6.size() && this.zYD7SXW6.containsAll(saveAccountLinkingTokenRequest.zYD7SXW6) && Lx1jI.eszJ2B0a(this.njNibPNp, saveAccountLinkingTokenRequest.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, saveAccountLinkingTokenRequest.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, saveAccountLinkingTokenRequest.gmzPK) && Lx1jI.eszJ2B0a(this.xINpNt2d, saveAccountLinkingTokenRequest.xINpNt2d) && this.fdmP9GD == saveAccountLinkingTokenRequest.fdmP9GD;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    public List q1ORKN() {
        return this.zYD7SXW6;
    }

    public PendingIntent qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, qLLw0g(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, egsKh(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, yxejkub(), false);
        yp21t1.AAnYcst.nyeBEo(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 5, this.xINpNt2d, false);
        yp21t1.AAnYcst.yxejkub(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.gmzPK;
    }
}
