package M8;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.di.BankPPSViewModelModule;
import com.paytmbank.ppssdk.helper.BankPPSLottieAnimationPlayer;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import com.paytmbank.ppssdk.widget.BankPPSShareView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.view.fragment.SFBaseFragment;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LM8/VxC6IxVA;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "Lcom/paytmbank/ppssdk/libalias/MTPPSSFBaseFragment;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class VxC6IxVA extends SFBaseFragment {
    public static final /* synthetic */ int dNE3s = 0;
    public R0 fdmP9GD;
    public BankPPSPostTransactionUIDataModel gmzPK;
    public NkLCk njNibPNp;
    public SanitizedResponseModel pz7TsV;
    public AEY8zQq vo5p9AUA;
    public final String vskcqLTQ = "";
    public BankPPSPostTxnEventSharedViewModelBankPPS xINpNt2d;
    public BankPPSPostTxnViewModelBankPPS zYD7SXW6;

    public static final void k1LND7E1(final VxC6IxVA vxC6IxVA) {
        AEY8zQq aEY8zQq = vxC6IxVA.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        aEY8zQq.ytgMq.post(new Runnable() { // from class: M8.QtOdFx9
            @Override // java.lang.Runnable
            public final void run() {
                VxC6IxVA.oBgel(this.njNibPNp);
            }
        });
    }

    public static final void lF33E(VxC6IxVA vxC6IxVA, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = vxC6IxVA.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.bottomButtonClicked(bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus());
    }

    public static final void mEx3H(VxC6IxVA vxC6IxVA, View view) {
        Context context = vxC6IxVA.getContext();
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = null;
        if (context != null) {
            R0 r10 = vxC6IxVA.fdmP9GD;
            if (r10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r10 = null;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK;
            r10.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("help_cta_clicked", "eventDescription");
            Ctz0A ctz0AEszJ2B0a = new Ctz0A("help_cta_clicked").eLbhX59K("event_action", "help_cta_clicked").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY(p497q7.SFMiYa.EVENT_HELP, 6);
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = vxC6IxVA.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
        } else {
            bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSPostTxnEventSharedViewModelBankPPS2;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.helpIconClicked(true);
    }

    public static final void ncaY0ovd(VxC6IxVA vxC6IxVA, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = vxC6IxVA.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.bottomButtonClicked(bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus());
    }

    public static final void oBgel(VxC6IxVA vxC6IxVA) {
        AEY8zQq aEY8zQq = vxC6IxVA.vo5p9AUA;
        AEY8zQq aEY8zQq2 = null;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        int measuredHeight = aEY8zQq.xnFvJEz.getMeasuredHeight();
        if (measuredHeight == 0) {
            measuredHeight = vxC6IxVA.getResources().getDisplayMetrics().heightPixels;
        }
        NkLCk nkLCk = vxC6IxVA.njNibPNp;
        if (nkLCk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk = null;
        }
        AEY8zQq aEY8zQq3 = vxC6IxVA.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq3 = null;
        }
        nkLCk.dNE3s = measuredHeight - aEY8zQq3.ytgMq.getMeasuredHeight();
        NkLCk nkLCk2 = vxC6IxVA.njNibPNp;
        if (nkLCk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk2 = null;
        }
        AEY8zQq aEY8zQq4 = vxC6IxVA.vo5p9AUA;
        if (aEY8zQq4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq2 = aEY8zQq4;
        }
        nkLCk2.i2VlO = aEY8zQq2.zYD7SXW6.vo5p9AUA.getMeasuredHeight();
    }

    public static final void tGEOvI2(VxC6IxVA vxC6IxVA, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = vxC6IxVA.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.bottomButtonClicked(bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus());
    }

    public static final void yhZm6(VxC6IxVA vxC6IxVA, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = vxC6IxVA.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.doneIconClicked(true);
    }

    public static final void zECWbFJ(VxC6IxVA vxC6IxVA, View view) {
        Context context = vxC6IxVA.getContext();
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = null;
        if (context != null) {
            R0 r10 = vxC6IxVA.fdmP9GD;
            if (r10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r10 = null;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK;
            r10.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("pps_back_clicked", "eventDescription");
            Ctz0A ctz0AEszJ2B0a = new Ctz0A("pps_back_clicked").eLbhX59K("event_action", "pps_back_clicked").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5);
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = vxC6IxVA.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
        } else {
            bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSPostTxnEventSharedViewModelBankPPS2;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.backIconClicked(true);
    }

    public final void a(String str) {
        R0 r10 = this.fdmP9GD;
        if (r10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
            r10 = null;
        }
        R0.wsnPLH(r10, getContext(), BankMTPpsConstants.BANK_PPS_HAWK_PPS_FLOW_FRAGMENT, str, this.gmzPK);
    }

    public final void b() {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        DztMZac dztMZac = (DztMZac) bankPPSPostTxnEventSharedViewModelBankPPS.getPostTxnUIData().getValue();
        IoNC2g6m ioNC2g6m = dztMZac instanceof IoNC2g6m ? (IoNC2g6m) dztMZac : null;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = ioNC2g6m != null ? ioNC2g6m.eszJ2B0a : null;
        if (bankPPSPostTransactionUIDataModel != null) {
            this.gmzPK = bankPPSPostTransactionUIDataModel;
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            } else {
                bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSPostTxnEventSharedViewModelBankPPS3;
            }
            Object value = bankPPSPostTxnEventSharedViewModelBankPPS2.getPostTxnUIData().getValue();
            bankPPSPostTransactionUIDataModel.toString();
            Objects.toString(value);
        } else {
            a("fun-- getPostTxnUIData()-BankPPSPostTxnFragmentV2 #### else BankPPSPostTxnUIDataState is EmptyStateBankPPS received Null ");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.gmzPK;
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            } else {
                bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSPostTxnEventSharedViewModelBankPPS4;
            }
            Object value2 = bankPPSPostTxnEventSharedViewModelBankPPS2.getPostTxnUIData().getValue();
            Objects.toString(bankPPSPostTransactionUIDataModel2);
            Objects.toString(value2);
        }
        a("fun-- getPostTxnUIData()-BankPPSPostTxnFragmentV2 #### Data = " + this.gmzPK);
    }

    public final void c() {
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        AEY8zQq aEY8zQq2 = null;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        aEY8zQq.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: M8.VvllXs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VxC6IxVA.mEx3H(this.njNibPNp, view);
            }
        });
        AEY8zQq aEY8zQq3 = this.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq3 = null;
        }
        aEY8zQq3.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: M8.W4ATocO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VxC6IxVA.zECWbFJ(this.njNibPNp, view);
            }
        });
        AEY8zQq aEY8zQq4 = this.vo5p9AUA;
        if (aEY8zQq4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq2 = aEY8zQq4;
        }
        aEY8zQq2.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: M8.OSWQdga
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VxC6IxVA.yhZm6(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final boolean canHandleRender() {
        return true;
    }

    public final void d() {
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.gmzPK;
        AEY8zQq aEY8zQq = null;
        if (bankPPSPostTransactionUIDataModel == null || (bottomLogos2 = bankPPSPostTransactionUIDataModel.getBottomLogos()) == null || !bottomLogos2.contains("PCI")) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq2 = this.vo5p9AUA;
            if (aEY8zQq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq2 = null;
            }
            ImageView ivPciDssLogoPostTxn = aEY8zQq2.zYD7SXW6.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(ivPciDssLogoPostTxn, "ivPciDssLogoPostTxn");
            bankPpsExtensions.gone(ivPciDssLogoPostTxn);
        } else {
            BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq3 = this.vo5p9AUA;
            if (aEY8zQq3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq3 = null;
            }
            ImageView ivPciDssLogoPostTxn2 = aEY8zQq3.zYD7SXW6.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(ivPciDssLogoPostTxn2, "ivPciDssLogoPostTxn");
            bankPpsExtensions2.gone(ivPciDssLogoPostTxn2);
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.gmzPK;
        if (bankPPSPostTransactionUIDataModel2 == null || (bottomLogos = bankPPSPostTransactionUIDataModel2.getBottomLogos()) == null || !bottomLogos.contains("ISO")) {
            BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq4 = this.vo5p9AUA;
            if (aEY8zQq4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aEY8zQq = aEY8zQq4;
            }
            ImageView ivIsoLogoPostTxn = aEY8zQq.zYD7SXW6.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivIsoLogoPostTxn, "ivIsoLogoPostTxn");
            bankPpsExtensions3.gone(ivIsoLogoPostTxn);
            return;
        }
        BankPpsExtensions bankPpsExtensions4 = BankPpsExtensions.INSTANCE;
        AEY8zQq aEY8zQq5 = this.vo5p9AUA;
        if (aEY8zQq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq = aEY8zQq5;
        }
        ImageView ivIsoLogoPostTxn2 = aEY8zQq.zYD7SXW6.gmzPK;
        Intrinsics.checkNotNullExpressionValue(ivIsoLogoPostTxn2, "ivIsoLogoPostTxn");
        bankPpsExtensions4.show(ivIsoLogoPostTxn2);
    }

    public final void dxmdhl6(final BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        AEY8zQq aEY8zQq = null;
        if (bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() == BankPPSTxnStatus.SUCCESS) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq2 = this.vo5p9AUA;
            if (aEY8zQq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq2 = null;
            }
            FrameLayout btnBottomParent = aEY8zQq2.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(btnBottomParent, "btnBottomParent");
            bankPpsExtensions.show(btnBottomParent);
            AEY8zQq aEY8zQq3 = this.vo5p9AUA;
            if (aEY8zQq3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq3 = null;
            }
            aEY8zQq3.fdmP9GD.setText("Go To Wallet Homepage");
            AEY8zQq aEY8zQq4 = this.vo5p9AUA;
            if (aEY8zQq4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aEY8zQq = aEY8zQq4;
            }
            aEY8zQq.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: M8.H6jfjr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VxC6IxVA.lF33E(this.njNibPNp, bankPPSPostTransactionUIDataModel, view);
                }
            });
            return;
        }
        if (bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() == BankPPSTxnStatus.FAILURE) {
            BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq5 = this.vo5p9AUA;
            if (aEY8zQq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq5 = null;
            }
            FrameLayout btnBottomParent2 = aEY8zQq5.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(btnBottomParent2, "btnBottomParent");
            bankPpsExtensions2.show(btnBottomParent2);
            AEY8zQq aEY8zQq6 = this.vo5p9AUA;
            if (aEY8zQq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq6 = null;
            }
            aEY8zQq6.fdmP9GD.setText(p497q7.SFMiYa.RETRY);
            AEY8zQq aEY8zQq7 = this.vo5p9AUA;
            if (aEY8zQq7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aEY8zQq = aEY8zQq7;
            }
            aEY8zQq.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: M8.GOEop
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VxC6IxVA.tGEOvI2(this.njNibPNp, bankPPSPostTransactionUIDataModel, view);
                }
            });
            return;
        }
        if (bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() != BankPPSTxnStatus.PENDING) {
            BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq8 = this.vo5p9AUA;
            if (aEY8zQq8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aEY8zQq = aEY8zQq8;
            }
            FrameLayout btnBottomParent3 = aEY8zQq.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(btnBottomParent3, "btnBottomParent");
            bankPpsExtensions3.gone(btnBottomParent3);
            return;
        }
        BankPpsExtensions bankPpsExtensions4 = BankPpsExtensions.INSTANCE;
        AEY8zQq aEY8zQq9 = this.vo5p9AUA;
        if (aEY8zQq9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq9 = null;
        }
        FrameLayout btnBottomParent4 = aEY8zQq9.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(btnBottomParent4, "btnBottomParent");
        bankPpsExtensions4.show(btnBottomParent4);
        AEY8zQq aEY8zQq10 = this.vo5p9AUA;
        if (aEY8zQq10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq10 = null;
        }
        aEY8zQq10.fdmP9GD.setText("Go To Wallet Homepage");
        AEY8zQq aEY8zQq11 = this.vo5p9AUA;
        if (aEY8zQq11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq = aEY8zQq11;
        }
        aEY8zQq.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: M8.BlLMP4ep
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VxC6IxVA.ncaY0ovd(this.njNibPNp, bankPPSPostTransactionUIDataModel, view);
            }
        });
    }

    public final void e() {
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = this.zYD7SXW6;
        AEY8zQq aEY8zQq = null;
        if (bankPPSPostTxnViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bankPPSPostTxnViewModelBankPPS = null;
        }
        NkLCk nkLCk = new NkLCk(bankPPSPostTxnViewModelBankPPS.getBaseVCCustomViewListV2(this.gmzPK));
        this.njNibPNp = nkLCk;
        nkLCk.vskcqLTQ = this.gmzPK;
        BankPPSPostTxnEventSharedViewModelBankPPS sharedViewModel = this.xINpNt2d;
        if (sharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            sharedViewModel = null;
        }
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        nkLCk.zYD7SXW6 = sharedViewModel;
        NkLCk nkLCk2 = this.njNibPNp;
        if (nkLCk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk2 = null;
        }
        R0 analyticsViewModel = this.fdmP9GD;
        if (analyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
            analyticsViewModel = null;
        }
        nkLCk2.getClass();
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        nkLCk2.xINpNt2d = analyticsViewModel;
        AEY8zQq aEY8zQq2 = this.vo5p9AUA;
        if (aEY8zQq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq2 = null;
        }
        FrameLayout frameLayout = aEY8zQq2.xnFvJEz;
        if (frameLayout != null) {
            frameLayout.post(new Runnable() { // from class: M8.HdNpBP
                @Override // java.lang.Runnable
                public final void run() {
                    VxC6IxVA.k1LND7E1(this.njNibPNp);
                }
            });
        }
        Resources resources = getResources();
        Integer numValueOf = resources != null ? Integer.valueOf((int) resources.getDimension(KPH7ZX6.bank_pps_dimen_100dp)) : null;
        Resources resources2 = getResources();
        Integer numValueOf2 = resources2 != null ? Integer.valueOf((int) resources2.getDimension(KPH7ZX6.dimen_16dp)) : null;
        Resources resources3 = getResources();
        Integer numValueOf3 = resources3 != null ? Integer.valueOf((int) resources3.getDimension(KPH7ZX6.dimen_8dp)) : null;
        if (numValueOf2 != null && numValueOf3 != null && numValueOf != null) {
            NkLCk nkLCk3 = this.njNibPNp;
            if (nkLCk3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                nkLCk3 = null;
            }
            int iIntValue = numValueOf2.intValue();
            int iIntValue2 = numValueOf2.intValue();
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf.intValue();
            nkLCk3.xnFvJEz = iIntValue;
            nkLCk3.bBHqyf = iIntValue2;
            nkLCk3.zigsCJW = iIntValue3;
            nkLCk3.ca3iT = iIntValue4;
        }
        AEY8zQq aEY8zQq3 = this.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq3 = null;
        }
        RecyclerView recyclerView = aEY8zQq3.gmzPK;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setItemAnimator(null);
        NkLCk nkLCk4 = this.njNibPNp;
        if (nkLCk4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk4 = null;
        }
        recyclerView.setAdapter(nkLCk4);
        AEY8zQq aEY8zQq4 = this.vo5p9AUA;
        if (aEY8zQq4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq = aEY8zQq4;
        }
        aEY8zQq.gmzPK.addOnScrollListener(new RwTuuqnz(this));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    public final void f() {
        List<net.one97.storefront.modal.sfcommon.View> views;
        List<net.one97.storefront.modal.sfcommon.View> rvWidgets;
        String customType;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        List<net.one97.storefront.modal.sfcommon.View> rvWidgets2;
        SanitizedResponseModel sanitizedResponseModel = this.pz7TsV;
        if (sanitizedResponseModel != null && (rvWidgets2 = sanitizedResponseModel.getRvWidgets()) != null) {
            rvWidgets2.size();
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        NkLCk nkLCk = null;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.updateBottomLogoVisibility(false);
        NkLCk nkLCk2 = this.njNibPNp;
        if (nkLCk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk2 = null;
        }
        nkLCk2.vskcqLTQ = this.gmzPK;
        NkLCk nkLCk3 = this.njNibPNp;
        if (nkLCk3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk3 = null;
        }
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = this.zYD7SXW6;
        if (bankPPSPostTxnViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bankPPSPostTxnViewModelBankPPS = null;
        }
        ArrayList<net.one97.storefront.modal.sfcommon.View> views2 = bankPPSPostTxnViewModelBankPPS.getBaseVCCustomViewListV2(this.gmzPK);
        nkLCk3.getClass();
        Intrinsics.checkNotNullParameter(views2, "views");
        nkLCk3.njNibPNp.clear();
        nkLCk3.njNibPNp.addAll(views2);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.gmzPK;
        boolean z10 = (bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus() : null) == BankPPSTxnStatus.PROCESSING && BankPPSMtPPSGTMHelper.INSTANCE.isProcessingBottomThemeEnabled() && ((bankPPSPostTransactionUIDataModel = this.gmzPK) == null || !bankPPSPostTransactionUIDataModel.isFdProcessing());
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.gmzPK;
        if ((bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getSfUrl() : null) == null || z10) {
            return;
        }
        SanitizedResponseModel sanitizedResponseModel2 = this.pz7TsV;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.gmzPK;
        if (bankPPSPostTransactionUIDataModel4 != null ? Intrinsics.areEqual(bankPPSPostTransactionUIDataModel4.getShowReferral(), Boolean.TRUE) : false) {
            if (sanitizedResponseModel2 != null) {
                rvWidgets = sanitizedResponseModel2.getRvWidgets();
            } else {
                rvWidgets = null;
            }
        } else if (sanitizedResponseModel2 == null || (views = sanitizedResponseModel2.getRvWidgets()) == null) {
            rvWidgets = null;
        } else {
            Intrinsics.checkNotNullParameter(views, "views");
            List mutableList = CollectionsKt.toMutableList((Collection) views);
            ArrayList arrayList = new ArrayList();
            for (Object obj : mutableList) {
                Properties properties = ((net.one97.storefront.modal.sfcommon.View) obj).getProperties();
                if (!((properties == null || (customType = properties.getCustomType()) == null || !StringsKt.equals(customType, "referral", true)) ? false : true)) {
                    arrayList.add(obj);
                }
            }
            rvWidgets = arrayList;
        }
        if (getActivity() != null) {
            LinkedHashMap<Integer, IWidgetProvider> sfWidgets = sanitizedResponseModel2 != null ? sanitizedResponseModel2.getSfWidgets() : null;
            AEY8zQq aEY8zQq = this.vo5p9AUA;
            if (aEY8zQq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq = null;
            }
            FrameLayout llSfFloatingNavBottomLayout = aEY8zQq.i2VlO;
            Intrinsics.checkNotNullExpressionValue(llSfFloatingNavBottomLayout, "llSfFloatingNavBottomLayout");
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            StoreFrontGAHandler gaListener = sanitizedResponseModel2 != null ? sanitizedResponseModel2.getGaListener() : null;
            if (sfWidgets != null && !sfWidgets.isEmpty() && gaListener != null) {
                IWidgetProvider iWidgetProvider = sfWidgets.get(104);
                SFWidget widget = iWidgetProvider != null ? iWidgetProvider.getWidget(fragmentActivityRequireActivity, gaListener) : null;
                Intrinsics.checkNotNull(llSfFloatingNavBottomLayout, "null cannot be cast to non-null type android.widget.FrameLayout");
                llSfFloatingNavBottomLayout.removeAllViews();
                if (widget instanceof IStaticWidget) {
                    llSfFloatingNavBottomLayout.addView(((IStaticWidget) widget).getView());
                }
            }
        }
        if (rvWidgets != null) {
            NkLCk nkLCk4 = this.njNibPNp;
            if (nkLCk4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            } else {
                nkLCk = nkLCk4;
            }
            nkLCk.eTQUrp(rvWidgets);
        }
    }

    public final void g() {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.getHasUpdateUiMethodCalledFromEndAnim();
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        BankPPSLottieAnimationPlayer lottieView = aEY8zQq.ca3iT;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        bankPpsExtensions.gone(lottieView);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS3 = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS3.updateShowTickAnimation(true);
        AEY8zQq aEY8zQq2 = this.vo5p9AUA;
        if (aEY8zQq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq2 = null;
        }
        View lottieBg = aEY8zQq2.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(lottieBg, "lottieBg");
        bankPpsExtensions.gone(lottieBg);
        AEY8zQq aEY8zQq3 = this.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq3 = null;
        }
        ConstraintLayout parentContainer = aEY8zQq3.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(parentContainer, "parentContainer");
        bankPpsExtensions.show(parentContainer);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS4 = null;
        }
        if (!bankPPSPostTxnEventSharedViewModelBankPPS4.getHasUpdateUiMethodCalledFromEndAnim()) {
            f();
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS5 = this.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            } else {
                bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSPostTxnEventSharedViewModelBankPPS5;
            }
            bankPPSPostTxnEventSharedViewModelBankPPS2.updateHasUpdateUiMethodCalledFromEndAnim(true);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i10 = PxxW8Q1.bank_pps_white;
            p497q7.Lx1jI.uahdTd(activity, fc6oya3h.RFQ3AA8.eLbhX59K(activity, i10));
            activity.getWindow().setNavigationBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity, i10));
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final Function0 getAdObstructions() {
        final ArrayList arrayList = new ArrayList();
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        arrayList.add(aEY8zQq.i2VlO);
        return new Function0() { // from class: M8.HjFhl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VxC6IxVA.fNlKEW8(arrayList);
            }
        };
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final SFDataObserver getDataObserver() {
        return new UqxrpY(this);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final RecyclerView getRecyclerView() {
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        RecyclerView bannerRv = aEY8zQq.gmzPK;
        Intrinsics.checkNotNullExpressionValue(bannerRv, "bannerRv");
        return bannerRv;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final SFRVHybridAdapter getVerticalAdapter() {
        e();
        NkLCk nkLCk = this.njNibPNp;
        if (nkLCk != null) {
            return nkLCk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
        return null;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final boolean isHeaderSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final boolean isLoaderVisible() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x012c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    public final void kizXFy(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        String sfUrl;
        NkLCk nkLCk;
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS;
        Objects.toString(bankPPSPostTransactionUIDataModel);
        this.gmzPK = bankPPSPostTransactionUIDataModel;
        NkLCk nkLCk2 = this.njNibPNp;
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS2 = null;
        if (nkLCk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk2 = null;
        }
        nkLCk2.vskcqLTQ = bankPPSPostTransactionUIDataModel;
        if (bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() != BankPPSTxnStatus.PROCESSING) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS = null;
            }
            bankPPSPostTxnEventSharedViewModelBankPPS.updateBottomLogoVisibility(false);
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq = this.vo5p9AUA;
            if (aEY8zQq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq = null;
            }
            BankPPSLottieAnimationPlayer bottomthemeView = aEY8zQq.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(bottomthemeView, "bottomthemeView");
            bankPpsExtensions.gone(bottomthemeView);
            AEY8zQq aEY8zQq2 = this.vo5p9AUA;
            if (aEY8zQq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq2 = null;
            }
            aEY8zQq2.dNE3s.setGuidelinePercent(1.0f);
        } else {
            BankPPSMtPPSGTMHelper bankPPSMtPPSGTMHelper = BankPPSMtPPSGTMHelper.INSTANCE;
            bankPPSMtPPSGTMHelper.isProcessingBottomThemeEnabled();
            if (!bankPPSMtPPSGTMHelper.isProcessingBottomThemeEnabled() || bankPPSPostTransactionUIDataModel.isFdProcessing()) {
                BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
                AEY8zQq aEY8zQq3 = this.vo5p9AUA;
                if (aEY8zQq3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq3 = null;
                }
                BankPPSLottieAnimationPlayer bottomthemeView2 = aEY8zQq3.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(bottomthemeView2, "bottomthemeView");
                bankPpsExtensions2.gone(bottomthemeView2);
                AEY8zQq aEY8zQq4 = this.vo5p9AUA;
                if (aEY8zQq4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq4 = null;
                }
                aEY8zQq4.dNE3s.setGuidelinePercent(1.0f);
            } else {
                AEY8zQq aEY8zQq5 = this.vo5p9AUA;
                if (aEY8zQq5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq5 = null;
                }
                aEY8zQq5.dNE3s.setGuidelinePercent(0.8f);
                BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
                AEY8zQq aEY8zQq6 = this.vo5p9AUA;
                if (aEY8zQq6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq6 = null;
                }
                BankPPSLottieAnimationPlayer bottomthemeView3 = aEY8zQq6.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(bottomthemeView3, "bottomthemeView");
                bankPpsExtensions3.show(bottomthemeView3);
                AEY8zQq aEY8zQq7 = this.vo5p9AUA;
                if (aEY8zQq7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq7 = null;
                }
                aEY8zQq7.xINpNt2d.setScaleType(ImageView.ScaleType.FIT_XY);
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.xINpNt2d;
                if (bankPPSPostTxnEventSharedViewModelBankPPS2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                    bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
                }
                bankPPSPostTxnEventSharedViewModelBankPPS2.updateBottomLogoVisibility(false);
            }
        }
        if (bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() != BankPPSTxnStatus.SUCCESS) {
            sfUrl = bankPPSPostTransactionUIDataModel.getSfUrl();
            if (sfUrl != null || StringsKt.isBlank(sfUrl) || bankPPSPostTransactionUIDataModel.isFdProcessing()) {
                nkLCk = this.njNibPNp;
                if (nkLCk == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                    nkLCk = null;
                }
                bankPPSPostTxnViewModelBankPPS = this.zYD7SXW6;
                if (bankPPSPostTxnViewModelBankPPS == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bankPPSPostTxnViewModelBankPPS2 = bankPPSPostTxnViewModelBankPPS;
                }
                nkLCk.mK94T(bankPPSPostTxnViewModelBankPPS2.getBaseVCCustomViewListV2(bankPPSPostTransactionUIDataModel));
            } else {
                NkLCk nkLCk3 = this.njNibPNp;
                if (nkLCk3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                    nkLCk3 = null;
                }
                BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS3 = this.zYD7SXW6;
                if (bankPPSPostTxnViewModelBankPPS3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bankPPSPostTxnViewModelBankPPS2 = bankPPSPostTxnViewModelBankPPS3;
                }
                nkLCk3.mK94T(bankPPSPostTxnViewModelBankPPS2.getBaseVCCustomViewListV2(bankPPSPostTransactionUIDataModel));
            }
        } else {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS3 = null;
            }
            if (bankPPSPostTxnEventSharedViewModelBankPPS3.getHasFullSuccessAnimPlayed()) {
                sfUrl = bankPPSPostTransactionUIDataModel.getSfUrl();
                if (sfUrl != null) {
                    nkLCk = this.njNibPNp;
                    if (nkLCk == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                        nkLCk = null;
                    }
                    bankPPSPostTxnViewModelBankPPS = this.zYD7SXW6;
                    if (bankPPSPostTxnViewModelBankPPS == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        bankPPSPostTxnViewModelBankPPS2 = bankPPSPostTxnViewModelBankPPS;
                    }
                    nkLCk.mK94T(bankPPSPostTxnViewModelBankPPS2.getBaseVCCustomViewListV2(bankPPSPostTransactionUIDataModel));
                } else {
                    nkLCk = this.njNibPNp;
                    if (nkLCk == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                        nkLCk = null;
                    }
                    bankPPSPostTxnViewModelBankPPS = this.zYD7SXW6;
                    if (bankPPSPostTxnViewModelBankPPS == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        bankPPSPostTxnViewModelBankPPS2 = bankPPSPostTxnViewModelBankPPS;
                    }
                    nkLCk.mK94T(bankPPSPostTxnViewModelBankPPS2.getBaseVCCustomViewListV2(bankPPSPostTransactionUIDataModel));
                }
            } else if (bankPPSPostTransactionUIDataModel.getStartFullSuccessAnimationFromMiddle()) {
                NkLCk nkLCk4 = this.njNibPNp;
                if (nkLCk4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                    nkLCk4 = null;
                }
                BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS4 = this.zYD7SXW6;
                if (bankPPSPostTxnViewModelBankPPS4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bankPPSPostTxnViewModelBankPPS2 = bankPPSPostTxnViewModelBankPPS4;
                }
                nkLCk4.mK94T(bankPPSPostTxnViewModelBankPPS2.getBaseVCCustomViewListV2(bankPPSPostTransactionUIDataModel));
            }
        }
        dxmdhl6(bankPPSPostTransactionUIDataModel);
    }

    public final void oXxpXY(BanKPPSBottomLogoType banKPPSBottomLogoType) {
        Context context;
        Intrinsics.checkNotNullParameter(banKPPSBottomLogoType, "banKPPSBottomLogoType");
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        LinearLayout linearLayout = aEY8zQq.zYD7SXW6.vo5p9AUA;
        if (linearLayout == null || (context = linearLayout.getContext()) == null) {
            return;
        }
        AfGFIA.aXYSYCVY(context, BankMTPpsUtils.INSTANCE.getLogoUrlFromBottomLogoType(banKPPSBottomLogoType), new N5eB4Pb(this));
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final boolean onBackPressSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.zYD7SXW6 = (BankPPSPostTxnViewModelBankPPS) new androidx.lifecycle.KpPYc30(activity, BankPPSViewModelModule.INSTANCE.getBankPPSPostTxnViewModelFactory()).eszJ2B0a(BankPPSPostTxnViewModelBankPPS.class);
            this.xINpNt2d = (BankPPSPostTxnEventSharedViewModelBankPPS) new androidx.lifecycle.KpPYc30(activity).eszJ2B0a(BankPPSPostTxnEventSharedViewModelBankPPS.class);
            this.fdmP9GD = (R0) new androidx.lifecycle.KpPYc30(activity).eszJ2B0a(R0.class);
        }
        if (bundle == null) {
            b();
        } else {
            wPmIc(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = getLayoutInflater().inflate(SvaBAkIt.bank_pps_content_post_txn, viewGroup, false);
        int i10 = KeEzd6Yp.backButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
        if (imageView != null) {
            i10 = KeEzd6Yp.bannerRv;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
            if (recyclerView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.bottom_logos))) != null) {
                FL9zl3 fL9zl3EszJ2B0a = FL9zl3.eszJ2B0a(viewEszJ2B0a);
                i10 = KeEzd6Yp.bottomthemeView;
                BankPPSLottieAnimationPlayer bankPPSLottieAnimationPlayer = (BankPPSLottieAnimationPlayer) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                if (bankPPSLottieAnimationPlayer != null) {
                    i10 = KeEzd6Yp.btmSheetBg;
                    if (qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10) != null) {
                        i10 = KeEzd6Yp.btn_bottom;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                        if (textView != null) {
                            i10 = KeEzd6Yp.btn_bottom_parent;
                            FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                            if (frameLayout != null) {
                                i10 = KeEzd6Yp.doneBtn;
                                Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                if (button != null) {
                                    i10 = KeEzd6Yp.guideline;
                                    Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                    if (guideline != null) {
                                        i10 = KeEzd6Yp.ll_sf_floating_nav_bottom_layout;
                                        FrameLayout frameLayout2 = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                        if (frameLayout2 != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.lottieBg))) != null) {
                                            i10 = KeEzd6Yp.lottieView;
                                            BankPPSLottieAnimationPlayer bankPPSLottieAnimationPlayer2 = (BankPPSLottieAnimationPlayer) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                            if (bankPPSLottieAnimationPlayer2 != null) {
                                                i10 = KeEzd6Yp.parentContainer;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                if (constraintLayout != null) {
                                                    FrameLayout frameLayout3 = (FrameLayout) viewInflate;
                                                    i10 = KeEzd6Yp.paytmBankLogoIv;
                                                    ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                    if (imageView2 != null) {
                                                        i10 = KeEzd6Yp.rv_framelayout;
                                                        if (((FrameLayout) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                            i10 = KeEzd6Yp.shareTv;
                                                            if (((TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                i10 = KeEzd6Yp.shareView;
                                                                BankPPSShareView bankPPSShareView = (BankPPSShareView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                if (bankPPSShareView != null) {
                                                                    i10 = KeEzd6Yp.toolbarBarrier;
                                                                    if (((Barrier) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                        i10 = KeEzd6Yp.toolbarPostTxn;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                        if (constraintLayout2 != null) {
                                                                            i10 = KeEzd6Yp.tv_help_p;
                                                                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                            if (textView2 != null) {
                                                                                this.vo5p9AUA = new AEY8zQq(frameLayout3, imageView, recyclerView, fL9zl3EszJ2B0a, bankPPSLottieAnimationPlayer, textView, frameLayout, button, guideline, frameLayout2, viewEszJ2B0a2, bankPPSLottieAnimationPlayer2, constraintLayout, frameLayout3, imageView2, bankPPSShareView, constraintLayout2, textView2);
                                                                                Intrinsics.checkNotNullExpressionValue(frameLayout3, "getRoot(...)");
                                                                                return frameLayout3;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.clearData();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        outState.putBoolean("has_sound_played", bankPPSPostTxnEventSharedViewModelBankPPS.getHasSuccessActionPlayed());
        outState.putParcelable("ui_model_data", this.gmzPK);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.gmzPK;
        BankPPSTxnStatus bankPPSTxnStatus = bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.gmzPK;
        a("fun-- onSaveInstanceState() storing data #### Data = " + bankPPSTxnStatus + " " + (bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getTxnId() : null));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.updateFullSuccessAnimPlayed(true);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.gmzPK;
        if (bankPPSPostTransactionUIDataModel == null || !bankPPSPostTransactionUIDataModel.getShowFullSuccessAnimation()) {
            return;
        }
        g();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        NkLCk nkLCk = this.njNibPNp;
        if (nkLCk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk = null;
        }
        PI2oT3rO pI2oT3rO = nkLCk.fdmP9GD;
        if (pI2oT3rO != null) {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = pI2oT3rO.vo5p9AUA;
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            bankPPSMTPpsPrimaryCardView.setLifeCycleOwner(viewLifecycleOwner);
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new PNhZ1c(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner3), null, null, new HUx1xD(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner4), null, null, new S104V(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner5), null, null, new AWBQ0Hz(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner6), null, null, new WEiZIW(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner7), null, null, new Jgaqro(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner8), null, null, new T7aDR(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner9 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner9), null, null, new Ic4QO(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner10 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner10), null, null, new Vq0zTrP6(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner11 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner11), null, null, new I1KGSb0S(this, null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner12 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner12), null, null, new CuakH3s9(this, null), 3, null);
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        aEY8zQq.ytgMq.setVisibility(0);
        AEY8zQq aEY8zQq2 = this.vo5p9AUA;
        if (aEY8zQq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq2 = null;
        }
        ImageView imageView = aEY8zQq2.cOkM2;
        AEY8zQq aEY8zQq3 = this.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq3 = null;
        }
        imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(aEY8zQq3.cOkM2.getContext(), S9Hj6Bxi.bank_pps_ic_bank_pps__payments_bank_logo_pps));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new ZVXB15(this, null), 3, null);
        c();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        wPmIc(bundle);
    }

    public final void wPmIc(Bundle bundle) {
        if (bundle != null) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS = null;
            }
            bankPPSPostTxnEventSharedViewModelBankPPS.updateSuccessActionPlayed(bundle.getBoolean("has_sound_played", true));
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = (BankPPSPostTransactionUIDataModel) bundle.getParcelable("ui_model_data");
            this.gmzPK = bankPPSPostTransactionUIDataModel;
            if (bankPPSPostTransactionUIDataModel != null) {
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.xINpNt2d;
                if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                } else {
                    bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSPostTxnEventSharedViewModelBankPPS3;
                }
                bankPPSPostTxnEventSharedViewModelBankPPS2.updateUiData(bankPPSPostTransactionUIDataModel);
            }
            a("fun-- getsavedInstanceStateData() #### Data = " + this.gmzPK);
        }
    }

    public final void zQo6G(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        Context context;
        Objects.toString(this.gmzPK);
        a("fun-- handleUiData() #### Data = " + this.gmzPK + " ");
        if (this.gmzPK == null) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
            }
            a("fun-- handleUiData() above Before Observer #### UIData = " + bankPPSPostTransactionUIDataModel + " lastBankPPSTxnStatus = " + bankPPSPostTxnEventSharedViewModelBankPPS2.getLastBankPPSTxnStatus() + " ");
        }
        kizXFy(bankPPSPostTransactionUIDataModel);
        if (bankPPSPostTransactionUIDataModel.isTerminalState() && (context = getContext()) != null) {
            R0 r10 = this.fdmP9GD;
            if (r10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r10 = null;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.gmzPK;
            r10.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("post_txn_impression", "eventDescription");
            Ctz0A ctz0AELbhX59K = new Ctz0A("post_txn_impression").eLbhX59K("event_action", "post_txn_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk");
            BankMTPpsConstants bankMTPpsConstants = BankMTPpsConstants.INSTANCE;
            Ctz0A ctz0AEszJ2B0a = ctz0AELbhX59K.eszJ2B0a(bankMTPpsConstants.getVerticalName(bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel2)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel2), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel2), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel2), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel2), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel2), 5).aXYSYCVY(PostPaymentConstants.PPS_SOURCE_POSITION, 6).aXYSYCVY(bankMTPpsUtils.getLabel7AsPassed(bankPPSPostTransactionUIDataModel2), 7);
            R0 r11 = this.fdmP9GD;
            if (r11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r11 = null;
            }
            r11.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("Post transaction loads with transaction status", "eventDescription");
            new Ctz0A("Post transaction loads with transaction status").eLbhX59K("event_action", "mt_txn_status").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(bankMTPpsConstants.getVerticalName(bankPPSPostTransactionUIDataModel.getSource())).eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(PostPaymentConstants.PPS_SOURCE_POSITION, 3).aXYSYCVY(bankMTPpsUtils.getLabel4AsPassed(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getLabel5AsPassed(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY(bankMTPpsUtils.getLabel6AsPassed(bankPPSPostTransactionUIDataModel), 6).eLbhX59K("event_label2_search_term", bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel)).eLbhX59K("eventname", bankMTPpsUtils.getPpblOrNonPpbl(bankPPSPostTransactionUIDataModel)).eLbhX59K("event_value", bankPPSPostTransactionUIDataModel.getAmountInInr());
        }
        int i10 = ND6vh.eszJ2B0a[bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus().ordinal()];
        if (i10 == 1) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq = this.vo5p9AUA;
            if (aEY8zQq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq = null;
            }
            TextView tvHelpP = aEY8zQq.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(tvHelpP, "tvHelpP");
            bankPpsExtensions.gone(tvHelpP);
        } else if (i10 == 2 || i10 == 3 || i10 == 4) {
            BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
            AEY8zQq aEY8zQq2 = this.vo5p9AUA;
            if (aEY8zQq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq2 = null;
            }
            TextView tvHelpP2 = aEY8zQq2.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(tvHelpP2, "tvHelpP");
            bankPpsExtensions2.show(tvHelpP2);
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            BankPPSTxnMeta bankPPSTxnMeta = bankPPSPostTransactionUIDataModel.getBankPPSTxnMeta();
            if ((bankPPSTxnMeta != null ? bankPPSTxnMeta.getBankPPSUITheme() : null) == BankPPSUITheme.MINIMILISTIC) {
                BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
                AEY8zQq aEY8zQq3 = this.vo5p9AUA;
                if (aEY8zQq3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq3 = null;
                }
                TextView tvHelpP3 = aEY8zQq3.lw3QOa;
                Intrinsics.checkNotNullExpressionValue(tvHelpP3, "tvHelpP");
                bankPpsExtensions3.show(tvHelpP3);
            } else {
                BankPpsExtensions bankPpsExtensions4 = BankPpsExtensions.INSTANCE;
                AEY8zQq aEY8zQq4 = this.vo5p9AUA;
                if (aEY8zQq4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aEY8zQq4 = null;
                }
                TextView tvHelpP4 = aEY8zQq4.lw3QOa;
                Intrinsics.checkNotNullExpressionValue(tvHelpP4, "tvHelpP");
                bankPpsExtensions4.show(tvHelpP4);
            }
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS3 = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS3.updateLastTxnStatus(bankPPSPostTransactionUIDataModel);
        BankPPSTxnStatus bankPPSTxnStatus = bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus();
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(r4);
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        } else {
            bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSPostTxnEventSharedViewModelBankPPS4;
        }
        a("fun-- handleUiData() below Observer #### Current BankPPSTxnStatus  = " + bankPPSTxnStatus + " Previous BankPPSTxnStatus= " + bankPPSPostTxnEventSharedViewModelBankPPS.getLastBankPPSTxnStatus() + " ");
        if (this.gmzPK == null) {
            if (!BankPPSMtPPSGTMHelper.INSTANCE.getPPSRedirectionToHomeEnabledForDataIsNull()) {
                a("fun-- handleUiData() below IF RedirectionToHome disabled but data is NULL #### UIiData = " + bankPPSPostTransactionUIDataModel + " Data = " + this.gmzPK + " ");
                return;
            }
            Objects.toString(this.gmzPK);
            a("fun-- handleUiData() below IF RedirectionToHome enabled #### UIiData = " + bankPPSPostTransactionUIDataModel + " Data = " + this.gmzPK + " ");
        }
    }

    public final void a() {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.xINpNt2d;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.getHasUpdateUiMethodCalledFromEndAnim();
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        AEY8zQq aEY8zQq = this.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        BankPPSLottieAnimationPlayer lottieView = aEY8zQq.ca3iT;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        bankPpsExtensions.gone(lottieView);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS3 = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS3.updateShowTickAnimation(true);
        AEY8zQq aEY8zQq2 = this.vo5p9AUA;
        if (aEY8zQq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq2 = null;
        }
        View lottieBg = aEY8zQq2.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(lottieBg, "lottieBg");
        bankPpsExtensions.gone(lottieBg);
        AEY8zQq aEY8zQq3 = this.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq3 = null;
        }
        ConstraintLayout parentContainer = aEY8zQq3.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(parentContainer, "parentContainer");
        bankPpsExtensions.show(parentContainer);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS4 = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS4.updateFullSuccessAnimPlayed(true);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS5 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS5 = null;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS5.updateHasUpdateUiMethodCalledFromEndAnim(true);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS6 = this.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
        } else {
            bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSPostTxnEventSharedViewModelBankPPS6;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS2.updateShowTickAnimation(true);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final void hideLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final void hideNoNetwork() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final void showErrorLayout() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final void showLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public final void showNoNetwork() {
    }

    public static final ArrayList fNlKEW8(ArrayList arrayList) {
        return arrayList;
    }
}
