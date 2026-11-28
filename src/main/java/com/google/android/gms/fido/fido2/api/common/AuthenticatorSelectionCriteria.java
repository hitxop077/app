package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import yyn8q.ItX6BnZf;
import yyn8q.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = new ItX6BnZf();
    public final zzay gmzPK;
    public final Attachment njNibPNp;
    public final Boolean vo5p9AUA;
    public final ResidentKeyRequirement zYD7SXW6;

    public AuthenticatorSelectionCriteria(String str, Boolean bool, String str2, String str3) {
        Attachment attachmentFromString;
        ResidentKeyRequirement residentKeyRequirementFromString = null;
        if (str == null) {
            attachmentFromString = null;
        } else {
            try {
                attachmentFromString = Attachment.fromString(str);
            } catch (Attachment.MY3jR | ResidentKeyRequirement.MY3jR | O5Z56VT6 e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.njNibPNp = attachmentFromString;
        this.vo5p9AUA = bool;
        this.gmzPK = str2 == null ? null : zzay.zza(str2);
        if (str3 != null) {
            residentKeyRequirementFromString = ResidentKeyRequirement.fromString(str3);
        }
        this.zYD7SXW6 = residentKeyRequirementFromString;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, authenticatorSelectionCriteria.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, authenticatorSelectionCriteria.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, authenticatorSelectionCriteria.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, authenticatorSelectionCriteria.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public Boolean q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        Attachment attachment = this.njNibPNp;
        if (attachment == null) {
            return null;
        }
        return attachment.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        yp21t1.AAnYcst.zDWsfFRp(parcel, 3, q1ORKN(), false);
        zzay zzayVar = this.gmzPK;
        yp21t1.AAnYcst.mK94T(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        yp21t1.AAnYcst.mK94T(parcel, 5, yxejkub(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        ResidentKeyRequirement residentKeyRequirement = this.zYD7SXW6;
        if (residentKeyRequirement == null) {
            return null;
        }
        return residentKeyRequirement.toString();
    }
}
