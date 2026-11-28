package Fh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.PbCancellableChip;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LksRT6 extends androidx.recyclerview.widget.Gyx10a {
    public Fh.RFQ3AA8 njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends MY3jR {
        public final p324kh.XbU7b njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PbCancellableChip.MY3jR {
            public final /* synthetic */ LksRT6 aXYSYCVY;
            public final /* synthetic */ LNd998w eLbhX59K;
            public final /* synthetic */ PbCancellableChip eszJ2B0a;

            public MY3jR(PbCancellableChip pbCancellableChip, LksRT6 lksRT6, LNd998w lNd998w) {
                this.eszJ2B0a = pbCancellableChip;
                this.aXYSYCVY = lksRT6;
                this.eLbhX59K = lNd998w;
            }

            public static final boolean ivfTYNl(LNd998w lNd998w, Fh.MY3jR mY3jR) {
                return (mY3jR instanceof LNd998w) && Intrinsics.areEqual(((LNd998w) mY3jR).dUI84(), lNd998w.dUI84());
            }

            public static final boolean osx7Pl0E(Function1 function1, Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue();
            }

            @Override // net.one97.paytm.passbook.utility.PbCancellableChip.MY3jR
            public void aXYSYCVY(boolean z10) {
                this.eszJ2B0a.setSelectedState(z10);
                Fh.RFQ3AA8 rfq3aa8 = this.aXYSYCVY.njNibPNp;
                if (rfq3aa8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    rfq3aa8 = null;
                }
                rfq3aa8.eLbhX59K(LNd998w.aXYSYCVY(this.eLbhX59K, null, null, z10, null, null, null, null, null, 251, null));
            }

            @Override // net.one97.paytm.passbook.utility.PbCancellableChip.MY3jR
            public void eszJ2B0a() {
                String.valueOf(this.eLbhX59K);
                String.valueOf(this.aXYSYCVY.getCurrentList());
                ArrayList arrayList = new ArrayList(this.aXYSYCVY.getCurrentList());
                final LNd998w lNd998w = this.eLbhX59K;
                final Function1 function1 = new Function1() { // from class: Fh.RkdvoZ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(LksRT6.AAnYcst.MY3jR.ivfTYNl(lNd998w, (MY3jR) obj));
                    }
                };
                arrayList.removeIf(new Predicate() { // from class: Fh.IMpOqqn
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return LksRT6.AAnYcst.MY3jR.osx7Pl0E(function1, obj);
                    }
                });
                String.valueOf(arrayList);
                this.aXYSYCVY.submitList(arrayList);
                Fh.RFQ3AA8 rfq3aa8 = this.aXYSYCVY.njNibPNp;
                if (rfq3aa8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    rfq3aa8 = null;
                }
                rfq3aa8.aXYSYCVY(this.eLbhX59K);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public AAnYcst(LksRT6 lksRT6, p324kh.XbU7b binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lksRT6;
            ConstraintLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root, null);
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(LNd998w data) {
            Intrinsics.checkNotNullParameter(data, "data");
            p324kh.XbU7b xbU7b = this.njNibPNp;
            LksRT6 lksRT6 = this.vo5p9AUA;
            PbCancellableChip pbCancellableChip = xbU7b.vo5p9AUA;
            pbCancellableChip.setText(data.dUI84());
            pbCancellableChip.setSelectedState(data.osx7Pl0E());
            pbCancellableChip.setChipClickListener(new MY3jR(pbCancellableChip, lksRT6, data));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends RecyclerView.GMtmhHQ {
        public /* synthetic */ MY3jR(View view, DefaultConstructorMarker defaultConstructorMarker) {
            this(view);
        }

        public MY3jR(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends MY3jR {
        public final p324kh.N1vNRFSd njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;

        /* JADX WARN: Illegal instructions before constructor call */
        public RFQ3AA8(LksRT6 lksRT6, p324kh.N1vNRFSd binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lksRT6;
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root, null);
            this.njNibPNp = binding;
        }

        public static final void sMxPLer(LksRT6 lksRT6, View view) {
            Fh.RFQ3AA8 rfq3aa8 = null;
            lksRT6.submitList(null);
            Fh.RFQ3AA8 rfq3aa9 = lksRT6.njNibPNp;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            rfq3aa8.eszJ2B0a();
        }

        public final void bsO5Vo() {
            LinearLayout root = this.njNibPNp.getRoot();
            final LksRT6 lksRT6 = this.vo5p9AUA;
            root.setOnClickListener(new View.OnClickListener() { // from class: Fh.PGzD6265
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LksRT6.RFQ3AA8.sMxPLer(lksRT6, view);
                }
            });
        }
    }

    public LksRT6() {
        super(N1vNRFSd.eszJ2B0a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return getItem(i10) instanceof LNd998w ? W7Cnq5.NORMAL.ordinal() : W7Cnq5.CLEAR_ALL.ordinal();
    }

    public final void q1ORKN(Fh.RFQ3AA8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == W7Cnq5.NORMAL.ordinal()) {
            p324kh.XbU7b xbU7bELbhX59K = p324kh.XbU7b.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(xbU7bELbhX59K, "inflate(...)");
            return new AAnYcst(this, xbU7bELbhX59K);
        }
        p324kh.N1vNRFSd n1vNRFSdELbhX59K = p324kh.N1vNRFSd.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdELbhX59K, "inflate(...)");
        return new RFQ3AA8(this, n1vNRFSdELbhX59K);
    }

    @Override // androidx.recyclerview.widget.Gyx10a
    public void submitList(List list) {
        String.valueOf(list);
        if (list != null) {
            if (list.size() > 0 && !(CollectionsKt.last(list) instanceof Fh.AAnYcst)) {
                list.add(new Fh.AAnYcst(true));
            } else if (list.size() == 1) {
                list.clear();
            }
        }
        super.submitList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            Object item = getItem(i10);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.paytm.passbook.search.adapter.ChipFilterData");
            ((AAnYcst) holder).n84TFkA9((LNd998w) item);
        } else {
            if (!(holder instanceof RFQ3AA8)) {
                throw new NoWhenBranchMatchedException();
            }
            ((RFQ3AA8) holder).bsO5Vo();
        }
    }
}
