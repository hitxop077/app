package com.paytmbank.bankmt.moneytransfer;

import Oa.zP.COsHXoE;
import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EY5bX;
import androidx.activity.ZKBAd;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VX4rr;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.bankmt.AM305;
import com.paytmbank.bankmt.BankMtGetUserDetailResponse;
import com.paytmbank.bankmt.CuakH3s9;
import com.paytmbank.bankmt.D;
import com.paytmbank.bankmt.E;
import com.paytmbank.bankmt.ECK8f;
import com.paytmbank.bankmt.F1;
import com.paytmbank.bankmt.F2eIDhA8;
import com.paytmbank.bankmt.I8loLBkM;
import com.paytmbank.bankmt.IGWlX;
import com.paytmbank.bankmt.IJQvNt;
import com.paytmbank.bankmt.IvVqPzQ;
import com.paytmbank.bankmt.KPH7ZX6;
import com.paytmbank.bankmt.Kuh1mAB7;
import com.paytmbank.bankmt.L;
import com.paytmbank.bankmt.Ncz6mJ;
import com.paytmbank.bankmt.O0DWnU;
import com.paytmbank.bankmt.O1;
import com.paytmbank.bankmt.PNhZ1c;
import com.paytmbank.bankmt.Q;
import com.paytmbank.bankmt.QwG7ExJ;
import com.paytmbank.bankmt.S;
import com.paytmbank.bankmt.UjGBKKw;
import com.paytmbank.bankmt.Wg91SLQ;
import com.paytmbank.bankmt.X;
import com.paytmbank.bankmt.XaeRKn;
import com.paytmbank.bankmt.YcaGN;
import com.paytmbank.bankmt.a0;
import com.paytmbank.bankmt.g1;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtCommentsEditText;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtShimmerFrameLayout;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtSmoothTextView;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtTopSheetBehavior;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.bankmt.moneytransfer.utils.BankMtCustomAmountTextInputEditText;
import com.paytmbank.bankmt.mtwallet.models.TwoFaPassCodeStatus;
import com.paytmbank.bankmt.z;
import com.paytmbank.ppssdk.util.BankPPSEnglishNumberToWords;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.walletnew.utilitycommon.common.model.WalletLimitsResponseModelAddMoneyV2;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletResponse;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\b\u0004\n\u0002\b\u0007*\u0004í\u0001ñ\u0001\b\u0007\u0018\u0000 õ\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002ö\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J#\u0010\u0014\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J#\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u0019\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b&\u0010#J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010)J%\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0005J!\u00102\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u001b2\u0006\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001dH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0005J5\u0010;\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u00010\u00112\f\u00109\u001a\b\u0012\u0004\u0012\u00020\b0+2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b>\u0010)J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0005J\u0017\u0010>\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u001dH\u0002¢\u0006\u0004\b>\u0010BJ\u000f\u0010C\u001a\u00020\bH\u0002¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010D\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\bH\u0002¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\bH\u0002¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\bH\u0002¢\u0006\u0004\bI\u0010\u0005J\u0017\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u001dH\u0002¢\u0006\u0004\bK\u0010BJ\u000f\u0010L\u001a\u00020\bH\u0002¢\u0006\u0004\bL\u0010\u0005J\u000f\u0010M\u001a\u00020\bH\u0002¢\u0006\u0004\bM\u0010\u0005J\u000f\u0010N\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010\u0005J\u000f\u0010O\u001a\u00020\bH\u0002¢\u0006\u0004\bO\u0010\u0005J\u0011\u0010Q\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u001dH\u0002¢\u0006\u0004\bS\u00105J\u000f\u0010T\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010\u0005J\u000f\u0010U\u001a\u00020\bH\u0002¢\u0006\u0004\bU\u0010\u0005J1\u0010\\\u001a\u00020\b2\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020V2\b\u0010[\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\\\u0010]J\u0011\u0010_\u001a\u0004\u0018\u00010^H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\bH\u0002¢\u0006\u0004\ba\u0010\u0005J\u000f\u0010b\u001a\u00020\bH\u0002¢\u0006\u0004\bb\u0010\u0005J\u000f\u0010c\u001a\u00020\bH\u0002¢\u0006\u0004\bc\u0010\u0005J\u000f\u0010d\u001a\u00020\bH\u0002¢\u0006\u0004\bd\u0010\u0005J\u0019\u0010e\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\be\u0010)J\u000f\u0010f\u001a\u00020\u001dH\u0002¢\u0006\u0004\bf\u00105J\u000f\u0010g\u001a\u00020\bH\u0002¢\u0006\u0004\bg\u0010\u0005J\u000f\u0010h\u001a\u00020\bH\u0002¢\u0006\u0004\bh\u0010\u0005J\u0017\u0010i\u001a\u00020\b2\u0006\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u0010)J\u000f\u0010j\u001a\u00020\bH\u0002¢\u0006\u0004\bj\u0010\u0005J\u000f\u0010k\u001a\u00020\bH\u0002¢\u0006\u0004\bk\u0010\u0005J\u0011\u0010l\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00112\u0006\u0010n\u001a\u00020\u0011H\u0002¢\u0006\u0004\bo\u0010pJ\u0011\u0010q\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bq\u0010mJ#\u0010t\u001a\u00020\u00112\b\u0010r\u001a\u0004\u0018\u00010\u00112\b\u0010s\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0011H\u0002¢\u0006\u0004\bv\u0010mJ\u001f\u0010{\u001a\u00020\b2\u0006\u0010x\u001a\u00020w2\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\bH\u0002¢\u0006\u0004\b}\u0010\u0005J\u000f\u0010~\u001a\u00020\bH\u0002¢\u0006\u0004\b~\u0010\u0005J&\u0010\u0082\u0001\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J#\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0084\u0001\u001a\u00020\u00112\u0007\u0010\u0085\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0086\u0001\u0010\u0015J\u0011\u0010\u0087\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0087\u0001\u00105J\u0011\u0010\u0088\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0005J\u0011\u0010\u0089\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0005J\u0011\u0010\u008a\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0005J\u0011\u0010\u008b\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0005J\u0011\u0010\u008c\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u008c\u0001\u0010\u0005J\u0011\u0010\u008d\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u008d\u0001\u0010\u0005J\u0011\u0010\u008e\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u0005J\u0011\u0010\u008f\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u0005J\u0011\u0010\u0090\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u0005J\u001b\u0010\u0092\u0001\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u00020yH\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J¸\u0001\u0010¦\u0001\u001a\u00020\b2\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00112\t\b\u0002\u0010\u0097\u0001\u001a\u00020\u001d2\t\b\u0002\u0010\u0098\u0001\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00112\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00112\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00112\f\b\u0002\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00012\f\b\u0002\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u00012\f\b\u0002\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\f\b\u0002\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00012\f\b\u0002\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001e\u0010ª\u0001\u001a\u00020\b2\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J5\u0010±\u0001\u001a\u00030°\u00012\b\u0010\u00ad\u0001\u001a\u00030¬\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00012\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0005J\u000f\u0010i\u001a\u00020\bH\u0016¢\u0006\u0004\bi\u0010\u0005J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0005J\u0011\u0010³\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b³\u0001\u0010\u0005J\u000f\u0010´\u0001\u001a\u00020\b¢\u0006\u0005\b´\u0001\u0010\u0005J\u000f\u0010µ\u0001\u001a\u00020\b¢\u0006\u0005\bµ\u0001\u0010\u0005J\u000f\u0010¶\u0001\u001a\u00020\u001d¢\u0006\u0005\b¶\u0001\u00105J\u001a\u0010³\u0001\u001a\u00020\b2\u0007\u0010·\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b³\u0001\u0010BJ\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0005J(\u0010¹\u0001\u001a\u00020\b2\b\u0010¸\u0001\u001a\u00030°\u00012\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0011\u0010»\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b»\u0001\u0010\u0005J\u0011\u0010¼\u0001\u001a\u00020\bH\u0007¢\u0006\u0005\b¼\u0001\u0010\u0005J1\u0010Á\u0001\u001a\u00020\b2\b\u0010¾\u0001\u001a\u00030½\u00012\b\u0010¿\u0001\u001a\u00030½\u00012\t\u0010%\u001a\u0005\u0018\u00010À\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0018\u0010e\u001a\u00020\b2\t\b\u0002\u0010Ã\u0001\u001a\u00020\u001d¢\u0006\u0004\be\u0010BJ%\u0010Ä\u0001\u001a\u00020\b2\b\u0010¿\u0001\u001a\u00030½\u00012\t\u0010%\u001a\u0005\u0018\u00010À\u0001¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0011\u0010Æ\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÆ\u0001\u0010\u0005J\u000f\u0010Ç\u0001\u001a\u00020\b¢\u0006\u0005\bÇ\u0001\u0010\u0005J\u000f\u0010È\u0001\u001a\u00020\u001d¢\u0006\u0005\bÈ\u0001\u00105J\u001f\u0010É\u0001\u001a\u00030¬\u00012\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001R\u001a\u0010Î\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001a\u0010Ò\u0001\u001a\u00030Ï\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Õ\u0001\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Ú\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010×\u0001R\u0019\u0010Ü\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010×\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010×\u0001R\u001a\u0010â\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R*\u0010ê\u0001\u001a\u00030ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R\u0019\u0010ì\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010×\u0001R\u0018\u0010ð\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0018\u0010ô\u0001\u001a\u00030ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001¨\u0006÷\u0001"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/MY3jR;", "Landroidx/fragment/app/Fragment;", "Lcom/paytmbank/bankmt/PNhZ1c;", "", "<init>", "()V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "root", "", "eLTtT", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "v", "nZA6mbkU", "akPTh9t", "v8p4FNN", "pI1P8L2", "qOG2riO", "", "comments", "payeeName", "xtDvlagA", "(Ljava/lang/String;Ljava/lang/String;)V", "m4NIP", "egsKh", "f", "Lcom/paytmbank/bankmt/PGzD6265;", "bankMtGetUserDetailResponse", "Lcom/paytmbank/walletnew/walletlanding/model/AMCashWalletV2;", "bankMtGetUserBalanceResponse", "", "l9JoL", "(Lcom/paytmbank/bankmt/PGzD6265;Lcom/paytmbank/walletnew/walletlanding/model/AMCashWalletV2;)Z", "xUx1Ru", "(Lcom/paytmbank/bankmt/PGzD6265;)V", "nXpFZpm", "(Lcom/paytmbank/walletnew/walletlanding/model/AMCashWalletV2;)V", "g", "data", "eeNMl", "walletRBIType", "e", "(Ljava/lang/String;)V", "actualMessage", "Lkotlin/Function0;", "onAction", "hKDYFgjB", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "yhZm6", "ncaY0ovd", "isDebitFreeze", "r3XKhbvb", "(Lcom/paytmbank/walletnew/walletlanding/model/AMCashWalletV2;Z)V", "tGEOvI2", "()Z", "zECWbFJ", "zLvhw", "errorMessage", "onActionNegative", "onActionPositive", "o5jRF", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "message", "b", "bdisc7a", "bPMWP", "shouldShow", "(Z)V", "mCGnzV2j", "B", "u", "mEx3H", "cHqesYC", "vjNfR5j", "w", "makeFocus", "pXVfQS", "y2LsG", "ydWkWRd", "s6YWl", "awwDYus", "Lcom/paytmbank/bankmt/Gyx10a;", "pkC1aPfm", "()Lcom/paytmbank/bankmt/Gyx10a;", "dxmdhl6", "mr1fTNK", "sxFvHXY", "", p497q7.SFMiYa.WX_MAX_LIMIT, "Lcom/paytmbank/bankmt/D$MY3jR;", "txnType", "minLimit", "amount", "zHXKq7", "(DLcom/paytmbank/bankmt/D$MY3jR;DLjava/lang/String;)V", "Lcom/paytmbank/bankmt/Q;", "vxViW", "()Lcom/paytmbank/bankmt/Q;", "eKMa02P", "kizXFy", "xdu68", "i73tA", "c", "oXxpXY", "zQo6G", "aDOYv", "d", "o", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "odQfI1", "()Ljava/lang/String;", "input", "k5jtefQd", "(Ljava/lang/String;)Ljava/lang/String;", "t", "bankingName", "phoneBookName", "oTNo2", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "eLbhX59K", "Landroid/widget/TextView;", "sourceName", "Lcom/paytmbank/bankmt/g1;", "sourcePayment", "egPsQi", "(Landroid/widget/TextView;Lcom/paytmbank/bankmt/g1;)V", "qi41xwp", "hjl7J", "Landroid/widget/ImageView;", "bankImage", "bgColor", "ujRx4Hw0", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "url", "initials", "c1pvtY", "oBgel", "k", "yhHcx", "uwVTjyq", "i", "h", "j", "eYV4OT", "ot8ywK", "oUtADv", "paymentOptionItem", "b2Rm3GCi", "(Lcom/paytmbank/bankmt/g1;)V", "Landroid/app/Activity;", "context", "title", "isCancelable", "isTomatoMode", "positiveButtonText", "neutralButtonText", "negativeButtonText", "Lcom/paytmbank/bankmt/I8loLBkM$RFQ3AA8;", "onDialogPositiveClickListener", "Lcom/paytmbank/bankmt/I8loLBkM$MY3jR;", "onDialogNegativeClickListener", "Lcom/paytmbank/bankmt/I8loLBkM$AAnYcst;", "onDialogNeutralClickListener", "Landroid/content/DialogInterface$OnCancelListener;", "onDialogCancelListener", "Landroid/content/DialogInterface$OnDismissListener;", "onDialogDismissListener", "iQdQxA", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/bankmt/I8loLBkM$RFQ3AA8;Lcom/paytmbank/bankmt/I8loLBkM$MY3jR;Lcom/paytmbank/bankmt/I8loLBkM$AAnYcst;Landroid/content/DialogInterface$OnCancelListener;Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "l", "n", "mWpOmnr5", "isVerified", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "yCg4C59z", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "showKeyboard", "wfoNLtWI", "(ILandroid/content/Intent;)V", "onDestroyView", "f4bPf", "wPmIc", "onGetLayoutInflater", "(Landroid/os/Bundle;)Landroid/view/LayoutInflater;", "Lcom/paytmbank/bankmt/E;", "njNibPNp", "Lcom/paytmbank/bankmt/E;", "binding", "Lcom/paytmbank/bankmt/D;", "vo5p9AUA", "Lcom/paytmbank/bankmt/D;", "bankMtEASViewModel", "gmzPK", "Lcom/paytmbank/bankmt/Gyx10a;", "mBankMtEnterAmountFlows", "zYD7SXW6", "Z", "paymentInstrumentShowing", "xINpNt2d", "keyboardOpen", "fdmP9GD", "isDuringCallPaymentAllowed", "vskcqLTQ", "isBackDisabled", "Landroidx/activity/ZKBAd;", "pz7TsV", "Landroidx/activity/ZKBAd;", "backPressCallback", "", "dNE3s", "J", "getStartTime", "()J", "setStartTime", "(J)V", "startTime", "i2VlO", "isPayViewExpired", "com/paytmbank/bankmt/moneytransfer/MY3jR$O5Z56VT6", "zigsCJW", "Lcom/paytmbank/bankmt/moneytransfer/MY3jR$O5Z56VT6;", "textWatcherAmount", "com/paytmbank/bankmt/moneytransfer/MY3jR$JmXmcSi", "ca3iT", "Lcom/paytmbank/bankmt/moneytransfer/MY3jR$JmXmcSi;", "walletListener", "bBHqyf", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends Fragment implements PNhZ1c {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public long startTime;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isDuringCallPaymentAllowed;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public com.paytmbank.bankmt.Gyx10a mBankMtEnterAmountFlows;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isPayViewExpired;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public E binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ZKBAd backPressCallback;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public D bankMtEASViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isBackDisabled;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean keyboardOpen;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean paymentInstrumentShowing = true;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final O5Z56VT6 textWatcherAmount = new O5Z56VT6();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final JmXmcSi walletListener = new JmXmcSi();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AM305.values().length];
            try {
                iArr[AM305.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AM305.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AM305.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[D.MY3jR.values().length];
            try {
                iArr2[D.MY3jR.WALLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[IGWlX.values().length];
            try {
                iArr3[IGWlX.WALLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1609a;

        public AXWzg4r(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MY3jR.this.new AXWzg4r(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1609a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MY3jR.this.dxmdhl6()) {
                MY3jR.this.eKMa02P();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements I8loLBkM.AAnYcst {
        public Bv3FS() {
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.AAnYcst
        public void a() {
            MY3jR.this.f4bPf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ZKBAd {
        public GU39Hcg() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            if (MY3jR.this.isBackDisabled) {
                return;
            }
            MY3jR.this.a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements I8loLBkM.MY3jR {
        public final /* synthetic */ Function0 eszJ2B0a;

        public HicDZW(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.MY3jR
        public void a() {
            this.eszJ2B0a.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements I8loLBkM.RFQ3AA8 {
        public final /* synthetic */ Function0 eszJ2B0a;

        public JQAVH(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.RFQ3AA8
        public void a() {
            this.eszJ2B0a.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements WalletPaymentCallbackListener {
        public JmXmcSi() {
        }

        public static final void aXYSYCVY(MY3jR mY3jR, DialogInterface dialogInterface, int i10) {
            D d10 = mY3jR.bankMtEASViewModel;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            d10.t6NhO2(true);
            mY3jR.aDOYv();
            dialogInterface.dismiss();
        }

        public static final void eszJ2B0a(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void handleAddMoneyUIChanges() {
            D d10 = MY3jR.this.bankMtEASViewModel;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            d10.t6NhO2(true);
            MY3jR.this.aDOYv();
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onAddMoneyCancelled() {
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onAddMoneyFailure(String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            FragmentActivity activity = MY3jR.this.getActivity();
            if (activity != null) {
                final MY3jR mY3jR = MY3jR.this;
                androidx.appcompat.app.AAnYcst.MY3jR mY3jR2 = new androidx.appcompat.app.AAnYcst.MY3jR(activity);
                mY3jR2.aXYSYCVY(true);
                mY3jR2.osx7Pl0E(message);
                mY3jR2.setTitle(title);
                mY3jR2.setPositiveButton(Kuh1mAB7.retry, new DialogInterface.OnClickListener() { // from class: U7.AfGFIA
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        com.paytmbank.bankmt.moneytransfer.MY3jR.JmXmcSi.aXYSYCVY(mY3jR, dialogInterface, i10);
                    }
                });
                mY3jR2.setNegativeButton(Kuh1mAB7.cancel, new DialogInterface.OnClickListener() { // from class: U7.RNKsLmd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        com.paytmbank.bankmt.moneytransfer.MY3jR.JmXmcSi.eszJ2B0a(dialogInterface, i10);
                    }
                });
                mY3jR2.uYRSwDm();
            }
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onAddMoneyStart() {
            MY3jR.this.hjl7J();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onAddMoneySuccess() {
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onBeneficiaryAdditionFailure() {
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onBeneficiaryAdditionSuccess() {
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onNetworkTimeOutForWalletLimitsAPI() {
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onPaymentFailure() {
            MY3jR.this.f4bPf();
            MY3jR.this.n();
            MY3jR.yuVF0a(MY3jR.this, false, 1, null);
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onPaymentSuccess() {
            MY3jR.this.f4bPf();
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onWalletNotAvailableUseOtherPaymodes(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            MY3jR.this.f4bPf();
            FragmentActivity activity = MY3jR.this.getActivity();
            if (activity != null) {
                MY3jR mY3jR = MY3jR.this;
                MY3jR.nixfT0(mY3jR, activity, null, message, true, false, null, mY3jR.getString(Kuh1mAB7.f1269ok), null, null, null, null, null, null, 8114, null);
            }
        }

        @Override // net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener
        public void onWalletPaymentDoneForInvokeFlow() {
            MY3jR.this.f4bPf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1611a;

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MY3jR.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1611a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.dxmdhl6();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements I8loLBkM.AAnYcst {
        public Lx1jI() {
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.AAnYcst
        public void a() {
            FragmentActivity activity = MY3jR.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY(z model, com.paytmbank.bankmt.Gyx10a enterAmountFlow) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            MY3jR mY3jR = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putSerializable("enter_amount_flow", enterAmountFlow);
            bundle.putParcelable(Q.class.getSimpleName(), model);
            mY3jR.setArguments(bundle);
            return mY3jR;
        }

        public final MY3jR eszJ2B0a(Q model, com.paytmbank.bankmt.Gyx10a enterAmountFlow, boolean z10) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            MY3jR mY3jR = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putSerializable("enter_amount_flow", enterAmountFlow);
            bundle.putSerializable("is_fragment_flow", Boolean.valueOf(z10));
            bundle.putParcelable(Q.class.getSimpleName(), model);
            mY3jR.setArguments(bundle);
            return mY3jR;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements I8loLBkM.AAnYcst {
        public NUIvmoc() {
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.AAnYcst
        public void a() {
            MY3jR.this.f4bPf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements TextWatcher {
        public O5Z56VT6() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
            KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
            double dN84TFkA9 = kph7zx6.n84TFkA9(editable.toString());
            D d10 = MY3jR.this.bankMtEASViewModel;
            D d11 = null;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            d10.vtWRdB6(p497q7.Lx1jI.gOqrBax(editable.toString()));
            E e10 = MY3jR.this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            TextView pay = e10.f1043r.f1465r;
            Intrinsics.checkNotNullExpressionValue(pay, "pay");
            kph7zx6.oZ7qYn(pay, String.valueOf(dN84TFkA9));
            D d12 = MY3jR.this.bankMtEASViewModel;
            if (d12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            } else {
                d11 = d12;
            }
            d11.mbqfW();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            if (MY3jR.this.getContext() == null) {
                return;
            }
            D d10 = null;
            E e10 = null;
            if (charSequence.length() == 0) {
                com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                E e11 = MY3jR.this.binding;
                if (e11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    e10 = e11;
                }
                TextView amountErrorTv = e10.f1042q.f1689b;
                Intrinsics.checkNotNullExpressionValue(amountErrorTv, "amountErrorTv");
                aXWzg4r.dUI84(amountErrorTv);
                MY3jR.this.ydWkWRd();
                MY3jR.this.d("");
                return;
            }
            D d11 = MY3jR.this.bankMtEASViewModel;
            if (d11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d11 = null;
            }
            String strFxjjp3L = d11.fxjjp3L();
            String strGOqrBax = p497q7.Lx1jI.gOqrBax(charSequence.toString());
            KPH7ZX6.eszJ2B0a.n84TFkA9(strGOqrBax);
            if (TextUtils.isEmpty(strFxjjp3L) || !strFxjjp3L.equals(strGOqrBax)) {
                if (strFxjjp3L == null || StringsKt.isBlank(strFxjjp3L)) {
                    MY3jR.this.s6YWl();
                }
                D d12 = MY3jR.this.bankMtEASViewModel;
                if (d12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                } else {
                    d10 = d12;
                }
                d10.vtWRdB6(strGOqrBax);
                MY3jR.this.sxFvHXY();
                MY3jR.this.awwDYus();
                MY3jR.this.dxmdhl6();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ ConstraintLayout vo5p9AUA;

        public RFQ3AA8(ConstraintLayout constraintLayout) {
            this.vo5p9AUA = constraintLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int[] iArr = new int[2];
            E e10 = MY3jR.this.binding;
            D d10 = null;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            e10.f1042q.f1688a.getLocationOnScreen(iArr);
            int i10 = iArr[1];
            E e11 = MY3jR.this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            int height = i10 + e11.f1042q.f1688a.getHeight();
            FragmentActivity activity = MY3jR.this.getActivity();
            if (activity != null) {
                D d11 = MY3jR.this.bankMtEASViewModel;
                if (d11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                } else {
                    d10 = d11;
                }
                d10.vZ7b2(activity.getResources().getDisplayMetrics().heightPixels - height);
            }
            ViewTreeObserver viewTreeObserver = this.vo5p9AUA.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements I8loLBkM.AAnYcst {
        public final /* synthetic */ Function0 eszJ2B0a;

        public U080F(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.AAnYcst
        public void a() {
            this.eszJ2B0a.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements I8loLBkM.AAnYcst {
        public VI3TfJlk() {
        }

        @Override // com.paytmbank.bankmt.I8loLBkM.AAnYcst
        public void a() {
            MY3jR.this.f4bPf();
            FragmentActivity activity = MY3jR.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public VVpVRy(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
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
    public static final class W7Cnq5 implements B7.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public W7Cnq5(String str, String str2) {
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            D d10 = MY3jR.this.bankMtEASViewModel;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            d10.aaT6EaG(this.aXYSYCVY);
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            E e10 = MY3jR.this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            BankMtSmoothTextView initials = e10.f1038m;
            Intrinsics.checkNotNullExpressionValue(initials, "initials");
            bankPpsExtensions.gone(initials);
            E e11 = MY3jR.this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            e11.f1045t.setBackground(null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            X xQLLw0g;
            D d10 = MY3jR.this.bankMtEASViewModel;
            E e10 = null;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            d10.aaT6EaG("");
            E e11 = MY3jR.this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            e11.f1045t.setImageDrawable(null);
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e12 = MY3jR.this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            BankMtSmoothTextView initials = e12.f1038m;
            Intrinsics.checkNotNullExpressionValue(initials, "initials");
            com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, initials, false, 1, null);
            MY3jR mY3jR = MY3jR.this;
            E e13 = mY3jR.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e13 = null;
            }
            AppCompatImageView receiverImageView = e13.f1045t;
            Intrinsics.checkNotNullExpressionValue(receiverImageView, "receiverImageView");
            Q qVxViW = MY3jR.this.vxViW();
            mY3jR.ujRx4Hw0(receiverImageView, (qVxViW == null || (xQLLw0g = qVxViW.qLLw0g()) == null) ? null : xQLLw0g.ivfTYNl());
            E e14 = MY3jR.this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e14;
            }
            e10.f1038m.setText(this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends BankMtTopSheetBehavior.RFQ3AA8 {
        public XbU7b() {
        }

        @Override // com.paytmbank.bankmt.moneytransfer.customview.BankMtTopSheetBehavior.RFQ3AA8
        public void aXYSYCVY(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 4) {
                E e10 = MY3jR.this.binding;
                if (e10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e10 = null;
                }
                e10.f1048w.setBackground(null);
            }
        }

        @Override // com.paytmbank.bankmt.moneytransfer.customview.BankMtTopSheetBehavior.RFQ3AA8
        public void eszJ2B0a(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            E e10 = MY3jR.this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            e10.f1048w.setAlpha(f10);
        }
    }

    public static final Unit aDAs2Wj(MY3jR mY3jR, boolean z10) {
        mY3jR.keyboardOpen = z10;
        if (mY3jR.paymentInstrumentShowing) {
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e10 = mY3jR.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            Group groupAddNewBank = e10.f1043r.f1460m;
            Intrinsics.checkNotNullExpressionValue(groupAddNewBank, "groupAddNewBank");
            aXWzg4r.eLbhX59K(groupAddNewBank);
        } else if (z10) {
            mY3jR.egsKh();
        } else {
            mY3jR.m4NIP();
        }
        return Unit.INSTANCE;
    }

    public static final Unit b4SuACK(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void bbm3Ae8Q(MY3jR mY3jR, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        E e10 = mY3jR.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        CoordinatorLayout coordinatorLayout = e10.f1048w;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        coordinatorLayout.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void bglEEIR(MY3jR mY3jR, View view) {
        mY3jR.akPTh9t();
    }

    public static final Unit bnJzqfq(final MY3jR mY3jR, Wg91SLQ wg91SLQ) {
        WalletLimitsResponseModelAddMoneyV2.Response response;
        String string;
        int i10 = AAnYcst.eszJ2B0a[wg91SLQ.eLbhX59K().ordinal()];
        if (i10 == 1) {
            mY3jR.B();
            Q qVxViW = mY3jR.vxViW();
            if (qVxViW != null) {
                qVxViW.uTIfLNK0();
            }
            WalletLimitsResponseModelAddMoneyV2 walletLimitsResponseModelAddMoneyV2 = (WalletLimitsResponseModelAddMoneyV2) wg91SLQ.eszJ2B0a();
            if (walletLimitsResponseModelAddMoneyV2 != null) {
                Q qVxViW2 = mY3jR.vxViW();
                if (qVxViW2 != null) {
                    qVxViW2.dUI84(walletLimitsResponseModelAddMoneyV2);
                }
                if (Intrinsics.areEqual(walletLimitsResponseModelAddMoneyV2.getStatusCode(), "SUCCESS") && mY3jR.tGEOvI2()) {
                    mY3jR.mr1fTNK();
                } else if (Intrinsics.areEqual(walletLimitsResponseModelAddMoneyV2.getStatusCode(), "SUCCESS") && !mY3jR.tGEOvI2() && (response = walletLimitsResponseModelAddMoneyV2.getResponse()) != null) {
                    if (StringsKt.startsWith$default(response.getLimitMessage().toString(), "UDL", false, 2, (Object) null)) {
                        CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                        String string2 = response.getLimitMessage().toString();
                        CuakH3s9.MY3jR mY3jR2 = CuakH3s9.MY3jR.WALLET_LIMIT;
                        WalletLimitsResponseModelAddMoneyV2 walletLimitsResponseModelAddMoneyV3 = (WalletLimitsResponseModelAddMoneyV2) wg91SLQ.eszJ2B0a();
                        if (walletLimitsResponseModelAddMoneyV3 == null || (string = walletLimitsResponseModelAddMoneyV3.getStatusMessage()) == null) {
                            string = mY3jR.getString(Kuh1mAB7.err_network_delay_msg);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        mY3jR.hKDYFgjB(cuakH3s9.zDWsfFRp(string2, mY3jR2, string), new Function0() { // from class: U7.NUIvmoc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.paytmbank.bankmt.moneytransfer.MY3jR.ybuvckV(this.njNibPNp);
                            }
                        });
                    } else {
                        CuakH3s9 cuakH3s10 = CuakH3s9.eszJ2B0a;
                        String string3 = response.getLimitMessage().toString();
                        CuakH3s9.MY3jR mY3jR3 = CuakH3s9.MY3jR.WALLET_LIMIT;
                        String message = response.getMessage();
                        if (message == null) {
                            message = mY3jR.getString(Kuh1mAB7.err_network_delay_msg);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        mY3jR.hKDYFgjB(cuakH3s10.zDWsfFRp(string3, mY3jR3, message), new Function0() { // from class: U7.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.paytmbank.bankmt.moneytransfer.MY3jR.rTaR0(this.njNibPNp);
                            }
                        });
                    }
                }
            }
        } else if (i10 == 2) {
            mY3jR.n();
            yuVF0a(mY3jR, false, 1, null);
            mY3jR.o5jRF(wg91SLQ.aXYSYCVY(), new Function0() { // from class: U7.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.h0P4LE(this.njNibPNp);
                }
            }, new Function0() { // from class: U7.Gyx10a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.mJ8rD82V(this.njNibPNp);
                }
            });
        } else if (i10 != 3) {
            mY3jR.n();
            yuVF0a(mY3jR, false, 1, null);
            mY3jR.o5jRF(wg91SLQ.aXYSYCVY(), new Function0() { // from class: U7.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.b4SuACK(this.njNibPNp);
                }
            }, new Function0() { // from class: U7.U080F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.vxfwH(this.njNibPNp);
                }
            });
        } else {
            mY3jR.mCGnzV2j();
        }
        return Unit.INSTANCE;
    }

    public static final Unit cAStK(MY3jR mY3jR) {
        mY3jR.yhZm6();
        return Unit.INSTANCE;
    }

    public static final Unit catQJwg(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit dtqdTx(MY3jR mY3jR, Ref.ObjectRef objectRef) {
        mY3jR.isDuringCallPaymentAllowed = true;
        T t10 = objectRef.element;
        if (t10 != 0 && (t10 instanceof com.paytmbank.bankmt.XbU7b)) {
            Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.BankMtDuringCallPaymentWarningDialogFragment");
            ((com.paytmbank.bankmt.XbU7b) t10).dismissAllowingStateLoss();
            objectRef.element = null;
        }
        return Unit.INSTANCE;
    }

    public static final Unit ekiPo(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit f5ULtAb(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit fHcjTPEy(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void fNlKEW8(MY3jR mY3jR) {
        BankMtTopSheetBehavior.Companion companion = BankMtTopSheetBehavior.INSTANCE;
        E e10 = mY3jR.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        companion.aXYSYCVY(e10.f1047v).mTWLV(3);
    }

    public static final void gPR8wSDL(final MY3jR mY3jR, View view, boolean z10) {
        E e10 = null;
        if (!z10) {
            if (mY3jR.getContext() != null) {
                E e11 = mY3jR.binding;
                if (e11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    e10 = e11;
                }
                e10.f1042q.f1705r.setHint(mY3jR.getString(Kuh1mAB7.bank_mt_money_transfer_add_message));
                return;
            }
            return;
        }
        E e12 = mY3jR.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        e12.f1042q.f1705r.setHint("");
        E e13 = mY3jR.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e10 = e13;
        }
        e10.f1042q.f1705r.post(new Runnable() { // from class: U7.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                com.paytmbank.bankmt.moneytransfer.MY3jR.k1LND7E1(this.njNibPNp);
            }
        });
    }

    public static final Unit gQPRgpV(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit h0P4LE(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final boolean hTBFqFPh(MY3jR mY3jR, View view, MotionEvent motionEvent) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null && true == com.paytmbank.bankmt.AXWzg4r.eszJ2B0a.rjljd6i(activity)) {
            F2eIDhA8.eszJ2B0a.zDWsfFRp(mY3jR.getActivity());
        }
        return true;
    }

    public static final void hYBrF(MY3jR mY3jR, View view) {
        mY3jR.akPTh9t();
    }

    public static final void k1LND7E1(MY3jR mY3jR) {
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        E e10 = mY3jR.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        BankMtCommentsEditText messageEdittext = e10.f1042q.f1705r;
        Intrinsics.checkNotNullExpressionValue(messageEdittext, "messageEdittext");
        kph7zx6.dUI84(messageEdittext, mY3jR.getActivity());
    }

    public static final Unit l67YuttP(MY3jR mY3jR, Triple triple) {
        if (((Boolean) triple.getFirst()).booleanValue()) {
            E e10 = mY3jR.binding;
            E e11 = null;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            e10.f1042q.f1689b.setText((CharSequence) triple.getSecond());
            E e12 = mY3jR.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            e12.f1042q.f1689b.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(mY3jR.requireContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_error_separator_view_color));
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e13 = mY3jR.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e13 = null;
            }
            TextView amountErrorTv = e13.f1042q.f1689b;
            Intrinsics.checkNotNullExpressionValue(amountErrorTv, "amountErrorTv");
            com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, amountErrorTv, false, 1, null);
            E e14 = mY3jR.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e14 = null;
            }
            BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = e14.f1042q.f1690c;
            Context context = mY3jR.getContext();
            int i10 = O0DWnU.bank_mt_shake_1sec;
            bankMtCustomAmountTextInputEditText.startAnimation(AnimationUtils.loadAnimation(context, i10));
            E e15 = mY3jR.binding;
            if (e15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e11 = e15;
            }
            e11.f1042q.f1708u.startAnimation(AnimationUtils.loadAnimation(mY3jR.getContext(), i10));
        }
        return Unit.INSTANCE;
    }

    public static final void lF33E(MY3jR mY3jR) {
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        E e10 = mY3jR.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        BankMtCommentsEditText messageEdittext = e10.f1042q.f1705r;
        Intrinsics.checkNotNullExpressionValue(messageEdittext, "messageEdittext");
        kph7zx6.dUI84(messageEdittext, mY3jR.getActivity());
    }

    public static final void lJbmTkk(MY3jR mY3jR, View view) {
        E e10 = mY3jR.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1701n.requestFocus();
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        E e12 = mY3jR.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        BankMtCustomAmountTextInputEditText internationalAmountEt = e11.f1042q.f1701n;
        Intrinsics.checkNotNullExpressionValue(internationalAmountEt, "internationalAmountEt");
        kph7zx6.dUI84(internationalAmountEt, mY3jR.getActivity());
    }

    public static final Unit mJ8rD82V(MY3jR mY3jR) {
        mY3jR.d();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void nixfT0(MY3jR mY3jR, Activity activity, String str, String str2, boolean z10, boolean z11, String str3, String str4, String str5, I8loLBkM.RFQ3AA8 rfq3aa8, I8loLBkM.MY3jR mY3jR2, I8loLBkM.AAnYcst aAnYcst, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnDismissListener onDismissListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        mY3jR.iQdQxA(activity, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? false : z10, (i10 & 16) == 0 ? z11 : false, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : rfq3aa8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : mY3jR2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : aAnYcst, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : onCancelListener, (i10 & 4096) != 0 ? null : onDismissListener);
    }

    public static final Unit oc8Tbfa(MY3jR mY3jR) {
        D d10 = mY3jR.bankMtEASViewModel;
        D d11 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        D d12 = mY3jR.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d11 = d12;
        }
        d10.xaBTL6e(d11.kYt7w());
        return Unit.INSTANCE;
    }

    public static final Unit ofGNXQ6U(MY3jR mY3jR) {
        mY3jR.yhZm6();
        return Unit.INSTANCE;
    }

    public static final Unit rTaR0(MY3jR mY3jR) {
        mY3jR.yhZm6();
        return Unit.INSTANCE;
    }

    public static final Unit rqdlQdup(MY3jR mY3jR) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit uQYm2Wum(MY3jR mY3jR) {
        D d10 = mY3jR.bankMtEASViewModel;
        D d11 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        D d12 = mY3jR.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d11 = d12;
        }
        d10.xaBTL6e(d11.kYt7w());
        return Unit.INSTANCE;
    }

    public static final Unit verQq(final MY3jR mY3jR, Wg91SLQ wg91SLQ) {
        int i10 = AAnYcst.eszJ2B0a[wg91SLQ.eLbhX59K().ordinal()];
        if (i10 == 1) {
            mY3jR.B();
            Q qVxViW = mY3jR.vxViW();
            if (qVxViW != null) {
                qVxViW.uTIfLNK0();
            }
            XaeRKn xaeRKn = (XaeRKn) wg91SLQ.eszJ2B0a();
            if (xaeRKn != null && !mY3jR.l9JoL(xaeRKn.aXYSYCVY(), xaeRKn.eszJ2B0a())) {
                mY3jR.xUx1Ru(xaeRKn.aXYSYCVY());
                mY3jR.nXpFZpm(xaeRKn.eszJ2B0a());
            }
        } else if (i10 == 2) {
            mY3jR.B();
            mY3jR.o5jRF(wg91SLQ.aXYSYCVY(), new Function0() { // from class: U7.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.fHcjTPEy(this.njNibPNp);
                }
            }, new Function0() { // from class: U7.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.oc8Tbfa(this.njNibPNp);
                }
            });
        } else if (i10 != 3) {
            mY3jR.B();
            mY3jR.o5jRF(wg91SLQ.aXYSYCVY(), new Function0() { // from class: U7.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.gQPRgpV(this.njNibPNp);
                }
            }, new Function0() { // from class: U7.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.uQYm2Wum(this.njNibPNp);
                }
            });
        } else {
            mY3jR.mCGnzV2j();
        }
        return Unit.INSTANCE;
    }

    public static final Unit vxfwH(MY3jR mY3jR) {
        mY3jR.d();
        return Unit.INSTANCE;
    }

    public static final Unit ybuvckV(MY3jR mY3jR) {
        mY3jR.ncaY0ovd();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void yuVF0a(MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        mY3jR.c(z10);
    }

    public static final void zqnm7T(MY3jR mY3jR, View view) {
        E e10 = mY3jR.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1690c.requestFocus();
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        E e12 = mY3jR.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        BankMtCustomAmountTextInputEditText amountEt = e11.f1042q.f1690c;
        Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
        kph7zx6.dUI84(amountEt, mY3jR.getActivity());
    }

    public final void B() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        View root = e10.f1021D.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        aXWzg4r.eLbhX59K(root);
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e11 = null;
        }
        ConstraintLayout root2 = e11.f1020C;
        Intrinsics.checkNotNullExpressionValue(root2, "root");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, root2, false, 1, null);
        u();
    }

    @Override // com.paytmbank.bankmt.PNhZ1c
    public void a() {
        EY5bX onBackPressedDispatcher;
        if (getActivity() instanceof BankMoneyTransferEnterAmountActivity) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    public final void aDOYv() {
        TwoFaPassCodeStatus twoFaPassCodeStatus;
        Object obj;
        int i10;
        a0 a0VarQ1ORKN;
        L lRjljd6i;
        X xQLLw0g;
        a0 a0VarQ1ORKN2;
        a0 a0VarQ1ORKN3;
        String strYxejkub;
        Double doubleOrNull;
        a0 a0VarQ1ORKN4;
        Boolean boolUTIfLNK0;
        X xQLLw0g2;
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        if (d10.mnnFu()) {
            RiskInformationController.aXYSYCVY().ivfTYNl().setGalleryScan(true);
            RiskInformationController.aXYSYCVY().ivfTYNl().setLatitude(p497q7.LNd998w.mK94T(getContext()));
            RiskInformationController.aXYSYCVY().ivfTYNl().setLongitude(p497q7.LNd998w.gA0EO(getContext()));
        }
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        hjl7J();
        Q qVxViW = vxViW();
        String strRjljd6i = (qVxViW == null || (xQLLw0g2 = qVxViW.qLLw0g()) == null) ? null : xQLLw0g2.rjljd6i();
        Q qVxViW2 = vxViW();
        boolean zBooleanValue = (qVxViW2 == null || (a0VarQ1ORKN4 = qVxViW2.q1ORKN()) == null || (boolUTIfLNK0 = a0VarQ1ORKN4.uTIfLNK0()) == null) ? true : boolUTIfLNK0.booleanValue();
        Q qVxViW3 = vxViW();
        double dDoubleValue = (qVxViW3 == null || (a0VarQ1ORKN3 = qVxViW3.q1ORKN()) == null || (strYxejkub = a0VarQ1ORKN3.yxejkub()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(strYxejkub)) == null) ? 0.0d : doubleOrNull.doubleValue();
        Q qVxViW4 = vxViW();
        Boolean boolRJCQt16 = (qVxViW4 == null || (a0VarQ1ORKN2 = qVxViW4.q1ORKN()) == null) ? null : a0VarQ1ORKN2.rJCQt16();
        if (Intrinsics.areEqual(boolRJCQt16, Boolean.TRUE)) {
            twoFaPassCodeStatus = TwoFaPassCodeStatus.PASSCODE_EXIST;
        } else {
            twoFaPassCodeStatus = Intrinsics.areEqual(boolRJCQt16, Boolean.FALSE) ? TwoFaPassCodeStatus.PASSCODE_DOES_NOT_EXIST : TwoFaPassCodeStatus.UNKNOWN_STATUS;
        }
        O1 o10 = new O1(strRjljd6i, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new F1(zBooleanValue, dDoubleValue, twoFaPassCodeStatus), false, 196606, null);
        o10.rJCQt16(eLbhX59K());
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d11 = null;
        }
        o10.eLbhX59K(k5jtefQd(d11.fxjjp3L()));
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d12 = null;
        }
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        o10.qLLw0g(d12.cS1hSU(String.valueOf(e10.f1042q.f1705r.getText())));
        D d13 = this.bankMtEASViewModel;
        if (d13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d13 = null;
        }
        String strO8XBpFs = d13.o8XBpFs();
        if (strO8XBpFs == null) {
            strO8XBpFs = "";
        }
        o10.eImdmIyv(k5jtefQd(strO8XBpFs));
        o10.rjljd6i("");
        Q qVxViW5 = vxViW();
        o10.n84TFkA9((qVxViW5 == null || (xQLLw0g = qVxViW5.qLLw0g()) == null) ? null : xQLLw0g.dUI84());
        D d14 = this.bankMtEASViewModel;
        if (d14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d14 = null;
        }
        o10.rtsRj(d14.kYt7w());
        Q qVxViW6 = vxViW();
        o10.yxejkub((qVxViW6 == null || (lRjljd6i = qVxViW6.rjljd6i()) == null) ? null : lRjljd6i.osx7Pl0E());
        o10.uTIfLNK0("");
        D d15 = this.bankMtEASViewModel;
        if (d15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d15 = null;
        }
        o10.oZ7qYn(Boolean.valueOf(d15.hOufK()));
        D d16 = this.bankMtEASViewModel;
        if (d16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d16 = null;
        }
        o10.aXYSYCVY(Boolean.valueOf(d16.ahxwvx7()));
        D d17 = this.bankMtEASViewModel;
        if (d17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d17 = null;
        }
        o10.ivfTYNl(Boolean.valueOf(d17.m8rcW6()));
        D d18 = this.bankMtEASViewModel;
        if (d18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d18 = null;
        }
        o10.sMxPLer(d18.eGN7m5());
        o10.osx7Pl0E(odQfI1());
        D d19 = this.bankMtEASViewModel;
        if (d19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d19 = null;
        }
        d19.hk3cm(o10);
        D d20 = this.bankMtEASViewModel;
        if (d20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d20 = null;
        }
        Q qGUh8W = d20.gUh8W();
        o10.eImdmIyv(String.valueOf((qGUh8W == null || (a0VarQ1ORKN = qGUh8W.q1ORKN()) == null) ? null : a0VarQ1ORKN.rjljd6i()));
        if (TextUtils.isEmpty(o10.mK94T())) {
            return;
        }
        String strEszJ2B0a = o10.eszJ2B0a();
        if (TextUtils.isEmpty(strEszJ2B0a != null ? strEszJ2B0a : "")) {
            return;
        }
        String strEszJ2B0a2 = o10.eszJ2B0a();
        double d21 = strEszJ2B0a2 != null ? Double.parseDouble(strEszJ2B0a2) : 0.0d;
        String strMK94T = o10.mK94T();
        if (d21 <= (strMK94T != null ? Double.parseDouble(strMK94T) : 0.0d)) {
            zQo6G();
            l();
            D d22 = this.bankMtEASViewModel;
            if (d22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d22 = null;
            }
            O1 o1ZqwV0 = d22.zqwV0();
            if (o1ZqwV0 != null) {
                com.paytmbank.bankmt.JmXmcSi jmXmcSi = com.paytmbank.bankmt.JmXmcSi.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                JmXmcSi jmXmcSi2 = this.walletListener;
                E e11 = this.binding;
                if (e11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e11 = null;
                }
                FrameLayout frameLayoutAnimation = e11.f1034i;
                Intrinsics.checkNotNullExpressionValue(frameLayoutAnimation, "frameLayoutAnimation");
                jmXmcSi.aXYSYCVY(fragmentActivityRequireActivity, this, o1ZqwV0, jmXmcSi2, frameLayoutAnimation);
                return;
            }
            return;
        }
        boolean z10 = false;
        try {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                return;
            }
            if (!activity2.isFinishing()) {
                try {
                    nixfT0(this, activity2, "Insufficient Amount", "Please try with lower amount for wallet transfer", false, false, null, getString(Kuh1mAB7.f1269ok), null, null, null, new NUIvmoc(), new DialogInterface.OnCancelListener() { // from class: U7.XbU7b
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            com.paytmbank.bankmt.moneytransfer.MY3jR.qCGxj(dialogInterface);
                        }
                    }, null, 5040, null);
                } catch (Exception e12) {
                    e = e12;
                    z10 = false;
                    obj = null;
                    i10 = 1;
                }
            }
            n();
            z10 = false;
            obj = null;
            i10 = 1;
            try {
                yuVF0a(this, false, 1, null);
                Unit unit = Unit.INSTANCE;
                return;
            } catch (Exception e13) {
                e = e13;
            }
        } catch (Exception e14) {
            e = e14;
            obj = null;
            i10 = 1;
        }
        e.printStackTrace();
        n();
        yuVF0a(this, z10, i10, obj);
        f4bPf();
        Unit unit2 = Unit.INSTANCE;
    }

    public final void akPTh9t() {
        BankMtTopSheetBehavior.Companion companion = BankMtTopSheetBehavior.INSTANCE;
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        if (companion.aXYSYCVY(e10.f1047v).getMState() != 3) {
            E e11 = this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            companion.aXYSYCVY(e11.f1047v).mTWLV(4);
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            e12.f1048w.setBackground(null);
            return;
        }
        try {
            E e13 = this.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e13 = null;
            }
            companion.aXYSYCVY(e13.f1047v).mTWLV(4);
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e14 = null;
            }
            QwG7ExJ.eszJ2B0a(e14.f1026a, 1);
            Context context = getContext();
            if (context != null) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytmbank.bankmt.QLaNltKD.bank_mt_color_8a101010)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent)));
                valueAnimatorOfObject.setDuration(100L);
                valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: U7.VVpVRy
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        com.paytmbank.bankmt.moneytransfer.MY3jR.bbm3Ae8Q(this.eszJ2B0a, valueAnimator);
                    }
                });
                Intrinsics.checkNotNull(valueAnimatorOfObject);
                valueAnimatorOfObject.addListener(new N1vNRFSd());
            }
        } catch (Exception unused) {
            BankMtTopSheetBehavior.Companion companion2 = BankMtTopSheetBehavior.INSTANCE;
            E e15 = this.binding;
            if (e15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e15 = null;
            }
            companion2.aXYSYCVY(e15.f1047v).mTWLV(4);
            E e16 = this.binding;
            if (e16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e16 = null;
            }
            e16.f1048w.setBackground(null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void awwDYus() {
        Context context = getContext();
        if (context != null) {
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytmbank.bankmt.QLaNltKD.bank_mt_theme_default_color);
            int iMTWLV = xg1i86h.LNd998w.mTWLV(iELbhX59K, (int) (((double) Color.alpha(iELbhX59K)) * 0.6d));
            E e10 = this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            e10.f1042q.f1689b.setTextColor(iMTWLV);
        }
    }

    @Override // com.paytmbank.bankmt.PNhZ1c
    public void b() {
        nZA6mbkU();
    }

    public final void b2Rm3GCi(g1 paymentOptionItem) {
        int iELbhX59K;
        String strA = paymentOptionItem.a();
        E e10 = null;
        if (strA == null || StringsKt.isBlank(strA)) {
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e11 = this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e11;
            }
            TextView subHeadingTv = e10.f1043r.f1440A;
            Intrinsics.checkNotNullExpressionValue(subHeadingTv, "subHeadingTv");
            aXWzg4r.eLbhX59K(subHeadingTv);
            return;
        }
        com.paytmbank.bankmt.AXWzg4r aXWzg4r2 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        TextView checkBalanceTv = e12.f1043r.f1457j;
        Intrinsics.checkNotNullExpressionValue(checkBalanceTv, "checkBalanceTv");
        aXWzg4r2.eLbhX59K(checkBalanceTv);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1043r.f1440A.setText(paymentOptionItem.a());
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e14 = null;
        }
        TextView subHeadingTv2 = e14.f1043r.f1440A;
        Intrinsics.checkNotNullExpressionValue(subHeadingTv2, "subHeadingTv");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r2, subHeadingTv2, false, 1, null);
        E e15 = this.binding;
        if (e15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e15 = null;
        }
        e15.f1043r.f1440A.setAlpha(1.0f);
        E e16 = this.binding;
        if (e16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e16 = null;
        }
        e16.f1043r.f1440A.setSelected(true);
        try {
            String strB = paymentOptionItem.b();
            if (strB != null) {
                iELbhX59K = Color.parseColor(strB);
            } else {
                E e17 = this.binding;
                if (e17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e17 = null;
                }
                iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(e17.f1020C.getContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_color_text_black);
            }
        } catch (Exception unused) {
            E e18 = this.binding;
            if (e18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e18 = null;
            }
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(e18.f1020C.getContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_color_text_black);
        }
        E e19 = this.binding;
        if (e19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e19 = null;
        }
        e19.f1043r.f1440A.setTextColor(iELbhX59K);
        E e20 = this.binding;
        if (e20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e20 = null;
        }
        e20.f1043r.f1440A.setOnClickListener(null);
    }

    public final void bPMWP() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        d10.nTsRtF9().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: U7.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.paytmbank.bankmt.moneytransfer.MY3jR.l67YuttP(this.njNibPNp, (Triple) obj);
            }
        }));
    }

    public final void bdisc7a() {
        try {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            nixfT0(this, activity, getString(Kuh1mAB7.bank_mt_no_network_title), getString(Kuh1mAB7.bank_mt_no_network_desc), false, false, null, getString(Kuh1mAB7.f1269ok), null, null, null, null, null, null, 8112, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.bankmt.PNhZ1c
    public void c() {
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        ImageView arrowIv = e10.f1043r.f1449b;
        Intrinsics.checkNotNullExpressionValue(arrowIv, "arrowIv");
        arrowIv.getVisibility();
    }

    public final void c1pvtY(String url, String initials) {
        if (StringsKt.isBlank(url) && StringsKt.isBlank(initials)) {
            return;
        }
        D d10 = this.bankMtEASViewModel;
        E e10 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        if (StringsKt.equals(url, d10.rGuJugJ(), true)) {
            return;
        }
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e10 = e11;
        }
        AppCompatImageView receiverImageView = e10.f1045t;
        Intrinsics.checkNotNullExpressionValue(receiverImageView, "receiverImageView");
        kph7zx6.rjljd6i(url, receiverImageView, "MTCJRGTMConstants.VERTICAL_MT", "Events.Screen.ENTER_AMOUNT", new W7Cnq5(url, initials));
    }

    public final void cHqesYC() {
        Bundle arguments;
        Bundle arguments2;
        D d10 = null;
        if (getArguments() != null && (arguments2 = getArguments()) != null && arguments2.containsKey("enter_amount_flow")) {
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable("enter_amount_flow") : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.model.BankMtEnterAmountFlows");
            this.mBankMtEnterAmountFlows = (com.paytmbank.bankmt.Gyx10a) serializable;
        }
        if (getArguments() == null || (arguments = getArguments()) == null || !arguments.containsKey(Q.class.getSimpleName())) {
            return;
        }
        Bundle arguments4 = getArguments();
        Q q10 = arguments4 != null ? (Q) arguments4.getParcelable(Q.class.getSimpleName()) : null;
        if (q10 == null) {
            q10 = null;
        }
        if (q10 != null) {
            D d11 = this.bankMtEASViewModel;
            if (d11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d11 = null;
            }
            d11.p5ixf7A(q10);
            Gson gson = new Gson();
            D d12 = this.bankMtEASViewModel;
            if (d12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            } else {
                d10 = d12;
            }
            gson.toJson(d10.gUh8W());
        }
    }

    public final boolean dxmdhl6() {
        L lRjljd6i;
        g1 g1VarRjljd6i;
        a0 a0VarQ1ORKN;
        D d10 = this.bankMtEASViewModel;
        E e10 = null;
        E e11 = null;
        D d11 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Q qGUh8W = d10.gUh8W();
        Double dRjljd6i = (qGUh8W == null || (a0VarQ1ORKN = qGUh8W.q1ORKN()) == null) ? null : a0VarQ1ORKN.rjljd6i();
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d12 = null;
        }
        String strFxjjp3L = d12.fxjjp3L();
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        double dN84TFkA9 = kph7zx6.n84TFkA9(strFxjjp3L);
        if (TextUtils.isEmpty(strFxjjp3L) || dN84TFkA9 == 0.0d) {
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            e12.f1042q.f1689b.setText(getString(Kuh1mAB7.bank_mt_enter_amount_empty_error));
            E e13 = this.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e13 = null;
            }
            e13.f1042q.f1689b.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_error_separator_view_color));
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e14 = null;
            }
            TextView amountErrorTv = e14.f1042q.f1689b;
            Intrinsics.checkNotNullExpressionValue(amountErrorTv, "amountErrorTv");
            com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, amountErrorTv, false, 1, null);
            E e15 = this.binding;
            if (e15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e15 = null;
            }
            e15.f1042q.f1689b.requestFocus();
            E e16 = this.binding;
            if (e16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e16 = null;
            }
            BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = e16.f1042q.f1690c;
            Context context = getContext();
            int i10 = O0DWnU.bank_mt_shake_1sec;
            bankMtCustomAmountTextInputEditText.startAnimation(AnimationUtils.loadAnimation(context, i10));
            E e17 = this.binding;
            if (e17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e17 = null;
            }
            e17.f1042q.f1708u.startAnimation(AnimationUtils.loadAnimation(getContext(), i10));
            yuVF0a(this, false, 1, null);
            n();
            E e18 = this.binding;
            if (e18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e18;
            }
            BankMtCustomAmountTextInputEditText amountEt = e10.f1042q.f1690c;
            Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
            kph7zx6.dUI84(amountEt, getActivity());
            f4bPf();
            return false;
        }
        Q qVxViW = vxViW();
        if (!Intrinsics.areEqual((qVxViW == null || (lRjljd6i = qVxViW.rjljd6i()) == null || (g1VarRjljd6i = lRjljd6i.rjljd6i()) == null) ? null : g1VarRjljd6i.d(), "WALLET") || dRjljd6i == null || dRjljd6i.doubleValue() >= dN84TFkA9) {
            D d13 = this.bankMtEASViewModel;
            if (d13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            } else {
                d11 = d13;
            }
            d11.vtWRdB6(F2eIDhA8.eszJ2B0a.eLbhX59K(strFxjjp3L));
            return true;
        }
        E e19 = this.binding;
        if (e19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e19 = null;
        }
        e19.f1042q.f1689b.setText(getString(Kuh1mAB7.bank_mt_wallet_interop_balance_low));
        E e20 = this.binding;
        if (e20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e20 = null;
        }
        e20.f1042q.f1689b.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_error_separator_view_color));
        com.paytmbank.bankmt.AXWzg4r aXWzg4r2 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e21 = this.binding;
        if (e21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e21 = null;
        }
        TextView amountErrorTv2 = e21.f1042q.f1689b;
        Intrinsics.checkNotNullExpressionValue(amountErrorTv2, "amountErrorTv");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r2, amountErrorTv2, false, 1, null);
        E e22 = this.binding;
        if (e22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e22 = null;
        }
        e22.f1042q.f1689b.requestFocus();
        E e23 = this.binding;
        if (e23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e23 = null;
        }
        BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText2 = e23.f1042q.f1690c;
        Context context2 = getContext();
        int i11 = O0DWnU.bank_mt_shake_1sec;
        bankMtCustomAmountTextInputEditText2.startAnimation(AnimationUtils.loadAnimation(context2, i11));
        E e24 = this.binding;
        if (e24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e24 = null;
        }
        e24.f1042q.f1708u.startAnimation(AnimationUtils.loadAnimation(getContext(), i11));
        yuVF0a(this, false, 1, null);
        n();
        E e25 = this.binding;
        if (e25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e25;
        }
        BankMtCustomAmountTextInputEditText amountEt2 = e11.f1042q.f1690c;
        Intrinsics.checkNotNullExpressionValue(amountEt2, "amountEt");
        kph7zx6.dUI84(amountEt2, getActivity());
        f4bPf();
        return false;
    }

    @Override // com.paytmbank.bankmt.PNhZ1c
    public void e() {
        v();
    }

    public final void eKMa02P() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Double dRJZoEBN = d10.rJZoEBN();
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d11 = null;
        }
        D.MY3jR mY3jR = D.MY3jR.WALLET;
        Double dQ621agW = d11.q621agW(mY3jR);
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d12 = null;
        }
        if (kph7zx6.qLLw0g(d12.fxjjp3L(), dRJZoEBN != null ? dRJZoEBN.doubleValue() : 1.0d, dQ621agW != null ? dQ621agW.doubleValue() : 10000.0d)) {
            if (p497q7.LNd998w.dhljW(getActivity())) {
                aDOYv();
                return;
            }
            try {
                FragmentActivity activity = getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                nixfT0(this, activity, getString(Kuh1mAB7.bank_mt_no_network_title), getString(Kuh1mAB7.bank_mt_no_network_desc), false, false, null, getString(Kuh1mAB7.f1269ok), null, null, null, new Bv3FS(), null, null, 7088, null);
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                n();
                yuVF0a(this, false, 1, null);
                f4bPf();
                return;
            }
        }
        double dDoubleValue = dQ621agW != null ? dQ621agW.doubleValue() : 10000.0d;
        double dDoubleValue2 = dRJZoEBN != null ? dRJZoEBN.doubleValue() : 1.0d;
        D d13 = this.bankMtEASViewModel;
        if (d13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d13 = null;
        }
        zHXKq7(dDoubleValue, mY3jR, dDoubleValue2, d13.fxjjp3L());
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e11 = null;
        }
        BankMtCustomAmountTextInputEditText amountEt = e11.f1042q.f1690c;
        Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
        kph7zx6.dUI84(amountEt, getActivity());
        n();
        yuVF0a(this, false, 1, null);
        f4bPf();
    }

    public final void eLTtT(ConstraintLayout root) {
        ViewTreeObserver viewTreeObserver = root.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new RFQ3AA8(root));
        }
    }

    public final String eLbhX59K() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        String strUGNMI = d10.uGNMI();
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d11 = null;
        }
        String strOTNo2 = oTNo2(strUGNMI, d11.kwniG());
        String str = StringsKt.isBlank(strOTNo2) ? null : strOTNo2;
        if (str != null) {
            return str;
        }
        String strT = t();
        return strT == null ? "" : strT;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    public final void eYV4OT() {
        String string;
        if (getContext() != null) {
            i73tA();
            E e10 = this.binding;
            E e11 = null;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            TextView textView = e10.f1043r.f1457j;
            F2eIDhA8 f2eIDhA8 = F2eIDhA8.eszJ2B0a;
            D d10 = this.bankMtEASViewModel;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            String strZPJpxWz = f2eIDhA8.zPJpxWz(d10.o8XBpFs());
            if (strZPJpxWz == null) {
                string = getString(Kuh1mAB7.bank_mt_wallet_available_balance);
                Intrinsics.checkNotNullExpressionValue(string, "run(...)");
            } else {
                if (StringsKt.isBlank(strZPJpxWz)) {
                    strZPJpxWz = null;
                }
                if (strZPJpxWz == null || (string = getString(Kuh1mAB7.bank_mt_wallet_new_balance, strZPJpxWz)) == null) {
                    string = getString(Kuh1mAB7.bank_mt_wallet_available_balance);
                    Intrinsics.checkNotNullExpressionValue(string, "run(...)");
                }
            }
            textView.setText(string);
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e11 = e12;
            }
            e11.f1043r.f1457j.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_color_text_black));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    public final void eeNMl(AMCashWalletV2 data) {
        boolean z10;
        Boolean boolValueOf;
        a0 a0VarQ1ORKN;
        AMCashWalletResponse response;
        List<AMSubWallet> subWalletDetailList;
        AMCashWalletResponse response2;
        String strQLLw0g = null;
        UserWalletFreezeDetails userWalletFreezeDetails = (data == null || (response2 = data.getResponse()) == null) ? null : response2.getUserWalletFreezeDetails();
        boolean z11 = false;
        if (userWalletFreezeDetails == null || !userWalletFreezeDetails.getActive()) {
            z10 = false;
        } else {
            userWalletFreezeDetails.getFreezeStatus();
            String freezeCode = userWalletFreezeDetails.getFreezeCode();
            if (freezeCode == null || freezeCode.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        boolean z12 = userWalletFreezeDetails != null && userWalletFreezeDetails.getActive() && (userWalletFreezeDetails.getFreezeStatus() == 0 || userWalletFreezeDetails.getFreezeStatus() == 1);
        boolean z13 = userWalletFreezeDetails != null && userWalletFreezeDetails.getActive() && (userWalletFreezeDetails.getFreezeStatus() == 2 || userWalletFreezeDetails.getFreezeStatus() == 3);
        boolean z14 = (userWalletFreezeDetails == null || userWalletFreezeDetails.getActive()) ? false : true;
        if (data == null || (response = data.getResponse()) == null || (subWalletDetailList = response.getSubWalletDetailList()) == null) {
            boolValueOf = null;
        } else {
            if (!subWalletDetailList.isEmpty()) {
                for (AMSubWallet aMSubWallet : subWalletDetailList) {
                    if (Intrinsics.areEqual(aMSubWallet.getSubWalletName(), "Main") && aMSubWallet.getId() == 1 && aMSubWallet.getStatus() == 4) {
                        z11 = true;
                        break;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z11);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            hKDYFgjB("Your wallet is closed. Please open your wallet on wallet homepage.", new Function0() { // from class: U7.H8UuVVi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.f5ULtAb(this.njNibPNp);
                }
            });
            return;
        }
        if (z14) {
            hKDYFgjB("Your wallet is inactive. Kindly complete remedy journey on wallet homepage", new Function0() { // from class: U7.LksRT6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.ofGNXQ6U(this.njNibPNp);
                }
            });
            return;
        }
        if (!z10 && (!z12 || z13)) {
            m();
            r3XKhbvb(data, z13);
            return;
        }
        if (zECWbFJ()) {
            o();
            return;
        }
        m();
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Q qGUh8W = d10.gUh8W();
        if (qGUh8W != null && (a0VarQ1ORKN = qGUh8W.q1ORKN()) != null) {
            strQLLw0g = a0VarQ1ORKN.qLLw0g();
        }
        e(strQLLw0g);
    }

    public final void egPsQi(TextView sourceName, g1 sourcePayment) {
        sourceName.setText("Paytm Payments Bank Wallet");
    }

    public final void egsKh() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        Group groupFromInstrument = e10.f1043r.f1461n;
        Intrinsics.checkNotNullExpressionValue(groupFromInstrument, "groupFromInstrument");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, groupFromInstrument, false, 1, null);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        Group groupAddNewBank = e11.f1043r.f1460m;
        Intrinsics.checkNotNullExpressionValue(groupAddNewBank, "groupAddNewBank");
        aXWzg4r.eLbhX59K(groupAddNewBank);
    }

    public final void f() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        d10.lAA5v0F().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: U7.EY5bX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.paytmbank.bankmt.moneytransfer.MY3jR.verQq(this.njNibPNp, (Wg91SLQ) obj);
            }
        }));
    }

    public final void f4bPf() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        TextView pay = e10.f1043r.f1465r;
        Intrinsics.checkNotNullExpressionValue(pay, "pay");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, pay, false, 1, null);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        e12.f1043r.f1471x.setBackgroundColor(0);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        Ncz6mJ.aXYSYCVY(e13.f1043r.f1471x);
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e14;
        }
        View clickWall = e11.f1043r.f1458k;
        Intrinsics.checkNotNullExpressionValue(clickWall, "clickWall");
        bankPpsExtensions.gone(clickWall);
    }

    public final void g() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        d10.lRish().observe(getViewLifecycleOwner(), new VVpVRy(new Function1() { // from class: U7.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.paytmbank.bankmt.moneytransfer.MY3jR.bnJzqfq(this.njNibPNp, (Wg91SLQ) obj);
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0163  */
    /* JADX WARN: Code duplicated, block: B:103:0x016f  */
    /* JADX WARN: Code duplicated, block: B:106:0x017a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0184  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:98:0x015f  */
    public final void h() {
        X xQLLw0g;
        String strRtsRj;
        E e10;
        Q qVxViW;
        String strYxejkub;
        E e11;
        X xQLLw0g2;
        String strRjljd6i;
        String strRtsRj2;
        String strRjljd6i2;
        String strRtsRj3;
        String strDUI84;
        String strUTIfLNK0;
        Q qVxViW2 = vxViW();
        if (qVxViW2 != null) {
            X xQLLw0g3 = qVxViW2.qLLw0g();
            String str = "";
            if (TextUtils.isEmpty(xQLLw0g3 != null ? xQLLw0g3.uTIfLNK0() : null)) {
                X xQLLw0g4 = qVxViW2.qLLw0g();
                if (TextUtils.isEmpty(xQLLw0g4 != null ? xQLLw0g4.rjljd6i() : null)) {
                    xQLLw0g = qVxViW2.qLLw0g();
                    if (xQLLw0g != null) {
                        strRtsRj = xQLLw0g.rtsRj();
                    } else {
                        strRtsRj = null;
                    }
                    if (strRtsRj != null) {
                        e10 = this.binding;
                        if (e10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            e10 = null;
                        }
                        TextView textView = e10.f1051z;
                        qVxViW = vxViW();
                        if (qVxViW != null) {
                            strYxejkub = null;
                        } else {
                            strYxejkub = null;
                        }
                        textView.setText(strYxejkub);
                        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                        e11 = this.binding;
                        if (e11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            e11 = null;
                        }
                        ImageView ivDisplayTick = e11.f1039n;
                        Intrinsics.checkNotNullExpressionValue(ivDisplayTick, "ivDisplayTick");
                        aXWzg4r.eLbhX59K(ivDisplayTick);
                    } else {
                        e10 = this.binding;
                        if (e10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            e10 = null;
                        }
                        TextView textView2 = e10.f1051z;
                        qVxViW = vxViW();
                        if (qVxViW != null) {
                            strYxejkub = null;
                        } else {
                            strYxejkub = null;
                        }
                        textView2.setText(strYxejkub);
                        com.paytmbank.bankmt.AXWzg4r aXWzg4r2 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                        e11 = this.binding;
                        if (e11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            e11 = null;
                        }
                        ImageView ivDisplayTick2 = e11.f1039n;
                        Intrinsics.checkNotNullExpressionValue(ivDisplayTick2, "ivDisplayTick");
                        aXWzg4r2.eLbhX59K(ivDisplayTick2);
                    }
                } else {
                    KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
                    X xQLLw0g5 = qVxViW2.qLLw0g();
                    if (xQLLw0g5 == null || (strRjljd6i = xQLLw0g5.rjljd6i()) == null) {
                        strRjljd6i = "";
                    }
                    X xQLLw0g6 = qVxViW2.qLLw0g();
                    if (xQLLw0g6 == null || (strRtsRj2 = xQLLw0g6.rtsRj()) == null) {
                        strRtsRj2 = "";
                    }
                    if (kph7zx6.q1ORKN(strRjljd6i, strRtsRj2)) {
                        xQLLw0g = qVxViW2.qLLw0g();
                        if (xQLLw0g != null) {
                            strRtsRj = xQLLw0g.rtsRj();
                        } else {
                            strRtsRj = null;
                        }
                        if (strRtsRj != null || StringsKt.isBlank(strRtsRj)) {
                            e10 = this.binding;
                            if (e10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                e10 = null;
                            }
                            TextView textView3 = e10.f1051z;
                            qVxViW = vxViW();
                            if (qVxViW != null || (xQLLw0g2 = qVxViW.qLLw0g()) == null) {
                                strYxejkub = null;
                            } else {
                                strYxejkub = xQLLw0g2.yxejkub();
                            }
                            textView3.setText(strYxejkub);
                            com.paytmbank.bankmt.AXWzg4r aXWzg4r3 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                            e11 = this.binding;
                            if (e11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                e11 = null;
                            }
                            ImageView ivDisplayTick3 = e11.f1039n;
                            Intrinsics.checkNotNullExpressionValue(ivDisplayTick3, "ivDisplayTick");
                            aXWzg4r3.eLbhX59K(ivDisplayTick3);
                        } else {
                            E e12 = this.binding;
                            if (e12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                e12 = null;
                            }
                            TextView textView4 = e12.f1051z;
                            com.paytmbank.bankmt.AXWzg4r aXWzg4r4 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                            X xQLLw0g7 = qVxViW2.qLLw0g();
                            textView4.setText(aXWzg4r4.aXYSYCVY(xQLLw0g7 != null ? xQLLw0g7.rtsRj() : null));
                            X xQLLw0g8 = qVxViW2.qLLw0g();
                            String strOyaOvpOs = xQLLw0g8 != null ? xQLLw0g8.oyaOvpOs() : null;
                            if (strOyaOvpOs == null || StringsKt.isBlank(strOyaOvpOs)) {
                                E e13 = this.binding;
                                if (e13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    e13 = null;
                                }
                                ImageView ivDisplayTick4 = e13.f1039n;
                                Intrinsics.checkNotNullExpressionValue(ivDisplayTick4, "ivDisplayTick");
                                aXWzg4r4.eLbhX59K(ivDisplayTick4);
                            } else {
                                E e14 = this.binding;
                                if (e14 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    e14 = null;
                                }
                                ImageView ivDisplayTick5 = e14.f1039n;
                                Intrinsics.checkNotNullExpressionValue(ivDisplayTick5, "ivDisplayTick");
                                com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r4, ivDisplayTick5, false, 1, null);
                            }
                            E e15 = this.binding;
                            if (e15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                e15 = null;
                            }
                            ImageView ivVerifiedTick = e15.f1040o;
                            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick, "ivVerifiedTick");
                            aXWzg4r4.eLbhX59K(ivVerifiedTick);
                        }
                    } else {
                        E e16 = this.binding;
                        if (e16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            e16 = null;
                        }
                        TextView textView5 = e16.f1051z;
                        X xQLLw0g9 = qVxViW2.qLLw0g();
                        textView5.setText((xQLLw0g9 == null || (strRjljd6i2 = xQLLw0g9.rjljd6i()) == null) ? null : com.paytmbank.bankmt.AXWzg4r.eszJ2B0a.aXYSYCVY(strRjljd6i2));
                        X xQLLw0g10 = qVxViW2.qLLw0g();
                        if (xQLLw0g10 != null) {
                            X xQLLw0g11 = qVxViW2.qLLw0g();
                            xQLLw0g10.jAM6dcNA(kph7zx6.rtsRj(xQLLw0g11 != null ? xQLLw0g11.rjljd6i() : null));
                        }
                    }
                }
            } else {
                E e17 = this.binding;
                if (e17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e17 = null;
                }
                TextView textView6 = e17.f1051z;
                X xQLLw0g12 = qVxViW2.qLLw0g();
                textView6.setText((xQLLw0g12 == null || (strUTIfLNK0 = xQLLw0g12.uTIfLNK0()) == null) ? null : com.paytmbank.bankmt.AXWzg4r.eszJ2B0a.aXYSYCVY(strUTIfLNK0));
                com.paytmbank.bankmt.AXWzg4r aXWzg4r5 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                E e18 = this.binding;
                if (e18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e18 = null;
                }
                ImageView ivDisplayTick6 = e18.f1039n;
                Intrinsics.checkNotNullExpressionValue(ivDisplayTick6, "ivDisplayTick");
                aXWzg4r5.eLbhX59K(ivDisplayTick6);
                X xQLLw0g13 = qVxViW2.qLLw0g();
                if (xQLLw0g13 != null) {
                    KPH7ZX6 kph7zx7 = KPH7ZX6.eszJ2B0a;
                    X xQLLw0g14 = qVxViW2.qLLw0g();
                    xQLLw0g13.jAM6dcNA(kph7zx7.rtsRj(xQLLw0g14 != null ? xQLLw0g14.uTIfLNK0() : null));
                }
            }
            X xQLLw0g15 = qVxViW2.qLLw0g();
            if (xQLLw0g15 != null && (strDUI84 = xQLLw0g15.dUI84()) != null) {
                str = strDUI84;
            }
            X xQLLw0g16 = qVxViW2.qLLw0g();
            if (xQLLw0g16 == null || (strRtsRj3 = xQLLw0g16.rJCQt16()) == null) {
                KPH7ZX6 kph7zx8 = KPH7ZX6.eszJ2B0a;
                X xQLLw0g17 = qVxViW2.qLLw0g();
                strRtsRj3 = kph7zx8.rtsRj(xQLLw0g17 != null ? xQLLw0g17.rjljd6i() : null);
            }
            c1pvtY(str, strRtsRj3);
        }
        Q qVxViW3 = vxViW();
        if (qVxViW3 != null) {
            X xQLLw0g18 = qVxViW3.qLLw0g();
            String strRjljd6i3 = xQLLw0g18 != null ? xQLLw0g18.rjljd6i() : null;
            if (strRjljd6i3 != null && !StringsKt.isBlank(strRjljd6i3)) {
                X xQLLw0g19 = qVxViW3.qLLw0g();
                String strRtsRj4 = xQLLw0g19 != null ? xQLLw0g19.rtsRj() : null;
                if (strRtsRj4 != null && !StringsKt.isBlank(strRtsRj4)) {
                    KPH7ZX6 kph7zx9 = KPH7ZX6.eszJ2B0a;
                    X xQLLw0g20 = qVxViW3.qLLw0g();
                    String strRjljd6i4 = xQLLw0g20 != null ? xQLLw0g20.rjljd6i() : null;
                    X xQLLw0g21 = qVxViW3.qLLw0g();
                    if (!kph7zx9.q1ORKN(strRjljd6i4, xQLLw0g21 != null ? xQLLw0g21.rtsRj() : null)) {
                        ot8ywK();
                        return;
                    }
                }
            }
            oUtADv();
        }
    }

    public final void hKDYFgjB(String actualMessage, Function0 onAction) {
        try {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            nixfT0(this, activity, getString(Kuh1mAB7.bank_mt_error_header), actualMessage, false, false, null, getString(Kuh1mAB7.bank_mt_ok_got_it), null, null, null, new U080F(onAction), null, null, 7088, null);
        } catch (Exception unused) {
        }
    }

    public final void hjl7J() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        TextView pay = e10.f1043r.f1465r;
        Intrinsics.checkNotNullExpressionValue(pay, "pay");
        aXWzg4r.dUI84(pay);
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e11 = null;
        }
        e11.f1043r.f1471x.setBackgroundColor(0);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        Ncz6mJ.eszJ2B0a(e12.f1043r.f1471x);
        System.currentTimeMillis();
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        View clickWall = e13.f1043r.f1458k;
        Intrinsics.checkNotNullExpressionValue(clickWall, "clickWall");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, clickWall, false, 1, null);
    }

    public final void i() {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1022E.setBackground(null);
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        ConstraintLayout receiverInstrument = e12.f1046u;
        Intrinsics.checkNotNullExpressionValue(receiverInstrument, "receiverInstrument");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, receiverInstrument, false, 1, null);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1029d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), YcaGN.bank_mt_ic_wallet));
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e14 = null;
        }
        e14.f1018A.setText("Paytm Payments Bank Wallet");
        E e15 = this.binding;
        if (e15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e15 = null;
        }
        TextView receiverSubHeader = e15.f1019B;
        Intrinsics.checkNotNullExpressionValue(receiverSubHeader, "receiverSubHeader");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, receiverSubHeader, false, 1, null);
        E e16 = this.binding;
        if (e16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e16;
        }
        e11.f1019B.setText("Balance will be credited to their wallet");
    }

    public final void i73tA() {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        Ncz6mJ.aXYSYCVY(e10.f1043r.f1456i);
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        LottieAnimationView checkBalanceLoader = e12.f1043r.f1456i;
        Intrinsics.checkNotNullExpressionValue(checkBalanceLoader, "checkBalanceLoader");
        bankPpsExtensions.gone(checkBalanceLoader);
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        TextView checkBalanceTv = e13.f1043r.f1457j;
        Intrinsics.checkNotNullExpressionValue(checkBalanceTv, "checkBalanceTv");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, checkBalanceTv, false, 1, null);
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e14;
        }
        TextView subHeadingTv = e11.f1043r.f1440A;
        Intrinsics.checkNotNullExpressionValue(subHeadingTv, "subHeadingTv");
        bankPpsExtensions.gone(subHeadingTv);
    }

    public final void iQdQxA(Activity context, String title, String message, boolean isCancelable, boolean isTomatoMode, String positiveButtonText, String neutralButtonText, String negativeButtonText, I8loLBkM.RFQ3AA8 onDialogPositiveClickListener, I8loLBkM.MY3jR onDialogNegativeClickListener, I8loLBkM.AAnYcst onDialogNeutralClickListener, DialogInterface.OnCancelListener onDialogCancelListener, DialogInterface.OnDismissListener onDialogDismissListener) {
        I8loLBkM i8loLBkM = new I8loLBkM();
        if (!isAdded() || getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return;
        }
        i8loLBkM.zDWsfFRp(context, title, message, isCancelable, isTomatoMode, positiveButtonText, neutralButtonText, negativeButtonText, onDialogPositiveClickListener, onDialogNegativeClickListener, onDialogNeutralClickListener, onDialogCancelListener, onDialogDismissListener);
    }

    public final void j() {
        g1 g1Var = new g1(null, null, null, null, null, "WALLET", null, null, null, false, null, null, null, null, null, null, null, null, "WALLET", null, "ENABLED", null, null, null, null, null, null, null, null, false, null, null, null, null, -1310753, 3, null);
        E e10 = null;
        if (Intrinsics.areEqual(g1Var.e(), "WALLET")) {
            b(true);
            E e11 = this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            TextView senderBankName = e11.f1043r.f1473z;
            Intrinsics.checkNotNullExpressionValue(senderBankName, "senderBankName");
            egPsQi(senderBankName, g1Var);
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            e12.f1043r.f1472y.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), YcaGN.bank_mt_ic_wallet));
            String strA = g1Var.a();
            if (strA != null && !StringsKt.isBlank(strA)) {
                b2Rm3GCi(g1Var);
            }
            qi41xwp();
        }
        if (Intrinsics.areEqual(g1Var.c(), SDKConstants.UPI_DISABLED)) {
            E e13 = this.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e13 = null;
            }
            e13.f1043r.f1473z.setAlpha(0.54f);
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e14;
            }
            e10.f1043r.f1472y.setAlpha(0.54f);
            return;
        }
        E e15 = this.binding;
        if (e15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e15 = null;
        }
        e15.f1043r.f1473z.setAlpha(1.0f);
        E e16 = this.binding;
        if (e16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e10 = e16;
        }
        e10.f1043r.f1472y.setAlpha(1.0f);
    }

    public final void k() {
        if (!wPmIc() || this.isDuringCallPaymentAllowed) {
            kizXFy();
        } else {
            yhHcx();
        }
    }

    public final String k5jtefQd(String input) {
        String strRJCQt16 = KPH7ZX6.eszJ2B0a.rJCQt16(input);
        try {
            return F2eIDhA8.eszJ2B0a.eLbhX59K(strRJCQt16);
        } catch (Exception unused) {
            return strRJCQt16;
        }
    }

    public final void kizXFy() {
        D d10 = this.bankMtEASViewModel;
        D d11 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        if (d10.bbHLTg0()) {
            return;
        }
        hjl7J();
        zQo6G();
        l();
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d12 = null;
        }
        D d13 = this.bankMtEASViewModel;
        if (d13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d11 = d13;
        }
        d12.lLajV96G(d11.o8XBpFs());
    }

    public final void l() {
        this.isBackDisabled = true;
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1027b.setClickable(false);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        e11.f1027b.setFocusable(false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    public final boolean l9JoL(BankMtGetUserDetailResponse bankMtGetUserDetailResponse, AMCashWalletV2 bankMtGetUserBalanceResponse) {
        boolean z10;
        String statusCode;
        String string;
        String string2;
        String string3;
        Object status;
        boolean z11 = StringsKt.equals$default(bankMtGetUserDetailResponse != null ? bankMtGetUserDetailResponse.getStatusCode() : null, CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, false, 2, null) || !(bankMtGetUserDetailResponse == null || (status = bankMtGetUserDetailResponse.getStatus()) == null || !status.equals("SUCCESS"));
        if (StringsKt.equals$default(bankMtGetUserBalanceResponse != null ? bankMtGetUserBalanceResponse.getStatusCode() : null, CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, false, 2, null)) {
            z10 = true;
        } else {
            if (StringsKt.equals$default(bankMtGetUserBalanceResponse != null ? bankMtGetUserBalanceResponse.getStatus() : null, "SUCCESS", false, 2, null)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z11 && !z10) {
            CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
            statusCode = bankMtGetUserBalanceResponse != null ? bankMtGetUserBalanceResponse.getStatusCode() : null;
            CuakH3s9.MY3jR mY3jR = CuakH3s9.MY3jR.CHECK_USER_BALANCE;
            if (bankMtGetUserBalanceResponse == null || (string3 = bankMtGetUserBalanceResponse.getStatusMessage()) == null) {
                string3 = getString(Kuh1mAB7.err_network_delay_msg);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            }
            hKDYFgjB(cuakH3s9.zDWsfFRp(statusCode, mY3jR, string3), new Function0() { // from class: U7.AXWzg4r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.rqdlQdup(this.njNibPNp);
                }
            });
            return true;
        }
        if (!z11) {
            CuakH3s9 cuakH3s10 = CuakH3s9.eszJ2B0a;
            statusCode = bankMtGetUserDetailResponse != null ? bankMtGetUserDetailResponse.getStatusCode() : null;
            CuakH3s9.MY3jR mY3jR2 = CuakH3s9.MY3jR.GET_CUSTOMER_DETAIL;
            if (bankMtGetUserDetailResponse == null || (string2 = bankMtGetUserDetailResponse.getStatusMessage()) == null) {
                string2 = getString(Kuh1mAB7.err_network_delay_msg);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            hKDYFgjB(cuakH3s10.zDWsfFRp(statusCode, mY3jR2, string2), new Function0() { // from class: U7.JmXmcSi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.ekiPo(this.njNibPNp);
                }
            });
            return true;
        }
        if (z10) {
            return false;
        }
        CuakH3s9 cuakH3s11 = CuakH3s9.eszJ2B0a;
        statusCode = bankMtGetUserBalanceResponse != null ? bankMtGetUserBalanceResponse.getStatusCode() : null;
        CuakH3s9.MY3jR mY3jR3 = CuakH3s9.MY3jR.CHECK_USER_BALANCE;
        if (bankMtGetUserBalanceResponse == null || (string = bankMtGetUserBalanceResponse.getStatusMessage()) == null) {
            string = getString(Kuh1mAB7.err_network_delay_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        hKDYFgjB(cuakH3s11.zDWsfFRp(statusCode, mY3jR3, string), new Function0() { // from class: U7.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.paytmbank.bankmt.moneytransfer.MY3jR.catQJwg(this.njNibPNp);
            }
        });
        return true;
    }

    public final void m() {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1043r.f1465r.setEnabled(false);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        e12.f1043r.f1466s.setEnabled(false);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1043r.f1466s.setAlpha(0.54f);
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e14;
        }
        e11.f1043r.f1465r.setAlpha(0.54f);
    }

    public final void m4NIP() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        Group groupFromInstrument = e10.f1043r.f1461n;
        Intrinsics.checkNotNullExpressionValue(groupFromInstrument, "groupFromInstrument");
        aXWzg4r.eLbhX59K(groupFromInstrument);
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e11 = null;
        }
        Group groupAddNewBank = e11.f1043r.f1460m;
        Intrinsics.checkNotNullExpressionValue(groupAddNewBank, "groupAddNewBank");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, groupAddNewBank, false, 1, null);
    }

    public final void mCGnzV2j() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        View root = e10.f1021D.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, root, false, 1, null);
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e11 = null;
        }
        e11.f1021D.getRoot().setOnTouchListener(new Gyx10a());
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        ConstraintLayout root2 = e12.f1020C;
        Intrinsics.checkNotNullExpressionValue(root2, "root");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, root2, false, 1, null);
    }

    public final void mEx3H() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.bankMtEASViewModel = (D) new KpPYc30(fragmentActivityRequireActivity, new VX4rr(application, fragmentActivityRequireActivity2)).eszJ2B0a(D.class);
        cHqesYC();
    }

    /* JADX INFO: renamed from: mWpOmnr5, reason: from getter */
    public final boolean getIsBackDisabled() {
        return this.isBackDisabled;
    }

    public final void mr1fTNK() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AXWzg4r(null), 3, null);
    }

    public final void n() {
        this.isBackDisabled = false;
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1027b.setClickable(true);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        e11.f1027b.setFocusable(true);
    }

    public final void nXpFZpm(AMCashWalletV2 bankMtGetUserBalanceResponse) {
        Q qVxViW = vxViW();
        if (qVxViW != null) {
            qVxViW.oZ7qYn(bankMtGetUserBalanceResponse);
        }
        eeNMl(bankMtGetUserBalanceResponse);
        eYV4OT();
    }

    public final void nZA6mbkU() {
        E e10 = null;
        try {
            E e11 = this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            QwG7ExJ.eszJ2B0a(e11.f1026a, 0);
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            e12.f1047v.postDelayed(new Runnable() { // from class: U7.ItX6BnZf
                @Override // java.lang.Runnable
                public final void run() {
                    com.paytmbank.bankmt.moneytransfer.MY3jR.fNlKEW8(this.njNibPNp);
                }
            }, 50L);
            Context context = getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent);
                int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytmbank.bankmt.QLaNltKD.bank_mt_color_8a101010);
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.setIntValues(iELbhX59K, iELbhX59K2);
                valueAnimator.setEvaluator(new ArgbEvaluator());
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: U7.GMtmhHQ
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        com.paytmbank.bankmt.moneytransfer.MY3jR.jMuFaJ(this.eszJ2B0a, valueAnimator2);
                    }
                });
                valueAnimator.setDuration(250L);
                valueAnimator.start();
            }
        } catch (Exception unused) {
            BankMtTopSheetBehavior.Companion companion = BankMtTopSheetBehavior.INSTANCE;
            E e13 = this.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e13;
            }
            companion.aXYSYCVY(e10.f1047v).mTWLV(3);
        }
    }

    public final void ncaY0ovd() {
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator != null) {
            mTCommunicator.handleDeepLink(getActivity(), "paytmmp://payment_limit", new Bundle());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void o() {
        if (this.isPayViewExpired) {
            return;
        }
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1043r.f1465r.setEnabled(true);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        e12.f1043r.f1466s.setEnabled(true);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1043r.f1466s.setAlpha(1.0f);
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e14;
        }
        e11.f1043r.f1465r.setAlpha(1.0f);
    }

    public final void o5jRF(String errorMessage, Function0 onActionNegative, Function0 onActionPositive) {
        String str;
        if (!p497q7.LNd998w.dhljW(getActivity())) {
            bdisc7a();
            return;
        }
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (!activity.isFinishing()) {
                    String string = getString(Kuh1mAB7.bank_mt_error_header);
                    if (errorMessage == null) {
                        String string2 = getString(Kuh1mAB7.err_network_delay_msg);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        str = string2;
                    } else {
                        str = errorMessage;
                    }
                    nixfT0(this, activity, string, str, false, false, p497q7.SFMiYa.RETRY, null, getString(Kuh1mAB7.bank_mt_ok_got_it), new JQAVH(onActionPositive), new HicDZW(onActionNegative), null, null, null, 7248, null);
                }
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final boolean oBgel() {
        if (pkC1aPfm() instanceof com.paytmbank.bankmt.Gyx10a.MY3jR) {
            return true;
        }
        pkC1aPfm();
        return false;
    }

    public final String oTNo2(String bankingName, String phoneBookName) {
        if (bankingName == null || StringsKt.isBlank(bankingName)) {
            return phoneBookName == null ? "" : phoneBookName;
        }
        return bankingName;
    }

    public final void oUtADv() {
        X xQLLw0g;
        X xQLLw0g2;
        Q qVxViW;
        X xQLLw0g3;
        String strQLLw0g;
        X xQLLw0g4;
        X xQLLw0g5;
        X xQLLw0g6;
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        E e11 = null;
        strYxejkub = null;
        String strYxejkub = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        ImageView ivVerifiedTick = e10.f1040o;
        Intrinsics.checkNotNullExpressionValue(ivVerifiedTick, "ivVerifiedTick");
        aXWzg4r.eLbhX59K(ivVerifiedTick);
        Q qVxViW2 = vxViW();
        String strQLLw0g2 = (qVxViW2 == null || (xQLLw0g6 = qVxViW2.qLLw0g()) == null) ? null : xQLLw0g6.qLLw0g();
        if (strQLLw0g2 != null && !StringsKt.isBlank(strQLLw0g2) && (qVxViW = vxViW()) != null && (xQLLw0g3 = qVxViW.qLLw0g()) != null && (strQLLw0g = xQLLw0g3.qLLw0g()) != null) {
            Q qVxViW3 = vxViW();
            if (!StringsKt.equals(strQLLw0g, (qVxViW3 == null || (xQLLw0g5 = qVxViW3.qLLw0g()) == null) ? null : xQLLw0g5.rjljd6i(), true)) {
                E e12 = this.binding;
                if (e12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e12 = null;
                }
                TextView textView = e12.f1044s;
                Q qVxViW4 = vxViW();
                textView.setText((qVxViW4 == null || (xQLLw0g4 = qVxViW4.qLLw0g()) == null) ? null : xQLLw0g4.qLLw0g());
                E e13 = this.binding;
                if (e13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e13 = null;
                }
                TextView receiverBankingName = e13.f1044s;
                Intrinsics.checkNotNullExpressionValue(receiverBankingName, "receiverBankingName");
                com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, receiverBankingName, false, 1, null);
                return;
            }
        }
        Q qVxViW5 = vxViW();
        String strYxejkub2 = (qVxViW5 == null || (xQLLw0g2 = qVxViW5.qLLw0g()) == null) ? null : xQLLw0g2.yxejkub();
        if (strYxejkub2 == null || StringsKt.isBlank(strYxejkub2)) {
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e11 = e14;
            }
            TextView receiverBankingName2 = e11.f1044s;
            Intrinsics.checkNotNullExpressionValue(receiverBankingName2, "receiverBankingName");
            aXWzg4r.eLbhX59K(receiverBankingName2);
            return;
        }
        E e15 = this.binding;
        if (e15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e15 = null;
        }
        TextView textView2 = e15.f1044s;
        Q qVxViW6 = vxViW();
        if (qVxViW6 != null && (xQLLw0g = qVxViW6.qLLw0g()) != null) {
            strYxejkub = xQLLw0g.yxejkub();
        }
        textView2.setText(strYxejkub);
    }

    public final boolean oXxpXY() {
        if (getActivity() == null) {
            return false;
        }
        FragmentActivity activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        return !boolValueOf.booleanValue() && isAdded();
    }

    public final String odQfI1() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Integer numEeGvX4e = d10.eeGvX4e();
        if (numEeGvX4e == null) {
            return null;
        }
        return KPH7ZX6.eszJ2B0a.eszJ2B0a(numEeGvX4e.intValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentActivity activity;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 4444 || resultCode == -1) {
            return;
        }
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        if (!d10.lJEvO() || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KPH7ZX6.eszJ2B0a.zDWsfFRp(R.color.white, activity);
        }
        this.startTime = new Date().getTime();
        Context context = getContext();
        if (context != null) {
            WalletAPIManager.INSTANCE.init(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        E eA = E.a(getLayoutInflater(), container, false);
        this.binding = eA;
        E e10 = null;
        if (eA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            eA = null;
        }
        eA.a(this);
        yCg4C59z();
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e10 = e11;
        }
        View root = e10.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        d10.jcL6PiUV().removeObservers(getViewLifecycleOwner());
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle savedInstanceState) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
        LayoutInflater layoutInflaterCloneInContext = layoutInflaterOnGetLayoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), ECK8f.Theme_AppCompat_Light_NoActionBar));
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            new UjGBKKw((AppCompatActivity) activity, new Function1() { // from class: U7.ZKBAd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.paytmbank.bankmt.moneytransfer.MY3jR.aDAs2Wj(this.njNibPNp, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        X xQLLw0g;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        mEx3H();
        pI1P8L2();
        qOG2riO();
        vjNfR5j();
        y2LsG();
        v8p4FNN();
        zLvhw();
        uwVTjyq();
        this.backPressCallback = new GU39Hcg();
        EY5bX onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ZKBAd zKBAd = this.backPressCallback;
        D d10 = null;
        if (zKBAd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backPressCallback");
            zKBAd = null;
        }
        onBackPressedDispatcher.rjljd6i(viewLifecycleOwner, zKBAd);
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(getContext());
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d11 = null;
        }
        Q qGUh8W = d11.gUh8W();
        if (Intrinsics.areEqual((qGUh8W == null || (xQLLw0g = qGUh8W.qLLw0g()) == null) ? null : xQLLw0g.yxejkub(), strJQ1un5PA)) {
            b("You can not transfer money to your own account");
            return;
        }
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d12 = null;
        }
        D d13 = this.bankMtEASViewModel;
        if (d13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d10 = d13;
        }
        d12.xaBTL6e(d10.kYt7w());
    }

    public final void ot8ywK() {
        X xQLLw0g;
        X xQLLw0g2;
        X xQLLw0g3;
        Q qVxViW = vxViW();
        E e10 = null;
        String strRtsRj = (qVxViW == null || (xQLLw0g3 = qVxViW.qLLw0g()) == null) ? null : xQLLw0g3.rtsRj();
        if (strRtsRj == null || StringsKt.isBlank(strRtsRj)) {
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e11 = this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            ImageView ivVerifiedTick = e11.f1040o;
            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick, "ivVerifiedTick");
            aXWzg4r.eLbhX59K(ivVerifiedTick);
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e12;
            }
            TextView receiverBankingName = e10.f1044s;
            Intrinsics.checkNotNullExpressionValue(receiverBankingName, "receiverBankingName");
            aXWzg4r.eLbhX59K(receiverBankingName);
            return;
        }
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        TextView textView = e13.f1044s;
        Q qVxViW2 = vxViW();
        textView.setText((qVxViW2 == null || (xQLLw0g2 = qVxViW2.qLLw0g()) == null) ? null : xQLLw0g2.rtsRj());
        com.paytmbank.bankmt.AXWzg4r aXWzg4r2 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e14 = null;
        }
        TextView receiverBankingName2 = e14.f1044s;
        Intrinsics.checkNotNullExpressionValue(receiverBankingName2, "receiverBankingName");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r2, receiverBankingName2, false, 1, null);
        Q qVxViW3 = vxViW();
        String strOyaOvpOs = (qVxViW3 == null || (xQLLw0g = qVxViW3.qLLw0g()) == null) ? null : xQLLw0g.oyaOvpOs();
        if (strOyaOvpOs == null || StringsKt.isBlank(strOyaOvpOs)) {
            E e15 = this.binding;
            if (e15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e15 = null;
            }
            ImageView ivVerifiedTick2 = e15.f1040o;
            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick2, "ivVerifiedTick");
            aXWzg4r2.eLbhX59K(ivVerifiedTick2);
        } else {
            E e16 = this.binding;
            if (e16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e16 = null;
            }
            ImageView ivVerifiedTick3 = e16.f1040o;
            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick3, "ivVerifiedTick");
            com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r2, ivVerifiedTick3, false, 1, null);
        }
        E e17 = this.binding;
        if (e17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e10 = e17;
        }
        ImageView ivDisplayTick = e10.f1039n;
        Intrinsics.checkNotNullExpressionValue(ivDisplayTick, "ivDisplayTick");
        aXWzg4r2.eLbhX59K(ivDisplayTick);
    }

    public final void pI1P8L2() {
        Q qVxViW = vxViW();
        if (qVxViW != null) {
            qVxViW.uYRSwDm();
        }
    }

    public final void pXVfQS(boolean makeFocus) {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        BankMtCommentsEditText messageEdittext = e10.f1042q.f1705r;
        Intrinsics.checkNotNullExpressionValue(messageEdittext, "messageEdittext");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, messageEdittext, false, 1, null);
        if (makeFocus) {
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            e12.f1042q.f1705r.requestFocus();
            E e13 = this.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e11 = e13;
            }
            e11.f1042q.f1705r.post(new Runnable() { // from class: U7.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    com.paytmbank.bankmt.moneytransfer.MY3jR.lF33E(this.njNibPNp);
                }
            });
        }
    }

    public final com.paytmbank.bankmt.Gyx10a pkC1aPfm() {
        com.paytmbank.bankmt.Gyx10a gyx10a = this.mBankMtEnterAmountFlows;
        if (gyx10a != null) {
            return gyx10a;
        }
        return null;
    }

    public final void qOG2riO() {
        String strValueOf;
        String strValueOf2;
        String strOZ7qYn;
        c(true);
        Q qVxViW = vxViW();
        if (qVxViW != null) {
            D d10 = this.bankMtEASViewModel;
            D d11 = null;
            if (d10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d10 = null;
            }
            S sZPJpxWz = qVxViW.zPJpxWz();
            if (sZPJpxWz == null || (strValueOf = sZPJpxWz.dUI84()) == null) {
                S sZPJpxWz2 = qVxViW.zPJpxWz();
                strValueOf = String.valueOf(sZPJpxWz2 != null ? sZPJpxWz2.ivfTYNl() : null);
            }
            d10.vtWRdB6(strValueOf);
            KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
            S sZPJpxWz3 = qVxViW.zPJpxWz();
            if (sZPJpxWz3 == null || (strValueOf2 = sZPJpxWz3.dUI84()) == null) {
                S sZPJpxWz4 = qVxViW.zPJpxWz();
                strValueOf2 = String.valueOf(sZPJpxWz4 != null ? sZPJpxWz4.ivfTYNl() : null);
            }
            String strValueOf3 = String.valueOf(kph7zx6.n84TFkA9(strValueOf2));
            String str = "";
            if (strValueOf3 == null) {
                strValueOf3 = "";
            }
            String str2 = kph7zx6.c1pvtY(strValueOf3) ? strValueOf3 : "";
            D d12 = this.bankMtEASViewModel;
            if (d12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d12 = null;
            }
            d12.vtWRdB6(str2);
            D d13 = this.bankMtEASViewModel;
            if (d13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d13 = null;
            }
            S sZPJpxWz5 = qVxViW.zPJpxWz();
            if (sZPJpxWz5 != null && (strOZ7qYn = sZPJpxWz5.oZ7qYn()) != null) {
                str = strOZ7qYn;
            }
            d13.dQccS3(str);
            c(str2);
            s6YWl();
            awwDYus();
            sxFvHXY();
            D d14 = this.bankMtEASViewModel;
            if (d14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                d14 = null;
            }
            String strROicYIrx = d14.rOicYIrx();
            X xQLLw0g = qVxViW.qLLw0g();
            xtDvlagA(strROicYIrx, xQLLw0g != null ? xQLLw0g.rjljd6i() : null);
            if (oBgel()) {
                D d15 = this.bankMtEASViewModel;
                if (d15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                    d15 = null;
                }
                Double dRJZoEBN = d15.rJZoEBN();
                D d16 = this.bankMtEASViewModel;
                if (d16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                    d16 = null;
                }
                D.MY3jR mY3jR = D.MY3jR.WALLET;
                Double dQ621agW = d16.q621agW(mY3jR);
                if (dxmdhl6()) {
                    D d17 = this.bankMtEASViewModel;
                    if (d17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                    } else {
                        d11 = d17;
                    }
                    if (kph7zx6.qLLw0g(d11.fxjjp3L(), dRJZoEBN != null ? dRJZoEBN.doubleValue() : 1.0d, dQ621agW != null ? dQ621agW.doubleValue() : 10000.0d) || dQ621agW == null) {
                        return;
                    }
                    zHXKq7(dQ621agW.doubleValue(), mY3jR, dRJZoEBN != null ? dRJZoEBN.doubleValue() : 1.0d, str2);
                }
            }
        }
    }

    public final void qi41xwp() {
        E e10 = this.binding;
        D d10 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1043r.f1469v.setText(getString(Kuh1mAB7.bank_mt_add_ben_proceed_securely));
        E e11 = this.binding;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e11 = null;
        }
        BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = e11.f1042q.f1690c;
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d10 = d11;
        }
        bankMtCustomAmountTextInputEditText.ivfTYNl(d10.fxjjp3L());
    }

    public final void r3XKhbvb(AMCashWalletV2 data, boolean isDebitFreeze) {
        String string = getString(Kuh1mAB7.err_network_delay_msg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (isDebitFreeze) {
            string = "Your wallet is under freeze. Kindly complete remedy journey on wallet homepage.";
        }
        hKDYFgjB(string, new Function0() { // from class: U7.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.paytmbank.bankmt.moneytransfer.MY3jR.cAStK(this.njNibPNp);
            }
        });
    }

    public final void s6YWl() {
        Context context;
        if (getContext() == null || !oXxpXY() || (context = getContext()) == null) {
            return;
        }
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1708u.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytmbank.bankmt.QLaNltKD.bank_mt_color_text_black));
    }

    public final void sxFvHXY() {
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        String strRJCQt16 = kph7zx6.rJCQt16(d10.fxjjp3L());
        if (kph7zx6.c1pvtY(strRJCQt16)) {
            if (kph7zx6.bsO5Vo(strRJCQt16)) {
                E e10 = this.binding;
                if (e10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e10 = null;
                }
                TextView textView = e10.f1042q.f1689b;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getString(Kuh1mAB7.bank_mt_amount_in_words_placeholder_singular);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{BankPPSEnglishNumberToWords.INSTANCE.convert(strRJCQt16)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            } else {
                E e11 = this.binding;
                if (e11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e11 = null;
                }
                TextView textView2 = e11.f1042q.f1689b;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string2 = getString(Kuh1mAB7.bank_mt_amount_in_words_placeholder);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{BankPPSEnglishNumberToWords.INSTANCE.convert(strRJCQt16)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView2.setText(str2);
            }
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            TextView amountErrorTv = e12.f1042q.f1689b;
            Intrinsics.checkNotNullExpressionValue(amountErrorTv, "amountErrorTv");
            com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, amountErrorTv, false, 1, null);
        }
    }

    public final String t() {
        X xQLLw0g;
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        Q qVxViW = vxViW();
        return aXWzg4r.aXYSYCVY((qVxViW == null || (xQLLw0g = qVxViW.qLLw0g()) == null) ? null : xQLLw0g.rjljd6i());
    }

    public final boolean tGEOvI2() {
        a0 a0VarQ1ORKN;
        D d10 = this.bankMtEASViewModel;
        String strMTWLV = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Q qGUh8W = d10.gUh8W();
        if (qGUh8W != null && (a0VarQ1ORKN = qGUh8W.q1ORKN()) != null) {
            strMTWLV = a0VarQ1ORKN.mTWLV();
        }
        return Intrinsics.areEqual(strMTWLV, SDKConstants.FALSE);
    }

    public final void u() {
        pXVfQS(false);
    }

    public final void ujRx4Hw0(ImageView bankImage, String bgColor) {
        D d10 = this.bankMtEASViewModel;
        D d11 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        if (d10.eeGvX4e() != null) {
            return;
        }
        int iRandom = (bgColor == null || bgColor.length() == 0) ? ArraysKt.random(KPH7ZX6.eszJ2B0a.uYRSwDm(), (Random) Random.INSTANCE) : Color.parseColor(bgColor);
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d11 = d12;
        }
        d11.pYrsb(Integer.valueOf(iRandom));
        Drawable background = bankImage.getBackground();
        if (background != null) {
            background.mutate();
            if (background instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                gradientDrawable.setStroke(0, iRandom);
                gradientDrawable.setColor(iRandom);
            }
        }
    }

    public final void uwVTjyq() {
        h();
        i();
        j();
        xdu68();
        B();
    }

    public final void v() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
    }

    public final void v8p4FNN() {
        Window window;
        Window window2;
        Window window3;
        FragmentActivity activity = getActivity();
        View decorView = (activity == null || (window3 = activity.getWindow()) == null) ? null : window3.getDecorView();
        Integer numValueOf = decorView != null ? Integer.valueOf(decorView.getSystemUiVisibility()) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue() | 8208;
            if (decorView != null) {
                decorView.setSystemUiVisibility(iIntValue);
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window2 = activity2.getWindow()) != null) {
            window2.setStatusBarColor(-1);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || (window = activity3.getWindow()) == null) {
            return;
        }
        window.setNavigationBarColor(-1);
    }

    public final void vjNfR5j() {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        ConstraintLayout root = e10.f1020C;
        Intrinsics.checkNotNullExpressionValue(root, "root");
        eLTtT(root);
        w();
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        Group groupNationalEt = e12.f1042q.f1699l;
        Intrinsics.checkNotNullExpressionValue(groupNationalEt, "groupNationalEt");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, groupNationalEt, false, 1, null);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        Group groupInternationalEt = e13.f1042q.f1698k;
        Intrinsics.checkNotNullExpressionValue(groupInternationalEt, "groupInternationalEt");
        aXWzg4r.eLbhX59K(groupInternationalEt);
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e14 = null;
        }
        CheckBox cbInternationalConsent = e14.f1043r.f1454g;
        Intrinsics.checkNotNullExpressionValue(cbInternationalConsent, "cbInternationalConsent");
        aXWzg4r.eLbhX59K(cbInternationalConsent);
        E e15 = this.binding;
        if (e15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e15 = null;
        }
        BankMtShimmerFrameLayout dummyShimmerAmount = e15.f1021D.f1560o;
        Intrinsics.checkNotNullExpressionValue(dummyShimmerAmount, "dummyShimmerAmount");
        aXWzg4r.eLbhX59K(dummyShimmerAmount);
        E e16 = this.binding;
        if (e16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e16 = null;
        }
        ConstraintLayout dummyMessage = e16.f1021D.f1551f;
        Intrinsics.checkNotNullExpressionValue(dummyMessage, "dummyMessage");
        aXWzg4r.eLbhX59K(dummyMessage);
        E e17 = this.binding;
        if (e17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e17 = null;
        }
        View dummyReceiverSelectedBankName = e17.f1021D.f1556k;
        Intrinsics.checkNotNullExpressionValue(dummyReceiverSelectedBankName, "dummyReceiverSelectedBankName");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, dummyReceiverSelectedBankName, false, 1, null);
        E e18 = this.binding;
        if (e18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e18 = null;
        }
        View dummyReceiverSelectedBankLogo = e18.f1021D.f1555j;
        Intrinsics.checkNotNullExpressionValue(dummyReceiverSelectedBankLogo, "dummyReceiverSelectedBankLogo");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, dummyReceiverSelectedBankLogo, false, 1, null);
        E e19 = this.binding;
        if (e19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e19 = null;
        }
        Group groupNationalEt2 = e19.f1042q.f1699l;
        Intrinsics.checkNotNullExpressionValue(groupNationalEt2, "groupNationalEt");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, groupNationalEt2, false, 1, null);
        E e20 = this.binding;
        if (e20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e20 = null;
        }
        BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = e20.f1042q.f1690c;
        bankMtCustomAmountTextInputEditText.setMaxDigitsBeforeDecimalPoint(7);
        bankMtCustomAmountTextInputEditText.addTextChangedListener(this.textWatcherAmount);
        E e21 = this.binding;
        if (e21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e21 = null;
        }
        e21.f1042q.f1691d.setOnClickListener(new View.OnClickListener() { // from class: U7.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.bankmt.moneytransfer.MY3jR.zqnm7T(this.njNibPNp, view);
            }
        });
        E e22 = this.binding;
        if (e22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e22 = null;
        }
        e22.f1042q.f1702o.setOnClickListener(new View.OnClickListener() { // from class: U7.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.bankmt.moneytransfer.MY3jR.lJbmTkk(this.njNibPNp, view);
            }
        });
        E e23 = this.binding;
        if (e23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e23 = null;
        }
        e23.f1047v.setOnClickListener(new View.OnClickListener() { // from class: U7.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.bankmt.moneytransfer.MY3jR.bglEEIR(this.njNibPNp, view);
            }
        });
        E e24 = this.binding;
        if (e24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e24 = null;
        }
        e24.f1022E.setOnClickListener(new View.OnClickListener() { // from class: U7.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.paytmbank.bankmt.moneytransfer.MY3jR.hYBrF(this.njNibPNp, view);
            }
        });
        BankMtTopSheetBehavior.Companion companion = BankMtTopSheetBehavior.INSTANCE;
        E e25 = this.binding;
        if (e25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e25;
        }
        companion.aXYSYCVY(e11.f1047v).ivfTYNl(new XbU7b());
    }

    public final Q vxViW() {
        D d10 = this.bankMtEASViewModel;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        return d10.gUh8W();
    }

    public final void w() {
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        BankMtShimmerFrameLayout dummyShimmerSenderLayout = e10.f1021D.f1562q;
        Intrinsics.checkNotNullExpressionValue(dummyShimmerSenderLayout, "dummyShimmerSenderLayout");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, dummyShimmerSenderLayout, false, 1, null);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        ConstraintLayout paymentInstrument = e12.f1043r.f1468u;
        Intrinsics.checkNotNullExpressionValue(paymentInstrument, "paymentInstrument");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, paymentInstrument, false, 1, null);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e13;
        }
        ConstraintLayout proceedButtonContainer = e11.f1043r.f1470w;
        Intrinsics.checkNotNullExpressionValue(proceedButtonContainer, "proceedButtonContainer");
        aXWzg4r.eLbhX59K(proceedButtonContainer);
    }

    public final boolean wPmIc() {
        try {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("audio") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return ((AudioManager) systemService).getMode() == 2;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public final void wfoNLtWI(int resultCode, Intent data) {
        int i10;
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                i10 = resultCode;
            } else {
                D d10 = this.bankMtEASViewModel;
                if (d10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
                    d10 = null;
                }
                O1 o1ZqwV0 = d10.zqwV0();
                if (o1ZqwV0 == null || data == null) {
                    i10 = resultCode;
                } else {
                    i10 = resultCode;
                    com.paytmbank.bankmt.JmXmcSi.eszJ2B0a.eszJ2B0a(activity, this, data, i10, o1ZqwV0, this.walletListener);
                }
            }
            if (i10 != -1) {
                f4bPf();
                qi41xwp();
            }
        }
    }

    public final void xUx1Ru(BankMtGetUserDetailResponse bankMtGetUserDetailResponse) {
        Q qVxViW = vxViW();
        if (qVxViW != null) {
            qVxViW.eLbhX59K(bankMtGetUserDetailResponse);
        }
        h();
    }

    public final void xdu68() {
        i73tA();
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1043r.f1457j.setText(getString(Kuh1mAB7.bank_mt_wallet_available_balance));
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        e11.f1043r.f1457j.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_color_text_black));
    }

    public final void xtDvlagA(String comments, String payeeName) {
        if (getContext() == null || comments == null) {
            return;
        }
        E e10 = null;
        String str = !StringsKt.isBlank(comments) ? comments : null;
        if (str != null) {
            if (str.length() != 0) {
                if (payeeName == null || payeeName.length() == 0) {
                    com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                    E e11 = this.binding;
                    if (e11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        e11 = null;
                    }
                    BankMtSmoothTextView messagePayeeTitle = e11.f1042q.f1706s;
                    Intrinsics.checkNotNullExpressionValue(messagePayeeTitle, "messagePayeeTitle");
                    aXWzg4r.dUI84(messagePayeeTitle);
                } else {
                    com.paytmbank.bankmt.AXWzg4r aXWzg4r2 = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
                    E e12 = this.binding;
                    if (e12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        e12 = null;
                    }
                    BankMtSmoothTextView messagePayeeTitle2 = e12.f1042q.f1706s;
                    Intrinsics.checkNotNullExpressionValue(messagePayeeTitle2, "messagePayeeTitle");
                    com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r2, messagePayeeTitle2, false, 1, null);
                    E e13 = this.binding;
                    if (e13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        e13 = null;
                    }
                    e13.f1042q.f1706s.setText(getString(Kuh1mAB7.bank_mt_message_from_format, p497q7.Lx1jI.ueK9oLv(getContext())));
                }
            }
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e14 = null;
            }
            e14.f1042q.f1705r.setText(comments);
            E e15 = this.binding;
            if (e15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e15 = null;
            }
            BankMtCommentsEditText bankMtCommentsEditText = e15.f1042q.f1705r;
            E e16 = this.binding;
            if (e16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e16 = null;
            }
            bankMtCommentsEditText.setTypeface(e16.f1042q.f1705r.getTypeface(), 2);
            E e17 = this.binding;
            if (e17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e17 = null;
            }
            e17.f1042q.f1705r.setTextColor(p497q7.SFMiYa.QR_KEY_BLACK);
            E e18 = this.binding;
            if (e18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e18 = null;
            }
            e18.f1042q.f1705r.setEnabled(true);
            E e19 = this.binding;
            if (e19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e10 = e19;
            }
            e10.f1042q.f1705r.setFocusable(true);
        }
    }

    public final void y2LsG() {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1705r.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: U7.PGzD6265
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                com.paytmbank.bankmt.moneytransfer.MY3jR.gPR8wSDL(this.njNibPNp, view, z10);
            }
        });
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e12;
        }
        e11.f1042q.f1705r.addTextChangedListener(new SFMiYa());
    }

    public final void yCg4C59z() {
        E e10 = this.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1692e.setOnTouchListener(new View.OnTouchListener() { // from class: U7.XR9Xco
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.paytmbank.bankmt.moneytransfer.MY3jR.hTBFqFPh(this.njNibPNp, view, motionEvent);
            }
        });
    }

    public final void ydWkWRd() {
        Context context = getContext();
        if (context != null) {
            E e10 = this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            e10.f1042q.f1708u.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytmbank.bankmt.QLaNltKD.bank_mt_mt_amount_hint_color));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, androidx.fragment.app.VVpVRy, com.paytmbank.bankmt.XbU7b] */
    public final void yhHcx() {
        if (getActivity() != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? IQPti = requireActivity().getSupportFragmentManager().iQPti("BankMtDuringCallPaymentWarningDialogFragment");
            objectRef.element = IQPti;
            if (IQPti != 0 && (IQPti instanceof com.paytmbank.bankmt.XbU7b)) {
                this.isDuringCallPaymentAllowed = true;
                ((com.paytmbank.bankmt.XbU7b) IQPti).dismissAllowingStateLoss();
                objectRef.element = null;
            }
            if (objectRef.element == 0) {
                ?? xbU7b = new com.paytmbank.bankmt.XbU7b();
                objectRef.element = xbU7b;
                xbU7b.show(getChildFragmentManager(), "BankMtDuringCallPaymentWarningDialogFragment");
                ((com.paytmbank.bankmt.XbU7b) objectRef.element).k1LND7E1(new Function0() { // from class: U7.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.paytmbank.bankmt.moneytransfer.MY3jR.dtqdTx(this.njNibPNp, objectRef);
                    }
                });
            }
        }
    }

    public final void yhZm6() {
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator != null) {
            mTCommunicator.handleDeepLink(getActivity(), "paytmmp://cash_wallet?featuretype=add_money&tab=wallet", new Bundle());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final boolean zECWbFJ() {
        a0 a0VarQ1ORKN;
        D d10 = this.bankMtEASViewModel;
        D d11 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Q qGUh8W = d10.gUh8W();
        String strQLLw0g = (qGUh8W == null || (a0VarQ1ORKN = qGUh8W.q1ORKN()) == null) ? null : a0VarQ1ORKN.qLLw0g();
        D d12 = this.bankMtEASViewModel;
        if (d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
        } else {
            d11 = d12;
        }
        if (strQLLw0g == null) {
            strQLLw0g = "";
        }
        return d11.znIff(strQLLw0g);
    }

    public final void zHXKq7(double maxLimit, D.MY3jR txnType, double minLimit, String amount) {
        D d10 = this.bankMtEASViewModel;
        E e10 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        String strI8UtiT = d10.i8UtiT((long) maxLimit);
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d11 = null;
        }
        String strI8UtiT2 = d11.i8UtiT((long) minLimit);
        boolean zZPJpxWz = KPH7ZX6.eszJ2B0a.zPJpxWz(amount, minLimit);
        if (AAnYcst.aXYSYCVY[txnType.ordinal()] == 1) {
            if (zZPJpxWz) {
                E e11 = this.binding;
                if (e11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e11 = null;
                }
                e11.f1042q.f1689b.setText(getString(Kuh1mAB7.bank_mt_enter_amount_less_than_min_error, strI8UtiT2, strI8UtiT));
            } else {
                E e12 = this.binding;
                if (e12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    e12 = null;
                }
                e12.f1042q.f1689b.setText(getString(Kuh1mAB7.bank_mt_enter_amount_wallet_error, strI8UtiT));
            }
        }
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1042q.f1689b.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), com.paytmbank.bankmt.QLaNltKD.bank_mt_error_separator_view_color));
        com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e14 = null;
        }
        TextView amountErrorTv = e14.f1042q.f1689b;
        Intrinsics.checkNotNullExpressionValue(amountErrorTv, "amountErrorTv");
        com.paytmbank.bankmt.AXWzg4r.osx7Pl0E(aXWzg4r, amountErrorTv, false, 1, null);
        E e15 = this.binding;
        if (e15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e15 = null;
        }
        BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = e15.f1042q.f1690c;
        Context context = getContext();
        int i10 = O0DWnU.bank_mt_shake_1sec;
        bankMtCustomAmountTextInputEditText.startAnimation(AnimationUtils.loadAnimation(context, i10));
        E e16 = this.binding;
        if (e16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e10 = e16;
        }
        e10.f1042q.f1708u.startAnimation(AnimationUtils.loadAnimation(getContext(), i10));
    }

    public final void zLvhw() {
        f();
        g();
        bPMWP();
    }

    public final void zQo6G() {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1690c.setEnabled(false);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        e12.f1042q.f1691d.setEnabled(false);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1042q.f1705r.setEnabled(false);
        E e14 = this.binding;
        if (e14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            e11 = e14;
        }
        e11.f1042q.f1690c.clearFocus();
        p497q7.Lx1jI.mO2eijT(getActivity());
    }

    public static final void jMuFaJ(MY3jR mY3jR, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        E e10 = mY3jR.binding;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        CoordinatorLayout coordinatorLayout = e10.f1048w;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, COsHXoE.JorTP);
        coordinatorLayout.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public final void b(String message) {
        try {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            nixfT0(this, activity, getString(Kuh1mAB7.bank_mt_error_header), message, false, false, null, getString(Kuh1mAB7.bank_mt_ok_got_it), null, null, null, new Lx1jI(), null, null, 7088, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.bankmt.PNhZ1c
    public void d() {
        k();
    }

    public final void e(String walletRBIType) {
        String strEszJ2B0a = IJQvNt.eszJ2B0a.eszJ2B0a(walletRBIType);
        try {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            nixfT0(this, activity, getString(Kuh1mAB7.bank_mt_error_header), strEszJ2B0a, false, false, null, getString(Kuh1mAB7.bank_mt_ok_got_it), null, null, null, new VI3TfJlk(), new DialogInterface.OnCancelListener() { // from class: U7.IMpOqqn
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    com.paytmbank.bankmt.moneytransfer.MY3jR.ii763sXT(dialogInterface);
                }
            }, null, 5040, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void c(String amount) {
        String strDUI84 = F2eIDhA8.eszJ2B0a.dUI84(amount);
        if (strDUI84 != null) {
            new Regex("^0+").replaceFirst(strDUI84, "");
            E e10 = this.binding;
            E e11 = null;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = e10.f1042q.f1690c;
            E e12 = this.binding;
            if (e12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e12 = null;
            }
            bankMtCustomAmountTextInputEditText.setText(e12.f1042q.f1690c.ivfTYNl(new Regex("^0+").replaceFirst(strDUI84, "")));
            Unit unit = Unit.INSTANCE;
            unit.toString();
            E e13 = this.binding;
            if (e13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e13 = null;
            }
            if (unit.equals(String.valueOf(e13.f1042q.f1690c.getText()))) {
                return;
            }
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e14 = null;
            }
            BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText2 = e14.f1042q.f1690c;
            E e15 = this.binding;
            if (e15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e11 = e15;
            }
            bankMtCustomAmountTextInputEditText2.setText(String.valueOf(e11.f1042q.f1690c.getText()));
        }
    }

    @Override // com.paytmbank.bankmt.PNhZ1c
    public void a(boolean isVerified) {
        X xQLLw0g;
        String strOyaOvpOs;
        Context context;
        ImageView imageView;
        X xQLLw0g2;
        D d10 = this.bankMtEASViewModel;
        String strOyaOvpOs2 = null;
        if (d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d10 = null;
        }
        Q qGUh8W = d10.gUh8W();
        if (qGUh8W == null || (xQLLw0g = qGUh8W.qLLw0g()) == null || (strOyaOvpOs = xQLLw0g.oyaOvpOs()) == null) {
            return;
        }
        if (StringsKt.isBlank(strOyaOvpOs)) {
            strOyaOvpOs = null;
        }
        if (strOyaOvpOs == null || (context = getContext()) == null) {
            return;
        }
        IvVqPzQ ivVqPzQ = new IvVqPzQ(context);
        if (isVerified) {
            E e10 = this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            imageView = e10.f1040o;
        } else {
            E e11 = this.binding;
            if (e11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e11 = null;
            }
            imageView = e11.f1039n;
        }
        Intrinsics.checkNotNull(imageView);
        D d11 = this.bankMtEASViewModel;
        if (d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankMtEASViewModel");
            d11 = null;
        }
        Q qGUh8W2 = d11.gUh8W();
        if (qGUh8W2 != null && (xQLLw0g2 = qGUh8W2.qLLw0g()) != null) {
            strOyaOvpOs2 = xQLLw0g2.oyaOvpOs();
        }
        ivVqPzQ.aXYSYCVY(imageView, strOyaOvpOs2);
    }

    public final void b(boolean shouldShow) {
        this.paymentInstrumentShowing = shouldShow;
        if (shouldShow) {
            egsKh();
        } else if (this.keyboardOpen) {
            egsKh();
        } else {
            m4NIP();
        }
    }

    public final void c(boolean showKeyboard) {
        E e10 = this.binding;
        E e11 = null;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e10 = null;
        }
        e10.f1042q.f1690c.setEnabled(true);
        E e12 = this.binding;
        if (e12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e12 = null;
        }
        e12.f1042q.f1705r.setEnabled(true);
        E e13 = this.binding;
        if (e13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e13 = null;
        }
        e13.f1042q.f1691d.setEnabled(true);
        if (showKeyboard) {
            com.paytmbank.bankmt.AXWzg4r aXWzg4r = com.paytmbank.bankmt.AXWzg4r.eszJ2B0a;
            E e14 = this.binding;
            if (e14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                e11 = e14;
            }
            BankMtCustomAmountTextInputEditText amountEt = e11.f1042q.f1690c;
            Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
            aXWzg4r.oZ7qYn(amountEt, getActivity());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Animator.AnimatorListener {
        public N1vNRFSd() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            E e10 = MY3jR.this.binding;
            if (e10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                e10 = null;
            }
            e10.f1048w.setBackground(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final void ii763sXT(DialogInterface dialogInterface) {
    }

    public static final void qCGxj(DialogInterface dialogInterface) {
    }

    public final void d(String amount) {
    }
}
