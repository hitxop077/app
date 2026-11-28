package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import h7yw4.XbU7b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class RegisterRequestParams extends RequestParams {
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new XbU7b();
    public final ChannelIdValue fdmP9GD;
    public final Uri gmzPK;
    public final Integer njNibPNp;
    public Set pz7TsV;
    public final Double vo5p9AUA;
    public final String vskcqLTQ;
    public final List xINpNt2d;
    public final List zYD7SXW6;

    public RegisterRequestParams(Integer num, Double d10, Uri uri, List list, List list2, ChannelIdValue channelIdValue, String str) {
        this.njNibPNp = num;
        this.vo5p9AUA = d10;
        this.gmzPK = uri;
        VVpVRy.aXYSYCVY((list == null || list.isEmpty()) ? false : true, "empty list of register requests is provided");
        this.zYD7SXW6 = list;
        this.xINpNt2d = list2;
        this.fdmP9GD = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            RegisterRequest registerRequest = (RegisterRequest) it2.next();
            VVpVRy.aXYSYCVY((uri == null && registerRequest.qLLw0g() == null) ? false : true, "register request has null appId and no request appId is provided");
            if (registerRequest.qLLw0g() != null) {
                hashSet.add(Uri.parse(registerRequest.qLLw0g()));
            }
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it3.next();
            VVpVRy.aXYSYCVY((uri == null && registeredKey.qLLw0g() == null) ? false : true, "registered key has null appId and no request appId is provided");
            if (registeredKey.qLLw0g() != null) {
                hashSet.add(Uri.parse(registeredKey.qLLw0g()));
            }
        }
        this.pz7TsV = hashSet;
        VVpVRy.aXYSYCVY(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.vskcqLTQ = str;
    }

    public Double aB0u11() {
        return this.vo5p9AUA;
    }

    public List egsKh() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, registerRequestParams.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, registerRequestParams.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, registerRequestParams.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, registerRequestParams.zYD7SXW6) && (((list = this.xINpNt2d) == null && registerRequestParams.xINpNt2d == null) || (list != null && (list2 = registerRequestParams.xINpNt2d) != null && list.containsAll(list2) && registerRequestParams.xINpNt2d.containsAll(this.xINpNt2d))) && Lx1jI.eszJ2B0a(this.fdmP9GD, registerRequestParams.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, registerRequestParams.vskcqLTQ);
    }

    public List fIz14cTt() {
        return this.xINpNt2d;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.gmzPK, this.vo5p9AUA, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
    }

    public ChannelIdValue q1ORKN() {
        return this.fdmP9GD;
    }

    public Uri qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.jAM6dcNA(parcel, 2, zlPyDfl(), false);
        yp21t1.AAnYcst.zPJpxWz(parcel, 3, aB0u11(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, qLLw0g(), i10, false);
        yp21t1.AAnYcst.jdF33N(parcel, 5, egsKh(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 6, fIz14cTt(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, q1ORKN(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 8, yxejkub(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.vskcqLTQ;
    }

    public Integer zlPyDfl() {
        return this.njNibPNp;
    }
}
