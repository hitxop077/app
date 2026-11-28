package net.one97.paytm.passbook.search.fragment;

import Fh.GMtmhHQ;
import Fh.H8UuVVi;
import Fh.XR9Xco;
import Jg.UthFilterValue;
import Z1.RXa.UMYqOM;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002&'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lnet/one97/paytm/passbook/search/fragment/HicDZW;", "Lsd/HicDZW;", "LFh/H8UuVVi;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LJg/Lx1jI;", "value", "bHQIPFRl", "(LJg/Lx1jI;)V", "catQJwg", "Landroidx/recyclerview/widget/RecyclerView;", "njNibPNp", "Landroidx/recyclerview/widget/RecyclerView;", "rvFilter", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "vo5p9AUA", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "selectedUTHFilter", "LFh/GMtmhHQ;", "gmzPK", "LFh/GMtmhHQ;", "adapter", "zYD7SXW6", "MY3jR", "AAnYcst", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HicDZW extends p562sd.HicDZW implements H8UuVVi {
    public static AAnYcst fdmP9GD;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public GMtmhHQ adapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RecyclerView rvFilter;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UthFilter selectedUTHFilter;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void pe41HzYS(UthFilter uthFilter, UthFilterValue uthFilterValue);
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.search.fragment.HicDZW$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final HicDZW eszJ2B0a(UthFilter filter, AAnYcst listener) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            Intrinsics.checkNotNullParameter(listener, "listener");
            HicDZW.fdmP9GD = listener;
            HicDZW hicDZW = new HicDZW();
            Bundle bundle = new Bundle();
            bundle.putParcelable(UMYqOM.jHQl, filter);
            hicDZW.setArguments(bundle);
            return hicDZW;
        }
    }

    @Override // Fh.H8UuVVi
    public void bHQIPFRl(UthFilterValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        UthFilter uthFilter = this.selectedUTHFilter;
        if (uthFilter != null) {
            AAnYcst aAnYcst = fdmP9GD;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                aAnYcst = null;
            }
            aAnYcst.pe41HzYS(uthFilter, value);
        }
    }

    public final void catQJwg() {
        List<UthFilterValue> values;
        UthFilter uthFilter = this.selectedUTHFilter;
        if (uthFilter != null) {
            GMtmhHQ gMtmhHQ = new GMtmhHQ(uthFilter);
            this.adapter = gMtmhHQ;
            gMtmhHQ.mTWLV(this);
            RecyclerView recyclerView = this.rvFilter;
            ArrayList arrayList = null;
            GMtmhHQ gMtmhHQ2 = null;
            arrayList = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvFilter");
                recyclerView = null;
            }
            GMtmhHQ gMtmhHQ3 = this.adapter;
            if (gMtmhHQ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                gMtmhHQ3 = null;
            }
            recyclerView.setAdapter(gMtmhHQ3);
            RecyclerView recyclerView2 = this.rvFilter;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvFilter");
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
            if (Intrinsics.areEqual(uthFilter.getRequestParam(), "amountRange")) {
                List<UthFilterValue> values2 = uthFilter.getValues();
                if (Intrinsics.areEqual(values2 != null ? Boolean.valueOf(values2.isEmpty()) : null, Boolean.FALSE)) {
                    UthFilterValue uthFilterValue = new UthFilterValue(null, null, false, false, null, null, null, null, null, null, null, null, false, false, null, null, 65535, null);
                    GMtmhHQ gMtmhHQ4 = this.adapter;
                    if (gMtmhHQ4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        gMtmhHQ2 = gMtmhHQ4;
                    }
                    gMtmhHQ2.submitList(CollectionsKt.listOf(new XR9Xco(uthFilterValue, uthFilter.getMultiValueSelect(), uthFilter.getRequestParam())));
                    return;
                }
                return;
            }
            GMtmhHQ gMtmhHQ5 = this.adapter;
            if (gMtmhHQ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                gMtmhHQ5 = null;
            }
            UthFilter uthFilter2 = this.selectedUTHFilter;
            if (uthFilter2 != null && (values = uthFilter2.getValues()) != null) {
                List<UthFilterValue> list = values;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (UthFilterValue uthFilterValue2 : list) {
                    UthFilter uthFilter3 = this.selectedUTHFilter;
                    Boolean multiValueSelect = uthFilter3 != null ? uthFilter3.getMultiValueSelect() : null;
                    UthFilter uthFilter4 = this.selectedUTHFilter;
                    arrayList2.add(new XR9Xco(uthFilterValue2, multiValueSelect, uthFilter4 != null ? uthFilter4.getRequestParam() : null));
                }
                arrayList = arrayList2;
            }
            gMtmhHQ5.submitList(arrayList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.selectedUTHFilter = arguments != null ? (UthFilter) arguments.getParcelable("UTHFilter") : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(VI3TfJlk.pb_layout_subfilters, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.rvFilter = (RecyclerView) view.findViewById(U080F.rv_sub_filter);
        catQJwg();
    }
}
