package p554s4;

import com.google.gson.Gson;
import com.paytm.android.pd.tomobilenew.reminders.XbU7b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.Lx1jI;
import p584t4.MY3jR;
import p674w4.AAnYcst;
import p674w4.GU39Hcg;
import p674w4.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class SFMiYa {
    public static final Gson eszJ2B0a = new Gson();
    public static final SimpleDateFormat aXYSYCVY = new SimpleDateFormat("dd MMM", Locale.getDefault());

    public static final LNd998w aXYSYCVY(MY3jR mY3jR, Date dueDate) {
        List listSplit$default;
        String strYeAakhkZ;
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(dueDate, "dueDate");
        String strN84TFkA9 = mY3jR.n84TFkA9();
        if (strN84TFkA9 == null || strN84TFkA9.length() == 0) {
            return null;
        }
        if (mY3jR.bsO5Vo() == null) {
            return null;
        }
        HicDZW hicDZWAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY(mY3jR.dUI84());
        String strN84TFkA10 = mY3jR.n84TFkA9();
        String strJAM6dcNA = mY3jR.jAM6dcNA();
        String str = "";
        if (strJAM6dcNA == null) {
            strJAM6dcNA = "";
        }
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        String strIvfTYNl = mY3jR.ivfTYNl();
        String strJAM6dcNA2 = mY3jR.jAM6dcNA();
        if (strJAM6dcNA2 != null && (strYeAakhkZ = Lx1jI.yeAakhkZ(strJAM6dcNA2)) != null) {
            str = strYeAakhkZ;
        }
        String str2 = strJAM6dcNA;
        p674w4.MY3jR mY3jR2 = new p674w4.MY3jR(strZDWsfFRp, strIvfTYNl, str);
        Double dELbhX59K = mY3jR.eLbhX59K();
        String strNyeBEo = mY3jR.nyeBEo();
        return new LNd998w(strN84TFkA10, str2, mY3jR2, dELbhX59K, (strNyeBEo == null || (listSplit$default = StringsKt.split$default((CharSequence) strNyeBEo, new String[]{","}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default), new AAnYcst(mY3jR.n84TFkA9(), mY3jR.rtsRj(), mY3jR.rJCQt16(), mY3jR.oyaOvpOs(), mY3jR.uYRSwDm(), mY3jR.mTWLV()), hicDZWAXYSYCVY.getViewHistoryDeepLink(), hicDZWAXYSYCVY.getPayDeeplink(), false, null, mY3jR.q1ORKN(), mY3jR.qLLw0g(), null, mY3jR.uTIfLNK0(), dueDate, mY3jR.osx7Pl0E(), hicDZWAXYSYCVY.getViewHistoryText(), hicDZWAXYSYCVY.getPayText(), 4864, null);
    }

    public static final MY3jR eLbhX59K(AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsData, "<this>");
        return new MY3jR(ivfTYNl(analyticsData), null, null, null, null, analyticsData.getPayeeName(), analyticsData.getPayeeUserId(), analyticsData.getPayeeMobileNo(), analyticsData.getPayeeVpa(), analyticsData.getPayeeAccountRefId(), analyticsData.getPayeeMid(), analyticsData.getTxnType(), eszJ2B0a.toJson(analyticsData.getCtas()), null, null, null, null, null, null, null, analyticsData.getScore(), null, null, 2, null, null, null, null, 258990110, null);
    }

    public static final SimpleDateFormat eszJ2B0a() {
        return aXYSYCVY;
    }

    public static final String ivfTYNl(AnalyticsData analyticsData) {
        String payeeUserId = analyticsData.getPayeeUserId();
        if (payeeUserId != null && payeeUserId.length() != 0) {
            return String.valueOf(analyticsData.getPayeeUserId());
        }
        String payeeMid = analyticsData.getPayeeMid();
        if (payeeMid != null && payeeMid.length() != 0) {
            return String.valueOf(analyticsData.getPayeeMid());
        }
        String payeeAccountRefId = analyticsData.getPayeeAccountRefId();
        if (payeeAccountRefId != null && payeeAccountRefId.length() != 0) {
            return String.valueOf(analyticsData.getPayeeAccountRefId());
        }
        String payeeVpa = analyticsData.getPayeeVpa();
        if (payeeVpa != null && payeeVpa.length() != 0) {
            return String.valueOf(analyticsData.getPayeeVpa());
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final GU39Hcg osx7Pl0E(MY3jR mY3jR) {
        Integer numBsO5Vo;
        String str;
        String strYeAakhkZ;
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        if (mY3jR.q1ORKN() != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(mY3jR.q1ORKN().longValue());
            Date time = calendar.getTime();
            numBsO5Vo = Integer.valueOf(time.getDate());
            str = aXYSYCVY.format(time);
        } else {
            numBsO5Vo = null;
            str = null;
        }
        HicDZW hicDZWAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY(mY3jR.dUI84());
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        String strIvfTYNl = mY3jR.ivfTYNl();
        String strJAM6dcNA = mY3jR.jAM6dcNA();
        if (strJAM6dcNA == null || (strYeAakhkZ = Lx1jI.yeAakhkZ(strJAM6dcNA)) == null) {
            strYeAakhkZ = "";
        }
        p674w4.MY3jR mY3jR2 = new p674w4.MY3jR(strZDWsfFRp, strIvfTYNl, strYeAakhkZ);
        String strJAM6dcNA2 = mY3jR.jAM6dcNA();
        String str2 = strJAM6dcNA2 == null ? "" : strJAM6dcNA2;
        String string = mY3jR.qLLw0g() != null ? mY3jR.qLLw0g().toString() : null;
        AAnYcst aAnYcst = new AAnYcst(mY3jR.n84TFkA9(), mY3jR.rtsRj(), mY3jR.rJCQt16(), mY3jR.oyaOvpOs(), mY3jR.uYRSwDm(), mY3jR.mTWLV());
        String strNyeBEo = mY3jR.nyeBEo();
        if (numBsO5Vo == null) {
            numBsO5Vo = mY3jR.bsO5Vo();
        }
        return new GU39Hcg(mY3jR2, str2, string, aAnYcst, strNyeBEo, str, numBsO5Vo, hicDZWAXYSYCVY.getViewHistoryDeepLink());
    }

    public static final MY3jR zDWsfFRp(ReminderApiData reminderApiData) {
        String str;
        Intrinsics.checkNotNullParameter(reminderApiData, "<this>");
        String recPayId = reminderApiData.getRecPayId();
        if (recPayId == null || recPayId.length() == 0) {
            str = "rp_-1";
        } else {
            str = "rp_" + reminderApiData.getRecPayId();
        }
        String str2 = str;
        Integer recurranceDay = reminderApiData.getRecurranceDay();
        String recPayId2 = reminderApiData.getRecPayId();
        if (recPayId2 == null) {
            recPayId2 = "-1";
        }
        String str3 = recPayId2;
        Integer recurranceType = reminderApiData.getRecurranceType();
        Double amount = reminderApiData.getAmount();
        String payeeName = reminderApiData.getPayeeName();
        String payeeUserId = reminderApiData.getPayeeUserId();
        String payeeMid = reminderApiData.getPayeeMid();
        String payeeMobileNo = reminderApiData.getPayeeMobileNo();
        String payeeVpa = reminderApiData.getPayeeVpa();
        String payeeAccountRefId = reminderApiData.getPayeeAccountRefId();
        String json = eszJ2B0a.toJson(reminderApiData.getCtas());
        List<String> tags = reminderApiData.getTags();
        String strJoinToString$default = tags != null ? CollectionsKt.joinToString$default(tags, ",", null, null, 0, null, null, 62, null) : null;
        Double lastTxnAmount = reminderApiData.getLastTxnAmount();
        Long lastTxnTime = reminderApiData.getLastTxnTime();
        Long markPaidAt = reminderApiData.getMarkPaidAt();
        Integer status = reminderApiData.getStatus();
        Integer reminderType = reminderApiData.getReminderType();
        Integer score = reminderApiData.getScore();
        Integer sourceType = reminderApiData.getSourceType();
        Long expiryTime = reminderApiData.getExpiryTime();
        Long createdOn = reminderApiData.getCreatedOn();
        return new MY3jR(str2, str3, recurranceDay, recurranceType, amount, payeeName, payeeUserId, payeeMobileNo, payeeVpa, payeeAccountRefId, payeeMid, null, json, strJoinToString$default, lastTxnAmount, lastTxnTime, markPaidAt, "", status, reminderType, score, sourceType, expiryTime, 1, null, null, Long.valueOf(createdOn != null ? createdOn.longValue() : System.currentTimeMillis()), reminderApiData.getUpdatedOn(), 50331648, null);
    }
}
