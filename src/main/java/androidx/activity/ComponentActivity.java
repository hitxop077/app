package androidx.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.CWlPQz9u;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.ROakya;
import androidx.lifecycle.VX4rr;
import androidx.lifecycle.VaiTyLF;
import androidx.lifecycle.ZTkvew3;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 Ü\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\u00022\u00020\t2\u00020\n2\u00020\u00022\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u000e:\nÝ\u0001Þ\u0001ß\u0001à\u0001á\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010B\u0013\b\u0017\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0014H\u0015¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00162\b\b\u0001\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u0019\u0010\u001f\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\u001f\u0010\"J#\u0010\u001f\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b\u001f\u0010%J#\u0010&\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0016H\u0017¢\u0006\u0004\b'\u0010\u0010J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b/\u0010.J)\u00104\u001a\u0002032\u0006\u00100\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0002032\u0006\u00100\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u0002032\u0006\u00100\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>2\u0006\u0010B\u001a\u00020\u0003H\u0016¢\u0006\u0004\b@\u0010CJ'\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010E\u001a\u00020DH\u0017¢\u0006\u0004\b@\u0010FJ\u0017\u0010G\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bG\u0010AJ\u000f\u0010H\u001a\u00020\u0016H\u0016¢\u0006\u0004\bH\u0010\u0010J\u000f\u0010I\u001a\u00020\u0016H\u0017¢\u0006\u0004\bI\u0010\u0010J\u001f\u0010M\u001a\u00020\u00162\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u0011H\u0017¢\u0006\u0004\bM\u0010NJ)\u0010M\u001a\u00020\u00162\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00112\b\u0010O\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\bM\u0010PJA\u0010V\u001a\u00020\u00162\u0006\u0010K\u001a\u00020Q2\u0006\u0010L\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010J2\u0006\u0010S\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\u0011H\u0017¢\u0006\u0004\bV\u0010WJK\u0010V\u001a\u00020\u00162\u0006\u0010K\u001a\u00020Q2\u0006\u0010L\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010J2\u0006\u0010S\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\u00112\b\u0010O\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\bV\u0010XJ)\u0010[\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010JH\u0015¢\u0006\u0004\b[\u0010\\J-\u0010b\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00112\f\u0010_\u001a\b\u0012\u0004\u0012\u00020^0]2\u0006\u0010a\u001a\u00020`H\u0017¢\u0006\u0004\bb\u0010cJI\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000l\"\u0004\b\u0000\u0010d\"\u0004\b\u0001\u0010e2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010f2\u0006\u0010i\u001a\u00020h2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j¢\u0006\u0004\bm\u0010nJA\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000l\"\u0004\b\u0000\u0010d\"\u0004\b\u0001\u0010e2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010f2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j¢\u0006\u0004\bm\u0010oJ\u0017\u0010r\u001a\u00020\u00162\u0006\u0010q\u001a\u00020pH\u0017¢\u0006\u0004\br\u0010sJ\u001b\u0010u\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020p0t¢\u0006\u0004\bu\u0010vJ\u001b\u0010w\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020p0t¢\u0006\u0004\bw\u0010vJ\u0017\u0010y\u001a\u00020\u00162\u0006\u0010x\u001a\u00020\u0011H\u0017¢\u0006\u0004\by\u0010\u0013J\u001b\u0010z\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110t¢\u0006\u0004\bz\u0010vJ\u001b\u0010{\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110t¢\u0006\u0004\b{\u0010vJ\u0017\u0010|\u001a\u00020\u00162\u0006\u0010K\u001a\u00020JH\u0015¢\u0006\u0004\b|\u0010}J\u001b\u0010~\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020J0t¢\u0006\u0004\b~\u0010vJ\u001b\u0010\u007f\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020J0t¢\u0006\u0004\b\u007f\u0010vJ\u001b\u0010\u0081\u0001\u001a\u00020\u00162\u0007\u0010\u0080\u0001\u001a\u000203H\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010\u0081\u0001\u001a\u00020\u00162\u0007\u0010\u0080\u0001\u001a\u0002032\u0006\u0010q\u001a\u00020pH\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0083\u0001J\u001e\u0010\u0085\u0001\u001a\u00020\u00162\r\u0010,\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010t¢\u0006\u0005\b\u0085\u0001\u0010vJ\u001e\u0010\u0086\u0001\u001a\u00020\u00162\r\u0010,\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010t¢\u0006\u0005\b\u0086\u0001\u0010vJ\u001b\u0010\u0088\u0001\u001a\u00020\u00162\u0007\u0010\u0087\u0001\u001a\u000203H\u0017¢\u0006\u0006\b\u0088\u0001\u0010\u0082\u0001J#\u0010\u0088\u0001\u001a\u00020\u00162\u0007\u0010\u0087\u0001\u001a\u0002032\u0006\u0010q\u001a\u00020pH\u0017¢\u0006\u0006\b\u0088\u0001\u0010\u0083\u0001J\u001e\u0010\u008a\u0001\u001a\u00020\u00162\r\u0010,\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010t¢\u0006\u0005\b\u008a\u0001\u0010vJ\u001e\u0010\u008b\u0001\u001a\u00020\u00162\r\u0010,\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010t¢\u0006\u0005\b\u008b\u0001\u0010vJ\u0011\u0010\u008c\u0001\u001a\u00020\u0016H\u0015¢\u0006\u0005\b\u008c\u0001\u0010\u0010J\u0019\u0010\u008e\u0001\u001a\u00020\u00162\u0007\u0010,\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u00020\u00162\u0007\u0010,\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u008f\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0010J\u0011\u0010\u0092\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0010J\u001c\u0010\u0095\u0001\u001a\u00020\u00162\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0003¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0013\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001f\u0010¡\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b¡\u0001\u0010¢\u0001\u0012\u0005\b£\u0001\u0010\u0010R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010§\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R!\u0010®\u0001\u001a\u00030©\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010dR\u0018\u0010°\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001c\u0010²\u0001\u001a\u00020h8\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R$\u0010·\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0t0¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R$\u0010¹\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110t0¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010¸\u0001R$\u0010º\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0t0¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010¸\u0001R%\u0010»\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u00010t0¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¸\u0001R%\u0010¼\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u00010t0¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010¸\u0001R\u001f\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¸\u0001R\u0019\u0010¾\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010À\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¿\u0001R!\u0010Å\u0001\u001a\u00030Á\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010«\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R(\u0010Ê\u0001\u001a\u00030\u0093\u00018FX\u0086\u0084\u0002¢\u0006\u0017\n\u0006\bÆ\u0001\u0010«\u0001\u0012\u0005\bÉ\u0001\u0010\u0010\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00028WX\u0096\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u001cR\u0018\u0010Ð\u0001\u001a\u00030Í\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ó\u0001\u001a\u00030¤\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010×\u0001\u001a\u00030Ô\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0015\u0010Û\u0001\u001a\u00030Ø\u00018F¢\u0006\b\u001a\u0006\bÙ\u0001\u0010Ú\u0001¨\u0006â\u0001"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/core/app/ComponentActivity;", "", "Landroidx/lifecycle/RkdvoZ;", "Landroidx/lifecycle/VaiTyLF;", "Landroidx/lifecycle/SFMiYa;", "Lsw8h7mi/JQAVH;", "Landroidx/activity/RNKsLmd;", "Lby9d0b1/N1vNRFSd;", "Lfc6oya3h/N1vNRFSd;", "Lfc6oya3h/XbU7b;", "Lypmo8tp/XR9Xco;", "Lypmo8tp/H8UuVVi;", "Landroidx/core/view/H8UuVVi;", "Landroidx/activity/GMtmhHQ;", "<init>", "()V", "", "contentLayoutId", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "onRetainCustomNonConfigurationInstance", "layoutResID", "setContentView", "Landroid/view/View;", SFConstants.VIEW, "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "initializeViewTreeOwners", "Landroid/content/Context;", "peekAvailableContext", "()Landroid/content/Context;", "Lyyp6zw/AAnYcst;", "listener", "addOnContextAvailableListener", "(Lyyp6zw/AAnYcst;)V", "removeOnContextAvailableListener", "featureId", "Landroid/view/Menu;", "menu", "", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "Landroidx/core/view/AliKj1I;", "provider", "addMenuProvider", "(Landroidx/core/view/AliKj1I;)V", "owner", "(Landroidx/core/view/AliKj1I;Landroidx/lifecycle/RkdvoZ;)V", "Landroidx/lifecycle/VI3TfJlk$AAnYcst;", "state", "(Landroidx/core/view/AliKj1I;Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$AAnYcst;)V", "removeMenuProvider", "invalidateMenu", "onBackPressed", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, CJRWalletConstants.REQUEST_CODE, "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "I", "O", "Lbvyou/MY3jR;", "contract", "Lby9d0b1/LNd998w;", "registry", "Lby9d0b1/MY3jR;", "callback", "Lby9d0b1/AAnYcst;", "registerForActivityResult", "(Lbvyou/MY3jR;Lby9d0b1/LNd998w;Lby9d0b1/MY3jR;)Lby9d0b1/AAnYcst;", "(Lbvyou/MY3jR;Lby9d0b1/MY3jR;)Lby9d0b1/AAnYcst;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lwodoxfe/MY3jR;", "addOnConfigurationChangedListener", "(Lwodoxfe/MY3jR;)V", "removeOnConfigurationChangedListener", "level", "onTrimMemory", "addOnTrimMemoryListener", "removeOnTrimMemoryListener", "onNewIntent", "(Landroid/content/Intent;)V", "addOnNewIntentListener", "removeOnNewIntentListener", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "Lypmo8tp/VI3TfJlk;", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Lypmo8tp/IMpOqqn;", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener", "onUserLeaveHint", "Ljava/lang/Runnable;", "addOnUserLeaveHintListener", "(Ljava/lang/Runnable;)V", "removeOnUserLeaveHintListener", "reportFullyDrawn", "ewis9", "Landroidx/activity/EY5bX;", "dispatcher", "sjlceay", "(Landroidx/activity/EY5bX;)V", "Landroidx/activity/ComponentActivity$N1vNRFSd;", "b1ka9", "()Landroidx/activity/ComponentActivity$N1vNRFSd;", "Lyyp6zw/MY3jR;", "contextAwareHelper", "Lyyp6zw/MY3jR;", "Landroidx/core/view/IMpOqqn;", "menuHostHelper", "Landroidx/core/view/IMpOqqn;", "Lsw8h7mi/HicDZW;", "savedStateRegistryController", "Lsw8h7mi/HicDZW;", "getSavedStateRegistryController$annotations", "Landroidx/lifecycle/PNhZ1c;", "_viewModelStore", "Landroidx/lifecycle/PNhZ1c;", "reportFullyDrawnExecutor", "Landroidx/activity/ComponentActivity$N1vNRFSd;", "Landroidx/activity/ItX6BnZf;", "fullyDrawnReporter$delegate", "Lkotlin/Lazy;", "getFullyDrawnReporter", "()Landroidx/activity/ItX6BnZf;", "fullyDrawnReporter", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Ljava/util/concurrent/atomic/AtomicInteger;", "activityResultRegistry", "Lby9d0b1/LNd998w;", "getActivityResultRegistry", "()Lby9d0b1/LNd998w;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onTrimMemoryListeners", "onNewIntentListeners", "onMultiWindowModeChangedListeners", "onPictureInPictureModeChangedListeners", "onUserLeaveHintListeners", "dispatchingOnMultiWindowModeChanged", "Z", "dispatchingOnPictureInPictureModeChanged", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "defaultViewModelProviderFactory$delegate", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "defaultViewModelProviderFactory", "onBackPressedDispatcher$delegate", "getOnBackPressedDispatcher", "()Landroidx/activity/EY5bX;", "getOnBackPressedDispatcher$annotations", "onBackPressedDispatcher", "getLastCustomNonConfigurationInstance", "lastCustomNonConfigurationInstance", "Landroidx/lifecycle/VI3TfJlk;", "getLifecycle", "()Landroidx/lifecycle/VI3TfJlk;", "lifecycle", "getViewModelStore", "()Landroidx/lifecycle/PNhZ1c;", "viewModelStore", "Lgiothpj5/MY3jR;", "getDefaultViewModelCreationExtras", "()Lgiothpj5/MY3jR;", "defaultViewModelCreationExtras", "Lsw8h7mi/W7Cnq5;", "getSavedStateRegistry", "()Lsw8h7mi/W7Cnq5;", "savedStateRegistry", "Companion", "AAnYcst", "RFQ3AA8", "LNd998w", "N1vNRFSd", "XbU7b", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ComponentActivity extends androidx.core.app.ComponentActivity implements androidx.lifecycle.RkdvoZ, VaiTyLF, androidx.lifecycle.SFMiYa, sw8h7mi.JQAVH, RNKsLmd, by9d0b1.N1vNRFSd, fc6oya3h.N1vNRFSd, fc6oya3h.XbU7b, ypmo8tp.XR9Xco, ypmo8tp.H8UuVVi, androidx.core.view.H8UuVVi, GMtmhHQ {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final RFQ3AA8 Companion = new RFQ3AA8(null);
    private PNhZ1c _viewModelStore;
    private final by9d0b1.LNd998w activityResultRegistry;
    private int contentLayoutId;
    private final yyp6zw.MY3jR contextAwareHelper;

    /* JADX INFO: renamed from: defaultViewModelProviderFactory$delegate, reason: from kotlin metadata */
    private final Lazy defaultViewModelProviderFactory;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;

    /* JADX INFO: renamed from: fullyDrawnReporter$delegate, reason: from kotlin metadata */
    private final Lazy fullyDrawnReporter;
    private final androidx.core.view.IMpOqqn menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;

    /* JADX INFO: renamed from: onBackPressedDispatcher$delegate, reason: from kotlin metadata */
    private final Lazy onBackPressedDispatcher;
    private final CopyOnWriteArrayList<wodoxfe.MY3jR> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<wodoxfe.MY3jR> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<wodoxfe.MY3jR> onNewIntentListeners;
    private final CopyOnWriteArrayList<wodoxfe.MY3jR> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<wodoxfe.MY3jR> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final N1vNRFSd reportFullyDrawnExecutor;
    private final sw8h7mi.HicDZW savedStateRegistryController;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public final OnBackInvokedDispatcher eszJ2B0a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        public GU39Hcg() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final VX4rr invoke() {
            Application application = ComponentActivity.this.getApplication();
            ComponentActivity componentActivity = ComponentActivity.this;
            return new VX4rr(application, componentActivity, componentActivity.getIntent() != null ? ComponentActivity.this.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ ComponentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ComponentActivity componentActivity) {
                super(0);
                this.this$0 = componentActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2invoke() {
                this.this$0.reportFullyDrawn();
            }
        }

        public HicDZW() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ItX6BnZf invoke() {
            return new ItX6BnZf(ComponentActivity.this.reportFullyDrawnExecutor, new MY3jR(ComponentActivity.this));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        public JQAVH() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ComponentActivity componentActivity) {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!Intrinsics.areEqual(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            } catch (NullPointerException e11) {
                if (!Intrinsics.areEqual(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e11;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final EY5bX invoke() {
            final ComponentActivity componentActivity = ComponentActivity.this;
            final EY5bX eY5bX = new EY5bX(new Runnable() { // from class: androidx.activity.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    ComponentActivity.JQAVH.invoke$lambda$0(componentActivity);
                }
            });
            final ComponentActivity componentActivity2 = ComponentActivity.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.SFMiYa
                        @Override // java.lang.Runnable
                        public final void run() {
                            ComponentActivity.access$addObserverForBackInvoker(componentActivity2, eY5bX);
                        }
                    });
                    return eY5bX;
                }
                componentActivity2.sjlceay(eY5bX);
            }
            return eY5bX;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public PNhZ1c aXYSYCVY;
        public Object eszJ2B0a;

        public final PNhZ1c aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(Object obj) {
            this.eszJ2B0a = obj;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final void zDWsfFRp(PNhZ1c pNhZ1c) {
            this.aXYSYCVY = pNhZ1c;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.XR9Xco {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            ComponentActivity.this.ewis9();
            ComponentActivity.this.getLifecycle().zDWsfFRp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd extends Executor {
        void egsKh(View view);

        void wZvYQ();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends by9d0b1.LNd998w {
        public W7Cnq5() {
        }

        public static final void oyaOvpOs(W7Cnq5 w7Cnq5, int i10, IntentSender.SendIntentException sendIntentException) {
            w7Cnq5.ivfTYNl(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        public static final void rtsRj(W7Cnq5 w7Cnq5, int i10, bvyou.MY3jR.C0774MY3jR c0774MY3jR) {
            w7Cnq5.osx7Pl0E(i10, c0774MY3jR.eszJ2B0a());
        }

        @Override // by9d0b1.LNd998w
        public void rjljd6i(final int i10, bvyou.MY3jR contract, Object obj, ypmo8tp.N1vNRFSd n1vNRFSd) {
            Bundle bundleELbhX59K;
            final int i11;
            Intrinsics.checkNotNullParameter(contract, "contract");
            ComponentActivity componentActivity = ComponentActivity.this;
            final bvyou.MY3jR.C0774MY3jR c0774MY3jRAXYSYCVY = contract.aXYSYCVY(componentActivity, obj);
            if (c0774MY3jRAXYSYCVY != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.W7Cnq5.rtsRj(this.njNibPNp, i10, c0774MY3jRAXYSYCVY);
                    }
                });
                return;
            }
            Intent intentEszJ2B0a = contract.eszJ2B0a(componentActivity, obj);
            if (intentEszJ2B0a.getExtras() != null) {
                Bundle extras = intentEszJ2B0a.getExtras();
                Intrinsics.checkNotNull(extras);
                if (extras.getClassLoader() == null) {
                    intentEszJ2B0a.setExtrasClassLoader(componentActivity.getClassLoader());
                }
            }
            if (intentEszJ2B0a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleELbhX59K = intentEszJ2B0a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentEszJ2B0a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleELbhX59K = n1vNRFSd != null ? n1vNRFSd.eLbhX59K() : null;
            }
            Bundle bundle = bundleELbhX59K;
            if (Intrinsics.areEqual("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentEszJ2B0a.getAction())) {
                String[] stringArrayExtra = intentEszJ2B0a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                ypmo8tp.AAnYcst.c1pvtY(componentActivity, stringArrayExtra, i10);
                return;
            }
            if (!Intrinsics.areEqual("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentEszJ2B0a.getAction())) {
                ypmo8tp.AAnYcst.nyeBEo(componentActivity, intentEszJ2B0a, i10, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentEszJ2B0a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                Intrinsics.checkNotNull(intentSenderRequest);
                i11 = i10;
                try {
                    ypmo8tp.AAnYcst.wtGiK9b(componentActivity, intentSenderRequest.getIntentSender(), i11, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    final IntentSender.SendIntentException sendIntentException = e;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.Bv3FS
                        @Override // java.lang.Runnable
                        public final void run() {
                            ComponentActivity.W7Cnq5.oyaOvpOs(this.njNibPNp, i11, sendIntentException);
                        }
                    });
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i11 = i10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b implements N1vNRFSd, ViewTreeObserver.OnDrawListener, Runnable {
        public boolean gmzPK;
        public final long njNibPNp = SystemClock.uptimeMillis() + ((long) ModuleDescriptor.MODULE_VERSION);
        public Runnable vo5p9AUA;

        public XbU7b() {
        }

        public static final void aXYSYCVY(XbU7b xbU7b) {
            Runnable runnable = xbU7b.vo5p9AUA;
            if (runnable != null) {
                Intrinsics.checkNotNull(runnable);
                runnable.run();
                xbU7b.vo5p9AUA = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.N1vNRFSd
        public void egsKh(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (this.gmzPK) {
                return;
            }
            this.gmzPK = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.vo5p9AUA = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            if (!this.gmzPK) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.XbU7b.aXYSYCVY(this.njNibPNp);
                    }
                });
            } else if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.vo5p9AUA;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.njNibPNp) {
                    this.gmzPK = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.vo5p9AUA = null;
            if (ComponentActivity.this.getFullyDrawnReporter().eLbhX59K()) {
                this.gmzPK = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.N1vNRFSd
        public void wZvYQ() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        this.contextAwareHelper = new yyp6zw.MY3jR();
        this.menuHostHelper = new androidx.core.view.IMpOqqn(new Runnable() { // from class: androidx.activity.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                ComponentActivity.sgsBv(this.njNibPNp);
            }
        });
        sw8h7mi.HicDZW hicDZWAXYSYCVY = sw8h7mi.HicDZW.eLbhX59K.aXYSYCVY(this);
        this.savedStateRegistryController = hicDZWAXYSYCVY;
        this.reportFullyDrawnExecutor = b1ka9();
        this.fullyDrawnReporter = LazyKt.lazy(new HicDZW());
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new W7Cnq5();
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().eszJ2B0a(new androidx.lifecycle.XR9Xco() { // from class: androidx.activity.N1vNRFSd
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                ComponentActivity.e6rmnLZn(this.njNibPNp, rkdvoZ, mY3jR);
            }
        });
        getLifecycle().eszJ2B0a(new androidx.lifecycle.XR9Xco() { // from class: androidx.activity.XbU7b
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                ComponentActivity.pOWyalWZ(this.njNibPNp, rkdvoZ, mY3jR);
            }
        });
        getLifecycle().eszJ2B0a(new MY3jR());
        hicDZWAXYSYCVY.eLbhX59K();
        ZTkvew3.eLbhX59K(this);
        getSavedStateRegistry().eLbhX59K(ACTIVITY_RESULT_TAG, new sw8h7mi.W7Cnq5.AAnYcst() { // from class: androidx.activity.W7Cnq5
            @Override // sw8h7mi.W7Cnq5.AAnYcst
            public final Bundle eszJ2B0a() {
                return ComponentActivity.cSLNcU(this.eszJ2B0a);
            }
        });
        addOnContextAvailableListener(new yyp6zw.AAnYcst() { // from class: androidx.activity.GU39Hcg
            @Override // yyp6zw.AAnYcst
            public final void onContextAvailable(Context context) {
                ComponentActivity.hLnhOuCL(this.eszJ2B0a, context);
            }
        });
        this.defaultViewModelProviderFactory = LazyKt.lazy(new GU39Hcg());
        this.onBackPressedDispatcher = LazyKt.lazy(new JQAVH());
    }

    public static final /* synthetic */ void access$addObserverForBackInvoker(ComponentActivity componentActivity, EY5bX eY5bX) {
        componentActivity.sjlceay(eY5bX);
    }

    public static final Bundle cSLNcU(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        componentActivity.activityResultRegistry.qLLw0g(bundle);
        return bundle;
    }

    public static final void e6rmnLZn(ComponentActivity componentActivity, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Window window;
        View viewPeekDecorView;
        Intrinsics.checkNotNullParameter(rkdvoZ, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP || (window = componentActivity.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    public static final void hLnhOuCL(ComponentActivity componentActivity, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Bundle bundleEszJ2B0a = componentActivity.getSavedStateRegistry().eszJ2B0a(ACTIVITY_RESULT_TAG);
        if (bundleEszJ2B0a != null) {
            componentActivity.activityResultRegistry.zPJpxWz(bundleEszJ2B0a);
        }
    }

    public static final void pOWyalWZ(ComponentActivity componentActivity, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            componentActivity.contextAwareHelper.aXYSYCVY();
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().eszJ2B0a();
            }
            componentActivity.reportFullyDrawnExecutor.wZvYQ();
        }
    }

    public static final void rJf1uA1G(EY5bX eY5bX, ComponentActivity componentActivity, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE) {
            eY5bX.yxejkub(AAnYcst.eszJ2B0a.eszJ2B0a(componentActivity));
        }
    }

    public static final void sgsBv(ComponentActivity componentActivity) {
        componentActivity.invalidateMenu();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        N1vNRFSd n1vNRFSd = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        n1vNRFSd.egsKh(decorView);
        super.addContentView(view, params);
    }

    @Override // androidx.core.view.H8UuVVi
    public void addMenuProvider(androidx.core.view.AliKj1I provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.menuHostHelper.eLbhX59K(provider);
    }

    @Override // fc6oya3h.N1vNRFSd
    public final void addOnConfigurationChangedListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(yyp6zw.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.contextAwareHelper.eszJ2B0a(listener);
    }

    @Override // ypmo8tp.XR9Xco
    public final void addOnMultiWindowModeChangedListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    public final void addOnNewIntentListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    @Override // ypmo8tp.H8UuVVi
    public final void addOnPictureInPictureModeChangedListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // fc6oya3h.XbU7b
    public final void addOnTrimMemoryListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(Runnable listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onUserLeaveHintListeners.add(listener);
    }

    public final N1vNRFSd b1ka9() {
        return new XbU7b();
    }

    public final void ewis9() {
        if (this._viewModelStore == null) {
            LNd998w lNd998w = (LNd998w) getLastNonConfigurationInstance();
            if (lNd998w != null) {
                this._viewModelStore = lNd998w.aXYSYCVY();
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new PNhZ1c();
            }
        }
    }

    @Override // by9d0b1.N1vNRFSd
    public final by9d0b1.LNd998w getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.lifecycle.SFMiYa
    public giothpj5.MY3jR getDefaultViewModelCreationExtras() {
        giothpj5.LNd998w lNd998w = new giothpj5.LNd998w(null, 1, null);
        if (getApplication() != null) {
            giothpj5.MY3jR.RFQ3AA8 rfq3aa8 = KpPYc30.MY3jR.APPLICATION_KEY;
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "application");
            lNd998w.eLbhX59K(rfq3aa8, application);
        }
        lNd998w.eLbhX59K(ZTkvew3.eszJ2B0a, this);
        lNd998w.eLbhX59K(ZTkvew3.aXYSYCVY, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            lNd998w.eLbhX59K(ZTkvew3.eLbhX59K, extras);
        }
        return lNd998w;
    }

    @Override // androidx.lifecycle.SFMiYa
    public KpPYc30.RFQ3AA8 getDefaultViewModelProviderFactory() {
        return (KpPYc30.RFQ3AA8) this.defaultViewModelProviderFactory.getValue();
    }

    public ItX6BnZf getFullyDrawnReporter() {
        return (ItX6BnZf) this.fullyDrawnReporter.getValue();
    }

    @Deprecated(message = "Use a {@link androidx.lifecycle.ViewModel} to store non config state.")
    public Object getLastCustomNonConfigurationInstance() {
        LNd998w lNd998w = (LNd998w) getLastNonConfigurationInstance();
        if (lNd998w != null) {
            return lNd998w.eszJ2B0a();
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.RkdvoZ
    public androidx.lifecycle.VI3TfJlk getLifecycle() {
        return super.getLifecycle();
    }

    @Override // androidx.activity.RNKsLmd
    public final EY5bX getOnBackPressedDispatcher() {
        return (EY5bX) this.onBackPressedDispatcher.getValue();
    }

    @Override // sw8h7mi.JQAVH
    public final sw8h7mi.W7Cnq5 getSavedStateRegistry() {
        return this.savedStateRegistryController.aXYSYCVY();
    }

    @Override // androidx.lifecycle.VaiTyLF
    public PNhZ1c getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ewis9();
        PNhZ1c pNhZ1c = this._viewModelStore;
        Intrinsics.checkNotNull(pNhZ1c);
        return pNhZ1c;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        ROakya.aXYSYCVY(decorView, this);
        View decorView2 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
        CPitRVD.aXYSYCVY(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window.decorView");
        sw8h7mi.SFMiYa.aXYSYCVY(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView4, "window.decorView");
        UvR31Td.aXYSYCVY(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView5, "window.decorView");
        QChIE25g.eszJ2B0a(decorView5, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.activityResultRegistry.ivfTYNl(requestCode, resultCode, data)) {
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the\n      {@link OnBackPressedDispatcher} via {@link #getOnBackPressedDispatcher()}.\n      The OnBackPressedDispatcher controls how back button events are dispatched\n      to one or more {@link OnBackPressedCallback} objects.")
    public void onBackPressed() {
        getOnBackPressedDispatcher().q1ORKN();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<wodoxfe.MY3jR> it2 = this.onConfigurationChangedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(newConfig);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        this.savedStateRegistryController.zDWsfFRp(savedInstanceState);
        this.contextAwareHelper.eLbhX59K(this);
        super.onCreate(savedInstanceState);
        CWlPQz9u.INSTANCE.eLbhX59K(this);
        int i10 = this.contentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int featureId, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onCreatePanelMenu(featureId, menu);
        this.menuHostHelper.osx7Pl0E(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (super.onMenuItemSelected(featureId, item)) {
            return true;
        }
        if (featureId == 0) {
            return this.menuHostHelper.oZ7qYn(item);
        }
        return false;
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in android.app.Activity")
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<wodoxfe.MY3jR> it2 = this.onMultiWindowModeChangedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(new ypmo8tp.VI3TfJlk(isInMultiWindowMode));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Iterator<wodoxfe.MY3jR> it2 = this.onNewIntentListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int featureId, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.menuHostHelper.dUI84(menu);
        super.onPanelClosed(featureId, menu);
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in android.app.Activity")
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<wodoxfe.MY3jR> it2 = this.onPictureInPictureModeChangedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(new ypmo8tp.IMpOqqn(isInPictureInPictureMode));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int featureId, View view, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onPreparePanel(featureId, view, menu);
        this.menuHostHelper.rjljd6i(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (this.activityResultRegistry.ivfTYNl(requestCode, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Deprecated(message = "Use a {@link androidx.lifecycle.ViewModel} to store non config state.")
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        LNd998w lNd998w;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        PNhZ1c pNhZ1cAXYSYCVY = this._viewModelStore;
        if (pNhZ1cAXYSYCVY == null && (lNd998w = (LNd998w) getLastNonConfigurationInstance()) != null) {
            pNhZ1cAXYSYCVY = lNd998w.aXYSYCVY();
        }
        if (pNhZ1cAXYSYCVY == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        LNd998w lNd998w2 = new LNd998w();
        lNd998w2.eLbhX59K(objOnRetainCustomNonConfigurationInstance);
        lNd998w2.zDWsfFRp(pNhZ1cAXYSYCVY);
        return lNd998w2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (getLifecycle() instanceof androidx.lifecycle.PGzD6265) {
            androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
            Intrinsics.checkNotNull(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((androidx.lifecycle.PGzD6265) lifecycle).uYRSwDm(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.ivfTYNl(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Iterator<wodoxfe.MY3jR> it2 = this.onTrimMemoryListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(Integer.valueOf(level));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it2 = this.onUserLeaveHintListeners.iterator();
        while (it2.hasNext()) {
            it2.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.zDWsfFRp();
    }

    public final <I, O> by9d0b1.AAnYcst registerForActivityResult(bvyou.MY3jR contract, by9d0b1.LNd998w registry, by9d0b1.MY3jR callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return registry.q1ORKN("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // androidx.core.view.H8UuVVi
    public void removeMenuProvider(androidx.core.view.AliKj1I provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.menuHostHelper.zPJpxWz(provider);
    }

    @Override // fc6oya3h.N1vNRFSd
    public final void removeOnConfigurationChangedListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    public final void removeOnContextAvailableListener(yyp6zw.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.contextAwareHelper.ivfTYNl(listener);
    }

    @Override // ypmo8tp.XR9Xco
    public final void removeOnMultiWindowModeChangedListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    public final void removeOnNewIntentListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onNewIntentListeners.remove(listener);
    }

    @Override // ypmo8tp.H8UuVVi
    public final void removeOnPictureInPictureModeChangedListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // fc6oya3h.XbU7b
    public final void removeOnTrimMemoryListener(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(Runnable listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (zsspz4.MY3jR.oZ7qYn()) {
                zsspz4.MY3jR.eLbhX59K("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().aXYSYCVY();
        } finally {
            zsspz4.MY3jR.osx7Pl0E();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        initializeViewTreeOwners();
        N1vNRFSd n1vNRFSd = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        n1vNRFSd.egsKh(decorView);
        super.setContentView(layoutResID);
    }

    public final void sjlceay(final EY5bX dispatcher) {
        getLifecycle().eszJ2B0a(new androidx.lifecycle.XR9Xco() { // from class: androidx.activity.HicDZW
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                ComponentActivity.rJf1uA1G(dispatcher, this, rkdvoZ, mY3jR);
            }
        });
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartActivityForResult} object for the {@link ActivityResultContract}.")
    public void startActivityForResult(Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, requestCode);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartIntentSenderForResult} object for the\n      {@link ActivityResultContract}.")
    public void startIntentSenderForResult(IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
    }

    public void addMenuProvider(androidx.core.view.AliKj1I provider, androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.menuHostHelper.zDWsfFRp(provider, owner);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartActivityForResult} object for the {@link ActivityResultContract}.")
    public void startActivityForResult(Intent intent, int requestCode, Bundle options) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, requestCode, options);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartIntentSenderForResult} object for the\n      {@link ActivityResultContract}.")
    public void startIntentSenderForResult(IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, Bundle options) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options);
    }

    public void addMenuProvider(androidx.core.view.AliKj1I provider, androidx.lifecycle.RkdvoZ owner, androidx.lifecycle.VI3TfJlk.AAnYcst state) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(state, "state");
        this.menuHostHelper.ivfTYNl(provider, owner, state);
    }

    public final <I, O> by9d0b1.AAnYcst registerForActivityResult(bvyou.MY3jR contract, by9d0b1.MY3jR callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<wodoxfe.MY3jR> it2 = this.onMultiWindowModeChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new ypmo8tp.VI3TfJlk(isInMultiWindowMode, newConfig));
            }
        } catch (Throwable th2) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<wodoxfe.MY3jR> it2 = this.onPictureInPictureModeChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new ypmo8tp.IMpOqqn(isInPictureInPictureMode, newConfig));
            }
        } catch (Throwable th2) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        N1vNRFSd n1vNRFSd = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        n1vNRFSd.egsKh(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        N1vNRFSd n1vNRFSd = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        n1vNRFSd.egsKh(decorView);
        super.setContentView(view, params);
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    public ComponentActivity(int i10) {
        this();
        this.contentLayoutId = i10;
    }
}
