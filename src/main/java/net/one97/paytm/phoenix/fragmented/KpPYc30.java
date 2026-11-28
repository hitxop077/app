package net.one97.paytm.phoenix.fragmented;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0003¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/phoenix/fragmented/KpPYc30;", "Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "onGetLayoutInflater", "(Landroid/os/Bundle;)Landroid/view/LayoutInflater;", "Lnozcevf/LNd998w;", "dNJwzjp3", "()Lnozcevf/LNd998w;", "onDestroy", "qfNLGfG", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KpPYc30 extends Db8eU7XV {

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.fragmented.KpPYc30$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KpPYc30 eszJ2B0a() {
            return new KpPYc30();
        }

        public Companion() {
        }
    }

    @Override // net.one97.paytm.phoenix.fragmented.Db8eU7XV
    public nozcevf.LNd998w dNJwzjp3() {
        if (getMContainerContext() == null) {
            Context contextRequireContext = requireContext();
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Bundle arguments = getArguments();
            aRmHkhV(new nozcevf.LNd998w(contextRequireContext, phoenixCommonUtils.hOK23P5(arguments != null ? arguments.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE) : false)));
        }
        return getMContainerContext();
    }

    @Override // net.one97.paytm.phoenix.fragmented.Db8eU7XV, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PhoenixManager.unRegisterAlwaysActiveReceiver("showPhoenixPopup", contextRequireContext);
    }

    @Override // net.one97.paytm.phoenix.fragmented.Db8eU7XV, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle savedInstanceState) {
        LayoutInflater layoutInflaterCloneInContext = super.onGetLayoutInflater(savedInstanceState).cloneInContext(dNJwzjp3());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    @Override // net.one97.paytm.phoenix.fragmented.Db8eU7XV, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 26 && i10 != 27 && (activity = getActivity()) != null) {
            activity.setRequestedOrientation(1);
        }
        super.onViewCreated(view, savedInstanceState);
        aNX6Tlo().pz7TsV.setBackgroundColor(0);
        aNX6Tlo().xINpNt2d.setBackgroundColor(0);
        if (pjQhqb().tV9jQB5()) {
            if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
                PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = getPhoenixContainerActivityViewModel();
                if (phoenixContainerActivityViewModel != null) {
                    phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.ShowStatusBar(false));
                    return;
                }
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || (window = activity2.getWindow()) == null) {
                return;
            }
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.getDecorView().setSystemUiVisibility(1280);
            window.setStatusBarColor(0);
        }
    }
}
