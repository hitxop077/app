package net.one97.paytm.nativesdk.instruments.wallet.viewmodel;

import android.app.Application;
import android.content.res.Resources;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R0\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0$j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "context", "<init>", "(Landroid/app/Application;)V", "", "walletName", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentModes", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;", "toolbarState", "", "initializeToolbar", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;)V", "", "checked", "selectInstrument", "(ZLnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;)V", "instrumentSelected", "()V", "disableStickyToolbarWallet", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "toolbar", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "getToolbar", "()Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "Landroidx/lifecycle/AfGFIA;", "walletSelector", "Landroidx/lifecycle/AfGFIA;", "currentState", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;", "Ljava/util/HashMap;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletDetails;", "Lkotlin/collections/HashMap;", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "Landroidx/lifecycle/ZKBAd;", "getWalletSelection", "()Landroidx/lifecycle/ZKBAd;", "walletSelection", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletToolbarViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final Application context;
    private ToolbarState currentState;
    private final HashMap<String, WalletDetails> map;
    private final SingleLiveEvent<WalletToolbarEvents> toolbar;
    private final AfGFIA walletSelector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletToolbarViewModel(Application context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.toolbar = new SingleLiveEvent<>();
        this.walletSelector = new AfGFIA();
        this.currentState = ToolbarState.NONE.INSTANCE;
        this.map = new HashMap<>();
    }

    public final void disableStickyToolbarWallet() {
        this.toolbar.setValue(new WalletToolbarEvents.SubscriptionWalletToolbarEvent(true));
    }

    public final Application getContext() {
        return this.context;
    }

    public final SingleLiveEvent<WalletToolbarEvents> getToolbar() {
        return this.toolbar;
    }

    public final ZKBAd getWalletSelection() {
        return this.walletSelector;
    }

    public final void initializeToolbar(String walletName, PaymentModes paymentModes, ToolbarState toolbarState) {
        PayChannelOptions payChannelOptions;
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        String value;
        Intrinsics.checkNotNullParameter(walletName, "walletName");
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Intrinsics.checkNotNullParameter(toolbarState, "toolbarState");
        Resources resources = this.context.getResources();
        int i10 = R.string.pg_nativesdk_amount;
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        ArrayList<PayChannelOptions> payChannelOptions2 = paymentModes.getPayChannelOptions();
        String string = resources.getString(i10, merchantInstance.getWithoutDoubleAmount((payChannelOptions2 == null || (payChannelOptions = (PayChannelOptions) CollectionsKt.firstOrNull((List) payChannelOptions2)) == null || (balanceInfo = payChannelOptions.getBalanceInfo()) == null || (accountBalance = balanceInfo.getAccountBalance()) == null || (value = accountBalance.getValue()) == null) ? 0.0d : Double.parseDouble(value)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WalletDetails walletDetails = new WalletDetails(string, walletName);
        this.toolbar.setValue(new WalletToolbarEvents.Initialize(walletDetails));
        this.map.put(toolbarState.getName(), walletDetails);
    }

    public final void instrumentSelected() {
        ToolbarState toolbarState = this.currentState;
        if (toolbarState instanceof ToolbarState.WalletView) {
            this.walletSelector.setValue(ToolbarState.WalletView.INSTANCE);
        } else if (toolbarState instanceof ToolbarState.GiftVoucher) {
            this.walletSelector.setValue(ToolbarState.GiftVoucher.INSTANCE);
        }
    }

    public final void selectInstrument(boolean checked, ToolbarState toolbarState) {
        Intrinsics.checkNotNullParameter(toolbarState, "toolbarState");
        if (Intrinsics.areEqual(this.currentState, toolbarState) || checked) {
            this.currentState = toolbarState;
            if (this.map.get(toolbarState.getName()) != null) {
                SingleLiveEvent<WalletToolbarEvents> singleLiveEvent = this.toolbar;
                WalletDetails walletDetails = this.map.get(toolbarState.getName());
                Intrinsics.checkNotNull(walletDetails);
                singleLiveEvent.setValue(new WalletToolbarEvents.Initialize(walletDetails));
            }
            this.toolbar.setValue(new WalletToolbarEvents.WalletState(checked));
        }
    }
}
