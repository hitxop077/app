package net.one97.paytm.postpaymentsdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0005\t\n\u000b\f\rB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ConfigParseException", "ShareException", "AnimationException", "StoreFrontException", "CashbackException", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$AnimationException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$CashbackException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$ConfigParseException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$ShareException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$StoreFrontException;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PostPaymentException extends Exception {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$AnimationException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnimationException extends PostPaymentException {
        public static final int $stable = 0;

        public /* synthetic */ AnimationException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnimationException(String message, Throwable th2) {
            super(message, th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$CashbackException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CashbackException extends PostPaymentException {
        public static final int $stable = 0;

        public /* synthetic */ CashbackException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CashbackException(String message, Throwable th2) {
            super(message, th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$ConfigParseException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException;", "key", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ConfigParseException extends PostPaymentException {
        public static final int $stable = 0;

        public /* synthetic */ ConfigParseException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfigParseException(String key, Throwable th2) {
            super("Failed to parse GTM config for key: " + key, th2, null);
            Intrinsics.checkNotNullParameter(key, "key");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$ShareException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ShareException extends PostPaymentException {
        public static final int $stable = 0;

        public /* synthetic */ ShareException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareException(String message, Throwable th2) {
            super(message, th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException$StoreFrontException;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StoreFrontException extends PostPaymentException {
        public static final int $stable = 0;

        public /* synthetic */ StoreFrontException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreFrontException(String message, Throwable th2) {
            super(message, th2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public /* synthetic */ PostPaymentException(String str, Throwable th2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th2);
    }

    public /* synthetic */ PostPaymentException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2, null);
    }

    private PostPaymentException(String str, Throwable th2) {
        super(str, th2);
    }
}
