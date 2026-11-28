package O3;

import C3.LNd998w;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.compose.runtime.SFMiYa;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.android.ebd.viewmodel.EBDAnalyticsViewModel;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p553s3.BankIfscDetails;
import p553s3.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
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

        public static /* synthetic */ void eLbhX59K(RFQ3AA8 rfq3aa8, Activity activity, QLaNltKD qLaNltKD, int i10, ContactDetail contactDetail, boolean z10, Boolean bool, MPCChatSourceTracker mPCChatSourceTracker, boolean z11, boolean z12, Function1 function1, boolean z13, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveAndLaunchFlow");
            }
            if ((i11 & 16) != 0) {
                z10 = false;
            }
            if ((i11 & 32) != 0) {
                bool = null;
            }
            if ((i11 & 256) != 0) {
                z12 = true;
            }
            if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                z13 = false;
            }
            rfq3aa8.e13FQ6(activity, qLaNltKD, i10, contactDetail, z10, bool, mPCChatSourceTracker, z11, z12, function1, z13);
        }

        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mPCChatChannel, String str, MPCChatSourceTracker mPCChatSourceTracker, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchChat");
            }
            rfq3aa8.ajI4U(context, verticalId, mPCChatChannel, str, mPCChatSourceTracker, (i10 & 32) != 0 ? true : z10, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? false : z12);
        }

        public static /* synthetic */ void ivfTYNl(RFQ3AA8 rfq3aa8, Context context, MPCChatSourceTracker mPCChatSourceTracker, Bundle bundle, boolean z10, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEASActivity");
            }
            rfq3aa8.d3penA(context, mPCChatSourceTracker, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? false : z10, str, str2, (i10 & 64) != 0 ? "" : str3, (i10 & 128) != 0 ? "" : str4, (i10 & 256) != 0 ? "" : str5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str6);
        }

        public static /* synthetic */ void zDWsfFRp(RFQ3AA8 rfq3aa8, Fragment fragment, int i10, boolean z10, boolean z11, String str, String str2, String str3, boolean z12, String str4, boolean z13, boolean z14, boolean z15, boolean z16, String str5, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startActivityForResultWithTopBanks");
            }
            rfq3aa8.myMyVU(fragment, i10, z10, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? "NA" : str, (i11 & 32) != 0 ? "" : str2, (i11 & 64) != 0 ? "" : str3, (i11 & 128) != 0 ? false : z12, (i11 & 256) != 0 ? "" : str4, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z13, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z14, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z15, (i11 & 4096) != 0 ? true : z16, (i11 & 8192) != 0 ? "" : str5);
        }
    }

    void aB0u11(p493q3.MY3jR mY3jR);

    void aNB31q();

    boolean aXYSYCVY(String str);

    void ajI4U(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mPCChatChannel, String str, MPCChatSourceTracker mPCChatSourceTracker, boolean z10, boolean z11, boolean z12);

    Object akPTh9t(Activity activity, Continuation continuation);

    LNd998w asrpyB(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery);

    boolean ax4dV(String str);

    void baBvqf(ImageView imageView, String str, Context context, String str2);

    void bsO5Vo(Context context, String str, String str2, Bundle bundle, boolean z10);

    void bzHsCEa(Activity activity, String str, by9d0b1.AAnYcst aAnYcst);

    void c1pvtY(String str);

    void cNOKsX(Context context, String str);

    String ceTXybVl();

    void checkDeepLinking(Context context, String str);

    boolean cn2fu(String str, boolean z10);

    void d3penA(Context context, MPCChatSourceTracker mPCChatSourceTracker, Bundle bundle, boolean z10, String str, String str2, String str3, String str4, String str5, String str6);

    p553s3.MY3jR dUI84(Intent intent);

    Object dhljW(Context context, ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation);

    void e13FQ6(Activity activity, QLaNltKD qLaNltKD, int i10, ContactDetail contactDetail, boolean z10, Boolean bool, MPCChatSourceTracker mPCChatSourceTracker, boolean z11, boolean z12, Function1 function1, boolean z13);

    com.paytm.android.receivemoney.MY3jR eImdmIyv(FragmentActivity fragmentActivity);

    void eTQUrp(Context context, String str, String str2, String str3, String str4, p583t3.MY3jR.InterfaceC2254MY3jR interfaceC2254MY3jR);

    void egsKh(Context context, by9d0b1.AAnYcst aAnYcst);

    Object eszJ2B0a(List list, Continuation continuation);

    Object f4bPf(List list, Continuation continuation);

    String fIz14cTt(QLaNltKD qLaNltKD, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map);

    void fk0tr(Activity activity, String str, boolean z10, long j10, boolean z11, boolean z12, String str2, boolean z13);

    int gA0EO(String str, int i10);

    Object gGesuy64(Context context, ChatBankBeneficiary chatBankBeneficiary, Continuation continuation);

    void gOqrBax(FragmentManager fragmentManager, boolean z10, AAnYcst aAnYcst);

    Fragment gbFHS2(Uri uri, boolean z10, boolean z11, long j10, long j11, boolean z12, String str, boolean z13, String str2, String str3, String str4);

    void hOK23P5(String str);

    boolean handleDeeplink(Context context, String str, Bundle bundle);

    String htsFy(String str, String str2);

    void iQPti();

    boolean isInStoreUrl(String str);

    Object ivfTYNl(ChatPayeeUser chatPayeeUser, String str, Continuation continuation);

    Object jAM6dcNA(String str, String str2, String str3, Continuation continuation);

    String jNLC3lHE();

    void jdF33N(boolean z10);

    String k1RnCK1W();

    Object kOOHmYh(List list, PinUnpinOperation pinUnpinOperation, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, Continuation continuation);

    void m7KrVcu(Context context);

    void mK94T();

    Object mTWLV(String str, String str2, Continuation continuation);

    void myMyVU(Fragment fragment, int i10, boolean z10, boolean z11, String str, String str2, String str3, boolean z12, String str4, boolean z13, boolean z14, boolean z15, boolean z16, String str5);

    String n84TFkA9();

    String nZaGFW(Context context);

    CJRHomePageItem nyeBEo(String str);

    void oFBLnx7(p493q3.LNd998w lNd998w);

    Object oG3PNj(Activity activity, Continuation continuation);

    p553s3.MY3jR oZ7qYn(Bundle bundle);

    void oqgjooY(String str, Function0 function0, SFMiYa sFMiYa, int i10);

    void osx7Pl0E(Context context, String str);

    BankIfscDetails oyaOvpOs(Intent intent);

    boolean pGHyP(String str);

    void pIeOLUO0(EBDAnalyticsViewModel.MY3jR mY3jR);

    String pXVfQS();

    void pv6OM(Context context, String str, String str2, String str3, String str4, String[] strArr, String[] strArr2);

    TintedDrawable qCP0O(int i10);

    Object qLLw0g(List list, Continuation continuation);

    void rCZ0V(Context context, String str);

    void rE2D9ww(Activity activity, p158f4.AAnYcst aAnYcst, MPCChatSourceTracker mPCChatSourceTracker);

    Object rJCQt16(String str, String str2, Continuation continuation);

    ValidateVpaResponse rjljd6i(IJRPaytmDataModel iJRPaytmDataModel);

    boolean rrOpSI(String str, boolean z10);

    Object rtsRj(ChatPayeeUser chatPayeeUser, String str, Continuation continuation);

    void sMxPLer(Context context, String str, String str2, String str3, Integer num);

    void sVizei(Activity activity);

    void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

    void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);

    TintedDrawable sgCXktTD(int i10);

    String sgXstV(String str);

    void showSessionTimeOutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    String supclA();

    Object u4hrVG5i(Activity activity, Continuation continuation);

    boolean uTIfLNK0(String str);

    void uYRSwDm(String str);

    HicDZW wZvYQ(String str, int i10);

    Object wtGiK9b(List list, Continuation continuation);

    void yRhi0ouT();

    long ydGaB1bU(String str, long j10);

    HicDZW yiLiUsMh();

    HicDZW yxejkub(Integer num);

    HicDZW z3luKc(Activity activity, String str);

    String zDWsfFRp(String str);

    ContextWrapper zPJpxWz(Context context);

    HicDZW zgyCN88q();

    void zlPyDfl(Activity activity);
}
