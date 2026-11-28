package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class M implements Parcelable, IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f1299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f1301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MY3jR f1298d = new MY3jR(null);
    public static final Parcelable.Creator<M> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final M[] newArray(int i10) {
            return new M[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final M createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return M.f1298d.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(M m10, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(m10, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            m10.a(parcel, i10);
        }

        public M eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new M(parcel);
        }

        public MY3jR() {
        }
    }

    public M(Boolean bool, String str, Boolean bool2) {
        this.f1299a = bool;
        this.f1300b = str;
        this.f1301c = bool2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        f1298d.aXYSYCVY(this, dest, i10);
    }

    public final void a(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.f1299a;
        Boolean bool2 = Boolean.TRUE;
        dest.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        dest.writeString(this.f1300b);
        dest.writeByte(Intrinsics.areEqual(this.f1301c, bool2) ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ M(Boolean bool, String str, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bool2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public M(Parcel parcel) {
        Boolean boolValueOf;
        Boolean boolValueOf2 = null;
        this(null, null, boolValueOf2, 7, null);
        if (parcel != null) {
            boolValueOf = Boolean.valueOf(parcel.readByte() > 0);
        } else {
            boolValueOf = null;
        }
        this.f1299a = boolValueOf;
        this.f1300b = parcel != null ? parcel.readString() : null;
        if (parcel != null) {
            boolValueOf2 = Boolean.valueOf(parcel.readByte() > 0);
        }
        this.f1301c = boolValueOf2;
    }
}
