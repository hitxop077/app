package com.paytmbank.walletnew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00060\u0001j\u0002`\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u000e2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010 \u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u001e\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/paytmbank/walletnew/RQTZZt00;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "Lcom/paytmbank/walletnew/walletlibalias/WalletStoreFrontGAHandler;", "gaHandler", "catQJwg", "(Lnet/one97/storefront/common/StoreFrontGAHandler;)V", "njNibPNp", "Landroid/view/View;", "mRootView", "", "vo5p9AUA", "Ljava/lang/String;", "WIDGETS_VIEWS", "gmzPK", "KEY_CLASS_NAME", "zYD7SXW6", "classNameForAnalytics", "xINpNt2d", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "Landroidx/recyclerview/widget/RecyclerView;", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView;", "sfRecyclerView", "vskcqLTQ", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RQTZZt00 extends W8ZYB {

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView sfRecyclerView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mRootView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public StoreFrontGAHandler gaHandler;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String WIDGETS_VIEWS = "widgetsViews";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String KEY_CLASS_NAME = "className";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String classNameForAnalytics = "P2B";

    /* JADX INFO: renamed from: com.paytmbank.walletnew.RQTZZt00$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RQTZZt00 eszJ2B0a(List views, String screenName) {
            Intrinsics.checkNotNullParameter(views, "views");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            RQTZZt00 rQTZZt00 = new RQTZZt00();
            Bundle bundle = new Bundle();
            bundle.putSerializable(rQTZZt00.WIDGETS_VIEWS, (Serializable) views);
            bundle.putString(rQTZZt00.KEY_CLASS_NAME, screenName);
            rQTZZt00.setArguments(bundle);
            return rQTZZt00;
        }

        public Companion() {
        }
    }

    public final void catQJwg(StoreFrontGAHandler gaHandler) {
        Intrinsics.checkNotNullParameter(gaHandler, "gaHandler");
        this.gaHandler = gaHandler;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(this.WIDGETS_VIEWS);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.List<net.one97.storefront.modal.sfcommon.View>");
            List list = (List) serializable;
            RecyclerView recyclerView = this.sfRecyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            }
            OmqZlU omqZlU = new OmqZlU(this.gaHandler);
            RecyclerView recyclerView2 = this.sfRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(omqZlU);
            }
            omqZlU.rjljd6i(list);
            String string = arguments.getString(this.KEY_CLASS_NAME);
            if (string != null) {
                this.classNameForAnalytics = string;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.fragment_p2b_ad_slot, container, false);
        this.mRootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewInflate = null;
        }
        this.sfRecyclerView = (RecyclerView) viewInflate.findViewById(IN53Wicu.sfrv);
        View view = this.mRootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        return null;
    }
}
