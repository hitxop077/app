package V9;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MCUSO extends RecyclerView.GMtmhHQ {
    public final Button gmzPK;
    public final TextView njNibPNp;
    public final TextView vo5p9AUA;
    public final ImageView zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MCUSO(View itemView, ArrayList IDs) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(IDs, "IDs");
        Object obj = IDs.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        View viewFindViewById = itemView.findViewById(((Number) obj).intValue());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.njNibPNp = (TextView) viewFindViewById;
        Object obj2 = IDs.get(1);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        View viewFindViewById2 = itemView.findViewById(((Number) obj2).intValue());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.vo5p9AUA = (TextView) viewFindViewById2;
        Object obj3 = IDs.get(2);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        View viewFindViewById3 = itemView.findViewById(((Number) obj3).intValue());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.gmzPK = (Button) viewFindViewById3;
        Object obj4 = IDs.get(3);
        Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
        View viewFindViewById4 = itemView.findViewById(((Number) obj4).intValue());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.zYD7SXW6 = (ImageView) viewFindViewById4;
    }
}
