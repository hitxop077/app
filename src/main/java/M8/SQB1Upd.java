package M8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SQB1Upd extends RecyclerView.GU39Hcg {
    public final ArrayList njNibPNp;
    public final FtzTzIH2 vo5p9AUA;

    public SQB1Upd(ArrayList apps, FtzTzIH2 listener) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = apps;
        this.vo5p9AUA = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        TtSjNo holder = (TtSjNo) gMtmhHQ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.n84TFkA9((WywG0aI) obj, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(SvaBAkIt.bank_pps_app_item, (ViewGroup) null, false);
        int i11 = KeEzd6Yp.app_iv;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i11);
        if (imageView != null) {
            i11 = KeEzd6Yp.app_name_tv;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i11);
            if (textView != null) {
                IFn8JoK iFn8JoK = new IFn8JoK((ConstraintLayout) viewInflate, imageView, textView);
                Intrinsics.checkNotNullExpressionValue(iFn8JoK, "inflate(...)");
                return new TtSjNo(this, iFn8JoK);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
