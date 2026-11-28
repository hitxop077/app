package com.paytm.android.ebd.view;

import Oa.zP.COsHXoE;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.HTDmd;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.android.ebd.data.EBDConfirmBottomSheetData;
import com.paytm.android.ebd.ui.EBDTextInputEditText;
import com.paytm.android.ebd.ui.EBDTextInputLayout;
import com.paytm.android.ebd.viewmodel.EBDAnalyticsViewModel;
import com.paytm.android.ebd.viewmodel.EBDViewModel;
import com.paytm.android.pd.databinding.EbdLayoutBinding;
import com.paytm.android.pd.databinding.LayoutEbdCopiedTextBinding;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.util.Date;
import java.util.Objects;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import org.json.JSONTokener;
import p012a8.QSF.unxpZGuGQEiNMG;
import p184g0.JD.AKXHYEfN;
import p553s3.BankIfscDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Â\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004Ã\u0002Ä\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0006J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u0006J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0006J/\u00106\u001a\u00020\f2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u00104\u001a\u00020\u00182\b\u00105\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u0010\u0006J\u0019\u0010;\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010\u0006J\u000f\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b>\u0010\u0006J\u000f\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010\u0006J\u0017\u0010@\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0018H\u0002¢\u0006\u0004\b@\u0010#J\u000f\u0010A\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010\u0006J\u000f\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bE\u0010\u0006J\u000f\u0010F\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u0006J\u0019\u0010G\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bG\u0010\u0013J\u000f\u0010H\u001a\u00020\fH\u0002¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\fH\u0002¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010J\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010K\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u0010\u0006J\u0019\u0010N\u001a\u00020\f2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u000209H\u0002¢\u0006\u0004\bQ\u0010<J\u0017\u0010R\u001a\u00020\f2\u0006\u0010P\u001a\u000209H\u0002¢\u0006\u0004\bR\u0010<J\u0017\u0010S\u001a\u00020\f2\u0006\u0010P\u001a\u000209H\u0002¢\u0006\u0004\bS\u0010<J\u0013\u0010U\u001a\u00020\f*\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\f2\u0006\u0010P\u001a\u000209H\u0002¢\u0006\u0004\bW\u0010<J\u0019\u0010Y\u001a\u00020\f2\b\u0010X\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010^\u001a\u00020\f2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0018H\u0002¢\u0006\u0004\b^\u0010_J-\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020[0a2\b\b\u0002\u0010`\u001a\u00020\u00182\u0006\u0010]\u001a\u00020\u0018H\u0002¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u00020\f2\b\u0010e\u001a\u0004\u0018\u00010dH\u0002¢\u0006\u0004\bf\u0010gJ=\u0010m\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u0001022\u0006\u0010i\u001a\u0002022\b\u0010j\u001a\u0004\u0018\u0001022\b\u0010k\u001a\u0004\u0018\u0001022\u0006\u0010l\u001a\u000202H\u0002¢\u0006\u0004\bm\u0010nJ\u0019\u0010o\u001a\u00020\f2\b\u0010e\u001a\u0004\u0018\u00010dH\u0002¢\u0006\u0004\bo\u0010gJ\u0017\u0010q\u001a\u00020\f2\u0006\u0010p\u001a\u000202H\u0002¢\u0006\u0004\bq\u0010ZJ#\u0010t\u001a\u00020\f2\b\b\u0002\u0010r\u001a\u00020\u00182\b\b\u0002\u0010s\u001a\u00020\u0018H\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010x\u001a\u00020\f2\u0006\u0010w\u001a\u00020vH\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020\f2\u0006\u0010z\u001a\u00020vH\u0002¢\u0006\u0004\b{\u0010yJ#\u0010~\u001a\u00020\f2\b\b\u0002\u0010|\u001a\u00020\u00182\b\b\u0002\u0010}\u001a\u00020\u0018H\u0002¢\u0006\u0004\b~\u0010uJ\u000f\u0010\u007f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u007f\u0010\u0006J\u0011\u0010\u0080\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0080\u0001\u0010\u0006J\u001c\u0010\u0082\u0001\u001a\u00020\f2\t\u0010\u0081\u0001\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0005\b\u0082\u0001\u0010ZJ\u0011\u0010\u0083\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\b\u0083\u0001\u0010\u0006J\u001e\u0010\u0086\u0001\u001a\u00020\f2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J7\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J'\u0010\u008f\u0001\u001a\u00020\f2\u0007\u0010:\u001a\u00030\u008c\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0006J\u001c\u0010\u0094\u0001\u001a\u00020\f2\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\f¢\u0006\u0005\b\u0096\u0001\u0010\u0006J\u0018\u0010\u0098\u0001\u001a\u00020\f2\u0007\u0010\u0097\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0098\u0001\u0010#J\u000f\u0010\u0099\u0001\u001a\u00020\f¢\u0006\u0005\b\u0099\u0001\u0010\u0006J/\u0010\u009d\u0001\u001a\u00020\f2\u0007\u0010\u009a\u0001\u001a\u00020\u00072\u0007\u0010\u009b\u0001\u001a\u00020\u00072\t\u0010e\u001a\u0005\u0018\u00010\u009c\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001a\u0010 \u0001\u001a\u00020\f2\u0007\u0010\u009f\u0001\u001a\u000202H\u0016¢\u0006\u0005\b \u0001\u0010ZJ\u001a\u0010¢\u0001\u001a\u00020\f2\u0007\u0010¡\u0001\u001a\u000202H\u0016¢\u0006\u0005\b¢\u0001\u0010ZJ\u0011\u0010£\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b£\u0001\u0010\u0006J\u000f\u0010¤\u0001\u001a\u00020\f¢\u0006\u0005\b¤\u0001\u0010\u0006J\u000f\u0010¥\u0001\u001a\u00020\f¢\u0006\u0005\b¥\u0001\u0010\u0006J\u000f\u0010¦\u0001\u001a\u00020\f¢\u0006\u0005\b¦\u0001\u0010\u0006J\u000f\u0010§\u0001\u001a\u00020\f¢\u0006\u0005\b§\u0001\u0010\u0006J\u000f\u0010¨\u0001\u001a\u00020\f¢\u0006\u0005\b¨\u0001\u0010\u0006J\u000f\u0010©\u0001\u001a\u00020\f¢\u0006\u0005\b©\u0001\u0010\u0006J\u000f\u0010ª\u0001\u001a\u00020\f¢\u0006\u0005\bª\u0001\u0010\u0006R*\u0010²\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R\u0019\u0010µ\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010·\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u0019\u0010¹\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010´\u0001R\u001b\u0010¼\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010´\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001a\u0010Å\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010»\u0001R\u0019\u0010É\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010´\u0001R\u001c\u0010Í\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ð\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Ð\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ú\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010»\u0001R\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0018\u0010á\u0001\u001a\u00030Þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u0018\u0010ã\u0001\u001a\u00030Þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010à\u0001R'\u0010ç\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bä\u0001\u0010´\u0001\u001a\u0005\bå\u0001\u0010\u001a\"\u0005\bæ\u0001\u0010#R\u0018\u0010ë\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0018\u0010í\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010ê\u0001R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\"\u0010ö\u0001\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R#\u0010û\u0001\u001a\u0005\u0018\u00010÷\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bø\u0001\u0010ó\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R\"\u0010þ\u0001\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bü\u0001\u0010ó\u0001\u001a\u0006\bý\u0001\u0010õ\u0001R#\u0010\u0083\u0002\u001a\u0005\u0018\u00010ÿ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010ó\u0001\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R#\u0010\u0086\u0002\u001a\u0005\u0018\u00010ÿ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010ó\u0001\u001a\u0006\b\u0085\u0002\u0010\u0082\u0002R#\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u0087\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0002\u0010ó\u0001\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R\"\u0010\u008e\u0002\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008c\u0002\u0010ó\u0001\u001a\u0006\b\u008d\u0002\u0010õ\u0001R\"\u0010\u0091\u0002\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0002\u0010ó\u0001\u001a\u0006\b\u0090\u0002\u0010õ\u0001R#\u0010\u0096\u0002\u001a\u0005\u0018\u00010\u0092\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0002\u0010ó\u0001\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R#\u0010\u009b\u0002\u001a\u0005\u0018\u00010\u0097\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010ó\u0001\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R\u001c\u0010\u009f\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010 \u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010Ð\u0001R0\u0010\u00ad\u0002\u001a\t\u0012\u0004\u0012\u00020\u00180¦\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b§\u0002\u0010¨\u0002\u001a\u0006\b©\u0002\u0010ª\u0002\"\u0006\b«\u0002\u0010¬\u0002R'\u0010±\u0002\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b®\u0002\u0010´\u0001\u001a\u0005\b¯\u0002\u0010\u001a\"\u0005\b°\u0002\u0010#R'\u0010³\u0002\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b²\u0002\u0010´\u0001\u001a\u0005\b³\u0002\u0010\u001a\"\u0005\b´\u0002\u0010#R)\u0010·\u0002\u001a\u0012\u0012\r\u0012\u000b µ\u0002*\u0004\u0018\u00010\u00180\u00180¦\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010¨\u0002R!\u0010¼\u0002\u001a\u00030¸\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0002\u0010ó\u0001\u001a\u0006\bº\u0002\u0010»\u0002R!\u0010Á\u0002\u001a\u00030½\u00028TX\u0094\u0084\u0002¢\u0006\u0010\n\u0006\b¾\u0002\u0010ó\u0001\u001a\u0006\b¿\u0002\u0010À\u0002¨\u0006Å\u0002"}, d2 = {"Lcom/paytm/android/ebd/view/Ctz0A;", "Lcom/paytm/android/ebd/view/XbU7b;", "Lq3/LNd998w;", "Lq3/MY3jR;", "Lcom/paytm/android/pd/tomobilenew/fragments/LNd998w$AAnYcst;", "<init>", "()V", "", "spaceAfterNumOfChar", "maxAllowedChars", "dNJwzjp3", "(II)I", "", "b4SuACK", "gVPJ4", "lKnpM7O", "Lcom/paytm/android/ebd/ui/EBDTextInputLayout;", "inputEditText", "c6hwpH", "(Lcom/paytm/android/ebd/ui/EBDTextInputLayout;)V", "Lcom/paytm/android/ebd/view/Ctz0A$AAnYcst;", "state", "fEcEORqe", "(Lcom/paytm/android/ebd/view/Ctz0A$AAnYcst;)V", "", "ydGOtm8", "()Z", "initViewModel", "initViews", "bJbjytx9", "eHSR2Y6h", "frcMSIWS", "uzOFe9", "isKeyboardOpen", "emls58", "(Z)V", "qD9SsQx", "uQYm2Wum", "pkC1aPfm", "Lorg/json/JSONObject;", "f5ULtAb", "()Lorg/json/JSONObject;", "i73tA", "hb3ZhO", "iONTfh", "aWpVMptR", "aDOYv", "m8HD8Uh", "dmQvF", "hjl7J", "", "text", "isVisible", "fieldChanged", "aRmHkhV", "(Ljava/lang/String;ZLjava/lang/String;)V", "rTaR0", "Lcom/google/android/material/textfield/TextInputLayout;", SFConstants.VIEW, "ybuvckV", "(Lcom/google/android/material/textfield/TextInputLayout;)V", "mfomz4e", "ysuR0", "b4iD7lts", "izL1tQ93", "kJtkA", "yNamUCt", "f90vzB", "iexOGLAG", "n2ENTW", "lWM5n", "ngrMjD", "uwVTjyq", "uVuh9VFA", "waq9tYt", "eQJA4mG", "Lcom/paytm/android/ebd/utils/MY3jR;", AddMoneyConstants.THIRD_PARTY_ERROR, "wsyZI", "(Lcom/paytm/android/ebd/utils/MY3jR;)V", "textInputLayout", "pl75G", "t5MTdd", "tIhTLZm1", "Landroid/widget/EditText;", "beUusN9Z", "(Landroid/widget/EditText;)V", "uIJsixdt", "startedFrom", "vxfwH", "(Ljava/lang/String;)V", "Lq3/RFQ3AA8;", "field", "shouldCheckForFocus", "bU6Itg", "(Lq3/RFQ3AA8;Z)V", "showUiErrors", "Lkotlin/Pair;", "v0f69u99", "(ZZ)Lkotlin/Pair;", "Lq3/AAnYcst;", "data", "odvXYK9", "(Lq3/AAnYcst;)V", "name", "accountNumber", "ifsc", Constants.EVENTS_BANK_NAME, p524r4.HicDZW.KEY_ACC_REF_ID, "mEK9Xv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ddYrw", "customMessage", "o1ATe", "show", "showIfscBtn", "aZBFIJk", "(ZZ)V", "Ls3/MY3jR;", "accountProviderFromArgs", "mCGnzV2j", "(Ls3/MY3jR;)V", "provider", "oc8Tbfa", "isAutoDetected", "isFromTextBox", "izYke", "fHcjTPEy", "mr1fTNK", "message", "lZ5kd", "inject", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "chatChannel", "fhuc3", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "gkH7cc5", "finishActivity", "hRM5qm3", "o4gzeD", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "bankPayload", "gbFHS2", "ifscCode", "z3luKc", "onDestroy", "cSdI7", "fmcFfo9", "yxMZMDE", "zMO5wV", "uyFebS", "oOerG9Fl", "pZi0n", "LH3/MY3jR;", "zYD7SXW6", "LH3/MY3jR;", "cAStK", "()LH3/MY3jR;", "setConfigStore", "(LH3/MY3jR;)V", "configStore", "xINpNt2d", "Z", "userNameFetchedInClipboardFlow", "fdmP9GD", "isReturnedFromIfscFlag", "vskcqLTQ", "isUserNameFetched", "pz7TsV", "Ljava/lang/String;", "fieldChangedFlag", "dNE3s", "isEdited", "i2VlO", "Lcom/paytm/android/ebd/view/Ctz0A$AAnYcst;", "currentFormState", "", "zigsCJW", "J", "changeBtnlastClickTimestamp", "ca3iT", "hfPageDeepLink", "bBHqyf", "isIfscH5PageEnabled", "Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel;", "xnFvJEz", "Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel;", "analyticsViewModel", "Lkotlinx/coroutines/IDClkQ0;", "cOkM2", "Lkotlinx/coroutines/IDClkQ0;", "proceedBtntJob", "sRtu3PUY", "showConfirmBottonSheetJob", "ytgMq", "scrollJob", "lw3QOa", "I", "scrollLastState", "qLTwSRg", "_phoneNumber", "kEFka3", "Ls3/MY3jR;", "_accountProvider", "Landroid/text/InputFilter$LengthFilter;", "nhkrxQ", "Landroid/text/InputFilter$LengthFilter;", "accountNoLengthFilter", "gzG2nSGx", "accountHolderNameLengthFilter", "aunfN", "tfU2Um2C", "setEnableClipboardFunctionality", "enableClipboardFunctionality", "Landroid/text/InputFilter;", "lxTJQA", "Landroid/text/InputFilter;", "accountNumberInputFilter", "c7YX1WU9", "ifscInputFilter", "Lcom/paytm/android/pd/databinding/EbdLayoutBinding;", "unpHX", "Lcom/paytm/android/pd/databinding/EbdLayoutBinding;", "binding", "jac3rpKK", "Lkotlin/Lazy;", "veWbWp", "()Lcom/paytm/android/ebd/ui/EBDTextInputLayout;", "ptilBankName", "Landroid/widget/ImageView;", "egwiL", "lgDOB", "()Landroid/widget/ImageView;", "ivBackBtn", "hPPIn", "eQ6LSz5a", "ilIfsc", "Landroidx/appcompat/widget/AppCompatTextView;", "tEbMphw", "aNX6Tlo", "()Landroidx/appcompat/widget/AppCompatTextView;", "tvFindIfscBtn", "vzUOf", "qYChtxHu", "tvIfscHelperText", "Landroidx/appcompat/widget/AppCompatImageView;", "tsE7SX", "eHqOrL0f", "()Landroidx/appcompat/widget/AppCompatImageView;", "ivBankLogo", "rNBr2J6", "t9z87atr", "ilbankAccountNumber", "gWHlGdCk", "xpah1X", "ilAccountHolderName", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "mmRtg", "pjQhqb", "()Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "nsvParent", "Landroid/widget/Space;", "iAc5tE", "zYX19F2d", "()Landroid/widget/Space;", "spaceInScrollView", "Lcom/paytm/android/ebd/view/AXWzg4r;", "jjhZYMmG", "Lcom/paytm/android/ebd/view/AXWzg4r;", "confirmBSFragment", "Lcom/paytm/android/ebd/view/PGzD6265;", "xDFeab8G", "Lcom/paytm/android/ebd/view/PGzD6265;", "copyPasteBottomSheet", "kTQyJgB", "showCopyPasteBottomSheetJob", "Landroidx/lifecycle/AfGFIA;", "qfNLGfG", "Landroidx/lifecycle/AfGFIA;", "ofGNXQ6U", "()Landroidx/lifecycle/AfGFIA;", "setAllowKeyboardOpen", "(Landroidx/lifecycle/AfGFIA;)V", "allowKeyboardOpen", "iKLSkMU1", "getDenyCopyTextClick", "hza9qIC", "denyCopyTextClick", "pl7gz", "isRequestFromClipboardFlow", "ciOei64V", "kotlin.jvm.PlatformType", "dUMDR3", "isNameVerificationLoading", "Lu3/XbU7b;", "utI2b6", "rqdlQdup", "()Lu3/XbU7b;", "ebdChatsAdapter", "Lcom/paytm/android/ebd/viewmodel/EBDViewModel;", "qIFPdAS", "rDW7xvU", "()Lcom/paytm/android/ebd/viewmodel/EBDViewModel;", "viewModel", "rIHX3", "MY3jR", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Ctz0A extends com.paytm.android.ebd.view.XbU7b implements p493q3.LNd998w, p493q3.MY3jR, com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst {
    public static final int rVVCuD = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean enableClipboardFunctionality;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean isIfscH5PageEnabled;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public IDClkQ0 proceedBtntJob;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String hfPageDeepLink;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isEdited;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isReturnedFromIfscFlag;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AAnYcst currentFormState;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public boolean denyCopyTextClick;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public AXWzg4r confirmBSFragment;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public p553s3.MY3jR _accountProvider;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public IDClkQ0 showCopyPasteBottomSheetJob;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public int scrollLastState;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isRequestFromClipboardFlow;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String fieldChangedFlag;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String _phoneNumber;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public IDClkQ0 showConfirmBottonSheetJob;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public EbdLayoutBinding binding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isUserNameFetched;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public PGzD6265 copyPasteBottomSheet;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean userNameFetchedInClipboardFlow;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public EBDAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public IDClkQ0 scrollJob;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public H3.MY3jR configStore;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public long changeBtnlastClickTimestamp;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final InputFilter.LengthFilter accountNoLengthFilter = new InputFilter.LengthFilter(dNJwzjp3(4, 30) + 30);

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final InputFilter.LengthFilter accountHolderNameLengthFilter = new InputFilter.LengthFilter(50);

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final InputFilter accountNumberInputFilter = new InputFilter() { // from class: com.paytm.android.ebd.view.CPitRVD
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            return Ctz0A.xpUQKT(charSequence, i10, i11, spanned, i12, i13);
        }
    };

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final InputFilter ifscInputFilter = new InputFilter() { // from class: com.paytm.android.ebd.view.FjjWA4N
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            return Ctz0A.zDOLcbc(charSequence, i10, i11, spanned, i12, i13);
        }
    };

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy ptilBankName = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.GMtmhHQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.mbWjAV(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy ivBackBtn = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.ZKBAd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.te3k8(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Lazy ilIfsc = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.EY5bX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.ilErYR(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final Lazy tvFindIfscBtn = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.ief2ij4(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy tvIfscHelperText = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.AfGFIA
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.dsbDt(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Lazy ivBankLogo = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.RNKsLmd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.wt5kWWR(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy ilbankAccountNumber = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.I1KGSb0S
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.xDJjduz(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final Lazy ilAccountHolderName = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.UjGBKKw
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.zYSqZs0r(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final Lazy nsvParent = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.BcXKTU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.uwfLmJn(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final Lazy spaceInScrollView = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.AjKBk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.vod7XQu(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA allowKeyboardOpen = new androidx.lifecycle.AfGFIA(Boolean.TRUE);

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA isNameVerificationLoading = new androidx.lifecycle.AfGFIA(Boolean.FALSE);

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public final Lazy ebdChatsAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.Wg91SLQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.vxViW(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public final Lazy viewModel = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(EBDViewModel.class), new Gyx10a(this), new NUIvmoc(null, this), new Function0() { // from class: com.paytm.android.ebd.view.ZIAa4n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Ctz0A.rBh3F(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        INITIAL_STATE,
        BANK_REQUIRE_IFSC,
        BANK_DOES_NOT_REQUIRE_IFSC,
        RECEIVER_NAME_FETCHED_NON_EDITABLE,
        RECEIVER_NAME_FETCHED_EDITABLE,
        RECEIVER_NAME_NOT_FETCHED,
        LOADING,
        STOP_LOADING,
        SHOW_CONFIRM_BOTTOM_SHEET,
        HIDE_CONFIRM_BOTTOM_SHEET,
        COPY_PASTE_ALL_DATA_INIT,
        COPY_PASTE_ALL_DATA,
        COPY_PASTE_ACC_NO,
        COPY_PASTE_IFSC,
        MESSAGE_CLEARED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ AppBarLayout.LayoutParams $layoutParams;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(AppBarLayout.LayoutParams layoutParams, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$layoutParams = layoutParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(AppBarLayout.LayoutParams layoutParams, Ctz0A ctz0A, boolean z10, boolean z11) {
            CollapsingToolbarLayout collapsingToolbarLayout;
            if (z10 || z11) {
                if (layoutParams != null) {
                    layoutParams.dUI84(3);
                }
            } else if (layoutParams != null) {
                layoutParams.dUI84(0);
            }
            ctz0A.scrollLastState = layoutParams != null ? layoutParams.eLbhX59K() : 0;
            EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
            if (ebdLayoutBinding != null && (collapsingToolbarLayout = ebdLayoutBinding.collapsingToolbar) != null) {
                collapsingToolbarLayout.setLayoutParams(layoutParams);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = Ctz0A.this.new GU39Hcg(this.$layoutParams, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uEszJ2B0a;
            CoordinatorLayout coordinatorLayout;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            EbdLayoutBinding ebdLayoutBinding = Ctz0A.this.binding;
            if (ebdLayoutBinding == null || (coordinatorLayout = ebdLayoutBinding.nsvParent) == null || (cWlPQz9uEszJ2B0a = com.paytm.android.ebd.utils.HicDZW.rjljd6i(coordinatorLayout)) == null) {
                cWlPQz9uEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(Boxing.boxBoolean(false));
            }
            kotlinx.coroutines.flow.ItX6BnZf areRecentAvailable = Ctz0A.this.rDW7xvU().getAreRecentAvailable();
            kotlinx.coroutines.flow.UvR31Td uvR31TdELbhX59K = kotlinx.coroutines.flow.UvR31Td.eszJ2B0a.eLbhX59K();
            final AppBarLayout.LayoutParams layoutParams = this.$layoutParams;
            final Ctz0A ctz0A = Ctz0A.this;
            com.paytm.android.ebd.utils.HicDZW.yxejkub(cWlPQz9uEszJ2B0a, areRecentAvailable, qLaNltKD, uvR31TdELbhX59K, new Function2() { // from class: com.paytm.android.ebd.view.MCUSO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Ctz0A.GU39Hcg.invokeSuspend$lambda$0(layoutParams, ctz0A, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ p553s3.MY3jR $provider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(p553s3.MY3jR mY3jR, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$provider = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Ctz0A.this.new HicDZW(this.$provider, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!Ctz0A.this.isAdded()) {
                return Unit.INSTANCE;
            }
            com.paytm.android.ebd.utils.HicDZW.eTQUrp(Ctz0A.this);
            if (Intrinsics.areEqual(Ctz0A.this.rDW7xvU().getIsValidIfscAndAccountFlow().getValue(), Boxing.boxBoolean(true))) {
                Ctz0A.this.fieldChangedFlag = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fDw2PHn();
            }
            if (this.$provider.isSearchByIfscCase()) {
                Ctz0A.this.oc8Tbfa(this.$provider);
            } else {
                Ctz0A.this.mCGnzV2j(this.$provider);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return Ctz0A.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strRJZoEBN = Ctz0A.this.rDW7xvU().rJZoEBN();
            if (strRJZoEBN == null || strRJZoEBN.length() == 0) {
                EBDAnalyticsViewModel eBDAnalyticsViewModel = Ctz0A.this.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    String strROicYIrx = Ctz0A.this.rDW7xvU().rOicYIrx();
                    eBDAnalyticsViewModel.fxjjp3L(!(strROicYIrx == null || strROicYIrx.length() == 0));
                }
            } else {
                EBDAnalyticsViewModel eBDAnalyticsViewModel2 = Ctz0A.this.analyticsViewModel;
                if (eBDAnalyticsViewModel2 != null) {
                    eBDAnalyticsViewModel2.dQccS3(Ctz0A.this.rDW7xvU().rJZoEBN());
                }
            }
            Ctz0A.this.rTaR0();
            Ctz0A.this.fieldChangedFlag = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fDw2PHn();
            String strN84TFkA9 = Ctz0A.this.cAStK().n84TFkA9();
            Context context = Ctz0A.this.getContext();
            if (context == null || !Ctz0A.this.cAStK().aNB31q()) {
                O3.RFQ3AA8.MY3jR.zDWsfFRp(Ctz0A.this.fNlKEW8(), Ctz0A.this, 3000, false, true, "enter_bank_details", null, null, false, null, false, true, true, false, null, 8672, null);
                return Unit.INSTANCE;
            }
            Ctz0A.this.fNlKEW8().checkDeepLinking(context, strN84TFkA9);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditText editText;
            EditText editText2;
            Ctz0A.this.rDW7xvU().ahGz5t();
            Ctz0A.oLd0jsRV(Ctz0A.this, null, false, "ac", 3, null);
            if (Intrinsics.areEqual(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(editable), Ctz0A.this.rDW7xvU().getSpaceFormattedAccountNumber()) || com.paytm.android.ebd.utils.HicDZW.ceTXybVl(editable).length() > Ctz0A.this.dNJwzjp3(4, 30) + 30) {
                return;
            }
            String strYiLiUsMh = com.paytm.android.ebd.utils.HicDZW.yiLiUsMh(String.valueOf(editable));
            Ctz0A.this.rDW7xvU().tsmgBj0M(strYiLiUsMh);
            EBDViewModel eBDViewModelRDW7xvU = Ctz0A.this.rDW7xvU();
            p493q3.RFQ3AA8 rfq3aa8 = p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER;
            Boolean bool = Boolean.FALSE;
            EBDViewModel.pVONR3(eBDViewModelRDW7xvU, rfq3aa8, null, strYiLiUsMh, new Pair(bool, null), new Pair(bool, null), null, 34, null);
            EBDTextInputLayout eBDTextInputLayoutT9z87atr = Ctz0A.this.t9z87atr();
            if (eBDTextInputLayoutT9z87atr != null && (editText2 = eBDTextInputLayoutT9z87atr.getEditText()) != null) {
                editText2.setTextKeepState(strYiLiUsMh);
            }
            int iSMxPLer = com.paytm.android.ebd.utils.HicDZW.sMxPLer(Ctz0A.this.rDW7xvU().getTotalCharBeforeCursorEnter(), 0, strYiLiUsMh);
            EBDTextInputLayout eBDTextInputLayoutT9z87atr2 = Ctz0A.this.t9z87atr();
            if (eBDTextInputLayoutT9z87atr2 == null || (editText = eBDTextInputLayoutT9z87atr2.getEditText()) == null) {
                return;
            }
            editText.setSelection(iSMxPLer);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Ctz0A.this.rDW7xvU().aVvcBYIN(i12 < i11);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            EBDAnalyticsViewModel eBDAnalyticsViewModel;
            Ctz0A ctz0A = Ctz0A.this;
            com.paytm.android.ebd.utils.BcXKTU bcXKTU = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a;
            ctz0A.fieldChangedFlag = bcXKTU.yeAakhkZ();
            if (i12 == 1 && (eBDAnalyticsViewModel = Ctz0A.this.analyticsViewModel) != null) {
                eBDAnalyticsViewModel.m8rcW6(bcXKTU.vBYu1());
            }
            EBDViewModel eBDViewModelRDW7xvU = Ctz0A.this.rDW7xvU();
            Ctz0A ctz0A2 = Ctz0A.this;
            String strCeTXybVl = com.paytm.android.ebd.utils.HicDZW.ceTXybVl(charSequence);
            if (!Intrinsics.areEqual(strCeTXybVl, eBDViewModelRDW7xvU.getSpaceFormattedAccountNumber())) {
                eBDViewModelRDW7xvU.getIsValidIfscAndAccountFlow().setValue(Boolean.FALSE);
                eBDViewModelRDW7xvU.yTRok27e(com.paytm.android.ebd.utils.HicDZW.oZ7qYn(i10, i12, strCeTXybVl));
            }
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            ctz0A2.rDW7xvU().getShowCopyPasteBanner().setValue(Boolean.FALSE);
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
            return Ctz0A.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EBDAnalyticsViewModel eBDAnalyticsViewModel;
            String strXtDvlagA;
            EBDViewModel.RFQ3AA8 rfq3aa8;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Ctz0A.this.rTaR0();
            if (Intrinsics.areEqual(Ctz0A.this.rDW7xvU().getShowLoader().getValue(), Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            if (Ctz0A.this.currentFormState == null) {
                return Unit.INSTANCE;
            }
            String strYgu2r = Ctz0A.this.rDW7xvU().ygu2r();
            if (Ctz0A.this.rDW7xvU().eeGvX4e().length() >= 6 && strYgu2r != null && ((Intrinsics.areEqual(Ctz0A.this.rDW7xvU().getIsDefaultIfscFlow().getValue(), Boxing.boxBoolean(true)) || (Ctz0A.this.rDW7xvU().getIsIFSCVerified() && Ctz0A.this.rDW7xvU().getIsValidIfsc())) && strYgu2r.length() == 11 && (rfq3aa8 = (EBDViewModel.RFQ3AA8) Ctz0A.this.rDW7xvU().getReceiverNameLiveData().getValue()) != null && !rfq3aa8.oZ7qYn())) {
                Ctz0A.this.o1ATe("onProceedClicked -> fetching receiver name");
                EBDAnalyticsViewModel eBDAnalyticsViewModel2 = Ctz0A.this.analyticsViewModel;
                if (eBDAnalyticsViewModel2 != null) {
                    eBDAnalyticsViewModel2.aaT6EaG(null);
                }
                Ctz0A.this.vxfwH(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.i8UtiT());
                return Unit.INSTANCE;
            }
            EBDViewModel.RFQ3AA8 rfq3aa9 = (EBDViewModel.RFQ3AA8) Ctz0A.this.rDW7xvU().getReceiverNameLiveData().getValue();
            if (rfq3aa9 != null && !rfq3aa9.oZ7qYn()) {
                if (Ctz0A.this.rDW7xvU().eeGvX4e().length() < 6) {
                    strXtDvlagA = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.g6RGH0();
                } else {
                    String strRJZoEBN = Ctz0A.this.rDW7xvU().rJZoEBN();
                    if (strRJZoEBN == null || strRJZoEBN.length() == 0) {
                        strXtDvlagA = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.xtDvlagA();
                    } else {
                        strXtDvlagA = (strYgu2r == null || strYgu2r.length() < 11 || Intrinsics.areEqual(Ctz0A.this.rDW7xvU().getIsDefaultIfscFlow().getValue(), Boxing.boxBoolean(false)) || !Ctz0A.this.rDW7xvU().getIsIFSCVerified() || !Ctz0A.this.rDW7xvU().getIsValidIfsc()) ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.tLvuDX9() : null;
                    }
                }
                EBDAnalyticsViewModel eBDAnalyticsViewModel3 = Ctz0A.this.analyticsViewModel;
                if (eBDAnalyticsViewModel3 != null) {
                    eBDAnalyticsViewModel3.aaT6EaG(strXtDvlagA);
                }
            }
            EBDViewModel.RFQ3AA8 rfq3aa10 = (EBDViewModel.RFQ3AA8) Ctz0A.this.rDW7xvU().getReceiverNameLiveData().getValue();
            if (rfq3aa10 != null && rfq3aa10.oZ7qYn() && (eBDAnalyticsViewModel = Ctz0A.this.analyticsViewModel) != null) {
                String strRJZoEBN2 = Ctz0A.this.rDW7xvU().rJZoEBN();
                String strYwA25jds = Ctz0A.this.rDW7xvU().ywA25jds();
                eBDAnalyticsViewModel.mO2eijT(strRJZoEBN2, (strYwA25jds == null || strYwA25jds.length() == 0) ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.vZ7b2() : null);
            }
            Pair pairV0f69u99 = Ctz0A.this.v0f69u99(true, false);
            if (((Boolean) pairV0f69u99.getFirst()).booleanValue()) {
                Ctz0A.this.fEcEORqe(AAnYcst.SHOW_CONFIRM_BOTTOM_SHEET);
                return Unit.INSTANCE;
            }
            Ctz0A.this.o1ATe("form data not valid - error in field -> " + ((p493q3.RFQ3AA8) pairV0f69u99.getSecond()).name());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isAutoDetected;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PGzD6265.AAnYcst {
            public final /* synthetic */ Ctz0A eszJ2B0a;

            public MY3jR(Ctz0A ctz0A) {
                this.eszJ2B0a = ctz0A;
            }

            @Override // com.paytm.android.ebd.view.PGzD6265.AAnYcst
            public void aXYSYCVY(boolean z10) {
                this.eszJ2B0a.pZi0n();
                String str = (String) this.eszJ2B0a.rDW7xvU().getCopiedTextBs().getValue();
                if (str != null) {
                    Ctz0A ctz0A = this.eszJ2B0a;
                    androidx.lifecycle.AfGFIA copiedTextFormatted = ctz0A.rDW7xvU().getCopiedTextFormatted();
                    PGzD6265 pGzD6265 = ctz0A.copyPasteBottomSheet;
                    copiedTextFormatted.setValue(pGzD6265 != null ? pGzD6265.kizXFy(str) : null);
                }
                this.eszJ2B0a.fEcEORqe(AAnYcst.INITIAL_STATE);
                this.eszJ2B0a.rDW7xvU().vOPeUOp((String) this.eszJ2B0a.rDW7xvU().getAccNoCopyPaste().getValue());
                EBDAnalyticsViewModel eBDAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    eBDAnalyticsViewModel.m8rcW6(z10 ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.ksKCnVS() : com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.hdY4U1I());
                }
                this.eszJ2B0a.rDW7xvU().getShowBankNameAndOptions().setValue(Boolean.FALSE);
            }

            @Override // com.paytm.android.ebd.view.PGzD6265.AAnYcst
            public void eLbhX59K(boolean z10) {
                String strZDWsfFRp;
                this.eszJ2B0a.pZi0n();
                this.eszJ2B0a.ciOei64V(true);
                String str = (String) this.eszJ2B0a.rDW7xvU().getCopiedTextBs().getValue();
                String strSubstring = null;
                if (str != null) {
                    Ctz0A ctz0A = this.eszJ2B0a;
                    androidx.lifecycle.AfGFIA copiedTextFormatted = ctz0A.rDW7xvU().getCopiedTextFormatted();
                    PGzD6265 pGzD6265 = ctz0A.copyPasteBottomSheet;
                    copiedTextFormatted.setValue(pGzD6265 != null ? pGzD6265.kizXFy(str) : null);
                }
                this.eszJ2B0a.fEcEORqe(AAnYcst.COPY_PASTE_ALL_DATA_INIT);
                this.eszJ2B0a.rDW7xvU().vOPeUOp((String) this.eszJ2B0a.rDW7xvU().getAccNoCopyPaste().getValue());
                EBDAnalyticsViewModel eBDAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    eBDAnalyticsViewModel.m8rcW6(z10 ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.ksKCnVS() : com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.hdY4U1I());
                }
                this.eszJ2B0a.rDW7xvU().gQqCm((String) this.eszJ2B0a.rDW7xvU().getIfscCopyPaste().getValue());
                this.eszJ2B0a.rDW7xvU().dalcauvV((String) this.eszJ2B0a.rDW7xvU().getIfscCopyPaste().getValue());
                EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.eszJ2B0a.analyticsViewModel;
                if (eBDAnalyticsViewModel2 != null) {
                    eBDAnalyticsViewModel2.gUh8W(z10 ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.ksKCnVS() : com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.hdY4U1I());
                }
                EBDViewModel eBDViewModelRDW7xvU = this.eszJ2B0a.rDW7xvU();
                String str2 = (String) this.eszJ2B0a.rDW7xvU().getIfscCopyPaste().getValue();
                if (str2 != null) {
                    strSubstring = str2.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                eBDViewModelRDW7xvU.mHsPVeZ1(strSubstring);
                EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) this.eszJ2B0a.rDW7xvU().getIfscLiveData().getValue();
                if (rfq3aa8 != null && (strZDWsfFRp = rfq3aa8.zDWsfFRp()) != null) {
                    this.eszJ2B0a.rDW7xvU().quq9gmL(strZDWsfFRp);
                }
                this.eszJ2B0a.rDW7xvU().i79wcYC(true);
            }

            @Override // com.paytm.android.ebd.view.PGzD6265.AAnYcst
            public void eszJ2B0a(boolean z10) {
                String strZDWsfFRp;
                this.eszJ2B0a.ciOei64V(true);
                this.eszJ2B0a.pZi0n();
                String str = (String) this.eszJ2B0a.rDW7xvU().getCopiedTextBs().getValue();
                String strSubstring = null;
                if (str != null) {
                    Ctz0A ctz0A = this.eszJ2B0a;
                    androidx.lifecycle.AfGFIA copiedTextFormatted = ctz0A.rDW7xvU().getCopiedTextFormatted();
                    PGzD6265 pGzD6265 = ctz0A.copyPasteBottomSheet;
                    copiedTextFormatted.setValue(pGzD6265 != null ? pGzD6265.kizXFy(str) : null);
                }
                this.eszJ2B0a.fEcEORqe(AAnYcst.COPY_PASTE_ALL_DATA_INIT);
                this.eszJ2B0a.rDW7xvU().gQqCm((String) this.eszJ2B0a.rDW7xvU().getIfscCopyPaste().getValue());
                this.eszJ2B0a.rDW7xvU().dalcauvV((String) this.eszJ2B0a.rDW7xvU().getIfscCopyPaste().getValue());
                EBDAnalyticsViewModel eBDAnalyticsViewModel = this.eszJ2B0a.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    eBDAnalyticsViewModel.gUh8W(z10 ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.ksKCnVS() : com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.hdY4U1I());
                }
                EBDViewModel eBDViewModelRDW7xvU = this.eszJ2B0a.rDW7xvU();
                String str2 = (String) this.eszJ2B0a.rDW7xvU().getIfscCopyPaste().getValue();
                if (str2 != null) {
                    strSubstring = str2.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                eBDViewModelRDW7xvU.mHsPVeZ1(strSubstring);
                EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) this.eszJ2B0a.rDW7xvU().getIfscLiveData().getValue();
                if (rfq3aa8 != null && (strZDWsfFRp = rfq3aa8.zDWsfFRp()) != null) {
                    this.eszJ2B0a.rDW7xvU().quq9gmL(strZDWsfFRp);
                }
                this.eszJ2B0a.rDW7xvU().i79wcYC(true);
            }

            @Override // com.paytm.android.ebd.view.PGzD6265.AAnYcst
            public void ivfTYNl() {
                this.eszJ2B0a.hza9qIC(false);
            }

            @Override // com.paytm.android.ebd.view.PGzD6265.AAnYcst
            public void zDWsfFRp() {
                this.eszJ2B0a.fHcjTPEy();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(boolean z10, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$isAutoDetected = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Ctz0A.this.new O5Z56VT6(this.$isAutoDetected, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PGzD6265 pGzD6265;
            PGzD6265 pGzD6266;
            PGzD6265 pGzD6267;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Ctz0A.this.rDW7xvU().getShowNoBankError().setValue(Boxing.boxBoolean(false));
            Ctz0A.this.copyPasteBottomSheet = PGzD6265.INSTANCE.eszJ2B0a();
            PGzD6265 pGzD6268 = Ctz0A.this.copyPasteBottomSheet;
            if (pGzD6268 != null) {
                pGzD6268.rVUZ0kT(new MY3jR(Ctz0A.this), this.$isAutoDetected);
            }
            if (Ctz0A.this.copyPasteBottomSheet != null && Ctz0A.this.ydGOtm8() && Ctz0A.this.isAdded() && !Ctz0A.this.getChildFragmentManager().tV9jQB5() && !Ctz0A.this.getChildFragmentManager().ixFdeR() && (pGzD6265 = Ctz0A.this.copyPasteBottomSheet) != null && (!pGzD6265.isAdded()) && (pGzD6266 = Ctz0A.this.copyPasteBottomSheet) != null && (!pGzD6266.isVisible()) && (pGzD6267 = Ctz0A.this.copyPasteBottomSheet) != null && (!pGzD6267.isResumed())) {
                Ctz0A.this.hza9qIC(false);
                PGzD6265 pGzD6269 = Ctz0A.this.copyPasteBottomSheet;
                if (pGzD6269 != null) {
                    pGzD6269.showNow(Ctz0A.this.getChildFragmentManager(), PGzD6265.class.getName());
                }
            }
            Ctz0A.this.getAllowKeyboardOpen().setValue(Boxing.boxBoolean(true));
            Ctz0A.this.lZ5kd("click allow - true");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.INITIAL_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.MESSAGE_CLEARED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.BANK_REQUIRE_IFSC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AAnYcst.BANK_DOES_NOT_REQUIRE_IFSC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AAnYcst.RECEIVER_NAME_FETCHED_EDITABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AAnYcst.RECEIVER_NAME_FETCHED_NON_EDITABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AAnYcst.RECEIVER_NAME_NOT_FETCHED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AAnYcst.LOADING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AAnYcst.STOP_LOADING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AAnYcst.SHOW_CONFIRM_BOTTOM_SHEET.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AAnYcst.HIDE_CONFIRM_BOTTOM_SHEET.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AAnYcst.COPY_PASTE_ACC_NO.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AAnYcst.COPY_PASTE_IFSC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AAnYcst.COPY_PASTE_ALL_DATA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AAnYcst.COPY_PASTE_ALL_DATA_INIT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[p493q3.XbU7b.values().length];
            try {
                iArr2[p493q3.XbU7b.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[p493q3.XbU7b.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[p493q3.XbU7b.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[p493q3.RFQ3AA8.values().length];
            try {
                iArr3[p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[p493q3.RFQ3AA8.BANK_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[p493q3.RFQ3AA8.IFSC.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[p493q3.RFQ3AA8.RECEIVER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ Ctz0A this$0;

            /* JADX INFO: renamed from: com.paytm.android.ebd.view.Ctz0A$SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1069MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ Ctz0A this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1069MY3jR(Ctz0A ctz0A, Continuation<? super C1069MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = ctz0A;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1069MY3jR c1069MY3jR = new C1069MY3jR(this.this$0, continuation);
                    c1069MY3jR.L$0 = obj;
                    return c1069MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.paging.CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                    return ((C1069MY3jR) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object value;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.rqdlQdup().mTWLV(this.this$0.getViewLifecycleOwner().getLifecycle(), (androidx.paging.CWlPQz9u) this.L$0);
                        this.label = 1;
                        if (kotlinx.coroutines.VX4rr.aXYSYCVY(350L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    boolean z10 = this.this$0.rqdlQdup().getItemCount() > 0;
                    kotlinx.coroutines.flow.ItX6BnZf areRecentAvailable = this.this$0.rDW7xvU().getAreRecentAvailable();
                    do {
                        value = areRecentAvailable.getValue();
                        ((Boolean) value).getClass();
                    } while (!areRecentAvailable.compareAndSet(value, Boxing.boxBoolean(z10)));
                    this.this$0.izL1tQ93(z10);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ctz0A ctz0A, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = ctz0A;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.Qq2TyU2J chatsList = this.this$0.rDW7xvU().getChatsList();
                    C1069MY3jR c1069MY3jR = new C1069MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(chatsList, c1069MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Ctz0A.this.new SFMiYa(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ctz0A ctz0A = Ctz0A.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(ctz0A, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(ctz0A, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ Ctz0A this$0;

            /* JADX INFO: renamed from: com.paytm.android.ebd.view.Ctz0A$U080F$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1070MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ int I$0;
                int label;
                final /* synthetic */ Ctz0A this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1070MY3jR(Ctz0A ctz0A, Continuation<? super C1070MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = ctz0A;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1070MY3jR c1070MY3jR = new C1070MY3jR(this.this$0, continuation);
                    c1070MY3jR.I$0 = ((Number) obj).intValue();
                    return c1070MY3jR;
                }

                public final Object invoke(int i10, Continuation<? super Unit> continuation) {
                    return ((C1070MY3jR) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(this.this$0.getContext(), this.this$0.getString(p760z3.VI3TfJlk.pd_error_text_fav_recents, String.valueOf(this.I$0)), 0).show();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ctz0A ctz0A, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = ctz0A;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.Qq2TyU2J favError = this.this$0.rDW7xvU().getFavError();
                    C1070MY3jR c1070MY3jR = new C1070MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(favError, c1070MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public U080F(Continuation<? super U080F> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Ctz0A.this.new U080F(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ctz0A ctz0A = Ctz0A.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(ctz0A, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(ctz0A, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        int label;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Ctz0A.this.new VI3TfJlk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AXWzg4r aXWzg4r;
            AXWzg4r aXWzg4r2;
            AXWzg4r aXWzg4r3;
            AXWzg4r aXWzg4r4;
            AXWzg4r aXWzg4r5;
            AXWzg4r aXWzg4r6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            EBDConfirmBottomSheetData eBDConfirmBottomSheetDataUGNMI = Ctz0A.this.rDW7xvU().uGNMI();
            if (eBDConfirmBottomSheetDataUGNMI == null) {
                return Unit.INSTANCE;
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel = Ctz0A.this.analyticsViewModel;
            if (eBDAnalyticsViewModel != null) {
                eBDAnalyticsViewModel.mdZSo(!eBDConfirmBottomSheetDataUGNMI.getIsDefaultIfsc());
            }
            if (Ctz0A.this.confirmBSFragment != null && (aXWzg4r5 = Ctz0A.this.confirmBSFragment) != null && aXWzg4r5.isVisible() && Ctz0A.this.ydGOtm8() && Ctz0A.this.isAdded() && (aXWzg4r6 = Ctz0A.this.confirmBSFragment) != null) {
                aXWzg4r6.dismissNow();
            }
            Ctz0A.this.confirmBSFragment = AXWzg4r.xnFvJEz.eszJ2B0a(eBDConfirmBottomSheetDataUGNMI);
            if (Ctz0A.this.confirmBSFragment != null && Ctz0A.this.ydGOtm8() && Ctz0A.this.isAdded() && !Ctz0A.this.getChildFragmentManager().tV9jQB5() && !Ctz0A.this.getChildFragmentManager().ixFdeR() && (aXWzg4r = Ctz0A.this.confirmBSFragment) != null && !aXWzg4r.isAdded() && (aXWzg4r2 = Ctz0A.this.confirmBSFragment) != null && !aXWzg4r2.isVisible() && (aXWzg4r3 = Ctz0A.this.confirmBSFragment) != null && !aXWzg4r3.isResumed() && (aXWzg4r4 = Ctz0A.this.confirmBSFragment) != null) {
                aXWzg4r4.showNow(Ctz0A.this.getChildFragmentManager(), AXWzg4r.class.getName());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public VVpVRy(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements TextWatcher {
        public W7Cnq5() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            if (i12 == 1) {
                EBDAnalyticsViewModel eBDAnalyticsViewModel = Ctz0A.this.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    eBDAnalyticsViewModel.gUh8W(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.dSqtT());
                }
                Ctz0A.this.ciOei64V(false);
            }
            Ctz0A.this.rDW7xvU().uahdTd(i12 < i11);
            if (i12 < i11) {
                Ctz0A.this.rDW7xvU().i79wcYC(false);
                Ctz0A.this.ciOei64V(false);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            if (Intrinsics.areEqual(Ctz0A.this.rDW7xvU().getIsDefaultIfscFlow().getValue(), Boolean.TRUE)) {
                return;
            }
            Ctz0A.this.fieldChangedFlag = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.tLvuDX9();
            int length = charSequence.length();
            Ctz0A.this.rDW7xvU().dalcauvV(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(charSequence));
            int iZY0gbzI = Ctz0A.this.rDW7xvU().zY0gbzI(length);
            EBDViewModel eBDViewModelRDW7xvU = Ctz0A.this.rDW7xvU();
            String string = Ctz0A.this.getString(iZY0gbzI <= 1 ? p760z3.VI3TfJlk.mt_ebd_helper_text_ifsc_charlength_enabled_for_single_char : p760z3.VI3TfJlk.mt_ebd_helper_text_ifsc_charlength_enabled, String.valueOf(iZY0gbzI));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            eBDViewModelRDW7xvU.m9CVKvQy(length, string);
            if (charSequence.length() > 0) {
                Ctz0A.this.rDW7xvU().getShowCopyPasteBanner().setValue(Boolean.FALSE);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EBDAnalyticsViewModel eBDAnalyticsViewModel;
            EditText editText;
            Intrinsics.checkNotNullParameter(editable, "editable");
            Ctz0A.oLd0jsRV(Ctz0A.this, null, false, unxpZGuGQEiNMG.WKGrBiBUY, 3, null);
            String strCeTXybVl = com.paytm.android.ebd.utils.HicDZW.ceTXybVl(editable);
            if (!Intrinsics.areEqual(strCeTXybVl, Ctz0A.this.rDW7xvU().ygu2r()) && strCeTXybVl.length() <= 11) {
                if (strCeTXybVl.length() < 11) {
                    Ctz0A.this.rDW7xvU().getShowFindIfscBtn().setValue(Boolean.TRUE);
                    EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = Ctz0A.this.eQ6LSz5a();
                    if (eBDTextInputLayoutEQ6LSz5a != null) {
                        eBDTextInputLayoutEQ6LSz5a.setEndIconVisible(false);
                    }
                }
                Ctz0A.this.rDW7xvU().gQqCm(strCeTXybVl);
                EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a2 = Ctz0A.this.eQ6LSz5a();
                if (eBDTextInputLayoutEQ6LSz5a2 != null && (editText = eBDTextInputLayoutEQ6LSz5a2.getEditText()) != null) {
                    editText.setSelection(strCeTXybVl.length());
                }
                if (strCeTXybVl.length() < 11 && (eBDAnalyticsViewModel = Ctz0A.this.analyticsViewModel) != null) {
                    eBDAnalyticsViewModel.kYt7w(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.eS7gMnr());
                }
            }
            Ctz0A.this.rDW7xvU().ahGz5t();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void bdisc7a(Ctz0A ctz0A, String requestKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("clickedOn");
        if (string == null || string.length() == 0 || string == null) {
            return;
        }
        switch (string.hashCode()) {
            case -1371534553:
                if (string.equals("dismiss_btn")) {
                    ctz0A.yxMZMDE();
                    break;
                }
                break;
            case -772305378:
                if (string.equals("dismiss_copy_paste")) {
                    ctz0A.lKnpM7O();
                    break;
                }
                break;
            case -211827893:
                if (string.equals("proceed_btn")) {
                    ctz0A.fmcFfo9();
                    break;
                }
                break;
            case 1602356903:
                if (string.equals("edit_btn")) {
                    ctz0A.cSdI7();
                    break;
                }
                break;
        }
    }

    public static final AppCompatTextView dsbDt(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.tvIfscHelperText;
        }
        return null;
    }

    public static final void eg2JS(Ctz0A ctz0A) {
        ctz0A.iexOGLAG();
    }

    public static final void fXhhr6w(Ctz0A ctz0A, View view, boolean z10) {
        EBDTextInputLayout eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
        if (eBDTextInputLayoutT9z87atr != null) {
            eBDTextInputLayoutT9z87atr.setEndIconVisible(z10);
        }
        if (z10) {
            EBDViewModel.pVONR3(ctz0A.rDW7xvU(), p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, null, null, new Pair(Boolean.FALSE, null), null, null, 54, null);
        }
    }

    public static final void fqMRXWn(Ctz0A ctz0A, boolean z10) {
        ctz0A.emls58(z10);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x022d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0231  */
    /* JADX WARN: Code duplicated, block: B:120:0x023e  */
    /* JADX WARN: Code duplicated, block: B:123:0x024d  */
    /* JADX WARN: Code duplicated, block: B:126:0x025a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0267  */
    /* JADX WARN: Code duplicated, block: B:132:0x027e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0289  */
    /* JADX WARN: Code duplicated, block: B:139:0x0295  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:164:0x0301  */
    /* JADX WARN: Code duplicated, block: B:166:0x0307  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c1  */
    public static final Unit gKMtu(Ctz0A ctz0A, p493q3.N1vNRFSd n1vNRFSd) {
        String strYwA25jds;
        EBDAnalyticsViewModel eBDAnalyticsViewModel;
        EBDAnalyticsViewModel eBDAnalyticsViewModel2;
        EBDAnalyticsViewModel eBDAnalyticsViewModel3;
        EBDAnalyticsViewModel eBDAnalyticsViewModel4;
        EBDAnalyticsViewModel eBDAnalyticsViewModel5;
        Integer numValueOf;
        EBDTextInputLayout eBDTextInputLayoutT9z87atr;
        EBDTextInputLayout eBDTextInputLayoutT9z87atr2;
        int i10 = RFQ3AA8.aXYSYCVY[n1vNRFSd.ivfTYNl().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                p493q3.W7Cnq5 w7Cnq5 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                String strAXYSYCVY = w7Cnq5 != null ? w7Cnq5.aXYSYCVY() : null;
                if (ctz0A.rDW7xvU().getAllowFieldChangesFromApi()) {
                    EBDViewModel eBDViewModelRDW7xvU = ctz0A.rDW7xvU();
                    p493q3.W7Cnq5 w7Cnq6 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                    eBDViewModelRDW7xvU.dPwO8aR(w7Cnq6 != null ? w7Cnq6.eLbhX59K() : null, true);
                    p493q3.W7Cnq5 w7Cnq7 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                    if ((w7Cnq7 != null ? w7Cnq7.zDWsfFRp() : null) == null) {
                        strYwA25jds = ctz0A.rDW7xvU().ywA25jds();
                        if (strYwA25jds != null || strYwA25jds.length() == 0) {
                            eBDAnalyticsViewModel = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel != null) {
                                eBDAnalyticsViewModel.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.kHUok5hr());
                            }
                            eBDAnalyticsViewModel2 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel2 != null) {
                                eBDAnalyticsViewModel2.eeGvX4e(ctz0A.rDW7xvU().getTimeTakenByValidateAPI());
                            }
                            eBDAnalyticsViewModel3 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel3 != null) {
                                eBDAnalyticsViewModel3.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.n40GqHTQ());
                            }
                            eBDAnalyticsViewModel4 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel4 != null) {
                                eBDAnalyticsViewModel4.uGNMI(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fJF5ikJ());
                            }
                            eBDAnalyticsViewModel5 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel5 != null) {
                                eBDAnalyticsViewModel5.vtWRdB6(false, true);
                            }
                            ctz0A.fEcEORqe(AAnYcst.RECEIVER_NAME_NOT_FETCHED);
                            ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                            p493q3.W7Cnq5 w7Cnq8 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                            numValueOf = w7Cnq8 != null ? Integer.valueOf(w7Cnq8.eszJ2B0a()) : null;
                            if (numValueOf == null && numValueOf.intValue() == 1) {
                                eBDTextInputLayoutT9z87atr2 = ctz0A.t9z87atr();
                                if (eBDTextInputLayoutT9z87atr2 != null) {
                                    eBDTextInputLayoutT9z87atr2.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_unable_to_verify_vpa));
                                }
                            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                                if (StringsKt.equals("401", strAXYSYCVY, true)) {
                                    com.paytm.android.ebd.utils.HicDZW.mK94T(ctz0A.getActivity());
                                } else if (!StringsKt.equals("XH", strAXYSYCVY, true) || StringsKt.equals("J02", strAXYSYCVY, true) || StringsKt.equals("U17", strAXYSYCVY, true) || StringsKt.equals("37", strAXYSYCVY, true) || StringsKt.equals("0037", strAXYSYCVY, true)) {
                                    eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
                                    if (eBDTextInputLayoutT9z87atr != null) {
                                        eBDTextInputLayoutT9z87atr.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_address_incorrect));
                                    }
                                } else if (StringsKt.equals("INT-1470", strAXYSYCVY, true)) {
                                    EBDTextInputLayout eBDTextInputLayoutT9z87atr3 = ctz0A.t9z87atr();
                                    if (eBDTextInputLayoutT9z87atr3 != null) {
                                        eBDTextInputLayoutT9z87atr3.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_vpa_verify_no_bank_linked_err));
                                    }
                                } else {
                                    StringsKt.equals("1006", strAXYSYCVY, true);
                                }
                            }
                        } else {
                            EBDAnalyticsViewModel eBDAnalyticsViewModel6 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel6 != null) {
                                eBDAnalyticsViewModel6.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.zY0gbzI());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel7 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel7 != null) {
                                eBDAnalyticsViewModel7.eeGvX4e(ctz0A.rDW7xvU().getTimeTakenByValidateAPI());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel8 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel8 != null) {
                                eBDAnalyticsViewModel8.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.mO2eijT());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel9 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel9 != null) {
                                eBDAnalyticsViewModel9.uGNMI(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.e0iijGfH());
                            }
                            boolean zEwis9 = ctz0A.rDW7xvU().ewis9();
                            EBDAnalyticsViewModel eBDAnalyticsViewModel10 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel10 != null) {
                                eBDAnalyticsViewModel10.vtWRdB6(true, zEwis9);
                            }
                            ctz0A.fEcEORqe(zEwis9 ? AAnYcst.RECEIVER_NAME_FETCHED_EDITABLE : AAnYcst.RECEIVER_NAME_FETCHED_NON_EDITABLE);
                            ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                            com.paytm.android.ebd.utils.HicDZW.eTQUrp(ctz0A);
                        }
                    } else {
                        p493q3.W7Cnq5 w7Cnq9 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                        if (!StringsKt.equals(w7Cnq9 != null ? w7Cnq9.zDWsfFRp() : null, "bank", true)) {
                            strYwA25jds = ctz0A.rDW7xvU().ywA25jds();
                            if (strYwA25jds != null) {
                                eBDAnalyticsViewModel = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel != null) {
                                    eBDAnalyticsViewModel.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.kHUok5hr());
                                }
                                eBDAnalyticsViewModel2 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel2 != null) {
                                    eBDAnalyticsViewModel2.eeGvX4e(ctz0A.rDW7xvU().getTimeTakenByValidateAPI());
                                }
                                eBDAnalyticsViewModel3 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel3 != null) {
                                    eBDAnalyticsViewModel3.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.n40GqHTQ());
                                }
                                eBDAnalyticsViewModel4 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel4 != null) {
                                    eBDAnalyticsViewModel4.uGNMI(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fJF5ikJ());
                                }
                                eBDAnalyticsViewModel5 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel5 != null) {
                                    eBDAnalyticsViewModel5.vtWRdB6(false, true);
                                }
                                ctz0A.fEcEORqe(AAnYcst.RECEIVER_NAME_NOT_FETCHED);
                                ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                                p493q3.W7Cnq5 w7Cnq10 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                                if (w7Cnq10 != null) {
                                }
                                if (numValueOf == null) {
                                    eBDTextInputLayoutT9z87atr2 = ctz0A.t9z87atr();
                                    if (eBDTextInputLayoutT9z87atr2 != null) {
                                        eBDTextInputLayoutT9z87atr2.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_unable_to_verify_vpa));
                                    }
                                } else if (numValueOf != null) {
                                    if (StringsKt.equals("401", strAXYSYCVY, true)) {
                                        com.paytm.android.ebd.utils.HicDZW.mK94T(ctz0A.getActivity());
                                    } else if (StringsKt.equals("XH", strAXYSYCVY, true)) {
                                        eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
                                        if (eBDTextInputLayoutT9z87atr != null) {
                                            eBDTextInputLayoutT9z87atr.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_address_incorrect));
                                        }
                                    } else {
                                        eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
                                        if (eBDTextInputLayoutT9z87atr != null) {
                                            eBDTextInputLayoutT9z87atr.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_address_incorrect));
                                        }
                                    }
                                }
                            } else {
                                eBDAnalyticsViewModel = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel != null) {
                                    eBDAnalyticsViewModel.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.kHUok5hr());
                                }
                                eBDAnalyticsViewModel2 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel2 != null) {
                                    eBDAnalyticsViewModel2.eeGvX4e(ctz0A.rDW7xvU().getTimeTakenByValidateAPI());
                                }
                                eBDAnalyticsViewModel3 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel3 != null) {
                                    eBDAnalyticsViewModel3.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.n40GqHTQ());
                                }
                                eBDAnalyticsViewModel4 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel4 != null) {
                                    eBDAnalyticsViewModel4.uGNMI(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fJF5ikJ());
                                }
                                eBDAnalyticsViewModel5 = ctz0A.analyticsViewModel;
                                if (eBDAnalyticsViewModel5 != null) {
                                    eBDAnalyticsViewModel5.vtWRdB6(false, true);
                                }
                                ctz0A.fEcEORqe(AAnYcst.RECEIVER_NAME_NOT_FETCHED);
                                ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                                p493q3.W7Cnq5 w7Cnq11 = (p493q3.W7Cnq5) n1vNRFSd.eLbhX59K();
                                if (w7Cnq11 != null) {
                                }
                                if (numValueOf == null) {
                                    eBDTextInputLayoutT9z87atr2 = ctz0A.t9z87atr();
                                    if (eBDTextInputLayoutT9z87atr2 != null) {
                                        eBDTextInputLayoutT9z87atr2.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_unable_to_verify_vpa));
                                    }
                                } else if (numValueOf != null) {
                                    if (StringsKt.equals("401", strAXYSYCVY, true)) {
                                        com.paytm.android.ebd.utils.HicDZW.mK94T(ctz0A.getActivity());
                                    } else if (StringsKt.equals("XH", strAXYSYCVY, true)) {
                                        eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
                                        if (eBDTextInputLayoutT9z87atr != null) {
                                            eBDTextInputLayoutT9z87atr.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_address_incorrect));
                                        }
                                    } else {
                                        eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
                                        if (eBDTextInputLayoutT9z87atr != null) {
                                            eBDTextInputLayoutT9z87atr.setError(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_upi_address_incorrect));
                                        }
                                    }
                                }
                            }
                        } else if (TextUtils.isEmpty(ctz0A.rDW7xvU().ywA25jds())) {
                            EBDAnalyticsViewModel eBDAnalyticsViewModel11 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel11 != null) {
                                eBDAnalyticsViewModel11.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.kHUok5hr());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel12 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel12 != null) {
                                eBDAnalyticsViewModel12.eeGvX4e(ctz0A.rDW7xvU().getTimeTakenByValidateAPI());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel13 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel13 != null) {
                                eBDAnalyticsViewModel13.uGNMI(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fJF5ikJ());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel14 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel14 != null) {
                                eBDAnalyticsViewModel14.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.n40GqHTQ());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel15 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel15 != null) {
                                eBDAnalyticsViewModel15.vtWRdB6(false, true);
                            }
                            ctz0A.fEcEORqe(AAnYcst.RECEIVER_NAME_NOT_FETCHED);
                            ctz0A.rDW7xvU().getIsValidIfscAndAccountFlow().setValue(Boolean.TRUE);
                            ctz0A.isEdited = true;
                            ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                        } else {
                            EBDAnalyticsViewModel eBDAnalyticsViewModel16 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel16 != null) {
                                eBDAnalyticsViewModel16.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.zY0gbzI());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel17 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel17 != null) {
                                eBDAnalyticsViewModel17.eeGvX4e(ctz0A.rDW7xvU().getTimeTakenByValidateAPI());
                            }
                            EBDAnalyticsViewModel eBDAnalyticsViewModel18 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel18 != null) {
                                eBDAnalyticsViewModel18.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.mO2eijT());
                            }
                            boolean zEwis10 = ctz0A.rDW7xvU().ewis9();
                            EBDAnalyticsViewModel eBDAnalyticsViewModel19 = ctz0A.analyticsViewModel;
                            if (eBDAnalyticsViewModel19 != null) {
                                eBDAnalyticsViewModel19.vtWRdB6(true, zEwis10);
                            }
                            ctz0A.isUserNameFetched = true;
                            ctz0A.fEcEORqe(zEwis10 ? AAnYcst.RECEIVER_NAME_FETCHED_EDITABLE : AAnYcst.RECEIVER_NAME_FETCHED_NON_EDITABLE);
                            ctz0A.rDW7xvU().getIsValidIfscAndAccountFlow().setValue(Boolean.TRUE);
                            ctz0A.isEdited = true;
                            ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                        }
                    }
                }
                ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
            } else if (i10 != 3) {
                ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                EBDAnalyticsViewModel eBDAnalyticsViewModel20 = ctz0A.analyticsViewModel;
                if (eBDAnalyticsViewModel20 != null) {
                    eBDAnalyticsViewModel20.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.n40GqHTQ());
                }
            } else {
                if (ctz0A.rDW7xvU().getAllowFieldChangesFromApi()) {
                    ctz0A.fEcEORqe(AAnYcst.RECEIVER_NAME_NOT_FETCHED);
                    EBDAnalyticsViewModel eBDAnalyticsViewModel21 = ctz0A.analyticsViewModel;
                    if (eBDAnalyticsViewModel21 != null) {
                        eBDAnalyticsViewModel21.eGN7m5(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.n40GqHTQ());
                    }
                    EBDAnalyticsViewModel eBDAnalyticsViewModel22 = ctz0A.analyticsViewModel;
                    if (eBDAnalyticsViewModel22 != null) {
                        eBDAnalyticsViewModel22.uGNMI(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fJF5ikJ());
                    }
                    com.paytm.android.ebd.utils.MY3jR mY3jRZDWsfFRp = n1vNRFSd.zDWsfFRp();
                    if ((mY3jRZDWsfFRp != null ? mY3jRZDWsfFRp.getValue() : null) == null) {
                        ctz0A.wsyZI(n1vNRFSd.zDWsfFRp());
                    } else {
                        com.paytm.android.ebd.utils.MY3jR mY3jRZDWsfFRp2 = n1vNRFSd.zDWsfFRp();
                        if (StringsKt.equals(mY3jRZDWsfFRp2 != null ? mY3jRZDWsfFRp2.getValue() : null, "bank", true)) {
                            com.paytm.android.ebd.utils.HicDZW.eTQUrp(ctz0A);
                            ctz0A.isUserNameFetched = false;
                            ctz0A.rDW7xvU().getIsValidIfscAndAccountFlow().setValue(Boolean.TRUE);
                            ctz0A.isEdited = true;
                            com.paytm.android.ebd.utils.MY3jR mY3jRZDWsfFRp3 = n1vNRFSd.zDWsfFRp();
                            if (mY3jRZDWsfFRp3 != null) {
                                mY3jRZDWsfFRp3.getmErrorCode();
                            }
                        } else {
                            ctz0A.wsyZI(n1vNRFSd.zDWsfFRp());
                        }
                    }
                    ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
                }
                ctz0A.isNameVerificationLoading.setValue(Boolean.FALSE);
            }
        } else {
            ctz0A.isNameVerificationLoading.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final Unit gN3IwJ(Ctz0A ctz0A) {
        Space spaceZYX19F2d;
        CollapsingToolbarLayout collapsingToolbarLayoutPjQhqb;
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) ctz0A.rDW7xvU().getReceiverNameLiveData().getValue();
        if (rfq3aa8 != null && rfq3aa8.oZ7qYn() && (spaceZYX19F2d = ctz0A.zYX19F2d()) != null && (collapsingToolbarLayoutPjQhqb = ctz0A.pjQhqb()) != null) {
            collapsingToolbarLayoutPjQhqb.scrollTo(0, (int) spaceZYX19F2d.getY());
        }
        return Unit.INSTANCE;
    }

    public static final void gQPRgpV(Ctz0A ctz0A, View view) {
        ctz0A.rTaR0();
    }

    public static final void gwhB7FAW(Ctz0A ctz0A) {
        ctz0A.rDW7xvU().i79wcYC(false);
    }

    private final void hb3ZhO() {
        aWpVMptR();
        aDOYv();
        m8HD8Uh();
        uwVTjyq();
        dmQvF();
        hjl7J();
        iONTfh();
    }

    public static final AppCompatTextView ief2ij4(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.tvLabelIFSC;
        }
        return null;
    }

    public static final EBDTextInputLayout ilErYR(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.ptilIFSC;
        }
        return null;
    }

    private final void initViewModel() {
        rDW7xvU().sisiEl();
        EBDAnalyticsViewModel eBDAnalyticsViewModel = (EBDAnalyticsViewModel) new androidx.lifecycle.KpPYc30(this).eszJ2B0a(EBDAnalyticsViewModel.class);
        this.analyticsViewModel = eBDAnalyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.rJZoEBN("to_bank_ebd_2");
            eBDAnalyticsViewModel.mK94T("mt_p2p_ebd");
        }
    }

    private final void initViews() {
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getBankNameLiveData().getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.uYRSwDm(getString(p760z3.VI3TfJlk.mt_ebd_bank_name_ifsc));
        }
        EBDTextInputLayout eBDTextInputLayoutXpah1X = xpah1X();
        if (eBDTextInputLayoutXpah1X != null) {
            eBDTextInputLayoutXpah1X.setEndIconTintList(null);
        }
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a != null) {
            eBDTextInputLayoutEQ6LSz5a.setEndIconTintList(null);
        }
        waq9tYt();
        uVuh9VFA();
        pkC1aPfm();
        uQYm2Wum();
        p463p3.MY3jR.zDWsfFRp(getContext(), "/mt_p2p_bank_ac_transfer");
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        com.paytm.android.pd.databinding.Gyx10a gyx10a = ebdLayoutBinding != null ? ebdLayoutBinding.logoContainer : null;
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.paytm.android.ebd.utils.HicDZW.aNB31q(gyx10a, ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD, zBooleanValue, contextRequireContext);
        eHSR2Y6h();
        qD9SsQx();
        uzOFe9();
        frcMSIWS();
        bJbjytx9();
    }

    public static final Unit j7OSme1y(Ctz0A ctz0A, Boolean bool) {
        ctz0A.fEcEORqe(bool.booleanValue() ? AAnYcst.LOADING : AAnYcst.STOP_LOADING);
        return Unit.INSTANCE;
    }

    public static final void loOdI(AppBarLayout.LayoutParams layoutParams, final Ctz0A ctz0A, final boolean z10) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        CollapsingToolbarLayout collapsingToolbarLayout2;
        if (z10) {
            if (layoutParams != null) {
                layoutParams.dUI84(3);
            }
        } else if (layoutParams != null) {
            layoutParams.dUI84(ctz0A.scrollLastState);
        }
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null && (collapsingToolbarLayout2 = ebdLayoutBinding.collapsingToolbar) != null) {
            collapsingToolbarLayout2.setLayoutParams(layoutParams);
        }
        EbdLayoutBinding ebdLayoutBinding2 = ctz0A.binding;
        if (ebdLayoutBinding2 == null || (collapsingToolbarLayout = ebdLayoutBinding2.collapsingToolbar) == null) {
            return;
        }
        collapsingToolbarLayout.post(new Runnable() { // from class: com.paytm.android.ebd.view.KpPYc30
            @Override // java.lang.Runnable
            public final void run() {
                Ctz0A.fqMRXWn(this.njNibPNp, z10);
            }
        });
    }

    public static final Unit mJ8rD82V(Ctz0A ctz0A, int i10, p614u3.MY3jR.C2276MY3jR item) {
        Intrinsics.checkNotNullParameter(item, "item");
        com.paytm.android.pd.tomobilenew.fragments.GU39Hcg.zDWsfFRp(ctz0A, r4.Bv3FS.MY3jR.C2213MY3jR.zDWsfFRp(r4.Bv3FS.MY3jR.Companion, item.aXYSYCVY(), null, 2, null), "to_bank_ebd_2", "enter_bank_details", "/mt_p2p_bank_ac_transfer", null, 16, null);
        return Unit.INSTANCE;
    }

    public static final Unit mMVNn(NestedScrollView nestedScrollView) {
        for (ViewParent parent = nestedScrollView.getParent(); parent != null; parent = parent.getParent()) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return Unit.INSTANCE;
    }

    public static final void mQ7QZuNA(final Ctz0A ctz0A) {
        ctz0A.denyCopyTextClick = true;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.paytm.android.ebd.view.UvR31Td
            @Override // java.lang.Runnable
            public final void run() {
                Ctz0A.s8FtmDOZ(this.njNibPNp);
            }
        }, 500L);
    }

    public static final EBDTextInputLayout mbWjAV(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.ptilBankName;
        }
        return null;
    }

    private final void mfomz4e() {
        lWM5n();
        n2ENTW();
        f90vzB();
        yNamUCt();
        kJtkA();
        b4iD7lts();
        ysuR0();
    }

    public static /* synthetic */ void ne1sMd(Ctz0A ctz0A, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        ctz0A.izYke(z10, z11);
    }

    public static /* synthetic */ void oLd0jsRV(Ctz0A ctz0A, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        ctz0A.aRmHkhV(str, z10, str2);
    }

    public static final Unit odQfI1(Ctz0A ctz0A, View it2) {
        String str;
        Context context;
        Intrinsics.checkNotNullParameter(it2, "it");
        EBDAnalyticsViewModel eBDAnalyticsViewModel = ctz0A.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.rGuJugJ();
        }
        if (!ctz0A.isIfscH5PageEnabled || (str = ctz0A.hfPageDeepLink) == null || str.length() == 0) {
            ctz0A.eQJA4mG();
        } else {
            String str2 = ctz0A.hfPageDeepLink;
            if (str2 != null && (context = ctz0A.getContext()) != null) {
                ctz0A.fNlKEW8().checkDeepLinking(context, str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean pgvA2PRh(Function0 function0, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        function0.invoke();
        return false;
    }

    public static final Unit q5Y9H(Ctz0A ctz0A, boolean z10) {
        EBDAnalyticsViewModel eBDAnalyticsViewModel;
        if (ctz0A.enableClipboardFunctionality && (eBDAnalyticsViewModel = ctz0A.analyticsViewModel) != null) {
            eBDAnalyticsViewModel.xaBTL6e(z10);
        }
        return Unit.INSTANCE;
    }

    public static final Unit qIu9rR4o(Ctz0A ctz0A, p493q3.N1vNRFSd n1vNRFSd) {
        Context context;
        String uniqueBankName;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<destruct>");
        p493q3.XbU7b xbU7bEszJ2B0a = n1vNRFSd.eszJ2B0a();
        EBDViewModel.AAnYcst aAnYcst = (EBDViewModel.AAnYcst) n1vNRFSd.aXYSYCVY();
        int i10 = RFQ3AA8.aXYSYCVY[xbU7bEszJ2B0a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    ctz0A.isRequestFromClipboardFlow = false;
                } else {
                    EBDAnalyticsViewModel eBDAnalyticsViewModel = ctz0A.analyticsViewModel;
                    if (eBDAnalyticsViewModel != null) {
                        eBDAnalyticsViewModel.vZ7b2(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.q621agW());
                    }
                    ctz0A.aZBFIJk(false, true);
                    ctz0A.isReturnedFromIfscFlag = false;
                    EBDViewModel eBDViewModelRDW7xvU = ctz0A.rDW7xvU();
                    String string = ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_bank_not_found_error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    eBDViewModelRDW7xvU.qIyFhFZs(string);
                    if (ctz0A.isRequestFromClipboardFlow) {
                        EBDViewModel eBDViewModelRDW7xvU2 = ctz0A.rDW7xvU();
                        eBDViewModelRDW7xvU2.gQqCm(null);
                        ctz0A.rDW7xvU().getIfscApiBankName().setValue(null);
                        androidx.lifecycle.AfGFIA showBankNameAndOptions = ctz0A.rDW7xvU().getShowBankNameAndOptions();
                        Boolean bool = Boolean.FALSE;
                        showBankNameAndOptions.setValue(bool);
                        ctz0A.rDW7xvU().dalcauvV(null);
                        ctz0A.rDW7xvU().mHsPVeZ1(null);
                        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) eBDViewModelRDW7xvU2.getIfscLiveData().getValue();
                        if (rfq3aa8 != null) {
                            rfq3aa8.q1ORKN(null);
                            rfq3aa8.uTIfLNK0(false);
                        }
                        eBDViewModelRDW7xvU2.getShowFindIfscBtn().setValue(bool);
                        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = ctz0A.eQ6LSz5a();
                        if (eBDTextInputLayoutEQ6LSz5a != null) {
                            eBDTextInputLayoutEQ6LSz5a.setEndIconVisible(false);
                        }
                    }
                    ctz0A.isRequestFromClipboardFlow = false;
                }
            } else if (aAnYcst != null) {
                p553s3.LNd998w response = aAnYcst.eszJ2B0a().getResponse();
                String bankName = (!ctz0A.fNlKEW8().pGHyP("useBankAliasName") || (uniqueBankName = response.getUniqueBankName()) == null || uniqueBankName.length() == 0) ? response.getBankName() : response.getUniqueBankName();
                if (TextUtils.isEmpty(response != null ? response.getIfscCode() : null) || TextUtils.isEmpty(bankName)) {
                    ctz0A.isReturnedFromIfscFlag = false;
                    EBDViewModel eBDViewModelRDW7xvU3 = ctz0A.rDW7xvU();
                    String string2 = ctz0A.getString(p760z3.VI3TfJlk.mt_new_ebd_ifsc_code_error);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    eBDViewModelRDW7xvU3.qIyFhFZs(string2);
                    EBDAnalyticsViewModel eBDAnalyticsViewModel2 = ctz0A.analyticsViewModel;
                    if (eBDAnalyticsViewModel2 != null) {
                        eBDAnalyticsViewModel2.vZ7b2(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.q621agW());
                    }
                    if (ctz0A.isRequestFromClipboardFlow) {
                        EBDViewModel eBDViewModelRDW7xvU4 = ctz0A.rDW7xvU();
                        eBDViewModelRDW7xvU4.gQqCm("");
                        ctz0A.rDW7xvU().getIfscApiBankName().setValue("");
                        androidx.lifecycle.AfGFIA showBankNameAndOptions2 = ctz0A.rDW7xvU().getShowBankNameAndOptions();
                        Boolean bool2 = Boolean.FALSE;
                        showBankNameAndOptions2.setValue(bool2);
                        ctz0A.rDW7xvU().dalcauvV(null);
                        ctz0A.rDW7xvU().mHsPVeZ1(null);
                        EBDViewModel.RFQ3AA8 rfq3aa9 = (EBDViewModel.RFQ3AA8) eBDViewModelRDW7xvU4.getIfscLiveData().getValue();
                        if (rfq3aa9 != null) {
                            rfq3aa9.q1ORKN("");
                            rfq3aa9.uTIfLNK0(false);
                        }
                        eBDViewModelRDW7xvU4.getShowFindIfscBtn().setValue(bool2);
                        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a2 = ctz0A.eQ6LSz5a();
                        if (eBDTextInputLayoutEQ6LSz5a2 != null) {
                            eBDTextInputLayoutEQ6LSz5a2.setEndIconVisible(false);
                        }
                    }
                } else {
                    if (ctz0A.rDW7xvU().rJf1uA1G(ctz0A.rDW7xvU().getIfscLabel())) {
                        ctz0A.rDW7xvU().gSaZIdj(response.getBranch());
                        ctz0A.rDW7xvU().getIfscApiBankName().setValue(bankName);
                        ctz0A.rDW7xvU().bxY7oY();
                    } else {
                        String string3 = ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_please_enter_ifsc_belongs_to, ctz0A.rDW7xvU().getIfscApiBankName().getValue());
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        ctz0A.rDW7xvU().puVo4fuE(string3);
                        ctz0A.rDW7xvU().vX83xAS8(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fxjjp3L());
                    }
                    ctz0A.isReturnedFromIfscFlag = false;
                    if (ctz0A.rDW7xvU().getIsIFSCVerified()) {
                        com.paytm.android.ebd.utils.HicDZW.eTQUrp(ctz0A);
                        EBDAnalyticsViewModel eBDAnalyticsViewModel3 = ctz0A.analyticsViewModel;
                        if (eBDAnalyticsViewModel3 != null) {
                            eBDAnalyticsViewModel3.vZ7b2(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.znIff());
                        }
                        ctz0A.aZBFIJk(true, false);
                    } else {
                        EBDAnalyticsViewModel eBDAnalyticsViewModel4 = ctz0A.analyticsViewModel;
                        if (eBDAnalyticsViewModel4 != null) {
                            eBDAnalyticsViewModel4.vZ7b2(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fxjjp3L());
                        }
                        ctz0A.aZBFIJk(false, true);
                    }
                    if (ctz0A.isRequestFromClipboardFlow && ctz0A.rDW7xvU().getAllowFieldChangesFromApi()) {
                        ctz0A.fEcEORqe(AAnYcst.COPY_PASTE_ALL_DATA);
                        ctz0A.rDW7xvU().getShowBankNameAndOptions().setValue(Boolean.TRUE);
                        AppCompatImageView appCompatImageViewEHqOrL0f = ctz0A.eHqOrL0f();
                        if (appCompatImageViewEHqOrL0f != null && (context = appCompatImageViewEHqOrL0f.getContext()) != null) {
                            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).bJd1xA("TPAP_MONEYTRANSFER", Ac.RFQ3AA8.MONEY_TRANSFER_HOME_SCREEN_NAME);
                            String str = (String) ctz0A.rDW7xvU().getIfscCopyPaste().getValue();
                            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRBJd1xA, str != null ? com.paytm.android.ebd.utils.HicDZW.n84TFkA9(str) : null, null, 2, null);
                            int i11 = p760z3.Lx1jI.ic_ebd_default_bank;
                            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), ctz0A.eHqOrL0f(), null, 2, null);
                        }
                        EBDViewModel.RFQ3AA8 rfq3aa10 = (EBDViewModel.RFQ3AA8) ctz0A.rDW7xvU().getBankNameLiveData().getValue();
                        if (rfq3aa10 != null) {
                            rfq3aa10.uYRSwDm(ctz0A.getString(p760z3.VI3TfJlk.mt_ebd_bank_name));
                        }
                        ctz0A.vxfwH(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iQJlO());
                    }
                }
                ctz0A.isRequestFromClipboardFlow = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 rBh3F(Ctz0A ctz0A) {
        return ctz0A.mEx3H();
    }

    public static final void rXpArQh(Ctz0A ctz0A) {
        ctz0A.mr1fTNK();
    }

    public static final Unit rtIwDL(Ctz0A ctz0A, String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            ctz0A.rDW7xvU().iu8f9oI(str);
        }
        return Unit.INSTANCE;
    }

    public static final void s8FtmDOZ(Ctz0A ctz0A) {
        ctz0A.denyCopyTextClick = false;
    }

    public static final ImageView te3k8(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.ivBackButton;
        }
        return null;
    }

    public static final HTDmd uGqEAGg(View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn()).aXYSYCVY, view.getPaddingRight(), view.getPaddingBottom());
        return insets;
    }

    public static final CollapsingToolbarLayout uwfLmJn(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.collapsingToolbar;
        }
        return null;
    }

    public static final void v7YrX3(AppBarLayout appBarLayout, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        Object animatedValue = it2.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            if (behavior != null) {
                behavior.eLbhX59K((int) fFloatValue);
            }
        }
    }

    public static final Space vod7XQu(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.spaceInScrollView;
        }
        return null;
    }

    public static final p614u3.XbU7b vxViW(final Ctz0A ctz0A) {
        return new p614u3.XbU7b(new Function2() { // from class: com.paytm.android.ebd.view.BgOcqi
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Ctz0A.h0P4LE(this.njNibPNp, ((Integer) obj).intValue(), (p614u3.MY3jR.C2276MY3jR) obj2);
            }
        }, new Function2() { // from class: com.paytm.android.ebd.view.FsJiNjAN
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Ctz0A.mJ8rD82V(this.njNibPNp, ((Integer) obj).intValue(), (p614u3.MY3jR.C2276MY3jR) obj2);
            }
        });
    }

    public static final Unit w9iRcFks(Ctz0A ctz0A, Boolean bool) {
        if (bool.booleanValue()) {
            String strYwA25jds = ctz0A.rDW7xvU().ywA25jds();
            String strEeGvX4e = ctz0A.rDW7xvU().eeGvX4e();
            String strYgu2r = ctz0A.rDW7xvU().ygu2r();
            String strRJZoEBN = ctz0A.rDW7xvU().rJZoEBN();
            String strLRish = ctz0A.rDW7xvU().lRish();
            if (strLRish == null) {
                strLRish = "";
            }
            ctz0A.mEK9Xv(strYwA25jds, strEeGvX4e, strYgu2r, strRJZoEBN, strLRish);
            ctz0A.fEcEORqe(AAnYcst.STOP_LOADING);
        }
        return Unit.INSTANCE;
    }

    public static final AppCompatImageView wt5kWWR(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.ivBankLogo;
        }
        return null;
    }

    public static final EBDTextInputLayout xDJjduz(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.bankAccountNumber;
        }
        return null;
    }

    public static final CharSequence xpUQKT(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (!charSequence.equals("")) {
            if (!new Regex("[a-zA-Z0-9 ]+").matches(charSequence.toString())) {
                return "";
            }
        }
        return charSequence;
    }

    public static final Unit yUyMZu(Ctz0A ctz0A, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ctz0A.hRM5qm3(true);
        return Unit.INSTANCE;
    }

    public static final void yhHcx(Ctz0A ctz0A, EBDTextInputLayout eBDTextInputLayout, View view) {
        ctz0A.pl75G(eBDTextInputLayout);
    }

    public static final void yxYvjLW(Ctz0A ctz0A, View view, boolean z10) {
        FragmentActivity activity = ctz0A.getActivity();
        if (activity != null && z10 && com.paytm.android.ebd.utils.JQAVH.eszJ2B0a.eLbhX59K(activity)) {
            ctz0A.emls58(true);
        }
    }

    public static final CharSequence zDOLcbc(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (!charSequence.equals("")) {
            if (!new Regex("[a-zA-Z0-9]+").matches(charSequence.toString())) {
                return "";
            }
        }
        return charSequence;
    }

    public static final EBDTextInputLayout zYSqZs0r(Ctz0A ctz0A) {
        EbdLayoutBinding ebdLayoutBinding = ctz0A.binding;
        if (ebdLayoutBinding != null) {
            return ebdLayoutBinding.ptilAccountHolderName;
        }
        return null;
    }

    public static final boolean zf8FpS1(Function0 function0, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        function0.invoke();
        return false;
    }

    public static final void zrwc2M8(final Ctz0A ctz0A, boolean z10) {
        CollapsingToolbarLayout collapsingToolbarLayoutPjQhqb;
        EditText editText;
        EditText editText2;
        EBDTextInputLayout eBDTextInputLayoutT9z87atr = ctz0A.t9z87atr();
        if (eBDTextInputLayoutT9z87atr == null || (editText2 = eBDTextInputLayoutT9z87atr.getEditText()) == null || !editText2.isFocused()) {
            EBDTextInputLayout eBDTextInputLayoutVeWbWp = ctz0A.veWbWp();
            if ((eBDTextInputLayoutVeWbWp == null || (editText = eBDTextInputLayoutVeWbWp.getEditText()) == null || !editText.isFocused()) && (collapsingToolbarLayoutPjQhqb = ctz0A.pjQhqb()) != null) {
                com.paytm.android.ebd.utils.HicDZW.f4bPf(collapsingToolbarLayoutPjQhqb, 200L, new Function0() { // from class: com.paytm.android.ebd.view.VaiTyLF
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Ctz0A.gN3IwJ(this.njNibPNp);
                    }
                });
            }
        }
    }

    public final void aDOYv() {
        ConstraintLayout constraintLayout;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        if (ebdLayoutBinding == null || (constraintLayout = ebdLayoutBinding.clSubParentContainer) == null) {
            return;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.TPlO3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ctz0A.gQPRgpV(this.njNibPNp, view);
            }
        });
    }

    public final AppCompatTextView aNX6Tlo() {
        return (AppCompatTextView) this.tvFindIfscBtn.getValue();
    }

    public final void aRmHkhV(String text, boolean isVisible, String fieldChanged) {
        EBDAnalyticsViewModel eBDAnalyticsViewModel;
        EBDAnalyticsViewModel eBDAnalyticsViewModel2;
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getReceiverNameLiveData().getValue();
        if (rfq3aa8 != null && rfq3aa8.oZ7qYn() && fieldChanged != null && (eBDAnalyticsViewModel2 = this.analyticsViewModel) != null) {
            eBDAnalyticsViewModel2.lAA5v0F(fieldChanged);
        }
        if (text == null && (eBDAnalyticsViewModel = this.analyticsViewModel) != null) {
            eBDAnalyticsViewModel.kwniG(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.k3b39g5());
        }
        EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
        p493q3.RFQ3AA8 rfq3aa9 = p493q3.RFQ3AA8.SAVE_DETAILS;
        Boolean bool = Boolean.FALSE;
        EBDViewModel.pVONR3(eBDViewModelRDW7xvU, rfq3aa9, bool, null, new Pair(bool, null), new Pair(bool, null), null, 32, null);
        rDW7xvU().lyNDS(p493q3.RFQ3AA8.RECEIVER_NAME, Boolean.valueOf(isVisible), com.paytm.android.ebd.utils.HicDZW.ceTXybVl(text), new Pair(bool, null), new Pair(bool, null), Boolean.TRUE);
        rDW7xvU().p7HVIC(false);
        EBDTextInputLayout eBDTextInputLayoutXpah1X = xpah1X();
        if (eBDTextInputLayoutXpah1X != null) {
            eBDTextInputLayoutXpah1X.setEndIconVisible(false);
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel3 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel3 != null) {
            eBDAnalyticsViewModel3.uGNMI(null);
        }
    }

    public final void aWpVMptR() {
        ImageView imageViewLgDOB = lgDOB();
        if (imageViewLgDOB != null) {
            com.paytm.android.ebd.utils.HicDZW.sgXstV(imageViewLgDOB, 0, new Function1() { // from class: com.paytm.android.ebd.view.AL02fFI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Ctz0A.yUyMZu(this.njNibPNp, (View) obj);
                }
            }, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    public final void aZBFIJk(boolean show, boolean showIfscBtn) {
        boolean z10;
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a != null) {
            eBDTextInputLayoutEQ6LSz5a.setEndIconDrawable(p760z3.Lx1jI.success_themed_v3);
            eBDTextInputLayoutEQ6LSz5a.setEndIconContentDescription(getString(p760z3.VI3TfJlk.pd_a11y_ebd_ifsc_verified));
            eBDTextInputLayoutEQ6LSz5a.setEndIconVisible(show);
        }
        androidx.lifecycle.AfGFIA showFindIfscBtn = rDW7xvU().getShowFindIfscBtn();
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getIfscLiveData().getValue();
        if (rfq3aa8 != null) {
            z10 = rfq3aa8.oZ7qYn() && showIfscBtn;
        }
        showFindIfscBtn.setValue(Boolean.valueOf(z10));
    }

    public final void b4SuACK() {
        Bundle arguments;
        String string;
        Bundle arguments2;
        String str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey(p524r4.HicDZW.KEY_PHONE)) {
            Bundle arguments4 = getArguments();
            this._phoneNumber = arguments4 != null ? arguments4.getString(p524r4.HicDZW.KEY_PHONE) : null;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && arguments5.containsKey("account_provider")) {
            Bundle arguments6 = getArguments();
            this._accountProvider = arguments6 != null ? rDW7xvU().lJEvO(arguments6) : null;
            EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
            p553s3.MY3jR mY3jR = this._accountProvider;
            eBDViewModelRDW7xvU.mHsPVeZ1(mY3jR != null ? mY3jR.ifsc : null);
            EBDViewModel eBDViewModelRDW7xvU2 = rDW7xvU();
            p553s3.MY3jR mY3jR2 = this._accountProvider;
            eBDViewModelRDW7xvU2.gQqCm(mY3jR2 != null ? mY3jR2.getDefaultIfsc() : null);
            EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
            if (eBDAnalyticsViewModel != null) {
                eBDAnalyticsViewModel.gUh8W("default_bank_default");
            }
            rDW7xvU().getAccountProvider().setValue(this._accountProvider);
            androidx.lifecycle.AfGFIA ifscApiBankName = rDW7xvU().getIfscApiBankName();
            p553s3.MY3jR mY3jR3 = this._accountProvider;
            if (mY3jR3 == null || (str = mY3jR3.accountProvider) == null) {
                str = "";
            }
            ifscApiBankName.setValue(str);
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null && arguments7.containsKey("came_from_self_acc") && (arguments2 = getArguments()) != null && arguments2.getBoolean("came_from_self_acc", false)) {
            Bundle arguments8 = getArguments();
            if (arguments8 != null && arguments8.containsKey("accountNumber")) {
                EBDViewModel eBDViewModelRDW7xvU3 = rDW7xvU();
                Bundle arguments9 = getArguments();
                eBDViewModelRDW7xvU3.vOPeUOp(arguments9 != null ? arguments9.getString("accountNumber") : null);
            }
            Bundle arguments10 = getArguments();
            if (arguments10 != null && arguments10.containsKey("ifsc_code")) {
                EBDViewModel eBDViewModelRDW7xvU4 = rDW7xvU();
                Bundle arguments11 = getArguments();
                eBDViewModelRDW7xvU4.gQqCm(arguments11 != null ? arguments11.getString("ifsc_code") : null);
                EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel2 != null) {
                    eBDAnalyticsViewModel2.gUh8W("default_bank_default");
                }
            }
        }
        Bundle arguments12 = getArguments();
        if (arguments12 == null || !arguments12.containsKey("payee_name") || (arguments = getArguments()) == null || (string = arguments.getString("payee_name", "")) == null || string.length() <= 0) {
            return;
        }
        EBDViewModel eBDViewModelRDW7xvU5 = rDW7xvU();
        Bundle arguments13 = getArguments();
        eBDViewModelRDW7xvU5.bx8pGa(arguments13 != null ? arguments13.getString("payee_name") : null);
    }

    public final void b4iD7lts() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new SFMiYa(null), 3, null);
    }

    public final void bJbjytx9() {
        EBDTextInputEditText eBDTextInputEditText;
        EBDTextInputEditText eBDTextInputEditText2;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        if (ebdLayoutBinding != null && (eBDTextInputEditText2 = ebdLayoutBinding.etReceiverName) != null) {
            eBDTextInputEditText2.setKeyListener(DigitsKeyListener.getInstance(cAStK().dUI84()));
        }
        EbdLayoutBinding ebdLayoutBinding2 = this.binding;
        if (ebdLayoutBinding2 == null || (eBDTextInputEditText = ebdLayoutBinding2.etReceiverName) == null) {
            return;
        }
        eBDTextInputEditText.setRawInputType(96);
    }

    public final void bU6Itg(p493q3.RFQ3AA8 field, boolean shouldCheckForFocus) {
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a;
        EBDTextInputLayout eBDTextInputLayoutXpah1X;
        int i10 = RFQ3AA8.eLbhX59K[field.ordinal()];
        boolean z10 = false;
        if (i10 == 1) {
            if (shouldCheckForFocus) {
                EBDTextInputLayout eBDTextInputLayoutT9z87atr = t9z87atr();
                if (eBDTextInputLayoutT9z87atr != null && eBDTextInputLayoutT9z87atr.isFocused()) {
                    z10 = true;
                }
                if (z10) {
                    return;
                }
            }
            EBDViewModel.pVONR3(rDW7xvU(), p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, null, null, new Pair(Boolean.TRUE, getString(p760z3.VI3TfJlk.mt_new_ebd_less_acc_no_digit_error_label)), new Pair(Boolean.FALSE, null), null, 38, null);
            return;
        }
        if (i10 == 2) {
            if (shouldCheckForFocus) {
                EBDTextInputLayout eBDTextInputLayoutXpah1X2 = xpah1X();
                if (eBDTextInputLayoutXpah1X2 != null && eBDTextInputLayoutXpah1X2.isFocused()) {
                    z10 = true;
                }
                if (z10) {
                    return;
                }
            }
            EBDViewModel.pVONR3(rDW7xvU(), p493q3.RFQ3AA8.BANK_NAME, null, null, new Pair(Boolean.TRUE, getString(p760z3.VI3TfJlk.mt_bank_name_empty_error)), new Pair(Boolean.FALSE, null), null, 38, null);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            if (shouldCheckForFocus && (eBDTextInputLayoutXpah1X = xpah1X()) != null && eBDTextInputLayoutXpah1X.isFocused()) {
                return;
            }
            EBDViewModel.pVONR3(rDW7xvU(), p493q3.RFQ3AA8.RECEIVER_NAME, null, null, new Pair(Boolean.TRUE, getString(p760z3.VI3TfJlk.money_transfer_receiver_name_error)), new Pair(Boolean.FALSE, null), null, 38, null);
            return;
        }
        if (shouldCheckForFocus && (eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a()) != null && eBDTextInputLayoutEQ6LSz5a.isFocused()) {
            return;
        }
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getIfscLiveData().getValue();
        if (rfq3aa8 != null ? Intrinsics.areEqual(rfq3aa8.ivfTYNl(), Boolean.TRUE) : false) {
            return;
        }
        EBDViewModel.pVONR3(rDW7xvU(), p493q3.RFQ3AA8.IFSC, null, null, new Pair(Boolean.TRUE, getString(p760z3.VI3TfJlk.mt_new_ebd_ifsc_code_error)), new Pair(Boolean.FALSE, null), null, 38, null);
    }

    public final void beUusN9Z(EditText editText) {
        InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService(InputMethodManager.class);
        if (inputMethodManager != null) {
            inputMethodManager.restartInput(editText);
        }
    }

    public final void c6hwpH(EBDTextInputLayout inputEditText) {
        Window window;
        if (Intrinsics.areEqual(cAStK().gbFHS2().getEnableKeyboard(), Boolean.TRUE)) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.setSoftInputMode(20);
            }
            ngrMjD(inputEditText);
        }
    }

    public final H3.MY3jR cAStK() {
        H3.MY3jR mY3jR = this.configStore;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    public final void cSdI7() {
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.wsnPLH();
        }
        ngrMjD(t9z87atr());
    }

    public final void ciOei64V(boolean z10) {
        this.isRequestFromClipboardFlow = z10;
    }

    public final int dNJwzjp3(int spaceAfterNumOfChar, int maxAllowedChars) {
        if (spaceAfterNumOfChar < 1 || maxAllowedChars < 1) {
            return 0;
        }
        return maxAllowedChars / spaceAfterNumOfChar;
    }

    public final void ddYrw(p493q3.AAnYcst data) {
        String strI8UtiT;
        String strLeZeY;
        String strPRC4y;
        if (data == null || getActivity() == null) {
            return;
        }
        O3.RFQ3AA8 rfq3aa8FNlKEW8 = fNlKEW8();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        Pair pair = new Pair("event_category", "to_bank_ebd");
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel == null || (strI8UtiT = eBDAnalyticsViewModel.getUserNameEntryStatus()) == null) {
            strI8UtiT = ChannelCustomType.Types.P2BK.BANK;
        }
        Pair pair2 = new Pair("event_label4", strI8UtiT);
        EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel2 == null || (strLeZeY = eBDAnalyticsViewModel2.getAccNumberEntryStatus()) == null) {
            strLeZeY = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.leZeY();
        }
        Pair pair3 = new Pair("event_label5", strLeZeY);
        EBDAnalyticsViewModel eBDAnalyticsViewModel3 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel3 == null || (strPRC4y = eBDAnalyticsViewModel3.getIfscEntryStatus()) == null) {
            strPRC4y = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.pRC4y();
        }
        O3.RFQ3AA8.MY3jR.ivfTYNl(rfq3aa8FNlKEW8, fragmentActivityRequireActivity, com.paytm.android.ebd.utils.HicDZW.bsO5Vo("to_bank_ebd", verticalId, MapsKt.mapOf(pair, pair2, pair3, new Pair("event_label6", strPRC4y))), null, false, data.aXYSYCVY(), data.osx7Pl0E(), data.eLbhX59K(), data.zDWsfFRp(), data.ivfTYNl(), data.eszJ2B0a(), 12, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void dmQvF() {
        EditText editText;
        AppCompatTextView appCompatTextViewQYChtxHu = qYChtxHu();
        if (appCompatTextViewQYChtxHu != null) {
            appCompatTextViewQYChtxHu.addTextChangedListener(new XbU7b());
        }
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a == null || (editText = eBDTextInputLayoutEQ6LSz5a.getEditText()) == null) {
            return;
        }
        editText.addTextChangedListener(new W7Cnq5());
    }

    public final void eHSR2Y6h() {
        CollapsingToolbarLayout collapsingToolbarLayout;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        ViewGroup.LayoutParams layoutParams = (ebdLayoutBinding == null || (collapsingToolbarLayout = ebdLayoutBinding.collapsingToolbar) == null) ? null : collapsingToolbarLayout.getLayoutParams();
        final AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
        com.paytm.android.ebd.utils.JQAVH.eszJ2B0a.zDWsfFRp(getActivity(), new com.paytm.android.ebd.utils.Lx1jI() { // from class: com.paytm.android.ebd.view.ZnYtB8l
            @Override // com.paytm.android.ebd.utils.Lx1jI
            public final void eszJ2B0a(boolean z10) {
                Ctz0A.loOdI(layoutParams2, this, z10);
            }
        });
    }

    public final AppCompatImageView eHqOrL0f() {
        return (AppCompatImageView) this.ivBankLogo.getValue();
    }

    public final EBDTextInputLayout eQ6LSz5a() {
        return (EBDTextInputLayout) this.ilIfsc.getValue();
    }

    public final void eQJA4mG() {
        try {
            Intent intent = new Intent(getActivity(), Class.forName(fNlKEW8().jNLC3lHE()));
            intent.putExtra(p497q7.SFMiYa.SHOW_IFSC_NEW_DESIGN, true);
            startActivityForResult(intent, 0);
            fNlKEW8().jNLC3lHE();
        } catch (ClassNotFoundException unused) {
        }
    }

    public final void emls58(boolean isKeyboardOpen) {
        Object objM429constructorimpl;
        CoordinatorLayout coordinatorLayout;
        final AppBarLayout appBarLayout;
        try {
            Result.Companion companion = Result.INSTANCE;
            EbdLayoutBinding ebdLayoutBinding = this.binding;
            if (ebdLayoutBinding != null && (coordinatorLayout = ebdLayoutBinding.nsvParent) != null && ebdLayoutBinding != null && (appBarLayout = ebdLayoutBinding.toolbarContainer) != null) {
                if (isKeyboardOpen) {
                    Rect rect = new Rect();
                    coordinatorLayout.getWindowVisibleDisplayFrame(rect);
                    int height = coordinatorLayout.getRootView().getHeight();
                    int i10 = height - rect.bottom;
                    View viewFindFocus = coordinatorLayout.findFocus();
                    if (viewFindFocus instanceof EditText) {
                        int[] iArr = new int[2];
                        ((EditText) viewFindFocus).getLocationOnScreen(iArr);
                        int height2 = (((iArr[1] + ((EditText) viewFindFocus).getHeight()) + i10) + ViewUtils.convertDpToPixel(36.0f, requireContext())) - height;
                        if (height2 > 0) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((-appBarLayout.getTotalScrollRange()) * height2) / i10);
                            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.ebd.view.PNhZ1c
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    Ctz0A.v7YrX3(appBarLayout, valueAnimator);
                                }
                            });
                            valueAnimatorOfFloat.setDuration(200L);
                            valueAnimatorOfFloat.start();
                        }
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                    AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                    if (behavior != null) {
                        behavior.eLbhX59K(0);
                    }
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            Toast.makeText(getActivity(), "error: " + thM432exceptionOrNullimpl.getMessage(), 0).show();
        }
    }

    public final JSONObject f5ULtAb() {
        try {
            String strOsx7Pl0E = cAStK().osx7Pl0E();
            Object objNextValue = new JSONTokener(strOsx7Pl0E != null ? new Regex("\\s+").replace(strOsx7Pl0E, " ") : null).nextValue();
            Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objNextValue;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "getAccNosCopyPasteValuesFromGTM()";
            }
            o1ATe(localizedMessage);
            return null;
        }
    }

    public final void f90vzB() {
        rDW7xvU().getIfscApiBankName().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: com.paytm.android.ebd.view.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.rtIwDL(this.njNibPNp, (String) obj);
            }
        }));
        com.paytm.android.ebd.utils.SFMiYa copyPasteBannerVisibility = rDW7xvU().getCopyPasteBannerVisibility();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        copyPasteBannerVisibility.observe(viewLifecycleOwner, new VVpVRy(new Function1() { // from class: com.paytm.android.ebd.view.B7egvu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.q5Y9H(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }));
    }

    public final void fEcEORqe(AAnYcst state) {
        AXWzg4r aXWzg4r;
        AXWzg4r aXWzg4r2;
        this.currentFormState = state;
        state.name();
        SpannableStringBuilder spannableStringBuilderDUI84 = null;
        switch (RFQ3AA8.eszJ2B0a[state.ordinal()]) {
            case 1:
                rDW7xvU().jbLylZb7(true, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME);
                return;
            case 2:
                rDW7xvU().jbLylZb7(true, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME);
                return;
            case 3:
                EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
                p493q3.RFQ3AA8 rfq3aa8 = p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER;
                p493q3.RFQ3AA8 rfq3aa9 = p493q3.RFQ3AA8.BANK_NAME;
                eBDViewModelRDW7xvU.jbLylZb7(true, rfq3aa8, rfq3aa9, p493q3.RFQ3AA8.IFSC);
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = Boolean.FALSE;
                EBDViewModel.pVONR3(eBDViewModelRDW7xvU, rfq3aa9, bool, null, new Pair(bool2, null), new Pair(bool2, null), null, 36, null);
                eBDViewModelRDW7xvU.getShowFindIfscBtn().setValue(bool);
                return;
            case 4:
                EBDViewModel eBDViewModelRDW7xvU2 = rDW7xvU();
                p493q3.RFQ3AA8 rfq3aa10 = p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER;
                p493q3.RFQ3AA8 rfq3aa11 = p493q3.RFQ3AA8.BANK_NAME;
                eBDViewModelRDW7xvU2.jbLylZb7(true, rfq3aa10, rfq3aa11);
                androidx.lifecycle.AfGFIA showFindIfscBtn = eBDViewModelRDW7xvU2.getShowFindIfscBtn();
                Boolean bool3 = Boolean.FALSE;
                showFindIfscBtn.setValue(bool3);
                Boolean bool4 = Boolean.TRUE;
                Pair pair = new Pair(bool3, null);
                Context context = getContext();
                if (context != null) {
                    String string = getString(p760z3.VI3TfJlk.mt_ebd_bank_name_helper_msg);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    spannableStringBuilderDUI84 = com.paytm.android.ebd.utils.HicDZW.dUI84(string, p760z3.Lx1jI.success_themed_v3, context, null, 8, null);
                }
                EBDViewModel.pVONR3(eBDViewModelRDW7xvU2, rfq3aa11, bool4, null, pair, new Pair(bool4, spannableStringBuilderDUI84), null, 36, null);
                return;
            case 5:
            case 6:
                EBDViewModel eBDViewModelRDW7xvU3 = rDW7xvU();
                p493q3.RFQ3AA8 rfq3aa12 = p493q3.RFQ3AA8.RECEIVER_NAME;
                Boolean bool5 = Boolean.TRUE;
                Boolean bool6 = Boolean.FALSE;
                Pair pair2 = new Pair(bool6, null);
                int i10 = p760z3.VI3TfJlk.mt_ebd_account_holder_name_helper_verified;
                EBDViewModel.pVONR3(eBDViewModelRDW7xvU3, rfq3aa12, bool5, null, pair2, new Pair(bool5, new SpannableStringBuilder(getString(i10))), Boolean.valueOf(state == AAnYcst.RECEIVER_NAME_FETCHED_EDITABLE), 4, null);
                EBDViewModel.pVONR3(eBDViewModelRDW7xvU3, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, bool5, null, new Pair(bool6, null), new Pair(bool6, null), null, 36, null);
                EBDTextInputLayout eBDTextInputLayoutXpah1X = xpah1X();
                if (eBDTextInputLayoutXpah1X != null) {
                    eBDTextInputLayoutXpah1X.setEndIconDrawable(p760z3.Lx1jI.badge_check_themed_v3);
                    eBDTextInputLayoutXpah1X.setEndIconVisible(true);
                    eBDTextInputLayoutXpah1X.setEndIconContentDescription(getString(i10));
                    return;
                }
                return;
            case 7:
                EBDViewModel eBDViewModelRDW7xvU4 = rDW7xvU();
                p493q3.RFQ3AA8 rfq3aa13 = p493q3.RFQ3AA8.RECEIVER_NAME;
                Boolean bool7 = Boolean.TRUE;
                Boolean bool8 = Boolean.FALSE;
                EBDViewModel.pVONR3(eBDViewModelRDW7xvU4, rfq3aa13, bool7, null, new Pair(bool8, null), new Pair(bool8, null), bool7, 4, null);
                EBDViewModel.pVONR3(rDW7xvU(), p493q3.RFQ3AA8.SAVE_DETAILS, bool8, "", new Pair(bool8, null), new Pair(bool8, null), null, 32, null);
                if (!this.userNameFetchedInClipboardFlow) {
                    ngrMjD(xpah1X());
                }
                EBDTextInputLayout eBDTextInputLayoutXpah1X2 = xpah1X();
                if (eBDTextInputLayoutXpah1X2 != null) {
                    eBDTextInputLayoutXpah1X2.setEndIconVisible(false);
                    return;
                }
                return;
            case 8:
                rDW7xvU().getShowLoader().setValue(Boolean.TRUE);
                return;
            case 9:
                rDW7xvU().getShowLoader().setValue(Boolean.FALSE);
                return;
            case 10:
                this.allowKeyboardOpen.setValue(Boolean.FALSE);
                com.paytm.android.ebd.utils.HicDZW.eTQUrp(this);
                IDClkQ0 iDClkQ0 = this.showConfirmBottonSheetJob;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                this.showConfirmBottonSheetJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new VI3TfJlk(null), 3, null);
                this.allowKeyboardOpen.setValue(Boolean.TRUE);
                return;
            case 11:
                if (!ydGOtm8() || (aXWzg4r = this.confirmBSFragment) == null || aXWzg4r == null || !aXWzg4r.isAdded() || (aXWzg4r2 = this.confirmBSFragment) == null) {
                    return;
                }
                aXWzg4r2.dismiss();
                return;
            case 12:
                rDW7xvU().jbLylZb7(true, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME);
                return;
            case 13:
                rDW7xvU().jbLylZb7(true, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME, p493q3.RFQ3AA8.IFSC);
                rDW7xvU().getShowBankNameAndOptions().setValue(Boolean.TRUE);
                return;
            case 14:
                rDW7xvU().jbLylZb7(true, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME, p493q3.RFQ3AA8.IFSC);
                rDW7xvU().getShowBankNameAndOptions().setValue(Boolean.TRUE);
                return;
            case 15:
                rDW7xvU().jbLylZb7(true, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void fHcjTPEy() {
        LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        ConstraintLayout constraintLayout = (ebdLayoutBinding == null || (layoutEbdCopiedTextBinding = ebdLayoutBinding.tvCopiedText) == null) ? null : layoutEbdCopiedTextBinding.clCopyPasteAnim;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), p760z3.W7Cnq5.ebd_anim_slide_down);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        animationLoadAnimation.setFillAfter(true);
        if (constraintLayout != null) {
            constraintLayout.startAnimation(animationLoadAnimation);
        }
        animationLoadAnimation.setAnimationListener(new N1vNRFSd(constraintLayout));
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst
    public void fhuc3(MPCChatChannel chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        rDW7xvU().mVyDwN(chatChannel);
    }

    public final void fmcFfo9() {
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.pRC4y();
        }
        if (!p497q7.LNd998w.dhljW(getContext())) {
            fNlKEW8().zlPyDfl(getActivity());
        } else {
            fEcEORqe(AAnYcst.LOADING);
            rDW7xvU().vtWRdB6();
        }
    }

    public final void frcMSIWS() {
        CollapsingToolbarLayout collapsingToolbarLayout;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        ViewGroup.LayoutParams layoutParams = (ebdLayoutBinding == null || (collapsingToolbarLayout = ebdLayoutBinding.collapsingToolbar) == null) ? null : collapsingToolbarLayout.getLayoutParams();
        AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
        IDClkQ0 iDClkQ0 = this.scrollJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.scrollJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(layoutParams2, null), 3, null);
    }

    public final void gVPJ4() {
        getChildFragmentManager().ueK9oLv("MtEBDConfirmBottomSheetFragmentResultAPI", getViewLifecycleOwner(), new androidx.fragment.app.RNKsLmd() { // from class: com.paytm.android.ebd.view.ZTkvew3
            @Override // androidx.fragment.app.RNKsLmd
            public final void eszJ2B0a(String str, Bundle bundle) {
                Ctz0A.bdisc7a(this.eszJ2B0a, str, bundle);
            }
        });
    }

    @Override // p493q3.MY3jR
    public void gbFHS2(String bankPayload) {
        Intrinsics.checkNotNullParameter(bankPayload, "bankPayload");
        p553s3.MY3jR mY3jRAXYSYCVY = p553s3.MY3jR.INSTANCE.aXYSYCVY(bankPayload);
        if (mY3jRAXYSYCVY == null) {
            o1ATe("onBankSelectedFromH5 malformed or empty bank payload");
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new HicDZW(mY3jRAXYSYCVY, null), 3, null);
        }
    }

    public final void gkH7cc5() {
        if (new Date().getTime() - this.changeBtnlastClickTimestamp < SFConstants.SF_INFO_BAR_SWITCHING_DELAY) {
            return;
        }
        this.changeBtnlastClickTimestamp = new Date().getTime();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new JQAVH(null), 3, null);
    }

    public final void hRM5qm3(boolean finishActivity) {
        FragmentActivity activity;
        com.paytm.android.ebd.utils.HicDZW.eTQUrp(this);
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.hOufK();
        }
        if (!finishActivity || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public final void hjl7J() {
        EditText editText;
        EditText editText2;
        EBDTextInputLayout eBDTextInputLayoutT9z87atr = t9z87atr();
        if (eBDTextInputLayoutT9z87atr != null && (editText2 = eBDTextInputLayoutT9z87atr.getEditText()) != null) {
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.ebd.view.Kuh1mAB7
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    Ctz0A.fXhhr6w(this.njNibPNp, view, z10);
                }
            });
        }
        final EBDTextInputLayout eBDTextInputLayoutT9z87atr2 = t9z87atr();
        if (eBDTextInputLayoutT9z87atr2 != null) {
            eBDTextInputLayoutT9z87atr2.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.ECK8f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ctz0A.yhHcx(this.njNibPNp, eBDTextInputLayoutT9z87atr2, view);
                }
            });
        }
        EBDTextInputLayout eBDTextInputLayoutT9z87atr3 = t9z87atr();
        if (eBDTextInputLayoutT9z87atr3 == null || (editText = eBDTextInputLayoutT9z87atr3.getEditText()) == null) {
            return;
        }
        editText.addTextChangedListener(new LNd998w());
    }

    public final void hza9qIC(boolean z10) {
        this.denyCopyTextClick = z10;
    }

    public final JSONObject i73tA() {
        try {
            String strBsO5Vo = cAStK().bsO5Vo();
            Object objNextValue = new JSONTokener(strBsO5Vo != null ? new Regex("\\s+").replace(strBsO5Vo, " ") : null).nextValue();
            Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objNextValue;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "getEbdFindIfscH5PageValuesFromGTM()";
            }
            o1ATe(localizedMessage);
            return null;
        }
    }

    public final void iONTfh() {
        EditText editText;
        EBDTextInputLayout eBDTextInputLayoutXpah1X = xpah1X();
        if (eBDTextInputLayoutXpah1X == null || (editText = eBDTextInputLayoutXpah1X.getEditText()) == null) {
            return;
        }
        editText.addTextChangedListener(new Bv3FS());
    }

    public final void iexOGLAG() {
        LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding;
        final NestedScrollView nestedScrollView;
        TextView textView;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        if (ebdLayoutBinding == null || (layoutEbdCopiedTextBinding = ebdLayoutBinding.tvCopiedText) == null || (nestedScrollView = layoutEbdCopiedTextBinding.svShowCopiedText) == null || ebdLayoutBinding == null || layoutEbdCopiedTextBinding == null || (textView = layoutEbdCopiedTextBinding.tvShowCopiedText) == null) {
            return;
        }
        View childAt = nestedScrollView.getChildAt(0);
        if ((childAt != null ? RangesKt.coerceAtLeast(childAt.getHeight() - nestedScrollView.getHeight(), 0) : 0) > 0) {
            final Function0 function0 = new Function0() { // from class: com.paytm.android.ebd.view.Q5YIo
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Ctz0A.mMVNn(nestedScrollView);
                }
            };
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.ebd.view.CuakH3s9
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return Ctz0A.pgvA2PRh(function0, view, motionEvent);
                }
            });
            nestedScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.ebd.view.IJQvNt
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return Ctz0A.zf8FpS1(function0, view, motionEvent);
                }
            });
        }
    }

    @Override // com.paytm.android.ebd.view.XbU7b
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().jdF33N(this);
    }

    public final void izL1tQ93(boolean isVisible) {
        if (rDW7xvU().getIsRecentVisibilityEventInvoked()) {
            return;
        }
        rDW7xvU().ovlLw(true);
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.kHUok5hr(isVisible);
        }
    }

    public final void izYke(boolean isAutoDetected, boolean isFromTextBox) {
        IDClkQ0 iDClkQ0;
        this.allowKeyboardOpen.setValue(Boolean.FALSE);
        lZ5kd("click allow - false");
        com.paytm.android.ebd.utils.HicDZW.eTQUrp(this);
        PGzD6265 pGzD6265 = this.copyPasteBottomSheet;
        if ((pGzD6265 != null && pGzD6265 != null && pGzD6265.isVisible()) || ((iDClkQ0 = this.showCopyPasteBottomSheetJob) != null && iDClkQ0.isActive())) {
            this.allowKeyboardOpen.setValue(Boolean.TRUE);
            return;
        }
        if (!isAutoDetected && !isFromTextBox) {
            rDW7xvU().getCopiedTextBs().setValue("");
        } else if (isFromTextBox) {
            rDW7xvU().getCopiedTextBs().setValue(String.valueOf(rDW7xvU().getCopiedTextFormatted().getValue()));
        }
        IDClkQ0 iDClkQ1 = this.showCopyPasteBottomSheetJob;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        this.showCopyPasteBottomSheetJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new O5Z56VT6(isAutoDetected, null), 3, null);
        this.allowKeyboardOpen.setValue(Boolean.TRUE);
        lZ5kd("click allow - true");
    }

    public final void kJtkA() {
        rDW7xvU().getOpenEASScreenLiveData().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: com.paytm.android.ebd.view.Db8eU7XV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.w9iRcFks(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void lKnpM7O() {
        if (this.currentFormState == AAnYcst.INITIAL_STATE) {
            ngrMjD(t9z87atr());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.paytm.android.ebd.view.ROakya
            @Override // java.lang.Runnable
            public final void run() {
                Ctz0A.gwhB7FAW(this.njNibPNp);
            }
        }, 500L);
    }

    public final void lWM5n() {
        rDW7xvU().kD6QDVn().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: com.paytm.android.ebd.view.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.gKMtu(this.njNibPNp, (p493q3.N1vNRFSd) obj);
            }
        }));
    }

    public final ImageView lgDOB() {
        return (ImageView) this.ivBackBtn.getValue();
    }

    public final void m8HD8Uh() {
        FragmentActivity activity = getActivity();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.paytm.android.ebd.utils.JQAVH.ivfTYNl(activity, viewLifecycleOwner, new com.paytm.android.ebd.utils.Lx1jI() { // from class: com.paytm.android.ebd.view.QChIE25g
            @Override // com.paytm.android.ebd.utils.Lx1jI
            public final void eszJ2B0a(boolean z10) {
                Ctz0A.zrwc2M8(this.eszJ2B0a, z10);
            }
        });
    }

    public final void mCGnzV2j(p553s3.MY3jR accountProviderFromArgs) {
        this._accountProvider = accountProviderFromArgs;
        oLd0jsRV(this, null, false, !Intrinsics.areEqual(accountProviderFromArgs != null ? accountProviderFromArgs.accountProvider : null, rDW7xvU().rJZoEBN()) ? "bank" : null, 3, null);
        EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
        androidx.lifecycle.AfGFIA isDefaultIfscFlow = eBDViewModelRDW7xvU.getIsDefaultIfscFlow();
        String defaultIfsc = accountProviderFromArgs.getDefaultIfsc();
        isDefaultIfscFlow.setValue(Boolean.valueOf(!(defaultIfsc == null || defaultIfsc.length() == 0)));
        eBDViewModelRDW7xvU.mHsPVeZ1(accountProviderFromArgs.ifsc);
        eBDViewModelRDW7xvU.gQqCm(accountProviderFromArgs.getDefaultIfsc());
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.gUh8W("default_bank_default");
        }
        eBDViewModelRDW7xvU.getAccountProvider().setValue(accountProviderFromArgs);
        eBDViewModelRDW7xvU.iu8f9oI(accountProviderFromArgs.accountProvider);
        rDW7xvU().getIfscApiBankName().setValue(accountProviderFromArgs.accountProvider);
        EBDViewModel.f65E22u(eBDViewModelRDW7xvU, null, false, 2, null);
        fNlKEW8().baBvqf(eHqOrL0f(), accountProviderFromArgs.bankLogoUrl, getContext(), "/mt_p2p_bank_ac_transfer");
        boolean z10 = com.paytm.android.ebd.utils.HicDZW.ceTXybVl(accountProviderFromArgs.accountProvider).length() > 0;
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getBankNameLiveData().getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.uYRSwDm(z10 ? getString(p760z3.VI3TfJlk.mt_ebd_bank_name) : getString(p760z3.VI3TfJlk.mt_ebd_bank_name_ifsc));
        }
        rDW7xvU().getShowBankNameAndOptions().setValue(Boolean.valueOf(z10));
        p553s3.MY3jR mY3jR = this._accountProvider;
        String defaultIfsc2 = mY3jR != null ? mY3jR.getDefaultIfsc() : null;
        if (defaultIfsc2 == null || defaultIfsc2.length() == 0) {
            EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
            if (eBDAnalyticsViewModel2 != null) {
                eBDAnalyticsViewModel2.kYt7w(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.eS7gMnr());
            }
            fEcEORqe(AAnYcst.BANK_REQUIRE_IFSC);
            aZBFIJk(false, true);
            if (rDW7xvU().eeGvX4e().length() < 6) {
                ngrMjD(t9z87atr());
                return;
            } else {
                ngrMjD(eQ6LSz5a());
                return;
            }
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel3 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel3 != null) {
            eBDAnalyticsViewModel3.kYt7w(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.leZeY());
        }
        fEcEORqe(AAnYcst.BANK_DOES_NOT_REQUIRE_IFSC);
        aZBFIJk(false, false);
        EBDViewModel eBDViewModelRDW7xvU2 = rDW7xvU();
        p493q3.RFQ3AA8 rfq3aa9 = p493q3.RFQ3AA8.IFSC;
        Boolean bool = Boolean.FALSE;
        EBDViewModel.pVONR3(eBDViewModelRDW7xvU2, rfq3aa9, bool, null, new Pair(bool, null), new Pair(bool, null), null, 36, null);
        if (rDW7xvU().eeGvX4e().length() >= 6) {
            vxfwH(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.kuaYnerb());
        } else {
            ngrMjD(t9z87atr());
        }
    }

    public final void mEK9Xv(String name, String accountNumber, String ifsc, String bankName, String accRefId) {
        p493q3.AAnYcst aAnYcst = new p493q3.AAnYcst(accountNumber, name, bankName, ifsc, null, accRefId);
        o1ATe("starting EAS from EBD v2");
        odvXYK9(aAnYcst);
    }

    public final void mr1fTNK() {
        String strEImdmIyv;
        String str = "";
        if (this.enableClipboardFunctionality) {
            lZ5kd("checking for clipboarddata");
            androidx.lifecycle.AfGFIA copiedTextBs = rDW7xvU().getCopiedTextBs();
            try {
                strEImdmIyv = com.paytm.android.ebd.utils.HicDZW.eImdmIyv(getActivity());
            } catch (Exception unused) {
                lZ5kd("exception while getting text from clipboard");
                strEImdmIyv = "";
            }
            copiedTextBs.setValue(strEImdmIyv);
            lZ5kd("copied text -  " + rDW7xvU().getCopiedTextBs().getValue());
            String strOyaOvpOs = com.paytm.android.ebd.utils.HicDZW.oyaOvpOs(String.valueOf(rDW7xvU().getCopiedTextBs().getValue()));
            String strC1pvtY = com.paytm.android.ebd.utils.HicDZW.c1pvtY(String.valueOf(rDW7xvU().getCopiedTextBs().getValue()));
            if (!Intrinsics.areEqual(strOyaOvpOs, strC1pvtY) && (StringsKt.isBlank(strC1pvtY) || !StringsKt.contains$default((CharSequence) strOyaOvpOs, (CharSequence) strC1pvtY, false, 2, (Object) null))) {
                str = strOyaOvpOs;
            }
            if (!StringsKt.isBlank(str) && !StringsKt.isBlank(strC1pvtY)) {
                izYke(true, false);
                EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    eBDAnalyticsViewModel.lJEvO(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.p5ixf7A());
                }
                EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel2 != null) {
                    eBDAnalyticsViewModel2.hdY4U1I(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iqeJCB());
                }
                EBDAnalyticsViewModel eBDAnalyticsViewModel3 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel3 != null) {
                    eBDAnalyticsViewModel3.bbHLTg0();
                    return;
                }
                return;
            }
            if (!StringsKt.isBlank(str)) {
                EBDAnalyticsViewModel eBDAnalyticsViewModel4 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel4 != null) {
                    eBDAnalyticsViewModel4.hdY4U1I(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.pe41HzYS());
                    return;
                }
                return;
            }
            if (StringsKt.isBlank(strC1pvtY)) {
                EBDAnalyticsViewModel eBDAnalyticsViewModel5 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel5 != null) {
                    eBDAnalyticsViewModel5.hdY4U1I(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.tF6en9aP());
                    return;
                }
                return;
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel6 = this.analyticsViewModel;
            if (eBDAnalyticsViewModel6 != null) {
                eBDAnalyticsViewModel6.hdY4U1I(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.yRR2N());
            }
        }
    }

    public final void n2ENTW() {
        rDW7xvU().aJzbOa5L().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: com.paytm.android.ebd.view.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.qIu9rR4o(this.njNibPNp, (p493q3.N1vNRFSd) obj);
            }
        }));
    }

    public final void ngrMjD(EBDTextInputLayout view) {
        if (Intrinsics.areEqual(this.allowKeyboardOpen.getValue(), Boolean.TRUE)) {
            com.paytm.android.ebd.utils.HicDZW.rrOpSI(view != null ? view.getEditText() : null, getActivity());
        }
    }

    public final void o1ATe(String customMessage) {
        Context context = getContext();
        if (context != null) {
            O3.RFQ3AA8.MY3jR.aXYSYCVY(fNlKEW8(), context, customMessage, "mt_p2p_ebd_bank", "new_ebd_flow", null, 16, null);
        }
    }

    public final void o4gzeD() {
        IDClkQ0 iDClkQ0 = this.proceedBtntJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.proceedBtntJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new Lx1jI(null), 3, null);
    }

    public final void oOerG9Fl() {
        if (this.denyCopyTextClick) {
            return;
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.lJEvO(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.bbHLTg0());
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel2 != null) {
            eBDAnalyticsViewModel2.bbHLTg0();
        }
        izYke(false, true);
    }

    public final void oc8Tbfa(p553s3.MY3jR provider) {
        EditText editText;
        String strResolvedFullIfscCode = provider.resolvedFullIfscCode();
        if (strResolvedFullIfscCode == null) {
            mCGnzV2j(provider);
            return;
        }
        this._accountProvider = null;
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.kYt7w(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.qTUhfZ());
        }
        EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
        androidx.lifecycle.AfGFIA isDefaultIfscFlow = eBDViewModelRDW7xvU.getIsDefaultIfscFlow();
        Boolean bool = Boolean.FALSE;
        isDefaultIfscFlow.setValue(bool);
        String strSubstring = strResolvedFullIfscCode.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        eBDViewModelRDW7xvU.mHsPVeZ1(strSubstring);
        eBDViewModelRDW7xvU.gQqCm(strResolvedFullIfscCode);
        EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel2 != null) {
            eBDAnalyticsViewModel2.gUh8W(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.owktvLvb());
        }
        eBDViewModelRDW7xvU.getAccountProvider().setValue(null);
        eBDViewModelRDW7xvU.iu8f9oI(provider.accountProvider);
        EBDViewModel.f65E22u(eBDViewModelRDW7xvU, null, false, 2, null);
        eBDViewModelRDW7xvU.gSaZIdj(provider.branch);
        eBDViewModelRDW7xvU.getIfscApiBankName().setValue(provider.accountProvider);
        boolean z10 = com.paytm.android.ebd.utils.HicDZW.ceTXybVl(provider.accountProvider).length() > 0;
        fNlKEW8().baBvqf(eHqOrL0f(), provider.bankLogoUrl, getContext(), "/mt_p2p_bank_ac_transfer");
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) eBDViewModelRDW7xvU.getBankNameLiveData().getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.uYRSwDm(z10 ? getString(p760z3.VI3TfJlk.mt_ebd_bank_name) : getString(p760z3.VI3TfJlk.mt_ebd_bank_name_ifsc));
        }
        eBDViewModelRDW7xvU.getShowBankNameAndOptions().setValue(Boolean.valueOf(z10));
        fEcEORqe(AAnYcst.BANK_REQUIRE_IFSC);
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a != null && (editText = eBDTextInputLayoutEQ6LSz5a.getEditText()) != null) {
            editText.setText(strResolvedFullIfscCode);
        }
        EBDViewModel eBDViewModelRDW7xvU2 = rDW7xvU();
        p493q3.RFQ3AA8 rfq3aa9 = p493q3.RFQ3AA8.BANK_NAME;
        Boolean bool2 = Boolean.TRUE;
        EBDViewModel.pVONR3(eBDViewModelRDW7xvU2, rfq3aa9, bool2, null, new Pair(bool, null), new Pair(bool, null), null, 36, null);
        EBDViewModel.pVONR3(rDW7xvU(), p493q3.RFQ3AA8.IFSC, bool2, null, new Pair(bool, null), new Pair(bool, null), null, 36, null);
        if (rDW7xvU().rJf1uA1G(rDW7xvU().getIfscLabel())) {
            rDW7xvU().bxY7oY();
        } else {
            String string = getString(p760z3.VI3TfJlk.mt_ebd_please_enter_ifsc_belongs_to, rDW7xvU().getIfscApiBankName().getValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            rDW7xvU().puVo4fuE(string);
            rDW7xvU().vX83xAS8(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fxjjp3L());
        }
        aZBFIJk(true, false);
        if (rDW7xvU().eeGvX4e().length() >= 6) {
            vxfwH(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iH2Sq1o7());
        } else {
            ngrMjD(t9z87atr());
        }
    }

    public final void odvXYK9(p493q3.AAnYcst data) {
        lZ5kd("navigateToMoneyTransferEASScreen()");
        lZ5kd("start openEnterAmountScreen()");
        ddYrw(data);
    }

    /* JADX INFO: renamed from: ofGNXQ6U, reason: from getter */
    public final androidx.lifecycle.AfGFIA getAllowKeyboardOpen() {
        return this.allowKeyboardOpen;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String strYgu2r;
        Objects.toString(data);
        if (resultCode == -1) {
            if (requestCode == 0) {
                this.isReturnedFromIfscFlag = true;
                rDW7xvU().eeLOeo0r();
                rDW7xvU().getIsValidIfscAndAccountFlow().setValue(Boolean.FALSE);
                EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
                if (eBDAnalyticsViewModel != null) {
                    eBDAnalyticsViewModel.lRish();
                }
                if (data != null) {
                    rDW7xvU().gQqCm(data.getStringExtra("intent_extra_ifsc_code"));
                    rDW7xvU().getIfscApiBankName().setValue(data.getStringExtra("intent_extra_bank_name"));
                    return;
                }
                return;
            }
            if (requestCode == 80) {
                EBDViewModel.gW1Jxr(rDW7xvU(), rDW7xvU().eeGvX4e(), null, 2, null);
                return;
            }
            if (requestCode == 2010) {
                rDW7xvU().vOPeUOp(data != null ? data.getStringExtra("accountNumber") : null);
                rDW7xvU().gQqCm(data != null ? data.getStringExtra("ifsc_code") : null);
                return;
            }
            if (requestCode != 3000) {
                return;
            }
            com.paytm.android.ebd.utils.HicDZW.eTQUrp(this);
            if (Intrinsics.areEqual(rDW7xvU().getIsValidIfscAndAccountFlow().getValue(), Boolean.TRUE)) {
                this.fieldChangedFlag = com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fDw2PHn();
            }
            p553s3.MY3jR mY3jRM8rcW6 = data != null ? rDW7xvU().m8rcW6(data) : null;
            BankIfscDetails bankIfscDetailsNTsRtF9 = data != null ? rDW7xvU().nTsRtF9(data) : null;
            if (mY3jRM8rcW6 != null) {
                mCGnzV2j(mY3jRM8rcW6);
                return;
            }
            if (bankIfscDetailsNTsRtF9 != null) {
                EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel2 != null) {
                    eBDAnalyticsViewModel2.kYt7w(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.qTUhfZ());
                }
                EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
                eBDViewModelRDW7xvU.getIsDefaultIfscFlow().setValue(Boolean.FALSE);
                String strSubstring = bankIfscDetailsNTsRtF9.getIfscCode().substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                eBDViewModelRDW7xvU.mHsPVeZ1(strSubstring);
                eBDViewModelRDW7xvU.gQqCm(bankIfscDetailsNTsRtF9.getIfscCode());
                EBDAnalyticsViewModel eBDAnalyticsViewModel3 = this.analyticsViewModel;
                if (eBDAnalyticsViewModel3 != null) {
                    eBDAnalyticsViewModel3.gUh8W(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.owktvLvb());
                }
                eBDViewModelRDW7xvU.getAccountProvider().setValue(null);
                eBDViewModelRDW7xvU.iu8f9oI(bankIfscDetailsNTsRtF9.getBankName());
                EBDViewModel.f65E22u(eBDViewModelRDW7xvU, null, false, 2, null);
                eBDViewModelRDW7xvU.gSaZIdj(bankIfscDetailsNTsRtF9.getBranch());
                eBDViewModelRDW7xvU.getIfscApiBankName().setValue(bankIfscDetailsNTsRtF9.getBankName());
                boolean z10 = com.paytm.android.ebd.utils.HicDZW.ceTXybVl(bankIfscDetailsNTsRtF9.getBankName()).length() > 0;
                fNlKEW8().baBvqf(eHqOrL0f(), bankIfscDetailsNTsRtF9.getBankLogoUrl(), getContext(), "/mt_p2p_bank_ac_transfer");
                EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getBankNameLiveData().getValue();
                if (rfq3aa8 != null) {
                    rfq3aa8.uYRSwDm(z10 ? getString(p760z3.VI3TfJlk.mt_ebd_bank_name) : getString(p760z3.VI3TfJlk.mt_ebd_bank_name_ifsc));
                }
                rDW7xvU().getShowBankNameAndOptions().setValue(Boolean.valueOf(z10));
                String strYgu2r2 = eBDViewModelRDW7xvU.ygu2r();
                boolean z11 = (strYgu2r2 == null || strYgu2r2.length() == 0 || (strYgu2r = eBDViewModelRDW7xvU.ygu2r()) == null || strYgu2r.length() != 11) ? false : true;
                fEcEORqe(AAnYcst.BANK_REQUIRE_IFSC);
                if (!z11) {
                    EBDAnalyticsViewModel eBDAnalyticsViewModel4 = this.analyticsViewModel;
                    if (eBDAnalyticsViewModel4 != null) {
                        eBDAnalyticsViewModel4.kYt7w(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.eS7gMnr());
                    }
                    aZBFIJk(false, true);
                    if (rDW7xvU().eeGvX4e().length() >= 6) {
                        ngrMjD(eQ6LSz5a());
                        return;
                    } else {
                        ngrMjD(t9z87atr());
                        return;
                    }
                }
                if (rDW7xvU().rJf1uA1G(rDW7xvU().getIfscLabel())) {
                    rDW7xvU().bxY7oY();
                } else {
                    String string = getString(p760z3.VI3TfJlk.mt_ebd_please_enter_ifsc_belongs_to, rDW7xvU().getIfscApiBankName().getValue());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    rDW7xvU().puVo4fuE(string);
                    rDW7xvU().vX83xAS8(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.fxjjp3L());
                }
                aZBFIJk(true, false);
                if (rDW7xvU().eeGvX4e().length() >= 6) {
                    vxfwH(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iH2Sq1o7());
                } else {
                    ngrMjD(t9z87atr());
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b4SuACK();
        fNlKEW8().oFBLnx7(this);
        fNlKEW8().aB0u11(this);
        this.enableClipboardFunctionality = fNlKEW8().pGHyP("mt_enable_ebd_clipboard_tpap");
        rDW7xvU().getShowFindIfscGtm().setValue(Boolean.valueOf(cAStK().gA0EO()));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding;
        NestedScrollView nestedScrollView;
        ViewTreeObserver viewTreeObserver;
        LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding2;
        NestedScrollView nestedScrollView2;
        ViewTreeObserver viewTreeObserver2;
        LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding3;
        NestedScrollView nestedScrollView3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EbdLayoutBinding ebdLayoutBinding = (EbdLayoutBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, p760z3.VVpVRy.ebd_layout, container, false);
        this.binding = ebdLayoutBinding;
        if (ebdLayoutBinding != null) {
            androidx.core.view.B7egvu.oG3PNj(ebdLayoutBinding.toolbarRootContainer, new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.ebd.view.ItX6BnZf
                @Override // androidx.core.view.RNKsLmd
                public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                    return Ctz0A.uGqEAGg(view, hTDmd);
                }
            });
        }
        EbdLayoutBinding ebdLayoutBinding2 = this.binding;
        if (ebdLayoutBinding2 != null) {
            ebdLayoutBinding2.setViewModel(rDW7xvU());
        }
        EbdLayoutBinding ebdLayoutBinding3 = this.binding;
        if (ebdLayoutBinding3 != null) {
            ebdLayoutBinding3.setFragment(this);
        }
        EbdLayoutBinding ebdLayoutBinding4 = this.binding;
        if (ebdLayoutBinding4 != null) {
            ebdLayoutBinding4.setLifecycleOwner(this);
        }
        EbdLayoutBinding ebdLayoutBinding5 = this.binding;
        if (ebdLayoutBinding5 != null && (layoutEbdCopiedTextBinding3 = ebdLayoutBinding5.tvCopiedText) != null && (nestedScrollView3 = layoutEbdCopiedTextBinding3.svShowCopiedText) != null) {
            androidx.core.view.B7egvu.rE2D9ww(nestedScrollView3, false);
        }
        EbdLayoutBinding ebdLayoutBinding6 = this.binding;
        if (ebdLayoutBinding6 != null && (layoutEbdCopiedTextBinding2 = ebdLayoutBinding6.tvCopiedText) != null && (nestedScrollView2 = layoutEbdCopiedTextBinding2.svShowCopiedText) != null && (viewTreeObserver2 = nestedScrollView2.getViewTreeObserver()) != null) {
            viewTreeObserver2.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.paytm.android.ebd.view.O0DWnU
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    Ctz0A.mQ7QZuNA(this.njNibPNp);
                }
            });
        }
        EbdLayoutBinding ebdLayoutBinding7 = this.binding;
        if (ebdLayoutBinding7 != null && (layoutEbdCopiedTextBinding = ebdLayoutBinding7.tvCopiedText) != null && (nestedScrollView = layoutEbdCopiedTextBinding.svShowCopiedText) != null && (viewTreeObserver = nestedScrollView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.paytm.android.ebd.view.VX4rr
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Ctz0A.eg2JS(this.njNibPNp);
                }
            });
        }
        EbdLayoutBinding ebdLayoutBinding8 = this.binding;
        if (ebdLayoutBinding8 != null) {
            return ebdLayoutBinding8.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding;
        ConstraintLayout constraintLayout;
        super.onDestroy();
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        if (ebdLayoutBinding != null && (layoutEbdCopiedTextBinding = ebdLayoutBinding.tvCopiedText) != null && (constraintLayout = layoutEbdCopiedTextBinding.clCopyPasteAnim) != null) {
            com.paytm.android.ebd.utils.HicDZW.bzHsCEa(constraintLayout);
        }
        fNlKEW8().aNB31q();
        fNlKEW8().iQPti();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        lZ5kd("onResume ebd fragment");
        this.allowKeyboardOpen.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        initViews();
        gVPJ4();
        initViewModel();
        hb3ZhO();
        mfomz4e();
        fEcEORqe(AAnYcst.INITIAL_STATE);
        c6hwpH(t9z87atr());
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.cS1hSU();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.paytm.android.ebd.view.FtRxP0tp
            @Override // java.lang.Runnable
            public final void run() {
                Ctz0A.rXpArQh(this.njNibPNp);
            }
        }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
    }

    public final void pZi0n() {
        EBDViewModel eBDViewModelRDW7xvU = rDW7xvU();
        eBDViewModelRDW7xvU.vOPeUOp(null);
        eBDViewModelRDW7xvU.gQqCm(null);
        eBDViewModelRDW7xvU.iu8f9oI(null);
        rDW7xvU().getIfscApiBankName().setValue(null);
        androidx.lifecycle.AfGFIA showBankNameAndOptions = rDW7xvU().getShowBankNameAndOptions();
        Boolean bool = Boolean.FALSE;
        showBankNameAndOptions.setValue(bool);
        EBDViewModel.RFQ3AA8 rfq3aa8 = (EBDViewModel.RFQ3AA8) rDW7xvU().getBankNameLiveData().getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.uYRSwDm(getString(p760z3.VI3TfJlk.mt_ebd_bank_name_ifsc));
        }
        rDW7xvU().dalcauvV(null);
        rDW7xvU().mHsPVeZ1(null);
        EBDViewModel.RFQ3AA8 rfq3aa9 = (EBDViewModel.RFQ3AA8) eBDViewModelRDW7xvU.getIfscLiveData().getValue();
        if (rfq3aa9 != null) {
            rfq3aa9.q1ORKN(null);
            rfq3aa9.uTIfLNK0(false);
        }
        EBDViewModel.pVONR3(eBDViewModelRDW7xvU, p493q3.RFQ3AA8.BANK_NAME, Boolean.TRUE, null, new Pair(bool, null), new Pair(bool, null), null, 36, null);
        eBDViewModelRDW7xvU.getShowFindIfscBtn().setValue(bool);
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a != null) {
            eBDTextInputLayoutEQ6LSz5a.setEndIconVisible(false);
        }
        aZBFIJk(false, false);
    }

    public final CollapsingToolbarLayout pjQhqb() {
        return (CollapsingToolbarLayout) this.nsvParent.getValue();
    }

    public final void pkC1aPfm() {
        JSONObject jSONObjectF5ULtAb = f5ULtAb();
        Objects.toString(jSONObjectF5ULtAb);
        EBDTextInputLayout eBDTextInputLayoutT9z87atr = t9z87atr();
        EditText editText = eBDTextInputLayoutT9z87atr != null ? eBDTextInputLayoutT9z87atr.getEditText() : null;
        Intrinsics.checkNotNull(editText, "null cannot be cast to non-null type com.paytm.android.ebd.ui.EBDTextInputEditText");
        ((EBDTextInputEditText) editText).aXYSYCVY(jSONObjectF5ULtAb != null ? jSONObjectF5ULtAb.getBoolean("accountNoCopy") : true);
        EBDTextInputLayout eBDTextInputLayoutT9z87atr2 = t9z87atr();
        EditText editText2 = eBDTextInputLayoutT9z87atr2 != null ? eBDTextInputLayoutT9z87atr2.getEditText() : null;
        Intrinsics.checkNotNull(editText2, "null cannot be cast to non-null type com.paytm.android.ebd.ui.EBDTextInputEditText");
        ((EBDTextInputEditText) editText2).eLbhX59K(jSONObjectF5ULtAb != null ? jSONObjectF5ULtAb.getBoolean("accountNoPaste") : true);
    }

    public final void pl75G(TextInputLayout textInputLayout) {
        if (rDW7xvU().getIsNumericPad()) {
            tIhTLZm1(textInputLayout);
        } else {
            t5MTdd(textInputLayout);
        }
        com.paytm.android.ebd.utils.HicDZW.rrOpSI(textInputLayout.getEditText(), getActivity());
    }

    public final void qD9SsQx() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        if (ebdLayoutBinding != null && (recyclerView3 = ebdLayoutBinding.rvChats) != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        EbdLayoutBinding ebdLayoutBinding2 = this.binding;
        if (ebdLayoutBinding2 != null && (recyclerView2 = ebdLayoutBinding2.rvChats) != null) {
            androidx.recyclerview.widget.HicDZW hicDZW = new androidx.recyclerview.widget.HicDZW();
            hicDZW.bsO5Vo(350L);
            hicDZW.sMxPLer(0L);
            hicDZW.eImdmIyv(200L);
            hicDZW.mK94T(100L);
            recyclerView2.setItemAnimator(hicDZW);
        }
        EbdLayoutBinding ebdLayoutBinding3 = this.binding;
        if (ebdLayoutBinding3 == null || (recyclerView = ebdLayoutBinding3.rvChats) == null) {
            return;
        }
        recyclerView.setAdapter(rqdlQdup());
    }

    public final AppCompatTextView qYChtxHu() {
        return (AppCompatTextView) this.tvIfscHelperText.getValue();
    }

    public EBDViewModel rDW7xvU() {
        return (EBDViewModel) this.viewModel.getValue();
    }

    public final void rTaR0() {
        com.paytm.android.ebd.utils.HicDZW.eTQUrp(this);
        ybuvckV(t9z87atr());
        ybuvckV(veWbWp());
        ybuvckV(eQ6LSz5a());
        ybuvckV(xpah1X());
    }

    public final p614u3.XbU7b rqdlQdup() {
        return (p614u3.XbU7b) this.ebdChatsAdapter.getValue();
    }

    public final void t5MTdd(TextInputLayout textInputLayout) {
        textInputLayout.setEndIconDrawable(p760z3.Lx1jI.ic_abc_keypad);
        textInputLayout.setEndIconContentDescription(getString(p760z3.VI3TfJlk.mt_ebd_open_alphanumeric_keyboard));
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setRawInputType(2);
        }
        EditText editText2 = textInputLayout.getEditText();
        if (editText2 != null) {
            beUusN9Z(editText2);
        }
        rDW7xvU().jeZdGEk(true);
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.hk3cm(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.wsnPLH());
        }
    }

    public final EBDTextInputLayout t9z87atr() {
        return (EBDTextInputLayout) this.ilbankAccountNumber.getValue();
    }

    public final void tIhTLZm1(TextInputLayout textInputLayout) {
        textInputLayout.setEndIconDrawable(p760z3.Lx1jI.ic_123_keypad);
        textInputLayout.setEndIconContentDescription(getString(p760z3.VI3TfJlk.mt_ebd_open_numeric_keyboard));
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setRawInputType(1);
        }
        EditText editText2 = textInputLayout.getEditText();
        if (editText2 != null) {
            beUusN9Z(editText2);
        }
        rDW7xvU().jeZdGEk(false);
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.hk3cm(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.mdZSo());
        }
    }

    /* JADX INFO: renamed from: tfU2Um2C, reason: from getter */
    public final boolean getEnableClipboardFunctionality() {
        return this.enableClipboardFunctionality;
    }

    public final void uIJsixdt(TextInputLayout textInputLayout) {
        textInputLayout.setEndIconVisible(false);
    }

    public final void uQYm2Wum() {
        JSONObject jSONObjectI73tA = i73tA();
        Objects.toString(jSONObjectI73tA);
        if (jSONObjectI73tA != null) {
            if (jSONObjectI73tA.has("findIfscH5PageLink")) {
                this.hfPageDeepLink = jSONObjectI73tA.getString("findIfscH5PageLink");
            }
            if (jSONObjectI73tA.has("isFindIfscH5PageEnabled")) {
                this.isIfscH5PageEnabled = jSONObjectI73tA.getBoolean("isFindIfscH5PageEnabled");
            }
        }
    }

    public final void uVuh9VFA() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        EBDTextInputLayout eBDTextInputLayoutT9z87atr = t9z87atr();
        if (eBDTextInputLayoutT9z87atr != null && (editText3 = eBDTextInputLayoutT9z87atr.getEditText()) != null) {
            Context context = getContext();
            editText3.setAccessibilityDelegate(com.paytm.android.ebd.utils.HicDZW.rtsRj(context != null ? context.getString(p760z3.VI3TfJlk.mt_ebd__to_bank_account_header) : null));
        }
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a != null && (editText2 = eBDTextInputLayoutEQ6LSz5a.getEditText()) != null) {
            Context context2 = getContext();
            editText2.setAccessibilityDelegate(com.paytm.android.ebd.utils.HicDZW.rtsRj(context2 != null ? context2.getString(p760z3.VI3TfJlk.mt_ebd_ifsc_code) : null));
        }
        EBDTextInputLayout eBDTextInputLayoutXpah1X = xpah1X();
        if (eBDTextInputLayoutXpah1X == null || (editText = eBDTextInputLayoutXpah1X.getEditText()) == null) {
            return;
        }
        Context context3 = getContext();
        editText.setAccessibilityDelegate(com.paytm.android.ebd.utils.HicDZW.rtsRj(context3 != null ? context3.getString(p760z3.VI3TfJlk.mt_ebd_acc_holder_name_hint) : null));
    }

    public final void uwVTjyq() {
        AppCompatTextView appCompatTextViewANX6Tlo = aNX6Tlo();
        if (appCompatTextViewANX6Tlo != null) {
            com.paytm.android.ebd.utils.HicDZW.sgXstV(appCompatTextViewANX6Tlo, 0, new Function1() { // from class: com.paytm.android.ebd.view.D4KLUvX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Ctz0A.odQfI1(this.njNibPNp, (View) obj);
                }
            }, 1, null);
        }
    }

    public final void uyFebS() {
        rDW7xvU().getCopiedTextBs().setValue("");
        rDW7xvU().getCopiedTextFormatted().setValue(new SpannableString(""));
        rDW7xvU().getShowCopiedTextBox().setValue(Boolean.FALSE);
        fEcEORqe(AAnYcst.INITIAL_STATE);
        com.paytm.android.ebd.utils.HicDZW.eTQUrp(this);
        ngrMjD(t9z87atr());
        rDW7xvU().jHZuq(false);
        pZi0n();
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.p5ixf7A();
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel2 != null) {
            eBDAnalyticsViewModel2.gUh8W(null);
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel3 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel3 != null) {
            eBDAnalyticsViewModel3.m8rcW6(null);
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel4 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel4 != null) {
            eBDAnalyticsViewModel4.uGNMI(null);
        }
        rDW7xvU().cD2sVQK(false);
    }

    public final void uzOFe9() {
        EBDTextInputEditText eBDTextInputEditText;
        EbdLayoutBinding ebdLayoutBinding = this.binding;
        if (ebdLayoutBinding == null || (eBDTextInputEditText = ebdLayoutBinding.etReceiverName) == null) {
            return;
        }
        eBDTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.ebd.view.CWlPQz9u
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                Ctz0A.yxYvjLW(this.njNibPNp, view, z10);
            }
        });
    }

    public final EBDTextInputLayout veWbWp() {
        return (EBDTextInputLayout) this.ptilBankName.getValue();
    }

    public final void vxfwH(String startedFrom) {
        this.userNameFetchedInClipboardFlow = Intrinsics.areEqual(startedFrom, com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iQJlO());
        String strYgu2r = rDW7xvU().ygu2r();
        if (rDW7xvU().eeGvX4e().length() == 0 || strYgu2r == null || strYgu2r.length() == 0) {
            return;
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.rOicYIrx(startedFrom, rDW7xvU().rJZoEBN());
        }
        String str = rDW7xvU().eeGvX4e() + "@" + strYgu2r + ".ifsc.npci";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        rDW7xvU().fgJ48(str, "bank");
    }

    public final void waq9tYt() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        EBDTextInputLayout eBDTextInputLayoutT9z87atr = t9z87atr();
        if (eBDTextInputLayoutT9z87atr != null) {
            t5MTdd(eBDTextInputLayoutT9z87atr);
            uIJsixdt(eBDTextInputLayoutT9z87atr);
        }
        EBDTextInputLayout eBDTextInputLayoutT9z87atr2 = t9z87atr();
        if (eBDTextInputLayoutT9z87atr2 != null && (editText3 = eBDTextInputLayoutT9z87atr2.getEditText()) != null) {
            editText3.setFilters(new InputFilter[]{this.accountNumberInputFilter, this.accountNoLengthFilter, new InputFilter.AllCaps()});
        }
        EBDTextInputLayout eBDTextInputLayoutXpah1X = xpah1X();
        if (eBDTextInputLayoutXpah1X != null && (editText2 = eBDTextInputLayoutXpah1X.getEditText()) != null) {
            editText2.setFilters(new InputFilter.LengthFilter[]{this.accountHolderNameLengthFilter});
        }
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a == null || (editText = eBDTextInputLayoutEQ6LSz5a.getEditText()) == null) {
            return;
        }
        editText.setInputType(524289);
        editText.setFilters(new InputFilter[]{this.ifscInputFilter, new InputFilter.LengthFilter(11), new InputFilter.AllCaps()});
    }

    public final void wsyZI(com.paytm.android.ebd.utils.MY3jR error) {
        if (error != null) {
            if (StringsKt.equals("401", error.getmErrorCode(), true) || StringsKt.equals("410", error.getmErrorCode(), true)) {
                com.paytm.android.ebd.utils.HicDZW.mK94T(getActivity());
            } else if (!Intrinsics.areEqual(p497q7.SFMiYa.NETWORK_ERROR_CODE, error.getmErrorCode())) {
                p497q7.Lx1jI.iu8f9oI(getActivity(), error.getAlertTitle() == null ? "Error" : error.getAlertTitle(), error.getAlertMessage());
            } else if (Intrinsics.areEqual(error.getValue(), "NETWORK_ERROR_SHOW_DIALOG")) {
                lF33E(error);
            }
        }
    }

    public final EBDTextInputLayout xpah1X() {
        return (EBDTextInputLayout) this.ilAccountHolderName.getValue();
    }

    public final void yNamUCt() {
        this.isNameVerificationLoading.observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: com.paytm.android.ebd.view.YcaGN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.j7OSme1y(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void ybuvckV(TextInputLayout view) {
        if (view == null || !view.hasFocus()) {
            return;
        }
        view.clearFocus();
    }

    public final boolean ydGOtm8() {
        FragmentActivity activity = getActivity();
        return (activity == null || activity.isFinishing() || !isResumed()) ? false : true;
    }

    public final void ysuR0() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new U080F(null), 3, null);
    }

    public final void yxMZMDE() {
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.q621agW();
        }
        this.allowKeyboardOpen.setValue(Boolean.TRUE);
    }

    @Override // p493q3.LNd998w
    public void z3luKc(String ifscCode) {
        EditText editText;
        EditText editText2;
        Editable text;
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        if (ifscCode.length() == 0) {
            return;
        }
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a != null && (editText2 = eBDTextInputLayoutEQ6LSz5a.getEditText()) != null && (text = editText2.getText()) != null) {
            text.clear();
        }
        EBDTextInputLayout eBDTextInputLayoutEQ6LSz5a2 = eQ6LSz5a();
        if (eBDTextInputLayoutEQ6LSz5a2 != null && (editText = eBDTextInputLayoutEQ6LSz5a2.getEditText()) != null) {
            editText.setText(ifscCode);
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.lRish();
        }
        this.isReturnedFromIfscFlag = true;
        rDW7xvU().getIsValidIfscAndAccountFlow().setValue(Boolean.FALSE);
        rDW7xvU().gQqCm(ifscCode);
    }

    public final void zMO5wV() {
        String strPYrsb = Intrinsics.areEqual(rDW7xvU().getShowCopyPasteBanner().getValue(), Boolean.TRUE) ? com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.pYrsb() : com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.t6NhO2();
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.lJEvO(strPYrsb);
        }
        EBDAnalyticsViewModel eBDAnalyticsViewModel2 = this.analyticsViewModel;
        if (eBDAnalyticsViewModel2 != null) {
            eBDAnalyticsViewModel2.bbHLTg0();
        }
        ne1sMd(this, false, false, 3, null);
        rDW7xvU().adXMZ();
    }

    public final Space zYX19F2d() {
        return (Space) this.spaceInScrollView.getValue();
    }

    public static final Unit h0P4LE(Ctz0A ctz0A, int i10, p614u3.MY3jR.C2276MY3jR item) {
        Intrinsics.checkNotNullParameter(item, "item");
        O3.RFQ3AA8 rfq3aa8FNlKEW8 = ctz0A.fNlKEW8();
        Context contextRequireContext = ctz0A.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        O3.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8FNlKEW8, contextRequireContext, verticalId, item.aXYSYCVY(), null, new MPCChatSourceTracker("ebd_recents", verticalId, MapsKt.mapOf(TuplesKt.to("event_category", COsHXoE.bdbsr), TuplesKt.to("event_label4", item.aXYSYCVY().customType), TuplesKt.to("event_label5", "ebd_recents"), TuplesKt.to("event_label6", p497q7.SFMiYa.PREF_RECENTS)), null, 8, null), false, false, false, 224, null);
        EBDAnalyticsViewModel eBDAnalyticsViewModel = ctz0A.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.zY0gbzI(i10, item.aXYSYCVY().customType, item.aXYSYCVY().isPinned);
        }
        return Unit.INSTANCE;
    }

    public final Pair v0f69u99(boolean showUiErrors, boolean shouldCheckForFocus) {
        int i10;
        boolean z10;
        String strEeGvX4e = rDW7xvU().eeGvX4e();
        if (!StringsKt.isBlank(StringsKt.trim((CharSequence) strEeGvX4e).toString()) && StringsKt.trim((CharSequence) strEeGvX4e).toString().length() >= 6 && StringsKt.trim((CharSequence) strEeGvX4e).toString().length() <= 30) {
            int length = strEeGvX4e.length() - 1;
            int i11 = 0;
            boolean z11 = false;
            while (i11 <= length) {
                if (!z11) {
                    i10 = i11;
                } else {
                    i10 = length;
                }
                if (Intrinsics.compare((int) strEeGvX4e.charAt(i10), 32) <= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z11) {
                    if (!z10) {
                        z11 = true;
                    } else {
                        i11++;
                    }
                } else {
                    if (!z10) {
                        break;
                    }
                    length--;
                }
            }
            if (new Regex("[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789]").replace(strEeGvX4e.subSequence(i11, length + 1).toString(), "").length() <= 0) {
                String strRJZoEBN = rDW7xvU().rJZoEBN();
                if (strRJZoEBN != null && !StringsKt.isBlank(StringsKt.trim((CharSequence) strRJZoEBN).toString())) {
                    String strYgu2r = rDW7xvU().ygu2r();
                    if (strYgu2r != null && strYgu2r.length() != 0) {
                        Object value = rDW7xvU().getIsDefaultIfscFlow().getValue();
                        Boolean bool = Boolean.FALSE;
                        if ((!Intrinsics.areEqual(value, bool) || (rDW7xvU().getIsIFSCVerified() && rDW7xvU().getIsValidIfsc())) && strYgu2r.length() >= 11) {
                            if (new Regex("[ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789]").replace(StringsKt.trim((CharSequence) strYgu2r).toString(), "").length() <= 0) {
                                String strYwA25jds = rDW7xvU().ywA25jds();
                                if (strYwA25jds != null && !StringsKt.isBlank(StringsKt.trim((CharSequence) strYwA25jds).toString())) {
                                    if (new Regex(AKXHYEfN.kSsVwVDSqBTG + cAStK().dUI84() + "]").replace(StringsKt.trim((CharSequence) strYwA25jds).toString(), "").length() <= 0) {
                                        return new Pair(Boolean.TRUE, p493q3.RFQ3AA8.NONE);
                                    }
                                }
                                if (showUiErrors) {
                                    bU6Itg(p493q3.RFQ3AA8.RECEIVER_NAME, shouldCheckForFocus);
                                }
                                return new Pair(bool, p493q3.RFQ3AA8.RECEIVER_NAME);
                            }
                        }
                    }
                    if (showUiErrors) {
                        bU6Itg(p493q3.RFQ3AA8.IFSC, shouldCheckForFocus);
                    }
                    return new Pair(Boolean.FALSE, p493q3.RFQ3AA8.IFSC);
                }
                if (showUiErrors) {
                    bU6Itg(p493q3.RFQ3AA8.BANK_NAME, shouldCheckForFocus);
                }
                return new Pair(Boolean.FALSE, p493q3.RFQ3AA8.BANK_NAME);
            }
        }
        if (showUiErrors) {
            bU6Itg(p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, shouldCheckForFocus);
        }
        return new Pair(Boolean.FALSE, p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Animation.AnimationListener {
        public final /* synthetic */ ConstraintLayout vo5p9AUA;

        public N1vNRFSd(ConstraintLayout constraintLayout) {
            this.vo5p9AUA = constraintLayout;
        }

        public static final void aXYSYCVY(Ctz0A ctz0A, ConstraintLayout constraintLayout) {
            ctz0A.rDW7xvU().cD2sVQK(false);
            com.paytm.android.ebd.utils.HicDZW.bzHsCEa(constraintLayout);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            final ConstraintLayout constraintLayout = this.vo5p9AUA;
            if (constraintLayout != null) {
                final Ctz0A ctz0A = Ctz0A.this;
                constraintLayout.postDelayed(new Runnable() { // from class: com.paytm.android.ebd.view.OhhnIqrf
                    @Override // java.lang.Runnable
                    public final void run() {
                        Ctz0A.N1vNRFSd.aXYSYCVY(ctz0A, constraintLayout);
                    }
                }, 150L);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Ctz0A.this.rDW7xvU().cD2sVQK(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lZ5kd(String message) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements TextWatcher {
        public Bv3FS() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (Intrinsics.areEqual(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(editable), Ctz0A.this.rDW7xvU().ywA25jds())) {
                return;
            }
            Ctz0A.this.aRmHkhV(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(editable), true, null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AppCompatTextView appCompatTextViewQYChtxHu;
            if (editable == null || (appCompatTextViewQYChtxHu = Ctz0A.this.qYChtxHu()) == null) {
                return;
            }
            com.paytm.android.ebd.utils.HicDZW.gA0EO(appCompatTextViewQYChtxHu, editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
