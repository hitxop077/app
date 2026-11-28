package net.one97.paytm.pluginupi.mpinForTransaction.viewmodel;

import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.Gyx10a;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.Jg4Z0Io9;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.XR9Xco;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u00015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020(0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lnet/one97/paytm/pluginupi/mpinForTransaction/viewmodel/StartMpinForTransactionViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "upiPluginCommonRepository", "Lrk/W7Cnq5;", "npciServices", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/HicDZW;Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;Lrk/W7Cnq5;)V", "Landroid/content/Context;", "context", "Lnet/one97/paytm/pluginupi/common/model/XR9Xco;", "mpinMetadata", "", "vZ7b2", "(Landroid/content/Context;Lnet/one97/paytm/pluginupi/common/model/XR9Xco;)V", "", "listKeys", "ueK9oLv", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/XR9Xco;)V", "LMj/AXWzg4r;", "bank", "n40GqHTQ", "(Landroid/content/Context;LMj/AXWzg4r;Lnet/one97/paytm/pluginupi/common/model/XR9Xco;Ljava/lang/String;)V", "upiToken", "vY04b", "(Landroid/content/Context;LMj/AXWzg4r;Lnet/one97/paytm/pluginupi/common/model/XR9Xco;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "data", "sequenceNo", "hk3cm", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "gmzPK", "Lrk/W7Cnq5;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/pluginupi/mpinForTransaction/viewmodel/StartMpinForTransactionViewModel$MY3jR;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "_state", "Landroidx/lifecycle/ZKBAd;", "xINpNt2d", "Landroidx/lifecycle/ZKBAd;", "i8UtiT", "()Landroidx/lifecycle/ZKBAd;", "state", "fdmP9GD", "Ljava/lang/String;", RkpDetection.RKP_TAG, "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StartMpinForTransactionViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final W7Cnq5 npciServices;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final N1vNRFSd upiPluginCommonRepository;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ZKBAd state;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA _state;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ UpiSinglePspBankAccount eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ XR9Xco zDWsfFRp;

        public AAnYcst(Context context, UpiSinglePspBankAccount upiSinglePspBankAccount, XR9Xco xR9Xco, String str) {
            this.aXYSYCVY = context;
            this.eLbhX59K = upiSinglePspBankAccount;
            this.zDWsfFRp = xR9Xco;
            this.ivfTYNl = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) throws Throwable {
            O0DWnU.eszJ2B0a(StartMpinForTransactionViewModel.this.TAG, "getToken onSuccess");
            if (!(sFMiYa instanceof IMpOqqn)) {
                StartMpinForTransactionViewModel.this._state.setValue(new MY3jR.C1888MY3jR("response is not UpiToken", null, 2, 0 == true ? 1 : 0));
                return;
            }
            O0DWnU.eszJ2B0a(StartMpinForTransactionViewModel.this.TAG, "getToken onSuccess: token received");
            StartMpinForTransactionViewModel startMpinForTransactionViewModel = StartMpinForTransactionViewModel.this;
            Context context = this.aXYSYCVY;
            UpiSinglePspBankAccount upiSinglePspBankAccount = this.eLbhX59K;
            XR9Xco xR9Xco = this.zDWsfFRp;
            String upiToken = ((IMpOqqn) sFMiYa).getUpiToken();
            Intrinsics.checkNotNullExpressionValue(upiToken, "getUpiToken(...)");
            startMpinForTransactionViewModel.vY04b(context, upiSinglePspBankAccount, xR9Xco, upiToken, this.ivfTYNl);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            byte b10 = 0;
            StartMpinForTransactionViewModel.this._state.setValue(new MY3jR.C1888MY3jR("getToken " + (n1vNRFSd != null ? n1vNRFSd.getMessage() : null), null, 2, b10 == true ? 1 : 0));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ XR9Xco eLbhX59K;

        public LNd998w(Context context, XR9Xco xR9Xco) {
            this.aXYSYCVY = context;
            this.eLbhX59K = xR9Xco;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a(StartMpinForTransactionViewModel.this.TAG, "getListKeys onSuccess");
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                StartMpinForTransactionViewModel.this._state.setValue(new MY3jR.C1888MY3jR("getListKeys response is not BaseUpiResponse", null, 2, 0 == true ? 1 : 0));
                return;
            }
            O0DWnU.eszJ2B0a(StartMpinForTransactionViewModel.this.TAG, "getListKeys onSuccess: list keys received");
            StartMpinForTransactionViewModel startMpinForTransactionViewModel = StartMpinForTransactionViewModel.this;
            Context context = this.aXYSYCVY;
            Object mobileAppData = ((net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa).getMobileAppData();
            Intrinsics.checkNotNull(mobileAppData, "null cannot be cast to non-null type kotlin.String");
            startMpinForTransactionViewModel.ueK9oLv(context, (String) mobileAppData, this.eLbhX59K);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            byte b10 = 0;
            StartMpinForTransactionViewModel.this._state.setValue(new MY3jR.C1888MY3jR("getListKeys " + (n1vNRFSd != null ? n1vNRFSd.getMessage() : null), null, 2, b10 == true ? 1 : 0));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final Jg4Z0Io9 eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Jg4Z0Io9 mpinData) {
                super(null);
                Intrinsics.checkNotNullParameter(mpinData, "mpinData");
                this.eszJ2B0a = mpinData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }

            public final Jg4Z0Io9 eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "MpinDataForTransaction(mpinData=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.mpinForTransaction.viewmodel.StartMpinForTransactionViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1888MY3jR extends MY3jR {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            public /* synthetic */ C1888MY3jR(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i10 & 2) != 0 ? null : str2);
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1888MY3jR)) {
                    return false;
                }
                C1888MY3jR c1888MY3jR = (C1888MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c1888MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1888MY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                String str = this.aXYSYCVY;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Error(message=" + this.eszJ2B0a + ", errorCode=" + this.aXYSYCVY + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1888MY3jR(String message, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.eszJ2B0a = message;
                this.aXYSYCVY = str;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ StartMpinForTransactionViewModel aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Ref.BooleanRef eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ XR9Xco zDWsfFRp;

        public RFQ3AA8(Ref.BooleanRef booleanRef, StartMpinForTransactionViewModel startMpinForTransactionViewModel, Context context, XR9Xco xR9Xco, String str) {
            this.eszJ2B0a = booleanRef;
            this.aXYSYCVY = startMpinForTransactionViewModel;
            this.eLbhX59K = context;
            this.zDWsfFRp = xR9Xco;
            this.ivfTYNl = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiProfileDetail upiProfileDetail;
            UpiProfileDetail upiProfileDetail2;
            UpiProfileDetail upiProfileDetail3;
            Ref.BooleanRef booleanRef = this.eszJ2B0a;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            O0DWnU.eszJ2B0a(this.aXYSYCVY.TAG, "getBankAccountById onSuccess");
            int i10 = 2;
            String str = null;
            byte b10 = 0;
            byte b11 = 0;
            byte b12 = 0;
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                    UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                    ArrayList<UpiVpaDetails> upiVpaDetails = (upiRespDetails == null || (upiProfileDetail3 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail3.getUpiVpaDetails();
                    if (upiVpaDetails != null && !upiVpaDetails.isEmpty()) {
                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts = (upiRespDetails2 == null || (upiProfileDetail2 = upiRespDetails2.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getUpiMultiPspBankAccounts();
                        if (upiMultiPspBankAccounts != null && !upiMultiPspBankAccounts.isEmpty()) {
                            O0DWnU.eszJ2B0a(this.aXYSYCVY.TAG, "getBankAccountById onSuccess C1");
                            UpiRespDetails upiRespDetails3 = upiMultiPspProfileResponse.getUpiRespDetails();
                            UpiSinglePspBankAccount primaryInstrument = (upiRespDetails3 == null || (upiProfileDetail = upiRespDetails3.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getPrimaryInstrument();
                            if (primaryInstrument != null) {
                                this.aXYSYCVY.n40GqHTQ(this.eLbhX59K, primaryInstrument, this.zDWsfFRp, this.ivfTYNl);
                                return;
                            } else {
                                O0DWnU.eszJ2B0a(this.aXYSYCVY.TAG, "getBankAccountById onSuccess C2");
                                this.aXYSYCVY._state.setValue(new MY3jR.C1888MY3jR("getUpiProfileDetails defaultBankList is null", str, i10, b12 == true ? 1 : 0));
                                return;
                            }
                        }
                    }
                }
            }
            O0DWnU.eszJ2B0a(this.aXYSYCVY.TAG, "getBankAccountById onSuccess C3");
            this.aXYSYCVY._state.setValue(new MY3jR.C1888MY3jR("getUpiProfileDetails response|profileVpaList|bankAccountList is null", b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.element = true;
            O0DWnU.eszJ2B0a(this.aXYSYCVY.TAG, "getBankAccountById onError");
            byte b10 = 0;
            this.aXYSYCVY._state.setValue(new MY3jR.C1888MY3jR("getUpiProfileDetails " + (n1vNRFSd != null ? n1vNRFSd.getMessage() : null), null, 2, b10 == true ? 1 : 0));
        }
    }

    public StartMpinForTransactionViewModel(HicDZW upiProfileRepository, N1vNRFSd upiPluginCommonRepository, W7Cnq5 npciServices) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        Intrinsics.checkNotNullParameter(npciServices, "npciServices");
        this.upiProfileRepository = upiProfileRepository;
        this.upiPluginCommonRepository = upiPluginCommonRepository;
        this.npciServices = npciServices;
        AfGFIA afGFIA = new AfGFIA();
        this._state = afGFIA;
        this.state = afGFIA;
        this.TAG = "UpiPluginTAG";
    }

    public final void hk3cm(Context context, Bundle data, String sequenceNo) throws JSONException {
        O0DWnU.eszJ2B0a(this.TAG, "parsing Result");
        String string = data.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        int i10 = 2;
        String str = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        if (string != null && string.length() != 0) {
            this._state.setValue(Intrinsics.areEqual(string, SDKConstants.MPIN_BACK_PRESS_MESSAGE) ? new MY3jR.C1888MY3jR("User back pressed", "BP") : new MY3jR.C1888MY3jR("GSON Exception: " + string, str, i10, b14 == true ? 1 : 0));
            return;
        }
        Serializable serializable = data.getSerializable("credBlocks");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) serializable;
        O0DWnU.eszJ2B0a(this.TAG, "SMTV: credentials received, count: " + map.size());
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
            String str2 = (String) obj2;
            O0DWnU.eszJ2B0a(this.TAG, "SMTV: cred: " + str2);
            try {
                Gyx10a gyx10a = (Gyx10a) new Gson().fromJson((String) map.get(str2), Gyx10a.class);
                gyx10a.setSubtype(str2);
                arrayList.add(gyx10a);
                O0DWnU.eszJ2B0a(this.TAG, "SMTV: credentials block received for subtype: " + str2);
            } catch (JsonSyntaxException e10) {
                O0DWnU.eszJ2B0a(this.TAG, "SMTV: exception: " + e10.getMessage());
                this._state.setValue(new MY3jR.C1888MY3jR("GSON Exception: " + e10.getMessage(), b13 == true ? 1 : 0, i10, b12 == true ? 1 : 0));
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        String str3 = "";
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Gyx10a gyx10a2 = (Gyx10a) next;
            if (StringsKt.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, gyx10a2.getSubtype(), true)) {
                str3 = gyx10a2.getData().getCode() + "," + gyx10a2.getData().getKi() + "," + gyx10a2.getData().getEncryptedBase64String();
                O0DWnU.eszJ2B0a(this.TAG, "SMTV: MPIN credentials received");
            }
        }
        if (str3.length() == 0) {
            this._state.setValue(new MY3jR.C1888MY3jR("mpin is isNullOrEmpty", b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0));
            return;
        }
        AfGFIA afGFIA = this._state;
        String strC1pvtY = ZTkvew3.c1pvtY(context);
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        afGFIA.setValue(new MY3jR.AAnYcst(new Jg4Z0Io9(str3, sequenceNo, strC1pvtY)));
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final ZKBAd getState() {
        return this.state;
    }

    public final void n40GqHTQ(Context context, UpiSinglePspBankAccount bank, XR9Xco mpinMetadata, String listKeys) {
        O0DWnU.eszJ2B0a(this.TAG, "fetchToken");
        N1vNRFSd n1vNRFSd = this.upiPluginCommonRepository;
        AAnYcst aAnYcst = new AAnYcst(context, bank, mpinMetadata, listKeys);
        UpiBankPspDetail pspLinkedAccount = bank.getPspLinkedAccount();
        n1vNRFSd.yxejkub(aAnYcst, "", "", pspLinkedAccount != null ? pspLinkedAccount.getPspName() : null);
    }

    public final void ueK9oLv(Context context, String listKeys, XR9Xco mpinMetadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listKeys, "listKeys");
        Intrinsics.checkNotNullParameter(mpinMetadata, "mpinMetadata");
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new RFQ3AA8(new Ref.BooleanRef(), this, context, mpinMetadata, listKeys), "", "");
    }

    public final void vY04b(final Context context, UpiSinglePspBankAccount bank, XR9Xco mpinMetadata, String upiToken, String listKeys) throws Throwable {
        O0DWnU.eszJ2B0a(this.TAG, "getCredentials");
        int i10 = 2;
        String str = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        if (!this.npciServices.eTQUrp()) {
            this._state.setValue(new MY3jR.C1888MY3jR("npciServices is not Connected", b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0));
            return;
        }
        O0DWnU.eszJ2B0a(this.TAG, "npci isConnected");
        List list = (List) new Gson().fromJson(mpinMetadata.getCredBlock(), new TypeToken<List<? extends UpiCredsAllowed>>() { // from class: net.one97.paytm.pluginupi.mpinForTransaction.viewmodel.StartMpinForTransactionViewModel$getCredentials$typeToken$1
        }.getType());
        if (mpinMetadata.getCredBlock().length() == 0) {
            this._state.setValue(new MY3jR.C1888MY3jR("credBlock is Empty", str, i10, b14 == true ? 1 : 0));
            return;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            this._state.setValue(new MY3jR.C1888MY3jR("credBlock is not proper json", b13 == true ? 1 : 0, i10, b12 == true ? 1 : 0));
            return;
        }
        final String txnId = mpinMetadata.getTxnId();
        if (txnId == null) {
            txnId = ZTkvew3.fIz14cTt();
        }
        p479pk.AAnYcst aAnYcst = p479pk.AAnYcst.eszJ2B0a;
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(mpinMetadata.getAmount());
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "convertToTwoPlaces(...)");
        String payeeAddress = mpinMetadata.getPayeeAddress();
        String payerAddress = mpinMetadata.getPayerAddress();
        String payeeName = mpinMetadata.getPayeeName();
        String comment = mpinMetadata.getComment();
        String maskedAccountNumber = bank.getMaskedAccountNumber();
        final Handler handler = new Handler();
        aAnYcst.dUI84(context, strOsx7Pl0E, payeeAddress, payerAddress, payeeName, comment, maskedAccountNumber, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.pluginupi.mpinForTransaction.viewmodel.StartMpinForTransactionViewModel$getCredentials$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                super.onReceiveResult(resultCode, resultData);
                O0DWnU.eszJ2B0a(this.njNibPNp.TAG, "getProfileCredential onReceiveResult resultCode: " + resultCode);
                StartMpinForTransactionViewModel startMpinForTransactionViewModel = this.njNibPNp;
                Context context2 = context;
                String str2 = txnId;
                Intrinsics.checkNotNull(str2);
                startMpinForTransactionViewModel.hk3cm(context2, resultData, str2);
            }
        }), CollectionsKt.arrayListOf(txnId), mpinMetadata.getMcc(), null, null, upiToken, list, bank.getName(), CollectionsKt.arrayListOf(NUIvmoc.Pay.getType()), null, mpinMetadata.getVerifiedMerchant(), listKeys);
    }

    public final void vZ7b2(Context context, XR9Xco mpinMetadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mpinMetadata, "mpinMetadata");
        net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(this.upiPluginCommonRepository, new LNd998w(context, mpinMetadata), "", "", null, 8, null);
    }
}
