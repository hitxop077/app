package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import sfw1o.GU39Hcg;
import sfw1o.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractSafeParcelable implements com.google.android.gms.common.api.MY3jR.LNd998w, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final GoogleSignInOptions bBHqyf;
    public static final GoogleSignInOptions ca3iT;
    public static final Scope lw3QOa;
    public static final Comparator qLTwSRg;
    public static final Scope ytgMq;
    public ArrayList dNE3s;
    public final boolean fdmP9GD;
    public Account gmzPK;
    public String i2VlO;
    public final int njNibPNp;
    public String pz7TsV;
    public final ArrayList vo5p9AUA;
    public String vskcqLTQ;
    public final boolean xINpNt2d;
    public boolean zYD7SXW6;
    public Map zigsCJW;
    public static final Scope xnFvJEz = new Scope("profile");
    public static final Scope cOkM2 = new Scope("email");
    public static final Scope sRtu3PUY = new Scope("openid");

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        ytgMq = scope;
        lw3QOa = new Scope("https://www.googleapis.com/auth/games");
        MY3jR mY3jR = new MY3jR();
        mY3jR.eLbhX59K();
        mY3jR.zDWsfFRp();
        ca3iT = mY3jR.eszJ2B0a();
        MY3jR mY3jR2 = new MY3jR();
        mY3jR2.ivfTYNl(scope, new Scope[0]);
        bBHqyf = mY3jR2.eszJ2B0a();
        CREATOR = new GU39Hcg();
        qLTwSRg = new XbU7b();
    }

    public static GoogleSignInOptions hLnhOuCL(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, SFMiYa.PKG_NAME_GOGGLE) : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    public static Map sgsBv(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it2.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.qLLw0g()), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    public boolean aB0u11() {
        return this.zYD7SXW6;
    }

    public final String c8t6q() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.vo5p9AUA, qLTwSRg);
            Iterator it2 = this.vo5p9AUA.iterator();
            while (it2.hasNext()) {
                jSONArray.put(((Scope) it2.next()).qLLw0g());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.gmzPK;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.zYD7SXW6);
            jSONObject.put("forceCodeForRefreshToken", this.fdmP9GD);
            jSONObject.put("serverAuthRequested", this.xINpNt2d);
            if (!TextUtils.isEmpty(this.vskcqLTQ)) {
                jSONObject.put("serverClientId", this.vskcqLTQ);
            }
            if (!TextUtils.isEmpty(this.pz7TsV)) {
                jSONObject.put("hostedDomain", this.pz7TsV);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public ArrayList egsKh() {
        return new ArrayList(this.vo5p9AUA);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.dNE3s.isEmpty() && googleSignInOptions.dNE3s.isEmpty() && this.vo5p9AUA.size() == googleSignInOptions.egsKh().size() && this.vo5p9AUA.containsAll(googleSignInOptions.egsKh())) {
                Account account = this.gmzPK;
                if (account == null) {
                    if (googleSignInOptions.qLLw0g() == null) {
                        if (TextUtils.isEmpty(this.vskcqLTQ)) {
                            if (TextUtils.isEmpty(googleSignInOptions.fIz14cTt())) {
                                if (this.fdmP9GD != googleSignInOptions.zlPyDfl() && this.zYD7SXW6 == googleSignInOptions.aB0u11() && this.xINpNt2d == googleSignInOptions.vY04b() && TextUtils.equals(this.i2VlO, googleSignInOptions.yxejkub())) {
                                    return true;
                                }
                            }
                        } else if (!this.vskcqLTQ.equals(googleSignInOptions.fIz14cTt())) {
                            if (this.fdmP9GD != googleSignInOptions.zlPyDfl()) {
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.qLLw0g())) {
                    if (TextUtils.isEmpty(this.vskcqLTQ)) {
                        if (TextUtils.isEmpty(googleSignInOptions.fIz14cTt())) {
                            if (this.fdmP9GD != googleSignInOptions.zlPyDfl()) {
                            }
                        }
                    } else if (!this.vskcqLTQ.equals(googleSignInOptions.fIz14cTt())) {
                        if (this.fdmP9GD != googleSignInOptions.zlPyDfl()) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public String fIz14cTt() {
        return this.vskcqLTQ;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.vo5p9AUA;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).qLLw0g());
        }
        Collections.sort(arrayList);
        vdo29.MY3jR mY3jR = new vdo29.MY3jR();
        mY3jR.eszJ2B0a(arrayList);
        mY3jR.eszJ2B0a(this.gmzPK);
        mY3jR.eszJ2B0a(this.vskcqLTQ);
        mY3jR.eLbhX59K(this.fdmP9GD);
        mY3jR.eLbhX59K(this.zYD7SXW6);
        mY3jR.eLbhX59K(this.xINpNt2d);
        mY3jR.eszJ2B0a(this.i2VlO);
        return mY3jR.aXYSYCVY();
    }

    public ArrayList q1ORKN() {
        return this.dNE3s;
    }

    public Account qLLw0g() {
        return this.gmzPK;
    }

    public boolean vY04b() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.jdF33N(parcel, 2, egsKh(), false);
        AAnYcst.c1pvtY(parcel, 3, qLLw0g(), i10, false);
        AAnYcst.eLbhX59K(parcel, 4, aB0u11());
        AAnYcst.eLbhX59K(parcel, 5, vY04b());
        AAnYcst.eLbhX59K(parcel, 6, zlPyDfl());
        AAnYcst.mK94T(parcel, 7, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 8, this.pz7TsV, false);
        AAnYcst.jdF33N(parcel, 9, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 10, yxejkub(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.i2VlO;
    }

    public boolean zlPyDfl() {
        return this.fdmP9GD;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public String dUI84;
        public boolean eLbhX59K;
        public Set eszJ2B0a;
        public String ivfTYNl;
        public Map oZ7qYn;
        public Account osx7Pl0E;
        public String rjljd6i;
        public boolean zDWsfFRp;

        public MY3jR() {
            this.eszJ2B0a = new HashSet();
            this.oZ7qYn = new HashMap();
        }

        public MY3jR aXYSYCVY() {
            this.eszJ2B0a.add(GoogleSignInOptions.cOkM2);
            return this;
        }

        public MY3jR dUI84(String str, boolean z10) {
            this.aXYSYCVY = true;
            rjljd6i(str);
            this.ivfTYNl = str;
            this.eLbhX59K = z10;
            return this;
        }

        public MY3jR eLbhX59K() {
            this.eszJ2B0a.add(GoogleSignInOptions.sRtu3PUY);
            return this;
        }

        public GoogleSignInOptions eszJ2B0a() {
            if (this.eszJ2B0a.contains(GoogleSignInOptions.lw3QOa)) {
                Set set = this.eszJ2B0a;
                Scope scope = GoogleSignInOptions.ytgMq;
                if (set.contains(scope)) {
                    this.eszJ2B0a.remove(scope);
                }
            }
            if (this.zDWsfFRp && (this.osx7Pl0E == null || !this.eszJ2B0a.isEmpty())) {
                eLbhX59K();
            }
            return new GoogleSignInOptions(new ArrayList(this.eszJ2B0a), this.osx7Pl0E, this.zDWsfFRp, this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl, this.dUI84, this.oZ7qYn, this.rjljd6i);
        }

        public MY3jR ivfTYNl(Scope scope, Scope... scopeArr) {
            this.eszJ2B0a.add(scope);
            this.eszJ2B0a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public MY3jR oZ7qYn(String str) {
            this.rjljd6i = str;
            return this;
        }

        public MY3jR osx7Pl0E(String str) {
            dUI84(str, false);
            return this;
        }

        public final String rjljd6i(String str) {
            VVpVRy.dUI84(str);
            String str2 = this.ivfTYNl;
            boolean z10 = true;
            if (str2 != null && !str2.equals(str)) {
                z10 = false;
            }
            VVpVRy.aXYSYCVY(z10, "two different server client ids provided");
            return str;
        }

        public MY3jR zDWsfFRp() {
            this.eszJ2B0a.add(GoogleSignInOptions.xnFvJEz);
            return this;
        }

        public MY3jR(GoogleSignInOptions googleSignInOptions) {
            this.eszJ2B0a = new HashSet();
            this.oZ7qYn = new HashMap();
            VVpVRy.uTIfLNK0(googleSignInOptions);
            this.eszJ2B0a = new HashSet(googleSignInOptions.vo5p9AUA);
            this.aXYSYCVY = googleSignInOptions.xINpNt2d;
            this.eLbhX59K = googleSignInOptions.fdmP9GD;
            this.zDWsfFRp = googleSignInOptions.zYD7SXW6;
            this.ivfTYNl = googleSignInOptions.vskcqLTQ;
            this.osx7Pl0E = googleSignInOptions.gmzPK;
            this.dUI84 = googleSignInOptions.pz7TsV;
            this.oZ7qYn = GoogleSignInOptions.sgsBv(googleSignInOptions.dNE3s);
            this.rjljd6i = googleSignInOptions.i2VlO;
        }
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, ArrayList arrayList2, String str3) {
        this(i10, arrayList, account, z10, z11, z12, str, str2, sgsBv(arrayList2), str3);
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, Map map, String str3) {
        this.njNibPNp = i10;
        this.vo5p9AUA = arrayList;
        this.gmzPK = account;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z11;
        this.fdmP9GD = z12;
        this.vskcqLTQ = str;
        this.pz7TsV = str2;
        this.dNE3s = new ArrayList(map.values());
        this.zigsCJW = map;
        this.i2VlO = str3;
    }
}
