package net.one97.storefront.view.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Layout;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.R;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.client.internal.ISFVerticalCacheDataManager;
import net.one97.storefront.client.internal.InterstitialFluxAction;
import net.one97.storefront.client.internal.InterstitialFluxManager;
import net.one97.storefront.client.internal.SFVerticalDataFormatter;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.FragmentInterstitialBottomSheetBinding;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFDateUtils;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SFWidgetUtils;
import net.one97.storefront.view.customviews.TimerView;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionConfig;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionContract;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDecision;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDecisionKt;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt;
import net.one97.storefront.view.customviews.bonusextension.DayFlipController;
import net.one97.storefront.view.viewholder.SFComposeFlexKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0002nmB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJG\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J?\u0010/\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J7\u00101\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010)\u001a\u00020#2\u0006\u00100\u001a\u00020'H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\u000eJ\u0017\u00104\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\u000eJ\u0017\u00105\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u000eJ\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u0004J\u0017\u00107\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\u000eJ\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020B2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\f2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ+\u0010N\u001a\u00020M2\u0006\u0010J\u001a\u00020I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020M2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u0004J\u000f\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u0004J\u001b\u0010W\u001a\u00020\f2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\f0U¢\u0006\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001e\u0010`\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001b\u0010l\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010:¨\u0006p²\u0006\u000e\u0010o\u001a\u00020b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/storefront/view/fragment/InterstitialBottomSheetFragment;", "Lsd/W7Cnq5;", "Lnet/one97/storefront/client/internal/InterstitialFluxAction;", "<init>", "()V", "Landroid/content/Context;", "context", "", "getFirstNameOfUser", "(Landroid/content/Context;)Ljava/lang/String;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "formatItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "setupCloseButton", "applyPopupBgColor", "setupHeroImage", "setupSubTitle", "", "colors", "applyGradientToSubtitle", "([Ljava/lang/String;)V", "setupArrows", "setupName", "setupExpiresInLabel", "setupTimer", "LC6/AAnYcst;", "prefs", "prefKey", "itemTag", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;", "decision", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionContract;", "contract", "", "currentTimeMillis", "wireBonusExtension", "(Lnet/one97/storefront/modal/sfcommon/Item;LC6/AAnYcst;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionContract;J)V", "", "grantedCount", "newExpiryMillis", "Landroidx/compose/ui/graphics/ANa7XE;", "pillTextColor", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;", "buildBonusExtensionConfig-kKL39v8", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionContract;IJJJ)Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;", "buildBonusExtensionConfig", "newGrantedCount", "persistBonusedExpiry", "(LC6/AAnYcst;Ljava/lang/String;Ljava/lang/String;JI)V", "setupCtaButton", "handleCtaClick", "fireImpressionGA", "logDismissEvent", "checkFluxDismiss", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "eventAction", "sendCustomEvent", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "onCreateDialog", "(Landroid/os/Bundle;)Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "dismissISView", "onDestroyView", "Lkotlin/Function0;", "listener", "setOnDismissCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lnet/one97/storefront/databinding/FragmentInterstitialBottomSheetBinding;", "mBinding", "Lnet/one97/storefront/databinding/FragmentInterstitialBottomSheetBinding;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lnet/one97/storefront/view/customviews/TimerView;", "timerView", "Lnet/one97/storefront/view/customviews/TimerView;", "dismissListener", "Lkotlin/jvm/functions/Function0;", "", "dismissEventSent", "Z", "backButtonPressed", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "fluxManager", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "mCustomAction$delegate", "Lkotlin/Lazy;", "getMCustomAction", "mCustomAction", "Companion", "InterstitialBSGAHandler", "trigger", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialBottomSheetFragment extends p562sd.W7Cnq5 implements InterstitialFluxAction {
    private static final String ARG_META_BG_COLOR = "arg_meta_bg_color";
    private static final long BONUS_ANIM_START_DELAY_MS = 1500;
    private static final String DEEPLINK = "paytmmp";
    private static final String DEFAULT_DIGIT_BOX_COLOR = "#FFA905";
    private static final String DEFAULT_DIGIT_TEXT_COLOR = "#101010";
    private static final String DEFAULT_EXPIRING_IN_TEXT = "EXPIRES IN";
    private static final int EXPIRING_IN_FONT_SP = 12;
    private static final long EXPIRING_IN_TEXT_COLOR_ARGB = 4280821800L;
    private static final String HTTP = "http";
    private static final String KEY_BONUS_HALO_COLOR = "bonus_halo_color";
    private static final String KEY_BONUS_TEXT_COLOR = "bonus_text_color";
    private static final String KEY_BONUS_TEXT_SHADOW_COLOR = "bonus_text_shadow_color";
    private static final String KEY_EXT_BEFORE_EXP_HRS = "ext_before_exp_hrs";
    private static final String KEY_EXT_COUNT = "ext_count";
    private static final String KEY_EXT_DAYS = "ext_days";
    private static final String KEY_EXT_DAYS_BG_COLOR = "ext_days_bg_color";
    private static final String KEY_EXT_DAYS_FORMAT = "ext_days_format";
    private static final String KEY_EXT_DAYS_TEXT_COLOR = "ext_days_text_color";
    private static final String KEY_EXT_DETAILS = "ext_details";
    private static final String KEY_EXT_DETAILS_BG_GRADIENT = "ext_details_bg_gradient";
    private static final String KEY_EXT_DETAILS_IMG = "ext_details_img";
    private static final String KEY_EXT_ENABLED = "ext_enabled";
    private static final String KEY_TIMER_TEXT = "timer_text";
    private static final long SECONDS_PER_DAY = 86400;
    public static final String TAG = "InterstitialBottomSheet";
    private boolean backButtonPressed;
    private boolean dismissEventSent;
    private Function0<Unit> dismissListener;
    private Item item;
    private FragmentInterstitialBottomSheetBinding mBinding;
    private TimerView timerView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final InterstitialFluxManager fluxManager = new InterstitialFluxManager(this);

    /* JADX INFO: renamed from: mCustomAction$delegate, reason: from kotlin metadata */
    private final Lazy mCustomAction = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.fragment.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InterstitialBottomSheetFragment.mCustomAction_delegate$lambda$0();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lnet/one97/storefront/view/fragment/InterstitialBottomSheetFragment$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "DEEPLINK", "HTTP", "ARG_META_BG_COLOR", "DEFAULT_DIGIT_BOX_COLOR", "DEFAULT_DIGIT_TEXT_COLOR", "BONUS_ANIM_START_DELAY_MS", "", "KEY_TIMER_TEXT", "KEY_BONUS_HALO_COLOR", "KEY_BONUS_TEXT_COLOR", "KEY_BONUS_TEXT_SHADOW_COLOR", "KEY_EXT_DETAILS", "KEY_EXT_DETAILS_IMG", "KEY_EXT_DETAILS_BG_GRADIENT", "KEY_EXT_ENABLED", "KEY_EXT_DAYS", "KEY_EXT_COUNT", "KEY_EXT_BEFORE_EXP_HRS", "KEY_EXT_DAYS_FORMAT", "KEY_EXT_DAYS_BG_COLOR", "KEY_EXT_DAYS_TEXT_COLOR", "SECONDS_PER_DAY", "EXPIRING_IN_TEXT_COLOR_ARGB", "EXPIRING_IN_FONT_SP", "", "DEFAULT_EXPIRING_IN_TEXT", "show", "", "activity", "Landroidx/fragment/app/FragmentActivity;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "shouldFireCacheImpression", "", "metaLayoutBgColor", "onDismiss", "Lkotlin/Function0;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void show$default(Companion companion, FragmentActivity fragmentActivity, Item item, boolean z10, String str, Function0 function0, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            companion.show(fragmentActivity, item, z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : function0);
        }

        public final void show(FragmentActivity activity, Item item, boolean shouldFireCacheImpression, String metaLayoutBgColor, Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(item, "item");
            InterstitialBottomSheetFragment interstitialBottomSheetFragment = new InterstitialBottomSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(SFConstants.ISV_AD_ITEM, item);
            bundle.putBoolean(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, shouldFireCacheImpression);
            if (metaLayoutBgColor != null) {
                bundle.putString(InterstitialBottomSheetFragment.ARG_META_BG_COLOR, metaLayoutBgColor);
            }
            interstitialBottomSheetFragment.setArguments(bundle);
            if (onDismiss != null) {
                interstitialBottomSheetFragment.setOnDismissCallback(onDismiss);
            }
            try {
                interstitialBottomSheetFragment.show(activity.getSupportFragmentManager(), InterstitialBottomSheetFragment.TAG);
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/storefront/view/fragment/InterstitialBottomSheetFragment$InterstitialBSGAHandler;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "getScreenName", "", "getVerticalID", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InterstitialBSGAHandler extends StoreFrontGAHandler {
        private final Item item;

        public InterstitialBSGAHandler(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            item.setmIsFollowing(Boolean.TRUE);
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            String screenName = this.item.getScreenName();
            return screenName == null ? "" : screenName;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            String verticalId = this.item.getVerticalId();
            return verticalId == null ? "" : verticalId;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment$setupTimer$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass4 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ Item $item;

        public AnonymousClass4(Item item) {
            this.$item = item;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterstitialBottomSheetFragment interstitialBottomSheetFragment, Item item) {
            interstitialBottomSheetFragment.handleCtaClick(item);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterstitialBottomSheetFragment interstitialBottomSheetFragment) {
            if (!interstitialBottomSheetFragment.dismissEventSent) {
                interstitialBottomSheetFragment.dismissEventSent = true;
                interstitialBottomSheetFragment.sendCustomEvent(SFConstants.AUTO_DISMISS);
            }
            if (interstitialBottomSheetFragment.isAdded()) {
                interstitialBottomSheetFragment.dismissAllowingStateLoss();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1336816199, i10, -1, "net.one97.storefront.view.fragment.InterstitialBottomSheetFragment.setupTimer.<anonymous> (InterstitialBottomSheetFragment.kt:606)");
            }
            TimerView timerView = InterstitialBottomSheetFragment.this.timerView;
            if (timerView != null) {
                sFMiYa.rJCQt16(728182997);
                boolean zANB31q = sFMiYa.aNB31q(InterstitialBottomSheetFragment.this) | sFMiYa.aNB31q(this.$item);
                final InterstitialBottomSheetFragment interstitialBottomSheetFragment = InterstitialBottomSheetFragment.this;
                final Item item = this.$item;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.storefront.view.fragment.SFMiYa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InterstitialBottomSheetFragment.AnonymousClass4.invoke$lambda$1$lambda$0(interstitialBottomSheetFragment, item);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0<Unit> function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(728184961);
                boolean zANB31q2 = sFMiYa.aNB31q(InterstitialBottomSheetFragment.this);
                final InterstitialBottomSheetFragment interstitialBottomSheetFragment2 = InterstitialBottomSheetFragment.this;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.fragment.U080F
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InterstitialBottomSheetFragment.AnonymousClass4.invoke$lambda$3$lambda$2(interstitialBottomSheetFragment2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                timerView.TimerApp(function0, (Function0) objSgXstV2, null, false, sFMiYa, 0, 12);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment$wireBonusExtension$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ BonusExtensionConfig $bonusConfig;
        final /* synthetic */ BonusExtensionContract $contract;
        final /* synthetic */ BonusExtensionDecision $decision;
        final /* synthetic */ String $expiringInText;
        final /* synthetic */ int $grantedCount;
        final /* synthetic */ boolean $holdAtZero;
        final /* synthetic */ Item $item;
        final /* synthetic */ String $itemTag;
        final /* synthetic */ long $neutralStrongColor;
        final /* synthetic */ String $prefKey;
        final /* synthetic */ C6.AAnYcst $prefs;
        final /* synthetic */ InterstitialBottomSheetFragment this$0;

        /* JADX INFO: renamed from: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment$wireBonusExtension$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class AnonymousClass3 implements Function3<DayFlipController, androidx.compose.runtime.SFMiYa, Integer, Unit> {
            final /* synthetic */ boolean $holdAtZero;
            final /* synthetic */ Item $item;
            final /* synthetic */ InterstitialBottomSheetFragment this$0;

            public AnonymousClass3(InterstitialBottomSheetFragment interstitialBottomSheetFragment, Item item, boolean z10) {
                this.this$0 = interstitialBottomSheetFragment;
                this.$item = item;
                this.$holdAtZero = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(InterstitialBottomSheetFragment interstitialBottomSheetFragment, Item item) {
                interstitialBottomSheetFragment.handleCtaClick(item);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(InterstitialBottomSheetFragment interstitialBottomSheetFragment) {
                if (!interstitialBottomSheetFragment.dismissEventSent) {
                    interstitialBottomSheetFragment.dismissEventSent = true;
                    interstitialBottomSheetFragment.sendCustomEvent(SFConstants.AUTO_DISMISS);
                }
                if (interstitialBottomSheetFragment.isAdded()) {
                    interstitialBottomSheetFragment.dismissAllowingStateLoss();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(DayFlipController dayFlipController, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(dayFlipController, sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(DayFlipController flipController, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(flipController, "flipController");
                if ((i10 & 6) == 0) {
                    i10 |= sFMiYa.mTWLV(flipController) ? 4 : 2;
                }
                if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1076687109, i10, -1, "net.one97.storefront.view.fragment.InterstitialBottomSheetFragment.wireBonusExtension.<anonymous>.<anonymous> (InterstitialBottomSheetFragment.kt:703)");
                }
                TimerView timerView = this.this$0.timerView;
                if (timerView != null) {
                    sFMiYa.rJCQt16(-1129910351);
                    boolean zANB31q = sFMiYa.aNB31q(this.this$0) | sFMiYa.aNB31q(this.$item);
                    final InterstitialBottomSheetFragment interstitialBottomSheetFragment = this.this$0;
                    final Item item = this.$item;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.storefront.view.fragment.Gyx10a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InterstitialBottomSheetFragment.AnonymousClass2.AnonymousClass3.invoke$lambda$1$lambda$0(interstitialBottomSheetFragment, item);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function0<Unit> function0 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-1129908083);
                    boolean zANB31q2 = sFMiYa.aNB31q(this.this$0);
                    final InterstitialBottomSheetFragment interstitialBottomSheetFragment2 = this.this$0;
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.fragment.NUIvmoc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InterstitialBottomSheetFragment.AnonymousClass2.AnonymousClass3.invoke$lambda$3$lambda$2(interstitialBottomSheetFragment2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    timerView.TimerApp(function0, (Function0) objSgXstV2, flipController, this.$holdAtZero, sFMiYa, (i10 << 6) & 896, 0);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public AnonymousClass2(BonusExtensionConfig bonusExtensionConfig, BonusExtensionDecision bonusExtensionDecision, BonusExtensionContract bonusExtensionContract, InterstitialBottomSheetFragment interstitialBottomSheetFragment, C6.AAnYcst aAnYcst, String str, String str2, int i10, String str3, long j10, Item item, boolean z10) {
            this.$bonusConfig = bonusExtensionConfig;
            this.$decision = bonusExtensionDecision;
            this.$contract = bonusExtensionContract;
            this.this$0 = interstitialBottomSheetFragment;
            this.$prefs = aAnYcst;
            this.$prefKey = str;
            this.$itemTag = str2;
            this.$grantedCount = i10;
            this.$expiringInText = str3;
            this.$neutralStrongColor = j10;
            this.$item = item;
            this.$holdAtZero = z10;
        }

        private static final boolean invoke$lambda$1(FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(BonusExtensionDecision bonusExtensionDecision, BonusExtensionContract bonusExtensionContract, InterstitialBottomSheetFragment interstitialBottomSheetFragment, C6.AAnYcst aAnYcst, String str, String str2, int i10) {
            Long currentTimerBasedOnSFResponse = SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse();
            Intrinsics.checkNotNullExpressionValue(currentTimerBasedOnSFResponse, "getCurrentTimerBasedOnSFResponse(...)");
            long jResolveExpiryToApplyAtAnimationComplete = BonusExtensionDecisionKt.resolveExpiryToApplyAtAnimationComplete(bonusExtensionDecision, bonusExtensionContract, currentTimerBasedOnSFResponse.longValue());
            TimerView timerView = interstitialBottomSheetFragment.timerView;
            if (timerView != null) {
                timerView.updateExpiryMillis(jResolveExpiryToApplyAtAnimationComplete);
            }
            interstitialBottomSheetFragment.persistBonusedExpiry(aAnYcst, str, str2, jResolveExpiryToApplyAtAnimationComplete, i10 + 1);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(406718438, i10, -1, "net.one97.storefront.view.fragment.InterstitialBottomSheetFragment.wireBonusExtension.<anonymous> (InterstitialBottomSheetFragment.kt:682)");
            }
            sFMiYa.rJCQt16(-357482980);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYa.rJCQt16(-357480743);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new InterstitialBottomSheetFragment$wireBonusExtension$2$1$1(fjjWA4N, null);
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYa, 6);
            boolean zInvoke$lambda$1 = invoke$lambda$1(fjjWA4N);
            BonusExtensionConfig bonusExtensionConfig = this.$bonusConfig;
            final String str = this.$expiringInText;
            final long j10 = this.$neutralStrongColor;
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(846519945, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment.wireBonusExtension.2.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i11) {
                    if ((i11 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(846519945, i11, -1, "net.one97.storefront.view.fragment.InterstitialBottomSheetFragment.wireBonusExtension.<anonymous>.<anonymous> (InterstitialBottomSheetFragment.kt:694)");
                    }
                    String str2 = str;
                    if (str2.length() == 0) {
                        str2 = InterstitialBottomSheetFragment.DEFAULT_EXPIRING_IN_TEXT;
                    }
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                    HTDmd.aXYSYCVY(str2, null, j10, nonScaledSp, null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 196608, 0, 130962);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYa, 54);
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1076687109, true, new AnonymousClass3(this.this$0, this.$item, this.$holdAtZero), sFMiYa, 54);
            sFMiYa.rJCQt16(-357429825);
            boolean zMTWLV = sFMiYa.mTWLV(this.$decision) | sFMiYa.mTWLV(this.$contract) | sFMiYa.aNB31q(this.this$0) | sFMiYa.aNB31q(this.$prefs) | sFMiYa.mTWLV(this.$prefKey) | sFMiYa.mTWLV(this.$itemTag) | sFMiYa.n84TFkA9(this.$grantedCount);
            final BonusExtensionDecision bonusExtensionDecision = this.$decision;
            final BonusExtensionContract bonusExtensionContract = this.$contract;
            final InterstitialBottomSheetFragment interstitialBottomSheetFragment = this.this$0;
            final C6.AAnYcst aAnYcst = this.$prefs;
            final String str2 = this.$prefKey;
            final String str3 = this.$itemTag;
            final int i11 = this.$grantedCount;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.fragment.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InterstitialBottomSheetFragment.AnonymousClass2.invoke$lambda$5$lambda$4(bonusExtensionDecision, bonusExtensionContract, interstitialBottomSheetFragment, aAnYcst, str2, str3, i11);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            BonusTimerExtensionBlockKt.BonusTimerExtensionBlock(zInvoke$lambda$1, bonusExtensionConfig, mY3jRIvfTYNl, mY3jRIvfTYNl2, null, (Function0) objSgXstV3, sFMiYa, (BonusExtensionConfig.$stable << 3) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 16);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    private final void applyGradientToSubtitle(final String[] colors) {
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = this.mBinding;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = null;
        if (fragmentInterstitialBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding = null;
        }
        TextView tvSubtitle = fragmentInterstitialBottomSheetBinding.tvSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvSubtitle, "tvSubtitle");
        if (!tvSubtitle.isLaidOut() || tvSubtitle.isLayoutRequested()) {
            tvSubtitle.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment$applyGradientToSubtitle$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3;
                    view.removeOnLayoutChangeListener(this);
                    try {
                        String[] strArr = colors;
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        int i10 = 0;
                        while (true) {
                            fragmentInterstitialBottomSheetBinding3 = null;
                            if (i10 >= length) {
                                break;
                            }
                            String str = strArr[i10];
                            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
                            if (fragmentInterstitialBottomSheetBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                            } else {
                                fragmentInterstitialBottomSheetBinding3 = fragmentInterstitialBottomSheetBinding4;
                            }
                            arrayList.add(Integer.valueOf(SFSColorUtils.getParsedColor(str, fragmentInterstitialBottomSheetBinding3.getRoot().getContext())));
                            i10++;
                        }
                        int[] intArray = CollectionsKt.toIntArray(arrayList);
                        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
                        if (fragmentInterstitialBottomSheetBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                            fragmentInterstitialBottomSheetBinding5 = null;
                        }
                        Layout layout = fragmentInterstitialBottomSheetBinding5.tvSubtitle.getLayout();
                        if (layout == null) {
                            return;
                        }
                        int lineCount = layout.getLineCount();
                        float fMin = Float.MAX_VALUE;
                        float fMax = Float.MIN_VALUE;
                        for (int i11 = 0; i11 < lineCount; i11++) {
                            fMin = Math.min(fMin, layout.getLineLeft(i11));
                            fMax = Math.max(fMax, layout.getLineRight(i11));
                        }
                        LinearGradient linearGradient = new LinearGradient(fMin, 0.0f, fMax, 0.0f, intArray, (float[]) null, Shader.TileMode.CLAMP);
                        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
                        if (fragmentInterstitialBottomSheetBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                            fragmentInterstitialBottomSheetBinding6 = null;
                        }
                        fragmentInterstitialBottomSheetBinding6.tvSubtitle.getPaint().setShader(linearGradient);
                        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding7 = this.mBinding;
                        if (fragmentInterstitialBottomSheetBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                        } else {
                            fragmentInterstitialBottomSheetBinding3 = fragmentInterstitialBottomSheetBinding7;
                        }
                        fragmentInterstitialBottomSheetBinding3.tvSubtitle.setTextColor(intArray[0]);
                    } catch (Exception e10) {
                        LogUtils.printStackTrace(e10);
                    }
                }
            });
            return;
        }
        try {
            ArrayList arrayList = new ArrayList(colors.length);
            for (String str : colors) {
                FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
                if (fragmentInterstitialBottomSheetBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    fragmentInterstitialBottomSheetBinding3 = null;
                }
                arrayList.add(Integer.valueOf(SFSColorUtils.getParsedColor(str, fragmentInterstitialBottomSheetBinding3.getRoot().getContext())));
            }
            int[] intArray = CollectionsKt.toIntArray(arrayList);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding4 = null;
            }
            Layout layout = fragmentInterstitialBottomSheetBinding4.tvSubtitle.getLayout();
            if (layout == null) {
                return;
            }
            int lineCount = layout.getLineCount();
            float fMin = Float.MAX_VALUE;
            float fMax = Float.MIN_VALUE;
            for (int i10 = 0; i10 < lineCount; i10++) {
                fMin = Math.min(fMin, layout.getLineLeft(i10));
                fMax = Math.max(fMax, layout.getLineRight(i10));
            }
            LinearGradient linearGradient = new LinearGradient(fMin, 0.0f, fMax, 0.0f, intArray, (float[]) null, Shader.TileMode.CLAMP);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding5 = null;
            }
            fragmentInterstitialBottomSheetBinding5.tvSubtitle.getPaint().setShader(linearGradient);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding2 = fragmentInterstitialBottomSheetBinding6;
            }
            fragmentInterstitialBottomSheetBinding2.tvSubtitle.setTextColor(intArray[0]);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private final void applyPopupBgColor() {
        Bundle arguments = getArguments();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        String string = arguments != null ? arguments.getString(ARG_META_BG_COLOR) : null;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding2;
        }
        ConstraintLayout clInterstitialBs = fragmentInterstitialBottomSheetBinding.clInterstitialBs;
        Intrinsics.checkNotNullExpressionValue(clInterstitialBs, "clInterstitialBs");
        SFPaletteUtility.setSfBgColor(clInterstitialBs, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_new_white, string, getCustomAction()));
    }

    /* JADX INFO: renamed from: buildBonusExtensionConfig-kKL39v8, reason: not valid java name */
    private final BonusExtensionConfig m2087buildBonusExtensionConfigkKL39v8(Item item, BonusExtensionContract contract, int grantedCount, long newExpiryMillis, long currentTimeMillis, long pillTextColor) {
        String str;
        String[] stringArray;
        String[] stringArray2;
        SFJsonObject customProperties = item.getCustomProperties();
        List list = (customProperties == null || (stringArray2 = customProperties.getStringArray(KEY_EXT_DETAILS)) == null) ? null : ArraysKt.toList(stringArray2);
        String string = getString(R.string.sf_bonus_pill_default_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int iCoerceAtLeast = (int) RangesKt.coerceAtLeast(((newExpiryMillis - currentTimeMillis) / ((long) 1000)) / 86400, 0L);
        int extDays = contract.getExtDays();
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iCoerceAtLeast)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String strResolveExtDetailText = BonusExtensionDecisionKt.resolveExtDetailText(list, grantedCount, string);
        SFJsonObject customProperties2 = item.getCustomProperties();
        String string2 = customProperties2 != null ? customProperties2.getString(KEY_BONUS_HALO_COLOR) : null;
        SFJsonObject customProperties3 = item.getCustomProperties();
        if (customProperties3 == null || (string = customProperties3.getString(KEY_EXT_DAYS_TEXT_COLOR)) == null) {
            SFJsonObject customProperties4 = item.getCustomProperties();
            if (customProperties4 != null) {
                String string3 = customProperties4.getString(KEY_BONUS_TEXT_COLOR);
                str = string3;
            } else {
                str = null;
            }
        } else {
            str = string3;
        }
        SFJsonObject customProperties5 = item.getCustomProperties();
        String string4 = customProperties5 != null ? customProperties5.getString(KEY_BONUS_TEXT_SHADOW_COLOR) : null;
        SFJsonObject customProperties6 = item.getCustomProperties();
        String string5 = customProperties6 != null ? customProperties6.getString(KEY_EXT_DETAILS_IMG) : null;
        SFJsonObject customProperties7 = item.getCustomProperties();
        List list2 = (customProperties7 == null || (stringArray = customProperties7.getStringArray(KEY_EXT_DETAILS_BG_GRADIENT)) == null) ? null : ArraysKt.toList(stringArray);
        SFJsonObject customProperties8 = item.getCustomProperties();
        String string6 = customProperties8 != null ? customProperties8.getString(KEY_EXT_DAYS_FORMAT) : null;
        SFJsonObject customProperties9 = item.getCustomProperties();
        return new BonusExtensionConfig(extDays, str2, strResolveExtDetailText, string2, str, string4, string5, list2, string6, customProperties9 != null ? customProperties9.getString(KEY_EXT_DAYS_BG_COLOR) : null, ANa7XE.rjljd6i(pillTextColor), null);
    }

    private final void checkFluxDismiss(Item item) {
        String str = item.getmId();
        if (str == null) {
            return;
        }
        SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
        boolean zAreEqual = Intrinsics.areEqual(str, companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE));
        boolean zAreEqual2 = Intrinsics.areEqual(str, companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK));
        if (zAreEqual || zAreEqual2) {
            dismissISView();
        }
    }

    private final void fireImpressionGA(Item item) {
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.logHomeHawkeyeLogging()) {
            item.getParentType();
            String parentType = item.getParentType();
            String adRequestId = item.getAdRequestId();
            if (adRequestId == null) {
                adRequestId = "";
            }
            String str = item.getmId();
            if (str == null) {
                str = "";
            }
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.POPUP_SHOWN, parentType, SFUtils.getDetails$default(sFUtils, null, adRequestId, str, 1, null), null, 8, null);
        }
        Bundle arguments = getArguments();
        if (arguments != null ? arguments.getBoolean(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, false) : false) {
            item.getmId();
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, Boolean.TRUE);
            item.setEventLabel2GA(SFConstants.RESUBMITTED_RELAUNCH);
        }
        new InterstitialBSGAHandler(item).fireImpression(item, 0);
    }

    private final void formatItem(Item item) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            final String firstNameOfUser = getFirstNameOfUser(activity);
            LogUtils.d(TAG, "First Name after formatting -> " + firstNameOfUser);
            SFVerticalDataFormatter.INSTANCE.formatField(new ISFVerticalCacheDataManager() { // from class: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment$formatItem$1$1
                @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
                public Object getVerticalData(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return firstNameOfUser;
                }

                @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
                public SFCacheDataType getVerticalDataEnum(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
                public void removeData(List<String> listOfKeys, Boolean fireEventFlux) {
                    Intrinsics.checkNotNullParameter(listOfKeys, "listOfKeys");
                }

                @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
                public void updateVerticalData(List<SFVerticalCacheData> listOfVerticalCacheData, Boolean fireEventFlux) {
                    Intrinsics.checkNotNullParameter(listOfVerticalCacheData, "listOfVerticalCacheData");
                }

                @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
                public void deleteAllVerticalCache(HashSet<String> excludedKeys) {
                    Intrinsics.checkNotNullParameter(excludedKeys, "excludedKeys");
                }

                @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
                public void deleteAllVerticalCache() {
                }
            }, item.getmName(), new InterstitialBottomSheetFragment$formatItem$1$2(item));
        }
    }

    private final CustomAction getCustomAction() {
        return getMCustomAction();
    }

    private final String getFirstNameOfUser(Context context) {
        String str;
        String strAx4dV = p497q7.Lx1jI.ax4dV(context);
        LogUtils.d(TAG, "First Name after utility " + strAx4dV);
        if (strAx4dV != null) {
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) strAx4dV, new String[]{" "}, false, 0, 6, (Object) null);
                if (listSplit$default != null && (str = (String) CollectionsKt.firstOrNull(listSplit$default)) != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null && StringsKt.toDoubleOrNull(lowerCase) == null) {
                        if (lowerCase.length() > 0) {
                            StringBuilder sb2 = new StringBuilder();
                            String strValueOf = String.valueOf(lowerCase.charAt(0));
                            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                            String upperCase = strValueOf.toUpperCase(locale);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            sb2.append((Object) upperCase);
                            String strSubstring = lowerCase.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb2.append(strSubstring);
                            lowerCase = sb2.toString();
                        }
                        if (lowerCase.length() == 0) {
                            return null;
                        }
                        return lowerCase;
                    }
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        return null;
    }

    private final CustomAction getMCustomAction() {
        return (CustomAction) this.mCustomAction.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCtaClick(Item item) {
        String hostScheme;
        SFArtifact sFArtifact;
        ISFCommunicationListener communicationListener;
        ISFCommunicationListener communicationListener2;
        ISFCommunicationListener communicationListener3;
        new InterstitialBSGAHandler(item).onItemClick(item, 0);
        String mUrl = item.getMUrl();
        if (mUrl != null && mUrl.length() != 0) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            SFArtifact sFArtifact2 = SFArtifact.getInstance();
            if (sFArtifact2 == null || (communicationListener3 = sFArtifact2.getCommunicationListener()) == null || (hostScheme = communicationListener3.getHostScheme()) == null) {
                hostScheme = "paytmmp";
            }
            if (StringsKt.startsWith$default(mUrl, hostScheme, false, 2, (Object) null)) {
                SFArtifact sFArtifact3 = SFArtifact.getInstance();
                if (sFArtifact3 != null && (communicationListener2 = sFArtifact3.getCommunicationListener()) != null) {
                    communicationListener2.handleDeepLink(activity, item);
                }
            } else if (StringsKt.startsWith$default(mUrl, HTTP, false, 2, (Object) null) && (sFArtifact = SFArtifact.getInstance()) != null && (communicationListener = sFArtifact.getCommunicationListener()) != null) {
                communicationListener.openTargetScreen(activity, SFConstants.TargetScreenType.SCREEN_TYPE_EMBED, SFWidgetUtils.getTargetIntent(mUrl));
            }
        }
        dismissAllowingStateLoss();
    }

    private final void logDismissEvent() {
        Item item = this.item;
        if (item == null) {
            return;
        }
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.logHomeHawkeyeLogging()) {
            item.getParentType();
            String parentType = item.getParentType();
            String adRequestId = item.getAdRequestId();
            if (adRequestId == null) {
                adRequestId = "";
            }
            String str = item.getmId();
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.POPUP_DISMISSED, parentType, SFUtils.getDetails$default(sFUtils, null, adRequestId, str == null ? "" : str, 1, null), null, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomAction mCustomAction_delegate$lambda$0() {
        return new CustomAction.Builder().setISFContainerDataProvider(new InterstitialBottomSheetFragment$mCustomAction$2$1()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$8$lambda$1(InterstitialBottomSheetFragment interstitialBottomSheetFragment, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        interstitialBottomSheetFragment.backButtonPressed = true;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$8$lambda$7(BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        View viewFindViewById = bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.getLayoutParams().height = -2;
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
            viewFindViewById.setPadding(iOsx7Pl0E, 0, iOsx7Pl0E, p497q7.LNd998w.osx7Pl0E(12));
            viewFindViewById.requestLayout();
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setFitToContents(true);
            bottomSheetBehaviorFrom.setDraggable(false);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$11(androidx.core.view.O5Z56VT6 o5z56vt6, View view, MotionEvent motionEvent) {
        o5z56vt6.eszJ2B0a(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistBonusedExpiry(C6.AAnYcst prefs, String prefKey, String itemTag, long newExpiryMillis, int newGrantedCount) {
        JSONObject jSONObject;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        String strBsO5Vo = prefs.bsO5Vo(prefKey, "", false);
        if (strBsO5Vo == null || strBsO5Vo.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(new JSONObject(strBsO5Vo));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            JSONObject jSONObject2 = new JSONObject();
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = jSONObject2;
            }
            jSONObject = (JSONObject) objM429constructorimpl2;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            jSONObject.put(itemTag, newExpiryMillis);
            jSONObject.put(BonusExtensionDecisionKt.extCountKey(itemTag), newGrantedCount);
            prefs.wtGiK9b(prefKey, jSONObject.toString(), false);
            LogUtils.d(TAG, "bonus: persisted expiryMillis=" + newExpiryMillis + ", grantCount=" + newGrantedCount + " for tag=" + itemTag);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtils.d(TAG, "bonus: failed to persist new expiry/count: " + thM432exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendCustomEvent(final String eventAction) {
        final Item item = this.item;
        if (item == null) {
            return;
        }
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.view.fragment.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                InterstitialBottomSheetFragment.sendCustomEvent$lambda$34(item, eventAction, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendCustomEvent$lambda$34(Item item, String str, InterstitialBottomSheetFragment interstitialBottomSheetFragment) {
        ISFCommunicationListener communicationListener;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        String verticalName = item.getVerticalName();
        if (verticalName == null) {
            verticalName = "";
        }
        map.put("vertical_name", verticalName);
        String screenName = item.getScreenName();
        if (screenName == null) {
            screenName = "";
        }
        map.put("screenName", screenName);
        map.put("event_action", str);
        String ctCampaignId = item.getCtCampaignId();
        if (ctCampaignId == null) {
            ctCampaignId = "";
        }
        map.put("event_label", ctCampaignId);
        String str2 = item.getmId();
        if (str2 == null) {
            str2 = "";
        }
        map.put("event_label2", str2);
        String tag = item.getTag();
        if (tag != null && tag.length() != 0) {
            String tag2 = item.getTag();
            map.put("event_label3", tag2 != null ? tag2 : "");
        }
        FragmentActivity activity = interstitialBottomSheetFragment.getActivity();
        if (activity != null) {
            SFArtifact sFArtifact = SFArtifact.getInstance();
            map.put("is_dark", Boolean.valueOf((sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? false : communicationListener.isDarkThemeEnabled(activity.getApplicationContext())));
        }
        map.toString();
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
        }
    }

    private final void setupArrows(Item item) {
        SFJsonObject customProperties = item.getCustomProperties();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        String string = customProperties != null ? customProperties.getString("subttl_l_icon") : null;
        String string2 = customProperties != null ? customProperties.getString("subttl_r_icon") : null;
        if (string == null || string.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding2 = null;
            }
            fragmentInterstitialBottomSheetBinding2.ivLeftArrow.setVisibility(8);
        } else {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding3 = null;
            }
            fragmentInterstitialBottomSheetBinding3.ivLeftArrow.setVisibility(0);
            ImageUtility imageUtility = ImageUtility.getInstance();
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding4 = null;
            }
            imageUtility.loadImageWithPlaceHolder(fragmentInterstitialBottomSheetBinding4.ivLeftArrow, string, false, "interstitial_bs", null);
        }
        if (string2 == null || string2.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding5;
            }
            fragmentInterstitialBottomSheetBinding.ivRightArrow.setVisibility(8);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding6 = null;
        }
        fragmentInterstitialBottomSheetBinding6.ivRightArrow.setVisibility(0);
        ImageUtility imageUtility2 = ImageUtility.getInstance();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding7 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding7;
        }
        imageUtility2.loadImageWithPlaceHolder(fragmentInterstitialBottomSheetBinding.ivRightArrow, string2, false, "interstitial_bs", null);
    }

    private final void setupCloseButton() {
        FragmentActivity activity = getActivity();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        if (activity != null) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding2 = null;
            }
            fragmentInterstitialBottomSheetBinding2.ivClose.setImageTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(activity, SFPaletteUtility.createSfBgColor(SFPalette.BG.CROSS_BUTTON_COLOR, R.color.color_7E7E7E, null, getCustomAction()), false, 4, null)));
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding3;
        }
        fragmentInterstitialBottomSheetBinding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.fragment.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterstitialBottomSheetFragment.setupCloseButton$lambda$16(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCloseButton$lambda$16(InterstitialBottomSheetFragment interstitialBottomSheetFragment, View view) {
        if (!interstitialBottomSheetFragment.dismissEventSent) {
            interstitialBottomSheetFragment.dismissEventSent = true;
            interstitialBottomSheetFragment.sendCustomEvent(SFConstants.CANCEL_BUTTON_CLICKED);
            interstitialBottomSheetFragment.logDismissEvent();
        }
        interstitialBottomSheetFragment.dismissAllowingStateLoss();
    }

    private final void setupCtaButton(final Item item) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        ItemCTA cta = item.getCta();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        String label = cta != null ? cta.getLabel() : null;
        if (label == null || label.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding2 = null;
            }
            fragmentInterstitialBottomSheetBinding2.ctaBackground.setVisibility(8);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding3 = null;
            }
            fragmentInterstitialBottomSheetBinding3.ivCtaShimmer.setVisibility(8);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding4;
            }
            fragmentInterstitialBottomSheetBinding.tvCtaLabel.setVisibility(8);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding5 = null;
        }
        fragmentInterstitialBottomSheetBinding5.ctaBackground.setVisibility(0);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding6 = null;
        }
        fragmentInterstitialBottomSheetBinding6.tvCtaLabel.setVisibility(0);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding7 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding7 = null;
        }
        fragmentInterstitialBottomSheetBinding7.tvCtaLabel.setText(label);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding8 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding8 = null;
        }
        TextView tvCtaLabel = fragmentInterstitialBottomSheetBinding8.tvCtaLabel;
        Intrinsics.checkNotNullExpressionValue(tvCtaLabel, "tvCtaLabel");
        companion.setCustomFont(tvCtaLabel, context, SFConstants.INTER_SEMIBOLD);
        ItemCTA cta2 = item.getCta();
        String bgColor = cta2 != null ? cta2.getBgColor() : null;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDimension(R.dimen.dimen_26dp));
        gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, bgColor, getCustomAction()), false, 4, null));
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding9 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding9 = null;
        }
        fragmentInterstitialBottomSheetBinding9.ctaBackground.setBackground(gradientDrawable);
        ItemCTA cta3 = item.getCta();
        String textColorNew = cta3 != null ? cta3.getTextColorNew() : null;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding10 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding10 = null;
        }
        TextView tvCtaLabel2 = fragmentInterstitialBottomSheetBinding10.tvCtaLabel;
        Intrinsics.checkNotNullExpressionValue(tvCtaLabel2, "tvCtaLabel");
        SFPaletteUtility.setSfTextColor(tvCtaLabel2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.sf_new_white, textColorNew, getCustomAction()));
        ItemCTA cta4 = item.getCta();
        String iconImageUrlNew = cta4 != null ? cta4.getIconImageUrlNew() : null;
        if (iconImageUrlNew == null || iconImageUrlNew.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding11 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding11 = null;
            }
            fragmentInterstitialBottomSheetBinding11.ivCtaShimmer.setVisibility(8);
        } else {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding12 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding12 = null;
            }
            fragmentInterstitialBottomSheetBinding12.ivCtaShimmer.setVisibility(0);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding13 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding13 = null;
            }
            ImageUtility.loadImageWithAnimationCount(context, iconImageUrlNew, fragmentInterstitialBottomSheetBinding13.ivCtaShimmer, -1, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment.setupCtaButton.1
                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable drawable, B7.LNd998w source) {
                }

                @Override // B7.RFQ3AA8
                public void onError(Exception e10) {
                }
            });
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: net.one97.storefront.view.fragment.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterstitialBottomSheetFragment.setupCtaButton$lambda$29(this.njNibPNp, item, view);
            }
        };
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding14 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding14 = null;
        }
        fragmentInterstitialBottomSheetBinding14.ctaBackground.setOnClickListener(onClickListener);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding15 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding15 = null;
        }
        fragmentInterstitialBottomSheetBinding15.tvCtaLabel.setOnClickListener(onClickListener);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding16 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding16;
        }
        fragmentInterstitialBottomSheetBinding.ivCtaShimmer.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCtaButton$lambda$29(InterstitialBottomSheetFragment interstitialBottomSheetFragment, Item item, View view) {
        interstitialBottomSheetFragment.sendCustomEvent(SFConstants.INTERSTITIAL_CTA_CLICKED);
        interstitialBottomSheetFragment.handleCtaClick(item);
    }

    private final void setupExpiresInLabel(Item item) {
        SFJsonObject customProperties = item.getCustomProperties();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        String string = customProperties != null ? customProperties.getString("timer_text") : null;
        if (string == null || string.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding2;
            }
            fragmentInterstitialBottomSheetBinding.tvExpiresIn.setVisibility(8);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding3 = null;
        }
        fragmentInterstitialBottomSheetBinding3.tvExpiresIn.setVisibility(0);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding4 = null;
        }
        fragmentInterstitialBottomSheetBinding4.tvExpiresIn.setText(string);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding5 = null;
        }
        TextView tvExpiresIn = fragmentInterstitialBottomSheetBinding5.tvExpiresIn;
        Intrinsics.checkNotNullExpressionValue(tvExpiresIn, "tvExpiresIn");
        companion.setCustomFont(tvExpiresIn, getContext(), SFConstants.INTER_BOLD);
        SFJsonObject customProperties2 = item.getCustomProperties();
        String string2 = customProperties2 != null ? customProperties2.getString("timer_text_color") : null;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding6;
        }
        TextView tvExpiresIn2 = fragmentInterstitialBottomSheetBinding.tvExpiresIn;
        Intrinsics.checkNotNullExpressionValue(tvExpiresIn2, "tvExpiresIn");
        SFPaletteUtility.setSfTextColor(tvExpiresIn2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_282828, string2, getCustomAction()));
    }

    private final void setupHeroImage(Item item) {
        String str = item.getmImageUrl();
        fireImpressionGA(item);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        if (str == null || str.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding2;
            }
            fragmentInterstitialBottomSheetBinding.ivHeroImage.setVisibility(4);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding3 = null;
        }
        fragmentInterstitialBottomSheetBinding3.ivHeroImage.setVisibility(0);
        ImageUtility imageUtility = ImageUtility.getInstance();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding4;
        }
        imageUtility.loadImageWithPlaceHolder(fragmentInterstitialBottomSheetBinding.ivHeroImage, str, false, "interstitial_bs", null);
    }

    private final void setupName(Item item) {
        String str = item.getmName();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        if (str == null || str.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding2;
            }
            fragmentInterstitialBottomSheetBinding.tvName.setVisibility(8);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding3 = null;
        }
        fragmentInterstitialBottomSheetBinding3.tvName.setVisibility(0);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding4 = null;
        }
        fragmentInterstitialBottomSheetBinding4.tvName.setText(str);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding5 = null;
        }
        TextView tvName = fragmentInterstitialBottomSheetBinding5.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        companion.setCustomFont(tvName, getContext(), SFConstants.INTER_MEDIUM);
        Item.LayoutData layout = item.getLayout();
        String nameTextColor = layout != null ? layout.getNameTextColor() : null;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding6;
        }
        TextView tvName2 = fragmentInterstitialBottomSheetBinding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName2, "tvName");
        SFPaletteUtility.setSfTextColor(tvName2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_282828, nameTextColor, getCustomAction()));
    }

    private final void setupSubTitle(Item item) {
        String itemSubtitle = item.getItemSubtitle();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        if (itemSubtitle == null || itemSubtitle.length() == 0) {
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding2;
            }
            fragmentInterstitialBottomSheetBinding.tvSubtitle.setVisibility(8);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding3 = null;
        }
        fragmentInterstitialBottomSheetBinding3.tvSubtitle.setVisibility(0);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding4 = null;
        }
        fragmentInterstitialBottomSheetBinding4.tvSubtitle.setText(itemSubtitle);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding5 = null;
        }
        TextView tvSubtitle = fragmentInterstitialBottomSheetBinding5.tvSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvSubtitle, "tvSubtitle");
        companion.setCustomFont(tvSubtitle, getContext(), SFConstants.INTER_BOLD);
        SFJsonObject customProperties = item.getCustomProperties();
        String[] stringArray = customProperties != null ? customProperties.getStringArray("subtitle_gradient") : null;
        if (stringArray != null && stringArray.length >= 2) {
            applyGradientToSubtitle(stringArray);
            return;
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding6 = null;
        }
        TextView tvSubtitle2 = fragmentInterstitialBottomSheetBinding6.tvSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvSubtitle2, "tvSubtitle");
        SFPaletteUtility.setSfTextColor(tvSubtitle2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_COLOR, R.color.color_004299, null, getCustomAction()));
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:125:0x0304  */
    /* JADX WARN: Code duplicated, block: B:128:0x030b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x030d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0314  */
    /* JADX WARN: Code duplicated, block: B:132:0x0317  */
    /* JADX WARN: Code duplicated, block: B:135:0x032b  */
    /* JADX WARN: Code duplicated, block: B:137:0x033a  */
    /* JADX WARN: Code duplicated, block: B:139:0x033e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0343  */
    private final void setupTimer(Item item) {
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding;
        String string;
        JSONObject jSONObject;
        String string2;
        String bgColor;
        String str;
        String titleTextColor;
        String titleTextColor2;
        String str2;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3;
        long j10;
        long j11;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4;
        Context context = getContext();
        if (context == null) {
            return;
        }
        String str3 = item.getmTag();
        if (str3 == null || str3.length() == 0) {
            LogUtils.d(TAG, "setupTimer: item.tag is null/empty for itemId=" + item.getmId() + ", not a timer-based popup — hiding timer");
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding = null;
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding5;
            }
            fragmentInterstitialBottomSheetBinding.timerComposeView.setVisibility(8);
            return;
        }
        SFJsonObject customProperties = item.getCustomProperties();
        int i10 = customProperties != null ? customProperties.getInt("expiryTimeinMins") : 0;
        SFJsonObject customProperties2 = item.getCustomProperties();
        int i11 = customProperties2 != null ? customProperties2.getInt("expiryTimeinHours") : 0;
        if (i10 <= 0 && i11 <= 0) {
            LogUtils.d(TAG, "setupTimer: no time keys present for itemId=" + item.getmId() + ", hiding timer");
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding6 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding4 = null;
            } else {
                fragmentInterstitialBottomSheetBinding4 = fragmentInterstitialBottomSheetBinding6;
            }
            fragmentInterstitialBottomSheetBinding4.timerComposeView.setVisibility(8);
            return;
        }
        Long currentTimerBasedOnSFResponse = SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse();
        SFJsonObject customProperties3 = item.getCustomProperties();
        if (customProperties3 == null || (string = customProperties3.getString("pref_tag")) == null) {
            string = SFConstants.INTERSTITIAL_BS_EXPIRY_PREFIX;
        }
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstDUI84 = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH);
        String strBsO5Vo = aAnYcstDUI84.bsO5Vo(string, "", false);
        LogUtils.d(TAG, "setupTimer: prefKey=" + string + ", storedJson=" + strBsO5Vo);
        if (strBsO5Vo == null || strBsO5Vo.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(new JSONObject(strBsO5Vo));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl2) != null) {
                LogUtils.d(TAG, "setupTimer: malformed JSON in pref, treating as empty");
                objM429constructorimpl2 = new JSONObject();
            }
            jSONObject = (JSONObject) objM429constructorimpl2;
        }
        JSONObject jSONObject2 = jSONObject;
        int i12 = i11;
        long jOptLong = jSONObject2.optLong(str3, 0L);
        if (jOptLong == 0) {
            if (i10 > 0) {
                j10 = i10;
                j11 = 60000;
            } else {
                j10 = i12;
                j11 = BonusExtensionDefaults.MILLIS_PER_HOUR;
            }
            jOptLong = currentTimerBasedOnSFResponse.longValue() + (j10 * j11);
            try {
                Result.Companion companion3 = Result.INSTANCE;
                jSONObject2.put(str3, jOptLong);
                String string3 = jSONObject2.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                aAnYcstDUI84.wtGiK9b(string, string3, false);
                LogUtils.d(TAG, "setupTimer: first launch for tag=" + str3 + ", saved expiryMillis=" + jOptLong + ", updatedJson=" + string3);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                LogUtils.d(TAG, "setupTimer: failed to write pref for tag=" + str3 + ": " + thM432exceptionOrNullimpl.getMessage());
            }
            Result.m428boximpl(objM429constructorimpl);
        } else {
            LogUtils.d(TAG, "setupTimer: using stored expiryMillis=" + jOptLong + " for tag=" + str3 + " under prefKey=" + string);
        }
        long j12 = jOptLong;
        SFJsonObject customProperties4 = item.getCustomProperties();
        boolean z10 = customProperties4 != null ? customProperties4.getBoolean(KEY_EXT_ENABLED) : false;
        SFJsonObject customProperties5 = item.getCustomProperties();
        int i13 = customProperties5 != null ? customProperties5.getInt(KEY_EXT_DAYS) : 0;
        SFJsonObject customProperties6 = item.getCustomProperties();
        int i14 = customProperties6 != null ? customProperties6.getInt(KEY_EXT_COUNT) : 0;
        SFJsonObject customProperties7 = item.getCustomProperties();
        BonusExtensionContract bonusExtensionContract = BonusExtensionDecisionKt.parseBonusExtensionContract(z10, i13, i14, customProperties7 != null ? customProperties7.getInt(KEY_EXT_BEFORE_EXP_HRS) : 0);
        int grantedCount = BonusExtensionDecisionKt.readGrantedCount(jSONObject2, str3);
        Intrinsics.checkNotNull(currentTimerBasedOnSFResponse);
        BonusExtensionDecision bonusExtensionDecisionEvaluateBonusExtension = BonusExtensionDecisionKt.evaluateBonusExtension(bonusExtensionContract, grantedCount, j12, currentTimerBasedOnSFResponse.longValue());
        long jLongValue = (j12 - currentTimerBasedOnSFResponse.longValue()) / ((long) 1000);
        if (j12 <= currentTimerBasedOnSFResponse.longValue() && !(bonusExtensionDecisionEvaluateBonusExtension instanceof BonusExtensionDecision.ExtendFromExpired)) {
            LogUtils.d(TAG, "setupTimer: expired on render for itemId=" + item.getmId() + ", remainingSec=" + jLongValue + " — dismissing");
            if (!this.dismissEventSent) {
                this.dismissEventSent = true;
                sendCustomEvent(SFConstants.AUTO_DISMISS);
            }
            if (isAdded()) {
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        LogUtils.d(TAG, "setupTimer: timer active for itemId=" + item.getmId() + " tag=" + item.getmTag() + ", remainingSec=" + jLongValue + ", decision=" + bonusExtensionDecisionEvaluateBonusExtension);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding7 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding7 = null;
        }
        fragmentInterstitialBottomSheetBinding7.timerComposeView.setVisibility(0);
        String millisToSFDate = SFDateUtils.INSTANCE.formatMillisToSFDate(j12);
        SFJsonObject customProperties8 = item.getCustomProperties();
        if (customProperties8 == null || (string2 = customProperties8.getString(p497q7.SFMiYa.DATE_FORMAT)) == null) {
            string2 = "DD:HH:MM:SS";
        }
        String str4 = string2;
        Item.LayoutData layout = item.getLayout();
        SFJsonObject customProperties9 = item.getCustomProperties();
        boolean z11 = customProperties9 != null ? customProperties9.getBoolean("show_label") : false;
        TimerView timerView = new TimerView();
        String labelBgColor = layout != null ? layout.getLabelBgColor() : null;
        String labelColor = layout != null ? layout.getLabelColor() : null;
        CustomAction customAction = getCustomAction();
        if (!StringUtils.isEmpty(layout != null ? layout.getBgColor() : null)) {
            if (layout != null) {
                bgColor = layout.getBgColor();
            } else {
                str = null;
            }
            if (layout != null) {
                titleTextColor = layout.getTitleTextColor();
            } else {
                titleTextColor = null;
            }
            if (!StringUtils.isEmpty(titleTextColor)) {
                if (layout != null) {
                    titleTextColor2 = layout.getTitleTextColor();
                } else {
                    str2 = null;
                }
                timerView.dataBinding(labelBgColor, labelColor, z11, str4, millisToSFDate, 0, true, customAction, str, str2);
                this.timerView = timerView;
                if (bonusExtensionDecisionEvaluateBonusExtension.getShouldExtend()) {
                    wireBonusExtension(item, aAnYcstDUI84, string, str3, bonusExtensionDecisionEvaluateBonusExtension, bonusExtensionContract, currentTimerBasedOnSFResponse.longValue());
                    return;
                }
                fragmentInterstitialBottomSheetBinding2 = this.mBinding;
                if (fragmentInterstitialBottomSheetBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    fragmentInterstitialBottomSheetBinding3 = null;
                } else {
                    fragmentInterstitialBottomSheetBinding3 = fragmentInterstitialBottomSheetBinding2;
                }
                fragmentInterstitialBottomSheetBinding3.timerComposeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1336816199, true, new AnonymousClass4(item)));
            }
            titleTextColor2 = "#101010";
            str2 = titleTextColor2;
            timerView.dataBinding(labelBgColor, labelColor, z11, str4, millisToSFDate, 0, true, customAction, str, str2);
            this.timerView = timerView;
            if (bonusExtensionDecisionEvaluateBonusExtension.getShouldExtend()) {
                wireBonusExtension(item, aAnYcstDUI84, string, str3, bonusExtensionDecisionEvaluateBonusExtension, bonusExtensionContract, currentTimerBasedOnSFResponse.longValue());
                return;
            }
            fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding3 = null;
            } else {
                fragmentInterstitialBottomSheetBinding3 = fragmentInterstitialBottomSheetBinding2;
            }
            fragmentInterstitialBottomSheetBinding3.timerComposeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1336816199, true, new AnonymousClass4(item)));
        }
        bgColor = DEFAULT_DIGIT_BOX_COLOR;
        str = bgColor;
        if (layout != null) {
            titleTextColor = layout.getTitleTextColor();
        } else {
            titleTextColor = null;
        }
        if (!StringUtils.isEmpty(titleTextColor)) {
            if (layout != null) {
                titleTextColor2 = layout.getTitleTextColor();
            } else {
                str2 = null;
            }
            timerView.dataBinding(labelBgColor, labelColor, z11, str4, millisToSFDate, 0, true, customAction, str, str2);
            this.timerView = timerView;
            if (bonusExtensionDecisionEvaluateBonusExtension.getShouldExtend()) {
                wireBonusExtension(item, aAnYcstDUI84, string, str3, bonusExtensionDecisionEvaluateBonusExtension, bonusExtensionContract, currentTimerBasedOnSFResponse.longValue());
                return;
            }
            fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding3 = null;
            } else {
                fragmentInterstitialBottomSheetBinding3 = fragmentInterstitialBottomSheetBinding2;
            }
            fragmentInterstitialBottomSheetBinding3.timerComposeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1336816199, true, new AnonymousClass4(item)));
        }
        titleTextColor2 = "#101010";
        str2 = titleTextColor2;
        timerView.dataBinding(labelBgColor, labelColor, z11, str4, millisToSFDate, 0, true, customAction, str, str2);
        this.timerView = timerView;
        if (bonusExtensionDecisionEvaluateBonusExtension.getShouldExtend()) {
            wireBonusExtension(item, aAnYcstDUI84, string, str3, bonusExtensionDecisionEvaluateBonusExtension, bonusExtensionContract, currentTimerBasedOnSFResponse.longValue());
            return;
        }
        fragmentInterstitialBottomSheetBinding2 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding3 = null;
        } else {
            fragmentInterstitialBottomSheetBinding3 = fragmentInterstitialBottomSheetBinding2;
        }
        fragmentInterstitialBottomSheetBinding3.timerComposeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1336816199, true, new AnonymousClass4(item)));
    }

    private final void wireBonusExtension(Item item, C6.AAnYcst prefs, String prefKey, String itemTag, BonusExtensionDecision decision, BonusExtensionContract contract, long currentTimeMillis) {
        int grantedCount;
        Long newExpiryMillisOrNull = decision.getNewExpiryMillisOrNull();
        if (newExpiryMillisOrNull != null) {
            long jLongValue = newExpiryMillisOrNull.longValue();
            if (decision instanceof BonusExtensionDecision.ExtendAboutToExpire) {
                grantedCount = ((BonusExtensionDecision.ExtendAboutToExpire) decision).getGrantedCount();
            } else {
                if (!(decision instanceof BonusExtensionDecision.ExtendFromExpired)) {
                    if (!Intrinsics.areEqual(decision, BonusExtensionDecision.NoExtension.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
                grantedCount = ((BonusExtensionDecision.ExtendFromExpired) decision).getGrantedCount();
            }
            int i10 = grantedCount;
            boolean z10 = decision instanceof BonusExtensionDecision.ExtendFromExpired;
            Context context = getContext();
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
            long jAXYSYCVY = context != null ? IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_282828, null, getCustomAction()), false, 4, null)) : IvVqPzQ.zDWsfFRp(EXPIRING_IN_TEXT_COLOR_ARGB);
            BonusExtensionConfig bonusExtensionConfigM2087buildBonusExtensionConfigkKL39v8 = m2087buildBonusExtensionConfigkKL39v8(item, contract, i10, jLongValue, currentTimeMillis, jAXYSYCVY);
            SFJsonObject customProperties = item.getCustomProperties();
            String string = customProperties != null ? customProperties.getString("timer_text") : null;
            if (string == null) {
                string = "";
            }
            String str = string;
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding2 = null;
            }
            fragmentInterstitialBottomSheetBinding2.tvExpiresIn.setVisibility(8);
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                fragmentInterstitialBottomSheetBinding3 = null;
            }
            ViewGroup.LayoutParams layoutParams = fragmentInterstitialBottomSheetBinding3.ctaBackground.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
                FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
                if (fragmentInterstitialBottomSheetBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    fragmentInterstitialBottomSheetBinding4 = null;
                }
                fragmentInterstitialBottomSheetBinding4.ctaBackground.setLayoutParams(marginLayoutParams);
            }
            FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding5 = this.mBinding;
            if (fragmentInterstitialBottomSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding5;
            }
            fragmentInterstitialBottomSheetBinding.timerComposeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(406718438, true, new AnonymousClass2(bonusExtensionConfigM2087buildBonusExtensionConfigkKL39v8, decision, contract, this, prefs, prefKey, itemTag, i10, str, jAXYSYCVY, item, z10)));
        }
    }

    @Override // net.one97.storefront.client.internal.InterstitialFluxAction
    public void dismissISView() {
        String str;
        Item item = this.item;
        if (item != null && (str = item.getmId()) != null) {
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            boolean zAreEqual = Intrinsics.areEqual(str, companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE));
            boolean zAreEqual2 = Intrinsics.areEqual(str, companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK));
            if (zAreEqual) {
                companion.removeVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE);
            }
            if (zAreEqual2) {
                companion.removeVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK);
            }
        }
        if (!this.dismissEventSent) {
            this.dismissEventSent = true;
            sendCustomEvent(SFConstants.PDS_DISMISS);
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.dismissEventSent) {
            this.dismissEventSent = true;
            if (this.backButtonPressed) {
                sendCustomEvent(SFConstants.DEVICE_BACK_CLICKED);
            } else {
                sendCustomEvent(SFConstants.BACKDROP_CLICKED);
            }
            logDismissEvent();
        }
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(2, R.style.InterstitialBottomSheetDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = (FragmentInterstitialBottomSheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_interstitial_bottom_sheet, container, false);
        this.mBinding = fragmentInterstitialBottomSheetBinding;
        if (fragmentInterstitialBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding = null;
        }
        View root = fragmentInterstitialBottomSheetBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.fluxManager.stopSubscribe();
        TimerView timerView = this.timerView;
        if (timerView != null) {
            timerView.stopRunning();
        }
        this.timerView = null;
        M7.U080F.eszJ2B0a.n84TFkA9();
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(SFConstants.ISV_AD_ITEM) : null;
        final Item item = serializable instanceof Item ? (Item) serializable : null;
        this.item = item;
        if (item == null) {
            dismissAllowingStateLoss();
            return;
        }
        this.fluxManager.subscribe();
        checkFluxDismiss(item);
        Item item2 = this.item;
        if (item2 != null) {
            formatItem(item2);
        }
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding2 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding2 = null;
        }
        fragmentInterstitialBottomSheetBinding2.setItem(item);
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding3 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            fragmentInterstitialBottomSheetBinding3 = null;
        }
        fragmentInterstitialBottomSheetBinding3.executePendingBindings();
        setupCloseButton();
        applyPopupBgColor();
        setupHeroImage(item);
        setupName(item);
        setupSubTitle(item);
        setupArrows(item);
        setupExpiresInLabel(item);
        setupTimer(item);
        setupCtaButton(item);
        final androidx.core.view.O5Z56VT6 o5z56vt6 = new androidx.core.view.O5Z56VT6(requireContext(), new GestureDetector.SimpleOnGestureListener() { // from class: net.one97.storefront.view.fragment.InterstitialBottomSheetFragment$onViewCreated$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent e10) {
                Intrinsics.checkNotNullParameter(e10, "e");
                this.this$0.sendCustomEvent(SFConstants.INTERSTITIAL_POPUP_CLICKED);
                this.this$0.handleCtaClick(item);
                return true;
            }
        });
        FragmentInterstitialBottomSheetBinding fragmentInterstitialBottomSheetBinding4 = this.mBinding;
        if (fragmentInterstitialBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            fragmentInterstitialBottomSheetBinding = fragmentInterstitialBottomSheetBinding4;
        }
        fragmentInterstitialBottomSheetBinding.clInterstitialBs.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.storefront.view.fragment.XbU7b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return InterstitialBottomSheetFragment.onViewCreated$lambda$11(o5z56vt6, view2, motionEvent);
            }
        });
    }

    public final void setOnDismissCallback(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dismissListener = listener;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public BottomSheetDialog onCreateDialog(Bundle savedInstanceState) {
        FragmentActivity activity;
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.setCancelable(true);
        bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.storefront.view.fragment.JQAVH
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return InterstitialBottomSheetFragment.onCreateDialog$lambda$8$lambda$1(this.njNibPNp, dialogInterface, i10, keyEvent);
            }
        });
        Window window2 = bottomSheetDialog.getWindow();
        if (window2 != null && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window2.setNavigationBarColor(window.getNavigationBarColor());
            PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(window, window.getDecorView());
            Intrinsics.checkNotNullExpressionValue(pxxW8Q1AXYSYCVY, "getInsetsController(...)");
            ZIAa4n.aXYSYCVY(window2, window2.getDecorView()).zDWsfFRp(pxxW8Q1AXYSYCVY.aXYSYCVY());
        }
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.storefront.view.fragment.Lx1jI
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InterstitialBottomSheetFragment.onCreateDialog$lambda$8$lambda$7(bottomSheetDialog, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }
}
