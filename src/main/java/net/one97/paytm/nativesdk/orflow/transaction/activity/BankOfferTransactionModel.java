package net.one97.paytm.nativesdk.orflow.transaction.activity;

import androidx.lifecycle.AfGFIA;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/activity/BankOfferTransactionModel;", "", "<init>", "()V", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$PermissionType;", "permissionType", "", "checkLocationForPayment", "(Lnet/one97/paytm/nativesdk/Constants/SDKConstants$PermissionType;)V", "askForLocationPermission", "Landroidx/lifecycle/AfGFIA;", "", "checkGPSLocation", "Landroidx/lifecycle/AfGFIA;", "getCheckGPSLocation", "()Landroidx/lifecycle/AfGFIA;", "setCheckGPSLocation", "(Landroidx/lifecycle/AfGFIA;)V", "checkLocation", "getCheckLocation", "setCheckLocation", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferTransactionModel {
    private static BankOfferTransactionModel instance;
    private AfGFIA checkGPSLocation = new AfGFIA();
    private AfGFIA checkLocation = new AfGFIA();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/activity/BankOfferTransactionModel$Companion;", "", "<init>", "()V", "instance", "Lnet/one97/paytm/nativesdk/orflow/transaction/activity/BankOfferTransactionModel;", "getInstance", "clearInstance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void clearInstance() {
            BankOfferTransactionModel.instance = null;
        }

        @JvmStatic
        public final BankOfferTransactionModel getInstance() {
            BankOfferTransactionModel.instance = BankOfferTransactionModel.instance != null ? BankOfferTransactionModel.instance : new BankOfferTransactionModel();
            BankOfferTransactionModel bankOfferTransactionModel = BankOfferTransactionModel.instance;
            Intrinsics.checkNotNull(bankOfferTransactionModel);
            return bankOfferTransactionModel;
        }

        private Companion() {
        }
    }

    private final void checkLocationForPayment(SDKConstants.PermissionType permissionType) {
        if (permissionType.equals(SDKConstants.PermissionType.LOCATION)) {
            this.checkLocation.setValue(Boolean.TRUE);
        } else {
            this.checkGPSLocation.setValue(Boolean.TRUE);
        }
    }

    @JvmStatic
    public static final void clearInstance() {
        INSTANCE.clearInstance();
    }

    @JvmStatic
    public static final BankOfferTransactionModel getInstance() {
        return INSTANCE.getInstance();
    }

    public final void askForLocationPermission(SDKConstants.PermissionType permissionType) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        checkLocationForPayment(permissionType);
    }

    public final AfGFIA getCheckGPSLocation() {
        return this.checkGPSLocation;
    }

    public final AfGFIA getCheckLocation() {
        return this.checkLocation;
    }

    public final void setCheckGPSLocation(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.checkGPSLocation = afGFIA;
    }

    public final void setCheckLocation(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.checkLocation = afGFIA;
    }
}
