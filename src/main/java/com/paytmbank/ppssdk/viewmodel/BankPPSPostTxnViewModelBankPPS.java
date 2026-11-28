package com.paytmbank.ppssdk.viewmodel;

import M8.AAnYcst;
import M8.AX5tPR;
import M8.DfHk7;
import M8.FkAZ9SA;
import M8.HhNhs;
import M8.I6nB5EO;
import M8.KpPYc30;
import M8.LNd998w;
import M8.LWoSaCGL;
import M8.OeX8efFe;
import M8.PGzD6265;
import M8.PH21eun;
import M8.PYjlD;
import M8.X6H9XP;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CuakH3s9;
import com.paytmbank.ppssdk.C2;
import com.paytmbank.ppssdk.model.BankMTPPSMandateInfoDataModel;
import com.paytmbank.ppssdk.model.BankMTPPSMandateItemList;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareReceipt;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.ppssdk.s;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 D2\u00020\u0001:\u0001EB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f0\nj\f\u0012\b\u0012\u00060\u000bj\u0002`\f`\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f0\nj\f\u0012\b\u0012\u00060\u000bj\u0002`\f`\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013J1\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u001fH\u0086@¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020\u00112\n\u0010$\u001a\u00060\"j\u0002`#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0011H\u0014¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R$\u0010+\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\b?\u0010@R\u001e\u0010A\u001a\f\u0012\b\u0012\u00060\"j\u0002`#018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00104R!\u0010B\u001a\f\u0012\b\u0012\u00060\"j\u0002`#058\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bC\u00109¨\u0006F"}, d2 = {"Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnViewModelBankPPS;", "Lcom/paytmbank/ppssdk/s;", "LM8/HhNhs;", "bankPPSUserRegisteredOnWhatsAppUseCase", "LM8/KpPYc30;", "bankPPSDownloadFileUseCase", "<init>", "(LM8/HhNhs;LM8/KpPYc30;)V", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "model", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lcom/paytmbank/ppssdk/libalias/MTPPSStoreFrontView;", "Lkotlin/collections/ArrayList;", "getBaseVCCustomViewListV2", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)Ljava/util/ArrayList;", "getViewListV1", "", "startAnimationFileDownload", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startSuccessAnimationFileDownload", "startProcessingThemeJsonDownload", "Landroidx/fragment/app/FragmentActivity;", "activity", "data", "Landroid/view/View;", SFConstants.VIEW, "Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;", "bankPPSShareReceipt", "sharePaymentScreenShot", "(Landroidx/fragment/app/FragmentActivity;Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;Landroid/view/View;Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;)V", "Lcom/paytmbank/ppssdk/C2;", "callCheckUserRegisteredOnWhatsAppApi", "(Lcom/paytmbank/ppssdk/C2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "Lcom/paytmbank/ppssdk/libalias/MTPPSSanitizedResponseModel;", "sanitizedResponseModel", "updateStoreFrontResponse", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "onCleared", "()V", "LM8/HhNhs;", "LM8/KpPYc30;", "bankPPSShareMediaFlowModel", "Lcom/paytmbank/ppssdk/C2;", "getBankPPSShareMediaFlowModel", "()Lcom/paytmbank/ppssdk/C2;", "setBankPPSShareMediaFlowModel", "(Lcom/paytmbank/ppssdk/C2;)V", "Lkotlinx/coroutines/flow/AliKj1I;", "LM8/IGmZk;", "_BankPPS_fileDownloadHelper", "Lkotlinx/coroutines/flow/AliKj1I;", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "bankPPSFileDownloadHelper", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getBankPPSFileDownloadHelper", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "LM8/LNd998w;", "_BankPPS_shareMediaFlowHelper", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "bankPPSShareMediaFlowHelper", "getBankPPSShareMediaFlowHelper", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "_storeFrontResponse", "storeFrontResponse", "getStoreFrontResponse", "Companion", "com/paytmbank/ppssdk/o2", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BankPPSPostTxnViewModelBankPPS extends s {
    public static final int $stable = 8;
    public static final OeX8efFe Companion = new OeX8efFe();
    public static final String TAG = "BankPPSPostTxnViewModelBankPPS";
    private final AliKj1I _BankPPS_fileDownloadHelper;
    private final SingleEventLiveData<LNd998w> _BankPPS_shareMediaFlowHelper;
    private final AliKj1I _storeFrontResponse;
    private final KpPYc30 bankPPSDownloadFileUseCase;
    private final Qq2TyU2J bankPPSFileDownloadHelper;
    private final SingleEventLiveData<LNd998w> bankPPSShareMediaFlowHelper;
    private C2 bankPPSShareMediaFlowModel;
    private final HhNhs bankPPSUserRegisteredOnWhatsAppUseCase;
    private final Qq2TyU2J storeFrontResponse;

    public BankPPSPostTxnViewModelBankPPS(HhNhs bankPPSUserRegisteredOnWhatsAppUseCase, KpPYc30 bankPPSDownloadFileUseCase) {
        Intrinsics.checkNotNullParameter(bankPPSUserRegisteredOnWhatsAppUseCase, "bankPPSUserRegisteredOnWhatsAppUseCase");
        Intrinsics.checkNotNullParameter(bankPPSDownloadFileUseCase, "bankPPSDownloadFileUseCase");
        this.bankPPSUserRegisteredOnWhatsAppUseCase = bankPPSUserRegisteredOnWhatsAppUseCase;
        this.bankPPSDownloadFileUseCase = bankPPSDownloadFileUseCase;
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._BankPPS_fileDownloadHelper = aliKj1IAXYSYCVY;
        this.bankPPSFileDownloadHelper = aliKj1IAXYSYCVY;
        SingleEventLiveData<LNd998w> singleEventLiveData = new SingleEventLiveData<>();
        this._BankPPS_shareMediaFlowHelper = singleEventLiveData;
        this.bankPPSShareMediaFlowHelper = singleEventLiveData;
        AliKj1I aliKj1IAXYSYCVY2 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._storeFrontResponse = aliKj1IAXYSYCVY2;
        this.storeFrontResponse = aliKj1IAXYSYCVY2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object callCheckUserRegisteredOnWhatsAppApi(C2 c10, Continuation<? super Unit> continuation) {
        X6H9XP x6h9xp;
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS;
        if (continuation instanceof X6H9XP) {
            x6h9xp = (X6H9XP) continuation;
            int i10 = x6h9xp.f419d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                x6h9xp.f419d = i10 - Integer.MIN_VALUE;
            } else {
                x6h9xp = new X6H9XP(this, continuation);
            }
        } else {
            x6h9xp = new X6H9XP(this, continuation);
        }
        Object objAXYSYCVY = x6h9xp.f417b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = x6h9xp.f419d;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            String str = c10.vo5p9AUA;
            if (str != null) {
                HhNhs hhNhs = this.bankPPSUserRegisteredOnWhatsAppUseCase;
                x6h9xp.f416a = this;
                x6h9xp.f419d = 1;
                objAXYSYCVY = ((AAnYcst) hhNhs.eszJ2B0a).aXYSYCVY(str);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bankPPSPostTxnViewModelBankPPS = this;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bankPPSPostTxnViewModelBankPPS = x6h9xp.f416a;
        ResultKt.throwOnFailure(objAXYSYCVY);
        if (((Boolean) objAXYSYCVY).booleanValue()) {
            bankPPSPostTxnViewModelBankPPS._BankPPS_shareMediaFlowHelper.postValue(new LWoSaCGL(bankPPSPostTxnViewModelBankPPS.bankPPSShareMediaFlowModel));
        } else {
            bankPPSPostTxnViewModelBankPPS._BankPPS_shareMediaFlowHelper.postValue(new PH21eun(bankPPSPostTxnViewModelBankPPS.bankPPSShareMediaFlowModel));
        }
        return Unit.INSTANCE;
    }

    public final Qq2TyU2J getBankPPSFileDownloadHelper() {
        return this.bankPPSFileDownloadHelper;
    }

    public final SingleEventLiveData<LNd998w> getBankPPSShareMediaFlowHelper() {
        return this.bankPPSShareMediaFlowHelper;
    }

    public final C2 getBankPPSShareMediaFlowModel() {
        return this.bankPPSShareMediaFlowModel;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:66:0x00df  */
    /* JADX WARN: Code duplicated, block: B:90:0x014e  */
    public final ArrayList<View> getBaseVCCustomViewListV2(BankPPSPostTransactionUIDataModel model) {
        BankMTPPSMandateInfoDataModel mandateInfo;
        BankMTPPSMandateInfoDataModel mandateInfo2;
        BankMTPPSMandateInfoDataModel mandateInfo3;
        BankPPSTxnMeta bankPPSTxnMeta;
        ArrayList<View> arrayList = new ArrayList<>();
        BankPPSUITheme bankPPSUITheme = (model == null || (bankPPSTxnMeta = model.getBankPPSTxnMeta()) == null) ? null : bankPPSTxnMeta.getBankPPSUITheme();
        int i10 = bankPPSUITheme == null ? -1 : PYjlD.eszJ2B0a[bankPPSUITheme.ordinal()];
        if (i10 == 1) {
            View view = new View("custom");
            SFJsonObject sFJsonObject = new SFJsonObject();
            sFJsonObject.put("custom_type", "custom-fail-primary-card");
            view.setProperties(new Properties(sFJsonObject));
            view.getStateMap().put("TXNSTATUS", model.getBankPPSTxnStatus());
            view.getStateMap().put(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING, Boolean.valueOf(model.isFdProcessing()));
            if (model.isFdProcessing()) {
                HashMap<Object, Object> stateMap = view.getStateMap();
                BankPPSTxnMeta bankPPSTxnMeta2 = model.getBankPPSTxnMeta();
                stateMap.put("TIMELINES_INFO", bankPPSTxnMeta2 != null ? bankPPSTxnMeta2.getTimeLine() : null);
            }
            arrayList.add(view);
            return arrayList;
        }
        if (i10 == 2) {
            View view2 = new View("custom");
            SFJsonObject sFJsonObject2 = new SFJsonObject();
            if ((model != null ? model.getMandateInfo() : null) == null) {
                sFJsonObject2.put("custom_type", "custom-primary-card");
            } else {
                ArrayList<BankMTPPSMandateItemList> itemList = (model == null || (mandateInfo = model.getMandateInfo()) == null) ? null : mandateInfo.getItemList();
                if (itemList == null || itemList.isEmpty()) {
                    sFJsonObject2.put("custom_type", "custom-primary-card");
                } else {
                    sFJsonObject2.put("custom_type", "mandate-primary-card");
                }
            }
            view2.setProperties(new Properties(sFJsonObject2));
            view2.getStateMap().put("TXNSTATUS", model.getBankPPSTxnStatus());
            view2.getStateMap().put(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING, Boolean.valueOf(model.isFdProcessing()));
            if (model.isFdProcessing()) {
                HashMap<Object, Object> stateMap2 = view2.getStateMap();
                BankPPSTxnMeta bankPPSTxnMeta3 = model.getBankPPSTxnMeta();
                stateMap2.put("TIMELINES_INFO", bankPPSTxnMeta3 != null ? bankPPSTxnMeta3.getTimeLine() : null);
            }
            View view3 = new View("custom");
            SFJsonObject sFJsonObject3 = new SFJsonObject();
            sFJsonObject3.put("custom_type", "custom-secondary-card");
            view3.setProperties(new Properties(sFJsonObject3));
            view3.getStateMap().put("TXNSTATUS", model.getBankPPSTxnStatus());
            view3.getStateMap().put(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING, Boolean.valueOf(model.isFdProcessing()));
            if (model.isFdProcessing()) {
                HashMap<Object, Object> stateMap3 = view3.getStateMap();
                BankPPSTxnMeta bankPPSTxnMeta4 = model.getBankPPSTxnMeta();
                stateMap3.put("TIMELINES_INFO", bankPPSTxnMeta4 != null ? bankPPSTxnMeta4.getTimeLine() : null);
            }
            arrayList.add(view2);
            arrayList.add(view3);
            return arrayList;
        }
        if (i10 == 3) {
            View view4 = new View("custom");
            SFJsonObject sFJsonObject4 = new SFJsonObject();
            if ((model != null ? model.getMandateInfo() : null) == null) {
                sFJsonObject4.put("custom_type", "custom-primary-card");
            } else {
                ArrayList<BankMTPPSMandateItemList> itemList2 = (model == null || (mandateInfo2 = model.getMandateInfo()) == null) ? null : mandateInfo2.getItemList();
                if (itemList2 == null || itemList2.isEmpty()) {
                    sFJsonObject4.put("custom_type", "custom-primary-card");
                } else {
                    sFJsonObject4.put("custom_type", "mandate-primary-card");
                }
            }
            view4.setProperties(new Properties(sFJsonObject4));
            view4.getStateMap().put("TXNSTATUS", model.getBankPPSTxnStatus());
            view4.getStateMap().put(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING, Boolean.valueOf(model.isFdProcessing()));
            if (model.isFdProcessing()) {
                HashMap<Object, Object> stateMap4 = view4.getStateMap();
                BankPPSTxnMeta bankPPSTxnMeta5 = model.getBankPPSTxnMeta();
                stateMap4.put("TIMELINES_INFO", bankPPSTxnMeta5 != null ? bankPPSTxnMeta5.getTimeLine() : null);
            }
            arrayList.add(view4);
            return arrayList;
        }
        View view5 = new View("custom");
        SFJsonObject sFJsonObject5 = new SFJsonObject();
        if ((model != null ? model.getMandateInfo() : null) == null) {
            sFJsonObject5.put("custom_type", "custom-primary-card");
        } else {
            ArrayList<BankMTPPSMandateItemList> itemList3 = (model == null || (mandateInfo3 = model.getMandateInfo()) == null) ? null : mandateInfo3.getItemList();
            if (itemList3 == null || itemList3.isEmpty()) {
                sFJsonObject5.put("custom_type", "custom-primary-card");
            } else {
                sFJsonObject5.put("custom_type", "mandate-primary-card");
            }
        }
        view5.setProperties(new Properties(sFJsonObject5));
        view5.getStateMap().put("TXNSTATUS", model != null ? model.getBankPPSTxnStatus() : null);
        view5.getStateMap().put(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING, model != null ? Boolean.valueOf(model.isFdProcessing()) : null);
        if (model != null && model.isFdProcessing()) {
            HashMap<Object, Object> stateMap5 = view5.getStateMap();
            BankPPSTxnMeta bankPPSTxnMeta6 = model.getBankPPSTxnMeta();
            stateMap5.put("TIMELINES_INFO", bankPPSTxnMeta6 != null ? bankPPSTxnMeta6.getTimeLine() : null);
        }
        arrayList.add(view5);
        return arrayList;
    }

    public final Qq2TyU2J getStoreFrontResponse() {
        return this.storeFrontResponse;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    public final ArrayList<View> getViewListV1(BankPPSPostTransactionUIDataModel model) {
        BankMTPPSMandateInfoDataModel mandateInfo;
        BankMTPPSMandateInfoDataModel mandateInfo2;
        BankMTPPSMandateInfoDataModel mandateInfo3;
        BankPPSTxnMeta bankPPSTxnMeta;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<BankMTPPSMandateItemList> itemList = null;
        BankPPSUITheme bankPPSUITheme = (model == null || (bankPPSTxnMeta = model.getBankPPSTxnMeta()) == null) ? null : bankPPSTxnMeta.getBankPPSUITheme();
        int i10 = bankPPSUITheme == null ? -1 : PYjlD.eszJ2B0a[bankPPSUITheme.ordinal()];
        if (i10 == 1) {
            arrayList.add(new View("custom-fail-primary-card"));
            return arrayList;
        }
        if (i10 == 2) {
            if ((model != null ? model.getMandateInfo() : null) == null) {
                arrayList.add(new View("custom-primary-card"));
            } else {
                if (model != null && (mandateInfo = model.getMandateInfo()) != null) {
                    itemList = mandateInfo.getItemList();
                }
                if (itemList == null || itemList.isEmpty()) {
                    arrayList.add(new View("custom-primary-card"));
                } else {
                    arrayList.add(new View("mandate-primary-card"));
                }
            }
            arrayList.add(new View("custom-secondary-card"));
            return arrayList;
        }
        if (i10 != 3) {
            if ((model != null ? model.getMandateInfo() : null) != null) {
                if (model != null && (mandateInfo3 = model.getMandateInfo()) != null) {
                    itemList = mandateInfo3.getItemList();
                }
                if (itemList != null && !itemList.isEmpty()) {
                    arrayList.add(new View("mandate-primary-card"));
                    return arrayList;
                }
            }
            arrayList.add(new View("custom-primary-card"));
            return arrayList;
        }
        if ((model != null ? model.getMandateInfo() : null) != null) {
            if (model != null && (mandateInfo2 = model.getMandateInfo()) != null) {
                itemList = mandateInfo2.getItemList();
            }
            if (itemList != null && !itemList.isEmpty()) {
                arrayList.add(new View("mandate-primary-card"));
                return arrayList;
            }
        }
        arrayList.add(new View("custom-primary-card"));
        return arrayList;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        C2 c10 = this.bankPPSShareMediaFlowModel;
        Uri uri = c10 != null ? c10.zYD7SXW6 : null;
        if (uri != null) {
            File file = new File(uri.toString());
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public final void setBankPPSShareMediaFlowModel(C2 c10) {
        this.bankPPSShareMediaFlowModel = c10;
    }

    public final void sharePaymentScreenShot(FragmentActivity activity, BankPPSPostTransactionUIDataModel data, android.view.View view, BankPPSShareReceipt bankPPSShareReceipt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        C2 shareMediaFlowModel = BankMTPpsUtils.INSTANCE.getShareMediaFlowModel(data, view, bankPPSShareReceipt);
        this.bankPPSShareMediaFlowModel = shareMediaFlowModel;
        if (shareMediaFlowModel != null) {
            if (shareMediaFlowModel.gmzPK == null) {
                BankPpsExtensions.showToast$default(BankPpsExtensions.INSTANCE, activity, DfHk7.bank_pps_error_something_went_wrong, 0, 2, (Object) null);
            } else if (PGzD6265.eszJ2B0a(shareMediaFlowModel, activity)) {
                Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new AX5tPR(this, shareMediaFlowModel, null), 2, null);
            } else {
                Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new I6nB5EO(this, null), 3, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (r6.emit(r2, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object startAnimationFileDownload(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof M8.QGXQfr23
            if (r0 == 0) goto L13
            r0 = r6
            M8.QGXQfr23 r0 = (M8.QGXQfr23) r0
            int r1 = r0.f357d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f357d = r1
            goto L18
        L13:
            M8.QGXQfr23 r0 = new M8.QGXQfr23
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f355b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f357d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L63
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS r2 = r0.f354a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            M8.KpPYc30 r6 = r5.bankPPSDownloadFileUseCase
            r0.f354a = r5
            r0.f357d = r4
            java.lang.Object r6 = r6.aXYSYCVY(r0)
            if (r6 != r1) goto L4a
            goto L62
        L4a:
            r2 = r5
        L4b:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L66
            kotlinx.coroutines.flow.AliKj1I r6 = r2._BankPPS_fileDownloadHelper
            M8.IGmZk r2 = M8.IGmZk.eszJ2B0a
            r4 = 0
            r0.f354a = r4
            r0.f357d = r3
            java.lang.Object r6 = r6.emit(r2, r0)
            if (r6 != r1) goto L63
        L62:
            return r1
        L63:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L66:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS.startAnimationFileDownload(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object startProcessingThemeJsonDownload(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public final Object startSuccessAnimationFileDownload(Continuation<? super Unit> continuation) {
        Object objEszJ2B0a = this.bankPPSDownloadFileUseCase.eszJ2B0a(continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public final void updateStoreFrontResponse(SanitizedResponseModel sanitizedResponseModel) {
        Intrinsics.checkNotNullParameter(sanitizedResponseModel, "sanitizedResponseModel");
        sanitizedResponseModel.getRvWidgets().size();
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new FkAZ9SA(this, sanitizedResponseModel, null), 3, null);
    }
}
