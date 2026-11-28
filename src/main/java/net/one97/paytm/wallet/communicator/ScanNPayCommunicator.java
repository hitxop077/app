package net.one97.paytm.wallet.communicator;

import Ec.AAnYcst;
import Ef.W7Cnq5;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.FtRxP0tp;
import androidx.lifecycle.Q5YIo;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.one97.paytm.XDcqeica;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankingInfo;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMobileUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.moneytransfer.eas.model.VVpVRy;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.scanner.QRHandler.XbU7b;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.models.AttributeModel;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.UserSpecific;
import net.one97.paytm.scanner.utils.Bv3FS;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import net.one97.paytm.upi.ppsmapper.PPSMetaInfoModel;
import net.one97.paytm.upi.transaction.mandate.utils.JQAVH;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import net.one97.paytm.wallet.viewmodel.ChatChannelViewModel;
import org.json.JSONObject;
import p078cf.GU39Hcg;
import p227hc.MY3jR;
import p302jq.RFQ3AA8;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ScanNPayCommunicator implements AAnYcst {
    private RFQ3AA8 scanNPayCommunicatorImpl = new RFQ3AA8();

    public void addRefundSettingView(FragmentManager fragmentManager, int i10) {
        this.scanNPayCommunicatorImpl.eLbhX59K(fragmentManager, i10);
    }

    @Override // Ec.AAnYcst
    public void callLoginActivity(Activity activity) {
        MY3jR.eszJ2B0a(activity);
    }

    @Override // Ec.AAnYcst
    public boolean canMiniAppHandleThisURL(Context context, String str) {
        return this.scanNPayCommunicatorImpl.zDWsfFRp(context, str);
    }

    @Override // Ec.AAnYcst
    public boolean checkErrorCode(Activity activity, NetworkCustomError networkCustomError) {
        return UvR31Td.ivfTYNl(activity, networkCustomError);
    }

    public Application getApplication() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // Ec.AAnYcst
    public Class<?> getAuthActivityClass() {
        return AJRAuthActivity.class;
    }

    @Override // Ec.AAnYcst
    public boolean getBooleanFromGTM(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    @Override // Ec.AAnYcst
    public Q5YIo getChatChannelViewModel(Activity activity) {
        return FtRxP0tp.zDWsfFRp((FragmentActivity) activity, new p485pq.MY3jR(getApplication())).eszJ2B0a(ChatChannelViewModel.class);
    }

    @Override // Ec.AAnYcst
    public Context getContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // Ec.AAnYcst
    public CJRHomePageItem getDeeplinkDataItem(Context context, String str) {
        return net.one97.paytm.utils.Q5YIo.eszJ2B0a(context, str);
    }

    @Override // Ec.AAnYcst
    public String getDeeplinkSchemeID() {
        return "paytmmp";
    }

    public Fragment getDefaultDebitFragment(CommonPayDataModel commonPayDataModel, LitePayModel litePayModel, MPCChatSourceTracker mPCChatSourceTracker, PPSMetaInfoModel pPSMetaInfoModel) {
        return this.scanNPayCommunicatorImpl.osx7Pl0E(commonPayDataModel, litePayModel, mPCChatSourceTracker, pPSMetaInfoModel);
    }

    @Override // Ec.AAnYcst
    public int getIntegerFromGTM(String str) {
        return GTMLoader.pGHyP().k1RnCK1W(str);
    }

    public long getLongFromGTM(String str) {
        return GTMLoader.pGHyP().pfHToxF(str);
    }

    @Override // Ec.AAnYcst
    public Intent getMainActivityClass(Context context) {
        return YcaGN.eszJ2B0a.eLbhX59K(context);
    }

    @Override // Ec.AAnYcst
    public HicDZW getNewEASFragmentInstance(Uri uri, Boolean bool, Boolean bool2, Long l10, Long l11, Boolean bool3, String str, Boolean bool4, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isFromGalleryScan", bool.booleanValue());
            jSONObject.put("isMidScan", bool2.booleanValue());
            jSONObject.put("scanTime", l10);
            jSONObject.put("startTime", l11);
            jSONObject.put("isProprietaryQr", bool3);
            jSONObject.put("utmMedium", str2);
            jSONObject.put("source", str);
            jSONObject.put("isPaytmMerchant", bool4);
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
        return MoneyTransferImplProvider.INSTANCE.eszJ2B0a().baBvqf(uri, jSONObject);
    }

    @Override // Ec.AAnYcst
    public JQAVH getOnEASBackClickedFlow() {
        return MoneyTransferImplProvider.INSTANCE.eszJ2B0a().getMtBackPressedEvent();
    }

    public PostPaymentTransactionUIDataModel getPPSModelTransformation(Context context, CWlPQz9u cWlPQz9u, boolean z10) {
        return W7Cnq5.eszJ2B0a.q1ORKN(context, cWlPQz9u, z10);
    }

    @Override // Ec.AAnYcst
    public String getPayDeeplink(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, String str8, String str9, boolean z12) {
        return GU39Hcg.eszJ2B0a.rtsRj(new VVpVRy.MY3jR(str2, str4, str3).eszJ2B0a(str6).jAM6dcNA(str).eLbhX59K(str7).uYRSwDm(z10).mTWLV(z11).uTIfLNK0(str8).rtsRj(str9).aXYSYCVY(), Boolean.valueOf(z12));
    }

    @Override // Ec.AAnYcst
    public kotlinx.coroutines.flow.HicDZW getScannerChatChannels(Q5YIo q5YIo, int i10) {
        ChatChannelViewModel chatChannelViewModel = (ChatChannelViewModel) q5YIo;
        chatChannelViewModel.n40GqHTQ(i10);
        return chatChannelViewModel.getScannerChannels();
    }

    @Override // Ec.AAnYcst
    public String getScannerCoreRevampPulseScreenName() {
        return "scanning_QR_3";
    }

    @Override // Ec.AAnYcst
    public String getSchema() {
        return "paytmmp";
    }

    @Override // Ec.AAnYcst
    public String getStringFromGTM(String str) {
        return GTMLoader.pGHyP().mO2eijT(str);
    }

    @Override // Ec.AAnYcst
    public String getVersionName() {
        return "10.86.13";
    }

    @Override // Ec.AAnYcst
    public boolean handleDeepLink(Context context, String str, Bundle bundle) {
        return Gyx10a.eszJ2B0a.rjljd6i(context, str, bundle);
    }

    @Override // Ec.AAnYcst
    public void handleError(Activity activity, Exception exc, String str, Bundle bundle, boolean z10) {
        UvR31Td.uTIfLNK0(activity, exc, str, bundle, z10);
    }

    public void handleSessionTimeout(Activity activity, Exception exc, String str, Bundle bundle, boolean z10) {
        UvR31Td.wtGiK9b(activity, str, bundle, exc, false, z10);
    }

    public boolean initializeCashbackJarvisHelper() {
        return net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl();
    }

    @Override // Ec.AAnYcst
    public void invokeController(Activity activity, BaseScanViewModel baseScanViewModel, XbU7b xbU7b, AttributeModel attributeModel, UserSpecific userSpecific, String str, String str2) {
        p351ld.AAnYcst.zDWsfFRp(activity, baseScanViewModel, xbU7b, attributeModel, userSpecific, str, str2);
    }

    @Override // Ec.AAnYcst
    public boolean isFromAppEvoke(Activity activity) {
        return false;
    }

    @Override // Ec.AAnYcst
    public boolean isInStoreUrl(String str) {
        return false;
    }

    @Override // Ec.AAnYcst
    public void isValidBharatQRCode(Context context, String str, boolean z10, Long l10, boolean z11, Long l11, int i10, String str2) throws Exception {
        this.scanNPayCommunicatorImpl.ivfTYNl(context, str, z10, l10, z11, l11, i10, str2);
    }

    public IJRPaytmDataModel jsonToModel(String str) {
        return null;
    }

    @Override // Ec.AAnYcst
    public void launchChat(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mPCChatChannel, String str, MPCChatSourceTracker mPCChatSourceTracker) {
        ChatDeepLinkHandler.eszJ2B0a.egsKh(context, verticalId, mPCChatChannel, str, mPCChatSourceTracker);
    }

    public void launchChatForPayment(Activity activity, ChatPayeeUser chatPayeeUser, ChatMobileUser chatMobileUser, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker mPCChatSourceTracker) {
        Ee.AAnYcst aAnYcst = Ee.AAnYcst.eszJ2B0a;
        aAnYcst.eszJ2B0a(true);
        ChatDeepLinkHandler.eszJ2B0a.f4bPf(activity, chatPayeeUser, chatMobileUser, iJRDataModel, str, bool, subTitleDetails, mPCChatSourceTracker);
        aAnYcst.osx7Pl0E();
    }

    public void launchChatPostPaymentForUser(Activity activity, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, ChatLaunchOption chatLaunchOption, MPCChatSourceTracker mPCChatSourceTracker) {
        ChatDeepLinkHandler.eszJ2B0a.nyeBEo(activity.getApplicationContext(), chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse, null, chatLaunchOption, mPCChatSourceTracker);
    }

    @Override // Ec.AAnYcst
    public void launchH5Page(Context context, String str, String str2, Bundle bundle) {
        UjGBKKw.qLLw0g().n84TFkA9(CJRCommonNetworkCall.VerticalId.WALLET.value, str, str2, bundle, null, false, context);
    }

    @Override // Ec.AAnYcst
    public boolean openEAS(Activity activity, String str, boolean z10, Long l10, boolean z11, Long l11, boolean z12, boolean z13, Long l12, boolean z14, String str2) {
        return this.scanNPayCommunicatorImpl.oZ7qYn(activity, str, z10, l10, z11, l12, Boolean.valueOf(z12), z13, z14, str2);
    }

    public void openPaytmInviteScreen(Context context, String str, String str2) {
        ChatDeepLinkHandler chatDeepLinkHandler = ChatDeepLinkHandler.eszJ2B0a;
        ChatPayeeUser chatPayeeUserEszJ2B0a = net.one97.paytm.scanner.utils.AAnYcst.eszJ2B0a.eszJ2B0a(context);
        ChatMobileUser chatMobileUser = new ChatMobileUser(str2, str, null);
        SubTitleDetails.UpiId upiId = new SubTitleDetails.UpiId(str2, new BankingInfo(null, null, null, null, ReceiverUserState.INVITE));
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.WALLET;
        Map map = Collections.EMPTY_MAP;
        chatDeepLinkHandler.f4bPf(context, chatPayeeUserEszJ2B0a, chatMobileUser, null, null, null, upiId, new MPCChatSourceTracker("", verticalId, map, map));
    }

    @Override // Ec.AAnYcst
    public void passURLToMiniApp(Context context, String str) {
        UjGBKKw.qLLw0g().jAM6dcNA(context, str);
    }

    @Override // Ec.AAnYcst
    public void prefetchKeysForEASJourney() {
        net.one97.paytm.wallet.MY3jR.ivfTYNl();
    }

    @Override // Ec.AAnYcst
    public void pushClickOnPayHawkeyeEvent(Context context, String str, long j10) {
        this.scanNPayCommunicatorImpl.rjljd6i(context, str, j10);
    }

    public void pushCrashEventToCrashlytics(String str, String str2, Throwable th2) {
        UvR31Td.rJCQt16(str, str2, th2);
    }

    @Override // Ec.AAnYcst
    public void pushHawkeyeEvent(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, CJRCommonNetworkCall.VerticalId verticalId) {
        this.scanNPayCommunicatorImpl.zPJpxWz(context, i10, str, str2, str3, j10, userFacing, map, verticalId);
    }

    @Override // Ec.AAnYcst
    public void pushScanCodeHawkeyeEvent(Context context, QrData qrData) {
        this.scanNPayCommunicatorImpl.qLLw0g(context, qrData);
    }

    @Override // Ec.AAnYcst
    public void pushScanSessionHawkeyeEvent(Context context, QrData qrData) {
        this.scanNPayCommunicatorImpl.q1ORKN(context, qrData);
    }

    public void sendCustomEventWithMap(String str, Map<String, Object> map, Context context) {
        LNd998w.jwHWK(str, map, context);
    }

    @Override // Ec.AAnYcst
    public void sendCustomGTMEvent(Context context, String str, Map<String, Object> map) {
        this.scanNPayCommunicatorImpl.uTIfLNK0(context, str, map);
    }

    @Override // Ec.AAnYcst
    public void sendCustomGTMEvents(String str, String str2, String str3, String str4, Context context, String str5, String str6) {
        LNd998w.tV9jQB5(context, str, str2, str3, null, str5, str6);
    }

    @Override // Ec.AAnYcst
    public void sendDeeplinkOpen(String str, CJRHomePageItem cJRHomePageItem, Context context) {
        LNd998w.jQ1un5PA(str, cJRHomePageItem, context);
    }

    @Override // Ec.AAnYcst
    public void sendGTMOpenScreenWithDeviceInfo(Context context, String str, String str2) {
        LNd998w.wsnPLH(str, str2, context);
    }

    @Override // Ec.AAnYcst
    public void sendHawkeyeCustomMessage(Context context, Bv3FS bv3FS, CJRCommonNetworkCall.VerticalId verticalId) {
        this.scanNPayCommunicatorImpl.uYRSwDm(context, bv3FS, verticalId);
    }

    public void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        LNd998w.tLvuDX9(context, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // Ec.AAnYcst
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, String str5) {
        LNd998w.iH2Sq1o7(context, str, str2, arrayList, str3, str4, str5);
    }

    @Override // Ec.AAnYcst
    public void sendNewCustomGTMEventsWithMultipleLabelAndCustomValues(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, String str5, Map<String, String> map) {
        LNd998w.hykDcAq(context, str, str2, arrayList, str3, str4, str5, map);
    }

    @Override // Ec.AAnYcst
    public void sendPaymentSessionEvent(Context context, QrData qrData) {
        this.scanNPayCommunicatorImpl.yxejkub(context, qrData);
    }

    @Override // Ec.AAnYcst
    public void sendScanPayGTMEvents(Context context, HashMap<String, Object> map) {
        LNd998w.lAA5v0F(context, map);
        Objects.toString(map);
    }

    @Override // Ec.AAnYcst
    public void showSessionTimeoutAlert(Activity activity) {
        UvR31Td.eTQUrp(activity, null, null, null);
    }

    @Override // Ec.AAnYcst
    public void showToolTipView(AppCompatActivity appCompatActivity, View view, int i10, String str, int i11, int i12, boolean z10) {
        XDcqeica.eLbhX59K(appCompatActivity, view, i10, str, i11, i12, z10);
    }

    public void signOut(Activity activity) {
        this.scanNPayCommunicatorImpl.mTWLV(activity);
    }

    public void startMTFromDeeplink(Context context, int i10, IJRDataModel iJRDataModel, String str, String str2) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.ivfTYNl(context, iJRDataModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE);
    }

    public void startMTFromScan(Context context, int i10, IJRDataModel iJRDataModel, String str, String str2) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.ivfTYNl(context, iJRDataModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE);
    }

    public void startMoneyTransferActivity(Context context, int i10, IJRDataModel iJRDataModel, String str, String str2) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.ivfTYNl(context, iJRDataModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE);
    }

    public void startMoneyTransferActivityForPayResult(Activity activity, int i10, IJRDataModel iJRDataModel, String str, String str2, int i11) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.osx7Pl0E(activity, iJRDataModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE, null, Integer.valueOf(i11));
    }

    public void startMoneyTransferActivityForResult(Activity activity, IJRDataModel iJRDataModel, int i10) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w lNd998w = net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a;
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI lx1jI = net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE;
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.WALLET;
        Map map = Collections.EMPTY_MAP;
        lNd998w.osx7Pl0E(activity, iJRDataModel, lx1jI, new MPCChatSourceTracker("", verticalId, map, map), Integer.valueOf(i10));
    }

    public void startMoneyTransferFromPay(Context context, int i10, IJRDataModel iJRDataModel, String str, String str2) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.ivfTYNl(context, iJRDataModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE);
    }

    @Override // Ec.AAnYcst
    public Context wrapContextByRestring(Context context) {
        return p563se.W7Cnq5.osx7Pl0E(context);
    }

    @Override // Ec.AAnYcst
    public int getIntegerFromGTM(String str, int i10) {
        return GTMLoader.pGHyP().pIeOLUO0(str, i10);
    }

    public long getLongFromGTM(String str, long j10) {
        return GTMLoader.pGHyP().r5PETn(str, j10);
    }

    @Override // Ec.AAnYcst
    public String getStringFromGTM(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    @Override // Ec.AAnYcst
    public void handleSessionTimeout(Activity activity, Exception exc, String str, Bundle bundle, boolean z10, boolean z11) {
        UvR31Td.wtGiK9b(activity, str, bundle, exc, z11, z10);
    }

    @Override // Ec.AAnYcst
    public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        LNd998w.tV9jQB5(context, str, str2, str3, str4, str5, str6);
    }

    public void requestOpenHomeShutter() {
    }

    @Override // Ec.AAnYcst
    public void startQRDisplayActivity(Context context, Double d10, String str) {
    }
}
