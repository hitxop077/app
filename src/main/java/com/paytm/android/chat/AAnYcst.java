package com.paytm.android.chat;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.paytm.android.chat.bean.CtaType;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionModel;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst, Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logEventToHawkEye");
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            if ((i10 & 32) != 0) {
                str5 = null;
            }
            if ((i10 & 64) != 0) {
                str6 = null;
            }
            if ((i10 & 128) != 0) {
                str7 = null;
            }
            if ((i10 & 256) != 0) {
                num = null;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                num2 = null;
            }
            aAnYcst.dhljW(context, str, str2, str3, str4, str5, str6, str7, num, num2);
        }
    }

    kotlinx.coroutines.flow.HicDZW aNB31q(String str, String str2);

    boolean aXYSYCVY(String str);

    kotlinx.coroutines.flow.HicDZW ajI4U(String str);

    void bsO5Vo(Context context, String str, String str2, Bundle bundle, boolean z10);

    int c1pvtY();

    void cn2fu(Context context, String str, HashMap map, Function2 function2, int i10);

    kotlinx.coroutines.flow.HicDZW d3penA();

    void dhljW(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2);

    String eLbhX59K(String str, String str2);

    String f4bPf();

    Object fIz14cTt(String str, HashMap map, Continuation continuation);

    void gA0EO(Context context, String str);

    void gOqrBax(com.paytm.eventflux.sdk.GU39Hcg gU39Hcg);

    boolean getBooleanFromGTM(String str, boolean z10);

    String getBuildType();

    int getIntFromGTM(String str, int i10);

    void hOK23P5(androidx.lifecycle.RkdvoZ rkdvoZ, Context context, RequestMoneyActionModel requestMoneyActionModel, CollectRequestType collectRequestType, CtaType ctaType, P2.MY3jR mY3jR);

    String htsFy();

    kotlinx.coroutines.flow.HicDZW iQPti(String str, String str2, boolean z10, String str3);

    void jNLC3lHE(Context context, String str, String str2, String str3);

    String jdF33N(QLaNltKD qLaNltKD, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map, boolean z10);

    TintedDrawable kOOHmYh(int i10);

    kotlinx.coroutines.flow.HicDZW mTWLV(boolean z10, boolean z11);

    Object n84TFkA9(Context context, boolean z10, Continuation continuation);

    Intent nyeBEo();

    void oqgjooY(FragmentActivity fragmentActivity, MPCChatChannel mPCChatChannel, String str, String str2, String str3, Function1 function1);

    void osx7Pl0E(Context context, String str);

    Object q1ORKN(MPCChatChannel mPCChatChannel, Continuation continuation);

    void rJCQt16(Context context, HashMap map);

    void sMxPLer(Context context, MPDSearchConfig mPDSearchConfig);

    kotlinx.coroutines.flow.HicDZW sVizei(Activity activity, QLaNltKD qLaNltKD, String str, MTSDKReceiverDetail mTSDKReceiverDetail, String str2, MPCChatSourceTracker mPCChatSourceTracker);

    void showSessionTimeOutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    Object supclA(Activity activity, Continuation continuation);

    boolean uTIfLNK0(String str);

    void uYRSwDm(String str);

    void wZvYQ();

    Object yRhi0ouT(List list, Continuation continuation);

    void ydGaB1bU(Context context, MPCChatChannel mPCChatChannel, String str);

    void yiLiUsMh(Activity activity);

    void yxejkub(Context context, com.paytm.android.chat.network.HicDZW hicDZW, Integer num, Integer num2, String str);

    String zDWsfFRp(String str);

    ContextWrapper zPJpxWz(Context context);
}
