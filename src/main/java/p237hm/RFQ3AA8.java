package p237hm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.SFMiYa;
import p267im.AAnYcst;
import p267im.XbU7b;
import p298jm.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lhm/RFQ3AA8;", "Lhm/VI3TfJlk;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "kbvYIwF", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "holder", "position", "aYNvW", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class RFQ3AA8 extends VI3TfJlk {
    @Override // p237hm.VI3TfJlk
    public void aYNvW(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof XbU7b) {
            ((XbU7b) holder).onBind(getItemViewType(position));
        } else if (holder instanceof p267im.RFQ3AA8) {
            ((p267im.RFQ3AA8) holder).onBind(getItemViewType(position));
        }
    }

    @Override // p237hm.VI3TfJlk
    public RecyclerView.GMtmhHQ kbvYIwF(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 6) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(SFMiYa.content_os_refund_status_list, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new p267im.RFQ3AA8(viewInflate, zHXKq7(), pI1P8L2(), getTapActionRes(), getShowOnlyItemDetails(), getTitleTextObservable(), this);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(SFMiYa.content_os_status_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new AAnYcst(viewInflate2, zHXKq7(), pI1P8L2(), getTapActionRes(), getShowOnlyItemDetails(), getTitleTextObservable(), this);
    }

    @Override // p237hm.VI3TfJlk, p237hm.I1KGSb0S, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Exception {
        super.onActivityCreated(savedInstanceState);
        try {
            zHXKq7().sendOpenScreenEvent(getContext(), "/pseudo_success_order");
            Bv3FS.MY3jR.eszJ2B0a(zHXKq7(), "order_pseudo", null, null, null, 14, null);
        } catch (Throwable unused) {
        }
    }
}
