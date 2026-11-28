package net.one97.paytm.pluginupi.onboarding.viewmodel;

import Hj.JQAVH;
import Lj.UpiPluginDeleteBankDataModel;
import Lj.UpiPluginSetDefaultBankDataModel;
import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.VI3TfJlk;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginSmartTransferReponse;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.YcaGN;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00130\u0012¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010 \u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001f0\u001f0\u00130\u0012¢\u0006\u0004\b \u0010\u0017J\u001d\u0010#\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b#\u0010$J)\u0010'\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0006\u0012\u0004\u0018\u00010&0\u001f0\u00130\u0012¢\u0006\u0004\b'\u0010\u0017J#\u0010)\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\u0006\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001f0\u00130\u0012¢\u0006\u0004\b+\u0010\u0017J\r\u0010,\u001a\u00020\u000f¢\u0006\u0004\b,\u0010\u0011J\u001d\u0010/\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u000eJ\r\u00102\u001a\u00020\u000f¢\u0006\u0004\b2\u0010\u0011J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u0010\u0011J\u0015\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u0015¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0015¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000f¢\u0006\u0004\b9\u0010\u0011J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\b\u0010:\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010I\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u00108\"\u0004\bH\u00106R\"\u0010P\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\\\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010RR\u0016\u0010`\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010FR\u0016\u0010b\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010FR\u0014\u0010d\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\bc\u0010KR\u001a\u0010g\u001a\u00020\u00188\u0006X\u0086D¢\u0006\f\n\u0004\be\u0010K\u001a\u0004\bf\u0010MR&\u0010j\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR8\u0010l\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001f0\u001f0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010iR0\u0010n\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0006\u0012\u0004\u0018\u00010&0\u001f0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010iR0\u0010p\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001f0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010iR \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010iR#\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0\u00130t8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lnet/one97/paytm/pluginupi/onboarding/viewmodel/UpiPluginMblCongratsViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "upiProfileRepository", "Lnk/MY3jR;", "upiPluginMapperSeedingRepository", "Luk/AAnYcst;", "upiRegistrationRepository", "Landroid/content/Context;", "context", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;Lnk/MY3jR;Luk/AAnYcst;Landroid/content/Context;)V", "", "lLajV96G", "()Z", "", "fxjjp3L", "()V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/pluginupi/common/utils/YcaGN;", "", "LMj/AXWzg4r;", "rOicYIrx", "()Landroidx/lifecycle/AfGFIA;", "", "accountRefIds", "", "newPosition", "oldPosition", "i8UtiT", "(Ljava/util/List;II)V", "Lkotlin/Pair;", "znIff", "prefereneKey", "value", "nTsRtF9", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/O0DWnU;", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "vtWRdB6", "position", "p5ixf7A", "(Ljava/util/List;I)V", "mO2eijT", "dQccS3", "flowName", "screenName", "lRish", "(Ljava/lang/String;Ljava/lang/String;)Z", "vZ7b2", "hk3cm", "cS1hSU", "upiPluginBankAccount", "lJEvO", "(LMj/AXWzg4r;)V", "lAA5v0F", "()LMj/AXWzg4r;", "aaT6EaG", HicDZW.KEY_ACC_REF_ID, "t6NhO2", "(Ljava/lang/String;)Ljava/util/List;", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "vo5p9AUA", "Lnk/MY3jR;", "gmzPK", "Luk/AAnYcst;", "zYD7SXW6", "Landroid/content/Context;", "xINpNt2d", "LMj/AXWzg4r;", "kHUok5hr", "hOufK", "primaryBank", "fdmP9GD", "Ljava/lang/String;", "zY0gbzI", "()Ljava/lang/String;", "m8rcW6", "(Ljava/lang/String;)V", "primaryVpa", "vskcqLTQ", "Ljava/util/List;", "pYrsb", "()Ljava/util/List;", "rGuJugJ", "(Ljava/util/List;)V", "allAccountList", "", "pz7TsV", "J", "lastClickTime", "LMj/SFMiYa;", "dNE3s", "upiMultiPspBankAccount", "i2VlO", "previousBank", "zigsCJW", "selectedBank", "ca3iT", "UPI_DEFAULT_BANK_PAGE_API_TAG", "bBHqyf", "xaBTL6e", "SMART_ACCOUNT_SELECTION", "xnFvJEz", "Landroidx/lifecycle/AfGFIA;", "profile", "cOkM2", "setDefaultAccount", "sRtu3PUY", "smartTransferPreference", "ytgMq", "deleteBank", "Llk/MY3jR;", "lw3QOa", "_commonMapper", "Landroidx/lifecycle/ZKBAd;", "qLTwSRg", "Landroidx/lifecycle/ZKBAd;", "bbHLTg0", "()Landroidx/lifecycle/ZKBAd;", "commonMapper", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginMblCongratsViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final String SMART_ACCOUNT_SELECTION;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final AfGFIA setDefaultAccount;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final String UPI_DEFAULT_BANK_PAGE_API_TAG;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public List upiMultiPspBankAccount;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String primaryVpa;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p630uk.AAnYcst upiRegistrationRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public UpiSinglePspBankAccount previousBank;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final AfGFIA _commonMapper;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final GU39Hcg upiProfileRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public long lastClickTime;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final ZKBAd commonMapper;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final AfGFIA smartTransferPreference;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final p420nk.MY3jR upiPluginMapperSeedingRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public List allAccountList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public UpiSinglePspBankAccount primaryBank;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final AfGFIA profile;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final AfGFIA deleteBank;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public UpiSinglePspBankAccount selectedBank;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p296jk.MY3jR {
        public AAnYcst() {
        }

        @Override // p296jk.MY3jR
        public void aXYSYCVY(p358lk.MY3jR commonMapperDataPlugin) {
            Intrinsics.checkNotNullParameter(commonMapperDataPlugin, "commonMapperDataPlugin");
            if (commonMapperDataPlugin.isSuccess()) {
                UpiPluginMblCongratsViewModel.this._commonMapper.setValue(YcaGN.MY3jR.osx7Pl0E(YcaGN.ivfTYNl, commonMapperDataPlugin, false, 2, null));
            } else {
                UpiPluginMblCongratsViewModel.this._commonMapper.setValue(new YcaGN(VI3TfJlk.ERROR, null, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(commonMapperDataPlugin.getRespCode(), commonMapperDataPlugin.getRespMessage()), false, 8, null));
            }
        }

        @Override // p296jk.MY3jR
        public void eszJ2B0a(JQAVH status, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            Intrinsics.checkNotNullParameter(status, "status");
            UpiPluginMblCongratsViewModel.this._commonMapper.setValue(new YcaGN(VI3TfJlk.ERROR, null, n1vNRFSd, false, 8, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public LNd998w() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            List listEmptyList;
            List<UpiSinglePspBankAccount> listEmptyList2;
            UpiProfileDetail upiProfileDetail;
            UpiSinglePspBankAccount primaryInstrument;
            String vpa;
            UpiProfileDetail upiProfileDetail2;
            UpiProfileDetail upiProfileDetail3;
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                UpiPluginMblCongratsViewModel.this.profile.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, null, false, 2, null));
                return;
            }
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
            if (StringsKt.equals(upiMultiPspProfileResponse.getStatus(), "SUCCESS", true) && StringsKt.equals("0", upiMultiPspProfileResponse.getRespCode(), true) && upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                if ((upiRespDetails != null ? upiRespDetails.getUpiProfileDetail() : null) != null) {
                    UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel = UpiPluginMblCongratsViewModel.this;
                    UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                    if (upiRespDetails2 == null || (upiProfileDetail3 = upiRespDetails2.getUpiProfileDetail()) == null || (listEmptyList = upiProfileDetail3.getUpiMultiPspBankAccounts()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    upiPluginMblCongratsViewModel.upiMultiPspBankAccount = listEmptyList;
                    UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel2 = UpiPluginMblCongratsViewModel.this;
                    UpiRespDetails upiRespDetails3 = upiMultiPspProfileResponse.getUpiRespDetails();
                    if (upiRespDetails3 == null || (upiProfileDetail2 = upiRespDetails3.getUpiProfileDetail()) == null || (listEmptyList2 = upiProfileDetail2.getSinglePspInstrumentList()) == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    upiPluginMblCongratsViewModel2.rGuJugJ(listEmptyList2);
                    UpiRespDetails upiRespDetails4 = upiMultiPspProfileResponse.getUpiRespDetails();
                    if (upiRespDetails4 != null && (upiProfileDetail = upiRespDetails4.getUpiProfileDetail()) != null && (primaryInstrument = upiProfileDetail.getPrimaryInstrument()) != null) {
                        UpiPluginMblCongratsViewModel upiPluginMblCongratsViewModel3 = UpiPluginMblCongratsViewModel.this;
                        upiPluginMblCongratsViewModel3.hOufK(primaryInstrument);
                        UpiBankPspDetail pspLinkedAccount = primaryInstrument.getPspLinkedAccount();
                        if (pspLinkedAccount == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                            vpa = "";
                        }
                        upiPluginMblCongratsViewModel3.m8rcW6(vpa);
                        upiPluginMblCongratsViewModel3.selectedBank = primaryInstrument;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (UpiSinglePspBankAccount upiSinglePspBankAccount : UpiPluginMblCongratsViewModel.this.pYrsb()) {
                        if (Intrinsics.areEqual(upiSinglePspBankAccount.isPrimary(), Boolean.TRUE)) {
                            upiSinglePspBankAccount.setSelected(true);
                            arrayList.add(upiSinglePspBankAccount);
                        } else {
                            arrayList.add(upiSinglePspBankAccount);
                        }
                    }
                    UpiPluginMblCongratsViewModel.this.profile.setValue(YcaGN.MY3jR.osx7Pl0E(YcaGN.ivfTYNl, CollectionsKt.toList(arrayList), false, 2, null));
                    return;
                }
            }
            UpiPluginMblCongratsViewModel.this.profile.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, null, false, 2, null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiPluginMblCongratsViewModel.this.profile.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GU39Hcg.MY3jR {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;

        public MY3jR(int i10, int i11) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginSetDefaultBankDataModel)) {
                UpiPluginMblCongratsViewModel.this.setDefaultAccount.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, null, false, 2, null));
                return;
            }
            UpiPluginSetDefaultBankDataModel upiPluginSetDefaultBankDataModel = (UpiPluginSetDefaultBankDataModel) sFMiYa;
            if ((!Intrinsics.areEqual(upiPluginSetDefaultBankDataModel.getStatus(), "SUCCESS") || !Intrinsics.areEqual("0", upiPluginSetDefaultBankDataModel.getRespCode())) && (!Intrinsics.areEqual(upiPluginSetDefaultBankDataModel.getStatus(), "FAILURE") || !Intrinsics.areEqual("INT-1345", upiPluginSetDefaultBankDataModel.getRespCode()))) {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setAlertMessage(upiPluginSetDefaultBankDataModel.getRespMessage());
                UpiPluginMblCongratsViewModel.this.setDefaultAccount.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, n1vNRFSd, false, 2, null));
                return;
            }
            if (UpiPluginMblCongratsViewModel.this.selectedBank != null) {
                UpiSinglePspBankAccount upiSinglePspBankAccount = UpiPluginMblCongratsViewModel.this.selectedBank;
                if (upiSinglePspBankAccount == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedBank");
                    upiSinglePspBankAccount = null;
                }
                upiSinglePspBankAccount.setSelected(true);
            }
            AfGFIA afGFIA = UpiPluginMblCongratsViewModel.this.setDefaultAccount;
            YcaGN.MY3jR mY3jR = YcaGN.ivfTYNl;
            UpiSinglePspBankAccount upiSinglePspBankAccount2 = UpiPluginMblCongratsViewModel.this.selectedBank;
            if (upiSinglePspBankAccount2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedBank");
                upiSinglePspBankAccount2 = null;
            }
            afGFIA.setValue(YcaGN.MY3jR.osx7Pl0E(mY3jR, new Pair(upiSinglePspBankAccount2, new Pair(Integer.valueOf(this.aXYSYCVY), Integer.valueOf(this.eLbhX59K))), false, 2, null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiPluginMblCongratsViewModel.this.setDefaultAccount.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements GU39Hcg.AAnYcst {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.AAnYcst
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof UpiPluginSmartTransferReponse) {
                UpiPluginMblCongratsViewModel.this.smartTransferPreference.setValue(YcaGN.MY3jR.osx7Pl0E(YcaGN.ivfTYNl, new Pair(iJRPaytmDataModel, null), false, 2, null));
                Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.AAnYcst
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiPluginMblCongratsViewModel.this.smartTransferPreference.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements GU39Hcg.MY3jR {
        public final /* synthetic */ int aXYSYCVY;

        public RFQ3AA8(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof UpiPluginDeleteBankDataModel)) {
                UpiPluginMblCongratsViewModel.this.deleteBank.setValue(new YcaGN(VI3TfJlk.ERROR, new Pair(null, Integer.valueOf(this.aXYSYCVY)), null, false, 8, null));
                return;
            }
            UpiPluginDeleteBankDataModel upiPluginDeleteBankDataModel = (UpiPluginDeleteBankDataModel) response;
            if (Intrinsics.areEqual(upiPluginDeleteBankDataModel.getStatus(), "SUCCESS") && Intrinsics.areEqual("0", upiPluginDeleteBankDataModel.getRespCode())) {
                UpiPluginMblCongratsViewModel.this.deleteBank.setValue(YcaGN.MY3jR.osx7Pl0E(YcaGN.ivfTYNl, new Pair(null, Integer.valueOf(this.aXYSYCVY)), false, 2, null));
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(upiPluginDeleteBankDataModel.getRespCode());
            UpiPluginMblCongratsViewModel.this.deleteBank.setValue(new YcaGN(VI3TfJlk.ERROR, new Pair(null, Integer.valueOf(this.aXYSYCVY)), n1vNRFSd, false, 8, null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            UpiPluginMblCongratsViewModel.this.deleteBank.setValue(new YcaGN(VI3TfJlk.ERROR, new Pair(null, Integer.valueOf(this.aXYSYCVY)), error, false, 8, null));
        }
    }

    public UpiPluginMblCongratsViewModel(GU39Hcg upiProfileRepository, p420nk.MY3jR upiPluginMapperSeedingRepository, p630uk.AAnYcst upiRegistrationRepository, Context context) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(upiPluginMapperSeedingRepository, "upiPluginMapperSeedingRepository");
        Intrinsics.checkNotNullParameter(upiRegistrationRepository, "upiRegistrationRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.upiProfileRepository = upiProfileRepository;
        this.upiPluginMapperSeedingRepository = upiPluginMapperSeedingRepository;
        this.upiRegistrationRepository = upiRegistrationRepository;
        this.context = context;
        this.primaryVpa = "";
        this.UPI_DEFAULT_BANK_PAGE_API_TAG = "UpiDefaultBankPage";
        this.SMART_ACCOUNT_SELECTION = "SMART_ACCOUNT_SELECTION";
        this.profile = new AfGFIA();
        this.setDefaultAccount = new AfGFIA();
        this.smartTransferPreference = new AfGFIA();
        this.deleteBank = new AfGFIA();
        AfGFIA afGFIA = new AfGFIA();
        this._commonMapper = afGFIA;
        this.commonMapper = afGFIA;
    }

    public final void aaT6EaG() {
        this.upiRegistrationRepository.zDWsfFRp(true);
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final ZKBAd getCommonMapper() {
        return this.commonMapper;
    }

    public final void cS1hSU() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.selectedBank;
        if (upiSinglePspBankAccount != null) {
            if (upiSinglePspBankAccount == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedBank");
                upiSinglePspBankAccount = null;
            }
            this.previousBank = upiSinglePspBankAccount;
        }
    }

    public final void fxjjp3L() {
        this.profile.setValue(YcaGN.MY3jR.zDWsfFRp(YcaGN.ivfTYNl, false, 1, null));
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new LNd998w(), this.UPI_DEFAULT_BANK_PAGE_API_TAG, "");
    }

    public final void hOufK(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.primaryBank = upiSinglePspBankAccount;
    }

    public final void hk3cm() {
        this.upiPluginMapperSeedingRepository.eLbhX59K(new AAnYcst());
    }

    public final void i8UtiT(List accountRefIds, int newPosition, int oldPosition) {
        Intrinsics.checkNotNullParameter(accountRefIds, "accountRefIds");
        this.setDefaultAccount.setValue(YcaGN.MY3jR.zDWsfFRp(YcaGN.ivfTYNl, false, 1, null));
        this.upiProfileRepository.aXYSYCVY(accountRefIds, new MY3jR(newPosition, oldPosition), this.UPI_DEFAULT_BANK_PAGE_API_TAG, "");
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final UpiSinglePspBankAccount getPrimaryBank() {
        return this.primaryBank;
    }

    public final UpiSinglePspBankAccount lAA5v0F() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.selectedBank;
        if (upiSinglePspBankAccount != null) {
            return upiSinglePspBankAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedBank");
        return null;
    }

    public final void lJEvO(UpiSinglePspBankAccount upiPluginBankAccount) {
        Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
        this.selectedBank = upiPluginBankAccount;
    }

    public final boolean lLajV96G() {
        return this.allAccountList != null;
    }

    public final boolean lRish(String flowName, String screenName) {
        String pspName;
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.selectedBank;
        if (upiSinglePspBankAccount == null) {
            return false;
        }
        Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
        if (upiSinglePspBankAccount == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBank");
            upiSinglePspBankAccount = null;
        }
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        Boolean boolIvfTYNl = lNd998w.ivfTYNl(pspName, flowName, screenName);
        if (boolIvfTYNl != null) {
            return boolIvfTYNl.booleanValue();
        }
        return false;
    }

    public final void m8rcW6(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryVpa = str;
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final AfGFIA getDeleteBank() {
        return this.deleteBank;
    }

    public final void nTsRtF9(String prefereneKey, String value) {
        Intrinsics.checkNotNullParameter(prefereneKey, "prefereneKey");
        Intrinsics.checkNotNullParameter(value, "value");
        this.upiProfileRepository.eLbhX59K(new N1vNRFSd(), prefereneKey, value);
    }

    public final void p5ixf7A(List accountRefIds, int position) {
        Intrinsics.checkNotNullParameter(accountRefIds, "accountRefIds");
        this.deleteBank.setValue(new YcaGN(VI3TfJlk.LOADING, new Pair(null, Integer.valueOf(position)), null, false, 12, null));
        this.upiProfileRepository.eszJ2B0a(accountRefIds, new RFQ3AA8(position), this.UPI_DEFAULT_BANK_PAGE_API_TAG, "");
    }

    public final List pYrsb() {
        List list = this.allAccountList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("allAccountList");
        return null;
    }

    public final void rGuJugJ(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.allAccountList = list;
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final AfGFIA getProfile() {
        return this.profile;
    }

    public final List t6NhO2(String accRefId) {
        List<UpiMultiPspBankAccount> list;
        String prefferedAccRefId;
        Set<String> setKeySet;
        List list2;
        if (accRefId != null && (list = this.upiMultiPspBankAccount) != null) {
            for (UpiMultiPspBankAccount upiMultiPspBankAccount : list) {
                if (upiMultiPspBankAccount != null && (prefferedAccRefId = upiMultiPspBankAccount.getPrefferedAccRefId()) != null && Intrinsics.areEqual(prefferedAccRefId, accRefId)) {
                    Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
                    return (pspWiseLinkedDetails == null || (setKeySet = pspWiseLinkedDetails.keySet()) == null || (list2 = CollectionsKt.toList(setKeySet)) == null) ? CollectionsKt.emptyList() : list2;
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    public final boolean vZ7b2() {
        if (SystemClock.elapsedRealtime() - this.lastClickTime < 750) {
            O0DWnU.eszJ2B0a("UPISettings", "checkContinuousClick true");
            return true;
        }
        O0DWnU.eszJ2B0a("UPISettings", "checkContinuousClick false");
        this.lastClickTime = SystemClock.elapsedRealtime();
        return false;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final AfGFIA getSmartTransferPreference() {
        return this.smartTransferPreference;
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final String getSMART_ACCOUNT_SELECTION() {
        return this.SMART_ACCOUNT_SELECTION;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final String getPrimaryVpa() {
        return this.primaryVpa;
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final AfGFIA getSetDefaultAccount() {
        return this.setDefaultAccount;
    }

    public final void dQccS3() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.previousBank;
        if (upiSinglePspBankAccount != null) {
            if (upiSinglePspBankAccount == null) {
                Intrinsics.throwUninitializedPropertyAccessException(fsCaRAQgJwKsm.dua);
                upiSinglePspBankAccount = null;
            }
            this.selectedBank = upiSinglePspBankAccount;
        }
    }
}
