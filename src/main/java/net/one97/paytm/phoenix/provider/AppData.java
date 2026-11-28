package net.one97.paytm.phoenix.provider;

import android.os.Bundle;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/provider/AppData;", "", "<init>", "()V", "AppDataValid", "AppDataInvalid", "AppDataPending", "Lnet/one97/paytm/phoenix/provider/AppData$AppDataInvalid;", "Lnet/one97/paytm/phoenix/provider/AppData$AppDataPending;", "Lnet/one97/paytm/phoenix/provider/AppData$AppDataValid;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AppData {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/phoenix/provider/AppData$AppDataInvalid;", "Lnet/one97/paytm/phoenix/provider/AppData;", "errorCode", "", "errorMessage", "", "errorBundle", "Landroid/os/Bundle;", "<init>", "(ILjava/lang/String;Landroid/os/Bundle;)V", "getErrorCode", "()I", "getErrorMessage", "()Ljava/lang/String;", "getErrorBundle", "()Landroid/os/Bundle;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppDataInvalid extends AppData {
        public static final int $stable = 8;
        private final Bundle errorBundle;
        private final int errorCode;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppDataInvalid(int i10, String errorMessage, Bundle bundle) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorCode = i10;
            this.errorMessage = errorMessage;
            this.errorBundle = bundle;
        }

        public static /* synthetic */ AppDataInvalid copy$default(AppDataInvalid appDataInvalid, int i10, String str, Bundle bundle, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = appDataInvalid.errorCode;
            }
            if ((i11 & 2) != 0) {
                str = appDataInvalid.errorMessage;
            }
            if ((i11 & 4) != 0) {
                bundle = appDataInvalid.errorBundle;
            }
            return appDataInvalid.copy(i10, str, bundle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getErrorCode() {
            return this.errorCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Bundle getErrorBundle() {
            return this.errorBundle;
        }

        public final AppDataInvalid copy(int errorCode, String errorMessage, Bundle errorBundle) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new AppDataInvalid(errorCode, errorMessage, errorBundle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppDataInvalid)) {
                return false;
            }
            AppDataInvalid appDataInvalid = (AppDataInvalid) other;
            return this.errorCode == appDataInvalid.errorCode && Intrinsics.areEqual(this.errorMessage, appDataInvalid.errorMessage) && Intrinsics.areEqual(this.errorBundle, appDataInvalid.errorBundle);
        }

        public final Bundle getErrorBundle() {
            return this.errorBundle;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.errorCode) * 31) + this.errorMessage.hashCode()) * 31;
            Bundle bundle = this.errorBundle;
            return iHashCode + (bundle == null ? 0 : bundle.hashCode());
        }

        public String toString() {
            return "AppDataInvalid(errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", errorBundle=" + this.errorBundle + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/AppData$AppDataPending;", "Lnet/one97/paytm/phoenix/provider/AppData;", "observable", "Lnet/one97/paytm/phoenix/provider/PhoenixLaunchAppDataObservable;", "<init>", "(Lnet/one97/paytm/phoenix/provider/PhoenixLaunchAppDataObservable;)V", "getObservable", "()Lnet/one97/paytm/phoenix/provider/PhoenixLaunchAppDataObservable;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AppDataPending extends AppData {
        public static final int $stable = 8;
        private final PhoenixLaunchAppDataObservable observable;

        public AppDataPending(PhoenixLaunchAppDataObservable phoenixLaunchAppDataObservable) {
            super(null);
            this.observable = phoenixLaunchAppDataObservable;
        }

        public final PhoenixLaunchAppDataObservable getObservable() {
            return this.observable;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/phoenix/provider/AppData$AppDataValid;", "Lnet/one97/paytm/phoenix/provider/AppData;", "bundleData", "Landroid/os/Bundle;", "<init>", "(Landroid/os/Bundle;)V", "getBundleData", "()Landroid/os/Bundle;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppDataValid extends AppData {
        public static final int $stable = 8;
        private final Bundle bundleData;

        public AppDataValid(Bundle bundle) {
            super(null);
            this.bundleData = bundle;
        }

        public static /* synthetic */ AppDataValid copy$default(AppDataValid appDataValid, Bundle bundle, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bundle = appDataValid.bundleData;
            }
            return appDataValid.copy(bundle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bundle getBundleData() {
            return this.bundleData;
        }

        public final AppDataValid copy(Bundle bundleData) {
            return new AppDataValid(bundleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppDataValid) && Intrinsics.areEqual(this.bundleData, ((AppDataValid) other).bundleData);
        }

        public final Bundle getBundleData() {
            return this.bundleData;
        }

        public int hashCode() {
            Bundle bundle = this.bundleData;
            if (bundle == null) {
                return 0;
            }
            return bundle.hashCode();
        }

        public String toString() {
            return "AppDataValid(bundleData=" + this.bundleData + ")";
        }
    }

    public /* synthetic */ AppData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AppData() {
    }
}
