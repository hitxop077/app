package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class y extends Q implements Parcelable {
    public Boolean aunfN;
    public boolean bBHqyf;
    public Boolean c7YX1WU9;
    public boolean cOkM2;
    public boolean ca3iT;
    public Boolean egwiL;
    public String gzG2nSGx;
    public String hPPIn;
    public Boolean jac3rpKK;
    public boolean kEFka3;
    public String lw3QOa;
    public Boolean lxTJQA;
    public String nhkrxQ;
    public boolean qLTwSRg;
    public String sRtu3PUY;
    public String unpHX;
    public boolean xnFvJEz;
    public Integer ytgMq;
    public Parcel zigsCJW;
    public static final MY3jR tEbMphw = new MY3jR(null);
    public static final Parcelable.Creator<y> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final y[] newArray(int i10) {
            return new y[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final y createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return y.tEbMphw.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(y yVar, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(yVar, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            yVar.mTWLV(parcel, i10);
        }

        public y eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new y(parcel);
        }

        public MY3jR() {
        }
    }

    public y(Parcel parcel) {
        super(parcel);
        this.zigsCJW = parcel;
        this.xnFvJEz = true;
        this.cOkM2 = true;
        Class cls = Boolean.TYPE;
        Object value = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        this.ca3iT = bool != null ? bool.booleanValue() : false;
        Parcel parcel2 = this.zigsCJW;
        Object value2 = parcel2 != null ? parcel2.readValue(cls.getClassLoader()) : null;
        Boolean bool2 = value2 instanceof Boolean ? (Boolean) value2 : null;
        this.bBHqyf = bool2 != null ? bool2.booleanValue() : false;
        Parcel parcel3 = this.zigsCJW;
        Object value3 = parcel3 != null ? parcel3.readValue(cls.getClassLoader()) : null;
        Boolean bool3 = value3 instanceof Boolean ? (Boolean) value3 : null;
        this.xnFvJEz = bool3 != null ? bool3.booleanValue() : true;
        Parcel parcel4 = this.zigsCJW;
        Object value4 = parcel4 != null ? parcel4.readValue(cls.getClassLoader()) : null;
        Boolean bool4 = value4 instanceof Boolean ? (Boolean) value4 : null;
        this.cOkM2 = bool4 != null ? bool4.booleanValue() : true;
        Parcel parcel5 = this.zigsCJW;
        this.sRtu3PUY = parcel5 != null ? parcel5.readString() : null;
        Parcel parcel6 = this.zigsCJW;
        this.ytgMq = parcel6 != null ? Integer.valueOf(parcel6.readInt()) : null;
        Parcel parcel7 = this.zigsCJW;
        this.lw3QOa = parcel7 != null ? parcel7.readString() : null;
        Parcel parcel8 = this.zigsCJW;
        Object value5 = parcel8 != null ? parcel8.readValue(cls.getClassLoader()) : null;
        Boolean bool5 = value5 instanceof Boolean ? (Boolean) value5 : null;
        this.qLTwSRg = bool5 != null ? bool5.booleanValue() : false;
        Parcel parcel9 = this.zigsCJW;
        Object value6 = parcel9 != null ? parcel9.readValue(cls.getClassLoader()) : null;
        Boolean bool6 = value6 instanceof Boolean ? (Boolean) value6 : null;
        this.kEFka3 = bool6 != null ? bool6.booleanValue() : false;
        Parcel parcel10 = this.zigsCJW;
        this.nhkrxQ = parcel10 != null ? parcel10.readString() : null;
        Parcel parcel11 = this.zigsCJW;
        Object value7 = parcel11 != null ? parcel11.readValue(cls.getClassLoader()) : null;
        Boolean bool7 = value7 instanceof Boolean ? (Boolean) value7 : null;
        this.aunfN = bool7 == null ? Boolean.FALSE : bool7;
        Parcel parcel12 = this.zigsCJW;
        Object value8 = parcel12 != null ? parcel12.readValue(cls.getClassLoader()) : null;
        Boolean bool8 = value8 instanceof Boolean ? (Boolean) value8 : null;
        this.lxTJQA = bool8 == null ? Boolean.FALSE : bool8;
        Parcel parcel13 = this.zigsCJW;
        Object value9 = parcel13 != null ? parcel13.readValue(cls.getClassLoader()) : null;
        Boolean bool9 = value9 instanceof Boolean ? (Boolean) value9 : null;
        this.c7YX1WU9 = bool9 == null ? Boolean.FALSE : bool9;
        Parcel parcel14 = this.zigsCJW;
        this.unpHX = parcel14 != null ? parcel14.readString() : null;
        Parcel parcel15 = this.zigsCJW;
        Object value10 = parcel15 != null ? parcel15.readValue(cls.getClassLoader()) : null;
        Boolean bool10 = value10 instanceof Boolean ? (Boolean) value10 : null;
        this.jac3rpKK = bool10 == null ? Boolean.FALSE : bool10;
        Parcel parcel16 = this.zigsCJW;
        Object value11 = parcel16 != null ? parcel16.readValue(cls.getClassLoader()) : null;
        Boolean bool11 = value11 instanceof Boolean ? (Boolean) value11 : null;
        this.egwiL = bool11 == null ? Boolean.FALSE : bool11;
        Parcel parcel17 = this.zigsCJW;
        this.gzG2nSGx = parcel17 != null ? parcel17.readString() : null;
        Parcel parcel18 = this.zigsCJW;
        this.hPPIn = parcel18 != null ? parcel18.readString() : null;
    }

    @Override // com.paytmbank.bankmt.Q, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void mTWLV(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        aXYSYCVY(parcel, i10);
        parcel.writeValue(Boolean.valueOf(this.ca3iT));
        parcel.writeValue(Boolean.valueOf(this.bBHqyf));
        parcel.writeValue(Boolean.valueOf(this.xnFvJEz));
        parcel.writeValue(Boolean.valueOf(this.cOkM2));
        parcel.writeString(this.sRtu3PUY);
        Integer num = this.ytgMq;
        parcel.writeInt(num != null ? num.intValue() : -1);
        parcel.writeString(this.lw3QOa);
        parcel.writeValue(Boolean.valueOf(this.qLTwSRg));
        parcel.writeValue(Boolean.valueOf(this.kEFka3));
        parcel.writeString(this.nhkrxQ);
        parcel.writeValue(this.aunfN);
        parcel.writeValue(this.lxTJQA);
        parcel.writeValue(this.c7YX1WU9);
        parcel.writeString(this.unpHX);
        parcel.writeValue(this.jac3rpKK);
        parcel.writeValue(this.egwiL);
        parcel.writeString(this.gzG2nSGx);
        parcel.writeString(this.hPPIn);
    }

    @Override // com.paytmbank.bankmt.Q, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        tEbMphw.aXYSYCVY(this, dest, i10);
    }

    public final void yxejkub(String str) {
        this.gzG2nSGx = str;
    }

    public y() {
        this(null);
    }
}
