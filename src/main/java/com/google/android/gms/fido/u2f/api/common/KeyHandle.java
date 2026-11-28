package com.google.android.gms.fido.u2f.api.common;

import an89d.RFQ3AA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import h7yw4.LNd998w;
import java.util.Arrays;
import java.util.List;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class KeyHandle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<KeyHandle> CREATOR = new LNd998w();
    public final ProtocolVersion gmzPK;
    public final int njNibPNp;
    public final byte[] vo5p9AUA;
    public final List zYD7SXW6;

    public KeyHandle(int i10, byte[] bArr, String str, List list) {
        this.njNibPNp = i10;
        this.vo5p9AUA = bArr;
        try {
            this.gmzPK = ProtocolVersion.fromString(str);
            this.zYD7SXW6 = list;
        } catch (ProtocolVersion.MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public int egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        List list;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyHandle)) {
            return false;
        }
        KeyHandle keyHandle = (KeyHandle) obj;
        if (!Arrays.equals(this.vo5p9AUA, keyHandle.vo5p9AUA) || !this.gmzPK.equals(keyHandle.gmzPK)) {
            return false;
        }
        List list2 = this.zYD7SXW6;
        if (list2 == null && keyHandle.zYD7SXW6 == null) {
            return true;
        }
        return list2 != null && (list = keyHandle.zYD7SXW6) != null && list2.containsAll(list) && keyHandle.zYD7SXW6.containsAll(this.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(Arrays.hashCode(this.vo5p9AUA)), this.gmzPK, this.zYD7SXW6);
    }

    public ProtocolVersion q1ORKN() {
        return this.gmzPK;
    }

    public byte[] qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        List list = this.zYD7SXW6;
        return String.format("{keyHandle: %s, version: %s, transports: %s}", RFQ3AA8.eszJ2B0a(this.vo5p9AUA), this.gmzPK, list == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : list.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, egsKh());
        yp21t1.AAnYcst.dUI84(parcel, 2, qLLw0g(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK.toString(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 4, yxejkub(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public List yxejkub() {
        return this.zYD7SXW6;
    }
}
