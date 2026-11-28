package com.google.android.gms.common.server.response;

import an89d.SFMiYa;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import q202qs6s.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new RFQ3AA8();
    public int fdmP9GD;
    public final int gmzPK = 2;
    public final int njNibPNp;
    public final Parcel vo5p9AUA;
    public int vskcqLTQ;
    public final String xINpNt2d;
    public final zan zYD7SXW6;

    public SafeParcelResponse(int i10, Parcel parcel, zan zanVar) {
        this.njNibPNp = i10;
        this.vo5p9AUA = (Parcel) VVpVRy.uTIfLNK0(parcel);
        this.zYD7SXW6 = zanVar;
        this.xINpNt2d = zanVar == null ? null : zanVar.qLLw0g();
        this.fdmP9GD = 2;
    }

    public static final void qLLw0g(StringBuilder sb2, FastJsonResponse.Field field, Object obj) {
        if (!field.gmzPK) {
            zPJpxWz(sb2, field.vo5p9AUA, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb2.append("[");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 != 0) {
                sb2.append(",");
            }
            zPJpxWz(sb2, field.vo5p9AUA, arrayList.get(i10));
        }
        sb2.append("]");
    }

    public static final void zPJpxWz(StringBuilder sb2, int i10, Object obj) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                return;
            case 7:
                sb2.append("\"");
                sb2.append(an89d.VVpVRy.aXYSYCVY(VVpVRy.uTIfLNK0(obj).toString()));
                sb2.append("\"");
                return;
            case 8:
                sb2.append("\"");
                sb2.append(an89d.RFQ3AA8.eszJ2B0a((byte[]) obj));
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                sb2.append(an89d.RFQ3AA8.aXYSYCVY((byte[]) obj));
                sb2.append("\"");
                return;
            case 10:
                SFMiYa.eszJ2B0a(sb2, (HashMap) VVpVRy.uTIfLNK0(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i10);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object eLbhX59K(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map eszJ2B0a() {
        zan zanVar = this.zYD7SXW6;
        if (zanVar == null) {
            return null;
        }
        return zanVar.q1ORKN((String) VVpVRy.uTIfLNK0(this.xINpNt2d));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean ivfTYNl(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel oZ7qYn() {
        int i10 = this.fdmP9GD;
        if (i10 == 0) {
            int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(this.vo5p9AUA);
            this.vskcqLTQ = iEszJ2B0a;
            yp21t1.AAnYcst.aXYSYCVY(this.vo5p9AUA, iEszJ2B0a);
            this.fdmP9GD = 2;
        } else if (i10 == 1) {
            yp21t1.AAnYcst.aXYSYCVY(this.vo5p9AUA, this.vskcqLTQ);
            this.fdmP9GD = 2;
        }
        return this.vo5p9AUA;
    }

    public final void rjljd6i(StringBuilder sb2, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).aB0u11(), entry);
        }
        sb2.append('{');
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        boolean z10 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(yp21t1.MY3jR.sMxPLer(iGA0EO));
            if (entry2 != null) {
                if (z10) {
                    sb2.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (field.c8t6q()) {
                    int i10 = field.zYD7SXW6;
                    switch (i10) {
                        case 0:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, Integer.valueOf(yp21t1.MY3jR.z3luKc(parcel, iGA0EO))));
                            break;
                        case 1:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, yp21t1.MY3jR.eLbhX59K(parcel, iGA0EO)));
                            break;
                        case 2:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, Long.valueOf(yp21t1.MY3jR.d3penA(parcel, iGA0EO))));
                            break;
                        case 3:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, Float.valueOf(yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO))));
                            break;
                        case 4:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, Double.valueOf(yp21t1.MY3jR.eTQUrp(parcel, iGA0EO))));
                            break;
                        case 5:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, yp21t1.MY3jR.eszJ2B0a(parcel, iGA0EO)));
                            break;
                        case 6:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, Boolean.valueOf(yp21t1.MY3jR.c1pvtY(parcel, iGA0EO))));
                            break;
                        case 7:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, yp21t1.MY3jR.rJCQt16(parcel, iGA0EO)));
                            break;
                        case 8:
                        case 9:
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, yp21t1.MY3jR.dUI84(parcel, iGA0EO)));
                            break;
                        case 10:
                            Bundle bundleOsx7Pl0E = yp21t1.MY3jR.osx7Pl0E(parcel, iGA0EO);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleOsx7Pl0E.keySet()) {
                                map2.put(str2, (String) VVpVRy.uTIfLNK0(bundleOsx7Pl0E.getString(str2)));
                            }
                            qLLw0g(sb2, field, FastJsonResponse.osx7Pl0E(field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i10);
                    }
                } else if (field.xINpNt2d) {
                    sb2.append("[");
                    switch (field.zYD7SXW6) {
                        case 0:
                            an89d.AAnYcst.ivfTYNl(sb2, yp21t1.MY3jR.qLLw0g(parcel, iGA0EO));
                            break;
                        case 1:
                            an89d.AAnYcst.dUI84(sb2, yp21t1.MY3jR.zDWsfFRp(parcel, iGA0EO));
                            break;
                        case 2:
                            an89d.AAnYcst.osx7Pl0E(sb2, yp21t1.MY3jR.uTIfLNK0(parcel, iGA0EO));
                            break;
                        case 3:
                            an89d.AAnYcst.zDWsfFRp(sb2, yp21t1.MY3jR.zPJpxWz(parcel, iGA0EO));
                            break;
                        case 4:
                            an89d.AAnYcst.eLbhX59K(sb2, yp21t1.MY3jR.rjljd6i(parcel, iGA0EO));
                            break;
                        case 5:
                            an89d.AAnYcst.dUI84(sb2, yp21t1.MY3jR.aXYSYCVY(parcel, iGA0EO));
                            break;
                        case 6:
                            an89d.AAnYcst.oZ7qYn(sb2, yp21t1.MY3jR.ivfTYNl(parcel, iGA0EO));
                            break;
                        case 7:
                            an89d.AAnYcst.rjljd6i(sb2, yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] parcelArrYxejkub = yp21t1.MY3jR.yxejkub(parcel, iGA0EO);
                            int length = parcelArrYxejkub.length;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    sb2.append(",");
                                }
                                parcelArrYxejkub[i11].setDataPosition(0);
                                rjljd6i(sb2, field.m9CVKvQy(), parcelArrYxejkub[i11]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb2.append("]");
                } else {
                    switch (field.zYD7SXW6) {
                        case 0:
                            sb2.append(yp21t1.MY3jR.z3luKc(parcel, iGA0EO));
                            break;
                        case 1:
                            sb2.append(yp21t1.MY3jR.eLbhX59K(parcel, iGA0EO));
                            break;
                        case 2:
                            sb2.append(yp21t1.MY3jR.d3penA(parcel, iGA0EO));
                            break;
                        case 3:
                            sb2.append(yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO));
                            break;
                        case 4:
                            sb2.append(yp21t1.MY3jR.eTQUrp(parcel, iGA0EO));
                            break;
                        case 5:
                            sb2.append(yp21t1.MY3jR.eszJ2B0a(parcel, iGA0EO));
                            break;
                        case 6:
                            sb2.append(yp21t1.MY3jR.c1pvtY(parcel, iGA0EO));
                            break;
                        case 7:
                            String strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                            sb2.append("\"");
                            sb2.append(an89d.VVpVRy.aXYSYCVY(strRJCQt16));
                            sb2.append("\"");
                            break;
                        case 8:
                            byte[] bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                            sb2.append("\"");
                            sb2.append(an89d.RFQ3AA8.eszJ2B0a(bArrDUI84));
                            sb2.append("\"");
                            break;
                        case 9:
                            byte[] bArrDUI85 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                            sb2.append("\"");
                            sb2.append(an89d.RFQ3AA8.aXYSYCVY(bArrDUI85));
                            sb2.append("\"");
                            break;
                        case 10:
                            Bundle bundleOsx7Pl0E2 = yp21t1.MY3jR.osx7Pl0E(parcel, iGA0EO);
                            Set<String> setKeySet = bundleOsx7Pl0E2.keySet();
                            sb2.append("{");
                            boolean z11 = true;
                            for (String str3 : setKeySet) {
                                if (!z11) {
                                    sb2.append(",");
                                }
                                sb2.append("\"");
                                sb2.append(str3);
                                sb2.append("\":\"");
                                sb2.append(an89d.VVpVRy.aXYSYCVY(bundleOsx7Pl0E2.getString(str3)));
                                sb2.append("\"");
                                z11 = false;
                            }
                            sb2.append("}");
                            break;
                        case 11:
                            Parcel parcelUYRSwDm = yp21t1.MY3jR.uYRSwDm(parcel, iGA0EO);
                            parcelUYRSwDm.setDataPosition(0);
                            rjljd6i(sb2, field.m9CVKvQy(), parcelUYRSwDm);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z10 = true;
            }
        }
        if (parcel.dataPosition() == iANB31q) {
            sb2.append('}');
            return;
        }
        throw new yp21t1.MY3jR.C2365MY3jR("Overread allowed size end=" + iANB31q, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        VVpVRy.uYRSwDm(this.zYD7SXW6, "Cannot convert to JSON on client side.");
        Parcel parcelOZ7qYn = oZ7qYn();
        parcelOZ7qYn.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        rjljd6i(sb2, (Map) VVpVRy.uTIfLNK0(this.zYD7SXW6.q1ORKN((String) VVpVRy.uTIfLNK0(this.xINpNt2d))), parcelOZ7qYn);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        zan zanVar;
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.sMxPLer(parcel, 2, oZ7qYn(), false);
        int i12 = this.gmzPK;
        if (i12 != 0) {
            zanVar = i12 != 1 ? this.zYD7SXW6 : this.zYD7SXW6;
        } else {
            zanVar = null;
        }
        yp21t1.AAnYcst.c1pvtY(parcel, 3, zanVar, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
