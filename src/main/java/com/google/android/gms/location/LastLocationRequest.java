package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.ZQB7k;
import f5zilcb.Lx1jI;
import g2e9ul.JQAVH;
import g2e9ul.UvR31Td;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.jvm.internal.LongCompanionObject;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new JQAVH();
    public final boolean gmzPK;
    public final long njNibPNp;
    public final int vo5p9AUA;
    public final ClientIdentity zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long eszJ2B0a = LongCompanionObject.MAX_VALUE;
        public int aXYSYCVY = 0;
        public final boolean eLbhX59K = false;
        public final ClientIdentity zDWsfFRp = null;

        public LastLocationRequest eszJ2B0a() {
            return new LastLocationRequest(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
    }

    public LastLocationRequest(long j10, int i10, boolean z10, ClientIdentity clientIdentity) {
        this.njNibPNp = j10;
        this.vo5p9AUA = i10;
        this.gmzPK = z10;
        this.zYD7SXW6 = clientIdentity;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.njNibPNp == lastLocationRequest.njNibPNp && this.vo5p9AUA == lastLocationRequest.vo5p9AUA && this.gmzPK == lastLocationRequest.gmzPK && Lx1jI.eszJ2B0a(this.zYD7SXW6, lastLocationRequest.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), Boolean.valueOf(this.gmzPK));
    }

    public long q1ORKN() {
        return this.njNibPNp;
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 1, q1ORKN());
        AAnYcst.yxejkub(parcel, 2, qLLw0g());
        AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        AAnYcst.c1pvtY(parcel, 5, this.zYD7SXW6, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LastLocationRequest[");
        if (this.njNibPNp != LongCompanionObject.MAX_VALUE) {
            sb2.append("maxAge=");
            ZQB7k.eLbhX59K(this.njNibPNp, sb2);
        }
        if (this.vo5p9AUA != 0) {
            sb2.append(cGjUweLtXwkulA.OlypSZbv);
            sb2.append(UvR31Td.aXYSYCVY(this.vo5p9AUA));
        }
        if (this.gmzPK) {
            sb2.append(", bypass");
        }
        if (this.zYD7SXW6 != null) {
            sb2.append(", impersonation=");
            sb2.append(this.zYD7SXW6);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
