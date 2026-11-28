package net.one97.paytm.passbook.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.base.MY3jR;
import net.one97.paytm.passbook.base.VPBBaseViewModel;
import net.one97.paytm.passbook.utility.JQAVH;
import net.one97.storefront.utils.SFConstants;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\b'\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005:\u0001CB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH$¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\bH$¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\bH$¢\u0006\u0004\b\u0010\u0010\u0007J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H$¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00028\u0001H$¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0007J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00018\u00018\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u001fR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u00105\u001a\u00020\n8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\rR\u0014\u0010<\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001c\u0010B\u001a\u00020=8$@$X¤\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lnet/one97/paytm/passbook/base/XbU7b;", "Lnet/one97/paytm/passbook/base/VPBBaseViewModel;", "ViewModel", "Lnet/one97/paytm/passbook/base/MY3jR;", "State", "Lsd/HicDZW;", "<init>", "()V", "", "ekiPo", "Landroid/view/View;", SFConstants.VIEW, "initView", "(Landroid/view/View;)V", "initResultCallback", "initPods", "injectDependencies", "Lnet/one97/paytm/passbook/base/XbU7b$MY3jR;", "errorType", "handleError", "(Lnet/one97/paytm/passbook/base/XbU7b$MY3jR;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "state", "renderState", "(Lnet/one97/paytm/passbook/base/MY3jR;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "showSessionTimeoutScreen", "(Lcom/paytm/network/model/NetworkCustomError;)V", "currentState", "Lnet/one97/paytm/passbook/base/MY3jR;", "getCurrentState", "()Lnet/one97/paytm/passbook/base/MY3jR;", "setCurrentState", "LRa/RFQ3AA8;", "disposable", "LRa/RFQ3AA8;", "mView", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "getViewModel", "()Lnet/one97/paytm/passbook/base/VPBBaseViewModel;", "viewModel", "", "getLayoutId", "()I", "setLayoutId", "(I)V", "layoutId", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class XbU7b<ViewModel extends VPBBaseViewModel<State>, State extends net.one97.paytm.passbook.base.MY3jR> extends HicDZW {
    public static final int $stable = 8;
    private State currentState;
    private Ra.RFQ3AA8 disposable;
    protected View mView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public AAnYcst() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(net.one97.paytm.passbook.base.MY3jR mY3jR) {
            if (mY3jR != null) {
                XbU7b xbU7b = XbU7b.this;
                xbU7b.renderState(mY3jR);
                xbU7b.setCurrentState(mY3jR);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.passbook.base.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1721MY3jR extends MY3jR {
            public static final C1721MY3jR eszJ2B0a = new C1721MY3jR();

            public C1721MY3jR() {
                super(null);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ta.LNd998w {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            Ac.HicDZW.zDWsfFRp(it2);
        }
    }

    private final void ekiPo() {
        this.disposable = getViewModel().getStateBehaviorSubject().q1ORKN(Pa.AAnYcst.zDWsfFRp()).rJCQt16(new AAnYcst(), RFQ3AA8.njNibPNp);
    }

    public static /* synthetic */ void showSessionTimeoutScreen$default(XbU7b xbU7b, NetworkCustomError networkCustomError, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSessionTimeoutScreen");
        }
        if ((i10 & 1) != 0) {
            networkCustomError = null;
        }
        xbU7b.showSessionTimeoutScreen(networkCustomError);
    }

    public State getCurrentState() {
        return this.currentState;
    }

    public abstract int getLayoutId();

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public abstract ViewModel getViewModel();

    public abstract void handleError(MY3jR errorType);

    public abstract void initPods();

    public abstract void initResultCallback();

    public abstract void initView(View view);

    public abstract void injectDependencies();

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (net.one97.paytm.passbook.AAnYcst.dUI84()) {
            super.onAttach(context);
        } else {
            super.onAttach(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getWrapedContextWithRestring(context));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setMView(inflater.inflate(getLayoutId(), container, false));
        return getMView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Ra.RFQ3AA8 rfq3aa8 = this.disposable;
        if (rfq3aa8 != null && !rfq3aa8.isDisposed()) {
            rfq3aa8.dispose();
        }
        this.disposable = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView(getMView());
        initResultCallback();
        initPods();
        ekiPo();
    }

    public abstract void renderState(State state);

    public void setCurrentState(State state) {
        this.currentState = state;
    }

    public abstract void setLayoutId(int i10);

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final void showSessionTimeoutScreen(NetworkCustomError error) {
        JQAVH.rtsRj.pVONR3(requireActivity(), null, error, false, true);
    }
}
