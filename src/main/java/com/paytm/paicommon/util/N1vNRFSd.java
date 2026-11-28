package com.paytm.paicommon.util;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.window.layout.JQAVH;
import androidx.window.layout.XbU7b;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.storefront.utils.GAUtil;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        float F$0;
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.oZ7qYn(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p6.LNd998w.MY3jR.values().length];
            try {
                iArr[p6.LNd998w.MY3jR.PUSH_SIGNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p6.LNd998w.MY3jR.SIGNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p6.LNd998w.MY3jR.BANK_SIGNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.dUI84(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object dUI84(Context context, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Exception exc;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objOZ7qYn = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objOZ7qYn);
                try {
                    boolean zYxejkub = yxejkub(context);
                    Configuration configuration = context.getResources().getConfiguration();
                    String strQLLw0g = qLLw0g(configuration.orientation);
                    Intrinsics.checkNotNull(configuration);
                    String strQ1ORKN = q1ORKN(configuration, configuration.orientation);
                    if (!zYxejkub) {
                        return zPJpxWz(strQLLw0g, strQ1ORKN);
                    }
                    rfq3aa9.label = 1;
                    objOZ7qYn = oZ7qYn(context, configuration, strQLLw0g, strQ1ORKN, rfq3aa9);
                    if (objOZ7qYn == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e10) {
                    e = e10;
                    exc = e;
                    exc.getMessage();
                    return "NUNP";
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(objOZ7qYn);
                } catch (Exception e11) {
                    exc = e11;
                    exc.getMessage();
                    return "NUNP";
                }
            }
            return (String) objOZ7qYn;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Context context, Continuation continuation) {
        AAnYcst aAnYcst;
        float f10;
        int i10;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i11 = aAnYcst.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i11 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = aAnYcst.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Build.VERSION.SDK_INT < 30) {
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    return ((float) displayMetrics.widthPixels) / displayMetrics.density < 600.0f ? "F" : "UF";
                }
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                Rect bounds = currentWindowMetrics.getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                int i13 = (int) (iWidth / context.getResources().getDisplayMetrics().density);
                int i14 = (int) (iHeight / context.getResources().getDisplayMetrics().density);
                float fMax = Math.max(i13, i14) / Math.min(i13, i14);
                XbU7b xbU7bZDWsfFRp = XbU7b.eszJ2B0a.zDWsfFRp(context);
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                HicDZW hicDZWAXYSYCVY = xbU7bZDWsfFRp.aXYSYCVY((Activity) context);
                aAnYcst.I$0 = i13;
                aAnYcst.F$0 = fMax;
                aAnYcst.label = 1;
                Object objMK94T = Lx1jI.mK94T(hicDZWAXYSYCVY, aAnYcst);
                if (objMK94T == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objMK94T;
                f10 = fMax;
                i10 = i13;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f10 = aAnYcst.F$0;
                i10 = aAnYcst.I$0;
                ResultKt.throwOnFailure(obj);
            }
            List listEszJ2B0a = ((JQAVH) obj).eszJ2B0a();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listEszJ2B0a) {
                if (obj2 instanceof androidx.window.layout.RFQ3AA8) {
                    arrayList.add(obj2);
                }
            }
            androidx.window.layout.RFQ3AA8 rfq3aa8 = (androidx.window.layout.RFQ3AA8) CollectionsKt.firstOrNull((List) arrayList);
            if (Intrinsics.areEqual(rfq3aa8 != null ? rfq3aa8.getState() : null, androidx.window.layout.RFQ3AA8.AAnYcst.zDWsfFRp)) {
                return "HO";
            }
            if (rfq3aa8 == null || i10 < 600 || f10 >= 2.0d) {
                return (i10 < 600 || ((double) f10) > 2.0d) ? "F" : "UF";
            }
            return "UF";
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return "UF";
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    public final Map ivfTYNl(p466p6.Lx1jI signalEvent, p466p6.RFQ3AA8 config, p6.LNd998w.MY3jR sdkType) {
        List bankVerticalList;
        List list;
        String lowerCase;
        Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonObject asJsonObject = JsonParser.parseString(String.valueOf(signalEvent.getPayload())).getAsJsonObject();
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
        String lowerCase2 = null;
        boolean z10 = true;
        if (sdkType == mY3jR && asJsonObject.has(GAUtil.KEY_CMP_SRC)) {
            lowerCase2 = asJsonObject.has(GAUtil.KEY_CMP_SRC) ? asJsonObject.get(GAUtil.KEY_CMP_SRC).getAsString() : null;
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("sourceName + cmp_src >>>> - >>>>>>" + lowerCase2, new Object[0]);
            bv3FS.zDWsfFRp(mY3jR).oZ7qYn(">>>config?.oclSignalOnSf" + config.getOclSignalOnSf(), new Object[0]);
            if (Intrinsics.areEqual(config.getOclSignalOnSf(), Boolean.TRUE) && lowerCase2 != null && StringsKt.equals(lowerCase2, "cust-bank", true)) {
                linkedHashMap.put("sfevent", signalEvent);
                return linkedHashMap;
            }
            if (Intrinsics.areEqual(config.getOclSignalOnSf(), Boolean.FALSE) && lowerCase2 != null && StringsKt.equals(lowerCase2, "cust-bank", true)) {
                return linkedHashMap;
            }
            linkedHashMap.put("normalEvent", signalEvent);
            return linkedHashMap;
        }
        if (sdkType != mY3jR || (!asJsonObject.has("vertical_name") && !asJsonObject.has("VERTICAL_NAME"))) {
            linkedHashMap.put("normalEvent", signalEvent);
            return linkedHashMap;
        }
        String asString = asJsonObject.has("vertical_name") ? asJsonObject.get("vertical_name").getAsString() : null;
        String asString2 = asJsonObject.has("VERTICAL_NAME") ? asJsonObject.get("VERTICAL_NAME").getAsString() : null;
        List bankVerticalList2 = config.getBankVerticalList();
        if (bankVerticalList2 == null || bankVerticalList2.isEmpty()) {
            z10 = false;
        } else {
            List bankVerticalList3 = config.getBankVerticalList();
            if (bankVerticalList3 != null) {
                List list2 = bankVerticalList3;
                if (asString != null) {
                    lowerCase = asString.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (!CollectionsKt.contains(list2, lowerCase)) {
                    bankVerticalList = config.getBankVerticalList();
                    if (bankVerticalList != null) {
                        list = bankVerticalList;
                        if (asString2 != null) {
                            lowerCase2 = asString2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        }
                        if (!CollectionsKt.contains(list, lowerCase2)) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                }
            } else {
                bankVerticalList = config.getBankVerticalList();
                if (bankVerticalList != null) {
                    list = bankVerticalList;
                    if (asString2 != null) {
                        lowerCase2 = asString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    }
                    if (!CollectionsKt.contains(list, lowerCase2)) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            }
        }
        Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).oZ7qYn("isBankVerticalContains>>>> - >>>>>>" + z10 + ">>>config?.oclSignalOnVertical" + config.getOclSignalOnVertical(), new Object[0]);
        if (Intrinsics.areEqual(config.getOclSignalOnVertical(), Boolean.TRUE) && z10) {
            linkedHashMap.put("bankevent", signalEvent);
            return linkedHashMap;
        }
        if (Intrinsics.areEqual(config.getOclSignalOnVertical(), Boolean.FALSE) && z10) {
            return linkedHashMap;
        }
        linkedHashMap.put("normalEvent", signalEvent);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(Context context, Configuration configuration, String str, String str2, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objELbhX59K = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            lNd998w.L$0 = str;
            lNd998w.L$1 = str2;
            lNd998w.label = 1;
            objELbhX59K = eLbhX59K(context, lNd998w);
            if (objELbhX59K == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) lNd998w.L$1;
            str = (String) lNd998w.L$0;
            ResultKt.throwOnFailure(objELbhX59K);
        }
        return "F" + ((String) objELbhX59K) + str + str2;
    }

    public final String osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
            Intrinsics.checkNotNullExpressionValue(networkOperatorName, "getNetworkOperatorName(...)");
            return networkOperatorName;
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public final String q1ORKN(Configuration configuration, int i10) {
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (i10 == 1) {
            i12 = i11;
        }
        if (i12 < 600) {
            return "S";
        }
        if (i12 < 600 || i11 >= 900) {
            return i12 >= 900 ? "L" : "UN";
        }
        return "M";
    }

    public final String qLLw0g(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "UN" : "L";
        }
        return "P";
    }

    public final String rjljd6i(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                Intrinsics.checkNotNull(networkInterfaceNextElement, "null cannot be cast to non-null type java.net.NetworkInterface");
                Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    Intrinsics.checkNotNull(inetAddressNextElement, "null cannot be cast to non-null type java.net.InetAddress");
                    InetAddress inetAddress = inetAddressNextElement;
                    if (!inetAddress.isLoopbackAddress()) {
                        String ipAddress = Formatter.formatIpAddress(inetAddress.hashCode());
                        Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).oZ7qYn("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") IP=" + ipAddress, new Object[0]);
                        return ipAddress;
                    }
                }
            }
            return null;
        } catch (SocketException e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).uTIfLNK0("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") " + e10, new Object[0]);
            return null;
        } catch (Exception e11) {
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).uTIfLNK0(p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") " + e11, new Object[0]);
            return null;
        }
    }

    public final String uTIfLNK0(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e10) {
            e10.getMessage();
            string = null;
        }
        return (string == null || string.length() == 0) ? UUID.randomUUID().toString() : string;
    }

    public final String uYRSwDm(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        int i10 = MY3jR.eszJ2B0a[sdkType.ordinal()];
        if (i10 == 1) {
            return "notificationSDK";
        }
        if (i10 == 2 || i10 == 3) {
            return "signalSDK";
        }
        throw new RuntimeException("Add VERTICAL NAME for the new SDK Type");
    }

    public final boolean yxejkub(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 30 || !packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle")) {
                return i10 >= 29 && packageManager.hasSystemFeature("android.hardware.type.foldable");
            }
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    public final p466p6.Lx1jI zDWsfFRp(p466p6.Lx1jI signalEvent, p466p6.RFQ3AA8 config, p6.LNd998w.MY3jR sdkType) {
        List bankVerticalList;
        List list;
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        JsonObject asJsonObject = JsonParser.parseString(String.valueOf(signalEvent.getPayload())).getAsJsonObject();
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.BANK_SIGNAL;
        boolean z10 = true;
        if (sdkType == mY3jR && asJsonObject.has(GAUtil.KEY_CMP_SRC)) {
            String asString = asJsonObject.has(GAUtil.KEY_CMP_SRC) ? asJsonObject.get(GAUtil.KEY_CMP_SRC).getAsString() : null;
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).oZ7qYn("filterBankEvents sourceName>>>> - >>>>>>" + asString + ">>>Bank Data config?.bankSignalOnVertical" + config.getBankSignalOnVertical() + ">>>bankSignalOnSf" + config.getBankSignalOnSf(), new Object[0]);
            if (Intrinsics.areEqual(config.getBankSignalOnSf(), Boolean.TRUE) && asString != null && StringsKt.equals(asString, "cust-bank", true)) {
                return signalEvent;
            }
            return null;
        }
        if (sdkType != mY3jR || (!asJsonObject.has("vertical_name") && !asJsonObject.has("VERTICAL_NAME"))) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).oZ7qYn("isBankVerticalContains>>>> - >>>>>>false", new Object[0]);
            return null;
        }
        String asString2 = asJsonObject.has("vertical_name") ? asJsonObject.get("vertical_name").getAsString() : null;
        String asString3 = asJsonObject.has("VERTICAL_NAME") ? asJsonObject.get("VERTICAL_NAME").getAsString() : null;
        List bankVerticalList2 = config.getBankVerticalList();
        if (bankVerticalList2 == null || bankVerticalList2.isEmpty()) {
            z10 = false;
        } else {
            List bankVerticalList3 = config.getBankVerticalList();
            if (bankVerticalList3 != null) {
                List list2 = bankVerticalList3;
                if (asString2 != null) {
                    lowerCase2 = asString2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                } else {
                    lowerCase2 = null;
                }
                if (!CollectionsKt.contains(list2, lowerCase2)) {
                    bankVerticalList = config.getBankVerticalList();
                    if (bankVerticalList != null) {
                        list = bankVerticalList;
                        if (asString3 != null) {
                            lowerCase = asString3.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        } else {
                            lowerCase = null;
                        }
                        if (!CollectionsKt.contains(list, lowerCase)) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                }
            } else {
                bankVerticalList = config.getBankVerticalList();
                if (bankVerticalList != null) {
                    list = bankVerticalList;
                    if (asString3 != null) {
                        lowerCase = asString3.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (!CollectionsKt.contains(list, lowerCase)) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            }
        }
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).oZ7qYn("isBankVerticalContains>>>> - >>>>>>" + z10 + ">>>Bank Data config?.bankSignalOnVertical" + config.getBankSignalOnVertical() + ">>>bankSignalOnSf" + config.getBankSignalOnSf(), new Object[0]);
        if (Intrinsics.areEqual(config.getBankSignalOnVertical(), Boolean.TRUE) && z10) {
            return signalEvent;
        }
        return null;
    }

    public final String zPJpxWz(String str, String str2) {
        return "N" + str + str2;
    }
}
