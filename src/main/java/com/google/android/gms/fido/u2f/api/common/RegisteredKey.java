package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import h7yw4.GU39Hcg;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class RegisteredKey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisteredKey> CREATOR = new GU39Hcg();
    public String gmzPK;
    public final KeyHandle njNibPNp;
    public final String vo5p9AUA;

    public RegisteredKey(KeyHandle keyHandle, String str, String str2) {
        this.njNibPNp = (KeyHandle) VVpVRy.uTIfLNK0(keyHandle);
        this.gmzPK = str;
        this.vo5p9AUA = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisteredKey)) {
            return false;
        }
        RegisteredKey registeredKey = (RegisteredKey) obj;
        String str = this.gmzPK;
        if (str == null) {
            if (registeredKey.gmzPK != null) {
                return false;
            }
        } else if (!str.equals(registeredKey.gmzPK)) {
            return false;
        }
        if (!this.njNibPNp.equals(registeredKey.njNibPNp)) {
            return false;
        }
        String str2 = this.vo5p9AUA;
        if (str2 == null) {
            if (registeredKey.vo5p9AUA != null) {
                return false;
            }
        } else if (!str2.equals(registeredKey.vo5p9AUA)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.gmzPK;
        int iHashCode = (((str == null ? 0 : str.hashCode()) + 31) * 31) + this.njNibPNp.hashCode();
        String str2 = this.vo5p9AUA;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(this.njNibPNp.qLLw0g(), 11));
            if (this.njNibPNp.q1ORKN() != ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", this.njNibPNp.q1ORKN().toString());
            }
            if (this.njNibPNp.yxejkub() != null) {
                jSONObject.put("transports", this.njNibPNp.yxejkub().toString());
            }
            String str = this.gmzPK;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.vo5p9AUA;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, yxejkub(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public KeyHandle yxejkub() {
        return this.njNibPNp;
    }
}
