package p111di;

import Hg.CurrencyConversionDetailsDto;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends RecyclerView.GMtmhHQ {
    public final AppCompatTextView fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final AppCompatTextView njNibPNp;
    public final AppCompatTextView vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatTextView xINpNt2d;
    public final AppCompatTextView zYD7SXW6;
    public static final MY3jR pz7TsV = new MY3jR(null);
    public static final int dNE3s = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(LayoutInflater inflator, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflator, "inflator");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = inflator.inflate(VI3TfJlk.pass_conversion_details_bottom_sheet, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(viewInflate);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = (AppCompatTextView) itemView.findViewById(U080F.merchantCurrencyTV);
        this.vo5p9AUA = (AppCompatTextView) itemView.findViewById(U080F.merchantCurrencyValueTV);
        this.gmzPK = (AppCompatTextView) itemView.findViewById(U080F.totalAmountPaidTV);
        this.zYD7SXW6 = (AppCompatTextView) itemView.findViewById(U080F.convertedAmountValueTV);
        this.xINpNt2d = (AppCompatTextView) itemView.findViewById(U080F.conversionRateTV);
        this.fdmP9GD = (AppCompatTextView) itemView.findViewById(U080F.conversionFeeValueTV);
        this.vskcqLTQ = (AppCompatTextView) itemView.findViewById(U080F.conversionFeeTitle);
    }

    public final void n84TFkA9(CurrencyConversionDetailsDto currencyConversionDetailsDto) {
        Context context;
        RNKsLmd rNKsLmd;
        String strCn2fu;
        RNKsLmd rNKsLmd2;
        String strCn2fu2;
        if (currencyConversionDetailsDto == null || (context = this.itemView.getContext()) == null) {
            return;
        }
        RNKsLmd rNKsLmd3 = RNKsLmd.eszJ2B0a;
        AppCompatTextView currencyTV = this.njNibPNp;
        Intrinsics.checkNotNullExpressionValue(currencyTV, "currencyTV");
        rNKsLmd3.ixFdeR(currencyTV, context.getString(Gyx10a.passbook_currency_conversion_merchant_in, currencyConversionDetailsDto.getMerchantCurrency()));
        AppCompatTextView currencyValueTV = this.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(currencyValueTV, "currencyValueTV");
        String merchantCurrencyValue = currencyConversionDetailsDto.getMerchantCurrencyValue();
        if (merchantCurrencyValue != null) {
            rNKsLmd = rNKsLmd3;
            strCn2fu = RNKsLmd.cn2fu(rNKsLmd, merchantCurrencyValue, null, currencyConversionDetailsDto.getMerchantCurrency(), 1, null);
        } else {
            rNKsLmd = rNKsLmd3;
            strCn2fu = null;
        }
        rNKsLmd.ixFdeR(currencyValueTV, strCn2fu);
        AppCompatTextView mTotalAmountPaidTV = this.gmzPK;
        Intrinsics.checkNotNullExpressionValue(mTotalAmountPaidTV, "mTotalAmountPaidTV");
        String totalAmountPaid = currencyConversionDetailsDto.getTotalAmountPaid();
        if (totalAmountPaid != null) {
            rNKsLmd2 = rNKsLmd;
            strCn2fu2 = RNKsLmd.cn2fu(rNKsLmd2, totalAmountPaid, context, null, 2, null);
        } else {
            rNKsLmd2 = rNKsLmd;
            strCn2fu2 = null;
        }
        rNKsLmd2.ixFdeR(mTotalAmountPaidTV, strCn2fu2);
        AppCompatTextView mConvertedAmountValueTV = this.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(mConvertedAmountValueTV, "mConvertedAmountValueTV");
        String convertedAmount = currencyConversionDetailsDto.getConvertedAmount();
        rNKsLmd2.ixFdeR(mConvertedAmountValueTV, convertedAmount != null ? RNKsLmd.cn2fu(rNKsLmd2, convertedAmount, context, null, 2, null) : null);
        AppCompatTextView mConversionFeeValueTV = this.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(mConversionFeeValueTV, "mConversionFeeValueTV");
        String conversionFee = currencyConversionDetailsDto.getConversionFee();
        rNKsLmd2.ixFdeR(mConversionFeeValueTV, conversionFee != null ? RNKsLmd.cn2fu(rNKsLmd2, conversionFee, context, null, 2, null) : null);
        AppCompatTextView mConversionRateTV = this.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(mConversionRateTV, "mConversionRateTV");
        rNKsLmd2.ixFdeR(mConversionRateTV, currencyConversionDetailsDto.getConversionRate());
        AppCompatTextView mConversionFeeTitle = this.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(mConversionFeeTitle, "mConversionFeeTitle");
        rNKsLmd2.ixFdeR(mConversionFeeTitle, context.getString(Gyx10a.passbook_currency_conversion_fee_v2, currencyConversionDetailsDto.getConversionFeePercentage()));
    }
}
