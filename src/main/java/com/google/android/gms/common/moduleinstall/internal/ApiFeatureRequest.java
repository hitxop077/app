package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.XbU7b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import v6dkvj.N1vNRFSd;
import xfksue.LNd998w;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new N1vNRFSd();
    public static final Comparator xINpNt2d = new Comparator() { // from class: v6dkvj.LNd998w
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature.q1ORKN().equals(feature2.q1ORKN()) ? feature.q1ORKN().compareTo(feature2.q1ORKN()) : (feature.yxejkub() > feature2.yxejkub() ? 1 : (feature.yxejkub() == feature2.yxejkub() ? 0 : -1));
        }
    };
    public final String gmzPK;
    public final List njNibPNp;
    public final boolean vo5p9AUA;
    public final String zYD7SXW6;

    public ApiFeatureRequest(List list, boolean z10, String str, String str2) {
        VVpVRy.uTIfLNK0(list);
        this.njNibPNp = list;
        this.vo5p9AUA = z10;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
    }

    public static ApiFeatureRequest qLLw0g(LNd998w lNd998w) {
        return yxejkub(lNd998w.eszJ2B0a(), true);
    }

    public static ApiFeatureRequest yxejkub(List list, boolean z10) {
        TreeSet treeSet = new TreeSet(xINpNt2d);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Collections.addAll(treeSet, ((XbU7b) it2.next()).eszJ2B0a());
        }
        return new ApiFeatureRequest(new ArrayList(treeSet), z10, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.vo5p9AUA == apiFeatureRequest.vo5p9AUA && Lx1jI.eszJ2B0a(this.njNibPNp, apiFeatureRequest.njNibPNp) && Lx1jI.eszJ2B0a(this.gmzPK, apiFeatureRequest.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, apiFeatureRequest.zYD7SXW6);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.vo5p9AUA), this.njNibPNp, this.gmzPK, this.zYD7SXW6);
    }

    public List q1ORKN() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, q1ORKN(), false);
        AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
