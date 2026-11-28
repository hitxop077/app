package net.one97.paytm.common.entity.home;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000bH&J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0010H&J\b\u0010\u0013\u001a\u00020\u0003H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/common/entity/home/ITabFragment;", "", "setArguments", "", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "getArguments", "onHomeSettle", "onTabSelected", "onDeeplink", "url", "", "getFragment", "Landroidx/fragment/app/Fragment;", "getStorefrontUIType", "onBackPressed", "", "onForeGround", "isCurrentFragment", "onTabReSelected", "onRVScroll", "Landroidx/recyclerview/widget/RecyclerView;", "onTabUnselected", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITabFragment {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean onBackPressed(ITabFragment iTabFragment) {
            return false;
        }

        public static RecyclerView onRVScroll(ITabFragment iTabFragment) {
            return null;
        }

        public static void onTabUnselected(ITabFragment iTabFragment) {
            System.out.getClass();
        }
    }

    Bundle getArguments();

    Fragment getFragment();

    String getStorefrontUIType();

    boolean onBackPressed();

    void onDeeplink(String url);

    void onForeGround(boolean isCurrentFragment);

    void onHomeSettle();

    RecyclerView onRVScroll();

    void onTabReSelected();

    void onTabSelected();

    void onTabUnselected();

    void setArguments(Bundle bundle);
}
