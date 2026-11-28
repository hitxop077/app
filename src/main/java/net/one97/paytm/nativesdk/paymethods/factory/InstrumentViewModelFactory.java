package net.one97.paytm.nativesdk.paymethods.factory;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import giothpj5.MY3jR;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.paytm.nativesdk.paymethods.listeners.CashierInstrumentListner;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnPayMethodSelectedListener;
import net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/factory/InstrumentViewModelFactory;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;", "payMethodSelectedListener", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "mBottomSheetChangeListener", "", "isDisableInstrument", "", "mPaymentMode", "Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;", "cashierInstrumentListner", "Landroid/app/Application;", "context", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;ZLjava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;Landroid/app/Application;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;", "getPayMethodSelectedListener", "()Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;", "setPayMethodSelectedListener", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;)V", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Z", "Ljava/lang/String;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final int $stable = 8;
    private final CashierInstrumentListner cashierInstrumentListner;
    private final Application context;
    private boolean isDisableInstrument;
    private final OnBottomSheetChangeListener mBottomSheetChangeListener;
    private String mPaymentMode;
    private OnPayMethodSelectedListener payMethodSelectedListener;

    public InstrumentViewModelFactory(OnPayMethodSelectedListener onPayMethodSelectedListener, OnBottomSheetChangeListener mBottomSheetChangeListener, boolean z10, String mPaymentMode, CashierInstrumentListner cashierInstrumentListner, Application context) {
        Intrinsics.checkNotNullParameter(mBottomSheetChangeListener, "mBottomSheetChangeListener");
        Intrinsics.checkNotNullParameter(mPaymentMode, "mPaymentMode");
        Intrinsics.checkNotNullParameter(cashierInstrumentListner, "cashierInstrumentListner");
        Intrinsics.checkNotNullParameter(context, "context");
        this.payMethodSelectedListener = onPayMethodSelectedListener;
        this.mBottomSheetChangeListener = mBottomSheetChangeListener;
        this.isDisableInstrument = z10;
        this.mPaymentMode = mPaymentMode;
        this.cashierInstrumentListner = cashierInstrumentListner;
        this.context = context;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(Class cls, MY3jR mY3jR) {
        return super.create(cls, mY3jR);
    }

    public final Application getContext() {
        return this.context;
    }

    public final OnPayMethodSelectedListener getPayMethodSelectedListener() {
        return this.payMethodSelectedListener;
    }

    public final void setPayMethodSelectedListener(OnPayMethodSelectedListener onPayMethodSelectedListener) {
        this.payMethodSelectedListener = onPayMethodSelectedListener;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(InstrumentSheetViewModel.class)) {
            return new InstrumentSheetViewModel(this.payMethodSelectedListener, this.mBottomSheetChangeListener, this.isDisableInstrument, this.mPaymentMode, this.cashierInstrumentListner, this.context);
        }
        throw new RuntimeException("View Model Not Defined");
    }
}
