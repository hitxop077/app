package com.google.firebase.appindexing.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.icing.XR9Xco;
import f5zilcb.Lx1jI;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import p399n.GU39Hcg;
import p459p.LNd998w;
import p459p.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Thing extends AbstractSafeParcelable implements GU39Hcg, ReflectedParcelable {
    public static final Parcelable.Creator<Thing> CREATOR = new LNd998w();
    public final zzac gmzPK;
    public final int njNibPNp;
    public final Bundle vo5p9AUA;
    public final String xINpNt2d;
    public final String zYD7SXW6;

    public Thing(int i10, Bundle bundle, zzac zzacVar, String str, String str2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = bundle;
        this.gmzPK = zzacVar;
        this.zYD7SXW6 = str;
        this.xINpNt2d = str2;
        ClassLoader classLoader = Thing.class.getClassLoader();
        XR9Xco.eszJ2B0a(classLoader);
        bundle.setClassLoader(classLoader);
    }

    public static void egsKh(Bundle bundle, StringBuilder sb2) {
        try {
            Set<String> setKeySet = bundle.keySet();
            String[] strArr = (String[]) setKeySet.toArray(new String[setKeySet.size()]);
            Arrays.sort(strArr, RFQ3AA8.njNibPNp);
            for (String str : strArr) {
                sb2.append("{ key: '");
                sb2.append(str);
                sb2.append("' value: ");
                Object obj = bundle.get(str);
                if (obj == null) {
                    sb2.append("<null>");
                } else if (obj.getClass().isArray()) {
                    sb2.append("[ ");
                    for (int i10 = 0; i10 < Array.getLength(obj); i10++) {
                        sb2.append("'");
                        sb2.append(Array.get(obj, i10));
                        sb2.append("' ");
                    }
                    sb2.append("]");
                } else {
                    sb2.append(obj.toString());
                }
                sb2.append(" } ");
            }
        } catch (RuntimeException unused) {
            sb2.append("<error>");
        }
    }

    public static boolean fIz14cTt(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !fIz14cTt((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
                obj2 = null;
            }
            if (obj instanceof boolean[]) {
                if (!(obj2 instanceof boolean[]) || !Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof long[]) {
                if (!(obj2 instanceof long[]) || !Arrays.equals((long[]) obj, (long[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof double[]) {
                if (!(obj2 instanceof double[]) || !Arrays.equals((double[]) obj, (double[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof byte[]) {
                if (!(obj2 instanceof byte[]) || !Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                    return false;
                }
            } else if ((obj instanceof Object[]) && (!(obj2 instanceof Object[]) || !Arrays.equals((Object[]) obj, (Object[]) obj2))) {
                return false;
            }
        }
        return true;
    }

    public static int zlPyDfl(Bundle bundle) {
        ArrayList arrayList = new ArrayList(bundle.keySet());
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = bundle.get((String) arrayList.get(i10));
            if (obj instanceof boolean[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((boolean[]) obj)));
            } else if (obj instanceof long[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((long[]) obj)));
            } else if (obj instanceof double[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((double[]) obj)));
            } else if (obj instanceof byte[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((byte[]) obj)));
            } else if (obj instanceof Object[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((Object[]) obj)));
            } else {
                arrayList2.add(Integer.valueOf(Lx1jI.aXYSYCVY(obj)));
            }
        }
        return Lx1jI.aXYSYCVY(arrayList2.toArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Thing)) {
            return false;
        }
        Thing thing = (Thing) obj;
        return Lx1jI.eszJ2B0a(Integer.valueOf(this.njNibPNp), Integer.valueOf(thing.njNibPNp)) && Lx1jI.eszJ2B0a(this.zYD7SXW6, thing.zYD7SXW6) && Lx1jI.eszJ2B0a(this.xINpNt2d, thing.xINpNt2d) && Lx1jI.eszJ2B0a(this.gmzPK, thing.gmzPK) && fIz14cTt(this.vo5p9AUA, thing.vo5p9AUA);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), this.zYD7SXW6, this.xINpNt2d, Integer.valueOf(this.gmzPK.hashCode()), Integer.valueOf(zlPyDfl(this.vo5p9AUA)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.xINpNt2d.equals("Thing") ? "Indexable" : this.xINpNt2d);
        sb2.append(" { { id: ");
        if (this.zYD7SXW6 == null) {
            sb2.append("<null>");
        } else {
            sb2.append("'");
            sb2.append(this.zYD7SXW6);
            sb2.append("'");
        }
        sb2.append(" } Properties { ");
        egsKh(this.vo5p9AUA, sb2);
        sb2.append("} Metadata { ");
        sb2.append(this.gmzPK.toString());
        sb2.append(" } }");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.ivfTYNl(parcel, 1, this.vo5p9AUA, false);
        AAnYcst.c1pvtY(parcel, 2, this.gmzPK, i10, false);
        AAnYcst.mK94T(parcel, 3, this.zYD7SXW6, false);
        AAnYcst.mK94T(parcel, 4, this.xINpNt2d, false);
        AAnYcst.yxejkub(parcel, 1000, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public Thing(Bundle bundle, zzac zzacVar, String str, String str2) {
        this.njNibPNp = 10;
        this.vo5p9AUA = bundle;
        this.gmzPK = zzacVar;
        this.zYD7SXW6 = str;
        this.xINpNt2d = str2;
    }
}
