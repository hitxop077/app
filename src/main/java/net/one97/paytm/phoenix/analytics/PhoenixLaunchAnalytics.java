package net.one97.paytm.phoenix.analytics;

import android.app.ActivityManager;
import android.app.Application;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.StatFs;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.util.AXWzg4r;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.SFConstants;
import p497q7.AfGFIA;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\t\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000 ð\u00012\u00020\u00012\u00020\u00012\u00020\u0002:\u0006ñ\u0001ò\u0001ó\u0001BO\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0019\"\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020\u001f*\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010\u0013J\u001b\u0010)\u001a\u00020\u001f*\u00020\u001d2\u0006\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020+H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u0003H\u0000¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0003¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0003H\u0007¢\u0006\u0004\b8\u00106J\u0017\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0003H\u0007¢\u0006\u0004\b:\u00106J\u0017\u0010<\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b<\u0010=J/\u0010B\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u0005H\u0007¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020\t¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u0005¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\bJ\u0010IJ\u0015\u0010K\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\bK\u0010IJ\u0013\u0010L\u001a\u00020\u001d*\u00020\u001dH\u0001¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u0003H\u0000¢\u0006\u0004\bO\u00103J\u0017\u0010P\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u0003H\u0000¢\u0006\u0004\bP\u00103J\u000f\u0010Q\u001a\u00020\u001fH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u001fH\u0016¢\u0006\u0004\bS\u0010RJ\u0017\u0010U\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020\u0003H\u0016¢\u0006\u0004\bU\u00103J\u0017\u0010V\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020\u0003H\u0016¢\u0006\u0004\bV\u00103J\u000f\u0010W\u001a\u00020\u001fH\u0016¢\u0006\u0004\bW\u0010RJ\u0017\u0010Y\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020\u0003H\u0016¢\u0006\u0004\bY\u00103J\u000f\u0010Z\u001a\u00020\u001fH\u0016¢\u0006\u0004\bZ\u0010RJ\u000f\u0010[\u001a\u00020\u001fH\u0016¢\u0006\u0004\b[\u0010RJ\u0017\u0010\\\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\\\u0010IJ\u000f\u0010]\u001a\u00020\u001fH\u0016¢\u0006\u0004\b]\u0010RJ\u0017\u0010_\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020\u0005H\u0016¢\u0006\u0004\b_\u0010IJ\u000f\u0010`\u001a\u00020\u001fH\u0016¢\u0006\u0004\b`\u0010RJ\u0017\u0010c\u001a\u00020\u001f2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u001f2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\be\u0010dJ\u0017\u0010f\u001a\u00020\u001f2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bf\u0010dJ\u0017\u0010g\u001a\u00020\u001f2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bg\u0010dJ\u000f\u0010h\u001a\u00020\u001fH\u0016¢\u0006\u0004\bh\u0010RJ\u0017\u0010i\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u0003H\u0000¢\u0006\u0004\bi\u00103J\u0015\u0010k\u001a\u00020\u001f2\u0006\u0010j\u001a\u00020\u0005¢\u0006\u0004\bk\u0010IJ\u001f\u0010n\u001a\u00020\u001f2\u0006\u0010l\u001a\u00020\u00052\b\b\u0002\u0010m\u001a\u00020\u0003¢\u0006\u0004\bn\u0010oJ\u0017\u0010r\u001a\u00020\u001f2\u0006\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u001f2\b\u0010t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bu\u00103R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010\u0013\"\u0004\by\u00103R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010IR&\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010w\u001a\u0005\b\u0080\u0001\u0010\u0013\"\u0005\b\u0081\u0001\u00103R'\u0010\b\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010w\u001a\u0005\b\u0083\u0001\u0010\u0013\"\u0005\b\u0084\u0001\u00103R)\u0010\n\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0005\b\u0089\u0001\u0010FR%\u0010\u000b\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010{\u001a\u0005\b\u008b\u0001\u0010}\"\u0005\b\u008c\u0001\u0010IR%\u0010\f\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010{\u001a\u0005\b\u008e\u0001\u0010}\"\u0005\b\u008f\u0001\u0010IR\u001f\u0010\u0093\u0001\u001a\u00020\u00038@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010\u0013R\u001f\u0010\u0096\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0091\u0001\u001a\u0005\b\u0095\u0001\u0010}R!\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0091\u0001\u001a\u0005\b\u0098\u0001\u0010\u0013R&\u0010\u009d\u0001\u001a\u00020\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010w\u001a\u0005\b\u009b\u0001\u0010\u0013\"\u0005\b\u009c\u0001\u00103R \u0010£\u0001\u001a\u00030\u009e\u00018\u0000X\u0080D¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R \u0010¦\u0001\u001a\u00030\u009e\u00018\u0000X\u0080D¢\u0006\u0010\n\u0006\b¤\u0001\u0010 \u0001\u001a\u0006\b¥\u0001\u0010¢\u0001R\u001e\u0010ª\u0001\u001a\u00020+8\u0000X\u0080D¢\u0006\u000f\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0005\b©\u0001\u00100R*\u0010¯\u0001\u001a\u00030\u009e\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010 \u0001\u001a\u0006\b¬\u0001\u0010¢\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R4\u0010´\u0001\u001a\u00030\u009e\u00012\b\u0010°\u0001\u001a\u00030\u009e\u00018\u0000@BX\u0080\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010 \u0001\u001a\u0006\b²\u0001\u0010¢\u0001\"\u0006\b³\u0001\u0010®\u0001R/\u0010¹\u0001\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u001c\n\u0005\bµ\u0001\u0010w\u0012\u0005\b¸\u0001\u0010R\u001a\u0005\b¶\u0001\u0010\u0013\"\u0005\b·\u0001\u00103R(\u0010½\u0001\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bº\u0001\u0010w\u001a\u0005\b»\u0001\u0010\u0013\"\u0005\b¼\u0001\u00103R(\u0010Á\u0001\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010w\u001a\u0005\b¿\u0001\u0010\u0013\"\u0005\bÀ\u0001\u00103R)\u0010;\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0005\bÆ\u0001\u0010=R)\u0010j\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÇ\u0001\u0010Ã\u0001\u001a\u0006\bÈ\u0001\u0010Å\u0001\"\u0005\bÉ\u0001\u0010=R)\u0010l\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010Ã\u0001\u001a\u0006\bË\u0001\u0010Å\u0001\"\u0005\bÌ\u0001\u0010=R&\u0010Ð\u0001\u001a\u00020\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÍ\u0001\u0010w\u001a\u0005\bÎ\u0001\u0010\u0013\"\u0005\bÏ\u0001\u00103R,\u0010Ø\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R*\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÙ\u0001\u0010Ã\u0001\u001a\u0006\bÚ\u0001\u0010Å\u0001\"\u0005\bÛ\u0001\u0010=R*\u0010à\u0001\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÝ\u0001\u0010Ã\u0001\u001a\u0006\bÞ\u0001\u0010Å\u0001\"\u0005\bß\u0001\u0010=R*\u0010ä\u0001\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010Ã\u0001\u001a\u0006\bâ\u0001\u0010Å\u0001\"\u0005\bã\u0001\u0010=R(\u0010è\u0001\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bå\u0001\u0010w\u001a\u0005\bæ\u0001\u0010\u0013\"\u0005\bç\u0001\u00103R(\u0010ì\u0001\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bé\u0001\u0010w\u001a\u0005\bê\u0001\u0010\u0013\"\u0005\bë\u0001\u00103R'\u0010t\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bí\u0001\u0010w\u001a\u0005\bî\u0001\u0010\u0013\"\u0005\bï\u0001\u00103¨\u0006ô\u0001"}, d2 = {"Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "", "Landroid/os/Parcelable;", "", "appId", "", "fromMiniappDeeplink", "deeplink", "loadUrl", "Lnet/one97/paytm/phoenix/util/ContainerType;", "containerType", "onDemandLoadEnabled", "deferredInflationEnabled", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/util/ContainerType;ZZ)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "rtsRj", "()Ljava/lang/String;", "settingValue", "valueKeyString", "baseString", "osx7Pl0E", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "inputs", "qLLw0g", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "data", "", "sgXstV", "(Lnet/one97/paytm/phoenix/analytics/W7Cnq5;)V", "rjljd6i", "containerSettingsString", "oZ7qYn", "(Ljava/lang/String;)Ljava/lang/String;", "q1ORKN", "oyaOvpOs", "didCrash", "zPJpxWz", "(Lnet/one97/paytm/phoenix/analytics/W7Cnq5;Z)V", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "sourceURL", "dhljW", "(Ljava/lang/String;)V", "newAppId", "m7KrVcu", "(Ljava/lang/String;)Z", "newDeeplink", "yiLiUsMh", "newUrl", "htsFy", "isAppTypeMerchant", "jNLC3lHE", "(Ljava/lang/Boolean;)V", "isFromBatch", "isCacheHit", "isFromMemory", "isFromLocalFile", "rrOpSI", "(ZZZZ)V", "newContainerType", "hOK23P5", "(Lnet/one97/paytm/phoenix/util/ContainerType;)V", "isFromMiniappDeeplink", "bzHsCEa", "(Z)V", "kOOHmYh", "gOqrBax", "dUI84", "(Lnet/one97/paytm/phoenix/analytics/W7Cnq5;)Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", TxnTagBottomSheetV3.EVENT_CATEGORY, "ydGaB1bU", "jAM6dcNA", "mTWLV", "()V", "yxejkub", "errorMessage", "uYRSwDm", "sVizei", "gA0EO", "url", "nyeBEo", "egsKh", "fk0tr", "myMyVU", "mK94T", "isSoftwareBack", "z3luKc", "wtGiK9b", "Lnet/one97/paytm/phoenix/analytics/RFQ3AA8;", "loadErrorData", "jdF33N", "(Lnet/one97/paytm/phoenix/analytics/RFQ3AA8;)V", "ceTXybVl", "f4bPf", "d3penA", "eImdmIyv", "aNB31q", "supportForDarkMode", "akPTh9t", "supportForWebMessageListener", "reasonString", "oqgjooY", "(ZLjava/lang/String;)V", "LFi/MY3jR;", "cameraAnalyticsModel", "eTQUrp", "(LFi/MY3jR;)V", "webViewPackageName", "pXVfQS", "njNibPNp", "Ljava/lang/String;", "getAppId$phoenix_release", "setAppId$phoenix_release", "vo5p9AUA", "Z", "getFromMiniappDeeplink$phoenix_release", "()Z", "setFromMiniappDeeplink$phoenix_release", "gmzPK", "getDeeplink$phoenix_release", "setDeeplink$phoenix_release", "zYD7SXW6", "getLoadUrl$phoenix_release", "setLoadUrl$phoenix_release", "xINpNt2d", "Lnet/one97/paytm/phoenix/util/ContainerType;", "getContainerType$phoenix_release", "()Lnet/one97/paytm/phoenix/util/ContainerType;", "setContainerType$phoenix_release", "fdmP9GD", "getOnDemandLoadEnabled$phoenix_release", "setOnDemandLoadEnabled$phoenix_release", "vskcqLTQ", "getDeferredInflationEnabled$phoenix_release", "setDeferredInflationEnabled$phoenix_release", "pz7TsV", "Lkotlin/Lazy;", "sMxPLer", "miniappDeeplinkLabel", "dNE3s", "n84TFkA9", "dapConfigValue", "i2VlO", "bsO5Vo", "deviceId", "zigsCJW", "getLastEventCategory$phoenix_release", "setLastEventCategory$phoenix_release", "lastEventCategory", "", "ca3iT", "J", "getDefaultTimeSpent$phoenix_release", "()J", "defaultTimeSpent", "bBHqyf", "getTimeSpentCap$phoenix_release", "timeSpentCap", "xnFvJEz", "I", "getRoundUpTo$phoenix_release", "roundUpTo", "cOkM2", "getTimeSpentFromPreviousEvent$phoenix_release", "setTimeSpentFromPreviousEvent$phoenix_release", "(J)V", "timeSpentFromPreviousEvent", "value", "sRtu3PUY", "getLastLaunchEventReceivedAt$phoenix_release", "fIz14cTt", "lastLaunchEventReceivedAt", "ytgMq", "getUtmSource$phoenix_release", "setUtmSource$phoenix_release", "getUtmSource$phoenix_release$annotations", SDKConstants.KEY_UTM_SOURCE_MANDATE, "lw3QOa", "getUtmCampaign$phoenix_release", "setUtmCampaign$phoenix_release", "utmCampaign", "qLTwSRg", "getUtmMedium$phoenix_release", "setUtmMedium$phoenix_release", "utmMedium", "kEFka3", "Ljava/lang/Boolean;", "isAppTypeMerchant$phoenix_release", "()Ljava/lang/Boolean;", "setAppTypeMerchant$phoenix_release", "nhkrxQ", "getSupportForDarkMode$phoenix_release", "setSupportForDarkMode$phoenix_release", "gzG2nSGx", "getSupportForWebMessageListener$phoenix_release", "setSupportForWebMessageListener$phoenix_release", "aunfN", "getWebMessageListenerDisableReasonString$phoenix_release", "setWebMessageListenerDisableReasonString$phoenix_release", "webMessageListenerDisableReasonString", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics$AppDataAPISource;", "lxTJQA", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics$AppDataAPISource;", "getAppDataAPISource$phoenix_release", "()Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics$AppDataAPISource;", "setAppDataAPISource$phoenix_release", "(Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics$AppDataAPISource;)V", "appDataAPISource", "c7YX1WU9", "getAppDataAPICacheHit$phoenix_release", "setAppDataAPICacheHit$phoenix_release", "appDataAPICacheHit", "unpHX", "getAppDataFromMemoryMap$phoenix_release", "setAppDataFromMemoryMap$phoenix_release", "appDataFromMemoryMap", "jac3rpKK", "getAppDataFromLocalFile$phoenix_release", "setAppDataFromLocalFile$phoenix_release", "appDataFromLocalFile", "egwiL", "getAppDataBatchAPICacheLabel$phoenix_release", "setAppDataBatchAPICacheLabel$phoenix_release", "appDataBatchAPICacheLabel", "hPPIn", "getAppDataUserAPICacheLabel$phoenix_release", "setAppDataUserAPICacheLabel$phoenix_release", "appDataUserAPICacheLabel", "tEbMphw", "getWebViewPackageName$phoenix_release", "setWebViewPackageName$phoenix_release", "CREATOR", "AppDataAPISource", "AppDataAPICacheType", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixLaunchAnalytics implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vzUOf = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String webMessageListenerDisableReasonString;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final long timeSpentCap;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Boolean appDataAPICacheHit;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public long timeSpentFromPreviousEvent;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final long defaultTimeSpent;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy dapConfigValue;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String appDataBatchAPICacheLabel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean onDemandLoadEnabled;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String deeplink;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public Boolean supportForWebMessageListener;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String appDataUserAPICacheLabel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy deviceId;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public Boolean appDataFromLocalFile;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Boolean isAppTypeMerchant;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String utmCampaign;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public AppDataAPISource appDataAPISource;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Boolean supportForDarkMode;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String appId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy miniappDeeplinkLabel;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String utmMedium;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public long lastLaunchEventReceivedAt;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String webViewPackageName;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Boolean appDataFromMemoryMap;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean fromMiniappDeeplink;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean deferredInflationEnabled;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ContainerType containerType;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final int roundUpTo;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String utmSource;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String loadUrl;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String lastEventCategory;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ W7Cnq5 $data;
        int label;
        final /* synthetic */ PhoenixLaunchAnalytics this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(W7Cnq5 w7Cnq5, PhoenixLaunchAnalytics phoenixLaunchAnalytics, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$data = w7Cnq5;
            this.this$0 = phoenixLaunchAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Application context = PhoenixManager.getContext();
                    Object systemService = context.getSystemService("activity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    Object systemService2 = context.getSystemService("storagestats");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
                    StorageStatsManager storageStatsManagerEszJ2B0a = AfGFIA.eszJ2B0a(systemService2);
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
                    Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                    StorageStats storageStatsQueryStatsForUid = storageStatsManagerEszJ2B0a.queryStatsForUid(applicationInfo.storageUuid, applicationInfo.uid);
                    Intrinsics.checkNotNullExpressionValue(storageStatsQueryStatsForUid, "queryStatsForUid(...)");
                    W7Cnq5 w7Cnq5 = this.$data;
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    w7Cnq5.rtsRj(String.valueOf(memoryInfo.availMem));
                    w7Cnq5.oyaOvpOs(String.valueOf(storageStatsQueryStatsForUid.getAppBytes()));
                    w7Cnq5.n84TFkA9(String.valueOf(storageStatsQueryStatsForUid.getCacheBytes()));
                    w7Cnq5.bsO5Vo(String.valueOf(storageStatsQueryStatsForUid.getDataBytes()));
                    float f10 = 100;
                    w7Cnq5.sMxPLer(String.valueOf((memoryInfo.availMem / memoryInfo.totalMem) * f10));
                    w7Cnq5.c1pvtY(String.valueOf((statFs.getAvailableBytes() / statFs.getTotalBytes()) * f10));
                } catch (Throwable th2) {
                    YcaGN.eszJ2B0a.aXYSYCVY("phoenix pulse", "storage stats exception: " + th2.getMessage());
                }
            }
            boolean zZDWsfFRp = AXWzg4r.eszJ2B0a.zDWsfFRp();
            PhoenixLaunchAnalytics phoenixLaunchAnalytics = this.this$0;
            String strD3penA = this.$data.d3penA();
            if (strD3penA == null) {
                strD3penA = "";
            }
            this.$data.jAM6dcNA(phoenixLaunchAnalytics.osx7Pl0E(zZDWsfFRp, "phoenix_clear_cache_disable", strD3penA));
            this.this$0.sgXstV(this.$data);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics$AppDataAPICacheType;", "Landroid/os/Parcelable;", "", "cacheTypeLabel", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCacheTypeLabel", "()Ljava/lang/String;", "MEMORY", "LOCAL", "NETWORK", "MISSED", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AppDataAPICacheType implements Parcelable {
        MEMORY("Memory"),
        LOCAL("Local"),
        NETWORK("Network"),
        MISSED("Missed");

        private final String cacheTypeLabel;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final Parcelable.Creator<AppDataAPICacheType> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public final AppDataAPICacheType[] newArray(int i10) {
                return new AppDataAPICacheType[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final AppDataAPICacheType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return AppDataAPICacheType.valueOf(parcel.readString());
            }
        }

        AppDataAPICacheType(String str) {
            this.cacheTypeLabel = str;
        }

        public static EnumEntries<AppDataAPICacheType> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String getCacheTypeLabel() {
            return this.cacheTypeLabel;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics$AppDataAPISource;", "Landroid/os/Parcelable;", "", "cacheLabelPrefix", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCacheLabelPrefix", "()Ljava/lang/String;", "BATCH", "USER_INFO", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AppDataAPISource implements Parcelable {
        BATCH("BatchCache"),
        USER_INFO("UserCache");

        private final String cacheLabelPrefix;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final Parcelable.Creator<AppDataAPISource> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public final AppDataAPISource[] newArray(int i10) {
                return new AppDataAPISource[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final AppDataAPISource createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return AppDataAPISource.valueOf(parcel.readString());
            }
        }

        AppDataAPISource(String str) {
            this.cacheLabelPrefix = str;
        }

        public static EnumEntries<AppDataAPISource> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String getCacheLabelPrefix() {
            return this.cacheLabelPrefix;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public PhoenixLaunchAnalytics[] newArray(int i10) {
            return new PhoenixLaunchAnalytics[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PhoenixLaunchAnalytics createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhoenixLaunchAnalytics(parcel);
        }

        public Companion() {
        }
    }

    public PhoenixLaunchAnalytics(String str, boolean z10, String str2, String str3, ContainerType containerType, boolean z11, boolean z12) {
        this.appId = str;
        this.fromMiniappDeeplink = z10;
        this.deeplink = str2;
        this.loadUrl = str3;
        this.containerType = containerType;
        this.onDemandLoadEnabled = z11;
        this.deferredInflationEnabled = z12;
        this.miniappDeeplinkLabel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.analytics.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixLaunchAnalytics.c1pvtY(this.njNibPNp);
            }
        });
        this.dapConfigValue = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.analytics.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PhoenixLaunchAnalytics.uTIfLNK0());
            }
        });
        this.deviceId = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.analytics.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixLaunchAnalytics.rJCQt16();
            }
        });
        this.lastEventCategory = "";
        this.defaultTimeSpent = -1L;
        this.timeSpentCap = 600000L;
        this.roundUpTo = 50;
        this.timeSpentFromPreviousEvent = -1L;
        this.lastLaunchEventReceivedAt = -1L;
        this.supportForDarkMode = Boolean.FALSE;
        this.webMessageListenerDisableReasonString = "";
        YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "PhoenixLaunchAnalytics object init with");
        String str4 = this.deeplink;
        if (str4 != null) {
            dhljW(str4);
            return;
        }
        String str5 = this.loadUrl;
        if (str5 != null) {
            dhljW(str5);
        }
    }

    public static final String c1pvtY(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        return phoenixLaunchAnalytics.fromMiniappDeeplink ? "MiniappDeeplink" : "NotMiniappDeeplink";
    }

    public static final String rJCQt16() {
        return JQAVH.eszJ2B0a.zDWsfFRp();
    }

    public static final boolean uTIfLNK0() {
        return AXWzg4r.eszJ2B0a.eszJ2B0a();
    }

    public final void aNB31q(String eventCategory) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        W7Cnq5 w7Cnq5 = new W7Cnq5(eventCategory, GU39Hcg.eLbhX59K() + " - " + eventCategory, this.containerType);
        dUI84(w7Cnq5);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(w7Cnq5, this, null), 3, null);
    }

    public final void akPTh9t(boolean supportForDarkMode) {
        this.supportForDarkMode = Boolean.valueOf(supportForDarkMode);
    }

    public final String bsO5Vo() {
        return (String) this.deviceId.getValue();
    }

    public final void bzHsCEa(boolean isFromMiniappDeeplink) {
        this.fromMiniappDeeplink = isFromMiniappDeeplink;
    }

    public void ceTXybVl(RFQ3AA8 loadErrorData) {
        Intrinsics.checkNotNullParameter(loadErrorData, "loadErrorData");
        jAM6dcNA("Error Screen");
        W7Cnq5 w7Cnq5Rjljd6i = new W7Cnq5("Error Screen", GU39Hcg.eLbhX59K() + " - Error BS", this.containerType).rjljd6i(loadErrorData.eLbhX59K());
        Integer numIvfTYNl = loadErrorData.ivfTYNl();
        if (numIvfTYNl != null) {
            w7Cnq5Rjljd6i.zPJpxWz(String.valueOf(numIvfTYNl.intValue()));
        }
        String strOsx7Pl0E = loadErrorData.osx7Pl0E();
        if (strOsx7Pl0E != null) {
            w7Cnq5Rjljd6i.qLLw0g(strOsx7Pl0E);
        }
        dUI84(w7Cnq5Rjljd6i);
        String strZDWsfFRp = loadErrorData.zDWsfFRp();
        if (strZDWsfFRp != null) {
            w7Cnq5Rjljd6i.osx7Pl0E(strZDWsfFRp);
        }
        sgXstV(w7Cnq5Rjljd6i);
    }

    public void d3penA(RFQ3AA8 loadErrorData) {
        Intrinsics.checkNotNullParameter(loadErrorData, "loadErrorData");
        jAM6dcNA("Error Screen");
        W7Cnq5 w7Cnq5Rjljd6i = new W7Cnq5("Error Screen", GU39Hcg.eLbhX59K() + " - Error BS", this.containerType).rjljd6i(loadErrorData.eLbhX59K());
        Integer numIvfTYNl = loadErrorData.ivfTYNl();
        if (numIvfTYNl != null) {
            w7Cnq5Rjljd6i.zPJpxWz(String.valueOf(numIvfTYNl.intValue()));
        }
        String strOsx7Pl0E = loadErrorData.osx7Pl0E();
        if (strOsx7Pl0E != null) {
            w7Cnq5Rjljd6i.qLLw0g(strOsx7Pl0E);
        }
        dUI84(w7Cnq5Rjljd6i);
        String strZDWsfFRp = loadErrorData.zDWsfFRp();
        if (strZDWsfFRp != null) {
            w7Cnq5Rjljd6i.osx7Pl0E(strZDWsfFRp);
        }
        w7Cnq5Rjljd6i.dUI84("Error BS - NO");
        sgXstV(w7Cnq5Rjljd6i);
    }

    public final W7Cnq5 dUI84(W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        String strValueOf = String.valueOf(n84TFkA9());
        if (strValueOf != null && !StringsKt.isBlank(strValueOf)) {
            w7Cnq5.mK94T(String.valueOf(n84TFkA9()));
        }
        String strValueOf2 = String.valueOf(this.lastLaunchEventReceivedAt);
        String strBsO5Vo = bsO5Vo();
        if (strBsO5Vo != null) {
            strValueOf2 = ((Object) strValueOf2) + "_" + strBsO5Vo;
        }
        w7Cnq5.rJCQt16(strValueOf2);
        String str = this.appId;
        if (str != null) {
            w7Cnq5.eLbhX59K(str);
        }
        String str2 = this.appDataBatchAPICacheLabel;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            String str3 = this.appDataBatchAPICacheLabel;
            Intrinsics.checkNotNull(str3);
            w7Cnq5.osx7Pl0E(str3);
        }
        String str4 = this.appDataUserAPICacheLabel;
        if (str4 != null && !StringsKt.isBlank(str4)) {
            String str5 = this.appDataUserAPICacheLabel;
            Intrinsics.checkNotNull(str5);
            w7Cnq5.dUI84(str5);
        }
        w7Cnq5.oZ7qYn(sMxPLer());
        String str6 = this.deeplink;
        if (str6 != null) {
            w7Cnq5.q1ORKN(str6);
        }
        String str7 = this.loadUrl;
        if (str7 != null) {
            w7Cnq5.uTIfLNK0(str7);
        }
        long j10 = this.timeSpentFromPreviousEvent;
        if (j10 != this.defaultTimeSpent) {
            long j11 = this.timeSpentCap;
            if (j10 > j11) {
                w7Cnq5.ivfTYNl(String.valueOf(j11));
            } else {
                w7Cnq5.ivfTYNl(String.valueOf(Math.round(j10 / ((double) this.roundUpTo)) * ((long) this.roundUpTo)));
            }
        }
        w7Cnq5.eImdmIyv(rtsRj());
        w7Cnq5.jAM6dcNA(oyaOvpOs());
        String str8 = this.utmSource;
        if (str8 != null) {
            w7Cnq5.jdF33N(str8);
        }
        String str9 = this.utmCampaign;
        if (str9 != null) {
            w7Cnq5.nyeBEo(str9);
        }
        String str10 = this.utmMedium;
        if (str10 != null) {
            w7Cnq5.wtGiK9b(str10);
        }
        return w7Cnq5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void dhljW(String sourceURL) {
        Uri uri;
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(sourceURL, "sourceURL");
        String queryParameter3 = null;
        try {
            uri = !StringsKt.isBlank(sourceURL) ? Uri.parse(sourceURL) : null;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.oZ7qYn("phoenix pulse", "parseUtmParams: sourceURL toUri failed", e10);
        }
        if (uri != null) {
            try {
                queryParameter = uri.getQueryParameter("utm_source");
            } catch (Exception e11) {
                YcaGN.eszJ2B0a.oZ7qYn("phoenix pulse", "parseUtmParams: utm_source failed", e11);
            }
        } else {
            queryParameter = null;
        }
        if (queryParameter != null) {
            this.utmSource = queryParameter;
        }
        if (uri != null) {
            try {
                queryParameter2 = uri.getQueryParameter("utm_campaign");
            } catch (Exception e12) {
                YcaGN.eszJ2B0a.oZ7qYn("phoenix pulse", "parseUtmParams: utm_campaign failed", e12);
            }
        } else {
            queryParameter2 = null;
        }
        if (queryParameter2 != null) {
            this.utmCampaign = queryParameter2;
        }
        if (uri != null) {
            try {
                queryParameter3 = uri.getQueryParameter("utm_medium");
            } catch (Exception e13) {
                YcaGN.eszJ2B0a.oZ7qYn("phoenix pulse", "parseUtmParams: utm_medium failed", e13);
                return;
            }
        }
        if (queryParameter3 != null) {
            this.utmMedium = queryParameter3;
        }
    }

    public void eImdmIyv() {
        jAM6dcNA("Activity Restarted");
        ydGaB1bU("Activity Restarted");
    }

    public void eTQUrp(Fi.MY3jR cameraAnalyticsModel) {
        Intrinsics.checkNotNullParameter(cameraAnalyticsModel, "cameraAnalyticsModel");
        jAM6dcNA("Image Capture");
        W7Cnq5 w7Cnq5 = new W7Cnq5("Image Capture", GU39Hcg.eLbhX59K() + " - Image Capture", this.containerType);
        dUI84(w7Cnq5).osx7Pl0E(cameraAnalyticsModel.eszJ2B0a().getSource());
        sgXstV(w7Cnq5);
    }

    public void egsKh() {
        jAM6dcNA("On Page Started");
        W7Cnq5 w7Cnq5 = new W7Cnq5("On Page Started", GU39Hcg.eLbhX59K() + " - On Page Started", this.containerType);
        dUI84(w7Cnq5);
        rjljd6i(w7Cnq5);
        sgXstV(w7Cnq5);
    }

    public void f4bPf(RFQ3AA8 loadErrorData) {
        Intrinsics.checkNotNullParameter(loadErrorData, "loadErrorData");
        jAM6dcNA("Error Screen");
        W7Cnq5 w7Cnq5Rjljd6i = new W7Cnq5("Error Screen", GU39Hcg.eLbhX59K() + " - Error BS", this.containerType).rjljd6i(loadErrorData.eLbhX59K());
        Integer numIvfTYNl = loadErrorData.ivfTYNl();
        if (numIvfTYNl != null) {
            w7Cnq5Rjljd6i.zPJpxWz(String.valueOf(numIvfTYNl.intValue()));
        }
        String strOsx7Pl0E = loadErrorData.osx7Pl0E();
        if (strOsx7Pl0E != null) {
            w7Cnq5Rjljd6i.qLLw0g(strOsx7Pl0E);
        }
        dUI84(w7Cnq5Rjljd6i);
        String strZDWsfFRp = loadErrorData.zDWsfFRp();
        if (strZDWsfFRp != null) {
            w7Cnq5Rjljd6i.osx7Pl0E(strZDWsfFRp);
        }
        w7Cnq5Rjljd6i.dUI84("Error BS - YES");
        sgXstV(w7Cnq5Rjljd6i);
    }

    public final void fIz14cTt(long j10) {
        YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "lastLaunchEventFiredAt updated. current lastLaunchEventFiredAt " + this.lastLaunchEventReceivedAt + " , new time " + j10 + " ");
        this.lastLaunchEventReceivedAt = j10;
    }

    public void fk0tr() {
        jAM6dcNA("On Page Finished");
        W7Cnq5 w7Cnq5ZPJpxWz = new W7Cnq5("On Page Finished", GU39Hcg.eLbhX59K() + " - On Page Finished", this.containerType).zPJpxWz(PhoenixCommonUtils.eszJ2B0a.sVizei());
        dUI84(w7Cnq5ZPJpxWz);
        rjljd6i(w7Cnq5ZPJpxWz);
        sgXstV(w7Cnq5ZPJpxWz);
    }

    public void gA0EO() {
        jAM6dcNA("App Opened");
        aNB31q("App Opened");
    }

    public final void gOqrBax(boolean deferredInflationEnabled) {
        this.deferredInflationEnabled = deferredInflationEnabled;
    }

    public final void hOK23P5(ContainerType newContainerType) {
        Intrinsics.checkNotNullParameter(newContainerType, "newContainerType");
        if (this.containerType == null) {
            this.containerType = newContainerType;
        }
    }

    public final boolean htsFy(String newUrl) {
        Intrinsics.checkNotNullParameter(newUrl, "newUrl");
        String str = this.loadUrl;
        if ((str != null && !StringsKt.isBlank(str)) || StringsKt.isBlank(newUrl)) {
            YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "url updated failed. current url " + this.loadUrl + " ,  newUrl " + newUrl);
            return false;
        }
        this.loadUrl = newUrl;
        YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "url updated to " + newUrl);
        String str2 = this.loadUrl;
        Intrinsics.checkNotNull(str2);
        dhljW(str2);
        return true;
    }

    public final void jAM6dcNA(String eventCategory) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        this.lastEventCategory = eventCategory;
        long time = Calendar.getInstance().getTime().getTime();
        long j10 = this.lastLaunchEventReceivedAt;
        this.timeSpentFromPreviousEvent = j10 == -1 ? this.defaultTimeSpent : time - j10;
        fIz14cTt(time);
        YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", eventCategory + " | " + this.lastLaunchEventReceivedAt + "  | " + this.timeSpentFromPreviousEvent);
    }

    public final void jNLC3lHE(Boolean isAppTypeMerchant) {
        this.isAppTypeMerchant = isAppTypeMerchant;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void jdF33N(RFQ3AA8 loadErrorData) {
        String str;
        String host;
        Integer numIvfTYNl;
        String strOsx7Pl0E;
        Intrinsics.checkNotNullParameter(loadErrorData, "loadErrorData");
        jAM6dcNA("Error Screen");
        W7Cnq5 w7Cnq5Rjljd6i = new W7Cnq5("Error Screen", GU39Hcg.eLbhX59K() + " - Error Screen", this.containerType).rjljd6i(loadErrorData.eLbhX59K());
        String strELbhX59K = loadErrorData.eLbhX59K();
        switch (strELbhX59K.hashCode()) {
            case -1916442173:
                if (strELbhX59K.equals("Domain inside the app not whitelisted") && (str = this.loadUrl) != null && str != null && str.length() != 0) {
                    try {
                        String str2 = this.loadUrl;
                        Uri uri = str2 != null ? Uri.parse(str2) : null;
                        if (uri != null && (host = uri.getHost()) != null) {
                            w7Cnq5Rjljd6i.zPJpxWz(host);
                        }
                    } catch (Exception e10) {
                        YcaGN.eszJ2B0a.oZ7qYn("PhoenixLaunchAnalytics", "addPulseDataForLoadError: uri host failed", e10);
                    }
                }
                break;
            case -1281988139:
                if (strELbhX59K.equals("Ssl_Error")) {
                    numIvfTYNl = loadErrorData.ivfTYNl();
                    if (numIvfTYNl != null) {
                        w7Cnq5Rjljd6i.zPJpxWz(String.valueOf(numIvfTYNl.intValue()));
                    }
                    strOsx7Pl0E = loadErrorData.osx7Pl0E();
                    if (strOsx7Pl0E != null) {
                        w7Cnq5Rjljd6i.qLLw0g(strOsx7Pl0E);
                    }
                }
                break;
            case -298054958:
                if (strELbhX59K.equals("Url Loading Failed")) {
                    numIvfTYNl = loadErrorData.ivfTYNl();
                    if (numIvfTYNl != null) {
                        w7Cnq5Rjljd6i.zPJpxWz(String.valueOf(numIvfTYNl.intValue()));
                    }
                    strOsx7Pl0E = loadErrorData.osx7Pl0E();
                    if (strOsx7Pl0E != null) {
                        w7Cnq5Rjljd6i.qLLw0g(strOsx7Pl0E);
                    }
                }
                break;
            case 101653454:
                if (strELbhX59K.equals("GetAppDetails API Failed/Server Error")) {
                    w7Cnq5Rjljd6i.rjljd6i("GetAppDetails API Failed");
                    String strEszJ2B0a = loadErrorData.eszJ2B0a();
                    if (strEszJ2B0a != null) {
                        w7Cnq5Rjljd6i.zPJpxWz(strEszJ2B0a);
                    }
                    String strAXYSYCVY = loadErrorData.aXYSYCVY();
                    if (strAXYSYCVY != null) {
                        w7Cnq5Rjljd6i.qLLw0g(strAXYSYCVY);
                    }
                }
                break;
        }
        dUI84(w7Cnq5Rjljd6i);
        if (loadErrorData.dUI84()) {
            w7Cnq5Rjljd6i.rtsRj("ErrorSkippedTrue");
        }
        sgXstV(w7Cnq5Rjljd6i);
    }

    public final void kOOHmYh(boolean onDemandLoadEnabled) {
        this.onDemandLoadEnabled = onDemandLoadEnabled;
    }

    public final boolean m7KrVcu(String newAppId) {
        Intrinsics.checkNotNullParameter(newAppId, "newAppId");
        String str = this.appId;
        if ((str == null || StringsKt.isBlank(str)) && !StringsKt.isBlank(newAppId)) {
            this.appId = newAppId;
            YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "aid updated to " + newAppId);
            return true;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "aid updated failed. current aid " + this.appId + " ,  newAid " + newAppId);
        return false;
    }

    public void mK94T() {
        jAM6dcNA("Dismiss Loader");
        ydGaB1bU("Dismiss Loader");
    }

    public void mTWLV() {
        jAM6dcNA("Deeplink Recognised");
        ydGaB1bU("Deeplink Recognised");
    }

    public void myMyVU(boolean didCrash) {
        jAM6dcNA("On Render Process Gone");
        W7Cnq5 w7Cnq5 = new W7Cnq5("On Render Process Gone", GU39Hcg.eLbhX59K() + " - On Render Process Gone", this.containerType);
        dUI84(w7Cnq5);
        zPJpxWz(w7Cnq5, didCrash);
        sgXstV(w7Cnq5);
    }

    public final boolean n84TFkA9() {
        return ((Boolean) this.dapConfigValue.getValue()).booleanValue();
    }

    public void nyeBEo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        jAM6dcNA("Load Url");
        W7Cnq5 w7Cnq5 = new W7Cnq5("Load Url", GU39Hcg.eLbhX59K() + " - Load Url", this.containerType);
        dUI84(w7Cnq5);
        rjljd6i(w7Cnq5);
        sgXstV(w7Cnq5);
    }

    public final String oZ7qYn(String containerSettingsString) {
        if (StringsKt.isBlank(containerSettingsString)) {
            return containerSettingsString;
        }
        return qLLw0g(containerSettingsString, "dnsh5 - " + Xi.AAnYcst.eszJ2B0a.zDWsfFRp());
    }

    public final void oqgjooY(boolean supportForWebMessageListener, String reasonString) {
        Intrinsics.checkNotNullParameter(reasonString, "reasonString");
        this.supportForWebMessageListener = Boolean.valueOf(supportForWebMessageListener);
        this.webMessageListenerDisableReasonString = reasonString;
    }

    public final String osx7Pl0E(boolean settingValue, String valueKeyString, String baseString) {
        String str;
        if (StringsKt.isBlank(baseString)) {
            str = valueKeyString + SFMiYa.EQUAL_TO;
        } else {
            str = baseString + "|" + valueKeyString + SFMiYa.EQUAL_TO;
        }
        return str + (settingValue ? SFMiYa.TOGGLE_ON : SFMiYa.TOGGLE_OFF);
    }

    public final String oyaOvpOs() {
        return osx7Pl0E(Xi.AAnYcst.eszJ2B0a.rjljd6i(), "wvpCrash", "");
    }

    public final void pXVfQS(String webViewPackageName) {
        this.webViewPackageName = webViewPackageName;
    }

    public final String q1ORKN(String containerSettingsString) {
        Boolean bool = this.supportForWebMessageListener;
        if (bool == null) {
            return containerSettingsString;
        }
        String strQLLw0g = qLLw0g(containerSettingsString, Intrinsics.areEqual(bool, Boolean.TRUE) ? "PhoenixListenerBridge" : "PhoenixNativeBridge");
        return !StringsKt.isBlank(this.webMessageListenerDisableReasonString) ? qLLw0g(strQLLw0g, this.webMessageListenerDisableReasonString) : strQLLw0g;
    }

    public final String qLLw0g(String baseString, String... inputs) {
        StringBuilder sb2 = new StringBuilder(baseString);
        for (String str : inputs) {
            sb2.append("|" + str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void rjljd6i(W7Cnq5 w7Cnq5) {
        w7Cnq5.eImdmIyv(oZ7qYn(String.valueOf(w7Cnq5.f4bPf())));
    }

    public final void rrOpSI(boolean isFromBatch, boolean isCacheHit, boolean isFromMemory, boolean isFromLocalFile) {
        this.appDataAPISource = isFromBatch ? AppDataAPISource.BATCH : AppDataAPISource.USER_INFO;
        this.appDataAPICacheHit = Boolean.valueOf(isCacheHit);
        this.appDataFromMemoryMap = Boolean.valueOf(isFromMemory);
        Boolean boolValueOf = Boolean.valueOf(isFromLocalFile);
        this.appDataFromLocalFile = boolValueOf;
        AppDataAPISource appDataAPISource = this.appDataAPISource;
        AppDataAPISource appDataAPISource2 = AppDataAPISource.USER_INFO;
        if (appDataAPISource == appDataAPISource2) {
            Boolean bool = this.appDataFromMemoryMap;
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                this.appDataUserAPICacheLabel = appDataAPISource2.getCacheLabelPrefix() + AppDataAPICacheType.MEMORY.getCacheTypeLabel();
                return;
            }
            Boolean bool2 = this.appDataAPICacheHit;
            Intrinsics.checkNotNull(bool2);
            if (bool2.booleanValue()) {
                this.appDataUserAPICacheLabel = appDataAPISource2.getCacheLabelPrefix() + AppDataAPICacheType.NETWORK.getCacheTypeLabel();
                return;
            }
            Boolean bool3 = this.appDataAPICacheHit;
            Intrinsics.checkNotNull(bool3);
            if (bool3.booleanValue()) {
                return;
            }
            this.appDataUserAPICacheLabel = appDataAPISource2.getCacheLabelPrefix() + AppDataAPICacheType.MISSED.getCacheTypeLabel();
            return;
        }
        AppDataAPISource appDataAPISource3 = AppDataAPISource.BATCH;
        if (appDataAPISource == appDataAPISource3) {
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.appDataBatchAPICacheLabel = appDataAPISource3.getCacheLabelPrefix() + AppDataAPICacheType.LOCAL.getCacheTypeLabel();
                return;
            }
            Boolean bool4 = this.appDataAPICacheHit;
            Intrinsics.checkNotNull(bool4);
            if (bool4.booleanValue()) {
                this.appDataBatchAPICacheLabel = appDataAPISource3.getCacheLabelPrefix() + AppDataAPICacheType.NETWORK.getCacheTypeLabel();
                return;
            }
            Boolean bool5 = this.appDataAPICacheHit;
            Intrinsics.checkNotNull(bool5);
            if (bool5.booleanValue()) {
                return;
            }
            this.appDataBatchAPICacheLabel = appDataAPISource3.getCacheLabelPrefix() + AppDataAPICacheType.MISSED.getCacheTypeLabel();
        }
    }

    public final String rtsRj() {
        String strEszJ2B0a = net.one97.paytm.phoenix.util.LNd998w.eszJ2B0a(this.containerType);
        ContainerType containerType = this.containerType;
        if (containerType != null && Si.MY3jR.zPJpxWz(containerType)) {
            strEszJ2B0a = osx7Pl0E(this.deferredInflationEnabled, "deferredInflation", osx7Pl0E(this.onDemandLoadEnabled, "onDemand", strEszJ2B0a));
        }
        Context contextWithTracking = PhoenixManager.getContextWithTracking();
        if (contextWithTracking != null) {
            strEszJ2B0a = qLLw0g(strEszJ2B0a, PhoenixCommonUtils.eszJ2B0a.ydGaB1bU(contextWithTracking));
        }
        String strQ1ORKN = q1ORKN(qLLw0g(strEszJ2B0a, Intrinsics.areEqual(this.supportForDarkMode, Boolean.TRUE) ? SFConstants.UI_TYPE_DARK : "light"));
        String str = this.webViewPackageName;
        if (str == null) {
            str = "";
        }
        return qLLw0g(strQ1ORKN, str);
    }

    public final String sMxPLer() {
        return (String) this.miniappDeeplinkLabel.getValue();
    }

    public void sVizei(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        jAM6dcNA("WebView Unavailable");
        W7Cnq5 w7Cnq5Rjljd6i = new W7Cnq5("WebView Unavailable", GU39Hcg.eLbhX59K() + " - WebView Unavailable", this.containerType).rjljd6i(errorMessage);
        dUI84(w7Cnq5Rjljd6i);
        sgXstV(w7Cnq5Rjljd6i);
    }

    public final void sgXstV(W7Cnq5 data) {
        if (Intrinsics.areEqual(data.egsKh(), "about:blank")) {
            YcaGN.eszJ2B0a.eszJ2B0a("CA-212037", "about:blank url detected at event_label9");
        }
        JQAVH jqavh = JQAVH.eszJ2B0a;
        Boolean bool = this.isAppTypeMerchant;
        jqavh.oZ7qYn(bool != null ? bool.booleanValue() : false, data);
    }

    public void uYRSwDm(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        jAM6dcNA("Deeplink Injection Failed");
        W7Cnq5 w7Cnq5Rjljd6i = new W7Cnq5("Deeplink Injection Failed", GU39Hcg.eLbhX59K() + " - Deeplink Injection Failed", this.containerType).rjljd6i(errorMessage);
        dUI84(w7Cnq5Rjljd6i);
        sgXstV(w7Cnq5Rjljd6i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.appId);
        parcel.writeByte(this.fromMiniappDeeplink ? (byte) 1 : (byte) 0);
        parcel.writeString(this.deeplink);
        parcel.writeString(this.loadUrl);
        parcel.writeValue(this.containerType);
        parcel.writeByte(this.onDemandLoadEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.deferredInflationEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.lastEventCategory);
        parcel.writeLong(this.timeSpentFromPreviousEvent);
        parcel.writeLong(this.lastLaunchEventReceivedAt);
        parcel.writeString(this.utmSource);
        parcel.writeString(this.utmCampaign);
        parcel.writeString(this.utmMedium);
        parcel.writeValue(this.appDataAPISource);
        parcel.writeValue(this.appDataAPICacheHit);
        parcel.writeValue(this.appDataFromMemoryMap);
        parcel.writeValue(this.appDataFromLocalFile);
        parcel.writeString(this.appDataBatchAPICacheLabel);
        parcel.writeString(this.appDataUserAPICacheLabel);
        parcel.writeValue(this.supportForDarkMode);
        parcel.writeValue(this.supportForWebMessageListener);
        parcel.writeString(this.webViewPackageName);
    }

    public void wtGiK9b() {
        jAM6dcNA("On Page Exit");
        aNB31q("On Page Exit");
    }

    public final void ydGaB1bU(String eventCategory) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        W7Cnq5 w7Cnq5 = new W7Cnq5(eventCategory, GU39Hcg.eLbhX59K() + " - " + eventCategory, this.containerType);
        dUI84(w7Cnq5);
        sgXstV(w7Cnq5);
    }

    public final boolean yiLiUsMh(String newDeeplink) {
        Intrinsics.checkNotNullParameter(newDeeplink, "newDeeplink");
        String str = this.deeplink;
        if ((str != null && !StringsKt.isBlank(str)) || StringsKt.isBlank(newDeeplink)) {
            YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "deeplink updated failed. current deeplink " + this.deeplink + " ,  new deeplink " + newDeeplink);
            return false;
        }
        this.deeplink = newDeeplink;
        YcaGN.eszJ2B0a.eszJ2B0a("phoenix pulse", "deeplink updated to " + newDeeplink);
        String str2 = this.deeplink;
        Intrinsics.checkNotNull(str2);
        dhljW(str2);
        return true;
    }

    public void yxejkub() {
        jAM6dcNA("Deeplink Injection Successful");
        ydGaB1bU("Deeplink Injection Successful");
    }

    public void z3luKc(boolean isSoftwareBack) {
        jAM6dcNA("On Page Finish Skipped");
        W7Cnq5 w7Cnq5ZPJpxWz = new W7Cnq5("On Page Finish Skipped", GU39Hcg.eLbhX59K() + " - On Page Finish Skipped", this.containerType).zPJpxWz(isSoftwareBack ? "Software Back" : "Hardware Back");
        dUI84(w7Cnq5ZPJpxWz);
        sgXstV(w7Cnq5ZPJpxWz);
    }

    public final void zPJpxWz(W7Cnq5 w7Cnq5, boolean z10) {
        w7Cnq5.eImdmIyv(osx7Pl0E(z10, "renderProcessDidCrash", String.valueOf(w7Cnq5.f4bPf())));
    }

    public /* synthetic */ PhoenixLaunchAnalytics(String str, boolean z10, String str2, String str3, ContainerType containerType, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : containerType, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? false : z12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PhoenixLaunchAnalytics(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        boolean z10 = true;
        if (parcel.readByte() == 0) {
            z10 = false;
        }
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Object value = parcel.readValue(ContainerType.class.getClassLoader());
        this(string, z10, string2, string3, value instanceof ContainerType ? (ContainerType) value : null, parcel.readByte() != 0, parcel.readByte() != 0 ? z10 : false);
        String string4 = parcel.readString();
        this.lastEventCategory = string4 == null ? "" : string4;
        this.timeSpentFromPreviousEvent = parcel.readLong();
        fIz14cTt(parcel.readLong());
        this.utmSource = parcel.readString();
        this.utmCampaign = parcel.readString();
        this.utmMedium = parcel.readString();
        Object value2 = parcel.readValue(AppDataAPISource.class.getClassLoader());
        this.appDataAPISource = value2 instanceof AppDataAPISource ? (AppDataAPISource) value2 : null;
        Class cls = Boolean.TYPE;
        Object value3 = parcel.readValue(cls.getClassLoader());
        this.appDataAPICacheHit = value3 instanceof Boolean ? (Boolean) value3 : null;
        Object value4 = parcel.readValue(cls.getClassLoader());
        this.appDataFromMemoryMap = value4 instanceof Boolean ? (Boolean) value4 : null;
        Object value5 = parcel.readValue(cls.getClassLoader());
        this.appDataFromLocalFile = value5 instanceof Boolean ? (Boolean) value5 : null;
        this.appDataBatchAPICacheLabel = parcel.readString();
        this.appDataUserAPICacheLabel = parcel.readString();
        Object value6 = parcel.readValue(cls.getClassLoader());
        this.supportForDarkMode = value6 instanceof Boolean ? (Boolean) value6 : null;
        Object value7 = parcel.readValue(cls.getClassLoader());
        this.supportForWebMessageListener = value7 instanceof Boolean ? (Boolean) value7 : null;
        this.webViewPackageName = parcel.readString();
    }
}
