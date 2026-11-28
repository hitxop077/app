package xu;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Jg4Z0Io9 extends RecyclerView.GMtmhHQ {
    public final TextView njNibPNp;
    public final ImageView vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        View viewFindViewById = itemView.findViewById(NVYHbAY.yDLVZ().getResources().getIdentifier("item_text_view", "id", NVYHbAY.yDLVZ().getPackageName()));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.njNibPNp = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(NVYHbAY.yDLVZ().getResources().getIdentifier("b_iv_image", "id", NVYHbAY.yDLVZ().getPackageName()));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.vo5p9AUA = (ImageView) viewFindViewById2;
    }
}
