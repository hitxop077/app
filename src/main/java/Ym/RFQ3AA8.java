package Ym;

import Ac.HicDZW;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.landingpage.databinding.SfDeeplinkFragmentBinding;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFBaseFragment;
import p229he.JQAVH;
import p229he.N1vNRFSd;
import p229he.W7Cnq5;
import p229he.XbU7b;
import p497q7.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u000eH\u0014¢\u0006\u0004\b \u0010\u0003J\u000f\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0018H\u0014¢\u0006\u0004\b$\u0010\u001aJ\u000f\u0010%\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001aJ\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0003J\u001b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u0010\u0003R\u0014\u00104\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00106¨\u0006A"}, d2 = {"LYm/RFQ3AA8;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "hideLoader", "", "isLoaderVisible", "()Z", "isHeaderSFSupported", "onBackPressSFSupported", "showErrorLayout", "showLoader", "showNoNetwork", "hideNoNetwork", "Lnet/one97/storefront/client/VRequestModel;", "getCustomVerticalRequestModel", "()Lnet/one97/storefront/client/VRequestModel;", "isCacheEnabled", "isDarkModeSupported", "Landroid/widget/LinearLayout;", "getFloatingNavContainer", "()Landroid/widget/LinearLayout;", "lF33E", "dxmdhl6", "oXxpXY", "", "title", "", "wPmIc", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "tGEOvI2", "njNibPNp", "Z", OAuthDataProviderImpl.IS_DARK_MODE, "vo5p9AUA", "Ljava/lang/String;", "gmzPK", "navigationUpEnabled", "Lnet/one97/paytm/landingpage/databinding/SfDeeplinkFragmentBinding;", "zYD7SXW6", "Lnet/one97/paytm/landingpage/databinding/SfDeeplinkFragmentBinding;", "binding", "xINpNt2d", "verticalName", "fdmP9GD", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends SFBaseFragment {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SfDeeplinkFragmentBinding binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final boolean isDarkMode = p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(getContext());

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean navigationUpEnabled = true;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String verticalName = "generic_storefront";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFDataObserver {
        public AAnYcst() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            String headingImageUrl = data.getHeadingImageUrl();
            if (headingImageUrl == null || headingImageUrl.length() == 0) {
                return;
            }
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = RFQ3AA8.this.binding;
            if (sfDeeplinkFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding = null;
            }
            TextView tvTitle = sfDeeplinkFragmentBinding.tvTitle;
            Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
            tvTitle.setVisibility(8);
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = RFQ3AA8.this.binding;
            if (sfDeeplinkFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding2 = null;
            }
            ImageUtility.loadBackgroundImageAsync(sfDeeplinkFragmentBinding2.ivTitleImage, RFQ3AA8.this.getContext(), data.getHeadingImageUrl(), "HOME", null);
        }
    }

    /* JADX INFO: renamed from: Ym.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(String str, String str2, boolean z10, String verticalName, boolean z11) {
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", str);
            bundle.putString("title", str2);
            bundle.putBoolean("backbtn", z10);
            bundle.putString("vertical", verticalName);
            bundle.putBoolean("is_right_view_pager", z11);
            rfq3aa8.setArguments(bundle);
            return rfq3aa8;
        }

        public Companion() {
        }
    }

    public static final void oBgel(RFQ3AA8 rfq3aa8, View view) {
        FragmentActivity activity = rfq3aa8.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void zECWbFJ(Context context, RFQ3AA8 rfq3aa8, View view) {
        if (Lx1jI.eGN7m5(context)) {
            rfq3aa8.getParentFragmentManager().rtsRj().uYRSwDm(rfq3aa8).zPJpxWz();
            rfq3aa8.getParentFragmentManager().rtsRj().rjljd6i(rfq3aa8).zPJpxWz();
        }
    }

    public final void dxmdhl6() {
        String string;
        Bundle arguments = getArguments();
        this.title = arguments != null ? arguments.getString("title") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("vertical")) == null) {
            string = "generic_storefront";
        }
        this.verticalName = string;
        Bundle arguments3 = getArguments();
        this.navigationUpEnabled = arguments3 != null ? arguments3.getBoolean("backbtn") : true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public VRequestModel getCustomVerticalRequestModel() {
        return new VRequestModel(null, false, this.isDarkMode ? SFConstants.SF_DARK_COLOR_CONSTANT : "#F5F5F5");
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new AAnYcst();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public LinearLayout getFloatingNavContainer() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        return sfDeeplinkFragmentBinding.accFloatingNavContainer;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        RecyclerView rvSfWidgets = sfDeeplinkFragmentBinding.rvSfWidgets;
        Intrinsics.checkNotNullExpressionValue(rvSfWidgets, "rvSfWidgets");
        return rvSfWidgets;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        sfDeeplinkFragmentBinding.pbLoading.setVisibility(8);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = null;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        sfDeeplinkFragmentBinding.rvSfWidgets.setVisibility(0);
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding3 = this.binding;
        if (sfDeeplinkFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            sfDeeplinkFragmentBinding2 = sfDeeplinkFragmentBinding3;
        }
        sfDeeplinkFragmentBinding2.noNetworkLayout.setVisibility(8);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isDarkModeSupported() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isHeaderSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        return sfDeeplinkFragmentBinding.pbLoading.getVisibility() == 0;
    }

    public final void lF33E() {
        Bundle arguments = getArguments();
        if (arguments != null ? arguments.getBoolean("is_right_view_pager", false) : false) {
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = null;
            if (sfDeeplinkFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding = null;
            }
            ViewGroup.LayoutParams layoutParams = sfDeeplinkFragmentBinding.viewActionBar.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = LNd998w.osx7Pl0E(20);
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding3 = this.binding;
            if (sfDeeplinkFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                sfDeeplinkFragmentBinding2 = sfDeeplinkFragmentBinding3;
            }
            sfDeeplinkFragmentBinding2.viewActionBar.setLayoutParams(layoutParams2);
        }
    }

    public final void oXxpXY() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = null;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        sfDeeplinkFragmentBinding.tvTitle.setText(wPmIc(this.title));
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding3 = this.binding;
        if (sfDeeplinkFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding3 = null;
        }
        sfDeeplinkFragmentBinding3.ivBack.setVisibility(this.navigationUpEnabled ? 0 : 8);
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding4 = this.binding;
        if (sfDeeplinkFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            sfDeeplinkFragmentBinding2 = sfDeeplinkFragmentBinding4;
        }
        sfDeeplinkFragmentBinding2.ivBack.setOnClickListener(new View.OnClickListener() { // from class: Ym.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.oBgel(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBindingInflate = SfDeeplinkFragmentBinding.inflate(inflater, container, false);
        this.binding = sfDeeplinkFragmentBindingInflate;
        if (sfDeeplinkFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBindingInflate = null;
        }
        View root = sfDeeplinkFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        FragmentActivity activity;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (Build.VERSION.SDK_INT < 35 && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setBackgroundDrawable(null);
        }
        dxmdhl6();
        lF33E();
        tGEOvI2();
        oXxpXY();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        sfDeeplinkFragmentBinding.rvSfWidgets.setVisibility(4);
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = this.binding;
        if (sfDeeplinkFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding2 = null;
        }
        sfDeeplinkFragmentBinding2.noNetworkLayout.setVisibility(0);
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding3 = this.binding;
        if (sfDeeplinkFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding3 = null;
        }
        View view = sfDeeplinkFragmentBinding3.noNetworkLayout;
        ((ImageView) view.findViewById(W7Cnq5.no_network_img)).setImageDrawable(null);
        ((TextView) view.findViewById(W7Cnq5.no_network_title)).setText("");
        int i10 = W7Cnq5.retry_network;
        ((TextView) view.findViewById(i10)).setText("");
        ((TextView) view.findViewById(i10)).setBackground(null);
        ((TextView) view.findViewById(W7Cnq5.no_network_msg)).setText(getString(JQAVH.some_went_wrong));
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        sfDeeplinkFragmentBinding.pbLoading.setVisibility(0);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = null;
        if (sfDeeplinkFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding = null;
        }
        sfDeeplinkFragmentBinding.rvSfWidgets.setVisibility(4);
        SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding3 = this.binding;
        if (sfDeeplinkFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkFragmentBinding3 = null;
        }
        sfDeeplinkFragmentBinding3.noNetworkLayout.setVisibility(0);
        int i10 = XbU7b.ic_no_internet_light;
        if (this.isDarkMode) {
            i10 = XbU7b.ic_no_internet_dark;
        }
        final Context context = getContext();
        if (context != null) {
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRE13FQ6 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(i10), null, 2, null).e13FQ6(true);
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding4 = this.binding;
            if (sfDeeplinkFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding4 = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRE13FQ6, (ImageView) sfDeeplinkFragmentBinding4.noNetworkLayout.findViewById(W7Cnq5.no_network_img), null, 2, null);
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding5 = this.binding;
            if (sfDeeplinkFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                sfDeeplinkFragmentBinding2 = sfDeeplinkFragmentBinding5;
            }
            ((TextView) sfDeeplinkFragmentBinding2.noNetworkLayout.findViewById(W7Cnq5.retry_network)).setOnClickListener(new View.OnClickListener() { // from class: Ym.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.zECWbFJ(context, this, view);
                }
            });
        }
    }

    public final void tGEOvI2() {
        FragmentActivity activity;
        Context context = getContext();
        if (context != null) {
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding = this.binding;
            if (sfDeeplinkFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding = null;
            }
            TextView textView = sfDeeplinkFragmentBinding.tvTitle;
            ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
            int i10 = p229he.LNd998w.black;
            textView.setTextColor(rOakya.resolveColor(context, i10, null, false));
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding2 = this.binding;
            if (sfDeeplinkFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding2 = null;
            }
            sfDeeplinkFragmentBinding2.ivBack.setColorFilter(ROakya.ICON_NEUTRAL_STRONG.resolveColor(context, i10, null, false));
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding3 = this.binding;
            if (sfDeeplinkFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding3 = null;
            }
            sfDeeplinkFragmentBinding3.deeplinkFragmentContainer.setBackgroundColor(ROakya.SURFACE_4.resolveColor(context, p229he.LNd998w.white, null, false));
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding4 = this.binding;
            if (sfDeeplinkFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding4 = null;
            }
            ((TextView) sfDeeplinkFragmentBinding4.noNetworkLayout.findViewById(W7Cnq5.no_network_title)).setTextColor(rOakya.resolveColor(context, p229he.LNd998w.color_1d2f54, null, false));
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding5 = this.binding;
            if (sfDeeplinkFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding5 = null;
            }
            ((TextView) sfDeeplinkFragmentBinding5.noNetworkLayout.findViewById(W7Cnq5.no_network_msg)).setTextColor(rOakya.resolveColor(context, p229he.LNd998w.selector_blue_grey, null, false));
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding6 = this.binding;
            if (sfDeeplinkFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding6 = null;
            }
            View view = sfDeeplinkFragmentBinding6.noNetworkLayout;
            int i11 = W7Cnq5.retry_network;
            TextView textView2 = (TextView) view.findViewById(i11);
            ROakya rOakya2 = ROakya.TEXT_PRIMARY_MEDIUM;
            int i12 = p229he.LNd998w.color_00b9f5;
            textView2.setTextColor(rOakya2.resolveColor(context, i12, null, false));
            SfDeeplinkFragmentBinding sfDeeplinkFragmentBinding7 = this.binding;
            if (sfDeeplinkFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                sfDeeplinkFragmentBinding7 = null;
            }
            TextView textView3 = (TextView) sfDeeplinkFragmentBinding7.noNetworkLayout.findViewById(i11);
            textView3.setTextColor(rOakya2.resolveColor(context, i12, null, false));
            Drawable background = textView3.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(N1vNRFSd.dimen_1dp), rOakya2.resolveColor(context, i12, null, false));
            textView3.setBackground(gradientDrawable);
            if (!this.isDarkMode || (activity = getActivity()) == null) {
                return;
            }
            Window window = activity.getWindow();
            window.setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, p229he.LNd998w.color_dark_surface_1));
            ZIAa4n.aXYSYCVY(window, window.getDecorView()).ivfTYNl(false);
        }
    }

    public final CharSequence wPmIc(String title) {
        String string = null;
        try {
            Resources resources = getResources();
            Context context = getContext();
            string = getString(resources.getIdentifier(title, "string", context != null ? context.getPackageName() : null));
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
        return string != null ? string : title;
    }
}
