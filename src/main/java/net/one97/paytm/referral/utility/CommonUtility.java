package net.one97.paytm.referral.utility;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.PNhZ1c;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.ProtipData;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.utils.Qq2TyU2J;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import p497q7.SFMiYa;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CommonUtility {
    public static boolean eTQUrp;
    public static PNhZ1c egsKh;
    public static boolean gA0EO;
    public static boolean mK94T;
    public static int mTWLV;
    public static ArrayList n84TFkA9;
    public static String q1ORKN;
    public static String qLLw0g;
    public static ArrayList rtsRj;
    public static boolean uTIfLNK0;
    public static boolean uYRSwDm;
    public static boolean yxejkub;
    public static boolean z3luKc;
    public static DealOfferViewModel zPJpxWz;
    public static final CommonUtility eszJ2B0a = new CommonUtility();
    public static String aXYSYCVY = "0";
    public static String eLbhX59K = "0";
    public static String zDWsfFRp = "0";
    public static String ivfTYNl = "0";
    public static String osx7Pl0E = "";
    public static String dUI84 = "";
    public static String oZ7qYn = "";
    public static String rjljd6i = "";
    public static ArrayList rJCQt16 = new ArrayList();
    public static ArrayList jAM6dcNA = new ArrayList();
    public static String oyaOvpOs = "";
    public static PNhZ1c bsO5Vo = new PNhZ1c();
    public static HashMap sMxPLer = new HashMap();
    public static HashMap c1pvtY = new HashMap();
    public static HashMap eImdmIyv = new HashMap();
    public static HashMap nyeBEo = new HashMap();
    public static HashMap wtGiK9b = new HashMap();
    public static HashMap jdF33N = new HashMap();
    public static HashMap fk0tr = new HashMap();
    public static final QChIE25g ceTXybVl = new RFQ3AA8(QChIE25g.mK94T);
    public static final int d3penA = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ AfGFIA njNibPNp;

        public AAnYcst(AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel p10, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            this.njNibPNp.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.MY3jR(p10, networkCustomError, i10));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.njNibPNp.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8(response));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ int $coroutineInterval;
        final /* synthetic */ CJRCommonNetworkCall $networkCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, CJRCommonNetworkCall cJRCommonNetworkCall, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$coroutineInterval = i10;
            this.$networkCall = cJRCommonNetworkCall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$coroutineInterval, this.$networkCall, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$coroutineInterval * 1000;
                this.label = 1;
                if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$networkCall.performNetworkRequest();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
        }
    }

    public static /* synthetic */ GradientDrawable q1ORKN(CommonUtility commonUtility, int i10, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            num = null;
        }
        return commonUtility.qLLw0g(i10, i11, num);
    }

    public final void aB0u11(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        zDWsfFRp = value;
    }

    public final String aNB31q() {
        return zDWsfFRp;
    }

    public final void aXYSYCVY(String key, p411nc.XbU7b value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        c1pvtY.put(key, value);
    }

    public final void ajI4U(DealOfferViewModel _dealOfferViewModel) {
        Intrinsics.checkNotNullParameter(_dealOfferViewModel, "_dealOfferViewModel");
        zPJpxWz = _dealOfferViewModel;
    }

    public final boolean akPTh9t() {
        return uTIfLNK0;
    }

    public final void asrpyB(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ivfTYNl = value;
    }

    public final void ax4dV(boolean z10) {
        yxejkub = z10;
    }

    public final boolean baBvqf(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            return Intrinsics.areEqual(str, URLEncoder.encode(URLDecoder.decode(str, "UTF-8"), "UTF-8"));
        } catch (Exception unused) {
            return false;
        }
    }

    public final HashMap bsO5Vo() {
        return wtGiK9b;
    }

    public final String bzHsCEa() {
        return uTIfLNK0 ? "merchant_cashback" : "cashback";
    }

    public final HashMap c1pvtY() {
        return nyeBEo;
    }

    public final void cNOKsX(PNhZ1c pNhZ1c) {
        egsKh = pNhZ1c;
    }

    public final synchronized void cSo0B(Context context, ArrayList keywords) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("coms_keyword", 0);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStreamOpenFileOutput));
                try {
                    bufferedWriter.write(new Gson().toJson(keywords));
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedWriter, null);
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedWriter, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, th4);
                    throw th5;
                }
            }
        } catch (Exception | NoClassDefFoundError unused) {
        }
    }

    public final HashMap ceTXybVl() {
        return c1pvtY;
    }

    public final void cn2fu(ArrayList arrayList) {
        rtsRj = arrayList;
    }

    public final HashMap d3penA() {
        return eImdmIyv;
    }

    public final String dUI84(String smartLink, boolean z10) {
        Intrinsics.checkNotNullParameter(smartLink, "smartLink");
        if (smartLink.length() <= 0 || !z10) {
            return smartLink;
        }
        if (StringsKt.contains$default((CharSequence) smartLink, (CharSequence) "?", false, 2, (Object) null)) {
            return smartLink + "&utmt=" + eszJ2B0a.jdF33N();
        }
        return smartLink + "?utmt=" + eszJ2B0a.jdF33N();
    }

    public final boolean dhljW() {
        return eTQUrp;
    }

    public final void e13FQ6(String str) {
        q1ORKN = str;
    }

    public final String eImdmIyv() {
        return aXYSYCVY;
    }

    public final void eLbhX59K(String key, IVerticalCallbackListener iVerticalCallbackListener) {
        Intrinsics.checkNotNullParameter(key, "key");
        eImdmIyv.put(key, iVerticalCallbackListener != null ? new WeakReference(iVerticalCallbackListener) : null);
    }

    public final String eTQUrp() {
        return dUI84;
    }

    public final int egsKh(String str, int i10) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return i10;
    }

    public final void eszJ2B0a(String key, IVerticalCallbackListener iVerticalCallbackListener) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!sMxPLer.containsKey(key)) {
            sMxPLer.put(key, new ArrayList());
        }
        WeakReference weakReference = iVerticalCallbackListener != null ? new WeakReference(iVerticalCallbackListener) : null;
        ArrayList arrayList = (ArrayList) sMxPLer.get(key);
        if (arrayList != null) {
            arrayList.add(weakReference);
        }
    }

    public final DealOfferViewModel f4bPf() {
        return zPJpxWz;
    }

    public final ProtipData fIz14cTt(Context mContext) {
        String strJAM6dcNA;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J(mContext);
        try {
            if (rJCQt16.isEmpty() && (strJAM6dcNA = Tp.N1vNRFSd.eszJ2B0a.jAM6dcNA()) != null && strJAM6dcNA.length() != 0) {
                ArrayList arrayList = (ArrayList) new Gson().fromJson(strJAM6dcNA, new TypeToken<ArrayList<ProtipData>>() { // from class: net.one97.paytm.referral.utility.CommonUtility$getNextProTip$type$1
                }.getType());
                if (arrayList != null && !arrayList.isEmpty()) {
                    rJCQt16 = arrayList;
                    mTWLV = 0;
                }
            }
            if (rJCQt16.isEmpty()) {
                return null;
            }
            int iOsx7Pl0E = qq2TyU2J.osx7Pl0E("proTipPos", 0);
            mTWLV = iOsx7Pl0E;
            if (iOsx7Pl0E >= rJCQt16.size() || mTWLV < 0) {
                qq2TyU2J.rjljd6i("proTipPos", 0);
                mTWLV = 0;
            }
            Object obj = rJCQt16.get(mTWLV);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ProtipData protipData = (ProtipData) obj;
            int size = (mTWLV + 1) % rJCQt16.size();
            mTWLV = size;
            qq2TyU2J.rjljd6i("proTipPos", size);
            return protipData;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String fk0tr() {
        return rjljd6i;
    }

    public final boolean gA0EO() {
        return gA0EO;
    }

    public final void gGesuy64(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        oyaOvpOs = tag;
    }

    public final String gOqrBax() {
        return wZvYQ() ? "merchant_cashback" : "cashback";
    }

    public final synchronized ArrayList gbFHS2(Context context) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        arrayList = new ArrayList();
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("coms_keyword");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenFileInput));
                try {
                    ArrayList arrayList2 = (ArrayList) new Gson().fromJson(TextStreamsKt.readText(bufferedReader), new TypeToken<ArrayList<String>>() { // from class: net.one97.paytm.referral.utility.CommonUtility$readFromLocalStorage$1$1$type$1
                    }.getType());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList = arrayList2;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                    CloseableKt.closeFinally(fileInputStreamOpenFileInput, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(fileInputStreamOpenFileInput, th4);
                    throw th5;
                }
            }
        } catch (Exception | NoClassDefFoundError unused) {
        }
        return arrayList;
    }

    public final GradientDrawable hOK23P5(int i10, float f10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i10);
        gradientDrawable.setCornerRadii(new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f});
        return gradientDrawable;
    }

    public final boolean htsFy() {
        return z3luKc;
    }

    public final void iQPti(String value, String deepLink) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        try {
            aXYSYCVY = value;
            osx7Pl0E = deepLink;
            if (value != null && value.length() != 0) {
                aXYSYCVY = StringsKt.replace$default(StringsKt.replace$default(aXYSYCVY, ",", "", false, 4, (Object) null), "₹", "", false, 4, (Object) null);
                return;
            }
            aXYSYCVY = "0";
        } catch (Exception unused) {
            eLbhX59K = "0";
        }
    }

    public final String ivfTYNl(String smartLink) {
        Intrinsics.checkNotNullParameter(smartLink, "smartLink");
        if (StringsKt.contains$default((CharSequence) smartLink, (CharSequence) "?", false, 2, (Object) null)) {
            return smartLink + "&paytmReferralQr=true";
        }
        return smartLink + "?paytmReferralQr=true";
    }

    public final HashMap jAM6dcNA() {
        return sMxPLer;
    }

    public final boolean jNLC3lHE() {
        return yxejkub;
    }

    public final String jdF33N() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(ZQB7k.eszJ2B0a.ivfTYNl());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(2) + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(5))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(11))}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str + str2 + str3;
    }

    public final void jwHWK(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Context context = textView.getContext();
        int i10 = Mp.LNd998w.color_00B8F5;
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), Mp.LNd998w.white));
        gradientDrawable.setCornerRadius(50.0f);
        gradientDrawable.setStroke(4, fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), i10));
        textView.setBackground(gradientDrawable);
        int dimensionPixelSize = textView.getContext().getResources().getDimensionPixelSize(Mp.N1vNRFSd.dimen_10dp);
        int i11 = dimensionPixelSize / 2;
        textView.setPadding(dimensionPixelSize, i11, dimensionPixelSize, i11);
        textView.setClickable(true);
        textView.setFocusable(true);
    }

    public final void k1RnCK1W(String value, String deepLink) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        ivfTYNl = value;
        rjljd6i = deepLink;
        ivfTYNl = (value == null || value.length() == 0) ? "0" : String.valueOf((int) Float.parseFloat(StringsKt.replace$default(StringsKt.replace$default(ivfTYNl, ",", "", false, 4, (Object) null), "₹", "", false, 4, (Object) null)));
    }

    public final boolean kOOHmYh() {
        return mK94T;
    }

    public final ArrayList m7KrVcu() {
        return n84TFkA9;
    }

    public final String mK94T() {
        return osx7Pl0E;
    }

    public final PNhZ1c myMyVU() {
        return egsKh;
    }

    public final String n84TFkA9() {
        return q1ORKN;
    }

    public final void nZaGFW(boolean z10) {
        z3luKc = z10;
    }

    public final String nyeBEo() {
        return eLbhX59K;
    }

    public final void o2Yc6s8(String str) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                ArrayList arrayList = (ArrayList) new Gson().fromJson(str, new TypeToken<ArrayList<ProtipData>>() { // from class: net.one97.paytm.referral.utility.CommonUtility$updateTxnTypeIdentifierData$type$1
                }.getType());
                if (arrayList != null && !arrayList.isEmpty()) {
                    jAM6dcNA = arrayList;
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public final long oFBLnx7(Object obj) {
        try {
            if (obj instanceof Long) {
                return ((Number) obj).longValue();
            }
            if (obj instanceof Integer) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                return Long.parseLong((String) obj);
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final void oG3PNj(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        n84TFkA9 = list;
    }

    public final void oZ7qYn() {
        rtsRj = null;
    }

    public final boolean oqgjooY() {
        return uYRSwDm;
    }

    public final String osx7Pl0E(String smartLink, boolean z10) {
        Intrinsics.checkNotNullParameter(smartLink, "smartLink");
        if (!z10) {
            return smartLink;
        }
        if (StringsKt.contains$default((CharSequence) smartLink, (CharSequence) "?", false, 2, (Object) null)) {
            return smartLink + "&src=p4b";
        }
        return smartLink + "?src=p4b";
    }

    public final String oyaOvpOs() {
        return qLLw0g;
    }

    public final void pGHyP(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        eLbhX59K = value;
    }

    public final void pIeOLUO0(boolean z10) {
        mK94T = z10;
    }

    public final boolean pXVfQS() {
        String strIQPti;
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        return (!n1vNRFSd.gOqrBax() || (strIQPti = n1vNRFSd.iQPti()) == null || strIQPti.length() == 0) ? false : true;
    }

    public final void pfHToxF(Integer num) {
        try {
            CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
            Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C6.AAnYcst homeLaunchPreference = companion.getHomeLaunchPreference(applicationContext);
            boolean z10 = (num != null ? num.intValue() : 0) > 0;
            homeLaunchPreference.eImdmIyv("SCRATCH_CARD_LOCAL_COUNT_STATUS", z10, false);
            if (z10) {
                homeLaunchPreference.nyeBEo("scratch_card_widget_cache_key", ZQB7k.eszJ2B0a.ivfTYNl(), false);
            }
        } catch (Exception unused) {
        }
    }

    public final void pv6OM(boolean z10) {
        uYRSwDm = z10;
    }

    public final void qCP0O(String str) {
        qLLw0g = str;
    }

    public final GradientDrawable qLLw0g(int i10, int i11, Integer num) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i10);
        if (i11 > 0 && num != null) {
            gradientDrawable.setStroke(i11, num.intValue());
        }
        return gradientDrawable;
    }

    public final boolean r5PETn(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.length() == 0) {
                return false;
            }
            ArrayList arrayList = (ArrayList) new Gson().fromJson(str, new TypeToken<ArrayList<ProtipData>>() { // from class: net.one97.paytm.referral.utility.CommonUtility$updateProTipData$type$1
            }.getType());
            if (arrayList == null || arrayList.isEmpty() || arrayList.size() <= 0) {
                return false;
            }
            rJCQt16 = arrayList;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void rCZ0V(String value, String deepLink) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        try {
            eLbhX59K = value;
            dUI84 = deepLink;
            if (value != null && value.length() != 0) {
                eLbhX59K = String.valueOf((int) Float.parseFloat(StringsKt.replace$default(StringsKt.replace$default(eLbhX59K, ",", "", false, 4, (Object) null), "₹", "", false, 4, (Object) null)));
                return;
            }
            eLbhX59K = "0";
        } catch (Exception unused) {
            eLbhX59K = "0";
        }
    }

    public final void rE2D9ww(boolean z10) {
        eTQUrp = z10;
    }

    public final ArrayList rJCQt16() {
        return rtsRj;
    }

    public final void rjljd6i() {
        nyeBEo = new HashMap();
        mK94T = false;
        eTQUrp = false;
        c1pvtY = new HashMap();
        eImdmIyv = new HashMap();
    }

    public final String rrOpSI() {
        return oyaOvpOs;
    }

    public final ArrayList rtsRj() {
        if (!jAM6dcNA.isEmpty()) {
            return jAM6dcNA;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) new Gson().fromJson(sgXstV(), new TypeToken<ArrayList<ProtipData>>() { // from class: net.one97.paytm.referral.utility.CommonUtility$getBLNTProTipData$type$1
        }.getType());
        return (arrayList2 == null || arrayList2.isEmpty()) ? arrayList : arrayList2;
    }

    public final HashMap sMxPLer() {
        return jdF33N;
    }

    public final HashMap sVizei() {
        return fk0tr;
    }

    public final void sgCXktTD(String value, String deepLink) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        zDWsfFRp = value;
        zDWsfFRp = (value == null || value.length() == 0) ? "0" : StringsKt.replace$default(zDWsfFRp, ",", "", false, 4, (Object) null);
        oZ7qYn = deepLink;
    }

    public final String sgXstV() {
        return "[{\"type\":\"BLNT_P2M_NON_PAYTM\",\"title\":\"Send Money on Paytm QRs to earn Gold Coins\",\"ctaText\":\"Send Money\",\"ctaDeeplink\":\"paytmmp://pay-scanqr\"},{\"type\":\"BLNT_P2P_NON_PAYTM\",\"title\":\"Send money to Paytm users to Earn more Gold Coins\",\"ctaText\":\"Send Money\",\"ctaDeeplink\":\"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=1&keyboard_type=1&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=upi_sc_blnt&login_required=true\"},{\"type\":\"BLNT_GENERIC\",\"title\":\"You get 1 Gold Coin for every ₹100 paid\",\"ctaText\":\"Send Money\",\"ctaDeeplink\":\"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=1&keyboard_type=1&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=upi_sc_blnt&login_required=true\"}]";
    }

    public final void supclA() {
        bsO5Vo = new PNhZ1c();
    }

    public final void u4hrVG5i(boolean z10) {
        uTIfLNK0 = z10;
    }

    public final String uTIfLNK0(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return str == null ? "" : str;
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, "https://", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "http://", false, 2, (Object) null)) {
            return string;
        }
        if (StringsKt.startsWith$default(lowerCase, "https:", false, 2, (Object) null)) {
            String strSubstring = string.substring(6);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return "https://" + StringsKt.trimStart(strSubstring, '/');
        }
        if (StringsKt.startsWith$default(lowerCase, "http:", false, 2, (Object) null)) {
            String strSubstring2 = string.substring(5);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return "http://" + StringsKt.trimStart(strSubstring2, '/');
        }
        if (StringsKt.startsWith$default(lowerCase, "https", false, 2, (Object) null)) {
            String strSubstring3 = string.substring(5);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            return "https://" + StringsKt.trimStart(strSubstring3, '/');
        }
        if (!StringsKt.startsWith$default(lowerCase, "http", false, 2, (Object) null)) {
            return "https://" + string;
        }
        String strSubstring4 = string.substring(4);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return "https://" + StringsKt.trimStart(strSubstring4, '/');
    }

    public final AppCompatActivity uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public final boolean wZvYQ() {
        return Intrinsics.areEqual("p4b", net.one97.paytm.vipcashback.helper.N1vNRFSd.zDWsfFRp().aXYSYCVY());
    }

    public final int wtGiK9b(String str, String str2) {
        try {
            try {
                return Color.parseColor(str);
            } catch (Exception unused) {
                return Color.parseColor(str2);
            }
        } catch (Exception unused2) {
            return Color.parseColor("#000000");
        }
    }

    public final void yRhi0ouT(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        aXYSYCVY = value;
    }

    public final String ydGaB1bU() {
        return oZ7qYn;
    }

    public final PNhZ1c yiLiUsMh() {
        return bsO5Vo;
    }

    public final void yxejkub(CJRCommonNetworkCall.MethodType type, String url, Map header, IJRPaytmDataModel model, String str, AfGFIA result, String screenName, CJRCommonNetworkCall.UserFacing userFacing, int i10, Context context, int i11, int i12, ConcurrentHashMap concurrentHashMap) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        if (TextUtils.isEmpty(screenName)) {
            screenName = SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY;
        }
        CJRCommonNetworkCallBuilder paytmCommonApiListener = CommonMethods.eszJ2B0a.aNB31q().setType(type).setUrl(url).setVerticalId(CJRCommonNetworkCall.VerticalId.CASHBACK).setUserFacing(userFacing).setScreenName(screenName).setRequestBody(str).setRequestHeaders(header).setModel(model).setPaytmCommonApiListener(new AAnYcst(result));
        if (i11 != 0) {
            paytmCommonApiListener.setTimeOut(i11);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = paytmCommonApiListener.build();
        if (context == null) {
            context = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        }
        switch (i10) {
            case 0:
                if (cJRCommonNetworkCallBuild != null) {
                    cJRCommonNetworkCallBuild.performNetworkRequest();
                }
                break;
            case 1:
                if (context != null && p497q7.Lx1jI.eGN7m5(context)) {
                    cJRCommonNetworkCallBuild.performNetworkRequest();
                    break;
                }
                break;
            case 2:
                if (context != null) {
                    if (!p497q7.Lx1jI.eGN7m5(context)) {
                        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
                        result.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallBuild));
                    } else {
                        cJRCommonNetworkCallBuild.performNetworkRequest();
                    }
                }
                break;
            case 3:
                if (context != null) {
                    if (!p497q7.Lx1jI.eGN7m5(context)) {
                        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
                        result.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallBuild));
                    } else {
                        result.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst());
                        cJRCommonNetworkCallBuild.performNetworkRequest();
                    }
                }
                break;
            case 4:
                if (context != null) {
                    if (!p497q7.Lx1jI.eGN7m5(context)) {
                        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
                        result.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallBuild));
                        new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallBuild);
                    } else {
                        cJRCommonNetworkCallBuild.performNetworkRequest();
                        Unit unit = Unit.INSTANCE;
                    }
                }
                break;
            case 5:
                if (context != null) {
                    if (!p497q7.Lx1jI.eGN7m5(context)) {
                        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
                        result.postValue(new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallBuild));
                    } else {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY().plus(ceTXybVl), null, new MY3jR(i12, cJRCommonNetworkCallBuild, null), 2, null);
                    }
                }
                break;
            case 6:
                if (context != null) {
                    String strPerformNetworkRequestWithId = cJRCommonNetworkCallBuild.performNetworkRequestWithId();
                    if ((model instanceof CashBackTxnOrderStatus) && concurrentHashMap != null) {
                        String uniqueIdentifier = ((CashBackTxnOrderStatus) model).getUniqueIdentifier();
                        if (uniqueIdentifier == null) {
                            uniqueIdentifier = "";
                        }
                        concurrentHashMap.put(strPerformNetworkRequestWithId, uniqueIdentifier);
                        break;
                    }
                }
                break;
        }
    }

    public final String z3luKc() {
        return ivfTYNl;
    }

    public final void zDWsfFRp(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        fk0tr.put(str, Boolean.TRUE);
    }

    public final void zPJpxWz() {
        egsKh = null;
    }

    public final void zgyCN88q(boolean z10) {
        gA0EO = z10;
    }

    public final boolean zlPyDfl(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Double) {
            return Intrinsics.areEqual((Double) obj, 1.0d);
        }
        if (obj instanceof Integer) {
            return Intrinsics.areEqual(obj, (Object) 1);
        }
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        return (str.equals("1") || str.equals("0")) ? str.equals("1") : StringsKt.equals(str, "true", true);
    }
}
