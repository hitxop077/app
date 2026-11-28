package net.one97.paytm.phoenix.error;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010#\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J?\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2&\u0010)\u001a\"\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0'j\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c`(H\u0002¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u001cH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u0010\u0003J\u0017\u00105\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u00106R(\u0010?\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b>\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010AR\u0018\u0010L\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010AR\u0018\u0010N\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010AR\u0018\u0010P\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010AR\u0018\u0010S\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR!\u0010Y\u001a\b\u0018\u00010TR\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010E\u001a\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lnet/one97/paytm/phoenix/error/SFMiYa;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "", "Lnet/one97/paytm/phoenix/error/GU39Hcg;", "dxmdhl6", "()Ljava/util/Map;", "errorType", "Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;", "retryModel", "zQo6G", "(Ljava/lang/Integer;Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "errorImage", "", "topErrorText", "bottomErrorText", "errorMessage", "Landroid/app/Activity;", "activity", "errorData", "nZA6mbkU", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;Lnet/one97/paytm/phoenix/error/GU39Hcg;Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "Lnet/one97/paytm/phoenix/analytics/RFQ3AA8;", "loadErrorData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", Item.CTA_URL_TYPE_MAP, "lF33E", "(Lnet/one97/paytm/phoenix/analytics/RFQ3AA8;Ljava/util/HashMap;)V", "eYV4OT", "(Landroid/app/Activity;Lnet/one97/paytm/phoenix/error/GU39Hcg;Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "eventLabel2", "awwDYus", "(Ljava/lang/String;Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "evenLabel2", "kizXFy", "(Ljava/lang/String;)V", "ncaY0ovd", "zECWbFJ", "(Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "LLi/HicDZW;", "njNibPNp", "LLi/HicDZW;", "oXxpXY", "()LLi/HicDZW;", "eKMa02P", "(LLi/HicDZW;)V", "getBinding$phoenix_release$annotations", "binding", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "gmzPK", "Lkotlin/Lazy;", "oBgel", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "zYD7SXW6", "categoryId", "xINpNt2d", "deepLinkUri", "fdmP9GD", "appID", "vskcqLTQ", "source", "pz7TsV", "Landroid/os/Bundle;", "internalErrorBundle", "LYi/O5Z56VT6$MY3jR;", "LYi/O5Z56VT6;", "dNE3s", "getContainerData", "()LYi/O5Z56VT6$MY3jR;", "containerData", "i2VlO", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa extends p562sd.HicDZW {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy containerData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String appID;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy phoenixViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.HicDZW binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Bundle internalErrorBundle;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String deepLinkUri;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String categoryId;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.error.SFMiYa$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMiYa eszJ2B0a(Bundle bundle) {
            SFMiYa sFMiYa = new SFMiYa();
            sFMiYa.setArguments(bundle);
            return sFMiYa;
        }

        public Companion() {
        }
    }

    public SFMiYa() {
        String simpleName = SFMiYa.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logTag = simpleName;
        this.phoenixViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.yhZm6(this.njNibPNp);
            }
        });
        this.containerData = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.wPmIc(this.njNibPNp);
            }
        });
    }

    private final PhoenixViewModel oBgel() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final void sxFvHXY(SFMiYa sFMiYa, PhoenixRetryModel phoenixRetryModel, String str, View view) {
        Resources resources;
        Object objM429constructorimpl;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(sFMiYa.logTag, "showRetryButton: Retry button clicked");
        if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(sFMiYa.getContext())) {
            ycaGN.eszJ2B0a(sFMiYa.logTag, "showRetryButton: Network not available, showing toast");
            FragmentActivity activity = sFMiYa.getActivity();
            FragmentActivity activity2 = sFMiYa.getActivity();
            Toast.makeText(activity, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
            return;
        }
        ycaGN.eszJ2B0a(sFMiYa.logTag, "showRetryButton: Network available, proceeding with retry");
        if (sFMiYa.oBgel().isContainerTypeFragment$phoenix_release()) {
            ycaGN.eszJ2B0a(sFMiYa.logTag, "showRetryButton: Container is fragment, calling retry via ViewModel");
            sFMiYa.oBgel().onRetryClicked(phoenixRetryModel);
        } else {
            ycaGN.eszJ2B0a(sFMiYa.logTag, "showRetryButton: Container is activity, reloading landing URL");
            if (sFMiYa.isAdded()) {
                FragmentManager parentFragmentManager = sFMiYa.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
                if (!parentFragmentManager.ixFdeR() && !parentFragmentManager.tV9jQB5()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(parentFragmentManager.rtsRj().rtsRj(sFMiYa).zPJpxWz()));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (thM432exceptionOrNullimpl != null) {
                        YcaGN.eszJ2B0a.eLbhX59K(sFMiYa.logTag, "remove error fragment failed", thM432exceptionOrNullimpl);
                    }
                }
            }
            sFMiYa.oBgel().reloadLandingURL();
        }
        sFMiYa.kizXFy(str);
    }

    public static final void tGEOvI2(SFMiYa sFMiYa, PhoenixRetryModel phoenixRetryModel, View view) {
        sFMiYa.oBgel().handleBackButton$phoenix_release(phoenixRetryModel);
    }

    public static final Yi.O5Z56VT6.MY3jR wPmIc(SFMiYa sFMiYa) {
        PhoenixViewModel phoenixViewModelOBgel = sFMiYa.oBgel();
        if (phoenixViewModelOBgel != null) {
            return phoenixViewModelOBgel.getPhoenixContainerData();
        }
        return null;
    }

    public static final void xdu68(Activity activity, SFMiYa sFMiYa, PhoenixRetryModel phoenixRetryModel, View view) {
        if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(activity)) {
            Resources resources = activity.getResources();
            Toast.makeText(activity, resources != null ? resources.getString(XR9Xco.jr_mini_apps_no_internet_connectivity) : null, 1).show();
            return;
        }
        if (sFMiYa.oBgel().isContainerTypeFragment$phoenix_release()) {
            sFMiYa.oBgel().onRetryClicked(phoenixRetryModel);
            return;
        }
        Bundle bundle = sFMiYa.internalErrorBundle;
        String string = bundle != null ? bundle.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null;
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "api error:" + string);
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDeepLinkHandlerProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider = (PhoenixDeepLinkHandlerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixDeepLinkHandlerProvider != null) {
            phoenixDeepLinkHandlerProvider.handleDeeplink(activity, string);
        }
        sFMiYa.oBgel().finishActivity(true);
    }

    public static final PhoenixViewModel yhZm6(SFMiYa sFMiYa) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(sFMiYa));
    }

    public final void awwDYus(final String eventLabel2, final PhoenixRetryModel retryModel) {
        Resources resources;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.logTag, "showRetryButton: Setting up retry button eventLabel2=" + eventLabel2);
        oXxpXY().vo5p9AUA.setVisibility(0);
        PaytmButton paytmButton = oXxpXY().vo5p9AUA;
        FragmentActivity activity = getActivity();
        paytmButton.setText((activity == null || (resources = activity.getResources()) == null) ? null : resources.getString(XR9Xco.error_text_retry));
        ycaGN.eszJ2B0a(this.logTag, "showRetryButton: Retry button configured and visible");
        oXxpXY().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.error.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.sxFvHXY(this.njNibPNp, retryModel, eventLabel2, view);
            }
        });
    }

    public final Map dxmdhl6() {
        Pair pair = TuplesKt.to(1, new GU39Hcg(net.one97.paytm.phoenix.O5Z56VT6.ph5_error_image_no_access, XR9Xco.error_heading_one_aid_not_whitelisted_otherUseCase, XR9Xco.error_heading_two_aid_not_whitelisted_otherUseCase, "Incorrect Deeplink/AID does not exist", "The AID " + this.appID + " is not whitelisted", null, 32, null));
        int i10 = net.one97.paytm.phoenix.O5Z56VT6.ph5_error_image_something_went_wrong;
        Pair pair2 = TuplesKt.to(2, new GU39Hcg(i10, XR9Xco.error_heading_one_aid_not_whitelisted, XR9Xco.error_heading_two_aid_not_whitelisted, "Incorrect Deeplink/AID does not exist", "Incorrect Deeplink/AID does not exist", "An error screen is encountered. Double tap to go back"));
        Pair pair3 = TuplesKt.to(5, new GU39Hcg(net.one97.paytm.phoenix.O5Z56VT6.ph5_error_image_network_error, XR9Xco.error_heading_one_network_error, XR9Xco.error_heading_two_network_error, "Network Error", "Network Error", "An error screen is encountered. Double tap to go back"));
        int i11 = net.one97.paytm.phoenix.O5Z56VT6.ph5_error_image_url_loading_error;
        int i12 = XR9Xco.error_heading_one_url_error;
        int i13 = XR9Xco.error_heading_two_load_page;
        return MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(4, new GU39Hcg(i11, i12, i13, "Url Loading Failed", "The url is not getting loaded", null, 32, null)), TuplesKt.to(8, new GU39Hcg(i11, i12, i13, "Ssl_Error", "The url is not getting loaded", null, 32, null)), TuplesKt.to(6, new GU39Hcg(i10, i12, XR9Xco.error_heading_two_url_error, "GetAppDetails API Failed/Server Error", "GetAppDetails API Failed/Server Error", "An error screen is encountered. Double tap to go back")), TuplesKt.to(7, new GU39Hcg(net.one97.paytm.phoenix.O5Z56VT6.ph5_error_image_timeout, XR9Xco.error_heading_one_timeout, XR9Xco.error_heading_two_timeout, "Timeout Error", "Timeout Error", null, 32, null)));
    }

    public final void eKMa02P(Li.HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<set-?>");
        this.binding = hicDZW;
    }

    public final void eYV4OT(final Activity activity, GU39Hcg errorData, final PhoenixRetryModel retryModel) {
        Li.HicDZW hicDZWOXxpXY = oXxpXY();
        hicDZWOXxpXY.zYD7SXW6.setContentDescription(errorData.zDWsfFRp());
        hicDZWOXxpXY.vo5p9AUA.setVisibility(0);
        hicDZWOXxpXY.vo5p9AUA.setText(activity.getResources().getString(XR9Xco.error_text_try_again));
        oXxpXY().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.error.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.xdu68(activity, this, retryModel, view);
            }
        });
    }

    public final void kizXFy(String evenLabel2) {
        net.one97.paytm.phoenix.N1vNRFSd phoenixContainerAnalytics$phoenix_release;
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("Offline Experience", "Mini App - Offline Experience", oBgel().getPhoenixContainerData().aNB31q());
        w7Cnq5.aXYSYCVY("Retry Clicked");
        String str = this.appID;
        if (str != null) {
            w7Cnq5.eLbhX59K(str);
        }
        w7Cnq5.osx7Pl0E(evenLabel2);
        PhoenixViewModel phoenixViewModelOBgel = oBgel();
        if (phoenixViewModelOBgel == null || (phoenixContainerAnalytics$phoenix_release = phoenixViewModelOBgel.getPhoenixContainerAnalytics$phoenix_release()) == null) {
            return;
        }
        phoenixContainerAnalytics$phoenix_release.dUI84(w7Cnq5);
    }

    public final void lF33E(net.one97.paytm.phoenix.analytics.RFQ3AA8 loadErrorData, HashMap map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Bundle arguments = getArguments();
        jSONObject.put("errorCode", arguments != null ? Integer.valueOf(arguments.getInt("webViewErrorCode")) : null);
        Bundle arguments2 = getArguments();
        jSONObject.put("errorMessage", arguments2 != null ? arguments2.getString("webViewErrorDescription") : null);
        Bundle arguments3 = getArguments();
        loadErrorData.q1ORKN(arguments3 != null ? Integer.valueOf(arguments3.getInt("webViewErrorCode")) : null);
        Bundle arguments4 = getArguments();
        loadErrorData.uTIfLNK0(arguments4 != null ? arguments4.getString("webViewErrorDescription") : null);
        map.put("customMessage", jSONObject.toString());
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String str = this.logTag;
        Bundle arguments5 = getArguments();
        ycaGN.eszJ2B0a(str, "fragment arguments errorCode: " + (arguments5 != null ? Integer.valueOf(arguments5.getInt("webViewErrorCode")) : null));
        String str2 = this.logTag;
        Bundle arguments6 = getArguments();
        ycaGN.eszJ2B0a(str2, "fragment arguments description: " + (arguments6 != null ? arguments6.getString("webViewErrorDescription") : null));
    }

    public final void nZA6mbkU(int errorType, int errorImage, String topErrorText, String bottomErrorText, String errorMessage, Activity activity, GU39Hcg errorData, PhoenixRetryModel retryModel) throws JSONException {
        PhoenixLaunchAnalytics phoenixLaunchAnalytics;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Displaying error screen errorType=" + errorType + " errorMessage=" + errorMessage);
        Li.HicDZW hicDZWOXxpXY = oXxpXY();
        AppCompatImageView ivErrorImage = hicDZWOXxpXY.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(ivErrorImage, "ivErrorImage");
        Si.MY3jR.sMxPLer(ivErrorImage, errorImage);
        PaytmTextView tvTopErrorText = hicDZWOXxpXY.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(tvTopErrorText, "tvTopErrorText");
        Si.MY3jR.c1pvtY(tvTopErrorText, topErrorText);
        PaytmTextView tvBottomErrorText = hicDZWOXxpXY.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(tvBottomErrorText, "tvBottomErrorText");
        Si.MY3jR.c1pvtY(tvBottomErrorText, bottomErrorText);
        ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: UI elements configured");
        net.one97.paytm.phoenix.analytics.RFQ3AA8 rfq3aa8 = new net.one97.paytm.phoenix.analytics.RFQ3AA8(errorMessage);
        Bundle arguments = getArguments();
        PhoenixLaunchAnalytics phoenixLaunchAnalytics2 = null;
        rfq3aa8.oZ7qYn(arguments != null ? arguments.getString("apiErrorCode") : null);
        Bundle arguments2 = getArguments();
        rfq3aa8.rjljd6i(arguments2 != null ? arguments2.getString("apiErrorMessage") : null);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Bundle bundle = this.internalErrorBundle;
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils, errorMessage, bundle != null ? bundle.getString("app_name") : null, this.categoryId, this.appID, this.deepLinkUri, null, oBgel().getPhoenixContainerData().aNB31q(), 32, null);
        ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Processing error type=" + errorType);
        if (errorType == 4) {
            ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Handling URL_LOADING_ERROR checkForRetryButton=" + oBgel().checkForRetryButton$phoenix_release());
            if (oBgel().checkForRetryButton$phoenix_release()) {
                awwDYus("Wrong URL passed", retryModel);
            }
            lF33E(rfq3aa8, mapUTIfLNK0);
        } else if (errorType == 5) {
            ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Handling NETWORK_ERROR checkForRetryButton=" + oBgel().checkForRetryButton$phoenix_release());
            if (oBgel().checkForRetryButton$phoenix_release()) {
                awwDYus(NetworkStateConstants.ERROR_MSG_NO_NETWORK, retryModel);
            }
        } else if (errorType == 6) {
            ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Handling SERVER_ERROR");
            eYV4OT(activity, errorData, retryModel);
        } else if (errorType != 8) {
            ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Error type " + errorType + " falling in else condition");
            oBgel().sendCallBackToActivity$phoenix_release(PhoenixRetryModel.copy$default(retryModel, 0, null, null, null, true, 15, null));
        } else {
            ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Handling SSL_ERROR");
            oBgel().sendCallBackToActivity$phoenix_release(PhoenixRetryModel.copy$default(retryModel, 0, null, null, null, true, 15, null));
            lF33E(rfq3aa8, mapUTIfLNK0);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.remove("webViewErrorCode");
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            arguments4.remove("webViewErrorDescription");
        }
        ycaGN.eszJ2B0a(this.logTag, "showErrorScreen: Sending analytics for error");
        O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle arguments5 = getArguments();
                if (arguments5 != null) {
                    phoenixLaunchAnalytics = (PhoenixLaunchAnalytics) arguments5.getParcelable("phoenixLaunchAnalytics", PhoenixLaunchAnalytics.class);
                    phoenixLaunchAnalytics2 = phoenixLaunchAnalytics;
                }
            } else {
                Bundle arguments6 = getArguments();
                phoenixLaunchAnalytics = arguments6 != null ? (PhoenixLaunchAnalytics) arguments6.getParcelable("phoenixLaunchAnalytics") : null;
                if (phoenixLaunchAnalytics != null) {
                    phoenixLaunchAnalytics2 = phoenixLaunchAnalytics;
                }
            }
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY(this.logTag, "showErrorScreen: Error extracting launch analytics - " + e10.getMessage());
        }
        if (phoenixLaunchAnalytics2 == null) {
            String str = this.appID;
            if (str == null) {
                str = "";
            }
            Bundle arguments7 = getArguments();
            boolean z10 = arguments7 != null ? arguments7.getBoolean("isFromDeeplink") : false;
            String str2 = this.deepLinkUri;
            if (str2 == null) {
                str2 = "";
            }
            phoenixLaunchAnalytics2 = new PhoenixLaunchAnalytics(str, z10, str2, null, oBgel().getPhoenixContainerData().aNB31q(), false, false, 104, null);
        }
        phoenixLaunchAnalytics2.jdF33N(rfq3aa8);
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "showErrorScreen: Error screen display completed");
    }

    public final void ncaY0ovd() {
        if (oBgel().isContainerTypeFragment$phoenix_release() && PhoenixViewModel.isLandingPage$phoenix_release$default(oBgel(), null, null, 3, null)) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "remove back button for fragment as this is landing page error screen");
            oXxpXY().gmzPK.setVisibility(8);
            return;
        }
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ContainerType containerTypeANB31q = oBgel().getPhoenixContainerData().aNB31q();
        PhoenixViewModel phoenixViewModelOBgel = oBgel();
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "this is not fragment, this is full screen or if this is fragment this is not a landing page  " + containerTypeANB31q + "  " + (phoenixViewModelOBgel != null ? Boolean.valueOf(PhoenixViewModel.isLandingPage$phoenix_release$default(phoenixViewModelOBgel, null, null, 3, null)) : null));
    }

    public final Li.HicDZW oXxpXY() {
        Li.HicDZW hicDZW = this.binding;
        if (hicDZW != null) {
            return hicDZW;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        eKMa02P(Li.HicDZW.eLbhX59K(inflater.cloneInContext(AL02fFI.eszJ2B0a(contextRequireContext, oBgel().getPhoenixContainerData().oG3PNj())), container, false));
        ConstraintLayout root = oXxpXY().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws JSONException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: Error screen fragment view created");
        Bundle arguments = getArguments();
        String string3 = null;
        this.internalErrorBundle = arguments != null ? arguments.getBundle("internalErrorBundle") : null;
        Bundle arguments2 = getArguments();
        Integer numValueOf = arguments2 != null ? Integer.valueOf(arguments2.getInt(SprintAnalyticsParams.ERROR_TYPE, 0)) : null;
        Bundle arguments3 = getArguments();
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: errorType=" + numValueOf + " bundle keys=" + (arguments3 != null ? arguments3.keySet() : null));
        Bundle arguments4 = getArguments();
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: category=" + (arguments4 != null ? arguments4.getString("category") : null));
        Bundle arguments5 = getArguments();
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: deeplinkData=" + (arguments5 != null ? arguments5.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null));
        Bundle arguments6 = getArguments();
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: aId=" + (arguments6 != null ? arguments6.getString("aId") : null));
        Bundle arguments7 = getArguments();
        if (TextUtils.isEmpty(arguments7 != null ? arguments7.getString("category") : null)) {
            Bundle bundle = this.internalErrorBundle;
            if (bundle != null) {
                string = bundle.getString("category");
            } else {
                string = null;
            }
        } else {
            Bundle arguments8 = getArguments();
            if (arguments8 != null) {
                string = arguments8.getString("category");
            } else {
                string = null;
            }
        }
        this.categoryId = string;
        Bundle arguments9 = getArguments();
        if (TextUtils.isEmpty(arguments9 != null ? arguments9.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null)) {
            Bundle bundle2 = this.internalErrorBundle;
            if (bundle2 != null) {
                string2 = bundle2.getString(KYCConstants.EXTRA_DEEPLINK_DATA);
            } else {
                string2 = null;
            }
        } else {
            Bundle arguments10 = getArguments();
            if (arguments10 != null) {
                string2 = arguments10.getString(KYCConstants.EXTRA_DEEPLINK_DATA);
            } else {
                string2 = null;
            }
        }
        this.deepLinkUri = string2;
        Bundle arguments11 = getArguments();
        if (TextUtils.isEmpty(arguments11 != null ? arguments11.getString("aId") : null)) {
            Bundle bundle3 = this.internalErrorBundle;
            if (bundle3 != null) {
                string3 = bundle3.getString("aId");
            }
        } else {
            Bundle arguments12 = getArguments();
            if (arguments12 != null) {
                string3 = arguments12.getString("aId");
            }
        }
        this.appID = string3;
        String strJNLC3lHE = PhoenixCommonUtils.eszJ2B0a.jNLC3lHE(this.deepLinkUri);
        this.source = strJNLC3lHE;
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: Extracted data - categoryId=" + this.categoryId + " appID=" + this.appID + " source=" + strJNLC3lHE);
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: Setting up error screen UI");
        ncaY0ovd();
        PhoenixRetryModel errorRetryModel$phoenix_release = oBgel().getErrorRetryModel$phoenix_release();
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: Handling error scenarios with model");
        zQo6G(numValueOf, errorRetryModel$phoenix_release);
        zECWbFJ(errorRetryModel$phoenix_release);
        ycaGN.eszJ2B0a("PhoenixErrorScreenFragment", "onViewCreated: Error screen setup completed");
    }

    public final void zECWbFJ(final PhoenixRetryModel retryModel) {
        oXxpXY().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.error.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.tGEOvI2(this.njNibPNp, retryModel, view);
            }
        });
    }

    public final void zQo6G(Integer errorType, PhoenixRetryModel retryModel) throws JSONException {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.logTag, "handleErrorScenarios: Handling error type=" + errorType);
        Map mapDxmdhl6 = dxmdhl6();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            ycaGN.aXYSYCVY(this.logTag, "handleErrorScenarios: Activity is null");
            return;
        }
        GU39Hcg gU39Hcg = errorType != null ? (GU39Hcg) mapDxmdhl6.get(Integer.valueOf(errorType.intValue())) : null;
        if (gU39Hcg == null) {
            ycaGN.aXYSYCVY(this.logTag, "handleErrorScenarios: Error data not found for error type=" + errorType);
            return;
        }
        ycaGN.eszJ2B0a(this.logTag, "handleErrorScenarios: Showing error screen for error type=" + errorType + " message=" + gU39Hcg.eLbhX59K());
        int iIntValue = errorType.intValue();
        int iIvfTYNl = gU39Hcg.ivfTYNl();
        String string = getResources().getString(gU39Hcg.osx7Pl0E());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = activity.getString(gU39Hcg.aXYSYCVY());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        nZA6mbkU(iIntValue, iIvfTYNl, string, string2, gU39Hcg.eLbhX59K(), activity, gU39Hcg, retryModel);
        Si.MY3jR.mK94T(activity, gU39Hcg.eszJ2B0a());
    }
}
