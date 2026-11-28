package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.net.HttpURLConnection;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.HicDZW;
import ui8rywy.JmXmcSi;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 U2\u00020\u0001:\u0003VWXB\u0083\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017B#\b\u0017\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019¢\u0006\u0004\b\u0016\u0010\u001bB\u0011\b\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u0016\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010'R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b3\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010F\u001a\u0004\u0018\u00010\u00068F¢\u0006\f\n\u0004\bD\u00100\u001a\u0004\bE\u0010 R(\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010G\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010Q\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0019\u0010T\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bR\u00100\u001a\u0004\bS\u0010 ¨\u0006Y"}, d2 = {"Lcom/facebook/FacebookRequestError;", "Landroid/os/Parcelable;", "", "requestStatusCode", "errorCode", "subErrorCode", "", "errorType", "errorMessageField", "errorUserTitle", "errorUserMessage", "Lorg/json/JSONObject;", "requestResultBody", "requestResult", "", "batchRequestResult", "Ljava/net/HttpURLConnection;", "connection", "Lui8rywy/HicDZW;", "exceptionField", "", "errorIsTransient", "<init>", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/Object;Ljava/net/HttpURLConnection;Lui8rywy/HicDZW;Z)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "(Ljava/net/HttpURLConnection;Ljava/lang/Exception;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "toString", "()Ljava/lang/String;", "out", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "njNibPNp", "I", "osx7Pl0E", "vo5p9AUA", "aXYSYCVY", "gmzPK", "dUI84", "zYD7SXW6", "Ljava/lang/String;", "zDWsfFRp", "xINpNt2d", "getErrorUserTitle", "fdmP9GD", "getErrorUserMessage", "vskcqLTQ", "Lorg/json/JSONObject;", "getRequestResultBody", "()Lorg/json/JSONObject;", "pz7TsV", "getRequestResult", "dNE3s", "Ljava/lang/Object;", "getBatchRequestResult", "()Ljava/lang/Object;", "i2VlO", "Ljava/net/HttpURLConnection;", "getConnection", "()Ljava/net/HttpURLConnection;", "zigsCJW", "eLbhX59K", "errorMessage", "<set-?>", "ca3iT", "Lui8rywy/HicDZW;", "ivfTYNl", "()Lui8rywy/HicDZW;", "Lcom/facebook/FacebookRequestError$MY3jR;", "bBHqyf", "Lcom/facebook/FacebookRequestError$MY3jR;", "getCategory", "()Lcom/facebook/FacebookRequestError$MY3jR;", "category", "xnFvJEz", "getErrorRecoveryMessage", "errorRecoveryMessage", "cOkM2", "MY3jR", "RFQ3AA8", "LNd998w", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FacebookRequestError implements Parcelable {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final MY3jR category;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public HicDZW exception;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Object batchRequestResult;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String errorUserMessage;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int subErrorCode;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final HttpURLConnection connection;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int requestStatusCode;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final JSONObject requestResult;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int errorCode;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final JSONObject requestResultBody;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String errorUserTitle;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final String errorRecoveryMessage;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String errorType;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final String errorMessage;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final LNd998w sRtu3PUY = new LNd998w(200, 299);
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError[] newArray(int i10) {
            return new FacebookRequestError[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FacebookRequestError(parcel, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public LNd998w(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public final boolean eszJ2B0a(int i10) {
            return i10 <= this.aXYSYCVY && this.eszJ2B0a <= i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum MY3jR {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
        }
    }

    /* JADX INFO: renamed from: com.facebook.FacebookRequestError$RFQ3AA8, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized dwu4u.AAnYcst aXYSYCVY() {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            GU39Hcg gU39HcgOsx7Pl0E = Bv3FS.osx7Pl0E(O5Z56VT6.uTIfLNK0());
            if (gU39HcgOsx7Pl0E == null) {
                return dwu4u.AAnYcst.dUI84.aXYSYCVY();
            }
            return gU39HcgOsx7Pl0E.zDWsfFRp();
        }

        public final LNd998w eLbhX59K() {
            return FacebookRequestError.sRtu3PUY;
        }

        public final FacebookRequestError eszJ2B0a(JSONObject singleResult, Object obj, HttpURLConnection httpURLConnection) {
            String strOptString;
            int iOptInt;
            String str;
            boolean z10;
            String str2;
            String strOptString2;
            String str3 = ScanNPayPaymentsConstants.BODY;
            Intrinsics.checkNotNullParameter(singleResult, "singleResult");
            try {
                if (singleResult.has("code")) {
                    int i10 = singleResult.getInt("code");
                    Object objSgXstV = RkdvoZ.sgXstV(singleResult, ScanNPayPaymentsConstants.BODY, "FACEBOOK_NON_JSON_RESULT");
                    if (objSgXstV == null || !(objSgXstV instanceof JSONObject)) {
                        str3 = ScanNPayPaymentsConstants.BODY;
                    } else {
                        boolean z11 = true;
                        boolean zOptBoolean = false;
                        int iOptInt2 = -1;
                        if (((JSONObject) objSgXstV).has(AddMoneyConstants.THIRD_PARTY_ERROR)) {
                            JSONObject jSONObject = (JSONObject) RkdvoZ.sgXstV((JSONObject) objSgXstV, AddMoneyConstants.THIRD_PARTY_ERROR, null);
                            String strOptString3 = jSONObject == null ? null : jSONObject.optString("type", null);
                            strOptString = jSONObject == null ? null : jSONObject.optString("message", null);
                            int iOptInt3 = jSONObject == null ? -1 : jSONObject.optInt("code", -1);
                            if (jSONObject != null) {
                                iOptInt2 = jSONObject.optInt("error_subcode", -1);
                            }
                            strOptString2 = jSONObject == null ? null : jSONObject.optString("error_user_msg", null);
                            String strOptString4 = jSONObject == null ? null : jSONObject.optString("error_user_title", null);
                            if (jSONObject != null) {
                                zOptBoolean = jSONObject.optBoolean("is_transient", false);
                            }
                            iOptInt = iOptInt2;
                            iOptInt2 = iOptInt3;
                            str = strOptString3;
                            str2 = strOptString4;
                            z10 = zOptBoolean;
                        } else if (((JSONObject) objSgXstV).has("error_code") || ((JSONObject) objSgXstV).has("error_msg") || ((JSONObject) objSgXstV).has("error_reason")) {
                            String strOptString5 = ((JSONObject) objSgXstV).optString("error_reason", null);
                            strOptString = ((JSONObject) objSgXstV).optString("error_msg", null);
                            iOptInt2 = ((JSONObject) objSgXstV).optInt("error_code", -1);
                            iOptInt = ((JSONObject) objSgXstV).optInt("error_subcode", -1);
                            str = strOptString5;
                            z10 = false;
                            str2 = null;
                            strOptString2 = null;
                        } else {
                            z11 = false;
                            z10 = false;
                            iOptInt = -1;
                            str = null;
                            str2 = null;
                            strOptString = null;
                            strOptString2 = null;
                        }
                        if (z11) {
                            return new FacebookRequestError(i10, iOptInt2, iOptInt, str, strOptString, str2, strOptString2, (JSONObject) objSgXstV, singleResult, obj, httpURLConnection, null, z10, null);
                        }
                    }
                    if (!eLbhX59K().eszJ2B0a(i10)) {
                        return new FacebookRequestError(i10, -1, -1, null, null, null, null, singleResult.has(str3) ? (JSONObject) RkdvoZ.sgXstV(singleResult, str3, "FACEBOOK_NON_JSON_RESULT") : null, singleResult, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        public Companion() {
        }
    }

    public /* synthetic */ FacebookRequestError(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, HicDZW hicDZW, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, hicDZW, z10);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final int getSubErrorCode() {
        return this.subErrorCode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String eLbhX59K() {
        String str = this.errorMessage;
        if (str != null) {
            return str;
        }
        HicDZW hicDZW = this.exception;
        if (hicDZW == null) {
            return null;
        }
        return hicDZW.getLocalizedMessage();
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final HicDZW getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final int getRequestStatusCode() {
        return this.requestStatusCode;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.requestStatusCode + ", errorCode: " + this.errorCode + ", subErrorCode: " + this.subErrorCode + ", errorType: " + this.errorType + ", errorMessage: " + eLbhX59K() + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder(\"{HttpStatus: \")\n        .append(requestStatusCode)\n        .append(\", errorCode: \")\n        .append(errorCode)\n        .append(\", subErrorCode: \")\n        .append(subErrorCode)\n        .append(\", errorType: \")\n        .append(errorType)\n        .append(\", errorMessage: \")\n        .append(errorMessage)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.requestStatusCode);
        out.writeInt(this.errorCode);
        out.writeInt(this.subErrorCode);
        out.writeString(this.errorType);
        out.writeString(eLbhX59K());
        out.writeString(this.errorUserTitle);
        out.writeString(this.errorUserMessage);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    public /* synthetic */ FacebookRequestError(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public FacebookRequestError(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, HicDZW hicDZW, boolean z10) {
        MY3jR mY3jRELbhX59K;
        this.requestStatusCode = i10;
        this.errorCode = i11;
        this.subErrorCode = i12;
        this.errorType = str;
        this.errorUserTitle = str3;
        this.errorUserMessage = str4;
        this.requestResultBody = jSONObject;
        this.requestResult = jSONObject2;
        this.batchRequestResult = obj;
        this.connection = httpURLConnection;
        this.errorMessage = str2;
        if (hicDZW != null) {
            this.exception = hicDZW;
            mY3jRELbhX59K = MY3jR.OTHER;
        } else {
            this.exception = new JmXmcSi(this, eLbhX59K());
            mY3jRELbhX59K = INSTANCE.aXYSYCVY().eLbhX59K(i11, i12, z10);
        }
        this.category = mY3jRELbhX59K;
        this.errorRecoveryMessage = INSTANCE.aXYSYCVY().zDWsfFRp(mY3jRELbhX59K);
    }

    public FacebookRequestError(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof HicDZW ? (HicDZW) exc : new HicDZW(exc), false);
    }

    public FacebookRequestError(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
