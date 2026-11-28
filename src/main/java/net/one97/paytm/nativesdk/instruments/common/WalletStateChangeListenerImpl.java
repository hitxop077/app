package net.one97.paytm.nativesdk.instruments.common;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.listeners.WalletStateChangeListener;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0011\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\r\u001a\u00020\fX\u0096\u000f¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/WalletStateChangeListenerImpl;", "Lnet/one97/paytm/nativesdk/common/listeners/WalletStateChangeListener;", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "baseActivityListener", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "getBaseActivityListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "onWalletStateChange", "", "updateHelper", "context", "Landroidx/appcompat/app/AppCompatActivity;", "mContext", "getMContext", "()Landroidx/appcompat/app/AppCompatActivity;", "setMContext", "(Landroidx/appcompat/app/AppCompatActivity;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletStateChangeListenerImpl implements WalletStateChangeListener, BaseActivityListener {
    public static final int $stable = 8;
    private final BaseActivityListener baseActivityListener;

    public WalletStateChangeListenerImpl(BaseActivityListener baseActivityListener) {
        Intrinsics.checkNotNullParameter(baseActivityListener, "baseActivityListener");
        this.baseActivityListener = baseActivityListener;
    }

    public final BaseActivityListener getBaseActivityListener() {
        return this.baseActivityListener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public AppCompatActivity getMContext() {
        return this.baseActivityListener.getMContext();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.WalletStateChangeListener
    public void onWalletStateChange() {
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti instanceof BaseInstrumentSheet) {
                ((BaseInstrumentSheet) fragmentIQPti).onWalletStateChange();
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void setMContext(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.baseActivityListener.setMContext(appCompatActivity);
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void updateHelper(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.baseActivityListener.updateHelper(context);
    }
}
