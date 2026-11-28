package Po;

import Io.MandateItem;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.databinding.ItemViewEmptyBinding;
import net.one97.paytm.upi.databinding.ItemViewIpoHeaderBinding;
import net.one97.paytm.upi.databinding.ItemViewIpoNotificationBinding;
import net.one97.paytm.upi.databinding.ItemViewIpoPendingRequestBinding;
import net.one97.paytm.upi.databinding.ItemViewIpoScheduledBinding;
import net.one97.paytm.upi.databinding.ItemViewIpoScheduledTitleBinding;
import net.one97.paytm.upi.databinding.ItemViewNoNetworkBinding;
import net.one97.paytm.upi.databinding.ItemViewProgressBinding;
import net.one97.paytm.upi.databinding.ItemViewUpcomingScheduledBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class HicDZW extends RecyclerView.GU39Hcg {
    public Qo.RFQ3AA8 njNibPNp;
    public ArrayList vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends MY3jR {
        public ItemViewEmptyBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(HicDZW hicDZW, ItemViewEmptyBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class GU39Hcg extends MY3jR {
        public ItemViewProgressBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(HicDZW hicDZW, ItemViewProgressBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: renamed from: Po.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0161HicDZW extends MY3jR {
        public ItemViewIpoScheduledBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0161HicDZW(HicDZW hicDZW, ItemViewIpoScheduledBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class JQAVH extends MY3jR {
        public ItemViewUpcomingScheduledBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(HicDZW hicDZW, ItemViewUpcomingScheduledBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends MY3jR {
        public ItemViewIpoNotificationBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(HicDZW hicDZW, ItemViewIpoNotificationBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public VI3TfJlk njNibPNp;
        public final /* synthetic */ HicDZW vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(HicDZW hicDZW, VI3TfJlk baseItemViewBinding) {
            super(baseItemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(baseItemViewBinding, "baseItemViewBinding");
            this.vo5p9AUA = hicDZW;
            this.njNibPNp = baseItemViewBinding;
        }

        public void n84TFkA9(Qo.MY3jR itemData) {
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            this.njNibPNp.setVariable(net.one97.paytm.upi.AAnYcst.rjljd6i, itemData.eszJ2B0a());
            this.njNibPNp.setVariable(net.one97.paytm.upi.AAnYcst.zDWsfFRp, this.vo5p9AUA.eTQUrp());
            this.njNibPNp.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends MY3jR {
        public ItemViewIpoScheduledTitleBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(HicDZW hicDZW, ItemViewIpoScheduledTitleBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends MY3jR {
        public ItemViewIpoHeaderBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(HicDZW hicDZW, ItemViewIpoHeaderBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends MY3jR {
        public ItemViewIpoPendingRequestBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(HicDZW hicDZW, ItemViewIpoPendingRequestBinding itemViewBinding) {
            super(hicDZW, itemViewBinding);
            Intrinsics.checkNotNullParameter(itemViewBinding, "itemViewBinding");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemViewBinding;
        }

        public final void bsO5Vo(boolean z10) {
            if (z10) {
                this.gmzPK.upiProgressBar.setVisibility(0);
                this.gmzPK.groupCTA.setVisibility(8);
            } else {
                this.gmzPK.upiProgressBar.setVisibility(8);
                this.gmzPK.groupCTA.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends MY3jR {
        public ItemViewNoNetworkBinding gmzPK;
        public final /* synthetic */ HicDZW zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(HicDZW hicDZW, ItemViewNoNetworkBinding itemView) {
            super(hicDZW, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = hicDZW;
            this.gmzPK = itemView;
        }
    }

    public HicDZW(Qo.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = callback;
        this.vo5p9AUA = new ArrayList();
    }

    public static final boolean ceTXybVl(Qo.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2 instanceof Qo.LNd998w.N1vNRFSd;
    }

    public static final boolean d3penA(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean fIz14cTt(Qo.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2 instanceof Qo.LNd998w.RFQ3AA8;
    }

    public static final boolean fk0tr(Qo.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2 instanceof Qo.LNd998w.C0171LNd998w;
    }

    public static final boolean hOK23P5(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean rrOpSI(Qo.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return ((it2 instanceof Qo.LNd998w.MY3jR) || (it2 instanceof Qo.LNd998w.AAnYcst)) ? false : true;
    }

    public static final boolean sVizei(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean z3luKc(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final void aNB31q() {
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.LNd998w.RFQ3AA8) {
                break;
            } else {
                i10++;
            }
        }
        ArrayList arrayList = this.vo5p9AUA;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Qo.LNd998w.RFQ3AA8) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = this.vo5p9AUA;
        if (arrayList3 == null || arrayList3.isEmpty() || i10 == -1 || arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = this.vo5p9AUA;
        final Function1 function1 = new Function1() { // from class: Po.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(HicDZW.fIz14cTt((Qo.MY3jR) obj2));
            }
        };
        arrayList4.removeIf(new Predicate() { // from class: Po.XbU7b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return HicDZW.sVizei(function1, obj2);
            }
        });
        notifyItemRangeRemoved(i10, arrayList2.size());
    }

    public final void bsO5Vo(Qo.MY3jR iPOListingViews) {
        Intrinsics.checkNotNullParameter(iPOListingViews, "iPOListingViews");
        this.vo5p9AUA.add(iPOListingViews);
        int iIndexOf = this.vo5p9AUA.indexOf(iPOListingViews);
        if (iIndexOf != -1) {
            notifyItemInserted(iIndexOf);
        }
    }

    public final void c1pvtY(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.LNd998w.AAnYcst) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            Iterator it3 = this.vo5p9AUA.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    i11 = -1;
                    break;
                } else {
                    if (((Qo.MY3jR) it3.next()) instanceof Qo.LNd998w.MY3jR) {
                        i11 = i10;
                        break;
                    }
                    i10++;
                }
            }
        }
        if (i11 != -1) {
            int i12 = i11 + 1;
            this.vo5p9AUA.addAll(i12, arrayList);
            notifyItemRangeInserted(i12, arrayList.size());
        }
    }

    public final void eImdmIyv(Qo.MY3jR iPOListingViews) {
        Intrinsics.checkNotNullParameter(iPOListingViews, "iPOListingViews");
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.MY3jR.AAnYcst) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            Iterator it3 = this.vo5p9AUA.iterator();
            int i12 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i12 = -1;
                    break;
                } else if (((Qo.MY3jR) it3.next()) instanceof Qo.LNd998w.C0171LNd998w) {
                    break;
                } else {
                    i12++;
                }
            }
            Iterator it4 = this.vo5p9AUA.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    i10 = -1;
                    break;
                } else if (((Qo.MY3jR) it4.next()) instanceof Qo.LNd998w.N1vNRFSd) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1 && i12 == -1) {
                this.vo5p9AUA.add(iPOListingViews);
                notifyItemInserted(this.vo5p9AUA.size() - 1);
            }
        }
    }

    public final Qo.RFQ3AA8 eTQUrp() {
        return this.njNibPNp;
    }

    public final void egsKh() {
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.LNd998w.N1vNRFSd) {
                break;
            } else {
                i10++;
            }
        }
        ArrayList arrayList = this.vo5p9AUA;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Qo.LNd998w.N1vNRFSd) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = this.vo5p9AUA;
        if (arrayList3 == null || arrayList3.isEmpty() || i10 == -1 || arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = this.vo5p9AUA;
        final Function1 function1 = new Function1() { // from class: Po.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(HicDZW.ceTXybVl((Qo.MY3jR) obj2));
            }
        };
        arrayList4.removeIf(new Predicate() { // from class: Po.AAnYcst
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return HicDZW.d3penA(function1, obj2);
            }
        });
        notifyItemRangeRemoved(i10, arrayList2.size());
    }

    public final void f4bPf() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.MY3jR.C0172MY3jR) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            this.vo5p9AUA.remove(i10);
            notifyItemRemoved(i10);
        }
    }

    public final void gA0EO() {
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.LNd998w.C0171LNd998w) {
                break;
            } else {
                i10++;
            }
        }
        ArrayList arrayList = this.vo5p9AUA;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Qo.LNd998w.C0171LNd998w) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = this.vo5p9AUA;
        if (arrayList3 == null || arrayList3.isEmpty() || i10 == -1 || arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = this.vo5p9AUA;
        final Function1 function1 = new Function1() { // from class: Po.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(HicDZW.fk0tr((Qo.MY3jR) obj2));
            }
        };
        arrayList4.removeIf(new Predicate() { // from class: Po.GU39Hcg
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return HicDZW.z3luKc(function1, obj2);
            }
        });
        notifyItemRangeRemoved(i10, arrayList2.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return ((Qo.MY3jR) this.vo5p9AUA.get(i10)).hashCode();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        Qo.MY3jR mY3jR = (Qo.MY3jR) this.vo5p9AUA.get(i10);
        if (mY3jR instanceof Qo.LNd998w.MY3jR) {
            return SFMiYa.item_view_ipo_header;
        }
        if (mY3jR instanceof Qo.LNd998w.AAnYcst) {
            return SFMiYa.item_view_ipo_notification;
        }
        if (mY3jR instanceof Qo.LNd998w.C0171LNd998w) {
            return SFMiYa.item_view_ipo_pending_request;
        }
        if (mY3jR instanceof Qo.LNd998w.N1vNRFSd) {
            return SFMiYa.item_view_ipo_scheduled;
        }
        if (mY3jR instanceof Qo.LNd998w.RFQ3AA8) {
            return SFMiYa.item_view_ipo_scheduled_title;
        }
        if (mY3jR instanceof Qo.MY3jR.RFQ3AA8) {
            return SFMiYa.item_view_no_network;
        }
        if (mY3jR instanceof Qo.MY3jR.AAnYcst) {
            return SFMiYa.item_view_progress;
        }
        if (mY3jR instanceof Qo.MY3jR.C0172MY3jR) {
            return SFMiYa.item_view_empty;
        }
        if (mY3jR instanceof Qo.N1vNRFSd.AAnYcst) {
            return SFMiYa.item_view_upcoming_scheduled;
        }
        return mY3jR instanceof Qo.N1vNRFSd.MY3jR ? SFMiYa.item_view_ipo_scheduled_title : SFMiYa.item_view_ipo_header;
    }

    public final int jdF33N(Qo.MY3jR position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return this.vo5p9AUA.indexOf(position);
    }

    public final void m7KrVcu() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.vo5p9AUA);
        ArrayList arrayList2 = this.vo5p9AUA;
        final Function1 function1 = new Function1() { // from class: Po.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HicDZW.rrOpSI((Qo.MY3jR) obj));
            }
        };
        arrayList2.removeIf(new Predicate() { // from class: Po.LNd998w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HicDZW.hOK23P5(function1, obj);
            }
        });
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new Qo.AAnYcst(arrayList, this.vo5p9AUA));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
    }

    public final void mK94T(ArrayList arrayList) {
        int iNextIndex;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = this.vo5p9AUA;
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (((Qo.MY3jR) listIterator.previous()) instanceof Qo.LNd998w.N1vNRFSd) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            ArrayList arrayList3 = this.vo5p9AUA;
            ListIterator listIterator2 = arrayList3.listIterator(arrayList3.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (((Qo.MY3jR) listIterator2.previous()) instanceof Qo.LNd998w.C0171LNd998w) {
                    iNextIndex = listIterator2.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex != -1) {
            int i10 = iNextIndex + 1;
            this.vo5p9AUA.addAll(i10, arrayList);
            notifyItemRangeInserted(i10, arrayList.size());
        } else {
            int size = this.vo5p9AUA.size();
            this.vo5p9AUA.addAll(size, arrayList);
            notifyItemRangeInserted(size, arrayList.size());
        }
    }

    public final void myMyVU() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.LNd998w.AAnYcst) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            this.vo5p9AUA.remove(i10);
            notifyItemRemoved(i10);
        }
    }

    public final void n84TFkA9(Qo.MY3jR iPOListingViews) {
        Intrinsics.checkNotNullParameter(iPOListingViews, "iPOListingViews");
        if (this.vo5p9AUA.isEmpty()) {
            this.vo5p9AUA.add(0, iPOListingViews);
            notifyItemInserted(1);
        } else {
            this.vo5p9AUA.add(1, iPOListingViews);
            notifyItemInserted(2);
        }
    }

    public final List nyeBEo(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = this.vo5p9AUA;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            Qo.MY3jR mY3jR = (Qo.MY3jR) obj;
            if (mY3jR instanceof Qo.LNd998w.C0171LNd998w) {
                Qo.LNd998w.C0171LNd998w c0171LNd998w = (Qo.LNd998w.C0171LNd998w) mY3jR;
                if (c0171LNd998w.aXYSYCVY() instanceof MandateItem) {
                    Object objAXYSYCVY = c0171LNd998w.aXYSYCVY();
                    Intrinsics.checkNotNull(objAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
                    if (Intrinsics.areEqual(((MandateItem) objAXYSYCVY).getUmn(), mandateItem.getUmn())) {
                        arrayList3.add(obj);
                    }
                }
            }
        }
        return arrayList3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MY3jR) {
            Object obj = this.vo5p9AUA.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((MY3jR) holder).n84TFkA9((Qo.MY3jR) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i10 == SFMiYa.item_view_ipo_header) {
            ItemViewIpoHeaderBinding itemViewIpoHeaderBindingInflate = ItemViewIpoHeaderBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewIpoHeaderBindingInflate, "inflate(...)");
            return new RFQ3AA8(this, itemViewIpoHeaderBindingInflate);
        }
        if (i10 == SFMiYa.item_view_ipo_notification) {
            ItemViewIpoNotificationBinding itemViewIpoNotificationBindingInflate = ItemViewIpoNotificationBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewIpoNotificationBindingInflate, "inflate(...)");
            return new LNd998w(this, itemViewIpoNotificationBindingInflate);
        }
        if (i10 == SFMiYa.item_view_ipo_pending_request) {
            ItemViewIpoPendingRequestBinding itemViewIpoPendingRequestBindingInflate = ItemViewIpoPendingRequestBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewIpoPendingRequestBindingInflate, "inflate(...)");
            return new W7Cnq5(this, itemViewIpoPendingRequestBindingInflate);
        }
        if (i10 == SFMiYa.item_view_ipo_scheduled) {
            ItemViewIpoScheduledBinding itemViewIpoScheduledBindingInflate = ItemViewIpoScheduledBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewIpoScheduledBindingInflate, "inflate(...)");
            return new C0161HicDZW(this, itemViewIpoScheduledBindingInflate);
        }
        if (i10 == SFMiYa.item_view_ipo_scheduled_title) {
            ItemViewIpoScheduledTitleBinding itemViewIpoScheduledTitleBindingInflate = ItemViewIpoScheduledTitleBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewIpoScheduledTitleBindingInflate, "inflate(...)");
            return new N1vNRFSd(this, itemViewIpoScheduledTitleBindingInflate);
        }
        if (i10 == SFMiYa.item_view_no_network) {
            ItemViewNoNetworkBinding itemViewNoNetworkBindingInflate = ItemViewNoNetworkBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewNoNetworkBindingInflate, "inflate(...)");
            return new XbU7b(this, itemViewNoNetworkBindingInflate);
        }
        if (i10 == SFMiYa.item_view_empty) {
            ItemViewEmptyBinding itemViewEmptyBindingInflate = ItemViewEmptyBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewEmptyBindingInflate, "inflate(...)");
            return new AAnYcst(this, itemViewEmptyBindingInflate);
        }
        if (i10 == SFMiYa.item_view_progress) {
            ItemViewProgressBinding itemViewProgressBindingInflate = ItemViewProgressBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewProgressBindingInflate, "inflate(...)");
            return new GU39Hcg(this, itemViewProgressBindingInflate);
        }
        if (i10 == SFMiYa.item_view_upcoming_scheduled) {
            ItemViewUpcomingScheduledBinding itemViewUpcomingScheduledBindingInflate = ItemViewUpcomingScheduledBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemViewUpcomingScheduledBindingInflate, "inflate(...)");
            return new JQAVH(this, itemViewUpcomingScheduledBindingInflate);
        }
        ItemViewIpoHeaderBinding itemViewIpoHeaderBindingInflate2 = ItemViewIpoHeaderBinding.inflate(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemViewIpoHeaderBindingInflate2, "inflate(...)");
        return new RFQ3AA8(this, itemViewIpoHeaderBindingInflate2);
    }

    public final void oyaOvpOs(Qo.MY3jR iPOListingViews) {
        Intrinsics.checkNotNullParameter(iPOListingViews, "iPOListingViews");
        this.vo5p9AUA.add(0, iPOListingViews);
        notifyItemChanged(1);
    }

    public final void rtsRj(Qo.MY3jR iPOListingViews) {
        Intrinsics.checkNotNullParameter(iPOListingViews, "iPOListingViews");
        if (this.vo5p9AUA.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.MY3jR.C0172MY3jR) {
                break;
            } else {
                i11++;
            }
        }
        Iterator it3 = this.vo5p9AUA.iterator();
        int i12 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i12 = -1;
                break;
            } else if (((Qo.MY3jR) it3.next()) instanceof Qo.LNd998w.C0171LNd998w) {
                break;
            } else {
                i12++;
            }
        }
        Iterator it4 = this.vo5p9AUA.iterator();
        while (true) {
            if (!it4.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it4.next()) instanceof Qo.LNd998w.N1vNRFSd) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1 && i12 == -1 && i11 == -1) {
            this.vo5p9AUA.add(iPOListingViews);
            notifyItemInserted(this.vo5p9AUA.size() - 1);
        }
    }

    public final void sMxPLer(Qo.MY3jR iPOListingViews) {
        Intrinsics.checkNotNullParameter(iPOListingViews, "iPOListingViews");
        if (this.vo5p9AUA.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.MY3jR.RFQ3AA8) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            Iterator it3 = this.vo5p9AUA.iterator();
            int i12 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i12 = -1;
                    break;
                } else if (((Qo.MY3jR) it3.next()) instanceof Qo.LNd998w.C0171LNd998w) {
                    break;
                } else {
                    i12++;
                }
            }
            Iterator it4 = this.vo5p9AUA.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    i10 = -1;
                    break;
                } else if (((Qo.MY3jR) it4.next()) instanceof Qo.LNd998w.N1vNRFSd) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1 && i12 == -1) {
                this.vo5p9AUA.add(iPOListingViews);
                notifyItemInserted(this.vo5p9AUA.size() - 1);
            }
        }
    }

    public final void sgXstV(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = this.vo5p9AUA;
        ArrayList<Qo.MY3jR> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            Qo.MY3jR mY3jR = (Qo.MY3jR) obj;
            if (mY3jR instanceof Qo.LNd998w.C0171LNd998w) {
                Qo.LNd998w.C0171LNd998w c0171LNd998w = (Qo.LNd998w.C0171LNd998w) mY3jR;
                if (c0171LNd998w.aXYSYCVY() instanceof MandateItem) {
                    Object objAXYSYCVY = c0171LNd998w.aXYSYCVY();
                    Intrinsics.checkNotNull(objAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
                    if (Intrinsics.areEqual(((MandateItem) objAXYSYCVY).getUmn(), mandateItem.getUmn())) {
                        arrayList3.add(obj);
                    }
                }
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        for (Qo.MY3jR mY3jR2 : arrayList3) {
            int iIndexOf = this.vo5p9AUA.indexOf(mY3jR2);
            this.vo5p9AUA.remove(mY3jR2);
            notifyItemRemoved(iIndexOf);
        }
    }

    public final Qo.MY3jR wtGiK9b(int i10) {
        Object obj = this.vo5p9AUA.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Qo.MY3jR) obj;
    }

    public final void ydGaB1bU() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.MY3jR.RFQ3AA8) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            this.vo5p9AUA.remove(i10);
            notifyItemRemoved(i10);
        }
    }

    public final void yiLiUsMh() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((Qo.MY3jR) it2.next()) instanceof Qo.MY3jR.AAnYcst) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            this.vo5p9AUA.remove(i10);
            notifyItemRemoved(i10);
        }
    }
}
