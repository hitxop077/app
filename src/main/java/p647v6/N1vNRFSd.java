package p647v6;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p562sd.HicDZW;
import p617u6.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u0003234B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00052\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00065"}, d2 = {"Lv6/N1vNRFSd;", "Lsd/HicDZW;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initUI", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "isSubscriptionPresent", "k1LND7E1", "(Z)V", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "", "Lu6/MY3jR;", "list", "fNlKEW8", "(Ljava/util/List;)V", "Landroid/widget/RelativeLayout;", "njNibPNp", "Landroid/widget/RelativeLayout;", "mNoSubscriptionLyt", "Landroidx/recyclerview/widget/RecyclerView;", "vo5p9AUA", "Landroidx/recyclerview/widget/RecyclerView;", "mSubscriptionRV", "Lv6/AAnYcst;", "gmzPK", "Lv6/AAnYcst;", "mSubscriptionAdapter", "zYD7SXW6", "Ljava/util/List;", "mSubscriptionDetailList", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "mIvBackButton", "vskcqLTQ", "MY3jR", "AAnYcst", "RFQ3AA8", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class N1vNRFSd extends HicDZW implements View.OnClickListener {

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public HashMap fdmP9GD;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public p647v6.AAnYcst mSubscriptionAdapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RelativeLayout mNoSubscriptionLyt;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RecyclerView mSubscriptionRV;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView mIvBackButton;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List mSubscriptionDetailList = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(View view, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AAnYcst {
        public LNd998w() {
        }

        @Override // v6.N1vNRFSd.AAnYcst
        public void eszJ2B0a(View view, int i10) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            FragmentActivity activity = N1vNRFSd.this.getActivity();
            if (activity == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity");
            }
            ((ActiveSubscriptionActivity) activity).startActiveSubscriptionDetailFragment((MY3jR) N1vNRFSd.this.mSubscriptionDetailList.get(i10));
        }
    }

    /* JADX INFO: renamed from: v6.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final N1vNRFSd eszJ2B0a() {
            return new N1vNRFSd();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: v6.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2294N1vNRFSd implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((MY3jR) obj).getNextRenewalDate(), ((MY3jR) obj2).getNextRenewalDate());
        }
    }

    private final void initUI() {
        FragmentActivity activity = getActivity();
        View viewFindViewById = activity != null ? activity.findViewById(p526r6.RFQ3AA8.no_subscription_rl) : null;
        if (viewFindViewById == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout");
        }
        this.mNoSubscriptionLyt = (RelativeLayout) viewFindViewById;
        FragmentActivity activity2 = getActivity();
        View viewFindViewById2 = activity2 != null ? activity2.findViewById(p526r6.RFQ3AA8.subscription_rv) : null;
        if (viewFindViewById2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        }
        this.mSubscriptionRV = (RecyclerView) viewFindViewById2;
        FragmentActivity activity3 = getActivity();
        View viewFindViewById3 = activity3 != null ? activity3.findViewById(p526r6.RFQ3AA8.iv_back_arrow_as) : null;
        if (viewFindViewById3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.ImageView");
        }
        ImageView imageView = (ImageView) viewFindViewById3;
        this.mIvBackButton = imageView;
        imageView.setOnClickListener(this);
        this.mSubscriptionAdapter = new p647v6.AAnYcst(this.mSubscriptionDetailList, getContext());
        RecyclerView recyclerView = this.mSubscriptionRV;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.mSubscriptionRV;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        RecyclerView recyclerView3 = this.mSubscriptionRV;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.mSubscriptionAdapter);
        }
        RecyclerView recyclerView4 = this.mSubscriptionRV;
        if (recyclerView4 != null) {
            recyclerView4.addOnItemTouchListener(new RFQ3AA8(getContext(), new LNd998w()));
        }
    }

    public void ekiPo() {
        HashMap map = this.fdmP9GD;
        if (map != null) {
            map.clear();
        }
    }

    public final void fNlKEW8(List list) {
        ArrayList arrayList;
        if (list != null && list.size() == 0) {
            k1LND7E1(false);
            return;
        }
        k1LND7E1(true);
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((MY3jR) obj).isOnusMerchant()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        List listSortedWith = arrayList != null ? CollectionsKt.sortedWith(arrayList, new C2294N1vNRFSd()) : null;
        Boolean boolValueOf = listSortedWith != null ? Boolean.valueOf(listSortedWith.isEmpty()) : null;
        if (boolValueOf == null) {
            Intrinsics.throwNpe();
        }
        if (boolValueOf.booleanValue()) {
            k1LND7E1(false);
            return;
        }
        this.mSubscriptionDetailList.clear();
        List list2 = this.mSubscriptionDetailList;
        if (listSortedWith == null) {
            Intrinsics.throwNpe();
        }
        list2.addAll(listSortedWith);
        p647v6.AAnYcst aAnYcst = this.mSubscriptionAdapter;
        if (aAnYcst != null) {
            aAnYcst.notifyDataSetChanged();
        }
    }

    public final void k1LND7E1(boolean isSubscriptionPresent) {
        if (isSubscriptionPresent) {
            RecyclerView recyclerView = this.mSubscriptionRV;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            RelativeLayout relativeLayout = this.mNoSubscriptionLyt;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.mSubscriptionRV;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.mNoSubscriptionLyt;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initUI();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        FragmentManager supportFragmentManager3;
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (view.getId() == p526r6.RFQ3AA8.iv_back_arrow_as) {
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager3 = activity.getSupportFragmentManager()) != null) {
                supportFragmentManager3.qCP0O();
            }
            FragmentActivity activity2 = getActivity();
            Integer numValueOf = (activity2 == null || (supportFragmentManager2 = activity2.getSupportFragmentManager()) == null) ? null : Integer.valueOf(supportFragmentManager2.cNOKsX());
            if (numValueOf == null) {
                Intrinsics.throwNpe();
            }
            if (numValueOf.intValue() <= 1) {
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    activity3.finish();
                    return;
                }
                return;
            }
            FragmentActivity activity4 = getActivity();
            if (activity4 == null || (supportFragmentManager = activity4.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.fJF5ikJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        return inflater.inflate(p526r6.LNd998w.fragment_active_subscription, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        ekiPo();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements RecyclerView.O5Z56VT6 {
        public final GestureDetector njNibPNp;
        public final AAnYcst vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends GestureDetector.SimpleOnGestureListener {
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return true;
            }
        }

        public RFQ3AA8(Context context, AAnYcst aAnYcst) {
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = new GestureDetector(context, new MY3jR());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e10) {
            Intrinsics.checkParameterIsNotNull(rv, "rv");
            Intrinsics.checkParameterIsNotNull(e10, "e");
            View viewFindChildViewUnder = rv.findChildViewUnder(e10.getX(), e10.getY());
            if (viewFindChildViewUnder == null || this.vo5p9AUA == null || !this.njNibPNp.onTouchEvent(e10)) {
                return false;
            }
            this.vo5p9AUA.eszJ2B0a(viewFindChildViewUnder, rv.getChildAdapterPosition(viewFindChildViewUnder));
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public void onTouchEvent(RecyclerView rv, MotionEvent e10) {
            Intrinsics.checkParameterIsNotNull(rv, "rv");
            Intrinsics.checkParameterIsNotNull(e10, "e");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public void onRequestDisallowInterceptTouchEvent(boolean z10) {
        }
    }
}
