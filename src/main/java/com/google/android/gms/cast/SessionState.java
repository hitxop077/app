package com.google.android.gms.cast;

import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import org.json.JSONObject;
import pdtz1zs.I1KGSb0S;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SessionState extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SessionState> CREATOR = new I1KGSb0S();
    public final JSONObject gmzPK;
    public final MediaLoadRequestData njNibPNp;
    public String vo5p9AUA;

    public SessionState(MediaLoadRequestData mediaLoadRequestData, JSONObject jSONObject) {
        this.njNibPNp = mediaLoadRequestData;
        this.gmzPK = jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionState)) {
            return false;
        }
        SessionState sessionState = (SessionState) obj;
        if (VVpVRy.eszJ2B0a(this.gmzPK, sessionState.gmzPK)) {
            return Lx1jI.eszJ2B0a(this.njNibPNp, sessionState.njNibPNp);
        }
        return false;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, String.valueOf(this.gmzPK));
    }

    public MediaLoadRequestData qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.gmzPK;
        this.vo5p9AUA = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, qLLw0g(), i10, false);
        AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
