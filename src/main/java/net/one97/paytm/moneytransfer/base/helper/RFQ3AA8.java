package net.one97.paytm.moneytransfer.base.helper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.split.SplitLaunchDetail;
import net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR {
        public static /* synthetic */ void aXYSYCVY(RFQ3AA8 rfq3aa8, Context context, String str, String str2, String str3, Integer num, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pushHawkEyeLocalErrorEvent");
            }
            if ((i10 & 16) != 0) {
                num = null;
            }
            rfq3aa8.sMxPLer(context, str, str2, str3, num);
        }

        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, Context context, String str, String str2, String str3, String str4, Integer num, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pushHawkEyeEvent");
            }
            if ((i10 & 32) != 0) {
                num = null;
            }
            rfq3aa8.oyaOvpOs(context, str, str2, str3, str4, num);
        }
    }

    boolean aXYSYCVY(String str);

    void checkDeepLinking(Context context, String str);

    void dUI84(Activity activity, Fragment fragment, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    void eLbhX59K(Context context, Long l10, Long l11, Long l12, String str, String str2, String str3);

    boolean eszJ2B0a();

    void fireP2PGAEvent(Context context);

    Application getApplication();

    Context getApplicationContext();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanfromGTM(String str, boolean z10);

    int getIntfromGTM(String str, int i10);

    String getStringfromGTM(String str);

    String getStringfromGTM(String str, String str2);

    void ivfTYNl(Context context, SplitLaunchDetail splitLaunchDetail);

    void jAM6dcNA(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, MPCChatSourceTracker mPCChatSourceTracker);

    kotlinx.coroutines.flow.HicDZW mTWLV(CJRCommonNetworkCall.VerticalId verticalId, PTLUthQueryBuilder pTLUthQueryBuilder);

    /* JADX INFO: renamed from: n84TFkA9 */
    net.one97.paytm.upi.transaction.mandate.utils.JQAVH getMtBackPressedEvent();

    void oZ7qYn(Context context, String str, String str2, p664vo.RFQ3AA8 rfq3aa8, ReceiverUserState receiverUserState, ContactDetail contactDetail, MPCChatSourceTracker mPCChatSourceTracker);

    void osx7Pl0E(Activity activity, Fragment fragment, Xe.RFQ3AA8 rfq3aa8);

    void oyaOvpOs(Context context, String str, String str2, String str3, String str4, Integer num);

    void q1ORKN(Activity activity, Fragment fragment, String str, Bundle bundle, Exception exc, boolean z10, boolean z11, int i10);

    long qLLw0g(String str, long j10);

    boolean rJCQt16(String str);

    void rjljd6i(Context context, p199gf.Bv3FS bv3FS);

    String rtsRj(String str);

    void sMxPLer(Context context, String str, String str2, String str3, Integer num);

    void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

    void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    void uTIfLNK0(cf.MY3jR.AAnYcst aAnYcst, String str, String str2);

    void uYRSwDm(Activity activity, Xe.MY3jR mY3jR, net.one97.paytm.moneytransfer.eas.helper.VVpVRy vVpVRy);

    String yxejkub();

    void zDWsfFRp(Context context, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3);

    void zPJpxWz(Activity activity, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, ChatLaunchOption chatLaunchOption, MPCChatSourceTracker mPCChatSourceTracker);
}
