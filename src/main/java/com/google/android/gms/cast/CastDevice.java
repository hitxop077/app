package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import mo6arccs.MY3jR;
import pdtz1zs.O0DWnU;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CastDevice extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new O0DWnU();
    public int bBHqyf;
    public byte[] cOkM2;
    public final String ca3iT;
    public int dNE3s;
    public String fdmP9GD;
    public InetAddress gmzPK;
    public int i2VlO;
    public String njNibPNp;
    public List pz7TsV;
    public final String sRtu3PUY;
    public String vo5p9AUA;
    public int vskcqLTQ;
    public String xINpNt2d;
    public final String xnFvJEz;
    public final boolean ytgMq;
    public String zYD7SXW6;
    public String zigsCJW;

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i10, List list, int i11, int i12, String str6, String str7, int i13, String str8, byte[] bArr, String str9, boolean z10) {
        this.njNibPNp = vY04b(str);
        String strVY04b = vY04b(str2);
        this.vo5p9AUA = strVY04b;
        if (!TextUtils.isEmpty(strVY04b)) {
            try {
                this.gmzPK = InetAddress.getByName(this.vo5p9AUA);
            } catch (UnknownHostException e10) {
                new StringBuilder(String.valueOf(this.vo5p9AUA).length() + 48 + String.valueOf(e10.getMessage()).length());
            }
        }
        this.zYD7SXW6 = vY04b(str3);
        this.xINpNt2d = vY04b(str4);
        this.fdmP9GD = vY04b(str5);
        this.vskcqLTQ = i10;
        this.pz7TsV = list == null ? new ArrayList() : list;
        this.dNE3s = i11;
        this.i2VlO = i12;
        this.zigsCJW = vY04b(str6);
        this.ca3iT = str7;
        this.bBHqyf = i13;
        this.xnFvJEz = str8;
        this.cOkM2 = bArr;
        this.sRtu3PUY = str9;
        this.ytgMq = z10;
    }

    public static CastDevice egsKh(Bundle bundle) {
        ClassLoader classLoader;
        if (bundle == null || (classLoader = CastDevice.class.getClassLoader()) == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    public static String vY04b(String str) {
        return str == null ? "" : str;
    }

    public int aB0u11() {
        return this.vskcqLTQ;
    }

    public boolean equals(Object obj) {
        byte[] bArr;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        String str = this.njNibPNp;
        if (str == null) {
            return castDevice.njNibPNp == null;
        }
        return MY3jR.osx7Pl0E(str, castDevice.njNibPNp) && MY3jR.osx7Pl0E(this.gmzPK, castDevice.gmzPK) && MY3jR.osx7Pl0E(this.xINpNt2d, castDevice.xINpNt2d) && MY3jR.osx7Pl0E(this.zYD7SXW6, castDevice.zYD7SXW6) && MY3jR.osx7Pl0E(this.fdmP9GD, castDevice.fdmP9GD) && this.vskcqLTQ == castDevice.vskcqLTQ && MY3jR.osx7Pl0E(this.pz7TsV, castDevice.pz7TsV) && this.dNE3s == castDevice.dNE3s && this.i2VlO == castDevice.i2VlO && MY3jR.osx7Pl0E(this.zigsCJW, castDevice.zigsCJW) && MY3jR.osx7Pl0E(Integer.valueOf(this.bBHqyf), Integer.valueOf(castDevice.bBHqyf)) && MY3jR.osx7Pl0E(this.xnFvJEz, castDevice.xnFvJEz) && MY3jR.osx7Pl0E(this.ca3iT, castDevice.ca3iT) && MY3jR.osx7Pl0E(this.fdmP9GD, castDevice.q1ORKN()) && this.vskcqLTQ == castDevice.aB0u11() && (((bArr = this.cOkM2) == null && castDevice.cOkM2 == null) || Arrays.equals(bArr, castDevice.cOkM2)) && MY3jR.osx7Pl0E(this.sRtu3PUY, castDevice.sRtu3PUY) && this.ytgMq == castDevice.ytgMq;
    }

    public List fIz14cTt() {
        return Collections.unmodifiableList(this.pz7TsV);
    }

    public int hashCode() {
        String str = this.njNibPNp;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String q1ORKN() {
        return this.fdmP9GD;
    }

    public String qLLw0g() {
        return this.njNibPNp.startsWith("__cast_nearby__") ? this.njNibPNp.substring(16) : this.njNibPNp;
    }

    public String toString() {
        return String.format("\"%s\" (%s)", this.zYD7SXW6, this.njNibPNp);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.mK94T(parcel, 4, yxejkub(), false);
        AAnYcst.mK94T(parcel, 5, zlPyDfl(), false);
        AAnYcst.mK94T(parcel, 6, q1ORKN(), false);
        AAnYcst.yxejkub(parcel, 7, aB0u11());
        AAnYcst.jdF33N(parcel, 8, fIz14cTt(), false);
        AAnYcst.yxejkub(parcel, 9, this.dNE3s);
        AAnYcst.yxejkub(parcel, 10, this.i2VlO);
        AAnYcst.mK94T(parcel, 11, this.zigsCJW, false);
        AAnYcst.mK94T(parcel, 12, this.ca3iT, false);
        AAnYcst.yxejkub(parcel, 13, this.bBHqyf);
        AAnYcst.mK94T(parcel, 14, this.xnFvJEz, false);
        AAnYcst.dUI84(parcel, 15, this.cOkM2, false);
        AAnYcst.mK94T(parcel, 16, this.sRtu3PUY, false);
        AAnYcst.eLbhX59K(parcel, 17, this.ytgMq);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.zYD7SXW6;
    }

    public String zlPyDfl() {
        return this.xINpNt2d;
    }
}
