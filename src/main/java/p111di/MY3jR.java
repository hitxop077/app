package p111di;

import Hg.AmountDto;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends RecyclerView.GMtmhHQ {
    public final View gmzPK;
    public final AppCompatTextView njNibPNp;
    public final AppCompatTextView vo5p9AUA;
    public static final C1316MY3jR zYD7SXW6 = new C1316MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: renamed from: di.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1316MY3jR {
        public /* synthetic */ C1316MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(LayoutInflater inflator, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflator, "inflator");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = inflator.inflate(VI3TfJlk.pass_row_charges_detail, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(viewInflate);
        }

        public C1316MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = (AppCompatTextView) itemView.findViewById(U080F.labelTV);
        this.vo5p9AUA = (AppCompatTextView) itemView.findViewById(U080F.amountTV);
        this.gmzPK = itemView.findViewById(U080F.dashedLine);
    }

    public final void n84TFkA9(AmountDto amountDto) {
        if (amountDto != null) {
            Context context = this.vo5p9AUA.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iRjljd6i = UvR31Td.rjljd6i(context, Bv3FS.paytmTextAppearanceBody);
            if (amountDto.isTextBold()) {
                Context context2 = this.vo5p9AUA.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iRjljd6i = UvR31Td.rjljd6i(context2, Bv3FS.paytmTextAppearanceBodyBold);
            }
            AppCompatTextView appCompatTextView = this.njNibPNp;
            appCompatTextView.setTextAppearance(iRjljd6i);
            Context context3 = appCompatTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int i10 = Bv3FS.textNeutralStrong;
            appCompatTextView.setTextColor(UvR31Td.dUI84(context3, i10));
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            Intrinsics.checkNotNull(appCompatTextView);
            rNKsLmd.ixFdeR(appCompatTextView, amountDto.getLabel());
            AppCompatTextView appCompatTextView2 = this.vo5p9AUA;
            appCompatTextView2.setTextAppearance(iRjljd6i);
            Context context4 = appCompatTextView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            appCompatTextView2.setTextColor(UvR31Td.dUI84(context4, i10));
            Intrinsics.checkNotNull(appCompatTextView2);
            String amount = amountDto.getAmount();
            rNKsLmd.ixFdeR(appCompatTextView2, amount != null ? RNKsLmd.cn2fu(rNKsLmd, amount, this.vo5p9AUA.getContext(), null, 2, null) : null);
            View mDashedLine = this.gmzPK;
            Intrinsics.checkNotNullExpressionValue(mDashedLine, "mDashedLine");
            NUIvmoc.c1pvtY(mDashedLine, amountDto.isDashedLineEnabled());
        }
    }
}
