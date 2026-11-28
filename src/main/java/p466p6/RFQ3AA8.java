package p466p6;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0003\b\u0089\u0001\b\u0086\b\u0018\u00002\u00020\u0001:\u0002¦\u0001B\u009f\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0018\u0012\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001a\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0010\u0012\b\u00100\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u00020\u00102\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b;\u0010<R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u00107\"\u0004\b@\u0010AR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\bC\u00107\"\u0004\bD\u0010AR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010>\u001a\u0004\bF\u00107\"\u0004\bG\u0010AR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010>\u001a\u0004\bE\u00107\"\u0004\bI\u0010AR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010>\u001a\u0004\bK\u00107\"\u0004\bL\u0010AR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010>\u001a\u0004\bN\u00107\"\u0004\bO\u0010AR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010>\u001a\u0004\bQ\u00107\"\u0004\bR\u0010AR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bY\u0010>\u001a\u0004\bZ\u00107\"\u0004\b[\u0010AR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010>\u001a\u0004\b]\u00107\"\u0004\b^\u0010AR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010>\u001a\u0004\bB\u00107\"\u0004\b`\u0010AR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010T\u001a\u0004\bb\u0010V\"\u0004\bc\u0010XR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010d\u001a\u0004\bj\u0010f\"\u0004\bk\u0010hR$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010T\u001a\u0004\bm\u0010V\"\u0004\bn\u0010XR$\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010T\u001a\u0004\bo\u0010V\"\u0004\bp\u0010XR$\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010T\u001a\u0004\br\u0010V\"\u0004\bs\u0010XR$\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010T\u001a\u0004\bu\u0010V\"\u0004\bv\u0010XR$\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bw\u0010T\u001a\u0004\bx\u0010V\"\u0004\by\u0010XR0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010z\u001a\u0004\bl\u0010{\"\u0004\b|\u0010}R9\u0010\u001c\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0004\bm\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bu\u0010d\u001a\u0005\b\u0083\u0001\u0010f\"\u0005\b\u0084\u0001\u0010hR(\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0005\bU\u0010\u0085\u0001\u001a\u0005\bt\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R'\u0010 \u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010>\u001a\u0005\b\u008a\u0001\u00107\"\u0005\b\u008b\u0001\u0010AR'\u0010!\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010>\u001a\u0005\b\u0089\u0001\u00107\"\u0005\b\u008d\u0001\u0010AR&\u0010\"\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0005\b\u008e\u0001\u0010>\u001a\u0004\b_\u00107\"\u0005\b\u008f\u0001\u0010AR&\u0010#\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0005\b\u0090\u0001\u0010>\u001a\u0004\bq\u00107\"\u0005\b\u0091\u0001\u0010AR&\u0010$\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0005\b\u008a\u0001\u0010>\u001a\u0004\bi\u00107\"\u0005\b\u0092\u0001\u0010AR%\u0010%\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\bK\u0010>\u001a\u0004\ba\u00107\"\u0005\b\u0093\u0001\u0010AR%\u0010&\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\br\u0010>\u001a\u0004\b=\u00107\"\u0005\b\u0094\u0001\u0010AR&\u0010'\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bN\u0010d\u001a\u0005\b\u0095\u0001\u0010f\"\u0005\b\u0096\u0001\u0010hR&\u0010(\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\bQ\u0010T\u001a\u0005\b\u0097\u0001\u0010V\"\u0005\b\u0098\u0001\u0010XR%\u0010)\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\bC\u0010>\u001a\u0004\bw\u00107\"\u0005\b\u0099\u0001\u0010AR-\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0004\b?\u0010~\u001a\u0005\b\\\u0010\u0080\u0001\"\u0006\b\u009a\u0001\u0010\u0082\u0001R&\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u0083\u0001\u0010>\u001a\u0004\bM\u00107\"\u0005\b\u009b\u0001\u0010AR%\u0010,\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\u007f\u0010d\u001a\u0004\bP\u0010f\"\u0005\b\u009c\u0001\u0010hR%\u0010-\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\bx\u0010d\u001a\u0004\bS\u0010f\"\u0005\b\u009d\u0001\u0010hR'\u0010.\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010d\u001a\u0005\b\u008c\u0001\u0010f\"\u0005\b\u009e\u0001\u0010hR&\u0010/\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\bb\u0010d\u001a\u0005\b\u008e\u0001\u0010f\"\u0005\b\u009f\u0001\u0010hR&\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u0095\u0001\u0010>\u001a\u0004\bY\u00107\"\u0005\b \u0001\u0010AR%\u00101\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\bZ\u0010>\u001a\u0004\bH\u00107\"\u0005\b¡\u0001\u0010AR'\u00102\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010d\u001a\u0005\b¢\u0001\u0010f\"\u0005\b£\u0001\u0010hR%\u00103\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\be\u0010>\u001a\u0004\bJ\u00107\"\u0005\b¤\u0001\u0010AR\u001c\u0010¥\u0001\u001a\u00020\u00028\u0006X\u0086D¢\u0006\r\n\u0004\bj\u0010>\u001a\u0005\b\u0090\u0001\u00107¨\u0006§\u0001"}, d2 = {"Lp6/RFQ3AA8;", "", "", "serverEndPoints", "serverEndPointFull", "clientName", "appVersion", "releaseVersion", SFMiYa.KEY_SECRET, "secretRequesterID", "", "messageVersion", "userId", "deviceId", "appLanguage", "uploadFrequency", "", "isLocationEnable", "isLocationOnForegroundOnly", "locationNightModeStartHour", "locationNightModeEndHour", "sameLocationThreshold", "locationSchedulingTime", "timeSyncFrequency", "", "customDimension", "", "Lkotlin/Pair;", "sslPinPairs", "showDebugLogs", "", "lastAppOpenDate", "osVersion", "model", "brand", ContactsConstant.IP, "connectionType", "carrier", "advertisementId", "uploadOnPause", "uploadBatchSize", "launchSource", "bankVerticalList", "bankSignalEndpoint", "bankSignalOnSf", "bankSignalOnVertical", "oclSignalOnSf", "oclSignalOnVertical", "bankSignalSecret", "bankPushEndPoint", "isBankPushEnabled", "bankPushSecret", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "egsKh", "pv6OM", "(Ljava/lang/String;)V", "aXYSYCVY", "z3luKc", "sgCXktTD", "eLbhX59K", "uTIfLNK0", "baBvqf", "zDWsfFRp", "yiLiUsMh", "ivfTYNl", "wtGiK9b", "pIeOLUO0", "osx7Pl0E", "gA0EO", "u4hrVG5i", "dUI84", "fk0tr", "aB0u11", "oZ7qYn", "Ljava/lang/Integer;", "sMxPLer", "()Ljava/lang/Integer;", "pGHyP", "(Ljava/lang/Integer;)V", "rjljd6i", "aNB31q", "pfHToxF", "zPJpxWz", "mTWLV", "gbFHS2", "qLLw0g", "hOK23P5", "q1ORKN", "sgXstV", "jwHWK", "Ljava/lang/Boolean;", "sVizei", "()Ljava/lang/Boolean;", "e13FQ6", "(Ljava/lang/Boolean;)V", "uYRSwDm", "m7KrVcu", "iQPti", "yxejkub", "n84TFkA9", "yRhi0ouT", "oyaOvpOs", "ajI4U", "rJCQt16", "jdF33N", "cNOKsX", "jAM6dcNA", "bsO5Vo", "rCZ0V", "rtsRj", "f4bPf", "oG3PNj", "Ljava/util/Map;", "()Ljava/util/Map;", "oFBLnx7", "(Ljava/util/Map;)V", "Ljava/util/List;", "d3penA", "()Ljava/util/List;", "rE2D9ww", "(Ljava/util/List;)V", "ceTXybVl", "nZaGFW", "Ljava/lang/Long;", "()Ljava/lang/Long;", "cn2fu", "(Ljava/lang/Long;)V", "c1pvtY", "nyeBEo", "k1RnCK1W", "eImdmIyv", "zgyCN88q", "mK94T", "dhljW", "eTQUrp", "supclA", "zlPyDfl", "pXVfQS", "rrOpSI", "ydGaB1bU", "r5PETn", "myMyVU", "gGesuy64", "qCP0O", "htsFy", "kOOHmYh", "wZvYQ", "akPTh9t", "ax4dV", "asrpyB", "oqgjooY", "bzHsCEa", "fIz14cTt", "gOqrBax", "jNLC3lHE", "osType", "MY3jR", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RFQ3AA8 {

    /* JADX INFO: renamed from: aNB31q, reason: from kotlin metadata */
    @SerializedName("bankPushEndPoint")
    private String bankPushEndPoint;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("serverEndPointFull")
    private String serverEndPointFull;

    /* JADX INFO: renamed from: bsO5Vo, reason: from kotlin metadata */
    @SerializedName("showDebugLogs")
    private Boolean showDebugLogs;

    /* JADX INFO: renamed from: c1pvtY, reason: from kotlin metadata */
    @SerializedName("osVersion")
    private String osVersion;

    /* JADX INFO: renamed from: ceTXybVl, reason: from kotlin metadata */
    @SerializedName("bankSignalEndpoint")
    private String bankSignalEndpoint;

    /* JADX INFO: renamed from: d3penA, reason: from kotlin metadata */
    @SerializedName("bankSignalOnSf")
    private Boolean bankSignalOnSf;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    @SerializedName("secretRequesterID")
    private String secretRequesterID;

    /* JADX INFO: renamed from: eImdmIyv, reason: from kotlin metadata */
    @SerializedName("model")
    private String model;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("clientName")
    private String clientName;

    /* JADX INFO: renamed from: eTQUrp, reason: from kotlin metadata */
    @SerializedName(ContactsConstant.IP)
    private String ip;

    /* JADX INFO: renamed from: egsKh, reason: from kotlin metadata */
    @SerializedName("bankVerticalList")
    private List<String> bankVerticalList;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("serverEndPoints")
    private String serverEndPoints;

    /* JADX INFO: renamed from: f4bPf, reason: from kotlin metadata */
    @SerializedName("bankSignalOnVertical")
    private Boolean bankSignalOnVertical;

    /* JADX INFO: renamed from: fIz14cTt, reason: from kotlin metadata */
    @SerializedName("isBankPushEnabled")
    private Boolean isBankPushEnabled;

    /* JADX INFO: renamed from: fk0tr, reason: from kotlin metadata */
    @SerializedName("uploadBatchSize")
    private Integer uploadBatchSize;

    /* JADX INFO: renamed from: gA0EO, reason: from kotlin metadata */
    @SerializedName("uploadOnPause")
    private Boolean uploadOnPause;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("releaseVersion")
    private String releaseVersion;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata */
    @SerializedName("locationSchedulingTime")
    private Integer locationSchedulingTime;

    /* JADX INFO: renamed from: jdF33N, reason: from kotlin metadata */
    @SerializedName("advertisementId")
    private String advertisementId;

    /* JADX INFO: renamed from: m7KrVcu, reason: from kotlin metadata */
    public final String osType = "android";

    /* JADX INFO: renamed from: mK94T, reason: from kotlin metadata */
    @SerializedName("brand")
    private String brand;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    @SerializedName("locationNightModeEndHour")
    private Integer locationNightModeEndHour;

    /* JADX INFO: renamed from: myMyVU, reason: from kotlin metadata */
    @SerializedName("oclSignalOnSf")
    private Boolean oclSignalOnSf;

    /* JADX INFO: renamed from: n84TFkA9, reason: from kotlin metadata */
    @SerializedName("sslPinPairs")
    private List<Pair<String, String>> sslPinPairs;

    /* JADX INFO: renamed from: nyeBEo, reason: from kotlin metadata */
    @SerializedName("connectionType")
    private String connectionType;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    @SerializedName("messageVersion")
    private Integer messageVersion;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName(SFMiYa.KEY_SECRET)
    private String secret;

    /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata */
    @SerializedName("customDimension")
    private Map<String, String> customDimension;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    @SerializedName("uploadFrequency")
    private Integer uploadFrequency;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    @SerializedName("appLanguage")
    private String appLanguage;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    @SerializedName("sameLocationThreshold")
    private Integer sameLocationThreshold;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    @SerializedName("userId")
    private String userId;

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata */
    @SerializedName("timeSyncFrequency")
    private Integer timeSyncFrequency;

    /* JADX INFO: renamed from: sMxPLer, reason: from kotlin metadata */
    @SerializedName("lastAppOpenDate")
    private Long lastAppOpenDate;

    /* JADX INFO: renamed from: sVizei, reason: from kotlin metadata */
    @SerializedName("bankPushSecret")
    private String bankPushSecret;

    /* JADX INFO: renamed from: sgXstV, reason: from kotlin metadata */
    @SerializedName("oclSignalOnVertical")
    private Boolean oclSignalOnVertical;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    @SerializedName("isLocationEnable")
    private Boolean isLocationEnable;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    @SerializedName("isLocationOnForegroundOnly")
    private Boolean isLocationOnForegroundOnly;

    /* JADX INFO: renamed from: wtGiK9b, reason: from kotlin metadata */
    @SerializedName("carrier")
    private String carrier;

    /* JADX INFO: renamed from: ydGaB1bU, reason: from kotlin metadata */
    @SerializedName("bankSignalSecret")
    private String bankSignalSecret;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    @SerializedName("locationNightModeStartHour")
    private Integer locationNightModeStartHour;

    /* JADX INFO: renamed from: z3luKc, reason: from kotlin metadata */
    @SerializedName("launch_source")
    private String launchSource;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("appVersion")
    private String appVersion;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    @SerializedName("deviceId")
    private String deviceId;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b,\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\tJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\tJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\tJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b \u0010\u0018J\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010%\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010#¢\u0006\u0004\b(\u0010&J\u0017\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b*\u0010\u0018J\u0017\u0010,\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b,\u0010\u0018J\u0017\u0010.\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b.\u0010\u0018J\u0017\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b0\u0010\u0018J\u0017\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b2\u0010\u0018J#\u00105\u001a\u00020\u00002\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J)\u0010:\u001a\u00020\u00002\u001a\u00109\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000408\u0018\u000107¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010#¢\u0006\u0004\b=\u0010&J\u0019\u0010?\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010#H\u0001¢\u0006\u0004\b?\u0010&J\u001d\u0010A\u001a\u00020\u00002\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000107¢\u0006\u0004\bA\u0010;J\u0017\u0010C\u001a\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bC\u0010\tJ\u0017\u0010E\u001a\u00020\u00002\b\u0010D\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bE\u0010\tJ\u0017\u0010G\u001a\u00020\u00002\b\u0010F\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bG\u0010\tJ\u0017\u0010I\u001a\u00020\u00002\b\u0010H\u001a\u0004\u0018\u00010#¢\u0006\u0004\bI\u0010&J\u0017\u0010K\u001a\u00020\u00002\b\u0010J\u001a\u0004\u0018\u00010#¢\u0006\u0004\bK\u0010&J\u0017\u0010M\u001a\u00020\u00002\b\u0010L\u001a\u0004\u0018\u00010#¢\u0006\u0004\bM\u0010&J\u0017\u0010O\u001a\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010#¢\u0006\u0004\bO\u0010&J\u0017\u0010Q\u001a\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bQ\u0010\tJ\u0017\u0010S\u001a\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010#¢\u0006\u0004\bS\u0010&J\u0017\u0010U\u001a\u00020\u00002\b\u0010T\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bU\u0010\tJ\r\u0010W\u001a\u00020V¢\u0006\u0004\bW\u0010XR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010YR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010YR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bQ\u0010YR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bU\u0010YR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010YR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010YR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u0010YR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bW\u0010[R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010YR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010YR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010YR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bS\u0010[R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010]R\u0018\u0010'\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bK\u0010]R\u0018\u0010)\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010[R\u0018\u0010+\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010[R\u0018\u0010-\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010[R\u0018\u0010/\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bM\u0010[R\u0018\u00101\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bO\u0010[R$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bG\u0010^R*\u00109\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000408\u0018\u0001078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010_R\u0018\u0010>\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010YR\u0018\u0010d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010YR\u0018\u0010e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010YR\u0018\u0010f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010YR\u0018\u0010g\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010YR\u0018\u0010h\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010YR\u0018\u0010i\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010YR\u0018\u0010<\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010]R*\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010_\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010B\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\"\u0010Y\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010F\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b \u0010Y\u001a\u0004\br\u0010o\"\u0004\bs\u0010qR$\u0010H\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b=\u0010]\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR$\u0010J\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010]\u001a\u0004\bx\u0010u\"\u0004\by\u0010wR$\u0010L\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bz\u0010]\u001a\u0004\b{\u0010u\"\u0004\b|\u0010wR$\u0010N\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b}\u0010]\u001a\u0004\b~\u0010u\"\u0004\b\u007f\u0010wR'\u0010D\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010Y\u001a\u0005\b\u0081\u0001\u0010o\"\u0005\b\u0082\u0001\u0010qR'\u0010P\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010Y\u001a\u0005\b\u0084\u0001\u0010o\"\u0005\b\u0085\u0001\u0010qR'\u0010R\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010]\u001a\u0005\b\u0087\u0001\u0010u\"\u0005\b\u0088\u0001\u0010wR'\u0010T\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010Y\u001a\u0005\b\u008a\u0001\u0010o\"\u0005\b\u008b\u0001\u0010q¨\u0006\u008c\u0001"}, d2 = {"Lp6/RFQ3AA8$MY3jR;", "", "<init>", "()V", "", "serverEndPoints", "q1ORKN", "(Ljava/lang/String;)Ljava/lang/String;", "gA0EO", "(Ljava/lang/String;)Lp6/RFQ3AA8$MY3jR;", "jdF33N", "clientName", "rjljd6i", "appVersion", "aXYSYCVY", "releaseVersion", "mK94T", SFMiYa.KEY_SECRET, "nyeBEo", "secretRequesterID", "wtGiK9b", "", "messageVersion", "eImdmIyv", "(Ljava/lang/Integer;)Lp6/RFQ3AA8$MY3jR;", "userId", "f4bPf", "deviceId", "qLLw0g", "appLanguage", "eszJ2B0a", "uploadFrequency", "ceTXybVl", "batchSize", "egsKh", "", "isLocationEnable", "rJCQt16", "(Ljava/lang/Boolean;)Lp6/RFQ3AA8$MY3jR;", "isLocationOnForegroundOnly", "jAM6dcNA", "locationNightModeStartHour", "sMxPLer", "locationNightModeEndHour", "bsO5Vo", "sameLocationThreshold", "eTQUrp", "locationSchedulingTime", "c1pvtY", "timeSyncFrequency", "z3luKc", "", "customDimension", "zPJpxWz", "(Ljava/util/Map;)Lp6/RFQ3AA8$MY3jR;", "", "Lkotlin/Pair;", "sslPinPairs", "fk0tr", "(Ljava/util/List;)Lp6/RFQ3AA8$MY3jR;", "uploadOnPause", "d3penA", "isEnableLogs", "mTWLV", "bankVerticalList", "dUI84", "bankSignalEndpoint", "ivfTYNl", "bankSignalSecret", "osx7Pl0E", "launchSource", "n84TFkA9", "bankSignalOnSf", "uYRSwDm", "bankSignalOnVertical", "yxejkub", "oclSignalOnSf", "rtsRj", "oclSignalOnVertical", "oyaOvpOs", "bankPushEndPoint", "eLbhX59K", "isBankPushEnabled", "uTIfLNK0", "bankPushSecret", "zDWsfFRp", "Lp6/RFQ3AA8;", "oZ7qYn", "()Lp6/RFQ3AA8;", "Ljava/lang/String;", "serverEndPointFull", "Ljava/lang/Integer;", "uploadBatchSize", "Ljava/lang/Boolean;", "Ljava/util/Map;", "Ljava/util/List;", "", "Ljava/lang/Long;", "lastAppOpenDate", "osVersion", "model", "brand", ContactsConstant.IP, "connectionType", "carrier", "advertisementId", "getBankVerticalList", "()Ljava/util/List;", "setBankVerticalList", "(Ljava/util/List;)V", "getBankSignalEndpoint$paicommon_paytmRelease", "()Ljava/lang/String;", "setBankSignalEndpoint$paicommon_paytmRelease", "(Ljava/lang/String;)V", "getLaunchSource$paicommon_paytmRelease", "setLaunchSource$paicommon_paytmRelease", "getBankSignalOnSf$paicommon_paytmRelease", "()Ljava/lang/Boolean;", "setBankSignalOnSf$paicommon_paytmRelease", "(Ljava/lang/Boolean;)V", "getBankSignalOnVertical$paicommon_paytmRelease", "setBankSignalOnVertical$paicommon_paytmRelease", "myMyVU", "getOclSignalOnSf$paicommon_paytmRelease", "setOclSignalOnSf$paicommon_paytmRelease", "sgXstV", "getOclSignalOnVertical$paicommon_paytmRelease", "setOclSignalOnVertical$paicommon_paytmRelease", "ydGaB1bU", "getBankSignalSecret$paicommon_paytmRelease", "setBankSignalSecret$paicommon_paytmRelease", "aNB31q", "getBankPushEndPoint$paicommon_paytmRelease", "setBankPushEndPoint$paicommon_paytmRelease", "fIz14cTt", "isBankPushEnabled$paicommon_paytmRelease", "setBankPushEnabled$paicommon_paytmRelease", "sVizei", "getBankPushSecret$paicommon_paytmRelease", "setBankPushSecret$paicommon_paytmRelease", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MY3jR {

        /* JADX INFO: renamed from: aNB31q, reason: from kotlin metadata */
        @SerializedName("bankPushEndPoint")
        private String bankPushEndPoint;

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
        @SerializedName("serverEndPointFull")
        private String serverEndPointFull;

        /* JADX INFO: renamed from: bsO5Vo, reason: from kotlin metadata */
        @SerializedName("sslPinPairs")
        private List<Pair<String, String>> sslPinPairs;

        /* JADX INFO: renamed from: c1pvtY, reason: from kotlin metadata */
        @SerializedName("lastAppOpenDate")
        private Long lastAppOpenDate;

        /* JADX INFO: renamed from: ceTXybVl, reason: from kotlin metadata */
        @SerializedName("launch_source")
        private String launchSource;

        /* JADX INFO: renamed from: d3penA, reason: from kotlin metadata */
        @SerializedName("bankSignalOnSf")
        private Boolean bankSignalOnSf;

        /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
        @SerializedName("secretRequesterID")
        private String secretRequesterID;

        /* JADX INFO: renamed from: eImdmIyv, reason: from kotlin metadata */
        @SerializedName("osVersion")
        private String osVersion;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
        @SerializedName("clientName")
        private String clientName;

        /* JADX INFO: renamed from: eTQUrp, reason: from kotlin metadata */
        @SerializedName("brand")
        private String brand;

        /* JADX INFO: renamed from: egsKh, reason: from kotlin metadata */
        @SerializedName("bankSignalEndpoint")
        private String bankSignalEndpoint;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
        @SerializedName("serverEndPoints")
        private String serverEndPoints;

        /* JADX INFO: renamed from: f4bPf, reason: from kotlin metadata */
        @SerializedName("bankSignalOnVertical")
        private Boolean bankSignalOnVertical;

        /* JADX INFO: renamed from: fIz14cTt, reason: from kotlin metadata */
        @SerializedName("isBankPushEnabled")
        private Boolean isBankPushEnabled;

        /* JADX INFO: renamed from: fk0tr, reason: from kotlin metadata */
        @SerializedName("uploadOnPause")
        private Boolean uploadOnPause;

        /* JADX INFO: renamed from: gA0EO, reason: from kotlin metadata */
        @SerializedName("advertisementId")
        private String advertisementId;

        /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
        @SerializedName("releaseVersion")
        private String releaseVersion;

        /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata */
        @SerializedName("sameLocationThreshold")
        private Integer sameLocationThreshold;

        /* JADX INFO: renamed from: jdF33N, reason: from kotlin metadata */
        @SerializedName("carrier")
        private String carrier;

        /* JADX INFO: renamed from: mK94T, reason: from kotlin metadata */
        @SerializedName("model")
        private String model;

        /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
        @SerializedName("locationNightModeStartHour")
        private Integer locationNightModeStartHour;

        /* JADX INFO: renamed from: myMyVU, reason: from kotlin metadata */
        @SerializedName("oclSignalOnSf")
        private Boolean oclSignalOnSf;

        /* JADX INFO: renamed from: n84TFkA9, reason: from kotlin metadata */
        @SerializedName("customDimension")
        private Map<String, String> customDimension;

        /* JADX INFO: renamed from: nyeBEo, reason: from kotlin metadata */
        @SerializedName(ContactsConstant.IP)
        private String ip;

        /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
        @SerializedName("messageVersion")
        private Integer messageVersion;

        /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
        @SerializedName(SFMiYa.KEY_SECRET)
        private String secret;

        /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata */
        @SerializedName("timeSyncFrequency")
        private Integer timeSyncFrequency;

        /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
        @SerializedName("uploadFrequency")
        private Integer uploadFrequency;

        /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
        @SerializedName("appLanguage")
        private String appLanguage;

        /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
        @SerializedName("locationNightModeEndHour")
        private Integer locationNightModeEndHour;

        /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
        @SerializedName("userId")
        private String userId;

        /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata */
        @SerializedName("locationSchedulingTime")
        private Integer locationSchedulingTime;

        /* JADX INFO: renamed from: sMxPLer, reason: from kotlin metadata */
        @SerializedName("isEnableLogs")
        private Boolean isEnableLogs;

        /* JADX INFO: renamed from: sVizei, reason: from kotlin metadata */
        @SerializedName("bankPushSecret")
        private String bankPushSecret;

        /* JADX INFO: renamed from: sgXstV, reason: from kotlin metadata */
        @SerializedName("oclSignalOnVertical")
        private Boolean oclSignalOnVertical;

        /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
        @SerializedName("uploadBatchSize")
        private Integer uploadBatchSize;

        /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
        @SerializedName("isLocationEnable")
        private Boolean isLocationEnable;

        /* JADX INFO: renamed from: wtGiK9b, reason: from kotlin metadata */
        @SerializedName("connectionType")
        private String connectionType;

        /* JADX INFO: renamed from: ydGaB1bU, reason: from kotlin metadata */
        @SerializedName("bankSignalSecret")
        private String bankSignalSecret;

        /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
        @SerializedName("isLocationOnForegroundOnly")
        private Boolean isLocationOnForegroundOnly;

        /* JADX INFO: renamed from: z3luKc, reason: from kotlin metadata */
        @SerializedName("bankVerticalList")
        private List<String> bankVerticalList;

        /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
        @SerializedName("appVersion")
        private String appVersion;

        /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
        @SerializedName("deviceId")
        private String deviceId;

        public final MY3jR aXYSYCVY(String appVersion) {
            this.appVersion = appVersion;
            return this;
        }

        public final MY3jR bsO5Vo(Integer locationNightModeEndHour) {
            this.locationNightModeEndHour = locationNightModeEndHour;
            return this;
        }

        public final MY3jR c1pvtY(Integer locationSchedulingTime) {
            this.locationSchedulingTime = locationSchedulingTime;
            return this;
        }

        public final MY3jR ceTXybVl(Integer uploadFrequency) {
            this.uploadFrequency = uploadFrequency;
            return this;
        }

        public final MY3jR d3penA(Boolean uploadOnPause) {
            this.uploadOnPause = uploadOnPause;
            return this;
        }

        public final MY3jR dUI84(List bankVerticalList) {
            this.bankVerticalList = bankVerticalList;
            return this;
        }

        public final MY3jR eImdmIyv(Integer messageVersion) {
            this.messageVersion = messageVersion;
            return this;
        }

        public final MY3jR eLbhX59K(String bankPushEndPoint) {
            this.bankPushEndPoint = q1ORKN(bankPushEndPoint);
            return this;
        }

        public final MY3jR eTQUrp(Integer sameLocationThreshold) {
            this.sameLocationThreshold = sameLocationThreshold;
            return this;
        }

        public final MY3jR egsKh(Integer batchSize) {
            this.uploadBatchSize = batchSize;
            return this;
        }

        public final MY3jR eszJ2B0a(String appLanguage) {
            this.appLanguage = appLanguage;
            return this;
        }

        public final MY3jR f4bPf(String userId) {
            this.userId = userId;
            return this;
        }

        public final MY3jR fk0tr(List sslPinPairs) {
            this.sslPinPairs = sslPinPairs;
            return this;
        }

        public final MY3jR gA0EO(String serverEndPoints) {
            this.serverEndPoints = q1ORKN(serverEndPoints);
            return this;
        }

        public final MY3jR ivfTYNl(String bankSignalEndpoint) {
            this.bankSignalEndpoint = bankSignalEndpoint;
            return this;
        }

        public final MY3jR jAM6dcNA(Boolean isLocationOnForegroundOnly) {
            this.isLocationOnForegroundOnly = isLocationOnForegroundOnly;
            return this;
        }

        public final MY3jR jdF33N(String serverEndPoints) {
            this.serverEndPointFull = serverEndPoints;
            return this;
        }

        public final MY3jR mK94T(String releaseVersion) {
            this.releaseVersion = releaseVersion;
            return this;
        }

        public final MY3jR mTWLV(Boolean isEnableLogs) {
            this.isEnableLogs = isEnableLogs;
            return this;
        }

        public final MY3jR n84TFkA9(String launchSource) {
            this.launchSource = launchSource;
            return this;
        }

        public final MY3jR nyeBEo(String secret) {
            this.secret = secret;
            return this;
        }

        public final RFQ3AA8 oZ7qYn() {
            return new RFQ3AA8(this.serverEndPoints, this.serverEndPointFull, this.clientName, this.appVersion, this.releaseVersion, this.secret, this.secretRequesterID, this.messageVersion, this.userId, this.deviceId, this.appLanguage, this.uploadFrequency, this.isLocationEnable, this.isLocationOnForegroundOnly, this.locationNightModeStartHour, this.locationNightModeEndHour, this.sameLocationThreshold, this.locationSchedulingTime, this.timeSyncFrequency, this.customDimension, this.sslPinPairs, this.isEnableLogs, this.lastAppOpenDate, this.osVersion, this.model, this.brand, this.ip, this.connectionType, this.carrier, this.advertisementId, this.uploadOnPause, this.uploadBatchSize, this.launchSource, this.bankVerticalList, this.bankSignalEndpoint, this.bankSignalOnSf, this.bankSignalOnVertical, this.oclSignalOnSf, this.oclSignalOnVertical, this.bankSignalSecret, this.bankPushEndPoint, this.isBankPushEnabled, this.bankPushSecret);
        }

        public final MY3jR osx7Pl0E(String bankSignalSecret) {
            this.bankSignalSecret = bankSignalSecret;
            return this;
        }

        public final MY3jR oyaOvpOs(Boolean oclSignalOnVertical) {
            this.oclSignalOnVertical = oclSignalOnVertical;
            return this;
        }

        public final String q1ORKN(String serverEndPoints) {
            return (TextUtils.isEmpty(serverEndPoints) || serverEndPoints == null || !StringsKt.endsWith$default(serverEndPoints, "/", false, 2, (Object) null)) ? serverEndPoints : q1ORKN(StringsKt.dropLast(serverEndPoints, 1));
        }

        public final MY3jR qLLw0g(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }

        public final MY3jR rJCQt16(Boolean isLocationEnable) {
            this.isLocationEnable = isLocationEnable;
            return this;
        }

        public final MY3jR rjljd6i(String clientName) {
            this.clientName = clientName;
            return this;
        }

        public final MY3jR rtsRj(Boolean oclSignalOnSf) {
            this.oclSignalOnSf = oclSignalOnSf;
            return this;
        }

        public final MY3jR sMxPLer(Integer locationNightModeStartHour) {
            this.locationNightModeStartHour = locationNightModeStartHour;
            return this;
        }

        public final MY3jR uTIfLNK0(Boolean isBankPushEnabled) {
            this.isBankPushEnabled = isBankPushEnabled;
            return this;
        }

        public final MY3jR uYRSwDm(Boolean bankSignalOnSf) {
            this.bankSignalOnSf = bankSignalOnSf;
            return this;
        }

        public final MY3jR wtGiK9b(String secretRequesterID) {
            this.secretRequesterID = secretRequesterID;
            return this;
        }

        public final MY3jR yxejkub(Boolean bankSignalOnVertical) {
            this.bankSignalOnVertical = bankSignalOnVertical;
            return this;
        }

        public final MY3jR z3luKc(Integer timeSyncFrequency) {
            this.timeSyncFrequency = timeSyncFrequency;
            return this;
        }

        public final MY3jR zDWsfFRp(String bankPushSecret) {
            this.bankPushSecret = bankPushSecret;
            return this;
        }

        public final MY3jR zPJpxWz(Map customDimension) {
            this.customDimension = customDimension;
            return this;
        }
    }

    public RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, Integer num2, Boolean bool, Boolean bool2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Map map, List list, Boolean bool3, Long l10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool4, Integer num8, String str18, List list2, String str19, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, String str20, String str21, Boolean bool9, String str22) {
        this.serverEndPoints = str;
        this.serverEndPointFull = str2;
        this.clientName = str3;
        this.appVersion = str4;
        this.releaseVersion = str5;
        this.secret = str6;
        this.secretRequesterID = str7;
        this.messageVersion = num;
        this.userId = str8;
        this.deviceId = str9;
        this.appLanguage = str10;
        this.uploadFrequency = num2;
        this.isLocationEnable = bool;
        this.isLocationOnForegroundOnly = bool2;
        this.locationNightModeStartHour = num3;
        this.locationNightModeEndHour = num4;
        this.sameLocationThreshold = num5;
        this.locationSchedulingTime = num6;
        this.timeSyncFrequency = num7;
        this.customDimension = map;
        this.sslPinPairs = list;
        this.showDebugLogs = bool3;
        this.lastAppOpenDate = l10;
        this.osVersion = str11;
        this.model = str12;
        this.brand = str13;
        this.ip = str14;
        this.connectionType = str15;
        this.carrier = str16;
        this.advertisementId = str17;
        this.uploadOnPause = bool4;
        this.uploadBatchSize = num8;
        this.launchSource = str18;
        this.bankVerticalList = list2;
        this.bankSignalEndpoint = str19;
        this.bankSignalOnSf = bool5;
        this.bankSignalOnVertical = bool6;
        this.oclSignalOnSf = bool7;
        this.oclSignalOnVertical = bool8;
        this.bankSignalSecret = str20;
        this.bankPushEndPoint = str21;
        this.isBankPushEnabled = bool9;
        this.bankPushSecret = str22;
    }

    public final void aB0u11(String str) {
        this.secretRequesterID = str;
    }

    /* JADX INFO: renamed from: aNB31q, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAppLanguage() {
        return this.appLanguage;
    }

    public final void ajI4U(Integer num) {
        this.locationNightModeEndHour = num;
    }

    public final void akPTh9t(Boolean bool) {
        this.bankSignalOnVertical = bool;
    }

    public final void asrpyB(Boolean bool) {
        this.oclSignalOnVertical = bool;
    }

    public final void ax4dV(Boolean bool) {
        this.oclSignalOnSf = bool;
    }

    public final void baBvqf(String str) {
        this.clientName = str;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final Integer getLocationSchedulingTime() {
        return this.locationSchedulingTime;
    }

    public final void bzHsCEa(String str) {
        this.bankPushEndPoint = str;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final void cNOKsX(Integer num) {
        this.sameLocationThreshold = num;
    }

    /* JADX INFO: renamed from: ceTXybVl, reason: from getter */
    public final Boolean getShowDebugLogs() {
        return this.showDebugLogs;
    }

    public final void cn2fu(Long l10) {
        this.lastAppOpenDate = l10;
    }

    /* JADX INFO: renamed from: d3penA, reason: from getter */
    public final List getSslPinPairs() {
        return this.sslPinPairs;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Boolean getBankSignalOnSf() {
        return this.bankSignalOnSf;
    }

    public final void dhljW(String str) {
        this.brand = str;
    }

    public final void e13FQ6(Boolean bool) {
        this.isLocationEnable = bool;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final Boolean getOclSignalOnSf() {
        return this.oclSignalOnSf;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final String getOsType() {
        return this.osType;
    }

    /* JADX INFO: renamed from: egsKh, reason: from getter */
    public final String getServerEndPoints() {
        return this.serverEndPoints;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) other;
        return Intrinsics.areEqual(this.serverEndPoints, rfq3aa8.serverEndPoints) && Intrinsics.areEqual(this.serverEndPointFull, rfq3aa8.serverEndPointFull) && Intrinsics.areEqual(this.clientName, rfq3aa8.clientName) && Intrinsics.areEqual(this.appVersion, rfq3aa8.appVersion) && Intrinsics.areEqual(this.releaseVersion, rfq3aa8.releaseVersion) && Intrinsics.areEqual(this.secret, rfq3aa8.secret) && Intrinsics.areEqual(this.secretRequesterID, rfq3aa8.secretRequesterID) && Intrinsics.areEqual(this.messageVersion, rfq3aa8.messageVersion) && Intrinsics.areEqual(this.userId, rfq3aa8.userId) && Intrinsics.areEqual(this.deviceId, rfq3aa8.deviceId) && Intrinsics.areEqual(this.appLanguage, rfq3aa8.appLanguage) && Intrinsics.areEqual(this.uploadFrequency, rfq3aa8.uploadFrequency) && Intrinsics.areEqual(this.isLocationEnable, rfq3aa8.isLocationEnable) && Intrinsics.areEqual(this.isLocationOnForegroundOnly, rfq3aa8.isLocationOnForegroundOnly) && Intrinsics.areEqual(this.locationNightModeStartHour, rfq3aa8.locationNightModeStartHour) && Intrinsics.areEqual(this.locationNightModeEndHour, rfq3aa8.locationNightModeEndHour) && Intrinsics.areEqual(this.sameLocationThreshold, rfq3aa8.sameLocationThreshold) && Intrinsics.areEqual(this.locationSchedulingTime, rfq3aa8.locationSchedulingTime) && Intrinsics.areEqual(this.timeSyncFrequency, rfq3aa8.timeSyncFrequency) && Intrinsics.areEqual(this.customDimension, rfq3aa8.customDimension) && Intrinsics.areEqual(this.sslPinPairs, rfq3aa8.sslPinPairs) && Intrinsics.areEqual(this.showDebugLogs, rfq3aa8.showDebugLogs) && Intrinsics.areEqual(this.lastAppOpenDate, rfq3aa8.lastAppOpenDate) && Intrinsics.areEqual(this.osVersion, rfq3aa8.osVersion) && Intrinsics.areEqual(this.model, rfq3aa8.model) && Intrinsics.areEqual(this.brand, rfq3aa8.brand) && Intrinsics.areEqual(this.ip, rfq3aa8.ip) && Intrinsics.areEqual(this.connectionType, rfq3aa8.connectionType) && Intrinsics.areEqual(this.carrier, rfq3aa8.carrier) && Intrinsics.areEqual(this.advertisementId, rfq3aa8.advertisementId) && Intrinsics.areEqual(this.uploadOnPause, rfq3aa8.uploadOnPause) && Intrinsics.areEqual(this.uploadBatchSize, rfq3aa8.uploadBatchSize) && Intrinsics.areEqual(this.launchSource, rfq3aa8.launchSource) && Intrinsics.areEqual(this.bankVerticalList, rfq3aa8.bankVerticalList) && Intrinsics.areEqual(this.bankSignalEndpoint, rfq3aa8.bankSignalEndpoint) && Intrinsics.areEqual(this.bankSignalOnSf, rfq3aa8.bankSignalOnSf) && Intrinsics.areEqual(this.bankSignalOnVertical, rfq3aa8.bankSignalOnVertical) && Intrinsics.areEqual(this.oclSignalOnSf, rfq3aa8.oclSignalOnSf) && Intrinsics.areEqual(this.oclSignalOnVertical, rfq3aa8.oclSignalOnVertical) && Intrinsics.areEqual(this.bankSignalSecret, rfq3aa8.bankSignalSecret) && Intrinsics.areEqual(this.bankPushEndPoint, rfq3aa8.bankPushEndPoint) && Intrinsics.areEqual(this.isBankPushEnabled, rfq3aa8.isBankPushEnabled) && Intrinsics.areEqual(this.bankPushSecret, rfq3aa8.bankPushSecret);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAdvertisementId() {
        return this.advertisementId;
    }

    /* JADX INFO: renamed from: f4bPf, reason: from getter */
    public final Integer getTimeSyncFrequency() {
        return this.timeSyncFrequency;
    }

    /* JADX INFO: renamed from: fIz14cTt, reason: from getter */
    public final Boolean getIsBankPushEnabled() {
        return this.isBankPushEnabled;
    }

    /* JADX INFO: renamed from: fk0tr, reason: from getter */
    public final String getSecretRequesterID() {
        return this.secretRequesterID;
    }

    /* JADX INFO: renamed from: gA0EO, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    public final void gGesuy64(Integer num) {
        this.uploadBatchSize = num;
    }

    public final void gOqrBax(Boolean bool) {
        this.isBankPushEnabled = bool;
    }

    public final void gbFHS2(String str) {
        this.deviceId = str;
    }

    public final void hOK23P5(String str) {
        this.appLanguage = str;
    }

    public int hashCode() {
        String str = this.serverEndPoints;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serverEndPointFull;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.releaseVersion;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.secret;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secretRequesterID;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.messageVersion;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.userId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceId;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.appLanguage;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.uploadFrequency;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isLocationEnable;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isLocationOnForegroundOnly;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.locationNightModeStartHour;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.locationNightModeEndHour;
        int iHashCode16 = (iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.sameLocationThreshold;
        int iHashCode17 = (iHashCode16 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.locationSchedulingTime;
        int iHashCode18 = (iHashCode17 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.timeSyncFrequency;
        int iHashCode19 = (iHashCode18 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Map<String, String> map = this.customDimension;
        int iHashCode20 = (iHashCode19 + (map == null ? 0 : map.hashCode())) * 31;
        List<Pair<String, String>> list = this.sslPinPairs;
        int iHashCode21 = (iHashCode20 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool3 = this.showDebugLogs;
        int iHashCode22 = (iHashCode21 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l10 = this.lastAppOpenDate;
        int iHashCode23 = (iHashCode22 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str11 = this.osVersion;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.model;
        int iHashCode25 = (iHashCode24 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.brand;
        int iHashCode26 = (iHashCode25 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.ip;
        int iHashCode27 = (iHashCode26 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.connectionType;
        int iHashCode28 = (iHashCode27 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.carrier;
        int iHashCode29 = (iHashCode28 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.advertisementId;
        int iHashCode30 = (iHashCode29 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool4 = this.uploadOnPause;
        int iHashCode31 = (iHashCode30 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num8 = this.uploadBatchSize;
        int iHashCode32 = (iHashCode31 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str18 = this.launchSource;
        int iHashCode33 = (iHashCode32 + (str18 == null ? 0 : str18.hashCode())) * 31;
        List<String> list2 = this.bankVerticalList;
        int iHashCode34 = (iHashCode33 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str19 = this.bankSignalEndpoint;
        int iHashCode35 = (iHashCode34 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool5 = this.bankSignalOnSf;
        int iHashCode36 = (iHashCode35 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.bankSignalOnVertical;
        int iHashCode37 = (iHashCode36 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.oclSignalOnSf;
        int iHashCode38 = (iHashCode37 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.oclSignalOnVertical;
        int iHashCode39 = (iHashCode38 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        String str20 = this.bankSignalSecret;
        int iHashCode40 = (iHashCode39 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.bankPushEndPoint;
        int iHashCode41 = (iHashCode40 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Boolean bool9 = this.isBankPushEnabled;
        int iHashCode42 = (iHashCode41 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str22 = this.bankPushSecret;
        return iHashCode42 + (str22 != null ? str22.hashCode() : 0);
    }

    public final void htsFy(List list) {
        this.bankVerticalList = list;
    }

    public final void iQPti(Boolean bool) {
        this.isLocationOnForegroundOnly = bool;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getBankPushSecret() {
        return this.bankPushSecret;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final Long getLastAppOpenDate() {
        return this.lastAppOpenDate;
    }

    public final void jNLC3lHE(String str) {
        this.bankPushSecret = str;
    }

    /* JADX INFO: renamed from: jdF33N, reason: from getter */
    public final Integer getSameLocationThreshold() {
        return this.sameLocationThreshold;
    }

    public final void jwHWK(Integer num) {
        this.uploadFrequency = num;
    }

    public final void k1RnCK1W(String str) {
        this.osVersion = str;
    }

    public final void kOOHmYh(String str) {
        this.bankSignalEndpoint = str;
    }

    /* JADX INFO: renamed from: m7KrVcu, reason: from getter */
    public final Boolean getIsLocationOnForegroundOnly() {
        return this.isLocationOnForegroundOnly;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final Boolean getOclSignalOnVertical() {
        return this.oclSignalOnVertical;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: myMyVU, reason: from getter */
    public final Integer getUploadBatchSize() {
        return this.uploadBatchSize;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final Integer getLocationNightModeStartHour() {
        return this.locationNightModeStartHour;
    }

    public final void nZaGFW(Boolean bool) {
        this.showDebugLogs = bool;
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    public final void oFBLnx7(Map map) {
        this.customDimension = map;
    }

    public final void oG3PNj(Integer num) {
        this.timeSyncFrequency = num;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final Boolean getBankSignalOnVertical() {
        return this.bankSignalOnVertical;
    }

    public final void oqgjooY(String str) {
        this.bankSignalSecret = str;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getBankSignalEndpoint() {
        return this.bankSignalEndpoint;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final Integer getLocationNightModeEndHour() {
        return this.locationNightModeEndHour;
    }

    public final void pGHyP(Integer num) {
        this.messageVersion = num;
    }

    public final void pIeOLUO0(String str) {
        this.releaseVersion = str;
    }

    public final void pXVfQS(String str) {
        this.carrier = str;
    }

    public final void pfHToxF(String str) {
        this.userId = str;
    }

    public final void pv6OM(String str) {
        this.serverEndPoints = str;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    public final void qCP0O(String str) {
        this.launchSource = str;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    public final void r5PETn(Boolean bool) {
        this.uploadOnPause = bool;
    }

    public final void rCZ0V(Integer num) {
        this.locationSchedulingTime = num;
    }

    public final void rE2D9ww(List list) {
        this.sslPinPairs = list;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getBankSignalSecret() {
        return this.bankSignalSecret;
    }

    public final void rrOpSI(String str) {
        this.advertisementId = str;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final String getLaunchSource() {
        return this.launchSource;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final Integer getMessageVersion() {
        return this.messageVersion;
    }

    /* JADX INFO: renamed from: sVizei, reason: from getter */
    public final Boolean getIsLocationEnable() {
        return this.isLocationEnable;
    }

    public final void sgCXktTD(String str) {
        this.serverEndPointFull = str;
    }

    /* JADX INFO: renamed from: sgXstV, reason: from getter */
    public final Integer getUploadFrequency() {
        return this.uploadFrequency;
    }

    public final void supclA(String str) {
        this.ip = str;
    }

    public final void u4hrVG5i(String str) {
        this.secret = str;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getClientName() {
        return this.clientName;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    public final void wZvYQ(Boolean bool) {
        this.bankSignalOnSf = bool;
    }

    /* JADX INFO: renamed from: wtGiK9b, reason: from getter */
    public final String getReleaseVersion() {
        return this.releaseVersion;
    }

    public final void yRhi0ouT(Integer num) {
        this.locationNightModeStartHour = num;
    }

    /* JADX INFO: renamed from: ydGaB1bU, reason: from getter */
    public final Boolean getUploadOnPause() {
        return this.uploadOnPause;
    }

    public final void yiLiUsMh(String str) {
        this.appVersion = str;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final Map getCustomDimension() {
        return this.customDimension;
    }

    /* JADX INFO: renamed from: z3luKc, reason: from getter */
    public final String getServerEndPointFull() {
        return this.serverEndPointFull;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getBankPushEndPoint() {
        return this.bankPushEndPoint;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final List getBankVerticalList() {
        return this.bankVerticalList;
    }

    public final void zgyCN88q(String str) {
        this.model = str;
    }

    public final void zlPyDfl(String str) {
        this.connectionType = str;
    }

    public String toString() {
        return "Config(serverEndPoints=" + this.serverEndPoints + ", serverEndPointFull=" + this.serverEndPointFull + ", clientName=" + this.clientName + ", appVersion=" + this.appVersion + ", releaseVersion=" + this.releaseVersion + ", secret=" + this.secret + ", secretRequesterID=" + this.secretRequesterID + lLImZ.JmMaDJxNWQe + this.messageVersion + ", userId=" + this.userId + ", deviceId=" + this.deviceId + ", appLanguage=" + this.appLanguage + ", uploadFrequency=" + this.uploadFrequency + ", isLocationEnable=" + this.isLocationEnable + ", isLocationOnForegroundOnly=" + this.isLocationOnForegroundOnly + ", locationNightModeStartHour=" + this.locationNightModeStartHour + ", locationNightModeEndHour=" + this.locationNightModeEndHour + ", sameLocationThreshold=" + this.sameLocationThreshold + ", locationSchedulingTime=" + this.locationSchedulingTime + ", timeSyncFrequency=" + this.timeSyncFrequency + ", customDimension=" + this.customDimension + ", sslPinPairs=" + this.sslPinPairs + ", showDebugLogs=" + this.showDebugLogs + ", lastAppOpenDate=" + this.lastAppOpenDate + ", osVersion=" + this.osVersion + ", model=" + this.model + ", brand=" + this.brand + ", ip=" + this.ip + ", connectionType=" + this.connectionType + ", carrier=" + this.carrier + ", advertisementId=" + this.advertisementId + ", uploadOnPause=" + this.uploadOnPause + ", uploadBatchSize=" + this.uploadBatchSize + ", launchSource=" + this.launchSource + ", bankVerticalList=" + this.bankVerticalList + ", bankSignalEndpoint=" + this.bankSignalEndpoint + ", bankSignalOnSf=" + this.bankSignalOnSf + ", bankSignalOnVertical=" + this.bankSignalOnVertical + ", oclSignalOnSf=" + this.oclSignalOnSf + ", oclSignalOnVertical=" + this.oclSignalOnVertical + ", bankSignalSecret=" + this.bankSignalSecret + ", bankPushEndPoint=" + this.bankPushEndPoint + ", isBankPushEnabled=" + this.isBankPushEnabled + ", bankPushSecret=" + this.bankPushSecret + ")";
    }
}
