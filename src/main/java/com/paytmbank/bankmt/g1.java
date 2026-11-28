package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class g1 implements Parcelable, IJRDataModel {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f1567A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f1568B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f1569C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1570D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f1571E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public M f1572F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f1573G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f1574H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f1575I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f1582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f1584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f1586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f1588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f1591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b0 f1592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f1593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f1594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f1595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f1596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f1597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Boolean f1598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f1599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f1600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f1601z;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final MY3jR f1566J = new MY3jR(null);
    public static final Parcelable.Creator<g1> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final g1[] newArray(int i10) {
            return new g1[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final g1 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return g1.f1566J.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(g1 g1Var, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(g1Var, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            g1Var.a(parcel, i10);
        }

        public g1 eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new g1(parcel);
        }

        public MY3jR() {
        }
    }

    public g1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, HashMap map, boolean z10, String str9, String str10, String str11, String str12, String str13, String str14, b0 b0Var, String str15, String str16, String str17, String str18, String str19, Boolean bool, String str20, String str21, String str22, String str23, String str24, String str25, boolean z11, String str26, M m10, String str27, Boolean bool2) {
        this.f1576a = str;
        this.f1577b = str2;
        this.f1578c = str3;
        this.f1579d = str4;
        this.f1580e = str5;
        this.f1581f = str6;
        this.f1582g = str7;
        this.f1583h = str8;
        this.f1584i = map;
        this.f1585j = z10;
        this.f1586k = str9;
        this.f1587l = str10;
        this.f1588m = str11;
        this.f1589n = str12;
        this.f1590o = str13;
        this.f1591p = str14;
        this.f1592q = b0Var;
        this.f1593r = str15;
        this.f1594s = str16;
        this.f1595t = str17;
        this.f1596u = str18;
        this.f1597v = str19;
        this.f1598w = bool;
        this.f1599x = str20;
        this.f1600y = str21;
        this.f1601z = str22;
        this.f1567A = str23;
        this.f1568B = str24;
        this.f1569C = str25;
        this.f1570D = z11;
        this.f1571E = str26;
        this.f1572F = m10;
        this.f1573G = str27;
        this.f1574H = bool2;
        this.f1575I = zkhTrzmEWKTQ.WEIJ;
    }

    public final String a() {
        return this.f1587l;
    }

    public final String b() {
        return this.f1588m;
    }

    public final String c() {
        return StringsKt.equals(this.f1596u, "ENABLED", true) ? this.f1575I : this.f1596u;
    }

    public final String d() {
        return this.f1594s;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f1581f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        f1566J.aXYSYCVY(this, dest, i10);
    }

    public final void a(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.f1576a);
        parcel.writeString(this.f1577b);
        parcel.writeString(this.f1578c);
        parcel.writeString(this.f1579d);
        parcel.writeString(this.f1580e);
        parcel.writeString(this.f1581f);
        parcel.writeString(this.f1582g);
        parcel.writeString(this.f1583h);
        parcel.writeString(this.f1586k);
        parcel.writeString(this.f1587l);
        parcel.writeString(this.f1588m);
        parcel.writeString(this.f1589n);
        parcel.writeString(this.f1590o);
        parcel.writeParcelable(this.f1592q, i10);
        parcel.writeString(this.f1593r);
        parcel.writeString(this.f1594s);
        parcel.writeString(this.f1595t);
        parcel.writeString(this.f1596u);
        parcel.writeString(this.f1599x);
        parcel.writeString(this.f1600y);
        parcel.writeString(this.f1601z);
        parcel.writeString(this.f1567A);
        parcel.writeString(this.f1568B);
        parcel.writeString(this.f1569C);
        parcel.writeString(this.f1571E);
        parcel.writeString(this.f1573G);
        parcel.writeParcelable(this.f1572F, i10);
        parcel.writeString(c());
        parcel.writeByte(this.f1585j ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ g1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, HashMap map, boolean z10, String str9, String str10, String str11, String str12, String str13, String str14, b0 b0Var, String str15, String str16, String str17, String str18, String str19, Boolean bool, String str20, String str21, String str22, String str23, String str24, String str25, boolean z11, String str26, M m10, String str27, Boolean bool2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : map, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? null : str12, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str14, (i10 & 65536) != 0 ? null : b0Var, (i10 & 131072) != 0 ? null : str15, (i10 & 262144) != 0 ? null : str16, (i10 & 524288) != 0 ? null : str17, (i10 & 1048576) != 0 ? "ENABLED" : str18, (i10 & 2097152) != 0 ? null : str19, (i10 & 4194304) != 0 ? null : bool, (i10 & 8388608) != 0 ? null : str20, (i10 & 16777216) != 0 ? null : str21, (i10 & 33554432) != 0 ? null : str22, (i10 & 67108864) != 0 ? null : str23, (i10 & 134217728) != 0 ? null : str24, (i10 & 268435456) != 0 ? null : str25, (i10 & 536870912) != 0 ? false : z11, (i10 & 1073741824) != 0 ? null : str26, (i10 & Integer.MIN_VALUE) != 0 ? null : m10, (i11 & 1) != 0 ? null : str27, (i11 & 2) != 0 ? null : bool2);
    }

    public g1(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, -1, 3, null);
        this.f1576a = parcel != null ? parcel.readString() : null;
        this.f1577b = parcel != null ? parcel.readString() : null;
        this.f1578c = parcel != null ? parcel.readString() : null;
        this.f1579d = parcel != null ? parcel.readString() : null;
        this.f1580e = parcel != null ? parcel.readString() : null;
        this.f1581f = parcel != null ? parcel.readString() : null;
        this.f1582g = parcel != null ? parcel.readString() : null;
        this.f1583h = parcel != null ? parcel.readString() : null;
        this.f1586k = parcel != null ? parcel.readString() : null;
        this.f1587l = parcel != null ? parcel.readString() : null;
        this.f1588m = parcel != null ? parcel.readString() : null;
        this.f1589n = parcel != null ? parcel.readString() : null;
        this.f1590o = parcel != null ? parcel.readString() : null;
        this.f1592q = parcel != null ? (b0) parcel.readParcelable(b0.class.getClassLoader()) : null;
        this.f1593r = parcel != null ? parcel.readString() : null;
        this.f1594s = parcel != null ? parcel.readString() : null;
        this.f1595t = parcel != null ? parcel.readString() : null;
        this.f1596u = parcel != null ? parcel.readString() : null;
        this.f1599x = parcel != null ? parcel.readString() : null;
        this.f1600y = parcel != null ? parcel.readString() : null;
        this.f1601z = parcel != null ? parcel.readString() : null;
        this.f1567A = parcel != null ? parcel.readString() : null;
        this.f1568B = parcel != null ? parcel.readString() : null;
        this.f1569C = parcel != null ? parcel.readString() : null;
        this.f1571E = parcel != null ? parcel.readString() : null;
        this.f1573G = parcel != null ? parcel.readString() : null;
        this.f1572F = parcel != null ? (M) parcel.readParcelable(M.class.getClassLoader()) : null;
        this.f1575I = parcel != null ? parcel.readString() : null;
        this.f1585j = (parcel != null ? parcel.readByte() : (byte) 0) > 0;
    }
}
