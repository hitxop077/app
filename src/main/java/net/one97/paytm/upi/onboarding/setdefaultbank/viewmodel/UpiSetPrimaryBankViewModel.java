package net.one97.paytm.upi.onboarding.setdefaultbank.viewmodel;

import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Wn.VVpVRy;
import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginSetPrimaryBankAccountDataModel;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.upi.onboarding.setdefaultbank.viewmodel.UpiSetPrimaryBankViewModel;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p023ak.MY3jR;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0016J+\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010 R\"\u0010,\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020@0D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010BR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020J0D8\u0006¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bN\u0010HR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001a0?8\u0006¢\u0006\f\n\u0004\bP\u0010B\u001a\u0004\bQ\u0010RR!\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001a0D8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010H¨\u0006X"}, d2 = {"Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "", "source", "LLk/MY3jR;", "upiPluginSetPrimaryBankRepo", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "upiPluginCommonRepository", "<init>", "(Landroid/app/Application;Ljava/lang/String;LLk/MY3jR;Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;)V", "Landroidx/fragment/app/Fragment;", "context", "", "bbHLTg0", "(Landroidx/fragment/app/Fragment;)V", "LMj/SFMiYa;", "selectedBank", "i8UtiT", "(LMj/SFMiYa;)V", "retry", "()V", "kHUok5hr", "pYrsb", Constants.EVENTS_BANK_NAME, "", "isSuccess", "errorCode", "fxjjp3L", "(Ljava/lang/String;ZLjava/lang/String;)V", "njNibPNp", "Ljava/lang/String;", "vo5p9AUA", "LLk/MY3jR;", "gmzPK", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "zYD7SXW6", RkpDetection.RKP_TAG, "xINpNt2d", "getPrimaryVpa", "()Ljava/lang/String;", "lLajV96G", "(Ljava/lang/String;)V", "primaryVpa", "fdmP9GD", "Z", "mO2eijT", "()Z", "lRish", "(Z)V", "isProfileDataReceived", "vskcqLTQ", "Landroid/app/Application;", "mApplication", "LMj/AXWzg4r;", "pz7TsV", "LMj/AXWzg4r;", "p5ixf7A", "()LMj/AXWzg4r;", "lAA5v0F", "(LMj/AXWzg4r;)V", "primaryBank2", "Landroidx/lifecycle/AfGFIA;", "Lmo/AAnYcst;", "dNE3s", "Landroidx/lifecycle/AfGFIA;", "_dataState", "Landroidx/lifecycle/ZKBAd;", "i2VlO", "Landroidx/lifecycle/ZKBAd;", "vZ7b2", "()Landroidx/lifecycle/ZKBAd;", "dataState", "Lmo/MY3jR;", "zigsCJW", "_modifyDefaultBank", "ca3iT", "hk3cm", "modifyDefaultBank", "bBHqyf", "get_retryTask", "()Landroidx/lifecycle/AfGFIA;", "_retryTask", "xnFvJEz", "Lkotlin/Lazy;", "t6NhO2", "retryTask", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetPrimaryBankViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final AfGFIA _retryTask;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final ZKBAd modifyDefaultBank;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final AfGFIA _dataState;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isProfileDataReceived;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final N1vNRFSd upiPluginCommonRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final ZKBAd dataState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String source;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public UpiSinglePspBankAccount primaryBank2;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lk.MY3jR upiPluginSetPrimaryBankRepo;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Application mApplication;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String primaryVpa;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy retryTask;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final AfGFIA _modifyDefaultBank;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ Ref.BooleanRef aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Comparator {
            public final /* synthetic */ UpiSetPrimaryBankViewModel njNibPNp;

            public MY3jR(UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel) {
                this.njNibPNp = upiSetPrimaryBankViewModel;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) obj;
                UpiSinglePspBankAccount primaryBank2 = this.njNibPNp.getPrimaryBank2();
                Boolean boolValueOf = Boolean.valueOf(!Intrinsics.areEqual(primaryBank2 != null ? primaryBank2.getDerivedAccRefId() : null, upiMultiPspBankAccount.getPrefferedAccRefId()));
                UpiMultiPspBankAccount upiMultiPspBankAccount2 = (UpiMultiPspBankAccount) obj2;
                UpiSinglePspBankAccount primaryBank3 = this.njNibPNp.getPrimaryBank2();
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(!Intrinsics.areEqual(primaryBank3 != null ? primaryBank3.getDerivedAccRefId() : null, upiMultiPspBankAccount2.getPrefferedAccRefId())));
            }
        }

        public AAnYcst(Ref.BooleanRef booleanRef) {
            this.aXYSYCVY = booleanRef;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiRespDetails upiRespDetails;
            UpiProfileDetail upiProfileDetail;
            ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
            UpiProfileDetail upiProfileDetail2;
            UpiProfileDetail upiProfileDetail3;
            List<UpiMultiPspBankAccount> multiPspBankAccountList;
            UpiProfileDetail upiProfileDetail4;
            UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, false, null, null, false, 0, 126, null));
            O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "getProfileData - onSuccess - responseReceived: " + this.aXYSYCVY.element);
            Ref.BooleanRef booleanRef = this.aXYSYCVY;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "getProfileData - onSuccess - model: !UpiProfileModel");
                UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, false, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(""), null, false, 0, 119, null));
                return;
            }
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
            if (StringsKt.equals(upiMultiPspProfileResponse.getStatus(), "SUCCESS", true) && StringsKt.equals("0", upiMultiPspProfileResponse.getRespCode(), true) && upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                UpiSinglePspBankAccount singlePspInstrumentByAccRefId = null;
                if ((upiRespDetails2 != null ? upiRespDetails2.getUpiProfileDetail() : null) != null) {
                    List<UpiMultiPspBankAccount> listEmptyList = CollectionsKt.emptyList();
                    UpiRespDetails upiRespDetails3 = upiMultiPspProfileResponse.getUpiRespDetails();
                    if (upiRespDetails3 != null && (upiProfileDetail3 = upiRespDetails3.getUpiProfileDetail()) != null && (multiPspBankAccountList = upiProfileDetail3.getMultiPspBankAccountList()) != null) {
                        UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel = UpiSetPrimaryBankViewModel.this;
                        for (UpiMultiPspBankAccount upiMultiPspBankAccount : multiPspBankAccountList) {
                            Boolean boolIsPrimary = upiMultiPspBankAccount.isPrimary();
                            if (boolIsPrimary != null && boolIsPrimary.booleanValue()) {
                                String prefferedAccRefId = upiMultiPspBankAccount.getPrefferedAccRefId();
                                if (prefferedAccRefId == null) {
                                    prefferedAccRefId = "";
                                }
                                UpiRespDetails upiRespDetails4 = upiMultiPspProfileResponse.getUpiRespDetails();
                                upiSetPrimaryBankViewModel.lAA5v0F((upiRespDetails4 == null || (upiProfileDetail4 = upiRespDetails4.getUpiProfileDetail()) == null) ? null : upiProfileDetail4.getSinglePspInstrumentByAccRefId(prefferedAccRefId));
                                String prefferedVpa = upiMultiPspBankAccount.getPrefferedVpa();
                                if (prefferedVpa == null) {
                                    prefferedVpa = "";
                                }
                                upiSetPrimaryBankViewModel.lLajV96G(prefferedVpa);
                            }
                            listEmptyList = multiPspBankAccountList;
                        }
                    }
                    if (UpiSetPrimaryBankViewModel.this.getPrimaryBank2() == null && (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (upiMultiPspBankAccounts = upiProfileDetail.getUpiMultiPspBankAccounts()) != null) {
                        UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel2 = UpiSetPrimaryBankViewModel.this;
                        if (upiMultiPspBankAccounts.size() > 0) {
                            String prefferedAccRefId2 = upiMultiPspBankAccounts.get(0).getPrefferedAccRefId();
                            if (prefferedAccRefId2 == null) {
                                prefferedAccRefId2 = "";
                            }
                            UpiRespDetails upiRespDetails5 = upiMultiPspProfileResponse.getUpiRespDetails();
                            if (upiRespDetails5 != null && (upiProfileDetail2 = upiRespDetails5.getUpiProfileDetail()) != null) {
                                singlePspInstrumentByAccRefId = upiProfileDetail2.getSinglePspInstrumentByAccRefId(prefferedAccRefId2);
                            }
                            upiSetPrimaryBankViewModel2.lAA5v0F(singlePspInstrumentByAccRefId);
                            String prefferedVpa2 = upiMultiPspBankAccounts.get(0).getPrefferedVpa();
                            upiSetPrimaryBankViewModel2.lLajV96G(prefferedVpa2 != null ? prefferedVpa2 : "");
                        }
                    }
                    if (listEmptyList.isEmpty()) {
                        O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "[UpiSelectDefaultBankViewModel] getProfileData - onSuccess - bankList: isNullOrEmpty");
                        UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, false, null, "no_casa_banks", false, 0, 111, null));
                        return;
                    }
                    List listSortedWith = CollectionsKt.sortedWith(listEmptyList, new MY3jR(UpiSetPrimaryBankViewModel.this));
                    UpiSetPrimaryBankViewModel.this.lRish(true);
                    O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "[UpiSelectDefaultBankViewModel] getProfileData - onSuccess - bankList: " + listSortedWith.size());
                    UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, listSortedWith, false, null, null, false, 1, 61, null));
                    return;
                }
            }
            O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "getProfileData - onSuccess - status: !SUCCESS");
            UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, false, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(""), null, false, 0, 119, null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String str;
            UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, false, null, null, false, 0, 126, null));
            O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "getProfileData - error - responseReceived: " + this.aXYSYCVY.element);
            Ref.BooleanRef booleanRef = this.aXYSYCVY;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            if ((n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) == null || !n1vNRFSd.getmErrorCode().equals(p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
                if ((n1vNRFSd != null ? n1vNRFSd.getmErrorType() : null) == null || !n1vNRFSd.getmErrorType().equals(NetworkCustomError.ErrorType.NoConnectionError)) {
                    if (!Lx1jI.uYRSwDm(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null)) {
                        UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, false, n1vNRFSd, null, false, 0, 119, null));
                        return;
                    }
                    O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "getProfileData - onError - Authentication Error");
                    Application application = UpiSetPrimaryBankViewModel.this.mApplication;
                    String str2 = UpiSetPrimaryBankViewModel.this.source;
                    if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                        str = "";
                    }
                    Qq2TyU2J.ivfTYNl(application, "change_primary_bank_bottom_sheet", "error_loaded", CollectionsKt.arrayListOf(str2, "", str), "", "/change_primary_bank_bottom_sheet", "");
                    UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(true, null, false, null, null, true, 0, 94, null));
                    return;
                }
            }
            String str3 = UpiSetPrimaryBankViewModel.this.TAG;
            String str4 = n1vNRFSd.getmErrorCode();
            if (str4 == null) {
                str4 = "";
            }
            NetworkCustomError.ErrorType errorType = n1vNRFSd.getmErrorType();
            O0DWnU.eszJ2B0a(str3, "getProfileData - onError - noNetwork Error code: " + str4 + " type: " + (errorType != null ? errorType : ""));
            UpiSetPrimaryBankViewModel.this._dataState.setValue(new p393mo.AAnYcst(false, null, true, null, null, false, 0, 123, null));
            UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, null, false, true, false, false, 223, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public final /* synthetic */ UpiMultiPspBankAccount aXYSYCVY;
        public final /* synthetic */ Ref.ObjectRef eLbhX59K;

        public MY3jR(UpiMultiPspBankAccount upiMultiPspBankAccount, Ref.ObjectRef objectRef) {
            this.aXYSYCVY = upiMultiPspBankAccount;
            this.eLbhX59K = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginSetPrimaryBankAccountDataModel)) {
                O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "changeDefaultBank - setDefaultAccount onSuccess - response: !BaseUpiResponse");
                UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), false, false, false, false, 247, null));
                return;
            }
            UpiPluginSetPrimaryBankAccountDataModel upiPluginSetPrimaryBankAccountDataModel = (UpiPluginSetPrimaryBankAccountDataModel) sFMiYa;
            if ((Intrinsics.areEqual(upiPluginSetPrimaryBankAccountDataModel.getStatus(), "SUCCESS") && Intrinsics.areEqual("0", upiPluginSetPrimaryBankAccountDataModel.getRespCode())) || (Intrinsics.areEqual(upiPluginSetPrimaryBankAccountDataModel.getStatus(), "FAILURE") && Intrinsics.areEqual("INT-1345", upiPluginSetPrimaryBankAccountDataModel.getRespCode()))) {
                O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "changeDefaultBank - setDefaultAccount onSuccess - response: isSuccess");
                UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel = UpiSetPrimaryBankViewModel.this;
                String name = this.aXYSYCVY.getName();
                UpiSetPrimaryBankViewModel.xaBTL6e(upiSetPrimaryBankViewModel, name == null ? "NA" : name, true, null, 4, null);
                UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, true, (String) this.eLbhX59K.element, null, false, false, false, false, 249, null));
                return;
            }
            O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "changeDefaultBank - setDefaultAccount onSuccess - response: !isSuccess");
            UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel2 = UpiSetPrimaryBankViewModel.this;
            String name2 = this.aXYSYCVY.getName();
            upiSetPrimaryBankViewModel2.fxjjp3L(name2 != null ? name2 : "NA", false, upiPluginSetPrimaryBankAccountDataModel.getRespCode());
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(upiPluginSetPrimaryBankAccountDataModel.getRespMessage());
            UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, n1vNRFSd, false, false, false, false, 247, null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String str;
            O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "changeDefaultBank - setDefaultAccount onError");
            String str2 = "";
            if ((n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) == null || !n1vNRFSd.getmErrorCode().equals(p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
                if ((n1vNRFSd != null ? n1vNRFSd.getmErrorType() : null) == null || !n1vNRFSd.getmErrorType().equals(NetworkCustomError.ErrorType.NoConnectionError)) {
                    if (n1vNRFSd != null && (str = n1vNRFSd.getmErrorCode()) != null) {
                        str2 = str;
                    }
                    UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel = UpiSetPrimaryBankViewModel.this;
                    String name = this.aXYSYCVY.getName();
                    if (name == null) {
                        name = "NA";
                    }
                    upiSetPrimaryBankViewModel.fxjjp3L(name, false, str2);
                    if (!Lx1jI.uYRSwDm(str2)) {
                        UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, n1vNRFSd, false, false, false, false, 247, null));
                        return;
                    } else {
                        O0DWnU.eszJ2B0a(UpiSetPrimaryBankViewModel.this.TAG, "changeDefaultBank - onError - Authentication Error");
                        UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(true, false, null, null, false, false, true, false, 190, null));
                        return;
                    }
                }
            }
            String str3 = UpiSetPrimaryBankViewModel.this.TAG;
            String str4 = n1vNRFSd.getmErrorCode();
            if (str4 == null) {
                str4 = "";
            }
            NetworkCustomError.ErrorType errorType = n1vNRFSd.getmErrorType();
            NetworkCustomError.ErrorType errorType2 = str2;
            if (errorType != null) {
                errorType2 = errorType;
            }
            O0DWnU.eszJ2B0a(str3, "changeDefaultBank - onError - noNetwork Error code: " + str4 + fhlIYZ.ZMjhfyl + errorType2);
            UpiSetPrimaryBankViewModel.this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, null, false, true, false, false, 223, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiSetPrimaryBankViewModel(Application application, String source, Lk.MY3jR upiPluginSetPrimaryBankRepo, N1vNRFSd upiPluginCommonRepository) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(upiPluginSetPrimaryBankRepo, "upiPluginSetPrimaryBankRepo");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        this.source = source;
        this.upiPluginSetPrimaryBankRepo = upiPluginSetPrimaryBankRepo;
        this.upiPluginCommonRepository = upiPluginCommonRepository;
        this.TAG = "UpiPluginSetPrimaryBankViewModelTAG";
        this.primaryVpa = "";
        this.mApplication = getApplication();
        AfGFIA afGFIA = new AfGFIA(new p393mo.AAnYcst(false, null, false, null, null, false, 0, 127, null));
        this._dataState = afGFIA;
        this.dataState = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA(new p393mo.MY3jR(false, false, null, null, false, false, false, false, 255, null));
        this._modifyDefaultBank = afGFIA2;
        this.modifyDefaultBank = afGFIA2;
        this._retryTask = new AfGFIA();
        this.retryTask = LazyKt.lazy(new Function0() { // from class: no.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiSetPrimaryBankViewModel.zY0gbzI(this.njNibPNp);
            }
        });
    }

    public static /* synthetic */ void xaBTL6e(UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        upiSetPrimaryBankViewModel.fxjjp3L(str, z10, str2);
    }

    public static final AfGFIA zY0gbzI(UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel) {
        return upiSetPrimaryBankViewModel._retryTask;
    }

    public static final Unit znIff(UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel, p023ak.MY3jR status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.qLLw0g()) {
            O0DWnU.eszJ2B0a(upiSetPrimaryBankViewModel.TAG, "initialCheck - fetchCurrentStatus - status: NewUserOnboarding");
            upiSetPrimaryBankViewModel.pYrsb();
        } else {
            O0DWnU.eszJ2B0a(upiSetPrimaryBankViewModel.TAG, "initialCheck - fetchCurrentStatus - status: getProfileData");
            upiSetPrimaryBankViewModel.pYrsb();
        }
        return Unit.INSTANCE;
    }

    public final void bbHLTg0(Fragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this._dataState.setValue(new p393mo.AAnYcst(true, null, false, null, null, false, 0, 126, null));
        if (Gyx10a.sVizei(this.mApplication)) {
            VVpVRy.eLbhX59K(VVpVRy.eszJ2B0a, null, context, new Function1() { // from class: no.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiSetPrimaryBankViewModel.znIff(this.njNibPNp, (MY3jR) obj);
                }
            }, 1, null);
        } else {
            this._dataState.setValue(new p393mo.AAnYcst(false, null, false, null, null, false, 0, 126, null));
            this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, null, false, true, false, false, 223, null));
        }
    }

    public final void fxjjp3L(String bankName, boolean isSuccess, String errorCode) {
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(this.source, isSuccess ? "success" : "failure ");
        if (isSuccess) {
            arrayListArrayListOf.add("");
        } else {
            if (errorCode == null) {
                errorCode = "";
            }
            arrayListArrayListOf.add(errorCode);
        }
        arrayListArrayListOf.add(bankName);
        Qq2TyU2J.ivfTYNl(this.mApplication, "change_primary_bank_bottom_sheet", "change_primary_response", arrayListArrayListOf, "", "/change_primary_bank_bottom_sheet", "");
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final ZKBAd getModifyDefaultBank() {
        return this.modifyDefaultBank;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, java.lang.String] */
    public final void i8UtiT(UpiMultiPspBankAccount selectedBank) {
        List listEmptyList;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(selectedBank, "selectedBank");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = selectedBank.getBank() + " " + selectedBank.getDisplayAccountNumber();
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = selectedBank.getPspWiseLinkedDetails();
        if (pspWiseLinkedDetails == null || (setKeySet = pspWiseLinkedDetails.keySet()) == null || (listEmptyList = CollectionsKt.toList(setKeySet)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        O0DWnU.eszJ2B0a("UPI_OB", "[SetDefaultBottomSheet] accrefIds = " + listEmptyList.size());
        O0DWnU.eszJ2B0a(this.TAG, "changeDefaultBank - bankDetails: " + objectRef.element);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) objectRef.element, '-', 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            StringBuilder sb2 = new StringBuilder((String) objectRef.element);
            sb2.insert(iIndexOf$default + 1, ' ');
            objectRef.element = sb2.toString();
        }
        String prefferedAccRefId = selectedBank.getPrefferedAccRefId();
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.primaryBank2;
        if (Intrinsics.areEqual(prefferedAccRefId, upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getDerivedAccRefId() : null)) {
            if (UpiGTMLoader.pv6OM().oZ7qYn()) {
                this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, (String) objectRef.element, null, true, false, false, Intrinsics.areEqual(selectedBank.getIfsc(), UpiGTMLoader.pv6OM().nhkrxQ()), 107, null));
                return;
            } else {
                this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, (String) objectRef.element, null, true, false, false, false, CJRWalletConstants.BALANCE_INSUFFICIENT, null));
                return;
            }
        }
        this._modifyDefaultBank.setValue(new p393mo.MY3jR(true, false, null, null, false, false, false, false, 254, null));
        if (Gyx10a.sVizei(this.mApplication)) {
            this.upiPluginSetPrimaryBankRepo.zDWsfFRp(new MY3jR(selectedBank, objectRef), listEmptyList);
        } else {
            this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, null, false, true, false, false, 223, null));
        }
    }

    public final void kHUok5hr() {
        O0DWnU.eszJ2B0a(this.TAG, "reset retry");
        this._retryTask.setValue(Boolean.FALSE);
    }

    public final void lAA5v0F(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.primaryBank2 = upiSinglePspBankAccount;
    }

    public final void lLajV96G(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryVpa = str;
    }

    public final void lRish(boolean z10) {
        this.isProfileDataReceived = z10;
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final boolean getIsProfileDataReceived() {
        return this.isProfileDataReceived;
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final UpiSinglePspBankAccount getPrimaryBank2() {
        return this.primaryBank2;
    }

    public final void pYrsb() {
        this._dataState.setValue(new p393mo.AAnYcst(true, null, false, null, null, false, 0, 126, null));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (Gyx10a.sVizei(this.mApplication)) {
            this.upiPluginCommonRepository.oZ7qYn(new AAnYcst(booleanRef), "", "");
            return;
        }
        this._dataState.setValue(new p393mo.AAnYcst(false, null, false, null, null, false, 0, 126, null));
        this._dataState.setValue(new p393mo.AAnYcst(false, null, true, null, null, false, 0, 123, null));
        this._modifyDefaultBank.setValue(new p393mo.MY3jR(false, false, null, null, false, true, false, false, 223, null));
    }

    public final void retry() {
        O0DWnU.eszJ2B0a(this.TAG, "retry");
        this._retryTask.setValue(Boolean.TRUE);
    }

    public final ZKBAd t6NhO2() {
        return (ZKBAd) this.retryTask.getValue();
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final ZKBAd getDataState() {
        return this.dataState;
    }
}
