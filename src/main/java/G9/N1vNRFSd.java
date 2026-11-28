package G9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import com.travel.train.databinding.PreTTrainIrctcBackOptionsItemLayoutBinding;
import com.travel.train.model.irctc.response.CJRIrctcBackOptions;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.utils.NUIvmoc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends RecyclerView.GU39Hcg {
    public final List gmzPK;
    public final List njNibPNp;
    public final Function1 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final PreTTrainIrctcBackOptionsItemLayoutBinding njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final N1vNRFSd n1vNRFSd, PreTTrainIrctcBackOptionsItemLayoutBinding mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.vo5p9AUA = n1vNRFSd;
            this.njNibPNp = mBinding;
            mBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: G9.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.MY3jR.bsO5Vo(this.njNibPNp, n1vNRFSd, view);
                }
            });
        }

        public static final void bsO5Vo(MY3jR mY3jR, N1vNRFSd n1vNRFSd, View view) {
            CJRIrctcBackOptions cJRIrctcBackOptions;
            if (mY3jR.getBindingAdapterPosition() == -1 || (cJRIrctcBackOptions = (CJRIrctcBackOptions) CollectionsKt.getOrNull(n1vNRFSd.gmzPK, mY3jR.getBindingAdapterPosition())) == null) {
                return;
            }
            n1vNRFSd.vo5p9AUA.invoke(cJRIrctcBackOptions);
        }

        public final void sMxPLer(CJRIrctcBackOptions cjrIrctcBackOptions) {
            Intrinsics.checkNotNullParameter(cjrIrctcBackOptions, "cjrIrctcBackOptions");
            PreTTrainIrctcBackOptionsItemLayoutBinding preTTrainIrctcBackOptionsItemLayoutBinding = this.njNibPNp;
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            String iconUrl = cjrIrctcBackOptions.getIconUrl();
            if (iconUrl == null || iconUrl.length() == 0) {
                NUIvmoc.eszJ2B0a.ivfTYNl(preTTrainIrctcBackOptionsItemLayoutBinding.ivOptions);
            } else {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = preTTrainIrctcBackOptionsItemLayoutBinding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).aXYSYCVY(), cjrIrctcBackOptions.getIconUrl(), null, 2, null), preTTrainIrctcBackOptionsItemLayoutBinding.ivOptions, null, 2, null);
                NUIvmoc.eszJ2B0a.uYRSwDm(preTTrainIrctcBackOptionsItemLayoutBinding.ivOptions);
            }
            TextView tvOption = preTTrainIrctcBackOptionsItemLayoutBinding.tvOption;
            Intrinsics.checkNotNullExpressionValue(tvOption, "tvOption");
            CJRTrainUtils.f4bPf(tvOption, cjrIrctcBackOptions.getTitle());
            if (getBindingAdapterPosition() == n1vNRFSd.getItemCount() - 1) {
                NUIvmoc.eszJ2B0a.eLbhX59K(preTTrainIrctcBackOptionsItemLayoutBinding.vwOption);
            } else {
                NUIvmoc.eszJ2B0a.uYRSwDm(preTTrainIrctcBackOptionsItemLayoutBinding.vwOption);
            }
        }
    }

    public N1vNRFSd(List irctcBackOptionsList, Function1 itemClickListener) {
        Intrinsics.checkNotNullParameter(irctcBackOptionsList, "irctcBackOptionsList");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.njNibPNp = irctcBackOptionsList;
        this.vo5p9AUA = itemClickListener;
        ArrayList arrayList = new ArrayList();
        for (Object obj : irctcBackOptionsList) {
            if (!Intrinsics.areEqual(((CJRIrctcBackOptions) obj).getOptionType(), DirectFormItemType.CANCEL)) {
                arrayList.add(obj);
            }
        }
        this.gmzPK = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PreTTrainIrctcBackOptionsItemLayoutBinding preTTrainIrctcBackOptionsItemLayoutBindingInflate = PreTTrainIrctcBackOptionsItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(preTTrainIrctcBackOptionsItemLayoutBindingInflate, "inflate(...)");
        return new MY3jR(this, preTTrainIrctcBackOptionsItemLayoutBindingInflate);
    }

    public final boolean q1ORKN() {
        List list = this.njNibPNp;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((CJRIrctcBackOptions) it2.next()).getOptionType(), DirectFormItemType.CANCEL)) {
                return true;
            }
        }
        return false;
    }

    public final CJRIrctcBackOptions qLLw0g() {
        Object next;
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (Intrinsics.areEqual(((CJRIrctcBackOptions) next).getOptionType(), DirectFormItemType.CANCEL)) {
                return (CJRIrctcBackOptions) next;
            }
        }
        next = null;
        return (CJRIrctcBackOptions) next;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CJRIrctcBackOptions cJRIrctcBackOptions = (CJRIrctcBackOptions) CollectionsKt.getOrNull(this.gmzPK, i10);
        if (cJRIrctcBackOptions != null) {
            holder.sMxPLer(cJRIrctcBackOptions);
        }
    }
}
