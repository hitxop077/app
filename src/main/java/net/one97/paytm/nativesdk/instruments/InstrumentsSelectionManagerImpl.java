package net.one97.paytm.nativesdk.instruments;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001+\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\"H\u0016J\b\u0010'\u001a\u00020\"H\u0016J\b\u0010(\u001a\u00020\"H\u0002J\u0006\u0010)\u001a\u00020\"J \u0010-\u001a\u00020\"2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060.j\b\u0012\u0004\u0012\u00020\u0006`/H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u00101\u001a\u000202H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,¨\u00063"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManagerImpl;", "Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManager;", "context", "Landroid/app/Application;", "instruments", "", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "<init>", "(Landroid/app/Application;Ljava/util/List;)V", "getContext", "()Landroid/app/Application;", "getInstruments", "()Ljava/util/List;", "instrumentSelector", "Lnet/one97/paytm/nativesdk/instruments/InstrumentSelector;", "getInstrumentSelector", "()Lnet/one97/paytm/nativesdk/instruments/InstrumentSelector;", "setInstrumentSelector", "(Lnet/one97/paytm/nativesdk/instruments/InstrumentSelector;)V", "callback", "Lnet/one97/paytm/nativesdk/instruments/InstrumentCallback;", "getCallback", "()Lnet/one97/paytm/nativesdk/instruments/InstrumentCallback;", "setCallback", "(Lnet/one97/paytm/nativesdk/instruments/InstrumentCallback;)V", "registered", "", "intentFilter", "Landroid/content/IntentFilter;", "getIntentFilter", "()Landroid/content/IntentFilter;", "intentFilter$delegate", "Lkotlin/Lazy;", "onCreate", "", "onStart", "onResume", "onPause", "onStop", "onDestroy", "registerBroadcast", "unregisterBroadcast", "broadcastReceiver", "net/one97/paytm/nativesdk/instruments/InstrumentsSelectionManagerImpl$broadcastReceiver$1", "Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManagerImpl$broadcastReceiver$1;", "resetInstruments", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "registerCallback", "getTotalInstrumentsSelected", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentsSelectionManagerImpl implements InstrumentsSelectionManager {
    public static final int $stable = 8;
    private final InstrumentsSelectionManagerImpl$broadcastReceiver$1 broadcastReceiver;
    private InstrumentCallback callback;
    private final Application context;
    private InstrumentSelector instrumentSelector;
    private final List<PaytmBaseView> instruments;

    /* JADX INFO: renamed from: intentFilter$delegate, reason: from kotlin metadata */
    private final Lazy intentFilter;
    private boolean registered;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManagerImpl$broadcastReceiver$1] */
    public InstrumentsSelectionManagerImpl(Application context, List<? extends PaytmBaseView> instruments) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        this.context = context;
        this.instruments = instruments;
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        Intrinsics.checkNotNullExpressionValue(directPaymentBL, "getInstance(...)");
        this.instrumentSelector = new InstrumentSelector(instruments, directPaymentBL);
        this.intentFilter = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.instruments.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InstrumentsSelectionManagerImpl.intentFilter_delegate$lambda$1();
            }
        });
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManagerImpl$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                PaytmBaseView paytmBaseViewSelectNextInstrument;
                if (ExtensionsKt.isNotNullNotBlank(intent != null ? intent.getAction() : null)) {
                    Intrinsics.checkNotNull(intent);
                    String action = intent.getAction();
                    if (action != null) {
                        int iHashCode = action.hashCode();
                        if (iHashCode == -1212195152) {
                            if (action.equals(SDKConstants.SELECT_CURRENT_INSTRUMENT)) {
                                int intExtra = intent.getIntExtra(SDKConstants.SELECTED_INSTRUMENT_INDEX, -1);
                                PaytmBaseView paytmBaseViewSelectCurrentInstrument = intExtra > -1 ? this.this$0.getInstrumentSelector().selectCurrentInstrument(intExtra) : this.this$0.getInstrumentSelector().selectNextInstrument();
                                InstrumentCallback callback = this.this$0.getCallback();
                                if (callback != null) {
                                    callback.instrumentSelected(paytmBaseViewSelectCurrentInstrument);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (iHashCode != 1250288496) {
                            if (iHashCode != 1674735974 || !action.equals(SDKConstants.OPEN_AUTO_INSTRUMENT_PPB_POSTPAID)) {
                                return;
                            }
                        } else if (!action.equals(SDKConstants.SELECT_NEXT_INSTRUMENT)) {
                            return;
                        }
                        String stringExtra = intent.getStringExtra(SDKConstants.SELECTED_INSTRUMENT);
                        if (ExtensionsKt.isNotNullNotBlank(stringExtra)) {
                            InstrumentSelector instrumentSelector = this.this$0.getInstrumentSelector();
                            Intrinsics.checkNotNull(stringExtra);
                            paytmBaseViewSelectNextInstrument = instrumentSelector.selectNextInstrument(stringExtra);
                        } else {
                            paytmBaseViewSelectNextInstrument = this.this$0.getInstrumentSelector().selectNextInstrument();
                        }
                        InstrumentCallback callback2 = this.this$0.getCallback();
                        if (callback2 != null) {
                            callback2.instrumentSelected(paytmBaseViewSelectNextInstrument);
                        }
                    }
                }
            }
        };
    }

    private final IntentFilter getIntentFilter() {
        return (IntentFilter) this.intentFilter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentFilter intentFilter_delegate$lambda$1() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.SELECT_CURRENT_INSTRUMENT);
        intentFilter.addAction(SDKConstants.SELECT_NEXT_INSTRUMENT);
        intentFilter.addAction(SDKConstants.OPEN_AUTO_INSTRUMENT_PPB_POSTPAID);
        return intentFilter;
    }

    private final void registerBroadcast() {
        if (this.registered) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(this.context).eLbhX59K(this.broadcastReceiver, getIntentFilter());
        this.registered = true;
    }

    public final InstrumentCallback getCallback() {
        return this.callback;
    }

    public final Application getContext() {
        return this.context;
    }

    public final InstrumentSelector getInstrumentSelector() {
        return this.instrumentSelector;
    }

    public final List<PaytmBaseView> getInstruments() {
        return this.instruments;
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public int getTotalInstrumentsSelected() {
        return this.instrumentSelector.getNumberOfInstrumentsSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void onCreate() {
        registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void onDestroy() {
        this.callback = null;
        unregisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void onPause() {
        unregisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void onResume() {
        registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void onStart() {
        registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void onStop() {
        unregisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void registerCallback(InstrumentCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @Override // net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager
    public void resetInstruments(ArrayList<PaytmBaseView> instruments) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        this.instrumentSelector.resetInstruments(instruments);
    }

    public final void setCallback(InstrumentCallback instrumentCallback) {
        this.callback = instrumentCallback;
    }

    public final void setInstrumentSelector(InstrumentSelector instrumentSelector) {
        Intrinsics.checkNotNullParameter(instrumentSelector, "<set-?>");
        this.instrumentSelector = instrumentSelector;
    }

    public final void unregisterBroadcast() {
        this.registered = false;
        aedbszp.MY3jR.aXYSYCVY(this.context).osx7Pl0E(this.broadcastReceiver);
    }
}
