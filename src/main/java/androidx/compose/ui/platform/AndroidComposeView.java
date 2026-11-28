package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ä\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0002à\u0004\b\u0000\u0018\u0000 \u009a\u00052\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u009b\u0005\u009c\u0005B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001a\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0002\b%H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0001H\u0002¢\u0006\u0004\b*\u0010+J'\u00101\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u00020\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u000e*\u000203H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010\u001eJ%\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020<2\u0006\u0010?\u001a\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010\u001eJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bD\u00106J\u0017\u0010E\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bE\u00106J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u001d\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020FH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020F2\u0006\u0010N\u001a\u00020FH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bQ\u0010IJ\u001d\u0010R\u001a\u00020K2\u0006\u0010J\u001a\u00020FH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bR\u0010MJ1\u0010W\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020F2\u0006\u0010S\u001a\u00020\u00142\u0006\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0002¢\u0006\u0004\bY\u0010IJ\u000f\u0010Z\u001a\u00020\u001cH\u0002¢\u0006\u0004\bZ\u0010\u001eJ\u0017\u0010[\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020FH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u001cH\u0002¢\u0006\u0004\b]\u0010\u001eJ\u000f\u0010^\u001a\u00020\u000eH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\b`\u0010IJ\u0017\u0010a\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\ba\u0010IJ!\u0010d\u001a\u0004\u0018\u00010\u00162\u0006\u0010b\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\u0016H\u0002¢\u0006\u0004\bd\u0010eJ9\u0010l\u001a\u00020i2'\u0010k\u001a#\b\u0001\u0012\u0004\u0012\u00020g\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0h\u0012\u0006\u0012\u0004\u0018\u00010j0f¢\u0006\u0002\b%H\u0096@¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u001c2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020\u001c2\u0006\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bt\u0010uJ-\u0010|\u001a\u00020\u001c2\u0006\u0010v\u001a\u00020n2\u0006\u0010x\u001a\u00020w2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0yH\u0016¢\u0006\u0004\b|\u0010}J\u001a\u0010\u0080\u0001\u001a\u00020\u001c2\u0006\u0010\u007f\u001a\u00020~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J'\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00162\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J$\u0010\u0085\u0001\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J-\u0010\u0088\u0001\u001a\u00020\u001c2\u0007\u0010\u0087\u0001\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010nH\u0014¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u001c2\u0007\u0010\u008a\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u000e2\u0007\u0010G\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\u000e2\u0007\u0010G\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u008f\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u001c2\u0007\u0010\u0091\u0001\u001a\u00020TH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0094\u0001\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0005\b\u0094\u0001\u00106J\u0019\u0010\u0095\u0001\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0005\b\u0095\u0001\u00106J\u000f\u0010\u0096\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0096\u0001\u0010\u001eJ\u0011\u0010\u0097\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u001eJ\"\u0010\u009a\u0001\u001a\u00020\u001c2\u000e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0098\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001d\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J&\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009f\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u009d\u0001\u0010 \u0001J/\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010¡\u0001\u001a\u00020\u00142\u0007\u0010¢\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u009d\u0001\u0010£\u0001J)\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010¦\u0001J2\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009f\u0001\u001a\u00020\u00142\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010§\u0001J#\u0010«\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030¨\u00012\u0007\u0010ª\u0001\u001a\u000203¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u00ad\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030¨\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J$\u0010±\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030¨\u00012\b\u0010°\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001b\u0010´\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b´\u0001\u0010\u008c\u0001J(\u0010·\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\b\u0010¶\u0001\u001a\u00030µ\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b·\u0001\u0010¸\u0001J$\u0010º\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\u0007\u0010¹\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J6\u0010¾\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\u0007\u0010¹\u0001\u001a\u00020\u000e2\u0007\u0010¼\u0001\u001a\u00020\u000e2\u0007\u0010½\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J-\u0010À\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\u0007\u0010¹\u0001\u001a\u00020\u000e2\u0007\u0010¼\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Â\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u000203H\u0016¢\u0006\u0005\bÂ\u0001\u00106J$\u0010Å\u0001\u001a\u00020\u001c2\u0007\u0010Ã\u0001\u001a\u00020\u00142\u0007\u0010Ä\u0001\u001a\u00020\u0014H\u0014¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J>\u0010Ë\u0001\u001a\u00020\u001c2\u0007\u0010Ç\u0001\u001a\u00020\u000e2\u0007\u0010È\u0001\u001a\u00020\u00142\u0007\u0010É\u0001\u001a\u00020\u00142\u0007\u0010Ê\u0001\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0014H\u0014¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001c\u0010Í\u0001\u001a\u00020\u001c2\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\bÍ\u0001\u0010Î\u0001Jr\u0010Ø\u0001\u001a\u00030×\u00012A\u0010Ô\u0001\u001a<\u0012\u0017\u0012\u00150Ï\u0001¢\u0006\u000f\bÐ\u0001\u0012\n\bÑ\u0001\u0012\u0005\b\b(°\u0001\u0012\u0019\u0012\u0017\u0018\u00010Ò\u0001¢\u0006\u000f\bÐ\u0001\u0012\n\bÑ\u0001\u0012\u0005\b\b(Ó\u0001\u0012\u0004\u0012\u00020\u001c0f2\u000e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0098\u00012\n\u0010Ö\u0001\u001a\u0005\u0018\u00010Ò\u0001H\u0016¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u001c\u0010Û\u0001\u001a\u00020\u000e2\b\u0010Ú\u0001\u001a\u00030×\u0001H\u0000¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u0011\u0010Ý\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\bÝ\u0001\u0010\u001eJ\u001a\u0010Þ\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u000203H\u0016¢\u0006\u0005\bÞ\u0001\u00106J \u0010à\u0001\u001a\u00020\u001c2\f\u0010©\u0001\u001a\u00070\u0016j\u0003`ß\u0001H\u0016¢\u0006\u0006\bà\u0001\u0010\u009e\u0001J!\u0010ã\u0001\u001a\u0004\u0018\u00010\f2\b\u0010â\u0001\u001a\u00030á\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001c\u0010å\u0001\u001a\u00020\u001c2\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\bå\u0001\u0010Î\u0001J%\u0010ç\u0001\u001a\u00020\u001c2\b\u0010Ú\u0001\u001a\u00030×\u00012\u0007\u0010æ\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0006\bç\u0001\u0010è\u0001J&\u0010ë\u0001\u001a\u00020\u001c2\u0014\u0010ê\u0001\u001a\u000f\u0012\u0005\u0012\u00030é\u0001\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0013\u0010í\u0001\u001a\u00020\u001cH\u0086@¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0013\u0010ï\u0001\u001a\u00020\u001cH\u0086@¢\u0006\u0006\bï\u0001\u0010î\u0001J\u0011\u0010ð\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\bð\u0001\u0010\u001eJ\u0011\u0010ñ\u0001\u001a\u00020\u001cH\u0014¢\u0006\u0005\bñ\u0001\u0010\u001eJ\u0011\u0010ò\u0001\u001a\u00020\u001cH\u0014¢\u0006\u0005\bò\u0001\u0010\u001eJ%\u0010ô\u0001\u001a\u00020\u001c2\b\u0010s\u001a\u0004\u0018\u00010r2\u0007\u0010ó\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\bô\u0001\u0010õ\u0001J#\u0010ù\u0001\u001a\u00020\u001c2\u000f\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030÷\u00010ö\u0001H\u0016¢\u0006\u0006\bù\u0001\u0010ú\u0001J8\u0010\u0081\u0002\u001a\u00020\u001c2\b\u0010ü\u0001\u001a\u00030û\u00012\b\u0010þ\u0001\u001a\u00030ý\u00012\u0010\u0010\u0080\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ÿ\u00010yH\u0017¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J%\u0010\u0086\u0002\u001a\u00020\u001c2\u0011\u0010\u0085\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0084\u00020\u0083\u0002H\u0017¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002J\u0019\u0010\u0088\u0002\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0016¢\u0006\u0005\b\u0088\u0002\u0010IJ\u0019\u0010\u0089\u0002\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0016¢\u0006\u0005\b\u0089\u0002\u0010IJ\u0019\u0010\u008a\u0002\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008a\u0002\u0010\u0010J\u0019\u0010\u008b\u0002\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008b\u0002\u0010\u0010J \u0010\u008e\u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008c\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\u001f\u0010\u0092\u0002\u001a\u00020\u001c2\b\u0010\u0091\u0002\u001a\u00030\u0090\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002J \u0010\u0095\u0002\u001a\u00030\u008c\u00022\b\u0010\u0094\u0002\u001a\u00030\u008c\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0095\u0002\u0010\u008f\u0002J\u0011\u0010\u0096\u0002\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0096\u0002\u0010_J\u001f\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0099\u00022\b\u0010\u0098\u0002\u001a\u00030\u0097\u0002H\u0016¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J \u0010\u009d\u0002\u001a\u00030\u008c\u00022\b\u0010\u009c\u0002\u001a\u00030\u008c\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u009d\u0002\u0010\u008f\u0002J \u0010\u009e\u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008c\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u009e\u0002\u0010\u008f\u0002J\u001c\u0010¡\u0002\u001a\u00020\u001c2\b\u0010 \u0002\u001a\u00030\u009f\u0002H\u0014¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u001b\u0010¤\u0002\u001a\u00020\u001c2\u0007\u0010£\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0006\b¤\u0002\u0010¥\u0002J\u0019\u0010¦\u0002\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0005\b¦\u0002\u0010IJ\u0019\u0010§\u0002\u001a\u0004\u0018\u00010\u00162\u0006\u0010b\u001a\u00020\u0014¢\u0006\u0005\b§\u0002\u0010\u0018J\u0011\u0010¨\u0002\u001a\u00020\u000eH\u0016¢\u0006\u0005\b¨\u0002\u0010_R \u0010«\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u0019\u0010®\u0002\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R \u0010´\u0002\u001a\u00030¯\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002R5\u0010½\u0002\u001a\u00030µ\u00022\b\u0010¶\u0002\u001a\u00030µ\u00028V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R\u0018\u0010Á\u0002\u001a\u00030¾\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u0018\u0010Å\u0002\u001a\u00030Â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R \u0010Ë\u0002\u001a\u00030Æ\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002R\u0018\u0010Ï\u0002\u001a\u00030Ì\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R1\u0010\t\u001a\u00020\b2\u0007\u0010Ð\u0002\u001a\u00020\b8\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bÑ\u0002\u0010Ò\u0002\u001a\u0006\bÓ\u0002\u0010Ô\u0002\"\u0006\bÕ\u0002\u0010Ö\u0002R \u0010Ü\u0002\u001a\u00030×\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bØ\u0002\u0010Ù\u0002\u001a\u0006\bÚ\u0002\u0010Û\u0002R\u0018\u0010à\u0002\u001a\u00030Ý\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u0018\u0010ä\u0002\u001a\u00030á\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0002\u0010ã\u0002R\u0018\u0010æ\u0002\u001a\u00030á\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0002\u0010ã\u0002R\u0018\u0010ê\u0002\u001a\u00030ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0002\u0010é\u0002R\u001f\u0010ï\u0002\u001a\u0002038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bë\u0002\u0010ì\u0002\u001a\u0006\bí\u0002\u0010î\u0002R \u0010õ\u0002\u001a\u00030ð\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bñ\u0002\u0010ò\u0002\u001a\u0006\bó\u0002\u0010ô\u0002R \u0010û\u0002\u001a\u00030ö\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b÷\u0002\u0010ø\u0002\u001a\u0006\bù\u0002\u0010ú\u0002R\u0018\u0010ÿ\u0002\u001a\u00030ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0002\u0010þ\u0002R*\u0010\u0087\u0003\u001a\u00030\u0080\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0081\u0003\u0010\u0082\u0003\u001a\u0006\b\u0083\u0003\u0010\u0084\u0003\"\u0006\b\u0085\u0003\u0010\u0086\u0003R \u0010\u008d\u0003\u001a\u00030\u0088\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0089\u0003\u0010\u008a\u0003\u001a\u0006\b\u008b\u0003\u0010\u008c\u0003R \u0010\u0093\u0003\u001a\u00030\u008e\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008f\u0003\u0010\u0090\u0003\u001a\u0006\b\u0091\u0003\u0010\u0092\u0003R \u0010\u0099\u0003\u001a\u00030\u0094\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0095\u0003\u0010\u0096\u0003\u001a\u0006\b\u0097\u0003\u0010\u0098\u0003R\u001f\u0010\u009d\u0003\u001a\n\u0012\u0005\u0012\u00030×\u00010\u009a\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u009c\u0003R#\u0010\u009f\u0003\u001a\f\u0012\u0005\u0012\u00030×\u0001\u0018\u00010\u009a\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0003\u0010\u009c\u0003R\u0019\u0010¡\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0003\u0010\u00ad\u0002R\u0019\u0010£\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0003\u0010\u00ad\u0002R\u0018\u0010§\u0003\u001a\u00030¤\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0003\u0010¦\u0003R\u0018\u0010«\u0003\u001a\u00030¨\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0003\u0010ª\u0003R6\u0010±\u0003\u001a\u000f\u0012\u0005\u0012\u00030\u009f\u0002\u0012\u0004\u0012\u00020\u001c0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0003\u0010\u00ad\u0003\u001a\u0006\b®\u0003\u0010¯\u0003\"\u0006\b°\u0003\u0010ì\u0001R\u001a\u0010µ\u0003\u001a\u0005\u0018\u00010²\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0003\u0010´\u0003R\u0019\u0010·\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0003\u0010\u00ad\u0002R \u0010½\u0003\u001a\u00030¸\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¹\u0003\u0010º\u0003\u001a\u0006\b»\u0003\u0010¼\u0003R \u0010Ã\u0003\u001a\u00030¾\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0003\u0010À\u0003\u001a\u0006\bÁ\u0003\u0010Â\u0003R/\u0010È\u0003\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u001e\n\u0006\bÄ\u0003\u0010\u00ad\u0002\u0012\u0005\bÇ\u0003\u0010\u001e\u001a\u0005\bÅ\u0003\u0010_\"\u0006\bÆ\u0003\u0010\u008c\u0001R\u001c\u0010Ì\u0003\u001a\u0005\u0018\u00010É\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0003\u0010Ë\u0003R\u001c\u0010Ð\u0003\u001a\u0005\u0018\u00010Í\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0003\u0010Ï\u0003R\"\u0010Ó\u0003\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÑ\u0003\u0010Ò\u0003R\u0019\u0010Õ\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0003\u0010\u00ad\u0002R\u0018\u0010Ù\u0003\u001a\u00030Ö\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0003\u0010Ø\u0003R \u0010ß\u0003\u001a\u00030Ú\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÛ\u0003\u0010Ü\u0003\u001a\u0006\bÝ\u0003\u0010Þ\u0003R \u0010â\u0003\u001a\u00030à\u00038\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bá\u0003\u0010ª\u0002R\u0018\u0010å\u0003\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0003\u0010ä\u0003R\u001e\u0010è\u0003\u001a\u00030\u0090\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bæ\u0003\u0010ç\u0003R\u001e\u0010ê\u0003\u001a\u00030\u0090\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bé\u0003\u0010ç\u0003R\u001e\u0010ì\u0003\u001a\u00030\u0090\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bë\u0003\u0010ç\u0003R0\u0010ò\u0003\u001a\u00020T8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bí\u0003\u0010ª\u0002\u0012\u0005\bñ\u0003\u0010\u001e\u001a\u0006\bî\u0003\u0010ï\u0003\"\u0006\bð\u0003\u0010\u0093\u0001R\u0019\u0010ô\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0003\u0010\u00ad\u0002R \u0010ö\u0003\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bõ\u0003\u0010ª\u0002R\u0019\u0010ø\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0003\u0010\u00ad\u0002R9\u0010þ\u0003\u001a\u0005\u0018\u00010é\u00012\n\u0010¶\u0002\u001a\u0005\u0018\u00010é\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\bù\u0003\u0010¸\u0002\u001a\u0006\bú\u0003\u0010û\u0003\"\u0006\bü\u0003\u0010ý\u0003R#\u0010\u0082\u0004\u001a\u0005\u0018\u00010é\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÿ\u0003\u0010\u0080\u0004\u001a\u0006\b\u0081\u0004\u0010û\u0003R(\u0010\u0084\u0004\u001a\u0011\u0012\u0005\u0012\u00030é\u0001\u0012\u0004\u0012\u00020\u001c\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0004\u0010\u00ad\u0003R\u0018\u0010\u0088\u0004\u001a\u00030\u0085\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0004\u0010\u0087\u0004R\u0018\u0010\u008c\u0004\u001a\u00030\u0089\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0004\u0010\u008b\u0004R\u0018\u0010\u0090\u0004\u001a\u00030\u008d\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0004\u0010\u008f\u0004R\u0018\u0010\u0094\u0004\u001a\u00030\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0004\u0010\u0093\u0004R \u0010\u009a\u0004\u001a\u00030\u0095\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0004\u0010\u0097\u0004\u001a\u0006\b\u0098\u0004\u0010\u0099\u0004R%\u0010\u009f\u0004\u001a\n\u0012\u0005\u0012\u00030\u009c\u00040\u009b\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\b\u009d\u0004\u0010\u009e\u0004R \u0010¥\u0004\u001a\u00030 \u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0004\u0010¢\u0004\u001a\u0006\b£\u0004\u0010¤\u0004R'\u0010¬\u0004\u001a\u00030¦\u00048\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\b§\u0004\u0010¨\u0004\u0012\u0005\b«\u0004\u0010\u001e\u001a\u0006\b©\u0004\u0010ª\u0004R5\u0010³\u0004\u001a\u00030\u00ad\u00042\b\u0010¶\u0002\u001a\u00030\u00ad\u00048V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\b®\u0004\u0010¸\u0002\u001a\u0006\b¯\u0004\u0010°\u0004\"\u0006\b±\u0004\u0010²\u0004R\u0019\u0010¶\u0004\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0004\u0010µ\u0004R5\u0010£\u0002\u001a\u00030·\u00042\b\u0010¶\u0002\u001a\u00030·\u00048V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\b¸\u0004\u0010¸\u0002\u001a\u0006\b¹\u0004\u0010º\u0004\"\u0006\b»\u0004\u0010¼\u0004R \u0010Â\u0004\u001a\u00030½\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¾\u0004\u0010¿\u0004\u001a\u0006\bÀ\u0004\u0010Á\u0004R\u0018\u0010Æ\u0004\u001a\u00030Ã\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0004\u0010Å\u0004R \u0010Ì\u0004\u001a\u00030Ç\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÈ\u0004\u0010É\u0004\u001a\u0006\bÊ\u0004\u0010Ë\u0004R \u0010Ò\u0004\u001a\u00030Í\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÎ\u0004\u0010Ï\u0004\u001a\u0006\bÐ\u0004\u0010Ñ\u0004R\u001b\u0010Õ\u0004\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0004\u0010Ô\u0004R\u0019\u0010×\u0004\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0004\u0010ª\u0002R\u001f\u0010Û\u0004\u001a\n\u0012\u0005\u0012\u00030×\u00010Ø\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0004\u0010Ú\u0004R'\u0010ß\u0004\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0098\u00010Ü\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0004\u0010Þ\u0004R\u0018\u0010ã\u0004\u001a\u00030à\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0004\u0010â\u0004R\u0018\u0010ç\u0004\u001a\u00030ä\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0004\u0010æ\u0004R\u0019\u0010é\u0004\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0004\u0010\u00ad\u0002R\u001e\u0010ì\u0004\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0004\u0010ë\u0004R\u0018\u0010ð\u0004\u001a\u00030í\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0004\u0010ï\u0004R\u0019\u0010ò\u0004\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0004\u0010\u00ad\u0002R\u001a\u0010ö\u0004\u001a\u0005\u0018\u00010ó\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0004\u0010õ\u0004R \u0010ü\u0004\u001a\u00030÷\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bø\u0004\u0010ù\u0004\u001a\u0006\bú\u0004\u0010û\u0004R\u001c\u0010ÿ\u0004\u001a\u00020\u0014*\u00030\u009f\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bý\u0004\u0010þ\u0004R\u0017\u0010©\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0005\u0010\u0081\u0005R\u0018\u0010\u0085\u0005\u001a\u00030\u0082\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0005\u0010\u0084\u0005R\u001a\u0010ù\u0001\u001a\u0005\u0018\u00010\u0086\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0005\u0010\u0088\u0005R\u0018\u0010\u008b\u0005\u001a\u00030É\u00038@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0089\u0005\u0010\u008a\u0005R\u0017\u0010\u008d\u0005\u001a\u00020T8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0005\u0010ï\u0003R\u0016\u0010\u008f\u0005\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0005\u0010_R\u0018\u0010\u0093\u0005\u001a\u00030\u0090\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0005\u0010\u0092\u0005R\u0018\u0010\u0097\u0005\u001a\u00030\u0094\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0005\u0010\u0096\u0005R\u0016\u0010\u0099\u0005\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0005\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009d\u0005"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Landroidx/compose/ui/node/PNhZ1c;", "Landroidx/compose/ui/platform/Kb9URZ;", "Landroidx/compose/ui/input/pointer/QLaNltKD;", "Landroidx/lifecycle/N1vNRFSd;", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/compose/ui/focus/N1vNRFSd;", "focusDirection", "", "nZaGFW", "(I)Z", "Lfu36n3/HicDZW;", "pv6OM", "()Lfu36n3/HicDZW;", "", "direction", "Landroid/view/View;", "qCP0O", "(I)Landroid/view/View;", "previouslyFocusedRect", "rE2D9ww", "(Landroidx/compose/ui/focus/N1vNRFSd;Lfu36n3/HicDZW;)Z", "", "sgCXktTD", "()V", "Landroidx/compose/ui/draganddrop/GU39Hcg;", "transferData", "Lfu36n3/VVpVRy;", "decorationSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/XbU7b;", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "sxIF4R1", "(Landroidx/compose/ui/draganddrop/GU39Hcg;JLkotlin/jvm/functions/Function1;)Z", "viewGroup", "oFBLnx7", "(Landroid/view/ViewGroup;)V", "virtualViewId", "Landroid/view/accessibility/AccessibilityNodeInfo;", p497q7.SFMiYa.KEY_SEATS_INFO, "", "extraDataKey", "htsFy", "(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V", "Landroidx/compose/ui/node/EY5bX;", "nodeToRemeasure", "bJd1xA", "(Landroidx/compose/ui/node/EY5bX;)V", "zlPyDfl", "(Landroidx/compose/ui/node/EY5bX;)Z", "supclA", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "b", "Lkotlin/ULong;", "oG3PNj", "(II)J", "measureSpec", "gbFHS2", "(I)J", "elpzZmY", "node", "asrpyB", "ax4dV", "Landroid/view/MotionEvent;", GAUtil.EVENT, "pGHyP", "(Landroid/view/MotionEvent;)Z", "motionEvent", "Landroidx/compose/ui/input/pointer/YcaGN;", "rCZ0V", "(Landroid/view/MotionEvent;)I", "lastEvent", "zgyCN88q", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z", "pIeOLUO0", "h50zL1N", "action", "", "eventTime", "forceHover", "xAepMXB", "(Landroid/view/MotionEvent;IJZ)V", "cNOKsX", "gGesuy64", "jwHWK", "(Landroid/view/MotionEvent;)V", "r5PETn", "dhljW", "()Z", "k1RnCK1W", "u4hrVG5i", "accessibilityId", "currentView", "e13FQ6", "(ILandroid/view/View;)Landroid/view/View;", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/MNBnd;", "Lkotlin/coroutines/Continuation;", "", "", "session", "rtsRj", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Rect;", "rect", "getFocusedRect", "(Landroid/graphics/Rect;)V", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", "localVisibleRect", "Landroid/graphics/Point;", "windowOffset", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "onScrollCaptureSearch", "(Landroid/graphics/Rect;Landroid/graphics/Point;Ljava/util/function/Consumer;)V", "Landroidx/lifecycle/RkdvoZ;", "owner", "onResume", "(Landroidx/lifecycle/RkdvoZ;)V", "focused", "focusSearch", "(Landroid/view/View;I)Landroid/view/View;", "requestFocus", "(ILandroid/graphics/Rect;)Z", "gainFocus", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "dispatchKeyEventPreIme", "intervalMillis", "setAccessibilityEventBatchIntervalMillis", "(J)V", "oyaOvpOs", "n84TFkA9", "cSo0B", "qLLw0g", "Lkotlin/Function0;", "listener", "sMxPLer", "(Lkotlin/jvm/functions/Function0;)V", "child", "addView", "(Landroid/view/View;)V", "index", "(Landroid/view/View;I)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", SFConstants.VIEW, "layoutNode", "oqgjooY", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/EY5bX;)V", "o2Yc6s8", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "Landroid/graphics/Canvas;", "canvas", "cn2fu", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroid/graphics/Canvas;)V", "sendPointerUpdate", "eszJ2B0a", "Lfxz8mb/AAnYcst;", org.bouncycastle.crypto.VI3TfJlk.CONSTRAINTS, "oZ7qYn", "(Landroidx/compose/ui/node/EY5bX;J)V", "affectsLookahead", "rJCQt16", "(Landroidx/compose/ui/node/EY5bX;Z)V", "forceRequest", "scheduleMeasureAndLayout", "zPJpxWz", "(Landroidx/compose/ui/node/EY5bX;ZZZ)V", "q1ORKN", "(Landroidx/compose/ui/node/EY5bX;ZZ)V", "eLbhX59K", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "l", "t", "r", "onLayout", "(ZIIII)V", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/Wg91SLQ;", "Lkotlin/ParameterName;", "name", "Landroidx/compose/ui/graphics/layer/RFQ3AA8;", "parentLayer", "drawBlock", "invalidateParentLayer", "explicitLayer", "Landroidx/compose/ui/node/FtRxP0tp;", "dUI84", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/RFQ3AA8;)Landroidx/compose/ui/node/FtRxP0tp;", "layer", "pfHToxF", "(Landroidx/compose/ui/node/FtRxP0tp;)Z", "c1pvtY", "mTWLV", "Landroidx/compose/ui/viewinterop/InteropView;", "zDWsfFRp", "Lye1h9u/AAnYcst;", "keyEvent", "ajI4U", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/N1vNRFSd;", "dispatchDraw", "isDirty", "aB0u11", "(Landroidx/compose/ui/node/FtRxP0tp;Z)V", "Landroidx/compose/ui/platform/AndroidComposeView$AAnYcst;", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "baBvqf", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pXVfQS", "bsO5Vo", "onAttachedToWindow", "onDetachedFromWindow", "flags", "onProvideAutofillVirtualStructure", "(Landroid/view/ViewStructure;I)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "autofill", "(Landroid/util/SparseArray;)V", "", "virtualIds", "", "supportedFormats", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "onCreateVirtualViewTranslationRequests", "([J[ILjava/util/function/Consumer;)V", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "onVirtualViewTranslationResponses", "(Landroid/util/LongSparseArray;)V", "dispatchGenericMotionEvent", "dispatchTouchEvent", "canScrollHorizontally", "canScrollVertically", "Lfu36n3/W7Cnq5;", "localPosition", "eImdmIyv", "(J)J", "Landroidx/compose/ui/graphics/EcP69;", "localTransform", "mK94T", "([F)V", "positionOnScreen", "yxejkub", "onCheckIsTextEditor", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "positionInWindow", "rjljd6i", "uYRSwDm", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "layoutDirection", "onRtlPropertiesChanged", "(I)V", "dispatchHoverEvent", "findViewByAccessibilityIdTraversal", "shouldDelayChildPressedState", "njNibPNp", "J", "lastDownPointerPosition", "vo5p9AUA", "Z", "superclassInitComplete", "Landroidx/compose/ui/node/AfGFIA;", "gmzPK", "Landroidx/compose/ui/node/AfGFIA;", "getSharedDrawScope", "()Landroidx/compose/ui/node/AfGFIA;", "sharedDrawScope", "Lfxz8mb/LNd998w;", "<set-?>", "zYD7SXW6", "Landroidx/compose/runtime/FjjWA4N;", "getDensity", "()Lfxz8mb/LNd998w;", "setDensity", "(Lfxz8mb/LNd998w;)V", "density", "Landroidx/compose/ui/semantics/LNd998w;", "xINpNt2d", "Landroidx/compose/ui/semantics/LNd998w;", "rootSemanticsNode", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "fdmP9GD", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "semanticsModifier", "Landroidx/compose/ui/focus/VI3TfJlk;", "vskcqLTQ", "Landroidx/compose/ui/focus/VI3TfJlk;", "getFocusOwner", "()Landroidx/compose/ui/focus/VI3TfJlk;", "focusOwner", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "pz7TsV", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "dragAndDropModifierOnDragListener", "value", "dNE3s", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "setCoroutineContext", "(Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/compose/ui/draganddrop/RFQ3AA8;", "i2VlO", "Landroidx/compose/ui/draganddrop/RFQ3AA8;", "getDragAndDropManager", "()Landroidx/compose/ui/draganddrop/RFQ3AA8;", "dragAndDropManager", "Landroidx/compose/ui/platform/Pjwub;", "zigsCJW", "Landroidx/compose/ui/platform/Pjwub;", "_windowInfo", "Landroidx/compose/ui/JQAVH;", "ca3iT", "Landroidx/compose/ui/JQAVH;", "keyInputModifier", "bBHqyf", "rotaryInputModifier", "Landroidx/compose/ui/graphics/ZIAa4n;", "xnFvJEz", "Landroidx/compose/ui/graphics/ZIAa4n;", "canvasHolder", "cOkM2", "Landroidx/compose/ui/node/EY5bX;", "getRoot", "()Landroidx/compose/ui/node/EY5bX;", "root", "Landroidx/compose/ui/node/Ctz0A;", "sRtu3PUY", "Landroidx/compose/ui/node/Ctz0A;", "getRootForTest", "()Landroidx/compose/ui/node/Ctz0A;", "rootForTest", "Landroidx/compose/ui/semantics/VI3TfJlk;", "ytgMq", "Landroidx/compose/ui/semantics/VI3TfJlk;", "getSemanticsOwner", "()Landroidx/compose/ui/semantics/VI3TfJlk;", "semanticsOwner", "Landroidx/compose/ui/platform/Jg4Z0Io9;", "lw3QOa", "Landroidx/compose/ui/platform/Jg4Z0Io9;", "composeAccessibilityDelegate", "Landroidx/compose/ui/contentcapture/AAnYcst;", "qLTwSRg", "Landroidx/compose/ui/contentcapture/AAnYcst;", "getContentCaptureManager$ui_release", "()Landroidx/compose/ui/contentcapture/AAnYcst;", "setContentCaptureManager$ui_release", "(Landroidx/compose/ui/contentcapture/AAnYcst;)V", "contentCaptureManager", "Landroidx/compose/ui/platform/HicDZW;", "kEFka3", "Landroidx/compose/ui/platform/HicDZW;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/HicDZW;", "accessibilityManager", "Landroidx/compose/ui/graphics/Uax1Qkb;", "nhkrxQ", "Landroidx/compose/ui/graphics/Uax1Qkb;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/Uax1Qkb;", "graphicsContext", "Lxl5xlb0t/XR9Xco;", "gzG2nSGx", "Lxl5xlb0t/XR9Xco;", "getAutofillTree", "()Lxl5xlb0t/XR9Xco;", "autofillTree", "", "aunfN", "Ljava/util/List;", "dirtyLayers", "lxTJQA", "postponedDirtyLayers", "c7YX1WU9", "isDrawingContent", "unpHX", "isPendingInteropViewLayoutChangeDispatch", "Landroidx/compose/ui/input/pointer/GU39Hcg;", "jac3rpKK", "Landroidx/compose/ui/input/pointer/GU39Hcg;", "motionEventAdapter", "Landroidx/compose/ui/input/pointer/GMtmhHQ;", "egwiL", "Landroidx/compose/ui/input/pointer/GMtmhHQ;", "pointerInputEventProcessor", "hPPIn", "Lkotlin/jvm/functions/Function1;", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "configurationChangeObserver", "Lxl5xlb0t/LNd998w;", "tEbMphw", "Lxl5xlb0t/LNd998w;", "_autofill", "vzUOf", "observationClearRequested", "Landroidx/compose/ui/platform/JQAVH;", "tsE7SX", "Landroidx/compose/ui/platform/JQAVH;", "getClipboardManager", "()Landroidx/compose/ui/platform/JQAVH;", "clipboardManager", "Landroidx/compose/ui/node/ROakya;", "rNBr2J6", "Landroidx/compose/ui/node/ROakya;", "getSnapshotObserver", "()Landroidx/compose/ui/node/ROakya;", "snapshotObserver", "gWHlGdCk", "getShowLayoutBounds", "setShowLayoutBounds", "getShowLayoutBounds$annotations", "showLayoutBounds", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "mmRtg", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "_androidViewsHandler", "Landroidx/compose/ui/platform/DrawChildContainer;", "iAc5tE", "Landroidx/compose/ui/platform/DrawChildContainer;", "viewLayersContainer", "jjhZYMmG", "Lfxz8mb/AAnYcst;", "onMeasureConstraints", "xDFeab8G", "wasMeasuredWithMultipleConstraints", "Landroidx/compose/ui/node/CWlPQz9u;", "kTQyJgB", "Landroidx/compose/ui/node/CWlPQz9u;", "measureAndLayoutDelegate", "Landroidx/compose/ui/platform/TEyEX;", "qfNLGfG", "Landroidx/compose/ui/platform/TEyEX;", "getViewConfiguration", "()Landroidx/compose/ui/platform/TEyEX;", "viewConfiguration", "Lfxz8mb/SFMiYa;", "iKLSkMU1", "globalPosition", "pl7gz", "[I", "tmpPositionArray", "dUMDR3", "[F", "tmpMatrix", "utI2b6", "viewToWindowMatrix", "qIFPdAS", "windowToViewMatrix", "rIHX3", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "lastMatrixRecalculationAnimationTime", "rVVCuD", "forceUseMatrixCache", "jG3Kcwxd", "windowPosition", "pLwVUFgf", "isRenderNodeCompatible", "x7Pg0Y", "get_viewTreeOwners", "()Landroidx/compose/ui/platform/AndroidComposeView$AAnYcst;", "set_viewTreeOwners", "(Landroidx/compose/ui/platform/AndroidComposeView$AAnYcst;)V", "_viewTreeOwners", "lMYBjm1Z", "Landroidx/compose/runtime/QwG7ExJ;", "getViewTreeOwners", "viewTreeOwners", "fhDfH", "onViewTreeOwnersAvailable", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "xKNXp", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "w8CBmK", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "scrollChangedListener", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "yTL1Gt", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "touchModeChangeListener", "Landroidx/compose/ui/text/input/ECK8f;", "cYUiV", "Landroidx/compose/ui/text/input/ECK8f;", "legacyTextInputServiceAndroid", "Landroidx/compose/ui/text/input/FsJiNjAN;", "v89owQ", "Landroidx/compose/ui/text/input/FsJiNjAN;", "getTextInputService", "()Landroidx/compose/ui/text/input/FsJiNjAN;", "textInputService", "Landroidx/compose/ui/Gyx10a;", "Landroidx/compose/ui/platform/O0DWnU;", "pJRO5", "Ljava/util/concurrent/atomic/AtomicReference;", "textInputSessionMutex", "Landroidx/compose/ui/platform/KPH7ZX6;", "t6vEnjR", "Landroidx/compose/ui/platform/KPH7ZX6;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/KPH7ZX6;", "softwareKeyboardController", "Landroidx/compose/ui/text/font/U080F$MY3jR;", "gCEutX", "Landroidx/compose/ui/text/font/U080F$MY3jR;", "getFontLoader", "()Landroidx/compose/ui/text/font/U080F$MY3jR;", "getFontLoader$annotations", "fontLoader", "Landroidx/compose/ui/text/font/VI3TfJlk$AAnYcst;", "fuOP47Cb", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/VI3TfJlk$AAnYcst;", "setFontFamilyResolver", "(Landroidx/compose/ui/text/font/VI3TfJlk$AAnYcst;)V", "fontFamilyResolver", "rpQQ1bZ", "I", "currentFontWeightAdjustment", "Lfxz8mb/AXWzg4r;", "j22Ow9vN", "getLayoutDirection", "()Lfxz8mb/AXWzg4r;", "setLayoutDirection", "(Lfxz8mb/AXWzg4r;)V", "Leypyc9v/MY3jR;", "e6J7pX", "Leypyc9v/MY3jR;", "getHapticFeedBack", "()Leypyc9v/MY3jR;", "hapticFeedBack", "Lw55ucy1o/RFQ3AA8;", "n9X1Hwmn", "Lw55ucy1o/RFQ3AA8;", "_inputModeManager", "Landroidx/compose/ui/modifier/XbU7b;", "fUgw8K", "Landroidx/compose/ui/modifier/XbU7b;", "getModifierLocalManager", "()Landroidx/compose/ui/modifier/XbU7b;", "modifierLocalManager", "Landroidx/compose/ui/platform/SvaBAkIt;", "vuQglJb", "Landroidx/compose/ui/platform/SvaBAkIt;", "getTextToolbar", "()Landroidx/compose/ui/platform/SvaBAkIt;", "textToolbar", "iSYsk6K", "Landroid/view/MotionEvent;", "previousMotionEvent", "p6iT88D", "relayoutTime", "Landroidx/compose/ui/platform/QwG7ExJ;", "wF4dOnYr", "Landroidx/compose/ui/platform/QwG7ExJ;", "layerCache", "Landroidx/compose/runtime/collection/AAnYcst;", "mMP995", "Landroidx/compose/runtime/collection/AAnYcst;", "endApplyChangesListeners", "androidx/compose/ui/platform/AndroidComposeView$JmXmcSi", "v5dmPkk", "Landroidx/compose/ui/platform/AndroidComposeView$JmXmcSi;", "resendMotionEventRunnable", "Ljava/lang/Runnable;", "qOG2riO", "Ljava/lang/Runnable;", "sendHoverExitEvent", "b1ifR025", "hoverExitReceived", "jLPNJQ", "Lkotlin/jvm/functions/Function0;", "resendMotionEventOnLayout", "Landroidx/compose/ui/platform/VX4rr;", "x1WJE9FH", "Landroidx/compose/ui/platform/VX4rr;", "matrixToWindow", "vdTItb1", "keyboardModifiersRequireUpdate", "Landroidx/compose/ui/scrollcapture/Bv3FS;", "cVvgdo", "Landroidx/compose/ui/scrollcapture/Bv3FS;", "scrollCapture", "Landroidx/compose/ui/input/pointer/H8UuVVi;", "d2pAT", "Landroidx/compose/ui/input/pointer/H8UuVVi;", "getPointerIconService", "()Landroidx/compose/ui/input/pointer/H8UuVVi;", "pointerIconService", "yRhi0ouT", "(Landroid/content/res/Configuration;)I", "fontWeightAdjustmentCompat", "getView", "()Landroid/view/View;", "Landroidx/compose/ui/platform/JyjRhy;", "getWindowInfo", "()Landroidx/compose/ui/platform/JyjRhy;", "windowInfo", "Lxl5xlb0t/W7Cnq5;", "getAutofill", "()Lxl5xlb0t/W7Cnq5;", "getAndroidViewsHandler$ui_release", "()Landroidx/compose/ui/platform/AndroidViewsHandler;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "Landroidx/compose/ui/layout/CuakH3s9$MY3jR;", "getPlacementScope", "()Landroidx/compose/ui/layout/CuakH3s9$MY3jR;", "placementScope", "Lw55ucy1o/AAnYcst;", "getInputModeManager", "()Lw55ucy1o/AAnYcst;", "inputModeManager", "getScrollCaptureInProgress$ui_release", "scrollCaptureInProgress", "cb8NZGY", "MY3jR", "AAnYcst", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidComposeView extends ViewGroup implements androidx.compose.ui.node.PNhZ1c, Kb9URZ, androidx.compose.ui.input.pointer.QLaNltKD, androidx.lifecycle.N1vNRFSd {
    public static Class jMJwZ;
    public static Method uvpAZ;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final List dirtyLayers;

    /* JADX INFO: renamed from: b1ifR025, reason: from kotlin metadata */
    public boolean hoverExitReceived;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final androidx.compose.ui.JQAVH rotaryInputModifier;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isDrawingContent;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final androidx.compose.ui.node.EY5bX root;

    /* JADX INFO: renamed from: cVvgdo, reason: from kotlin metadata */
    public final androidx.compose.ui.scrollcapture.Bv3FS scrollCapture;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public final androidx.compose.ui.text.input.ECK8f legacyTextInputServiceAndroid;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final androidx.compose.ui.JQAVH keyInputModifier;

    /* JADX INFO: renamed from: d2pAT, reason: from kotlin metadata */
    public final androidx.compose.ui.input.pointer.H8UuVVi pointerIconService;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public final float[] tmpMatrix;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public final eypyc9v.MY3jR hapticFeedBack;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final androidx.compose.ui.input.pointer.GMtmhHQ pointerInputEventProcessor;

    /* JADX INFO: renamed from: fUgw8K, reason: from kotlin metadata */
    public final androidx.compose.ui.modifier.XbU7b modifierLocalManager;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final EmptySemanticsElement semanticsModifier;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public Function1 onViewTreeOwnersAvailable;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N fontFamilyResolver;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public final androidx.compose.ui.text.font.U080F.MY3jR fontLoader;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean showLayoutBounds;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final androidx.compose.ui.node.AfGFIA sharedDrawScope;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final xl5xlb0t.XR9Xco autofillTree;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public Function1 configurationChangeObserver;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final androidx.compose.ui.draganddrop.RFQ3AA8 dragAndDropManager;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public DrawChildContainer viewLayersContainer;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public long globalPosition;

    /* JADX INFO: renamed from: iSYsk6K, reason: from kotlin metadata */
    public MotionEvent previousMotionEvent;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N layoutDirection;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public long windowPosition;

    /* JADX INFO: renamed from: jLPNJQ, reason: from kotlin metadata */
    public final Function0 resendMotionEventOnLayout;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final androidx.compose.ui.input.pointer.GU39Hcg motionEventAdapter;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public fxz8mb.AAnYcst onMeasureConstraints;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final androidx.compose.ui.platform.HicDZW accessibilityManager;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public final androidx.compose.ui.node.CWlPQz9u measureAndLayoutDelegate;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public final androidx.compose.runtime.QwG7ExJ viewTreeOwners;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final androidx.compose.ui.platform.Jg4Z0Io9 composeAccessibilityDelegate;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public List postponedDirtyLayers;

    /* JADX INFO: renamed from: mMP995, reason: from kotlin metadata */
    public final androidx.compose.runtime.collection.AAnYcst endApplyChangesListeners;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public AndroidViewsHandler _androidViewsHandler;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public final w55ucy1o.RFQ3AA8 _inputModeManager;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final androidx.compose.ui.graphics.Uax1Qkb graphicsContext;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public long lastDownPointerPosition;

    /* JADX INFO: renamed from: p6iT88D, reason: from kotlin metadata */
    public long relayoutTime;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public final AtomicReference textInputSessionMutex;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public boolean isRenderNodeCompatible;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public final int[] tmpPositionArray;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public final float[] windowToViewMatrix;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public androidx.compose.ui.contentcapture.AAnYcst contentCaptureManager;

    /* JADX INFO: renamed from: qOG2riO, reason: from kotlin metadata */
    public final Runnable sendHoverExitEvent;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final TEyEX viewConfiguration;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public long lastMatrixRecalculationAnimationTime;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final androidx.compose.ui.node.ROakya snapshotObserver;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public boolean forceUseMatrixCache;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public int currentFontWeightAdjustment;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final androidx.compose.ui.node.Ctz0A rootForTest;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public final KPH7ZX6 softwareKeyboardController;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final xl5xlb0t.LNd998w _autofill;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final androidx.compose.ui.platform.JQAVH clipboardManager;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isPendingInteropViewLayoutChangeDispatch;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public final float[] viewToWindowMatrix;

    /* JADX INFO: renamed from: v5dmPkk, reason: from kotlin metadata */
    public final JmXmcSi resendMotionEventRunnable;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public final androidx.compose.ui.text.input.FsJiNjAN textInputService;

    /* JADX INFO: renamed from: vdTItb1, reason: from kotlin metadata */
    public boolean keyboardModifiersRequireUpdate;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean superclassInitComplete;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final androidx.compose.ui.focus.VI3TfJlk focusOwner;

    /* JADX INFO: renamed from: vuQglJb, reason: from kotlin metadata */
    public final SvaBAkIt textToolbar;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean observationClearRequested;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;

    /* JADX INFO: renamed from: wF4dOnYr, reason: from kotlin metadata */
    public final QwG7ExJ layerCache;

    /* JADX INFO: renamed from: x1WJE9FH, reason: from kotlin metadata */
    public final VX4rr matrixToWindow;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N _viewTreeOwners;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean wasMeasuredWithMultipleConstraints;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final androidx.compose.ui.semantics.LNd998w rootSemanticsNode;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final androidx.compose.ui.graphics.ZIAa4n canvasHolder;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final ViewTreeObserver.OnTouchModeChangeListener touchModeChangeListener;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final androidx.compose.ui.semantics.VI3TfJlk semanticsOwner;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N density;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Pjwub _windowInfo;

    /* JADX INFO: renamed from: cb8NZGY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int kZTVc = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final sw8h7mi.JQAVH aXYSYCVY;
        public final androidx.lifecycle.RkdvoZ eszJ2B0a;

        public AAnYcst(androidx.lifecycle.RkdvoZ rkdvoZ, sw8h7mi.JQAVH jqavh) {
            this.eszJ2B0a = rkdvoZ;
            this.aXYSYCVY = jqavh;
        }

        public final sw8h7mi.JQAVH aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final androidx.lifecycle.RkdvoZ eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends Lambda implements Function0 {
        public AXWzg4r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m228invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m228invoke() {
            MotionEvent motionEvent = AndroidComposeView.this.previousMotionEvent;
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7 || actionMasked == 9) {
                    AndroidComposeView.this.relayoutTime = SystemClock.uptimeMillis();
                    AndroidComposeView androidComposeView = AndroidComposeView.this;
                    androidComposeView.post(androidComposeView.resendMotionEventRunnable);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class Bv3FS extends FunctionReferenceImpl implements Function0 {
        public Bv3FS(Object obj) {
            super(0, obj, AndroidComposeView.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m229invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m229invoke() {
            ((AndroidComposeView) this.receiver).sgCXktTD();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class GU39Hcg extends FunctionReferenceImpl implements Function3 {
        public GU39Hcg(Object obj) {
            super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            return m230invoke12SF9DM(null, ((fu36n3.VVpVRy) obj2).uTIfLNK0(), (Function1) obj3);
        }

        /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
        public final Boolean m230invoke12SF9DM(androidx.compose.ui.draganddrop.GU39Hcg gU39Hcg, long j10, Function1<? super androidx.compose.ui.graphics.drawscope.XbU7b, Unit> function1) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).sxIF4R1(gU39Hcg, j10, function1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements androidx.compose.ui.input.pointer.H8UuVVi {
        public androidx.compose.ui.input.pointer.Jg4Z0Io9 eszJ2B0a = androidx.compose.ui.input.pointer.Jg4Z0Io9.eszJ2B0a.eszJ2B0a();

        public Gyx10a() {
        }

        @Override // androidx.compose.ui.input.pointer.H8UuVVi
        public void eszJ2B0a(androidx.compose.ui.input.pointer.Jg4Z0Io9 jg4Z0Io9) {
            if (jg4Z0Io9 == null) {
                jg4Z0Io9 = androidx.compose.ui.input.pointer.Jg4Z0Io9.eszJ2B0a.eszJ2B0a();
            }
            this.eszJ2B0a = jg4Z0Io9;
            AfGFIA.eszJ2B0a.eszJ2B0a(AndroidComposeView.this, jg4Z0Io9);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public H8UuVVi(Continuation<? super H8UuVVi> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidComposeView.this.rtsRj(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class HicDZW extends FunctionReferenceImpl implements Function1 {
        public HicDZW(Object obj) {
            super(1, obj, AndroidComposeView.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Function0<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Function0<Unit> function0) {
            ((AndroidComposeView) this.receiver).sMxPLer(function0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class JQAVH extends FunctionReferenceImpl implements Function2 {
        public JQAVH(Object obj) {
            super(2, obj, AndroidComposeView.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke-7o62pno, reason: not valid java name and merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.focus.N1vNRFSd n1vNRFSd, fu36n3.HicDZW hicDZW) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).rE2D9ww(n1vNRFSd, hicDZW));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends Lambda implements Function1 {
        public static final Jg4Z0Io9 INSTANCE = new Jg4Z0Io9();

        public Jg4Z0Io9() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(cx9d3.RFQ3AA8 rfq3aa8) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements Runnable {
        public JmXmcSi() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidComposeView.this.removeCallbacks(this);
            MotionEvent motionEvent = AndroidComposeView.this.previousMotionEvent;
            if (motionEvent != null) {
                boolean z10 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z10) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i10 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i10 = 2;
                }
                AndroidComposeView androidComposeView = AndroidComposeView.this;
                androidComposeView.xAepMXB(motionEvent, i10, androidComposeView.relayoutTime, false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends androidx.core.view.MY3jR {
        public final /* synthetic */ androidx.compose.ui.node.EY5bX aXYSYCVY;
        public final /* synthetic */ AndroidComposeView eLbhX59K;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.node.EY5bX eY5bX) {
                return Boolean.valueOf(eY5bX.e13FQ6().jAM6dcNA(androidx.compose.ui.node.Db8eU7XV.eszJ2B0a(8)));
            }
        }

        public LNd998w(androidx.compose.ui.node.EY5bX eY5bX, AndroidComposeView androidComposeView) {
            this.aXYSYCVY = eY5bX;
            this.eLbhX59K = androidComposeView;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            if (AndroidComposeView.this.composeAccessibilityDelegate.pXVfQS()) {
                lksRT6.iQJlO(false);
            }
            androidx.compose.ui.node.EY5bX eY5bXOsx7Pl0E = androidx.compose.ui.semantics.U080F.osx7Pl0E(this.aXYSYCVY, MY3jR.INSTANCE);
            Integer numValueOf = eY5bXOsx7Pl0E != null ? Integer.valueOf(eY5bXOsx7Pl0E.zgyCN88q()) : null;
            if (numValueOf != null) {
                if (numValueOf.intValue() == AndroidComposeView.this.getSemanticsOwner().eszJ2B0a().yxejkub()) {
                    numValueOf = -1;
                }
            } else {
                numValueOf = -1;
            }
            lksRT6.elpzZmY(this.eLbhX59K, numValueOf.intValue());
            int iZgyCN88q = this.aXYSYCVY.zgyCN88q();
            int iIvfTYNl = AndroidComposeView.this.composeAccessibilityDelegate.hOK23P5().ivfTYNl(iZgyCN88q, -1);
            if (iIvfTYNl != -1) {
                View viewDUI84 = GAJbYy.dUI84(AndroidComposeView.this.getAndroidViewsHandler$ui_release(), iIvfTYNl);
                if (viewDUI84 != null) {
                    lksRT6.kuaYnerb(viewDUI84);
                } else {
                    lksRT6.k3b39g5(this.eLbhX59K, iIvfTYNl);
                }
                AndroidComposeView.this.htsFy(iZgyCN88q, lksRT6.pe41HzYS(), AndroidComposeView.this.composeAccessibilityDelegate.m7KrVcu());
            }
            int iIvfTYNl2 = AndroidComposeView.this.composeAccessibilityDelegate.rrOpSI().ivfTYNl(iZgyCN88q, -1);
            if (iIvfTYNl2 != -1) {
                View viewDUI85 = GAJbYy.dUI84(AndroidComposeView.this.getAndroidViewsHandler$ui_release(), iIvfTYNl2);
                if (viewDUI85 != null) {
                    lksRT6.fJF5ikJ(viewDUI85);
                } else {
                    lksRT6.xtDvlagA(this.eLbhX59K, iIvfTYNl2);
                }
                AndroidComposeView.this.htsFy(iZgyCN88q, lksRT6.pe41HzYS(), AndroidComposeView.this.composeAccessibilityDelegate.sVizei());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends Lambda implements Function1 {
        public LksRT6() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final O0DWnU invoke(kotlinx.coroutines.QLaNltKD qLaNltKD) {
            AndroidComposeView androidComposeView = AndroidComposeView.this;
            return new O0DWnU(androidComposeView, androidComposeView.getTextInputService(), qLaNltKD);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class Lx1jI extends FunctionReferenceImpl implements Function1 {
        public Lx1jI(Object obj) {
            super(1, obj, AndroidComposeView.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m232invoke3ESFkO8(((androidx.compose.ui.focus.N1vNRFSd) obj).yxejkub());
        }

        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final Boolean m232invoke3ESFkO8(int i10) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).nZaGFW(i10));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidComposeView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            try {
                if (AndroidComposeView.jMJwZ == null) {
                    AndroidComposeView.jMJwZ = Class.forName("android.os.SystemProperties");
                    Class cls = AndroidComposeView.jMJwZ;
                    AndroidComposeView.uvpAZ = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.uvpAZ;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Configuration) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Configuration configuration) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {
        final /* synthetic */ AndroidViewHolder $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(AndroidViewHolder androidViewHolder) {
            super(0);
            this.$view = androidViewHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m233invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m233invoke() {
            AndroidComposeView.this.getAndroidViewsHandler$ui_release().removeViewInLayout(this.$view);
            HashMap<androidx.compose.ui.node.EY5bX, AndroidViewHolder> layoutNodeToHolder = AndroidComposeView.this.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
            TypeIntrinsics.asMutableMap(layoutNodeToHolder).remove(AndroidComposeView.this.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(this.$view));
            this.$view.setImportantForAccessibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function1 {
        final /* synthetic */ int $focusDirection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(int i10) {
            super(1);
            this.$focusDirection = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            Boolean boolQ1ORKN = androidx.compose.ui.focus.RNKsLmd.q1ORKN(focusTargetNode, this.$focusDirection);
            return Boolean.valueOf(boolQ1ORKN != null ? boolQ1ORKN.booleanValue() : false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m234invokeiuPiT84(((w55ucy1o.MY3jR) obj).rjljd6i());
        }

        /* JADX INFO: renamed from: invoke-iuPiT84, reason: not valid java name */
        public final Boolean m234invokeiuPiT84(int i10) {
            boolean zRequestFocusFromTouch;
            w55ucy1o.MY3jR.C2309MY3jR c2309MY3jR = w55ucy1o.MY3jR.aXYSYCVY;
            if (w55ucy1o.MY3jR.osx7Pl0E(i10, c2309MY3jR.aXYSYCVY())) {
                zRequestFocusFromTouch = AndroidComposeView.this.isInTouchMode();
            } else if (w55ucy1o.MY3jR.osx7Pl0E(i10, c2309MY3jR.eszJ2B0a())) {
                zRequestFocusFromTouch = AndroidComposeView.this.isInTouchMode() ? AndroidComposeView.this.requestFocusFromTouch() : true;
            } else {
                zRequestFocusFromTouch = false;
            }
            return Boolean.valueOf(zRequestFocusFromTouch);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ extends Lambda implements Function0 {
        public RkdvoZ() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final AAnYcst invoke() {
            return AndroidComposeView.this.get_viewTreeOwners();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function1 {
        public static final U080F INSTANCE = new U080F();

        public U080F() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function1 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.focus.N1vNRFSd $focusDirection;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.ui.focus.N1vNRFSd n1vNRFSd) {
                super(1);
                this.$focusDirection = n1vNRFSd;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                Boolean boolQ1ORKN = androidx.compose.ui.focus.RNKsLmd.q1ORKN(focusTargetNode, this.$focusDirection.yxejkub());
                return Boolean.valueOf(boolQ1ORKN != null ? boolQ1ORKN.booleanValue() : true);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.focus.N1vNRFSd $focusDirection;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.ui.focus.N1vNRFSd n1vNRFSd) {
                super(1);
                this.$focusDirection = n1vNRFSd;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                Boolean boolQ1ORKN = androidx.compose.ui.focus.RNKsLmd.q1ORKN(focusTargetNode, this.$focusDirection.yxejkub());
                return Boolean.valueOf(boolQ1ORKN != null ? boolQ1ORKN.booleanValue() : true);
            }
        }

        public VI3TfJlk() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m235invokeZmokQxo(((ye1h9u.AAnYcst) obj).osx7Pl0E());
        }

        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m235invokeZmokQxo(KeyEvent keyEvent) {
            androidx.compose.ui.focus.N1vNRFSd n1vNRFSdAjI4U = AndroidComposeView.this.ajI4U(keyEvent);
            if (n1vNRFSdAjI4U == null || !ye1h9u.RFQ3AA8.ivfTYNl(ye1h9u.LNd998w.aXYSYCVY(keyEvent), ye1h9u.RFQ3AA8.eszJ2B0a.eszJ2B0a())) {
                return Boolean.FALSE;
            }
            fu36n3.HicDZW hicDZWPv6OM = AndroidComposeView.this.pv6OM();
            Boolean boolEszJ2B0a = AndroidComposeView.this.getFocusOwner().eszJ2B0a(n1vNRFSdAjI4U.yxejkub(), hicDZWPv6OM, new AAnYcst(n1vNRFSdAjI4U));
            if (boolEszJ2B0a != null ? boolEszJ2B0a.booleanValue() : true) {
                return Boolean.TRUE;
            }
            if (!androidx.compose.ui.focus.Gyx10a.eszJ2B0a(n1vNRFSdAjI4U.yxejkub())) {
                return Boolean.FALSE;
            }
            Integer numELbhX59K = androidx.compose.ui.focus.Lx1jI.eLbhX59K(n1vNRFSdAjI4U.yxejkub());
            if (numELbhX59K == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int iIntValue = numELbhX59K.intValue();
            Rect rectEszJ2B0a = hicDZWPv6OM != null ? TeLT1.eszJ2B0a(hicDZWPv6OM) : null;
            if (rectEszJ2B0a == null) {
                throw new IllegalStateException("Invalid rect");
            }
            View viewQCP0O = AndroidComposeView.this.qCP0O(iIntValue);
            if (Intrinsics.areEqual(viewQCP0O, AndroidComposeView.this)) {
                viewQCP0O = null;
            }
            if (viewQCP0O != null && androidx.compose.ui.focus.Lx1jI.aXYSYCVY(viewQCP0O, Integer.valueOf(iIntValue), rectEszJ2B0a)) {
                return Boolean.TRUE;
            }
            if (!AndroidComposeView.this.getFocusOwner().dUI84(false, true, false, n1vNRFSdAjI4U.yxejkub())) {
                return Boolean.TRUE;
            }
            Boolean boolEszJ2B0a2 = AndroidComposeView.this.getFocusOwner().eszJ2B0a(n1vNRFSdAjI4U.yxejkub(), null, new MY3jR(n1vNRFSdAjI4U));
            return Boolean.valueOf(boolEszJ2B0a2 != null ? boolEszJ2B0a2.booleanValue() : true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class VVpVRy extends FunctionReferenceImpl implements Function0 {
        public VVpVRy(Object obj) {
            super(0, obj, AndroidComposeView.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final fu36n3.HicDZW invoke() {
            return ((AndroidComposeView) this.receiver).pv6OM();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        final /* synthetic */ KeyEvent $event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(KeyEvent keyEvent) {
            super(0);
            this.$event = keyEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(this.$event));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends Lambda implements Function1 {
        public XR9Xco() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Function0<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(final Function0<Unit> function0) {
            Handler handler = AndroidComposeView.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                function0.invoke();
                return;
            }
            Handler handler2 = AndroidComposeView.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.platform.Gyx10a
                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function0 {
        public XbU7b(Object obj) {
            super(0, obj, QChIE25g.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a90ch9.LNd998w invoke() {
            return QChIE25g.dUI84((View) this.receiver);
        }
    }

    public AndroidComposeView(Context context, CoroutineContext coroutineContext) {
        super(context);
        fu36n3.W7Cnq5.MY3jR mY3jR = fu36n3.W7Cnq5.aXYSYCVY;
        this.lastDownPointerPosition = mY3jR.aXYSYCVY();
        this.superclassInitComplete = true;
        byte b10 = 0;
        byte b11 = 0;
        this.sharedDrawScope = new androidx.compose.ui.node.AfGFIA(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.density = androidx.compose.runtime.SvaBAkIt.rjljd6i(fxz8mb.MY3jR.eszJ2B0a(context), androidx.compose.runtime.SvaBAkIt.rJCQt16());
        androidx.compose.ui.semantics.LNd998w lNd998w = new androidx.compose.ui.semantics.LNd998w();
        this.rootSemanticsNode = lNd998w;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(lNd998w);
        this.semanticsModifier = emptySemanticsElement;
        this.focusOwner = new FocusOwnerImpl(new HicDZW(this), new JQAVH(this), new Lx1jI(this), new Bv3FS(this), new VVpVRy(this), new MutablePropertyReference0Impl(this) { // from class: androidx.compose.ui.platform.AndroidComposeView.SFMiYa
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AndroidComposeView) this.receiver).getLayoutDirection();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AndroidComposeView) this.receiver).setLayoutDirection((fxz8mb.AXWzg4r) obj);
            }
        });
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener(new GU39Hcg(this));
        this.dragAndDropModifierOnDragListener = dragAndDropModifierOnDragListener;
        this.coroutineContext = coroutineContext;
        this.dragAndDropManager = dragAndDropModifierOnDragListener;
        this._windowInfo = new Pjwub();
        androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.input.key.MY3jR.eszJ2B0a(mY3jR2, new VI3TfJlk());
        this.keyInputModifier = jqavhEszJ2B0a;
        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.input.rotary.MY3jR.eszJ2B0a(mY3jR2, Jg4Z0Io9.INSTANCE);
        this.rotaryInputModifier = jqavhEszJ2B0a2;
        this.canvasHolder = new androidx.compose.ui.graphics.ZIAa4n();
        androidx.compose.ui.node.EY5bX eY5bX = new androidx.compose.ui.node.EY5bX(false, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        eY5bX.dUI84(androidx.compose.ui.layout.FtRxP0tp.aXYSYCVY);
        eY5bX.aXYSYCVY(getDensity());
        eY5bX.oZ7qYn(mY3jR2.ivfTYNl(emptySemanticsElement).ivfTYNl(jqavhEszJ2B0a2).ivfTYNl(jqavhEszJ2B0a).ivfTYNl(getFocusOwner().ivfTYNl()).ivfTYNl(dragAndDropModifierOnDragListener.zDWsfFRp()));
        this.root = eY5bX;
        this.rootForTest = this;
        this.semanticsOwner = new androidx.compose.ui.semantics.VI3TfJlk(getRoot(), lNd998w);
        androidx.compose.ui.platform.Jg4Z0Io9 jg4Z0Io9 = new androidx.compose.ui.platform.Jg4Z0Io9(this);
        this.composeAccessibilityDelegate = jg4Z0Io9;
        this.contentCaptureManager = new androidx.compose.ui.contentcapture.AAnYcst(this, new XbU7b(this));
        this.accessibilityManager = new androidx.compose.ui.platform.HicDZW(context);
        this.graphicsContext = androidx.compose.ui.graphics.QChIE25g.eszJ2B0a(this);
        this.autofillTree = new xl5xlb0t.XR9Xco();
        this.dirtyLayers = new ArrayList();
        this.motionEventAdapter = new androidx.compose.ui.input.pointer.GU39Hcg();
        this.pointerInputEventProcessor = new androidx.compose.ui.input.pointer.GMtmhHQ(getRoot());
        this.configurationChangeObserver = N1vNRFSd.INSTANCE;
        this._autofill = dhljW() ? new xl5xlb0t.LNd998w(this, getAutofillTree()) : null;
        this.clipboardManager = new androidx.compose.ui.platform.JQAVH(context);
        this.snapshotObserver = new androidx.compose.ui.node.ROakya(new XR9Xco());
        this.measureAndLayoutDelegate = new androidx.compose.ui.node.CWlPQz9u(getRoot());
        this.viewConfiguration = new Kuh1mAB7(ViewConfiguration.get(context));
        this.globalPosition = fxz8mb.U080F.eszJ2B0a(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE);
        this.tmpPositionArray = new int[]{0, 0};
        float[] fArrELbhX59K = EcP69.eLbhX59K(null, 1, null);
        this.tmpMatrix = fArrELbhX59K;
        this.viewToWindowMatrix = EcP69.eLbhX59K(null, 1, null);
        this.windowToViewMatrix = EcP69.eLbhX59K(null, 1, null);
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.windowPosition = mY3jR.eszJ2B0a();
        this.isRenderNodeCompatible = true;
        this._viewTreeOwners = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.viewTreeOwners = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new RkdvoZ());
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.VVpVRy
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AndroidComposeView.iQPti(this.njNibPNp);
            }
        };
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.SFMiYa
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                AndroidComposeView.rD35B(this.njNibPNp);
            }
        };
        this.touchModeChangeListener = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.U080F
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z10) {
                AndroidComposeView.hFmLjv(this.njNibPNp, z10);
            }
        };
        androidx.compose.ui.text.input.ECK8f eCK8f = new androidx.compose.ui.text.input.ECK8f(getView(), this);
        this.legacyTextInputServiceAndroid = eCK8f;
        this.textInputService = new androidx.compose.ui.text.input.FsJiNjAN((androidx.compose.ui.text.input.QChIE25g) QChIE25g.oZ7qYn().invoke(eCK8f));
        this.textInputSessionMutex = androidx.compose.ui.Gyx10a.eszJ2B0a();
        this.softwareKeyboardController = new D4KLUvX(getTextInputService());
        this.fontLoader = new UvR31Td(context);
        this.fontFamilyResolver = androidx.compose.runtime.SvaBAkIt.rjljd6i(androidx.compose.ui.text.font.AXWzg4r.eszJ2B0a(context), androidx.compose.runtime.SvaBAkIt.rJCQt16());
        this.currentFontWeightAdjustment = yRhi0ouT(context.getResources().getConfiguration());
        fxz8mb.AXWzg4r aXWzg4rIvfTYNl = androidx.compose.ui.focus.Lx1jI.ivfTYNl(context.getResources().getConfiguration().getLayoutDirection());
        this.layoutDirection = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(aXWzg4rIvfTYNl == null ? fxz8mb.AXWzg4r.Ltr : aXWzg4rIvfTYNl, null, 2, null);
        this.hapticFeedBack = new eypyc9v.RFQ3AA8(this);
        this._inputModeManager = new w55ucy1o.RFQ3AA8(isInTouchMode() ? w55ucy1o.MY3jR.aXYSYCVY.aXYSYCVY() : w55ucy1o.MY3jR.aXYSYCVY.eszJ2B0a(), new RFQ3AA8(), b11 == true ? 1 : 0);
        this.modifierLocalManager = new androidx.compose.ui.modifier.XbU7b(this);
        this.textToolbar = new QLaNltKD(this);
        this.layerCache = new QwG7ExJ();
        this.endApplyChangesListeners = new androidx.compose.runtime.collection.AAnYcst(new Function0[16], 0);
        this.resendMotionEventRunnable = new JmXmcSi();
        this.sendHoverExitEvent = new Runnable() { // from class: androidx.compose.ui.platform.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.pwNLHN6(this.njNibPNp);
            }
        };
        this.resendMotionEventOnLayout = new AXWzg4r();
        int i10 = Build.VERSION.SDK_INT;
        this.matrixToWindow = i10 < 29 ? new ZnYtB8l(fArrELbhX59K, b10 == true ? 1 : 0) : new B7egvu();
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        if (i10 >= 26) {
            UjGBKKw.eszJ2B0a.eszJ2B0a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        androidx.core.view.B7egvu.iQPti(this, jg4Z0Io9);
        Function1 function1EszJ2B0a = Kb9URZ.zPJpxWz.eszJ2B0a();
        if (function1EszJ2B0a != null) {
            function1EszJ2B0a.invoke(this);
        }
        setOnDragListener(dragAndDropModifierOnDragListener);
        getRoot().rtsRj(this);
        if (i10 >= 29) {
            PGzD6265.eszJ2B0a.eszJ2B0a(this);
        }
        this.scrollCapture = i10 >= 31 ? new androidx.compose.ui.scrollcapture.Bv3FS() : null;
        this.pointerIconService = new Gyx10a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AAnYcst get_viewTreeOwners() {
        return (AAnYcst) this._viewTreeOwners.getValue();
    }

    public static final void hFmLjv(AndroidComposeView androidComposeView, boolean z10) {
        androidComposeView._inputModeManager.aXYSYCVY(z10 ? w55ucy1o.MY3jR.aXYSYCVY.aXYSYCVY() : w55ucy1o.MY3jR.aXYSYCVY.eszJ2B0a());
    }

    public static final void iQPti(AndroidComposeView androidComposeView) {
        androidComposeView.elpzZmY();
    }

    public static /* synthetic */ void oZuW0(AndroidComposeView androidComposeView, androidx.compose.ui.node.EY5bX eY5bX, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eY5bX = null;
        }
        androidComposeView.bJd1xA(eY5bX);
    }

    public static final void pwNLHN6(AndroidComposeView androidComposeView) {
        androidComposeView.hoverExitReceived = false;
        MotionEvent motionEvent = androidComposeView.previousMotionEvent;
        Intrinsics.checkNotNull(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.h50zL1N(motionEvent);
    }

    public static final void rD35B(AndroidComposeView androidComposeView) {
        androidComposeView.elpzZmY();
    }

    private void setDensity(fxz8mb.LNd998w lNd998w) {
        this.density.setValue(lNd998w);
    }

    private void setFontFamilyResolver(androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst) {
        this.fontFamilyResolver.setValue(aAnYcst);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLayoutDirection(fxz8mb.AXWzg4r aXWzg4r) {
        this.layoutDirection.setValue(aXWzg4r);
    }

    private final void set_viewTreeOwners(AAnYcst aAnYcst) {
        this._viewTreeOwners.setValue(aAnYcst);
    }

    public static /* synthetic */ void tV9jQB5(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i10, long j10, boolean z10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        androidComposeView.xAepMXB(motionEvent, i10, j10, z10);
    }

    public final void aB0u11(androidx.compose.ui.node.FtRxP0tp layer, boolean isDirty) {
        if (!isDirty) {
            if (this.isDrawingContent) {
                return;
            }
            this.dirtyLayers.remove(layer);
            List list = this.postponedDirtyLayers;
            if (list != null) {
                list.remove(layer);
                return;
            }
            return;
        }
        if (!this.isDrawingContent) {
            this.dirtyLayers.add(layer);
            return;
        }
        List arrayList = this.postponedDirtyLayers;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.postponedDirtyLayers = arrayList;
        }
        arrayList.add(layer);
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        addView(child, -1);
    }

    public androidx.compose.ui.focus.N1vNRFSd ajI4U(KeyEvent keyEvent) {
        long jEszJ2B0a = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
        ye1h9u.MY3jR.C2362MY3jR c2362MY3jR = ye1h9u.MY3jR.aXYSYCVY;
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.q1ORKN())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(ye1h9u.LNd998w.osx7Pl0E(keyEvent) ? androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.osx7Pl0E() : androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.ivfTYNl());
        }
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.ivfTYNl())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.dUI84());
        }
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.zDWsfFRp())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.zDWsfFRp());
        }
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.osx7Pl0E()) ? true : ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.qLLw0g())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.oZ7qYn());
        }
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.eLbhX59K()) ? true : ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.zPJpxWz())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.eszJ2B0a());
        }
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.aXYSYCVY()) ? true : ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.dUI84()) ? true : ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.rjljd6i())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.aXYSYCVY());
        }
        if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.eszJ2B0a()) ? true : ye1h9u.MY3jR.mTWLV(jEszJ2B0a, c2362MY3jR.oZ7qYn())) {
            return androidx.compose.ui.focus.N1vNRFSd.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.eLbhX59K());
        }
        return null;
    }

    public final void asrpyB(androidx.compose.ui.node.EY5bX node) {
        int i10 = 0;
        androidx.compose.ui.node.CWlPQz9u.z3luKc(this.measureAndLayoutDelegate, node, false, 2, null);
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = node.cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            do {
                asrpyB((androidx.compose.ui.node.EY5bX) objArrOyaOvpOs[i10]);
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    @Override // android.view.View
    public void autofill(SparseArray values) {
        xl5xlb0t.LNd998w lNd998w;
        if (!dhljW() || (lNd998w = this._autofill) == null) {
            return;
        }
        xl5xlb0t.XbU7b.eszJ2B0a(lNd998w, values);
    }

    public final void ax4dV(androidx.compose.ui.node.EY5bX node) {
        node.gGesuy64();
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = node.cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                ax4dV((androidx.compose.ui.node.EY5bX) objArrOyaOvpOs[i10]);
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final void bJd1xA(androidx.compose.ui.node.EY5bX nodeToRemeasure) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (nodeToRemeasure != null) {
            while (nodeToRemeasure != null && nodeToRemeasure.oFBLnx7() == androidx.compose.ui.node.EY5bX.W7Cnq5.InMeasureBlock && zlPyDfl(nodeToRemeasure)) {
                nodeToRemeasure = nodeToRemeasure.rCZ0V();
            }
            if (nodeToRemeasure == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final Object baBvqf(Continuation continuation) throws Throwable {
        Object objAXYSYCVY = this.contentCaptureManager.aXYSYCVY(continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.platform.Kb9URZ
    public void bsO5Vo() {
        ax4dV(getRoot());
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void c1pvtY() {
        this.composeAccessibilityDelegate.supclA();
        this.contentCaptureManager.rtsRj();
    }

    public final boolean cNOKsX(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return 0.0f <= x10 && x10 <= ((float) getWidth()) && 0.0f <= y10 && y10 <= ((float) getHeight());
    }

    public final void cSo0B() {
        this.observationClearRequested = true;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return this.composeAccessibilityDelegate.wtGiK9b(false, direction, this.lastDownPointerPosition);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int direction) {
        return this.composeAccessibilityDelegate.wtGiK9b(true, direction, this.lastDownPointerPosition);
    }

    public final void cn2fu(AndroidViewHolder view, Canvas canvas) {
        getAndroidViewsHandler$ui_release().eszJ2B0a(view, canvas);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.node.FtRxP0tp dUI84(Function2 drawBlock, Function0 invalidateParentLayer, androidx.compose.ui.graphics.layer.RFQ3AA8 explicitLayer) {
        if (explicitLayer != null) {
            return new BcXKTU(explicitLayer, null, this, drawBlock, invalidateParentLayer);
        }
        androidx.compose.ui.node.FtRxP0tp ftRxP0tp = (androidx.compose.ui.node.FtRxP0tp) this.layerCache.aXYSYCVY();
        if (ftRxP0tp != null) {
            ftRxP0tp.eszJ2B0a(drawBlock, invalidateParentLayer);
            return ftRxP0tp;
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new BcXKTU(getGraphicsContext().eszJ2B0a(), getGraphicsContext(), this, drawBlock, invalidateParentLayer);
        }
        if (isHardwareAccelerated() && this.isRenderNodeCompatible) {
            try {
                return new ArqY6z(this, drawBlock, invalidateParentLayer);
            } catch (Throwable unused) {
                this.isRenderNodeCompatible = false;
            }
        }
        if (this.viewLayersContainer == null) {
            ViewLayer.Companion rfq3aa8 = ViewLayer.INSTANCE;
            if (!rfq3aa8.eszJ2B0a()) {
                rfq3aa8.zDWsfFRp(new View(getContext()));
            }
            DrawChildContainer drawChildContainer = rfq3aa8.aXYSYCVY() ? new DrawChildContainer(getContext()) : new ViewLayerContainer(getContext());
            this.viewLayersContainer = drawChildContainer;
            addView(drawChildContainer);
        }
        DrawChildContainer drawChildContainer2 = this.viewLayersContainer;
        Intrinsics.checkNotNull(drawChildContainer2);
        return new ViewLayer(this, drawChildContainer2, drawBlock, invalidateParentLayer);
    }

    public final boolean dhljW() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            ax4dV(getRoot());
        }
        androidx.compose.ui.node.PNhZ1c.aXYSYCVY(this, false, 1, null);
        androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.uYRSwDm();
        this.isDrawingContent = true;
        androidx.compose.ui.graphics.ZIAa4n zIAa4n = this.canvasHolder;
        Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
        zIAa4n.eszJ2B0a().jdF33N(canvas);
        getRoot().gA0EO(zIAa4n.eszJ2B0a(), null);
        zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
        if (!this.dirtyLayers.isEmpty()) {
            int size = this.dirtyLayers.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.compose.ui.node.FtRxP0tp) this.dirtyLayers.get(i10)).qLLw0g();
            }
        }
        if (ViewLayer.INSTANCE.aXYSYCVY()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.dirtyLayers.clear();
        this.isDrawingContent = false;
        List list = this.postponedDirtyLayers;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            this.dirtyLayers.addAll(list);
            list.clear();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            if (motionEvent.getActionMasked() == 8) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (k1RnCK1W(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return motionEvent.isFromSource(4194304) ? pGHyP(motionEvent) : androidx.compose.ui.input.pointer.YcaGN.eLbhX59K(rCZ0V(motionEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent event) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            this.sendHoverExitEvent.run();
        }
        if (k1RnCK1W(event) || !isAttachedToWindow()) {
            return false;
        }
        this.composeAccessibilityDelegate.f4bPf(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && cNOKsX(event)) {
                if (event.getToolType(0) == 3 && event.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent = this.previousMotionEvent;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(event);
                this.hoverExitReceived = true;
                postDelayed(this.sendHoverExitEvent, 8L);
                return false;
            }
        } else if (!u4hrVG5i(event)) {
            return false;
        }
        return androidx.compose.ui.input.pointer.YcaGN.eLbhX59K(rCZ0V(event));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (!isFocused()) {
            return getFocusOwner().qLLw0g(ye1h9u.AAnYcst.aXYSYCVY(event), new W7Cnq5(event));
        }
        this._windowInfo.aXYSYCVY(androidx.compose.ui.input.pointer.UvR31Td.aXYSYCVY(event.getMetaState()));
        return androidx.compose.ui.focus.VI3TfJlk.eLbhX59K(getFocusOwner(), ye1h9u.AAnYcst.aXYSYCVY(event), null, 2, null) || super.dispatchKeyEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent event) {
        return (isFocused() && getFocusOwner().zDWsfFRp(ye1h9u.AAnYcst.aXYSYCVY(event))) || super.dispatchKeyEventPreIme(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        if (Build.VERSION.SDK_INT < 28) {
            androidx.compose.ui.platform.RkdvoZ.eszJ2B0a.eszJ2B0a(structure, getView());
        } else {
            super.dispatchProvideStructure(structure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            Intrinsics.checkNotNull(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || zgyCN88q(motionEvent, motionEvent2)) {
                this.sendHoverExitEvent.run();
            } else {
                this.hoverExitReceived = false;
            }
        }
        if (k1RnCK1W(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !u4hrVG5i(motionEvent)) {
            return false;
        }
        int iRCZ0V = rCZ0V(motionEvent);
        if (androidx.compose.ui.input.pointer.YcaGN.aXYSYCVY(iRCZ0V)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return androidx.compose.ui.input.pointer.YcaGN.eLbhX59K(iRCZ0V);
    }

    public final View e13FQ6(int accessibilityId, View currentView) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (Intrinsics.areEqual(declaredMethod.invoke(currentView, null), Integer.valueOf(accessibilityId))) {
                return currentView;
            }
            if (currentView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) currentView;
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View viewE13FQ6 = e13FQ6(accessibilityId, viewGroup.getChildAt(i10));
                    if (viewE13FQ6 != null) {
                        return viewE13FQ6;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.input.pointer.QLaNltKD
    public long eImdmIyv(long localPosition) {
        gGesuy64();
        long jOsx7Pl0E = EcP69.osx7Pl0E(this.viewToWindowMatrix, localPosition);
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E) + fu36n3.W7Cnq5.uTIfLNK0(this.windowPosition), fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E) + fu36n3.W7Cnq5.uYRSwDm(this.windowPosition));
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void eLbhX59K(androidx.compose.ui.node.EY5bX layoutNode) {
        this.measureAndLayoutDelegate.jdF33N(layoutNode);
        oZuW0(this, null, 1, null);
    }

    public final void elpzZmY() {
        getLocationOnScreen(this.tmpPositionArray);
        long j10 = this.globalPosition;
        int iZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(j10);
        int iQLLw0g = fxz8mb.SFMiYa.qLLw0g(j10);
        int[] iArr = this.tmpPositionArray;
        boolean z10 = false;
        int i10 = iArr[0];
        if (iZPJpxWz != i10 || iQLLw0g != iArr[1]) {
            this.globalPosition = fxz8mb.U080F.eszJ2B0a(i10, iArr[1]);
            if (iZPJpxWz != Integer.MAX_VALUE && iQLLw0g != Integer.MAX_VALUE) {
                getRoot().bzHsCEa().ceTXybVl().vtWRdB6();
                z10 = true;
            }
        }
        this.measureAndLayoutDelegate.eLbhX59K(z10);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void eszJ2B0a(boolean sendPointerUpdate) {
        Function0 function0;
        if (this.measureAndLayoutDelegate.uTIfLNK0() || this.measureAndLayoutDelegate.uYRSwDm()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (sendPointerUpdate) {
                try {
                    function0 = this.resendMotionEventOnLayout;
                } finally {
                    Trace.endSection();
                }
            } else {
                function0 = null;
            }
            if (this.measureAndLayoutDelegate.jAM6dcNA(function0)) {
                requestLayout();
            }
            androidx.compose.ui.node.CWlPQz9u.zDWsfFRp(this.measureAndLayoutDelegate, false, 1, null);
            supclA();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final View findViewByAccessibilityIdTraversal(int accessibilityId) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return e13FQ6(accessibilityId, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View focused, int direction) {
        if (focused != null) {
            fu36n3.HicDZW hicDZWEszJ2B0a = androidx.compose.ui.focus.Lx1jI.eszJ2B0a(focused);
            androidx.compose.ui.focus.N1vNRFSd n1vNRFSdZDWsfFRp = androidx.compose.ui.focus.Lx1jI.zDWsfFRp(direction);
            if (Intrinsics.areEqual(getFocusOwner().eszJ2B0a(n1vNRFSdZDWsfFRp != null ? n1vNRFSdZDWsfFRp.yxejkub() : androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.eszJ2B0a(), hicDZWEszJ2B0a, U080F.INSTANCE), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(focused, direction);
    }

    public final void gGesuy64() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            r5PETn();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.tmpPositionArray);
            int[] iArr = this.tmpPositionArray;
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.tmpPositionArray;
            this.windowPosition = fu36n3.GU39Hcg.eszJ2B0a(f10 - iArr2[0], f11 - iArr2[1]);
        }
    }

    public final long gbFHS2(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == Integer.MIN_VALUE) {
            return oG3PNj(0, size);
        }
        if (mode == 0) {
            return oG3PNj(0, IntCompanionObject.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return oG3PNj(size, size);
        }
        throw new IllegalStateException();
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this._androidViewsHandler;
        Intrinsics.checkNotNull(androidViewsHandler2);
        return androidViewsHandler2;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public xl5xlb0t.W7Cnq5 getAutofill() {
        return this._autofill;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public xl5xlb0t.XR9Xco getAutofillTree() {
        return this.autofillTree;
    }

    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    /* JADX INFO: renamed from: getContentCaptureManager$ui_release, reason: from getter */
    public final androidx.compose.ui.contentcapture.AAnYcst getContentCaptureManager() {
        return this.contentCaptureManager;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public fxz8mb.LNd998w getDensity() {
        return (fxz8mb.LNd998w) this.density.getValue();
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.draganddrop.RFQ3AA8 getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.focus.VI3TfJlk getFocusOwner() {
        return this.focusOwner;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        Unit unit;
        fu36n3.HicDZW hicDZWPv6OM = pv6OM();
        if (hicDZWPv6OM != null) {
            rect.left = Math.round(hicDZWPv6OM.rjljd6i());
            rect.top = Math.round(hicDZWPv6OM.q1ORKN());
            rect.right = Math.round(hicDZWPv6OM.zPJpxWz());
            rect.bottom = Math.round(hicDZWPv6OM.ivfTYNl());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.text.font.VI3TfJlk.AAnYcst getFontFamilyResolver() {
        return (androidx.compose.ui.text.font.VI3TfJlk.AAnYcst) this.fontFamilyResolver.getValue();
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.text.font.U080F.MY3jR getFontLoader() {
        return this.fontLoader;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.graphics.Uax1Qkb getGraphicsContext() {
        return this.graphicsContext;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public eypyc9v.MY3jR getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.measureAndLayoutDelegate.uTIfLNK0();
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public w55ucy1o.AAnYcst getInputModeManager() {
        return this._inputModeManager;
    }

    /* JADX INFO: renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, androidx.compose.ui.node.PNhZ1c
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return (fxz8mb.AXWzg4r) this.layoutDirection.getValue();
    }

    public long getMeasureIteration() {
        return this.measureAndLayoutDelegate.rJCQt16();
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.modifier.XbU7b getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.layout.CuakH3s9.MY3jR getPlacementScope() {
        return androidx.compose.ui.layout.IJQvNt.aXYSYCVY(this);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.input.pointer.H8UuVVi getPointerIconService() {
        return this.pointerIconService;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.node.EY5bX getRoot() {
        return this.root;
    }

    public androidx.compose.ui.node.Ctz0A getRootForTest() {
        return this.rootForTest;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        androidx.compose.ui.scrollcapture.Bv3FS bv3FS;
        if (Build.VERSION.SDK_INT < 31 || (bv3FS = this.scrollCapture) == null) {
            return false;
        }
        return bv3FS.eLbhX59K();
    }

    public androidx.compose.ui.semantics.VI3TfJlk getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.node.AfGFIA getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.node.ROakya getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public KPH7ZX6 getSoftwareKeyboardController() {
        return this.softwareKeyboardController;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.text.input.FsJiNjAN getTextInputService() {
        return this.textInputService;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public SvaBAkIt getTextToolbar() {
        return this.textToolbar;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public TEyEX getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final AAnYcst getViewTreeOwners() {
        return (AAnYcst) this.viewTreeOwners.getValue();
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public JyjRhy getWindowInfo() {
        return this._windowInfo;
    }

    public final int h50zL1N(MotionEvent motionEvent) {
        Object obj;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            this._windowInfo.aXYSYCVY(androidx.compose.ui.input.pointer.UvR31Td.aXYSYCVY(motionEvent.getMetaState()));
        }
        androidx.compose.ui.input.pointer.AliKj1I aliKj1IELbhX59K = this.motionEventAdapter.eLbhX59K(motionEvent, this);
        if (aliKj1IELbhX59K == null) {
            this.pointerInputEventProcessor.eLbhX59K();
            return androidx.compose.ui.input.pointer.ZKBAd.eszJ2B0a(false, false);
        }
        List listAXYSYCVY = aliKj1IELbhX59K.aXYSYCVY();
        int size = listAXYSYCVY.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i10 = size - 1;
            obj = listAXYSYCVY.get(size);
            if (((androidx.compose.ui.input.pointer.ItX6BnZf) obj).aXYSYCVY()) {
                break;
            }
            if (i10 < 0) {
                obj = null;
                break;
            }
            size = i10;
        }
        androidx.compose.ui.input.pointer.ItX6BnZf itX6BnZf = (androidx.compose.ui.input.pointer.ItX6BnZf) obj;
        if (itX6BnZf != null) {
            this.lastDownPointerPosition = itX6BnZf.osx7Pl0E();
        }
        int iAXYSYCVY = this.pointerInputEventProcessor.aXYSYCVY(aliKj1IELbhX59K, this, cNOKsX(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked == 0 || actionMasked == 5) && !androidx.compose.ui.input.pointer.YcaGN.eLbhX59K(iAXYSYCVY)) {
            this.motionEventAdapter.ivfTYNl(motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return iAXYSYCVY;
    }

    public final void htsFy(int virtualViewId, AccessibilityNodeInfo info, String extraDataKey) {
        int iIvfTYNl;
        if (Intrinsics.areEqual(extraDataKey, this.composeAccessibilityDelegate.m7KrVcu())) {
            int iIvfTYNl2 = this.composeAccessibilityDelegate.hOK23P5().ivfTYNl(virtualViewId, -1);
            if (iIvfTYNl2 != -1) {
                info.getExtras().putInt(extraDataKey, iIvfTYNl2);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(extraDataKey, this.composeAccessibilityDelegate.sVizei()) || (iIvfTYNl = this.composeAccessibilityDelegate.rrOpSI().ivfTYNl(virtualViewId, -1)) == -1) {
            return;
        }
        info.getExtras().putInt(extraDataKey, iIvfTYNl);
    }

    public final void jwHWK(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        r5PETn();
        long jOsx7Pl0E = EcP69.osx7Pl0E(this.viewToWindowMatrix, fu36n3.GU39Hcg.eszJ2B0a(motionEvent.getX(), motionEvent.getY()));
        this.windowPosition = fu36n3.GU39Hcg.eszJ2B0a(motionEvent.getRawX() - fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E), motionEvent.getRawY() - fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public final boolean k1RnCK1W(MotionEvent event) {
        boolean z10;
        float x10 = event.getX();
        if (Float.isInfinite(x10) || Float.isNaN(x10)) {
            z10 = true;
        } else {
            float y10 = event.getY();
            if (Float.isInfinite(y10) || Float.isNaN(y10)) {
                z10 = true;
            } else {
                float rawX = event.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z10 = true;
                } else {
                    float rawY = event.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
        }
        if (!z10) {
            int pointerCount = event.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                float x11 = event.getX(i10);
                if (Float.isInfinite(x11) || Float.isNaN(x11)) {
                    z10 = true;
                } else {
                    float y11 = event.getY(i10);
                    if (Float.isInfinite(y11) || Float.isNaN(y11) || (Build.VERSION.SDK_INT >= 29 && !IDClkQ0.eszJ2B0a.eszJ2B0a(event, i10))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    break;
                }
            }
        }
        return z10;
    }

    @Override // androidx.compose.ui.input.pointer.QLaNltKD
    public void mK94T(float[] localTransform) {
        gGesuy64();
        EcP69.uYRSwDm(localTransform, this.viewToWindowMatrix);
        QChIE25g.zPJpxWz(localTransform, fu36n3.W7Cnq5.uTIfLNK0(this.windowPosition), fu36n3.W7Cnq5.uYRSwDm(this.windowPosition), this.tmpMatrix);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void mTWLV(androidx.compose.ui.node.EY5bX layoutNode) {
        this.composeAccessibilityDelegate.gbFHS2(layoutNode);
        this.contentCaptureManager.jAM6dcNA(layoutNode);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void n84TFkA9(androidx.compose.ui.node.EY5bX node) {
        this.measureAndLayoutDelegate.bsO5Vo(node);
        cSo0B();
    }

    public final boolean nZaGFW(int focusDirection) {
        androidx.compose.ui.focus.N1vNRFSd.MY3jR mY3jR = androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY;
        if (androidx.compose.ui.focus.N1vNRFSd.q1ORKN(focusDirection, mY3jR.aXYSYCVY()) || androidx.compose.ui.focus.N1vNRFSd.q1ORKN(focusDirection, mY3jR.eLbhX59K())) {
            return false;
        }
        Integer numELbhX59K = androidx.compose.ui.focus.Lx1jI.eLbhX59K(focusDirection);
        if (numELbhX59K == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue = numELbhX59K.intValue();
        fu36n3.HicDZW hicDZWPv6OM = pv6OM();
        Rect rectEszJ2B0a = hicDZWPv6OM != null ? TeLT1.eszJ2B0a(hicDZWPv6OM) : null;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rectEszJ2B0a == null ? focusFinder.findNextFocus(this, findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(this, rectEszJ2B0a, iIntValue);
        if (viewFindNextFocus != null) {
            return androidx.compose.ui.focus.Lx1jI.aXYSYCVY(viewFindNextFocus, Integer.valueOf(iIntValue), rectEszJ2B0a);
        }
        return false;
    }

    public final void o2Yc6s8(AndroidViewHolder view) {
        sMxPLer(new NUIvmoc(view));
    }

    public final void oFBLnx7(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).qLLw0g();
            } else if (childAt instanceof ViewGroup) {
                oFBLnx7((ViewGroup) childAt);
            }
        }
    }

    public final long oG3PNj(int a10, int b10) {
        return ULong.m603constructorimpl(ULong.m603constructorimpl(b10) | ULong.m603constructorimpl(ULong.m603constructorimpl(a10) << 32));
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void oZ7qYn(androidx.compose.ui.node.EY5bX layoutNode, long constraints) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.measureAndLayoutDelegate.rtsRj(layoutNode, constraints);
            if (!this.measureAndLayoutDelegate.uTIfLNK0()) {
                androidx.compose.ui.node.CWlPQz9u.zDWsfFRp(this.measureAndLayoutDelegate, false, 1, null);
                supclA();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a;
        androidx.lifecycle.VI3TfJlk lifecycle;
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a2;
        xl5xlb0t.LNd998w lNd998w;
        super.onAttachedToWindow();
        this._windowInfo.eLbhX59K(hasWindowFocus());
        asrpyB(getRoot());
        ax4dV(getRoot());
        getSnapshotObserver().qLLw0g();
        if (dhljW() && (lNd998w = this._autofill) != null) {
            xl5xlb0t.Jg4Z0Io9.eszJ2B0a.eszJ2B0a(lNd998w);
        }
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a3 = androidx.lifecycle.ROakya.eszJ2B0a(this);
        sw8h7mi.JQAVH jqavhEszJ2B0a = sw8h7mi.SFMiYa.eszJ2B0a(this);
        AAnYcst viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.VI3TfJlk lifecycle2 = null;
        if (viewTreeOwners == null || (rkdvoZEszJ2B0a3 != null && jqavhEszJ2B0a != null && (rkdvoZEszJ2B0a3 != viewTreeOwners.eszJ2B0a() || jqavhEszJ2B0a != viewTreeOwners.eszJ2B0a()))) {
            if (rkdvoZEszJ2B0a3 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (jqavhEszJ2B0a == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (rkdvoZEszJ2B0a = viewTreeOwners.eszJ2B0a()) != null && (lifecycle = rkdvoZEszJ2B0a.getLifecycle()) != null) {
                lifecycle.zDWsfFRp(this);
            }
            rkdvoZEszJ2B0a3.getLifecycle().eszJ2B0a(this);
            AAnYcst aAnYcst = new AAnYcst(rkdvoZEszJ2B0a3, jqavhEszJ2B0a);
            set_viewTreeOwners(aAnYcst);
            Function1 function1 = this.onViewTreeOwnersAvailable;
            if (function1 != null) {
                function1.invoke(aAnYcst);
            }
            this.onViewTreeOwnersAvailable = null;
        }
        this._inputModeManager.aXYSYCVY(isInTouchMode() ? w55ucy1o.MY3jR.aXYSYCVY.aXYSYCVY() : w55ucy1o.MY3jR.aXYSYCVY.eszJ2B0a());
        AAnYcst viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (rkdvoZEszJ2B0a2 = viewTreeOwners2.eszJ2B0a()) != null) {
            lifecycle2 = rkdvoZEszJ2B0a2.getLifecycle();
        }
        if (lifecycle2 == null) {
            hery3p.MY3jR.eLbhX59K("No lifecycle owner exists");
            throw new KotlinNothingValueException();
        }
        lifecycle2.eszJ2B0a(this);
        lifecycle2.eszJ2B0a(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            Qq2TyU2J.eszJ2B0a.aXYSYCVY(this);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        O0DWnU o0DWnU = (O0DWnU) androidx.compose.ui.Gyx10a.eLbhX59K(this.textInputSessionMutex);
        return o0DWnU == null ? this.legacyTextInputServiceAndroid.jAM6dcNA() : o0DWnU.ivfTYNl();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        setDensity(fxz8mb.MY3jR.eszJ2B0a(getContext()));
        if (yRhi0ouT(newConfig) != this.currentFontWeightAdjustment) {
            this.currentFontWeightAdjustment = yRhi0ouT(newConfig);
            setFontFamilyResolver(androidx.compose.ui.text.font.AXWzg4r.eszJ2B0a(getContext()));
        }
        this.configurationChangeObserver.invoke(newConfig);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        O0DWnU o0DWnU = (O0DWnU) androidx.compose.ui.Gyx10a.eLbhX59K(this.textInputSessionMutex);
        return o0DWnU == null ? this.legacyTextInputServiceAndroid.yxejkub(outAttrs) : o0DWnU.zDWsfFRp(outAttrs);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] virtualIds, int[] supportedFormats, Consumer requestsCollector) {
        this.contentCaptureManager.mTWLV(virtualIds, supportedFormats, requestsCollector);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        xl5xlb0t.LNd998w lNd998w;
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a;
        super.onDetachedFromWindow();
        getSnapshotObserver().q1ORKN();
        AAnYcst viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.VI3TfJlk lifecycle = (viewTreeOwners == null || (rkdvoZEszJ2B0a = viewTreeOwners.eszJ2B0a()) == null) ? null : rkdvoZEszJ2B0a.getLifecycle();
        if (lifecycle == null) {
            hery3p.MY3jR.eLbhX59K("No lifecycle owner exists");
            throw new KotlinNothingValueException();
        }
        lifecycle.zDWsfFRp(this.contentCaptureManager);
        lifecycle.zDWsfFRp(this);
        if (dhljW() && (lNd998w = this._autofill) != null) {
            xl5xlb0t.Jg4Z0Io9.eszJ2B0a.aXYSYCVY(lNd998w);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            Qq2TyU2J.eszJ2B0a.eszJ2B0a(this);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (gainFocus || hasFocus()) {
            return;
        }
        getFocusOwner().mTWLV();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) throws Throwable {
        this.measureAndLayoutDelegate.jAM6dcNA(this.resendMotionEventOnLayout);
        this.onMeasureConstraints = null;
        elpzZmY();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, r10 - l10, b10 - t10);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                asrpyB(getRoot());
            }
            long jGbFHS2 = gbFHS2(widthMeasureSpec);
            int iM603constructorimpl = (int) ULong.m603constructorimpl(jGbFHS2 >>> 32);
            int iM603constructorimpl2 = (int) ULong.m603constructorimpl(jGbFHS2 & 4294967295L);
            long jGbFHS3 = gbFHS2(heightMeasureSpec);
            long jEszJ2B0a = fxz8mb.AAnYcst.aXYSYCVY.eszJ2B0a(iM603constructorimpl, iM603constructorimpl2, (int) ULong.m603constructorimpl(jGbFHS3 >>> 32), (int) ULong.m603constructorimpl(4294967295L & jGbFHS3));
            fxz8mb.AAnYcst aAnYcst = this.onMeasureConstraints;
            boolean zOsx7Pl0E = false;
            if (aAnYcst == null) {
                this.onMeasureConstraints = fxz8mb.AAnYcst.eszJ2B0a(jEszJ2B0a);
                this.wasMeasuredWithMultipleConstraints = false;
            } else {
                if (aAnYcst != null) {
                    zOsx7Pl0E = fxz8mb.AAnYcst.osx7Pl0E(aAnYcst.jAM6dcNA(), jEszJ2B0a);
                }
                if (!zOsx7Pl0E) {
                    this.wasMeasuredWithMultipleConstraints = true;
                }
            }
            this.measureAndLayoutDelegate.egsKh(jEszJ2B0a);
            this.measureAndLayoutDelegate.oyaOvpOs();
            setMeasuredDimension(getRoot().getWidth(), getRoot().getHeight());
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().getHeight(), 1073741824));
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure structure, int flags) {
        xl5xlb0t.LNd998w lNd998w;
        if (!dhljW() || structure == null || (lNd998w = this._autofill) == null) {
            return;
        }
        xl5xlb0t.XbU7b.aXYSYCVY(lNd998w, structure);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onResume(androidx.lifecycle.RkdvoZ owner) {
        setShowLayoutBounds(INSTANCE.aXYSYCVY());
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        if (this.superclassInitComplete) {
            fxz8mb.AXWzg4r aXWzg4rIvfTYNl = androidx.compose.ui.focus.Lx1jI.ivfTYNl(layoutDirection);
            if (aXWzg4rIvfTYNl == null) {
                aXWzg4rIvfTYNl = fxz8mb.AXWzg4r.Ltr;
            }
            setLayoutDirection(aXWzg4rIvfTYNl);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(Rect localVisibleRect, Point windowOffset, Consumer targets) {
        androidx.compose.ui.scrollcapture.Bv3FS bv3FS;
        if (Build.VERSION.SDK_INT < 31 || (bv3FS = this.scrollCapture) == null) {
            return;
        }
        bv3FS.zDWsfFRp(this, getSemanticsOwner(), getCoroutineContext(), targets);
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray response) {
        androidx.compose.ui.contentcapture.AAnYcst aAnYcst = this.contentCaptureManager;
        aAnYcst.n84TFkA9(aAnYcst, response);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        boolean zAXYSYCVY;
        this._windowInfo.eLbhX59K(hasWindowFocus);
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(hasWindowFocus);
        if (!hasWindowFocus || getShowLayoutBounds() == (zAXYSYCVY = INSTANCE.aXYSYCVY())) {
            return;
        }
        setShowLayoutBounds(zAXYSYCVY);
        bsO5Vo();
    }

    public final void oqgjooY(AndroidViewHolder view, androidx.compose.ui.node.EY5bX layoutNode) {
        getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(view, layoutNode);
        getAndroidViewsHandler$ui_release().addView(view);
        getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(layoutNode, view);
        view.setImportantForAccessibility(1);
        androidx.core.view.B7egvu.iQPti(view, new LNd998w(layoutNode, this));
    }

    public final boolean pGHyP(MotionEvent event) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f10 = -event.getAxisValue(26);
        return getFocusOwner().rJCQt16(new cx9d3.RFQ3AA8(androidx.core.view.Q5YIo.qLLw0g(viewConfiguration, getContext()) * f10, f10 * androidx.core.view.Q5YIo.osx7Pl0E(viewConfiguration, getContext()), event.getEventTime(), event.getDeviceId()));
    }

    public final boolean pIeOLUO0(MotionEvent event) {
        int actionMasked;
        return event.getButtonState() != 0 || (actionMasked = event.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    public final Object pXVfQS(Continuation continuation) {
        Object objNyeBEo = this.composeAccessibilityDelegate.nyeBEo(continuation);
        return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
    }

    public final boolean pfHToxF(androidx.compose.ui.node.FtRxP0tp layer) {
        if (this.viewLayersContainer != null) {
            ViewLayer.INSTANCE.aXYSYCVY();
        }
        this.layerCache.eLbhX59K(layer);
        return true;
    }

    public final fu36n3.HicDZW pv6OM() {
        if (isFocused()) {
            return getFocusOwner().uYRSwDm();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return androidx.compose.ui.focus.Lx1jI.eszJ2B0a(viewFindFocus);
        }
        return null;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void q1ORKN(androidx.compose.ui.node.EY5bX layoutNode, boolean affectsLookahead, boolean forceRequest) {
        if (affectsLookahead) {
            if (this.measureAndLayoutDelegate.nyeBEo(layoutNode, forceRequest)) {
                oZuW0(this, null, 1, null);
            }
        } else if (this.measureAndLayoutDelegate.gA0EO(layoutNode, forceRequest)) {
            oZuW0(this, null, 1, null);
        }
    }

    public final View qCP0O(int direction) {
        View viewFindNextFocus = this;
        while (viewFindNextFocus != null) {
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, direction);
            if (viewFindNextFocus != null && !QChIE25g.ivfTYNl(this, viewFindNextFocus)) {
                return viewFindNextFocus;
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void qLLw0g() {
        if (this.observationClearRequested) {
            getSnapshotObserver().aXYSYCVY();
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            oFBLnx7(androidViewsHandler);
        }
        while (this.endApplyChangesListeners.eImdmIyv()) {
            int iBsO5Vo = this.endApplyChangesListeners.bsO5Vo();
            for (int i10 = 0; i10 < iBsO5Vo; i10++) {
                Function0 function0 = (Function0) this.endApplyChangesListeners.oyaOvpOs()[i10];
                this.endApplyChangesListeners.z3luKc(i10, null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.gA0EO(0, iBsO5Vo);
        }
    }

    public final void r5PETn() {
        this.matrixToWindow.eszJ2B0a(this, this.viewToWindowMatrix);
        LzHtV.eszJ2B0a(this.viewToWindowMatrix, this.windowToViewMatrix);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    public final int rCZ0V(MotionEvent motionEvent) {
        AndroidComposeView androidComposeView;
        int i10;
        removeCallbacks(this.resendMotionEventRunnable);
        try {
            jwHWK(motionEvent);
            boolean z10 = true;
            this.forceUseMatrixCache = true;
            eszJ2B0a(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.previousMotionEvent;
                boolean z11 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    try {
                        if (zgyCN88q(motionEvent, motionEvent2)) {
                            if (pIeOLUO0(motionEvent2)) {
                                this.pointerInputEventProcessor.eLbhX59K();
                            } else if (motionEvent2.getActionMasked() != 10 && z11) {
                                tV9jQB5(this, motionEvent2, 10, motionEvent2.getEventTime(), false, 8, null);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Trace.endSection();
                        throw th;
                    }
                }
                boolean z12 = motionEvent.getToolType(0) == 3;
                if (z11 || !z12 || actionMasked == 3 || actionMasked == 9 || !cNOKsX(motionEvent)) {
                    androidComposeView = this;
                    i10 = 9;
                } else {
                    i10 = 9;
                    androidComposeView = this;
                    tV9jQB5(androidComposeView, motionEvent, 9, motionEvent.getEventTime(), false, 8, null);
                }
                if (motionEvent2 != 0) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = androidComposeView.previousMotionEvent;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = androidComposeView.previousMotionEvent;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == i10 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            androidComposeView.motionEventAdapter.ivfTYNl(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = androidComposeView.previousMotionEvent;
                        float x10 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = androidComposeView.previousMotionEvent;
                        boolean z13 = (x10 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = androidComposeView.previousMotionEvent;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z10 = false;
                        }
                        if (z13 || z10) {
                            if (pointerId >= 0) {
                                androidComposeView.motionEventAdapter.ivfTYNl(pointerId);
                            }
                            androidComposeView.pointerInputEventProcessor.eszJ2B0a();
                        }
                    }
                }
                androidComposeView.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                int iH50zL1N = h50zL1N(motionEvent);
                Trace.endSection();
                androidComposeView.forceUseMatrixCache = false;
                return iH50zL1N;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            this.forceUseMatrixCache = false;
            throw th4;
        }
    }

    public final boolean rE2D9ww(androidx.compose.ui.focus.N1vNRFSd focusDirection, fu36n3.HicDZW previouslyFocusedRect) {
        Integer numELbhX59K;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((focusDirection == null || (numELbhX59K = androidx.compose.ui.focus.Lx1jI.eLbhX59K(focusDirection.yxejkub())) == null) ? 130 : numELbhX59K.intValue(), previouslyFocusedRect != null ? TeLT1.eszJ2B0a(previouslyFocusedRect) : null);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void rJCQt16(androidx.compose.ui.node.EY5bX layoutNode, boolean affectsLookahead) {
        this.measureAndLayoutDelegate.rjljd6i(layoutNode, affectsLookahead);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        if (isFocused()) {
            return true;
        }
        if (getFocusOwner().q1ORKN().getHasFocus()) {
            return super.requestFocus(direction, previouslyFocusedRect);
        }
        androidx.compose.ui.focus.N1vNRFSd n1vNRFSdZDWsfFRp = androidx.compose.ui.focus.Lx1jI.zDWsfFRp(direction);
        int iYxejkub = n1vNRFSdZDWsfFRp != null ? n1vNRFSdZDWsfFRp.yxejkub() : androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.aXYSYCVY();
        Boolean boolEszJ2B0a = getFocusOwner().eszJ2B0a(iYxejkub, previouslyFocusedRect != null ? TeLT1.ivfTYNl(previouslyFocusedRect) : null, new O5Z56VT6(iYxejkub));
        if (boolEszJ2B0a != null) {
            return boolEszJ2B0a.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public long rjljd6i(long positionInWindow) {
        gGesuy64();
        return EcP69.osx7Pl0E(this.windowToViewMatrix, positionInWindow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.node.PNhZ1c
    public Object rtsRj(Function2 function2, Continuation continuation) {
        H8UuVVi h8UuVVi;
        if (continuation instanceof H8UuVVi) {
            h8UuVVi = (H8UuVVi) continuation;
            int i10 = h8UuVVi.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h8UuVVi.label = i10 - Integer.MIN_VALUE;
            } else {
                h8UuVVi = new H8UuVVi(continuation);
            }
        } else {
            h8UuVVi = new H8UuVVi(continuation);
        }
        Object obj = h8UuVVi.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = h8UuVVi.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AtomicReference atomicReference = this.textInputSessionMutex;
            LksRT6 lksRT6 = new LksRT6();
            h8UuVVi.label = 1;
            if (androidx.compose.ui.Gyx10a.zDWsfFRp(atomicReference, lksRT6, function2, h8UuVVi) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void sMxPLer(Function0 listener) {
        if (this.endApplyChangesListeners.uYRSwDm(listener)) {
            return;
        }
        this.endApplyChangesListeners.eLbhX59K(listener);
    }

    public void setAccessibilityEventBatchIntervalMillis(long intervalMillis) {
        this.composeAccessibilityDelegate.r5PETn(intervalMillis);
    }

    public final void setConfigurationChangeObserver(Function1<? super Configuration, Unit> function1) {
        this.configurationChangeObserver = function1;
    }

    public final void setContentCaptureManager$ui_release(androidx.compose.ui.contentcapture.AAnYcst aAnYcst) {
        this.contentCaptureManager = aAnYcst;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public void setCoroutineContext(CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
        androidx.compose.ui.node.JQAVH jqavhQLLw0g = getRoot().e13FQ6().qLLw0g();
        if (jqavhQLLw0g instanceof androidx.compose.ui.input.pointer.Kuh1mAB7) {
            ((androidx.compose.ui.input.pointer.Kuh1mAB7) jqavhQLLw0g).iQJlO();
        }
        int iEszJ2B0a = androidx.compose.ui.node.Db8eU7XV.eszJ2B0a(16);
        if (!jqavhQLLw0g.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("visitSubtree called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jqavhQLLw0g.wtGiK9b().fxjjp3L();
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(jqavhQLLw0g);
        androidx.compose.ui.node.AL02fFI aL02fFI = new androidx.compose.ui.node.AL02fFI();
        while (eY5bXUTIfLNK0 != null) {
            if (rfq3aa8Fxjjp3L == null) {
                rfq3aa8Fxjjp3L = eY5bXUTIfLNK0.e13FQ6().qLLw0g();
            }
            if ((rfq3aa8Fxjjp3L.zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8Fxjjp3L != null) {
                    if ((rfq3aa8Fxjjp3L.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8Fxjjp3L;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof androidx.compose.ui.node.Wg91SLQ) {
                                androidx.compose.ui.node.Wg91SLQ wg91SLQ = (androidx.compose.ui.node.Wg91SLQ) DUI84;
                                if (wg91SLQ instanceof androidx.compose.ui.input.pointer.Kuh1mAB7) {
                                    ((androidx.compose.ui.input.pointer.Kuh1mAB7) wg91SLQ).iQJlO();
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L();
                }
            }
            aL02fFI.eLbhX59K(eY5bXUTIfLNK0.cNOKsX());
            eY5bXUTIfLNK0 = aL02fFI.eszJ2B0a() ? (androidx.compose.ui.node.EY5bX) aL02fFI.aXYSYCVY() : null;
            rfq3aa8Fxjjp3L = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j10) {
        this.lastMatrixRecalculationAnimationTime = j10;
    }

    public final void setOnViewTreeOwnersAvailable(Function1<? super AAnYcst, Unit> callback) {
        AAnYcst viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.onViewTreeOwnersAvailable = callback;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void setShowLayoutBounds(boolean z10) {
        this.showLayoutBounds = z10;
    }

    public final void sgCXktTD() {
        if (isFocused() || hasFocus()) {
            super.clearFocus();
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void supclA() {
        if (this.isPendingInteropViewLayoutChangeDispatch) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.isPendingInteropViewLayoutChangeDispatch = false;
        }
    }

    public final boolean sxIF4R1(androidx.compose.ui.draganddrop.GU39Hcg transferData, long decorationSize, Function1 drawDragDecoration) {
        Resources resources = getContext().getResources();
        return AliKj1I.eszJ2B0a.eszJ2B0a(this, transferData, new androidx.compose.ui.draganddrop.MY3jR(fxz8mb.XbU7b.eszJ2B0a(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), decorationSize, drawDragDecoration, null));
    }

    public final boolean u4hrVG5i(MotionEvent event) {
        MotionEvent motionEvent;
        return (event.getPointerCount() == 1 && (motionEvent = this.previousMotionEvent) != null && motionEvent.getPointerCount() == event.getPointerCount() && event.getRawX() == motionEvent.getRawX() && event.getRawY() == motionEvent.getRawY()) ? false : true;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public long uYRSwDm(long localPosition) {
        gGesuy64();
        return EcP69.osx7Pl0E(this.viewToWindowMatrix, localPosition);
    }

    public final void xAepMXB(MotionEvent motionEvent, int action, long eventTime, boolean forceHover) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (action != 9 && action != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            pointerPropertiesArr[i10] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
        }
        int i12 = 0;
        while (i12 < pointerCount) {
            int i13 = ((actionIndex < 0 || i12 < actionIndex) ? 0 : 1) + i12;
            motionEvent.getPointerProperties(i13, pointerPropertiesArr[i12]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i12];
            motionEvent.getPointerCoords(i13, pointerCoords);
            long jEImdmIyv = eImdmIyv(fu36n3.GU39Hcg.eszJ2B0a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = fu36n3.W7Cnq5.uTIfLNK0(jEImdmIyv);
            pointerCoords.y = fu36n3.W7Cnq5.uYRSwDm(jEImdmIyv);
            i12++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? eventTime : motionEvent.getDownTime(), eventTime, action, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), forceHover ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        androidx.compose.ui.input.pointer.AliKj1I aliKj1IELbhX59K = this.motionEventAdapter.eLbhX59K(motionEventObtain, this);
        Intrinsics.checkNotNull(aliKj1IELbhX59K);
        this.pointerInputEventProcessor.aXYSYCVY(aliKj1IELbhX59K, this, true);
        motionEventObtain.recycle();
    }

    public final int yRhi0ouT(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    @Override // androidx.compose.ui.input.pointer.QLaNltKD
    public long yxejkub(long positionOnScreen) {
        gGesuy64();
        return EcP69.osx7Pl0E(this.windowToViewMatrix, fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(positionOnScreen) - fu36n3.W7Cnq5.uTIfLNK0(this.windowPosition), fu36n3.W7Cnq5.uYRSwDm(positionOnScreen) - fu36n3.W7Cnq5.uYRSwDm(this.windowPosition)));
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void zDWsfFRp(View view) {
        this.isPendingInteropViewLayoutChangeDispatch = true;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void zPJpxWz(androidx.compose.ui.node.EY5bX layoutNode, boolean affectsLookahead, boolean forceRequest, boolean scheduleMeasureAndLayout) {
        if (affectsLookahead) {
            if (this.measureAndLayoutDelegate.wtGiK9b(layoutNode, forceRequest) && scheduleMeasureAndLayout) {
                bJd1xA(layoutNode);
                return;
            }
            return;
        }
        if (this.measureAndLayoutDelegate.fk0tr(layoutNode, forceRequest) && scheduleMeasureAndLayout) {
            bJd1xA(layoutNode);
        }
    }

    public final boolean zgyCN88q(MotionEvent event, MotionEvent lastEvent) {
        return (lastEvent.getSource() == event.getSource() && lastEvent.getToolType(0) == event.getToolType(0)) ? false : true;
    }

    public final boolean zlPyDfl(androidx.compose.ui.node.EY5bX eY5bX) {
        if (this.wasMeasuredWithMultipleConstraints) {
            return true;
        }
        androidx.compose.ui.node.EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
        return (eY5bXRCZ0V == null || eY5bXRCZ0V.sVizei()) ? false : true;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        Intrinsics.checkNotNull(child);
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(child, index, layoutParams);
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.platform.HicDZW getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public androidx.compose.ui.platform.JQAVH getClipboardManager() {
        return this.clipboardManager;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = width;
        layoutParamsGenerateDefaultLayoutParams.height = height;
        Unit unit = Unit.INSTANCE;
        addView(child, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        addView(child, -1, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        addViewInLayout(child, index, params, true);
    }

    @Deprecated(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // androidx.compose.ui.node.PNhZ1c
    public void oyaOvpOs(androidx.compose.ui.node.EY5bX node) {
    }
}
