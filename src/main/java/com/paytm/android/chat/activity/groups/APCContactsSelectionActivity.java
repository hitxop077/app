package com.paytm.android.chat.activity.groups;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.D4KLUvX;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.paytm.android.chat.activity.ChatSearchActivity;
import com.paytm.android.chat.base.APCBaseActivity;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.CustomAmountTextInputEditText;
import com.paytm.android.chat.view.AmountInputLayout;
import com.paytm.android.chat.view.ChatHeadView;
import com.paytm.android.chat.viewmodels.VPCContactSelectionVM;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.RoboTextView;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007*\u0002ü\u0001\b\u0007\u0018\u0000 \u0080\u00022\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u0006:\u0002\u0081\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\bJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\tH\u0003¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\bJ\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010\bJ\u000f\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010\bJ\u0019\u00103\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\"H\u0002¢\u0006\u0004\b3\u0010-J\u000f\u00104\u001a\u00020\"H\u0002¢\u0006\u0004\b4\u0010$J/\u0010;\u001a\u00020:2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00108\u001a\u0002052\u0006\u00109\u001a\u000205H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020\"H\u0002¢\u0006\u0004\bC\u0010-J\u000f\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010\bJ!\u0010H\u001a\u00020\t2\u0006\u0010E\u001a\u00020\r2\b\b\u0002\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\tH\u0002¢\u0006\u0004\bJ\u0010\bJ\u000f\u0010K\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010\bJ\u000f\u0010L\u001a\u00020\tH\u0014¢\u0006\u0004\bL\u0010\bJ\u000f\u0010M\u001a\u00020\tH\u0014¢\u0006\u0004\bM\u0010\bJ\u0017\u0010N\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\tH\u0014¢\u0006\u0004\bP\u0010\bJ\u000f\u0010Q\u001a\u00020\tH\u0014¢\u0006\u0004\bQ\u0010\bJ\u0017\u0010T\u001a\u00020\t2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\t2\u0006\u0010V\u001a\u00020RH\u0016¢\u0006\u0004\bW\u0010UJ\u0017\u0010Z\u001a\u00020\"2\u0006\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\tH\u0014¢\u0006\u0004\b\\\u0010\bR\u001b\u0010a\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010p\u001a\u00020j8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\bL\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010x\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR#\u0010\u0080\u0001\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008f\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u008f\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0097\u0001R\u001a\u0010 \u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0097\u0001R\u001a\u0010¢\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010\u008b\u0001R\u001a\u0010¤\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0001\u0010\u008b\u0001R\u001a\u0010¦\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010\u008f\u0001R\u001a\u0010¨\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010\u008b\u0001R\u001a\u0010¬\u0001\u001a\u00030©\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001a\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¸\u0001\u001a\u00030µ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010º\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010\u008f\u0001R\u001c\u0010¾\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001c\u0010Æ\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010\u0083\u0001R\u001b\u0010Í\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010Á\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u008f\u0001R\u0019\u0010Ò\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001f\u0010Ö\u0001\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\u000f\n\u0005\bÓ\u0001\u0010^\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u001a\u0010Ú\u0001\u001a\u00030×\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001a\u0010Þ\u0001\u001a\u00030Û\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001a\u0010â\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001a\u0010æ\u0001\u001a\u00030ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u0018\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001a\u0010ì\u0001\u001a\u00030é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010ó\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0019\u0010ù\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010Ñ\u0001R\u0019\u0010û\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010ò\u0001R\u0018\u0010ÿ\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001¨\u0006\u0082\u0002"}, d2 = {"Lcom/paytm/android/chat/activity/groups/APCContactsSelectionActivity;", "Lcom/paytm/android/chat/base/APCBaseActivity;", "LM2/MY3jR;", "Lcom/paytm/android/chat/viewmodels/VPCContactSelectionVM;", "LY2/JQAVH;", "Lg2/W7Cnq5$AAnYcst;", "Lg2/Gyx10a$MY3jR;", "<init>", "()V", "", "tGEOvI2", "eKMa02P", "clearSearch", "", "cause", "pWVfDNv", "(Ljava/lang/String;)V", "LY2/JQAVH$XbU7b;", "state", "nZA6mbkU", "(LY2/JQAVH$XbU7b;)V", "LY2/JQAVH$SFMiYa;", "sxFvHXY", "(LY2/JQAVH$SFMiYa;)V", "Lcom/paytm/android/chat/activity/groups/Q5YIo;", "qg4zObi", "()Lcom/paytm/android/chat/activity/groups/Q5YIo;", "initClickListeners", "zECWbFJ", "hbAvDA5", "Landroid/widget/FrameLayout;", "flContacts", "yfybksym", "(Landroid/widget/FrameLayout;)V", "", "dxmdhl6", "()Z", "wPmIc", "fNlKEW8", "rnrPz2FW", "ekiPo", "rVUZ0kT", "h8vFiYqL", "areFilteredGroups", "bPMWP", "(Z)V", "areFilteredContacts", "y2LsG", "ymaVJO", "bHQIPFRl", "isFromEmbeddedView", "jbJcSKo", "xdu68", "", "addDuration", "changeDuration", "moveDuration", "removeDuration", "Landroidx/recyclerview/widget/HicDZW;", "oXeC8", "(JJJJ)Landroidx/recyclerview/widget/HicDZW;", "Lcom/paytm/android/chat/activity/groups/B7egvu;", "mode", "", "jm5yZfKh", "(Lcom/paytm/android/chat/activity/groups/B7egvu;)I", "show", "cHqesYC", "zQo6G", "message", "Lcom/paytm/android/chat/utils/UjGBKKw;", p497q7.SFMiYa.INSURANCE_VARIENT, "k5jtefQd", "(Ljava/lang/String;Lcom/paytm/android/chat/utils/UjGBKKw;)V", "oXxpXY", "oBgel", "sRtu3PUY", "dUMDR3", "yhZm6", "(LY2/JQAVH;)V", "onStart", "onStop", "Lcom/paytm/android/chat/contact/XbU7b;", "contactItemModel", "fIz14cTt", "(Lcom/paytm/android/chat/contact/XbU7b;)V", "chatContactItemModel", "gOqrBax", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "onDestroy", "xnFvJEz", "Lkotlin/Lazy;", "mOqPmzTu", "()LM2/MY3jR;", "binding", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "cOkM2", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "ytgMq", "LR2/N1vNRFSd;", "z8FYmQ", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "Lcom/paytm/android/chat/GU39Hcg;", "lw3QOa", "Lcom/paytm/android/chat/GU39Hcg;", "jpIDt", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "Landroid/widget/ImageView;", "qLTwSRg", "Landroid/widget/ImageView;", "ivClear", "Landroid/widget/EditText;", "kEFka3", "Landroid/widget/EditText;", "etSearch", "Landroidx/constraintlayout/widget/ConstraintLayout;", "nhkrxQ", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSearch", "Landroid/widget/TextView;", "gzG2nSGx", "Landroid/widget/TextView;", "tvSelectedHeader", "aunfN", "tvRemoveAll", "lxTJQA", "tvContactsHeader", "Landroidx/recyclerview/widget/RecyclerView;", "c7YX1WU9", "Landroidx/recyclerview/widget/RecyclerView;", "rvContacts", "Landroid/widget/Button;", "unpHX", "Landroid/widget/Button;", "btnContinueFloater", "jac3rpKK", "rvSelectedContacts", "egwiL", "rvExistingGroups", "hPPIn", "layoutNoSearchResults", "tEbMphw", "contactAccess", "vzUOf", "tvNoResultsDesc", "tsE7SX", "constraint", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "rNBr2J6", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "collapsingToolbar", "Landroidx/appcompat/widget/Toolbar;", "gWHlGdCk", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "mmRtg", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Landroid/widget/LinearLayout;", "iAc5tE", "Landroid/widget/LinearLayout;", "errorLayout", "jjhZYMmG", "tvErrorMessage", "Lcom/paytm/android/chat/view/ChatHeadView;", "xDFeab8G", "Lcom/paytm/android/chat/view/ChatHeadView;", "ivGroupIcon", "Lcom/google/android/material/textfield/TextInputEditText;", "kTQyJgB", "Lcom/google/android/material/textfield/TextInputEditText;", "etGroupName", "Lcom/paytm/android/chat/view/AmountInputLayout;", "qfNLGfG", "Lcom/paytm/android/chat/view/AmountInputLayout;", "amountInputLayout", "Lcom/paytm/utility/RoboTextView;", "iKLSkMU1", "Lcom/paytm/utility/RoboTextView;", "tvRupeeSymbol", "pl7gz", "ivGreenTick", "etGroupNameSplit", "utI2b6", "tvRemainingNameLimit", "qIFPdAS", "I", "numberOfOtherMembersAllowed", "rIHX3", "rezJjFJo", "()Lcom/paytm/android/chat/viewmodels/VPCContactSelectionVM;", "viewModel", "Lg2/W7Cnq5;", "rVVCuD", "Lg2/W7Cnq5;", "contactsSelectionAdapter", "Lg2/Gyx10a;", "jG3Kcwxd", "Lg2/Gyx10a;", "selectedContactAdapter", "Lg2/HicDZW;", "pLwVUFgf", "Lg2/HicDZW;", "existingGroupAdapter", "Lcom/paytm/android/chat/activity/groups/Db8eU7XV;", "x7Pg0Y", "Lcom/paytm/android/chat/activity/groups/Db8eU7XV;", "splitLaunchParam", "lMYBjm1Z", "Lcom/paytm/android/chat/activity/groups/B7egvu;", "Lcom/paytm/android/chat/activity/groups/DrXCNOo9;", "fhDfH", "Lcom/paytm/android/chat/activity/groups/DrXCNOo9;", "source", "Lcom/google/android/material/snackbar/Snackbar;", "xKNXp", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "w8CBmK", "Ljava/lang/String;", "groupNameUrl", "Lkotlinx/coroutines/IDClkQ0;", "yTL1Gt", "Lkotlinx/coroutines/IDClkQ0;", "searchJob", "cYUiV", "chatGroupMaxMembers", "v89owQ", "chatContactAccessPrivacyPolicyUrl", "com/paytm/android/chat/activity/groups/APCContactsSelectionActivity$finishBroadcast$1", "pJRO5", "Lcom/paytm/android/chat/activity/groups/APCContactsSelectionActivity$finishBroadcast$1;", "finishBroadcast", "t6vEnjR", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCContactsSelectionActivity extends APCBaseActivity<M2.MY3jR, VPCContactSelectionVM, Y2.JQAVH> implements g2.W7Cnq5.AAnYcst, g2.Gyx10a.MY3jR {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView tvRemoveAll;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public RecyclerView rvContacts;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public int chatGroupMaxMembers;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public TextInputEditText etGroupNameSplit;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public RecyclerView rvExistingGroups;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView tvSelectedHeader;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public ConstraintLayout layoutNoSearchResults;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public LinearLayout errorLayout;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public RoboTextView tvRupeeSymbol;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public p186g2.Gyx10a selectedContactAdapter;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public RecyclerView rvSelectedContacts;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public TextView tvErrorMessage;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public EditText etSearch;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public TextInputEditText etGroupName;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public TextView tvContactsHeader;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public ConstraintLayout clSearch;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public p186g2.HicDZW existingGroupAdapter;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public ImageView ivGreenTick;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public int numberOfOtherMembersAllowed;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ImageView ivClear;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public AmountInputLayout amountInputLayout;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public CollapsingToolbarLayout collapsingToolbar;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public p186g2.W7Cnq5 contactsSelectionAdapter;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ConstraintLayout contactAccess;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public ConstraintLayout constraint;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Button btnContinueFloater;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public TextView tvRemainingNameLimit;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView tvNoResultsDesc;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public Db8eU7XV splitLaunchParam;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public ChatHeadView ivGroupIcon;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public Snackbar snackbar;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public IDClkQ0 searchJob;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gCEutX = 8;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, RFQ3AA8.INSTANCE);

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPCContactSelectionVM.class), new com.paytm.android.chat.base.RFQ3AA8(this), new com.paytm.android.chat.base.LNd998w(this), null, 8, null);

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public B7egvu mode = B7egvu.ON_CREATE_GROUP_CLICK;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public DrXCNOo9 source = DrXCNOo9.AAnYcst.INSTANCE;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public String groupNameUrl = "";

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public String chatContactAccessPrivacyPolicyUrl = "";

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public final APCContactsSelectionActivity$finishBroadcast$1 finishBroadcast = new BroadcastReceiver() { // from class: com.paytm.android.chat.activity.groups.APCContactsSelectionActivity$finishBroadcast$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "finish_contact_selection_activity")) {
                this.eszJ2B0a.finish();
            }
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Y2.MY3jR.values().length];
            try {
                iArr[Y2.MY3jR.ACTION_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y2.MY3jR.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y2.MY3jR.ACTION_COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[B7egvu.values().length];
            try {
                iArr2[B7egvu.ON_CREATE_GROUP_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[B7egvu.ON_CREATE_SPLIT_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[B7egvu.ON_EXTERNAL_FLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[B7egvu.ON_DEEPLINK_FLOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = APCContactsSelectionActivity.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            ImageView imageView = null;
            if (str == null || StringsKt.isBlank(str)) {
                ImageView imageView2 = APCContactsSelectionActivity.this.ivClear;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClear");
                } else {
                    imageView = imageView2;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(imageView);
            } else {
                ImageView imageView3 = APCContactsSelectionActivity.this.ivClear;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClear");
                } else {
                    imageView = imageView3;
                }
                com.paytm.android.chat.Bv3FS.nyeBEo(imageView);
            }
            APCContactsSelectionActivity.this.xINpNt2d().zqwV0(str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCContactsSelectionActivity.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = APCContactsSelectionActivity.this.xINpNt2d();
            EditText editText = APCContactsSelectionActivity.this.etSearch;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                editText = null;
            }
            vPCContactSelectionVMXINpNt2d.zqwV0(editText.getText().toString());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCContactsSelectionActivity.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APCContactsSelectionActivity aPCContactsSelectionActivity = APCContactsSelectionActivity.this;
            aPCContactsSelectionActivity.chatGroupMaxMembers = aPCContactsSelectionActivity.njNibPNp().oqgjooY();
            APCContactsSelectionActivity aPCContactsSelectionActivity2 = APCContactsSelectionActivity.this;
            aPCContactsSelectionActivity2.chatContactAccessPrivacyPolicyUrl = aPCContactsSelectionActivity2.njNibPNp().aB0u11();
            APCContactsSelectionActivity aPCContactsSelectionActivity3 = APCContactsSelectionActivity.this;
            aPCContactsSelectionActivity3.numberOfOtherMembersAllowed = aPCContactsSelectionActivity3.chatGroupMaxMembers - 1;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.groups.APCContactsSelectionActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent("finish_contact_selection_activity"));
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1, M2.MY3jR.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivityContactsSelectionBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.MY3jR invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.MY3jR.eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements p186g2.LNd998w {
        public W7Cnq5() {
        }

        @Override // p186g2.LNd998w
        public void eszJ2B0a(B2.AAnYcst group) {
            Editable text;
            Intrinsics.checkNotNullParameter(group, "group");
            EditText editText = APCContactsSelectionActivity.this.etSearch;
            String string = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                editText = null;
            }
            String string2 = editText.getText().toString();
            if (string2.length() > 0) {
                APCContactsSelectionActivity.this.z8FYmQ().rjljd6i("split-EA-screen", R2.W7Cnq5.SEARCH_RESULT_CLICK, string2, String.valueOf(string2.length()));
            }
            VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = APCContactsSelectionActivity.this.xINpNt2d();
            AmountInputLayout amountInputLayout = APCContactsSelectionActivity.this.amountInputLayout;
            Double dUTIfLNK0 = amountInputLayout != null ? amountInputLayout.uTIfLNK0() : null;
            TextInputEditText textInputEditText = APCContactsSelectionActivity.this.etGroupNameSplit;
            if (textInputEditText != null && (text = textInputEditText.getText()) != null) {
                string = text.toString();
            }
            vPCContactSelectionVMXINpNt2d.uGNMI(group, dUTIfLNK0, string);
        }
    }

    public static final void a3NdtE(APCContactsSelectionActivity aPCContactsSelectionActivity, View view) {
        aPCContactsSelectionActivity.xINpNt2d().o8XBpFs();
    }

    public static final boolean aYNvW(APCContactsSelectionActivity aPCContactsSelectionActivity, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public static final void awwDYus(APCContactsSelectionActivity aPCContactsSelectionActivity) {
        RecyclerView recyclerView = aPCContactsSelectionActivity.rvExistingGroups;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExistingGroups");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
    }

    public static final Unit cVesuPTl(APCContactsSelectionActivity aPCContactsSelectionActivity) {
        aPCContactsSelectionActivity.xINpNt2d().aJzbOa5L(true);
        return Unit.INSTANCE;
    }

    public static final void catQJwg(APCContactsSelectionActivity aPCContactsSelectionActivity, View view, boolean z10) {
        TextInputEditText textInputEditText;
        Editable text;
        if (z10) {
            return;
        }
        CharSequence charSequenceTrim = null;
        EditText editText = view instanceof EditText ? (EditText) view : null;
        if (editText != null && (text = editText.getText()) != null) {
            charSequenceTrim = StringsKt.trim(text);
        }
        if (charSequenceTrim == null || StringsKt.isBlank(charSequenceTrim) || (textInputEditText = aPCContactsSelectionActivity.etGroupName) == null) {
            return;
        }
        com.paytm.android.chat.Bv3FS.c1pvtY(textInputEditText, com.paytm.android.chat.NUIvmoc.chat_color_8A101010, com.paytm.android.chat.NUIvmoc.chat_header_text_color);
    }

    private final void clearSearch() {
        EditText editText = this.etSearch;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        if (editText.length() > 0) {
            EditText editText3 = this.etSearch;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText2 = editText3;
            }
            editText2.setText("");
        }
    }

    public static final void eYV4OT(Y2.JQAVH.SFMiYa sFMiYa, APCContactsSelectionActivity aPCContactsSelectionActivity) {
        if (sFMiYa.eLbhX59K()) {
            RecyclerView recyclerView = aPCContactsSelectionActivity.rvContacts;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
                recyclerView = null;
            }
            recyclerView.scrollToPosition(0);
        }
    }

    private final void fNlKEW8() {
        ConstraintLayout constraintLayout = this.clSearch;
        EditText editText = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSearch");
            constraintLayout = null;
        }
        constraintLayout.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, com.paytm.android.chat.AXWzg4r.chat_shape_friend_search));
        IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        EditText editText2 = this.etSearch;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText2 = null;
        }
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.chat.activity.groups.PGzD6265
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                APCContactsSelectionActivity.k1LND7E1(this.njNibPNp, view, z10);
            }
        });
        EditText editText3 = this.etSearch;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText3 = null;
        }
        this.searchJob = kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.rJCQt16(com.paytm.android.chat.Bv3FS.osx7Pl0E(editText3, 0L, 1, null)), new HicDZW(null)), androidx.lifecycle.IMpOqqn.eszJ2B0a(this));
        ImageView imageView = this.ivClear;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClear");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCContactsSelectionActivity.mEx3H(this.njNibPNp, view);
            }
        });
        EditText editText4 = this.etSearch;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        } else {
            editText = editText4;
        }
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.chat.activity.groups.SFMiYa
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return APCContactsSelectionActivity.lF33E(this.njNibPNp, view, motionEvent);
            }
        });
    }

    public static final Unit fl0uGCpi(APCContactsSelectionActivity aPCContactsSelectionActivity) {
        aPCContactsSelectionActivity.oXxpXY();
        return Unit.INSTANCE;
    }

    private final void h8vFiYqL() {
        LinearLayout linearLayout = null;
        if (this.mode == B7egvu.ON_CREATE_GROUP_CLICK) {
            TextView textView = this.tvSelectedHeader;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
                textView = null;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(textView);
        }
        TextView textView2 = this.tvRemoveAll;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemoveAll");
            textView2 = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(textView2);
        LinearLayout linearLayout2 = this.errorLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
        } else {
            linearLayout = linearLayout2;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout);
    }

    public static final Unit idA9qq(APCContactsSelectionActivity aPCContactsSelectionActivity) {
        aPCContactsSelectionActivity.xINpNt2d().aJzbOa5L(!p497q7.VX4rr.eLbhX59K(aPCContactsSelectionActivity));
        return Unit.INSTANCE;
    }

    private final void initClickListeners() {
        TextView textView = this.tvRemoveAll;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemoveAll");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCContactsSelectionActivity.a3NdtE(this.njNibPNp, view);
            }
        });
        Button button2 = this.btnContinueFloater;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnContinueFloater");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.IMpOqqn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCContactsSelectionActivity.ngYtJ1cC(this.njNibPNp, view);
            }
        });
    }

    public static final void k1LND7E1(APCContactsSelectionActivity aPCContactsSelectionActivity, View view, boolean z10) {
        if (z10) {
            aPCContactsSelectionActivity.z8FYmQ().rjljd6i("split-EA-screen", R2.W7Cnq5.SEARCH_ICON_CLICK, new String[0]);
        }
    }

    private final void k5jtefQd(String message, com.paytm.android.chat.utils.UjGBKKw variant) {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.eImdmIyv();
        }
        ConstraintLayout constraintLayout = this.constraint;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("constraint");
            constraintLayout = null;
        }
        Snackbar snackbarAXYSYCVY = com.paytm.android.chat.utils.I1KGSb0S.aXYSYCVY(constraintLayout, this, message, variant, false, -1, 16, null);
        this.snackbar = snackbarAXYSYCVY;
        if (snackbarAXYSYCVY != null) {
            snackbarAXYSYCVY.kOOHmYh();
        }
    }

    public static final CharSequence kizXFy(com.paytm.android.chat.contact.XbU7b it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String name = it2.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static /* synthetic */ void lCjgB6Qn(APCContactsSelectionActivity aPCContactsSelectionActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        aPCContactsSelectionActivity.jbJcSKo(z10);
    }

    public static final boolean lF33E(APCContactsSelectionActivity aPCContactsSelectionActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            aPCContactsSelectionActivity.cHqesYC(false);
        }
        return false;
    }

    public static final void loUCr(APCContactsSelectionActivity aPCContactsSelectionActivity, View view) {
        aPCContactsSelectionActivity.jbJcSKo(true);
    }

    public static final void mEx3H(APCContactsSelectionActivity aPCContactsSelectionActivity, View view) {
        aPCContactsSelectionActivity.clearSearch();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    public static final void ncaY0ovd(Y2.JQAVH jqavh, APCContactsSelectionActivity aPCContactsSelectionActivity) {
        String string;
        LinearLayout linearLayout;
        Y2.JQAVH.VI3TfJlk vI3TfJlk = (Y2.JQAVH.VI3TfJlk) jqavh;
        List listAXYSYCVY = vI3TfJlk.aXYSYCVY();
        Toolbar toolbar = null;
        if (listAXYSYCVY.isEmpty()) {
            aPCContactsSelectionActivity.h8vFiYqL();
        } else {
            aPCContactsSelectionActivity.rVUZ0kT();
            aPCContactsSelectionActivity.ymaVJO();
            TextView textView = aPCContactsSelectionActivity.tvSelectedHeader;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
                textView = null;
            }
            Resources resources = aPCContactsSelectionActivity.getResources();
            if (resources == null || (string = resources.getString(com.paytm.android.chat.LksRT6.chat_selected_member_header, Integer.valueOf(listAXYSYCVY.size()), Integer.valueOf(aPCContactsSelectionActivity.numberOfOtherMembersAllowed))) == null) {
                string = "";
            }
            textView.setText(string);
            List list = listAXYSYCVY;
            if ((list instanceof Collection) && list.isEmpty()) {
                linearLayout = aPCContactsSelectionActivity.errorLayout;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                    linearLayout = null;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout);
            } else {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        linearLayout = aPCContactsSelectionActivity.errorLayout;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                            linearLayout = null;
                        }
                        com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout);
                    } else if (!((com.paytm.android.chat.contact.XbU7b) it2.next()).isValidUser()) {
                    }
                }
            }
        }
        if (listAXYSYCVY.isEmpty()) {
            Toolbar toolbar2 = aPCContactsSelectionActivity.toolbar;
            if (toolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            } else {
                toolbar = toolbar2;
            }
            toolbar.setSubtitle(aPCContactsSelectionActivity.getString(com.paytm.android.chat.LksRT6.chat_with_a_group_of_friends));
        } else {
            String strJoinToString$default = CollectionsKt.joinToString$default(listAXYSYCVY, ", ", null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.activity.groups.NUIvmoc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return APCContactsSelectionActivity.kizXFy((com.paytm.android.chat.contact.XbU7b) obj);
                }
            }, 30, null);
            Toolbar toolbar3 = aPCContactsSelectionActivity.toolbar;
            if (toolbar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            } else {
                toolbar = toolbar3;
            }
            toolbar.setSubtitle(aPCContactsSelectionActivity.getString(com.paytm.android.chat.LksRT6.chat_with_variable_name, strJoinToString$default));
        }
        aPCContactsSelectionActivity.xINpNt2d().dQccS3(listAXYSYCVY.isEmpty(), vI3TfJlk.eszJ2B0a());
        aPCContactsSelectionActivity.invalidateOptionsMenu();
    }

    public static final void ngYtJ1cC(APCContactsSelectionActivity aPCContactsSelectionActivity, View view) {
        aPCContactsSelectionActivity.zECWbFJ();
    }

    public static /* synthetic */ void oTNo2(APCContactsSelectionActivity aPCContactsSelectionActivity, String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = com.paytm.android.chat.utils.UjGBKKw.INFO;
        }
        aPCContactsSelectionActivity.k5jtefQd(str, ujGBKKw);
    }

    public static final void qH1ZRC(APCContactsSelectionActivity aPCContactsSelectionActivity, View view) {
        p403n3.MY3jR.eszJ2B0a(view);
        aPCContactsSelectionActivity.onBackPressed();
    }

    private final void rVUZ0kT() {
        TextView textView = this.tvRemoveAll;
        RecyclerView recyclerView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemoveAll");
            textView = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(textView);
        TextView textView2 = this.tvSelectedHeader;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            textView2 = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(textView2);
        RecyclerView recyclerView2 = this.rvSelectedContacts;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
        } else {
            recyclerView = recyclerView2;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(recyclerView);
    }

    private final void rnrPz2FW() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.contactsSelectionAdapter = new p186g2.W7Cnq5(this, vo5p9AUA());
        this.selectedContactAdapter = new p186g2.Gyx10a(vo5p9AUA());
        p186g2.HicDZW hicDZW = new p186g2.HicDZW();
        this.existingGroupAdapter = hicDZW;
        hicDZW.q1ORKN(new W7Cnq5());
        RecyclerView recyclerView3 = this.rvContacts;
        p186g2.HicDZW hicDZW2 = null;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView3 = null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.rvContacts;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView4 = null;
        }
        RecyclerView.VVpVRy itemAnimator = recyclerView4.getItemAnimator();
        if (itemAnimator instanceof androidx.recyclerview.widget.LksRT6) {
            ((androidx.recyclerview.widget.LksRT6) itemAnimator).yiLiUsMh(false);
        }
        RecyclerView recyclerView5 = this.rvContacts;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView5 = null;
        }
        p186g2.W7Cnq5 w7Cnq5 = this.contactsSelectionAdapter;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
            w7Cnq5 = null;
        }
        recyclerView5.setAdapter(w7Cnq5);
        Resources resources = getResources();
        int dimension = resources != null ? (int) resources.getDimension(com.paytm.android.chat.O5Z56VT6.dimen_16dp) : 0;
        Resources resources2 = getResources();
        int dimension2 = resources2 != null ? (int) resources2.getDimension(com.paytm.android.chat.O5Z56VT6.dimen_8dp) : 0;
        RecyclerView recyclerView6 = this.rvSelectedContacts;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
            recyclerView = null;
        } else {
            recyclerView = recyclerView6;
        }
        recyclerView.setItemAnimator(oXeC8(50L, 0L, 80L, 50L));
        RecyclerView recyclerView7 = this.rvSelectedContacts;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
            recyclerView7 = null;
        }
        recyclerView7.addItemDecoration(new com.paytm.android.chat.utils.RkdvoZ(dimension, dimension2, 0, dimension2, 0, dimension));
        RecyclerView recyclerView8 = this.rvSelectedContacts;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
            recyclerView8 = null;
        }
        p186g2.Gyx10a gyx10a = this.selectedContactAdapter;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
            gyx10a = null;
        }
        recyclerView8.setAdapter(gyx10a);
        RecyclerView recyclerView9 = this.rvExistingGroups;
        if (recyclerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExistingGroups");
            recyclerView2 = null;
        } else {
            recyclerView2 = recyclerView9;
        }
        recyclerView2.setItemAnimator(oXeC8(50L, 0L, 80L, 50L));
        RecyclerView recyclerView10 = this.rvExistingGroups;
        if (recyclerView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExistingGroups");
            recyclerView10 = null;
        }
        recyclerView10.addItemDecoration(new com.paytm.android.chat.utils.RkdvoZ(dimension, dimension2, 0, dimension2, 0, dimension));
        RecyclerView recyclerView11 = this.rvExistingGroups;
        if (recyclerView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExistingGroups");
            recyclerView11 = null;
        }
        p186g2.HicDZW hicDZW3 = this.existingGroupAdapter;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("existingGroupAdapter");
        } else {
            hicDZW2 = hicDZW3;
        }
        recyclerView11.setAdapter(hicDZW2);
    }

    public static final void ut8kMkOs(APCContactsSelectionActivity aPCContactsSelectionActivity, View view) {
        aPCContactsSelectionActivity.oBgel();
    }

    private final boolean xdu68() {
        return xINpNt2d().lJEvO() != this.numberOfOtherMembersAllowed;
    }

    public final void bHQIPFRl() {
        RecyclerView recyclerView = this.rvContacts;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(recyclerView);
    }

    public final void bPMWP(boolean areFilteredGroups) {
        TextView textView = this.tvSelectedHeader;
        RecyclerView recyclerView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            textView = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(textView);
        TextView textView2 = this.tvSelectedHeader;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            textView2 = null;
        }
        textView2.setText(getString(areFilteredGroups ? com.paytm.android.chat.LksRT6.chat_search_results_from_groups : com.paytm.android.chat.LksRT6.chat_existing_groups));
        RecyclerView recyclerView2 = this.rvExistingGroups;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExistingGroups");
        } else {
            recyclerView = recyclerView2;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(recyclerView);
    }

    public final void cHqesYC(boolean show) {
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.setExpanded(show, true);
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    public void dUMDR3() {
        hbAvDA5();
        rnrPz2FW();
        ekiPo();
        fNlKEW8();
        initClickListeners();
        if (this.mode != B7egvu.ON_CREATE_GROUP_CLICK) {
            xINpNt2d().cS1hSU();
        }
        zQo6G();
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.color_F5F9FE), true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(final MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Boolean bool = (Boolean) AppUtilKt.wZvYQ(null, new Function0() { // from class: com.paytm.android.chat.activity.groups.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(APCContactsSelectionActivity.aYNvW(this.njNibPNp, ev));
            }
        }, 1, null);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        int x10 = (int) ev.getX();
        int y10 = (int) ev.getY();
        View currentFocus = getCurrentFocus();
        EditText editText = currentFocus instanceof EditText ? (EditText) currentFocus : null;
        if (editText != null && ev.getAction() == 1 && !AppUtilKt.c1pvtY(editText).contains(x10, y10)) {
            Object systemService = getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                View currentFocus2 = getWindow().getCurrentFocus();
                inputMethodManager.hideSoftInputFromWindow(currentFocus2 != null ? currentFocus2.getWindowToken() : null, 0);
            }
            View currentFocus3 = getWindow().getCurrentFocus();
            if (currentFocus3 != null) {
                currentFocus3.clearFocus();
            }
        }
        return zBooleanValue;
    }

    public final boolean dxmdhl6() {
        return this.mode == B7egvu.ON_EXTERNAL_FLOW;
    }

    public final void eKMa02P() {
        if (this.splitLaunchParam != null) {
            R2.N1vNRFSd n1vNRFSdZ8FYmQ = z8FYmQ();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.SPLIT_EA_SCREEN_LOAD;
            Db8eU7XV db8eU7XV = this.splitLaunchParam;
            if (db8eU7XV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                db8eU7XV = null;
            }
            n1vNRFSdZ8FYmQ.rjljd6i("split-EA-screen", w7Cnq5, db8eU7XV.getSource().getTitle());
        }
    }

    public final void ekiPo() {
        xINpNt2d().ahxwvx7();
        TextInputEditText textInputEditText = this.etGroupName;
        if (textInputEditText != null) {
            textInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.chat.activity.groups.U080F
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    APCContactsSelectionActivity.catQJwg(this.njNibPNp, view, z10);
                }
            });
        }
        TextInputEditText textInputEditText2 = this.etGroupName;
        if (textInputEditText2 != null) {
            textInputEditText2.addTextChangedListener(new GU39Hcg());
        }
    }

    @Override // g2.W7Cnq5.AAnYcst
    public void fIz14cTt(com.paytm.android.chat.contact.XbU7b contactItemModel) {
        Intrinsics.checkNotNullParameter(contactItemModel, "contactItemModel");
        boolean zIsSelected = contactItemModel.isSelected();
        boolean z10 = !zIsSelected;
        if (!xdu68() && !zIsSelected) {
            String string = getString(com.paytm.android.chat.LksRT6.chat_maximum_members_selected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            oTNo2(this, string, null, 2, null);
            return;
        }
        contactItemModel.setSelected(z10);
        VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = xINpNt2d();
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        Editable text = editText.getText();
        vPCContactSelectionVMXINpNt2d.eGN7m5(text != null ? text.toString() : null, contactItemModel);
    }

    @Override // g2.Gyx10a.MY3jR
    public void gOqrBax(com.paytm.android.chat.contact.XbU7b chatContactItemModel) {
        Intrinsics.checkNotNullParameter(chatContactItemModel, "chatContactItemModel");
        VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = xINpNt2d();
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        Editable text = editText.getText();
        vPCContactSelectionVMXINpNt2d.eeGvX4e(text != null ? text.toString() : null, chatContactItemModel);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.managers.syncing.MY3jR gmzPK() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void hbAvDA5() {
        AmountInputLayout amountInputLayout;
        CustomAmountTextInputEditText etAmount;
        CustomAmountTextInputEditText etAmount2;
        String strAXYSYCVY;
        this.constraint = (ConstraintLayout) findViewById(com.paytm.android.chat.JmXmcSi.constraint);
        Button button = (Button) findViewById(com.paytm.android.chat.JmXmcSi.btnContinueFloater);
        this.btnContinueFloater = button;
        TextView textView = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnContinueFloater");
            button = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(button);
        Toolbar toolbar = (Toolbar) findViewById(com.paytm.android.chat.JmXmcSi.toolbar);
        this.toolbar = toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCContactsSelectionActivity.qH1ZRC(this.njNibPNp, view);
            }
        });
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.gA0EO(true);
        }
        this.appBarLayout = (AppBarLayout) findViewById(com.paytm.android.chat.JmXmcSi.appBarLayout);
        this.collapsingToolbar = (CollapsingToolbarLayout) findViewById(com.paytm.android.chat.JmXmcSi.collapsingToolbar);
        int iJm5yZfKh = jm5yZfKh(this.mode);
        CollapsingToolbarLayout collapsingToolbarLayout = this.collapsingToolbar;
        if (collapsingToolbarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(collapsingToolbarLayout.getContext());
        CollapsingToolbarLayout collapsingToolbarLayout2 = this.collapsingToolbar;
        if (collapsingToolbarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout2 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(iJm5yZfKh, (ViewGroup) collapsingToolbarLayout2, false);
        CollapsingToolbarLayout collapsingToolbarLayout3 = this.collapsingToolbar;
        if (collapsingToolbarLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout3 = null;
        }
        collapsingToolbarLayout3.removeAllViews();
        CollapsingToolbarLayout collapsingToolbarLayout4 = this.collapsingToolbar;
        if (collapsingToolbarLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout4 = null;
        }
        collapsingToolbarLayout4.addView(viewInflate);
        int i10 = AAnYcst.aXYSYCVY[this.mode.ordinal()];
        if (i10 == 1) {
            this.ivGroupIcon = (ChatHeadView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.ivGroupIcon);
            this.etGroupName = (TextInputEditText) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.etGroupName);
            this.tvRemainingNameLimit = (TextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvRemainingNameLimit);
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.f4bPf(getString(com.paytm.android.chat.LksRT6.chat_create_new_group));
            }
            int iAXYSYCVY = com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(16.0f);
            Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this, com.paytm.android.chat.AXWzg4r.edit);
            if (drawableAXYSYCVY != null) {
                drawableAXYSYCVY.setTintList(null);
                drawableAXYSYCVY.setBounds(0, 0, iAXYSYCVY, iAXYSYCVY);
            } else {
                drawableAXYSYCVY = null;
            }
            TextInputEditText textInputEditText = this.etGroupName;
            if (textInputEditText != null) {
                textInputEditText.setCompoundDrawables(null, null, drawableAXYSYCVY, null);
            }
            TextInputEditText textInputEditText2 = this.etGroupName;
            if (textInputEditText2 != null) {
                textInputEditText2.addTextChangedListener(new LNd998w());
            }
        } else {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ActionBar supportActionBar3 = getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.f4bPf(getString(com.paytm.android.chat.LksRT6.chat_split_payment));
            }
            Toolbar toolbar2 = this.toolbar;
            if (toolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                toolbar2 = null;
            }
            toolbar2.setSubtitle(getString(com.paytm.android.chat.LksRT6.chat_with_a_group_of_friends));
            this.tvRupeeSymbol = (RoboTextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvRupeeSymbol);
            ((TextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvYouPaidTitle)).setText(getString(dxmdhl6() ? com.paytm.android.chat.LksRT6.chat_you_paid : com.paytm.android.chat.LksRT6.chat_total_amount));
            AmountInputLayout amountInputLayout2 = (AmountInputLayout) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.etAmountSplit);
            this.amountInputLayout = amountInputLayout2;
            if (amountInputLayout2 != null) {
                Db8eU7XV db8eU7XV = this.splitLaunchParam;
                if (db8eU7XV == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                    db8eU7XV = null;
                }
                if (db8eU7XV.getAmount() == 0.0d) {
                    strAXYSYCVY = null;
                } else {
                    Db8eU7XV db8eU7XV2 = this.splitLaunchParam;
                    if (db8eU7XV2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                        db8eU7XV2 = null;
                    }
                    strAXYSYCVY = com.paytm.android.chat.utils.ItX6BnZf.aXYSYCVY(db8eU7XV2.getAmount(), 0, null, 3, null);
                }
                amountInputLayout2.setAmount(strAXYSYCVY);
            }
            AmountInputLayout amountInputLayout3 = this.amountInputLayout;
            if (amountInputLayout3 != null && (etAmount2 = amountInputLayout3.getEtAmount()) != null) {
                etAmount2.setFocusable(wPmIc());
            }
            B7egvu b7egvu = this.mode;
            if (b7egvu == B7egvu.ON_CREATE_SPLIT_CLICK || b7egvu == B7egvu.ON_DEEPLINK_FLOW) {
                Db8eU7XV db8eU7XV3 = this.splitLaunchParam;
                if (db8eU7XV3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                    db8eU7XV3 = null;
                }
                if (db8eU7XV3.getAmount() == 0.0d && (amountInputLayout = this.amountInputLayout) != null && (etAmount = amountInputLayout.getEtAmount()) != null) {
                    etAmount.requestFocus();
                }
            }
            ImageView imageView = (ImageView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.ivGreenTick);
            this.ivGreenTick = imageView;
            if (imageView != null) {
                imageView.setVisibility(dxmdhl6() || (this.source instanceof DrXCNOo9.RFQ3AA8) ? 0 : 8);
            }
            TextInputEditText textInputEditText3 = (TextInputEditText) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.etGroupNameSplit);
            this.etGroupNameSplit = textInputEditText3;
            if (textInputEditText3 != null) {
                textInputEditText3.setFilters(new InputFilter[]{com.paytm.android.chat.utils.N1vNRFSd.zDWsfFRp(), new InputFilter.LengthFilter(25)});
            }
            TextInputEditText textInputEditText4 = this.etGroupNameSplit;
            if (textInputEditText4 != null) {
                Db8eU7XV db8eU7XV4 = this.splitLaunchParam;
                if (db8eU7XV4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                    db8eU7XV4 = null;
                }
                String splitDesc = db8eU7XV4.getSplitDesc();
                if (splitDesc == null) {
                    splitDesc = "";
                }
                textInputEditText4.setText(splitDesc);
            }
            TextInputEditText textInputEditText5 = this.etGroupNameSplit;
            if (textInputEditText5 != null) {
                textInputEditText5.addTextChangedListener(new XbU7b());
            }
            TextInputEditText textInputEditText6 = this.etGroupNameSplit;
            if (textInputEditText6 != null) {
                textInputEditText6.addTextChangedListener(new N1vNRFSd());
            }
            Db8eU7XV db8eU7XV5 = this.splitLaunchParam;
            if (db8eU7XV5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                db8eU7XV5 = null;
            }
            String splitDesc2 = db8eU7XV5.getSplitDesc();
            boolean z10 = splitDesc2 == null || StringsKt.isBlank(splitDesc2) || this.mode == B7egvu.ON_DEEPLINK_FLOW;
            TextInputEditText textInputEditText7 = this.etGroupNameSplit;
            if (textInputEditText7 != null) {
                textInputEditText7.setFocusable(z10);
            }
        }
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(appBarLayout.getContext());
        int i11 = com.paytm.android.chat.Jg4Z0Io9.chat_search_and_selected_contacts;
        AppBarLayout appBarLayout2 = this.appBarLayout;
        if (appBarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout2 = null;
        }
        View viewInflate2 = layoutInflaterFrom2.inflate(i11, (ViewGroup) appBarLayout2, false);
        AppBarLayout appBarLayout3 = this.appBarLayout;
        if (appBarLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout3 = null;
        }
        appBarLayout3.addView(viewInflate2);
        this.clSearch = (ConstraintLayout) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.clSearch);
        this.etSearch = (EditText) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.etSearch);
        this.ivClear = (ImageView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.ivClear);
        TextView textView2 = (TextView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.tvSelectedHeader);
        this.tvSelectedHeader = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            textView2 = null;
        }
        textView2.setVisibility(this.mode != B7egvu.ON_CREATE_GROUP_CLICK ? 0 : 8);
        this.rvSelectedContacts = (RecyclerView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.rvSelectedContacts);
        this.tvContactsHeader = (TextView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.tvContactsHeader);
        this.rvExistingGroups = (RecyclerView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.rvExistingGroups);
        this.tvRemoveAll = (TextView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.tvRemoveAll);
        LinearLayout linearLayout = (LinearLayout) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.errorLayout);
        this.errorLayout = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
            linearLayout = null;
        }
        linearLayout.setBackground(com.paytm.android.chat.utils.VVpVRy.eszJ2B0a(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.color_fff8e1), Float.valueOf(24.0f)));
        this.tvErrorMessage = (TextView) viewInflate2.findViewById(com.paytm.android.chat.JmXmcSi.tvErrorMessage);
        FrameLayout frameLayout = (FrameLayout) findViewById(com.paytm.android.chat.JmXmcSi.flContacts);
        frameLayout.removeAllViews();
        LayoutInflater.from(frameLayout.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_contacts_list, (ViewGroup) frameLayout, true);
        this.rvContacts = (RecyclerView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.rvContacts);
        this.layoutNoSearchResults = (ConstraintLayout) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.layoutNoSearchResults);
        Intrinsics.checkNotNull(frameLayout);
        yfybksym(frameLayout);
        TextView textView3 = (TextView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.tvNoResultsDesc);
        this.tvNoResultsDesc = textView3;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoResultsDesc");
        } else {
            textView = textView3;
        }
        textView.setText(getString(com.paytm.android.chat.LksRT6.chat_this_contact_does_not_exist_in_your_phonebook));
    }

    public final void jbJcSKo(boolean isFromEmbeddedView) {
        if (isFromEmbeddedView) {
            z8FYmQ().rjljd6i("split-EA-screen", R2.W7Cnq5.CONTACT_ACCESS_CLICK, new String[0]);
        }
        p126e3.RFQ3AA8.eLbhX59K(this, "split-EA-screen", new Function0() { // from class: com.paytm.android.chat.activity.groups.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCContactsSelectionActivity.fl0uGCpi(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.groups.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCContactsSelectionActivity.cVesuPTl(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.groups.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCContactsSelectionActivity.idA9qq(this.njNibPNp);
            }
        });
    }

    public final int jm5yZfKh(B7egvu mode) {
        int i10 = AAnYcst.aXYSYCVY[mode.ordinal()];
        if (i10 == 1) {
            return com.paytm.android.chat.Jg4Z0Io9.chat_header_group_creation;
        }
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            return com.paytm.android.chat.Jg4Z0Io9.chat_header_split_page;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final com.paytm.android.chat.GU39Hcg jpIDt() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: mOqPmzTu, reason: merged with bridge method [inline-methods] */
    public M2.MY3jR xDFeab8G() {
        return (M2.MY3jR) this.binding.getValue();
    }

    public final void nZA6mbkU(Y2.JQAVH.XbU7b state) {
        if (!state.eLbhX59K()) {
            ymaVJO();
            return;
        }
        TextView textView = null;
        p186g2.HicDZW hicDZW = null;
        if (state.aXYSYCVY().isEmpty()) {
            TextView textView2 = this.tvSelectedHeader;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            } else {
                textView = textView2;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(textView);
            ymaVJO();
            return;
        }
        bPMWP(state.eszJ2B0a());
        p186g2.HicDZW hicDZW2 = this.existingGroupAdapter;
        if (hicDZW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("existingGroupAdapter");
        } else {
            hicDZW = hicDZW2;
        }
        hicDZW.submitList(state.aXYSYCVY(), new Runnable() { // from class: com.paytm.android.chat.activity.groups.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                APCContactsSelectionActivity.awwDYus(this.njNibPNp);
            }
        });
    }

    public final void oBgel() {
        nimiGA().gA0EO(this, this.chatContactAccessPrivacyPolicyUrl);
    }

    public final androidx.recyclerview.widget.HicDZW oXeC8(long addDuration, long changeDuration, long moveDuration, long removeDuration) {
        androidx.recyclerview.widget.HicDZW hicDZW = new androidx.recyclerview.widget.HicDZW();
        hicDZW.bsO5Vo(addDuration);
        hicDZW.sMxPLer(changeDuration);
        hicDZW.eImdmIyv(moveDuration);
        hicDZW.mK94T(removeDuration);
        return hicDZW;
    }

    public final void oXxpXY() {
        xINpNt2d().aJzbOa5L(false);
        xINpNt2d().aaT6EaG();
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        if (StringsKt.isBlank(editText.getText().toString())) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new JQAVH(null), 3, null);
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.finishBroadcast);
        IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        p186g2.Gyx10a gyx10a = null;
        if (p497q7.VX4rr.eLbhX59K(this)) {
            xINpNt2d().aJzbOa5L(false);
            xINpNt2d().aaT6EaG();
        } else {
            xINpNt2d().aJzbOa5L(true);
            lCjgB6Qn(this, false, 1, null);
        }
        p186g2.Gyx10a gyx10a2 = this.selectedContactAdapter;
        if (gyx10a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
        } else {
            gyx10a = gyx10a2;
        }
        gyx10a.rjljd6i(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        p186g2.Gyx10a gyx10a = this.selectedContactAdapter;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
            gyx10a = null;
        }
        gyx10a.mTWLV();
    }

    public final void pWVfDNv(String cause) {
        Double dUTIfLNK0;
        String strAXYSYCVY;
        R2.N1vNRFSd n1vNRFSdZ8FYmQ = z8FYmQ();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EAS_CONTINUE_CLICK_FAILED;
        String title = this.source.getTitle();
        AmountInputLayout amountInputLayout = this.amountInputLayout;
        n1vNRFSdZ8FYmQ.rjljd6i("split-EA-screen", w7Cnq5, title, SDKConstants.FALSE, ((amountInputLayout == null || (dUTIfLNK0 = amountInputLayout.uTIfLNK0()) == null || (strAXYSYCVY = com.paytm.android.chat.utils.ItX6BnZf.aXYSYCVY(dUTIfLNK0.doubleValue(), 0, null, 2, null)) == null) ? "0" : Integer.valueOf(strAXYSYCVY.length())).toString(), cause);
    }

    public final Q5YIo qg4zObi() {
        B7egvu b7egvu = this.mode;
        if (b7egvu == B7egvu.ON_EXTERNAL_FLOW) {
            return Q5YIo.MONEY_TRANSFER_POST_SUCCESS;
        }
        if (b7egvu == B7egvu.ON_DEEPLINK_FLOW) {
            return Q5YIo.CHAT_HOME;
        }
        DrXCNOo9 drXCNOo9 = this.source;
        if (drXCNOo9 instanceof DrXCNOo9.MY3jR) {
            return Q5YIo.CHAT_HOME;
        }
        return drXCNOo9 instanceof DrXCNOo9.RFQ3AA8 ? Q5YIo.PAYMENT_CARD : Q5YIo.NEW_CHAT;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    /* JADX INFO: renamed from: rezJjFJo, reason: merged with bridge method [inline-methods] */
    public VPCContactSelectionVM xINpNt2d() {
        return (VPCContactSelectionVM) this.viewModel.getValue();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().jdF33N(this);
        tGEOvI2();
        Intent intent = getIntent();
        Db8eU7XV db8eU7XV = null;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("LAUNCH_PARAM") : null;
        Db8eU7XV db8eU7XV2 = serializableExtra instanceof Db8eU7XV ? (Db8eU7XV) serializableExtra : null;
        if (db8eU7XV2 == null) {
            throw new IllegalArgumentException("No Matching SPLIT_PARAM Found");
        }
        this.splitLaunchParam = db8eU7XV2;
        this.mode = db8eU7XV2.getMode();
        Db8eU7XV db8eU7XV3 = this.splitLaunchParam;
        if (db8eU7XV3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
            db8eU7XV3 = null;
        }
        this.source = db8eU7XV3.getSource();
        VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = xINpNt2d();
        Db8eU7XV db8eU7XV4 = this.splitLaunchParam;
        if (db8eU7XV4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
        } else {
            db8eU7XV = db8eU7XV4;
        }
        vPCContactSelectionVMXINpNt2d.mnnFu(db8eU7XV);
        eKMa02P();
    }

    public final void sxFvHXY(final Y2.JQAVH.SFMiYa state) {
        if (state.aXYSYCVY().isEmpty()) {
            bHQIPFRl();
            return;
        }
        y2LsG(state.eszJ2B0a());
        p186g2.W7Cnq5 w7Cnq5 = this.contactsSelectionAdapter;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
            w7Cnq5 = null;
        }
        w7Cnq5.submitList(state.aXYSYCVY(), new Runnable() { // from class: com.paytm.android.chat.activity.groups.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                APCContactsSelectionActivity.eYV4OT(state, this);
            }
        });
    }

    public final void tGEOvI2() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.aXYSYCVY(), null, new Lx1jI(null), 2, null);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.contact.GU39Hcg vo5p9AUA() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }

    public final boolean wPmIc() {
        B7egvu b7egvu = this.mode;
        if ((b7egvu == B7egvu.ON_CREATE_SPLIT_CLICK || b7egvu == B7egvu.ON_DEEPLINK_FLOW) && !(this.source instanceof DrXCNOo9.RFQ3AA8)) {
            return true;
        }
        if (b7egvu != B7egvu.ON_EXTERNAL_FLOW && b7egvu == B7egvu.ON_DEEPLINK_FLOW) {
            Db8eU7XV db8eU7XV = this.splitLaunchParam;
            if (db8eU7XV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("splitLaunchParam");
                db8eU7XV = null;
            }
            if (db8eU7XV.getAmount() == 0.0d) {
                return true;
            }
        }
        return false;
    }

    public final void y2LsG(boolean areFilteredContacts) {
        TextView textView = this.tvContactsHeader;
        RecyclerView recyclerView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContactsHeader");
            textView = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(textView);
        TextView textView2 = this.tvContactsHeader;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContactsHeader");
            textView2 = null;
        }
        textView2.setText(areFilteredContacts ? getString(com.paytm.android.chat.LksRT6.chat_search_results_from_contacts) : getString(com.paytm.android.chat.LksRT6.chat_create_new_group));
        RecyclerView recyclerView2 = this.rvContacts;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
        } else {
            recyclerView = recyclerView2;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(recyclerView);
    }

    public final void yfybksym(FrameLayout flContacts) {
        this.contactAccess = (ConstraintLayout) flContacts.findViewById(com.paytm.android.chat.JmXmcSi.clContactAccess);
        AppCompatTextView appCompatTextView = (AppCompatTextView) flContacts.findViewById(com.paytm.android.chat.JmXmcSi.cta_allow);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) flContacts.findViewById(com.paytm.android.chat.JmXmcSi.tv_privacy);
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCContactsSelectionActivity.loUCr(this.njNibPNp, view);
            }
        });
        appCompatTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCContactsSelectionActivity.ut8kMkOs(this.njNibPNp, view);
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: yhZm6, reason: merged with bridge method [inline-methods] */
    public void utI2b6(final Y2.JQAVH state) {
        boolean z10;
        boolean zIsFocusable;
        Editable text;
        Editable text2;
        boolean z11;
        Editable text3;
        Double dUTIfLNK0;
        String strAXYSYCVY;
        Intrinsics.checkNotNullParameter(state, "state");
        ConstraintLayout constraintLayout = null;
        p186g2.Gyx10a gyx10a = null;
        TextView textView = null;
        Button button = null;
        Button button2 = null;
        ConstraintLayout constraintLayout2 = null;
        ConstraintLayout constraintLayout3 = null;
        ConstraintLayout constraintLayout4 = null;
        TextView textView2 = null;
        if (state instanceof Y2.JQAVH.VI3TfJlk) {
            clearSearch();
            p186g2.Gyx10a gyx10a2 = this.selectedContactAdapter;
            if (gyx10a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
            } else {
                gyx10a = gyx10a2;
            }
            gyx10a.submitList(((Y2.JQAVH.VI3TfJlk) state).aXYSYCVY(), new Runnable() { // from class: com.paytm.android.chat.activity.groups.LksRT6
                @Override // java.lang.Runnable
                public final void run() {
                    APCContactsSelectionActivity.ncaY0ovd(state, this);
                }
            });
            return;
        }
        if (state instanceof Y2.JQAVH.SFMiYa) {
            sxFvHXY((Y2.JQAVH.SFMiYa) state);
            return;
        }
        if (state instanceof Y2.JQAVH.C0239JQAVH) {
            pWVfDNv("Unselected members");
            if (((Y2.JQAVH.C0239JQAVH) state).eszJ2B0a()) {
                String string = getString(com.paytm.android.chat.LksRT6.chat_error_msg_select_member_existing_group);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                k5jtefQd(string, com.paytm.android.chat.utils.UjGBKKw.ERROR);
                return;
            } else {
                String string2 = getString(com.paytm.android.chat.LksRT6.chat_error_msg_select_member);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                k5jtefQd(string2, com.paytm.android.chat.utils.UjGBKKw.ERROR);
                return;
            }
        }
        if (state instanceof Y2.JQAVH.N1vNRFSd) {
            LinearLayout linearLayout = this.errorLayout;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                linearLayout = null;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout);
            if (this.mode == B7egvu.ON_CREATE_GROUP_CLICK) {
                String string3 = getString(com.paytm.android.chat.LksRT6.chat_msg_create_group_in_progress);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                oTNo2(this, string3, null, 2, null);
                xINpNt2d().rGuJugJ(((Y2.JQAVH.N1vNRFSd) state).eszJ2B0a(), this.groupNameUrl);
                return;
            }
            utI2b6(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
            R2.N1vNRFSd n1vNRFSdZ8FYmQ = z8FYmQ();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EAS_CONTINUE_CLICK;
            String title = this.source.getTitle();
            AmountInputLayout amountInputLayout = this.amountInputLayout;
            n1vNRFSdZ8FYmQ.rjljd6i("split-EA-screen", w7Cnq5, title, SDKConstants.FALSE, ((amountInputLayout == null || (dUTIfLNK0 = amountInputLayout.uTIfLNK0()) == null || (strAXYSYCVY = com.paytm.android.chat.utils.ItX6BnZf.aXYSYCVY(dUTIfLNK0.doubleValue(), 0, null, 2, null)) == null) ? "0" : Integer.valueOf(strAXYSYCVY.length())).toString());
            APCSplitPaymentActivity.Companion mY3jR = APCSplitPaymentActivity.INSTANCE;
            ImageView imageView = this.ivGreenTick;
            if (imageView != null) {
                z11 = imageView.getVisibility() == 0;
            } else {
                z11 = false;
            }
            TextInputEditText textInputEditText = this.etGroupNameSplit;
            zIsFocusable = textInputEditText != null ? textInputEditText.isFocusable() : false;
            TextInputEditText textInputEditText2 = this.etGroupNameSplit;
            String string4 = (textInputEditText2 == null || (text3 = textInputEditText2.getText()) == null) ? null : text3.toString();
            Toolbar toolbar = this.toolbar;
            if (toolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                toolbar = null;
            }
            CharSequence subtitle = toolbar.getHeaderSubtitle();
            String string5 = subtitle != null ? subtitle.toString() : null;
            AmountInputLayout amountInputLayout2 = this.amountInputLayout;
            mY3jR.eLbhX59K(this, z11, zIsFocusable, string4, string5, amountInputLayout2 != null ? amountInputLayout2.uYRSwDm() : null, qg4zObi(), this.source.getTitle());
            return;
        }
        if (state instanceof Y2.JQAVH.HicDZW) {
            APCSplitPaymentActivity.Companion mY3jR2 = APCSplitPaymentActivity.INSTANCE;
            ImageView imageView2 = this.ivGreenTick;
            z10 = imageView2 != null && imageView2.getVisibility() == 0;
            TextInputEditText textInputEditText3 = this.etGroupNameSplit;
            zIsFocusable = textInputEditText3 != null ? textInputEditText3.isFocusable() : false;
            Y2.JQAVH.HicDZW hicDZW = (Y2.JQAVH.HicDZW) state;
            String strELbhX59K = hicDZW.eszJ2B0a().eLbhX59K();
            String strZDWsfFRp = hicDZW.eszJ2B0a().zDWsfFRp();
            TextInputEditText textInputEditText4 = this.etGroupNameSplit;
            String string6 = (textInputEditText4 == null || (text2 = textInputEditText4.getText()) == null) ? null : text2.toString();
            AmountInputLayout amountInputLayout3 = this.amountInputLayout;
            mY3jR2.aXYSYCVY(this, z10, zIsFocusable, strELbhX59K, strZDWsfFRp, string6, amountInputLayout3 != null ? amountInputLayout3.uYRSwDm() : null, qg4zObi(), this.source.getTitle());
            return;
        }
        if (state instanceof Y2.JQAVH.LNd998w) {
            LinearLayout linearLayout2 = this.errorLayout;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                linearLayout2 = null;
            }
            com.paytm.android.chat.Bv3FS.nyeBEo(linearLayout2);
            TextView textView3 = this.tvErrorMessage;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvErrorMessage");
            } else {
                textView = textView3;
            }
            Y2.JQAVH.LNd998w lNd998w = (Y2.JQAVH.LNd998w) state;
            textView.setText(lNd998w.aXYSYCVY());
            pWVfDNv(lNd998w.eszJ2B0a());
            return;
        }
        if (state instanceof Y2.JQAVH.XbU7b) {
            nZA6mbkU((Y2.JQAVH.XbU7b) state);
            return;
        }
        if (state instanceof Y2.JQAVH.RFQ3AA8) {
            ChatSearchActivity.INSTANCE.eszJ2B0a(this);
            com.paytm.android.chat.GU39Hcg.egsKh(jpIDt(), this, ((Y2.JQAVH.RFQ3AA8) state).eszJ2B0a().myMyVU(), null, false, new MPCChatSourceTracker("chatContactSelectionScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null), "interface", false, 76, null);
            finish();
            return;
        }
        if (state instanceof Y2.JQAVH.AAnYcst) {
            pWVfDNv("internet issue");
            String strEszJ2B0a = ((Y2.JQAVH.AAnYcst) state).eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = getString(com.paytm.android.chat.LksRT6.chat_message_something_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
            }
            k5jtefQd(strEszJ2B0a, com.paytm.android.chat.utils.UjGBKKw.ERROR);
            return;
        }
        if (Intrinsics.areEqual(state, Y2.JQAVH.MY3jR.eszJ2B0a)) {
            pWVfDNv(QrScanSessionLogger.ACTION_OTHERS);
            cHqesYC(true);
            RoboTextView roboTextView = this.tvRupeeSymbol;
            if (roboTextView != null) {
                roboTextView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.chat_fd5154));
            }
            AmountInputLayout amountInputLayout4 = this.amountInputLayout;
            if (amountInputLayout4 != null) {
                amountInputLayout4.setError(com.paytm.android.chat.NUIvmoc.chat_fd5154);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(state, Y2.JQAVH.W7Cnq5.eszJ2B0a)) {
            pWVfDNv(QrScanSessionLogger.ACTION_OTHERS);
            cHqesYC(true);
            String string7 = getString(com.paytm.android.chat.LksRT6.chat_message_enter_valid_amount);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            com.paytm.android.chat.Bv3FS.jdF33N(this, string7);
            RoboTextView roboTextView2 = this.tvRupeeSymbol;
            if (roboTextView2 != null) {
                roboTextView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.chat_fd5154));
            }
            AmountInputLayout amountInputLayout5 = this.amountInputLayout;
            if (amountInputLayout5 != null) {
                amountInputLayout5.setError(com.paytm.android.chat.NUIvmoc.chat_fd5154);
                return;
            }
            return;
        }
        if (state instanceof Y2.JQAVH.U080F) {
            Y2.JQAVH.U080F u080f = (Y2.JQAVH.U080F) state;
            this.groupNameUrl = u080f.eszJ2B0a();
            ChatHeadView chatHeadView = this.ivGroupIcon;
            if (chatHeadView != null) {
                chatHeadView.setUI(u080f.eszJ2B0a(), "");
                return;
            }
            return;
        }
        if (state instanceof Y2.JQAVH.VVpVRy) {
            int i10 = AAnYcst.eszJ2B0a[((Y2.JQAVH.VVpVRy) state).eszJ2B0a().ordinal()];
            if (i10 == 1) {
                Button button3 = this.btnContinueFloater;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnContinueFloater");
                } else {
                    button2 = button3;
                }
                com.paytm.android.chat.Bv3FS.nyeBEo(button2);
                qfNLGfG();
                return;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                qfNLGfG();
                return;
            } else {
                pLwVUFgf();
                Button button4 = this.btnContinueFloater;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnContinueFloater");
                } else {
                    button = button4;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(button);
                return;
            }
        }
        if (state instanceof Y2.JQAVH.Bv3FS) {
            nimiGA().showSessionTimeOutAlert(this, null, null, new NetworkCustomError(), false, false);
            return;
        }
        if (state instanceof Y2.JQAVH.GU39Hcg) {
            Y2.JQAVH.GU39Hcg gU39Hcg = (Y2.JQAVH.GU39Hcg) state;
            if (!gU39Hcg.eszJ2B0a()) {
                ConstraintLayout constraintLayout5 = this.constraint;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("constraint");
                    constraintLayout5 = null;
                }
                String string8 = getString(com.paytm.android.chat.LksRT6.chat_limit_exceeded_note_error);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                com.paytm.android.chat.utils.I1KGSb0S.zDWsfFRp(this, constraintLayout5, string8, false, 0, 12, null).kOOHmYh();
                return;
            }
            AmountInputLayout amountInputLayout6 = this.amountInputLayout;
            String string9 = gU39Hcg.aXYSYCVY() ? getString(com.paytm.android.chat.LksRT6.chat_limit_exceeded_amount_or_note_error) : getString(com.paytm.android.chat.LksRT6.chat_limit_exceeded_amount_error);
            Intrinsics.checkNotNull(string9);
            if (amountInputLayout6 != null) {
                AppUtilKt.dhljW(amountInputLayout6);
                amountInputLayout6.setError(com.paytm.android.chat.NUIvmoc.chat_fd5154);
            }
            ConstraintLayout constraintLayout6 = this.constraint;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("constraint");
            } else {
                constraintLayout2 = constraintLayout6;
            }
            com.paytm.android.chat.utils.I1KGSb0S.zDWsfFRp(this, constraintLayout2, string9, false, 0, 12, null).kOOHmYh();
            return;
        }
        if (state instanceof Y2.JQAVH.NUIvmoc) {
            ConstraintLayout constraintLayout7 = this.contactAccess;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactAccess");
                constraintLayout7 = null;
            }
            if (constraintLayout7.getVisibility() == 0) {
                return;
            }
            Y2.JQAVH.NUIvmoc nUIvmoc = (Y2.JQAVH.NUIvmoc) state;
            if (!nUIvmoc.aXYSYCVY()) {
                ConstraintLayout constraintLayout8 = this.layoutNoSearchResults;
                if (constraintLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutNoSearchResults");
                } else {
                    constraintLayout4 = constraintLayout8;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(constraintLayout4);
                return;
            }
            if (nUIvmoc.eszJ2B0a() == com.paytm.android.chat.LksRT6.chat_search_results) {
                TextView textView4 = this.tvNoResultsDesc;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNoResultsDesc");
                    textView4 = null;
                }
                textView4.setText(getString(com.paytm.android.chat.LksRT6.chat_this_contact_or_group_does_not_exist));
            } else {
                TextView textView5 = this.tvNoResultsDesc;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNoResultsDesc");
                    textView5 = null;
                }
                textView5.setText(getString(com.paytm.android.chat.LksRT6.chat_this_contact_does_not_exist_in_your_phonebook));
            }
            TextView textView6 = this.tvContactsHeader;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContactsHeader");
                textView6 = null;
            }
            textView6.setText(getString(nUIvmoc.eszJ2B0a()));
            ConstraintLayout constraintLayout9 = this.layoutNoSearchResults;
            if (constraintLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoSearchResults");
            } else {
                constraintLayout3 = constraintLayout9;
            }
            com.paytm.android.chat.Bv3FS.nyeBEo(constraintLayout3);
            return;
        }
        if (state instanceof Y2.JQAVH.Lx1jI) {
            if (Intrinsics.areEqual(njNibPNp().k1RnCK1W().getEnabled(), Boolean.TRUE)) {
                Y2.JQAVH.Lx1jI lx1jI = (Y2.JQAVH.Lx1jI) state;
                jpIDt().d3penA(this, lx1jI.eszJ2B0a().eLbhX59K(), new p217h2.ZQB7k(lx1jI.aXYSYCVY(), lx1jI.eLbhX59K()), new MPCChatSourceTracker("Split creation flow", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null));
                return;
            }
            APCSplitPaymentActivity.Companion mY3jR3 = APCSplitPaymentActivity.INSTANCE;
            ImageView imageView3 = this.ivGreenTick;
            z10 = imageView3 != null && imageView3.getVisibility() == 0;
            TextInputEditText textInputEditText5 = this.etGroupNameSplit;
            zIsFocusable = textInputEditText5 != null ? textInputEditText5.isFocusable() : false;
            Y2.JQAVH.Lx1jI lx1jI2 = (Y2.JQAVH.Lx1jI) state;
            String strELbhX59K2 = lx1jI2.eszJ2B0a().eLbhX59K();
            String strZDWsfFRp2 = lx1jI2.eszJ2B0a().zDWsfFRp();
            TextInputEditText textInputEditText6 = this.etGroupNameSplit;
            String string10 = (textInputEditText6 == null || (text = textInputEditText6.getText()) == null) ? null : text.toString();
            AmountInputLayout amountInputLayout7 = this.amountInputLayout;
            mY3jR3.aXYSYCVY(this, z10, zIsFocusable, strELbhX59K2, strZDWsfFRp2, string10, amountInputLayout7 != null ? amountInputLayout7.uYRSwDm() : null, qg4zObi(), this.source.getTitle());
            return;
        }
        if (state instanceof Y2.JQAVH.Gyx10a) {
            if (!((Y2.JQAVH.Gyx10a) state).eszJ2B0a()) {
                ConstraintLayout constraintLayout10 = this.contactAccess;
                if (constraintLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactAccess");
                } else {
                    constraintLayout = constraintLayout10;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(constraintLayout);
                return;
            }
            ConstraintLayout constraintLayout11 = this.layoutNoSearchResults;
            if (constraintLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoSearchResults");
                constraintLayout11 = null;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(constraintLayout11);
            ConstraintLayout constraintLayout12 = this.contactAccess;
            if (constraintLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactAccess");
                constraintLayout12 = null;
            }
            com.paytm.android.chat.Bv3FS.nyeBEo(constraintLayout12);
            TextView textView7 = this.tvContactsHeader;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContactsHeader");
            } else {
                textView2 = textView7;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(textView2);
        }
    }

    public final void ymaVJO() {
        RecyclerView recyclerView = this.rvExistingGroups;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExistingGroups");
            recyclerView = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(recyclerView);
    }

    public final R2.N1vNRFSd z8FYmQ() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void zECWbFJ() {
        String string;
        Editable text;
        Editable text2;
        Button button = this.btnContinueFloater;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnContinueFloater");
            button = null;
        }
        p403n3.MY3jR.eszJ2B0a(button);
        VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = xINpNt2d();
        B7egvu b7egvu = this.mode;
        if (b7egvu == B7egvu.ON_CREATE_SPLIT_CLICK || b7egvu == B7egvu.ON_EXTERNAL_FLOW || b7egvu == B7egvu.ON_DEEPLINK_FLOW) {
            TextInputEditText textInputEditText = this.etGroupNameSplit;
            string = (textInputEditText == null || (text = textInputEditText.getText()) == null) ? null : text.toString();
        } else {
            TextInputEditText textInputEditText2 = this.etGroupName;
            string = String.valueOf((textInputEditText2 == null || (text2 = textInputEditText2.getText()) == null) ? null : StringsKt.trim(text2));
        }
        AmountInputLayout amountInputLayout = this.amountInputLayout;
        vPCContactSelectionVMXINpNt2d.vtWRdB6(string, amountInputLayout != null ? amountInputLayout.uTIfLNK0() : null, this.mode);
    }

    public final void zQo6G() {
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.finishBroadcast, new IntentFilter("finish_contact_selection_activity"));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Context context;
            if (charSequence != null && charSequence.length() != 0) {
                TextInputEditText textInputEditText = APCContactsSelectionActivity.this.etGroupNameSplit;
                if (textInputEditText != null) {
                    textInputEditText.setHint("");
                    return;
                }
                return;
            }
            TextInputEditText textInputEditText2 = APCContactsSelectionActivity.this.etGroupNameSplit;
            if (textInputEditText2 != null) {
                TextInputEditText textInputEditText3 = APCContactsSelectionActivity.this.etGroupNameSplit;
                textInputEditText2.setHint((textInputEditText3 == null || (context = textInputEditText3.getContext()) == null) ? null : context.getString(com.paytm.android.chat.LksRT6.chat_split_payment_hint));
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements TextWatcher {
        public GU39Hcg() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null || StringsKt.isBlank(editable)) {
                TextInputEditText textInputEditText = APCContactsSelectionActivity.this.etGroupName;
                if (textInputEditText != null) {
                    com.paytm.android.chat.Bv3FS.c1pvtY(textInputEditText, com.paytm.android.chat.NUIvmoc.chat_color_8A101010, com.paytm.android.chat.NUIvmoc.chat_header_text_color);
                }
                TextView textView = APCContactsSelectionActivity.this.tvRemainingNameLimit;
                if (textView != null) {
                    com.paytm.android.chat.Bv3FS.qLLw0g(textView);
                    return;
                }
                return;
            }
            TextView textView2 = APCContactsSelectionActivity.this.tvRemainingNameLimit;
            if (textView2 != null) {
                com.paytm.android.chat.Bv3FS.nyeBEo(textView2);
            }
            TextView textView3 = APCContactsSelectionActivity.this.tvRemainingNameLimit;
            if (textView3 != null) {
                textView3.setText(String.valueOf(25 - editable.length()));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputEditText textInputEditText = APCContactsSelectionActivity.this.etGroupName;
            if (textInputEditText != null) {
                com.paytm.android.chat.Bv3FS.n84TFkA9(textInputEditText, 0, 1, null);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputEditText textInputEditText = APCContactsSelectionActivity.this.etGroupNameSplit;
            if (textInputEditText != null) {
                com.paytm.android.chat.Bv3FS.n84TFkA9(textInputEditText, 0, 1, null);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
