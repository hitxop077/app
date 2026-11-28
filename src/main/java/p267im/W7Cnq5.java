package p267im;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.recharge.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 extends RecyclerView.GMtmhHQ {
    public final TextView njNibPNp;
    public final TextView vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = (TextView) itemView.findViewById(VVpVRy.detail_title);
        this.vo5p9AUA = (TextView) itemView.findViewById(VVpVRy.detail_value);
    }

    public final void n84TFkA9(Pair description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.njNibPNp.setVisibility(0);
        this.vo5p9AUA.setVisibility(0);
        if (StringsKt.isBlank((CharSequence) description.getFirst())) {
            this.njNibPNp.setVisibility(8);
        } else {
            this.njNibPNp.setText((CharSequence) description.getFirst());
        }
        if (StringsKt.isBlank((CharSequence) description.getSecond())) {
            this.vo5p9AUA.setVisibility(8);
        } else {
            this.vo5p9AUA.setText((CharSequence) description.getSecond());
        }
    }
}
