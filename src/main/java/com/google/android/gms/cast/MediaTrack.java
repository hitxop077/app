package com.google.android.gms.cast;

import Ac.RFQ3AA8;
import an89d.U080F;
import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import pdtz1zs.AfGFIA;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MediaTrack extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaTrack> CREATOR = new AfGFIA();
    public String dNE3s;
    public final String fdmP9GD;
    public String gmzPK;
    public final JSONObject i2VlO;
    public long njNibPNp;
    public final List pz7TsV;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final int aXYSYCVY;
        public int dUI84 = 0;
        public String eLbhX59K;
        public final long eszJ2B0a;
        public String ivfTYNl;
        public List oZ7qYn;
        public String osx7Pl0E;
        public JSONObject rjljd6i;
        public String zDWsfFRp;

        public MY3jR(long j10, int i10) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = i10;
        }

        public MY3jR aXYSYCVY(String str) {
            this.eLbhX59K = str;
            return this;
        }

        public MY3jR eLbhX59K(String str) {
            this.ivfTYNl = str;
            return this;
        }

        public MediaTrack eszJ2B0a() {
            return new MediaTrack(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
        }

        public MY3jR zDWsfFRp(int i10) {
            if (i10 < -1 || i10 > 5) {
                StringBuilder sb2 = new StringBuilder(27);
                sb2.append("invalid subtype ");
                sb2.append(i10);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i10 != 0 && this.aXYSYCVY != 1) {
                throw new IllegalArgumentException("subtypes are only valid for text tracks");
            }
            this.dUI84 = i10;
            return this;
        }
    }

    public MediaTrack(long j10, int i10, String str, String str2, String str3, String str4, int i11, List list, JSONObject jSONObject) {
        this.njNibPNp = j10;
        this.vo5p9AUA = i10;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = str3;
        this.fdmP9GD = str4;
        this.vskcqLTQ = i11;
        this.pz7TsV = list;
        this.i2VlO = jSONObject;
    }

    public List aB0u11() {
        return this.pz7TsV;
    }

    public String egsKh() {
        return this.fdmP9GD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaTrack)) {
            return false;
        }
        MediaTrack mediaTrack = (MediaTrack) obj;
        JSONObject jSONObject = this.i2VlO;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = mediaTrack.i2VlO;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || VVpVRy.eszJ2B0a(jSONObject, jSONObject2)) && this.njNibPNp == mediaTrack.njNibPNp && this.vo5p9AUA == mediaTrack.vo5p9AUA && mo6arccs.MY3jR.osx7Pl0E(this.gmzPK, mediaTrack.gmzPK) && mo6arccs.MY3jR.osx7Pl0E(this.zYD7SXW6, mediaTrack.zYD7SXW6) && mo6arccs.MY3jR.osx7Pl0E(this.xINpNt2d, mediaTrack.xINpNt2d) && mo6arccs.MY3jR.osx7Pl0E(this.fdmP9GD, mediaTrack.fdmP9GD) && this.vskcqLTQ == mediaTrack.vskcqLTQ && mo6arccs.MY3jR.osx7Pl0E(this.pz7TsV, mediaTrack.pz7TsV);
    }

    public Locale fIz14cTt() {
        if (TextUtils.isEmpty(this.fdmP9GD)) {
            return null;
        }
        if (U080F.dUI84()) {
            return Locale.forLanguageTag(this.fdmP9GD);
        }
        String[] strArrSplit = this.fdmP9GD.split(RFQ3AA8.GTM_CONSTANTS_SEPERATER, -1);
        return strArrSplit.length == 1 ? new Locale(strArrSplit[0]) : new Locale(strArrSplit[0], strArrSplit[1]);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, Integer.valueOf(this.vskcqLTQ), this.pz7TsV, String.valueOf(this.i2VlO));
    }

    public int mtvoSHYx() {
        return this.vo5p9AUA;
    }

    public String q1ORKN() {
        return this.zYD7SXW6;
    }

    public String qLLw0g() {
        return this.gmzPK;
    }

    public int vY04b() {
        return this.vskcqLTQ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.i2VlO;
        this.dNE3s = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 2, yxejkub());
        AAnYcst.yxejkub(parcel, 3, mtvoSHYx());
        AAnYcst.mK94T(parcel, 4, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 5, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 6, zlPyDfl(), false);
        AAnYcst.mK94T(parcel, 7, egsKh(), false);
        AAnYcst.yxejkub(parcel, 8, vY04b());
        AAnYcst.nyeBEo(parcel, 9, aB0u11(), false);
        AAnYcst.mK94T(parcel, 10, this.dNE3s, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        return this.njNibPNp;
    }

    public String zlPyDfl() {
        return this.xINpNt2d;
    }
}
