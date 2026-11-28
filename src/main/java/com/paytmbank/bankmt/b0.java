package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class b0 implements Parcelable, IJRDataModel {
    public static final Parcelable.Creator<b0> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f1518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1519h;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final b0[] newArray(int i10) {
            return new b0[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final b0 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new b0(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public b0(String cta, String ctaText, String deeplinkType, String displayMessage, String heading, String type, String topHeader, String str) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(deeplinkType, "deeplinkType");
        Intrinsics.checkNotNullParameter(displayMessage, "displayMessage");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(topHeader, "topHeader");
        this.f1512a = cta;
        this.f1513b = ctaText;
        this.f1514c = deeplinkType;
        this.f1515d = displayMessage;
        this.f1516e = heading;
        this.f1517f = type;
        this.f1518g = topHeader;
        this.f1519h = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f1512a);
        dest.writeString(this.f1513b);
        dest.writeString(this.f1514c);
        dest.writeString(this.f1515d);
        dest.writeString(this.f1516e);
        dest.writeString(this.f1517f);
        dest.writeString(this.f1518g);
        dest.writeString(this.f1519h);
    }
}
