package Gq;

import Z9.Ncz6mJ;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanEvent;
import tf9n8a5.KPH7ZX6;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MY3jR ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(MY3jR mY3jR, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = mY3jR;
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RFQ3AA8(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RFQ3AA8(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0171  */
    /* JADX WARN: Code duplicated, block: B:53:0x0197  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolBoxBoolean;
        boolean z10;
        Display.Mode mode;
        Display display;
        Display.Mode mode2;
        Boolean boolBoxBoolean2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            MY3jR mY3jR = this.ihueSqAL;
            Object systemService = this.zhrt.getSystemService("display");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            mY3jR.eLbhX59K = (DisplayManager) systemService;
            DisplayManager displayManager = this.ihueSqAL.eLbhX59K;
            Intrinsics.checkNotNull(displayManager);
            displayManager.registerDisplayListener(n1vNRFSd, new Handler(Looper.getMainLooper()));
            ArrayList arrayList = new ArrayList();
            DisplayManager displayManager2 = this.ihueSqAL.eLbhX59K;
            Display[] displays = displayManager2 != null ? displayManager2.getDisplays() : null;
            Intrinsics.checkNotNull(displays);
            String strZDWsfFRp = null;
            for (Display display2 : displays) {
                if (display2 != null && display2.getDisplayId() != 0) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    this.ihueSqAL.getClass();
                    String string = display2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringsKt.substringBefore$default(StringsKt.substringAfter$default(string, "owner ", (String) null, 2, (Object) null), " ", (String) null, 2, (Object) null);
                    logUtil.getClass();
                    String string2 = display2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    MY3jR.osx7Pl0E = StringsKt.substringBefore$default(StringsKt.substringAfter$default(string2, "owner ", (String) null, 2, (Object) null), " ", (String) null, 2, (Object) null);
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Context context = this.zhrt;
                    String string3 = display2.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    String packageName = StringsKt.substringBefore$default(StringsKt.substringAfter$default(string3, "owner ", (String) null, 2, (Object) null), " ", (String) null, 2, (Object) null);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    strZDWsfFRp = O4Wup9pT.zDWsfFRp(context, packageName, null, null);
                    if (strZDWsfFRp == null) {
                        strZDWsfFRp = "";
                    }
                    if (strZDWsfFRp.length() == 0) {
                        MY3jR.osx7Pl0E = null;
                    }
                    arrayList.add(strZDWsfFRp);
                }
            }
            DisplayManager displayManager3 = this.ihueSqAL.eLbhX59K;
            if (displayManager3 != null) {
                displayManager3.unregisterDisplayListener(n1vNRFSd);
            }
            if (arrayList.size() > 0) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    Object systemService2 = this.zhrt.getSystemService("media_router");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.media.MediaRouter");
                    MediaRouter mediaRouter = (MediaRouter) systemService2;
                    int i11 = Build.VERSION.SDK_INT;
                    this.ihueSqAL.eszJ2B0a = mediaRouter.getDefaultRoute().getPresentationDisplay();
                    MY3jR mY3jR2 = this.ihueSqAL;
                    if (mY3jR2.eszJ2B0a != null) {
                        mY3jR2.aXYSYCVY = mediaRouter.getDefaultRoute().getPresentationDisplay().getName();
                        MediaRouter.RouteInfo selectedRoute = mediaRouter.getSelectedRoute(1);
                        CharSequence name = selectedRoute.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.contains$default(name, (CharSequence) "Phone", false, 2, (Object) null)) {
                            if (i11 < 30) {
                                LogUtil logUtil2 = LogUtil.INSTANCE;
                                this.ihueSqAL.getClass();
                                String str = KPH7ZX6.eszJ2B0a;
                                CharSequence name2 = selectedRoute.getName();
                                String str2 = this.ihueSqAL.aXYSYCVY;
                                Objects.toString(name2);
                                logUtil2.getClass();
                                this.ihueSqAL.aXYSYCVY = String.valueOf(strZDWsfFRp);
                            } else {
                                LogUtil logUtil3 = LogUtil.INSTANCE;
                                this.ihueSqAL.getClass();
                                String str3 = KPH7ZX6.eszJ2B0a;
                                String str4 = this.ihueSqAL.aXYSYCVY;
                                logUtil3.getClass();
                            }
                            String str5 = this.ihueSqAL.aXYSYCVY;
                            if (str5 != null) {
                                String lowerCase = str5.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (lowerCase != null) {
                                    boolBoxBoolean = Boxing.boxBoolean(StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "tv", false, 2, (Object) null));
                                } else {
                                    boolBoxBoolean = null;
                                }
                            } else {
                                boolBoxBoolean = null;
                            }
                            Intrinsics.checkNotNull(boolBoxBoolean);
                            if (!boolBoxBoolean.booleanValue()) {
                                String str6 = this.ihueSqAL.aXYSYCVY;
                                if (str6 != null) {
                                    String lowerCase2 = str6.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (lowerCase2 != null) {
                                        boolBoxBoolean2 = Boxing.boxBoolean(StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "built-in screen", false, 2, (Object) null));
                                    } else {
                                        boolBoxBoolean2 = null;
                                    }
                                } else {
                                    boolBoxBoolean2 = null;
                                }
                                Intrinsics.checkNotNull(boolBoxBoolean2);
                                z10 = boolBoxBoolean2.booleanValue();
                            }
                            Display display3 = this.ihueSqAL.eszJ2B0a;
                            boolean z11 = display3 != null && display3.getState() == 1;
                            Display display4 = this.ihueSqAL.eszJ2B0a;
                            boolean z12 = (display4 == null || (mode = display4.getMode()) == null || mode.getPhysicalHeight() != 16 || (display = this.ihueSqAL.eszJ2B0a) == null || (mode2 = display.getMode()) == null || mode2.getPhysicalWidth() != 16) ? false : true;
                            boolean z13 = StringsKt.contains$default((CharSequence) String.valueOf(this.ihueSqAL.eszJ2B0a), (CharSequence) "state OFF", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) String.valueOf(this.ihueSqAL.eszJ2B0a), (CharSequence) "isValid=false", false, 2, (Object) null);
                            if (!z10 && !z13 && !z11 && !z12) {
                                Display display5 = this.ihueSqAL.eszJ2B0a;
                                Boolean boolBoxBoolean3 = display5 != null ? Boxing.boxBoolean(display5.isValid()) : null;
                                Intrinsics.checkNotNull(boolBoxBoolean3);
                                if (boolBoxBoolean3.booleanValue()) {
                                    return ScanEvent.UNSAFE;
                                }
                            }
                            LogUtil logUtil4 = LogUtil.INSTANCE;
                            this.ihueSqAL.getClass();
                            Objects.toString(this.ihueSqAL.eszJ2B0a);
                            logUtil4.getClass();
                        } else {
                            LogUtil logUtil5 = LogUtil.INSTANCE;
                            this.ihueSqAL.getClass();
                            CharSequence name3 = selectedRoute.getName();
                            CharSequence description = selectedRoute.getDescription();
                            Objects.toString(name3);
                            Objects.toString(description);
                            logUtil5.getClass();
                        }
                    } else {
                        LogUtil.INSTANCE.getClass();
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil6 = LogUtil.INSTANCE;
            this.ihueSqAL.getClass();
            logUtil6.error("ScreenSharingDetection", ">>>>>>>>>>>> detectScreenMirroring: Error: " + e10, e10);
        }
        return ScanEvent.SAFE;
    }
}
