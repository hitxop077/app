package net.one97.paytm.nativesdk.Utils;

import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.AddNPayConsentAvailability;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.ConvertToAddNPayOfferDetails;
import net.one97.paytm.nativesdk.common.model.MandateSupportedApp;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PayMethod;
import net.one97.paytm.nativesdk.common.model.fetchMerchantInfo.MerchantInfoResp;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u000bH\u0007J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u001c\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u0015H\u0007J\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u0010\u001e\u001a\u00020\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0015H\u0007J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u0015H\u0007J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0017H\u0007J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000bJ\b\u0010*\u001a\u00020\u0015H\u0007J\b\u0010+\u001a\u00020\u0015H\u0007J\b\u0010,\u001a\u00020\u000eH\u0002J\u0006\u0010-\u001a\u00020\u000eJ\u0006\u0010.\u001a\u00020\u000eJ\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u0015J\u0010\u00103\u001a\u0002002\u0006\u00104\u001a\u00020\u0015H\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/SDKUtils;", "", "<init>", "()V", "lastTimeClicked", "", "getLastTimeClicked", "()J", "setLastTimeClicked", "(J)V", "defaultInterval", "", "getConsentFlagType", "setMerchantDetails", "", "payMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "setMerchantDisplayName", "response", "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/MerchantInfoResp;", "name", "", "filterSortMandateApps", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/UpiOptionsModel;", "installedApps", "", "getSubsNextPaymentDate", "separateFrequencyUnit", "Lkotlin/Pair;", "frequency", "getAddNPayConsentDataForPayMethod", "Lnet/one97/paytm/nativesdk/common/model/AddNPayConsentAvailability;", "currentPayMethod", "capitalize", "capString", "getBankMandatePayChannelOptions", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "netBankingList", "getCjrMethodType", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "requestType", "getCurrentTokenType", "getCurrentToken", "clearOldSharedPref", "clearSharedPrefOnBackgroundCoroutine", "setOlderPrefCleared", "IsOlderPrefCleared", "", "createTPVMultiBankAccountString", "payerAccountNumbers", "isMCCEnhancedLimitVisible", "mcc", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKUtils {
    public static final int defaultInterval = 1000;
    private static long lastTimeClicked;
    public static final SDKUtils INSTANCE = new SDKUtils();
    public static final int $stable = 8;

    private SDKUtils() {
    }

    @JvmStatic
    public static final String capitalize(String capString) {
        Intrinsics.checkNotNullParameter(capString, "capString");
        try {
            StringBuffer stringBuffer = new StringBuffer();
            Matcher matcher = Pattern.compile("([a-z])([a-z]*)", 2).matcher(capString);
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                Locale locale = Locale.ROOT;
                String upperCase = strGroup.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                String strGroup2 = matcher.group(2);
                Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
                String lowerCase = strGroup2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                matcher.appendReplacement(stringBuffer, upperCase + lowerCase);
            }
            return matcher.appendTail(stringBuffer).toString();
        } catch (Exception unused) {
            return capString;
        }
    }

    private final void clearOldSharedPref() {
        SharedPreferenceUtil.getInstance().clearAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearSharedPrefOnBackgroundCoroutine$lambda$5() {
        INSTANCE.clearOldSharedPref();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final ArrayList<UpiOptionsModel> filterSortMandateApps(List<? extends UpiOptionsModel> installedApps) {
        Body body;
        Intrinsics.checkNotNullParameter(installedApps, "installedApps");
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        final List<MandateSupportedApp> mandateSupportedApps = (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) ? null : body.getMandateSupportedApps();
        ArrayList<UpiOptionsModel> arrayList = new ArrayList<>();
        List<MandateSupportedApp> list = mandateSupportedApps;
        if (list != null && !list.isEmpty()) {
            Function1 function1 = new Function1() { // from class: net.one97.paytm.nativesdk.Utils.Gyx10a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SDKUtils.filterSortMandateApps$lambda$2(mandateSupportedApps, (UpiOptionsModel) obj));
                }
            };
            if (!installedApps.isEmpty()) {
                arrayList = new ArrayList<>();
                for (Object obj : installedApps) {
                    if (((Boolean) function1.invoke((UpiOptionsModel) obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                HashMap map = new HashMap();
                if (mandateSupportedApps != null) {
                    for (MandateSupportedApp mandateSupportedApp : mandateSupportedApps) {
                        String packageName = mandateSupportedApp.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        String lowerCase = packageName.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        map.put(lowerCase, Integer.valueOf(mandateSupportedApp.getPriority()));
                    }
                }
                for (UpiOptionsModel upiOptionsModel : arrayList) {
                    String packageName2 = upiOptionsModel.getResolveInfo().activityInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                    String lowerCase2 = packageName2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    Integer num = (Integer) map.get(lowerCase2);
                    Intrinsics.checkNotNull(num);
                    upiOptionsModel.setSortingIndex(num.intValue());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterSortMandateApps$lambda$2(List list, UpiOptionsModel installedApp) {
        Intrinsics.checkNotNullParameter(installedApp, "installedApp");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            MandateSupportedApp mandateSupportedApp = (MandateSupportedApp) it2.next();
            String packageName = installedApp.getResolveInfo().activityInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            Locale locale = Locale.ROOT;
            String lowerCase = packageName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String packageName2 = mandateSupportedApp.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
            String lowerCase2 = packageName2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final AddNPayConsentAvailability getAddNPayConsentDataForPayMethod(String currentPayMethod) {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        ConvertToAddNPayOfferDetails convertToAddNPayOfferDetails;
        List<PayMethod> payMethods;
        AddNPayConsentAvailability addNPayConsentAvailability;
        Intrinsics.checkNotNullParameter(currentPayMethod, "currentPayMethod");
        AddNPayConsentAvailability addNPayConsentAvailability2 = null;
        try {
            DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
            if (directPaymentBL != null && (cjPayMethodResponse = directPaymentBL.getCjPayMethodResponse()) != null && (body = cjPayMethodResponse.getBody()) != null && (convertToAddNPayOfferDetails = body.getConvertToAddNPayOfferDetails()) != null && (payMethods = convertToAddNPayOfferDetails.getPayMethods()) != null) {
                for (PayMethod payMethod : payMethods) {
                    if (StringsKt.equals("UPI", payMethod.getPayMethod(), true)) {
                        if (StringsKt.equals(currentPayMethod, payMethod.getPayChannelOption(), true)) {
                            addNPayConsentAvailability = new AddNPayConsentAvailability(payMethod.getConvertToAddNPayCheckBox(), payMethod.getConsentText(), payMethod.getConvertToAddNPayDefaultValue());
                            addNPayConsentAvailability2 = addNPayConsentAvailability;
                        }
                    } else if (StringsKt.equals(currentPayMethod, payMethod.getPayMethod(), true)) {
                        addNPayConsentAvailability = new AddNPayConsentAvailability(payMethod.getConvertToAddNPayDefaultValue(), payMethod.getConsentText(), payMethod.getConvertToAddNPayDefaultValue());
                        addNPayConsentAvailability2 = addNPayConsentAvailability;
                    }
                }
            }
            return addNPayConsentAvailability2;
        } catch (NullPointerException e10) {
            LogUtility.e("SDKUtils", "Null pointer in consent data lookup: " + e10.getMessage());
            return addNPayConsentAvailability2;
        }
    }

    @JvmStatic
    public static final ArrayList<PayChannelOptions> getBankMandatePayChannelOptions(ArrayList<PayChannelOptions> netBankingList) {
        Intrinsics.checkNotNullParameter(netBankingList, "netBankingList");
        ArrayList<PayChannelOptions> arrayList = new ArrayList<>();
        Iterator<PayChannelOptions> it2 = netBankingList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PayChannelOptions next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PayChannelOptions payChannelOptions = next;
            if (payChannelOptions.getChannelName() != null && payChannelOptions.getMandateMode() != null && !Intrinsics.areEqual(payChannelOptions.getMandateMode(), SDKConstants.BANK_MANDATE_MODE_PAPER_MANDATE) && payChannelOptions.getMandateAuthMode() != null && payChannelOptions.getMandateAuthMode().size() > 0) {
                arrayList.add(payChannelOptions);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final int getConsentFlagType() {
        Integer num = GTMLoader.getInt(SDKConstants.KEY_VISA_CONSENT);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @JvmStatic
    public static final String getCurrentToken() {
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken()) || SDKUtility.isAppInvokeFlow()) {
            String token = MerchantBL.getMerchantInstance().getToken();
            Intrinsics.checkNotNull(token);
            return token;
        }
        String ssoToken = MerchantBL.getMerchantInstance().getSsoToken();
        Intrinsics.checkNotNull(ssoToken);
        return ssoToken;
    }

    @JvmStatic
    public static final String getCurrentTokenType() {
        return (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken()) || SDKUtility.isAppInvokeFlow()) ? SDKConstants.TXN_TOKEN : SDKConstants.SSO;
    }

    @JvmStatic
    public static final String getSubsNextPaymentDate() {
        String subsfrequency = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsfrequency();
        if (subsfrequency != null && subsfrequency.length() != 0) {
            String subsfrequency2 = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsfrequency();
            if (!Intrinsics.areEqual(subsfrequency2, SDKConstants.ONDEMND_LABEL) && !Intrinsics.areEqual(subsfrequency2, SDKConstants.DAY_LABEL)) {
                String startDate = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getStartDate();
                String subsfrequency3 = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsfrequency();
                SDKUtils sDKUtils = INSTANCE;
                Intrinsics.checkNotNull(subsfrequency3);
                Pair<Integer, String> pairSeparateFrequencyUnit = sDKUtils.separateFrequencyUnit(subsfrequency3);
                Intrinsics.checkNotNull(startDate);
                return DateFormatUtils.getSubscriptionNextPaymentDate(startDate, pairSeparateFrequencyUnit.getSecond(), pairSeparateFrequencyUnit.getFirst().intValue());
            }
        }
        return "";
    }

    @JvmStatic
    public static final boolean isMCCEnhancedLimitVisible(String mcc) {
        Intrinsics.checkNotNullParameter(mcc, "mcc");
        List listSplit$default = StringsKt.split$default((CharSequence) GTMLoader.getString(SDKConstants.GTM_PG_UPI_ENHANCED_LIMIT_EXCLUDED_MCC, "0742,6211,8011,8021,8031,8041,8042,8049,8050,8062,8071,8099,8211,8220,8241,8244,8249,8299,9311"), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return !arrayList.contains(StringsKt.trim((CharSequence) mcc).toString());
    }

    @JvmStatic
    public static final void setMerchantDetails(CJPayMethodResponse payMethodResponse) {
        Body body;
        Body body2;
        MerchantDetails merchantDetails;
        if (payMethodResponse != null && (body2 = payMethodResponse.getBody()) != null && (merchantDetails = body2.getMerchantDetails()) != null) {
            ExtensionsKt.isNotNullNotBlank(merchantDetails.getMerchantLogo(), new Function1() { // from class: net.one97.paytm.nativesdk.Utils.U080F
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SDKUtils.setMerchantDetails$lambda$1$lambda$0((String) obj);
                }
            });
            INSTANCE.setMerchantDisplayName(MerchantBL.getMerchantInstance().getMerchantInfoResp(), merchantDetails.getMerchantNameRegional());
        }
        MerchantBL.getMerchantInstance().setAccessToken((payMethodResponse == null || (body = payMethodResponse.getBody()) == null) ? null : body.getAccessTokenValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setMerchantDetails$lambda$1$lambda$0(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        MerchantBL.getMerchantInstance().setMerchantLogoUrl(it2);
        return Unit.INSTANCE;
    }

    private final void setMerchantDisplayName(MerchantInfoResp response, String name) {
        if (ExtensionsKt.isNotNullNotBlank(response != null ? response.getMerDispname() : null)) {
            MerchantBL.getMerchantInstance().setMerchantName(response != null ? response.getMerDispname() : null);
            return;
        }
        if (ExtensionsKt.isNotNullNotBlank(response != null ? response.getMerBusName() : null)) {
            MerchantBL.getMerchantInstance().setMerchantName(response != null ? response.getMerBusName() : null);
        } else if (ExtensionsKt.isNotNullNotBlank(name)) {
            MerchantBL.getMerchantInstance().setMerchantName(name);
        }
    }

    public final boolean IsOlderPrefCleared() {
        return C6.AAnYcst.q1ORKN(SharedPreferenceWrapper.getInstance(), SDKConstants.PG_OLDER_PREF_CLEARED_FLAG, false, false, 4, null);
    }

    public final void clearSharedPrefOnBackgroundCoroutine() {
        NativeSDKJavaCoroutine.INSTANCE.executeBackgroundThread(new Function0() { // from class: net.one97.paytm.nativesdk.Utils.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDKUtils.clearSharedPrefOnBackgroundCoroutine$lambda$5();
            }
        });
    }

    public final String createTPVMultiBankAccountString(String payerAccountNumbers) {
        Intrinsics.checkNotNullParameter(payerAccountNumbers, "payerAccountNumbers");
        List listSplit$default = StringsKt.split$default((CharSequence) payerAccountNumbers, new String[]{"|"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.replace(StringsKt.takeLast((String) it2.next(), 4), "X", "", true));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, ", ", null, null, 0, null, null, 62, null);
    }

    public final CJRCommonNetworkCall.MethodType getCjrMethodType(int requestType) {
        switch (requestType) {
            case 0:
                return CJRCommonNetworkCall.MethodType.GET;
            case 1:
                return CJRCommonNetworkCall.MethodType.POST;
            case 2:
                return CJRCommonNetworkCall.MethodType.PUT;
            case 3:
                return CJRCommonNetworkCall.MethodType.DELETE;
            case 4:
                return CJRCommonNetworkCall.MethodType.HEAD;
            case 5:
                return CJRCommonNetworkCall.MethodType.OPTIONS;
            case 6:
                return CJRCommonNetworkCall.MethodType.TRACE;
            default:
                return CJRCommonNetworkCall.MethodType.PATCH;
        }
    }

    public final long getLastTimeClicked() {
        return lastTimeClicked;
    }

    public final Pair<Integer, String> separateFrequencyUnit(String frequency) {
        String str;
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        int i10 = 1;
        try {
            Pattern patternCompile = Pattern.compile("\\d+");
            Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(frequency);
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            while (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                i10 = Integer.parseInt(strGroup);
            }
            str = frequency;
            try {
                return new Pair<>(Integer.valueOf(i10), StringsKt.trim((CharSequence) StringsKt.replace$default(str, String.valueOf(i10), " ", false, 4, (Object) null)).toString());
            } catch (Exception unused) {
                return new Pair<>(Integer.valueOf(i10), str);
            }
        } catch (Exception unused2) {
            str = frequency;
        }
    }

    public final void setLastTimeClicked(long j10) {
        lastTimeClicked = j10;
    }

    public final void setOlderPrefCleared() {
        SharedPreferenceWrapper.getInstance().eImdmIyv(SDKConstants.PG_OLDER_PREF_CLEARED_FLAG, true, false);
    }
}
