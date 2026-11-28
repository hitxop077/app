package com.google.android.gms.auth.api.phone;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import oflgh.LNd998w;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B1\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverRequest;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "", "countryCode", "prefix", "startRange", "endRange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "qLLw0g", "()Ljava/lang/String;", "q1ORKN", "yxejkub", "egsKh", "xINpNt2d", "MY3jR", "java.com.google.android.gmscore.integ.client.auth-api-phone_auth-api-phone"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IncomingCallRetrieverRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final String zYD7SXW6;
    public static final Parcelable.Creator<IncomingCallRetrieverRequest> CREATOR = new LNd998w();

    /* JADX INFO: renamed from: egsKh, reason: from getter */
    public final String getGmzPK() {
        return this.gmzPK;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getZYD7SXW6() {
        return this.zYD7SXW6;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getNjNibPNp() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iEszJ2B0a = AAnYcst.eszJ2B0a(dest);
        AAnYcst.mK94T(dest, 1, getNjNibPNp(), false);
        AAnYcst.mK94T(dest, 2, getVo5p9AUA(), false);
        AAnYcst.mK94T(dest, 3, getGmzPK(), false);
        AAnYcst.mK94T(dest, 4, getZYD7SXW6(), false);
        AAnYcst.aXYSYCVY(dest, iEszJ2B0a);
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getVo5p9AUA() {
        return this.vo5p9AUA;
    }

    public IncomingCallRetrieverRequest(String countryCode, String prefix, String str, String endRange) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(str, jGfEYZZVjlBl.GhFPe);
        Intrinsics.checkNotNullParameter(endRange, "endRange");
        this.njNibPNp = countryCode;
        this.vo5p9AUA = prefix;
        this.gmzPK = str;
        this.zYD7SXW6 = endRange;
    }
}
