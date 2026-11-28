package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import h7yw4.HicDZW;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class SignRequestParams extends RequestParams {
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new HicDZW();
    public final ChannelIdValue fdmP9GD;
    public final Uri gmzPK;
    public final Integer njNibPNp;
    public final Set pz7TsV;
    public final Double vo5p9AUA;
    public final String vskcqLTQ;
    public final List xINpNt2d;
    public final byte[] zYD7SXW6;

    public SignRequestParams(Integer num, Double d10, Uri uri, byte[] bArr, List list, ChannelIdValue channelIdValue, String str) {
        this.njNibPNp = num;
        this.vo5p9AUA = d10;
        this.gmzPK = uri;
        this.zYD7SXW6 = bArr;
        VVpVRy.aXYSYCVY((list == null || list.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.xINpNt2d = list;
        this.fdmP9GD = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it2.next();
            VVpVRy.aXYSYCVY((registeredKey.qLLw0g() == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            registeredKey.q1ORKN();
            VVpVRy.aXYSYCVY(true, "register request has null challenge and no default challenge isprovided");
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

    public String egsKh() {
        return this.vskcqLTQ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, signRequestParams.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, signRequestParams.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, signRequestParams.gmzPK) && Arrays.equals(this.zYD7SXW6, signRequestParams.zYD7SXW6) && this.xINpNt2d.containsAll(signRequestParams.xINpNt2d) && signRequestParams.xINpNt2d.containsAll(this.xINpNt2d) && Lx1jI.eszJ2B0a(this.fdmP9GD, signRequestParams.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, signRequestParams.vskcqLTQ);
    }

    public List fIz14cTt() {
        return this.xINpNt2d;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.gmzPK, this.vo5p9AUA, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, Integer.valueOf(Arrays.hashCode(this.zYD7SXW6)));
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
        yp21t1.AAnYcst.dUI84(parcel, 5, yxejkub(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 6, fIz14cTt(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, q1ORKN(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 8, egsKh(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public byte[] yxejkub() {
        return this.zYD7SXW6;
    }

    public Integer zlPyDfl() {
        return this.njNibPNp;
    }
}
