package net.one97.paytm.referral.fragment;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.HttpStatusCodes;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.activity.ContactReferralActivity;
import net.one97.paytm.referral.activity.ContactReferralTAndCActivity;
import net.one97.paytm.referral.activity.ReferralDashboardLandingActivity;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.paytm.v2.utils.StatusBarBaseActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.ZQB7k;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0004Í\u0002à\u0002\b\u0007\u0018\u0000 \u0080\u00032\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0081\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J#\u0010\u0013\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0006J\u0019\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u0010\u0006J\u0017\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0010H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0006J\u0017\u0010?\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u00104J\u000f\u0010@\u001a\u00020\u0007H\u0002¢\u0006\u0004\b@\u0010\u0006J\u0017\u0010C\u001a\u00020\u00072\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0007H\u0002¢\u0006\u0004\bE\u0010\u0006J\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010\u0006J\u000f\u0010G\u001a\u00020\u0007H\u0002¢\u0006\u0004\bG\u0010\u0006J\u000f\u0010H\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0006J\u0017\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020AH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010\u0006J\u000f\u0010N\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010\u0006J\u0017\u0010O\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\bO\u00104J'\u0010S\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020A2\u0006\u0010R\u001a\u00020\u0010H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\bU\u00104J\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0006J\u0017\u0010X\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u0010H\u0002¢\u0006\u0004\bX\u00104J\u0017\u0010Y\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\bY\u00104J\u001f\u0010\\\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020A2\u0006\u0010[\u001a\u00020AH\u0002¢\u0006\u0004\b\\\u0010]J/\u0010a\u001a\u00020\u00072\u0006\u0010[\u001a\u00020A2\u0006\u0010^\u001a\u00020\n2\u0006\u0010_\u001a\u00020\n2\u0006\u0010`\u001a\u00020\nH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bc\u0010\u0006J\u000f\u0010d\u001a\u00020AH\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0007H\u0002¢\u0006\u0004\bf\u0010\u0006J\u000f\u0010g\u001a\u00020\nH\u0002¢\u0006\u0004\bg\u0010\fJ\u0019\u0010i\u001a\u00020\u00072\b\u0010h\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bi\u00104J\u000f\u0010j\u001a\u00020\u0007H\u0002¢\u0006\u0004\bj\u0010\u0006J\u000f\u0010k\u001a\u00020\u0007H\u0002¢\u0006\u0004\bk\u0010\u0006J\u000f\u0010l\u001a\u00020\u0007H\u0002¢\u0006\u0004\bl\u0010\u0006J\u000f\u0010m\u001a\u00020\u0007H\u0002¢\u0006\u0004\bm\u0010\u0006J\u000f\u0010n\u001a\u00020\u0007H\u0002¢\u0006\u0004\bn\u0010\u0006J'\u0010r\u001a\u00020\u00072\u0006\u0010o\u001a\u00020A2\u0006\u0010p\u001a\u00020\u00102\u0006\u0010q\u001a\u00020AH\u0002¢\u0006\u0004\br\u0010sJ?\u0010z\u001a\u00020\u00072\u0016\u0010v\u001a\u0012\u0012\u0004\u0012\u00020\u00100tj\b\u0012\u0004\u0012\u00020\u0010`u2\u0006\u0010w\u001a\u00020\u00102\u0006\u0010x\u001a\u00020\u00102\u0006\u0010y\u001a\u00020\u0010H\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020AH\u0002¢\u0006\u0004\b|\u0010DJ\u0017\u0010}\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020AH\u0002¢\u0006\u0004\b}\u0010DJ\u000f\u0010~\u001a\u00020\u0007H\u0002¢\u0006\u0004\b~\u0010\u0006J\u000f\u0010\u007f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u007f\u0010\u0006J\u0011\u0010\u0080\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0080\u0001\u0010\u0006J\u0011\u0010\u0081\u0001\u001a\u00020\u0007H\u0003¢\u0006\u0005\b\u0081\u0001\u0010\u0006J\u0011\u0010\u0082\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0082\u0001\u0010\u0006J\u0011\u0010\u0083\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0083\u0001\u0010\u0006J\u0011\u0010\u0084\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0006J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J-\u0010\u008a\u0001\u001a\u00020\u00072\u0019\u0010\u0089\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u0088\u00010tj\t\u0012\u0005\u0012\u00030\u0088\u0001`uH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001e\u0010\u008e\u0001\u001a\u00020\u00072\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J7\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00012\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J(\u0010\u0098\u0001\u001a\u00020\u00072\b\u0010\u0097\u0001\u001a\u00030\u0094\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0010\u0010\u009a\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0010\u0010\u009c\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009c\u0001\u0010\u009b\u0001J\u0010\u0010\u009d\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009d\u0001\u0010\u009b\u0001J\u0010\u0010\u009e\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009e\u0001\u0010\u009b\u0001J\u0010\u0010\u009f\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009f\u0001\u0010\u009b\u0001J\u000f\u0010 \u0001\u001a\u00020\n¢\u0006\u0005\b \u0001\u0010\fJ\u0010\u0010¡\u0001\u001a\u00020\u0010¢\u0006\u0006\b¡\u0001\u0010\u009b\u0001J\u000f\u0010¢\u0001\u001a\u00020\n¢\u0006\u0005\b¢\u0001\u0010\fJ\u000f\u0010£\u0001\u001a\u00020\u0007¢\u0006\u0005\b£\u0001\u0010\u0006J0\u0010¨\u0001\u001a\u00020\u00072\u0007\u0010¤\u0001\u001a\u00020A2\u0007\u0010¥\u0001\u001a\u00020A2\n\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\bª\u0001\u0010\u0006J\u001a\u0010¬\u0001\u001a\u00020\u00072\b\u0010«\u0001\u001a\u00030¦\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u000f\u0010®\u0001\u001a\u00020\n¢\u0006\u0005\b®\u0001\u0010\fJ\u000f\u0010¯\u0001\u001a\u00020\n¢\u0006\u0005\b¯\u0001\u0010\fJC\u0010³\u0001\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u00102\u0007\u0010°\u0001\u001a\u00020\u00102\u0017\u0010±\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00100tj\b\u0012\u0004\u0012\u00020\u0010`u2\u0007\u0010²\u0001\u001a\u00020\u0010¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001a\u0010·\u0001\u001a\u00020\u00072\b\u0010¶\u0001\u001a\u00030µ\u0001¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001e\u0010¹\u0001\u001a\u00020\u00072\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u000f\u0010»\u0001\u001a\u00020\u0007¢\u0006\u0005\b»\u0001\u0010\u0006J\u001b\u0010¾\u0001\u001a\u00030¼\u00012\b\u0010½\u0001\u001a\u00030¼\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J \u0010À\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00100tj\b\u0012\u0004\u0012\u00020\u0010`u¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J%\u0010Å\u0001\u001a\u00020\n2\b\u0010Ã\u0001\u001a\u00030Â\u00012\u0007\u0010Ä\u0001\u001a\u00020AH\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J$\u0010È\u0001\u001a\u00020\n2\b\u0010\u0097\u0001\u001a\u00030Ç\u00012\u0006\u0010>\u001a\u00020\u0010H\u0016¢\u0006\u0006\bÈ\u0001\u0010É\u0001Jh\u0010Ð\u0001\u001a\u00020\u00072\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00012\t\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010Í\u0001\u001a\u0004\u0018\u00010\u00102\u001b\u0010Î\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010tj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`u2\t\u0010²\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0010H\u0096\u0001¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001R*\u0010Ù\u0001\u001a\u00030Ò\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b×\u0001\u0010Ø\u0001R\u0019\u0010Ü\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0019\u0010Þ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Û\u0001R\u001c\u0010â\u0001\u001a\u0005\u0018\u00010ß\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0019\u0010å\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010è\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u001a\u0010ì\u0001\u001a\u00030é\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001a\u0010ð\u0001\u001a\u00030í\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001a\u0010ô\u0001\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001a\u0010ø\u0001\u001a\u00030õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001a\u0010ü\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001a\u0010\u0080\u0002\u001a\u00030ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u001a\u0010\u0082\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0002\u0010û\u0001R\u001a\u0010\u0084\u0002\u001a\u00030ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0002\u0010ÿ\u0001R\u001a\u0010\u0088\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001a\u0010\u008c\u0002\u001a\u00030\u0089\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001a\u0010\u008e\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0002\u0010û\u0001R\u001a\u0010\u0090\u0002\u001a\u00030ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0002\u0010ÿ\u0001R\u001a\u0010\u0092\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0002\u0010û\u0001R\u001a\u0010\u0094\u0002\u001a\u00030ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0002\u0010ÿ\u0001R\u001a\u0010\u0096\u0002\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0002\u0010ó\u0001R\u001a\u0010\u0098\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0097\u0002\u0010û\u0001R\u001a\u0010\u009a\u0002\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0002\u0010ó\u0001R\u001a\u0010\u009d\u0002\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R\u001a\u0010\u009f\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0002\u0010û\u0001R\u001a\u0010¡\u0002\u001a\u00030õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0002\u0010÷\u0001R\u001a\u0010£\u0002\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¢\u0002\u0010ó\u0001R\u001a\u0010§\u0002\u001a\u00030¤\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001a\u0010«\u0002\u001a\u00030¨\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u001a\u0010\u00ad\u0002\u001a\u00030õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0002\u0010÷\u0001R\u001a\u0010±\u0002\u001a\u00030®\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\u001a\u0010µ\u0002\u001a\u00030²\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0002\u0010´\u0002R\u001a\u0010·\u0002\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0002\u0010ó\u0001R\u001a\u0010¹\u0002\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0002\u0010ó\u0001R\u001a\u0010»\u0002\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0002\u0010\u009c\u0002R\u001a\u0010½\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0002\u0010û\u0001R\u001a\u0010¿\u0002\u001a\u00030ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¾\u0002\u0010ÿ\u0001R\u001a\u0010Á\u0002\u001a\u00030ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0002\u0010ó\u0001R\u0019\u0010Ã\u0002\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010Û\u0001R\u001a\u0010Å\u0002\u001a\u00030é\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0002\u0010ë\u0001R\u001a\u0010Ç\u0002\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÆ\u0002\u0010\u009c\u0002R,\u0010Ì\u0002\u001a\u0005\u0018\u00010\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0002\u0010\u009c\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010º\u0001R\u0018\u0010Ð\u0002\u001a\u00030Í\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R(\u0010Õ\u0002\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÑ\u0002\u0010Û\u0001\u001a\u0005\bÒ\u0002\u0010\f\"\u0006\bÓ\u0002\u0010Ô\u0002R'\u0010Ù\u0002\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÖ\u0002\u0010ç\u0001\u001a\u0005\b×\u0002\u0010e\"\u0005\bØ\u0002\u0010DR\u001c\u0010Ý\u0002\u001a\u0005\u0018\u00010Ú\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R\u0019\u0010ß\u0002\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010Û\u0001R\u0018\u0010ã\u0002\u001a\u00030à\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0002\u0010â\u0002R*\u0010ë\u0002\u001a\u00030ä\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bå\u0002\u0010æ\u0002\u001a\u0006\bç\u0002\u0010è\u0002\"\u0006\bé\u0002\u0010ê\u0002R+\u0010ð\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020A\u0012\u0005\u0012\u00030í\u00020ì\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0002\u0010ï\u0002R0\u0010ô\u0002\u001a\u001b\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010ó\u0002R\"\u0010ø\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0010\u0018\u00010õ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0002\u0010÷\u0002R\u001a\u0010ü\u0002\u001a\u00030ù\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bú\u0002\u0010û\u0002R(\u0010þ\u0002\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bý\u0002\u0010Û\u0001\u001a\u0005\bþ\u0002\u0010\f\"\u0006\bÿ\u0002\u0010Ô\u0002¨\u0006\u0082\u0003"}, d2 = {"Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;", "Lsd/HicDZW;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "<init>", "()V", "", "bglEEIR", "veWbWp", "", "oUtADv", "()Z", "initUI", "mCGnzV2j", "t9z87atr", "", "title", "message", "qi41xwp", "(Ljava/lang/String;Ljava/lang/String;)V", "uQYm2Wum", "mEK9Xv", "qD9SsQx", "v0f69u99", "wt5kWWR", "eQJA4mG", "m8HD8Uh", "frcMSIWS", "lJbmTkk", "ydGOtm8", "zrwc2M8", "uzOFe9", "pZi0n", "hjl7J", "nXpFZpm", "o4gzeD", "uyFebS", "aDOYv", "Landroid/graphics/Bitmap;", "bmp", "mJ8rD82V", "(Landroid/graphics/Bitmap;)V", "fXhhr6w", "Lnet/one97/paytm/referral/model/JQAVH;", "otherCampaignLink", "waq9tYt", "(Lnet/one97/paytm/referral/model/JQAVH;)V", "ydWkWRd", "k3ZBqHt3", "existedShortUrl", "bJbjytx9", "(Ljava/lang/String;)V", "mfomz4e", "hb3ZhO", "vpxfL5", "Lnet/one97/paytm/referral/model/IMpOqqn;", "it", "emls58", "(Lnet/one97/paytm/referral/model/IMpOqqn;)V", "uwVTjyq", "gQPRgpV", "url", "xDJjduz", "lKnpM7O", "", "margin", "gqSXcI", "(I)V", "mbWjAV", "uIJsixdt", "oOerG9Fl", "fmcFfo9", "s6YWl", "color", "dmQvF", "(I)Z", "v7YrX3", "odQfI1", "rqdlQdup", "link", "index", "campaignName", "mr1fTNK", "(Ljava/lang/String;ILjava/lang/String;)V", "yCg4C59z", "o1ATe", "longUrl", "fqMRXWn", "uVuh9VFA", "option", "contactPosition", "iONTfh", "(II)V", "isWholeRowClicked", "isWhatsAppAction", "isCustomContact", "yhHcx", "(IZZZ)V", "b4iD7lts", "h0P4LE", "()I", "m4NIP", "pI1P8L2", "action", "xpUQKT", "ot8ywK", "hRM5qm3", "odvXYK9", "hmKWj3", "oc8Tbfa", "progressState", "comsError", "contactsSize", "loOdI", "(ILjava/lang/String;I)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "messages", "eventType", "customMessage1", "customMessage2", "eHSR2Y6h", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "lgDOB", "eQ6LSz5a", "rDW7xvU", "zYX19F2d", "uwfLmJn", "aRmHkhV", "qxaeMne0", "cSdI7", "bdisc7a", "Landroid/text/Spannable;", "beUusN9Z", "()Landroid/text/Spannable;", "Lnet/one97/paytm/referral/model/W7Cnq5;", "listOfAllContacts", "zMO5wV", "(Ljava/util/ArrayList;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "f5ULtAb", "()Ljava/lang/String;", "cAStK", "tfU2Um2C", "vxViW", "ofGNXQ6U", "ilErYR", "vxfwH", "xpah1X", "zDOLcbc", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "newIntent", "izL1tQ93", "(Landroid/content/Intent;)V", "onBackPressed", "qYChtxHu", "category", "eventLabels", "screenName", "fHcjTPEy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "aNX6Tlo", "(Landroid/app/Activity;)V", "onClick", "(Landroid/view/View;)V", "yxMZMDE", "", "dip", "gVPJ4", "(F)F", "b4SuACK", "()Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "position", "onItemClick", "(Lnet/one97/storefront/modal/sfcommon/Item;I)Z", "Lnet/one97/storefront/modal/sfcommon/View;", "onLocalVerticalViewAllClick", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)Z", "Landroid/content/Context;", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "labels", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel;", "vo5p9AUA", "Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel;", "rTaR0", "()Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel;", "uGqEAGg", "(Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel;)V", "contactReferralViewModel", "gmzPK", "Z", "disableClickInteraction", "zYD7SXW6", "isWhatsAppInstalled", "Landroid/net/Uri;", "xINpNt2d", "Landroid/net/Uri;", "imageUriForSharing", "fdmP9GD", "Ljava/lang/String;", "groupValue", "vskcqLTQ", "I", "backGroundColorForStoreFront", "Landroidx/recyclerview/widget/RecyclerView;", "pz7TsV", "Landroidx/recyclerview/widget/RecyclerView;", "rvContact", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "dNE3s", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "collapsingToolbar", "Landroidx/appcompat/widget/AppCompatTextView;", "i2VlO", "Landroidx/appcompat/widget/AppCompatTextView;", "topKnowMoreText", "Lcom/airbnb/lottie/LottieAnimationView;", "zigsCJW", "Lcom/airbnb/lottie/LottieAnimationView;", "contactLoader", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ca3iT", "Landroidx/constraintlayout/widget/ConstraintLayout;", "itemPermission", "Landroidx/appcompat/widget/AppCompatImageView;", "bBHqyf", "Landroidx/appcompat/widget/AppCompatImageView;", "ivBack", "xnFvJEz", "referWhatsAppButtonConstraintLayout", "cOkM2", "moreButton", "Landroidx/appcompat/widget/AppCompatButton;", "sRtu3PUY", "Landroidx/appcompat/widget/AppCompatButton;", "bAllowAccess", "Landroidx/appcompat/widget/AppCompatEditText;", "ytgMq", "Landroidx/appcompat/widget/AppCompatEditText;", "etSearchBar", "lw3QOa", "itemBonusDetailEarning", "qLTwSRg", "dummyBg", "kEFka3", "noContactsLayout", "nhkrxQ", "overlayErrorBack", "gzG2nSGx", "tvRLandingEntryPoint", "aunfN", "errorOverlayContainer", "lxTJQA", "tvRLandingCode", "c7YX1WU9", "Landroid/view/View;", "vRCodeClick", "unpHX", "itemSearch", "jac3rpKK", "mainLoader", "egwiL", "contactPDescription", "Lcom/google/android/material/appbar/AppBarLayout;", "hPPIn", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Landroidx/cardview/widget/CardView;", "tEbMphw", "Landroidx/cardview/widget/CardView;", "suggestionButtonShadow", "vzUOf", "suggestionButton", "Landroid/widget/FrameLayout;", "tsE7SX", "Landroid/widget/FrameLayout;", "friendSuggestionContainer", "Landroid/widget/TextView;", "rNBr2J6", "Landroid/widget/TextView;", "tvBonusDetailEarning", "gWHlGdCk", "referAndEarnHeader", "mmRtg", "tvContactReferralHeading", "iAc5tE", "searchTopCornerBackground", "jjhZYMmG", "contactReferralAppsflyerTopMessage", "xDFeab8G", "upArrow", "kTQyJgB", "backToTop", "qfNLGfG", "shouldShowSnackBar", "iKLSkMU1", "sfRV", "pl7gz", "rootView", "dUMDR3", "getPreInflateView", "()Landroid/view/View;", "s8FtmDOZ", "preInflateView", "net/one97/paytm/referral/fragment/ContactReferralLandingFragment$Gyx10a", "utI2b6", "Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment$Gyx10a;", "onTouchListener", "qIFPdAS", "zYSqZs0r", "mQ7QZuNA", "(Z)V", "isKeyboardDismissedByScroll", "rIHX3", "getSelectedPosition", "setSelectedPosition", "selectedPosition", "Lkotlinx/coroutines/IDClkQ0;", "rVVCuD", "Lkotlinx/coroutines/IDClkQ0;", "referralImageBgJob", "jG3Kcwxd", "isEndScrollReached", "net/one97/paytm/referral/fragment/ContactReferralLandingFragment$Jg4Z0Io9", "pLwVUFgf", "Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment$Jg4Z0Io9;", "sfDataObserver", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "x7Pg0Y", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "i73tA", "()Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "eg2JS", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "tncBottomSheetDialog", "Lkotlin/Function2;", "", "lMYBjm1Z", "Lkotlin/jvm/functions/Function2;", "generateShortUr", "Lkotlin/Function3;", "fhDfH", "Lkotlin/jvm/functions/Function3;", "clickEventMainContact", "Lby9d0b1/AAnYcst;", "xKNXp", "Lby9d0b1/AAnYcst;", "permissionLauncher", "Lnet/one97/paytm/referral/fragment/PGzD6265;", "w8CBmK", "Lnet/one97/paytm/referral/fragment/PGzD6265;", "shareYourReferralBottomSheet", "yTL1Gt", "isPartialEventLogged", "setPartialEventLogged", "cYUiV", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactReferralLandingFragment extends p562sd.HicDZW implements View.OnClickListener, net.one97.paytm.referral.utility.AAnYcst, VerticalVHClickListener {

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int v89owQ = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public ConstraintLayout errorOverlayContainer;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AppCompatImageView ivBack;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public View vRCodeClick;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AppCompatImageView moreButton;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ConstraintLayout itemPermission;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CollapsingToolbarLayout collapsingToolbar;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public View preInflateView;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public AppCompatTextView contactPDescription;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public AppCompatTextView referAndEarnHeader;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean disableClickInteraction;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public AppCompatTextView tvRLandingEntryPoint;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AppCompatTextView topKnowMoreText;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public View searchTopCornerBackground;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public RecyclerView sfRV;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public boolean isEndScrollReached;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public LottieAnimationView mainLoader;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public ConstraintLayout contactReferralAppsflyerTopMessage;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ConstraintLayout noContactsLayout;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public AppCompatTextView backToTop;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ConstraintLayout itemBonusDetailEarning;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public AppCompatTextView tvRLandingCode;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public AppCompatTextView tvContactReferralHeading;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public AppCompatImageView overlayErrorBack;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public RecyclerView rvContact;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public boolean isKeyboardDismissedByScroll;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public AppCompatImageView dummyBg;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public int selectedPosition;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public TextView tvBonusDetailEarning;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public IDClkQ0 referralImageBgJob;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AppCompatButton bAllowAccess;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public CardView suggestionButtonShadow;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public FrameLayout friendSuggestionContainer;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public ConstraintLayout itemSearch;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ContactReferralViewModel contactReferralViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int backGroundColorForStoreFront;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public LottieAnimationView suggestionButton;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public PGzD6265 shareYourReferralBottomSheet;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public BottomSheetDialog tncBottomSheetDialog;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public AppCompatImageView upArrow;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Uri imageUriForSharing;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public by9d0b1.AAnYcst permissionLauncher;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ConstraintLayout referWhatsAppButtonConstraintLayout;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public boolean isPartialEventLogged;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public AppCompatEditText etSearchBar;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isWhatsAppInstalled;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public LottieAnimationView contactLoader;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String groupValue = "";

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public boolean shouldShowSnackBar = true;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public final Gyx10a onTouchListener = new Gyx10a();

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public final Jg4Z0Io9 sfDataObserver = new Jg4Z0Io9();

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public final Function2 generateShortUr = new Function2() { // from class: net.one97.paytm.referral.fragment.NUIvmoc
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ContactReferralLandingFragment.ybuvckV(this.njNibPNp, (String) obj, ((Integer) obj2).intValue());
        }
    };

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final Function3 clickEventMainContact = new Function3() { // from class: net.one97.paytm.referral.fragment.AAnYcst
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ContactReferralLandingFragment.aI4k8(this.njNibPNp, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.AXWzg4r {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            View view = null;
            if (i10 != 0) {
                if (i10 == 1 && !ContactReferralLandingFragment.this.getIsKeyboardDismissedByScroll()) {
                    AppCompatEditText appCompatEditText = ContactReferralLandingFragment.this.etSearchBar;
                    if (appCompatEditText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
                    } else {
                        view = appCompatEditText;
                    }
                    view.clearFocus();
                    Object systemService = ContactReferralLandingFragment.this.requireActivity().getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(recyclerView.getWindowToken(), 0);
                    ContactReferralLandingFragment.this.mQ7QZuNA(true);
                    return;
                }
                return;
            }
            ContactReferralLandingFragment.this.mQ7QZuNA(false);
            RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() <= 1) {
                AppCompatTextView appCompatTextView = ContactReferralLandingFragment.this.backToTop;
                if (appCompatTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backToTop");
                } else {
                    view = appCompatTextView;
                }
                view.setVisibility(8);
                return;
            }
            AppCompatTextView appCompatTextView2 = ContactReferralLandingFragment.this.backToTop;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backToTop");
            } else {
                view = appCompatTextView2;
            }
            view.setVisibility(0);
            ContactReferralLandingFragment.this.qxaeMne0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements RNKsLmd {
        public Bv3FS() {
        }

        public static final void eLbhX59K(ContactReferralLandingFragment contactReferralLandingFragment) {
            RecyclerView recyclerView = contactReferralLandingFragment.rvContact;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContact");
                recyclerView = null;
            }
            RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                final ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
                int iIntValue = num.intValue();
                String str = (String) contactReferralLandingFragment.rTaR0().getComsJsonErrorType().getValue();
                if (str == null) {
                    str = "";
                }
                contactReferralLandingFragment.loOdI(iIntValue, str, contactReferralLandingFragment.rTaR0().getListOfAllContacts().size());
                LottieAnimationView lottieAnimationView = null;
                AppCompatTextView appCompatTextView = null;
                if (contactReferralLandingFragment.rTaR0().getListOfAllContacts().isEmpty()) {
                    if (iIntValue == 11) {
                        contactReferralLandingFragment.fXhhr6w();
                        LottieAnimationView lottieAnimationView2 = contactReferralLandingFragment.contactLoader;
                        if (lottieAnimationView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contactLoader");
                        } else {
                            lottieAnimationView = lottieAnimationView2;
                        }
                        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
                        return;
                    }
                    return;
                }
                AppCompatTextView appCompatTextView2 = contactReferralLandingFragment.tvContactReferralHeading;
                if (appCompatTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
                    appCompatTextView2 = null;
                }
                appCompatTextView2.setVisibility(0);
                AppCompatImageView appCompatImageView = contactReferralLandingFragment.upArrow;
                if (appCompatImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upArrow");
                    appCompatImageView = null;
                }
                appCompatImageView.setVisibility(0);
                if (iIntValue == 11) {
                    contactReferralLandingFragment.hjl7J();
                    contactReferralLandingFragment.pZi0n();
                    contactReferralLandingFragment.bdisc7a();
                    contactReferralLandingFragment.rTaR0().p5ixf7A();
                } else {
                    AppCompatTextView appCompatTextView3 = contactReferralLandingFragment.tvContactReferralHeading;
                    if (appCompatTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
                        appCompatTextView3 = null;
                    }
                    appCompatTextView3.setText(contactReferralLandingFragment.getString(Mp.HicDZW.referral_contact_guidance_text1));
                }
                CollapsingToolbarLayout collapsingToolbarLayout = contactReferralLandingFragment.collapsingToolbar;
                if (collapsingToolbarLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
                    collapsingToolbarLayout = null;
                }
                collapsingToolbarLayout.setMinimumHeight(0);
                CollapsingToolbarLayout collapsingToolbarLayout2 = contactReferralLandingFragment.collapsingToolbar;
                if (collapsingToolbarLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
                    collapsingToolbarLayout2 = null;
                }
                collapsingToolbarLayout2.requestLayout();
                ConstraintLayout constraintLayout = contactReferralLandingFragment.itemSearch;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemSearch");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(0);
                RecyclerView recyclerView = contactReferralLandingFragment.rvContact;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvContact");
                    recyclerView = null;
                }
                if (recyclerView.getAdapter() != null) {
                    RecyclerView recyclerView2 = contactReferralLandingFragment.rvContact;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvContact");
                        recyclerView2 = null;
                    }
                    recyclerView2.post(new Runnable() { // from class: net.one97.paytm.referral.fragment.O5Z56VT6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ContactReferralLandingFragment.Bv3FS.eLbhX59K(contactReferralLandingFragment);
                        }
                    });
                } else {
                    RecyclerView recyclerView3 = contactReferralLandingFragment.rvContact;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvContact");
                        recyclerView3 = null;
                    }
                    recyclerView3.setAdapter(new p571sm.W7Cnq5(contactReferralLandingFragment.rTaR0(), contactReferralLandingFragment.rTaR0().getProgressContactData(), contactReferralLandingFragment.clickEventMainContact, contactReferralLandingFragment.isWhatsAppInstalled));
                    contactReferralLandingFragment.gqSXcI(0);
                }
                LottieAnimationView lottieAnimationView3 = contactReferralLandingFragment.contactLoader;
                if (lottieAnimationView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactLoader");
                    lottieAnimationView3 = null;
                }
                net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView3);
                AppCompatTextView appCompatTextView4 = contactReferralLandingFragment.backToTop;
                if (appCompatTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backToTop");
                } else {
                    appCompatTextView = appCompatTextView4;
                }
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Context contextRequireContext = contactReferralLandingFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                appCompatTextView.setBackground(companion.oqgjooY(contextRequireContext, Mp.LNd998w.dark_600, 50.0f, 50.0f));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends RecyclerView.AXWzg4r {
        public GU39Hcg() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (ContactReferralLandingFragment.this.rTaR0().getSearchQuery().length() == 0) {
                if (i10 == 1 && !ContactReferralLandingFragment.this.isEndScrollReached) {
                    ContactReferralLandingFragment.this.xpUQKT("scroll");
                }
                if (recyclerView.canScrollVertically(1)) {
                    ContactReferralLandingFragment.this.isEndScrollReached = false;
                } else {
                    if (ContactReferralLandingFragment.this.isEndScrollReached) {
                        return;
                    }
                    ContactReferralLandingFragment.this.xpUQKT("end_scroll");
                    ContactReferralLandingFragment.this.isEndScrollReached = true;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements View.OnTouchListener {
        public Gyx10a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getAction() != 0) {
                return true;
            }
            AppBarLayout appBarLayout = ContactReferralLandingFragment.this.appBarLayout;
            if (appBarLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout = null;
            }
            appBarLayout.setExpanded(false);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements RNKsLmd {
        public HicDZW() {
        }

        public void eszJ2B0a(int i10) throws UnsupportedEncodingException {
            switch (i10) {
                case 200:
                    ContactReferralLandingFragment.this.ydWkWRd();
                    break;
                case 201:
                    ContactReferralLandingFragment.this.mfomz4e();
                    break;
                case 202:
                    ContactReferralLandingFragment.this.vpxfL5();
                    break;
            }
        }

        @Override // androidx.lifecycle.RNKsLmd
        public /* bridge */ /* synthetic */ void onChanged(Object obj) throws UnsupportedEncodingException {
            eszJ2B0a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements RNKsLmd {
        public JQAVH() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String comsError) {
            Intrinsics.checkNotNullParameter(comsError, "comsError");
            if (Intrinsics.areEqual(ContactsErrorType.JSON_PARSING_ERROR.toString(), comsError)) {
                ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
                contactReferralLandingFragment.mnnFu(contactReferralLandingFragment.requireActivity(), "ReferralContact", "failure_event_json_parsing", CollectionsKt.arrayListOf(ContactReferralLandingFragment.this.rTaR0().kwniG(), comsError, ContactReferralLandingFragment.this.rTaR0().jcL6PiUV(), "new_flow"), "/referral_landing_r2", "referral");
            } else {
                String str = ContactReferralLandingFragment.this.rTaR0().getListOfAllContacts().isEmpty() ? "failure_event_no_contacts" : "failure_event_partial_contacts";
                ContactReferralLandingFragment contactReferralLandingFragment2 = ContactReferralLandingFragment.this;
                contactReferralLandingFragment2.mnnFu(contactReferralLandingFragment2.requireActivity(), "ReferralContact", str, CollectionsKt.arrayListOf(ContactReferralLandingFragment.this.rTaR0().kwniG(), comsError, ContactReferralLandingFragment.this.rTaR0().jcL6PiUV(), "new_flow"), "/referral_landing_r2", "referral");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends SFDataObserver {
        public Jg4Z0Io9() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            View view = ContactReferralLandingFragment.this.rootView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.nativeCampaignView)).setVisibility(8);
            ContactReferralLandingFragment.this.v7YrX3();
            View view2 = ContactReferralLandingFragment.this.searchTopCornerBackground;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTopCornerBackground");
                view2 = null;
            }
            view2.setBackgroundColor(ContactReferralLandingFragment.this.backGroundColorForStoreFront);
            View view3 = ContactReferralLandingFragment.this.rootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view3 = null;
            }
            view3.findViewById(Mp.W7Cnq5.blankMarginForStorefront).setBackgroundColor(ContactReferralLandingFragment.this.backGroundColorForStoreFront);
            View view4 = ContactReferralLandingFragment.this.rootView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view4 = null;
            }
            ((ConstraintLayout) view4.findViewById(Mp.W7Cnq5.topHeaderContainerContactReferral)).setBackgroundColor(ContactReferralLandingFragment.this.backGroundColorForStoreFront);
            View view5 = ContactReferralLandingFragment.this.rootView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view5 = null;
            }
            ((AppCompatImageView) view5.findViewById(Mp.W7Cnq5.backgroundColor)).setBackgroundColor(ContactReferralLandingFragment.this.backGroundColorForStoreFront);
            ContactReferralLandingFragment.this.s6YWl();
            if (ContactReferralLandingFragment.this.requireActivity() instanceof ContactReferralActivity) {
                ContactReferralLandingFragment.this.requireActivity().getWindow().setStatusBarColor(ContactReferralLandingFragment.this.backGroundColorForStoreFront);
                FragmentActivity activity = ContactReferralLandingFragment.this.getActivity();
                StatusBarBaseActivity statusBarBaseActivity = activity instanceof StatusBarBaseActivity ? (StatusBarBaseActivity) activity : null;
                if (statusBarBaseActivity != null) {
                    statusBarBaseActivity.nimiGA(ContactReferralLandingFragment.this.backGroundColorForStoreFront);
                }
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            super.onSanitizationFailure(requestType, th2);
            View view = ContactReferralLandingFragment.this.rootView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            view.findViewById(Mp.W7Cnq5.blankMarginForStorefront).setVisibility(8);
            ContactReferralLandingFragment.this.v7YrX3();
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            String bgColor;
            net.one97.storefront.modal.sfcommon.View view;
            MetaLayout metaLayout;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                List<net.one97.storefront.modal.sfcommon.View> rvWidgets = data.getRvWidgets();
                ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
                int i10 = 0;
                for (Object obj : rvWidgets) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List<net.one97.storefront.modal.sfcommon.View> rvWidgets2 = data.getRvWidgets();
                    if (rvWidgets2 == null || (view = rvWidgets2.get(0)) == null || (metaLayout = view.getmMetaLayout()) == null || (bgColor = metaLayout.getBgColor()) == null) {
                        bgColor = "";
                    }
                    contactReferralLandingFragment.backGroundColorForStoreFront = Color.parseColor(bgColor);
                    i10 = i11;
                }
                ContactReferralLandingFragment.this.rTaR0().vY04b(data);
            } catch (Exception unused) {
            }
            super.onSanitizationSuccess(requestType, data);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends ClickableSpan {
        public JmXmcSi() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            CommonMethods.eszJ2B0a.jdF33N(textView);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().openWebViewActivity(ContactReferralLandingFragment.this.requireContext().getApplicationContext(), Tp.N1vNRFSd.eszJ2B0a.egsKh(), ContactReferralLandingFragment.this.getResources().getString(Mp.HicDZW.privacy_policy_contact));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(true);
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            AppCompatTextView appCompatTextView = ContactReferralLandingFragment.this.contactPDescription;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactPDescription");
                appCompatTextView = null;
            }
            ds2.setColor(xbU7b.eLbhX59K(appCompatTextView, Mp.RFQ3AA8.textNeutralStrong));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactReferralLandingFragment.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (ContactReferralLandingFragment.this.isAdded() && !ContactReferralLandingFragment.this.isDetached()) {
                    Context context = ContactReferralLandingFragment.this.getContext();
                    if (context != null) {
                        ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
                        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                        if (commonUtility.pXVfQS()) {
                            C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(context);
                            boolean z10 = pref.rJCQt16("version", 0, false) > 0;
                            contactReferralLandingFragment.rTaR0().hOufK(z10 ? commonUtility.gbFHS2(context) : CollectionsKt.toMutableList((Collection) Tp.N1vNRFSd.eszJ2B0a.k85yoboL()));
                            if (!z10 || (z10 && pref.rJCQt16("page_visit_count", 0, false) >= pref.rJCQt16("frequency", 0, false))) {
                                ContactReferralViewModel contactReferralViewModelRTaR0 = contactReferralLandingFragment.rTaR0();
                                this.label = 1;
                                if (contactReferralViewModelRTaR0.mbqfW(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            contactReferralLandingFragment.rTaR0().hOufK(CollectionsKt.toMutableList((Collection) Tp.N1vNRFSd.eszJ2B0a.k85yoboL()));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ContactReferralLandingFragment.this.rTaR0().jcL6PiUV());
            arrayList.add(ContactReferralLandingFragment.this.cAStK());
            ContactReferralLandingFragment.this.eHSR2Y6h(arrayList, SDKConstants.EventType.LocalError, "referral", "invoke coms sdk flow-fetchDataFromContactSdk");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.referral.model.XbU7b $comsKeywordsData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(net.one97.paytm.referral.model.XbU7b xbU7b, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$comsKeywordsData = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactReferralLandingFragment.this.new Lx1jI(this.$comsKeywordsData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = ContactReferralLandingFragment.this.getContext();
            if (context != null) {
                net.one97.paytm.referral.model.XbU7b xbU7b = this.$comsKeywordsData;
                C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(context);
                pref.eTQUrp("page_visit_count", 0, false);
                pref.eTQUrp("frequency", xbU7b.getFrequency(), false);
                pref.eTQUrp("version", xbU7b.getVersion(), false);
                CommonUtility.eszJ2B0a.cSo0B(context, xbU7b.getKeywords());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.referral.fragment.ContactReferralLandingFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ContactReferralLandingFragment eszJ2B0a() throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
            try {
                return new ContactReferralLandingFragment();
            } catch (Exception unused) {
                Constructor declaredConstructor = ContactReferralLandingFragment.class.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(null);
                Intrinsics.checkNotNull(objNewInstance);
                return (ContactReferralLandingFragment) objNewInstance;
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public N1vNRFSd() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            ContactReferralLandingFragment.this.mJ8rD82V(bitmap);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ContactReferralLandingFragment.this.imageUriForSharing = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public NUIvmoc(Function1 function) {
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
    public static final class O5Z56VT6 implements View.OnTouchListener {
        public O5Z56VT6() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            RecyclerView recyclerView = ContactReferralLandingFragment.this.rvContact;
            View view2 = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContact");
                recyclerView = null;
            }
            recyclerView.stopScroll();
            if (motionEvent != null && motionEvent.getAction() == 1) {
                float rawX = motionEvent.getRawX();
                AppCompatEditText appCompatEditText = ContactReferralLandingFragment.this.etSearchBar;
                if (appCompatEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
                    appCompatEditText = null;
                }
                int right = appCompatEditText.getRight();
                AppCompatEditText appCompatEditText2 = ContactReferralLandingFragment.this.etSearchBar;
                if (appCompatEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
                    appCompatEditText2 = null;
                }
                if (rawX >= right - appCompatEditText2.getCompoundPaddingRight()) {
                    AppCompatEditText appCompatEditText3 = ContactReferralLandingFragment.this.etSearchBar;
                    if (appCompatEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
                        appCompatEditText3 = null;
                    }
                    appCompatEditText3.setText("");
                    ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
                    FragmentActivity fragmentActivityRequireActivity = contactReferralLandingFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    contactReferralLandingFragment.aNX6Tlo(fragmentActivityRequireActivity);
                    AppCompatEditText appCompatEditText4 = ContactReferralLandingFragment.this.etSearchBar;
                    if (appCompatEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
                    } else {
                        view2 = appCompatEditText4;
                    }
                    view2.clearFocus();
                    return true;
                }
                AppBarLayout appBarLayout = ContactReferralLandingFragment.this.appBarLayout;
                if (appBarLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                    appBarLayout = null;
                }
                appBarLayout.setExpanded(false);
                RecyclerView recyclerView2 = ContactReferralLandingFragment.this.rvContact;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvContact");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(0);
                AppCompatTextView appCompatTextView = ContactReferralLandingFragment.this.backToTop;
                if (appCompatTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backToTop");
                } else {
                    view2 = appCompatTextView;
                }
                view2.setVisibility(4);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements UpdateConsentListener {
        public RFQ3AA8() {
        }

        @Override // net.one97.paytm.ups.listener.UpdateConsentListener
        public void onConsentUpdated(boolean z10, String s10, boolean z11) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (z10) {
                return;
            }
            ContactReferralLandingFragment.this.oc8Tbfa();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements RNKsLmd {
        public SFMiYa() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.referral.model.JQAVH otherCampaignLink) {
            String shortUrl;
            Intrinsics.checkNotNullParameter(otherCampaignLink, "otherCampaignLink");
            net.one97.paytm.referral.model.HicDZW data = otherCampaignLink.getData();
            if (data == null || (shortUrl = data.getShortUrl()) == null) {
                ContactReferralLandingFragment.this.waq9tYt(otherCampaignLink);
                return;
            }
            ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
            if (StringsKt.isBlank(shortUrl)) {
                contactReferralLandingFragment.waq9tYt(otherCampaignLink);
            } else {
                contactReferralLandingFragment.uVuh9VFA(shortUrl);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements RNKsLmd {
        public U080F() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.referral.model.IMpOqqn termsAndCondition) {
            Intrinsics.checkNotNullParameter(termsAndCondition, "termsAndCondition");
            ContactReferralLandingFragment.this.emls58(termsAndCondition);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements UpdateConsentListener {
        public VI3TfJlk() {
        }

        @Override // net.one97.paytm.ups.listener.UpdateConsentListener
        public void onConsentUpdated(boolean z10, String s10, boolean z11) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (z10) {
                return;
            }
            ContactReferralLandingFragment.this.ot8ywK();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements RNKsLmd {
        public VVpVRy() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NetworkCustomError error) {
            String string;
            Intrinsics.checkNotNullParameter(error, "error");
            ContactReferralLandingFragment contactReferralLandingFragment = ContactReferralLandingFragment.this;
            int statusCode = error.getStatusCode();
            if (statusCode == 401 || statusCode == 403 || statusCode == 410) {
                String strCAStK = contactReferralLandingFragment.cAStK();
                Bundle bundle = new Bundle();
                bundle.putString(Item.KEY_TAG, strCAStK);
                bundle.putString("group", contactReferralLandingFragment.vxViW());
                bundle.putString("utm_source", contactReferralLandingFragment.tfU2Um2C());
                bundle.putBoolean("isMC", contactReferralLandingFragment.xpah1X());
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().showSessionTimeOutAlert(contactReferralLandingFragment.requireActivity(), null, bundle, new NetworkCustomError(), false, true);
            } else {
                ArrayList arrayList = new ArrayList();
                String string2 = Integer.valueOf(error.getStatusCode()).toString();
                if (string2 == null) {
                    string2 = "statuscode is empty";
                }
                arrayList.add(string2);
                NetworkCustomError.ErrorType errorType = error.getErrorType();
                if (errorType == null || (string = errorType.toString()) == null) {
                    string = "error type is null";
                }
                arrayList.add(string);
                String url = error.getUrl();
                if (url == null) {
                    url = "url is null";
                }
                arrayList.add(url);
                contactReferralLandingFragment.eHSR2Y6h(arrayList, SDKConstants.EventType.LocalError, "referral", "network custom error in promo api");
                if (contactReferralLandingFragment.getActivity() instanceof ContactReferralActivity) {
                    contactReferralLandingFragment.qi41xwp(contactReferralLandingFragment.getString(Mp.HicDZW.campaign_data_not_available_heading), contactReferralLandingFragment.getString(Mp.HicDZW.campaign_data_not_available_description));
                } else {
                    contactReferralLandingFragment.lgDOB(5);
                }
            }
            LottieAnimationView lottieAnimationView = contactReferralLandingFragment.mainLoader;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainLoader");
                lottieAnimationView = null;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bmp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Bitmap bitmap, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$bmp = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactReferralLandingFragment.this.new W7Cnq5(this.$bmp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Uri uriOZ7qYn;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                if (ContactReferralLandingFragment.this.isAdded() && !ContactReferralLandingFragment.this.isDetached()) {
                    Context applicationContext = ContactReferralLandingFragment.this.requireContext().getApplicationContext();
                    if (applicationContext != null) {
                        File file = new File(applicationContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "share_image_" + ZQB7k.eszJ2B0a.ivfTYNl() + ".png");
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        this.$bmp.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                        fileOutputStream.close();
                        uriOZ7qYn = FileProvider.oZ7qYn(applicationContext, applicationContext.getPackageName() + ".provider", file);
                    } else {
                        uriOZ7qYn = null;
                    }
                    ContactReferralLandingFragment.this.imageUriForSharing = uriOZ7qYn;
                }
            } catch (Exception e10) {
                ContactReferralLandingFragment.this.imageUriForSharing = null;
                e10.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements IVerticalCallbackListener {
        public final /* synthetic */ Function1 eszJ2B0a;

        public XbU7b(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Pair data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Function1 function1 = this.eszJ2B0a;
            String string = StringsKt.trim((CharSequence) data.getSecond()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            function1.invoke(string);
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            this.eszJ2B0a.invoke(null);
        }
    }

    public static final Unit aI4k8(ContactReferralLandingFragment contactReferralLandingFragment, int i10, int i11, String value) {
        String string;
        Intrinsics.checkNotNullParameter(value, "value");
        if (i11 != 105) {
            if (i11 != 106) {
                if (i11 != 108) {
                    if (i11 != 124) {
                        switch (i11) {
                            case 111:
                                contactReferralLandingFragment.o1ATe();
                                if (!contactReferralLandingFragment.rTaR0().xaBTL6e()) {
                                    contactReferralLandingFragment.rTaR0().e6rmnLZn();
                                } else {
                                    Object obj = contactReferralLandingFragment.rTaR0().getFilteredListOfContact().get(i10);
                                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                    net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) obj;
                                    ContactReferralViewModel contactReferralViewModelRTaR0 = contactReferralLandingFragment.rTaR0();
                                    ContactReferralViewModel contactReferralViewModelRTaR1 = contactReferralLandingFragment.rTaR0();
                                    String strJAM6dcNA = ((net.one97.paytm.referral.model.W7Cnq5) contactReferralLandingFragment.rTaR0().getFilteredListOfContact().get(i10)).jAM6dcNA();
                                    Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getNumber(...)");
                                    String strF65E22u = contactReferralViewModelRTaR0.f65E22u(contactReferralViewModelRTaR1.f65E22u(strJAM6dcNA));
                                    net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
                                    ContactReferralViewModel contactReferralViewModelRTaR2 = contactReferralLandingFragment.rTaR0();
                                    boolean zXpah1X = contactReferralLandingFragment.xpah1X();
                                    Context context = contactReferralLandingFragment.getContext();
                                    if (context == null || (string = context.getString(Mp.HicDZW.referral_share_prefix)) == null) {
                                        string = "";
                                    }
                                    String strL7N8t = contactReferralViewModelRTaR2.l7N8t(zXpah1X, string);
                                    Context contextRequireContext = contactReferralLandingFragment.requireContext();
                                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                    lx1jI.bsO5Vo(strL7N8t, null, strF65E22u, contextRequireContext);
                                    if (!contactReferralLandingFragment.rTaR0().getIsCustomContact()) {
                                        contactReferralLandingFragment.mnnFu(contactReferralLandingFragment.requireContext().getApplicationContext(), "referral new screen", "invite_clicked_sms", CollectionsKt.arrayListOf(contactReferralLandingFragment.rTaR0().kwniG(), String.valueOf(contactReferralLandingFragment.rTaR0().eGN7m5()), contactReferralLandingFragment.tfU2Um2C(), contactReferralLandingFragment.cAStK(), w7Cnq5.yxejkub() == 1 ? "favourite" : "", "new_flow", String.valueOf(i10)), "/referral_landing_r2", "referral");
                                    } else {
                                        contactReferralLandingFragment.mnnFu(contactReferralLandingFragment.requireContext().getApplicationContext(), "referral new screen", "invite_clicked_sms", CollectionsKt.arrayListOf(contactReferralLandingFragment.rTaR0().kwniG(), String.valueOf(contactReferralLandingFragment.rTaR0().eGN7m5()), contactReferralLandingFragment.tfU2Um2C(), contactReferralLandingFragment.cAStK(), "", "unsaved_contact", String.valueOf(i10)), "/referral_landing_r2", "referral");
                                    }
                                }
                                break;
                            case 112:
                                if (!contactReferralLandingFragment.rTaR0().xaBTL6e()) {
                                    contactReferralLandingFragment.rTaR0().e6rmnLZn();
                                } else {
                                    contactReferralLandingFragment.yhHcx(i10, true, true, contactReferralLandingFragment.rTaR0().getIsCustomContact());
                                }
                                break;
                            case 113:
                                if (!contactReferralLandingFragment.rTaR0().xaBTL6e()) {
                                    contactReferralLandingFragment.rTaR0().e6rmnLZn();
                                } else {
                                    contactReferralLandingFragment.yhHcx(i10, true, false, contactReferralLandingFragment.rTaR0().getIsCustomContact());
                                }
                                break;
                        }
                    } else if (contactReferralLandingFragment.rTaR0().xaBTL6e()) {
                        contactReferralLandingFragment.xpUQKT("suggestion_clicked");
                        contactReferralLandingFragment.yxMZMDE();
                    } else {
                        contactReferralLandingFragment.rTaR0().e6rmnLZn();
                    }
                } else if (contactReferralLandingFragment.rTaR0().xaBTL6e()) {
                    contactReferralLandingFragment.yhHcx(i10, false, true, contactReferralLandingFragment.rTaR0().getIsCustomContact());
                } else {
                    contactReferralLandingFragment.rTaR0().e6rmnLZn();
                }
            } else if (contactReferralLandingFragment.rTaR0().xaBTL6e()) {
                contactReferralLandingFragment.iONTfh(HttpStatusCodes.STATUS_CODE_SEE_OTHER, i10);
            } else {
                contactReferralLandingFragment.rTaR0().e6rmnLZn();
            }
        } else if (contactReferralLandingFragment.rTaR0().xaBTL6e()) {
            contactReferralLandingFragment.iONTfh(302, i10);
        } else {
            contactReferralLandingFragment.rTaR0().e6rmnLZn();
        }
        return Unit.INSTANCE;
    }

    public static final boolean ag50RLn1(ContactReferralLandingFragment contactReferralLandingFragment, View view) {
        contactReferralLandingFragment.fHcjTPEy("code_copied", "referral new screen", contactReferralLandingFragment.b4SuACK(), "/referral_landing_r2");
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = contactReferralLandingFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        CommonMethods.Companion.mK94T(companion, contextRequireContext, contactReferralLandingFragment.rTaR0().rJf1uA1G(), false, 4, null);
        return true;
    }

    private final void b4iD7lts() {
        zYX19F2d();
        ConstraintLayout constraintLayout = this.itemPermission;
        LottieAnimationView lottieAnimationView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemPermission");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        LottieAnimationView lottieAnimationView2 = this.contactLoader;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactLoader");
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
        oc8Tbfa();
    }

    public static final void dNJwzjp3(ContactReferralLandingFragment contactReferralLandingFragment, View view, View view2) {
        contactReferralLandingFragment.rDW7xvU();
        view.setVisibility(0);
        contactReferralLandingFragment.zDOLcbc();
    }

    public static final void ddYrw(ContactReferralLandingFragment contactReferralLandingFragment, int i10) {
        contactReferralLandingFragment.rTaR0().znIff(i10);
    }

    public static final void eHqOrL0f(ContactReferralLandingFragment contactReferralLandingFragment, View view) {
        contactReferralLandingFragment.m4NIP();
    }

    public static final Unit gN3IwJ(ContactReferralLandingFragment contactReferralLandingFragment, String str) {
        contactReferralLandingFragment.fHcjTPEy("new_code_visible", "referral new screen", contactReferralLandingFragment.b4SuACK(), "/referral_landing_r2");
        AppCompatTextView appCompatTextView = contactReferralLandingFragment.tvRLandingCode;
        AppCompatTextView appCompatTextView2 = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
            appCompatTextView = null;
        }
        appCompatTextView.setText(Html.fromHtml(contactReferralLandingFragment.getString(Mp.HicDZW.share_your_referral_code) + " <b>" + str + "</b>", 63));
        View view = contactReferralLandingFragment.vRCodeClick;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vRCodeClick");
            view = null;
        }
        view.setVisibility(8);
        AppCompatTextView appCompatTextView3 = contactReferralLandingFragment.tvRLandingCode;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
        } else {
            appCompatTextView2 = appCompatTextView3;
        }
        appCompatTextView2.setCompoundDrawablesWithIntrinsicBounds(Mp.XbU7b.ic_rcode_landing_left, 0, 0, 0);
        return Unit.INSTANCE;
    }

    public static final Unit gkH7cc5(ContactReferralLandingFragment contactReferralLandingFragment, int i10) {
        contactReferralLandingFragment.iONTfh(i10, 0);
        return Unit.INSTANCE;
    }

    public static final void gwhB7FAW(ContactReferralLandingFragment contactReferralLandingFragment, AppBarLayout appBarLayout, int i10) {
        View view = null;
        if (Math.abs(i10) - appBarLayout.getTotalScrollRange() >= -20) {
            View view2 = contactReferralLandingFragment.searchTopCornerBackground;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTopCornerBackground");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        View view3 = contactReferralLandingFragment.searchTopCornerBackground;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTopCornerBackground");
        } else {
            view = view3;
        }
        view.setVisibility(4);
    }

    public static final void hYBrF(ContactReferralLandingFragment contactReferralLandingFragment) {
        contactReferralLandingFragment.uQYm2Wum();
    }

    private final void initUI() {
        View view = this.rootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        this.rvContact = (RecyclerView) view.findViewById(Mp.W7Cnq5.rvContact);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        this.collapsingToolbar = (CollapsingToolbarLayout) view3.findViewById(Mp.W7Cnq5.collapsing_toolbar);
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.topKnowMoreText = (AppCompatTextView) view4.findViewById(Mp.W7Cnq5.topKnowMoreText);
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        this.contactLoader = (LottieAnimationView) view5.findViewById(Mp.W7Cnq5.contactLoader);
        View view6 = this.rootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        this.itemPermission = (ConstraintLayout) view6.findViewById(Mp.W7Cnq5.itemPermission);
        View view7 = this.rootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view7 = null;
        }
        this.ivBack = (AppCompatImageView) view7.findViewById(Mp.W7Cnq5.iv_back);
        View view8 = this.rootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view8 = null;
        }
        this.referWhatsAppButtonConstraintLayout = (ConstraintLayout) view8.findViewById(Mp.W7Cnq5.referWhatsAppButtonConstraintLayout);
        View view9 = this.rootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view9 = null;
        }
        this.moreButton = (AppCompatImageView) view9.findViewById(Mp.W7Cnq5.moreButton);
        View view10 = this.rootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view10 = null;
        }
        this.bAllowAccess = (AppCompatButton) view10.findViewById(Mp.W7Cnq5.bAllowAccess);
        View view11 = this.rootView;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view11 = null;
        }
        this.etSearchBar = (AppCompatEditText) view11.findViewById(Mp.W7Cnq5.etSearchBar);
        View view12 = this.rootView;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view12 = null;
        }
        this.itemBonusDetailEarning = (ConstraintLayout) view12.findViewById(Mp.W7Cnq5.itemBonusDetailEarning);
        View view13 = this.rootView;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view13 = null;
        }
        this.dummyBg = (AppCompatImageView) view13.findViewById(Mp.W7Cnq5.dummy_bg);
        View view14 = this.rootView;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view14 = null;
        }
        this.noContactsLayout = (ConstraintLayout) view14.findViewById(Mp.W7Cnq5.noContactsLayout);
        View view15 = this.rootView;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view15 = null;
        }
        this.overlayErrorBack = (AppCompatImageView) view15.findViewById(Mp.W7Cnq5.overlayErrorBack);
        View view16 = this.rootView;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view16 = null;
        }
        this.tvRLandingEntryPoint = (AppCompatTextView) view16.findViewById(Mp.W7Cnq5.tvRLandingEntryPoint);
        View view17 = this.rootView;
        if (view17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view17 = null;
        }
        this.errorOverlayContainer = (ConstraintLayout) view17.findViewById(Mp.W7Cnq5.errorOverlayContainer);
        View view18 = this.rootView;
        if (view18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view18 = null;
        }
        this.tvRLandingCode = (AppCompatTextView) view18.findViewById(Mp.W7Cnq5.tvRLandingCode);
        View view19 = this.rootView;
        if (view19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view19 = null;
        }
        this.vRCodeClick = view19.findViewById(Mp.W7Cnq5.vRCodeClick);
        View view20 = this.rootView;
        if (view20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view20 = null;
        }
        this.itemSearch = (ConstraintLayout) view20.findViewById(Mp.W7Cnq5.itemSearch);
        View view21 = this.rootView;
        if (view21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view21 = null;
        }
        this.mainLoader = (LottieAnimationView) view21.findViewById(Mp.W7Cnq5.mainLoader);
        View view22 = this.rootView;
        if (view22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view22 = null;
        }
        this.contactPDescription = (AppCompatTextView) view22.findViewById(Mp.W7Cnq5.contact_p_description);
        View view23 = this.rootView;
        if (view23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view23 = null;
        }
        this.appBarLayout = (AppBarLayout) view23.findViewById(Mp.W7Cnq5.appBarLayout);
        View view24 = this.rootView;
        if (view24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view24 = null;
        }
        this.suggestionButtonShadow = (CardView) view24.findViewById(Mp.W7Cnq5.suggestionButtonShadow);
        View view25 = this.rootView;
        if (view25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view25 = null;
        }
        this.suggestionButton = (LottieAnimationView) view25.findViewById(Mp.W7Cnq5.suggestionButton);
        View view26 = this.rootView;
        if (view26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view26 = null;
        }
        this.friendSuggestionContainer = (FrameLayout) view26.findViewById(Mp.W7Cnq5.friendSuggestionContainer);
        View view27 = this.rootView;
        if (view27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view27 = null;
        }
        this.tvBonusDetailEarning = (TextView) view27.findViewById(Mp.W7Cnq5.tvBonusDetailEarning);
        View view28 = this.rootView;
        if (view28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view28 = null;
        }
        this.referAndEarnHeader = (AppCompatTextView) view28.findViewById(Mp.W7Cnq5.referAndEarnHeader);
        View view29 = this.rootView;
        if (view29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view29 = null;
        }
        this.tvContactReferralHeading = (AppCompatTextView) view29.findViewById(Mp.W7Cnq5.tvContactReferralHeading);
        View view30 = this.rootView;
        if (view30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view30 = null;
        }
        this.searchTopCornerBackground = view30.findViewById(Mp.W7Cnq5.searchTopCornerBackground);
        View view31 = this.rootView;
        if (view31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view31 = null;
        }
        this.contactReferralAppsflyerTopMessage = (ConstraintLayout) view31.findViewById(Mp.W7Cnq5.contactReferralAppsflyerTopMessage);
        View view32 = this.rootView;
        if (view32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view32 = null;
        }
        this.upArrow = (AppCompatImageView) view32.findViewById(Mp.W7Cnq5.acivUpArrow);
        View view33 = this.rootView;
        if (view33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view33 = null;
        }
        this.backToTop = (AppCompatTextView) view33.findViewById(Mp.W7Cnq5.backToTop);
        RecyclerView recyclerView = this.rvContact;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        View view34 = this.rootView;
        if (view34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view34 = null;
        }
        RecyclerView recyclerView2 = (RecyclerView) view34.findViewById(Mp.W7Cnq5.storeFrontContainer);
        this.sfRV = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfRV");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        uGqEAGg((ContactReferralViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K((PaytmActivity) fragmentActivityRequireActivity, ContactReferralViewModel.class));
        CollapsingToolbarLayout collapsingToolbarLayout = this.collapsingToolbar;
        if (collapsingToolbarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout = null;
        }
        collapsingToolbarLayout.setMinimumHeight(h0P4LE());
        if (oUtADv()) {
            ConstraintLayout constraintLayout = this.itemPermission;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemPermission");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
            LottieAnimationView lottieAnimationView = this.contactLoader;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactLoader");
                lottieAnimationView = null;
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
        } else {
            LottieAnimationView lottieAnimationView2 = this.contactLoader;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactLoader");
                lottieAnimationView2 = null;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView2);
        }
        mEK9Xv();
        net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.isWhatsAppInstalled = lx1jI.osx7Pl0E("com.whatsapp", contextRequireContext);
        rTaR0().i79wcYC(this.isWhatsAppInstalled);
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        this.backGroundColorForStoreFront = xbU7b.aXYSYCVY(requireActivity(), Mp.RFQ3AA8.backgroundPrimaryWeak, "");
        FragmentActivity activity = getActivity();
        StatusBarBaseActivity statusBarBaseActivity = activity instanceof StatusBarBaseActivity ? (StatusBarBaseActivity) activity : null;
        if (statusBarBaseActivity != null) {
            statusBarBaseActivity.nimiGA(this.backGroundColorForStoreFront);
            Unit unit = Unit.INSTANCE;
        }
        zDOLcbc();
        AppCompatTextView appCompatTextView = this.topKnowMoreText;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topKnowMoreText");
            appCompatTextView = null;
        }
        TextPaint paint = appCompatTextView.getPaint();
        if (paint != null) {
            paint.setUnderlineText(true);
            Unit unit2 = Unit.INSTANCE;
        }
        AppCompatImageView appCompatImageView = this.ivBack;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(this);
        AppCompatTextView appCompatTextView2 = this.tvContactReferralHeading;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setOnClickListener(this);
        ConstraintLayout constraintLayout2 = this.referWhatsAppButtonConstraintLayout;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referWhatsAppButtonConstraintLayout");
            constraintLayout2 = null;
        }
        constraintLayout2.setOnClickListener(this);
        AppCompatImageView appCompatImageView2 = this.moreButton;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButton");
            appCompatImageView2 = null;
        }
        appCompatImageView2.setOnClickListener(this);
        AppCompatButton appCompatButton = this.bAllowAccess;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bAllowAccess");
            appCompatButton = null;
        }
        appCompatButton.setOnClickListener(this);
        AppCompatTextView appCompatTextView3 = this.topKnowMoreText;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topKnowMoreText");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setOnClickListener(this);
        AppCompatEditText appCompatEditText = this.etSearchBar;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText = null;
        }
        appCompatEditText.setOnClickListener(this);
        AppCompatImageView appCompatImageView3 = this.upArrow;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upArrow");
            appCompatImageView3 = null;
        }
        appCompatImageView3.setOnClickListener(this);
        AppCompatTextView appCompatTextView4 = this.backToTop;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backToTop");
            appCompatTextView4 = null;
        }
        appCompatTextView4.setOnClickListener(this);
        AppCompatImageView appCompatImageView4 = this.moreButton;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButton");
            appCompatImageView4 = null;
        }
        AppCompatImageView appCompatImageView5 = this.moreButton;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButton");
            appCompatImageView5 = null;
        }
        appCompatImageView4.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatImageView5.getContext(), Mp.LNd998w.white));
        AppCompatImageView appCompatImageView6 = this.dummyBg;
        if (appCompatImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dummyBg");
            appCompatImageView6 = null;
        }
        AppCompatImageView appCompatImageView7 = this.dummyBg;
        if (appCompatImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dummyBg");
            appCompatImageView7 = null;
        }
        appCompatImageView6.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatImageView7.getContext(), Mp.LNd998w.color_444444));
        ConstraintLayout constraintLayout3 = this.noContactsLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout3 = null;
        }
        ((AppCompatTextView) constraintLayout3.findViewById(Mp.W7Cnq5.goBackBtnTxt)).setOnClickListener(this);
        ConstraintLayout constraintLayout4 = this.noContactsLayout;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout4 = null;
        }
        ((CardView) constraintLayout4.findViewById(Mp.W7Cnq5.goBackButtonBorder)).setOnClickListener(this);
        AppCompatImageView appCompatImageView8 = this.overlayErrorBack;
        if (appCompatImageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayErrorBack");
            appCompatImageView8 = null;
        }
        appCompatImageView8.setOnClickListener(this);
        AppCompatTextView appCompatTextView5 = this.tvRLandingEntryPoint;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingEntryPoint");
            appCompatTextView5 = null;
        }
        appCompatTextView5.setOnClickListener(this);
        AppCompatButton appCompatButton2 = this.bAllowAccess;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bAllowAccess");
            appCompatButton2 = null;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        AppCompatButton appCompatButton3 = this.bAllowAccess;
        if (appCompatButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bAllowAccess");
            appCompatButton3 = null;
        }
        int iELbhX59K = xbU7b.eLbhX59K(appCompatButton3, Mp.RFQ3AA8.surface3);
        AppCompatButton appCompatButton4 = this.bAllowAccess;
        if (appCompatButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bAllowAccess");
            appCompatButton4 = null;
        }
        appCompatButton2.setBackground(companion.pXVfQS(iELbhX59K, 100.0f, 100.0f, 2, xbU7b.eLbhX59K(appCompatButton4, Mp.RFQ3AA8.borderNeutralWeak)));
        p587t7.MY3jR mY3jR = p587t7.MY3jR.eszJ2B0a;
        AppCompatImageView appCompatImageView9 = this.upArrow;
        if (appCompatImageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upArrow");
            appCompatImageView9 = null;
        }
        mY3jR.eLbhX59K("uparrow.png", appCompatImageView9, null);
        AppCompatTextView appCompatTextView6 = this.tvRLandingCode;
        if (appCompatTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
            appCompatTextView6 = null;
        }
        appCompatTextView6.setOnClickListener(this);
        mCGnzV2j();
        if (requireActivity() instanceof ContactReferralActivity) {
            return;
        }
        AppCompatImageView appCompatImageView10 = this.ivBack;
        if (appCompatImageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            appCompatImageView10 = null;
        }
        appCompatImageView10.setVisibility(4);
        AppCompatImageView appCompatImageView11 = this.overlayErrorBack;
        if (appCompatImageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayErrorBack");
            appCompatImageView11 = null;
        }
        appCompatImageView11.setVisibility(4);
        AppCompatTextView appCompatTextView7 = this.referAndEarnHeader;
        if (appCompatTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referAndEarnHeader");
            appCompatTextView7 = null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatTextView7.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        View view35 = this.rootView;
        if (view35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view35;
        }
        layoutParams2.oyaOvpOs = ((ConstraintLayout) view2.findViewById(Mp.W7Cnq5.topHeaderContainerContactReferral)).getId();
    }

    public static final void lZ5kd(ContactReferralLandingFragment contactReferralLandingFragment, boolean z10) {
        if (z10) {
            contactReferralLandingFragment.b4iD7lts();
        }
    }

    @JvmStatic
    public static final ContactReferralLandingFragment newInstance() {
        return INSTANCE.eszJ2B0a();
    }

    public static final void oLd0jsRV(Snackbar snackbar, View view) {
        snackbar.eImdmIyv();
    }

    public static final void pjQhqb(ContactReferralLandingFragment contactReferralLandingFragment, View view, View view2) {
        contactReferralLandingFragment.rDW7xvU();
        view.setVisibility(0);
        contactReferralLandingFragment.zDOLcbc();
    }

    public static final Unit pkC1aPfm(String str, String str2, String str3, String str4, String str5, ContactReferralLandingFragment contactReferralLandingFragment, net.one97.paytm.vipcashback.helper.HicDZW hicDZW, FragmentActivity fragmentActivity, int i10, String str6) {
        hicDZW.generateBrandedLink(fragmentActivity, "Invite", net.one97.paytm.referral.utility.LNd998w.eszJ2B0a.eszJ2B0a(str, str2, str6, str3, str4, str5, contactReferralLandingFragment.tfU2Um2C()), contactReferralLandingFragment.generateShortUr, i10);
        contactReferralLandingFragment.mnnFu(contactReferralLandingFragment.requireContext(), "referral new screen", "referral_link_request_initiated", CollectionsKt.arrayListOf(contactReferralLandingFragment.rTaR0().kwniG(), str), "/referral_landing_r2", "referral");
        return Unit.INSTANCE;
    }

    public static final void rXpArQh(ChipGroup chipGroup, final ContactReferralLandingFragment contactReferralLandingFragment, ChipGroup group, List checkedIds) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(checkedIds, "checkedIds");
        if (checkedIds.isEmpty()) {
            return;
        }
        Integer num = (Integer) checkedIds.get(0);
        Intrinsics.checkNotNull(num);
        final int iIndexOfChild = chipGroup.indexOfChild((Chip) chipGroup.findViewById(num.intValue()));
        if (iIndexOfChild == contactReferralLandingFragment.selectedPosition || iIndexOfChild >= contactReferralLandingFragment.rTaR0().getFilterList().size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(contactReferralLandingFragment.rTaR0().kwniG());
        arrayList.add(String.valueOf(contactReferralLandingFragment.rTaR0().eGN7m5()));
        arrayList.add(contactReferralLandingFragment.tfU2Um2C());
        arrayList.add(String.valueOf(iIndexOfChild));
        arrayList.add(contactReferralLandingFragment.rTaR0().getFilterList().get(iIndexOfChild));
        contactReferralLandingFragment.fHcjTPEy("label_clicked", "referral new screen", arrayList, "/referral_landing_r2");
        FragmentActivity fragmentActivityRequireActivity = contactReferralLandingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        contactReferralLandingFragment.aNX6Tlo(fragmentActivityRequireActivity);
        AppCompatEditText appCompatEditText = contactReferralLandingFragment.etSearchBar;
        RecyclerView recyclerView = null;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText = null;
        }
        appCompatEditText.setText("");
        AppCompatEditText appCompatEditText2 = contactReferralLandingFragment.etSearchBar;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText2 = null;
        }
        appCompatEditText2.clearFocus();
        contactReferralLandingFragment.selectedPosition = iIndexOfChild;
        RecyclerView recyclerView2 = contactReferralLandingFragment.rvContact;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            recyclerView2 = null;
        }
        recyclerView2.stopScroll();
        RecyclerView recyclerView3 = contactReferralLandingFragment.rvContact;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContact");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.post(new Runnable() { // from class: net.one97.paytm.referral.fragment.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                ContactReferralLandingFragment.ddYrw(this.njNibPNp, iIndexOfChild);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    public static final Unit te3k8(ContactReferralLandingFragment contactReferralLandingFragment, Integer num) {
        String str;
        String str2;
        String str3;
        ArrayList arrayListArrayListOf;
        if (num == null || num.intValue() != 401) {
            if (num != null && num.intValue() == 402) {
                str3 = "match_condition";
            } else {
                if (num != null && num.intValue() == 403) {
                    contactReferralLandingFragment.zMO5wV(contactReferralLandingFragment.rTaR0().getFilteredListOfContact());
                }
                str = "";
                str2 = str;
            }
            arrayListArrayListOf = CollectionsKt.arrayListOf(contactReferralLandingFragment.rTaR0().kwniG(), String.valueOf(contactReferralLandingFragment.rTaR0().eGN7m5()), contactReferralLandingFragment.tfU2Um2C(), contactReferralLandingFragment.cAStK(), "", str);
            if (str2.length() > 0) {
                contactReferralLandingFragment.mnnFu(contactReferralLandingFragment.requireContext().getApplicationContext(), "referral new screen", str2, arrayListArrayListOf, "/referral_landing_r2", "referral");
            }
            return Unit.INSTANCE;
        }
        str3 = "firsttime_visible";
        str = str3;
        str2 = "unsaved_contact_visible";
        arrayListArrayListOf = CollectionsKt.arrayListOf(contactReferralLandingFragment.rTaR0().kwniG(), String.valueOf(contactReferralLandingFragment.rTaR0().eGN7m5()), contactReferralLandingFragment.tfU2Um2C(), contactReferralLandingFragment.cAStK(), "", str);
        if (str2.length() > 0) {
            contactReferralLandingFragment.mnnFu(contactReferralLandingFragment.requireContext().getApplicationContext(), "referral new screen", str2, arrayListArrayListOf, "/referral_landing_r2", "referral");
        }
        return Unit.INSTANCE;
    }

    private final void uQYm2Wum() {
        if (getActivity() instanceof ContactReferralActivity) {
            requireActivity().finish();
        }
    }

    public static final Unit ybuvckV(ContactReferralLandingFragment contactReferralLandingFragment, String url, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        contactReferralLandingFragment.yCg4C59z(url);
        return Unit.INSTANCE;
    }

    public static final Unit yxYvjLW(ContactReferralLandingFragment contactReferralLandingFragment, net.one97.paytm.referral.model.XbU7b xbU7b) {
        if (contactReferralLandingFragment.isAdded() && !contactReferralLandingFragment.isDetached() && !xbU7b.getKeywords().isEmpty()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(contactReferralLandingFragment), Q5YIo.aXYSYCVY(), null, contactReferralLandingFragment.new Lx1jI(xbU7b, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public final void aDOYv() {
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext), rTaR0().jG8vLKI(), null, 2, null).aXYSYCVY().gbFHS2(null, new N1vNRFSd());
    }

    public final void aNX6Tlo(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public final ArrayList b4SuACK() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(rTaR0().kwniG());
        arrayList.add(String.valueOf(rTaR0().eGN7m5()));
        arrayList.add(tfU2Um2C());
        arrayList.add(cAStK());
        return arrayList;
    }

    public final void bJbjytx9(String existedShortUrl) {
        ArrayList arrayList = new ArrayList();
        if (existedShortUrl.length() == 0) {
            existedShortUrl = "";
        }
        arrayList.add(existedShortUrl);
        arrayList.add(oUtADv() ? "contact permission available" : "contact permission not available");
        eHSR2Y6h(arrayList, SDKConstants.EventType.LocalError, "referral", "shortUrl in api-checkBrandedLinkExistedOrNot");
    }

    public final void bdisc7a() {
        Resources resources = getResources();
        AppCompatTextView appCompatTextView = null;
        String string = resources != null ? resources.getString(Mp.HicDZW.referral_contact_guidance_text_with_count1) : null;
        Resources resources2 = getResources();
        String string2 = resources2 != null ? resources2.getString(Mp.HicDZW.referral_contact_guidance_text_with_count2) : null;
        String str = string + " " + rTaR0().getFilteredListOfContact().size() + " " + string2;
        try {
            SpannableString spannableString = new SpannableString(str);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, String.valueOf(rTaR0().getFilteredListOfContact().size()), 0, false, 6, (Object) null);
            int iIndexOf$default2 = 0;
            if (iIndexOf$default == -1) {
                iIndexOf$default = 0;
            }
            if (string2 != null) {
                try {
                    iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string2, " ", 0, false, 6, (Object) null);
                } catch (Exception unused) {
                    AppCompatTextView appCompatTextView2 = this.tvContactReferralHeading;
                    if (appCompatTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
                    } else {
                        appCompatTextView = appCompatTextView2;
                    }
                    appCompatTextView.setText(str);
                    return;
                }
            }
            int i10 = iIndexOf$default2 + iIndexOf$default;
            spannableString.setSpan(new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.aXYSYCVY(requireActivity(), Mp.RFQ3AA8.textNeutralStrong, "")), iIndexOf$default, String.valueOf(rTaR0().getFilteredListOfContact().size()).length() + i10 + 1, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default, i10 + String.valueOf(rTaR0().getFilteredListOfContact().size()).length() + 1, 33);
            AppCompatTextView appCompatTextView3 = this.tvContactReferralHeading;
            if (appCompatTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
                appCompatTextView3 = null;
            }
            appCompatTextView3.setText(spannableString);
        } catch (Exception unused2) {
        }
    }

    public final Spannable beUusN9Z() {
        String string = getString(Mp.HicDZW.referral_inactive_friend_refer_message1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Mp.HicDZW.referral_inactive_friend_refer_message2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        try {
            SpannableString spannableString = new SpannableString(string + " " + string2);
            spannableString.setSpan(new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.aXYSYCVY(requireActivity(), Mp.RFQ3AA8.textNeutralStrong, "")), StringsKt.lastIndexOf$default((CharSequence) string, " ", 0, false, 6, (Object) null), string.length(), 33);
            spannableString.setSpan(new StyleSpan(1), StringsKt.lastIndexOf$default((CharSequence) string, " ", 0, false, 6, (Object) null), string.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(-65536), StringsKt.lastIndexOf$default((CharSequence) spannableString, " ", 0, false, 6, (Object) null), spannableString.length(), 33);
            spannableString.setSpan(new StyleSpan(1), StringsKt.lastIndexOf$default((CharSequence) spannableString, " ", 0, false, 6, (Object) null), spannableString.length(), 33);
            return spannableString;
        } catch (Exception unused) {
            return new SpannableString(string + " " + string2);
        }
    }

    public final void cSdI7() {
        AppBarLayout appBarLayout = this.appBarLayout;
        AppCompatTextView appCompatTextView = null;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.setExpanded(true);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        aNX6Tlo(fragmentActivityRequireActivity);
        RecyclerView recyclerView = this.rvContact;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        AppCompatEditText appCompatEditText = this.etSearchBar;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText = null;
        }
        appCompatEditText.clearFocus();
        AppCompatTextView appCompatTextView2 = this.backToTop;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backToTop");
        } else {
            appCompatTextView = appCompatTextView2;
        }
        appCompatTextView.setVisibility(4);
    }

    public final boolean dmQvF(int color) {
        return xg1i86h.LNd998w.osx7Pl0E(color) < 0.5d;
    }

    public final void eHSR2Y6h(ArrayList messages, String eventType, String customMessage1, String customMessage2) {
        if (!isAdded() || isDetached()) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendCashbackHawkEyeEvent(messages, customMessage1, customMessage2, requireContext(), "cashback", eventType);
    }

    public final void eQ6LSz5a(int option) {
        ConstraintLayout constraintLayout = this.noContactsLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        ConstraintLayout constraintLayout2 = this.noContactsLayout;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout2 = null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) constraintLayout2.findViewById(Mp.W7Cnq5.goBackBtnTxt);
        ConstraintLayout constraintLayout3 = this.noContactsLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout3 = null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) constraintLayout3.findViewById(Mp.W7Cnq5.errorContactImage);
        ConstraintLayout constraintLayout4 = this.noContactsLayout;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout4 = null;
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) constraintLayout4.findViewById(Mp.W7Cnq5.errorContactTitle);
        ConstraintLayout constraintLayout5 = this.noContactsLayout;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout5 = null;
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) constraintLayout5.findViewById(Mp.W7Cnq5.errorContactMessage);
        ConstraintLayout constraintLayout6 = this.noContactsLayout;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout6 = null;
        }
        CardView cardView = (CardView) constraintLayout6.findViewById(Mp.W7Cnq5.goBackButtonBorder);
        if (option == 2) {
            if (appCompatImageView != null) {
                p587t7.MY3jR.eszJ2B0a.eLbhX59K("addnew.png", appCompatImageView, Integer.valueOf(Mp.XbU7b.ic_contact_permission));
            }
            appCompatTextView2.setText(getString(Mp.HicDZW.all_your_friends_are_already_on_paytm));
            appCompatTextView3.setText(getString(Mp.HicDZW.add_new_contacts_to_start_referring));
            cardView.setVisibility(4);
            appCompatTextView.setVisibility(4);
            return;
        }
        appCompatTextView.setText(getString(Mp.HicDZW.refresh_contacts));
        if (appCompatImageView != null) {
            p587t7.MY3jR.eszJ2B0a.eLbhX59K("emptycontacterror.png", appCompatImageView, Integer.valueOf(Mp.XbU7b.ic_contact_permission));
        }
        appCompatTextView2.setText(getString(Mp.HicDZW.oops_we_are_having_trouble_getting_contacts));
        appCompatTextView3.setText(getString(Mp.HicDZW.please_refresh_your_contact_list));
        cardView.setVisibility(0);
        appCompatTextView.setVisibility(0);
        if (getActivity() instanceof ContactReferralActivity) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        Intrinsics.checkNotNull(appCompatTextView);
        ViewGroup.LayoutParams layoutParams3 = appCompatTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) * 5;
    }

    public final void eQJA4mG() {
        rTaR0().getTAndCData().observe(getViewLifecycleOwner(), new U080F());
    }

    public final void eg2JS(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNullParameter(bottomSheetDialog, "<set-?>");
        this.tncBottomSheetDialog = bottomSheetDialog;
    }

    public final void emls58(net.one97.paytm.referral.model.IMpOqqn it2) {
        String terms;
        String terms_title;
        Intent intent = new Intent(requireContext().getApplicationContext(), (Class<?>) ContactReferralTAndCActivity.class);
        net.one97.paytm.referral.model.PGzD6265 data = it2.getData();
        String str = "";
        if (data == null || (terms = data.getTerms()) == null) {
            terms = "";
        }
        intent.putExtra(ScanNPayPaymentsConstants.BODY, terms);
        net.one97.paytm.referral.model.PGzD6265 data2 = it2.getData();
        if (data2 != null && (terms_title = data2.getTerms_title()) != null) {
            str = terms_title;
        }
        intent.putExtra(ViewHolderFactory.TYPE_TEXT_HEADER, str);
        intent.putExtra(Item.KEY_TAG, cAStK());
        intent.putExtra("utm_source", tfU2Um2C());
        intent.putExtra("campaign_id_contact_referral", String.valueOf(rTaR0().eGN7m5()));
        intent.putExtra("campaign_name_contact_referral", rTaR0().kwniG());
        startActivity(intent);
    }

    public final String f5ULtAb() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("source")) == null) ? "" : string;
    }

    public final void fHcjTPEy(String action, String category, ArrayList eventLabels, String screenName) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(eventLabels, "eventLabels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        mnnFu(requireActivity(), category, action, eventLabels, screenName, "referral");
    }

    public final void fXhhr6w() {
        CardView cardView = this.suggestionButtonShadow;
        ConstraintLayout constraintLayout = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestionButtonShadow");
            cardView = null;
        }
        cardView.setVisibility(8);
        LottieAnimationView lottieAnimationView = this.suggestionButton;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestionButton");
            lottieAnimationView = null;
        }
        lottieAnimationView.setVisibility(8);
        ConstraintLayout constraintLayout2 = this.itemSearch;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemSearch");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setVisibility(8);
        if (Intrinsics.areEqual("NO_INTERNET", rTaR0().getComJsonErrorString()) || Intrinsics.areEqual(SDKConstants.API_ERROR, rTaR0().getComJsonErrorString())) {
            eQ6LSz5a(1);
        } else {
            mnnFu(requireActivity(), "ReferralContact", "failure_event_no_contacts_to_refer", CollectionsKt.arrayListOf(rTaR0().kwniG(), rTaR0().getComJsonErrorString(), rTaR0().jcL6PiUV(), "No contacts to refer", "new_flow"), "/referral_landing_r2", "referral");
            eQ6LSz5a(2);
        }
    }

    public final void fmcFfo9() {
        AppCompatEditText appCompatEditText = this.etSearchBar;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText = null;
        }
        appCompatEditText.setOnTouchListener(new O5Z56VT6());
    }

    public final void fqMRXWn(String longUrl) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("longUrl:" + longUrl);
        arrayList.add(rTaR0().kwniG());
        eHSR2Y6h(arrayList, SDKConstants.EventType.LocalError, "referral", "appflyer api return long url-brandedLinkUrlGenerated");
    }

    public final void frcMSIWS() {
        rTaR0().getComsJsonErrorType().observe(getViewLifecycleOwner(), new JQAVH());
    }

    public final void gQPRgpV() {
        net.one97.paytm.referral.model.AXWzg4r aXWzg4rMVdmkF;
        String strVxViW;
        String backgroundImageUrl;
        ContactReferralViewModel contactReferralViewModelRTaR0 = rTaR0();
        if (contactReferralViewModelRTaR0 != null && (aXWzg4rMVdmkF = contactReferralViewModelRTaR0.mVdmkF()) != null) {
            net.one97.paytm.referral.model.LNd998w lNd998wKYt7w = rTaR0().kYt7w();
            if (lNd998wKYt7w != null && (backgroundImageUrl = lNd998wKYt7w.getBackgroundImageUrl()) != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext), backgroundImageUrl, null, 2, null);
                View view = this.rootView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, (ImageView) view.findViewById(Mp.W7Cnq5.ivBottomImage), null, 2, null);
            }
            if (!this.isWhatsAppInstalled) {
                View view2 = this.rootView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view2 = null;
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) view2.findViewById(Mp.W7Cnq5.whatsAppImage);
                appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), Mp.XbU7b.chat));
                appCompatImageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.white));
                View view3 = this.rootView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view3 = null;
                }
                ((AppCompatTextView) view3.findViewById(Mp.W7Cnq5.whatsappButtonText)).setText(getString(Mp.HicDZW.referral_refer_via_sms));
                xpUQKT("refer_friends_visible");
            }
            if (requireActivity() instanceof ContactReferralActivity) {
                requireActivity().getWindow().setStatusBarColor(Yc.XbU7b.eszJ2B0a.aXYSYCVY(requireActivity(), Mp.RFQ3AA8.backgroundPrimaryWeak, ""));
            }
            View view4 = this.rootView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view4 = null;
            }
            ((AppCompatTextView) view4.findViewById(Mp.W7Cnq5.tvCampaignDescription)).setText(Html.fromHtml(lNd998wKYt7w != null ? lNd998wKYt7w.getShortDescription() : null, 0));
            net.one97.paytm.referral.model.RkdvoZ referrals_info = aXWzg4rMVdmkF.getReferrals_info();
            if (referrals_info == null || (strVxViW = referrals_info.getRcg()) == null) {
                strVxViW = vxViW();
            }
            this.groupValue = strVxViW;
            AppCompatTextView appCompatTextView = this.referAndEarnHeader;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referAndEarnHeader");
                appCompatTextView = null;
            }
            appCompatTextView.setText(lNd998wKYt7w != null ? lNd998wKYt7w.getOfferTextOverride() : null);
        }
        mbWjAV();
        oOerG9Fl();
        lKnpM7O();
        uIJsixdt();
    }

    public final float gVPJ4(float dip) {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return TypedValue.applyDimension(1, dip, resources.getDisplayMetrics());
    }

    public final void gqSXcI(int margin) {
        ConstraintLayout constraintLayout = this.itemSearch;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemSearch");
            constraintLayout = null;
        }
        if (constraintLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ConstraintLayout constraintLayout3 = this.itemSearch;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemSearch");
                constraintLayout3 = null;
            }
            ViewGroup.LayoutParams layoutParams = constraintLayout3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, margin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            ConstraintLayout constraintLayout4 = this.itemSearch;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemSearch");
            } else {
                constraintLayout2 = constraintLayout4;
            }
            constraintLayout2.requestLayout();
        }
    }

    public final int h0P4LE() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final void hRM5qm3() {
        if (this.tncBottomSheetDialog == null) {
            this.shareYourReferralBottomSheet = new PGzD6265(this, new Function1() { // from class: net.one97.paytm.referral.fragment.Gyx10a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ContactReferralLandingFragment.gkH7cc5(this.njNibPNp, ((Integer) obj).intValue());
                }
            }, rTaR0());
        }
        PGzD6265 pGzD6265 = this.shareYourReferralBottomSheet;
        if (pGzD6265 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareYourReferralBottomSheet");
            pGzD6265 = null;
        }
        pGzD6265.show(requireActivity().getSupportFragmentManager(), "share_referral");
    }

    public final void hb3ZhO() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(rTaR0().jcL6PiUV());
        arrayList.add(cAStK());
        arrayList.add(rTaR0().getNoCampaignReason());
        eHSR2Y6h(arrayList, SDKConstants.EventType.LocalError, "referral", "campaign not found-noCampaignHandle");
    }

    public final void hjl7J() {
        zYX19F2d();
        if (rTaR0().getFavoriteListSize() != 0 && !rTaR0().getIsCustomContact()) {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", "favourite_contact_visible", CollectionsKt.arrayListOf(rTaR0().kwniG(), String.valueOf(rTaR0().eGN7m5()), tfU2Um2C(), cAStK(), "new_flow"), "/referral_landing_r2", "referral");
        }
        nXpFZpm();
    }

    public final void hmKWj3() {
        xpUQKT("dashboard_entrypoint_clicked");
    }

    public final BottomSheetDialog i73tA() {
        BottomSheetDialog bottomSheetDialog = this.tncBottomSheetDialog;
        if (bottomSheetDialog != null) {
            return bottomSheetDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tncBottomSheetDialog");
        return null;
    }

    public final void iONTfh(int option, int contactPosition) {
        String string;
        String string2;
        String string3;
        String string4;
        String str = "";
        if (option == 109) {
            o1ATe();
            net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            ContactReferralViewModel contactReferralViewModelRTaR0 = rTaR0();
            boolean zXpah1X = xpah1X();
            Context context = getContext();
            if (context != null && (string = context.getString(Mp.HicDZW.referral_share_prefix)) != null) {
                str = string;
            }
            String strL7N8t = contactReferralViewModelRTaR0.l7N8t(zXpah1X, str);
            Context applicationContext = requireContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            lx1jI.n84TFkA9(strL7N8t, applicationContext);
            xpUQKT("refer_via_sms_clicked");
            return;
        }
        if (option == 123) {
            uwfLmJn();
            return;
        }
        if (option != 302) {
            if (option != 303) {
                return;
            }
            xpUQKT("more_options_clicked");
            o1ATe();
            net.one97.paytm.referral.utility.Lx1jI lx1jI2 = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            ContactReferralViewModel contactReferralViewModelRTaR1 = rTaR0();
            boolean zXpah1X2 = xpah1X();
            Context context2 = getContext();
            if (context2 != null && (string4 = context2.getString(Mp.HicDZW.referral_share_prefix)) != null) {
                str = string4;
            }
            String strL7N8t2 = contactReferralViewModelRTaR1.l7N8t(zXpah1X2, str);
            Context applicationContext2 = requireContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            lx1jI2.uYRSwDm(strL7N8t2, applicationContext2);
            return;
        }
        o1ATe();
        HashMap map = new HashMap();
        map.put("campaign", rTaR0().kwniG());
        map.put("afVerifier", "referral");
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendReferralAppFlyerEvent(requireContext().getApplicationContext(), "referral_share", map);
        net.one97.paytm.referral.utility.Lx1jI lx1jI3 = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
        Context applicationContext3 = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        if (lx1jI3.osx7Pl0E("com.whatsapp", applicationContext3)) {
            ContactReferralViewModel contactReferralViewModelRTaR2 = rTaR0();
            boolean zXpah1X3 = xpah1X();
            Context context3 = getContext();
            if (context3 != null && (string3 = context3.getString(Mp.HicDZW.referral_share_prefix)) != null) {
                str = string3;
            }
            String strL7N8t3 = contactReferralViewModelRTaR2.l7N8t(zXpah1X3, str);
            Context applicationContext4 = requireContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
            lx1jI3.c1pvtY(strL7N8t3, applicationContext4, this.imageUriForSharing);
            xpUQKT("wa_clicked");
            return;
        }
        ContactReferralViewModel contactReferralViewModelRTaR3 = rTaR0();
        boolean zXpah1X4 = xpah1X();
        Context context4 = getContext();
        if (context4 != null && (string2 = context4.getString(Mp.HicDZW.referral_share_prefix)) != null) {
            str = string2;
        }
        String strL7N8t4 = contactReferralViewModelRTaR3.l7N8t(zXpah1X4, str);
        Context applicationContext5 = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
        lx1jI3.n84TFkA9(strL7N8t4, applicationContext5);
        xpUQKT("refer_via_sms_clicked");
    }

    public final boolean ilErYR() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("showHomeOnBack");
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void izL1tQ93(Intent newIntent) {
        Intrinsics.checkNotNullParameter(newIntent, "newIntent");
        if (newIntent.hasExtra("action")) {
            String stringExtra = newIntent.getStringExtra("action");
            if (stringExtra == null) {
                stringExtra = "";
            }
            switch (stringExtra.hashCode()) {
                case -1667693121:
                    if (stringExtra.equals("shareOptions")) {
                        hRM5qm3();
                        break;
                    }
                    break;
                case -1047860588:
                    if (stringExtra.equals("dashboard")) {
                        odvXYK9();
                        break;
                    }
                    break;
                case -903143970:
                    if (stringExtra.equals("showqr")) {
                        uwfLmJn();
                        break;
                    }
                    break;
                case -590846444:
                    if (stringExtra.equals("bottomsheet") && newIntent.hasExtra("weburl")) {
                        String stringExtra2 = newIntent.getStringExtra("weburl");
                        rqdlQdup(stringExtra2 != null ? stringExtra2 : "");
                    }
                    break;
                case 114009:
                    if (stringExtra.equals("sms")) {
                        iONTfh(109, 0);
                        break;
                    }
                    break;
                case 3357525:
                    if (stringExtra.equals("more")) {
                        iONTfh(HttpStatusCodes.STATUS_CODE_SEE_OTHER, 0);
                        break;
                    }
                    break;
                case 1934780818:
                    if (stringExtra.equals("whatsapp")) {
                        iONTfh(302, 0);
                        break;
                    }
                    break;
            }
        }
    }

    public final void k3ZBqHt3() {
        net.one97.paytm.referral.model.MY3jR mY3jR;
        String shortUrl;
        if (rTaR0().getCampaignPosition() != 0) {
            rTaR0().e6rmnLZn();
            bJbjytx9("");
            return;
        }
        HashMap mapAVvcBYIN = rTaR0().aVvcBYIN();
        if (mapAVvcBYIN == null || (mY3jR = (net.one97.paytm.referral.model.MY3jR) mapAVvcBYIN.get(rTaR0().kwniG())) == null) {
            return;
        }
        if (!CommonUtility.eszJ2B0a.wZvYQ() && (shortUrl = mY3jR.getShortUrl()) != null && !StringsKt.isBlank(shortUrl)) {
            String shortUrl2 = mY3jR.getShortUrl();
            Intrinsics.checkNotNullExpressionValue(shortUrl2, "getShortUrl(...)");
            if (StringsKt.contains$default((CharSequence) shortUrl2, (CharSequence) "https://p.paytm.me/xCTH/tyc933xt", false, 2, (Object) null)) {
                mY3jR.setShortUrl("");
            }
        }
        String shortUrl3 = mY3jR.getShortUrl();
        if (shortUrl3 == null || StringsKt.isBlank(shortUrl3)) {
            rTaR0().e6rmnLZn();
            bJbjytx9("");
            return;
        }
        String shortUrl4 = mY3jR.getShortUrl();
        Intrinsics.checkNotNullExpressionValue(shortUrl4, "getShortUrl(...)");
        uVuh9VFA(shortUrl4);
        String shortUrl5 = mY3jR.getShortUrl();
        Intrinsics.checkNotNullExpressionValue(shortUrl5, "getShortUrl(...)");
        bJbjytx9(shortUrl5);
    }

    public final void lJbmTkk() {
        RecyclerView recyclerView = this.rvContact;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new AAnYcst());
    }

    public final void lKnpM7O() {
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: net.one97.paytm.referral.fragment.W7Cnq5
            @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i10) {
                ContactReferralLandingFragment.gwhB7FAW(this.njNibPNp, appBarLayout2, i10);
            }
        });
    }

    public final void lgDOB(int option) {
        ConstraintLayout constraintLayout = null;
        if (requireActivity() instanceof ContactReferralActivity) {
            AppCompatImageView appCompatImageView = this.overlayErrorBack;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlayErrorBack");
                appCompatImageView = null;
            }
            appCompatImageView.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.errorOverlayContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout2 = null;
        }
        constraintLayout2.setVisibility(0);
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        final View viewFindViewById = view.findViewById(Mp.W7Cnq5.overlay);
        viewFindViewById.setVisibility(0);
        ConstraintLayout constraintLayout3 = this.errorOverlayContainer;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout3 = null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) constraintLayout3.findViewById(Mp.W7Cnq5.goBackBtnTxt);
        ConstraintLayout constraintLayout4 = this.errorOverlayContainer;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout4 = null;
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) constraintLayout4.findViewById(Mp.W7Cnq5.errorContactImage);
        ConstraintLayout constraintLayout5 = this.errorOverlayContainer;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout5 = null;
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) constraintLayout5.findViewById(Mp.W7Cnq5.errorContactTitle);
        ConstraintLayout constraintLayout6 = this.errorOverlayContainer;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout6 = null;
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) constraintLayout6.findViewById(Mp.W7Cnq5.errorContactMessage);
        ConstraintLayout constraintLayout7 = this.errorOverlayContainer;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout7 = null;
        }
        CardView cardView = (CardView) constraintLayout7.findViewById(Mp.W7Cnq5.goBackButtonBorder);
        ConstraintLayout constraintLayout8 = this.errorOverlayContainer;
        if (constraintLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
            constraintLayout8 = null;
        }
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        ConstraintLayout constraintLayout9 = this.errorOverlayContainer;
        if (constraintLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
        } else {
            constraintLayout = constraintLayout9;
        }
        constraintLayout8.setBackgroundColor(xbU7b.eLbhX59K(constraintLayout, Mp.RFQ3AA8.surface1));
        if (option == 3) {
            if (appCompatImageView2 != null) {
                p587t7.MY3jR.eszJ2B0a.eLbhX59K("nooffers.png", appCompatImageView2, Integer.valueOf(Mp.XbU7b.ic_contact_permission));
            }
            appCompatTextView2.setText(getString(Mp.HicDZW.error_no_referral_offer_title));
            appCompatTextView3.setText(getString(Mp.HicDZW.error_no_referral_offer_message));
            cardView.setVisibility(0);
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(getString(Mp.HicDZW.referral_go_back));
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.referral.fragment.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ContactReferralLandingFragment.eHqOrL0f(this.njNibPNp, view2);
                }
            });
            return;
        }
        if (option == 4) {
            appCompatImageView2.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), Mp.XbU7b.referral_landing_no_internet));
            appCompatTextView2.setText(getString(Mp.HicDZW.error_referral_landing_network_title));
            appCompatTextView3.setText(getString(Mp.HicDZW.error_referral_landing_network_message));
            cardView.setVisibility(0);
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(getString(Mp.HicDZW.referral_retry));
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.referral.fragment.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ContactReferralLandingFragment.pjQhqb(this.njNibPNp, viewFindViewById, view2);
                }
            });
            return;
        }
        if (option != 5) {
            return;
        }
        appCompatImageView2.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), Mp.XbU7b.referral_landing_no_internet));
        appCompatTextView2.setText(getString(Mp.HicDZW.error_referral_home_title));
        appCompatTextView3.setText(getString(Mp.HicDZW.error_referral_home_message));
        cardView.setVisibility(0);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setText(getString(Mp.HicDZW.referral_retry));
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.referral.fragment.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactReferralLandingFragment.dNJwzjp3(this.njNibPNp, viewFindViewById, view2);
            }
        });
    }

    public final void loOdI(int progressState, String comsError, int contactsSize) {
        boolean z10;
        if (progressState != 11) {
            if (progressState != 10 || (z10 = this.isPartialEventLogged)) {
                return;
            } else {
                this.isPartialEventLogged = !z10;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(progressState == 11 ? "CONTACT_FULLY_LOADED" : "CONTACT_PARTIALLY_LOADING");
        if (comsError != null && !StringsKt.isBlank(comsError)) {
            arrayList.add(comsError);
        }
        arrayList.add("ContactSize:" + contactsSize);
        eHSR2Y6h(arrayList, SDKConstants.EventType.LocalError, "referral", "coms callback-onContactBatchAvailable");
    }

    public final void m4NIP() {
        if (requireActivity() instanceof ContactReferralActivity) {
            requireActivity().finish();
        } else {
            requireActivity().onBackPressed();
        }
    }

    public final void m8HD8Uh() {
        rTaR0().getOtherCampaignLink().observe(getViewLifecycleOwner(), new SFMiYa());
    }

    public final void mCGnzV2j() {
        if (!CommonUtility.eszJ2B0a.wZvYQ() || xpah1X()) {
            t9z87atr();
            return;
        }
        View view = this.rootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ((TextView) view.findViewById(Mp.W7Cnq5.tvRLandingEntryPoint)).setVisibility(8);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view3;
        }
        view2.findViewById(Mp.W7Cnq5.vRCodeSeparator).setVisibility(8);
    }

    public final void mEK9Xv() {
        qD9SsQx();
        v0f69u99();
        wt5kWWR();
        eQJA4mG();
        m8HD8Uh();
        frcMSIWS();
        lJbmTkk();
        ydGOtm8();
        zrwc2M8();
        uzOFe9();
    }

    public final void mJ8rD82V(Bitmap bmp) {
        if (bmp == null) {
            this.imageUriForSharing = null;
            return;
        }
        androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.referralImageBgJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.H8UuVVi.eszJ2B0a(lifecycle), Q5YIo.aXYSYCVY(), null, new W7Cnq5(bmp, null), 2, null);
    }

    public final void mQ7QZuNA(boolean z10) {
        this.isKeyboardDismissedByScroll = z10;
    }

    public final void mbWjAV() {
        AppCompatTextView appCompatTextView = null;
        if (CommonUtility.eszJ2B0a.wZvYQ()) {
            View view = this.rootView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            ((AppCompatImageView) view.findViewById(Mp.W7Cnq5.contact_top_image)).setVisibility(8);
        }
        String string = getString(Mp.HicDZW.privacy_policy_contact);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Mp.HicDZW.referral_allow_paytm_payments_bank_to_access_your_contacts);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2 + " " + string);
        spannableString.setSpan(new JmXmcSi(), spannableString.length() - string.length(), spannableString.length(), 33);
        AppCompatTextView appCompatTextView2 = this.contactPDescription;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactPDescription");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setText(spannableString);
        AppCompatTextView appCompatTextView3 = this.contactPDescription;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactPDescription");
        } else {
            appCompatTextView = appCompatTextView3;
        }
        appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void mfomz4e() {
        lgDOB(3);
        LottieAnimationView lottieAnimationView = this.mainLoader;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLoader");
            lottieAnimationView = null;
        }
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        hb3ZhO();
        mnnFu(requireActivity(), "referral new screen", "no_offers_visible", CollectionsKt.arrayListOf("", "", tfU2Um2C(), cAStK(), "new_flow"), "/referral_landing_r2", "referral");
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.njNibPNp.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final void mr1fTNK(final String link, final int index, final String campaignName) {
        String string;
        final net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        final FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        final String strMtvoSHYx = rTaR0().mtvoSHYx();
        final String strYtuWpJ = rTaR0().ytuWpJ();
        String userId = hicDZWELbhX59K.getUserId(fragmentActivityRequireActivity);
        final String str = (userId == null || (string = StringsKt.trim((CharSequence) userId).toString()) == null || string.length() <= 0) ? null : string;
        hicDZWELbhX59K.getUserNameFromHomeUtil(new XbU7b(new Function1() { // from class: net.one97.paytm.referral.fragment.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactReferralLandingFragment.pkC1aPfm(link, campaignName, strMtvoSHYx, strYtuWpJ, str, this, hicDZWELbhX59K, fragmentActivityRequireActivity, index, (String) obj);
            }
        }));
    }

    public final void nXpFZpm() {
        View view;
        ChipGroup chipGroup;
        ChipGroup chipGroup2;
        View view2 = getView();
        if (view2 != null && (chipGroup2 = (ChipGroup) view2.findViewById(Mp.W7Cnq5.filterChipGroup)) != null && chipGroup2.getChildCount() == 0 && rTaR0().getFilterList().size() >= 2) {
            rTaR0().i8UtiT(p497q7.SFMiYa.YOUR_ORDERS_ALL_LIST, 0);
            rTaR0().jU0WYe("Favorite", rTaR0().getFilterList().size() - 1);
            o4gzeD();
        } else {
            if (rTaR0().getFilterList().size() >= 2 || (view = getView()) == null || (chipGroup = (ChipGroup) view.findViewById(Mp.W7Cnq5.filterChipGroup)) == null) {
                return;
            }
            chipGroup.setVisibility(8);
        }
    }

    public final void o1ATe() {
        if (StringsKt.contains$default((CharSequence) rTaR0().xh7Miikf(), (CharSequence) "https://p.paytm.me/xCTH/tyc933xt", false, 2, (Object) null)) {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", "referral_link_fallback_shared", CollectionsKt.arrayListOf(rTaR0().kwniG(), rTaR0().xh7Miikf()), "/referral_landing_r2", "referral");
        } else {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", "referral_valid_link_shared", CollectionsKt.arrayListOf(rTaR0().kwniG(), rTaR0().xh7Miikf()), "/referral_landing_r2", "referral");
        }
    }

    public final void o4gzeD() {
        uyFebS();
        View view = getView();
        final ChipGroup chipGroup = view != null ? (ChipGroup) view.findViewById(Mp.W7Cnq5.filterChipGroup) : null;
        boolean z10 = false;
        int i10 = 0;
        for (Object obj : rTaR0().getFilterList()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Chip chip = new Chip(requireActivity());
            chip.setId(View.generateViewId());
            chip.setText((String) obj);
            chip.setCheckable(true);
            chip.setCheckedIconVisible(z10);
            chip.setChipStrokeWidth(chip.getResources().getDimension(Mp.N1vNRFSd.chip_stroke_width));
            Resources resources = chip.getResources();
            int i12 = Mp.N1vNRFSd.dimen_12dp;
            int dimension = (int) resources.getDimension(i12);
            Resources resources2 = chip.getResources();
            int i13 = Mp.N1vNRFSd.dimen_8dp;
            chip.setPadding(dimension, (int) resources2.getDimension(i13), (int) chip.getResources().getDimension(i12), (int) chip.getResources().getDimension(i13));
            int[][] iArr = {new int[]{R.attr.state_checked}, new int[]{-16842912}};
            Context context = chip.getContext();
            int i14 = Mp.LNd998w.color_00B8F5;
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, i14);
            Context context2 = chip.getContext();
            int i15 = Mp.LNd998w.color_101010;
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iELbhX59K, fc6oya3h.RFQ3AA8.eLbhX59K(context2, i15)});
            ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{fc6oya3h.RFQ3AA8.eLbhX59K(chip.getContext(), Mp.LNd998w.color_E0F5FD), fc6oya3h.RFQ3AA8.eLbhX59K(chip.getContext(), Mp.LNd998w.color_FFFFFF)});
            ColorStateList colorStateList3 = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{fc6oya3h.RFQ3AA8.eLbhX59K(chip.getContext(), i14), fc6oya3h.RFQ3AA8.eLbhX59K(chip.getContext(), i15)});
            chip.setTextColor(colorStateList);
            chip.setChipBackgroundColor(colorStateList2);
            chip.setChipStrokeColor(colorStateList3);
            if (chipGroup != null) {
                chipGroup.addView(chip);
            }
            if (i10 == 0) {
                chip.setChecked(true);
            }
            i10 = i11;
            z10 = false;
        }
        if (chipGroup != null) {
            chipGroup.setOnCheckedStateChangeListener(new ChipGroup.LNd998w() { // from class: net.one97.paytm.referral.fragment.GU39Hcg
                @Override // com.google.android.material.chip.ChipGroup.LNd998w
                public final void eszJ2B0a(ChipGroup chipGroup2, List list) {
                    ContactReferralLandingFragment.rXpArQh(chipGroup, this, chipGroup2, list);
                }
            });
        }
    }

    public final void oOerG9Fl() {
        AppCompatEditText appCompatEditText = this.etSearchBar;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText = null;
        }
        appCompatEditText.addTextChangedListener(new AXWzg4r());
        fmcFfo9();
    }

    public final boolean oUtADv() {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(requireContext(), "android.permission.READ_CONTACTS") == 0;
    }

    public final void oc8Tbfa() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new LNd998w(null), 2, null);
    }

    public final void odQfI1() {
        String strOfGNXQ6U = ofGNXQ6U();
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(requireContext(), false);
        String str = strOfGNXQ6U + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(requireContext()) + strELbhX59K;
        CustomAction customActionBuild = new CustomAction.Builder().hostVerticalClickListener(this).build();
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.storeFrontContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        SFContainer lifecycleComponents = SFManager.INSTANCE.getInstance(this, new SFContainerModel(str, "Vertical SF Test", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null)).setLifecycleComponents(new SFLifeCycleDataModel(this, (RecyclerView) viewFindViewById, (SFRVHybridAdapter) null, (StoreFrontGAHandler) null, customActionBuild, (IGAEnableListener) null, 44, (DefaultConstructorMarker) null));
        lifecycleComponents.setForcedStorefrontUIType(p497q7.LNd998w.e13FQ6().booleanValue() ? SFConstants.UI_TYPE_DARK : "v2");
        SFContainer.DefaultImpls.getStoreFrontReponse$default(SFContainer.DefaultImpls.attachObserver$default(lifecycleComponents, this.sfDataObserver, false, 2, null), null, null, 3, null);
    }

    public final void odvXYK9() {
        String string;
        hmKWj3();
        Intent intent = new Intent(requireContext(), (Class<?>) ReferralDashboardLandingActivity.class);
        ContactReferralViewModel contactReferralViewModelRTaR0 = rTaR0();
        boolean zXpah1X = xpah1X();
        Context context = getContext();
        if (context == null || (string = context.getString(Mp.HicDZW.referral_share_prefix)) == null) {
            string = "";
        }
        intent.putExtra("share_message", contactReferralViewModelRTaR0.l7N8t(zXpah1X, string));
        intent.putExtra("referrals_bonus_array", new Gson().toJson(rTaR0().getDisplayBonusDataList()));
        intent.putExtra("referrals_info_data", rTaR0().ewis9());
        intent.putExtra("group", this.groupValue);
        intent.putExtra("campaign_name_key", rTaR0().kwniG());
        intent.putExtra("campaign_id_key", String.valueOf(rTaR0().eGN7m5()));
        intent.putExtra("utm_source", tfU2Um2C());
        intent.putExtra(Item.KEY_TAG, cAStK());
        intent.putExtra("dashboard_contact_list", new Gson().toJson(rTaR0().mam7B()));
        startActivity(intent);
        if (ilErYR()) {
            uQYm2Wum();
        }
    }

    public final String ofGNXQ6U() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("sfname")) == null) ? "" : string;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 3 && resultCode == -1) {
            if (p497q7.Lx1jI.ywA25jds(requireActivity())) {
                zDOLcbc();
            } else {
                uQYm2Wum();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    public final boolean onBackPressed() {
        Fragment fragmentIQPti = requireActivity().getSupportFragmentManager().iQPti("suggestion_fragment");
        if (fragmentIQPti == null) {
            if (qYChtxHu()) {
                return true;
            }
            xpUQKT("back_clicked");
            bglEEIR();
            uQYm2Wum();
            return false;
        }
        requireActivity().getSupportFragmentManager().rtsRj().rtsRj(fragmentIQPti).zPJpxWz();
        FrameLayout frameLayout = this.friendSuggestionContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendSuggestionContainer");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String string;
        String tnc;
        if (view == null || this.disableClickInteraction) {
            return;
        }
        int id2 = view.getId();
        AppCompatTextView appCompatTextView = this.tvRLandingEntryPoint;
        AppCompatTextView appCompatTextView2 = null;
        RecyclerView recyclerView = null;
        AppCompatTextView appCompatTextView3 = null;
        ConstraintLayout constraintLayout = null;
        AppCompatImageView appCompatImageView = null;
        LottieAnimationView lottieAnimationView = null;
        AppBarLayout appBarLayout = null;
        AppBarLayout appBarLayout2 = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingEntryPoint");
            appCompatTextView = null;
        }
        if (id2 == appCompatTextView.getId()) {
            odvXYK9();
            return;
        }
        AppCompatEditText appCompatEditText = this.etSearchBar;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
            appCompatEditText = null;
        }
        if (id2 == appCompatEditText.getId()) {
            RecyclerView recyclerView2 = this.rvContact;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.stopScroll();
            return;
        }
        View view2 = this.vRCodeClick;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vRCodeClick");
            view2 = null;
        }
        if (id2 == view2.getId()) {
            fHcjTPEy("code_edit_clicked", "referral new screen", b4SuACK(), "/referral_landing_r2");
            new LksRT6(this).show(requireActivity().getSupportFragmentManager(), "t_and_c");
            return;
        }
        AppCompatTextView appCompatTextView4 = this.topKnowMoreText;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topKnowMoreText");
            appCompatTextView4 = null;
        }
        if (id2 == appCompatTextView4.getId()) {
            net.one97.paytm.referral.model.LNd998w lNd998wKYt7w = rTaR0().kYt7w();
            if (lNd998wKYt7w == null || (tnc = lNd998wKYt7w.getTnc()) == null) {
                return;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            AppCompatTextView appCompatTextView5 = this.topKnowMoreText;
            if (appCompatTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topKnowMoreText");
            } else {
                appCompatTextView3 = appCompatTextView5;
            }
            companion.jdF33N(appCompatTextView3);
            xDJjduz(tnc);
            return;
        }
        AppCompatImageView appCompatImageView2 = this.ivBack;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            appCompatImageView2 = null;
        }
        if (id2 != appCompatImageView2.getId()) {
            AppCompatImageView appCompatImageView3 = this.overlayErrorBack;
            if (appCompatImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlayErrorBack");
                appCompatImageView3 = null;
            }
            if (id2 != appCompatImageView3.getId()) {
                ConstraintLayout constraintLayout2 = this.referWhatsAppButtonConstraintLayout;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referWhatsAppButtonConstraintLayout");
                    constraintLayout2 = null;
                }
                String str = "";
                if (id2 == constraintLayout2.getId()) {
                    CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                    ConstraintLayout constraintLayout3 = this.referWhatsAppButtonConstraintLayout;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("referWhatsAppButtonConstraintLayout");
                    } else {
                        constraintLayout = constraintLayout3;
                    }
                    companion2.jdF33N(constraintLayout);
                    this.clickEventMainContact.invoke(0, 105, "");
                    return;
                }
                AppCompatImageView appCompatImageView4 = this.moreButton;
                if (appCompatImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreButton");
                    appCompatImageView4 = null;
                }
                if (id2 == appCompatImageView4.getId()) {
                    CommonMethods.Companion companion3 = CommonMethods.eszJ2B0a;
                    AppCompatImageView appCompatImageView5 = this.moreButton;
                    if (appCompatImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("moreButton");
                    } else {
                        appCompatImageView = appCompatImageView5;
                    }
                    companion3.jdF33N(appCompatImageView);
                    this.clickEventMainContact.invoke(0, 106, "");
                    return;
                }
                AppCompatButton appCompatButton = this.bAllowAccess;
                if (appCompatButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bAllowAccess");
                    appCompatButton = null;
                }
                if (id2 == appCompatButton.getId()) {
                    if (CommonUtility.eszJ2B0a.wZvYQ()) {
                        if (net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().isComsConsentAvailable()) {
                            ot8ywK();
                            return;
                        } else {
                            ContactsProvider.INSTANCE.updateConsent(true, new VI3TfJlk(), CJRCommonNetworkCall.VerticalId.COMS);
                            return;
                        }
                    }
                    ot8ywK();
                    if (StringsKt.equals(f5ULtAb(), "multi", true)) {
                        net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.aXYSYCVY(true);
                        return;
                    }
                    return;
                }
                LottieAnimationView lottieAnimationView2 = this.suggestionButton;
                if (lottieAnimationView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("suggestionButton");
                    lottieAnimationView2 = null;
                }
                if (id2 == lottieAnimationView2.getId()) {
                    CommonMethods.Companion companion4 = CommonMethods.eszJ2B0a;
                    LottieAnimationView lottieAnimationView3 = this.suggestionButton;
                    if (lottieAnimationView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("suggestionButton");
                    } else {
                        lottieAnimationView = lottieAnimationView3;
                    }
                    companion4.jdF33N(lottieAnimationView);
                    if (!rTaR0().xaBTL6e()) {
                        rTaR0().e6rmnLZn();
                        return;
                    } else {
                        xpUQKT("suggestion_clicked");
                        yxMZMDE();
                        return;
                    }
                }
                ConstraintLayout constraintLayout4 = this.noContactsLayout;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
                    constraintLayout4 = null;
                }
                if (id2 != ((AppCompatTextView) constraintLayout4.findViewById(Mp.W7Cnq5.goBackBtnTxt)).getId()) {
                    ConstraintLayout constraintLayout5 = this.noContactsLayout;
                    if (constraintLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
                        constraintLayout5 = null;
                    }
                    if (id2 != ((CardView) constraintLayout5.findViewById(Mp.W7Cnq5.goBackButtonBorder)).getId()) {
                        AppCompatTextView appCompatTextView6 = this.tvRLandingCode;
                        if (appCompatTextView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
                            appCompatTextView6 = null;
                        }
                        if (id2 == appCompatTextView6.getId()) {
                            ArrayList arrayListB4SuACK = b4SuACK();
                            arrayListB4SuACK.add("");
                            arrayListB4SuACK.add("");
                            Unit unit = Unit.INSTANCE;
                            fHcjTPEy("code_field_share", "referral new screen", arrayListB4SuACK, "/referral_landing_r2");
                            net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
                            ContactReferralViewModel contactReferralViewModelRTaR0 = rTaR0();
                            boolean zXpah1X = xpah1X();
                            Context context = getContext();
                            if (context != null && (string = context.getString(Mp.HicDZW.referral_share_prefix)) != null) {
                                str = string;
                            }
                            String strL7N8t = contactReferralViewModelRTaR0.l7N8t(zXpah1X, str);
                            Context applicationContext = requireContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            lx1jI.uYRSwDm(strL7N8t, applicationContext);
                            return;
                        }
                        AppCompatImageView appCompatImageView6 = this.upArrow;
                        if (appCompatImageView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("upArrow");
                            appCompatImageView6 = null;
                        }
                        if (id2 == appCompatImageView6.getId()) {
                            AppBarLayout appBarLayout3 = this.appBarLayout;
                            if (appBarLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                            } else {
                                appBarLayout = appBarLayout3;
                            }
                            appBarLayout.setExpanded(false);
                            return;
                        }
                        AppCompatTextView appCompatTextView7 = this.tvContactReferralHeading;
                        if (appCompatTextView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
                            appCompatTextView7 = null;
                        }
                        if (id2 == appCompatTextView7.getId()) {
                            AppBarLayout appBarLayout4 = this.appBarLayout;
                            if (appBarLayout4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                            } else {
                                appBarLayout2 = appBarLayout4;
                            }
                            appBarLayout2.setExpanded(false);
                            return;
                        }
                        AppCompatTextView appCompatTextView8 = this.backToTop;
                        if (appCompatTextView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("backToTop");
                        } else {
                            appCompatTextView2 = appCompatTextView8;
                        }
                        if (id2 == appCompatTextView2.getId()) {
                            cSdI7();
                            return;
                        }
                        return;
                    }
                }
                b4iD7lts();
                return;
            }
        }
        onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.permissionLauncher = registerForActivityResult(new bvyou.HicDZW(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.referral.fragment.VI3TfJlk
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                ContactReferralLandingFragment.lZ5kd(this.eszJ2B0a, ((Boolean) obj).booleanValue());
            }
        });
        if (CommonUtility.eszJ2B0a.pXVfQS()) {
            CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C6.AAnYcst pref = companion.getPref(contextRequireContext);
            pref.eTQUrp("page_visit_count", pref.rJCQt16("page_visit_count", 0, false) + 1, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = this.preInflateView;
        if (viewInflate == null) {
            viewInflate = inflater.inflate(Mp.GU39Hcg.fragment_contact_referal, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        }
        this.rootView = viewInflate;
        if (viewInflate != null) {
            return viewInflate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        IDClkQ0 iDClkQ0 = this.referralImageBgJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.referralImageBgJob = null;
        super.onDestroyView();
    }

    @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
    public boolean onItemClick(Item item, int position) {
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(item, "item");
        DeepLinkData deepLinkDataFromUrl = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getDeepLinkDataFromUrl(requireContext(), item.getUrl(), null);
        if (deepLinkDataFromUrl != null && Intrinsics.areEqual("referral-share", deepLinkDataFromUrl.getUrlType())) {
            Uri mDeepLinkUri = deepLinkDataFromUrl.getMDeepLinkUri();
            String str = "";
            if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("weburl")) == null) {
                queryParameter = "";
            }
            if (mDeepLinkUri != null && (queryParameter2 = mDeepLinkUri.getQueryParameter("action")) != null) {
                str = queryParameter2;
            }
            if (str.length() > 0) {
                Intent intent = new Intent();
                intent.putExtra("action", str);
                intent.putExtra("weburl", queryParameter);
                izL1tQ93(intent);
                return true;
            }
        }
        return false;
    }

    @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
    public boolean onLocalVerticalViewAllClick(net.one97.storefront.modal.sfcommon.View view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }

    @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
    public boolean onToggleClick(Item item, int i10, boolean z10) {
        return VerticalVHClickListener.DefaultImpls.onToggleClick(this, item, i10, z10);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
        veWbWp();
    }

    public final void ot8ywK() {
        xpUQKT("allow_contacts_access_clicked");
        if (oUtADv()) {
            b4iD7lts();
            return;
        }
        by9d0b1.AAnYcst aAnYcst = this.permissionLauncher;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY("android.permission.READ_CONTACTS");
        }
    }

    public final boolean pI1P8L2() {
        AppBarLayout appBarLayout = this.appBarLayout;
        AppBarLayout appBarLayout2 = null;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        int height = appBarLayout.getHeight();
        AppBarLayout appBarLayout3 = this.appBarLayout;
        if (appBarLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
        } else {
            appBarLayout2 = appBarLayout3;
        }
        return height - appBarLayout2.getBottom() == 0;
    }

    public final void pZi0n() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.tv_no_result_found);
        ArrayList arrayListLfkSI = rTaR0().getFilteredListOfContact();
        if (arrayListLfkSI == null || arrayListLfkSI.isEmpty()) {
            appCompatTextView.setVisibility(0);
        } else {
            appCompatTextView.setVisibility(8);
        }
    }

    public final void qD9SsQx() {
        rTaR0().getCampaignStatus().observe(getViewLifecycleOwner(), new HicDZW());
    }

    public final boolean qYChtxHu() {
        if (pI1P8L2()) {
            return false;
        }
        cSdI7();
        return true;
    }

    public final void qi41xwp(String title, String message) {
        p497q7.AXWzg4r.rtsRj(requireContext(), title, message, new q7.AXWzg4r.U080F() { // from class: net.one97.paytm.referral.fragment.LNd998w
            @Override // q7.AXWzg4r.U080F
            public final void onDialogDismissed() {
                ContactReferralLandingFragment.hYBrF(this.eszJ2B0a);
            }
        });
    }

    public final void qxaeMne0() {
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        if (n1vNRFSd.pv6OM()) {
            CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C6.AAnYcst pref = companion.getPref(contextRequireContext);
            int iRJCQt16 = pref.rJCQt16("inactive_friends_snackbar_count", 0, false);
            if (iRJCQt16 >= n1vNRFSd.yeAakhkZ() || !this.shouldShowSnackBar) {
                return;
            }
            this.shouldShowSnackBar = false;
            pref.eTQUrp("inactive_friends_snackbar_count", iRJCQt16 + 1, false);
            aRmHkhV();
        }
    }

    public final void rDW7xvU() {
        AppCompatImageView appCompatImageView = this.overlayErrorBack;
        ConstraintLayout constraintLayout = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayErrorBack");
            appCompatImageView = null;
        }
        appCompatImageView.setVisibility(8);
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.findViewById(Mp.W7Cnq5.overlay).setVisibility(8);
        ConstraintLayout constraintLayout2 = this.errorOverlayContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorOverlayContainer");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setVisibility(8);
    }

    public final ContactReferralViewModel rTaR0() {
        ContactReferralViewModel contactReferralViewModel = this.contactReferralViewModel;
        if (contactReferralViewModel != null) {
            return contactReferralViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
        return null;
    }

    public final void rqdlQdup(String url) {
        WebSettings settings;
        ViewGroup.LayoutParams layoutParams;
        if (net.one97.paytm.referral.utility.Bv3FS.aXYSYCVY(url, Tp.N1vNRFSd.eszJ2B0a.oyaOvpOs())) {
            int i10 = Resources.getSystem().getDisplayMetrics().heightPixels;
            if (this.tncBottomSheetDialog == null) {
                eg2JS(new BottomSheetDialog(requireActivity(), Mp.JQAVH.referral_bottom_sheet_theme));
            }
            i73tA().setContentView(Mp.GU39Hcg.cashback_bottom_sheet_tnc);
            i73tA().setCancelable(false);
            i73tA().setCanceledOnTouchOutside(true);
            i73tA().show();
            ConstraintLayout constraintLayout = (ConstraintLayout) i73tA().findViewById(Mp.W7Cnq5.dmbsRootView);
            if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
                layoutParams.height = (int) (((double) i10) * 0.6d);
            }
            WebView webView = (WebView) i73tA().findViewById(Mp.W7Cnq5.tnc_webview);
            if (webView != null && (settings = webView.getSettings()) != null) {
                settings.setJavaScriptEnabled(true);
                settings.setAllowFileAccess(false);
                settings.setAllowContentAccess(false);
                int i11 = Build.VERSION.SDK_INT;
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
                if (i11 >= 26) {
                    settings.setSafeBrowsingEnabled(true);
                }
            }
            if (webView != null) {
                webView.addJavascriptInterface(new net.one97.paytm.referral.utility.JQAVH(i73tA()), "PaytmJavaScriptInterface");
            }
            if (webView != null) {
                webView.loadUrl(url);
            }
        }
    }

    public final void s6YWl() {
        if (dmQvF(this.backGroundColorForStoreFront)) {
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.color_FFFFFF);
            AppCompatImageView appCompatImageView = this.ivBack;
            AppCompatTextView appCompatTextView = null;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                appCompatImageView = null;
            }
            appCompatImageView.setColorFilter(iELbhX59K);
            AppCompatTextView appCompatTextView2 = this.referAndEarnHeader;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referAndEarnHeader");
                appCompatTextView2 = null;
            }
            appCompatTextView2.setTextColor(iELbhX59K);
            AppCompatTextView appCompatTextView3 = this.topKnowMoreText;
            if (appCompatTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topKnowMoreText");
            } else {
                appCompatTextView = appCompatTextView3;
            }
            appCompatTextView.setTextColor(iELbhX59K);
        }
    }

    public final void s8FtmDOZ(View view) {
        this.preInflateView = view;
    }

    public final void t9z87atr() {
        View view = null;
        if (!Tp.N1vNRFSd.eszJ2B0a.hOK23P5()) {
            View view2 = this.rootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            TextView textView = (TextView) view2.findViewById(Mp.W7Cnq5.tvRLandingEntryPoint);
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view3 = this.rootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view3;
            }
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.vRCodeSeparator);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout = this.itemBonusDetailEarning;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBonusDetailEarning");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        AppCompatTextView appCompatTextView = this.tvRLandingCode;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(8);
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        TextView textView2 = (TextView) view4.findViewById(Mp.W7Cnq5.tvRLandingEntryPoint);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        View viewFindViewById2 = view5.findViewById(Mp.W7Cnq5.vRCodeSeparator);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        AppCompatTextView appCompatTextView2 = this.tvContactReferralHeading;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
        } else {
            view = appCompatTextView2;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart((int) gVPJ4(16.0f));
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) gVPJ4(16.0f);
        layoutParams2.setMarginEnd((int) gVPJ4(24.0f));
    }

    public final String tfU2Um2C() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("utm_source")) == null) ? "" : string;
    }

    public final void uGqEAGg(ContactReferralViewModel contactReferralViewModel) {
        Intrinsics.checkNotNullParameter(contactReferralViewModel, "<set-?>");
        this.contactReferralViewModel = contactReferralViewModel;
    }

    public final void uIJsixdt() {
        RecyclerView recyclerView = this.rvContact;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new GU39Hcg());
    }

    public final void uVuh9VFA(String url) {
        rTaR0().p7HVIC(url);
        if (Intrinsics.areEqual(vxfwH(), "dashboard")) {
            odvXYK9();
        }
    }

    public final void uwVTjyq() {
        gQPRgpV();
        String strOfGNXQ6U = ofGNXQ6U();
        if (strOfGNXQ6U != null && !StringsKt.isBlank(strOfGNXQ6U)) {
            odQfI1();
            return;
        }
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.findViewById(Mp.W7Cnq5.blankMarginForStorefront).setVisibility(8);
        v7YrX3();
    }

    public final void uwfLmJn() {
        ArrayList arrayListB4SuACK = b4SuACK();
        arrayListB4SuACK.add("");
        arrayListB4SuACK.add("unsaved_contact");
        Unit unit = Unit.INSTANCE;
        fHcjTPEy("qr_code_clicked", "referral new screen", arrayListB4SuACK, "/referral_landing_r2");
        net.one97.paytm.referral.fragment.AXWzg4r aXWzg4r = new net.one97.paytm.referral.fragment.AXWzg4r(rTaR0());
        Bundle bundle = new Bundle();
        bundle.putString("utm_source", tfU2Um2C());
        bundle.putString(Item.KEY_TAG, cAStK());
        bundle.putBoolean("isMC", xpah1X());
        aXWzg4r.setArguments(bundle);
        aXWzg4r.show(requireActivity().getSupportFragmentManager(), "QrCodeFlow");
    }

    public final void uyFebS() {
        ArrayList<Pair> arrayList = new ArrayList();
        ArrayList arrayListZqwV0 = rTaR0().zqwV0();
        if (arrayListZqwV0 != null) {
            int i10 = 0;
            for (Object obj : arrayListZqwV0) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                net.one97.paytm.referral.model.N1vNRFSd n1vNRFSd = (net.one97.paytm.referral.model.N1vNRFSd) obj;
                if (!rTaR0().getFilterList().contains(n1vNRFSd.getFilterLabel())) {
                    arrayList.add(new Pair(String.valueOf(i10), n1vNRFSd.getTag()));
                }
                i10 = i11;
            }
        }
        if (!rTaR0().getFilterList().contains("Favorite")) {
            arrayList.add(new Pair("-1", "Favorite"));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rTaR0().kwniG());
        arrayList2.add(String.valueOf(rTaR0().eGN7m5()));
        arrayList2.add(tfU2Um2C());
        for (Pair pair : arrayList) {
            arrayList2.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
            fHcjTPEy("label_skipped", "referral new screen", arrayList2, "/referral_landing_r2");
        }
    }

    public final void uzOFe9() {
        rTaR0().getComsKeywords().observe(getViewLifecycleOwner(), new NUIvmoc(new Function1() { // from class: net.one97.paytm.referral.fragment.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactReferralLandingFragment.yxYvjLW(this.njNibPNp, (net.one97.paytm.referral.model.XbU7b) obj);
            }
        }));
    }

    public final void v0f69u99() {
        rTaR0().getContactRefreshed().observe(getViewLifecycleOwner(), new Bv3FS());
    }

    public final void v7YrX3() {
        rDW7xvU();
        View view = this.rootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.findViewById(Mp.W7Cnq5.overlay).setVisibility(8);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view3;
        }
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view2.findViewById(Mp.W7Cnq5.mainLoader));
    }

    public final void veWbWp() {
        TextView textView = this.tvBonusDetailEarning;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBonusDetailEarning");
            textView = null;
        }
        textView.setOnTouchListener(this.onTouchListener);
        AppCompatTextView appCompatTextView = this.tvContactReferralHeading;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContactReferralHeading");
            appCompatTextView = null;
        }
        appCompatTextView.setOnTouchListener(this.onTouchListener);
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        ((ConstraintLayout) view2.findViewById(Mp.W7Cnq5.itemHeading)).setOnTouchListener(this.onTouchListener);
        ConstraintLayout constraintLayout = this.itemSearch;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemSearch");
            constraintLayout = null;
        }
        constraintLayout.setOnTouchListener(this.onTouchListener);
        View view3 = this.searchTopCornerBackground;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTopCornerBackground");
        } else {
            view = view3;
        }
        view.setOnTouchListener(this.onTouchListener);
    }

    public final void vpxfL5() {
        LottieAnimationView lottieAnimationView = this.mainLoader;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLoader");
            lottieAnimationView = null;
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
    }

    public final String vxViW() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("group")) == null) ? "" : string;
    }

    public final String vxfwH() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("flow")) == null) ? "" : string;
    }

    public final void waq9tYt(net.one97.paytm.referral.model.JQAVH otherCampaignLink) {
        net.one97.paytm.referral.model.HicDZW data;
        String link;
        if (otherCampaignLink == null || (data = otherCampaignLink.getData()) == null || (link = data.getLink()) == null) {
            return;
        }
        mr1fTNK(link, 304, rTaR0().kwniG());
    }

    public final void wt5kWWR() {
        rTaR0().getNetworkCustomErrorCode().observe(getViewLifecycleOwner(), new VVpVRy());
    }

    public final void xDJjduz(String url) {
        xpUQKT(Ac.RFQ3AA8.GTM_EVENT_ACTION_IOCL_KNOW_MORE_CLICKED);
        rTaR0().mVyDwN(url);
    }

    public final void xpUQKT(String action) {
        Context applicationContext = requireContext().getApplicationContext();
        if (action == null) {
            action = "";
        }
        mnnFu(applicationContext, "referral new screen", action, CollectionsKt.arrayListOf(rTaR0().kwniG(), String.valueOf(rTaR0().eGN7m5()), tfU2Um2C(), cAStK(), "new_flow"), "/referral_landing_r2", "referral");
    }

    public final boolean xpah1X() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isMC");
        }
        return false;
    }

    public final void yCg4C59z(String url) {
        net.one97.paytm.referral.model.JQAVH jqavh;
        net.one97.paytm.referral.model.HicDZW data;
        String link;
        String str = url;
        String brandDomainName = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBrandDomainName();
        String str2 = "";
        if (brandDomainName == null) {
            brandDomainName = "";
        }
        if (!StringsKt.startsWith$default(str, brandDomainName, false, 2, (Object) null) || str == null || StringsKt.isBlank(str)) {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", "referral_link_request_failed", CollectionsKt.arrayListOf(rTaR0().kwniG(), str), "/referral_landing_r2", "referral");
            fqMRXWn(url);
            if (!CommonUtility.eszJ2B0a.wZvYQ()) {
                AfGFIA afGFIAKD6QDVn = rTaR0().getOtherCampaignLink();
                if (afGFIAKD6QDVn != null && (jqavh = (net.one97.paytm.referral.model.JQAVH) afGFIAKD6QDVn.getValue()) != null && (data = jqavh.getData()) != null && (link = data.getLink()) != null) {
                    str2 = link;
                }
                str = "https://p.paytm.me/xCTH/tyc933xt?referral_unique_link=" + str2 + "&c=" + rTaR0().kwniG();
            }
        } else {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", "referral_link_request_success", CollectionsKt.arrayListOf(rTaR0().kwniG(), str), "/referral_landing_r2", "referral");
        }
        rTaR0().cD2sVQK(str);
        uVuh9VFA(str);
    }

    public final void ydGOtm8() {
        rTaR0().getEventObservable().observe(getViewLifecycleOwner(), new NUIvmoc(new Function1() { // from class: net.one97.paytm.referral.fragment.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactReferralLandingFragment.te3k8(this.njNibPNp, (Integer) obj);
            }
        }));
    }

    public final void ydWkWRd() throws UnsupportedEncodingException {
        SFVerticalCacheData sFVerticalCacheData;
        aDOYv();
        AppCompatTextView appCompatTextView = null;
        if (rTaR0().rJf1uA1G().length() > 0) {
            String strRJf1uA1G = rTaR0().rJf1uA1G();
            if (!CommonUtility.eszJ2B0a.baBvqf(strRJf1uA1G)) {
                strRJf1uA1G = URLEncoder.encode(strRJf1uA1G, "UTF-8");
            }
            Intrinsics.checkNotNull(strRJf1uA1G);
            sFVerticalCacheData = new SFVerticalCacheData("referralcode", new SFCacheDataType.StringTypeSF(strRJf1uA1G), true);
        } else {
            sFVerticalCacheData = null;
        }
        if (rTaR0().rJf1uA1G().length() == 0) {
            String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(requireContext());
            if (strJQ1un5PA == null) {
                strJQ1un5PA = "";
            }
            sFVerticalCacheData = new SFVerticalCacheData("referralcode", new SFCacheDataType.StringTypeSF(strJQ1un5PA), true);
            ContactReferralViewModel contactReferralViewModelRTaR0 = rTaR0();
            String strJQ1un5PA2 = p497q7.Lx1jI.jQ1un5PA(requireContext());
            contactReferralViewModelRTaR0.x2wCHV(strJQ1un5PA2 != null ? strJQ1un5PA2 : "");
        }
        if (sFVerticalCacheData != null) {
            SFCacheUtils.INSTANCE.updateVerticalData(sFVerticalCacheData, false);
        }
        k3ZBqHt3();
        uwVTjyq();
        if (oUtADv()) {
            if (!CommonUtility.eszJ2B0a.wZvYQ() || net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().isComsConsentAvailable()) {
                oc8Tbfa();
            } else {
                ContactsProvider.INSTANCE.updateConsent(true, new RFQ3AA8(), CJRCommonNetworkCall.VerticalId.COMS);
            }
        }
        if (rTaR0().gSaZIdj()) {
            View view = this.vRCodeClick;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vRCodeClick");
                view = null;
            }
            view.setOnClickListener(this);
        } else {
            View view2 = this.vRCodeClick;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vRCodeClick");
                view2 = null;
            }
            view2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.white));
        }
        AppCompatTextView appCompatTextView2 = this.tvRLandingCode;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setText(Html.fromHtml(getString(Mp.HicDZW.share_your_referral_code) + " <b>" + rTaR0().rJf1uA1G() + "</b>", 63));
        xpUQKT("campaign_visible");
        if (!oUtADv()) {
            xpUQKT("no_contacts_access_visible");
        }
        AppCompatTextView appCompatTextView3 = this.tvRLandingEntryPoint;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingEntryPoint");
            appCompatTextView3 = null;
        }
        if (appCompatTextView3.getVisibility() == 0) {
            xpUQKT("dashboard_entrypoint_visible");
        }
        AppCompatTextView appCompatTextView4 = this.tvRLandingCode;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRLandingCode");
        } else {
            appCompatTextView = appCompatTextView4;
        }
        appCompatTextView.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.referral.fragment.N1vNRFSd
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view3) {
                return ContactReferralLandingFragment.ag50RLn1(this.njNibPNp, view3);
            }
        });
    }

    public final void yhHcx(int contactPosition, boolean isWholeRowClicked, boolean isWhatsAppAction, boolean isCustomContact) {
        String str;
        String string;
        String string2;
        if (contactPosition >= rTaR0().getFilteredListOfContact().size()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("campaign", rTaR0().kwniG());
        map.put("afVerifier", "referral");
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendReferralAppFlyerEvent(requireContext().getApplicationContext(), "referral_share", map);
        if (isWhatsAppAction) {
            str = isWholeRowClicked ? "contact_row_clicked_wa" : "invite_clicked_wa";
        } else {
            str = isWholeRowClicked ? "contact_row_clicked_sms" : "invite_clicked_sms";
        }
        String str2 = str;
        Object obj = rTaR0().getFilteredListOfContact().get(contactPosition);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) obj;
        String str3 = "";
        if (rTaR0().getIsCustomContact()) {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", str2, CollectionsKt.arrayListOf(rTaR0().kwniG(), String.valueOf(rTaR0().eGN7m5()), tfU2Um2C(), cAStK(), "", "unsaved_contact", String.valueOf(contactPosition)), "/referral_landing_r2", "referral");
        } else {
            mnnFu(requireContext().getApplicationContext(), "referral new screen", str2, CollectionsKt.arrayListOf(rTaR0().kwniG(), String.valueOf(rTaR0().eGN7m5()), tfU2Um2C(), cAStK(), w7Cnq5.yxejkub() == 1 ? "favourite" : "", "new_flow", String.valueOf(contactPosition)), "/referral_landing_r2", "referral");
        }
        ContactReferralViewModel contactReferralViewModelRTaR0 = rTaR0();
        String strJAM6dcNA = w7Cnq5.jAM6dcNA();
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getNumber(...)");
        String strF65E22u = contactReferralViewModelRTaR0.f65E22u(strJAM6dcNA);
        o1ATe();
        if (!isWhatsAppAction) {
            net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            ContactReferralViewModel contactReferralViewModelRTaR1 = rTaR0();
            boolean zXpah1X = xpah1X();
            Context context = getContext();
            if (context != null && (string = context.getString(Mp.HicDZW.referral_share_prefix)) != null) {
                str3 = string;
            }
            String strL7N8t = contactReferralViewModelRTaR1.l7N8t(zXpah1X, str3);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            lx1jI.bsO5Vo(strL7N8t, null, strF65E22u, contextRequireContext);
            return;
        }
        net.one97.paytm.referral.utility.Lx1jI lx1jI2 = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
        ContactReferralViewModel contactReferralViewModelRTaR2 = rTaR0();
        boolean zXpah1X2 = xpah1X();
        Context context2 = getContext();
        if (context2 != null && (string2 = context2.getString(Mp.HicDZW.referral_share_prefix)) != null) {
            str3 = string2;
        }
        String strL7N8t2 = contactReferralViewModelRTaR2.l7N8t(zXpah1X2, str3);
        Uri uri = this.imageUriForSharing;
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        lx1jI2.oZ7qYn(strL7N8t2, uri, strF65E22u, applicationContext, isCustomContact);
    }

    public final void yxMZMDE() {
        FrameLayout frameLayout = this.friendSuggestionContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendSuggestionContainer");
            frameLayout = null;
        }
        frameLayout.setVisibility(0);
        requireActivity().getSupportFragmentManager().rtsRj().n84TFkA9(Mp.W7Cnq5.friendSuggestionContainer, new p632um.Lx1jI(this), "suggestion_fragment").zPJpxWz();
    }

    public final void zDOLcbc() {
        if (p497q7.Lx1jI.eGN7m5(requireContext())) {
            rTaR0().rGuJugJ(cAStK(), vxViW(), false, xpah1X(), net.one97.paytm.referral.utility.GU39Hcg.eszJ2B0a(requireContext(), Tp.N1vNRFSd.eszJ2B0a.zgyCN88q()));
        } else {
            lgDOB(4);
        }
    }

    public final void zMO5wV(ArrayList listOfAllContacts) {
        if (listOfAllContacts.isEmpty()) {
            return;
        }
        List listTake = listOfAllContacts.size() >= 5 ? CollectionsKt.take(listOfAllContacts, 5) : listOfAllContacts;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listTake.iterator();
        while (it2.hasNext()) {
            arrayList.add(((net.one97.paytm.referral.model.W7Cnq5) it2.next()).rJCQt16());
        }
        ArrayList arrayListB4SuACK = b4SuACK();
        arrayListB4SuACK.add(String.valueOf(listOfAllContacts.size()));
        arrayListB4SuACK.add(CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
        fHcjTPEy("contactbook_information", "referral new screen", arrayListB4SuACK, "/referral_landing_r2");
    }

    /* JADX INFO: renamed from: zYSqZs0r, reason: from getter */
    public final boolean getIsKeyboardDismissedByScroll() {
        return this.isKeyboardDismissedByScroll;
    }

    public final void zYX19F2d() {
        ConstraintLayout constraintLayout = this.noContactsLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noContactsLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
    }

    public final void zrwc2M8() {
        rTaR0().getReferralCodeMutableLiveData().observe(getViewLifecycleOwner(), new NUIvmoc(new Function1() { // from class: net.one97.paytm.referral.fragment.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactReferralLandingFragment.gN3IwJ(this.njNibPNp, (String) obj);
            }
        }));
    }

    public final void aRmHkhV() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        final Snackbar snackbarE13FQ6 = Snackbar.e13FQ6(view.findViewById(Mp.W7Cnq5.mainLayout), "", ModuleDescriptor.MODULE_VERSION);
        Intrinsics.checkNotNullExpressionValue(snackbarE13FQ6, "make(...)");
        View viewInflate = getLayoutInflater().inflate(Mp.GU39Hcg.referral_invite_inactive_friends_suggestion, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        snackbarE13FQ6.egsKh().setBackgroundColor(0);
        View viewEgsKh = snackbarE13FQ6.egsKh();
        Intrinsics.checkNotNull(viewEgsKh, RMYshdd.iqoQSaDsktoK);
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) viewEgsKh;
        snackbarLayout.setPadding(20, 0, 20, 50);
        ((AppCompatTextView) viewInflate.findViewById(Mp.W7Cnq5.inviteInactiveFriends)).setText(beUusN9Z());
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate.findViewById(Mp.W7Cnq5.snackBarLayout);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        constraintLayout.setBackground(companion.htsFy(contextRequireContext, -1, Yc.XbU7b.eszJ2B0a.eLbhX59K(viewInflate, Mp.RFQ3AA8.backgroundPrimaryWeak), 15.0f, 15.0f, 15.0f, 15.0f, 3, Mp.LNd998w.color_802F81ED));
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(Mp.W7Cnq5.gotItCta);
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.referral.fragment.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactReferralLandingFragment.oLd0jsRV(snackbarE13FQ6, view2);
            }
        });
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        appCompatTextView.setBackground(CommonMethods.Companion.dhljW(companion, contextRequireContext2, Mp.LNd998w.color_2F81ED, 0, 30.0f, 30.0f, 30.0f, 30.0f, -1, -1, 4, null));
        snackbarLayout.addView(viewInflate, 0);
        snackbarE13FQ6.kOOHmYh();
    }

    public final void bglEEIR() {
        if (StringsKt.equals(f5ULtAb(), "multi", true)) {
            mnnFu(requireActivity(), lqJkkIVotwJU.imijiAMy, "back_clicked_from_category_page", new ArrayList(), "/referral_landing_r3", "referral");
        }
    }

    public final String cAStK() {
        String string;
        Bundle arguments = getArguments();
        String str = HKdYpEQOaC.aUAAXgqJj;
        if (arguments == null || (string = arguments.getString(Item.KEY_TAG)) == null) {
            return str;
        }
        return string;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements TextWatcher {
        public AXWzg4r() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int i10 = (editable == null || editable.length() <= 0) ? 0 : Mp.XbU7b.ic_dismiss;
            AppCompatEditText appCompatEditText = ContactReferralLandingFragment.this.etSearchBar;
            RecyclerView recyclerView = null;
            if (appCompatEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearchBar");
                appCompatEditText = null;
            }
            appCompatEditText.setCompoundDrawablesWithIntrinsicBounds(Mp.XbU7b.referral_search, 0, i10, 0);
            RecyclerView recyclerView2 = ContactReferralLandingFragment.this.rvContact;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContact");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.stopScroll();
            ContactReferralLandingFragment.this.rTaR0().ovlLw(String.valueOf(editable), true);
            ContactReferralLandingFragment.this.xpUQKT("search_event");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
