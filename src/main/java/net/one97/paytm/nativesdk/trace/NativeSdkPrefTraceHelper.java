package net.one97.paytm.nativesdk.trace;

import D7.GU39Hcg;
import D7.MY3jR;
import D7.RFQ3AA8;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/trace/NativeSdkPrefTraceHelper;", "", "<init>", "()V", "", "nativeSDK_GTM_Init", "", "attributeKey", "attributeValue", "putNativeSDK_GTM_Atrributes", "(Ljava/lang/String;Ljava/lang/String;)V", "", "stopTrace", "stopSDK_GTM_Init_Trace", "(Z)V", "nativeSDK_E2E", "putNativeSDK_E2E_Atrributes", "stopsNativeSDK_E2E_Trace", "LD7/RFQ3AA8;", "sdk_GTM_INIT", "LD7/RFQ3AA8;", "init_to_View_Rendered", "groupName", "Ljava/lang/String;", "flowSDKGTMPrefName", "flowSDKEndTEndName", "", "gtmStartTime", "J", "gtmInitToViewTime", "MAX_TRACE_LIMIT", "TraceName", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSdkPrefTraceHelper {
    private static final long MAX_TRACE_LIMIT = 6000;
    private static final String flowSDKEndTEndName = "SDK_PREF_E2E";
    private static final String flowSDKGTMPrefName = "SDK_GTM_PREF";
    private static final String groupName = "NativeSDK";
    private static long gtmInitToViewTime;
    private static long gtmStartTime;
    private static RFQ3AA8 init_to_View_Rendered;
    private static RFQ3AA8 sdk_GTM_INIT;
    public static final NativeSdkPrefTraceHelper INSTANCE = new NativeSdkPrefTraceHelper();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/nativesdk/trace/NativeSdkPrefTraceHelper$TraceName;", "", "<init>", "(Ljava/lang/String;I)V", "GTM_PREF_SDK_INIT", "APP_INIT_TO_RENDER_HOME", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum TraceName {
        GTM_PREF_SDK_INIT,
        APP_INIT_TO_RENDER_HOME;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<TraceName> getEntries() {
            return $ENTRIES;
        }
    }

    private NativeSdkPrefTraceHelper() {
    }

    public final void nativeSDK_E2E() {
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg(groupName, flowSDKEndTEndName, CollectionsKt.arrayListOf(MY3jR.PULSE, MY3jR.HAWKEYE)));
        init_to_View_Rendered = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("init_to_View_Rendered");
            rfq3aa8AXYSYCVY = null;
        }
        String lowerCase = "APP_INIT_TO_RENDER_HOME".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        rfq3aa8AXYSYCVY.uYRSwDm(lowerCase, MAX_TRACE_LIMIT);
        gtmInitToViewTime = System.currentTimeMillis();
    }

    public final void nativeSDK_GTM_Init() {
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg(groupName, flowSDKGTMPrefName, CollectionsKt.arrayListOf(MY3jR.PULSE, MY3jR.HAWKEYE), SDKConstants.PAYMENTS));
        sdk_GTM_INIT = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdk_GTM_INIT");
            rfq3aa8AXYSYCVY = null;
        }
        String lowerCase = "GTM_PREF_SDK_INIT".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        rfq3aa8AXYSYCVY.uYRSwDm(lowerCase, MAX_TRACE_LIMIT);
        gtmStartTime = System.currentTimeMillis();
    }

    public final void putNativeSDK_E2E_Atrributes(String attributeKey, String attributeValue) {
        Intrinsics.checkNotNullParameter(attributeKey, "attributeKey");
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        RFQ3AA8 rfq3aa8 = init_to_View_Rendered;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("init_to_View_Rendered");
            rfq3aa8 = null;
        }
        rfq3aa8.aXYSYCVY(attributeKey, attributeValue);
        RFQ3AA8 rfq3aa10 = init_to_View_Rendered;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("init_to_View_Rendered");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        rfq3aa9.eszJ2B0a(true);
    }

    public final void putNativeSDK_GTM_Atrributes(String attributeKey, String attributeValue) {
        Intrinsics.checkNotNullParameter(attributeKey, "attributeKey");
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        RFQ3AA8 rfq3aa8 = sdk_GTM_INIT;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdk_GTM_INIT");
            rfq3aa8 = null;
        }
        rfq3aa8.aXYSYCVY(attributeKey, attributeValue);
    }

    public final void stopSDK_GTM_Init_Trace(boolean stopTrace) {
        RFQ3AA8 rfq3aa8 = sdk_GTM_INIT;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdk_GTM_INIT");
            rfq3aa8 = null;
        }
        rfq3aa8.eszJ2B0a(stopTrace);
        RFQ3AA8 rfq3aa10 = sdk_GTM_INIT;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdk_GTM_INIT");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        rfq3aa9.eszJ2B0a(true);
        System.currentTimeMillis();
    }

    public final void stopsNativeSDK_E2E_Trace(boolean stopTrace) {
        RFQ3AA8 rfq3aa8 = init_to_View_Rendered;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("init_to_View_Rendered");
            rfq3aa8 = null;
        }
        rfq3aa8.eszJ2B0a(stopTrace);
        RFQ3AA8 rfq3aa10 = init_to_View_Rendered;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("init_to_View_Rendered");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        rfq3aa9.eszJ2B0a(true);
        System.currentTimeMillis();
    }
}
