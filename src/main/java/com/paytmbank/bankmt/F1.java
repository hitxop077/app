package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.bankmt.mtwallet.models.TwoFaPassCodeStatus;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class F1 implements IJRDataModel, Parcelable {
    public static final Parcelable.Creator<F1> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TwoFaPassCodeStatus f1114c;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final F1[] newArray(int i10) {
            return new F1[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final F1 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new F1(parcel.readInt() != 0, parcel.readDouble(), TwoFaPassCodeStatus.CREATOR.createFromParcel(parcel));
        }
    }

    public F1(boolean z10, double d10, TwoFaPassCodeStatus isPassCodeExist) {
        Intrinsics.checkNotNullParameter(isPassCodeExist, "isPassCodeExist");
        this.f1112a = z10;
        this.f1113b = d10;
        this.f1114c = isPassCodeExist;
    }

    public final boolean a() {
        return this.f1112a;
    }

    public final double b() {
        return this.f1113b;
    }

    public final TwoFaPassCodeStatus c() {
        return this.f1114c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F1)) {
            return false;
        }
        F1 f10 = (F1) obj;
        return this.f1112a == f10.f1112a && Double.compare(this.f1113b, f10.f1113b) == 0 && this.f1114c == f10.f1114c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f1112a) * 31) + Double.hashCode(this.f1113b)) * 31) + this.f1114c.hashCode();
    }

    public String toString() {
        return "TwoFaWalletDetails(twoFaEnabled=" + this.f1112a + ", twoFaMinAmount=" + this.f1113b + ", isPassCodeExist=" + this.f1114c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.f1112a ? 1 : 0);
        dest.writeDouble(this.f1113b);
        this.f1114c.writeToParcel(dest, i10);
    }
}
