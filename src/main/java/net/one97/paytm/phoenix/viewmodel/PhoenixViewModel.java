package net.one97.paytm.phoenix.viewmodel;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VaiTyLF;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.S104V;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixBridgeAnalyticsData;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.data.PhoenixUiConfig;
import net.one97.paytm.phoenix.provider.AppData;
import net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataObservable;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataProvider;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 »\u00022\u00020\u0001:\u0002»\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010#\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\"\u0010 J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000e¢\u0006\u0004\b,\u0010 J\r\u0010-\u001a\u00020\u000e¢\u0006\u0004\b-\u0010 J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b2\u0010\u001eJ\r\u00103\u001a\u00020\u000e¢\u0006\u0004\b3\u0010 J\r\u00104\u001a\u00020\u000e¢\u0006\u0004\b4\u0010 J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u000209¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0006¢\u0006\u0004\b<\u0010\bJ\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010\bJ\u000f\u0010>\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u00060@R\u00020\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bC\u0010\u001eJ\r\u0010E\u001a\u00020D¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u000e¢\u0006\u0004\bG\u0010 J\u0019\u0010J\u001a\u00020\u000e2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bL\u00101J\u0015\u0010N\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020.¢\u0006\u0004\bN\u00101J\u0015\u0010O\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\bO\u00108J\r\u0010P\u001a\u00020.¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020$¢\u0006\u0004\bS\u0010'J\u0019\u0010T\u001a\u00020\u00112\n\b\u0002\u0010R\u001a\u0004\u0018\u00010$¢\u0006\u0004\bT\u0010UJ\u000f\u0010X\u001a\u000205H\u0000¢\u0006\u0004\bV\u0010WJ\r\u0010Y\u001a\u00020\u000e¢\u0006\u0004\bY\u0010 J\u000f\u0010Z\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u000e¢\u0006\u0004\b\\\u0010 J\u0015\u0010_\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\r\u0010b\u001a\u00020a¢\u0006\u0004\bb\u0010cJ\u0015\u0010f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u000eH\u0014¢\u0006\u0004\bh\u0010 J\u000f\u0010j\u001a\u00020.H\u0000¢\u0006\u0004\bi\u0010QJ\u0015\u0010l\u001a\u00020k2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bl\u0010mJ'\u0010r\u001a\u00020.2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\bp\u0010qJ\u0017\u0010u\u001a\u00020\u000e2\u0006\u0010s\u001a\u000205H\u0000¢\u0006\u0004\bt\u00108J\u0017\u0010w\u001a\u00020\u000e2\u0006\u0010s\u001a\u000205H\u0000¢\u0006\u0004\bv\u00108J\u000f\u0010y\u001a\u00020.H\u0000¢\u0006\u0004\bx\u0010QJ\u000f\u0010{\u001a\u00020.H\u0000¢\u0006\u0004\bz\u0010QJ\u0015\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020|¢\u0006\u0004\b~\u0010\u007fJ\u0018\u0010\u0081\u0001\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020.¢\u0006\u0005\b\u0081\u0001\u00101J\u0019\u0010\u0083\u0001\u001a\u00020\u000e2\u0007\u0010R\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0019\u0010\u0085\u0001\u001a\u00020\u000e2\u0007\u0010R\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J\u0019\u0010\u0086\u0001\u001a\u00020\u000e2\u0007\u0010R\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0084\u0001J\u000f\u0010\u0087\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0087\u0001\u0010 J\"\u0010\u008a\u0001\u001a\u00020\u000e2\u0007\u0010\u0088\u0001\u001a\u00020\u00182\u0007\u0010\u0089\u0001\u001a\u00020\u0018¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0010\u0010\u008c\u0001\u001a\u00020H¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008f\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0091\u0001\u0010 J5\u0010\u0097\u0001\u001a\u00020\u000e2\u0007\u0010\u0092\u0001\u001a\u00020H2\u0007\u0010\u0093\u0001\u001a\u00020H2\u0007\u0010\u0094\u0001\u001a\u00020\u00182\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001a\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0010\u0010\u009d\u0001\u001a\u00020\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J=\u0010¢\u0001\u001a\u00020\u000e2\u0006\u0010s\u001a\u0002052\u0006\u0010^\u001a\u00020]2\u0007\u0010\u009f\u0001\u001a\u00020H2\u0012\b\u0002\u0010¡\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010 \u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¤\u0001R\u001e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R#\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¨\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010°\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R)\u0010²\u0001\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b²\u0001\u0010³\u0001\u001a\u0005\b´\u0001\u0010\b\"\u0005\bµ\u0001\u0010\u0010R\"\u0010·\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R)\u0010»\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030º\u0001\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001Rs\u0010Â\u0001\u001a\\\u0012(\u0012&\u0012\u0004\u0012\u00020\u0018\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010¾\u0001j\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0007\u0012\u0005\u0018\u00010¿\u0001`À\u00010½\u0001j-\u0012(\u0012&\u0012\u0004\u0012\u00020\u0018\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010¾\u0001j\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0007\u0012\u0005\u0018\u00010¿\u0001`À\u0001`Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R!\u0010É\u0001\u001a\u00030Ä\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u001e\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020|0¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010¸\u0001R\u001e\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010¸\u0001R!\u0010Ð\u0001\u001a\u00030Ì\u00018@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Æ\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u001e\u0010Ò\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000e\n\u0006\bÑ\u0001\u0010Æ\u0001\u001a\u0004\bT\u0010[R!\u0010×\u0001\u001a\u00030Ó\u00018@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Æ\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001R#\u0010Ø\u0001\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010ª\u0001\u001a\u0006\bÙ\u0001\u0010¬\u0001R$\u0010Û\u0001\u001a\n\u0012\u0005\u0012\u00030Ú\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\bÛ\u0001\u0010ª\u0001\u001a\u0006\bÜ\u0001\u0010¬\u0001R!\u00104\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018\u0006¢\u0006\u000f\n\u0005\b4\u0010ª\u0001\u001a\u0006\bÝ\u0001\u0010¬\u0001R+\u0010à\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ß\u00010Þ\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\bà\u0001\u0010ª\u0001\u001a\u0006\bá\u0001\u0010¬\u0001R+\u0010ã\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030â\u00010Þ\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010ª\u0001\u001a\u0006\bä\u0001\u0010¬\u0001R!\u00100\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018\u0006¢\u0006\u000f\n\u0005\b0\u0010ª\u0001\u001a\u0006\bå\u0001\u0010¬\u0001R#\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¨\u00018\u0006¢\u0006\u0010\n\u0006\bæ\u0001\u0010ª\u0001\u001a\u0006\bç\u0001\u0010¬\u0001R#\u0010è\u0001\u001a\t\u0012\u0004\u0012\u0002050¨\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010ª\u0001\u001a\u0006\bé\u0001\u0010¬\u0001R#\u0010ê\u0001\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018\u0006¢\u0006\u0010\n\u0006\bê\u0001\u0010ª\u0001\u001a\u0006\bë\u0001\u0010¬\u0001R*\u0010ì\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00180Þ\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\bì\u0001\u0010ª\u0001\u001a\u0006\bí\u0001\u0010¬\u0001R#\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¨\u00018\u0006¢\u0006\u0010\n\u0006\bî\u0001\u0010ª\u0001\u001a\u0006\bï\u0001\u0010¬\u0001R#\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¨\u00018\u0006¢\u0006\u0010\n\u0006\bð\u0001\u0010ª\u0001\u001a\u0006\bñ\u0001\u0010¬\u0001R#\u0010ò\u0001\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018\u0006¢\u0006\u0010\n\u0006\bò\u0001\u0010ª\u0001\u001a\u0006\bó\u0001\u0010¬\u0001R$\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030ô\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\bõ\u0001\u0010ª\u0001\u001a\u0006\bö\u0001\u0010¬\u0001R#\u0010÷\u0001\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018\u0006¢\u0006\u0010\n\u0006\b÷\u0001\u0010ª\u0001\u001a\u0006\bø\u0001\u0010¬\u0001R$\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\bú\u0001\u0010ª\u0001\u001a\u0006\bû\u0001\u0010¬\u0001R)\u0010ü\u0001\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0005\bþ\u0001\u0010?\"\u0005\bÿ\u0001\u0010\u001eR'\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020\u00180¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010Æ\u0001\u001a\u0006\b\u0081\u0002\u0010¬\u0001R'\u0010\u0085\u0002\u001a\t\u0012\u0004\u0012\u00020.0¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010Æ\u0001\u001a\u0006\b\u0084\u0002\u0010¬\u0001R'\u0010\u0088\u0002\u001a\t\u0012\u0004\u0012\u00020$0¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010Æ\u0001\u001a\u0006\b\u0087\u0002\u0010¬\u0001R'\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00180¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0002\u0010Æ\u0001\u001a\u0006\b\u008a\u0002\u0010¬\u0001R(\u0010\u008f\u0002\u001a\n\u0012\u0005\u0012\u00030\u008c\u00020¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0002\u0010Æ\u0001\u001a\u0006\b\u008e\u0002\u0010¬\u0001R'\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u0002050¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010Æ\u0001\u001a\u0006\b\u0091\u0002\u0010¬\u0001R(\u0010\u0096\u0002\u001a\n\u0012\u0005\u0012\u00030\u0093\u00020¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0002\u0010Æ\u0001\u001a\u0006\b\u0095\u0002\u0010¬\u0001R'\u0010\u0099\u0002\u001a\t\u0012\u0004\u0012\u00020|0¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0002\u0010Æ\u0001\u001a\u0006\b\u0098\u0002\u0010¬\u0001R(\u0010\u009d\u0002\u001a\n\u0012\u0005\u0012\u00030\u009a\u00020¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010Æ\u0001\u001a\u0006\b\u009c\u0002\u0010¬\u0001R(\u0010¡\u0002\u001a\n\u0012\u0005\u0012\u00030\u009e\u00020¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010Æ\u0001\u001a\u0006\b \u0002\u0010¬\u0001R'\u0010¤\u0002\u001a\t\u0012\u0004\u0012\u00020$0¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0002\u0010Æ\u0001\u001a\u0006\b£\u0002\u0010¬\u0001R'\u0010¨\u0002\u001a\t\u0012\u0004\u0012\u00020H0¥\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0002\u0010Æ\u0001\u001a\u0006\b¦\u0002\u0010§\u0002R'\u0010«\u0002\u001a\t\u0012\u0004\u0012\u00020.0¥\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0002\u0010Æ\u0001\u001a\u0006\bª\u0002\u0010§\u0002R/\u0010¯\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¬\u00020Þ\u00010¨\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010Æ\u0001\u001a\u0006\b®\u0002\u0010¬\u0001R!\u0010²\u0002\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b°\u0002\u0010Æ\u0001\u001a\u0006\b±\u0002\u0010\u0090\u0001R(\u0010¸\u0002\u001a\n\u0012\u0005\u0012\u00030´\u00020³\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0002\u0010Æ\u0001\u001a\u0006\b¶\u0002\u0010·\u0002R(\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010¥\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0002\u0010Æ\u0001\u001a\u0006\bº\u0002\u0010§\u0002¨\u0006¼\u0002"}, d2 = {"Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "Landroidx/lifecycle/Q5YIo;", "LYi/O5Z56VT6;", "phoenixContainerRepository", "<init>", "(LYi/O5Z56VT6;)V", "Lnet/one97/paytm/phoenix/provider/AppData;", "getAppData", "()Lnet/one97/paytm/phoenix/provider/AppData;", "getMiniAppDataFromProvider", "getAppDataForRetry", "appData", "getAppDataValidated", "(Lnet/one97/paytm/phoenix/provider/AppData;)Lnet/one97/paytm/phoenix/provider/AppData;", "", "performSecurityChecksAndPublish", "(Lnet/one97/paytm/phoenix/provider/AppData;)V", "Landroid/os/Bundle;", "bundleData", "updateAppDataBundle", "(Landroid/os/Bundle;)V", "Laj/XbU7b;", "performSecurityChecks", "()Laj/XbU7b;", "", "url", "removeTrailingSlash", "(Ljava/lang/String;)Ljava/lang/String;", "evenLabel2", "sendComposeErrorScreenPulseAnalytics", "(Ljava/lang/String;)V", "addObservers$phoenix_release", "()V", "addObservers", "containerLaunchBundleCleanUp$phoenix_release", "containerLaunchBundleCleanUp", "Lnet/one97/paytm/phoenix/error/MY3jR;", AddMoneyConstants.THIRD_PARTY_ERROR, "startErrorScreenActivity", "(Lnet/one97/paytm/phoenix/error/MY3jR;)V", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderUIConfig;", "phoenixLoaderUIConfig", "startLoading", "(Lnet/one97/paytm/phoenix/data/PhoenixLoaderUIConfig;)V", "stopLoading", "stopLoaderTimer", "", "b", "finishActivity", "(Z)V", "okButtonClicked", "reloadLandingURL", "dismissAllContainerErrors", "Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;", "model", "activityOnBackPress", "(Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "Lnet/one97/paytm/phoenix/provider/AppData$AppDataValid;", "proceedWithAppDataValid", "(Lnet/one97/paytm/phoenix/provider/AppData$AppDataValid;)Lnet/one97/paytm/phoenix/provider/AppData;", "getLaunchAppDataValidated", "getRetryAppDataValidated", "getContainerTempPluginProviderKey", "()Ljava/lang/String;", "LYi/O5Z56VT6$MY3jR;", "getPhoenixContainerData", "()LYi/O5Z56VT6$MY3jR;", "updateContainerLandingUrl", "Lorg/json/JSONObject;", "getDataForTitleBar", "()Lorg/json/JSONObject;", "errorScreenShowed", "", "errorCode", "publishErrorScreenShownEvent", "(Ljava/lang/Integer;)V", "setErrorCase", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setBackButtonEnabled", "onRetryClicked", "shouldSkipErrorScreenPhoenixPop", "()Z", "errorData", "sendSkipErrorScreenPhoenixPop", "getBundleForError", "(Lnet/one97/paytm/phoenix/error/MY3jR;)Landroid/os/Bundle;", "getErrorRetryModel$phoenix_release", "()Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;", "getErrorRetryModel", "clearErrorData", "getStartUpParamBundle", "()Landroid/os/Bundle;", "pushBridgeAnalytics", "Landroid/content/Context;", "context", "startLoaderOnContainerLaunch", "(Landroid/content/Context;)V", "Lnet/one97/paytm/phoenix/domainLayer/N1vNRFSd;", "getPhoenixLoadingUseCase", "()Lnet/one97/paytm/phoenix/domainLayer/N1vNRFSd;", "Lnet/one97/paytm/phoenix/data/PhoenixUiConfig;", "phoenixUiConfig", "setPhoenixUiConfig", "(Lnet/one97/paytm/phoenix/data/PhoenixUiConfig;)V", "onCleared", "checkForRetryButton$phoenix_release", "checkForRetryButton", "Lej/MY3jR;", "getComposeErrorDisplayContent", "(I)Lej/MY3jR;", "landingUrl", "currentUrl", "isLandingPage$phoenix_release", "(Ljava/lang/String;Ljava/lang/String;)Z", "isLandingPage", "retryModel", "sendCallBackToActivity$phoenix_release", "sendCallBackToActivity", "handleBackButton$phoenix_release", "handleBackButton", "isContainerTypeFragment$phoenix_release", "isContainerTypeFragment", "isContainerTypeNonFullScreenFragment$phoenix_release", "isContainerTypeNonFullScreenFragment", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "invokeBridgeInternally", "(Lnet/one97/paytm/phoenix/api/H5Event;)V", "value", "allowToProceedAfterErrorBottomSheet", "Lnet/one97/paytm/phoenix/analytics/RFQ3AA8;", "proceedToErrorBottomSheetPulseEvent", "(Lnet/one97/paytm/phoenix/analytics/RFQ3AA8;)V", "proceedToErrorBottomSheetYesSelectedPulseEvent", "proceedToErrorBottomSheetNoSelectedPulseEvent", "pushPhoenixContainerSslErrorUrlSetToHawkeyeInBatch", "outcome", "durationElapsed", "pushSwitchMobileNetworkHawkeye", "(Ljava/lang/String;Ljava/lang/String;)V", "getCellularNetworkAcquireTimeoutMs", "()I", "Lnet/one97/paytm/phoenix/domainLayer/XbU7b;", "getTitleBarUseCase", "()Lnet/one97/paytm/phoenix/domainLayer/XbU7b;", "setUpTitleBar", "reqWidth", "reqHeight", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "Landroidx/appcompat/widget/AppCompatImageView;", "verticalIvToolbarLogo", "setTitleBarImageViaProvider", "(IILjava/lang/String;Landroidx/appcompat/widget/AppCompatImageView;)V", "LSi/O5Z56VT6;", "revokeConsentClientIdAndCallback", "getConsentDataForMerchant", "(LSi/O5Z56VT6;)V", "getPhoenixContainerRepository", "()LYi/O5Z56VT6;", "errorType", "Lkotlin/Function0;", "onNetworkUnavailable", "composeErrorScreenRetry", "(Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;Landroid/content/Context;ILkotlin/jvm/functions/Function0;)V", "LYi/O5Z56VT6;", "Landroidx/lifecycle/AfGFIA;", "_appDataForContainerUI", "Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/ZKBAd;", "appDataForContainerUI", "Landroidx/lifecycle/ZKBAd;", "getAppDataForContainerUI", "()Landroidx/lifecycle/ZKBAd;", "securityStatus", "Laj/XbU7b;", "Laj/MY3jR;", "phoenixSecurity", "Laj/MY3jR;", "lastFetchedAppData", "Lnet/one97/paytm/phoenix/provider/AppData;", "getLastFetchedAppData$phoenix_release", "setLastFetchedAppData$phoenix_release", "Landroidx/lifecycle/RNKsLmd;", "appDataObserver", "Landroidx/lifecycle/RNKsLmd;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lnet/one97/paytm/phoenix/data/PhoenixBridgeAnalyticsData;", "bridgeAnalyticsMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "bridgeAnalyticsList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "phoenixLaunchAnalytics$delegate", "Lkotlin/Lazy;", "getPhoenixLaunchAnalytics", "()Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "phoenixLaunchAnalytics", "bridgeAnalyticsObserver", "lastUsedPluginActionNameObserver", "Lnet/one97/paytm/phoenix/domainLayer/RFQ3AA8;", "phoenixContainerMediator$delegate", "getPhoenixContainerMediator$phoenix_release", "()Lnet/one97/paytm/phoenix/domainLayer/RFQ3AA8;", "phoenixContainerMediator", "bundleForError$delegate", "bundleForError", "Lnet/one97/paytm/phoenix/N1vNRFSd;", "phoenixContainerAnalytics$delegate", "getPhoenixContainerAnalytics$phoenix_release", "()Lnet/one97/paytm/phoenix/N1vNRFSd;", "phoenixContainerAnalytics", "reloadLandingUrl", "getReloadLandingUrl", "Lnet/one97/paytm/phoenix/data/UrlRedirectionData;", "domainWhitelistErrorBottomSheet", "getDomainWhitelistErrorBottomSheet", "getDismissAllContainerErrors", "Lnet/one97/paytm/phoenix/viewmodel/Event;", "Lnet/one97/paytm/phoenix/data/ToastDetails;", "toastText", "getToastText", "Lnet/one97/paytm/phoenix/data/AlertDialogDetails;", "alertDialog", "getAlertDialog", "getFinishActivity", "okClicked", "getOkClicked", "backPress", "getBackPress", "popWindowCalled", "getPopWindowCalled", "bridgeResponseScript", "getBridgeResponseScript", "loadStartTimeScripts", "getLoadStartTimeScripts", "loadAppConfigScript", "getLoadAppConfigScript", "hideLogoutButton", "getHideLogoutButton", "Lnet/one97/paytm/phoenix/data/NewPhoenixContainerData;", "pushNewContainer", "getPushNewContainer", "mediaPlaybackRequiresUserGesture", "getMediaPlaybackRequiresUserGesture", "Lnet/one97/paytm/phoenix/data/DomainControlErrorData;", "showDomainControlDialog", "getShowDomainControlDialog", "lastUsedPluginActionName", "Ljava/lang/String;", "getLastUsedPluginActionName", "setLastUsedPluginActionName", "redirectToExternalBrowser$delegate", "getRedirectToExternalBrowser", "redirectToExternalBrowser", "systemUiChangeListener$delegate", "getSystemUiChangeListener", "systemUiChangeListener", "startErrorActivity$delegate", "getStartErrorActivity", "startErrorActivity", "loadUrlDataInWebView$delegate", "getLoadUrlDataInWebView", "loadUrlDataInWebView", "Lnet/one97/paytm/phoenix/ui/AAnYcst;", "loadingState$delegate", "getLoadingState", "loadingState", "retryClicked$delegate", "getRetryClicked", "retryClicked", "Lnet/one97/paytm/phoenix/data/AlwaysActiveBridgeResponse;", "alwaysActiveBridgeResponse$delegate", "getAlwaysActiveBridgeResponse", "alwaysActiveBridgeResponse", "internalBridgeCall$delegate", "getInternalBridgeCall", "internalBridgeCall", "Lnet/one97/paytm/phoenix/data/WebPdfModel;", "webPdfJob$delegate", "getWebPdfJob", "webPdfJob", "Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;", "bottomNavigationBarConfig$delegate", "getBottomNavigationBarConfig", "bottomNavigationBarConfig", "proceedToErrorBottomSheet$delegate", "getProceedToErrorBottomSheet", "proceedToErrorBottomSheet", "changeStatusBarColor$delegate", "getChangeStatusBarColor", "()Landroidx/lifecycle/AfGFIA;", "changeStatusBarColor", "showStatusBar$delegate", "getShowStatusBar", "showStatusBar", "Lnet/one97/paytm/phoenix/data/SwitchMobileNetworkRequest;", "switchMobileNetworkRequest$delegate", "getSwitchMobileNetworkRequest", "switchMobileNetworkRequest", "phoenixTitleBarUseCase$delegate", "getPhoenixTitleBarUseCase", "phoenixTitleBarUseCase", "Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "titleBarEvents$delegate", "getTitleBarEvents", "()Lkotlinx/coroutines/flow/HicDZW;", "titleBarEvents", "getConsentDataForMerchant$delegate", "getGetConsentDataForMerchant", "Companion", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PhoenixViewModel extends Q5YIo {
    private final AfGFIA _appDataForContainerUI;
    private final ZKBAd alertDialog;

    /* JADX INFO: renamed from: alwaysActiveBridgeResponse$delegate, reason: from kotlin metadata */
    private final Lazy alwaysActiveBridgeResponse;
    private final ZKBAd appDataForContainerUI;
    private RNKsLmd appDataObserver;
    private final ZKBAd backPress;

    /* JADX INFO: renamed from: bottomNavigationBarConfig$delegate, reason: from kotlin metadata */
    private final Lazy bottomNavigationBarConfig;
    private ArrayList<HashMap<String, Object>> bridgeAnalyticsList;
    private ConcurrentHashMap<String, PhoenixBridgeAnalyticsData> bridgeAnalyticsMap;
    private final RNKsLmd bridgeAnalyticsObserver;
    private final ZKBAd bridgeResponseScript;

    /* JADX INFO: renamed from: bundleForError$delegate, reason: from kotlin metadata */
    private final Lazy bundleForError;

    /* JADX INFO: renamed from: changeStatusBarColor$delegate, reason: from kotlin metadata */
    private final Lazy changeStatusBarColor;
    private final ZKBAd dismissAllContainerErrors;
    private final ZKBAd domainWhitelistErrorBottomSheet;
    private final ZKBAd finishActivity;

    /* JADX INFO: renamed from: getConsentDataForMerchant$delegate, reason: from kotlin metadata */
    private final Lazy getConsentDataForMerchant;
    private final ZKBAd hideLogoutButton;

    /* JADX INFO: renamed from: internalBridgeCall$delegate, reason: from kotlin metadata */
    private final Lazy internalBridgeCall;
    private AppData lastFetchedAppData;
    private String lastUsedPluginActionName;
    private final RNKsLmd lastUsedPluginActionNameObserver;
    private final ZKBAd loadAppConfigScript;
    private final ZKBAd loadStartTimeScripts;

    /* JADX INFO: renamed from: loadUrlDataInWebView$delegate, reason: from kotlin metadata */
    private final Lazy loadUrlDataInWebView;

    /* JADX INFO: renamed from: loadingState$delegate, reason: from kotlin metadata */
    private final Lazy loadingState;
    private final ZKBAd mediaPlaybackRequiresUserGesture;
    private final ZKBAd okClicked;

    /* JADX INFO: renamed from: phoenixContainerAnalytics$delegate, reason: from kotlin metadata */
    private final Lazy phoenixContainerAnalytics;

    /* JADX INFO: renamed from: phoenixContainerMediator$delegate, reason: from kotlin metadata */
    private final Lazy phoenixContainerMediator;
    private final Yi.O5Z56VT6 phoenixContainerRepository;

    /* JADX INFO: renamed from: phoenixLaunchAnalytics$delegate, reason: from kotlin metadata */
    private final Lazy phoenixLaunchAnalytics;
    private final p022aj.MY3jR phoenixSecurity;

    /* JADX INFO: renamed from: phoenixTitleBarUseCase$delegate, reason: from kotlin metadata */
    private final Lazy phoenixTitleBarUseCase;
    private final ZKBAd popWindowCalled;

    /* JADX INFO: renamed from: proceedToErrorBottomSheet$delegate, reason: from kotlin metadata */
    private final Lazy proceedToErrorBottomSheet;
    private final ZKBAd pushNewContainer;

    /* JADX INFO: renamed from: redirectToExternalBrowser$delegate, reason: from kotlin metadata */
    private final Lazy redirectToExternalBrowser;
    private final ZKBAd reloadLandingUrl;

    /* JADX INFO: renamed from: retryClicked$delegate, reason: from kotlin metadata */
    private final Lazy retryClicked;
    private p022aj.XbU7b securityStatus;
    private final ZKBAd showDomainControlDialog;

    /* JADX INFO: renamed from: showStatusBar$delegate, reason: from kotlin metadata */
    private final Lazy showStatusBar;

    /* JADX INFO: renamed from: startErrorActivity$delegate, reason: from kotlin metadata */
    private final Lazy startErrorActivity;

    /* JADX INFO: renamed from: switchMobileNetworkRequest$delegate, reason: from kotlin metadata */
    private final Lazy switchMobileNetworkRequest;

    /* JADX INFO: renamed from: systemUiChangeListener$delegate, reason: from kotlin metadata */
    private final Lazy systemUiChangeListener;

    /* JADX INFO: renamed from: titleBarEvents$delegate, reason: from kotlin metadata */
    private final Lazy titleBarEvents;
    private final ZKBAd toastText;

    /* JADX INFO: renamed from: webPdfJob$delegate, reason: from kotlin metadata */
    private final Lazy webPdfJob;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/VaiTyLF;", "viewModelStoreOwner", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "getPhoenixViewModel", "(Landroidx/lifecycle/VaiTyLF;)Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PhoenixViewModel getPhoenixViewModel(VaiTyLF viewModelStoreOwner) {
            Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
            return (PhoenixViewModel) new KpPYc30(viewModelStoreOwner).eszJ2B0a(PhoenixViewModel.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Xi.MY3jR.values().length];
            try {
                iArr[Xi.MY3jR.STAGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Xi.MY3jR.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Xi.MY3jR.UAT_ENVIRONMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Xi.MY3jR.RELEASE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PhoenixViewModel(Yi.O5Z56VT6 phoenixContainerRepository) {
        p022aj.MY3jR hicDZW;
        Intrinsics.checkNotNullParameter(phoenixContainerRepository, "phoenixContainerRepository");
        this.phoenixContainerRepository = phoenixContainerRepository;
        AfGFIA afGFIA = new AfGFIA();
        this._appDataForContainerUI = afGFIA;
        this.appDataForContainerUI = afGFIA;
        int i10 = WhenMappings.$EnumSwitchMapping$0[Xi.AAnYcst.eszJ2B0a.eszJ2B0a().ordinal()];
        if (i10 == 1) {
            hicDZW = new p022aj.HicDZW();
        } else if (i10 == 2 || i10 == 3) {
            hicDZW = new p022aj.AAnYcst();
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            hicDZW = new p022aj.GU39Hcg();
        }
        this.phoenixSecurity = hicDZW;
        this.bridgeAnalyticsMap = new ConcurrentHashMap<>();
        this.bridgeAnalyticsList = new ArrayList<>();
        this.phoenixLaunchAnalytics = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.phoenixLaunchAnalytics_delegate$lambda$0(this.njNibPNp);
            }
        });
        this.bridgeAnalyticsObserver = new RNKsLmd() { // from class: net.one97.paytm.phoenix.viewmodel.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PhoenixViewModel.bridgeAnalyticsObserver$lambda$2(this.njNibPNp, (H5Event) obj);
            }
        };
        this.lastUsedPluginActionNameObserver = new RNKsLmd() { // from class: net.one97.paytm.phoenix.viewmodel.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PhoenixViewModel.lastUsedPluginActionNameObserver$lambda$3(this.njNibPNp, (String) obj);
            }
        };
        this.phoenixContainerMediator = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.phoenixContainerMediator_delegate$lambda$4(this.njNibPNp);
            }
        });
        this.bundleForError = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.bundleForError_delegate$lambda$5(this.njNibPNp);
            }
        });
        this.phoenixContainerAnalytics = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.phoenixContainerAnalytics_delegate$lambda$6(this.njNibPNp);
            }
        });
        this.reloadLandingUrl = getPhoenixContainerMediator$phoenix_release().yRhi0ouT();
        this.domainWhitelistErrorBottomSheet = getPhoenixContainerMediator$phoenix_release().kOOHmYh();
        this.dismissAllContainerErrors = getPhoenixContainerMediator$phoenix_release().jNLC3lHE();
        this.toastText = getPhoenixContainerMediator$phoenix_release().k1RnCK1W();
        this.alertDialog = getPhoenixContainerMediator$phoenix_release().m7KrVcu();
        this.finishActivity = getPhoenixContainerMediator$phoenix_release().wZvYQ();
        this.okClicked = getPhoenixContainerMediator$phoenix_release().supclA();
        this.backPress = getPhoenixContainerMediator$phoenix_release().hOK23P5();
        this.popWindowCalled = getPhoenixContainerMediator$phoenix_release().cn2fu();
        this.bridgeResponseScript = getPhoenixContainerMediator$phoenix_release().dhljW();
        this.loadStartTimeScripts = getPhoenixContainerMediator$phoenix_release().zlPyDfl();
        this.loadAppConfigScript = getPhoenixContainerMediator$phoenix_release().baBvqf();
        this.hideLogoutButton = getPhoenixContainerMediator$phoenix_release().oqgjooY();
        this.pushNewContainer = getPhoenixContainerMediator$phoenix_release().e13FQ6();
        this.mediaPlaybackRequiresUserGesture = getPhoenixContainerMediator$phoenix_release().gbFHS2();
        this.showDomainControlDialog = getPhoenixContainerMediator$phoenix_release().rCZ0V();
        this.redirectToExternalBrowser = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.redirectToExternalBrowser_delegate$lambda$7(this.njNibPNp);
            }
        });
        this.systemUiChangeListener = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.systemUiChangeListener_delegate$lambda$8(this.njNibPNp);
            }
        });
        this.startErrorActivity = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.startErrorActivity_delegate$lambda$9(this.njNibPNp);
            }
        });
        this.loadUrlDataInWebView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.loadUrlDataInWebView_delegate$lambda$10(this.njNibPNp);
            }
        });
        this.loadingState = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.loadingState_delegate$lambda$11(this.njNibPNp);
            }
        });
        this.retryClicked = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.retryClicked_delegate$lambda$12(this.njNibPNp);
            }
        });
        this.alwaysActiveBridgeResponse = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.alwaysActiveBridgeResponse_delegate$lambda$13(this.njNibPNp);
            }
        });
        this.internalBridgeCall = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.internalBridgeCall_delegate$lambda$14(this.njNibPNp);
            }
        });
        this.webPdfJob = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.webPdfJob_delegate$lambda$15(this.njNibPNp);
            }
        });
        this.bottomNavigationBarConfig = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.bottomNavigationBarConfig_delegate$lambda$16(this.njNibPNp);
            }
        });
        this.proceedToErrorBottomSheet = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.proceedToErrorBottomSheet_delegate$lambda$17(this.njNibPNp);
            }
        });
        this.changeStatusBarColor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.changeStatusBarColor_delegate$lambda$18(this.njNibPNp);
            }
        });
        this.showStatusBar = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.showStatusBar_delegate$lambda$19(this.njNibPNp);
            }
        });
        this.switchMobileNetworkRequest = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.switchMobileNetworkRequest_delegate$lambda$20(this.njNibPNp);
            }
        });
        this.phoenixTitleBarUseCase = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.getTitleBarUseCase();
            }
        });
        this.titleBarEvents = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.titleBarEvents_delegate$lambda$22(this.njNibPNp);
            }
        });
        this.getConsentDataForMerchant = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.viewmodel.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixViewModel.getConsentDataForMerchant_delegate$lambda$23(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd alwaysActiveBridgeResponse_delegate$lambda$13(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().rrOpSI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd bottomNavigationBarConfig_delegate$lambda$16(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().yiLiUsMh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bridgeAnalyticsObserver$lambda$2(PhoenixViewModel phoenixViewModel, H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String bridgeName = event.getBridgeName();
        if (bridgeName != null) {
            new net.one97.paytm.phoenix.util.RFQ3AA8().ivfTYNl(bridgeName, phoenixViewModel.getPhoenixContainerData(), phoenixViewModel.bridgeAnalyticsMap, event, phoenixViewModel.bridgeAnalyticsList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle bundleForError_delegate$lambda$5(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().oG3PNj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA changeStatusBarColor_delegate$lambda$18(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().bzHsCEa();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void composeErrorScreenRetry$default(PhoenixViewModel phoenixViewModel, PhoenixRetryModel phoenixRetryModel, Context context, int i10, Function0 function0, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: composeErrorScreenRetry");
        }
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        phoenixViewModel.composeErrorScreenRetry(phoenixRetryModel, context, i10, function0);
    }

    private final AppData getAppData() {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        AppData appData = this.lastFetchedAppData;
        ycaGN.eszJ2B0a("PhoenixViewModel", "getAppData: Retrieving app data, lastFetchedAppData type=" + (appData != null ? Reflection.getOrCreateKotlinClass(appData.getClass()).getSimpleName() : null));
        AppData appData2 = this.lastFetchedAppData;
        if (appData2 == null || (appData2 instanceof AppData.AppDataPending)) {
            ycaGN.eszJ2B0a("PhoenixViewModel", "getAppData: App data is null or pending, fetching from provider");
            AppData miniAppDataFromProvider = getMiniAppDataFromProvider();
            this.lastFetchedAppData = miniAppDataFromProvider;
            ycaGN.eszJ2B0a("PhoenixViewModel", "getAppData: Fetched data type=" + Reflection.getOrCreateKotlinClass(miniAppDataFromProvider.getClass()).getSimpleName());
        } else {
            ycaGN.eszJ2B0a("PhoenixViewModel", "getAppData: Using cached app data");
        }
        AppData appData3 = this.lastFetchedAppData;
        Intrinsics.checkNotNull(appData3);
        return appData3;
    }

    private final AppData getAppDataForRetry() {
        AppData appData = this.lastFetchedAppData;
        if (appData != null && (appData instanceof AppData.AppDataInvalid)) {
            this.lastFetchedAppData = getMiniAppDataFromProvider();
        }
        AppData appData2 = this.lastFetchedAppData;
        Intrinsics.checkNotNull(appData2);
        return appData2;
    }

    private final AppData getAppDataValidated(final AppData appData) {
        AfGFIA miniAppDataObservable;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "getAppDataValidated: Validating app data type=" + Reflection.getOrCreateKotlinClass(appData.getClass()).getSimpleName());
        if (appData instanceof AppData.AppDataValid) {
            ycaGN.eszJ2B0a("PhoenixViewModel", "getAppDataValidated: App data is valid, proceeding with validation");
            return proceedWithAppDataValid((AppData.AppDataValid) appData);
        }
        if (appData instanceof AppData.AppDataInvalid) {
            ycaGN.aXYSYCVY("PhoenixViewModel", "getAppDataValidated: App data is invalid errorCode=" + ((AppData.AppDataInvalid) appData).getErrorCode());
            return appData;
        }
        if (!(appData instanceof AppData.AppDataPending)) {
            ycaGN.aXYSYCVY("PhoenixViewModel", "getAppDataValidated: Unknown app data type");
            return appData;
        }
        ycaGN.eszJ2B0a("PhoenixViewModel", "getAppDataValidated: App data is pending, attaching observer");
        RNKsLmd rNKsLmd = new RNKsLmd() { // from class: net.one97.paytm.phoenix.viewmodel.MY3jR
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PhoenixViewModel.getAppDataValidated$lambda$26(this.njNibPNp, appData, (AppData) obj);
            }
        };
        PhoenixLaunchAppDataObservable observable = ((AppData.AppDataPending) appData).getObservable();
        if (observable != null && (miniAppDataObservable = observable.getMiniAppDataObservable()) != null) {
            miniAppDataObservable.observeForever(rNKsLmd);
        }
        this.appDataObserver = rNKsLmd;
        return appData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAppDataValidated$lambda$26(PhoenixViewModel phoenixViewModel, AppData appData, AppData receivedAppData) {
        AfGFIA miniAppDataObservable;
        Intrinsics.checkNotNullParameter(receivedAppData, "receivedAppData");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "getAppDataValidated: Received app data from observable type=" + Reflection.getOrCreateKotlinClass(receivedAppData.getClass()).getSimpleName());
        if (!(receivedAppData instanceof AppData.AppDataPending)) {
            phoenixViewModel.lastFetchedAppData = receivedAppData;
            phoenixViewModel.performSecurityChecksAndPublish(receivedAppData);
        }
        RNKsLmd rNKsLmd = phoenixViewModel.appDataObserver;
        if (rNKsLmd != null) {
            PhoenixLaunchAppDataObservable observable = ((AppData.AppDataPending) appData).getObservable();
            if (observable != null && (miniAppDataObservable = observable.getMiniAppDataObservable()) != null) {
                miniAppDataObservable.removeObserver(rNKsLmd);
            }
            ycaGN.eszJ2B0a("PhoenixViewModel", "getAppDataValidated: Observer removed");
        }
    }

    private final Bundle getBundleForError() {
        return (Bundle) this.bundleForError.getValue();
    }

    public static /* synthetic */ Bundle getBundleForError$default(PhoenixViewModel phoenixViewModel, net.one97.paytm.phoenix.error.MY3jR mY3jR, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBundleForError");
        }
        if ((i10 & 1) != 0) {
            mY3jR = null;
        }
        return phoenixViewModel.getBundleForError(mY3jR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA getConsentDataForMerchant_delegate$lambda$23(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().akPTh9t();
    }

    private final AppData getMiniAppDataFromProvider() {
        AppData appDataValid;
        AfGFIA miniAppDataObservable;
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a;
        kotlinx.coroutines.flow.HicDZW hicDZWRrOpSI;
        String strSgXstV = getPhoenixContainerData().sgXstV();
        if (strSgXstV != null && strSgXstV.length() != 0) {
            return new AppData.AppDataValid(null);
        }
        PhoenixLaunchAppDataProvider phoenixLaunchAppDataProvider = (PhoenixLaunchAppDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixLaunchAppDataProvider.class.getName());
        if (phoenixLaunchAppDataProvider == null || (appDataValid = phoenixLaunchAppDataProvider.getAppData(getPhoenixContainerData().fk0tr(), getPhoenixContainerData().jNLC3lHE())) == null) {
            appDataValid = new AppData.AppDataValid(null);
        }
        if (SetsKt.setOf((Object[]) new ContainerType[]{ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT, ContainerType.FRAGMENT_FULL_SCREEN}).contains(getPhoenixContainerData().aNB31q())) {
            if (appDataValid instanceof AppData.AppDataInvalid) {
                getPhoenixLaunchAnalytics().uYRSwDm(((AppData.AppDataInvalid) appDataValid).getErrorMessage());
                return appDataValid;
            }
            if (appDataValid instanceof AppData.AppDataValid) {
                getPhoenixLaunchAnalytics().yxejkub();
                return appDataValid;
            }
            if (!(appDataValid instanceof AppData.AppDataPending)) {
                throw new NoWhenBranchMatchedException();
            }
            PhoenixLaunchAppDataObservable observable = ((AppData.AppDataPending) appDataValid).getObservable();
            if (observable != null && (miniAppDataObservable = observable.getMiniAppDataObservable()) != null && (hicDZWEszJ2B0a = androidx.lifecycle.Bv3FS.eszJ2B0a(miniAppDataObservable)) != null && (hicDZWRrOpSI = kotlinx.coroutines.flow.Lx1jI.rrOpSI(hicDZWEszJ2B0a, new PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1(this, null))) != null) {
                kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWRrOpSI, CuakH3s9.eszJ2B0a(this));
                return appDataValid;
            }
        }
        return appDataValid;
    }

    private final net.one97.paytm.phoenix.domainLayer.XbU7b getPhoenixTitleBarUseCase() {
        return (net.one97.paytm.phoenix.domainLayer.XbU7b) this.phoenixTitleBarUseCase.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd internalBridgeCall_delegate$lambda$14(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().htsFy();
    }

    public static /* synthetic */ boolean isLandingPage$phoenix_release$default(PhoenixViewModel phoenixViewModel, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isLandingPage");
        }
        if ((i10 & 1) != 0) {
            str = phoenixViewModel.getPhoenixContainerData().sgXstV();
        }
        if ((i10 & 2) != 0) {
            str2 = phoenixViewModel.getPhoenixContainerData().myMyVU();
        }
        return phoenixViewModel.isLandingPage$phoenix_release(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lastUsedPluginActionNameObserver$lambda$3(PhoenixViewModel phoenixViewModel, String lastUsedPluginActionName) {
        Intrinsics.checkNotNullParameter(lastUsedPluginActionName, "lastUsedPluginActionName");
        phoenixViewModel.lastUsedPluginActionName = lastUsedPluginActionName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd loadUrlDataInWebView_delegate$lambda$10(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().oFBLnx7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd loadingState_delegate$lambda$11(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixLoadingUseCase().qLLw0g();
    }

    private final p022aj.XbU7b performSecurityChecks() {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "performSecurityChecks: Starting security checks for URL=" + getPhoenixContainerData().sgXstV() + " appType=" + getPhoenixContainerData().jdF33N());
        p022aj.MY3jR mY3jR = this.phoenixSecurity;
        String strSgXstV = getPhoenixContainerData().sgXstV();
        if (strSgXstV == null) {
            strSgXstV = "";
        }
        p022aj.XbU7b xbU7bEszJ2B0a = mY3jR.eszJ2B0a(strSgXstV, getPhoenixContainerData().jdF33N(), null);
        this.securityStatus = xbU7bEszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "performSecurityChecks: Security check result=" + Reflection.getOrCreateKotlinClass(xbU7bEszJ2B0a.getClass()).getSimpleName());
        return xbU7bEszJ2B0a;
    }

    private final void performSecurityChecksAndPublish(AppData appData) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "performSecurityChecksAndPublish: Checking security for data type=" + Reflection.getOrCreateKotlinClass(appData.getClass()).getSimpleName());
        if (appData instanceof AppData.AppDataInvalid) {
            ycaGN.aXYSYCVY("PhoenixViewModel", "performSecurityChecksAndPublish: App data is invalid, publishing error");
            Si.MY3jR.eImdmIyv(appData, this._appDataForContainerUI);
            return;
        }
        if (!(appData instanceof AppData.AppDataValid)) {
            ycaGN.eszJ2B0a("PhoenixViewModel", "performSecurityChecksAndPublish: Unknown data type, no action taken");
            return;
        }
        ycaGN.eszJ2B0a("PhoenixViewModel", "performSecurityChecksAndPublish: App data is valid, performing security checks");
        AppData appDataProceedWithAppDataValid = proceedWithAppDataValid((AppData.AppDataValid) appData);
        ycaGN.eszJ2B0a("PhoenixViewModel", "performSecurityChecksAndPublish: Security checks completed, publishing result type=" + Reflection.getOrCreateKotlinClass(appDataProceedWithAppDataValid.getClass()).getSimpleName());
        Si.MY3jR.eImdmIyv(appDataProceedWithAppDataValid, this._appDataForContainerUI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.phoenix.N1vNRFSd phoenixContainerAnalytics_delegate$lambda$6(PhoenixViewModel phoenixViewModel) {
        return new net.one97.paytm.phoenix.N1vNRFSd(phoenixViewModel.phoenixContainerRepository.gGesuy64());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.phoenix.domainLayer.RFQ3AA8 phoenixContainerMediator_delegate$lambda$4(PhoenixViewModel phoenixViewModel) {
        return new net.one97.paytm.phoenix.domainLayer.RFQ3AA8(phoenixViewModel.phoenixContainerRepository, null, CuakH3s9.eszJ2B0a(phoenixViewModel), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoenixLaunchAnalytics phoenixLaunchAnalytics_delegate$lambda$0(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.phoenixContainerRepository.r5PETn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd proceedToErrorBottomSheet_delegate$lambda$17(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().qCP0O();
    }

    public static /* synthetic */ void publishErrorScreenShownEvent$default(PhoenixViewModel phoenixViewModel, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: publishErrorScreenShownEvent");
        }
        if ((i10 & 1) != 0) {
            num = null;
        }
        phoenixViewModel.publishErrorScreenShownEvent(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd redirectToExternalBrowser_delegate$lambda$7(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().ajI4U();
    }

    private final String removeTrailingSlash(String url) {
        String string;
        if (url == null || (string = StringsKt.trim((CharSequence) url).toString()) == null) {
            return null;
        }
        return StringsKt.trimEnd(string, '/');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd retryClicked_delegate$lambda$12(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().iQPti();
    }

    private final void sendComposeErrorScreenPulseAnalytics(String evenLabel2) {
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("Offline Experience", "Mini App - Offline Experience", getPhoenixContainerData().aNB31q());
        w7Cnq5.aXYSYCVY("Retry Clicked");
        w7Cnq5.eLbhX59K(getPhoenixContainerData().fk0tr());
        w7Cnq5.osx7Pl0E(evenLabel2);
        getPhoenixContainerAnalytics$phoenix_release().dUI84(w7Cnq5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA showStatusBar_delegate$lambda$19(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().pGHyP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd startErrorActivity_delegate$lambda$9(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().zgyCN88q();
    }

    public static /* synthetic */ void startLoading$default(PhoenixViewModel phoenixViewModel, PhoenixLoaderUIConfig phoenixLoaderUIConfig, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoading");
        }
        if ((i10 & 1) != 0) {
            phoenixLoaderUIConfig = new PhoenixLoaderUIConfig(0, false, false, null, 0.0f, null, 0.0f, null, 255, null);
        }
        phoenixViewModel.startLoading(phoenixLoaderUIConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd switchMobileNetworkRequest_delegate$lambda$20(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().ax4dV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd systemUiChangeListener_delegate$lambda$8(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().asrpyB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.flow.HicDZW titleBarEvents_delegate$lambda$22(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixTitleBarUseCase().aXYSYCVY();
    }

    private final void updateAppDataBundle(Bundle bundleData) {
        Bundle bundleEszJ2B0a = Xi.RFQ3AA8.eszJ2B0a.eszJ2B0a(getPhoenixContainerData().fk0tr(), getPhoenixContainerData().jNLC3lHE(), bundleData);
        this.phoenixContainerRepository.oqgjooY(bundleEszJ2B0a);
        if (bundleData != null) {
            this.phoenixContainerRepository.vBYu1(bundleEszJ2B0a);
            getPhoenixLoadingUseCase().q1ORKN();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZKBAd webPdfJob_delegate$lambda$15(PhoenixViewModel phoenixViewModel) {
        return phoenixViewModel.getPhoenixContainerMediator$phoenix_release().pIeOLUO0();
    }

    public final void activityOnBackPress(PhoenixRetryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getPhoenixContainerMediator$phoenix_release().aNB31q(model);
    }

    public final void addObservers$phoenix_release() {
        getPhoenixContainerMediator$phoenix_release().gOqrBax().observeForever(this.bridgeAnalyticsObserver);
        getPhoenixContainerMediator$phoenix_release().pXVfQS().observeForever(this.lastUsedPluginActionNameObserver);
    }

    public final void allowToProceedAfterErrorBottomSheet(boolean value) {
        getPhoenixContainerMediator$phoenix_release().fIz14cTt(value);
    }

    public final boolean checkForRetryButton$phoenix_release() {
        String strSgXstV = getPhoenixContainerData().sgXstV();
        String strMyMyVU = getPhoenixContainerData().myMyVU();
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "checkForRetryButton landing url " + strSgXstV);
        ycaGN.eszJ2B0a("PhoenixViewModel", "checkForRetryButton current url " + strMyMyVU);
        ycaGN.eszJ2B0a("PhoenixViewModel", "checkForRetryButton isLandingPage value " + isLandingPage$phoenix_release(strSgXstV, strMyMyVU));
        return isLandingPage$phoenix_release(strSgXstV, strMyMyVU);
    }

    public final void clearErrorData() {
        getBundleForError().remove("webViewErrorCode");
        getBundleForError().remove("webViewErrorDescription");
        getBundleForError().remove(SprintAnalyticsParams.ERROR_TYPE);
        getBundleForError().remove("internalErrorBundle");
    }

    public final void composeErrorScreenRetry(PhoenixRetryModel retryModel, Context context, int errorType, Function0<Unit> onNetworkUnavailable) {
        Intrinsics.checkNotNullParameter(retryModel, "retryModel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(context)) {
            if (onNetworkUnavailable != null) {
                onNetworkUnavailable.invoke();
                return;
            }
            return;
        }
        if (isContainerTypeFragment$phoenix_release()) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "This is a fragment call retry live data on fragment");
            onRetryClicked(retryModel);
            return;
        }
        if (errorType != 6) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "This is a activity call reload live data on fragment");
            reloadLandingURL();
            if (errorType == 4) {
                sendComposeErrorScreenPulseAnalytics("Wrong URL passed");
                return;
            } else {
                if (errorType != 5) {
                    return;
                }
                sendComposeErrorScreenPulseAnalytics(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
                return;
            }
        }
        String strJNLC3lHE = getPhoenixContainerData().jNLC3lHE();
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "api error:" + strJNLC3lHE);
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDeepLinkHandlerProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider = (PhoenixDeepLinkHandlerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixDeepLinkHandlerProvider != null) {
            phoenixDeepLinkHandlerProvider.handleDeeplink(context, strJNLC3lHE);
        }
        finishActivity(true);
    }

    public final void dismissAllContainerErrors() {
        getPhoenixContainerMediator$phoenix_release().sVizei();
    }

    public final void errorScreenShowed() {
        getPhoenixContainerMediator$phoenix_release().rE2D9ww();
    }

    public final void finishActivity(boolean b10) {
        getPhoenixContainerMediator$phoenix_release().rtsRj(b10);
    }

    public final ZKBAd getAlertDialog() {
        return this.alertDialog;
    }

    public final ZKBAd getAlwaysActiveBridgeResponse() {
        return (ZKBAd) this.alwaysActiveBridgeResponse.getValue();
    }

    public final ZKBAd getAppDataForContainerUI() {
        return this.appDataForContainerUI;
    }

    public final ZKBAd getBackPress() {
        return this.backPress;
    }

    public final ZKBAd getBottomNavigationBarConfig() {
        return (ZKBAd) this.bottomNavigationBarConfig.getValue();
    }

    public final ZKBAd getBridgeResponseScript() {
        return this.bridgeResponseScript;
    }

    public final int getCellularNetworkAcquireTimeoutMs() {
        int iELbhX59K = PhoenixConfigUtils.eszJ2B0a.eLbhX59K();
        YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[config] getCellularNetworkAcquireTimeoutMs=" + iELbhX59K + " (GTM/phoenix)");
        return iELbhX59K;
    }

    public final AfGFIA getChangeStatusBarColor() {
        return (AfGFIA) this.changeStatusBarColor.getValue();
    }

    public final p142ej.MY3jR getComposeErrorDisplayContent(int errorCode) {
        p142ej.MY3jR mY3jREszJ2B0a = p142ej.MY3jR.q1ORKN.eszJ2B0a(p142ej.AAnYcst.eszJ2B0a.eszJ2B0a(errorCode));
        if (errorCode == 4 || errorCode == 5) {
            return p142ej.MY3jR.aXYSYCVY(mY3jREszJ2B0a, null, null, null, mY3jREszJ2B0a.oZ7qYn() && checkForRetryButton$phoenix_release(), false, null, 0, null, null, null, null, 2039, null);
        }
        return mY3jREszJ2B0a;
    }

    public final void getConsentDataForMerchant(Si.O5Z56VT6 revokeConsentClientIdAndCallback) {
        Intrinsics.checkNotNullParameter(revokeConsentClientIdAndCallback, "revokeConsentClientIdAndCallback");
        getPhoenixContainerMediator$phoenix_release().ivfTYNl(revokeConsentClientIdAndCallback);
    }

    public final String getContainerTempPluginProviderKey() {
        return getPhoenixContainerMediator$phoenix_release().gGesuy64();
    }

    public final JSONObject getDataForTitleBar() {
        return getPhoenixContainerMediator$phoenix_release().uTIfLNK0();
    }

    public final ZKBAd getDismissAllContainerErrors() {
        return this.dismissAllContainerErrors;
    }

    public final ZKBAd getDomainWhitelistErrorBottomSheet() {
        return this.domainWhitelistErrorBottomSheet;
    }

    public final PhoenixRetryModel getErrorRetryModel$phoenix_release() {
        int i10 = getBundleForError().getInt("webViewErrorCode");
        String string = getBundleForError().getString("webViewErrorDescription");
        if (string == null) {
            string = "   ";
        }
        String str = string;
        int i11 = getBundleForError().getInt(SprintAnalyticsParams.ERROR_TYPE);
        String strMyMyVU = getPhoenixContainerData().myMyVU();
        if (strMyMyVU == null) {
            strMyMyVU = "";
        }
        return new PhoenixRetryModel(i10, str, String.valueOf(i11), strMyMyVU, false, 16, null);
    }

    public final ZKBAd getFinishActivity() {
        return this.finishActivity;
    }

    public final AfGFIA getGetConsentDataForMerchant() {
        return (AfGFIA) this.getConsentDataForMerchant.getValue();
    }

    public final ZKBAd getHideLogoutButton() {
        return this.hideLogoutButton;
    }

    public final ZKBAd getInternalBridgeCall() {
        return (ZKBAd) this.internalBridgeCall.getValue();
    }

    /* JADX INFO: renamed from: getLastFetchedAppData$phoenix_release, reason: from getter */
    public final AppData getLastFetchedAppData() {
        return this.lastFetchedAppData;
    }

    public final String getLastUsedPluginActionName() {
        return this.lastUsedPluginActionName;
    }

    public final AppData getLaunchAppDataValidated() {
        return getAppDataValidated(getAppData());
    }

    public final ZKBAd getLoadAppConfigScript() {
        return this.loadAppConfigScript;
    }

    public final ZKBAd getLoadStartTimeScripts() {
        return this.loadStartTimeScripts;
    }

    public final ZKBAd getLoadUrlDataInWebView() {
        return (ZKBAd) this.loadUrlDataInWebView.getValue();
    }

    public final ZKBAd getLoadingState() {
        return (ZKBAd) this.loadingState.getValue();
    }

    public final ZKBAd getMediaPlaybackRequiresUserGesture() {
        return this.mediaPlaybackRequiresUserGesture;
    }

    public final ZKBAd getOkClicked() {
        return this.okClicked;
    }

    public final net.one97.paytm.phoenix.N1vNRFSd getPhoenixContainerAnalytics$phoenix_release() {
        return (net.one97.paytm.phoenix.N1vNRFSd) this.phoenixContainerAnalytics.getValue();
    }

    public final Yi.O5Z56VT6.MY3jR getPhoenixContainerData() {
        return getPhoenixContainerMediator$phoenix_release().q1ORKN();
    }

    public final net.one97.paytm.phoenix.domainLayer.RFQ3AA8 getPhoenixContainerMediator$phoenix_release() {
        return (net.one97.paytm.phoenix.domainLayer.RFQ3AA8) this.phoenixContainerMediator.getValue();
    }

    public final Yi.O5Z56VT6 getPhoenixContainerRepository() {
        return this.phoenixContainerRepository;
    }

    public final PhoenixLaunchAnalytics getPhoenixLaunchAnalytics() {
        return (PhoenixLaunchAnalytics) this.phoenixLaunchAnalytics.getValue();
    }

    public final net.one97.paytm.phoenix.domainLayer.N1vNRFSd getPhoenixLoadingUseCase() {
        return getPhoenixContainerMediator$phoenix_release().oZ7qYn();
    }

    public final ZKBAd getPopWindowCalled() {
        return this.popWindowCalled;
    }

    public final ZKBAd getProceedToErrorBottomSheet() {
        return (ZKBAd) this.proceedToErrorBottomSheet.getValue();
    }

    public final ZKBAd getPushNewContainer() {
        return this.pushNewContainer;
    }

    public final ZKBAd getRedirectToExternalBrowser() {
        return (ZKBAd) this.redirectToExternalBrowser.getValue();
    }

    public final ZKBAd getReloadLandingUrl() {
        return this.reloadLandingUrl;
    }

    public final AppData getRetryAppDataValidated() {
        return getAppDataValidated(getAppDataForRetry());
    }

    public final ZKBAd getRetryClicked() {
        return (ZKBAd) this.retryClicked.getValue();
    }

    public final ZKBAd getShowDomainControlDialog() {
        return this.showDomainControlDialog;
    }

    public final AfGFIA getShowStatusBar() {
        return (AfGFIA) this.showStatusBar.getValue();
    }

    public final ZKBAd getStartErrorActivity() {
        return (ZKBAd) this.startErrorActivity.getValue();
    }

    public final Bundle getStartUpParamBundle() {
        return getPhoenixContainerMediator$phoenix_release().yxejkub();
    }

    public final ZKBAd getSwitchMobileNetworkRequest() {
        return (ZKBAd) this.switchMobileNetworkRequest.getValue();
    }

    public final ZKBAd getSystemUiChangeListener() {
        return (ZKBAd) this.systemUiChangeListener.getValue();
    }

    public final kotlinx.coroutines.flow.HicDZW getTitleBarEvents() {
        return (kotlinx.coroutines.flow.HicDZW) this.titleBarEvents.getValue();
    }

    public final net.one97.paytm.phoenix.domainLayer.XbU7b getTitleBarUseCase() {
        return getPhoenixContainerMediator$phoenix_release().r5PETn();
    }

    public final ZKBAd getToastText() {
        return this.toastText;
    }

    public final ZKBAd getWebPdfJob() {
        return (ZKBAd) this.webPdfJob.getValue();
    }

    public final void handleBackButton$phoenix_release(PhoenixRetryModel retryModel) {
        Intrinsics.checkNotNullParameter(retryModel, "retryModel");
        if (isContainerTypeFragment$phoenix_release() && !isLandingPage$phoenix_release$default(this, null, null, 3, null) && isContainerTypeNonFullScreenFragment$phoenix_release()) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "This is a fragment and not a landing page so reload the landing url");
            reloadLandingURL();
        } else {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "This is a activity, call back press on activity");
            activityOnBackPress(retryModel);
        }
    }

    public final void invokeBridgeInternally(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getPhoenixContainerMediator$phoenix_release().cNOKsX(event);
    }

    public final boolean isContainerTypeFragment$phoenix_release() {
        return Si.MY3jR.zPJpxWz(getPhoenixContainerData().aNB31q());
    }

    public final boolean isContainerTypeNonFullScreenFragment$phoenix_release() {
        return getPhoenixContainerData().aNB31q() == ContainerType.FRAGMENT;
    }

    public final boolean isLandingPage$phoenix_release(String landingUrl, String currentUrl) {
        String strRemoveTrailingSlash = removeTrailingSlash(landingUrl);
        String strRemoveTrailingSlash2 = removeTrailingSlash(currentUrl);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixViewModel", "isLandingPage firstUrl " + landingUrl);
        ycaGN.eszJ2B0a("PhoenixViewModel", "isLandingPage secondUrl " + currentUrl);
        return Intrinsics.areEqual(strRemoveTrailingSlash, strRemoveTrailingSlash2);
    }

    public final void okButtonClicked(String url) {
        getPhoenixContainerMediator$phoenix_release().u4hrVG5i(url);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        getPhoenixContainerMediator$phoenix_release().gOqrBax().removeObserver(this.bridgeAnalyticsObserver);
        getPhoenixContainerMediator$phoenix_release().pXVfQS().removeObserver(this.lastUsedPluginActionNameObserver);
    }

    public final void onRetryClicked(PhoenixRetryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getPhoenixContainerMediator$phoenix_release().aB0u11(model);
    }

    public final void proceedToErrorBottomSheetNoSelectedPulseEvent(net.one97.paytm.phoenix.analytics.RFQ3AA8 errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        getPhoenixLaunchAnalytics().d3penA(errorData);
    }

    public final void proceedToErrorBottomSheetPulseEvent(net.one97.paytm.phoenix.analytics.RFQ3AA8 errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        getPhoenixLaunchAnalytics().ceTXybVl(errorData);
    }

    public final void proceedToErrorBottomSheetYesSelectedPulseEvent(net.one97.paytm.phoenix.analytics.RFQ3AA8 errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        getPhoenixLaunchAnalytics().f4bPf(errorData);
    }

    public final AppData proceedWithAppDataValid(AppData.AppDataValid appData) {
        Intrinsics.checkNotNullParameter(appData, "appData");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), "proceedWithAppDataValid: App data validated via provider");
        ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), "proceedWithAppDataValid: Updating app data bundle");
        updateAppDataBundle(appData.getBundleData());
        ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), "proceedWithAppDataValid: Performing security checks");
        p022aj.XbU7b xbU7bPerformSecurityChecks = performSecurityChecks();
        if (xbU7bPerformSecurityChecks instanceof aj.XbU7b.AAnYcst) {
            ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), "proceedWithAppDataValid: Security checks passed successfully");
            return appData;
        }
        if (!(xbU7bPerformSecurityChecks instanceof aj.XbU7b.MY3jR)) {
            ycaGN.aXYSYCVY(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), "proceedWithAppDataValid: Unknown security response");
            return new AppData.AppDataInvalid(0, "", null);
        }
        aj.XbU7b.MY3jR mY3jR = (aj.XbU7b.MY3jR) xbU7bPerformSecurityChecks;
        ycaGN.aXYSYCVY(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), "proceedWithAppDataValid: Security checks failed errorType=" + mY3jR.aXYSYCVY() + " errorMessage=" + mY3jR.eszJ2B0a());
        return new AppData.AppDataInvalid(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a(), null);
    }

    public final void publishErrorScreenShownEvent(Integer errorCode) {
        getPhoenixContainerMediator$phoenix_release().pfHToxF(errorCode);
    }

    public final void pushBridgeAnalytics() {
        if (this.bridgeAnalyticsList.size() > 0) {
            new net.one97.paytm.phoenix.util.RFQ3AA8().osx7Pl0E(this.bridgeAnalyticsList, getPhoenixContainerData());
        }
    }

    public final void pushPhoenixContainerSslErrorUrlSetToHawkeyeInBatch() {
        getPhoenixContainerAnalytics$phoenix_release().zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null))));
    }

    public final void pushSwitchMobileNetworkHawkeye(String outcome, String durationElapsed) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(durationElapsed, "durationElapsed");
        YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[hawkeye] ViewModel pushSwitchMobileNetworkHawkeye outcome=" + outcome + " durationMs=" + durationElapsed);
        getPhoenixContainerAnalytics$phoenix_release().osx7Pl0E(outcome, durationElapsed);
    }

    public final void reloadLandingURL() {
        getPhoenixContainerMediator$phoenix_release().pv6OM();
    }

    public final void sendCallBackToActivity$phoenix_release(PhoenixRetryModel retryModel) {
        Intrinsics.checkNotNullParameter(retryModel, "retryModel");
        if (isContainerTypeFragment$phoenix_release()) {
            if (this.lastFetchedAppData instanceof AppData.AppDataInvalid) {
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "Invalid app data — skip retry callback for fragment container to avoid loader loop");
            } else {
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixErrorScreenFragment", "This is a fragment, send call back to activity in case of error to notify the vertical");
                onRetryClicked(retryModel);
            }
        }
    }

    public final void sendSkipErrorScreenPhoenixPop(net.one97.paytm.phoenix.error.MY3jR errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        net.one97.paytm.phoenix.analytics.RFQ3AA8 rfq3aa8 = new net.one97.paytm.phoenix.analytics.RFQ3AA8(PhoenixCommonUtils.eszJ2B0a.c1pvtY(errorData.eszJ2B0a()));
        rfq3aa8.q1ORKN(errorData.eLbhX59K());
        rfq3aa8.uTIfLNK0(errorData.zDWsfFRp());
        rfq3aa8.qLLw0g(true);
        getPhoenixLaunchAnalytics().jdF33N(rfq3aa8);
    }

    public final void setBackButtonEnabled(boolean enabled) {
        getPhoenixContainerMediator$phoenix_release().o2Yc6s8(enabled);
    }

    public final void setErrorCase(boolean b10) {
        getPhoenixContainerMediator$phoenix_release().cSo0B(b10);
    }

    public final void setLastFetchedAppData$phoenix_release(AppData appData) {
        this.lastFetchedAppData = appData;
    }

    public final void setLastUsedPluginActionName(String str) {
        this.lastUsedPluginActionName = str;
    }

    public final void setPhoenixUiConfig(PhoenixUiConfig phoenixUiConfig) {
        Intrinsics.checkNotNullParameter(phoenixUiConfig, "phoenixUiConfig");
        this.phoenixContainerRepository.owktvLvb(phoenixUiConfig);
    }

    public final void setTitleBarImageViaProvider(int reqWidth, int reqHeight, String imageUrl, AppCompatImageView verticalIvToolbarLogo) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(verticalIvToolbarLogo, "verticalIvToolbarLogo");
        getPhoenixTitleBarUseCase().zDWsfFRp(reqWidth, reqHeight, imageUrl, verticalIvToolbarLogo);
    }

    public final void setUpTitleBar() {
        getPhoenixTitleBarUseCase().ivfTYNl();
    }

    public final boolean shouldSkipErrorScreenPhoenixPop() {
        if (!getPhoenixContainerMediator$phoenix_release().q1ORKN().tV9jQB5()) {
            return false;
        }
        Boolean boolPIeOLUO0 = getPhoenixContainerMediator$phoenix_release().q1ORKN().pIeOLUO0();
        return !(boolPIeOLUO0 != null ? boolPIeOLUO0.booleanValue() : true);
    }

    public final void startErrorScreenActivity(net.one97.paytm.phoenix.error.MY3jR error) {
        Intrinsics.checkNotNullParameter(error, "error");
        getPhoenixContainerMediator$phoenix_release().zDWsfFRp(error);
    }

    public final void startLoaderOnContainerLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPhoenixLoadingUseCase().jAM6dcNA(context);
    }

    public final void startLoading(PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
        Intrinsics.checkNotNullParameter(phoenixLoaderUIConfig, "phoenixLoaderUIConfig");
        getPhoenixContainerMediator$phoenix_release().eLbhX59K(phoenixLoaderUIConfig);
    }

    public final void stopLoaderTimer() {
        getPhoenixContainerMediator$phoenix_release().wtGiK9b();
    }

    public final void stopLoading() {
        getPhoenixContainerMediator$phoenix_release().egsKh();
    }

    public final void updateContainerLandingUrl(String url) {
        getPhoenixContainerMediator$phoenix_release().bJd1xA(url);
    }

    public final Bundle getBundleForError(net.one97.paytm.phoenix.error.MY3jR errorData) {
        if (errorData != null) {
            if (errorData.eLbhX59K() != null) {
                getBundleForError().putInt("webViewErrorCode", errorData.eLbhX59K().intValue());
            }
            if (errorData.zDWsfFRp() != null) {
                getBundleForError().putString("webViewErrorDescription", errorData.zDWsfFRp());
            }
            getBundleForError().remove(SprintAnalyticsParams.ERROR_TYPE);
            getBundleForError().putInt(SprintAnalyticsParams.ERROR_TYPE, errorData.eszJ2B0a());
        }
        getBundleForError().putParcelable("phoenixLaunchAnalytics", getPhoenixLaunchAnalytics());
        return getBundleForError();
    }

    public final void containerLaunchBundleCleanUp$phoenix_release() {
    }
}
