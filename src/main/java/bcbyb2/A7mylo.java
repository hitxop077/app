package bcbyb2;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.DGVjZrdA;
import com.google.android.gms.internal.measurement.LIN30P;
import com.google.android.gms.internal.measurement.LuK8f;
import com.google.android.gms.internal.measurement.NoMqT4kP;
import com.google.android.gms.internal.measurement.Sl9a6Nc;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zznk;
import com.google.android.gms.measurement.internal.zzp;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class A7mylo extends GJMKnq {
    public A7mylo(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
    }

    public static boolean baBvqf(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean dhljW(List list, int i10) {
        if (i10 < (list.size() << 6)) {
            return ((1 << (i10 % 64)) & ((Long) list.get(i10 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static Object egsKh(com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6, String str, Object obj) {
        Object objPXVfQS = pXVfQS(y1YjOjK6, str);
        return objPXVfQS == null ? obj : objPXVfQS;
    }

    public static void fIz14cTt(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static com.google.android.gms.internal.measurement.LNzHhbfh gA0EO(com.google.android.gms.internal.measurement.LNzHhbfh lNzHhbfh, byte[] bArr) {
        com.google.android.gms.internal.measurement.ZNtCTIY zNtCTIYEszJ2B0a = com.google.android.gms.internal.measurement.ZNtCTIY.eszJ2B0a();
        return zNtCTIYEszJ2B0a != null ? lNzHhbfh.fIz14cTt(bArr, zNtCTIYEszJ2B0a) : lNzHhbfh.vY04b(bArr);
    }

    public static void gOqrBax(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    public static boolean htsFy(zzbh zzbhVar, zzp zzpVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzbhVar);
        f5zilcb.VVpVRy.uTIfLNK0(zzpVar);
        return (TextUtils.isEmpty(zzpVar.vo5p9AUA) && TextUtils.isEmpty(zzpVar.ytgMq)) ? false : true;
    }

    public static void jNLC3lHE(StringBuilder sb2, int i10, String str, com.google.android.gms.internal.measurement.TYys0Y tYys0Y) {
        if (tYys0Y == null) {
            return;
        }
        gOqrBax(sb2, i10);
        sb2.append(str);
        sb2.append(" {\n");
        if (tYys0Y.myMyVU()) {
            wZvYQ(sb2, i10, "comparison_type", tYys0Y.jdF33N().name());
        }
        if (tYys0Y.ydGaB1bU()) {
            wZvYQ(sb2, i10, "match_as_float", Boolean.valueOf(tYys0Y.f4bPf()));
        }
        if (tYys0Y.sgXstV()) {
            wZvYQ(sb2, i10, "comparison_value", tYys0Y.z3luKc());
        }
        if (tYys0Y.sVizei()) {
            wZvYQ(sb2, i10, "min_comparison_value", tYys0Y.d3penA());
        }
        if (tYys0Y.aNB31q()) {
            wZvYQ(sb2, i10, "max_comparison_value", tYys0Y.ceTXybVl());
        }
        gOqrBax(sb2, i10);
        sb2.append("}\n");
    }

    public static com.google.android.gms.internal.measurement.Ln4GY jdF33N(com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6, String str) {
        for (com.google.android.gms.internal.measurement.Ln4GY ln4GY : y1YjOjK6.yiLiUsMh()) {
            if (ln4GY.gOqrBax().equals(str)) {
                return ln4GY;
            }
        }
        return null;
    }

    public static void kOOHmYh(StringBuilder sb2, int i10, String str, com.google.android.gms.internal.measurement.TL9Sj tL9Sj) {
        if (tL9Sj == null) {
            return;
        }
        gOqrBax(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (tL9Sj.fk0tr() != 0) {
            gOqrBax(sb2, 4);
            sb2.append("results: ");
            int i11 = 0;
            for (Long l10 : tL9Sj.yiLiUsMh()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i11 = i12;
            }
            sb2.append('\n');
        }
        if (tL9Sj.sgXstV() != 0) {
            gOqrBax(sb2, 4);
            sb2.append("status: ");
            int i13 = 0;
            for (Long l11 : tL9Sj.bzHsCEa()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i13 = i14;
            }
            sb2.append('\n');
        }
        if (tL9Sj.zPJpxWz() != 0) {
            gOqrBax(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i15 = 0;
            for (com.google.android.gms.internal.measurement.GOAYge gOAYge : tL9Sj.hOK23P5()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb2.append(", ");
                }
                sb2.append(gOAYge.f4bPf() ? Integer.valueOf(gOAYge.zPJpxWz()) : null);
                sb2.append(p497q7.SFMiYa.COLON);
                sb2.append(gOAYge.d3penA() ? Long.valueOf(gOAYge.fk0tr()) : null);
                i15 = i16;
            }
            sb2.append("}\n");
        }
        if (tL9Sj.d3penA() != 0) {
            gOqrBax(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i17 = 0;
            for (com.google.android.gms.internal.measurement.Qx6rZux1 qx6rZux1 : tL9Sj.gOqrBax()) {
                int i18 = i17 + 1;
                if (i17 != 0) {
                    sb2.append(", ");
                }
                sb2.append(qx6rZux1.myMyVU() ? Integer.valueOf(qx6rZux1.z3luKc()) : null);
                sb2.append(": [");
                Iterator it2 = qx6rZux1.f4bPf().iterator();
                int i19 = 0;
                while (it2.hasNext()) {
                    long jLongValue = ((Long) it2.next()).longValue();
                    int i20 = i19 + 1;
                    if (i19 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i19 = i20;
                }
                sb2.append("]");
                i17 = i18;
            }
            sb2.append("}\n");
        }
        gOqrBax(sb2, 3);
        sb2.append("}\n");
    }

    public static void m7KrVcu(com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jR, String str, Object obj) {
        List listCeTXybVl = mY3jR.ceTXybVl();
        int i10 = 0;
        while (true) {
            if (i10 >= listCeTXybVl.size()) {
                i10 = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.Ln4GY) listCeTXybVl.get(i10)).gOqrBax())) {
                break;
            } else {
                i10++;
            }
        }
        com.google.android.gms.internal.measurement.Ln4GY.MY3jR mY3jRC1pvtY = com.google.android.gms.internal.measurement.Ln4GY.hOK23P5().c1pvtY(str);
        if (obj instanceof Long) {
            mY3jRC1pvtY.n84TFkA9(((Long) obj).longValue());
        } else if (obj instanceof String) {
            mY3jRC1pvtY.mK94T((String) obj);
        } else if (obj instanceof Double) {
            mY3jRC1pvtY.oyaOvpOs(((Double) obj).doubleValue());
        }
        if (i10 >= 0) {
            mY3jR.n84TFkA9(i10, mY3jRC1pvtY);
        } else {
            mY3jR.c1pvtY(mY3jRC1pvtY);
        }
    }

    public static Bundle mK94T(List list) {
        Bundle bundle = new Bundle();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.android.gms.internal.measurement.Ln4GY ln4GY = (com.google.android.gms.internal.measurement.Ln4GY) it2.next();
            String strGOqrBax = ln4GY.gOqrBax();
            if (ln4GY.kOOHmYh()) {
                bundle.putDouble(strGOqrBax, ln4GY.jdF33N());
            } else if (ln4GY.wZvYQ()) {
                bundle.putFloat(strGOqrBax, ln4GY.myMyVU());
            } else if (ln4GY.htsFy()) {
                bundle.putString(strGOqrBax, ln4GY.bzHsCEa());
            } else if (ln4GY.akPTh9t()) {
                bundle.putLong(strGOqrBax, ln4GY.m7KrVcu());
            }
        }
        return bundle;
    }

    public static String myMyVU(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    public static Bundle[] oFBLnx7(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.android.gms.internal.measurement.Ln4GY ln4GY = (com.google.android.gms.internal.measurement.Ln4GY) it2.next();
            if (ln4GY != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.Ln4GY ln4GY2 : ln4GY.jNLC3lHE()) {
                    if (ln4GY2.htsFy()) {
                        bundle.putString(ln4GY2.gOqrBax(), ln4GY2.bzHsCEa());
                    } else if (ln4GY2.akPTh9t()) {
                        bundle.putLong(ln4GY2.gOqrBax(), ln4GY2.m7KrVcu());
                    } else if (ln4GY2.kOOHmYh()) {
                        bundle.putDouble(ln4GY2.gOqrBax(), ln4GY2.jdF33N());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static Object pXVfQS(com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6, String str) {
        com.google.android.gms.internal.measurement.Ln4GY ln4GYJdF33N = jdF33N(y1YjOjK6, str);
        if (ln4GYJdF33N == null) {
            return null;
        }
        if (ln4GYJdF33N.htsFy()) {
            return ln4GYJdF33N.bzHsCEa();
        }
        if (ln4GYJdF33N.akPTh9t()) {
            return Long.valueOf(ln4GYJdF33N.m7KrVcu());
        }
        if (ln4GYJdF33N.kOOHmYh()) {
            return Double.valueOf(ln4GYJdF33N.jdF33N());
        }
        if (ln4GYJdF33N.aNB31q() > 0) {
            return oFBLnx7(ln4GYJdF33N.jNLC3lHE());
        }
        return null;
    }

    public static int sMxPLer(com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR, String str) {
        if (mY3jR == null) {
            return -1;
        }
        for (int i10 = 0; i10 < mY3jR.akPTh9t(); i10++) {
            if (str.equals(mY3jR.cSo0B(i10).hOK23P5())) {
                return i10;
            }
        }
        return -1;
    }

    public static void sVizei(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                fIz14cTt(builder, str3, string, set);
            }
        }
    }

    public static List sgXstV(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 << 6) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static void wZvYQ(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        gOqrBax(sb2, i10 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public final Map aNB31q(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z11 = obj instanceof Parcelable[];
            if (z11 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    if (z11) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(aNB31q((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(aNB31q((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(aNB31q((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final void akPTh9t(StringBuilder sb2, int i10, List list) {
        if (list == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.android.gms.internal.measurement.Ln4GY ln4GY = (com.google.android.gms.internal.measurement.Ln4GY) it2.next();
            if (ln4GY != null) {
                gOqrBax(sb2, i11);
                sb2.append("param {\n");
                wZvYQ(sb2, i11, "name", ln4GY.oqgjooY() ? ivfTYNl().osx7Pl0E(ln4GY.gOqrBax()) : null);
                wZvYQ(sb2, i11, "string_value", ln4GY.htsFy() ? ln4GY.bzHsCEa() : null);
                wZvYQ(sb2, i11, "int_value", ln4GY.akPTh9t() ? Long.valueOf(ln4GY.m7KrVcu()) : null);
                wZvYQ(sb2, i11, "double_value", ln4GY.kOOHmYh() ? Double.valueOf(ln4GY.jdF33N()) : null);
                if (ln4GY.aNB31q() > 0) {
                    akPTh9t(sb2, i11, ln4GY.jNLC3lHE());
                }
                gOqrBax(sb2, i11);
                sb2.append("}\n");
            }
        }
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        return false;
    }

    public final void bzHsCEa(StringBuilder sb2, int i10, com.google.android.gms.internal.measurement.ZwLPSrZ zwLPSrZ) {
        if (zwLPSrZ == null) {
            return;
        }
        gOqrBax(sb2, i10);
        sb2.append("filter {\n");
        if (zwLPSrZ.myMyVU()) {
            wZvYQ(sb2, i10, "complement", Boolean.valueOf(zwLPSrZ.f4bPf()));
        }
        if (zwLPSrZ.ydGaB1bU()) {
            wZvYQ(sb2, i10, "param_name", ivfTYNl().osx7Pl0E(zwLPSrZ.d3penA()));
        }
        if (zwLPSrZ.aNB31q()) {
            int i11 = i10 + 1;
            com.google.android.gms.internal.measurement.LoLNhIF loLNhIFCeTXybVl = zwLPSrZ.ceTXybVl();
            if (loLNhIFCeTXybVl != null) {
                gOqrBax(sb2, i11);
                sb2.append("string_filter");
                sb2.append(" {\n");
                if (loLNhIFCeTXybVl.sgXstV()) {
                    wZvYQ(sb2, i11, "match_type", loLNhIFCeTXybVl.jdF33N().name());
                }
                if (loLNhIFCeTXybVl.myMyVU()) {
                    wZvYQ(sb2, i11, "expression", loLNhIFCeTXybVl.z3luKc());
                }
                if (loLNhIFCeTXybVl.f4bPf()) {
                    wZvYQ(sb2, i11, "case_sensitive", Boolean.valueOf(loLNhIFCeTXybVl.d3penA()));
                }
                if (loLNhIFCeTXybVl.zPJpxWz() > 0) {
                    gOqrBax(sb2, i10 + 2);
                    sb2.append("expression_list {\n");
                    for (String str : loLNhIFCeTXybVl.ceTXybVl()) {
                        gOqrBax(sb2, i10 + 3);
                        sb2.append(str);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                gOqrBax(sb2, i11);
                sb2.append("}\n");
            }
        }
        if (zwLPSrZ.sgXstV()) {
            jNLC3lHE(sb2, i10 + 1, "number_filter", zwLPSrZ.z3luKc());
        }
        gOqrBax(sb2, i10);
        sb2.append("}\n");
    }

    public final long c1pvtY(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return eImdmIyv(str.getBytes(Charset.forName("UTF-8")));
    }

    public final String ceTXybVl(com.google.android.gms.internal.measurement.XHtY1tQ xHtY1tQ) {
        if (xHtY1tQ == null) {
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nevent_filter {\n");
        if (xHtY1tQ.rrOpSI()) {
            wZvYQ(sb2, 0, "filter_id", Integer.valueOf(xHtY1tQ.z3luKc()));
        }
        wZvYQ(sb2, 0, p497q7.SFMiYa.KEY_EVENT_NAME, ivfTYNl().eLbhX59K(xHtY1tQ.myMyVU()));
        String strMyMyVU = myMyVU(xHtY1tQ.ydGaB1bU(), xHtY1tQ.aNB31q(), xHtY1tQ.sVizei());
        if (!strMyMyVU.isEmpty()) {
            wZvYQ(sb2, 0, "filter_type", strMyMyVU);
        }
        if (xHtY1tQ.m7KrVcu()) {
            jNLC3lHE(sb2, 1, "event_count_filter", xHtY1tQ.f4bPf());
        }
        if (xHtY1tQ.zPJpxWz() > 0) {
            sb2.append("  filters {\n");
            Iterator it2 = xHtY1tQ.sgXstV().iterator();
            while (it2.hasNext()) {
                bzHsCEa(sb2, 2, (com.google.android.gms.internal.measurement.ZwLPSrZ) it2.next());
            }
        }
        gOqrBax(sb2, 1);
        sb2.append("}\n}\n");
        return sb2.toString();
    }

    public final List cn2fu() {
        Map mapIvfTYNl = Qq2TyU2J.ivfTYNl(this.aXYSYCVY.zza());
        if (mapIvfTYNl == null || mapIvfTYNl.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Integer) Qq2TyU2J.rrOpSI.eszJ2B0a(null)).intValue();
        for (Map.Entry entry : mapIvfTYNl.entrySet()) {
            if (((String) entry.getKey()).startsWith("measurement.id.")) {
                try {
                    int i10 = Integer.parseInt((String) entry.getValue());
                    if (i10 != 0) {
                        arrayList.add(Integer.valueOf(i10));
                        if (arrayList.size() >= iIntValue) {
                            dUI84().d3penA().aXYSYCVY("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e10) {
                    dUI84().d3penA().aXYSYCVY("Experiment ID NumberFormatException", e10);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final String d3penA(com.google.android.gms.internal.measurement.EmRtIy emRtIy) {
        if (emRtIy == null) {
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (emRtIy.sgXstV()) {
            wZvYQ(sb2, 0, "filter_id", Integer.valueOf(emRtIy.zPJpxWz()));
        }
        wZvYQ(sb2, 0, "property_name", ivfTYNl().dUI84(emRtIy.ceTXybVl()));
        String strMyMyVU = myMyVU(emRtIy.d3penA(), emRtIy.f4bPf(), emRtIy.myMyVU());
        if (!strMyMyVU.isEmpty()) {
            wZvYQ(sb2, 0, "filter_type", strMyMyVU);
        }
        bzHsCEa(sb2, 1, emRtIy.gA0EO());
        sb2.append("}\n");
        return sb2.toString();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final long eImdmIyv(byte[] bArr) {
        f5zilcb.VVpVRy.uTIfLNK0(bArr);
        oZ7qYn().q1ORKN();
        MessageDigest messageDigestHFmLjv = UmEcNy.hFmLjv();
        if (messageDigestHFmLjv != null) {
            return UmEcNy.mK94T(messageDigestHFmLjv.digest(bArr));
        }
        dUI84().gA0EO().eszJ2B0a("Failed to get MD5");
        return 0L;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final Bundle eTQUrp(Map map, boolean z10) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z10) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    arrayList2.add(eTQUrp((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public final String f4bPf(com.google.android.gms.internal.measurement.WNxFDvX wNxFDvX) {
        com.google.android.gms.internal.measurement.Ic4QO ic4QOZqwV0;
        if (wNxFDvX == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.cNOKsX) && wNxFDvX.zPJpxWz() > 0) {
            oZ7qYn();
            if (UmEcNy.gGesuy64(wNxFDvX.gA0EO(0).mnnFu())) {
                if (wNxFDvX.rrOpSI()) {
                    wZvYQ(sb2, 0, "upload_subdomain", wNxFDvX.aNB31q());
                }
                if (wNxFDvX.m7KrVcu()) {
                    wZvYQ(sb2, 0, "sgtm_join_id", wNxFDvX.ydGaB1bU());
                }
            }
        }
        for (com.google.android.gms.internal.measurement.MF0hzK mF0hzK : wNxFDvX.sVizei()) {
            if (mF0hzK != null) {
                gOqrBax(sb2, 1);
                sb2.append("bundle {\n");
                if (mF0hzK.xAepMXB()) {
                    wZvYQ(sb2, 1, "protocol_version", Integer.valueOf(mF0hzK.tLvuDX9()));
                }
                if (LuK8f.eszJ2B0a() && eLbhX59K().fk0tr(mF0hzK.mnnFu(), Qq2TyU2J.pIeOLUO0) && mF0hzK.hFmLjv()) {
                    wZvYQ(sb2, 1, "session_stitching_token", mF0hzK.oFBLnx7());
                }
                wZvYQ(sb2, 1, PayUtility.PLATFORM, mF0hzK.baBvqf());
                if (mF0hzK.bJd1xA()) {
                    wZvYQ(sb2, 1, "gmp_version", Long.valueOf(mF0hzK.aaT6EaG()));
                }
                if (mF0hzK.pjLCAo()) {
                    wZvYQ(sb2, 1, "uploading_gmp_version", Long.valueOf(mF0hzK.uGNMI()));
                }
                if (mF0hzK.o2Yc6s8()) {
                    wZvYQ(sb2, 1, "dynamite_version", Long.valueOf(mF0hzK.lAA5v0F()));
                }
                if (mF0hzK.nZaGFW()) {
                    wZvYQ(sb2, 1, "config_version", Long.valueOf(mF0hzK.t6NhO2()));
                }
                wZvYQ(sb2, 1, "gmp_app_id", mF0hzK.htsFy());
                wZvYQ(sb2, 1, "admob_app_id", mF0hzK.ahxwvx7());
                wZvYQ(sb2, 1, "app_id", mF0hzK.mnnFu());
                wZvYQ(sb2, 1, p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, mF0hzK.gOqrBax());
                if (mF0hzK.pGHyP()) {
                    wZvYQ(sb2, 1, "app_version_major", Integer.valueOf(mF0hzK.ax4dV()));
                }
                wZvYQ(sb2, 1, "firebase_instance_id", mF0hzK.oqgjooY());
                if (mF0hzK.r5PETn()) {
                    wZvYQ(sb2, 1, "dev_cert_hash", Long.valueOf(mF0hzK.kHUok5hr()));
                }
                wZvYQ(sb2, 1, "app_store", mF0hzK.yiLiUsMh());
                if (mF0hzK.k85yoboL()) {
                    wZvYQ(sb2, 1, "upload_timestamp_millis", Long.valueOf(mF0hzK.kwniG()));
                }
                if (mF0hzK.elpzZmY()) {
                    wZvYQ(sb2, 1, "start_timestamp_millis", Long.valueOf(mF0hzK.rJZoEBN()));
                }
                if (mF0hzK.cSo0B()) {
                    wZvYQ(sb2, 1, "end_timestamp_millis", Long.valueOf(mF0hzK.rOicYIrx()));
                }
                if (mF0hzK.h50zL1N()) {
                    wZvYQ(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(mF0hzK.lJEvO()));
                }
                if (mF0hzK.pwNLHN6()) {
                    wZvYQ(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(mF0hzK.hOufK()));
                }
                wZvYQ(sb2, 1, "app_instance_id", mF0hzK.hOK23P5());
                wZvYQ(sb2, 1, "resettable_device_id", mF0hzK.zlPyDfl());
                wZvYQ(sb2, 1, "ds_id", mF0hzK.akPTh9t());
                if (mF0hzK.rD35B()) {
                    wZvYQ(sb2, 1, "limited_ad_tracking", Boolean.valueOf(mF0hzK.yRhi0ouT()));
                }
                wZvYQ(sb2, 1, "os_version", mF0hzK.pXVfQS());
                wZvYQ(sb2, 1, "device_model", mF0hzK.wZvYQ());
                wZvYQ(sb2, 1, "user_default_language", mF0hzK.gbFHS2());
                if (mF0hzK.jQ1un5PA()) {
                    wZvYQ(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(mF0hzK.wsnPLH()));
                }
                if (mF0hzK.pv6OM()) {
                    wZvYQ(sb2, 1, "bundle_sequential_index", Integer.valueOf(mF0hzK.ixFdeR()));
                }
                if (Sl9a6Nc.eszJ2B0a()) {
                    oZ7qYn();
                    if (UmEcNy.gGesuy64(mF0hzK.mnnFu()) && eLbhX59K().jAM6dcNA(Qq2TyU2J.cNOKsX) && mF0hzK.jwHWK()) {
                        wZvYQ(sb2, 1, "delivery_index", Integer.valueOf(mF0hzK.xtDvlagA()));
                    }
                }
                if (mF0hzK.sxIF4R1()) {
                    wZvYQ(sb2, 1, "service_upload", Boolean.valueOf(mF0hzK.iQPti()));
                }
                wZvYQ(sb2, 1, "health_monitor", mF0hzK.dhljW());
                if (mF0hzK.tV9jQB5()) {
                    wZvYQ(sb2, 1, "retry_counter", Integer.valueOf(mF0hzK.hykDcAq()));
                }
                if (mF0hzK.oG3PNj()) {
                    wZvYQ(sb2, 1, "consent_signals", mF0hzK.jNLC3lHE());
                }
                if (mF0hzK.oZuW0()) {
                    wZvYQ(sb2, 1, "is_dma_region", Boolean.valueOf(mF0hzK.ajI4U()));
                }
                if (mF0hzK.gGesuy64()) {
                    wZvYQ(sb2, 1, "core_platform_services", mF0hzK.kOOHmYh());
                }
                if (mF0hzK.rE2D9ww()) {
                    wZvYQ(sb2, 1, "consent_diagnostics", mF0hzK.bzHsCEa());
                }
                if (mF0hzK.rxiMtKDl()) {
                    wZvYQ(sb2, 1, "target_os_version", Long.valueOf(mF0hzK.kYt7w()));
                }
                if (LIN30P.eszJ2B0a() && eLbhX59K().fk0tr(mF0hzK.mnnFu(), Qq2TyU2J.r5PETn)) {
                    wZvYQ(sb2, 1, "ad_services_version", Integer.valueOf(mF0hzK.zPJpxWz()));
                    if (mF0hzK.zgyCN88q() && (ic4QOZqwV0 = mF0hzK.zqwV0()) != null) {
                        gOqrBax(sb2, 2);
                        sb2.append("attribution_eligibility_status {\n");
                        wZvYQ(sb2, 2, "eligible", Boolean.valueOf(ic4QOZqwV0.sVizei()));
                        wZvYQ(sb2, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(ic4QOZqwV0.hOK23P5()));
                        wZvYQ(sb2, 2, "pre_r", Boolean.valueOf(ic4QOZqwV0.yiLiUsMh()));
                        wZvYQ(sb2, 2, "r_extensions_too_old", Boolean.valueOf(ic4QOZqwV0.gOqrBax()));
                        wZvYQ(sb2, 2, "adservices_extension_too_old", Boolean.valueOf(ic4QOZqwV0.ydGaB1bU()));
                        wZvYQ(sb2, 2, "ad_storage_not_allowed", Boolean.valueOf(ic4QOZqwV0.myMyVU()));
                        wZvYQ(sb2, 2, "measurement_manager_disabled", Boolean.valueOf(ic4QOZqwV0.rrOpSI()));
                        gOqrBax(sb2, 2);
                        sb2.append("}\n");
                    }
                }
                if (DGVjZrdA.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.elpzZmY) && mF0hzK.rCZ0V()) {
                    com.google.android.gms.internal.measurement.Kzoay5 kzoay5O8XBpFs = mF0hzK.o8XBpFs();
                    gOqrBax(sb2, 2);
                    sb2.append("ad_campaign_info {\n");
                    if (kzoay5O8XBpFs.zlPyDfl()) {
                        wZvYQ(sb2, 2, "deep_link_gclid", kzoay5O8XBpFs.akPTh9t());
                    }
                    if (kzoay5O8XBpFs.baBvqf()) {
                        wZvYQ(sb2, 2, "deep_link_gbraid", kzoay5O8XBpFs.wZvYQ());
                    }
                    if (kzoay5O8XBpFs.pXVfQS()) {
                        wZvYQ(sb2, 2, "deep_link_gad_source", kzoay5O8XBpFs.bzHsCEa());
                    }
                    if (kzoay5O8XBpFs.oFBLnx7()) {
                        wZvYQ(sb2, 2, "deep_link_session_millis", Long.valueOf(kzoay5O8XBpFs.jdF33N()));
                    }
                    if (kzoay5O8XBpFs.qCP0O()) {
                        wZvYQ(sb2, 2, "market_referrer_gclid", kzoay5O8XBpFs.dhljW());
                    }
                    if (kzoay5O8XBpFs.cn2fu()) {
                        wZvYQ(sb2, 2, "market_referrer_gbraid", kzoay5O8XBpFs.htsFy());
                    }
                    if (kzoay5O8XBpFs.supclA()) {
                        wZvYQ(sb2, 2, "market_referrer_gad_source", kzoay5O8XBpFs.oqgjooY());
                    }
                    if (kzoay5O8XBpFs.gbFHS2()) {
                        wZvYQ(sb2, 2, "market_referrer_click_millis", Long.valueOf(kzoay5O8XBpFs.ceTXybVl()));
                    }
                    gOqrBax(sb2, 2);
                    sb2.append("}\n");
                }
                List<com.google.android.gms.internal.measurement.C5n1dZn> listQCP0O = mF0hzK.qCP0O();
                if (listQCP0O != null) {
                    for (com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn : listQCP0O) {
                        if (c5n1dZn != null) {
                            gOqrBax(sb2, 2);
                            sb2.append("user_property {\n");
                            wZvYQ(sb2, 2, "set_timestamp_millis", c5n1dZn.kOOHmYh() ? Long.valueOf(c5n1dZn.sVizei()) : null);
                            wZvYQ(sb2, 2, "name", ivfTYNl().dUI84(c5n1dZn.hOK23P5()));
                            wZvYQ(sb2, 2, "string_value", c5n1dZn.yiLiUsMh());
                            wZvYQ(sb2, 2, "int_value", c5n1dZn.jNLC3lHE() ? Long.valueOf(c5n1dZn.ydGaB1bU()) : null);
                            wZvYQ(sb2, 2, "double_value", c5n1dZn.gOqrBax() ? Double.valueOf(c5n1dZn.jdF33N()) : null);
                            gOqrBax(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.JWMyM> listSupclA = mF0hzK.supclA();
                mF0hzK.mnnFu();
                if (listSupclA != null) {
                    for (com.google.android.gms.internal.measurement.JWMyM jWMyM : listSupclA) {
                        if (jWMyM != null) {
                            gOqrBax(sb2, 2);
                            sb2.append("audience_membership {\n");
                            if (jWMyM.ydGaB1bU()) {
                                wZvYQ(sb2, 2, "audience_id", Integer.valueOf(jWMyM.zPJpxWz()));
                            }
                            if (jWMyM.aNB31q()) {
                                wZvYQ(sb2, 2, "new_audience", Boolean.valueOf(jWMyM.sgXstV()));
                            }
                            kOOHmYh(sb2, 2, "current_data", jWMyM.f4bPf());
                            if (jWMyM.sVizei()) {
                                kOOHmYh(sb2, 2, "previous_data", jWMyM.myMyVU());
                            }
                            gOqrBax(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.Y1YjOjK6> listCn2fu = mF0hzK.cn2fu();
                if (listCn2fu != null) {
                    for (com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6 : listCn2fu) {
                        if (y1YjOjK6 != null) {
                            gOqrBax(sb2, 2);
                            sb2.append("event {\n");
                            wZvYQ(sb2, 2, "name", ivfTYNl().eLbhX59K(y1YjOjK6.hOK23P5()));
                            if (y1YjOjK6.jNLC3lHE()) {
                                wZvYQ(sb2, 2, "timestamp_millis", Long.valueOf(y1YjOjK6.sVizei()));
                            }
                            if (y1YjOjK6.bzHsCEa()) {
                                wZvYQ(sb2, 2, "previous_timestamp_millis", Long.valueOf(y1YjOjK6.aNB31q()));
                            }
                            if (y1YjOjK6.gOqrBax()) {
                                wZvYQ(sb2, 2, "count", Integer.valueOf(y1YjOjK6.zPJpxWz()));
                            }
                            if (y1YjOjK6.sgXstV() != 0) {
                                akPTh9t(sb2, 2, y1YjOjK6.yiLiUsMh());
                            }
                            gOqrBax(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                gOqrBax(sb2, 1);
                sb2.append("}\n");
            }
        }
        sb2.append("} // End-of-batch\n");
        return sb2.toString();
    }

    public final zzbh fk0tr(com.google.android.gms.internal.measurement.N1vNRFSd n1vNRFSd) {
        Object obj;
        Bundle bundleETQUrp = eTQUrp(n1vNRFSd.dUI84(), true);
        String string = (!bundleETQUrp.containsKey("_o") || (obj = bundleETQUrp.get("_o")) == null) ? CJRConstants.APP : obj.toString();
        String strAXYSYCVY = GYgUjW6.aXYSYCVY(n1vNRFSd.ivfTYNl());
        if (strAXYSYCVY == null) {
            strAXYSYCVY = n1vNRFSd.ivfTYNl();
        }
        return new zzbh(strAXYSYCVY, new zzbc(bundleETQUrp), string, n1vNRFSd.eszJ2B0a());
    }

    public final boolean gbFHS2(String str) {
        if (NoMqT4kP.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.jQ1un5PA)) {
            return false;
        }
        f5zilcb.VVpVRy.uTIfLNK0(str);
        WNxFDvX wNxFDvXO2Yc6s8 = yxejkub().o2Yc6s8(str);
        return wNxFDvXO2Yc6s8 != null && zDWsfFRp().sMxPLer() && wNxFDvXO2Yc6s8.mK94T() && mTWLV().yiLiUsMh(str);
    }

    public final void hOK23P5(com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR) {
        dUI84().ceTXybVl().eszJ2B0a("Checking account type status for ad personalization signals");
        if (gbFHS2(mY3jR.wzitIAJ8())) {
            dUI84().jdF33N().eszJ2B0a("Turning off ad personalization due to account type");
            com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn = (com.google.android.gms.internal.measurement.C5n1dZn) ((com.google.android.gms.internal.measurement.XxnYoM8) com.google.android.gms.internal.measurement.C5n1dZn.m7KrVcu().bsO5Vo("_npa").c1pvtY(zDWsfFRp().rtsRj()).n84TFkA9(1L).uYRSwDm());
            for (int i10 = 0; i10 < mY3jR.akPTh9t(); i10++) {
                if ("_npa".equals(mY3jR.cSo0B(i10).hOK23P5())) {
                    mY3jR.sMxPLer(i10, c5n1dZn);
                    HicDZW hicDZWEszJ2B0a = HicDZW.eszJ2B0a(mY3jR.bYzRfh());
                    hicDZWEszJ2B0a.zDWsfFRp(MoZI6DVe.MY3jR.AD_PERSONALIZATION, Lx1jI.CHILD_ACCOUNT);
                    mY3jR.iQPti(hicDZWEszJ2B0a.toString());
                }
            }
            mY3jR.jdF33N(c5n1dZn);
            HicDZW hicDZWEszJ2B0a2 = HicDZW.eszJ2B0a(mY3jR.bYzRfh());
            hicDZWEszJ2B0a2.zDWsfFRp(MoZI6DVe.MY3jR.AD_PERSONALIZATION, Lx1jI.CHILD_ACCOUNT);
            mY3jR.iQPti(hicDZWEszJ2B0a2.toString());
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ EAJDrZif jAM6dcNA() {
        return super.jAM6dcNA();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BUkEd mTWLV() {
        return super.mTWLV();
    }

    public final Parcelable nyeBEo(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (yp21t1.MY3jR.C2365MY3jR unused) {
            dUI84().gA0EO().eszJ2B0a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    public final boolean oqgjooY(long j10, long j11) {
        return j10 == 0 || j11 <= 0 || Math.abs(zzb().currentTimeMillis() - j10) > j11;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BCEZ1ax rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final void rrOpSI(com.google.android.gms.internal.measurement.Ln4GY.MY3jR mY3jR, Object obj) {
        f5zilcb.VVpVRy.uTIfLNK0(obj);
        mY3jR.wtGiK9b().eTQUrp().eImdmIyv().nyeBEo();
        if (obj instanceof String) {
            mY3jR.mK94T((String) obj);
            return;
        }
        if (obj instanceof Long) {
            mY3jR.n84TFkA9(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            mY3jR.oyaOvpOs(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            dUI84().gA0EO().aXYSYCVY("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.Ln4GY.MY3jR mY3jRHOK23P5 = com.google.android.gms.internal.measurement.Ln4GY.hOK23P5();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.Ln4GY.MY3jR mY3jRC1pvtY = com.google.android.gms.internal.measurement.Ln4GY.hOK23P5().c1pvtY(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        mY3jRC1pvtY.n84TFkA9(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        mY3jRC1pvtY.mK94T((String) obj2);
                    } else if (obj2 instanceof Double) {
                        mY3jRC1pvtY.oyaOvpOs(((Double) obj2).doubleValue());
                    }
                    mY3jRHOK23P5.bsO5Vo(mY3jRC1pvtY);
                }
                if (mY3jRHOK23P5.rtsRj() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.Ln4GY) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jRHOK23P5.uYRSwDm()));
                }
            }
        }
        mY3jR.sMxPLer(arrayList);
    }

    public final byte[] supclA(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
            while (true) {
                int i10 = gZIPInputStream.read(bArr2);
                if (i10 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i10);
            }
        } catch (IOException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to ungzip content", e10);
            throw e10;
        }
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ A7mylo uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ ZM7caB uYRSwDm() {
        return super.uYRSwDm();
    }

    public final com.google.android.gms.internal.measurement.Y1YjOjK6 wtGiK9b(IMpOqqn iMpOqqn) {
        com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jRSMxPLer = com.google.android.gms.internal.measurement.Y1YjOjK6.m7KrVcu().sMxPLer(iMpOqqn.ivfTYNl);
        for (String str : iMpOqqn.osx7Pl0E) {
            com.google.android.gms.internal.measurement.Ln4GY.MY3jR mY3jRC1pvtY = com.google.android.gms.internal.measurement.Ln4GY.hOK23P5().c1pvtY(str);
            Object objZlPyDfl = iMpOqqn.osx7Pl0E.zlPyDfl(str);
            f5zilcb.VVpVRy.uTIfLNK0(objZlPyDfl);
            rrOpSI(mY3jRC1pvtY, objZlPyDfl);
            mY3jRSMxPLer.c1pvtY(mY3jRC1pvtY);
        }
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.pe41HzYS) && !TextUtils.isEmpty(iMpOqqn.eLbhX59K) && iMpOqqn.osx7Pl0E.zlPyDfl("_o") == null) {
            mY3jRSMxPLer.eImdmIyv((com.google.android.gms.internal.measurement.Ln4GY) ((com.google.android.gms.internal.measurement.XxnYoM8) com.google.android.gms.internal.measurement.Ln4GY.hOK23P5().c1pvtY("_o").mK94T(iMpOqqn.eLbhX59K).uYRSwDm()));
        }
        return (com.google.android.gms.internal.measurement.Y1YjOjK6) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jRSMxPLer.uYRSwDm());
    }

    public final List ydGaB1bU(List list, List list2) {
        int i10;
        ArrayList arrayList = new ArrayList(list);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            if (num.intValue() < 0) {
                dUI84().d3penA().aXYSYCVY("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    dUI84().d3penA().eLbhX59K("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    public final void yiLiUsMh(com.google.android.gms.internal.measurement.C5n1dZn.MY3jR mY3jR, Object obj) {
        f5zilcb.VVpVRy.uTIfLNK0(obj);
        mY3jR.mK94T().sMxPLer().rtsRj();
        if (obj instanceof String) {
            mY3jR.eImdmIyv((String) obj);
            return;
        }
        if (obj instanceof Long) {
            mY3jR.n84TFkA9(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            mY3jR.oyaOvpOs(((Double) obj).doubleValue());
        } else {
            dUI84().gA0EO().aXYSYCVY("Ignoring invalid (type) user attribute value", obj);
        }
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ Bv3FS yxejkub() {
        return super.yxejkub();
    }

    public final zznk z3luKc(String str, com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR, com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jR2, String str2) {
        int iIndexOf;
        if (!LIN30P.eszJ2B0a() || !eLbhX59K().fk0tr(str, Qq2TyU2J.r5PETn)) {
            return null;
        }
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        String[] strArrSplit = eLbhX59K().jdF33N(str, Qq2TyU2J.oFBLnx7).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        EAJDrZif eAJDrZifJAM6dcNA = jAM6dcNA();
        String strFIz14cTt = eAJDrZifJAM6dcNA.mTWLV().fIz14cTt(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(eAJDrZifJAM6dcNA.eLbhX59K().jdF33N(str, Qq2TyU2J.akPTh9t));
        if (TextUtils.isEmpty(strFIz14cTt)) {
            builder.authority(eAJDrZifJAM6dcNA.eLbhX59K().jdF33N(str, Qq2TyU2J.oqgjooY));
        } else {
            builder.authority(strFIz14cTt + "." + eAJDrZifJAM6dcNA.eLbhX59K().jdF33N(str, Qq2TyU2J.oqgjooY));
        }
        builder.path(eAJDrZifJAM6dcNA.eLbhX59K().jdF33N(str, Qq2TyU2J.htsFy));
        fIz14cTt(builder, "gmp_app_id", mY3jR.e0iijGfH(), setUnmodifiableSet);
        fIz14cTt(builder, "gmp_version", "102001", setUnmodifiableSet);
        String strG6RGH0 = mY3jR.g6RGH0();
        GU39Hcg gU39HcgELbhX59K = eLbhX59K();
        TeLT1 teLT1 = Qq2TyU2J.cSo0B;
        if (gU39HcgELbhX59K.fk0tr(str, teLT1) && mTWLV().wZvYQ(str)) {
            strG6RGH0 = "";
        }
        fIz14cTt(builder, "app_instance_id", strG6RGH0, setUnmodifiableSet);
        fIz14cTt(builder, "rdid", mY3jR.xtDvlagA(), setUnmodifiableSet);
        fIz14cTt(builder, "bundle_id", mY3jR.wzitIAJ8(), setUnmodifiableSet);
        String strZ3luKc = mY3jR2.z3luKc();
        String strEszJ2B0a = GYgUjW6.eszJ2B0a(strZ3luKc);
        if (!TextUtils.isEmpty(strEszJ2B0a)) {
            strZ3luKc = strEszJ2B0a;
        }
        fIz14cTt(builder, "app_event_name", strZ3luKc, setUnmodifiableSet);
        fIz14cTt(builder, p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, String.valueOf(mY3jR.ydGaB1bU()), setUnmodifiableSet);
        String strFJF5ikJ = mY3jR.fJF5ikJ();
        if (eLbhX59K().fk0tr(str, teLT1) && mTWLV().dhljW(str) && !TextUtils.isEmpty(strFJF5ikJ) && (iIndexOf = strFJF5ikJ.indexOf(".")) != -1) {
            strFJF5ikJ = strFJF5ikJ.substring(0, iIndexOf);
        }
        fIz14cTt(builder, "os_version", strFJF5ikJ, setUnmodifiableSet);
        fIz14cTt(builder, "timestamp", String.valueOf(mY3jR2.gA0EO()), setUnmodifiableSet);
        if (mY3jR.myMyVU()) {
            fIz14cTt(builder, SDKConstants.LATITUDE, "1", setUnmodifiableSet);
        }
        fIz14cTt(builder, "privacy_sandbox_version", String.valueOf(mY3jR.rtsRj()), setUnmodifiableSet);
        fIz14cTt(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        fIz14cTt(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        fIz14cTt(builder, "request_uuid", str2, setUnmodifiableSet);
        List<com.google.android.gms.internal.measurement.Ln4GY> listCeTXybVl = mY3jR2.ceTXybVl();
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.Ln4GY ln4GY : listCeTXybVl) {
            String strGOqrBax = ln4GY.gOqrBax();
            if (ln4GY.kOOHmYh()) {
                bundle.putString(strGOqrBax, String.valueOf(ln4GY.jdF33N()));
            } else if (ln4GY.wZvYQ()) {
                bundle.putString(strGOqrBax, String.valueOf(ln4GY.myMyVU()));
            } else if (ln4GY.htsFy()) {
                bundle.putString(strGOqrBax, ln4GY.bzHsCEa());
            } else if (ln4GY.akPTh9t()) {
                bundle.putString(strGOqrBax, String.valueOf(ln4GY.m7KrVcu()));
            }
        }
        sVizei(builder, eLbhX59K().jdF33N(str, Qq2TyU2J.zlPyDfl).split("\\|"), bundle, setUnmodifiableSet);
        List<com.google.android.gms.internal.measurement.C5n1dZn> listD3penA = mY3jR.d3penA();
        Bundle bundle2 = new Bundle();
        for (com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn : listD3penA) {
            String strHOK23P5 = c5n1dZn.hOK23P5();
            if (c5n1dZn.gOqrBax()) {
                bundle2.putString(strHOK23P5, String.valueOf(c5n1dZn.jdF33N()));
            } else if (c5n1dZn.bzHsCEa()) {
                bundle2.putString(strHOK23P5, String.valueOf(c5n1dZn.d3penA()));
            } else if (c5n1dZn.wZvYQ()) {
                bundle2.putString(strHOK23P5, c5n1dZn.yiLiUsMh());
            } else if (c5n1dZn.jNLC3lHE()) {
                bundle2.putString(strHOK23P5, String.valueOf(c5n1dZn.ydGaB1bU()));
            }
        }
        sVizei(builder, eLbhX59K().jdF33N(str, Qq2TyU2J.baBvqf).split("\\|"), bundle2, setUnmodifiableSet);
        fIz14cTt(builder, "dma", mY3jR.f4bPf() ? "1" : "0", setUnmodifiableSet);
        if (!mY3jR.fDw2PHn().isEmpty()) {
            fIz14cTt(builder, "dma_cps", mY3jR.fDw2PHn(), setUnmodifiableSet);
        }
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.oZuW0) && mY3jR.sgXstV()) {
            com.google.android.gms.internal.measurement.Kzoay5 kzoay5RCZ0V = mY3jR.rCZ0V();
            if (!kzoay5RCZ0V.akPTh9t().isEmpty()) {
                fIz14cTt(builder, "dl_gclid", kzoay5RCZ0V.akPTh9t(), setUnmodifiableSet);
            }
            if (!kzoay5RCZ0V.wZvYQ().isEmpty()) {
                fIz14cTt(builder, "dl_gbraid", kzoay5RCZ0V.wZvYQ(), setUnmodifiableSet);
            }
            if (!kzoay5RCZ0V.bzHsCEa().isEmpty()) {
                fIz14cTt(builder, "dl_gs", kzoay5RCZ0V.bzHsCEa(), setUnmodifiableSet);
            }
            if (kzoay5RCZ0V.jdF33N() > 0) {
                fIz14cTt(builder, "dl_ss_ts", String.valueOf(kzoay5RCZ0V.jdF33N()), setUnmodifiableSet);
            }
            if (!kzoay5RCZ0V.dhljW().isEmpty()) {
                fIz14cTt(builder, "mr_gclid", kzoay5RCZ0V.dhljW(), setUnmodifiableSet);
            }
            if (!kzoay5RCZ0V.htsFy().isEmpty()) {
                fIz14cTt(builder, "mr_gbraid", kzoay5RCZ0V.htsFy(), setUnmodifiableSet);
            }
            if (!kzoay5RCZ0V.oqgjooY().isEmpty()) {
                fIz14cTt(builder, "mr_gs", kzoay5RCZ0V.oqgjooY(), setUnmodifiableSet);
            }
            if (kzoay5RCZ0V.ceTXybVl() > 0) {
                fIz14cTt(builder, "mr_click_ts", String.valueOf(kzoay5RCZ0V.ceTXybVl()), setUnmodifiableSet);
            }
        }
        return new zznk(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    public final byte[] zlPyDfl(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to gzip content", e10);
            throw e10;
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
