package net.one97.paytm.upi.onboarding.profile.viewmodel;

import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.Gyx10a;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.LNd998w;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.XVd5q;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import p524r4.HicDZW;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u000245B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0019\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020%0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiStartMpinViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "upiPluginCommonRepository", "Lrk/W7Cnq5;", "npciServices", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;Lrk/W7Cnq5;)V", "Landroid/content/Context;", "context", "", HicDZW.KEY_ACC_REF_ID, "txnId", "", "p5ixf7A", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "listKeyServiceData", "i8UtiT", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "LMj/AXWzg4r;", "bank", "vY04b", "(Landroid/content/Context;Ljava/lang/String;LMj/AXWzg4r;Ljava/lang/String;)V", "listKeys", "upiToken", "vZ7b2", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LMj/AXWzg4r;Ljava/lang/String;)V", "Landroid/os/Bundle;", "data", "clTxnId", "pYrsb", "(Landroid/os/Bundle;Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "vo5p9AUA", "Lrk/W7Cnq5;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiStartMpinViewModel$AAnYcst;", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "_state", "Landroidx/lifecycle/ZKBAd;", "zYD7SXW6", "Landroidx/lifecycle/ZKBAd;", "hk3cm", "()Landroidx/lifecycle/ZKBAd;", "state", "", "xINpNt2d", "Z", "isBankListFetched", "fdmP9GD", "MY3jR", "AAnYcst", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiStartMpinViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA _state;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd upiPluginCommonRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final W7Cnq5 npciServices;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isBankListFetched;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ZKBAd state;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.viewmodel.UpiStartMpinViewModel$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2061AAnYcst extends AAnYcst {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2061AAnYcst(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.eszJ2B0a = message;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C2061AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C2061AAnYcst) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String psp) {
                super(null);
                Intrinsics.checkNotNullParameter(psp, "psp");
                this.eszJ2B0a = psp;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "DeviceBindingOnPsp(psp=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(String mpin, String clTxnId) {
                super(null);
                Intrinsics.checkNotNullParameter(mpin, "mpin");
                Intrinsics.checkNotNullParameter(clTxnId, "clTxnId");
                this.eszJ2B0a = mpin;
                this.aXYSYCVY = clTxnId;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RFQ3AA8)) {
                    return false;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "MpinData(mpin=" + this.eszJ2B0a + ", clTxnId=" + this.aXYSYCVY + ")";
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(String str, Context context, String str2, String str3) {
            this.aXYSYCVY = str;
            this.eLbhX59K = context;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            String pspName;
            String pspName2;
            UpiProfileDetail upiProfileDetail;
            if (UpiStartMpinViewModel.this.isBankListFetched) {
                return;
            }
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                    UpiStartMpinViewModel.this.isBankListFetched = true;
                    UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                    UpiSinglePspBankAccount singlePspInstrumentByAccRefId = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getSinglePspInstrumentByAccRefId(this.aXYSYCVY);
                    if (singlePspInstrumentByAccRefId == null) {
                        UpiStartMpinViewModel.this._state.setValue(new AAnYcst.C2061AAnYcst("getBankAccountById -> primaryBank is null"));
                        return;
                    }
                    Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
                    UpiBankPspDetail pspLinkedAccount = singlePspInstrumentByAccRefId.getPspLinkedAccount();
                    String str = "";
                    if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                        pspName = "";
                    }
                    Boolean boolIvfTYNl = lNd998w.ivfTYNl(pspName, "upi_open_mpin", "upi_open_mpin");
                    boolean zBooleanValue = boolIvfTYNl != null ? boolIvfTYNl.booleanValue() : false;
                    UpiBankPspDetail pspLinkedAccount2 = singlePspInstrumentByAccRefId.getPspLinkedAccount();
                    O0DWnU.eszJ2B0a("StartMpinScreenTag", "[UpiStartMpinViewModel] isDeviceBindingExist: " + zBooleanValue + " for psp: " + (pspLinkedAccount2 != null ? pspLinkedAccount2.getPspName() : null));
                    if (zBooleanValue) {
                        UpiStartMpinViewModel.this.vY04b(this.eLbhX59K, this.zDWsfFRp, singlePspInstrumentByAccRefId, this.ivfTYNl);
                        return;
                    }
                    AfGFIA afGFIA = UpiStartMpinViewModel.this._state;
                    UpiBankPspDetail pspLinkedAccount3 = singlePspInstrumentByAccRefId.getPspLinkedAccount();
                    if (pspLinkedAccount3 != null && (pspName2 = pspLinkedAccount3.getPspName()) != null) {
                        str = pspName2;
                    }
                    afGFIA.setValue(new AAnYcst.MY3jR(str));
                    return;
                }
            }
            UpiStartMpinViewModel.this._state.setValue(new AAnYcst.C2061AAnYcst("upiRespDetails is null"));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiStartMpinViewModel.this._state.setValue(new AAnYcst.C2061AAnYcst("Get profile error: " + (n1vNRFSd != null ? n1vNRFSd.getMessage() : null)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements JQAVH {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String zDWsfFRp;

        public N1vNRFSd(Context context, String str, String str2) {
            this.aXYSYCVY = context;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "getListKeys onSuccess");
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                UpiStartMpinViewModel.this._state.setValue(new AAnYcst.C2061AAnYcst("getListKeys response is not UpiPluginListKeysResponse"));
                return;
            }
            UpiStartMpinViewModel upiStartMpinViewModel = UpiStartMpinViewModel.this;
            Context context = this.aXYSYCVY;
            String str = this.eLbhX59K;
            ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
            String serviceResponse = respDetails != null ? respDetails.getServiceResponse() : null;
            Intrinsics.checkNotNull(serviceResponse, "null cannot be cast to non-null type kotlin.String");
            upiStartMpinViewModel.i8UtiT(context, str, serviceResponse, this.zDWsfFRp);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiStartMpinViewModel.this._state.setValue(new AAnYcst.C2061AAnYcst("getListKeys " + (n1vNRFSd != null ? n1vNRFSd.getMessage() : null)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ UpiStartMpinViewModel aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ UpiSinglePspBankAccount zDWsfFRp;

        public RFQ3AA8(String str, UpiStartMpinViewModel upiStartMpinViewModel, Context context, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = upiStartMpinViewModel;
            this.eLbhX59K = context;
            this.zDWsfFRp = upiSinglePspBankAccount;
            this.ivfTYNl = str2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "getToken onSuccess");
            if (!(sFMiYa instanceof IMpOqqn)) {
                this.aXYSYCVY._state.setValue(new AAnYcst.C2061AAnYcst("response is not UpiToken"));
                return;
            }
            String str = this.eszJ2B0a;
            boolean z10 = str == null || str.length() == 0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("listKeyServiceData present: ");
            sb2.append(!z10);
            O0DWnU.eszJ2B0a("StartMpinScreenTag", sb2.toString());
            IMpOqqn iMpOqqn = (IMpOqqn) sFMiYa;
            String upiToken = iMpOqqn.getUpiToken();
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "token received: " + (!(upiToken == null || upiToken.length() == 0)));
            UpiStartMpinViewModel upiStartMpinViewModel = this.aXYSYCVY;
            Context context = this.eLbhX59K;
            String str2 = this.eszJ2B0a;
            String upiToken2 = iMpOqqn.getUpiToken();
            Intrinsics.checkNotNullExpressionValue(upiToken2, "getUpiToken(...)");
            upiStartMpinViewModel.vZ7b2(context, str2, upiToken2, this.zDWsfFRp, this.ivfTYNl);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "getToken onError");
            this.aXYSYCVY._state.setValue(new AAnYcst.C2061AAnYcst("getToken " + (n1vNRFSd != null ? n1vNRFSd.getMessage() : null)));
        }
    }

    public UpiStartMpinViewModel(net.one97.paytm.pluginupi.common.repository.N1vNRFSd upiPluginCommonRepository, W7Cnq5 npciServices) {
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        Intrinsics.checkNotNullParameter(npciServices, "npciServices");
        this.upiPluginCommonRepository = upiPluginCommonRepository;
        this.npciServices = npciServices;
        AfGFIA afGFIA = new AfGFIA();
        this._state = afGFIA;
        this.state = afGFIA;
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final ZKBAd getState() {
        return this.state;
    }

    public final void i8UtiT(Context context, String accRefId, String listKeyServiceData, String txnId) {
        this.isBankListFetched = false;
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new LNd998w(accRefId, context, listKeyServiceData, txnId), "", "");
    }

    public final void p5ixf7A(Context context, String accRefId, String txnId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "openMpinScreen accRefId: " + accRefId + ", txnId: " + txnId);
        net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(this.upiPluginCommonRepository, new N1vNRFSd(context, accRefId, txnId), "", "", null, 8, null);
    }

    public final void pYrsb(Bundle data, String clTxnId) throws JSONException {
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "parsing Result");
        String string = data.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && string.length() != 0) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "parseResult error: " + string);
            if (Intrinsics.areEqual(string, XVd5q.AAnYcst.eszJ2B0a.yxejkub())) {
                this._state.setValue(new AAnYcst.C2061AAnYcst(string));
                return;
            }
            this._state.setValue(new AAnYcst.C2061AAnYcst("Exception: " + string));
            return;
        }
        Serializable serializable = data.getSerializable("credBlocks");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) serializable;
        ArrayList arrayList = new ArrayList();
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            JSONObject jSONObject = new JSONObject((String) value);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("credType", jSONObject.keys().next());
            map.put((String) key, jSONObject2.toString());
        }
        for (Object obj2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            String str = (String) obj2;
            try {
                Gyx10a gyx10a = (Gyx10a) new Gson().fromJson((String) map.get(str), Gyx10a.class);
                gyx10a.setSubtype(str);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException e10) {
                this._state.setValue(new AAnYcst.C2061AAnYcst("Exception: " + e10.getMessage()));
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                Unit unit = Unit.INSTANCE;
            }
        }
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Gyx10a gyx10a2 = (Gyx10a) next;
            if (StringsKt.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, gyx10a2.getSubtype(), true)) {
                n1vNRFSd.setMpin(gyx10a2.getData().getCode() + "," + gyx10a2.getData().getKi() + "," + gyx10a2.getData().getEncryptedBase64String());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("mpin credential resolved, clTxnId: ");
                sb2.append(clTxnId);
                O0DWnU.eszJ2B0a("StartMpinScreenTag", sb2.toString());
            }
        }
        String mpin = n1vNRFSd.getMpin();
        if (mpin == null || mpin.length() == 0) {
            this._state.setValue(new AAnYcst.C2061AAnYcst("mpin is isNullOrEmpty"));
            return;
        }
        AfGFIA afGFIA = this._state;
        String mpin2 = n1vNRFSd.getMpin();
        Intrinsics.checkNotNullExpressionValue(mpin2, "getMpin(...)");
        afGFIA.setValue(new AAnYcst.RFQ3AA8(mpin2, clTxnId));
    }

    public final void vY04b(Context context, String listKeyServiceData, UpiSinglePspBankAccount bank, String txnId) {
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "fetchToken init..");
        net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(this.upiPluginCommonRepository, new RFQ3AA8(listKeyServiceData, this, context, bank, txnId), "", "", null, 8, null);
    }

    public final void vZ7b2(final Context context, String listKeys, final String upiToken, final UpiSinglePspBankAccount bank, String txnId) {
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "getCredentials");
        if (txnId.length() == 0) {
            txnId = ZTkvew3.fIz14cTt();
        }
        final String str = txnId;
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "clTxnId : " + str);
        if (!this.npciServices.eTQUrp()) {
            this._state.setValue(new AAnYcst.C2061AAnYcst("npciServices is not Connected"));
            return;
        }
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "npci isConnected");
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "-- New  CL -- ");
        W7Cnq5.rJCQt16(context, new W7Cnq5.XbU7b() { // from class: net.one97.paytm.upi.onboarding.profile.viewmodel.UpiStartMpinViewModel$getCredentials$1
            @Override // rk.W7Cnq5.XbU7b
            public void onServiceConnected() {
                ArrayList<UpiCredsAllowed> arrayList;
                String vpa;
                String vpa2;
                net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
                UpiBankPspDetail pspLinkedAccount = bank.getPspLinkedAccount();
                String str2 = (pspLinkedAccount == null || (vpa2 = pspLinkedAccount.getVpa()) == null) ? "" : vpa2;
                UpiBankPspDetail pspLinkedAccount2 = bank.getPspLinkedAccount();
                String str3 = (pspLinkedAccount2 == null || (vpa = pspLinkedAccount2.getVpa()) == null) ? "" : vpa;
                UpiBankPspDetail pspLinkedAccount3 = bank.getPspLinkedAccount();
                if (pspLinkedAccount3 == null || (arrayList = pspLinkedAccount3.getUpiCredsAllowed()) == null) {
                    arrayList = new ArrayList<>();
                }
                ArrayList<UpiCredsAllowed> arrayList2 = arrayList;
                ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str);
                LNd998w lNd998w = new LNd998w(bank.getName(), null, null, null, bank.getName(), null, false, false, null, null, null, false, false, null, 16366, null);
                ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(NUIvmoc.ReqBalEnq.getType());
                final Handler handler = new Handler(Looper.getMainLooper());
                final UpiStartMpinViewModel upiStartMpinViewModel = this;
                final String str4 = str;
                w7Cnq5.yxejkub(context, CJRNetworkConstants.LOCATION_DEFAULT_VALUE, str2, str3, arrayList2, arrayListArrayListOf, arrayListArrayListOf2, upiToken, lNd998w, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.upi.onboarding.profile.viewmodel.UpiStartMpinViewModel$getCredentials$1$onServiceConnected$1
                    @Override // android.os.ResultReceiver
                    public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
                        Intrinsics.checkNotNullParameter(resultData, "resultData");
                        super.onReceiveResult(resultCode, resultData);
                        O0DWnU.eszJ2B0a("StartMpinScreenTag", "getProfileCredential onReceiveResult resultCode: " + resultCode + ", keys: " + resultData.keySet());
                        UpiStartMpinViewModel upiStartMpinViewModel2 = upiStartMpinViewModel;
                        String str5 = str4;
                        Intrinsics.checkNotNull(str5);
                        upiStartMpinViewModel2.pYrsb(resultData, str5);
                    }
                }), (15360 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : false, (15360 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : null, (15360 & 4096) != 0 ? null : null, (15360 & 8192) != 0 ? null : null);
            }

            @Override // rk.W7Cnq5.XbU7b
            public void onServiceDisconnected() {
                this._state.setValue(new UpiStartMpinViewModel.AAnYcst.C2061AAnYcst("CL service not available"));
            }
        });
    }
}
