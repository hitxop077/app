package Xk;

import Yk.MandateBottomSheetDto;
import Yk.MandateBottomSheetMessageDto;
import Yk.MandateBridgeData;
import Yk.MandateBridgePayload;
import Yk.MandateCtaDto;
import Yk.MandateFallbackDataDto;
import Yk.MandateMessageDto;
import Yk.MandatePayeeDetails;
import Yk.MandatePayerDetails;
import Yk.MandateTimelineDto;
import Yk.MandateTimelineHeaderDto;
import Yk.MandateTimerPhaseDto;
import Yk.MandateTxnMetaInfoDto;
import android.content.Context;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.MandateFallbackData;
import net.one97.paytm.postpaymentsdk.model.MandateProcessingConfig;
import net.one97.paytm.postpaymentsdk.model.MandateTimerPhase;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.PostPaymentAnalyticsDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateItemList;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.StoreFrontEventsMeta;
import net.one97.paytm.postpaymentsdk.model.Timeline;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTransactionType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static /* synthetic */ PostPaymentTransactionUIDataModel n84TFkA9(N1vNRFSd n1vNRFSd, MandateBridgePayload mandateBridgePayload, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = null;
        }
        return n1vNRFSd.oyaOvpOs(mandateBridgePayload, context);
    }

    public final PostPaymentAnalyticsDataModel aXYSYCVY(MandateBridgeData mandateBridgeData, MandateBridgePayload mandateBridgePayload, TransactionStatus transactionStatus) {
        String upperCase;
        String strName = transactionStatus.name();
        String eventLabelPaymentType = mandateBridgeData.getEventLabelPaymentType();
        if (eventLabelPaymentType == null && (eventLabelPaymentType = mandateBridgePayload.getEventLabelPaymentType()) == null) {
            eventLabelPaymentType = "UNDEFINED";
        }
        TransactionStatus transactionStatus2 = TransactionStatus.FAILURE;
        String upperCase2 = null;
        if (transactionStatus == transactionStatus2) {
            upperCase = mK94T(mandateBridgeData);
        } else {
            String mandateSubType = mandateBridgeData.getMandateSubType();
            if (mandateSubType != null) {
                upperCase = mandateSubType.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
        }
        String eventCategory = mandateBridgeData.getEventCategory();
        String str = (eventCategory == null && (eventCategory = mandateBridgePayload.getEventCategory()) == null) ? "UNDEFINED" : eventCategory;
        if (transactionStatus == transactionStatus2) {
            upperCase2 = mK94T(mandateBridgeData);
        } else {
            String mandateSubType2 = mandateBridgeData.getMandateSubType();
            if (mandateSubType2 != null) {
                upperCase2 = mandateSubType2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            }
        }
        return new PostPaymentAnalyticsDataModel("UPI", "MANDATE_FLOW", strName, eventLabelPaymentType, upperCase, str, null, upperCase2, null, null, null, null, 3904, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final TimeLineNodeStatus bsO5Vo(String str) {
        String upperCase;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase != null) {
            switch (upperCase.hashCode()) {
                case -1149187101:
                    if (upperCase.equals("SUCCESS")) {
                        return TimeLineNodeStatus.SUCCESS;
                    }
                    break;
                case 35394935:
                    if (upperCase.equals("PENDING")) {
                        return TimeLineNodeStatus.PENDING;
                    }
                    break;
                case 2066319421:
                    if (upperCase.equals("FAILED")) {
                        return TimeLineNodeStatus.FAILED;
                    }
                    break;
                case 2085126595:
                    if (upperCase.equals("FUTURE")) {
                        return TimeLineNodeStatus.FUTURE;
                    }
                    break;
            }
        }
        return TimeLineNodeStatus.PENDING;
    }

    public final ArrayList c1pvtY(TransactionStatus transactionStatus, String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            return null;
        }
        int i10 = MY3jR.eszJ2B0a[transactionStatus.ordinal()];
        if (i10 == 1 || i10 == 3) {
            return CollectionsKt.arrayListOf("UPI");
        }
        return null;
    }

    public final boolean ceTXybVl(MandateBridgeData mandateBridgeData, TransactionStatus transactionStatus) {
        if (rJCQt16(mandateBridgeData, transactionStatus)) {
            return !Wk.MY3jR.eszJ2B0a.pIeOLUO0();
        }
        return false;
    }

    public final HashMap d3penA(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new HashMap(map);
    }

    public final MandateProcessingConfig dUI84(MandateBridgePayload mandateBridgePayload, MandateBridgeData mandateBridgeData) {
        List timerPhases = mandateBridgeData.getTimerPhases();
        if (timerPhases == null) {
            timerPhases = CollectionsKt.emptyList();
        }
        List list = timerPhases;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            MandateTimerPhaseDto mandateTimerPhaseDto = (MandateTimerPhaseDto) it2.next();
            Integer minRemaining = mandateTimerPhaseDto.getMinRemaining();
            int iIntValue = minRemaining != null ? minRemaining.intValue() : 0;
            Integer maxRemaining = mandateTimerPhaseDto.getMaxRemaining();
            int iIntValue2 = maxRemaining != null ? maxRemaining.intValue() : 0;
            String subtitle = mandateTimerPhaseDto.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            arrayList.add(new MandateTimerPhase(iIntValue, iIntValue2, subtitle));
        }
        MandateFallbackDataDto fallbackData = mandateBridgeData.getFallbackData();
        MandateFallbackData mandateFallbackData = fallbackData != null ? new MandateFallbackData(fallbackData.getHeader(), fallbackData.getSubheader()) : null;
        String screenName = mandateBridgePayload.getScreenName();
        Integer showTimerAfterSec = mandateBridgeData.getShowTimerAfterSec();
        int iIntValue3 = showTimerAfterSec != null ? showTimerAfterSec.intValue() : 0;
        Integer totalTimerDurationSec = mandateBridgeData.getTotalTimerDurationSec();
        return new MandateProcessingConfig(screenName, iIntValue3, totalTimerDurationSec != null ? totalTimerDurationSec.intValue() : 0, arrayList, mandateFallbackData);
    }

    public final List eImdmIyv(JsonElement jsonElement) {
        String string;
        String asString;
        if (jsonElement.isJsonPrimitive()) {
            String asString2 = jsonElement.getAsString();
            String string2 = asString2 != null ? StringsKt.trim((CharSequence) asString2).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            return string2.length() == 0 ? CollectionsKt.emptyList() : CollectionsKt.listOf(string2);
        }
        if (!jsonElement.isJsonArray()) {
            return CollectionsKt.emptyList();
        }
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement2 : asJsonArray) {
            JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive == null || (asString = jsonPrimitive.getAsString()) == null || (string = StringsKt.trim((CharSequence) asString).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    public final ArrayList eLbhX59K(MandateBottomSheetDto mandateBottomSheetDto, boolean z10, String str, String str2) {
        List<MandateCtaDto> ctaList;
        if (mandateBottomSheetDto == null || (ctaList = mandateBottomSheetDto.getCta()) == null) {
            ctaList = mandateBottomSheetDto != null ? mandateBottomSheetDto.getCtaList() : null;
        }
        if (ctaList == null) {
            ctaList = CollectionsKt.emptyList();
        }
        CTA cta = null;
        CTA cta2 = null;
        CTA cta3 = null;
        CTA cta4 = null;
        for (MandateCtaDto mandateCtaDto : ctaList) {
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            CTA ctaZPJpxWz = lNd998w.zPJpxWz(mandateCtaDto, z10);
            if (ctaZPJpxWz != null) {
                if (lNd998w.eszJ2B0a(mandateCtaDto.getPosition())) {
                    cta4 = ctaZPJpxWz;
                } else if (lNd998w.aXYSYCVY(mandateCtaDto.getPosition())) {
                    cta = ctaZPJpxWz;
                } else if (lNd998w.zDWsfFRp(mandateCtaDto.getPosition())) {
                    cta2 = ctaZPJpxWz;
                } else if (lNd998w.osx7Pl0E(mandateCtaDto.getPosition())) {
                    cta3 = ctaZPJpxWz;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (cta != null) {
            arrayList.add(new MetaInfo("", cta));
        }
        if (cta2 != null) {
            arrayList.add(new MetaInfo("", cta2));
        }
        if (cta3 != null) {
            arrayList.add(new MetaInfo("", cta3));
        }
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                str2 = str;
            } else if (str2 != null) {
                str2 = null;
            } else {
                str2 = null;
            }
        } else if (str2 != null || StringsKt.isBlank(str2)) {
            str2 = null;
        }
        if ((str2 != null && !StringsKt.isBlank(str2)) || cta4 != null) {
            arrayList.add(0, new MetaInfo(str2, cta4));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final MandateBottomSheetDto eTQUrp(MandateBridgeData mandateBridgeData) {
        MandateBottomSheetDto mandateBottomSheetDto;
        List bottomSheetList = mandateBridgeData.getBottomSheetList();
        return (bottomSheetList == null || (mandateBottomSheetDto = (MandateBottomSheetDto) CollectionsKt.firstOrNull(bottomSheetList)) == null) ? mandateBridgeData.getBottomSheet() : mandateBottomSheetDto;
    }

    public final String egsKh(TransactionStatus transactionStatus, MandateBottomSheetDto mandateBottomSheetDto, String str, String str2) {
        if (transactionStatus != TransactionStatus.FAILURE || mandateBottomSheetDto == null) {
            if (str2 == null || StringsKt.isBlank(str2)) {
                return null;
            }
            return str2;
        }
        String header = mandateBottomSheetDto.getHeader();
        if (header != null) {
            if (StringsKt.isBlank(header)) {
                header = null;
            }
            if (header != null) {
                return header;
            }
        }
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final String eszJ2B0a(TransactionStatus transactionStatus) {
        int i10 = MY3jR.eszJ2B0a[transactionStatus.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "#FFF8E1" : "#ffebef";
        }
        return "#def6ff";
    }

    public final String fk0tr(Context context, TransactionStatus transactionStatus) {
        if (context != null && HicDZW.eszJ2B0a.aXYSYCVY(transactionStatus)) {
            return O5Z56VT6.eszJ2B0a.nyeBEo(context, MY3jR.eszJ2B0a[transactionStatus.ordinal()] == 3 ? Wk.MY3jR.eszJ2B0a.c1pvtY() : Wk.MY3jR.eszJ2B0a.sMxPLer());
        }
        return null;
    }

    public final String gA0EO(MandateBridgeData mandateBridgeData) {
        String logo;
        String imageUrl;
        MandatePayeeDetails payeeDetails = mandateBridgeData.getPayeeDetails();
        String str = null;
        if (payeeDetails != null && (imageUrl = payeeDetails.getImageUrl()) != null) {
            if (StringsKt.isBlank(imageUrl)) {
                imageUrl = null;
            }
            if (imageUrl != null) {
                return imageUrl;
            }
        }
        MandatePayeeDetails payeeDetails2 = mandateBridgeData.getPayeeDetails();
        if (payeeDetails2 == null || (logo = payeeDetails2.getLogo()) == null || StringsKt.isBlank(logo)) {
            logo = null;
        }
        if (logo != null) {
            return logo;
        }
        String profileLogo = mandateBridgeData.getProfileLogo();
        if (profileLogo != null && !StringsKt.isBlank(profileLogo)) {
            str = profileLogo;
        }
        return str == null ? "" : str;
    }

    public final ArrayList ivfTYNl(List list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        for (Yk.JQAVH jqavh : list) {
            arrayList.add(new PostPaymentMandateItemList(jqavh.getTitle(), jqavh.getValue(), jqavh.getSubTitle(), jqavh.getLogo(), jqavh.getDefaultLogo()));
        }
        return arrayList;
    }

    public final boolean jAM6dcNA(MandateBridgeData mandateBridgeData) {
        return O5Z56VT6.eszJ2B0a.eS7gMnr(mandateBridgeData.getMandateType(), mandateBridgeData.getMandateSubType());
    }

    public final String jdF33N(MandateBridgeData mandateBridgeData) {
        String powerByLogo = mandateBridgeData.getPowerByLogo();
        if (powerByLogo != null) {
            if (StringsKt.isBlank(powerByLogo)) {
                powerByLogo = null;
            }
            if (powerByLogo != null) {
                return powerByLogo;
            }
        }
        String poweredByLogo = mandateBridgeData.getPoweredByLogo();
        if (poweredByLogo == null || StringsKt.isBlank(poweredByLogo)) {
            return null;
        }
        return poweredByLogo;
    }

    public final String mK94T(MandateBridgeData mandateBridgeData) {
        String respCode = mandateBridgeData.getRespCode();
        if (respCode != null) {
            if (StringsKt.isBlank(respCode)) {
                respCode = null;
            }
            if (respCode != null) {
                return respCode;
            }
        }
        String rc2 = mandateBridgeData.getRc();
        if (rc2 == null || StringsKt.isBlank(rc2)) {
            return null;
        }
        return rc2;
    }

    public final String mTWLV(JsonElement jsonElement) {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        List listEImdmIyv = eImdmIyv(jsonElement);
        if (listEImdmIyv.isEmpty()) {
            return null;
        }
        if (listEImdmIyv.size() == 1) {
            return (String) CollectionsKt.first(listEImdmIyv);
        }
        List list = listEImdmIyv;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = "&#8226; " + ((String) obj);
            if (i10 != CollectionsKt.getLastIndex(listEImdmIyv)) {
                str = str + "<br>";
            }
            arrayList.add(str);
            i10 = i11;
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public final String nyeBEo(MandateBridgeData mandateBridgeData) {
        String subHeader = mandateBridgeData.getSubHeader();
        if (subHeader != null) {
            if (StringsKt.isBlank(subHeader)) {
                subHeader = null;
            }
            if (subHeader != null) {
                return subHeader;
            }
        }
        String subTitle = mandateBridgeData.getSubTitle();
        if (subTitle == null || StringsKt.isBlank(subTitle)) {
            return null;
        }
        return subTitle;
    }

    public final HashMap oZ7qYn(MandateBridgeData mandateBridgeData) {
        HashMap map = new HashMap();
        String profileBgColor = mandateBridgeData.getProfileBgColor();
        if (profileBgColor != null) {
            if (StringsKt.isBlank(profileBgColor)) {
                profileBgColor = null;
            }
            if (profileBgColor != null) {
                map.put("profile_bg_color", profileBgColor);
            }
        }
        String profileTextColor = mandateBridgeData.getProfileTextColor();
        if (profileTextColor != null) {
            if (StringsKt.isBlank(profileTextColor)) {
                profileTextColor = null;
            }
            if (profileTextColor != null) {
                map.put(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR, profileTextColor);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public final ArrayList osx7Pl0E(List list, boolean z10, boolean z11) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                MandateCtaDto mandateCtaDto = (MandateCtaDto) it2.next();
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                if (lNd998w.eLbhX59K(mandateCtaDto.getPosition()) && (!z11 || !eszJ2B0a.rtsRj(mandateCtaDto))) {
                    CTA ctaZPJpxWz = lNd998w.zPJpxWz(mandateCtaDto, z10);
                    if (ctaZPJpxWz != null) {
                        arrayList.add(ctaZPJpxWz);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x014a  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    public final PostPaymentTransactionUIDataModel oyaOvpOs(MandateBridgePayload payload, Context context) {
        String title;
        String strMTWLV;
        boolean z10;
        ArrayList arrayList;
        Pair pairEszJ2B0a;
        String string;
        String name;
        String str;
        MandatePayeeDetails payeeDetails;
        MandateBottomSheetMessageDto message;
        MandateBottomSheetMessageDto message2;
        Intrinsics.checkNotNullParameter(payload, "payload");
        MandateBridgeData data = payload.getData();
        if (data == null) {
            return null;
        }
        TransactionStatus transactionStatusZ3luKc = z3luKc(data);
        boolean z11 = transactionStatusZ3luKc == TransactionStatus.PROCESSING;
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModelZDWsfFRp = zDWsfFRp(data);
        String strSMxPLer = sMxPLer(data.getMessageList(), SDKConstants.HYBRID_LEVEL_PRIMARY);
        String strSMxPLer2 = sMxPLer(data.getMessageList(), SDKConstants.HYBRID_LEVEL_SECONDARY);
        String strSMxPLer3 = sMxPLer(data.getMessageList(), "TERTIARY");
        String strJdF33N = jdF33N(data);
        Boolean displayNewScreen = data.getDisplayNewScreen();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(displayNewScreen, bool);
        boolean zJAM6dcNA = jAM6dcNA(data);
        MandateBottomSheetDto mandateBottomSheetDtoETQUrp = eTQUrp(data);
        if (!zAreEqual || mandateBottomSheetDtoETQUrp == null || (message2 = mandateBottomSheetDtoETQUrp.getMessage()) == null || (title = message2.getTitle()) == null || StringsKt.isBlank(title)) {
            title = null;
        }
        if (zAreEqual) {
            strMTWLV = mTWLV((mandateBottomSheetDtoETQUrp == null || (message = mandateBottomSheetDtoETQUrp.getMessage()) == null) ? null : message.getSubTitle());
        } else {
            strMTWLV = null;
        }
        boolean zCeTXybVl = ceTXybVl(data, transactionStatusZ3luKc);
        if (z11) {
            z10 = zAreEqual;
            arrayList = null;
        } else {
            ArrayList arrayListQ1ORKN = q1ORKN(context, data, payload, transactionStatusZ3luKc, strSMxPLer, strSMxPLer2, strSMxPLer3, zAreEqual, zJAM6dcNA, title, strMTWLV, mandateBottomSheetDtoETQUrp, zCeTXybVl);
            z10 = zAreEqual;
            arrayList = arrayListQ1ORKN;
        }
        String str2 = title;
        if (z11 != 0) {
            pairEszJ2B0a = null;
        } else {
            JQAVH jqavh = JQAVH.eszJ2B0a;
            MandateTimelineHeaderDto timeLineHeaders = data.getTimeLineHeaders();
            pairEszJ2B0a = jqavh.eszJ2B0a(transactionStatusZ3luKc, z10, timeLineHeaders != null ? timeLineHeaders.getTitle() : null, nyeBEo(data), str2);
        }
        String timestamp = data.getTimestamp();
        if (timestamp == null) {
            timestamp = data.getTxnDate();
        }
        String strValueOf = String.valueOf(O5Z56VT6.eszJ2B0a.lLajV96G(timestamp));
        if (timestamp == null || (string = StringsKt.trim((CharSequence) timestamp).toString()) == null || string.length() <= 0 || StringsKt.toLongOrNull(string) != null) {
            string = null;
        }
        PostPaymentSourceVertical postPaymentSourceVertical = PostPaymentSourceVertical.P2M;
        String txnId = payload.getTxnId();
        if (txnId == null) {
            txnId = data.getTxnId();
        }
        MandatePayeeDetails payeeDetails2 = data.getPayeeDetails();
        String name2 = payeeDetails2 != null ? payeeDetails2.getName() : null;
        String str3 = name2 == null ? "" : name2;
        String strGA0EO = gA0EO(data);
        String strYxejkub = yxejkub(data.getAmount());
        boolean z12 = !z11;
        String strEszJ2B0a = eszJ2B0a(transactionStatusZ3luKc);
        if (z11 != 0) {
            MandatePayeeDetails payeeDetails3 = data.getPayeeDetails();
            if (payeeDetails3 == null || (name = payeeDetails3.getTitle()) == null) {
                payeeDetails = data.getPayeeDetails();
                if (payeeDetails != null) {
                    name = payeeDetails.getName();
                } else {
                    str = null;
                }
            } else {
                if (StringsKt.isBlank(name)) {
                    name = null;
                }
                if (name == null) {
                    payeeDetails = data.getPayeeDetails();
                    if (payeeDetails != null) {
                        name = payeeDetails.getName();
                    } else {
                        str = null;
                    }
                }
            }
            str = name;
        } else if (pairEszJ2B0a != null) {
            name = (String) pairEszJ2B0a.getFirst();
            str = name;
        } else {
            str = null;
        }
        String str4 = (strSMxPLer == 0 && (strSMxPLer = data.getRespMessage()) == null) ? "" : strSMxPLer;
        boolean zAreEqual2 = Intrinsics.areEqual(data.getReferralFlag(), bool);
        String strFk0tr = fk0tr(context, transactionStatusZ3luKc);
        ArrayList arrayListOsx7Pl0E = z11 != 0 ? null : osx7Pl0E(data.getCtaList(), z10, zCeTXybVl);
        ArrayList arrayListC1pvtY = c1pvtY(transactionStatusZ3luKc, strJdF33N);
        String psp = data.getPsp();
        PaymentInstrumentTypes paymentInstrumentTypes = PaymentInstrumentTypes.UpiAutopay;
        String strMK94T = transactionStatusZ3luKc == TransactionStatus.FAILURE ? mK94T(data) : null;
        MandateProcessingConfig mandateProcessingConfigDUI84 = z11 ? dUI84(payload, data) : null;
        String strWtGiK9b = wtGiK9b(data);
        String refRrn = data.getRefRrn();
        if (refRrn == null) {
            refRrn = data.getRrn();
        }
        return new PostPaymentTransactionUIDataModel(postPaymentSourceVertical, txnId, null, str3, strGA0EO, null, null, null, null, strYxejkub, null, null, strValueOf, z12, transactionStatusZ3luKc, null, strEszJ2B0a, str, str4, zAreEqual2, strFk0tr, arrayList, arrayListOsx7Pl0E, arrayListC1pvtY, null, null, aXYSYCVY(data, payload, transactionStatusZ3luKc), null, false, oZ7qYn(data), zPJpxWz(data), false, 0.0f, false, null, postPaymentMandateInfoDataModelZDWsfFRp, paymentInstrumentTypes, psp, false, null, strJdF33N, false, false, true, null, data.getBlntIdentifier(), null, null, d3penA(data.getShareReceipt()), data.getPaymentSummaryCard(), refRrn, string == null ? strValueOf : string, null, strWtGiK9b, strMK94T, false, mandateProcessingConfigDUI84, PPSTransactionType.INSTANCE.resolve(data.getType()), data.getPaymentBreakupCard(), -1694462492, 9492167, null);
    }

    public final ArrayList q1ORKN(Context context, MandateBridgeData mandateBridgeData, MandateBridgePayload mandateBridgePayload, TransactionStatus transactionStatus, String str, String str2, String str3, boolean z10, boolean z11, String str4, String str5, MandateBottomSheetDto mandateBottomSheetDto, boolean z12) {
        String str6;
        TxnReferenceInfo txnReferenceInfoUYRSwDm;
        JQAVH jqavh = JQAVH.eszJ2B0a;
        MandateTimelineHeaderDto timeLineHeaders = mandateBridgeData.getTimeLineHeaders();
        Pair pairEszJ2B0a = jqavh.eszJ2B0a(transactionStatus, z10, timeLineHeaders != null ? timeLineHeaders.getTitle() : null, nyeBEo(mandateBridgeData), str4);
        PostPaymentSDKUITheme postPaymentSDKUIThemeAXYSYCVY = jqavh.aXYSYCVY(transactionStatus, z11, z10);
        if (context != null) {
            str6 = str2;
            txnReferenceInfoUYRSwDm = uTIfLNK0(context, mandateBridgeData, mandateBridgePayload, z11, str6, str3);
        } else {
            str6 = str2;
            txnReferenceInfoUYRSwDm = uYRSwDm(mandateBridgeData, mandateBridgePayload, str6, str3);
        }
        ArrayList arrayListELbhX59K = (z10 && transactionStatus == TransactionStatus.FAILURE) ? eLbhX59K(mandateBottomSheetDto, z10, str5, str6) : rjljd6i(mandateBridgeData.getCtaList(), z10, str6);
        return CollectionsKt.arrayListOf(new TxnMeta((String) pairEszJ2B0a.getSecond(), txnReferenceInfoUYRSwDm, arrayListELbhX59K, qLLw0g(mandateBridgeData.getTimeline(), z10, z12), postPaymentSDKUIThemeAXYSYCVY, null, null, egsKh(transactionStatus, mandateBottomSheetDto, (String) pairEszJ2B0a.getFirst(), mandateBridgeData.getTxnHeader()), null, null, 864, null));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[PHI: r3
  0x004e: PHI (r3v9 java.lang.String) = (r3v4 java.lang.String), (r3v10 java.lang.String) binds: [B:37:0x005e, B:28:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0050  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0060  */
    public final ArrayList qLLw0g(List list, boolean z10, boolean z11) {
        List list2;
        String str;
        String str2;
        if (!z10 && (list2 = list) != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                MandateTimelineDto mandateTimelineDto = (MandateTimelineDto) it2.next();
                String title = mandateTimelineDto.getTitle();
                if (title == null) {
                    str = "";
                } else {
                    if (StringsKt.isBlank(title)) {
                        title = null;
                    }
                    if (title == null) {
                        str = "";
                    } else {
                        str = title;
                    }
                }
                String message = mandateTimelineDto.getMessage();
                if (message == null) {
                    message = mandateTimelineDto.getDescription();
                    if (message != null || StringsKt.isBlank(message)) {
                        message = null;
                    }
                    if (message == null) {
                        str2 = "";
                    } else {
                        str2 = message;
                    }
                } else {
                    if (StringsKt.isBlank(message)) {
                        message = null;
                    }
                    if (message == null) {
                        message = mandateTimelineDto.getDescription();
                        if (message != null) {
                            message = null;
                        } else {
                            message = null;
                        }
                        if (message == null) {
                            str2 = "";
                        } else {
                            str2 = message;
                        }
                    } else {
                        str2 = message;
                    }
                }
                String imageUrl = mandateTimelineDto.getImageUrl();
                if (imageUrl == null) {
                    imageUrl = mandateTimelineDto.getNodeImageUrl();
                }
                String str3 = imageUrl;
                N1vNRFSd n1vNRFSd = eszJ2B0a;
                arrayList.add(new Timeline(str3, str, str2, n1vNRFSd.osx7Pl0E(mandateTimelineDto.getCtaList(), z10, z11), n1vNRFSd.bsO5Vo(mandateTimelineDto.getNodeStatus())));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public final boolean rJCQt16(MandateBridgeData mandateBridgeData, TransactionStatus transactionStatus) {
        if (transactionStatus != TransactionStatus.SUCCESS) {
            return false;
        }
        return PPSTransactionType.INSTANCE.resolve(mandateBridgeData.getType()) == PPSTransactionType.CC_EMI || O5Z56VT6.eszJ2B0a.fxjjp3L(mandateBridgeData.getPaymentBreakupCard()) != null;
    }

    public final ArrayList rjljd6i(List list, boolean z10, String str) {
        CTA ctaZPJpxWz;
        List list2 = list;
        if ((list2 != null && !list2.isEmpty()) || (str != null && !StringsKt.isBlank(str))) {
            ArrayList arrayList = new ArrayList();
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            for (MandateCtaDto mandateCtaDto : list) {
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                if (lNd998w.ivfTYNl(mandateCtaDto.getPosition()) && (ctaZPJpxWz = lNd998w.zPJpxWz(mandateCtaDto, z10)) != null) {
                    String text = mandateCtaDto.getText();
                    if (text == null) {
                        text = mandateCtaDto.getLabel();
                    }
                    arrayList.add(new MetaInfo(text, ctaZPJpxWz));
                }
            }
            if (str != null && !StringsKt.isBlank(str)) {
                arrayList.add(0, new MetaInfo(str, null));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public final boolean rtsRj(MandateCtaDto mandateCtaDto) {
        return StringsKt.equals(mandateCtaDto.getDeeplink(), BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, true);
    }

    public final String sMxPLer(List list, String str) {
        Object next;
        String message;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((MandateMessageDto) next).getType(), str, true));
        MandateMessageDto mandateMessageDto = (MandateMessageDto) next;
        if (mandateMessageDto == null || (message = mandateMessageDto.getMessage()) == null || StringsKt.isBlank(message)) {
            return null;
        }
        return message;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final TxnReferenceInfo uTIfLNK0(Context context, MandateBridgeData mandateBridgeData, MandateBridgePayload mandateBridgePayload, boolean z10, String str, String str2) {
        String string;
        String refRrn = mandateBridgeData.getRefRrn();
        if (refRrn == null) {
            refRrn = mandateBridgeData.getRrn();
            if (refRrn != null || StringsKt.isBlank(refRrn)) {
                refRrn = null;
            }
        } else {
            if (StringsKt.isBlank(refRrn)) {
                refRrn = null;
            }
            if (refRrn == null) {
                refRrn = mandateBridgeData.getRrn();
                if (refRrn != null) {
                    refRrn = null;
                } else {
                    refRrn = null;
                }
            }
        }
        if (refRrn == null || StringsKt.isBlank(refRrn)) {
            refRrn = mandateBridgePayload.getTxnId();
            if (refRrn == null) {
                refRrn = mandateBridgeData.getTxnId();
                if (refRrn != null || StringsKt.isBlank(refRrn)) {
                    refRrn = null;
                }
                if (refRrn == null) {
                    refRrn = "";
                }
            } else {
                if (StringsKt.isBlank(refRrn)) {
                    refRrn = null;
                }
                if (refRrn == null) {
                    refRrn = mandateBridgeData.getTxnId();
                    if (refRrn != null) {
                        refRrn = null;
                    } else {
                        refRrn = null;
                    }
                    if (refRrn == null) {
                        refRrn = "";
                    }
                }
            }
            string = context.getString(Sk.GU39Hcg.pps_txn_no);
        } else if (z10) {
            string = context.getString(Sk.GU39Hcg.pps_rrn_label);
            Intrinsics.checkNotNull(string);
        } else {
            string = context.getString(Sk.GU39Hcg.pps_ref_no);
            Intrinsics.checkNotNull(string);
        }
        String str3 = refRrn;
        String str4 = string;
        String umn = mandateBridgeData.getUmn();
        String str5 = (umn == null || StringsKt.isBlank(umn)) ? null : umn;
        if (StringsKt.isBlank(str3) && (str5 == null || StringsKt.isBlank(str5))) {
            return null;
        }
        return new TxnReferenceInfo(str3, str2 == null ? "" : str2, str4, str5, str5 != null ? context.getString(Sk.GU39Hcg.pps_umn_label) : null, !StringsKt.isBlank(str3), str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    /* JADX WARN: Code duplicated, block: B:36:0x004b A[PHI: r0
  0x004b: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v6 java.lang.String), (r0v8 java.lang.String) binds: [B:16:0x0021, B:25:0x0034, B:34:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final TxnReferenceInfo uYRSwDm(MandateBridgeData mandateBridgeData, MandateBridgePayload mandateBridgePayload, String str, String str2) {
        String str3;
        String refRrn = mandateBridgeData.getRefRrn();
        if (refRrn == null) {
            refRrn = mandateBridgeData.getRrn();
            if (refRrn != null || StringsKt.isBlank(refRrn)) {
                refRrn = null;
            }
        } else {
            if (StringsKt.isBlank(refRrn)) {
                refRrn = null;
            }
            if (refRrn == null) {
                refRrn = mandateBridgeData.getRrn();
                if (refRrn != null) {
                    refRrn = null;
                } else {
                    refRrn = null;
                }
            }
        }
        if (refRrn != null) {
            str3 = refRrn;
        } else {
            String txnId = mandateBridgePayload.getTxnId();
            if (txnId != null) {
                if (StringsKt.isBlank(txnId)) {
                    txnId = null;
                }
                refRrn = txnId;
            } else {
                refRrn = null;
            }
            if (refRrn != null) {
                str3 = refRrn;
            } else {
                String txnId2 = mandateBridgeData.getTxnId();
                if (txnId2 != null) {
                    if (StringsKt.isBlank(txnId2)) {
                        txnId2 = null;
                    }
                    refRrn = txnId2;
                } else {
                    refRrn = null;
                }
                if (refRrn == null) {
                    str3 = "";
                } else {
                    str3 = refRrn;
                }
            }
        }
        String umn = mandateBridgeData.getUmn();
        String str4 = (umn == null || StringsKt.isBlank(umn)) ? null : umn;
        if (StringsKt.isBlank(str3) && (str4 == null || StringsKt.isBlank(str4))) {
            return null;
        }
        return new TxnReferenceInfo(str3, str2 == null ? "" : str2, "", str4, null, !StringsKt.isBlank(str3), str);
    }

    public final String wtGiK9b(MandateBridgeData mandateBridgeData) {
        MandatePayerDetails payerDetails;
        String bankLogo;
        String payerLogoUrl = mandateBridgeData.getPayerLogoUrl();
        if (payerLogoUrl != null) {
            if (StringsKt.isBlank(payerLogoUrl)) {
                payerLogoUrl = null;
            }
            if (payerLogoUrl != null) {
                return payerLogoUrl;
            }
        }
        String mandateType = mandateBridgeData.getMandateType();
        if (mandateType == null || !StringsKt.equals(mandateType, "LITE", true) || (payerDetails = mandateBridgeData.getPayerDetails()) == null || (bankLogo = payerDetails.getBankLogo()) == null || StringsKt.isBlank(bankLogo)) {
            return null;
        }
        return bankLogo;
    }

    public final String yxejkub(String str) {
        return (str == null || StringsKt.isBlank(str)) ? "" : StringsKt.trim((CharSequence) StringsKt.replace(StringsKt.replace$default(StringsKt.replace$default(str, ",", "", false, 4, (Object) null), "₹", "", false, 4, (Object) null), "Rs.", "", true)).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r2.equals("FAILED") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r2.equals("FAILURE") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        return net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.FAILURE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus z3luKc(Yk.MandateBridgeData r2) {
        /*
            r1 = this;
            java.lang.String r0 = r2.getTxnStatus()
            if (r0 != 0) goto La
            java.lang.String r0 = r2.getStatus()
        La:
            if (r0 != 0) goto Le
            java.lang.String r0 = ""
        Le:
            java.lang.CharSequence r2 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r2 = r2.toString()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1149187101: goto L62;
                case -368591510: goto L56;
                case 35394935: goto L4a;
                case 907287315: goto L3e;
                case 2012637000: goto L32;
                case 2066319421: goto L29;
                default: goto L28;
            }
        L28:
            goto L6a
        L29:
            java.lang.String r0 = "FAILED"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L5f
            goto L6a
        L32:
            java.lang.String r0 = "DEEMED"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3b
            goto L6a
        L3b:
            net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus r2 = net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.DEEMED
            return r2
        L3e:
            java.lang.String r0 = "PROCESSING"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L47
            goto L6a
        L47:
            net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus r2 = net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.PROCESSING
            return r2
        L4a:
            java.lang.String r0 = "PENDING"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L53
            goto L6a
        L53:
            net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus r2 = net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.PENDING
            return r2
        L56:
            java.lang.String r0 = "FAILURE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L5f
            goto L6a
        L5f:
            net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus r2 = net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.FAILURE
            return r2
        L62:
            java.lang.String r0 = "SUCCESS"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L6d
        L6a:
            net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus r2 = net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.PROCESSING
            return r2
        L6d:
            net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus r2 = net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus.SUCCESS
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Xk.N1vNRFSd.z3luKc(Yk.RFQ3AA8):net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus");
    }

    public final PostPaymentMandateInfoDataModel zDWsfFRp(MandateBridgeData mandateBridgeData) {
        String mandateSubType;
        String strNyeBEo;
        String header;
        String str;
        ArrayList arrayListIvfTYNl = ivfTYNl(mandateBridgeData.getMandateInfo());
        String mandateType = mandateBridgeData.getMandateType();
        if ((mandateType == null || StringsKt.isBlank(mandateType)) && (((mandateSubType = mandateBridgeData.getMandateSubType()) == null || StringsKt.isBlank(mandateSubType)) && (((strNyeBEo = nyeBEo(mandateBridgeData)) == null || StringsKt.isBlank(strNyeBEo)) && (((header = mandateBridgeData.getHeader()) == null || StringsKt.isBlank(header)) && arrayListIvfTYNl.isEmpty())))) {
            return null;
        }
        String header2 = mandateBridgeData.getHeader();
        String headerLogo = mandateBridgeData.getHeaderLogo();
        if (headerLogo == null) {
            headerLogo = mandateBridgeData.getIconImageUrl();
        }
        String str2 = headerLogo;
        String strNyeBEo2 = nyeBEo(mandateBridgeData);
        String mandateSubType2 = mandateBridgeData.getMandateSubType();
        if (mandateSubType2 != null) {
            String upperCase = mandateSubType2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            str = upperCase;
        } else {
            str = null;
        }
        return new PostPaymentMandateInfoDataModel(header2, str2, strNyeBEo2, str, !arrayListIvfTYNl.isEmpty() ? arrayListIvfTYNl : null, mandateBridgeData.getMandateType());
    }

    public final StoreFrontEventsMeta zPJpxWz(MandateBridgeData mandateBridgeData) {
        Map events;
        MandateTxnMetaInfoDto txnMetaInfo = mandateBridgeData.getTxnMetaInfo();
        if (txnMetaInfo == null || (events = txnMetaInfo.getEvents()) == null) {
            return null;
        }
        HashMap map = new HashMap(events);
        if (map.isEmpty()) {
            return null;
        }
        return new StoreFrontEventsMeta(txnMetaInfo.getPriority(), txnMetaInfo.getIsEncrypted(), map);
    }
}
