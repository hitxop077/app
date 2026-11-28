package p267im;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import p298jm.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class GU39Hcg extends RecyclerView.GMtmhHQ implements View.OnClickListener {
    public final TextView gmzPK;
    public final RFQ3AA8 njNibPNp;
    public final TextView vo5p9AUA;
    public final View zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(View itemView, RFQ3AA8 rfq3aa8) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = (TextView) itemView.findViewById(VVpVRy.meter_recharge_code_title);
        this.gmzPK = (TextView) itemView.findViewById(VVpVRy.operator_code);
        this.zYD7SXW6 = itemView.findViewById(VVpVRy.divider);
    }

    public void n84TFkA9(String voucherCodeTitle, String voucherCode, boolean z10) {
        Intrinsics.checkNotNullParameter(voucherCodeTitle, "voucherCodeTitle");
        Intrinsics.checkNotNullParameter(voucherCode, "voucherCode");
        this.vo5p9AUA.setText(voucherCodeTitle);
        Spanned spannedFromHtml = Html.fromHtml(voucherCode, 319);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        if (uRLSpanArr != null && this.itemView.getContext() != null && (this.itemView.getContext() instanceof Activity)) {
            Iterator it2 = ArrayIteratorKt.iterator(uRLSpanArr);
            while (it2.hasNext()) {
                URLSpan uRLSpan = (URLSpan) it2.next();
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                AL02fFI.egsKh((Activity) context, spannableStringBuilder, uRLSpan);
            }
        }
        TextView textView = this.gmzPK;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            this.gmzPK.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (z10) {
            this.zYD7SXW6.setVisibility(8);
        } else {
            this.zYD7SXW6.setVisibility(0);
        }
        this.itemView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 != null) {
            rfq3aa8.f65E22u();
        }
    }
}
