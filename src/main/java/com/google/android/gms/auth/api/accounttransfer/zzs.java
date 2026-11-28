package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.MY3jR;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.List;
import java.util.Map;
import r6cky.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new AAnYcst();
    public static final MY3jR vskcqLTQ;
    public List fdmP9GD;
    public List gmzPK;
    public final int njNibPNp;
    public List vo5p9AUA;
    public List xINpNt2d;
    public List zYD7SXW6;

    static {
        MY3jR mY3jR = new MY3jR();
        vskcqLTQ = mY3jR;
        mY3jR.put("registered", FastJsonResponse.Field.zlPyDfl("registered", 2));
        mY3jR.put("in_progress", FastJsonResponse.Field.zlPyDfl("in_progress", 3));
        mY3jR.put("success", FastJsonResponse.Field.zlPyDfl("success", 4));
        mY3jR.put("failed", FastJsonResponse.Field.zlPyDfl("failed", 5));
        mY3jR.put("escrowed", FastJsonResponse.Field.zlPyDfl("escrowed", 6));
    }

    public zzs(int i10, List list, List list2, List list3, List list4, List list5) {
        this.njNibPNp = i10;
        this.vo5p9AUA = list;
        this.gmzPK = list2;
        this.zYD7SXW6 = list3;
        this.xINpNt2d = list4;
        this.fdmP9GD = list5;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Object aXYSYCVY(FastJsonResponse.Field field) {
        switch (field.aB0u11()) {
            case 1:
                return Integer.valueOf(this.njNibPNp);
            case 2:
                return this.vo5p9AUA;
            case 3:
                return this.gmzPK;
            case 4:
                return this.zYD7SXW6;
            case 5:
                return this.xINpNt2d;
            case 6:
                return this.fdmP9GD;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.aB0u11());
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map eszJ2B0a() {
        return vskcqLTQ;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.nyeBEo(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.nyeBEo(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.nyeBEo(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.nyeBEo(parcel, 5, this.xINpNt2d, false);
        yp21t1.AAnYcst.nyeBEo(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean zDWsfFRp(FastJsonResponse.Field field) {
        return true;
    }
}
