package com.google.android.gms.auth.api.signin;

import an89d.HicDZW;
import an89d.XbU7b;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sfw1o.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new N1vNRFSd();
    public static final XbU7b xnFvJEz = HicDZW.eLbhX59K();
    public final Set bBHqyf = new HashSet();
    public final String ca3iT;
    public final String dNE3s;
    public final Uri fdmP9GD;
    public final String gmzPK;
    public final List i2VlO;
    public final int njNibPNp;
    public final long pz7TsV;
    public final String vo5p9AUA;
    public String vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;
    public final String zigsCJW;

    public GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = str4;
        this.fdmP9GD = uri;
        this.vskcqLTQ = str5;
        this.pz7TsV = j10;
        this.dNE3s = str6;
        this.i2VlO = list;
        this.zigsCJW = str7;
        this.ca3iT = str8;
    }

    public static GoogleSignInAccount hLnhOuCL(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), VVpVRy.dUI84(str7), new ArrayList((Collection) VVpVRy.uTIfLNK0(set)), str5, str6);
    }

    public static GoogleSignInAccount kD6QDVn(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountHLnhOuCL = hLnhOuCL(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountHLnhOuCL.vskcqLTQ = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountHLnhOuCL;
    }

    public Uri aB0u11() {
        return this.fdmP9GD;
    }

    public String egsKh() {
        return this.zigsCJW;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.dNE3s.equals(this.dNE3s) && googleSignInAccount.vY04b().equals(vY04b());
    }

    public String fIz14cTt() {
        return this.vo5p9AUA;
    }

    public int hashCode() {
        return ((this.dNE3s.hashCode() + 527) * 31) + vY04b().hashCode();
    }

    public final String m9CVKvQy() {
        return this.dNE3s;
    }

    public String mtvoSHYx() {
        return this.vskcqLTQ;
    }

    public String q1ORKN() {
        return this.zYD7SXW6;
    }

    public String qLLw0g() {
        return this.xINpNt2d;
    }

    public final String sjlceay() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (fIz14cTt() != null) {
                jSONObject.put("id", fIz14cTt());
            }
            if (zlPyDfl() != null) {
                jSONObject.put("tokenId", zlPyDfl());
            }
            if (q1ORKN() != null) {
                jSONObject.put("email", q1ORKN());
            }
            if (qLLw0g() != null) {
                jSONObject.put("displayName", qLLw0g());
            }
            if (egsKh() != null) {
                jSONObject.put("givenName", egsKh());
            }
            if (yxejkub() != null) {
                jSONObject.put("familyName", yxejkub());
            }
            Uri uriAB0u11 = aB0u11();
            if (uriAB0u11 != null) {
                jSONObject.put("photoUrl", uriAB0u11.toString());
            }
            if (mtvoSHYx() != null) {
                jSONObject.put("serverAuthCode", mtvoSHYx());
            }
            jSONObject.put("expirationTime", this.pz7TsV);
            jSONObject.put("obfuscatedIdentifier", this.dNE3s);
            JSONArray jSONArray = new JSONArray();
            List list = this.i2VlO;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: sfw1o.LNd998w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).qLLw0g().compareTo(((Scope) obj2).qLLw0g());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.qLLw0g());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Set vY04b() {
        HashSet hashSet = new HashSet(this.i2VlO);
        hashSet.addAll(this.bBHqyf);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 3, zlPyDfl(), false);
        AAnYcst.mK94T(parcel, 4, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 5, qLLw0g(), false);
        AAnYcst.c1pvtY(parcel, 6, aB0u11(), i10, false);
        AAnYcst.mK94T(parcel, 7, mtvoSHYx(), false);
        AAnYcst.oyaOvpOs(parcel, 8, this.pz7TsV);
        AAnYcst.mK94T(parcel, 9, this.dNE3s, false);
        AAnYcst.jdF33N(parcel, 10, this.i2VlO, false);
        AAnYcst.mK94T(parcel, 11, egsKh(), false);
        AAnYcst.mK94T(parcel, 12, yxejkub(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.ca3iT;
    }

    public String zlPyDfl() {
        return this.gmzPK;
    }
}
