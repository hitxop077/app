package Ll;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import fc6oya3h.XbU7b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"LLl/LNd998w;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "isVisibleToUser", "", "setUserVisibleHint", "(Z)V", "onResume", "dxmdhl6", "", "delay", "k1LND7E1", "(I)V", "njNibPNp", "Z", "isFragmentLoaded", "Lcom/airbnb/lottie/LottieAnimationView;", "vo5p9AUA", "Lcom/airbnb/lottie/LottieAnimationView;", "loadingDots", "Landroid/widget/RelativeLayout;", "gmzPK", "Landroid/widget/RelativeLayout;", "getMProgressView", "()Landroid/widget/RelativeLayout;", "setMProgressView", "(Landroid/widget/RelativeLayout;)V", "mProgressView", "zYD7SXW6", "I", "fragmentLoadingTrialCount", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LNd998w extends Fragment {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RelativeLayout mProgressView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isFragmentLoaded;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LottieAnimationView loadingDots;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int fragmentLoadingTrialCount;

    public static final void lF33E(final LNd998w lNd998w, Fragment fragment, Handler handler) {
        if (!lNd998w.getUserVisibleHint() || lNd998w.isFragmentLoaded) {
            return;
        }
        lNd998w.fragmentLoadingTrialCount++;
        if (!lNd998w.isAdded()) {
            if (lNd998w.fragmentLoadingTrialCount < 3) {
                handler.postDelayed(new Runnable() { // from class: Ll.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        LNd998w.wPmIc(this.njNibPNp);
                    }
                }, 1000L);
                return;
            }
            return;
        }
        lNd998w.isFragmentLoaded = true;
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            arguments.putBoolean("is_selected_in_tabs", true);
        }
        fragment.setArguments(arguments);
        lNd998w.getChildFragmentManager().rtsRj().aXYSYCVY(VVpVRy.container_frame, fragment).qLLw0g();
        lNd998w.k1LND7E1(10);
    }

    public static final void mEx3H(LNd998w lNd998w) {
        AL02fFI.sgXstV(8, lNd998w.mProgressView);
        AL02fFI.sVizei(lNd998w.loadingDots);
    }

    public static final void wPmIc(LNd998w lNd998w) {
        lNd998w.onResume();
    }

    public final void dxmdhl6() {
        AL02fFI.fIz14cTt(this.loadingDots);
        AL02fFI.sgXstV(0, this.mProgressView);
    }

    public final void k1LND7E1(int delay) {
        new Handler().postDelayed(new Runnable() { // from class: Ll.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.mEx3H(this.njNibPNp);
            }
        }, delay);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(SFMiYa.fragment_lazy_loader, container, false);
        View viewFindViewById = viewInflate.findViewById(VVpVRy.progress_view);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.mProgressView = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(VVpVRy.loading_threedots);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        this.loadingDots = (LottieAnimationView) viewFindViewById2;
        dxmdhl6();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Bundle arguments;
        if (!getUserVisibleHint()) {
            super.onResume();
            return;
        }
        if (!this.isFragmentLoaded && (arguments = getArguments()) != null) {
            int i10 = arguments.getInt("fragment_position", 0);
            if (getActivity() instanceof Ml.N1vNRFSd) {
                XbU7b activity = getActivity();
                Intrinsics.checkNotNull(activity, unxpZGuGQEiNMG.GxJCtnQUpaxir);
                final Fragment fragmentAhxwvx7 = ((Ml.N1vNRFSd) activity).ahxwvx7(i10);
                if (fragmentAhxwvx7 != null) {
                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() { // from class: Ll.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.lF33E(this.njNibPNp, fragmentAhxwvx7, handler);
                        }
                    }, 300L);
                }
            }
        }
        super.onResume();
    }
}
