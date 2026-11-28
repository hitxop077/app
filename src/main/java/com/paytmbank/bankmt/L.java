package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class L implements Parcelable {
    public Map bBHqyf;
    public g1 ca3iT;
    public String dNE3s;
    public ArrayList fdmP9GD;
    public String gmzPK;
    public String i2VlO;
    public String njNibPNp;
    public int pz7TsV;
    public String vo5p9AUA;
    public g1 vskcqLTQ;
    public String xINpNt2d;
    public Map xnFvJEz;
    public String zYD7SXW6;
    public String zigsCJW;
    public static final MY3jR cOkM2 = new MY3jR(null);
    public static final Parcelable.Creator<L> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final L[] newArray(int i10) {
            return new L[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final L createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return L.cOkM2.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(L l10, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(l10, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            l10.zDWsfFRp(parcel, i10);
        }

        public L eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new L(parcel);
        }

        public MY3jR() {
        }
    }

    public L(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, g1 g1Var, int i10, String str6, String str7, String str8, g1 g1Var2, Map map, Map map2) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = str5;
        this.fdmP9GD = arrayList;
        this.vskcqLTQ = g1Var;
        this.pz7TsV = i10;
        this.dNE3s = str6;
        this.i2VlO = str7;
        this.zigsCJW = str8;
        this.ca3iT = g1Var2;
        this.bBHqyf = map;
        this.xnFvJEz = map2;
    }

    public static final Unit aXYSYCVY(L l10, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Map map = l10.xnFvJEz;
        if (map != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.model.PaymentInstrumentItem");
        }
        return Unit.INSTANCE;
    }

    public static final Unit dUI84(L l10, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Map map = l10.bBHqyf;
        if (map != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.model.PaymentInstrumentItem");
        }
        return Unit.INSTANCE;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Unit eLbhX59K(Object[] variables, Function1 block) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(block, "block");
        for (Object obj : variables) {
            if (obj == null) {
                return null;
            }
        }
        block.invoke(ArraysKt.filterNotNull(variables));
        return Unit.INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return Intrinsics.areEqual(this.njNibPNp, l10.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, l10.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, l10.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, l10.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, l10.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, l10.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, l10.vskcqLTQ) && this.pz7TsV == l10.pz7TsV && Intrinsics.areEqual(this.dNE3s, l10.dNE3s) && Intrinsics.areEqual(this.i2VlO, l10.i2VlO) && Intrinsics.areEqual(this.zigsCJW, l10.zigsCJW) && Intrinsics.areEqual(this.ca3iT, l10.ca3iT) && Intrinsics.areEqual(this.bBHqyf, l10.bBHqyf) && Intrinsics.areEqual(this.xnFvJEz, l10.xnFvJEz);
    }

    public int hashCode() {
        String str = this.njNibPNp;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gmzPK;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zYD7SXW6;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.xINpNt2d;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ArrayList arrayList = this.fdmP9GD;
        int iHashCode6 = (iHashCode5 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        g1 g1Var = this.vskcqLTQ;
        int iHashCode7 = (((iHashCode6 + (g1Var == null ? 0 : g1Var.hashCode())) * 31) + Integer.hashCode(this.pz7TsV)) * 31;
        String str6 = this.dNE3s;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i2VlO;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.zigsCJW;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        g1 g1Var2 = this.ca3iT;
        int iHashCode11 = (iHashCode10 + (g1Var2 == null ? 0 : g1Var2.hashCode())) * 31;
        Map map = this.bBHqyf;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.xnFvJEz;
        return iHashCode12 + (map2 != null ? map2.hashCode() : 0);
    }

    public final void ivfTYNl(String str) {
        this.zYD7SXW6 = str;
    }

    public final void oZ7qYn(String str) {
        this.xINpNt2d = str;
    }

    public final String osx7Pl0E() {
        return this.i2VlO;
    }

    public final g1 rjljd6i() {
        return this.vskcqLTQ;
    }

    public String toString() {
        return "BankMtInstrumentData(senderVPA=" + this.njNibPNp + ", receiverVPA=" + this.vo5p9AUA + ", receiverIfsc=" + this.gmzPK + ", receiverAccountNumber=" + this.zYD7SXW6 + ", receiverBankName=" + this.xINpNt2d + ", paymentInstrumentList=" + this.fdmP9GD + ", selectedSenderInstrument=" + this.vskcqLTQ + ", index=" + this.pz7TsV + ", receiverAccountRefId=" + this.dNE3s + ", receiverCustId=" + this.i2VlO + ", senderCustId=" + this.zigsCJW + ", selectedReceiverInstrument=" + this.ca3iT + ", sourceInstruments=" + this.bBHqyf + ", destinationInstruments=" + this.xnFvJEz + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        cOkM2.aXYSYCVY(this, dest, i10);
    }

    public final void zDWsfFRp(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
        parcel.writeString(this.zYD7SXW6);
        parcel.writeString(this.xINpNt2d);
        parcel.writeString(this.i2VlO);
        parcel.writeString(this.zigsCJW);
        parcel.writeParcelable(this.vskcqLTQ, i10);
        parcel.writeInt(this.pz7TsV);
        parcel.writeString(this.dNE3s);
        parcel.writeParcelable(this.ca3iT, i10);
        Map map = this.xnFvJEz;
        parcel.writeInt(map != null ? map.size() : 0);
        Map map2 = this.xnFvJEz;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeParcelable((Parcelable) entry.getValue(), i10);
            }
        }
        Map map3 = this.bBHqyf;
        parcel.writeInt(map3 != null ? map3.size() : 0);
        Map map4 = this.bBHqyf;
        if (map4 != null) {
            for (Map.Entry entry2 : map4.entrySet()) {
                parcel.writeString((String) entry2.getKey());
                parcel.writeParcelable((Parcelable) entry2.getValue(), i10);
            }
        }
    }

    public final void zPJpxWz(String str) {
        this.gmzPK = str;
    }

    public /* synthetic */ L(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, g1 g1Var, int i10, String str6, String str7, String str8, g1 g1Var2, Map map, Map map2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : arrayList, (i11 & 64) != 0 ? null : g1Var, (i11 & 128) != 0 ? -1 : i10, (i11 & 256) != 0 ? null : str6, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : g1Var2, (i11 & 4096) != 0 ? null : map, (i11 & 8192) != 0 ? null : map2);
    }

    public L(Parcel parcel) {
        this(null, null, null, null, null, null, null, 0, null, null, null, null, null, null, 16383, null);
        this.njNibPNp = parcel != null ? parcel.readString() : null;
        this.vo5p9AUA = parcel != null ? parcel.readString() : null;
        this.gmzPK = parcel != null ? parcel.readString() : null;
        this.zYD7SXW6 = parcel != null ? parcel.readString() : null;
        this.xINpNt2d = parcel != null ? parcel.readString() : null;
        this.i2VlO = parcel != null ? parcel.readString() : null;
        this.zigsCJW = parcel != null ? parcel.readString() : null;
        this.vskcqLTQ = parcel != null ? (g1) parcel.readParcelable(g1.class.getClassLoader()) : null;
        this.pz7TsV = parcel != null ? parcel.readInt() : -1;
        this.dNE3s = parcel != null ? parcel.readString() : null;
        this.ca3iT = parcel != null ? (g1) parcel.readParcelable(g1.class.getClassLoader()) : null;
        int i10 = parcel != null ? parcel.readInt() : 0;
        this.xnFvJEz = new LinkedHashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            eLbhX59K(new Object[]{parcel != null ? parcel.readString() : null, parcel != null ? (g1) parcel.readParcelable(g1.class.getClassLoader()) : null}, new Function1() { // from class: com.paytmbank.bankmt.AliKj1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return L.aXYSYCVY(this.njNibPNp, (List) obj);
                }
            });
        }
        int i12 = parcel != null ? parcel.readInt() : 0;
        this.bBHqyf = new LinkedHashMap();
        for (int i13 = 0; i13 < i12; i13++) {
            eLbhX59K(new Object[]{parcel != null ? parcel.readString() : null, parcel != null ? (g1) parcel.readParcelable(g1.class.getClassLoader()) : null}, new Function1() { // from class: com.paytmbank.bankmt.ItX6BnZf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return L.dUI84(this.njNibPNp, (List) obj);
                }
            });
        }
    }
}
