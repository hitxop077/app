package net.one97.paytm.ups.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0004\r\u000e\u000f\u0010B%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/ups/exception/UpsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "errorCode", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getErrorCode", "UpsNotInitializedException", "UpsSyncFailedException", "UpsKeyNotFoundException", "UpsInvalidResponseException", "Lnet/one97/paytm/ups/exception/UpsException$UpsInvalidResponseException;", "Lnet/one97/paytm/ups/exception/UpsException$UpsKeyNotFoundException;", "Lnet/one97/paytm/ups/exception/UpsException$UpsNotInitializedException;", "Lnet/one97/paytm/ups/exception/UpsException$UpsSyncFailedException;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class UpsException extends Exception {
    private final String errorCode;
    private final String message;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/ups/exception/UpsException$UpsInvalidResponseException;", "Lnet/one97/paytm/ups/exception/UpsException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpsInvalidResponseException extends UpsException {
        public UpsInvalidResponseException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ UpsInvalidResponseException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "Unexpected or unparseable API response from UPS server." : str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpsInvalidResponseException(String message, Throwable th2) {
            super(message, "INVALID_RESPONSE", th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/ups/exception/UpsException$UpsNotInitializedException;", "Lnet/one97/paytm/ups/exception/UpsException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpsNotInitializedException extends UpsException {
        public UpsNotInitializedException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ UpsNotInitializedException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "UPS SDK is not initialized. Call UpsSdk.initSDK() first." : str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpsNotInitializedException(String message, Throwable th2) {
            super(message, UpsErrorCodes.SDK_NOT_INITIALIZED, th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public /* synthetic */ UpsException(String str, String str2, Throwable th2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, th2);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/ups/exception/UpsException$UpsKeyNotFoundException;", "Lnet/one97/paytm/ups/exception/UpsException;", "consentKey", "", "message", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getConsentKey", "()Ljava/lang/String;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpsKeyNotFoundException extends UpsException {
        private final String consentKey;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ UpsKeyNotFoundException(String str, String str2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 2) != 0) {
                str2 = "Consent key not found: " + str;
            }
            this(str, str2, (i10 & 4) != 0 ? null : th2);
        }

        public final String getConsentKey() {
            return this.consentKey;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpsKeyNotFoundException(String consentKey, String message, Throwable th2) {
            super(message, "KEY_NOT_FOUND", th2, null);
            Intrinsics.checkNotNullParameter(consentKey, "consentKey");
            Intrinsics.checkNotNullParameter(message, "message");
            this.consentKey = consentKey;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/ups/exception/UpsException$UpsSyncFailedException;", "Lnet/one97/paytm/ups/exception/UpsException;", "statusCode", "", "message", "", "cause", "", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getStatusCode", "()I", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpsSyncFailedException extends UpsException {
        private final int statusCode;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ UpsSyncFailedException(int i10, String str, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i11 & 2) != 0) {
                str = "Consent sync with server failed (HTTP " + i10 + ").";
            }
            this(i10, str, (i11 & 4) != 0 ? null : th2);
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpsSyncFailedException(int i10, String message, Throwable th2) {
            super(message, "SYNC_FAILED", th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.statusCode = i10;
        }
    }

    public /* synthetic */ UpsException(String str, String str2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : th2, null);
    }

    private UpsException(String str, String str2, Throwable th2) {
        super(str, th2);
        this.message = str;
        this.errorCode = str2;
    }
}
