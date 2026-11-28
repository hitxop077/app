package com.google.android.gms.auth.api.phone;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oflgh.MY3jR;
import oflgh.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0016B+\b\u0007\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverResponse;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "", "phoneNumber", "incomingCallVerificationStatusCode", "errorDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "qLLw0g", "()Ljava/lang/String;", "q1ORKN", "yxejkub", "zYD7SXW6", "MY3jR", "java.com.google.android.gmscore.integ.client.auth-api-phone_auth-api-phone"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IncomingCallRetrieverResponse extends AbstractSafeParcelable implements ReflectedParcelable {
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public static final Parcelable.Creator<IncomingCallRetrieverResponse> CREATOR = new N1vNRFSd();

    public IncomingCallRetrieverResponse(String str, String incomingCallVerificationStatusCode, String str2) {
        Intrinsics.checkNotNullParameter(incomingCallVerificationStatusCode, "incomingCallVerificationStatusCode");
        this.njNibPNp = str;
        this.vo5p9AUA = incomingCallVerificationStatusCode;
        this.gmzPK = str2;
        if (str != null && !Intrinsics.areEqual(incomingCallVerificationStatusCode, MY3jR.eszJ2B0a.aXYSYCVY(0))) {
            throw new IllegalArgumentException("incomingCallVerificationStatusCode should be SUCCESS when phone number is set.");
        }
        if (str == null && Intrinsics.areEqual(incomingCallVerificationStatusCode, MY3jR.eszJ2B0a.aXYSYCVY(0))) {
            throw new IllegalArgumentException("Phone number must not be null when verificationStatus is SUCCESS.");
        }
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getVo5p9AUA() {
        return this.vo5p9AUA;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getGmzPK() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iEszJ2B0a = AAnYcst.eszJ2B0a(dest);
        AAnYcst.mK94T(dest, 1, getNjNibPNp(), false);
        AAnYcst.mK94T(dest, 2, getVo5p9AUA(), false);
        AAnYcst.mK94T(dest, 3, getGmzPK(), false);
        AAnYcst.aXYSYCVY(dest, iEszJ2B0a);
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getNjNibPNp() {
        return this.njNibPNp;
    }
}
