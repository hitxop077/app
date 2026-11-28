package net.one97.paytm.passbook.v2.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0007J\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\u0004R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lnet/one97/paytm/passbook/v2/home/PassbookTabFragment;", "Lnet/one97/paytm/passbook/v2/home/ui/PassbookHomeFragmentV2;", "Lnet/one97/paytm/common/entity/home/ITabFragment;", "<init>", "()V", "", "isOpenedInHomeTab", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onHomeSettle", "onTabSelected", "", "url", "onDeeplink", "(Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "getStorefrontUIType", "()Ljava/lang/String;", "onBackPressed", "isCurrentFragment", "onForeGround", "(Z)V", "onTabReSelected", "Landroid/view/ViewStub;", "stub", "Landroid/view/ViewStub;", "mainView", "Landroid/view/View;", "isInitialised", "Z", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookTabFragment extends PassbookHomeFragmentV2 implements ITabFragment {
    public static final String TAG = "PassbookTabFragment";
    private boolean isInitialised;
    private View mainView;
    private ViewStub stub;
    public static final int $stable = 8;

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public String getStorefrontUIType() {
        return "v2";
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean isOpenedInHomeTab() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("pb_is_in_home_tab");
        }
        return false;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(VI3TfJlk.fragment_tab_passbook, container, false);
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onDeeplink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onHomeSettle() {
        if (this.stub == null) {
            View view = getView();
            this.stub = view != null ? (ViewStub) view.findViewById(U080F.pb_frag_stub) : null;
        }
        ViewStub viewStub = this.stub;
        this.mainView = viewStub != null ? viewStub.inflate() : null;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public RecyclerView onRVScroll() {
        return ITabFragment.DefaultImpls.onRVScroll(this);
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabSelected() {
        if (this.isInitialised) {
            return;
        }
        this.isInitialised = true;
        View view = this.mainView;
        if (view != null) {
            super.onViewCreated(view, null);
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabUnselected() {
        ITabFragment.DefaultImpls.onTabUnselected(this);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.stub = (ViewStub) view.findViewById(U080F.pb_frag_stub);
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public Fragment getFragment() {
        return this;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabReSelected() {
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onForeGround(boolean isCurrentFragment) {
    }
}
