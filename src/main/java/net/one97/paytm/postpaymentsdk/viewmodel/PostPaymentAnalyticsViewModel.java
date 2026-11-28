package net.one97.paytm.postpaymentsdk.viewmodel;

import android.app.Application;
import android.content.Context;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import p205gl.LksRT6;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b-\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\n2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JS\u0010\u001d\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010 J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010 J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b#\u0010 J\u001f\u0010$\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b$\u0010 J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010 J\u001f\u0010&\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010 J\u001f\u0010'\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b'\u0010 J'\u0010)\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\n¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\n¢\u0006\u0004\b+\u0010*J;\u00100\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010.\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b0\u00101J'\u00103\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u00102\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b7\u0010 J\u001f\u00108\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b8\u0010 J\u001f\u00109\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b9\u0010 J\u001f\u0010:\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b:\u0010 J\u001f\u0010;\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b;\u0010 J\u001f\u0010<\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b<\u0010 J'\u0010>\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010=\u001a\u00020\t¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b@\u0010 J\u001f\u0010A\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bA\u0010 J\u001f\u0010B\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bB\u0010 J\u001f\u0010C\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bC\u0010 J\u001f\u0010D\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bD\u0010 J\u001f\u0010E\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bE\u0010 J\u001f\u0010F\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bF\u0010 J\u001f\u0010G\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bG\u0010 J\u001f\u0010H\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bH\u0010 J/\u0010L\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\n¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bN\u0010 J\u001f\u0010O\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bO\u0010 J\u001f\u0010P\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bP\u0010 J9\u0010Q\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010=\u001a\u00020\t¢\u0006\u0004\bQ\u0010RJ'\u0010U\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ'\u0010W\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\bW\u0010*J/\u0010Z\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n¢\u0006\u0004\bZ\u0010[J7\u0010\\\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n2\u0006\u0010=\u001a\u00020\t¢\u0006\u0004\b\\\u0010]J\u001f\u0010^\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b^\u0010 J\u001f\u0010_\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b_\u0010 J\u001f\u0010`\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b`\u0010 J\u001f\u0010a\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\ba\u0010 J1\u0010d\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010b\u001a\u00020\n2\b\u0010c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bd\u0010[J;\u0010f\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010b\u001a\u00020\n2\b\u0010c\u001a\u0004\u0018\u00010\n2\b\u0010e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bf\u0010gJ\u001f\u0010h\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bh\u0010 J\u001f\u0010i\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bi\u0010 J'\u0010j\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\bj\u0010*J\u001f\u0010k\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bk\u0010 J\u001f\u0010l\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bl\u0010 J'\u0010n\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010m\u001a\u00020S¢\u0006\u0004\bn\u0010VJ\u001f\u0010o\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bo\u0010 J'\u0010q\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010p\u001a\u00020S¢\u0006\u0004\bq\u0010VJ\u001f\u0010r\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\br\u0010 J\u001f\u0010s\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bs\u0010 JY\u0010t\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\n2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0001¢\u0006\u0004\bt\u0010\u0017R\"\u0010{\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010\u007f\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010v\u001a\u0004\b}\u0010x\"\u0004\b~\u0010z¨\u0006\u0080\u0001"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "", "", "", "n40GqHTQ", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)Ljava/util/Map;", "label6", "ueK9oLv", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "context", "eventAction", "additionalLabels", "additionalEvents", "", "hdY4U1I", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "screenName", "flow", "customMessage", "sender", "receiver", "i8UtiT", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "wbdsoq", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "rjEcYLh", "nMgzJAb", "gUh8W", "rJZoEBN", "t6NhO2", "jcL6PiUV", "ywA25jds", "soundNotPlayedReason", "xtQACAHT", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;)V", "j7Fl83", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "cta", "position", "eventValue1", "eeGvX4e", "(Lnet/one97/paytm/postpaymentsdk/model/CTA;Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;ILjava/lang/String;)V", "intensity", "aaT6EaG", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;ILandroid/content/Context;)V", "mpAwBV", "(Lnet/one97/paytm/postpaymentsdk/model/CTA;Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "e6rmnLZn", "cS1hSU", "p5ixf7A", "rGuJugJ", "lfkSI", "rFPiQv6", "index", "nuVNgEgU", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;I)V", "xh7Miikf", "kwniG", "ygu2r", "aJzbOa5L", "mnnFu", "o8XBpFs", "zqwV0", "lJEvO", "hk3cm", "", "durationMs", "riveVariant", "ahxwvx7", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;JLjava/lang/String;)V", "yFlnvGrD", "roOlr", "pYrsb", "fxjjp3L", "(Lnet/one97/paytm/postpaymentsdk/model/CTA;Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;I)V", "", "isMinimalistic", "zY0gbzI", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Z)V", "lAA5v0F", "primaryLanguage", "secondaryLanguage", "m8rcW6", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;Ljava/lang/String;)V", "hOufK", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;Ljava/lang/String;I)V", "vtWRdB6", "lLajV96G", "eGN7m5", "kYt7w", "action", "playTime", "ytuWpJ", "message", "mtvoSHYx", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "lRish", "kHUok5hr", "jG8vLKI", "mO2eijT", "bbHLTg0", "isPositive", "znIff", "mbqfW", "isExpanded", "nTsRtF9", "dQccS3", "rOicYIrx", "q621agW", "njNibPNp", "Z", "pRC4y", "()Z", "setHasScrollUpEventLogged", "(Z)V", "hasScrollUpEventLogged", "vo5p9AUA", "mdZSo", "setHasScrollDownEventLogged", "hasScrollDownEventLogged", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentAnalyticsViewModel extends AnalyticsBaseViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean hasScrollUpEventLogged;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean hasScrollDownEventLogged;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PPSTxnChannel.values().length];
            try {
                iArr[PPSTxnChannel.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PPSTxnChannel.P2M.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PPSTxnChannel.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostPaymentAnalyticsViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    public static /* synthetic */ void uGNMI(PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, CTA cta, Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, int i10, String str, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str = null;
        }
        postPaymentAnalyticsViewModel.eeGvX4e(cta, context, postPaymentTransactionUIDataModel, i10, str);
    }

    public static /* synthetic */ Map vY04b(PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = String.valueOf(!StringsKt.isBlank(Wk.MY3jR.eszJ2B0a.gOqrBax()));
        }
        return postPaymentAnalyticsViewModel.ueK9oLv(postPaymentTransactionUIDataModel, str);
    }

    public static /* synthetic */ void vZ7b2(PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, Context context, String str, String str2, String str3, String str4, String str5, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, int i10, Object obj) throws wndzh.MY3jR {
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            postPaymentTransactionUIDataModel = null;
        }
        postPaymentAnalyticsViewModel.i8UtiT(context, str, str2, str3, str4, str5, postPaymentTransactionUIDataModel);
    }

    public static /* synthetic */ void wsnPLH(PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, String str, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map3 = map;
        if ((i10 & 16) != 0) {
            map2 = MapsKt.emptyMap();
        }
        postPaymentAnalyticsViewModel.q621agW(context, postPaymentTransactionUIDataModel, str, map3, map2);
    }

    public static /* synthetic */ void xaBTL6e(PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, CTA cta, Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, String str, int i10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = -1;
        }
        postPaymentAnalyticsViewModel.fxjjp3L(cta, context, postPaymentTransactionUIDataModel, str, i10);
    }

    public final void aJzbOa5L(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "PPS_down_scroll_impression", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
        this.hasScrollDownEventLogged = true;
    }

    public final void aaT6EaG(PostPaymentTransactionUIDataModel data, int intensity, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "haptic_activated", MapsKt.mapOf(TuplesKt.to(1, String.valueOf(intensity))), null, 16, null);
    }

    public final void ahxwvx7(Context context, PostPaymentTransactionUIDataModel data, long durationMs, String riveVariant) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(riveVariant, "riveVariant");
        AnalyticsEventBuilder analyticsEventBuilderAction = getEventBuilder("rive_green_tick_duration").action("rive_green_tick_duration");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderCategory = analyticsEventBuilderAction.screenName(o5z56vt6.yeAakhkZ(context, data)).verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null)).category(o5z56vt6.cNOKsX(data));
        String upperCase = LksRT6.eszJ2B0a.yxejkub().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderCategory.label(1, upperCase).label(2, String.valueOf(durationMs));
        String strTV9jQB5 = o5z56vt6.tV9jQB5(data);
        if (strTV9jQB5 == null) {
            strTV9jQB5 = "";
        }
        analyticsEventBuilderLabel.label(3, strTV9jQB5).label(4, riveVariant).send(context);
    }

    public final void bbHLTg0(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "acknowledgment_impression", null, null, 24, null);
    }

    public final void cS1hSU(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(context, data, "help_cta_clicked", MapsKt.mapOf(TuplesKt.to(6, SFMiYa.EVENT_HELP)), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void dQccS3(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "confee_msg_shown_primary", MapsKt.mapOf(TuplesKt.to(6, O5Z56VT6.eszJ2B0a.elpzZmY(data))), null, 16, null);
    }

    public final void e6rmnLZn(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(context, data, "txn_id_copy_cta_clicked", MapsKt.mapOf(TuplesKt.to(6, "Copy Text")), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void eGN7m5(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        hdY4U1I(context, data, "postpaid_crosssell_widget_impression", vY04b(this, data, null, 2, null), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void eeGvX4e(CTA cta, Context context, PostPaymentTransactionUIDataModel data, int position, String eventValue1) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(context, "context");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, o5z56vt6.pIeOLUO0(position), MapsKt.mapOf(TuplesKt.to(6, o5z56vt6.u4hrVG5i(context, cta))), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data)), TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_1, eventValue1)));
    }

    public final void fxjjp3L(CTA cta, Context context, PostPaymentTransactionUIDataModel data, String eventAction, int index) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Pair pair = TuplesKt.to(6, cta.getLabel());
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, eventAction, MapsKt.mapOf(pair, TuplesKt.to(7, o5z56vt6.baBvqf(context, data, index))), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data))));
    }

    public final void gUh8W(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = getEventBuilder("Post transaction loads with transaction status").action("mt_txn_status").screenName("mt_post_txn_screen_sdk").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null));
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        analyticsEventBuilderVerticalId.category(o5z56vt6.cNOKsX(data)).label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.sxIF4R1(data)).label(3, PostPaymentConstants.PPS_SOURCE_POSITION).label(4, o5z56vt6.oG3PNj(data)).label(5, o5z56vt6.gGesuy64(data)).label(6, o5z56vt6.jwHWK(data)).label(9, data != null ? data.getTxnId() : null).addEvent("event_label2_search_term", o5z56vt6.asrpyB(data)).addEvent("eventname", o5z56vt6.zlPyDfl(data)).value(data != null ? data.getAmountInInr() : null).send(context);
    }

    public final void hOufK(Context context, PostPaymentTransactionUIDataModel data, String primaryLanguage, String secondaryLanguage, int index) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryLanguage, "primaryLanguage");
        Intrinsics.checkNotNullParameter(secondaryLanguage, "secondaryLanguage");
        if (index != 0) {
            str = index != 1 ? null : "language_toggle_secondary";
        } else {
            str = "language_toggle_primary";
        }
        String str2 = str;
        if (str2 != null) {
            wsnPLH(this, context, data, str2, MapsKt.mapOf(TuplesKt.to(6, primaryLanguage), TuplesKt.to(7, secondaryLanguage)), null, 16, null);
        }
    }

    public final void hdY4U1I(Context context, PostPaymentTransactionUIDataModel data, String eventAction, Map additionalLabels, Map additionalEvents) {
        AnalyticsEventBuilder analyticsEventBuilderCategory = getEventBuilder(eventAction).action(eventAction).screenName("mt_post_txn_failure_screen_sdk").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null)).category("mt_post_txn_sdk");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderCategory.label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.xAepMXB(data)).label(3, o5z56vt6.sxIF4R1(data)).label(4, o5z56vt6.xtDvlagA(data)).label(5, o5z56vt6.asrpyB(data)).label(9, data != null ? data.getTxnId() : null);
        for (Map.Entry entry : additionalLabels.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            String str = (String) entry.getValue();
            if (str != null) {
                analyticsEventBuilderLabel.label(iIntValue, str);
            }
        }
        for (Map.Entry entry2 : additionalEvents.entrySet()) {
            String str2 = (String) entry2.getKey();
            String str3 = (String) entry2.getValue();
            if (str3 != null) {
                analyticsEventBuilderLabel.addEvent(str2, str3);
            }
        }
        analyticsEventBuilderLabel.send(context);
    }

    public final void hk3cm(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "threeD_shield_animation_launched", null, null, 24, null);
    }

    public final void i8UtiT(Context context, String screenName, String flow, String customMessage, String sender, String receiver, PostPaymentTransactionUIDataModel data) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a.eLbhX59K(context, screenName, flow, customMessage, sender, receiver, data);
    }

    public final void j7Fl83(Context context, PostPaymentTransactionUIDataModel data, String soundNotPlayedReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(soundNotPlayedReason, "soundNotPlayedReason");
        q621agW(context, data, "pps_sound_not_played_exception", MapsKt.mapOf(TuplesKt.to(6, soundNotPlayedReason)), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void jG8vLKI(Context context, PostPaymentTransactionUIDataModel data, String eventAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        wsnPLH(this, context, data, eventAction, null, null, 24, null);
    }

    public final void jcL6PiUV(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "pps_ribbon_impression", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    public final void kHUok5hr(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "feedback_open_impression", null, null, 24, null);
    }

    public final void kYt7w(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        hdY4U1I(context, data, "postpaid_crosssell_cta_clicked", ueK9oLv(data, Wk.MY3jR.eszJ2B0a.gOqrBax()), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void kwniG(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "success_prefetch", MapsKt.mapOf(TuplesKt.to(1, "response_rendered")), null, 16, null);
    }

    public final void lAA5v0F(Context context, PostPaymentTransactionUIDataModel data, String eventAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        wsnPLH(this, context, data, eventAction, null, null, 24, null);
    }

    public final void lJEvO(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = getEventBuilder("dynamic_timer_launched").action("dynamic_timer_launched").screenName("new_mt_post_txn_screen_sdk").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null));
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        analyticsEventBuilderVerticalId.category(o5z56vt6.cNOKsX(data)).label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.xAepMXB(data)).label(4, o5z56vt6.xtDvlagA(data)).label(9, data != null ? data.getTxnId() : null).send(context);
    }

    public final void lLajV96G(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, "Cashback_strip_clicked", MapsKt.mapOf(TuplesKt.to(6, o5z56vt6.bYzRfh(data)), TuplesKt.to(7, o5z56vt6.r5PETn(data))), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data))));
    }

    public final void lRish(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        wsnPLH(this, context, data, "Cashback_strip_fallback", MapsKt.mapOf(TuplesKt.to(6, o5z56vt6.bYzRfh(data)), TuplesKt.to(7, o5z56vt6.r5PETn(data))), null, 16, null);
    }

    public final void lfkSI(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "3_dot_menu_close", null, null, 24, null);
    }

    public final void m8rcW6(Context context, PostPaymentTransactionUIDataModel data, String primaryLanguage, String secondaryLanguage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryLanguage, "primaryLanguage");
        Intrinsics.checkNotNullParameter(secondaryLanguage, "secondaryLanguage");
        wsnPLH(this, context, data, "language_toggle_shown", MapsKt.mapOf(TuplesKt.to(6, primaryLanguage), TuplesKt.to(7, secondaryLanguage)), null, 16, null);
    }

    public final void mO2eijT(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "feedback_closed_impression", null, null, 24, null);
    }

    public final void mbqfW(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "pps_screenshot_bottomsheet_open", null, null, 24, null);
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final boolean getHasScrollDownEventLogged() {
        return this.hasScrollDownEventLogged;
    }

    public final void mnnFu(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = getEventBuilder("SF_container_impression").action("SF_container_impression").screenName("mt_post_txn_screen_sdk").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null));
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        analyticsEventBuilderVerticalId.category(o5z56vt6.cNOKsX(data)).label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.xAepMXB(data)).label(9, data != null ? data.getTxnId() : null).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data)).send(context);
    }

    public final void mpAwBV(CTA cta, Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(context, data, "secondary_card_cta_clicked", MapsKt.mapOf(TuplesKt.to(6, cta.getLabel())), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void mtvoSHYx(Context context, PostPaymentTransactionUIDataModel data, String action, String playTime, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Pair pair = TuplesKt.to(5, playTime);
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, action, MapsKt.mapOf(pair, TuplesKt.to(6, o5z56vt6.bYzRfh(data)), TuplesKt.to(7, o5z56vt6.r5PETn(data)), TuplesKt.to(8, message)), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data))));
    }

    public final Map n40GqHTQ(PostPaymentTransactionUIDataModel data) {
        String errorCode;
        String amountInInr;
        String string = null;
        Pair pair = TuplesKt.to(2, (data == null || (amountInInr = data.getAmountInInr()) == null) ? null : StringsKt.trim((CharSequence) amountInInr).toString());
        if (data != null && (errorCode = data.getErrorCode()) != null) {
            string = StringsKt.trim((CharSequence) errorCode).toString();
        }
        return MapsKt.mapOf(pair, TuplesKt.to(3, string), TuplesKt.to(5, "true"));
    }

    public final void nMgzJAb(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(context, data, "ref_id_copy_cta_clicked", MapsKt.mapOf(TuplesKt.to(6, "Copy")), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void nTsRtF9(Context context, PostPaymentTransactionUIDataModel data, boolean isExpanded) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, isExpanded ? "payment_details_expand" : "payment_details_collapsed", null, null, 24, null);
    }

    public final void nuVNgEgU(Context context, PostPaymentTransactionUIDataModel data, int index) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (index == 0) {
            wsnPLH(this, context, data, "3_dot_menu_first_option", null, null, 24, null);
            return;
        }
        if (index == 1) {
            wsnPLH(this, context, data, "3_dot_menu_second_option", null, null, 24, null);
        } else if (index == 2) {
            wsnPLH(this, context, data, "3_dot_menu_third_option", null, null, 24, null);
        } else {
            if (index != 3) {
                return;
            }
            wsnPLH(this, context, data, "3_dot_menu_fourth_option", null, null, 24, null);
        }
    }

    public final void o8XBpFs(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = getEventBuilder("Processing_screen_impression").action("Processing_screen_impression").screenName("mt_post_txn_screen_sdk").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null));
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        analyticsEventBuilderVerticalId.category(o5z56vt6.cNOKsX(data)).label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.xAepMXB(data)).label(9, data != null ? data.getTxnId() : null).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data)).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_4, o5z56vt6.aB0u11(data)).send(context);
    }

    public final void p5ixf7A(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "pps_back_clicked", null, MapsKt.mapOf(TuplesKt.to("event_value", data != null ? data.getBackCohortValue() : null), TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_2, data != null ? data.getBackDeeplink() : null), TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final boolean getHasScrollUpEventLogged() {
        return this.hasScrollUpEventLogged;
    }

    public final void pYrsb(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(context, data, "bottom_sheet_cta_clicked", MapsKt.mapOf(TuplesKt.to(6, "BottomSheetCTA")), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void q621agW(Context context, PostPaymentTransactionUIDataModel data, String eventAction, Map additionalLabels, Map additionalEvents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(additionalLabels, "additionalLabels");
        Intrinsics.checkNotNullParameter(additionalEvents, "additionalEvents");
        AnalyticsEventBuilder analyticsEventBuilderAction = getEventBuilder(eventAction).action(eventAction);
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderAction.screenName(o5z56vt6.yeAakhkZ(context, data)).verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null)).category(o5z56vt6.cNOKsX(data)).label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.xAepMXB(data)).label(3, o5z56vt6.sxIF4R1(data)).label(4, o5z56vt6.xtDvlagA(data)).label(5, o5z56vt6.asrpyB(data)).label(9, data != null ? data.getTxnId() : null);
        for (Map.Entry entry : additionalLabels.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            String str = (String) entry.getValue();
            if (str != null) {
                analyticsEventBuilderLabel.label(iIntValue, str);
            }
        }
        for (Map.Entry entry2 : additionalEvents.entrySet()) {
            String str2 = (String) entry2.getKey();
            String str3 = (String) entry2.getValue();
            if (str3 != null) {
                analyticsEventBuilderLabel.addEvent(str2, str3);
            }
        }
        analyticsEventBuilderLabel.send(context);
    }

    public final void rFPiQv6(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "3_dot_menu", null, null, 24, null);
    }

    public final void rGuJugJ(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "cross_clicked", null, MapsKt.mapOf(TuplesKt.to("event_value", data != null ? data.getBackCohortValue() : null), TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_2, data != null ? data.getBackDeeplink() : null)), 8, null);
    }

    public final void rJZoEBN(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair pair = TuplesKt.to(6, PostPaymentConstants.PPS_SOURCE_POSITION);
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, "post_txn_impression", MapsKt.mapOf(pair, TuplesKt.to(7, o5z56vt6.r5PETn(data))), MapsKt.mapOf(TuplesKt.to("event_value", data != null ? data.getBackCohortValue() : null), TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data)), TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_4, o5z56vt6.aB0u11(data))));
    }

    public final void rOicYIrx(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "amount_breakup_shown_bottomsheet", MapsKt.mapOf(TuplesKt.to(6, O5Z56VT6.eszJ2B0a.elpzZmY(data))), null, 16, null);
    }

    public final void rjEcYLh(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "umn_copied", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    public final void roOlr(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "txn_counter_closed", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    public final void t6NhO2(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "bottomsheet_close_clicked", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    public final Map ueK9oLv(PostPaymentTransactionUIDataModel data, String label6) {
        return MapsKt.plus(n40GqHTQ(data), MapsKt.mapOf(TuplesKt.to(6, label6)));
    }

    public final void vtWRdB6(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, "Cashback_strip_impression", MapsKt.mapOf(TuplesKt.to(6, o5z56vt6.bYzRfh(data)), TuplesKt.to(7, o5z56vt6.r5PETn(data))), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data))));
    }

    public final void wbdsoq(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(context, data, "txn_id_copy_cta_clicked", MapsKt.mapOf(TuplesKt.to(6, "Copy")), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void xh7Miikf(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        PPSTxnChannel txnChannel = data != null ? data.getTxnChannel() : null;
        int i10 = txnChannel == null ? -1 : MY3jR.eszJ2B0a[txnChannel.ordinal()];
        String str = PostPaymentConstants.SF_CACHE_KEY_IS_P2P;
        if (i10 != 1 && i10 == 2) {
            str = PostPaymentConstants.SF_CACHE_KEY_IS_P2M;
        }
        wsnPLH(this, context, data, "3_dot_menu_SF", MapsKt.mapOf(TuplesKt.to(5, str)), null, 16, null);
    }

    public final void xtQACAHT(Context context, PostPaymentTransactionUIDataModel data, String soundNotPlayedReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(soundNotPlayedReason, "soundNotPlayedReason");
        q621agW(context, data, "pps_sound_not_played", MapsKt.mapOf(TuplesKt.to(6, soundNotPlayedReason)), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))));
    }

    public final void yFlnvGrD(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "txn_counter_clicked", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    public final void ygu2r(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "PPS_up_scroll_impression", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
        this.hasScrollUpEventLogged = true;
    }

    public final void ytuWpJ(Context context, PostPaymentTransactionUIDataModel data, String action, String playTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Pair pair = TuplesKt.to(5, playTime);
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        q621agW(context, data, action, MapsKt.mapOf(pair, TuplesKt.to(6, o5z56vt6.bYzRfh(data)), TuplesKt.to(7, o5z56vt6.r5PETn(data))), MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data))));
    }

    public final void ywA25jds(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "pps_sound_played", null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, O5Z56VT6.eszJ2B0a.pjLCAo(data))), 8, null);
    }

    public final void zY0gbzI(Context context, PostPaymentTransactionUIDataModel data, boolean isMinimalistic) {
        Intrinsics.checkNotNullParameter(context, "context");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(6, o5z56vt6.bYzRfh(data)), TuplesKt.to(7, o5z56vt6.cn2fu(context, data)));
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data)));
        if (isMinimalistic) {
            mapMutableMapOf.put("event_value", o5z56vt6.bJd1xA(data));
            mapMutableMapOf.put("event_value_2", o5z56vt6.rD35B(data));
        }
        Unit unit = Unit.INSTANCE;
        q621agW(context, data, "bottom_sheet_impression", mapMapOf, mapMutableMapOf);
    }

    public final void znIff(Context context, PostPaymentTransactionUIDataModel data, boolean isPositive) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsnPLH(this, context, data, "feedback_clicked", MapsKt.mapOf(TuplesKt.to(6, isPositive ? "GOOD" : "BAD")), null, 16, null);
    }

    public final void zqwV0(Context context, PostPaymentTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = getEventBuilder("Processing_screen_timer_impression").action("Processing_screen_timer_impression").screenName("mt_post_txn_screen_sdk").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(data != null ? data.getSource() : null));
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        analyticsEventBuilderVerticalId.category(o5z56vt6.cNOKsX(data)).label(1, o5z56vt6.tV9jQB5(data)).label(2, o5z56vt6.xAepMXB(data)).label(9, data != null ? data.getTxnId() : null).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, o5z56vt6.pjLCAo(data)).send(context);
    }
}
