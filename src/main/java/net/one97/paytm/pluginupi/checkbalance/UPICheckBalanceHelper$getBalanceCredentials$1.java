package net.one97.paytm.pluginupi.checkbalance;

import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import Zj.GU39Hcg;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.AAnYcst;
import net.one97.paytm.pluginupi.common.model.LNd998w;
import net.one97.paytm.pluginupi.common.utils.MY3jR;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import p539rk.W7Cnq5;
import p746yj.ItX6BnZf;
import p746yj.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UPICheckBalanceHelper$getBalanceCredentials$1 implements W7Cnq5.XbU7b {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ UPICheckBalanceHelper njNibPNp;
    public final /* synthetic */ UpiSinglePspBankAccount vo5p9AUA;
    public final /* synthetic */ String zYD7SXW6;

    public UPICheckBalanceHelper$getBalanceCredentials$1(UPICheckBalanceHelper uPICheckBalanceHelper, UpiSinglePspBankAccount upiSinglePspBankAccount, String str, String str2) {
        this.njNibPNp = uPICheckBalanceHelper;
        this.vo5p9AUA = upiSinglePspBankAccount;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
    }

    public static final void aXYSYCVY(UPICheckBalanceHelper uPICheckBalanceHelper, UpiSinglePspBankAccount upiSinglePspBankAccount, String str, Ref.BooleanRef booleanRef, String str2, String str3) {
        Boolean boolDUI84;
        net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
        Context context = uPICheckBalanceHelper.vo5p9AUA;
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        String vpa = pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null;
        Intrinsics.checkNotNull(vpa);
        UpiBankPspDetail pspLinkedAccount2 = upiSinglePspBankAccount.getPspLinkedAccount();
        String vpa2 = pspLinkedAccount2 != null ? pspLinkedAccount2.getVpa() : null;
        Intrinsics.checkNotNull(vpa2);
        UpiBankPspDetail pspLinkedAccount3 = upiSinglePspBankAccount.getPspLinkedAccount();
        ArrayList<UpiCredsAllowed> upiCredsAllowed = pspLinkedAccount3 != null ? pspLinkedAccount3.getUpiCredsAllowed() : null;
        Intrinsics.checkNotNull(upiCredsAllowed);
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str);
        UpiBankPspDetail pspLinkedAccount4 = upiSinglePspBankAccount.getPspLinkedAccount();
        String bioAuthRef = pspLinkedAccount4 != null ? pspLinkedAccount4.getBioAuthRef() : null;
        String bank = upiSinglePspBankAccount.getBank();
        String name = upiSinglePspBankAccount.getName();
        AAnYcst aAnYcst = uPICheckBalanceHelper.ytgMq;
        w7Cnq5.yxejkub(context, "0.00", vpa, vpa2, upiCredsAllowed, arrayListArrayListOf, CollectionsKt.arrayListOf(NUIvmoc.ReqBalEnq.getType()), str2, new LNd998w(name, null, null, null, bank, upiSinglePspBankAccount.getMaskedAccountNumber(), false, (aAnYcst == null || (boolDUI84 = aAnYcst.dUI84()) == null) ? false : boolDUI84.booleanValue(), null, null, null, false, false, null, 16206, null), new CLRemoteResultReceiver(new UPICheckBalanceHelper$getBalanceCredentials$1$onServiceConnected$startCheckBalanceFlow$1(booleanRef, uPICheckBalanceHelper, upiSinglePspBankAccount, str, str3, str2, new Handler(Looper.getMainLooper()))), (15360 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : booleanRef.element, (15360 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : bioAuthRef, (15360 & 4096) != 0 ? null : null, (15360 & 8192) != 0 ? null : str3);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    @Override // rk.W7Cnq5.XbU7b
    public void onServiceConnected() {
        boolean z10;
        boolean z11;
        String strSMxPLer = ZTkvew3.sMxPLer(null);
        if (GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj().jAM6dcNA(this.njNibPNp.vo5p9AUA)) {
            z10 = false;
        } else {
            UpiBankPspDetail pspLinkedAccount = this.vo5p9AUA.getPspLinkedAccount();
            if (Intrinsics.areEqual(pspLinkedAccount != null ? pspLinkedAccount.getBioAuthStatus() : null, Hj.NUIvmoc.eszJ2B0a.uTIfLNK0())) {
                UpiBankPspDetail pspLinkedAccount2 = this.vo5p9AUA.getPspLinkedAccount();
                if (pspLinkedAccount2 != null ? Intrinsics.areEqual(pspLinkedAccount2.isBioAuthEligible(), Boolean.TRUE) : false) {
                    AAnYcst aAnYcst = this.njNibPNp.ytgMq;
                    if ((aAnYcst == null || aAnYcst.aXYSYCVY()) ? false : true) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (z10) {
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            Context context = this.njNibPNp.vo5p9AUA;
            UpiBankPspDetail pspLinkedAccount3 = this.vo5p9AUA.getPspLinkedAccount();
            ArrayList<UpiCredsAllowed> upiCredsAllowed = pspLinkedAccount3 != null ? pspLinkedAccount3.getUpiCredsAllowed() : null;
            Intrinsics.checkNotNull(upiCredsAllowed);
            UpiBankPspDetail pspLinkedAccount4 = this.vo5p9AUA.getPspLinkedAccount();
            if (mY3jR.q1ORKN(context, CJRNetworkConstants.LOCATION_DEFAULT_VALUE, null, upiCredsAllowed, pspLinkedAccount4 != null ? pspLinkedAccount4.getBioAuthRef() : null, NUIvmoc.ReqBalEnq, null)) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        booleanRef.element = z11;
        boolean zWtGiK9b = this.njNibPNp.wtGiK9b(this.vo5p9AUA.getIfsc());
        if (booleanRef.element && !zWtGiK9b) {
            UPICheckBalanceHelper uPICheckBalanceHelper = this.njNibPNp;
            String strQ1ORKN = LksRT6.eszJ2B0a.q1ORKN();
            String ifsc = this.vo5p9AUA.getIfsc();
            if (ifsc == null) {
                ifsc = "IFSC_NOT_AVAILABLE";
            }
            uPICheckBalanceHelper.ydGaB1bU(strQ1ORKN, ifsc);
        }
        booleanRef.element = booleanRef.element && zWtGiK9b;
        this.njNibPNp.ydGaB1bU(LksRT6.eszJ2B0a.uYRSwDm(), booleanRef.element ? ItX6BnZf.eszJ2B0a.zPJpxWz() : ItX6BnZf.eszJ2B0a.qLLw0g());
        aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, booleanRef, this.zYD7SXW6, strSMxPLer);
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceDisconnected() {
        this.njNibPNp.gmzPK.onRequestEnd();
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.njNibPNp.gmzPK;
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
        uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
        UPICheckBalanceHelper uPICheckBalanceHelper = this.njNibPNp;
        String string = uPICheckBalanceHelper.vo5p9AUA.getString(p363lp.GU39Hcg.upi_check_balance_technical_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        uPICheckBalanceHelper.myMyVU(uPICheckBalanceErrorEnum, string);
    }
}
