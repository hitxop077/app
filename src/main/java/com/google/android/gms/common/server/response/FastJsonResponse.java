package com.google.android.gms.common.server.response;

import an89d.RFQ3AA8;
import an89d.SFMiYa;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FastJsonResponse {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        Object dUI84(Object obj);
    }

    public static final void dUI84(StringBuilder sb2, Field field, Object obj) {
        int i10 = field.vo5p9AUA;
        if (i10 == 11) {
            Class cls = field.pz7TsV;
            VVpVRy.uTIfLNK0(cls);
            sb2.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i10 != 7) {
                sb2.append(obj);
                return;
            }
            sb2.append("\"");
            sb2.append(an89d.VVpVRy.aXYSYCVY((String) obj));
            sb2.append("\"");
        }
    }

    public static final Object osx7Pl0E(Field field, Object obj) {
        return field.zigsCJW != null ? field.hLnhOuCL(obj) : obj;
    }

    public Object aXYSYCVY(Field field) {
        String str = field.fdmP9GD;
        if (field.pz7TsV == null) {
            return eLbhX59K(str);
        }
        VVpVRy.rtsRj(eLbhX59K(str) == null, "Concrete field shouldn't be value object: %s", field.fdmP9GD);
        try {
            return getClass().getMethod(CJRConstants.KEY_ACTION_GET + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public abstract Object eLbhX59K(String str);

    public abstract Map eszJ2B0a();

    public abstract boolean ivfTYNl(String str);

    public String toString() {
        Map mapEszJ2B0a = eszJ2B0a();
        StringBuilder sb2 = new StringBuilder(100);
        for (String str : mapEszJ2B0a.keySet()) {
            Field field = (Field) mapEszJ2B0a.get(str);
            if (zDWsfFRp(field)) {
                Object objOsx7Pl0E = osx7Pl0E(field, aXYSYCVY(field));
                if (sb2.length() == 0) {
                    sb2.append("{");
                } else {
                    sb2.append(",");
                }
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (objOsx7Pl0E != null) {
                    switch (field.zYD7SXW6) {
                        case 8:
                            sb2.append("\"");
                            sb2.append(RFQ3AA8.eszJ2B0a((byte[]) objOsx7Pl0E));
                            sb2.append("\"");
                            break;
                        case 9:
                            sb2.append("\"");
                            sb2.append(RFQ3AA8.aXYSYCVY((byte[]) objOsx7Pl0E));
                            sb2.append("\"");
                            break;
                        case 10:
                            SFMiYa.eszJ2B0a(sb2, (HashMap) objOsx7Pl0E);
                            break;
                        default:
                            if (field.gmzPK) {
                                ArrayList arrayList = (ArrayList) objOsx7Pl0E;
                                sb2.append("[");
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    if (i10 > 0) {
                                        sb2.append(",");
                                    }
                                    Object obj = arrayList.get(i10);
                                    if (obj != null) {
                                        dUI84(sb2, field, obj);
                                    }
                                }
                                sb2.append("]");
                            } else {
                                dUI84(sb2, field, objOsx7Pl0E);
                            }
                            break;
                    }
                } else {
                    sb2.append(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append("}");
        } else {
            sb2.append("{}");
        }
        return sb2.toString();
    }

    public boolean zDWsfFRp(Field field) {
        if (field.zYD7SXW6 != 11) {
            return ivfTYNl(field.fdmP9GD);
        }
        if (field.xINpNt2d) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.MY3jR CREATOR = new com.google.android.gms.common.server.response.MY3jR();
        public final String dNE3s;
        public final String fdmP9GD;
        public final boolean gmzPK;
        public zan i2VlO;
        public final int njNibPNp;
        public final Class pz7TsV;
        public final int vo5p9AUA;
        public final int vskcqLTQ;
        public final boolean xINpNt2d;
        public final int zYD7SXW6;
        public final MY3jR zigsCJW;

        public Field(int i10, int i11, boolean z10, int i12, boolean z11, String str, int i13, String str2, zaa zaaVar) {
            this.njNibPNp = i10;
            this.vo5p9AUA = i11;
            this.gmzPK = z10;
            this.zYD7SXW6 = i12;
            this.xINpNt2d = z11;
            this.fdmP9GD = str;
            this.vskcqLTQ = i13;
            if (str2 == null) {
                this.pz7TsV = null;
                this.dNE3s = null;
            } else {
                this.pz7TsV = SafeParcelResponse.class;
                this.dNE3s = str2;
            }
            if (zaaVar == null) {
                this.zigsCJW = null;
            } else {
                this.zigsCJW = zaaVar.q1ORKN();
            }
        }

        public static Field egsKh(String str, int i10) {
            return new Field(0, false, 0, false, str, i10, null, null);
        }

        public static Field fIz14cTt(String str, int i10) {
            return new Field(7, false, 7, false, str, i10, null, null);
        }

        public static Field q1ORKN(String str, int i10, Class cls) {
            return new Field(11, false, 11, false, str, i10, cls, null);
        }

        public static Field qLLw0g(String str, int i10) {
            return new Field(8, false, 8, false, str, i10, null, null);
        }

        public static Field yxejkub(String str, int i10, Class cls) {
            return new Field(11, true, 11, true, str, i10, cls, null);
        }

        public static Field zlPyDfl(String str, int i10) {
            return new Field(7, true, 7, true, str, i10, null, null);
        }

        public int aB0u11() {
            return this.vskcqLTQ;
        }

        public final boolean c8t6q() {
            return this.zigsCJW != null;
        }

        public final Object hLnhOuCL(Object obj) {
            VVpVRy.uTIfLNK0(this.zigsCJW);
            return this.zigsCJW.dUI84(obj);
        }

        public final String kD6QDVn() {
            String str = this.dNE3s;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final Map m9CVKvQy() {
            VVpVRy.uTIfLNK0(this.dNE3s);
            VVpVRy.uTIfLNK0(this.i2VlO);
            return (Map) VVpVRy.uTIfLNK0(this.i2VlO.q1ORKN(this.dNE3s));
        }

        public final void sjlceay(zan zanVar) {
            this.i2VlO = zanVar;
        }

        public final String toString() {
            Lx1jI.MY3jR mY3jREszJ2B0a = Lx1jI.eLbhX59K(this).eszJ2B0a("versionCode", Integer.valueOf(this.njNibPNp)).eszJ2B0a("typeIn", Integer.valueOf(this.vo5p9AUA)).eszJ2B0a("typeInArray", Boolean.valueOf(this.gmzPK)).eszJ2B0a("typeOut", Integer.valueOf(this.zYD7SXW6)).eszJ2B0a("typeOutArray", Boolean.valueOf(this.xINpNt2d)).eszJ2B0a("outputFieldName", this.fdmP9GD).eszJ2B0a("safeParcelFieldId", Integer.valueOf(this.vskcqLTQ)).eszJ2B0a("concreteTypeName", kD6QDVn());
            Class cls = this.pz7TsV;
            if (cls != null) {
                mY3jREszJ2B0a.eszJ2B0a("concreteType.class", cls.getCanonicalName());
            }
            MY3jR mY3jR = this.zigsCJW;
            if (mY3jR != null) {
                mY3jREszJ2B0a.eszJ2B0a("converterName", mY3jR.getClass().getCanonicalName());
            }
            return mY3jREszJ2B0a.toString();
        }

        public final zaa vY04b() {
            MY3jR mY3jR = this.zigsCJW;
            if (mY3jR == null) {
                return null;
            }
            return zaa.qLLw0g(mY3jR);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int i11 = this.njNibPNp;
            int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
            yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
            yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
            yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
            yp21t1.AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
            yp21t1.AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
            yp21t1.AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
            yp21t1.AAnYcst.yxejkub(parcel, 7, aB0u11());
            yp21t1.AAnYcst.mK94T(parcel, 8, kD6QDVn(), false);
            yp21t1.AAnYcst.c1pvtY(parcel, 9, vY04b(), i10, false);
            yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        }

        public Field(int i10, boolean z10, int i11, boolean z11, String str, int i12, Class cls, MY3jR mY3jR) {
            this.njNibPNp = 1;
            this.vo5p9AUA = i10;
            this.gmzPK = z10;
            this.zYD7SXW6 = i11;
            this.xINpNt2d = z11;
            this.fdmP9GD = str;
            this.vskcqLTQ = i12;
            this.pz7TsV = cls;
            if (cls == null) {
                this.dNE3s = null;
            } else {
                this.dNE3s = cls.getCanonicalName();
            }
            this.zigsCJW = mY3jR;
        }
    }
}
