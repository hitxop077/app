package net.one97.paytm.oauth.sprint.login.handoff;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.storefront.utils.SFConstants;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/oauth/sprint/login/handoff/W7Cnq5;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "root", "ekiPo", "(Landroid/view/View;)V", "njNibPNp", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 extends Fragment {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.handoff.W7Cnq5$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a() {
            return new W7Cnq5();
        }

        public Companion() {
        }
    }

    public final void ekiPo(View root) {
        Integer numZDWsfFRp;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        p714xg.AAnYcst aAnYcst = p714xg.AAnYcst.eszJ2B0a;
        boolean zEszJ2B0a = aAnYcst.eszJ2B0a(contextRequireContext);
        Integer numZDWsfFRp2 = aAnYcst.zDWsfFRp(contextRequireContext, "background.surface1");
        if (numZDWsfFRp2 != null) {
            int iIntValue = numZDWsfFRp2.intValue();
            root.setBackgroundColor(iIntValue);
            TextView textView = (TextView) root.findViewById(VI3TfJlk.oauth_native_landing_success_title);
            if (textView != null && (numZDWsfFRp = aAnYcst.zDWsfFRp(contextRequireContext, "text.neutralStrong")) != null) {
                textView.setTextColor(numZDWsfFRp.intValue());
            }
            activity.getWindow().setStatusBarColor(iIntValue);
            if (Build.VERSION.SDK_INT >= 26) {
                activity.getWindow().setNavigationBarColor(iIntValue);
            }
            PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(activity.getWindow(), activity.getWindow().getDecorView());
            pxxW8Q1AXYSYCVY.ivfTYNl(!zEszJ2B0a);
            pxxW8Q1AXYSYCVY.zDWsfFRp(!zEszJ2B0a);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(Gyx10a.native_login_landing_setting_up_fragment, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ekiPo(view);
        OAuthUtils.jNLC3lHE((LottieAnimationView) view.findViewById(VI3TfJlk.lottie_view_id));
    }
}
