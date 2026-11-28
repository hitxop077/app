package androidx.navigation.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.VVpVRy;
import androidx.lifecycle.PNhZ1c;
import androidx.navigation.fragment.NavHostFragment;
import i1h2bg.AAnYcst;
import i1h2bg.U080F;
import i1h2bg.VI3TfJlk;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p4g65ppv.LNd998w;
import sw8h7mi.W7Cnq5;
import u7rjw8k1.Ctz0A;
import u7rjw8k1.D4KLUvX;
import u7rjw8k1.EY5bX;
import u7rjw8k1.HUwff;
import u7rjw8k1.IDClkQ0;
import u7rjw8k1.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0015¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\nH\u0017¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004R\u001b\u0010\u000f\u001a\u00020\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/Fragment;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lu7rjw8k1/D4KLUvX;", "navHostController", "zECWbFJ", "(Lu7rjw8k1/D4KLUvX;)V", "Lu7rjw8k1/EY5bX;", "navController", "oBgel", "(Lu7rjw8k1/EY5bX;)V", "Lu7rjw8k1/HUwff;", "Landroidx/navigation/fragment/FragmentNavigator$AAnYcst;", "k1LND7E1", "()Lu7rjw8k1/HUwff;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/util/AttributeSet;", "attrs", "onInflate", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "njNibPNp", "Lkotlin/Lazy;", "lF33E", "()Lu7rjw8k1/D4KLUvX;", "vo5p9AUA", "Landroid/view/View;", "viewParent", "", "gmzPK", "I", "graphId", "", "zYD7SXW6", "Z", "defaultNavHost", "mEx3H", "()I", "containerId", "xINpNt2d", "MY3jR", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NavHostFragment extends Fragment {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int graphId;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy navHostController = LazyKt.lazy(new Function0() { // from class: i1h2bg.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NavHostFragment.wPmIc(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View viewParent;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean defaultNavHost;

    /* JADX INFO: renamed from: androidx.navigation.fragment.NavHostFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EY5bX eszJ2B0a(Fragment fragment) {
            Dialog dialog;
            Window window;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            for (Fragment parentFragment = fragment; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof NavHostFragment) {
                    return ((NavHostFragment) parentFragment).lF33E();
                }
                Fragment fragmentO2Yc6s8 = parentFragment.getParentFragmentManager().o2Yc6s8();
                if (fragmentO2Yc6s8 instanceof NavHostFragment) {
                    return ((NavHostFragment) fragmentO2Yc6s8).lF33E();
                }
            }
            View view = fragment.getView();
            if (view != null) {
                return Ctz0A.eLbhX59K(view);
            }
            View decorView = null;
            VVpVRy vVpVRy = fragment instanceof VVpVRy ? (VVpVRy) fragment : null;
            if (vVpVRy != null && (dialog = vVpVRy.getDialog()) != null && (window = dialog.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            if (decorView != null) {
                return Ctz0A.eLbhX59K(decorView);
            }
            throw new IllegalStateException("Fragment " + fragment + " does not have a NavController set");
        }

        public Companion() {
        }
    }

    public static final Bundle dxmdhl6(D4KLUvX d4KLUvX) {
        Bundle bundleSVizei = d4KLUvX.sVizei();
        if (bundleSVizei != null) {
            return bundleSVizei;
        }
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return EMPTY;
    }

    public static final Bundle oXxpXY(NavHostFragment navHostFragment) {
        int i10 = navHostFragment.graphId;
        if (i10 != 0) {
            return LNd998w.aXYSYCVY(TuplesKt.to("android-support-nav:fragment:graphId", Integer.valueOf(i10)));
        }
        Bundle bundle = Bundle.EMPTY;
        Intrinsics.checkNotNull(bundle);
        return bundle;
    }

    public static final D4KLUvX wPmIc(final NavHostFragment navHostFragment) {
        Context context = navHostFragment.getContext();
        if (context == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached");
        }
        final D4KLUvX d4KLUvX = new D4KLUvX(context);
        d4KLUvX.hOK23P5(navHostFragment);
        PNhZ1c viewModelStore = navHostFragment.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        d4KLUvX.yiLiUsMh(viewModelStore);
        navHostFragment.zECWbFJ(d4KLUvX);
        Bundle bundleEszJ2B0a = navHostFragment.getSavedStateRegistry().eszJ2B0a("android-support-nav:fragment:navControllerState");
        if (bundleEszJ2B0a != null) {
            d4KLUvX.fIz14cTt(bundleEszJ2B0a);
        }
        navHostFragment.getSavedStateRegistry().eLbhX59K("android-support-nav:fragment:navControllerState", new W7Cnq5.AAnYcst() { // from class: i1h2bg.VVpVRy
            @Override // sw8h7mi.W7Cnq5.AAnYcst
            public final Bundle eszJ2B0a() {
                return NavHostFragment.dxmdhl6(d4KLUvX);
            }
        });
        Bundle bundleEszJ2B0a2 = navHostFragment.getSavedStateRegistry().eszJ2B0a("android-support-nav:fragment:graphId");
        if (bundleEszJ2B0a2 != null) {
            navHostFragment.graphId = bundleEszJ2B0a2.getInt("android-support-nav:fragment:graphId");
        }
        navHostFragment.getSavedStateRegistry().eLbhX59K("android-support-nav:fragment:graphId", new W7Cnq5.AAnYcst() { // from class: i1h2bg.SFMiYa
            @Override // sw8h7mi.W7Cnq5.AAnYcst
            public final Bundle eszJ2B0a() {
                return NavHostFragment.oXxpXY(this.eszJ2B0a);
            }
        });
        int i10 = navHostFragment.graphId;
        if (i10 != 0) {
            d4KLUvX.m7KrVcu(i10);
            return d4KLUvX;
        }
        Bundle arguments = navHostFragment.getArguments();
        int i11 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
        Bundle bundle = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
        if (i11 != 0) {
            d4KLUvX.rrOpSI(i11, bundle);
        }
        return d4KLUvX;
    }

    public HUwff k1LND7E1() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return new FragmentNavigator(contextRequireContext, childFragmentManager, mEx3H());
    }

    public final D4KLUvX lF33E() {
        return (D4KLUvX) this.navHostController.getValue();
    }

    public final int mEx3H() {
        int id2 = getId();
        return (id2 == 0 || id2 == -1) ? U080F.nav_host_fragment_container : id2;
    }

    public void oBgel(EY5bX navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        LzHtV lzHtVSMxPLer = navController.sMxPLer();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        lzHtVSMxPLer.eLbhX59K(new AAnYcst(contextRequireContext, childFragmentManager));
        navController.sMxPLer().eLbhX59K(k1LND7E1());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.defaultNavHost) {
            getParentFragmentManager().rtsRj().mK94T(this).zPJpxWz();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        lF33E();
        if (savedInstanceState != null && savedInstanceState.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.defaultNavHost = true;
            getParentFragmentManager().rtsRj().mK94T(this).zPJpxWz();
        }
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(mEx3H());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View view = this.viewParent;
        if (view != null && Ctz0A.eLbhX59K(view) == lF33E()) {
            Ctz0A.oZ7qYn(view, null);
        }
        this.viewParent = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context context, AttributeSet attrs, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.onInflate(context, attrs, savedInstanceState);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, IDClkQ0.NavHost);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(IDClkQ0.NavHost_navGraph, 0);
        if (resourceId != 0) {
            this.graphId = resourceId;
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, VI3TfJlk.NavHostFragment);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes2.getBoolean(VI3TfJlk.NavHostFragment_defaultNavHost, false)) {
            this.defaultNavHost = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.defaultNavHost) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        Ctz0A.oZ7qYn(view, lF33E());
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.viewParent = view2;
            Intrinsics.checkNotNull(view2);
            if (view2.getId() == getId()) {
                View view3 = this.viewParent;
                Intrinsics.checkNotNull(view3);
                Ctz0A.oZ7qYn(view3, lF33E());
            }
        }
    }

    public void zECWbFJ(D4KLUvX navHostController) {
        Intrinsics.checkNotNullParameter(navHostController, "navHostController");
        oBgel(navHostController);
    }
}
