package net.one97.paytm.homepage.fragment;

import X7.bmQ.LXsi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.homepage.adapter.HomeTabViewPager;
import net.one97.paytm.homepage.viewmodel.SharedHomeVM;
import net.one97.paytm.landingpage.databinding.LytHomeTabFragmentBinding;
import net.one97.paytm.widget.CustomBottomNavigation;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.ForceReloadHomeModel;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u009d\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u009e\u0001\u009f\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0018\u00010\u0006R\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J!\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0005J\u001f\u0010)\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\u0005J\u001f\u0010.\u001a\u00020\t2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020'H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J+\u0010;\u001a\u00020:2\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u0001062\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u0005J\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010\u0005J!\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\bD\u0010EJ\u001d\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020'2\u0006\u0010G\u001a\u00020'¢\u0006\u0004\bH\u0010/J\r\u0010I\u001a\u00020\t¢\u0006\u0004\bI\u0010\u0005J\r\u0010J\u001a\u00020\u000b¢\u0006\u0004\bJ\u0010KJ!\u0010M\u001a\u0004\u0018\u00010:2\u0006\u0010L\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u000bH\u0016¢\u0006\u0004\bO\u0010KJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u000bH\u0016¢\u0006\u0004\bQ\u0010\u001dJ\u000f\u0010R\u001a\u00020\u0012H\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\tH\u0016¢\u0006\u0004\bT\u0010\u0005J\u0011\u0010U\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bW\u0010\u0005R\u0016\u0010Z\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010]\u001a\u00060\u0006R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010m\u001a\u00020f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010YR\"\u0010u\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010S\"\u0004\bs\u0010tR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010q\u001a\u0004\bw\u0010S\"\u0004\bx\u0010tR\"\u0010|\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010q\u001a\u0004\bz\u0010S\"\u0004\b{\u0010tR\u0016\u0010~\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010qR\u0017\u0010\u0080\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010qR\u0018\u0010\u0082\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010qR\u0018\u0010\u0084\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010qR\u0018\u0010\u0086\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010qR&\u0010\u008a\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010Y\u001a\u0005\b\u0088\u0001\u0010K\"\u0005\b\u0089\u0001\u0010\u001dR\u0018\u0010\u008c\u0001\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010hR\u001d\u0010\u0092\u0001\u001a\u00030\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R&\u0010\u0096\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010Y\u001a\u0005\b\u0094\u0001\u0010K\"\u0005\b\u0095\u0001\u0010\u001dR\u001d\u0010\u009c\u0001\u001a\u00030\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006 \u0001"}, d2 = {"Lnet/one97/paytm/homepage/fragment/Lx1jI;", "Lnet/one97/paytm/homepage/applaunch/MY3jR;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "Lnet/one97/paytm/homepage/applaunch/RFQ3AA8;", "<init>", "()V", "Lnet/one97/paytm/homepage/fragment/Lx1jI$MY3jR;", "dtqdTx", "()Lnet/one97/paytm/homepage/fragment/Lx1jI$MY3jR;", "", "yx4qN1St", "", "showBottomTab", "forceCall", "iQdQxA", "(ZZ)V", "ujRx4Hw0", "bPMWP", "", "lastSelectedItem", "position", "xUx1Ru", "(II)Z", "hmKWj3", "nXpFZpm", "zqnm7T", "kNsovV", "it", "aDAs2Wj", "(Z)V", "Lnet/one97/paytm/widget/CustomBottomNavigation;", "bottomNav", "", "timeBuffer", "o5jRF", "(Lnet/one97/paytm/widget/CustomBottomNavigation;IJ)V", "nixfT0", "wfoNLtWI", "isHomeStatusBar", "", "theme", "hYBrF", "(ZLjava/lang/String;)V", "y2LsG", Item.KEY_TAG, "msg", "bbm3Ae8Q", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "zHXKq7", "onDestroy", "onResume", "hKDYFgjB", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "deeplink", "bglEEIR", "lJbmTkk", "onBackPressed", "()Z", "widgetType", "getTooltipView", "(II)Landroid/view/View;", "isVerticalScreenActiveToShowTooltip", "wasWalkthroughComplete", "onWalkthroughSessionComplete", "elpzZmY", "()I", "onDestroyView", "wzitIAJ8", "()Landroid/view/View;", "prepareForWalkthroughStart", "fdmP9GD", "Z", "isWalkthroughRunning", "vskcqLTQ", "Lnet/one97/paytm/homepage/fragment/Lx1jI$MY3jR;", "adapter", "Lnet/one97/paytm/landingpage/databinding/LytHomeTabFragmentBinding;", "pz7TsV", "Lnet/one97/paytm/landingpage/databinding/LytHomeTabFragmentBinding;", "rVUZ0kT", "()Lnet/one97/paytm/landingpage/databinding/LytHomeTabFragmentBinding;", "zLvhw", "(Lnet/one97/paytm/landingpage/databinding/LytHomeTabFragmentBinding;)V", "binding", "Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;", "dNE3s", "Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;", "verQq", "()Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;", "yCg4C59z", "(Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;)V", "sharedHomeVM", "i2VlO", OAuthDataProviderImpl.IS_DARK_MODE, "zigsCJW", "I", "oTNo2", "setLastTabHashCode", "(I)V", "lastTabHashCode", "ca3iT", "k5jtefQd", "jMuFaJ", "bBHqyf", "getCurrentPosition", "bnJzqfq", "currentPosition", "xnFvJEz", "fallbackBGColor", "cOkM2", "startGradientColor", "sRtu3PUY", "endGradientColor", "ytgMq", "selectedTextColor", "lw3QOa", "unselectedTextColor", "qLTwSRg", "b2Rm3GCi", "qCGxj", "isLangChangeFlow", "kEFka3", "sharedViewModel", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "nhkrxQ", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "l67YuttP", "()Lnet/one97/storefront/common/StoreFrontGAHandler;", "storeFrontGAHandler", "gzG2nSGx", "getShowBottomTabHTF", "setShowBottomTabHTF", "showBottomTabHTF", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "aunfN", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "getBtListener", "()Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "btListener", "lxTJQA", "AAnYcst", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI extends net.one97.paytm.homepage.applaunch.MY3jR implements TooltipViewProvider, net.one97.paytm.homepage.applaunch.RFQ3AA8 {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final RecyclerView.AXWzg4r btListener;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public int currentPosition;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public int lastSelectedItem;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public SharedHomeVM sharedHomeVM;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isWalkthroughRunning;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean showBottomTabHTF;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isDarkMode;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public SharedHomeVM sharedViewModel;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public int unselectedTextColor;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final StoreFrontGAHandler storeFrontGAHandler;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LytHomeTabFragmentBinding binding;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean isLangChangeFlow;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public MY3jR adapter;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public int selectedTextColor;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c7YX1WU9 = 8;
    public static final String unpHX = Lx1jI.class.getSimpleName();

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int lastTabHashCode = -1;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public int fallbackBGColor = p229he.LNd998w.white;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public int startGradientColor = p229he.LNd998w.start_color;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public int endGradientColor = p229he.LNd998w.end_color;

    /* JADX INFO: renamed from: net.one97.paytm.homepage.fragment.Lx1jI$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return Lx1jI.unpHX;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public GU39Hcg(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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
    public static final class HicDZW implements androidx.lifecycle.XR9Xco {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ Lx1jI this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Lx1jI lx1jI, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lx1jI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
                if (jg4Z0Io9.qCP0O()) {
                    jg4Z0Io9.u4hrVG5i(false);
                    return Unit.INSTANCE;
                }
                if (!this.this$0.getIsLangChangeFlow()) {
                    net.one97.paytm.homepage.helper.Jg4Z0Io9.akPTh9t(jg4Z0Io9, false, "HomeTabFragment setListener()", 1, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW() {
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new MY3jR(Lx1jI.this, null), 3, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends StoreFrontGAHandler {
        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            String screenName;
            Item item = ((Nd.N1vNRFSd) net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.ceTXybVl().get(0)).getItem();
            return (item == null || (screenName = item.getScreenName()) == null) ? "" : screenName;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            String verticalName;
            Item item = ((Nd.N1vNRFSd) net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.ceTXybVl().get(0)).getItem();
            return (item == null || (verticalName = item.getVerticalName()) == null) ? "" : verticalName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements CustomBottomNavigation.AAnYcst {
        public final /* synthetic */ CustomBottomNavigation aXYSYCVY;
        public final /* synthetic */ List eLbhX59K;
        public final /* synthetic */ CustomBottomNavigation zDWsfFRp;

        public LNd998w(CustomBottomNavigation customBottomNavigation, List list, CustomBottomNavigation customBottomNavigation2) {
            this.aXYSYCVY = customBottomNavigation;
            this.eLbhX59K = list;
            this.zDWsfFRp = customBottomNavigation2;
        }

        @Override // net.one97.paytm.widget.CustomBottomNavigation.AAnYcst
        public void aXYSYCVY(int i10) {
            MY3jR mY3jRDtqdTx = Lx1jI.this.dtqdTx();
            ITabFragment iTabFragmentDUI84 = mY3jRDtqdTx != null ? mY3jRDtqdTx.dUI84(i10) : null;
            if (iTabFragmentDUI84 != null) {
                iTabFragmentDUI84.onTabReSelected();
            }
            Lx1jI.this.y2LsG();
        }

        @Override // net.one97.paytm.widget.CustomBottomNavigation.AAnYcst
        public void eszJ2B0a(int i10) {
            String str;
            ITabFragment iTabFragmentDUI84;
            Lx1jI.this.bnJzqfq(i10);
            Lx1jI lx1jI = Lx1jI.this;
            boolean zXUx1Ru = lx1jI.xUx1Ru(lx1jI.getLastSelectedItem(), i10);
            View view = this.aXYSYCVY.getPosVsViewMap().get(Integer.valueOf(i10));
            if (view != null) {
                Lx1jI lx1jI2 = Lx1jI.this;
                View indicator = lx1jI2.rVUZ0kT().bottomTabs.getIndicator();
                if (indicator != null) {
                    indicator.animate().translationX((view.getX() - (indicator.getWidth() / 2)) + (view.getWidth() / 2)).setDuration(300L).start();
                }
                lx1jI2.getLastSelectedItem();
                view.getX();
            }
            p740yc.RFQ3AA8.aXYSYCVY().osx7Pl0E(false);
            Lx1jI.this.rVUZ0kT().bottomTabs.getSelectedTabPosition();
            if (!zXUx1Ru) {
                Lx1jI.this.y2LsG();
            }
            Nd.N1vNRFSd n1vNRFSd = (Nd.N1vNRFSd) this.eLbhX59K.get(i10);
            if (Lx1jI.this.getLastSelectedItem() != i10) {
                Lx1jI.this.getStoreFrontGAHandler().onItemClick(n1vNRFSd.getItem(), i10);
            }
            Item item = n1vNRFSd.getItem();
            if (item == null || (str = item.getmName()) == null) {
                str = "";
            }
            LogUtils.d("BottomClick", str);
            MY3jR mY3jRDtqdTx = Lx1jI.this.dtqdTx();
            if (mY3jRDtqdTx != null && (iTabFragmentDUI84 = mY3jRDtqdTx.dUI84(Lx1jI.this.getLastSelectedItem())) != null) {
                iTabFragmentDUI84.onTabUnselected();
            }
            if ("homepage".equals(n1vNRFSd.getUrlType()) || "homepage_dark".equals(n1vNRFSd.getUrlType())) {
                Lx1jI.this.rVUZ0kT().tabPager.setCurrentItem(i10, false);
                Lx1jI.this.jMuFaJ(i10);
                LogUtils.d(Lx1jI.this.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String(), Lx1jI.this.getLastSelectedItem() + " tab selected");
                Lx1jI.this.aDAs2Wj(true);
            } else if (p497q7.SFMiYa.URL_TYPE_HOMEPAGE_SCAN.equals(n1vNRFSd.getUrlType())) {
                if (Lx1jI.this.isAdded()) {
                    p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(Lx1jI.this.requireContext(), ((Nd.N1vNRFSd) this.eLbhX59K.get(i10)).getUrl());
                    Lx1jI lx1jI3 = Lx1jI.this;
                    Lx1jI.l9JoL(lx1jI3, this.aXYSYCVY, lx1jI3.getLastSelectedItem(), 0L, 4, null);
                    LogUtils.d(Lx1jI.this.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String(), Lx1jI.this.getLastSelectedItem() + " tab selected after deeplink else if " + Lx1jI.this.getLastSelectedItem());
                }
            } else if (n1vNRFSd.getShowBottomNav()) {
                Lx1jI.this.rVUZ0kT().tabPager.setCurrentItem(i10, false);
                Lx1jI.this.jMuFaJ(i10);
                LogUtils.d(Lx1jI.this.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String(), Lx1jI.this.getLastSelectedItem() + " tab selected");
                Lx1jI.this.aDAs2Wj(true);
            } else if (Lx1jI.this.isAdded()) {
                p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(Lx1jI.this.requireContext(), ((Nd.N1vNRFSd) this.eLbhX59K.get(i10)).getUrl());
                Lx1jI lx1jI4 = Lx1jI.this;
                Lx1jI.l9JoL(lx1jI4, this.aXYSYCVY, lx1jI4.getLastSelectedItem(), 0L, 4, null);
                LogUtils.d(Lx1jI.this.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String(), Lx1jI.this.getLastSelectedItem() + " tab selected after deeplink " + Lx1jI.this.getLastSelectedItem());
            }
            LogUtils.d("BottomClick", "click listener urlType = " + n1vNRFSd.getUrlType() + ", homepage loginRequired = " + n1vNRFSd.getLoginRequired() + " pos =" + n1vNRFSd.getPos());
            if (!p497q7.LNd998w.iQPti(this.zDWsfFRp.getContext()) && n1vNRFSd.getLoginRequired()) {
                p740yc.RFQ3AA8.aXYSYCVY().zDWsfFRp(Lx1jI.this.getActivity());
            }
            Lx1jI.this.yx4qN1St();
            Lx1jI.this.wfoNLtWI();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends Jd.XbU7b {
        public final ArrayList gmzPK;
        public final /* synthetic */ Lx1jI zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Lx1jI lx1jI, FragmentManager fm2, ArrayList homeTabs) {
            super(fm2, homeTabs);
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(homeTabs, "homeTabs");
            this.zYD7SXW6 = lx1jI;
            this.gmzPK = homeTabs;
        }

        @Override // Jd.XbU7b
        public ITabFragment ivfTYNl(Nd.N1vNRFSd tab, int i10) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Bundle bundle = new Bundle();
            bundle.putInt(SFConstants.HOME_FRAGMENT_POSITION, i10);
            bundle.putSerializable("home_fragment_tab", tab);
            bundle.putString("deeplink", tab.getUrl());
            ITabFragment iTabFragmentSMxPLer = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.sMxPLer(tab, this.zYD7SXW6, i10);
            if (iTabFragmentSMxPLer == null) {
                iTabFragmentSMxPLer = p740yc.RFQ3AA8.aXYSYCVY().c1pvtY(tab, i10);
            }
            Bundle arguments = iTabFragmentSMxPLer.getArguments();
            if (arguments != null) {
                LogUtils.d("HomeTabFragment", "copying arguments " + arguments + " into bundle");
                bundle.putAll(arguments);
            }
            iTabFragmentSMxPLer.setArguments(bundle);
            return iTabFragmentSMxPLer;
        }

        public final void oZ7qYn(ArrayList tabs) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            Objects.toString(this.gmzPK);
            osx7Pl0E().clear();
            this.gmzPK.clear();
            this.gmzPK.addAll(tabs);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Integer $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Integer num, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$it = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new N1vNRFSd(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Lx1jI.this.getLastTabHashCode();
            Integer num = this.$it;
            if (num == null || num.intValue() != -1) {
                Thread.currentThread().getName();
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = Lx1jI.this.getViewLifecycleOwner().getLifecycle().aXYSYCVY();
                Lx1jI lx1jI = Lx1jI.this;
                Objects.toString(aAnYcstAXYSYCVY);
                Objects.toString(lx1jI);
                Lx1jI.this.hKDYFgjB();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.AXWzg4r {
        public RFQ3AA8() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0) {
                if (recyclerView.canScrollVertically(1)) {
                    Lx1jI.ii763sXT(Lx1jI.this, true, false, 2, null);
                    return;
                } else {
                    if (Lx1jI.this.verQq().getIsTooltipPresent()) {
                        Lx1jI.this.iQdQxA(false, true);
                        return;
                    }
                    return;
                }
            }
            if (i10 != 1) {
                return;
            }
            if (!recyclerView.canScrollVertically(-1)) {
                Lx1jI.ii763sXT(Lx1jI.this, true, false, 2, null);
            }
            if (!recyclerView.canScrollVertically(1)) {
                Lx1jI.this.iQdQxA(false, true);
            }
            if (recyclerView.canScrollVertically(1) || recyclerView.canScrollVertically(-1)) {
                return;
            }
            Lx1jI.ii763sXT(Lx1jI.this, true, false, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i11 == 0) {
                Lx1jI.ii763sXT(Lx1jI.this, true, false, 2, null);
            } else {
                Lx1jI.ii763sXT(Lx1jI.this, false, false, 2, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ CustomBottomNavigation $bottomNav;
        final /* synthetic */ int $lastSelectedItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(CustomBottomNavigation customBottomNavigation, int i10, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$bottomNav = customBottomNavigation;
            this.$lastSelectedItem = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$bottomNav, this.$lastSelectedItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$bottomNav.setCurrentIndex(this.$lastSelectedItem);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Lx1jI.this.ujRx4Hw0();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI() {
        int i10 = p229he.LNd998w.black;
        this.selectedTextColor = i10;
        this.unselectedTextColor = i10;
        this.storeFrontGAHandler = new JQAVH();
        this.btListener = new RFQ3AA8();
    }

    public static final Unit aIDER(Lx1jI lx1jI, Boolean bool) {
        lx1jI.rVUZ0kT().tabPager.setOffscreenPageLimit(5);
        if (bool.booleanValue()) {
            lx1jI.mEx3H();
            lx1jI.nixfT0();
            lx1jI.zqnm7T();
        }
        return Unit.INSTANCE;
    }

    public static final void eLTtT(float f10, float f11, View view) {
        view.setTranslationY(f10);
        view.setTranslationX(f11);
        view.setVisibility(0);
    }

    public static final Unit eeNMl(Lx1jI lx1jI, Boolean bool) {
        if (bool != null) {
            lx1jI.aDAs2Wj(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final void egPsQi(Lx1jI lx1jI) {
        View view = lx1jI.rVUZ0kT().bottomTabs.getPosVsViewMap().get(0);
        if (view != null) {
            ImageView imageView = (ImageView) view.findViewById(p229he.W7Cnq5.tab_icon);
            final float y10 = imageView.getY() - (imageView.getHeight() / 2);
            final View indicator = lx1jI.rVUZ0kT().bottomTabs.getIndicator();
            if (indicator != null) {
                final float x10 = (view.getX() - (indicator.getWidth() / 2)) + (view.getWidth() / 2);
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.eLTtT(y10, x10, indicator);
                    }
                }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
            }
        }
    }

    public static final void gPR8wSDL(androidx.lifecycle.AfGFIA afGFIA, Lx1jI lx1jI, ForceReloadHomeModel forceReloadHomeModel) {
        ISFCommunicationListener communicationListener;
        if (forceReloadHomeModel != null) {
            SFInterface sFInterface = SFInterface.INSTANCE;
            sFInterface.log("Recieved callback from " + afGFIA + "   livedata in HomeUtils " + HomeUtils.INSTANCE.getForceRefreshLiveData());
            sFInterface.log("tag = " + forceReloadHomeModel.getTag() + " in Home Tab Fragment");
            if (!SFHomeFragment.INSTANCE.eszJ2B0a().equals(forceReloadHomeModel.getTag()) || !SFArtifact.isSFListenerAvailable()) {
                lx1jI.kNsovV();
                return;
            }
            SFArtifact sFArtifact = SFArtifact.getInstance();
            Boolean boolValueOf = (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? null : Boolean.valueOf(communicationListener.getGTMBoolean(SFConstants.IS_RECO_REFRESH_ENABLED, false));
            if ((boolValueOf != null ? boolValueOf.booleanValue() : false) && p497q7.LNd998w.dhljW(lx1jI.getContext())) {
                lx1jI.kNsovV();
            }
        }
    }

    public static final void hTBFqFPh(Lx1jI lx1jI, CustomBottomNavigation customBottomNavigation, int i10) {
        androidx.lifecycle.IMpOqqn.eszJ2B0a(lx1jI).eLbhX59K(new W7Cnq5(customBottomNavigation, i10, null));
    }

    public static /* synthetic */ void ii763sXT(Lx1jI lx1jI, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        lx1jI.iQdQxA(z10, z11);
    }

    public static /* synthetic */ void l9JoL(Lx1jI lx1jI, CustomBottomNavigation customBottomNavigation, int i10, long j10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j10 = 200;
        }
        lx1jI.o5jRF(customBottomNavigation, i10, j10);
    }

    public static final void qi41xwp(Lx1jI lx1jI, int i10) {
        CustomBottomNavigation customBottomNavigation;
        LytHomeTabFragmentBinding lytHomeTabFragmentBindingRVUZ0kT = lx1jI.rVUZ0kT();
        if (lytHomeTabFragmentBindingRVUZ0kT == null || (customBottomNavigation = lytHomeTabFragmentBindingRVUZ0kT.bottomTabs) == null) {
            return;
        }
        customBottomNavigation.setCurrentIndex(i10);
    }

    public static final Unit r3XKhbvb(Lx1jI lx1jI, Integer num) {
        int i10 = lx1jI.lastSelectedItem;
        int i11 = lx1jI.lastSelectedItem;
        if (num != null && i11 == num.intValue()) {
            lx1jI.aDAs2Wj(true);
        }
        return Unit.INSTANCE;
    }

    public static final void yuVF0a(Lx1jI lx1jI, Integer num) {
        Thread.currentThread().getName();
        Objects.toString(lx1jI.getViewLifecycleOwner().getLifecycle().aXYSYCVY());
        lx1jI.toString();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = lx1jI.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner).eLbhX59K(lx1jI.new N1vNRFSd(num, null));
    }

    public final void aDAs2Wj(boolean it2) {
        String str;
        if (verQq().getThemeMap().containsKey(Integer.valueOf(rVUZ0kT().tabPager.getCurrentItem()))) {
            LogUtils.d("HomeTabFragment12", "updatingStatusBar theme found in map " + rVUZ0kT().tabPager.getCurrentItem());
            str = (String) verQq().getThemeMap().get(Integer.valueOf(rVUZ0kT().tabPager.getCurrentItem()));
        } else {
            net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
            if (jg4Z0Io9.rrOpSI().containsKey(Integer.valueOf(rVUZ0kT().tabPager.getCurrentItem()))) {
                LogUtils.d("HomeTabFragment12", "updatingStatusBar theme found in helper map " + rVUZ0kT().tabPager.getCurrentItem());
                str = (String) jg4Z0Io9.rrOpSI().get(Integer.valueOf(rVUZ0kT().tabPager.getCurrentItem()));
            } else {
                str = "light";
            }
        }
        LogUtils.d("HomeTabFragment12", "updatingStatusBar for " + rVUZ0kT().tabPager.getCurrentItem() + " for ui theme = " + str);
        if (str == null) {
            str = SFConstants.UI_TYPE_DARK;
        }
        hYBrF(it2, str);
    }

    /* JADX INFO: renamed from: b2Rm3GCi, reason: from getter */
    public final boolean getIsLangChangeFlow() {
        return this.isLangChangeFlow;
    }

    public final void bPMWP() {
        if (this.isDarkMode) {
            this.fallbackBGColor = p229he.LNd998w.sf_color_dark_background_offset_weak;
            this.startGradientColor = p229he.LNd998w.color_3D8095;
            this.endGradientColor = p229he.LNd998w.color_275183;
            this.selectedTextColor = p229he.LNd998w.cta_color_dark;
            this.unselectedTextColor = p229he.LNd998w.subtitle_color_dark;
        }
    }

    public final void bglEEIR(String urlType, String deeplink) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        final int iM7KrVcu = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.m7KrVcu(deeplink);
        if (iM7KrVcu != -1) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                new p502qd.N1vNRFSd().q1ORKN(activity);
                Object systemService = activity.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                View currentFocus = activity.getCurrentFocus();
                inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
            }
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    Lx1jI.qi41xwp(this.njNibPNp, iM7KrVcu);
                }
            }, 250L);
        }
    }

    public final void bnJzqfq(int i10) {
        this.currentPosition = i10;
    }

    public final MY3jR dtqdTx() {
        androidx.viewpager.widget.MY3jR adapter = rVUZ0kT().tabPager.getAdapter();
        if (adapter instanceof MY3jR) {
            return (MY3jR) adapter;
        }
        return null;
    }

    @Override // net.one97.paytm.homepage.applaunch.RFQ3AA8
    /* JADX INFO: renamed from: elpzZmY, reason: from getter */
    public int getCurrentPosition() {
        return this.currentPosition;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public View getTooltipView(int widgetType, int position) {
        bbm3Ae8Q("SfTooltipPopupManager", "HomeTab HomeFragment: getTooltipView called, position " + position + " , " + rVUZ0kT().bottomTabs.getPosVsViewMap().size());
        if (position < 0 || position >= rVUZ0kT().bottomTabs.getPosVsViewMap().size()) {
            return null;
        }
        return rVUZ0kT().bottomTabs.getPosVsViewMap().get(Integer.valueOf(position));
    }

    public final void hKDYFgjB() throws Throwable {
        MY3jR mY3jR;
        Item.LayoutData layout;
        Item.LayoutData layout2;
        Accessibility accessibility;
        rVUZ0kT().tabPager.getCurrentItem();
        if (this.binding != null && rVUZ0kT().tabPager.getCurrentItem() > 0) {
            net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
            jg4Z0Io9.pIeOLUO0(false);
            jg4Z0Io9.rtsRj().postValue(-1);
            return;
        }
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io10 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        jg4Z0Io10.ceTXybVl().size();
        Thread.currentThread().getName();
        List listCeTXybVl = jg4Z0Io10.ceTXybVl();
        listCeTXybVl.hashCode();
        bPMWP();
        CustomBottomNavigation customBottomNavigation = rVUZ0kT().bottomTabs;
        customBottomNavigation.oZ7qYn();
        customBottomNavigation.qLLw0g();
        int i10 = 0;
        for (Object obj : listCeTXybVl) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Nd.N1vNRFSd n1vNRFSd = (Nd.N1vNRFSd) obj;
            n1vNRFSd.getName();
            Objects.toString(rVUZ0kT().bottomTabs);
            Item item = n1vNRFSd.getItem();
            String accessibilityLabel = (item == null || (accessibility = item.getAccessibility()) == null) ? null : accessibility.getAccessibilityLabel();
            String name = n1vNRFSd.getName();
            String altImageUrl = n1vNRFSd.getAltImageUrl();
            String imageUrl = n1vNRFSd.getImageUrl();
            Item item2 = n1vNRFSd.getItem();
            Integer numValueOf = Integer.valueOf(SFSColorUtils.getParsedColor((item2 == null || (layout2 = item2.getLayout()) == null) ? null : layout2.getLabelColor(), customBottomNavigation.getContext(), this.selectedTextColor));
            Item item3 = n1vNRFSd.getItem();
            customBottomNavigation.osx7Pl0E(accessibilityLabel, name, altImageUrl, imageUrl, new Pair(numValueOf, Integer.valueOf(SFSColorUtils.getParsedColor((item3 == null || (layout = item3.getLayout()) == null) ? null : layout.getTextColor(), customBottomNavigation.getContext(), this.unselectedTextColor))));
            if ("search".equals(n1vNRFSd.getUrlType())) {
                net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.cNOKsX(true);
            }
            i10 = i11;
        }
        hmKWj3();
        nXpFZpm();
        ujRx4Hw0();
        if (this.adapter != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.ceTXybVl());
            MY3jR mY3jR2 = this.adapter;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mY3jR = null;
            } else {
                mY3jR = mY3jR2;
            }
            mY3jR.oZ7qYn(arrayList);
            nixfT0();
        }
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io11 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        jg4Z0Io11.pIeOLUO0(false);
        this.lastTabHashCode = listCeTXybVl.hashCode();
        jg4Z0Io11.rtsRj().postValue(-1);
    }

    public final void hYBrF(boolean isHomeStatusBar, String theme) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Window window = activity.getWindow();
            androidx.core.view.PxxW8Q1 pxxW8Q1AXYSYCVY = androidx.core.view.ZIAa4n.aXYSYCVY(window, window.getDecorView());
            if (this.isDarkMode) {
                pxxW8Q1AXYSYCVY.ivfTYNl(false);
            } else {
                pxxW8Q1AXYSYCVY.ivfTYNl(isHomeStatusBar ? StringsKt.equals("light", theme, true) : true);
            }
        }
    }

    public final void hmKWj3() {
        View bottomTabsBackground = rVUZ0kT().bottomTabs.getBottomTabsBackground();
        if (bottomTabsBackground != null) {
            bottomTabsBackground.setBackgroundColor(SFSColorUtils.getParsedColor(net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.oyaOvpOs(), getContext(), this.fallbackBGColor));
        }
    }

    public final void iQdQxA(boolean showBottomTab, boolean forceCall) {
        if (net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.supclA() || this.isWalkthroughRunning) {
            return;
        }
        if (verQq().getIsTooltipPresent()) {
            if (!forceCall) {
                if (rVUZ0kT().bottomTabs.getVisibility() != 0) {
                    rVUZ0kT().bottomTabs.setVisibility(0);
                    rVUZ0kT().bottomTabs.animate().setDuration(500L).translationY(0.0f);
                }
                LogUtils.d("SHOW_BOTTOM_TAB", "2 current bottom tab visibility: " + rVUZ0kT().bottomTabs.getVisibility());
                return;
            }
            if (showBottomTab) {
                rVUZ0kT().bottomTabs.setVisibility(0);
                Intrinsics.checkNotNull(rVUZ0kT().bottomTabs.animate().setDuration(500L).translationY(0.0f));
            } else {
                rVUZ0kT().bottomTabs.setVisibility(8);
            }
            LogUtils.d("SHOW_BOTTOM_TAB", "1 current bottom tab visibility: " + rVUZ0kT().bottomTabs.getVisibility());
            return;
        }
        LogUtils.d("SHOW_BOTTOM_TAB", "show: " + showBottomTab + " , showBottomTabHTF " + this.showBottomTabHTF);
        boolean z10 = this.showBottomTabHTF;
        if (z10 != showBottomTab) {
            LogUtils.d("SHOW_BOTTOM_TAB", "INSIDE showBottomTabHTF " + z10 + " :showBottomTab " + showBottomTab);
            if (showBottomTab) {
                rVUZ0kT().bottomTabs.animate().setDuration(500L).translationY(0.0f);
            } else {
                rVUZ0kT().bottomTabs.animate().setDuration(500L).translationY(rVUZ0kT().bottomTabs.getHeight());
            }
        }
        LogUtils.d("SHOW_BOTTOM_TAB", "current bottom tab visibility: " + rVUZ0kT().bottomTabs.getVisibility());
        this.showBottomTabHTF = showBottomTab;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public boolean isVerticalScreenActiveToShowTooltip() {
        qd.N1vNRFSd.MY3jR mY3jR = p502qd.N1vNRFSd.eszJ2B0a;
        bbm3Ae8Q("SfTooltipPopupManager", "HomeTabFragment isVerticalScreenActiveToShowTooltip() called " + mY3jR.aXYSYCVY());
        return !mY3jR.aXYSYCVY();
    }

    public final void jMuFaJ(int i10) {
        this.lastSelectedItem = i10;
    }

    /* JADX INFO: renamed from: k5jtefQd, reason: from getter */
    public final int getLastSelectedItem() {
        return this.lastSelectedItem;
    }

    public final void kNsovV() {
        ArrayList arrayListOsx7Pl0E;
        int currentItem = rVUZ0kT().tabPager.getCurrentItem();
        MY3jR mY3jRDtqdTx = dtqdTx();
        if (mY3jRDtqdTx == null || (arrayListOsx7Pl0E = mY3jRDtqdTx.osx7Pl0E()) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : arrayListOsx7Pl0E) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((ITabFragment) obj).onForeGround(i10 == currentItem);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: l67YuttP, reason: from getter */
    public final StoreFrontGAHandler getStoreFrontGAHandler() {
        return this.storeFrontGAHandler;
    }

    public final void lJbmTkk() {
        androidx.lifecycle.VI3TfJlk lifecycle;
        FragmentActivity activity = getActivity();
        if (activity == null || (lifecycle = activity.getLifecycle()) == null) {
            return;
        }
        lifecycle.eszJ2B0a(new HicDZW());
    }

    public final void nXpFZpm() {
        View indicator;
        MetaLayout metaLayoutD3penA = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.d3penA();
        String[] mBgGradient = metaLayoutD3penA != null ? metaLayoutD3penA.getMBgGradient() : null;
        if (mBgGradient == null || mBgGradient.length <= 1) {
            return;
        }
        CustomBottomNavigation customBottomNavigation = rVUZ0kT().bottomTabs;
        Drawable background = (customBottomNavigation == null || (indicator = customBottomNavigation.getIndicator()) == null) ? null : indicator.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColors(new int[]{SFSColorUtils.getParsedColor(mBgGradient[0], getContext(), this.startGradientColor), SFSColorUtils.getParsedColor(mBgGradient[1], getContext(), this.endGradientColor)});
        }
    }

    public final void nixfT0() {
        ArrayList arrayListOsx7Pl0E;
        MY3jR mY3jRDtqdTx = dtqdTx();
        if (mY3jRDtqdTx != null && (arrayListOsx7Pl0E = mY3jRDtqdTx.osx7Pl0E()) != null) {
            int i10 = 0;
            for (Object obj : arrayListOsx7Pl0E) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((ITabFragment) obj).onHomeSettle();
                i10 = i11;
            }
        }
        wfoNLtWI();
        yx4qN1St();
    }

    public final void o5jRF(final CustomBottomNavigation bottomNav, final int lastSelectedItem, long timeBuffer) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.hTBFqFPh(this.njNibPNp, bottomNav, lastSelectedItem);
            }
        }, timeBuffer);
    }

    /* JADX INFO: renamed from: oTNo2, reason: from getter */
    public final int getLastTabHashCode() {
        return this.lastTabHashCode;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        yCg4C59z((SharedHomeVM) new androidx.lifecycle.KpPYc30((FragmentActivity) context).eszJ2B0a(SharedHomeVM.class));
    }

    public final boolean onBackPressed() {
        ArrayList arrayListOsx7Pl0E;
        ITabFragment iTabFragment;
        int currentItem = this.binding != null ? rVUZ0kT().tabPager.getCurrentItem() : 0;
        if (currentItem == 0) {
            return false;
        }
        MY3jR mY3jRDtqdTx = dtqdTx();
        if (mY3jRDtqdTx != null && (arrayListOsx7Pl0E = mY3jRDtqdTx.osx7Pl0E()) != null && (iTabFragment = (ITabFragment) arrayListOsx7Pl0E.get(currentItem)) != null && iTabFragment.onBackPressed()) {
            return true;
        }
        CustomBottomNavigation bottomTabs = rVUZ0kT().bottomTabs;
        Intrinsics.checkNotNullExpressionValue(bottomTabs, "bottomTabs");
        o5jRF(bottomTabs, 0, 0L);
        return true;
    }

    @Override // net.one97.paytm.homepage.applaunch.MY3jR, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean zIsDarkThemeEnabled = p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(getContext());
        this.isDarkMode = zIsDarkThemeEnabled;
        LogUtils.d("HomeTabFragment", "Value of isDarkMode -> " + zIsDarkThemeEnabled);
        lJbmTkk();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p229he.GU39Hcg.lyt_home_tab_fragment, container, false);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        ((HomeTabViewPager) viewInflate.findViewById(p229he.W7Cnq5.tab_pager)).setOffscreenPageLimit(3);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.sharedViewModel = (SharedHomeVM) new androidx.lifecycle.KpPYc30(activity2).eszJ2B0a(SharedHomeVM.class);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        LogUtils.d("Bottom-Tab_Journey", "HomeTabFragment onDestoy() called for darkMode = " + this.isDarkMode);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        SharedHomeVM sharedHomeVM = this.sharedViewModel;
        if (sharedHomeVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sharedHomeVM = null;
        }
        sharedHomeVM.getIsScanBtnVisible().setValue(null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws Throwable {
        Item.LayoutData layout;
        Item.LayoutData layout2;
        Accessibility accessibility;
        Intrinsics.checkNotNullParameter(view, "view");
        LogUtils.d("Bottom-Tab_Journey", "HomeTabFragment onViewCreated() called for darkMode = " + this.isDarkMode);
        super.onViewCreated(view, savedInstanceState);
        verQq().getHomeSettleLiveData().observe(getViewLifecycleOwner(), new GU39Hcg(new Function1() { // from class: net.one97.paytm.homepage.fragment.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.aIDER(this.njNibPNp, (Boolean) obj);
            }
        }));
        String str = null;
        zLvhw((LytHomeTabFragmentBinding) DataBindingUtils.getViewBindingFromView(null, view));
        List listCeTXybVl = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.ceTXybVl();
        rVUZ0kT().tabPager.setOffscreenPageLimit(3);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.adapter = new MY3jR(this, childFragmentManager, new ArrayList(listCeTXybVl));
        LogUtils.d("Bottom-Tab_Journey", "HomeTabFragment onViewCreated() setting adapter = " + this.isDarkMode);
        bPMWP();
        HomeTabViewPager homeTabViewPager = rVUZ0kT().tabPager;
        MY3jR mY3jR = this.adapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mY3jR = null;
        }
        homeTabViewPager.setAdapter(mY3jR);
        CustomBottomNavigation customBottomNavigation = rVUZ0kT().bottomTabs;
        Intrinsics.checkNotNull(customBottomNavigation);
        customBottomNavigation.oZ7qYn();
        customBottomNavigation.qLLw0g();
        int i10 = 0;
        for (Object obj : listCeTXybVl) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Nd.N1vNRFSd n1vNRFSd = (Nd.N1vNRFSd) obj;
            Item item = n1vNRFSd.getItem();
            String accessibilityLabel = (item == null || (accessibility = item.getAccessibility()) == null) ? str : accessibility.getAccessibilityLabel();
            String name = n1vNRFSd.getName();
            String altImageUrl = n1vNRFSd.getAltImageUrl();
            String imageUrl = n1vNRFSd.getImageUrl();
            Item item2 = n1vNRFSd.getItem();
            Integer numValueOf = Integer.valueOf(SFSColorUtils.getParsedColor((item2 == null || (layout2 = item2.getLayout()) == null) ? str : layout2.getLabelColor(), customBottomNavigation.getContext(), this.selectedTextColor));
            Item item3 = n1vNRFSd.getItem();
            customBottomNavigation.osx7Pl0E(accessibilityLabel, name, altImageUrl, imageUrl, new Pair(numValueOf, Integer.valueOf(SFSColorUtils.getParsedColor((item3 == null || (layout = item3.getLayout()) == null) ? null : layout.getTextColor(), customBottomNavigation.getContext(), this.unselectedTextColor))));
            this.storeFrontGAHandler.fireImpression(n1vNRFSd.getItem(), i10);
            if ("search".equals(n1vNRFSd.getUrlType())) {
                net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.cNOKsX(true);
            }
            i10 = i11;
            str = null;
        }
        this.lastTabHashCode = listCeTXybVl.hashCode();
        rVUZ0kT().tabPager.getCurrentItem();
        customBottomNavigation.setOnTabSelectedListener(new LNd998w(customBottomNavigation, listCeTXybVl, customBottomNavigation));
        hmKWj3();
        nXpFZpm();
        net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.rtsRj().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.homepage.fragment.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj2) {
                Lx1jI.yuVF0a(this.njNibPNp, (Integer) obj2);
            }
        });
        verQq().getIsHomeFragmentAtTop().observe(getViewLifecycleOwner(), new GU39Hcg(new Function1() { // from class: net.one97.paytm.homepage.fragment.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Lx1jI.eeNMl(this.njNibPNp, (Boolean) obj2);
            }
        }));
        verQq().m8rcW6(true);
        rVUZ0kT().bottomTabs.setCurrentIndex(0);
        verQq().getIsLaunchTimeBottomTabClick();
        androidx.lifecycle.IMpOqqn.eszJ2B0a(this).eLbhX59K(new XbU7b(null));
        verQq().getUpdateHeaderLiveData().observe(getViewLifecycleOwner(), new GU39Hcg(new Function1() { // from class: net.one97.paytm.homepage.fragment.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Lx1jI.r3XKhbvb(this.njNibPNp, (Integer) obj2);
            }
        }));
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void onWalkthroughSessionComplete(boolean wasWalkthroughComplete) {
        this.isWalkthroughRunning = false;
        ii763sXT(this, true, false, 2, null);
        bbm3Ae8Q("SfTooltipPopupManager", "HomeTabFragment isWalkthroughEnabledSession() called " + wasWalkthroughComplete);
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void prepareForWalkthroughStart() {
        this.isWalkthroughRunning = true;
        TooltipViewProvider.DefaultImpls.prepareForWalkthroughStart(this);
    }

    public final void qCGxj(boolean z10) {
        this.isLangChangeFlow = z10;
    }

    public final LytHomeTabFragmentBinding rVUZ0kT() {
        LytHomeTabFragmentBinding lytHomeTabFragmentBinding = this.binding;
        if (lytHomeTabFragmentBinding != null) {
            return lytHomeTabFragmentBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void ujRx4Hw0() {
        rVUZ0kT().bottomTabs.post(new Runnable() { // from class: net.one97.paytm.homepage.fragment.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.egPsQi(this.njNibPNp);
            }
        });
    }

    public final SharedHomeVM verQq() {
        SharedHomeVM sharedHomeVM = this.sharedHomeVM;
        if (sharedHomeVM != null) {
            return sharedHomeVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedHomeVM");
        return null;
    }

    public final void wfoNLtWI() {
        RecyclerView recyclerViewOnRVScroll;
        try {
            MY3jR mY3jRDtqdTx = dtqdTx();
            ITabFragment iTabFragmentDUI84 = mY3jRDtqdTx != null ? mY3jRDtqdTx.dUI84(this.lastSelectedItem) : null;
            if (iTabFragmentDUI84 != null && (recyclerViewOnRVScroll = iTabFragmentDUI84.onRVScroll()) != null) {
                recyclerViewOnRVScroll.removeOnScrollListener(this.btListener);
            }
            MY3jR mY3jRDtqdTx2 = dtqdTx();
            ITabFragment iTabFragmentDUI85 = mY3jRDtqdTx2 != null ? mY3jRDtqdTx2.dUI84(this.currentPosition) : null;
            RecyclerView recyclerViewOnRVScroll2 = iTabFragmentDUI85 != null ? iTabFragmentDUI85.onRVScroll() : null;
            if (recyclerViewOnRVScroll2 != null) {
                recyclerViewOnRVScroll2.addOnScrollListener(this.btListener);
            }
        } catch (Error e10) {
            LogUtils.d("HomeTabFragment", "Exception in handleRVScrollListener " + e10.getMessage());
        } catch (Exception e11) {
            LogUtils.d("HomeTabFragment", "Exception in handleRVScrollListener " + e11.getMessage());
        }
    }

    @Override // net.one97.paytm.homepage.applaunch.RFQ3AA8
    public View wzitIAJ8() {
        return rVUZ0kT().bottomTabs;
    }

    public final boolean xUx1Ru(int lastSelectedItem, int position) {
        return lastSelectedItem == 0 && position == 0;
    }

    public final void y2LsG() {
        ArrayList arrayListOsx7Pl0E;
        bbm3Ae8Q("toolTipInitialisation", "dismissTooltipsForSFHomeFragmentChild() called");
        MY3jR mY3jRDtqdTx = dtqdTx();
        if (mY3jRDtqdTx == null || (arrayListOsx7Pl0E = mY3jRDtqdTx.osx7Pl0E()) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : arrayListOsx7Pl0E) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ITabFragment iTabFragment = (ITabFragment) obj;
            int i12 = this.lastSelectedItem;
            if (i10 == i12) {
                bbm3Ae8Q("toolTipInitialisation", "dismissTooltipsForSFHomeFragmentChild() called resetting walkthrough for " + i12);
                SFHomeFragment sFHomeFragment = iTabFragment instanceof SFHomeFragment ? (SFHomeFragment) iTabFragment : null;
                if (sFHomeFragment != null) {
                    sFHomeFragment.qwNwr2s();
                }
            }
            SFHomeFragment sFHomeFragment2 = iTabFragment instanceof SFHomeFragment ? (SFHomeFragment) iTabFragment : null;
            if (sFHomeFragment2 != null) {
                sFHomeFragment2.emls58();
            }
            i10 = i11;
        }
    }

    public final void yCg4C59z(SharedHomeVM sharedHomeVM) {
        Intrinsics.checkNotNullParameter(sharedHomeVM, "<set-?>");
        this.sharedHomeVM = sharedHomeVM;
    }

    public final void yx4qN1St() {
        HomeTabViewPager homeTabViewPager;
        HomeTabViewPager homeTabViewPager2;
        LogUtils.d("HomeTabFragment", "setBottomTabVisibilityObserver: Started");
        try {
            MY3jR mY3jRDtqdTx = dtqdTx();
            ViewGroup.LayoutParams layoutParams = null;
            ITabFragment iTabFragmentDUI84 = mY3jRDtqdTx != null ? mY3jRDtqdTx.dUI84(this.currentPosition) : null;
            RecyclerView recyclerViewOnRVScroll = iTabFragmentDUI84 != null ? iTabFragmentDUI84.onRVScroll() : null;
            if (!net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.supclA() && recyclerViewOnRVScroll != null) {
                LogUtils.d("HomeTabFragment", "setBottomTabVisibilityObserver: StickyBottomTab is false and recyclerView is not null");
                LytHomeTabFragmentBinding lytHomeTabFragmentBindingRVUZ0kT = rVUZ0kT();
                if (((lytHomeTabFragmentBindingRVUZ0kT == null || (homeTabViewPager2 = lytHomeTabFragmentBindingRVUZ0kT.tabPager) == null) ? null : homeTabViewPager2.getLayoutParams()) instanceof ConstraintLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams2 = rVUZ0kT().tabPager.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).height = -1;
                }
                LytHomeTabFragmentBinding lytHomeTabFragmentBindingRVUZ0kT2 = rVUZ0kT();
                if (lytHomeTabFragmentBindingRVUZ0kT2 != null && (homeTabViewPager = lytHomeTabFragmentBindingRVUZ0kT2.tabPager) != null) {
                    layoutParams = homeTabViewPager.getLayoutParams();
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.LayoutParams layoutParams3 = rVUZ0kT().tabPager.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams3).setMargins(0, 0, 0, 0);
                    return;
                }
                return;
            }
            zHXKq7();
            LogUtils.d("HomeTabFragment", "setBottomTabVisibilityObserver: StickyBottomTab is true or recyclerView is null");
        } catch (Error e10) {
            zHXKq7();
            LogUtils.e("HomeTabFragment", "setBottomTabVisibilityObserver: Error occurred - " + e10.getMessage());
        } catch (Exception e11) {
            zHXKq7();
            LogUtils.e("HomeTabFragment", "setBottomTabVisibilityObserver: Exception occurred - " + e11.getMessage());
        }
    }

    public final void zHXKq7() {
        HomeTabViewPager homeTabViewPager;
        HomeTabViewPager homeTabViewPager2;
        LytHomeTabFragmentBinding lytHomeTabFragmentBindingRVUZ0kT = rVUZ0kT();
        ViewGroup.LayoutParams layoutParams = null;
        if (((lytHomeTabFragmentBindingRVUZ0kT == null || (homeTabViewPager2 = lytHomeTabFragmentBindingRVUZ0kT.tabPager) == null) ? null : homeTabViewPager2.getLayoutParams()) instanceof ConstraintLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams2 = rVUZ0kT().tabPager.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).height = -1;
        }
        LytHomeTabFragmentBinding lytHomeTabFragmentBindingRVUZ0kT2 = rVUZ0kT();
        if (lytHomeTabFragmentBindingRVUZ0kT2 != null && (homeTabViewPager = lytHomeTabFragmentBindingRVUZ0kT2.tabPager) != null) {
            layoutParams = homeTabViewPager.getLayoutParams();
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams3 = rVUZ0kT().tabPager.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).setMargins(0, 0, 0, ViewUtils.convertDpToPixel(67.0f, getContext()));
        }
    }

    public final void zLvhw(LytHomeTabFragmentBinding lytHomeTabFragmentBinding) {
        Intrinsics.checkNotNullParameter(lytHomeTabFragmentBinding, "<set-?>");
        this.binding = lytHomeTabFragmentBinding;
    }

    public final void zqnm7T() {
        final androidx.lifecycle.AfGFIA forceRefreshLiveData = HomeUtils.INSTANCE.getForceRefreshLiveData();
        SFInterface.INSTANCE.log("Going to observe " + forceRefreshLiveData + " for Home Tab Fragment");
        forceRefreshLiveData.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.homepage.fragment.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                Lx1jI.gPR8wSDL(forceRefreshLiveData, this, (ForceReloadHomeModel) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        LogUtils.d("Bottom-Tab_Journey", LXsi.fHkboFSu + rVUZ0kT().tabPager.getOffscreenPageLimit() + " , selected state " + this.lastSelectedItem);
    }

    private final void bbm3Ae8Q(String tag, String msg) {
    }
}
