package net.one97.paytm.homepage.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.viewmodel.SharedHomeVM;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0004R\u0016\u0010\u0019\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/homepage/fragment/UjGBKKw;", "Lsd/HicDZW;", "Lnet/one97/paytm/homepage/fragment/AfGFIA;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onHomeSettle", "", "catQJwg", "()Ljava/lang/String;", "lF33E", "njNibPNp", "Ljava/lang/String;", "embeddedChildName", "vo5p9AUA", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UjGBKKw extends p562sd.HicDZW implements AfGFIA {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String embeddedChildName = "chat";
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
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

    public static final Unit mEx3H(UjGBKKw ujGBKKw, Pair pair) {
        if (((Boolean) pair.getFirst()).booleanValue()) {
            ujGBKKw.onHomeSettle();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: catQJwg, reason: from getter */
    public String getEmbeddedChildName() {
        return this.embeddedChildName;
    }

    public RNKsLmd fNlKEW8() {
        return AfGFIA.MY3jR.eszJ2B0a(this);
    }

    public RNKsLmd k1LND7E1(Context context) {
        return AfGFIA.MY3jR.aXYSYCVY(this, context);
    }

    public final void lF33E() {
        int i10 = p229he.W7Cnq5.right_view_pager_child_container;
        if (getChildFragmentManager().yRhi0ouT(i10) != null) {
            return;
        }
        Pair fragment = fNlKEW8().getFragment();
        Fragment fragment2 = (Fragment) fragment.component1();
        this.embeddedChildName = (String) fragment.component2();
        Objects.toString(fragment2);
        getChildFragmentManager().rtsRj().n84TFkA9(i10, fragment2, "RightViewPagerFragment.embedded").uTIfLNK0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(p229he.GU39Hcg.fragment_right_view_pager, container, false);
    }

    public void onHomeSettle() {
        RNKsLmd rNKsLmdK1LND7E1;
        Object objM429constructorimpl;
        int i10 = p229he.W7Cnq5.right_view_pager_child_container;
        if (getChildFragmentManager().yRhi0ouT(i10) != null) {
            return;
        }
        Context context = getContext();
        if (context == null || (rNKsLmdK1LND7E1 = k1LND7E1(context)) == null) {
            lF33E();
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Pair fragment = rNKsLmdK1LND7E1.getFragment();
            Fragment fragment2 = (Fragment) fragment.component1();
            this.embeddedChildName = (String) fragment.component2();
            Objects.toString(fragment2);
            getChildFragmentManager().rtsRj().n84TFkA9(i10, fragment2, "RightViewPagerFragment.embedded").uTIfLNK0();
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            lF33E();
        }
        Result.m428boximpl(objM429constructorimpl);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ((SharedHomeVM) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(SharedHomeVM.class)).getIsScanBtnVisible().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.homepage.fragment.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UjGBKKw.mEx3H(this.njNibPNp, (Pair) obj);
            }
        }));
    }
}
