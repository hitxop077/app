package W3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.scanner.viewmodel.ScannerSFVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.view.fragment.SFBaseFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0014¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020 H\u0016¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020 H\u0014¢\u0006\u0004\b&\u0010\"J\u000f\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b'\u0010\"J\u000f\u0010(\u001a\u00020\u0007H\u0014¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0014¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020 H\u0014¢\u0006\u0004\b+\u0010\"J\u000f\u0010,\u001a\u00020 H\u0014¢\u0006\u0004\b,\u0010\"R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"LW3/VI3TfJlk;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "LW3/XbU7b;", "<init>", "()V", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "data", "", "oXxpXY", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "rOicYIrx", "", "getSFUrl", "()Ljava/lang/String;", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "getVerticalAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "", "isRVAnimationDisabled", "()Z", "hideLoader", "hideNoNetwork", "isHeaderSFSupported", "isLoaderVisible", "onBackPressSFSupported", "showErrorLayout", "showLoader", "showNoNetwork", "isCacheEnabled", "isCacheDelayEnabled", "Lcom/paytm/android/pd/scanner/viewmodel/ScannerSFVM;", "njNibPNp", "Landroidx/lifecycle/D4KLUvX;", "dxmdhl6", "()Lcom/paytm/android/pd/scanner/viewmodel/ScannerSFVM;", "sfVM", "LX3/MY3jR;", "vo5p9AUA", "Lkotlin/Lazy;", "wPmIc", "()LX3/MY3jR;", "sfAdapter", "gmzPK", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VI3TfJlk extends SFBaseFragment implements XbU7b {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final D4KLUvX sfVM = new D4KLUvX(Reflection.getOrCreateKotlinClass(ScannerSFVM.class), new Function0() { // from class: W3.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VI3TfJlk.zECWbFJ(this.njNibPNp);
        }
    }, new Function0() { // from class: W3.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VI3TfJlk.tGEOvI2();
        }
    }, null, 8, null);

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy sfAdapter = LazyKt.lazy(new Function0() { // from class: W3.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VI3TfJlk.oBgel(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFDataObserver {
        public AAnYcst() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return true;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            super.onSanitizationSuccess(requestType, data);
            VI3TfJlk.this.oXxpXY(data);
        }
    }

    /* JADX INFO: renamed from: W3.VI3TfJlk$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk eszJ2B0a() {
            return new VI3TfJlk();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements KpPYc30.RFQ3AA8 {
        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new ScannerSFVM();
        }
    }

    public static final X3.MY3jR oBgel(VI3TfJlk vI3TfJlk) {
        return new X3.MY3jR(vI3TfJlk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oXxpXY(SanitizedResponseModel data) {
        Object next;
        Long l10;
        List<View> rvWidgets = data.getRvWidgets();
        View view = null;
        if (rvWidgets != null) {
            ArrayList arrayList = new ArrayList();
            for (View view2 : rvWidgets) {
                List<Item> list = view2.getmViewItems();
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        Long l11 = ((Item) it2.next()).getmPriority();
                        if (l11 != null) {
                            arrayList2.add(l11);
                        }
                    }
                    l10 = (Long) CollectionsKt.minOrNull((Iterable) arrayList2);
                } else {
                    l10 = null;
                }
                Pair pair = l10 != null ? TuplesKt.to(view2, l10) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    long jLongValue = ((Number) ((Pair) next).getSecond()).longValue();
                    do {
                        Object next2 = it3.next();
                        long jLongValue2 = ((Number) ((Pair) next2).getSecond()).longValue();
                        if (jLongValue > jLongValue2) {
                            next = next2;
                            jLongValue = jLongValue2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            Pair pair2 = (Pair) next;
            if (pair2 != null) {
                view = (View) pair2.getFirst();
            }
        }
        if (view != null) {
            data.setRenderList(CollectionsKt.arrayListOf(view));
        }
    }

    public static final KpPYc30.RFQ3AA8 tGEOvI2() {
        return new RFQ3AA8();
    }

    public static final PNhZ1c zECWbFJ(VI3TfJlk vI3TfJlk) {
        return vI3TfJlk.requireActivity().getViewModelStore();
    }

    public final ScannerSFVM dxmdhl6() {
        return (ScannerSFVM) this.sfVM.getValue();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new AAnYcst();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        android.view.View viewFindViewById = requireView().findViewById(p760z3.Bv3FS.recyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (RecyclerView) viewFindViewById;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public String getSFUrl() {
        return "https://storefront.paytm.com/v2/h/new-scan-and-pay-storefront-1";
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    /* JADX INFO: renamed from: getVerticalAdapter */
    public SFRVHybridAdapter getNewToMobileAdapter() {
        return wPmIc();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheDelayEnabled() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isHeaderSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isRVAnimationDisabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        android.view.View viewInflate = inflater.inflate(p760z3.VVpVRy.mte_scanner_sf_frag, container, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(p760z3.Bv3FS.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(wPmIc());
        return viewInflate;
    }

    @Override // W3.XbU7b
    public void rOicYIrx() {
        dxmdhl6().wsnPLH(wPmIc().getCurrentList().size());
    }

    public final X3.MY3jR wPmIc() {
        return (X3.MY3jR) this.sfAdapter.getValue();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
    }
}
