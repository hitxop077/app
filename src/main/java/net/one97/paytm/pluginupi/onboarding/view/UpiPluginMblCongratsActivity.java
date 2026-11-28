package net.one97.paytm.pluginupi.onboarding.view;

import Hj.NUIvmoc;
import Jk.lHPv.dmEsJK;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.VI3TfJlk;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginSmartTransferReponse;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.YcaGN;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.onboarding.view.UpiPluginMblCongratsActivity;
import net.one97.paytm.pluginupi.onboarding.viewmodel.UpiPluginMblCongratsViewModel;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import p363lp.GU39Hcg;
import p497q7.SFMiYa;
import p569sk.Lx1jI;
import p569sk.U080F;
import p746yj.Qq2TyU2J;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00042\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011j\b\u0012\u0004\u0012\u00020\r`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001d\u0010$\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b'\u0010%J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010\u001bJ\u0019\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J\u0019\u00104\u001a\u00020\u00042\b\u00103\u001a\u0004\u0018\u000102H\u0014¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H\u0014¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010:H\u0014¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0004¢\u0006\u0004\b>\u0010\u0003J\r\u0010?\u001a\u00020\u0004¢\u0006\u0004\b?\u0010\u0003J\u0015\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\r¢\u0006\u0004\bA\u0010\u0010J)\u0010F\u001a\u00020\u00042\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0004H\u0014¢\u0006\u0004\bI\u0010\u0003R\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010]\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010Z\u001a\u0004\b]\u0010^\"\u0004\b_\u0010\u001bR\u0016\u0010a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010ZR\u0016\u0010d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010n\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010WR\u0016\u0010p\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010cR\u0014\u0010r\u001a\u00020B8\u0002X\u0082D¢\u0006\u0006\n\u0004\bq\u0010WR\u0014\u0010t\u001a\u00020B8\u0002X\u0082D¢\u0006\u0006\n\u0004\bs\u0010WR\u0014\u0010v\u001a\u00020B8\u0002X\u0082D¢\u0006\u0006\n\u0004\bu\u0010WR\u0014\u0010x\u001a\u00020B8\u0002X\u0082D¢\u0006\u0006\n\u0004\bw\u0010WR\u0016\u0010z\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010WR\u0016\u0010|\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010W¨\u0006}"}, d2 = {"Lnet/one97/paytm/pluginupi/onboarding/view/UpiPluginMblCongratsActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "utI2b6", "tsE7SX", "vzUOf", "tEbMphw", "initViews", "qOG2riO", "rpQQ1bZ", "c7YX1WU9", "", "action", "qfNLGfG", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "iKLSkMU1", "(Ljava/util/ArrayList;)V", "responseCode", "xDFeab8G", "", "isSmartTransferCB", "d2pAT", "(Z)V", "lMYBjm1Z", "wF4dOnYr", "", "LMj/AXWzg4r;", "jac3rpKK", "()Ljava/util/List;", "x1WJE9FH", "accountList", "fuOP47Cb", "(Ljava/util/List;)V", SFMiYa.EXTRA_INTENT_ITEM_COUNT, "jjhZYMmG", "isChecked", "t6vEnjR", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "v5dmPkk", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "rVVCuD", "nhkrxQ", "dUMDR3", "pJRO5", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "b1ifR025", "jLPNJQ", "gaLabel", "pLwVUFgf", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onDestroy", "Lnet/one97/paytm/pluginupi/onboarding/viewmodel/UpiPluginMblCongratsViewModel;", "njNibPNp", "Lnet/one97/paytm/pluginupi/onboarding/viewmodel/UpiPluginMblCongratsViewModel;", "defaultBankAccountViewModel", "Lmp/MY3jR;", "vo5p9AUA", "Lmp/MY3jR;", "binding", "Lsk/U080F;", "gmzPK", "Lsk/U080F;", "defaultBankAccountAdapter", "zYD7SXW6", "I", "source", "xINpNt2d", "Z", "isUserComingFirstTime", "fdmP9GD", "isSmartTransferCheck", "()Z", "setSmartTransferCheck", "vskcqLTQ", "isAnimationRunning", "pz7TsV", "Ljava/lang/String;", "sourceInDeeplink", "Lik/RFQ3AA8;", "dNE3s", "Lik/RFQ3AA8;", "eventFluxSubscriber", "Llk/MY3jR;", "i2VlO", "Llk/MY3jR;", "mapperData", "zigsCJW", "bankLinkType", "ca3iT", "flowName", "bBHqyf", "REQUEST_CODE_RESET_MPIN", "xnFvJEz", "REQUEST_CODE_REGISTRATION_SET_MPIN", "cOkM2", "REQUEST_CODE_SELECT_BANK_ACCOUNT", "sRtu3PUY", "REQUEST_CODE_ADD_BANK", "ytgMq", "accountListCount", "lw3QOa", "creditCount", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginMblCongratsActivity extends PaytmActivity {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public p265ik.RFQ3AA8 eventFluxSubscriber;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isSmartTransferCheck;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public U080F defaultBankAccountAdapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p358lk.MY3jR mapperData;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public int creditCount;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UpiPluginMblCongratsViewModel defaultBankAccountViewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p394mp.MY3jR binding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isAnimationRunning;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isUserComingFirstTime;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public int accountListCount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int source = -1;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String sourceInDeeplink = "NA";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int bankLinkType = NUIvmoc.AAnYcst.MULTI_BANK.getVal();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final int REQUEST_CODE_RESET_MPIN = 10;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final int REQUEST_CODE_REGISTRATION_SET_MPIN = 13;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final int REQUEST_CODE_SELECT_BANK_ACCOUNT = 31;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final int REQUEST_CODE_ADD_BANK = 34;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        public AAnYcst() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer numValueOf;
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) obj;
            int iValueOf = 2;
            if (Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), "CREDIT")) {
                numValueOf = 2;
            } else {
                UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
                if (upiPluginMblCongratsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    upiPluginMblCongratsViewModel = null;
                }
                UpiSinglePspBankAccount primaryBank = upiPluginMblCongratsViewModel.getPrimaryBank();
                numValueOf = Integer.valueOf(!Intrinsics.areEqual(primaryBank != null ? primaryBank.getDerivedAccRefId() : null, upiSinglePspBankAccount.getDerivedAccRefId()) ? 1 : 0);
            }
            UpiSinglePspBankAccount upiSinglePspBankAccount2 = (UpiSinglePspBankAccount) obj2;
            if (!Intrinsics.areEqual(upiSinglePspBankAccount2.getAccountType(), "CREDIT")) {
                UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
                if (upiPluginMblCongratsViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    upiPluginMblCongratsViewModel2 = null;
                }
                UpiSinglePspBankAccount primaryBank2 = upiPluginMblCongratsViewModel2.getPrimaryBank();
                iValueOf = Integer.valueOf(!Intrinsics.areEqual(primaryBank2 != null ? primaryBank2.getDerivedAccRefId() : null, upiSinglePspBankAccount2.getDerivedAccRefId()) ? 1 : 0);
            }
            return ComparisonsKt.compareValues(numValueOf, iValueOf);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.values().length];
            try {
                iArr[VI3TfJlk.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VI3TfJlk.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VI3TfJlk.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Lx1jI {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Zj.RFQ3AA8 {
            public final /* synthetic */ UpiPluginMblCongratsActivity eszJ2B0a;

            public MY3jR(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity) {
                this.eszJ2B0a = upiPluginMblCongratsActivity;
            }

            @Override // Zj.RFQ3AA8
            public void onError(String debError) {
                Intrinsics.checkNotNullParameter(debError, "debError");
            }

            @Override // Zj.RFQ3AA8
            public void onSuccess(boolean z10) {
                if (z10) {
                    this.eszJ2B0a.rVVCuD();
                }
            }
        }

        public N1vNRFSd() {
        }

        @Override // p569sk.Lx1jI
        public void aXYSYCVY() {
            UpiPluginMblCongratsActivity.this.nhkrxQ();
            UpiPluginMblCongratsActivity.this.pLwVUFgf("add_bank_account_clicked");
        }

        @Override // p569sk.Lx1jI
        public void eLbhX59K(UpiSinglePspBankAccount upiPluginBankAccount, int i10) {
            Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel = null;
            }
            if (upiPluginMblCongratsViewModel.vZ7b2()) {
                return;
            }
            if (Intrinsics.areEqual(upiPluginBankAccount.isPrimary(), Boolean.TRUE)) {
                Toast.makeText(UpiPluginMblCongratsActivity.this, GU39Hcg.upi_plugin_primary_bank_delete_restriction, 1).show();
                return;
            }
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel3 = null;
            }
            List listT6NhO2 = upiPluginMblCongratsViewModel3.t6NhO2(upiPluginBankAccount.getDerivedAccRefId());
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            } else {
                upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel4;
            }
            upiPluginMblCongratsViewModel2.p5ixf7A(listT6NhO2, i10);
            UpiPluginMblCongratsActivity.this.pLwVUFgf("delete_clicked");
        }

        @Override // p569sk.Lx1jI
        public void eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IMpOqqn.rjljd6i(context, UpiPluginMblCongratsActivity.this.getResources().getString(GU39Hcg.no_connection), UpiPluginMblCongratsActivity.this.getResources().getString(GU39Hcg.no_internet));
        }

        @Override // p569sk.Lx1jI
        public void ivfTYNl(UpiSinglePspBankAccount upiPluginBankAccount, int i10) {
            String pspName;
            Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel = null;
            }
            upiPluginMblCongratsViewModel.lJEvO(upiPluginBankAccount);
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            } else {
                upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel3;
            }
            if (upiPluginMblCongratsViewModel2.lRish(UpiPluginMblCongratsActivity.this.flowName, UpiPluginMblCongratsActivity.this.sourceInDeeplink)) {
                UpiPluginMblCongratsActivity.this.rVVCuD();
            } else {
                UpiPluginMblCongratsActivity upiPluginMblCongratsActivity = UpiPluginMblCongratsActivity.this;
                MY3jR mY3jR = new MY3jR(upiPluginMblCongratsActivity);
                String str = UpiPluginMblCongratsActivity.this.flowName;
                String str2 = UpiPluginMblCongratsActivity.this.sourceInDeeplink;
                UpiBankPspDetail pspLinkedAccount = upiPluginBankAccount.getPspLinkedAccount();
                if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                    pspName = "";
                }
                Zj.LNd998w.zDWsfFRp(upiPluginMblCongratsActivity, mY3jR, false, false, str, str2, "", "", pspName, null, null, 1536, null);
            }
            UpiPluginMblCongratsActivity.this.pLwVUFgf("set_pin_clicked");
        }

        @Override // p569sk.Lx1jI
        public void osx7Pl0E(UpiSinglePspBankAccount upiPluginBankAccount, int i10, int i11) {
            Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel = null;
            }
            if (upiPluginMblCongratsViewModel.vZ7b2()) {
                return;
            }
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel3 = null;
            }
            upiPluginMblCongratsViewModel3.cS1hSU();
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel4 = null;
            }
            upiPluginMblCongratsViewModel4.lJEvO(upiPluginBankAccount);
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel5 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel5 = null;
            }
            List listT6NhO2 = upiPluginMblCongratsViewModel5.t6NhO2(upiPluginBankAccount.getDerivedAccRefId());
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel6 = UpiPluginMblCongratsActivity.this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            } else {
                upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel6;
            }
            upiPluginMblCongratsViewModel2.i8UtiT(listT6NhO2, i10, i11);
        }

        @Override // p569sk.Lx1jI
        public void zDWsfFRp(boolean z10) {
            UpiPluginMblCongratsActivity.this.t6vEnjR(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Zj.RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                UpiPluginMblCongratsActivity.this.rVVCuD();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    public static final Unit e6J7pX(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, YcaGN ycaGN) {
        int i10 = MY3jR.eszJ2B0a[ycaGN.eLbhX59K().ordinal()];
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = null;
        U080F u080f = null;
        if (i10 == 1) {
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel2 != null) {
                if (upiPluginMblCongratsViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                } else {
                    upiPluginMblCongratsViewModel = upiPluginMblCongratsViewModel2;
                }
                upiPluginMblCongratsViewModel.fxjjp3L();
            }
        } else if (i10 == 2) {
            upiPluginMblCongratsActivity.jLPNJQ();
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel3 != null) {
                if (upiPluginMblCongratsViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    upiPluginMblCongratsViewModel3 = null;
                }
                upiPluginMblCongratsViewModel3.dQccS3();
            }
            U080F u080f2 = upiPluginMblCongratsActivity.defaultBankAccountAdapter;
            if (u080f2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountAdapter");
            } else {
                u080f = u080f2;
            }
            u080f.notifyDataSetChanged();
            if (ycaGN.aXYSYCVY() != null) {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY();
                Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY);
                if (n1vNRFSdAXYSYCVY.getmErrorCode() != null) {
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = ycaGN.aXYSYCVY();
                    Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY2);
                    if (Gyx10a.ydGaB1bU(n1vNRFSdAXYSYCVY2.getmErrorCode())) {
                        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                        if (rfq3aa8Osx7Pl0E != null) {
                            rfq3aa8Osx7Pl0E.mK94T(upiPluginMblCongratsActivity, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "", null, "");
                        }
                    } else {
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY3 = ycaGN.aXYSYCVY();
                        Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY3);
                        if (SFMiYa.NETWORK_ERROR_CODE.equals(n1vNRFSdAXYSYCVY3.getmErrorCode())) {
                            IMpOqqn.rjljd6i(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getResources().getString(GU39Hcg.no_connection), upiPluginMblCongratsActivity.getResources().getString(GU39Hcg.no_internet));
                        } else {
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY4 = ycaGN.aXYSYCVY();
                            Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY4);
                            if (TextUtils.isEmpty(n1vNRFSdAXYSYCVY4.getAlertMessage())) {
                                Toast.makeText(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getString(GU39Hcg.upi_default_bank_account_change_failed), 1).show();
                            } else {
                                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY5 = ycaGN.aXYSYCVY();
                                Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY5);
                                Toast.makeText(upiPluginMblCongratsActivity, n1vNRFSdAXYSYCVY5.getAlertMessage(), 1).show();
                            }
                        }
                    }
                } else {
                    Toast.makeText(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getString(GU39Hcg.upi_default_bank_account_change_failed), 1).show();
                }
            } else {
                Toast.makeText(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getString(GU39Hcg.upi_default_bank_account_change_failed), 1).show();
            }
        } else if (i10 == 3) {
            upiPluginMblCongratsActivity.b1ifR025();
        }
        return Unit.INSTANCE;
    }

    public static final void fUgw8K(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, YcaGN ycaGN) {
        int i10 = MY3jR.eszJ2B0a[ycaGN.eLbhX59K().ordinal()];
        if (i10 == 1) {
            Object objEszJ2B0a = ycaGN.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            UpiPluginSmartTransferReponse upiPluginSmartTransferReponse = (UpiPluginSmartTransferReponse) ((Pair) objEszJ2B0a).getFirst();
            if (StringsKt.equals(upiPluginSmartTransferReponse != null ? upiPluginSmartTransferReponse.getStatus() : null, "SUCCESS", true)) {
                upiPluginMblCongratsActivity.d2pAT(StringsKt.equals(upiPluginSmartTransferReponse != null ? upiPluginSmartTransferReponse.getAction() : null, "ENABLE", true));
                return;
            }
            if (StringsKt.equals(upiPluginSmartTransferReponse != null ? upiPluginSmartTransferReponse.getStatus() : null, "FAILURE", true)) {
                upiPluginMblCongratsActivity.d2pAT(!StringsKt.equals(upiPluginSmartTransferReponse != null ? upiPluginSmartTransferReponse.getAction() : null, "ENABLE", true));
                Toast.makeText(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getString(GU39Hcg.error_msg), 0).show();
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY();
        Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY);
        if (StringsKt.equals(n1vNRFSdAXYSYCVY.getValue(), "ENABLE", true)) {
            upiPluginMblCongratsActivity.d2pAT(false);
        } else {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = ycaGN.aXYSYCVY();
            Intrinsics.checkNotNull(n1vNRFSdAXYSYCVY2);
            if (StringsKt.equals(n1vNRFSdAXYSYCVY2.getValue(), "DISABLE", true)) {
                upiPluginMblCongratsActivity.d2pAT(true);
            }
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY3 = ycaGN.aXYSYCVY();
        if (TextUtils.isEmpty(n1vNRFSdAXYSYCVY3 != null ? n1vNRFSdAXYSYCVY3.getAlertMessage() : null)) {
            Toast.makeText(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getString(GU39Hcg.error_msg), 0).show();
        } else {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY4 = ycaGN.aXYSYCVY();
            Toast.makeText(upiPluginMblCongratsActivity, n1vNRFSdAXYSYCVY4 != null ? n1vNRFSdAXYSYCVY4.getAlertMessage() : null, 0).show();
        }
    }

    public static final void gWHlGdCk(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, View view) {
        upiPluginMblCongratsActivity.pLwVUFgf("set_pin_later_clicked");
        upiPluginMblCongratsActivity.pJRO5();
    }

    private final void initViews() {
        Gyx10a.eszJ2B0a.pXVfQS(R.color.white, this);
        p394mp.MY3jR mY3jRELbhX59K = p394mp.MY3jR.eLbhX59K(getLayoutInflater());
        this.binding = mY3jRELbhX59K;
        p394mp.MY3jR mY3jR = null;
        if (mY3jRELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jRELbhX59K = null;
        }
        setContentView(mY3jRELbhX59K.getRoot());
        p394mp.MY3jR mY3jR2 = this.binding;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR2 = null;
        }
        mY3jR2.zYD7SXW6.setVisibility(8);
        p394mp.MY3jR mY3jR3 = this.binding;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR3 = null;
        }
        mY3jR3.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: xk.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiPluginMblCongratsActivity.rNBr2J6(this.njNibPNp, view);
            }
        });
        p394mp.MY3jR mY3jR4 = this.binding;
        if (mY3jR4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            mY3jR = mY3jR4;
        }
        mY3jR.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: xk.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiPluginMblCongratsActivity.gWHlGdCk(this.njNibPNp, view);
            }
        });
        this.isUserComingFirstTime = true;
        Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "screen_open", "", "", "", "/congratulations_default_screen", "TPAP_UPI");
        qOG2riO();
    }

    public static final void j22Ow9vN(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, YcaGN ycaGN) {
        int i10 = MY3jR.eszJ2B0a[ycaGN.eLbhX59K().ordinal()];
        if (i10 == 1) {
            upiPluginMblCongratsActivity.jLPNJQ();
            upiPluginMblCongratsActivity.lMYBjm1Z();
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            upiPluginMblCongratsActivity.b1ifR025();
            return;
        }
        upiPluginMblCongratsActivity.b1ifR025();
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY();
        if (n1vNRFSdAXYSYCVY == null || !("401".equals(n1vNRFSdAXYSYCVY.getMessage()) || "401".equals(n1vNRFSdAXYSYCVY.getmErrorCode()) || "410".equals(n1vNRFSdAXYSYCVY.getmErrorCode()))) {
            Toast.makeText(upiPluginMblCongratsActivity, GU39Hcg.upi_some_went_wrong, 1).show();
            return;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.mK94T(upiPluginMblCongratsActivity, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), UpiPluginMblCongratsActivity.class.getName(), null, "");
        }
    }

    private final void pJRO5() {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "DefaultBankAccount.setResultAndFinish");
        finish();
    }

    private final void rpQQ1bZ() {
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
        if (upiPluginMblCongratsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel = null;
        }
        upiPluginMblCongratsViewModel.getProfile().observe(this, new RNKsLmd() { // from class: xk.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                UpiPluginMblCongratsActivity.j22Ow9vN(this.njNibPNp, (YcaGN) obj);
            }
        });
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel3 = null;
        }
        upiPluginMblCongratsViewModel3.getSetDefaultAccount().observe(this, new LNd998w(new Function1() { // from class: xk.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginMblCongratsActivity.e6J7pX(this.njNibPNp, (YcaGN) obj);
            }
        }));
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel4 = null;
        }
        upiPluginMblCongratsViewModel4.getSmartTransferPreference().observe(this, new RNKsLmd() { // from class: xk.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                UpiPluginMblCongratsActivity.fUgw8K(this.njNibPNp, (YcaGN) obj);
            }
        });
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel5 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
        } else {
            upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel5;
        }
        upiPluginMblCongratsViewModel2.getDeleteBank().observe(this, new RNKsLmd() { // from class: xk.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                UpiPluginMblCongratsActivity.vuQglJb(this.njNibPNp, (YcaGN) obj);
            }
        });
    }

    private final void tEbMphw() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.sourceInDeeplink = upiUtilsKT.htsFy(getIntent(), "extra_screenName", "mbl_congrats_screen");
        String strHtsFy = upiUtilsKT.htsFy(getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "multi_bank_linking");
        this.flowName = strHtsFy;
        O0DWnU.eszJ2B0a("UPI_Deb", "DefaultBankAccountActivity#[screenName= " + this.sourceInDeeplink + ", flowName=" + strHtsFy + " ]");
    }

    private final void tsE7SX() {
        HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(this);
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
        p420nk.MY3jR mY3jRDUI84 = Vj.MY3jR.dUI84(this);
        Intrinsics.checkNotNullExpressionValue(mY3jRDUI84, "provideUpiPluginMapperSeedingRepository(...)");
        p630uk.AAnYcst aAnYcstRjljd6i = Vj.MY3jR.rjljd6i(this, null);
        Intrinsics.checkNotNullExpressionValue(aAnYcstRjljd6i, "provideUpiRegistrationRepository(...)");
        this.defaultBankAccountViewModel = (UpiPluginMblCongratsViewModel) new KpPYc30(this, new p747yk.MY3jR(hicDZWOZ7qYn, mY3jRDUI84, aAnYcstRjljd6i, this)).eszJ2B0a(UpiPluginMblCongratsViewModel.class);
    }

    public static final Unit unpHX(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, YcaGN ycaGN) {
        String status;
        String respCode;
        String status2;
        String respCode2;
        O0DWnU.eszJ2B0a("UPI_MAPPER", "DefaultBankAccount.commonMapper.observe, status: " + ycaGN.eLbhX59K());
        int i10 = MY3jR.eszJ2B0a[ycaGN.eLbhX59K().ordinal()];
        String str = "";
        if (i10 == 1) {
            p358lk.MY3jR mY3jR = (p358lk.MY3jR) ycaGN.eszJ2B0a();
            if (mY3jR != null) {
                String strBsO5Vo = Gyx10a.eszJ2B0a.bsO5Vo(mY3jR.getRespCode());
                p358lk.AAnYcst createCMIdCall = mY3jR.getCreateCMIdCall();
                if (createCMIdCall == null || (status = createCMIdCall.getStatus()) == null) {
                    status = "";
                }
                p358lk.AAnYcst createCMIdCall2 = mY3jR.getCreateCMIdCall();
                if (createCMIdCall2 == null || (respCode = createCMIdCall2.getRespCode()) == null) {
                    respCode = "";
                }
                String str2 = status + ", " + respCode;
                p358lk.AAnYcst createCMIdStatusCall = mY3jR.getCreateCMIdStatusCall();
                if (createCMIdStatusCall == null || (status2 = createCMIdStatusCall.getStatus()) == null) {
                    status2 = "";
                }
                p358lk.AAnYcst createCMIdStatusCall2 = mY3jR.getCreateCMIdStatusCall();
                if (createCMIdStatusCall2 != null && (respCode2 = createCMIdStatusCall2.getRespCode()) != null) {
                    str = respCode2;
                }
                upiPluginMblCongratsActivity.iKLSkMU1(CollectionsKt.arrayListOf("response_received", strBsO5Vo, str2, status2 + ", " + str));
            }
            if (ycaGN.eszJ2B0a() != null) {
                upiPluginMblCongratsActivity.mapperData = (p358lk.MY3jR) ycaGN.eszJ2B0a();
            }
        } else if (i10 == 2) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY();
            if (Intrinsics.areEqual(n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null, "TimeOutError")) {
                upiPluginMblCongratsActivity.iKLSkMU1(CollectionsKt.arrayListOf("create_cmid_api_response-cmid_api_timeout", "", "", ""));
            }
        }
        return Unit.INSTANCE;
    }

    private final void utI2b6() {
        if (this.eventFluxSubscriber == null) {
            p265ik.RFQ3AA8 rfq3aa8EszJ2B0a = p265ik.RFQ3AA8.zYD7SXW6.eszJ2B0a(new p296jk.AAnYcst() { // from class: xk.GU39Hcg
                @Override // p296jk.AAnYcst
                public final void eszJ2B0a(H5MapperUpiEventModel h5MapperUpiEventModel) {
                    UpiPluginMblCongratsActivity.rIHX3(this.eszJ2B0a, h5MapperUpiEventModel);
                }
            });
            this.eventFluxSubscriber = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a != null) {
                rfq3aa8EszJ2B0a.dUI84();
            }
        }
    }

    public static final void vuQglJb(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, YcaGN ycaGN) {
        if (upiPluginMblCongratsActivity.defaultBankAccountAdapter == null) {
            return;
        }
        int i10 = MY3jR.eszJ2B0a[ycaGN.eLbhX59K().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                upiPluginMblCongratsActivity.jLPNJQ();
                upiPluginMblCongratsActivity.v5dmPkk(ycaGN.aXYSYCVY());
                return;
            } else {
                if (i10 != 3) {
                    return;
                }
                upiPluginMblCongratsActivity.b1ifR025();
                return;
            }
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel != null) {
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel = null;
            }
            upiPluginMblCongratsViewModel.fxjjp3L();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
            return;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        ContextWrapper contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.ivfTYNl(newBase) : null;
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final void b1ifR025() {
        if (this.isAnimationRunning) {
            return;
        }
        this.isAnimationRunning = true;
        p394mp.MY3jR mY3jR = this.binding;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR = null;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(mY3jR.vskcqLTQ);
    }

    public final void c7YX1WU9() {
        qfNLGfG("create_cmid_api_triggered");
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
        if (upiPluginMblCongratsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel = null;
        }
        upiPluginMblCongratsViewModel.hk3cm();
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
        } else {
            upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel3;
        }
        upiPluginMblCongratsViewModel2.getCommonMapper().observe(this, new LNd998w(new Function1() { // from class: xk.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginMblCongratsActivity.unpHX(this.njNibPNp, (YcaGN) obj);
            }
        }));
    }

    public final void d2pAT(boolean isSmartTransferCB) {
        this.isSmartTransferCheck = isSmartTransferCB;
        U080F u080f = this.defaultBankAccountAdapter;
        if (u080f != null) {
            if (u080f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountAdapter");
                u080f = null;
            }
            u080f.zPJpxWz(this.isSmartTransferCheck);
        }
    }

    public final void dUMDR3() {
        p358lk.MY3jR mY3jR;
        String respCode;
        O0DWnU.eszJ2B0a("UPI_MAPPER", "[DefaultBankAccount.redirectToMapper] isSeedingEnable -> " + UpiGTMLoader.pv6OM().bBHqyf());
        if (!UpiGTMLoader.pv6OM().bBHqyf() || (mY3jR = this.mapperData) == null) {
            pJRO5();
            return;
        }
        if (mY3jR == null || (respCode = mY3jR.getRespCode()) == null) {
            respCode = "";
        }
        xDFeab8G(respCode);
    }

    public final void fuOP47Cb(List accountList) {
        this.defaultBankAccountAdapter = new U080F(new N1vNRFSd());
        p394mp.MY3jR mY3jR = this.binding;
        U080F u080f = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR = null;
        }
        RecyclerView recyclerView = mY3jR.gmzPK;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        U080F u080f2 = this.defaultBankAccountAdapter;
        if (u080f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountAdapter");
            u080f2 = null;
        }
        recyclerView.setAdapter(u080f2);
        U080F u080f3 = this.defaultBankAccountAdapter;
        if (u080f3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountAdapter");
            u080f3 = null;
        }
        u080f3.rjljd6i(accountList);
        U080F u080f4 = this.defaultBankAccountAdapter;
        if (u080f4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountAdapter");
        } else {
            u080f = u080f4;
        }
        u080f.zPJpxWz(this.isSmartTransferCheck);
    }

    public final void iKLSkMU1(ArrayList labels) {
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(this.sourceInDeeplink, this.bankLinkType == NUIvmoc.AAnYcst.MULTI_BANK.getVal() ? "multi_bank_linking_with_congratulations" : "LAP_with_congratulations");
        arrayListArrayListOf.addAll(labels);
        Qq2TyU2J.eszJ2B0a.osx7Pl0E(this, "mapper_in_bank_linking_flow", "create_cmid_api_response", arrayListArrayListOf, "", "", "TPAP_UPI");
    }

    public final void jLPNJQ() {
        this.isAnimationRunning = false;
        p394mp.MY3jR mY3jR = this.binding;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR = null;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(mY3jR.vskcqLTQ);
    }

    public final List jac3rpKK() {
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel == null) {
            return CollectionsKt.emptyList();
        }
        if (upiPluginMblCongratsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel = null;
        }
        return CollectionsKt.sortedWith(upiPluginMblCongratsViewModel.pYrsb(), new AAnYcst());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    public final void jjhZYMmG(List itemCount) {
        int i10;
        boolean z10;
        p394mp.MY3jR mY3jR;
        List<UpiSinglePspBankAccount> list = itemCount;
        boolean z11 = false;
        if ((list instanceof Collection) && list.isEmpty()) {
            i10 = 0;
        } else {
            i10 = 0;
            for (UpiSinglePspBankAccount upiSinglePspBankAccount : list) {
                if (Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), NUIvmoc.MY3jR.CREDIT.getType())) {
                    UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
                    if (pspLinkedAccount != null ? pspLinkedAccount.isMpinSet() : false) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                if (z10 && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Iterator it2 = itemCount.iterator();
        while (true) {
            mY3jR = null;
            if (!it2.hasNext()) {
                z11 = true;
                break;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccount2 = (UpiSinglePspBankAccount) it2.next();
            if (!Intrinsics.areEqual(upiSinglePspBankAccount2.getAccountType(), "CREDIT")) {
                UpiBankPspDetail pspLinkedAccount2 = upiSinglePspBankAccount2.getPspLinkedAccount();
                Boolean boolValueOf = pspLinkedAccount2 != null ? Boolean.valueOf(pspLinkedAccount2.isMpinSet()) : null;
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue() && upiSinglePspBankAccount2.isSelected()) {
                    break;
                }
            }
        }
        if (z11) {
            p394mp.MY3jR mY3jR2 = this.binding;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR2 = null;
            }
            TextView setPinLaterTV = mY3jR2.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(setPinLaterTV, "setPinLaterTV");
            ZKBAd.eszJ2B0a(setPinLaterTV);
            p394mp.MY3jR mY3jR3 = this.binding;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                mY3jR = mY3jR3;
            }
            mY3jR.dNE3s.setText(getString(GU39Hcg.done));
            return;
        }
        p394mp.MY3jR mY3jR4 = this.binding;
        if (mY3jR4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR4 = null;
        }
        TextView setPinLaterTV2 = mY3jR4.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(setPinLaterTV2, "setPinLaterTV");
        ZKBAd.osx7Pl0E(setPinLaterTV2);
        if (i10 == 0) {
            p394mp.MY3jR mY3jR5 = this.binding;
            if (mY3jR5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                mY3jR = mY3jR5;
            }
            mY3jR.dNE3s.setText(getString(GU39Hcg.upi_set_bank_acc_upi_pin));
            return;
        }
        p394mp.MY3jR mY3jR6 = this.binding;
        if (mY3jR6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            mY3jR = mY3jR6;
        }
        mY3jR.dNE3s.setText(getString(GU39Hcg.upi_set_upi_pin_for_bank_account));
    }

    public final void lMYBjm1Z() {
        int i10;
        int i11;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
        if (upiPluginMblCongratsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel = null;
        }
        List listPYrsb = upiPluginMblCongratsViewModel.pYrsb();
        if ((listPYrsb instanceof Collection) && listPYrsb.isEmpty()) {
            i10 = 0;
        } else {
            Iterator it2 = listPYrsb.iterator();
            i10 = 0;
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((UpiSinglePspBankAccount) it2.next()).getAccountType(), "CREDIT") && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.accountListCount = i10;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel3 = null;
        }
        List listPYrsb2 = upiPluginMblCongratsViewModel3.pYrsb();
        if ((listPYrsb2 instanceof Collection) && listPYrsb2.isEmpty()) {
            i11 = 0;
        } else {
            Iterator it3 = listPYrsb2.iterator();
            i11 = 0;
            while (it3.hasNext()) {
                if (Intrinsics.areEqual(((UpiSinglePspBankAccount) it3.next()).getAccountType(), "CREDIT") && (i11 = i11 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.creditCount = i11;
        fuOP47Cb(jac3rpKK());
        if (this.accountListCount > 0) {
            wF4dOnYr();
        }
        if (UpiGTMLoader.pv6OM().dNE3s() && this.isUserComingFirstTime) {
            t6vEnjR(true);
            this.isUserComingFirstTime = false;
        }
        if (this.accountListCount == 0 && this.creditCount == 0) {
            p394mp.MY3jR mY3jR = this.binding;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR = null;
            }
            TextView setUPIpinTV = mY3jR.dNE3s;
            Intrinsics.checkNotNullExpressionValue(setUPIpinTV, "setUPIpinTV");
            ZKBAd.eszJ2B0a(setUPIpinTV);
            p394mp.MY3jR mY3jR2 = this.binding;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR2 = null;
            }
            TextView defaultBankHeaderTV = mY3jR2.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(defaultBankHeaderTV, "defaultBankHeaderTV");
            ZKBAd.eszJ2B0a(defaultBankHeaderTV);
        } else {
            p394mp.MY3jR mY3jR3 = this.binding;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR3 = null;
            }
            TextView setUPIpinTV2 = mY3jR3.dNE3s;
            Intrinsics.checkNotNullExpressionValue(setUPIpinTV2, "setUPIpinTV");
            ZKBAd.osx7Pl0E(setUPIpinTV2);
            p394mp.MY3jR mY3jR4 = this.binding;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR4 = null;
            }
            TextView defaultBankHeaderTV2 = mY3jR4.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(defaultBankHeaderTV2, "defaultBankHeaderTV");
            ZKBAd.osx7Pl0E(defaultBankHeaderTV2);
        }
        x1WJE9FH();
        if (this.accountListCount > 0 || this.creditCount > 0) {
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel4 = null;
            }
            upiPluginMblCongratsViewModel4.aaT6EaG();
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel5 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel5 != null) {
            if (upiPluginMblCongratsViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel5 = null;
            }
            if (upiPluginMblCongratsViewModel5.lLajV96G()) {
                UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel6 = this.defaultBankAccountViewModel;
                if (upiPluginMblCongratsViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                } else {
                    upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel6;
                }
                jjhZYMmG(upiPluginMblCongratsViewModel2.pYrsb());
            }
        }
    }

    public final void nhkrxQ() {
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
        if (upiPluginMblCongratsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel = null;
        }
        if (TextUtils.isEmpty(upiPluginMblCongratsViewModel.getPrimaryVpa())) {
            Toast.makeText(this, getResources().getString(GU39Hcg.upi_vpa_missing_error_message), 1).show();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) UpiPluginBankLAPActivity.class);
        intent.putExtra("source", this.source);
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
        } else {
            upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel3;
        }
        intent.putExtra("vpa", upiPluginMblCongratsViewModel2.getPrimaryVpa());
        intent.putExtra("upi_bank_linking_source", "UPIOnboardingCongratulation");
        intent.putExtra("initiateCompleteFlow", false);
        intent.putExtra("lapPageTitle", getResources().getResourceName(GU39Hcg.upi_congratulations_lap_heading));
        intent.putExtra("lapPageSubTitle", getResources().getResourceName(GU39Hcg.upi_congratulations_lap_subheading));
        intent.putExtra("extra_screenName", "UPIOnboardingCongratulation");
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, "bank_linking_via_lap");
        startActivityForResult(intent, this.REQUEST_CODE_SELECT_BANK_ACCOUNT);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_CODE_REGISTRATION_SET_MPIN && resultCode == -1) {
            rVVCuD();
            return;
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = null;
        if (requestCode != this.REQUEST_CODE_RESET_MPIN) {
            if (requestCode != this.REQUEST_CODE_SELECT_BANK_ACCOUNT || (upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel) == null) {
                return;
            }
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            } else {
                upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel;
            }
            upiPluginMblCongratsViewModel2.fxjjp3L();
            return;
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel4 != null) {
            if (upiPluginMblCongratsViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel4 = null;
            }
            if (upiPluginMblCongratsViewModel4.lLajV96G()) {
                UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel5 = this.defaultBankAccountViewModel;
                if (upiPluginMblCongratsViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    upiPluginMblCongratsViewModel5 = null;
                }
                Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "bank_link_status", "bank_linking_true_" + upiPluginMblCongratsViewModel5.pYrsb().size(), "", "", "", "TPAP_UPI");
            }
        }
        if (resultCode != -1) {
            if (StringsKt.equals(data != null ? data.getStringExtra("REDIRECT") : null, CJRQRScanResultModel.KEY_ORIGIN, true)) {
                setResult(0, data);
                finish();
                return;
            }
            return;
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel6 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
        } else {
            upiPluginMblCongratsViewModel3 = upiPluginMblCongratsViewModel6;
        }
        upiPluginMblCongratsViewModel3.fxjjp3L();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        pJRO5();
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tsE7SX();
        vzUOf();
        tEbMphw();
        initViews();
        rpQQ1bZ();
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel = null;
        }
        upiPluginMblCongratsViewModel.fxjjp3L();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        p265ik.RFQ3AA8 rfq3aa8 = this.eventFluxSubscriber;
        if (rfq3aa8 != null) {
            if (rfq3aa8 != null) {
                rfq3aa8.eLbhX59K();
            }
            this.eventFluxSubscriber = null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (!Intrinsics.areEqual(intent.getStringExtra("REDIRECT"), CJRQRScanResultModel.KEY_ORIGIN)) {
            pJRO5();
            return;
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel != null) {
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel = null;
            }
            upiPluginMblCongratsViewModel.fxjjp3L();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void pLwVUFgf(String gaLabel) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
        String str4 = "";
        try {
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel != null) {
                UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = null;
                if (upiPluginMblCongratsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    upiPluginMblCongratsViewModel = null;
                }
                if (upiPluginMblCongratsViewModel.lLajV96G()) {
                    UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = this.defaultBankAccountViewModel;
                    if (upiPluginMblCongratsViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    } else {
                        upiPluginMblCongratsViewModel2 = upiPluginMblCongratsViewModel3;
                    }
                    if (upiPluginMblCongratsViewModel2.pYrsb().size() == 1) {
                        str = "cta_default_congrats_cta_clicked";
                        str4 = "/congratulations_default_screen";
                    } else {
                        str = "cta_clicked_default_screen";
                        str4 = "/default_bank_account_screen";
                    }
                    str2 = str4;
                    str3 = str;
                }
                Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", str3, gaLabel, "", "", str2, "TPAP_UPI");
            }
            str3 = "";
            str2 = str3;
        } catch (Exception e10) {
            str = "";
            ZKBAd.zDWsfFRp(e10);
        }
        Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", str3, gaLabel, "", "", str2, "TPAP_UPI");
    }

    public final void qOG2riO() {
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;
        Object objSupclA;
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            if (listMHsPVeZ1 == null) {
                listMHsPVeZ1 = null;
            }
            String displayName = Rj.RFQ3AA8.CONGRATULATIONS.getDisplayName();
            if (listMHsPVeZ1 == null) {
                upiPluginLogoDisplayInfo = null;
                break;
            }
            Iterator it2 = listMHsPVeZ1.iterator();
            do {
                if (!it2.hasNext()) {
                    upiPluginLogoDisplayInfo = null;
                    break;
                }
                upiPluginLogoDisplayInfo = (UpiPluginLogoDisplayInfo) it2.next();
            } while (!Intrinsics.areEqual(upiPluginLogoDisplayInfo.getScreen(), displayName));
            p394mp.MY3jR mY3jR = this.binding;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR = null;
            }
            if (upiPluginLogoDisplayInfo != null) {
                if (upiPluginLogoDisplayInfo.getEnabled()) {
                    AppCompatImageView logoUpiPowered = mY3jR.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(logoUpiPowered, "logoUpiPowered");
                    ZKBAd.osx7Pl0E(logoUpiPowered);
                    VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                    p394mp.MY3jR mY3jR3 = this.binding;
                    if (mY3jR3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        mY3jR3 = null;
                    }
                    Context context = mY3jR3.fdmP9GD.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR2.eszJ2B0a(context), "TPAP_UPI", null, 2, null), upiPluginLogoDisplayInfo.getImageLogoUrl(), null, 2, null);
                    int i10 = p363lp.LNd998w.plugin_logo_powered_by_upi;
                    objSupclA = VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), mY3jR.fdmP9GD, null, 2, null);
                } else {
                    AppCompatImageView logoUpiPowered2 = mY3jR.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(logoUpiPowered2, "logoUpiPowered");
                    ZKBAd.eszJ2B0a(logoUpiPowered2);
                    objSupclA = Unit.INSTANCE;
                }
                if (objSupclA != null) {
                    return;
                }
            }
            AppCompatImageView logoUpiPowered3 = mY3jR.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(logoUpiPowered3, "logoUpiPowered");
            ZKBAd.osx7Pl0E(logoUpiPowered3);
            mY3jR.fdmP9GD.setImageResource(p363lp.LNd998w.plugin_logo_powered_by_upi);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("Exception >>>>", e10.getMessage());
        }
    }

    public final void qfNLGfG(String action) {
        Qq2TyU2J.aXYSYCVY(this, "mapper_in_bank_linking_flow", action, this.sourceInDeeplink, this.bankLinkType == NUIvmoc.AAnYcst.MULTI_BANK.getVal() ? "multi_bank_linking_with_congratulations" : "LAP_with_congratulations", "", "", "TPAP_UPI");
    }

    public final void rVVCuD() {
        if (!Gyx10a.sVizei(this)) {
            IMpOqqn.rjljd6i(this, getString(GU39Hcg.no_connection), getString(GU39Hcg.no_internet_new_message));
            return;
        }
        Intent intentELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().eLbhX59K(this);
        if (intentELbhX59K != null) {
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel = null;
            }
            intentELbhX59K.putExtra("selected_acc_ref_id", upiPluginMblCongratsViewModel.lAA5v0F().getDerivedAccRefId());
            intentELbhX59K.putExtra("forgot_mpin", false);
            intentELbhX59K.putExtra("came_from_incorrect_mpin_dialog", false);
            intentELbhX59K.putExtra("source", this.source);
            intentELbhX59K.putExtra("extra_screenName", "UPIOnboardingCongratulation");
            String str = this.flowName;
            if (str.length() == 0) {
                str = "reset_pin";
            }
            intentELbhX59K.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str);
            startActivityForResult(intentELbhX59K, this.REQUEST_CODE_RESET_MPIN);
        }
    }

    public final void t6vEnjR(boolean isChecked) {
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = null;
        if (isChecked) {
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                upiPluginMblCongratsViewModel2 = null;
            }
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = this.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            } else {
                upiPluginMblCongratsViewModel = upiPluginMblCongratsViewModel3;
            }
            upiPluginMblCongratsViewModel2.nTsRtF9(upiPluginMblCongratsViewModel.getSMART_ACCOUNT_SELECTION(), "ENABLE");
            return;
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel4 = null;
        }
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel5 = this.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
        } else {
            upiPluginMblCongratsViewModel = upiPluginMblCongratsViewModel5;
        }
        upiPluginMblCongratsViewModel4.nTsRtF9(upiPluginMblCongratsViewModel.getSMART_ACCOUNT_SELECTION(), "DISABLE");
        Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "health_checkbox_deselected", "", "", "", "/default_bank_account_screen", "TPAP_UPI");
    }

    public final void v5dmPkk(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String str = error != null ? error.getmErrorCode() : null;
        if ("88".equals(str) || "80".equals(str)) {
            Toast.makeText(this, GU39Hcg.upi_delete_default_bank, 1).show();
            return;
        }
        if ("1006".equals(str)) {
            Gyx10a.eszJ2B0a.d3penA();
            return;
        }
        if ("102".equals(str) || "INT-1199".equals(str)) {
            Toast.makeText(this, GU39Hcg.upi_delete_default_bank_vpa, 1).show();
            return;
        }
        if ("INT-4051".equals(str)) {
            Toast.makeText(this, GU39Hcg.upi_delete_error_msg, 1).show();
        } else if (TextUtils.isEmpty(str) || !SFMiYa.NETWORK_ERROR_CODE.equals(str)) {
            Toast.makeText(this, GU39Hcg.upi_some_went_wrong, 1).show();
        } else {
            IMpOqqn.rjljd6i(this, getResources().getString(GU39Hcg.no_connection), getResources().getString(GU39Hcg.no_internet));
        }
    }

    public final void vzUOf() {
        this.source = getIntent().getIntExtra("source", 0);
        String stringExtra = getIntent().getStringExtra("source_value");
        if (stringExtra == null) {
            stringExtra = "mbl_congrats_screen";
        }
        this.sourceInDeeplink = stringExtra;
        this.bankLinkType = getIntent().getIntExtra("key_upi_bank_link_type", NUIvmoc.AAnYcst.MULTI_BANK.getVal());
    }

    public final void wF4dOnYr() {
        if (!UpiGTMLoader.pv6OM().bBHqyf()) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "[DefaultBankAccountActivity] Mapper seeding not enable!!");
            return;
        }
        qfNLGfG("bank_linked_successfully");
        utI2b6();
        if (this.mapperData == null) {
            c7YX1WU9();
        }
    }

    public final void x1WJE9FH() {
        p394mp.MY3jR mY3jR = this.binding;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR = null;
        }
        if (this.creditCount == 1 && this.accountListCount == 0) {
            mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_cc_congrats_header, "Card", "is"));
            mY3jR.zYD7SXW6.setVisibility(8);
        }
        if (this.creditCount > 1 && this.accountListCount == 0) {
            mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_cc_congrats_header, "Cards", "are"));
            mY3jR.zYD7SXW6.setVisibility(8);
        }
        if (this.accountListCount == 1 && this.creditCount == 0) {
            mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_bank_account_congrats_header));
            mY3jR.zYD7SXW6.setVisibility(8);
        }
        if (this.accountListCount > 1 && this.creditCount == 0) {
            mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_bank_account_and_CC_header));
            mY3jR.zYD7SXW6.setVisibility(0);
            TextView textView = mY3jR.zYD7SXW6;
            int i10 = GU39Hcg.upi_default_bank_account_sub_header;
            int i11 = this.accountListCount;
            textView.setText(getString(i10, i11 == 1 ? "one" : String.valueOf(i11), this.accountListCount > 1 ? "accounts" : "account"));
        }
        if (this.accountListCount == 1 && this.creditCount == 1) {
            mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_bank_account_and_cc_congrats_header));
            mY3jR.zYD7SXW6.setVisibility(8);
        }
        int i12 = this.accountListCount;
        String str = BaseViewModel.PaymentType.CARD;
        if (i12 > 1 && this.creditCount > 0) {
            mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_bank_account_and_CC_header));
            mY3jR.zYD7SXW6.setVisibility(0);
            TextView textView2 = mY3jR.zYD7SXW6;
            int i13 = GU39Hcg.upi_default_bank_ac_and_CC_header;
            String strValueOf = String.valueOf(this.accountListCount);
            Object obj = this.accountListCount > 1 ? "accounts" : "account";
            int i14 = this.creditCount;
            textView2.setText(getString(i13, strValueOf, obj, i14 == 1 ? "one" : String.valueOf(i14), this.creditCount > 1 ? "cards" : BaseViewModel.PaymentType.CARD));
        }
        if (this.accountListCount <= 0 || this.creditCount <= 1) {
            return;
        }
        mY3jR.vo5p9AUA.setText(getString(GU39Hcg.upi_default_bank_account_and_CC_header));
        mY3jR.zYD7SXW6.setVisibility(0);
        TextView textView3 = mY3jR.zYD7SXW6;
        int i15 = GU39Hcg.upi_default_bank_ac_and_CC_header;
        int i16 = this.accountListCount;
        String strValueOf2 = i16 != 1 ? String.valueOf(i16) : "one";
        String str2 = this.accountListCount > 1 ? "accounts" : "account";
        String strValueOf3 = String.valueOf(this.creditCount);
        if (this.creditCount > 1) {
            str = "cards";
        }
        textView3.setText(getString(i15, strValueOf2, str2, strValueOf3, str));
    }

    public final void xDFeab8G(String responseCode) {
        if (this.eventFluxSubscriber != null) {
            String str = this.bankLinkType == NUIvmoc.AAnYcst.MULTI_BANK.getVal() ? "multi_bank_linking_with_congratulations" : "LAP_with_congratulations";
            p265ik.RFQ3AA8 rfq3aa8 = this.eventFluxSubscriber;
            if (rfq3aa8 != null) {
                rfq3aa8.ivfTYNl(this, responseCode, this.sourceInDeeplink, str);
            }
        }
    }

    public static final void rIHX3(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, H5MapperUpiEventModel h5MapperUpiEventModel) {
        UpiPluginMblCongratsActivity upiPluginMblCongratsActivity2;
        if (h5MapperUpiEventModel != null) {
            upiPluginMblCongratsActivity2 = upiPluginMblCongratsActivity;
            Qq2TyU2J.aXYSYCVY(upiPluginMblCongratsActivity2, lkIInf.fohZeSmCjIwU, "h5_closed", h5MapperUpiEventModel.getIsSeeded() ? "user_seeded_yes" : "user_seeded_no", "", "", "", "TPAP_UPI");
        } else {
            upiPluginMblCongratsActivity2 = upiPluginMblCongratsActivity;
        }
        upiPluginMblCongratsActivity2.pJRO5();
    }

    public static final void rNBr2J6(UpiPluginMblCongratsActivity upiPluginMblCongratsActivity, View view) {
        String pspName;
        p394mp.MY3jR mY3jR = upiPluginMblCongratsActivity.binding;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR = null;
        }
        TextView setPinLaterTV = mY3jR.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(setPinLaterTV, "setPinLaterTV");
        if (!ExtensionsKt.qLLw0g(setPinLaterTV)) {
            upiPluginMblCongratsActivity.pLwVUFgf(pJAFbdR.rcpZGqkilia);
            UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
            if (upiPluginMblCongratsViewModel2 != null) {
                if (upiPluginMblCongratsViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    upiPluginMblCongratsViewModel2 = null;
                }
                if (upiPluginMblCongratsViewModel2.lLajV96G()) {
                    UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
                    if (upiPluginMblCongratsViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
                    } else {
                        upiPluginMblCongratsViewModel = upiPluginMblCongratsViewModel3;
                    }
                    Qq2TyU2J.aXYSYCVY(upiPluginMblCongratsActivity, "mt_onb_new_v2_onb", "bank_link_status", "bank_linking_true_" + upiPluginMblCongratsViewModel.pYrsb().size(), "", "", "", dmEsJK.TTquHfGma);
                }
            }
            upiPluginMblCongratsActivity.dUMDR3();
            return;
        }
        if (!p497q7.LNd998w.dhljW(view.getContext())) {
            IMpOqqn.rjljd6i(upiPluginMblCongratsActivity, upiPluginMblCongratsActivity.getResources().getString(GU39Hcg.no_connection), upiPluginMblCongratsActivity.getResources().getString(GU39Hcg.no_internet));
            return;
        }
        upiPluginMblCongratsActivity.pLwVUFgf("set_your_upi_pin_clicked");
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel4 = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
            upiPluginMblCongratsViewModel4 = null;
        }
        if (upiPluginMblCongratsViewModel4.lRish(upiPluginMblCongratsActivity.flowName, upiPluginMblCongratsActivity.sourceInDeeplink)) {
            upiPluginMblCongratsActivity.rVVCuD();
            return;
        }
        RFQ3AA8 rfq3aa8 = upiPluginMblCongratsActivity.new RFQ3AA8();
        String str = upiPluginMblCongratsActivity.flowName;
        String str2 = upiPluginMblCongratsActivity.sourceInDeeplink;
        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel5 = upiPluginMblCongratsActivity.defaultBankAccountViewModel;
        if (upiPluginMblCongratsViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultBankAccountViewModel");
        } else {
            upiPluginMblCongratsViewModel = upiPluginMblCongratsViewModel5;
        }
        UpiBankPspDetail pspLinkedAccount = upiPluginMblCongratsViewModel.lAA5v0F().getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        Zj.LNd998w.zDWsfFRp(upiPluginMblCongratsActivity, rfq3aa8, false, false, str, str2, "", "", pspName, null, null, 1536, null);
    }
}
