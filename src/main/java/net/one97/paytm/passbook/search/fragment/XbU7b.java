package net.one97.paytm.passbook.search.fragment;

import Fh.ItX6BnZf;
import Jg.UthFilterValue;
import Tm.Ulw.WLAGPlVMjw;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.UvR31Td;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.beans.searchFilterV2.DateRange;
import net.one97.paytm.passbook.beans.searchFilterV2.FilterValidation;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.search.SearchFilterMapHandler;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.Lx1jI;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001kB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\b2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020#0)j\b\u0012\u0004\u0012\u00020#`*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u000200H\u0002¢\u0006\u0004\b4\u00102J\u001f\u00107\u001a\u0002002\u0006\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u0002002\b\u00109\u001a\u0004\u0018\u00010#2\u0006\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u00108J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0005J\u0017\u0010@\u001a\u00020\b2\u0006\u00105\u001a\u00020#H\u0002¢\u0006\u0004\b@\u0010AJ%\u0010F\u001a\u00020\b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001f0B2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\u0005R\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u00020#0T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00020#0T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010VR$\u0010a\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010RR\u0016\u0010i\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010R¨\u0006l"}, d2 = {"Lnet/one97/paytm/passbook/search/fragment/XbU7b;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "LFh/GU39Hcg;", "Lnet/one97/paytm/passbook/search/fragment/HicDZW$AAnYcst;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getTheme", "()I", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "LFh/HicDZW;", "data", "nDrscDv", "(LFh/HicDZW;)V", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "LJg/Lx1jI;", "value", "pe41HzYS", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;LJg/Lx1jI;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "filterList", "ncaY0ovd", "(Ljava/util/ArrayList;)V", "initViews", "(Landroid/view/View;)V", "", "verQq", "()Z", "kizXFy", "bPMWP", "uthFilter", "index", "xdu68", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;I)Z", "dateRangeFilter", "pos", "cHqesYC", "eKMa02P", "awwDYus", "eYV4OT", "zHXKq7", "dtqdTx", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;)V", "", "currentList", "", "title", "l67YuttP", "(Ljava/util/List;Ljava/lang/String;)V", "sxFvHXY", "Landroidx/appcompat/widget/AppCompatImageView;", "njNibPNp", "Landroidx/appcompat/widget/AppCompatImageView;", "closeIcon", "Landroidx/recyclerview/widget/RecyclerView;", "vo5p9AUA", "Landroidx/recyclerview/widget/RecyclerView;", "mainFilterRv", "gmzPK", "Z", "mFilterApplied", "", "zYD7SXW6", "Ljava/util/List;", "mFilterListTemp", "xINpNt2d", "uthFilterList", "Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "fdmP9GD", "Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "nZA6mbkU", "()Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "wfoNLtWI", "(Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;)V", "searchFilterMapHandler", "LFh/ItX6BnZf;", "vskcqLTQ", "LFh/ItX6BnZf;", "adapter", "pz7TsV", "isQuickFilter", "dNE3s", "isAfterSearch", "i2VlO", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends net.one97.paytm.passbook.base.RFQ3AA8 implements Fh.GU39Hcg, HicDZW.AAnYcst {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isAfterSearch;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public SearchFilterMapHandler searchFilterMapHandler;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean mFilterApplied;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AppCompatImageView closeIcon;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isQuickFilter;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RecyclerView mainFilterRv;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ItX6BnZf adapter;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public List uthFilterList;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List mFilterListTemp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ SearchFilterMapHandler $safeSearchFilterMapHandler;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(SearchFilterMapHandler searchFilterMapHandler, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$safeSearchFilterMapHandler = searchFilterMapHandler;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$safeSearchFilterMapHandler, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SearchFilterMapHandler searchFilterMapHandler = this.$safeSearchFilterMapHandler;
                return searchFilterMapHandler.fk0tr(searchFilterMapHandler.gA0EO(searchFilterMapHandler.bsO5Vo()));
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HashMap<String, HashMap<String, ArrayList<String>>>> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(UthFilter uthFilter) {
            return Intrinsics.areEqual(uthFilter.getRequestParam(), "dateRange");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(Function1 function1, Object obj) {
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0098  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:36:0x00db  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:50:0x0109  */
        /* JADX WARN: Code duplicated, block: B:55:0x011d  */
        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
        /* JADX WARN: Code duplicated, block: B:58:0x0122  */
        /* JADX WARN: Code duplicated, block: B:66:0x0151  */
        /* JADX WARN: Code duplicated, block: B:70:0x0172  */
        /* JADX WARN: Code duplicated, block: B:73:0x0183  */
        /* JADX WARN: Code duplicated, block: B:74:0x0187  */
        /* JADX WARN: Code duplicated, block: B:78:0x00ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x00a7 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SearchFilterMapHandler searchFilterMapHandler;
            List list;
            ArrayList arrayList;
            ArrayList arrayList2;
            int i10;
            ItX6BnZf itX6BnZf;
            ItX6BnZf itX6BnZf2;
            List list2;
            String displayName;
            List<UthFilterValue> values;
            int i11;
            boolean z10;
            List<UthFilterValue> list3;
            Iterator<T> it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.label;
            ItX6BnZf itX6BnZf3 = null;
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                List list4 = XbU7b.this.uthFilterList;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uthFilterList");
                    list4 = null;
                }
                List mutableList = CollectionsKt.toMutableList((Collection) list4);
                final Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.search.fragment.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(XbU7b.AAnYcst.invokeSuspend$lambda$0((UthFilter) obj2));
                    }
                };
                mutableList.removeIf(new Predicate() { // from class: net.one97.paytm.passbook.search.fragment.GU39Hcg
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return XbU7b.AAnYcst.invokeSuspend$lambda$1(function1, obj2);
                    }
                });
                XbU7b xbU7b = XbU7b.this;
                List list5 = mutableList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((UthFilter) it3.next()).clone());
                }
                xbU7b.mFilterListTemp = arrayList3;
                SearchFilterMapHandler searchFilterMapHandler2 = XbU7b.this.getSearchFilterMapHandler();
                if (searchFilterMapHandler2 != null) {
                    UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                    MY3jR mY3jR = new MY3jR(searchFilterMapHandler2, null);
                    this.L$0 = searchFilterMapHandler2;
                    this.label = 1;
                    Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                    if (objDUI84 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    searchFilterMapHandler = searchFilterMapHandler2;
                    obj = objDUI84;
                }
                list = XbU7b.this.mFilterListTemp;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
                    list = null;
                }
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((UthFilter) obj2).getDisplayName() != null) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                i10 = 0;
                for (Object obj3 : arrayList) {
                    int i13 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    UthFilter uthFilter = (UthFilter) obj3;
                    displayName = uthFilter.getDisplayName();
                    if (displayName == null) {
                        displayName = "";
                    }
                    values = uthFilter.getValues();
                    if (values != null) {
                        list3 = values;
                        if ((list3 instanceof Collection) || !list3.isEmpty()) {
                            it2 = list3.iterator();
                            i11 = 0;
                            while (it2.hasNext()) {
                                if (!((UthFilterValue) it2.next()).getSelected() && (i11 = i11 + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i11 = 0;
                        }
                    } else {
                        i11 = 0;
                    }
                    if (i10 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    arrayList2.add(new Fh.HicDZW(displayName, i11, z10));
                    i10 = i13;
                }
                if (!arrayList2.isEmpty() && XbU7b.this.isAdded()) {
                    UvR31Td uvR31TdRtsRj = XbU7b.this.getChildFragmentManager().rtsRj();
                    int i14 = U080F.containerView;
                    HicDZW.Companion mY3jR2 = HicDZW.INSTANCE;
                    list2 = XbU7b.this.mFilterListTemp;
                    if (list2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
                        list2 = null;
                    }
                    uvR31TdRtsRj.oyaOvpOs(i14, mY3jR2.eszJ2B0a((UthFilter) list2.get(0), XbU7b.this)).zPJpxWz();
                }
                itX6BnZf = XbU7b.this.adapter;
                if (itX6BnZf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    itX6BnZf = null;
                }
                itX6BnZf.uTIfLNK0(XbU7b.this);
                itX6BnZf2 = XbU7b.this.adapter;
                if (itX6BnZf2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    itX6BnZf3 = itX6BnZf2;
                }
                itX6BnZf3.submitList(arrayList2);
                return Unit.INSTANCE;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            searchFilterMapHandler = (SearchFilterMapHandler) this.L$0;
            ResultKt.throwOnFailure(obj);
            searchFilterMapHandler.sgXstV((HashMap) obj);
            list = XbU7b.this.mFilterListTemp;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
                list = null;
            }
            arrayList = new ArrayList();
            while (r12.hasNext()) {
                if (((UthFilter) obj2).getDisplayName() != null) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            i10 = 0;
            while (r1.hasNext()) {
                int i15 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UthFilter uthFilter2 = (UthFilter) obj3;
                displayName = uthFilter2.getDisplayName();
                if (displayName == null) {
                    displayName = "";
                }
                values = uthFilter2.getValues();
                if (values != null) {
                    list3 = values;
                    if (list3 instanceof Collection) {
                    }
                    it2 = list3.iterator();
                    i11 = 0;
                    while (it2.hasNext()) {
                        if (!((UthFilterValue) it2.next()).getSelected()) {
                        }
                    }
                } else {
                    i11 = 0;
                }
                if (i10 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList2.add(new Fh.HicDZW(displayName, i11, z10));
                i10 = i15;
            }
            if (!arrayList2.isEmpty()) {
                UvR31Td uvR31TdRtsRj2 = XbU7b.this.getChildFragmentManager().rtsRj();
                int i16 = U080F.containerView;
                HicDZW.Companion mY3jR3 = HicDZW.INSTANCE;
                list2 = XbU7b.this.mFilterListTemp;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
                    list2 = null;
                }
                uvR31TdRtsRj2.oyaOvpOs(i16, mY3jR3.eszJ2B0a((UthFilter) list2.get(0), XbU7b.this)).zPJpxWz();
            }
            itX6BnZf = XbU7b.this.adapter;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                itX6BnZf = null;
            }
            itX6BnZf.uTIfLNK0(XbU7b.this);
            itX6BnZf2 = XbU7b.this.adapter;
            if (itX6BnZf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                itX6BnZf3 = itX6BnZf2;
            }
            itX6BnZf3.submitList(arrayList2);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.search.fragment.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ XbU7b aXYSYCVY(Companion companion, List list, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return companion.eszJ2B0a(list, z10, z11);
        }

        public final XbU7b eszJ2B0a(List filterList, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(filterList, "filterList");
            XbU7b xbU7b = new XbU7b();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(filterList);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("FilterList", arrayList);
            bundle.putBoolean("IsQuickFilter", z10);
            bundle.putBoolean("IsAfterSearch", z11);
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public Companion() {
        }
    }

    public static final void aDAs2Wj(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setHideable(true);
        }
    }

    private final void initViews(View view) {
        AppCompatImageView appCompatImageView;
        this.closeIcon = (AppCompatImageView) view.findViewById(U080F.iv_close);
        this.mainFilterRv = (RecyclerView) view.findViewById(U080F.rv_main_filters);
        this.adapter = new ItX6BnZf();
        RecyclerView recyclerView = this.mainFilterRv;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainFilterRv");
            recyclerView = null;
        }
        recyclerView.setItemAnimator(null);
        RecyclerView recyclerView2 = this.mainFilterRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainFilterRv");
            recyclerView2 = null;
        }
        ItX6BnZf itX6BnZf = this.adapter;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            itX6BnZf = null;
        }
        recyclerView2.setAdapter(itX6BnZf);
        RecyclerView recyclerView3 = this.mainFilterRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainFilterRv");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        Button button = (Button) view.findViewById(U080F.apply_filter);
        Button button2 = (Button) view.findViewById(U080F.clear_filter);
        AppCompatImageView appCompatImageView2 = this.closeIcon;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            appCompatImageView = null;
        } else {
            appCompatImageView = appCompatImageView2;
        }
        NUIvmoc.zPJpxWz(appCompatImageView, 0L, new Function0() { // from class: net.one97.paytm.passbook.search.fragment.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.rVUZ0kT(this.njNibPNp);
            }
        }, 1, null);
        Intrinsics.checkNotNull(button);
        NUIvmoc.zPJpxWz(button, 0L, new Function0() { // from class: net.one97.paytm.passbook.search.fragment.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.k5jtefQd(this.njNibPNp);
            }
        }, 1, null);
        Intrinsics.checkNotNull(button2);
        NUIvmoc.zPJpxWz(button2, 0L, new Function0() { // from class: net.one97.paytm.passbook.search.fragment.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.oTNo2(this.njNibPNp);
            }
        }, 1, null);
    }

    public static final Unit k5jtefQd(XbU7b xbU7b) {
        xbU7b.kizXFy();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    private final void kizXFy() {
        if (verQq()) {
            this.mFilterApplied = false;
            dismissAllowingStateLoss();
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink("paytmmp://cash_wallet?featuretype=cash_ledger&tab=hidden_txns&source=pb_home", getActivity());
        } else if (!GTMLoader.eszJ2B0a.xtQACAHT()) {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (rNKsLmd.rtsRj(fragmentActivityRequireActivity)) {
                if (bPMWP()) {
                    this.mFilterApplied = true;
                    dismissAllowingStateLoss();
                }
            }
        } else if (bPMWP()) {
            this.mFilterApplied = true;
            dismissAllowingStateLoss();
        }
        sxFvHXY();
        Lx1jI.eszJ2B0a.aXYSYCVY(requireActivity());
    }

    public static final Unit oTNo2(XbU7b xbU7b) {
        xbU7b.eKMa02P();
        return Unit.INSTANCE;
    }

    public static final Unit rVUZ0kT(XbU7b xbU7b) {
        xbU7b.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final Unit y2LsG(XbU7b xbU7b, int i10, DateRange it2) {
        DateRange dateRange;
        Intrinsics.checkNotNullParameter(it2, "it");
        List list = xbU7b.mFilterListTemp;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
            list = null;
        }
        UthFilter uthFilter = (UthFilter) CollectionsKt.getOrNull(list, i10);
        if (uthFilter != null && (dateRange = uthFilter.getDateRange()) != null) {
            dateRange.setStartDateError(it2.getStartDateError());
            dateRange.setEndDateError(it2.getEndDateError());
        }
        return Unit.INSTANCE;
    }

    public final void awwDYus() {
        this.mFilterApplied = false;
        dismissAllowingStateLoss();
        SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
        if (searchFilterMapHandler != null) {
            List list = this.uthFilterList;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uthFilterList");
                list = null;
            }
            SearchFilterMapHandler.mK94T(searchFilterMapHandler, list, true, false, 4, null);
        }
    }

    public final boolean bPMWP() {
        List list = this.mFilterListTemp;
        UthFilter uthFilter = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
            list = null;
        }
        int i10 = -1;
        int i11 = 0;
        boolean zXdu68 = true;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UthFilter uthFilter2 = (UthFilter) obj;
            if (uthFilter2.getDateRange() != null) {
                i10 = i11;
                uthFilter = uthFilter2;
            }
            if (Intrinsics.areEqual(uthFilter2.getRequestParam(), "amountRange")) {
                zXdu68 = xdu68(uthFilter2, i11);
            }
            if (!zXdu68) {
                return false;
            }
            i11 = i12;
        }
        return ((i10 < 0 || uthFilter == null) ? true : cHqesYC(uthFilter, i10)) && zXdu68;
    }

    public final boolean cHqesYC(UthFilter dateRangeFilter, final int pos) {
        DateRange dateRange;
        Object next;
        if (dateRangeFilter == null) {
            return true;
        }
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!rNKsLmd.eTQUrp(dateRangeFilter, contextRequireContext, new Function1() { // from class: net.one97.paytm.passbook.search.fragment.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.y2LsG(this.njNibPNp, pos, (DateRange) obj);
            }
        })) {
            dtqdTx(dateRangeFilter);
            return false;
        }
        DateRange dateRange2 = dateRangeFilter.getDateRange();
        String startDate = dateRange2 != null ? dateRange2.getStartDate() : null;
        if (startDate != null && startDate.length() != 0) {
            DateRange dateRange3 = dateRangeFilter.getDateRange();
            String endDate = dateRange3 != null ? dateRange3.getEndDate() : null;
            if (endDate != null && endDate.length() != 0) {
                List list = this.mFilterListTemp;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
                    list = null;
                }
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "date"));
                UthFilter uthFilter = (UthFilter) next;
                if (uthFilter != null) {
                    uthFilter.setDateRangeSelected(true);
                }
            }
        }
        List list2 = this.mFilterListTemp;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
            list2 = null;
        }
        UthFilter uthFilter2 = (UthFilter) CollectionsKt.getOrNull(list2, pos);
        if (uthFilter2 != null && (dateRange = uthFilter2.getDateRange()) != null) {
            dateRange.setStartDateError(null);
            dateRange.setEndDateError(null);
        }
        return true;
    }

    public final void dtqdTx(UthFilter uthFilter) {
        int i10;
        String displayName = uthFilter.getDisplayName();
        if (displayName == null || displayName.length() == 0) {
            return;
        }
        ItX6BnZf itX6BnZf = this.adapter;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            itX6BnZf = null;
        }
        List currentList = itX6BnZf.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List mutableList = CollectionsKt.toMutableList((Collection) currentList);
        Iterator it2 = mutableList.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = -1;
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            } else if (((Fh.HicDZW) it2.next()).ivfTYNl()) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 != -1) {
            Fh.HicDZW hicDZW = (Fh.HicDZW) mutableList.get(i12);
            mutableList.set(i12, hicDZW != null ? Fh.HicDZW.aXYSYCVY(hicDZW, null, 0, false, 3, null) : null);
        }
        Iterator it3 = mutableList.iterator();
        while (it3.hasNext()) {
            if (Intrinsics.areEqual(((Fh.HicDZW) it3.next()).zDWsfFRp(), uthFilter.getDisplayName())) {
                i10 = i11;
                break;
            }
            i11++;
        }
        mutableList.set(i10, Fh.HicDZW.aXYSYCVY((Fh.HicDZW) mutableList.get(i10), null, 0, true, 3, null));
        l67YuttP(mutableList, uthFilter.getDisplayName());
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public final void eKMa02P() {
        if (GTMLoader.eszJ2B0a.xtQACAHT()) {
            awwDYus();
        } else {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (rNKsLmd.rtsRj(fragmentActivityRequireActivity)) {
                awwDYus();
            }
        }
        CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
        Context contextRequireContext = requireContext();
        SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
        cuakH3s9.eszJ2B0a(contextRequireContext, searchFilterMapHandler != null ? searchFilterMapHandler.n84TFkA9() : null, "uth_filter_cleared", null, null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        Lx1jI.eszJ2B0a.aXYSYCVY(requireActivity());
    }

    public final void eYV4OT() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AAnYcst(null), 3, null);
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.passbook.NUIvmoc.PassbookMaterialBottomSheetDialogTheme;
    }

    @Override // Fh.GU39Hcg
    public void nDrscDv(Fh.HicDZW data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ItX6BnZf itX6BnZf = this.adapter;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            itX6BnZf = null;
        }
        List currentList = itX6BnZf.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List mutableList = CollectionsKt.toMutableList((Collection) currentList);
        Iterator it2 = mutableList.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Fh.HicDZW) it2.next()).ivfTYNl()) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            Fh.HicDZW hicDZW = (Fh.HicDZW) mutableList.get(i10);
            mutableList.set(i10, hicDZW != null ? Fh.HicDZW.aXYSYCVY(hicDZW, null, 0, false, 3, null) : null);
        }
        int iIndexOf = mutableList.indexOf(data);
        mutableList.set(iIndexOf, Fh.HicDZW.aXYSYCVY((Fh.HicDZW) mutableList.get(iIndexOf), null, 0, true, 3, null));
        l67YuttP(mutableList, data.zDWsfFRp());
    }

    /* JADX INFO: renamed from: nZA6mbkU, reason: from getter */
    public final SearchFilterMapHandler getSearchFilterMapHandler() {
        return this.searchFilterMapHandler;
    }

    public final void ncaY0ovd(ArrayList filterList) {
        UthFilterValue uthFilterValue = new UthFilterValue(getString(Gyx10a.pb_see_all_hidden_txn), null, true, false, null, "true", "static", null, null, null, null, null, false, false, null, null, 65434, null);
        String string = getString(Gyx10a.pb_hidden_payments);
        List listListOf = CollectionsKt.listOf(uthFilterValue);
        Boolean bool = Boolean.TRUE;
        filterList.add(new UthFilter(null, string, 1, bool, bool, "localHiddenFilter", listListOf, null, 0, null, false, false, null, 7937, null));
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList arrayListAXYSYCVY = p4g65ppv.RFQ3AA8.aXYSYCVY(arguments, "FilterList", UthFilter.class);
            if (arrayListAXYSYCVY != null) {
                ncaY0ovd(arrayListAXYSYCVY);
                this.uthFilterList = arrayListAXYSYCVY;
            } else {
                this.uthFilterList = CollectionsKt.emptyList();
            }
            this.mFilterListTemp = CollectionsKt.emptyList();
            this.isQuickFilter = arguments.getBoolean("IsQuickFilter");
            this.isAfterSearch = !arguments.getBoolean("IsAfterSearch", true);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.passbook.search.fragment.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                XbU7b.aDAs2Wj(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(VI3TfJlk.pb_transaction_filter_layout, container, false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        p497q7.Lx1jI.mO2eijT(requireActivity());
        if (this.mFilterApplied) {
            List<UthFilter> list = this.mFilterListTemp;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
                list = null;
            }
            this.uthFilterList = list;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uthFilterList");
                list = null;
            }
            for (UthFilter uthFilter : list) {
                List<UthFilterValue> values = uthFilter.getValues();
                if (values != null) {
                    arrayList = new ArrayList();
                    for (Object obj : values) {
                        if (((UthFilterValue) obj).getSelected()) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                uthFilter.setSelected(true ^ (arrayList == null || arrayList.isEmpty()));
            }
            SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
            if (searchFilterMapHandler != null) {
                List list2 = this.uthFilterList;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uthFilterList");
                    list2 = null;
                }
                SearchFilterMapHandler.q1ORKN(searchFilterMapHandler, list2, false, 2, null);
            }
        } else {
            SearchFilterMapHandler searchFilterMapHandler2 = this.searchFilterMapHandler;
            if (searchFilterMapHandler2 != null) {
                searchFilterMapHandler2.wtGiK9b(new String[0]);
            }
            zHXKq7();
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        eYV4OT();
    }

    @Override // net.one97.paytm.passbook.search.fragment.HicDZW.AAnYcst
    public void pe41HzYS(UthFilter filter, UthFilterValue value) {
        Fh.HicDZW hicDZWAXYSYCVY;
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(value, "value");
        ItX6BnZf itX6BnZf = this.adapter;
        ItX6BnZf itX6BnZf2 = null;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            itX6BnZf = null;
        }
        List currentList = itX6BnZf.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List<Object> mutableList = CollectionsKt.toMutableList((Collection) currentList);
        Iterator<Object> it2 = mutableList.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Fh.HicDZW) it2.next()).ivfTYNl()) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            Fh.HicDZW hicDZW = (Fh.HicDZW) mutableList.get(i10);
            if (hicDZW == null) {
                hicDZWAXYSYCVY = null;
            } else if (Intrinsics.areEqual(filter.getMultiValueSelect(), Boolean.TRUE)) {
                int iELbhX59K = hicDZW.eLbhX59K();
                hicDZWAXYSYCVY = Fh.HicDZW.aXYSYCVY(hicDZW, null, !value.getSelected() ? iELbhX59K + 1 : iELbhX59K - 1, false, 5, null);
            } else {
                hicDZWAXYSYCVY = Fh.HicDZW.aXYSYCVY(hicDZW, null, !value.getSelected() ? 1 : 0, false, 5, null);
            }
            mutableList.set(i10, hicDZWAXYSYCVY);
            ItX6BnZf itX6BnZf3 = this.adapter;
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                itX6BnZf2 = itX6BnZf3;
            }
            itX6BnZf2.submitList(mutableList);
            SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
            if (searchFilterMapHandler != null) {
                searchFilterMapHandler.ceTXybVl(filter, value);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void sxFvHXY() {
        List<UthFilterValue> values;
        List<UthFilterValue> values2;
        List<UthFilterValue> values3;
        List<UthFilterValue> values4;
        List<UthFilterValue> values5;
        List<UthFilterValue> values6;
        List list = this.uthFilterList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uthFilterList");
            list = null;
        }
        int i10 = 0;
        String displayName = "";
        String displayName2 = displayName;
        String strValueOf = displayName2;
        String displayName3 = strValueOf;
        String displayName4 = displayName3;
        String displayName5 = displayName4;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UthFilter uthFilter = (UthFilter) obj;
            String requestParam = uthFilter.getRequestParam();
            if (requestParam != null) {
                switch (requestParam.hashCode()) {
                    case -1941753147:
                        if (requestParam.equals("txnIndicator") && (values = uthFilter.getValues()) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : values) {
                                if (((UthFilterValue) obj2).getSelected()) {
                                    arrayList.add(obj2);
                                }
                            }
                            int i12 = 0;
                            for (Object obj3 : arrayList) {
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                UthFilterValue uthFilterValue = (UthFilterValue) obj3;
                                if (i12 == 0) {
                                    displayName5 = uthFilterValue.getDisplayName();
                                    if (displayName5 == null) {
                                        displayName5 = "";
                                    }
                                } else {
                                    String displayName6 = uthFilterValue.getDisplayName();
                                    if (displayName6 == null) {
                                        displayName6 = "";
                                    }
                                    displayName5 = ((Object) displayName5) + ", " + displayName6;
                                }
                                i12 = i13;
                            }
                        }
                        break;
                    case -1251333115:
                        if (requestParam.equals("accountFilter") && (values2 = uthFilter.getValues()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj4 : values2) {
                                if (((UthFilterValue) obj4).getSelected()) {
                                    arrayList2.add(obj4);
                                }
                            }
                            int i14 = 0;
                            for (Object obj5 : arrayList2) {
                                int i15 = i14 + 1;
                                if (i14 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                UthFilterValue uthFilterValue2 = (UthFilterValue) obj5;
                                if (i14 == 0) {
                                    displayName2 = uthFilterValue2.getDisplayName();
                                    if (displayName2 == null) {
                                        displayName2 = "";
                                    }
                                } else {
                                    String displayName7 = uthFilterValue2.getDisplayName();
                                    if (displayName7 == null) {
                                        displayName7 = "";
                                    }
                                    displayName2 = ((Object) displayName2) + ", " + displayName7;
                                }
                                i14 = i15;
                            }
                        }
                        break;
                    case -1236084344:
                        if (requestParam.equals(p524r4.HicDZW.KEY_TXN_CATEGORY) && (values3 = uthFilter.getValues()) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj6 : values3) {
                                if (((UthFilterValue) obj6).getSelected()) {
                                    arrayList3.add(obj6);
                                }
                            }
                            int i16 = 0;
                            for (Object obj7 : arrayList3) {
                                int i17 = i16 + 1;
                                if (i16 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                UthFilterValue uthFilterValue3 = (UthFilterValue) obj7;
                                if (i16 == 0) {
                                    displayName4 = uthFilterValue3.getDisplayName();
                                    if (displayName4 == null) {
                                        displayName4 = "";
                                    }
                                } else {
                                    String displayName8 = uthFilterValue3.getDisplayName();
                                    if (displayName8 == null) {
                                        displayName8 = "";
                                    }
                                    displayName4 = ((Object) displayName4) + ", " + displayName8;
                                }
                                i16 = i17;
                            }
                        }
                        break;
                    case -1223462971:
                        if (requestParam.equals("amountRange") && (values4 = uthFilter.getValues()) != null) {
                            int i18 = 0;
                            for (Object obj8 : values4) {
                                int i19 = i18 + 1;
                                if (i18 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                UthFilterValue uthFilterValue4 = (UthFilterValue) obj8;
                                strValueOf = i18 == 0 ? String.valueOf(uthFilterValue4.getAmountValue()) : ((Object) strValueOf) + ", " + uthFilterValue4.getAmountValue();
                                i18 = i19;
                            }
                        }
                        break;
                    case -892481550:
                        if (requestParam.equals("status") && (values5 = uthFilter.getValues()) != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj9 : values5) {
                                if (((UthFilterValue) obj9).getSelected()) {
                                    arrayList4.add(obj9);
                                }
                            }
                            int i20 = 0;
                            for (Object obj10 : arrayList4) {
                                int i21 = i20 + 1;
                                if (i20 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                UthFilterValue uthFilterValue5 = (UthFilterValue) obj10;
                                if (i20 == 0) {
                                    displayName3 = uthFilterValue5.getDisplayName();
                                    if (displayName3 == null) {
                                        displayName3 = "";
                                    }
                                } else {
                                    String displayName9 = uthFilterValue5.getDisplayName();
                                    if (displayName9 == null) {
                                        displayName9 = "";
                                    }
                                    displayName3 = ((Object) displayName3) + ", " + displayName9;
                                }
                                i20 = i21;
                            }
                        }
                        break;
                    case 3076014:
                        if (requestParam.equals("date") && (values6 = uthFilter.getValues()) != null) {
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj11 : values6) {
                                if (((UthFilterValue) obj11).getSelected()) {
                                    arrayList5.add(obj11);
                                }
                            }
                            int i22 = 0;
                            for (Object obj12 : arrayList5) {
                                int i23 = i22 + 1;
                                if (i22 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                UthFilterValue uthFilterValue6 = (UthFilterValue) obj12;
                                if (i22 == 0) {
                                    displayName = uthFilterValue6.getDisplayName();
                                    if (displayName == null) {
                                        displayName = "";
                                    }
                                } else {
                                    String displayName10 = uthFilterValue6.getDisplayName();
                                    if (displayName10 == null) {
                                        displayName10 = "";
                                    }
                                    displayName = ((Object) displayName) + ", " + displayName10;
                                }
                                i22 = i23;
                            }
                        }
                        break;
                }
            }
            i10 = i11;
        }
        CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
        Context contextRequireContext = requireContext();
        SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
        cuakH3s9.eszJ2B0a(contextRequireContext, searchFilterMapHandler != null ? searchFilterMapHandler.n84TFkA9() : null, "uth_filter_applied", CollectionsKt.arrayListOf(displayName, displayName2, strValueOf, displayName3, displayName4), null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final boolean verQq() {
        List<UthFilterValue> values;
        UthFilterValue uthFilterValue;
        List list = this.mFilterListTemp;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
            list = null;
        }
        List<UthFilter> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (UthFilter uthFilter : list2) {
            if (Intrinsics.areEqual(uthFilter.getRequestParam(), "localHiddenFilter") && (values = uthFilter.getValues()) != null && (uthFilterValue = (UthFilterValue) CollectionsKt.firstOrNull((List) values)) != null && uthFilterValue.getSelected()) {
                return true;
            }
        }
        return false;
    }

    public final void wfoNLtWI(SearchFilterMapHandler searchFilterMapHandler) {
        this.searchFilterMapHandler = searchFilterMapHandler;
    }

    public final boolean xdu68(UthFilter uthFilter, int index) {
        List<UthFilterValue> values;
        UthFilterValue uthFilterValue;
        FilterValidation validation;
        UthFilterValue uthFilterValue2;
        FilterValidation validation2;
        Double dValueOf;
        UthFilterValue uthFilterValue3;
        UthFilterValue uthFilterValue4;
        Double amountValue;
        UthFilterValue uthFilterValue5;
        Double amountValue2;
        UthFilterValue uthFilterValue6;
        Double amountValue3;
        UthFilterValue uthFilterValue7;
        FilterValidation validation3;
        UthFilterValue uthFilterValue8;
        FilterValidation validation4;
        UthFilterValue uthFilterValue9;
        UthFilterValue uthFilterValue10;
        FilterValidation validation5;
        UthFilterValue uthFilterValue11;
        FilterValidation validation6;
        UthFilterValue uthFilterValue12;
        UthFilterValue uthFilterValue13;
        UthFilterValue uthFilterValue14;
        UthFilterValue uthFilterValue15;
        FilterValidation validation7;
        UthFilterValue uthFilterValue16;
        FilterValidation validation8;
        List<UthFilterValue> values2 = uthFilter.getValues();
        if ((values2 != null && (uthFilterValue16 = (UthFilterValue) CollectionsKt.getOrNull(values2, 0)) != null && (validation8 = uthFilterValue16.getValidation()) != null && validation8.isShowError()) || ((values = uthFilter.getValues()) != null && (uthFilterValue15 = (UthFilterValue) CollectionsKt.getOrNull(values, 1)) != null && (validation7 = uthFilterValue15.getValidation()) != null && validation7.isShowError())) {
            return false;
        }
        List<UthFilterValue> values3 = uthFilter.getValues();
        if (((values3 == null || (uthFilterValue14 = (UthFilterValue) CollectionsKt.getOrNull(values3, 0)) == null) ? null : uthFilterValue14.getAmountValue()) == null) {
            List<UthFilterValue> values4 = uthFilter.getValues();
            if (((values4 == null || (uthFilterValue13 = (UthFilterValue) CollectionsKt.getOrNull(values4, 1)) == null) ? null : uthFilterValue13.getAmountValue()) == null) {
                return true;
            }
        }
        List<UthFilterValue> values5 = uthFilter.getValues();
        if (((values5 == null || (uthFilterValue12 = (UthFilterValue) CollectionsKt.getOrNull(values5, 0)) == null) ? null : uthFilterValue12.getAmountValue()) == null) {
            List<UthFilterValue> values6 = uthFilter.getValues();
            if (values6 != null && (uthFilterValue11 = (UthFilterValue) CollectionsKt.getOrNull(values6, 0)) != null && (validation6 = uthFilterValue11.getValidation()) != null) {
                validation6.setShowError(true);
            }
            List<UthFilterValue> values7 = uthFilter.getValues();
            if (values7 != null && (uthFilterValue10 = (UthFilterValue) CollectionsKt.getOrNull(values7, 0)) != null && (validation5 = uthFilterValue10.getValidation()) != null) {
                validation5.setErrorMessage(requireContext().getString(Gyx10a.passbook_amount_filter_empty_case));
            }
            dtqdTx(uthFilter);
            return false;
        }
        List<UthFilterValue> values8 = uthFilter.getValues();
        if (((values8 == null || (uthFilterValue9 = (UthFilterValue) CollectionsKt.getOrNull(values8, 1)) == null) ? null : uthFilterValue9.getAmountValue()) == null) {
            List<UthFilterValue> values9 = uthFilter.getValues();
            if (values9 != null && (uthFilterValue8 = (UthFilterValue) CollectionsKt.getOrNull(values9, 1)) != null && (validation4 = uthFilterValue8.getValidation()) != null) {
                validation4.setShowError(true);
            }
            List<UthFilterValue> values10 = uthFilter.getValues();
            if (values10 != null && (uthFilterValue7 = (UthFilterValue) CollectionsKt.getOrNull(values10, 1)) != null && (validation3 = uthFilterValue7.getValidation()) != null) {
                validation3.setErrorMessage(requireContext().getString(Gyx10a.passbook_amount_filter_empty_case));
            }
            dtqdTx(uthFilter);
            return false;
        }
        List<UthFilterValue> values11 = uthFilter.getValues();
        double dDoubleValue = (values11 == null || (uthFilterValue6 = (UthFilterValue) CollectionsKt.getOrNull(values11, 0)) == null || (amountValue3 = uthFilterValue6.getAmountValue()) == null) ? 0.0d : amountValue3.doubleValue();
        List<UthFilterValue> values12 = uthFilter.getValues();
        if (dDoubleValue > ((values12 == null || (uthFilterValue5 = (UthFilterValue) CollectionsKt.getOrNull(values12, 1)) == null || (amountValue2 = uthFilterValue5.getAmountValue()) == null) ? 0.0d : amountValue2.doubleValue())) {
            List<UthFilterValue> values13 = uthFilter.getValues();
            Double dValueOf2 = Double.valueOf((values13 == null || (uthFilterValue4 = (UthFilterValue) CollectionsKt.getOrNull(values13, 0)) == null || (amountValue = uthFilterValue4.getAmountValue()) == null) ? 0.0d : amountValue.doubleValue());
            List<UthFilterValue> values14 = uthFilter.getValues();
            if (values14 == null || (uthFilterValue3 = (UthFilterValue) CollectionsKt.getOrNull(values14, 1)) == null || (dValueOf = uthFilterValue3.getAmountValue()) == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            if (!Intrinsics.areEqual((Object) dValueOf2, (Object) dValueOf)) {
                FilterValidation validation9 = uthFilter.getValidation();
                if (validation9 != null) {
                    validation9.setShowError(true);
                }
                FilterValidation validation10 = uthFilter.getValidation();
                if (validation10 != null) {
                    FilterValidation validation11 = uthFilter.getValidation();
                    validation10.setErrorMessage(validation11 != null ? validation11.getMessage() : null);
                }
                dtqdTx(uthFilter);
                return false;
            }
        }
        List<UthFilterValue> values15 = uthFilter.getValues();
        if (values15 != null && (uthFilterValue2 = (UthFilterValue) CollectionsKt.getOrNull(values15, 0)) != null && (validation2 = uthFilterValue2.getValidation()) != null) {
            validation2.setShowError(false);
        }
        List<UthFilterValue> values16 = uthFilter.getValues();
        if (values16 != null && (uthFilterValue = (UthFilterValue) CollectionsKt.getOrNull(values16, 1)) != null && (validation = uthFilterValue.getValidation()) != null) {
            validation.setShowError(false);
        }
        FilterValidation validation12 = uthFilter.getValidation();
        if (validation12 != null) {
            validation12.setShowError(false);
        }
        return true;
    }

    public final void zHXKq7() {
        CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
        Context contextRequireContext = requireContext();
        SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
        cuakH3s9.eszJ2B0a(contextRequireContext, searchFilterMapHandler != null ? searchFilterMapHandler.n84TFkA9() : null, "uth_filter_closed", null, null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void l67YuttP(List currentList, String title) {
        ItX6BnZf itX6BnZf = this.adapter;
        List<UthFilter> list = null;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException(WLAGPlVMjw.HFxefrJsYEAaT);
            itX6BnZf = null;
        }
        itX6BnZf.submitList(currentList);
        UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
        int i10 = U080F.containerView;
        HicDZW.Companion mY3jR = HicDZW.INSTANCE;
        List list2 = this.mFilterListTemp;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilterListTemp");
        } else {
            list = list2;
        }
        for (UthFilter uthFilter : list) {
            if (Intrinsics.areEqual(uthFilter.getDisplayName(), title)) {
                uvR31TdRtsRj.oyaOvpOs(i10, mY3jR.eszJ2B0a(uthFilter, this)).zPJpxWz();
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
