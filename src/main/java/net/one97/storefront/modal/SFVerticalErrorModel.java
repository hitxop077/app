package net.one97.storefront.modal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/modal/SFVerticalErrorModel;", "", "errorMsg", "", "errorCTA", "errorDeeplink", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMsg", "()Ljava/lang/String;", "getErrorCTA", "getErrorDeeplink", "getThrowable", "()Ljava/lang/Throwable;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFVerticalErrorModel {
    public static final int $stable = 8;
    private final String errorCTA;
    private final String errorDeeplink;
    private final String errorMsg;
    private final Throwable throwable;

    public SFVerticalErrorModel() {
        this(null, null, null, null, 15, null);
    }

    public final String getErrorCTA() {
        return this.errorCTA;
    }

    public final String getErrorDeeplink() {
        return this.errorDeeplink;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public SFVerticalErrorModel(String errorMsg, String errorCTA, String errorDeeplink, Throwable th2) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(errorCTA, "errorCTA");
        Intrinsics.checkNotNullParameter(errorDeeplink, "errorDeeplink");
        this.errorMsg = errorMsg;
        this.errorCTA = errorCTA;
        this.errorDeeplink = errorDeeplink;
        this.throwable = th2;
    }

    public /* synthetic */ SFVerticalErrorModel(String str, String str2, String str3, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? null : th2);
    }
}
