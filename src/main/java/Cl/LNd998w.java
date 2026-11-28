package Cl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.recharge.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w extends RecyclerView.GU39Hcg {
    public final W7Cnq5 gmzPK;
    public final List njNibPNp;
    public final Context vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            try {
                iArr[W7Cnq5.RECHARGE_ITEMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W7Cnq5.COUPONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public LNd998w(List items, Context context, W7Cnq5 displayType) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        this.njNibPNp = items;
        this.vo5p9AUA = context;
        this.gmzPK = displayType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(XbU7b holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.n84TFkA9((CJRCartProduct) this.njNibPNp.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public XbU7b onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i11 = MY3jR.eszJ2B0a[this.gmzPK.ordinal()];
        if (i11 == 1) {
            View viewInflate = LayoutInflater.from(this.vo5p9AUA).inflate(SFMiYa.payment_detail_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new N1vNRFSd(viewInflate, this.vo5p9AUA);
        }
        if (i11 != 2) {
            View viewInflate2 = LayoutInflater.from(this.vo5p9AUA).inflate(SFMiYa.payment_detail_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new RFQ3AA8(viewInflate2, this.vo5p9AUA);
        }
        View viewInflate3 = LayoutInflater.from(this.vo5p9AUA).inflate(SFMiYa.coupon_order_detail_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        return new AAnYcst(viewInflate3, this.vo5p9AUA);
    }
}
