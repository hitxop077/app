package net.one97.paytm.flyout.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.home.LeftNavigationModel;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutChildViewModel;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutHomeSharedViewModel;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.landingpage.databinding.FragmentLeftFlyoutChildBinding;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J#\u0010#\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J+\u00103\u001a\u0002022\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u0002022\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u000eJ\u000f\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J!\u0010?\u001a\u0004\u0018\u0001022\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bB\u0010\u000eJ\u000f\u0010C\u001a\u00020\u000bH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u000bH\u0016¢\u0006\u0004\bF\u0010\u000eJ\u000f\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\u0005R\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010IR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00120`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001e\u0010g\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010PR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u001b\u0010v\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010s\u001a\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010s\u001a\u0004\b~\u0010\u007fR\u001f\u0010\u0084\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b:\u0010s\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0089\u0001\u001a\u00030\u0085\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0086\u0001\u0010s\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008a\u0001"}, d2 = {"Lnet/one97/paytm/flyout/fragment/SFMiYa;", "Lsd/HicDZW;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "Lnet/one97/paytm/flyout/fragment/AAnYcst;", "<init>", "()V", "", "ujRx4Hw0", "aDAs2Wj", "nZA6mbkU", "sxFvHXY", "", "isUpdateRequired", "zqnm7T", "(Z)V", "Lnet/one97/storefront/modal/sfcommon/View;", TooltipItemAddressModel.TYPE_ITEM, "isSecurityShieldClicked", "", "eKMa02P", "(Lnet/one97/storefront/modal/sfcommon/View;Z)Ljava/lang/Object;", "eLTtT", "", "sfColor", "bbm3Ae8Q", "(Ljava/lang/String;)V", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "data", "nixfT0", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "eYV4OT", "l67YuttP", "awwDYus", Item.KEY_TAG, "msg", "dtqdTx", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "eeGvX4e", "owktvLvb", "sRtu3PUY", "e13FQ6", "", "widgetType", "position", "getTooltipView", "(II)Landroid/view/View;", "wasWalkthroughComplete", "onWalkthroughSessionComplete", "isVerticalScreenActiveToShowTooltip", "()Z", "isOpen", "mVyDwN", "cD2sVQK", "njNibPNp", "Z", "isJourneyWidgetPresent", "Lnet/one97/paytm/landingpage/databinding/FragmentLeftFlyoutChildBinding;", "vo5p9AUA", "Lnet/one97/paytm/landingpage/databinding/FragmentLeftFlyoutChildBinding;", "viewBinding", "gmzPK", "Ljava/lang/String;", "url", "Lqd/RFQ3AA8;", "zYD7SXW6", "Lqd/RFQ3AA8;", "gaImpl", "xINpNt2d", "isApiDataLoaded", "Lnet/one97/paytm/profilecard/entity/LNd998w;", "fdmP9GD", "Lnet/one97/paytm/profilecard/entity/LNd998w;", "profileData", "Lnet/one97/storefront/client/SFContainer;", "vskcqLTQ", "Lnet/one97/storefront/client/SFContainer;", "sfManagerService", "Ljava/util/ArrayList;", "pz7TsV", "Ljava/util/ArrayList;", "finalList", "Landroidx/lifecycle/RNKsLmd;", "dNE3s", "Landroidx/lifecycle/RNKsLmd;", "profileDataObserver", "i2VlO", "Lnet/one97/storefront/modal/sfcommon/View;", "tempBannerItem", "zigsCJW", "storefrontUiType", "Lnd/MY3jR;", "ca3iT", "Lnd/MY3jR;", "adapter", "Lnet/one97/paytm/profilecard/viewmodel/MY3jR;", "bBHqyf", "Lkotlin/Lazy;", "bPMWP", "()Lnet/one97/paytm/profilecard/viewmodel/MY3jR;", "profileCardSingleton", "Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutChildViewModel;", "xnFvJEz", "xdu68", "()Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutChildViewModel;", "leftFlyoutChildVM", "Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "cOkM2", "y2LsG", "()Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "leftFlyoutViewModel", "Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutHomeSharedViewModel;", "cHqesYC", "()Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutHomeSharedViewModel;", "leftFlyoutHomeSharedViewModel", "Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "ytgMq", "rVUZ0kT", "()Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "profileCardViewModel", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa extends p562sd.HicDZW implements TooltipViewProvider, net.one97.paytm.flyout.fragment.AAnYcst {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public p412nd.MY3jR adapter;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public RNKsLmd profileDataObserver;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public net.one97.paytm.profilecard.entity.LNd998w profileData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public View tempBannerItem;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isJourneyWidgetPresent;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public FragmentLeftFlyoutChildBinding viewBinding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public SFContainer sfManagerService;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isApiDataLoaded;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public p502qd.RFQ3AA8 gaImpl;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final ArrayList finalList = new ArrayList();

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String storefrontUiType = "v2";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy profileCardSingleton = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFMiYa.xUx1Ru(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy leftFlyoutChildVM = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFMiYa.k5jtefQd(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy leftFlyoutViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFMiYa.verQq(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy leftFlyoutHomeSharedViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFMiYa.oTNo2(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy profileCardViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFMiYa.b2Rm3GCi(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SFDataObserver {

        /* JADX INFO: renamed from: net.one97.paytm.flyout.fragment.SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1626MY3jR implements IGAEnableListener {
            public final /* synthetic */ RequestType eszJ2B0a;

            public C1626MY3jR(RequestType requestType) {
                this.eszJ2B0a = requestType;
            }

            @Override // net.one97.storefront.listeners.IGAEnableListener
            public boolean isGAEnabled() {
                return this.eszJ2B0a == RequestType.REFRESH;
            }
        }

        public MY3jR() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            LeftFlyoutChildViewModel leftFlyoutChildViewModelXdu68 = SFMiYa.this.xdu68();
            String str = SFMiYa.this.url;
            SFContainer sFContainer = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                str = null;
            }
            SFContainer sFContainer2 = SFMiYa.this.sfManagerService;
            if (sFContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
                sFContainer2 = null;
            }
            leftFlyoutChildViewModelXdu68.i8UtiT(str, sFContainer2.getPreviousHomeResponse());
            if (data.getDataSource() == net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.qLLw0g()) {
                SFMiYa.this.isApiDataLoaded = true;
                SFContainer sFContainer3 = SFMiYa.this.sfManagerService;
                if (sFContainer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
                } else {
                    sFContainer = sFContainer3;
                }
                sFContainer.getTooltipManager().enableTooltipFromVertical();
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            super.onSanitizationSuccess(requestType, data);
            p502qd.RFQ3AA8 rfq3aa8 = SFMiYa.this.gaImpl;
            if (rfq3aa8 != null) {
                rfq3aa8.setIgaEnableListener(new C1626MY3jR(requestType));
            }
            SFMiYa.this.nixfT0(data);
        }
    }

    public static final ProfileCardViewModel b2Rm3GCi(SFMiYa sFMiYa) {
        FragmentActivity fragmentActivityRequireActivity = sFMiYa.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (ProfileCardViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(ProfileCardViewModel.class);
    }

    private final net.one97.paytm.profilecard.viewmodel.MY3jR bPMWP() {
        return (net.one97.paytm.profilecard.viewmodel.MY3jR) this.profileCardSingleton.getValue();
    }

    private final void bbm3Ae8Q(String sfColor) {
        Context context = getContext();
        if (context != null) {
            int iResolveColor = ROakya.SURFACE_4.resolveColor(context, p229he.LNd998w.color_F5F5F5, sfColor);
            FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding = this.viewBinding;
            if (fragmentLeftFlyoutChildBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentLeftFlyoutChildBinding = null;
            }
            fragmentLeftFlyoutChildBinding.getRoot().setBackgroundColor(iResolveColor);
            y2LsG().znIff(iResolveColor);
        }
    }

    private final void eLTtT() {
        SFContainer sFContainer = this.sfManagerService;
        SFContainer sFContainer2 = null;
        if (sFContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
            sFContainer = null;
        }
        sFContainer.getTooltipManager().setTooltipViewProvider(this);
        SFContainer sFContainer3 = this.sfManagerService;
        if (sFContainer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
        } else {
            sFContainer2 = sFContainer3;
        }
        sFContainer2.attachObserver(new MY3jR(), true);
    }

    public static final void egPsQi(SFMiYa sFMiYa, net.one97.paytm.profilecard.entity.LNd998w data) {
        View viewYxejkub;
        List<Item> items;
        List<Item> items2;
        Intrinsics.checkNotNullParameter(data, "data");
        View viewYxejkub2 = data.yxejkub();
        if (viewYxejkub2 != null && (items2 = viewYxejkub2.getItems()) != null) {
            items2.size();
        }
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = sFMiYa.profileData;
        if (lNd998w != null && (viewYxejkub = lNd998w.yxejkub()) != null && (items = viewYxejkub.getItems()) != null) {
            items.size();
        }
        int iHash = Objects.hash(sFMiYa.profileData);
        int iHash2 = Objects.hash(data);
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = sFMiYa.profileData;
        if (lNd998w2 != null) {
            lNd998w2.gA0EO(data.uYRSwDm());
        }
        net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = sFMiYa.profileData;
        if (lNd998w3 != null) {
            net.one97.paytm.profilecard.entity.N1vNRFSd.eszJ2B0a(lNd998w3, data);
        }
        sFMiYa.zqnm7T(iHash != iHash2);
    }

    public static final Unit iQdQxA(SFMiYa sFMiYa, Boolean bool) {
        net.one97.paytm.profilecard.viewmodel.MY3jR.eImdmIyv(sFMiYa.bPMWP(), null, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit ii763sXT(SFMiYa sFMiYa, boolean z10) {
        if (z10) {
            sFMiYa.sxFvHXY();
        }
        return Unit.INSTANCE;
    }

    public static final LeftFlyoutChildViewModel k5jtefQd(SFMiYa sFMiYa) {
        FragmentActivity fragmentActivityRequireActivity = sFMiYa.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (LeftFlyoutChildViewModel) new KpPYc30(sFMiYa, new net.one97.paytm.flyout.viewmodel.MY3jR(new net.one97.paytm.flyout.repository.MY3jR(fragmentActivityRequireActivity))).eszJ2B0a(LeftFlyoutChildViewModel.class);
    }

    public static final LeftFlyoutHomeSharedViewModel oTNo2(SFMiYa sFMiYa) {
        FragmentActivity fragmentActivityRequireActivity = sFMiYa.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (LeftFlyoutHomeSharedViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(LeftFlyoutHomeSharedViewModel.class);
    }

    private final ProfileCardViewModel rVUZ0kT() {
        return (ProfileCardViewModel) this.profileCardViewModel.getValue();
    }

    public static final LeftFlyoutViewModel verQq(SFMiYa sFMiYa) {
        FragmentActivity fragmentActivityRequireActivity = sFMiYa.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (LeftFlyoutViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(LeftFlyoutViewModel.class);
    }

    public static final Unit wfoNLtWI(SFMiYa sFMiYa, String str) {
        Context context = sFMiYa.getContext();
        if (context != null) {
            net.one97.paytm.profilecard.utils.N1vNRFSd n1vNRFSd = new net.one97.paytm.profilecard.utils.N1vNRFSd();
            Intrinsics.checkNotNull(str);
            n1vNRFSd.osx7Pl0E(str, androidx.lifecycle.IMpOqqn.eszJ2B0a(sFMiYa), context);
        }
        return Unit.INSTANCE;
    }

    public static final net.one97.paytm.profilecard.viewmodel.MY3jR xUx1Ru(SFMiYa sFMiYa) {
        net.one97.paytm.profilecard.viewmodel.MY3jR.C1944MY3jR c1944MY3jR = net.one97.paytm.profilecard.viewmodel.MY3jR.zPJpxWz;
        Application application = sFMiYa.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return c1944MY3jR.eszJ2B0a(application);
    }

    public static final Unit zHXKq7(SFMiYa sFMiYa, boolean z10) {
        if (!z10) {
            sFMiYa.nZA6mbkU();
        }
        return Unit.INSTANCE;
    }

    public final void aDAs2Wj() {
        y2LsG().getFetchRefreshResponseLiveData().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.flyout.fragment.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMiYa.ii763sXT(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }));
        y2LsG().mdZSo().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.flyout.fragment.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMiYa.zHXKq7(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }));
        rVUZ0kT().getImageLoadLiveData().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.flyout.fragment.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMiYa.wfoNLtWI(this.njNibPNp, (String) obj);
            }
        }));
        rVUZ0kT().getRetryLiveData().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.flyout.fragment.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMiYa.iQdQxA(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void awwDYus() {
        SFContainer sFContainer = this.sfManagerService;
        if (sFContainer != null) {
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
                sFContainer = null;
            }
            ITooltipManager tooltipManager = sFContainer.getTooltipManager();
            tooltipManager.resetWalkthroughFromVertical();
            tooltipManager.hideCurrentTooltip();
        }
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void cD2sVQK() {
        awwDYus();
    }

    public final LeftFlyoutHomeSharedViewModel cHqesYC() {
        return (LeftFlyoutHomeSharedViewModel) this.leftFlyoutHomeSharedViewModel.getValue();
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void e13FQ6() {
        FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding = this.viewBinding;
        if (fragmentLeftFlyoutChildBinding != null) {
            if (fragmentLeftFlyoutChildBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentLeftFlyoutChildBinding = null;
            }
            fragmentLeftFlyoutChildBinding.accLeftChildRecyclerView.scrollToPosition(0);
        }
    }

    public final Object eKMa02P(View item, boolean isSecurityShieldClicked) {
        qd.N1vNRFSd.MY3jR mY3jR = p502qd.N1vNRFSd.eszJ2B0a;
        return (!mY3jR.ivfTYNl() || isSecurityShieldClicked) ? Boolean.valueOf(mY3jR.ivfTYNl()) : xdu68().pRC4y(item);
    }

    public final void eYV4OT() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("flyout_url")) == null) {
            string = "";
        }
        this.url = string;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void eeGvX4e(boolean isSecurityShieldClicked) {
        Object objEKMa02P;
        View view;
        Boolean boolValueOf;
        View view2;
        View view3;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        p412nd.MY3jR mY3jR = this.adapter;
        if (mY3jR != null) {
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mY3jR = null;
            }
            List mutableList = CollectionsKt.toMutableList((Collection) mY3jR.getModelList());
            int size = this.finalList.size();
            boolean z11 = false;
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = this.finalList.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (obj instanceof Boolean) {
                    objEKMa02P = eKMa02P(this.tempBannerItem, isSecurityShieldClicked);
                    view = this.tempBannerItem;
                    if (view != null) {
                        boolValueOf = Boolean.valueOf(view.isTooltipShown());
                    } else {
                        boolValueOf = null;
                    }
                    dtqdTx("flyoutTooltip", "security shield current model is " + objEKMa02P + " , adapter value is " + obj + " ,  " + boolValueOf);
                    if (objEKMa02P instanceof Boolean) {
                        view2 = (View) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(this.tempBannerItem, View.class);
                        if (view2 != null) {
                            view2.setCustomModel(objEKMa02P);
                            view3 = this.tempBannerItem;
                            if (view3 == null && view3.isTooltipShown()) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            view2.setTooltipShown(z10);
                        }
                        if (view2 != null) {
                            objEKMa02P = view2;
                        }
                    }
                    arrayList.add(objEKMa02P);
                    z11 = true;
                } else {
                    boolean z12 = obj instanceof View;
                    if (z12) {
                        View view4 = (View) obj;
                        Properties properties = view4.getProperties();
                        if ((properties != null ? properties.getCustomType() : null) != null) {
                            Properties properties2 = view4.getProperties();
                            if (Intrinsics.areEqual(properties2 != null ? properties2.getCustomType() : null, "security_shield")) {
                                objEKMa02P = eKMa02P(this.tempBannerItem, isSecurityShieldClicked);
                                view = this.tempBannerItem;
                                if (view != null) {
                                    boolValueOf = Boolean.valueOf(view.isTooltipShown());
                                } else {
                                    boolValueOf = null;
                                }
                                dtqdTx("flyoutTooltip", "security shield current model is " + objEKMa02P + " , adapter value is " + obj + " ,  " + boolValueOf);
                                if (objEKMa02P instanceof Boolean) {
                                    view2 = (View) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(this.tempBannerItem, View.class);
                                    if (view2 != null) {
                                        view2.setCustomModel(objEKMa02P);
                                        view3 = this.tempBannerItem;
                                        if (view3 == null) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                        }
                                        view2.setTooltipShown(z10);
                                    }
                                    if (view2 != null) {
                                        objEKMa02P = view2;
                                    }
                                }
                                arrayList.add(objEKMa02P);
                                z11 = true;
                            }
                        }
                    }
                    if (z12) {
                        View view5 = (View) obj;
                        if (view5.getExternalConfig() == null || view5.getExternalState() != View.ExternalProcessingState.PROCESSED || mutableList.contains(obj)) {
                            arrayList.add(obj);
                        }
                    } else {
                        arrayList.add(obj);
                    }
                }
            }
            if (z11) {
                p412nd.MY3jR mY3jR2 = this.adapter;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    mY3jR2 = null;
                }
                mY3jR2.updateAdapter(arrayList, null);
                if (p502qd.N1vNRFSd.eszJ2B0a.ivfTYNl()) {
                    sxFvHXY();
                }
            }
        }
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public android.view.View getTooltipView(int widgetType, int position) {
        return null;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public boolean isVerticalScreenActiveToShowTooltip() {
        return TooltipViewProvider.DefaultImpls.isVerticalScreenActiveToShowTooltip(this) && p502qd.N1vNRFSd.eszJ2B0a.aXYSYCVY();
    }

    public final void l67YuttP() {
        LeftFlyoutChildViewModel leftFlyoutChildViewModelXdu68 = xdu68();
        String str = this.url;
        SFContainer sFContainer = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str = null;
        }
        SFContainer sFContainer2 = this.sfManagerService;
        if (sFContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
        } else {
            sFContainer = sFContainer2;
        }
        leftFlyoutChildViewModelXdu68.wsnPLH(str, sFContainer);
    }

    public final void nZA6mbkU() {
        SFContainer sFContainer = this.sfManagerService;
        if (sFContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
            sFContainer = null;
        }
        sFContainer.getTooltipManager().resetWalkthroughFromVertical();
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0110  */
    /* JADX WARN: Code duplicated, block: B:44:0x011a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x0208  */
    /* JADX WARN: Code duplicated, block: B:94:0x0212  */
    /* JADX WARN: Code duplicated, block: B:96:0x0218  */
    public final void nixfT0(SanitizedResponseModel data) {
        Item item;
        List<Item> items;
        Properties properties;
        Properties properties2;
        String customType;
        Object objEKMa02P;
        List<TooltipViewAddressModel> pageWalkthroughIndexList;
        int i10;
        Properties properties3;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2;
        this.finalList.clear();
        y2LsG().bbHLTg0(data.getScreenNameKey(), data.getVerticalName());
        bbm3Ae8Q(data.getPageBgColor());
        String verticalName = data.getVerticalName();
        if (verticalName != null && (lNd998w2 = this.profileData) != null) {
            lNd998w2.jdF33N(verticalName);
        }
        String screenNameKey = data.getScreenNameKey();
        if (screenNameKey != null && (lNd998w = this.profileData) != null) {
            lNd998w.eTQUrp(screenNameKey);
        }
        this.isJourneyWidgetPresent = false;
        cHqesYC().hdY4U1I(false);
        Iterator<View> it2 = data.getRvWidgets().iterator();
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = true;
        while (true) {
            item = null;
            item = null;
            item = null;
            item = null;
            if (!it2.hasNext()) {
                break;
            }
            View next = it2.next();
            z12 = z12;
            if (Intrinsics.areEqual(next.getType(), "custom")) {
                z12 = z12;
                z12 = z12;
                if (data.getDataSource() != net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.qLLw0g() && z12) {
                    p412nd.MY3jR mY3jR = this.adapter;
                    if (mY3jR == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        mY3jR = null;
                    }
                    String storefrontUiType = next.getStorefrontUiType();
                    Intrinsics.checkNotNullExpressionValue(storefrontUiType, "getStorefrontUiType(...)");
                    mY3jR.sMxPLer(storefrontUiType);
                    y2LsG().getUpdateStorefrontUiVersion().setValue(next.getStorefrontUiType());
                    z12 = false;
                }
            }
            if (Intrinsics.areEqual(next.getType(), ViewHolderFactory.LAYOUT_1X3)) {
                cHqesYC().hdY4U1I(z10);
            }
            if (Intrinsics.areEqual(next.getType(), ViewHolderFactory.JOURNEY_WIDGET)) {
                this.isJourneyWidgetPresent = z10;
            }
            if (Intrinsics.areEqual(next.getType(), "custom")) {
                Properties properties4 = next.getProperties();
                if (Intrinsics.areEqual(properties4 != null ? properties4.getCustomType() : null, "profile_card")) {
                    net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.profileData;
                    if (lNd998w3 != null) {
                        lNd998w3.fk0tr(next);
                    }
                    this.finalList.add(next);
                    bPMWP().wtGiK9b(next);
                    net.one97.paytm.profilecard.viewmodel.MY3jR mY3jRBPMWP = bPMWP();
                    List<Item> items2 = next.getItems();
                    Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                    mY3jRBPMWP.nyeBEo(items2);
                    bPMWP().eTQUrp(next.getSeourl());
                    ujRx4Hw0();
                } else if (Intrinsics.areEqual(next.getType(), "custom")) {
                    properties2 = next.getProperties();
                    if (properties2 != null) {
                        customType = properties2.getCustomType();
                    } else {
                        customType = null;
                    }
                    if (Intrinsics.areEqual(customType, "security_shield")) {
                        this.tempBannerItem = next;
                        objEKMa02P = eKMa02P(next, false);
                        dtqdTx("flyoutTooltip", "UpdateDataList security shield current model is " + objEKMa02P);
                        if (objEKMa02P instanceof Boolean) {
                            next.setCustomModel(Boolean.valueOf(p502qd.N1vNRFSd.eszJ2B0a.ivfTYNl()));
                            objEKMa02P = next;
                        }
                        if (p502qd.N1vNRFSd.eszJ2B0a.ivfTYNl()) {
                            dtqdTx("flytoutTooltip", "security shield is enabled so removing auto/walkthrough from list");
                            pageWalkthroughIndexList = data.getPageWalkthroughIndexList();
                            if (pageWalkthroughIndexList != null) {
                                dtqdTx("flytoutTooltip", "security shield is enabled so removing auto from list");
                                next.setTooltipShown(true);
                            } else {
                                dtqdTx("flytoutTooltip", "security shield is enabled so removing auto from list");
                                next.setTooltipShown(true);
                            }
                        }
                        this.finalList.add(objEKMa02P);
                    } else {
                        if (!Intrinsics.areEqual(next.getType(), "custom")) {
                            properties = next.getProperties();
                            if (Intrinsics.areEqual(properties != null ? properties.getCustomType() : null, "flyout_footer")) {
                                this.finalList.add(next);
                                z10 = true;
                                z11 = true;
                            }
                        }
                        this.finalList.add(next);
                    }
                } else {
                    if (!Intrinsics.areEqual(next.getType(), "custom")) {
                        properties = next.getProperties();
                        if (Intrinsics.areEqual(properties != null ? properties.getCustomType() : null, "flyout_footer")) {
                            this.finalList.add(next);
                            z10 = true;
                            z11 = true;
                        }
                    }
                    this.finalList.add(next);
                }
                z10 = true;
            } else if (Intrinsics.areEqual(next.getType(), "custom")) {
                if (!Intrinsics.areEqual(next.getType(), "custom")) {
                    properties = next.getProperties();
                    if (Intrinsics.areEqual(properties != null ? properties.getCustomType() : null, "flyout_footer")) {
                        this.finalList.add(next);
                        z10 = true;
                        z11 = true;
                    }
                }
                this.finalList.add(next);
                z10 = true;
            } else {
                properties2 = next.getProperties();
                if (properties2 != null) {
                    customType = properties2.getCustomType();
                } else {
                    customType = null;
                }
                if (Intrinsics.areEqual(customType, "security_shield")) {
                    this.tempBannerItem = next;
                    objEKMa02P = eKMa02P(next, false);
                    dtqdTx("flyoutTooltip", "UpdateDataList security shield current model is " + objEKMa02P);
                    if (objEKMa02P instanceof Boolean) {
                        next.setCustomModel(Boolean.valueOf(p502qd.N1vNRFSd.eszJ2B0a.ivfTYNl()));
                        objEKMa02P = next;
                    }
                    if (p502qd.N1vNRFSd.eszJ2B0a.ivfTYNl()) {
                        dtqdTx("flytoutTooltip", "security shield is enabled so removing auto/walkthrough from list");
                        pageWalkthroughIndexList = data.getPageWalkthroughIndexList();
                        if (pageWalkthroughIndexList != null || pageWalkthroughIndexList.isEmpty()) {
                            dtqdTx("flytoutTooltip", "security shield is enabled so removing auto from list");
                            next.setTooltipShown(true);
                        } else {
                            List<TooltipViewAddressModel> pageWalkthroughIndexList2 = data.getPageWalkthroughIndexList();
                            if (pageWalkthroughIndexList2 != null) {
                                int i11 = 0;
                                i10 = -1;
                                for (Object obj : pageWalkthroughIndexList2) {
                                    int i12 = i11 + 1;
                                    if (i11 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    TooltipViewAddressModel tooltipViewAddressModel = (TooltipViewAddressModel) obj;
                                    View view = tooltipViewAddressModel.getView();
                                    if (StringsKt.equals$default(view != null ? view.getType() : null, "custom", false, 2, null)) {
                                        View view2 = tooltipViewAddressModel.getView();
                                        if (Intrinsics.areEqual((view2 == null || (properties3 = view2.getProperties()) == null) ? null : properties3.getCustomType(), "security_shield")) {
                                            i10 = i11;
                                        }
                                    }
                                    i11 = i12;
                                }
                            } else {
                                i10 = -1;
                            }
                            if (i10 != -1) {
                                dtqdTx("flytoutTooltip", "security shield is enabled removing walkthrough from list from index " + i10);
                                List<TooltipViewAddressModel> pageWalkthroughIndexList3 = data.getPageWalkthroughIndexList();
                                if (pageWalkthroughIndexList3 != null) {
                                    pageWalkthroughIndexList3.remove(i10);
                                }
                            }
                        }
                    }
                    this.finalList.add(objEKMa02P);
                } else {
                    if (!Intrinsics.areEqual(next.getType(), "custom")) {
                        properties = next.getProperties();
                        if (Intrinsics.areEqual(properties != null ? properties.getCustomType() : null, "flyout_footer")) {
                            this.finalList.add(next);
                            z10 = true;
                            z11 = true;
                        }
                    }
                    this.finalList.add(next);
                }
                z10 = true;
            }
        }
        if (data.getSfWidgets().containsKey(107)) {
            IWidgetProvider iWidgetProvider = data.getSfWidgets().get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                List<Item> items3 = baseWidgetProvider.getView().getItems();
                Intrinsics.checkNotNullExpressionValue(items3, "getItems(...)");
                if (!items3.isEmpty() && (items = baseWidgetProvider.getView().getItems()) != null) {
                    int i13 = 0;
                    Item item2 = null;
                    for (Object obj2 : items) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Item item3 = (Item) obj2;
                        if (Intrinsics.areEqual(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, item3 != null ? item3.getItemType() : null)) {
                            item2 = item3;
                        }
                        i13 = i14;
                    }
                    item = item2;
                }
            }
        }
        if (!y2LsG().getIsTabVisible()) {
            this.finalList.add(0, new net.one97.paytm.profilecard.entity.AAnYcst(item));
        }
        if (!z11) {
            View view3 = new View();
            ArrayList arrayList = new ArrayList();
            Item item4 = new Item();
            item4.setmId("1001");
            item4.setTag("footer_dummy_item");
            arrayList.add(item4);
            view3.mItems = arrayList;
            view3.setType("custom");
            view3.setId(10001L);
            Properties properties5 = new Properties(new SFJsonObject());
            properties5.setCustomType("flyout_footer");
            view3.setProperties(properties5);
            this.finalList.add(view3);
        }
        if ((p740yc.RFQ3AA8.eLbhX59K().rJCQt16() || p740yc.RFQ3AA8.eLbhX59K().rjljd6i()) && this.finalList.size() > 1) {
            ArrayList arrayList2 = this.finalList;
            arrayList2.add(arrayList2.size() - 1, new net.one97.paytm.profilecard.entity.MY3jR(this.storefrontUiType));
        }
        this.finalList.add(new LeftNavigationModel());
        data.setRenderList(this.finalList);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.gaImpl = new p502qd.RFQ3AA8();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String str;
        super.onCreate(savedInstanceState);
        eYV4OT();
        SFManager.Companion companion = SFManager.INSTANCE;
        String str2 = this.url;
        SFContainer sFContainer = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str = null;
        } else {
            str = str2;
        }
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.HOME;
        VRequestModel vRequestModel = new VRequestModel("v1", true, null, null, new MetaDetails(p497q7.SFMiYa.URL_TYPE_FLYOUT), 12, null);
        vRequestModel.setHomeExpEnabled(true);
        vRequestModel.setPaytmColorsSupported(true);
        Unit unit = Unit.INSTANCE;
        SFContainer companion2 = companion.getInstance(this, new SFContainerModel(str, SFConstants.GTM_SCREEN_NAME_FLYOUT, verticalId, (SFUtils.BannerOrientation) null, 0, vRequestModel, 24, (DefaultConstructorMarker) null));
        this.sfManagerService = companion2;
        if (companion2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
        } else {
            sFContainer = companion2;
        }
        sFContainer.enableCache(true);
        this.profileData = new net.one97.paytm.profilecard.entity.LNd998w(null, null, null, null, null, null, null, 0, null, false, null, null, 4095, null);
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding = (FragmentLeftFlyoutChildBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, p229he.GU39Hcg.fragment_left_flyout_child, container, false);
        this.viewBinding = fragmentLeftFlyoutChildBinding;
        FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding2 = null;
        if (fragmentLeftFlyoutChildBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentLeftFlyoutChildBinding = null;
        }
        fragmentLeftFlyoutChildBinding.accLeftChildRecyclerView.setItemAnimator(null);
        this.adapter = new p412nd.MY3jR(y2LsG(), rVUZ0kT(), bPMWP());
        SFContainer sFContainer = this.sfManagerService;
        if (sFContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
            sFContainer = null;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding3 = this.viewBinding;
        if (fragmentLeftFlyoutChildBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentLeftFlyoutChildBinding3 = null;
        }
        RecyclerView accLeftChildRecyclerView = fragmentLeftFlyoutChildBinding3.accLeftChildRecyclerView;
        Intrinsics.checkNotNullExpressionValue(accLeftChildRecyclerView, "accLeftChildRecyclerView");
        p412nd.MY3jR mY3jR = this.adapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mY3jR = null;
        }
        sFContainer.setLifecycleComponents(new SFLifeCycleDataModel(viewLifecycleOwner, accLeftChildRecyclerView, mY3jR, (StoreFrontGAHandler) null, (CustomAction) null, (IGAEnableListener) null, 56, (DefaultConstructorMarker) null));
        eLTtT();
        bbm3Ae8Q(null);
        FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding4 = this.viewBinding;
        if (fragmentLeftFlyoutChildBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentLeftFlyoutChildBinding2 = fragmentLeftFlyoutChildBinding4;
        }
        android.view.View root = fragmentLeftFlyoutChildBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FragmentLeftFlyoutChildBinding fragmentLeftFlyoutChildBinding = this.viewBinding;
        if (fragmentLeftFlyoutChildBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentLeftFlyoutChildBinding = null;
        }
        android.view.View view = (android.view.View) fragmentLeftFlyoutChildBinding.getRoot().getParent();
        if (view != null) {
            view.setId(p229he.W7Cnq5.acc_flyout_child_fragment);
            if (Build.VERSION.SDK_INT >= 28) {
                view.setScreenReaderFocusable(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        l67YuttP();
        aDAs2Wj();
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void owktvLvb() {
        if (this.isApiDataLoaded || !p497q7.LNd998w.dhljW(getContext())) {
            return;
        }
        String str = this.url;
        SFContainer sFContainer = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str = null;
        }
        if (str.length() > 0) {
            LeftFlyoutChildViewModel leftFlyoutChildViewModelXdu68 = xdu68();
            SFContainer sFContainer2 = this.sfManagerService;
            if (sFContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
            } else {
                sFContainer = sFContainer2;
            }
            leftFlyoutChildViewModelXdu68.q621agW(sFContainer);
        }
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void prepareForWalkthroughStart() {
        TooltipViewProvider.DefaultImpls.prepareForWalkthroughStart(this);
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void sRtu3PUY() {
        p412nd.MY3jR mY3jR;
        if (this.isJourneyWidgetPresent && (mY3jR = this.adapter) != null) {
            p412nd.MY3jR mY3jR2 = null;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mY3jR = null;
            }
            List mutableList = CollectionsKt.toMutableList((Collection) mY3jR.getModelList());
            int size = mutableList.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = mutableList.get(i11);
                if (obj instanceof View) {
                    View view = (View) obj;
                    if (Intrinsics.areEqual(view.getType(), ViewHolderFactory.JOURNEY_WIDGET)) {
                        view.setExternalState(View.ExternalProcessingState.NONE);
                        view.setRequireExternalItems(true);
                        p412nd.MY3jR mY3jR3 = this.adapter;
                        if (mY3jR3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            mY3jR2 = mY3jR3;
                        }
                        mY3jR2.notifyItemChanged(i11);
                        return;
                    }
                }
            }
            int size2 = this.finalList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                Object obj2 = this.finalList.get(i12);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                if (obj2 instanceof View) {
                    View view2 = (View) obj2;
                    if (Intrinsics.areEqual(view2.getType(), ViewHolderFactory.JOURNEY_WIDGET)) {
                        view2.setExternalState(View.ExternalProcessingState.NONE);
                        view2.setRequireExternalItems(true);
                        view2.getStateMap().put(SFConstants.SHOW_SHIMMER, Boolean.TRUE);
                        if (i12 != 0) {
                            Object obj3 = this.finalList.get(i12 - 1);
                            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                            int iIndexOf = mutableList.indexOf(obj3);
                            if (iIndexOf == -1) {
                                return;
                            } else {
                                i10 = iIndexOf + 1;
                            }
                        }
                        ArrayList arrayList = new ArrayList(mutableList);
                        arrayList.add(i10, obj2);
                        p412nd.MY3jR mY3jR4 = this.adapter;
                        if (mY3jR4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            mY3jR4 = null;
                        }
                        mY3jR4.updateAdapter(arrayList, null);
                        return;
                    }
                }
            }
        }
    }

    public final void sxFvHXY() {
        LeftFlyoutChildViewModel leftFlyoutChildViewModelXdu68 = xdu68();
        SFContainer sFContainer = this.sfManagerService;
        if (sFContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
            sFContainer = null;
        }
        leftFlyoutChildViewModelXdu68.mdZSo(sFContainer);
    }

    public final void ujRx4Hw0() {
        RNKsLmd rNKsLmd = this.profileDataObserver;
        if (rNKsLmd != null) {
            bPMWP().bsO5Vo().removeObserver(rNKsLmd);
        }
        RNKsLmd rNKsLmd2 = new RNKsLmd() { // from class: net.one97.paytm.flyout.fragment.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SFMiYa.egPsQi(this.njNibPNp, (net.one97.paytm.profilecard.entity.LNd998w) obj);
            }
        };
        this.profileDataObserver = rNKsLmd2;
        bPMWP().bsO5Vo().observe(this, rNKsLmd2);
    }

    public final LeftFlyoutChildViewModel xdu68() {
        return (LeftFlyoutChildViewModel) this.leftFlyoutChildVM.getValue();
    }

    public final LeftFlyoutViewModel y2LsG() {
        return (LeftFlyoutViewModel) this.leftFlyoutViewModel.getValue();
    }

    public final void zqnm7T(boolean isUpdateRequired) {
        int size = this.finalList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = this.finalList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            if (obj instanceof View) {
                View view = (View) obj;
                if (view.getType() != null && view.getType().equals("custom")) {
                    Properties properties = view.getProperties();
                    p412nd.MY3jR mY3jR = null;
                    if (StringsKt.equals$default(properties != null ? properties.getCustomType() : null, "profile_card", false, 2, null) && isUpdateRequired && this.adapter != null) {
                        dtqdTx("flyoutTooltip", "QR data observer Notifying adapter");
                        p412nd.MY3jR mY3jR2 = this.adapter;
                        if (mY3jR2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            mY3jR = mY3jR2;
                        }
                        mY3jR.notifyItemChanged(i10);
                        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.profileData;
                        if (lNd998w != null) {
                            lNd998w.eImdmIyv(false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // net.one97.paytm.flyout.fragment.AAnYcst
    public void mVyDwN(boolean isOpen) {
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void onWalkthroughSessionComplete(boolean wasWalkthroughComplete) {
    }

    private final void dtqdTx(String tag, String msg) {
    }
}
