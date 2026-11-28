package p111di;

import Hg.RefundOrOriginalPaymentDetailsDto;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.RoboTextView;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.JQAVH;
import net.one97.paytm.passbook.utility.NUIvmoc;
import p012a8.QSF.unxpZGuGQEiNMG;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd extends RecyclerView.GMtmhHQ {
    public final RoboTextView gmzPK;
    public final RFQ3AA8 njNibPNp;
    public final RoboTextView vo5p9AUA;
    public final RoboTextView zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(LayoutInflater inflator, ViewGroup parent, RFQ3AA8 rfq3aa8) {
            Intrinsics.checkNotNullParameter(inflator, "inflator");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = inflator.inflate(VI3TfJlk.pass_row_refund_details, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new N1vNRFSd(viewInflate, rfq3aa8);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(View itemView, RFQ3AA8 rfq3aa8) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = (RoboTextView) itemView.findViewById(U080F.amountTV);
        this.gmzPK = (RoboTextView) itemView.findViewById(U080F.dateTimeTV);
        this.zYD7SXW6 = (RoboTextView) itemView.findViewById(U080F.viewDetailsButtonTV);
    }

    public static final void sMxPLer(N1vNRFSd n1vNRFSd, RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto, View view) {
        RFQ3AA8 rfq3aa8 = n1vNRFSd.njNibPNp;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(refundOrOriginalPaymentDetailsDto);
        }
    }

    public final void bsO5Vo(final RefundOrOriginalPaymentDetailsDto refundDetail, boolean z10) {
        Intrinsics.checkNotNullParameter(refundDetail, "refundDetail");
        RoboTextView amountTV = this.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(amountTV, "amountTV");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.vo5p9AUA.getContext().getString(Gyx10a.passbook_refund_rupee_symbol);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String amount = refundDetail.getAmount();
        String str = String.format(string, Arrays.copyOf(new Object[]{amount != null ? NUIvmoc.osx7Pl0E(Double.parseDouble(amount)) : null}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        NUIvmoc.aNB31q(amountTV, str, ".", null, null, Integer.valueOf(Bv3FS.paytmTextAppearanceBody), null, 44, null);
        RoboTextView roboTextView = this.gmzPK;
        Context context = roboTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        roboTextView.setText(c1pvtY(context, refundDetail.getDateTime()));
        RoboTextView viewDetailsBtnTV = this.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(viewDetailsBtnTV, "viewDetailsBtnTV");
        NUIvmoc.c1pvtY(viewDetailsBtnTV, z10);
        this.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: di.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.sMxPLer(this.njNibPNp, refundDetail, view);
            }
        });
    }

    public final String c1pvtY(Context context, String str) {
        String strPuVo4fuE;
        if (!BgOcqi.eLbhX59K(context).equals(unxpZGuGQEiNMG.woMLKSEGE) && !BgOcqi.eLbhX59K(context).equals(CJRConstants.HINGLISH_CODE)) {
            strPuVo4fuE = JQAVH.rtsRj.puVo4fuE(str, "yyyy-MM-dd HH:mm:ss", GTMLoader.eszJ2B0a.n84TFkA9());
        } else {
            strPuVo4fuE = JQAVH.rtsRj.puVo4fuE(str, "yyyy-MM-dd HH:mm:ss", "hh:mm a, dd MMM yyyy");
        }
        String str2 = strPuVo4fuE;
        StringsKt.replace$default(StringsKt.replace$default(str2, "am", "AM", false, 4, (Object) null), "pm", "PM", false, 4, (Object) null);
        return str2;
    }
}
