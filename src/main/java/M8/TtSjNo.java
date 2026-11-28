package M8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TtSjNo extends RecyclerView.GMtmhHQ {
    public final IFn8JoK njNibPNp;
    public final /* synthetic */ SQB1Upd vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TtSjNo(SQB1Upd sQB1Upd, IFn8JoK binding) {
        super(binding.njNibPNp);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.vo5p9AUA = sQB1Upd;
        this.njNibPNp = binding;
    }

    public static final void bsO5Vo(SQB1Upd sQB1Upd, int i10, View view) {
        Object obj = sQB1Upd.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        WywG0aI wywG0aI = (WywG0aI) obj;
        if (!Intrinsics.areEqual(wywG0aI.aXYSYCVY, "MORE")) {
            ((B7egvu) sQB1Upd.vo5p9AUA).oBgel(wywG0aI);
            return;
        }
        sQB1Upd.njNibPNp.remove(i10);
        sQB1Upd.notifyItemRemoved(i10);
        B7egvu b7egvu = (B7egvu) sQB1Upd.vo5p9AUA;
        ArrayList arrayList = b7egvu.xINpNt2d;
        SQB1Upd sQB1Upd2 = null;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
            arrayList = null;
        }
        int size = b7egvu.fdmP9GD.size();
        ArrayList arrayList2 = b7egvu.xINpNt2d;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
            arrayList2 = null;
        }
        List listSubList = arrayList.subList(size, arrayList2.size());
        int size2 = b7egvu.fdmP9GD.size();
        b7egvu.fdmP9GD.addAll(listSubList);
        SQB1Upd sQB1Upd3 = b7egvu.zYD7SXW6;
        if (sQB1Upd3 != null) {
            sQB1Upd2 = sQB1Upd3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        sQB1Upd2.notifyItemRangeInserted(size2, listSubList.size());
    }

    public final void n84TFkA9(WywG0aI appDetails, final int i10) {
        Intrinsics.checkNotNullParameter(appDetails, "appDetails");
        this.njNibPNp.gmzPK.setText(appDetails.eszJ2B0a);
        this.njNibPNp.vo5p9AUA.setImageDrawable(appDetails.zDWsfFRp);
        ConstraintLayout constraintLayout = this.njNibPNp.njNibPNp;
        final SQB1Upd sQB1Upd = this.vo5p9AUA;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: M8.GSI43m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TtSjNo.bsO5Vo(sQB1Upd, i10, view);
            }
        });
    }
}
