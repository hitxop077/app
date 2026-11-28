package net.one97.paytm.pluginupi.lite;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001RB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0089\u0001\u0010\u001f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J:\u0010%\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00042#\u0010\u001e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0004\b%\u0010&J9\u0010(\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010)JO\u0010,\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000428\u0010\u001e\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00060*¢\u0006\u0004\b,\u0010-R\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00102R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00102R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00102R\u001b\u0010D\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010G\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010CR\u001b\u0010J\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010A\u001a\u0004\bI\u0010CR\u001b\u0010M\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010A\u001a\u0004\bL\u0010CR\u001b\u0010O\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bN\u0010CR\u001b\u0010Q\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bP\u0010C¨\u0006S"}, d2 = {"Lnet/one97/paytm/pluginupi/lite/UpiPluginAuthHelper;", "", "<init>", "()V", "", "message", "", "ceTXybVl", "(Ljava/lang/String;)V", "d3penA", AddMoneyConstants.THIRD_PARTY_ERROR, "jAM6dcNA", "rtsRj", "f4bPf", "fk0tr", "Lnet/one97/paytm/activity/PaytmActivity;", "activity", "pspName", "flowName", "screenName", "", "onlyCheckDeviceBindingStatus", "autoDeviceBinding", "isForceDeviceBinding", "reason", "subReason", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, p524r4.HicDZW.KEY_ACC_REF_ID, "Lnet/one97/paytm/pluginupi/lite/UpiPluginAuthHelper$MY3jR;", "callback", "z3luKc", "(Lnet/one97/paytm/activity/PaytmActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Lnet/one97/paytm/pluginupi/lite/UpiPluginAuthHelper$MY3jR;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "pspId", "nyeBEo", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "verticalName", "n84TFkA9", "(Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Ljava/lang/String;)Z", "Lkotlin/Function2;", "boolean", "oyaOvpOs", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Ljava/lang/ref/WeakReference;", "aXYSYCVY", "Ljava/lang/ref/WeakReference;", "eLbhX59K", "Ljava/lang/String;", "zDWsfFRp", "ivfTYNl", "Z", "osx7Pl0E", "dUI84", "oZ7qYn", "rjljd6i", "zPJpxWz", "qLLw0g", "Lnet/one97/paytm/pluginupi/lite/UpiPluginAuthHelper$MY3jR;", "q1ORKN", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "uTIfLNK0", "uYRSwDm", "Lkotlin/Lazy;", "eTQUrp", "()Ljava/lang/String;", "IS_DEVICE_BINDED_FALSE", "yxejkub", "mK94T", "DEVICE_BINDING_STATUS_IS_FALSE", "mTWLV", "jdF33N", "PSP_NAME_IS_NULL_OR_EMPTY", "rJCQt16", "gA0EO", "SYNC_REMOTELY_PSP_NAME_IS_NULL_OR_EMPTY", "c1pvtY", "BIND_STATUS_PSP_NAME_IS_NULL_OR_EMPTY", "eImdmIyv", "DEVICE_BINDING_EXISTING_FALSE", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginAuthHelper {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public static boolean isForceDeviceBinding;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public static String screenName;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public static boolean autoDeviceBinding;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public static String reason;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public static boolean onlyCheckDeviceBindingStatus;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    public static CJRCommonNetworkCall.VerticalId verticalId;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public static MY3jR callback;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public static String subReason;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    public static String accRefId;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public static String flowName;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public static String pspName;
    public static final UpiPluginAuthHelper eszJ2B0a = new UpiPluginAuthHelper();

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public static WeakReference activity = new WeakReference(null);

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    public static final Lazy IS_DEVICE_BINDED_FALSE = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginAuthHelper.q1ORKN();
        }
    });

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    public static final Lazy DEVICE_BINDING_STATUS_IS_FALSE = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.O0DWnU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginAuthHelper.qLLw0g();
        }
    });

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    public static final Lazy PSP_NAME_IS_NULL_OR_EMPTY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.QLaNltKD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginAuthHelper.uTIfLNK0();
        }
    });

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    public static final Lazy SYNC_REMOTELY_PSP_NAME_IS_NULL_OR_EMPTY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.YcaGN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginAuthHelper.uYRSwDm();
        }
    });

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata */
    public static final Lazy BIND_STATUS_PSP_NAME_IS_NULL_OR_EMPTY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.CWlPQz9u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginAuthHelper.rjljd6i();
        }
    });

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata */
    public static final Lazy DEVICE_BINDING_EXISTING_FALSE = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.BgOcqi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginAuthHelper.zPJpxWz();
        }
    });
    public static final int oyaOvpOs = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            UpiPluginAuthHelper.eszJ2B0a.jAM6dcNA(debError);
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                UpiPluginAuthHelper.eszJ2B0a.rtsRj();
            } else {
                UpiPluginAuthHelper upiPluginAuthHelper = UpiPluginAuthHelper.eszJ2B0a;
                upiPluginAuthHelper.jAM6dcNA(upiPluginAuthHelper.eTQUrp());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a();

        void fail(String str);
    }

    private UpiPluginAuthHelper() {
    }

    public static /* synthetic */ boolean bsO5Vo(UpiPluginAuthHelper upiPluginAuthHelper, String str, CJRCommonNetworkCall.VerticalId verticalId2, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            verticalId2 = null;
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        return upiPluginAuthHelper.n84TFkA9(str, verticalId2, str2, str3);
    }

    public static final String q1ORKN() {
        return "IS_DEVICE_BINDED_FALSE";
    }

    public static final String qLLw0g() {
        return "DEVICE_BINDING_STATUS_IS_FALSE";
    }

    public static final String rjljd6i() {
        return "BIND_STATUS_PSP_NAME_IS_NULL_OR_EMPTY";
    }

    public static final Unit sMxPLer(Function2 function2, String str) {
        if (str == null || str.length() == 0) {
            function2.invoke(Boolean.FALSE, eszJ2B0a.c1pvtY());
            return Unit.INSTANCE;
        }
        UpiPluginAuthHelper upiPluginAuthHelper = eszJ2B0a;
        boolean zBsO5Vo = bsO5Vo(upiPluginAuthHelper, str, null, null, null, 14, null);
        function2.invoke(Boolean.valueOf(zBsO5Vo), zBsO5Vo ? null : upiPluginAuthHelper.eImdmIyv());
        return Unit.INSTANCE;
    }

    public static final String uTIfLNK0() {
        return "PSP_NAME_IS_NULL_OR_EMPTY";
    }

    public static final String uYRSwDm() {
        return "SYNC_REMOTELY_PSP_NAME_IS_NULL_OR_EMPTY";
    }

    public static final Unit wtGiK9b(Function1 function1, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            eszJ2B0a.ceTXybVl("UpiPluginAuthHelper - getPspNameFromAccRefId -> " + ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K()).getAlertMessage());
            function1.invoke(null);
            return Unit.INSTANCE;
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2;
            eszJ2B0a.ceTXybVl("UpiPluginAuthHelper - getPspNameFromAccRefId -> " + aAnYcst.eLbhX59K());
            function1.invoke(aAnYcst.eLbhX59K());
        }
        return Unit.INSTANCE;
    }

    public static final String zPJpxWz() {
        return "DEVICE_BINDING_EXISTING_FALSE";
    }

    public final String c1pvtY() {
        return (String) BIND_STATUS_PSP_NAME_IS_NULL_OR_EMPTY.getValue();
    }

    public final void ceTXybVl(String message) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8(), message);
    }

    public final void d3penA() {
        activity = new WeakReference(null);
        flowName = null;
        screenName = null;
        pspName = null;
        onlyCheckDeviceBindingStatus = false;
        autoDeviceBinding = false;
        isForceDeviceBinding = false;
        reason = null;
        subReason = null;
        callback = null;
    }

    public final String eImdmIyv() {
        return (String) DEVICE_BINDING_EXISTING_FALSE.getValue();
    }

    public final String eTQUrp() {
        return (String) IS_DEVICE_BINDED_FALSE.getValue();
    }

    public final void f4bPf() {
        String str = pspName;
        if (str == null || str.length() == 0) {
            ceTXybVl("PSP name is null or empty - setting blank now");
            jAM6dcNA(jdF33N());
            return;
        }
        if (onlyCheckDeviceBindingStatus) {
            String str2 = pspName;
            Intrinsics.checkNotNull(str2);
            if (n84TFkA9(str2, verticalId, flowName, screenName)) {
                rtsRj();
                return;
            } else {
                jAM6dcNA(mK94T());
                return;
            }
        }
        if (isForceDeviceBinding) {
            fk0tr();
            return;
        }
        if (autoDeviceBinding) {
            String str3 = pspName;
            Intrinsics.checkNotNull(str3);
            if (bsO5Vo(this, str3, null, null, null, 14, null)) {
                rtsRj();
            } else {
                ceTXybVl("starting device binding as device binding status is false");
                fk0tr();
            }
        }
    }

    public final void fk0tr() {
        AAnYcst aAnYcst = new AAnYcst();
        Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
        PaytmActivity paytmActivity = (PaytmActivity) activity.get();
        String str = pspName;
        String str2 = str == null ? "" : str;
        String str3 = accRefId;
        Zj.LNd998w.zDWsfFRp(paytmActivity, aAnYcst, autoDeviceBinding, isForceDeviceBinding, flowName, screenName, reason, subReason, str2, str3 == null ? "" : str3, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    public final String gA0EO() {
        return (String) SYNC_REMOTELY_PSP_NAME_IS_NULL_OR_EMPTY.getValue();
    }

    public final void jAM6dcNA(String error) {
        MY3jR mY3jR = callback;
        if (mY3jR != null) {
            mY3jR.fail(error);
        }
        d3penA();
    }

    public final String jdF33N() {
        return (String) PSP_NAME_IS_NULL_OR_EMPTY.getValue();
    }

    public final String mK94T() {
        return (String) DEVICE_BINDING_STATUS_IS_FALSE.getValue();
    }

    public final boolean n84TFkA9(String pspName2, CJRCommonNetworkCall.VerticalId verticalName, String flowName2, String screenName2) {
        Intrinsics.checkNotNullParameter(pspName2, "pspName");
        return verticalName == null ? Intrinsics.areEqual(Zj.LNd998w.eszJ2B0a.ivfTYNl(pspName2, flowName2, screenName2), Boolean.TRUE) : Zj.LNd998w.eszJ2B0a.osx7Pl0E(verticalName, pspName2, flowName2, screenName2);
    }

    public final void nyeBEo(String accRefId2, final Function1 callback2) {
        Intrinsics.checkNotNullParameter(accRefId2, "accRefId");
        Intrinsics.checkNotNullParameter(callback2, "callback");
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.aXYSYCVY(accRefId2, new Function1() { // from class: net.one97.paytm.pluginupi.lite.FsJiNjAN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginAuthHelper.wtGiK9b(callback2, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    public final void oyaOvpOs(String accRefId2, final Function2 callback2) {
        Intrinsics.checkNotNullParameter(accRefId2, "accRefId");
        Intrinsics.checkNotNullParameter(callback2, "callback");
        nyeBEo(accRefId2, new Function1() { // from class: net.one97.paytm.pluginupi.lite.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginAuthHelper.sMxPLer(callback2, (String) obj);
            }
        });
    }

    public final void rtsRj() {
        MY3jR mY3jR = callback;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        d3penA();
    }

    public final void z3luKc(PaytmActivity activity2, String pspName2, String flowName2, String screenName2, boolean onlyCheckDeviceBindingStatus2, boolean autoDeviceBinding2, boolean isForceDeviceBinding2, String reason2, String subReason2, CJRCommonNetworkCall.VerticalId verticalId2, String accRefId2, MY3jR callback2) {
        Intrinsics.checkNotNullParameter(pspName2, "pspName");
        Intrinsics.checkNotNullParameter(flowName2, "flowName");
        Intrinsics.checkNotNullParameter(callback2, "callback");
        activity = new WeakReference(activity2);
        flowName = flowName2;
        screenName = screenName2;
        pspName = pspName2;
        onlyCheckDeviceBindingStatus = onlyCheckDeviceBindingStatus2;
        autoDeviceBinding = autoDeviceBinding2;
        isForceDeviceBinding = isForceDeviceBinding2;
        reason = reason2;
        if (subReason2 == null || subReason2.length() == 0) {
            subReason = verticalId2 != null ? verticalId2.value : null;
        } else {
            subReason = subReason2;
        }
        verticalId = verticalId2;
        callback = callback2;
        accRefId = accRefId2;
        f4bPf();
    }
}
