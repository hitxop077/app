package net.one97.paytm.nativesdk.instruments;

import androidx.lifecycle.AfGFIA;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.viewmodel.BaseNativeViewModel;
import net.one97.paytm.nativesdk.linkPayments.LocationEventsListener;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/InstrumentActivityViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseNativeViewModel;", "<init>", "()V", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$PermissionType;", "permissionType", "", "checkLocationForPayment", "(Lnet/one97/paytm/nativesdk/Constants/SDKConstants$PermissionType;)V", "updateButtonState", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "transactionProcessor", "askForLocationPermission", "(Lnet/one97/paytm/nativesdk/Constants/SDKConstants$PermissionType;Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;)V", "Landroidx/lifecycle/AfGFIA;", "", "checkGPSLocation", "Landroidx/lifecycle/AfGFIA;", "getCheckGPSLocation", "()Landroidx/lifecycle/AfGFIA;", "setCheckGPSLocation", "(Landroidx/lifecycle/AfGFIA;)V", "checkLocation", "getCheckLocation", "setCheckLocation", "processor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "isPermissionAsked", "Z", "()Z", "setPermissionAsked", "(Z)V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentActivityViewModel extends BaseNativeViewModel {
    private static InstrumentActivityViewModel instance;
    private AfGFIA checkGPSLocation = new AfGFIA();
    private AfGFIA checkLocation = new AfGFIA();
    private boolean isPermissionAsked;
    private TransactionProcessor processor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/InstrumentActivityViewModel$Companion;", "", "<init>", "()V", "instance", "Lnet/one97/paytm/nativesdk/instruments/InstrumentActivityViewModel;", "getInstance", "clearInstance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void clearInstance() {
            InstrumentActivityViewModel.instance = null;
        }

        @JvmStatic
        public final InstrumentActivityViewModel getInstance() {
            InstrumentActivityViewModel.instance = InstrumentActivityViewModel.instance != null ? InstrumentActivityViewModel.instance : new InstrumentActivityViewModel();
            InstrumentActivityViewModel instrumentActivityViewModel = InstrumentActivityViewModel.instance;
            Intrinsics.checkNotNull(instrumentActivityViewModel);
            return instrumentActivityViewModel;
        }

        private Companion() {
        }
    }

    private final void checkLocationForPayment(SDKConstants.PermissionType permissionType) {
        if (permissionType.equals(SDKConstants.PermissionType.LOCATION)) {
            this.checkLocation.postValue(Boolean.TRUE);
        } else {
            this.checkGPSLocation.postValue(Boolean.TRUE);
        }
    }

    @JvmStatic
    public static final void clearInstance() {
        INSTANCE.clearInstance();
    }

    @JvmStatic
    public static final InstrumentActivityViewModel getInstance() {
        return INSTANCE.getInstance();
    }

    public final void askForLocationPermission(SDKConstants.PermissionType permissionType, TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        this.processor = transactionProcessor;
        checkLocationForPayment(permissionType);
    }

    public final AfGFIA getCheckGPSLocation() {
        return this.checkGPSLocation;
    }

    public final AfGFIA getCheckLocation() {
        return this.checkLocation;
    }

    /* JADX INFO: renamed from: isPermissionAsked, reason: from getter */
    public final boolean getIsPermissionAsked() {
        return this.isPermissionAsked;
    }

    public final void setCheckGPSLocation(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.checkGPSLocation = afGFIA;
    }

    public final void setCheckLocation(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.checkLocation = afGFIA;
    }

    public final void setPermissionAsked(boolean z10) {
        this.isPermissionAsked = z10;
    }

    public final void askForLocationPermission(SDKConstants.PermissionType permissionType) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        checkLocationForPayment(permissionType);
    }

    public final void updateButtonState() {
        if (DirectPaymentBL.getInstance().getmLocationEventsListener() != null) {
            LocationEventsListener locationEventsListener = DirectPaymentBL.getInstance().getmLocationEventsListener();
            TransactionProcessor transactionProcessor = this.processor;
            if (transactionProcessor == null) {
                Intrinsics.throwUninitializedPropertyAccessException(AKXHYEfN.antTOMgd);
                transactionProcessor = null;
            }
            locationEventsListener.callPayButtonEvent(transactionProcessor);
        }
    }
}
