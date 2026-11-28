package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.UPISubPayModeConvFee;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.common.view.ChargesInfoDetailBottomSheet;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ,\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000bH\u0007J*\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/VerticalFeeUtility;", "", "<init>", "()V", "getVerticalFeeDisplayModel", "Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", "isPlatformFeeApplicable", "", "getPlatformFee", "", "getPlatformFeeLabel", "", "context", "Landroid/content/Context;", "getPlatformFeeInfo", "getConvenienceFeeLabel", "payMode", "getConvenienceFeeDefault", "getConvenienceFeeInfo", "getConvenienceFeeInfoDefault", "getBankOfferLabel", "showChargesInfoDetailBottomSheet", "", "isConvenienceFeeEnable", "cf", "pf", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VerticalFeeUtility {
    public static final int $stable = 0;
    public static final VerticalFeeUtility INSTANCE = new VerticalFeeUtility();

    private VerticalFeeUtility() {
    }

    private final String getConvenienceFeeDefault(Context context) {
        if (MerchantBL.getMerchantInstance().isOffus()) {
            String string = context.getString(R.string.pg_convenience_fee_label_off_us);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.pg_convenience_fee_label);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    private final String getConvenienceFeeInfoDefault(Context context) {
        if (MerchantBL.getMerchantInstance().isOffus()) {
            String string = context.getString(R.string.pg_convenience_fee_text);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.pg_convenience_fee_info);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static /* synthetic */ String getConvenienceFeeLabel$default(VerticalFeeUtility verticalFeeUtility, Context context, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return verticalFeeUtility.getConvenienceFeeLabel(context, str);
    }

    private final VerticalFeeDisplayModel getVerticalFeeDisplayModel() {
        return MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
    }

    public static /* synthetic */ void showChargesInfoDetailBottomSheet$default(VerticalFeeUtility verticalFeeUtility, Context context, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        verticalFeeUtility.showChargesInfoDetailBottomSheet(context, z10, str, str2);
    }

    public final String getConvenienceFeeInfo(Context context) {
        String convenienceFeeInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        String convenienceFeeText = ConvenienceFeeController.INSTANCE.getInstance().getConvenienceFeeText();
        if (convenienceFeeText != null && convenienceFeeText.length() > 0) {
            return convenienceFeeText;
        }
        VerticalFeeDisplayModel verticalFeeDisplayModel = getVerticalFeeDisplayModel();
        return (verticalFeeDisplayModel == null || (convenienceFeeInfo = verticalFeeDisplayModel.getConvenienceFeeInfo()) == null) ? getConvenienceFeeInfoDefault(context) : convenienceFeeInfo;
    }

    public final String getConvenienceFeeLabel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getConvenienceFeeLabel$default(this, context, null, 2, null);
    }

    public final double getPlatformFee() {
        return MerchantBL.getMerchantInstance().getVerticalPlatformFee();
    }

    public final String getPlatformFeeInfo(Context context) {
        String platformFeeInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        VerticalFeeDisplayModel verticalFeeDisplayModel = getVerticalFeeDisplayModel();
        if (verticalFeeDisplayModel != null && (platformFeeInfo = verticalFeeDisplayModel.getPlatformFeeInfo()) != null) {
            return platformFeeInfo;
        }
        String string = context.getString(R.string.pg_platform_fee_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getPlatformFeeLabel(Context context) {
        String platformFeeLabel;
        Intrinsics.checkNotNullParameter(context, "context");
        VerticalFeeDisplayModel verticalFeeDisplayModel = getVerticalFeeDisplayModel();
        if (verticalFeeDisplayModel != null && (platformFeeLabel = verticalFeeDisplayModel.getPlatformFeeLabel()) != null) {
            return platformFeeLabel;
        }
        String string = context.getString(R.string.pg_platform_fee_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean isPlatformFeeApplicable() {
        return MerchantBL.getMerchantInstance().getVerticalPlatformFee() > 0.0d;
    }

    public final void showChargesInfoDetailBottomSheet(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        showChargesInfoDetailBottomSheet$default(this, context, z10, (String) null, (String) null, 12, (Object) null);
    }

    public static /* synthetic */ void showChargesInfoDetailBottomSheet$default(VerticalFeeUtility verticalFeeUtility, FragmentManager fragmentManager, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        verticalFeeUtility.showChargesInfoDetailBottomSheet(fragmentManager, z10, str, str2);
    }

    public final String getBankOfferLabel(Context context) {
        String bankOfferLabel;
        Intrinsics.checkNotNullParameter(context, "context");
        VerticalFeeDisplayModel verticalFeeDisplayModel = getVerticalFeeDisplayModel();
        if (verticalFeeDisplayModel != null && (bankOfferLabel = verticalFeeDisplayModel.getBankOfferLabel()) != null) {
            return bankOfferLabel;
        }
        String string = context.getString(R.string.pg_discount_label);
        Intrinsics.checkNotNullExpressionValue(string, lOwuPvixBgDWa.QttuRIBfk);
        return string;
    }

    public final String getConvenienceFeeLabel(Context context, String payMode) {
        String convenienceFeeLabel;
        UPISubPayModeConvFee upiSubPayModeConvFee;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SDKUtility.isOnusAndPcfDisabledAndAddMoneyEnabled()) {
            String string = context.getString(R.string.pg_convenience_fee_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        VerticalFeeDisplayModel verticalFeeDisplayModel = getVerticalFeeDisplayModel();
        if (!((verticalFeeDisplayModel == null || (upiSubPayModeConvFee = verticalFeeDisplayModel.getUpiSubPayModeConvFee()) == null) ? false : Intrinsics.areEqual(upiSubPayModeConvFee.isUpiSubModeFeeEnable(), Boolean.TRUE))) {
            VerticalFeeDisplayModel verticalFeeDisplayModel2 = getVerticalFeeDisplayModel();
            return (verticalFeeDisplayModel2 == null || (convenienceFeeLabel = verticalFeeDisplayModel2.getConvenienceFeeLabel()) == null) ? getConvenienceFeeDefault(context) : convenienceFeeLabel;
        }
        String string2 = context.getString(R.string.pg_convenience_fees);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final void showChargesInfoDetailBottomSheet(Context context, boolean z10, String cf2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cf2, "cf");
        showChargesInfoDetailBottomSheet$default(this, context, z10, cf2, (String) null, 8, (Object) null);
    }

    public final void showChargesInfoDetailBottomSheet(Context context, boolean isConvenienceFeeEnable, String cf2, String pf2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cf2, "cf");
        Intrinsics.checkNotNullParameter(pf2, "pf");
        ChargesInfoDetailBottomSheet companion = ChargesInfoDetailBottomSheet.Companion.getInstance(isConvenienceFeeEnable, cf2, pf2);
        Context activity = ViewKeyboardUtils.getActivity(context);
        if (activity != null) {
            FragmentManager supportFragmentManager = ((AppCompatActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, RMYshdd.DMEsvbnyQozA);
            companion.show(supportFragmentManager, ChargesInfoDetailBottomSheet.TAG);
        }
    }

    public final void showChargesInfoDetailBottomSheet(FragmentManager fragmentManager, boolean isConvenienceFeeEnable, String cf2, String pf2) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(cf2, "cf");
        Intrinsics.checkNotNullParameter(pf2, "pf");
        ChargesInfoDetailBottomSheet.Companion.getInstance(isConvenienceFeeEnable, cf2, pf2).show(fragmentManager, ChargesInfoDetailBottomSheet.TAG);
    }
}
