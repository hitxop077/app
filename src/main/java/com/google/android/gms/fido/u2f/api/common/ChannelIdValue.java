package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.paytm.network.CellularNetworkHelper;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class ChannelIdValue extends AbstractSafeParcelable {
    public final String gmzPK;
    public final ChannelIdValueType njNibPNp;
    public final String vo5p9AUA;
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = new h7yw4.MY3jR();
    public static final ChannelIdValue zYD7SXW6 = new ChannelIdValue();
    public static final ChannelIdValue xINpNt2d = new ChannelIdValue(CellularNetworkHelper.OUTCOME_UNAVAILABLE);
    public static final ChannelIdValue fdmP9GD = new ChannelIdValue("unused");

    /* JADX INFO: compiled from: Obfuscated */
    public enum ChannelIdValueType implements Parcelable {
        ABSENT(0),
        STRING(1),
        OBJECT(2);

        public static final Parcelable.Creator<ChannelIdValueType> CREATOR = new com.google.android.gms.fido.u2f.api.common.MY3jR();
        private final int zzb;

        ChannelIdValueType(int i10) {
            this.zzb = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.zzb);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Exception {
        public MY3jR(int i10) {
            super(String.format("ChannelIdValueType %s not supported", Integer.valueOf(i10)));
        }
    }

    public ChannelIdValue() {
        this.njNibPNp = ChannelIdValueType.ABSENT;
        this.gmzPK = null;
        this.vo5p9AUA = null;
    }

    public static ChannelIdValueType egsKh(int i10) throws MY3jR {
        for (ChannelIdValueType channelIdValueType : ChannelIdValueType.values()) {
            if (i10 == channelIdValueType.zzb) {
                return channelIdValueType;
            }
        }
        throw new MY3jR(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelIdValue)) {
            return false;
        }
        ChannelIdValue channelIdValue = (ChannelIdValue) obj;
        if (!this.njNibPNp.equals(channelIdValue.njNibPNp)) {
            return false;
        }
        int iOrdinal = this.njNibPNp.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return this.vo5p9AUA.equals(channelIdValue.vo5p9AUA);
        }
        if (iOrdinal != 2) {
            return false;
        }
        return this.gmzPK.equals(channelIdValue.gmzPK);
    }

    public int hashCode() {
        int i10;
        int iHashCode;
        int iHashCode2 = this.njNibPNp.hashCode() + 31;
        int iOrdinal = this.njNibPNp.ordinal();
        if (iOrdinal == 1) {
            i10 = iHashCode2 * 31;
            iHashCode = this.vo5p9AUA.hashCode();
        } else {
            if (iOrdinal != 2) {
                return iHashCode2;
            }
            i10 = iHashCode2 * 31;
            iHashCode = this.gmzPK.hashCode();
        }
        return i10 + iHashCode;
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, yxejkub());
        yp21t1.AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.njNibPNp.zzb;
    }

    public ChannelIdValue(int i10, String str, String str2) {
        try {
            this.njNibPNp = egsKh(i10);
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        } catch (MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public ChannelIdValue(String str) {
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str);
        this.njNibPNp = ChannelIdValueType.STRING;
        this.gmzPK = null;
    }
}
