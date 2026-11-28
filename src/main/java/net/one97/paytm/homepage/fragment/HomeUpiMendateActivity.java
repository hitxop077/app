package net.one97.paytm.homepage.fragment;

import Oa.zP.COsHXoE;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateChatPushLayoutBinding;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectLayoutBinding;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateContainerLayoutBinding;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateP2pReminderBinding;
import net.one97.paytm.landingpage.databinding.HomeUpiMandatePaymentLayoutBinding;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.repositories.RecoDismissalRepository;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.RecodismissalViewModel;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004¨\u0002©\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u00020\n2\n\u0010.\u001a\u0006\u0012\u0002\b\u00030-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\u0006J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\u0006J;\u0010;\u001a\u00020\n2\u0006\u00105\u001a\u0002042\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\n\b\u0002\u00108\u001a\u0004\u0018\u0001042\n\b\u0002\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010A\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\u0006J\u000f\u0010E\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010\u0006J\u000f\u0010F\u001a\u00020\nH\u0002¢\u0006\u0004\bF\u0010\u0006J\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\nH\u0002¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ/\u0010U\u001a\u00020K2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ'\u0010W\u001a\u00020K2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020PH\u0002¢\u0006\u0004\bW\u0010XJ1\u0010Y\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bY\u0010ZJ)\u0010[\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020PH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\nH\u0002¢\u0006\u0004\b]\u0010\u0006J\u000f\u0010^\u001a\u00020\nH\u0002¢\u0006\u0004\b^\u0010\u0006J\u000f\u0010_\u001a\u00020\nH\u0002¢\u0006\u0004\b_\u0010\u0006J\u001b\u0010a\u001a\u0004\u0018\u00010N2\b\u0010`\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\nH\u0002¢\u0006\u0004\bc\u0010\u0006J\u0017\u0010d\u001a\u00020\n2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020\n2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bf\u0010eJ9\u0010k\u001a\u00020\n2\b\u0010g\u001a\u0004\u0018\u0001092\u0006\u0010h\u001a\u00020%2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\bk\u0010lJW\u0010p\u001a\"\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010n0mj\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010n`o2\b\u0010g\u001a\u0004\u0018\u0001092\u0006\u0010h\u001a\u00020%2\b\u0010i\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\nH\u0002¢\u0006\u0004\br\u0010\u0006J\u0017\u0010t\u001a\u00020\n2\u0006\u0010s\u001a\u00020%H\u0002¢\u0006\u0004\bt\u0010(J+\u0010x\u001a\u00020\n2\u0006\u0010u\u001a\u00020\u00172\u0006\u0010v\u001a\u00020P2\n\b\u0002\u0010w\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bx\u0010yJ!\u0010z\u001a\u00020\n2\u0006\u0010u\u001a\u00020\u00172\b\u0010g\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bz\u0010{J\u0019\u0010|\u001a\u00020\n2\b\u0010g\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b|\u0010}J3\u0010\u0081\u0001\u001a\u00020\n2\u0006\u0010~\u001a\u0002062\u0006\u0010g\u001a\u0002092\u0006\u0010\u007f\u001a\u0002062\u0007\u0010\u0080\u0001\u001a\u00020%H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J1\u0010\u0086\u0001\u001a\u00020\n2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010%2\u0006\u0010~\u001a\u000206H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0018\u0010\u0088\u0001\u001a\u00020\n2\u0006\u0010T\u001a\u00020S¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J$\u0010\u008a\u0001\u001a\u00020\n2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010w\u001a\u0004\u0018\u000109¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001e\u0010\u008e\u0001\u001a\u00020\n2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0014¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\n2\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u000f\u0010\u0094\u0001\u001a\u00020\n¢\u0006\u0005\b\u0094\u0001\u0010\u0006J(\u0010\u0095\u0001\u001a\u00020\n2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010P2\n\b\u0002\u0010w\u001a\u0004\u0018\u000109¢\u0006\u0006\b\u0095\u0001\u0010\u008b\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\n¢\u0006\u0005\b\u0096\u0001\u0010\u0006J\u000f\u0010\u0097\u0001\u001a\u00020\n¢\u0006\u0005\b\u0097\u0001\u0010\u0006J\u000f\u0010\u0098\u0001\u001a\u00020\n¢\u0006\u0005\b\u0098\u0001\u0010\u0006J\u001c\u0010\u009b\u0001\u001a\u00020\n2\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0014¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J0\u0010¡\u0001\u001a\u00020\n2\u0007\u0010\u009d\u0001\u001a\u00020 2\u0007\u0010\u009e\u0001\u001a\u00020 2\n\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u0001H\u0014¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0012\u0010£\u0001\u001a\u00020%H\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001c\u0010¦\u0001\u001a\u00020\n2\t\u0010¥\u0001\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0005\b¦\u0001\u0010(J\u0011\u0010§\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\b§\u0001\u0010\u0006J\u0011\u0010¨\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\b¨\u0001\u0010\u0006J\u0011\u0010©\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\b©\u0001\u0010\u0006J\u001c\u0010«\u0001\u001a\u00020\n2\b\u0010ª\u0001\u001a\u00030\u009f\u0001H\u0014¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0017\u0010\u00ad\u0001\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0005\b\u00ad\u0001\u0010\u0011J\"\u0010®\u0001\u001a\u00020\n2\u0006\u0010Q\u001a\u00020P2\b\u0010g\u001a\u0004\u0018\u000109¢\u0006\u0006\b®\u0001\u0010¯\u0001J\"\u0010°\u0001\u001a\u00020\n2\u0006\u0010Q\u001a\u00020P2\b\u0010g\u001a\u0004\u0018\u000109¢\u0006\u0006\b°\u0001\u0010¯\u0001J\u0011\u0010±\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b±\u0001\u0010\u0006J\u0017\u0010²\u0001\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0005\b²\u0001\u0010\u0011J\u0017\u0010³\u0001\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0005\b³\u0001\u0010\u0011J\u0017\u0010´\u0001\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0005\b´\u0001\u0010\u0011J\u0017\u0010µ\u0001\u001a\u00020\n2\u0006\u0010g\u001a\u000209¢\u0006\u0005\bµ\u0001\u0010}J\u0011\u0010¶\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b¶\u0001\u0010\u0006J\u001a\u0010·\u0001\u001a\u00020%2\b\u0010g\u001a\u0004\u0018\u000109¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001a\u0010¹\u0001\u001a\u00020%2\b\u0010g\u001a\u0004\u0018\u000109¢\u0006\u0006\b¹\u0001\u0010¸\u0001J\u0011\u0010º\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\bº\u0001\u0010\u0006J\u000f\u0010»\u0001\u001a\u00020\n¢\u0006\u0005\b»\u0001\u0010\u0006R\u0017\u0010¾\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001a\u0010g\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010É\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R.\u0010Ô\u0001\u001a\b0%¢\u0006\u0003\bÐ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÑ\u0001\u0010½\u0001\u001a\u0006\bÒ\u0001\u0010¤\u0001\"\u0005\bÓ\u0001\u0010(R\u001a\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010Ú\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010×\u0001R\u001a\u0010Ü\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010×\u0001R\u001a\u0010Þ\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010×\u0001R\u0017\u0010à\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bß\u0001\u0010½\u0001R\u0017\u0010â\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bá\u0001\u0010½\u0001R\u0019\u0010å\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0017\u0010ç\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bæ\u0001\u0010½\u0001R\u0017\u0010é\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bè\u0001\u0010½\u0001R\u0017\u0010ë\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bê\u0001\u0010½\u0001R\u0017\u0010í\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bì\u0001\u0010½\u0001R\u0017\u0010ï\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bî\u0001\u0010½\u0001R\u0017\u0010ñ\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bð\u0001\u0010½\u0001R\u0017\u0010ó\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bò\u0001\u0010½\u0001R\u0017\u0010õ\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bô\u0001\u0010½\u0001R\u0017\u0010÷\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bö\u0001\u0010½\u0001R\u0017\u0010ù\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bø\u0001\u0010½\u0001R\u0018\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010½\u0001R\u0017\u0010ý\u0001\u001a\u00020\u00078\u0002X\u0082D¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0017\u0010ÿ\u0001\u001a\u00020\u00078\u0002X\u0082D¢\u0006\b\n\u0006\bþ\u0001\u0010ü\u0001R\u0019\u0010\u0081\u0002\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010ä\u0001R\u0019\u0010\u0083\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ü\u0001R\u0017\u0010\u0085\u0002\u001a\u00020\u00078\u0002X\u0082D¢\u0006\b\n\u0006\b\u0084\u0002\u0010ü\u0001R \u0010\u008a\u0002\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R!\u0010\u008f\u0002\u001a\u00030\u008b\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008c\u0002\u0010\u0087\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0018\u0010\u0093\u0002\u001a\u00030\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u001c\u0010\u0097\u0002\u001a\u00070\u0094\u0002R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R\u001a\u0010\u009b\u0002\u001a\u00030\u0098\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R \u0010\u009f\u0002\u001a\t\u0012\u0004\u0012\u0002090\u009c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u0019\u0010¡\u0002\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010ä\u0001R\u0019\u0010£\u0002\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010ä\u0001R\u001f\u0010§\u0002\u001a\n\u0012\u0005\u0012\u00030¥\u00020¤\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0002\u0010\u009e\u0002¨\u0006ª\u0002"}, d2 = {"Lnet/one97/paytm/homepage/fragment/HomeUpiMendateActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytm/eventflux/sdk/JQAVH;", "Lid/N1vNRFSd;", "Lhg/MY3jR;", "<init>", "()V", "", "idA9qq", "()Ljava/lang/Long;", "", "nQhc4EwB", "gYrer6", "oTNo2", "Landroid/view/View;", SFConstants.VIEW, "lF33E", "(Landroid/view/View;)V", "awwDYus", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateChatPushLayoutBinding;", "viewGroup", "ncaY0ovd", "(Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateChatPushLayoutBinding;)V", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateCollectLayoutBinding;", "kizXFy", "(Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateCollectLayoutBinding;)V", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandatePaymentLayoutBinding;", "nZA6mbkU", "(Lnet/one97/paytm/landingpage/databinding/HomeUpiMandatePaymentLayoutBinding;)V", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateP2pReminderBinding;", "eKMa02P", "(Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateP2pReminderBinding;)V", "", "startColorInt", "endColorInt", "aDAs2Wj", "(Landroid/view/View;II)V", "", "storefrontUiType", "oXeC8", "(Ljava/lang/String;)V", "Ljava/io/Serializable;", "model", "qH1ZRC", "(Ljava/io/Serializable;)V", "Ljava/util/ArrayList;", "list", "k5jtefQd", "(Ljava/util/ArrayList;)V", "mOqPmzTu", "ngYtJ1cC", "hbAvDA5", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/TextView;", "initialsTextView", "logoIcon", "Lnet/one97/storefront/modal/sfcommon/Item;", "collectItem", "ymaVJO", "(Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/ImageView;Lnet/one97/storefront/modal/sfcommon/Item;)V", "Lcom/paytm/eventflux/sdk/HicDZW;", "sfEventType", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "eventModel", "k1LND7E1", "(Lcom/paytm/eventflux/sdk/HicDZW;Lcom/paytm/eventflux/sdk/GU39Hcg;)V", "mEx3H", "dtqdTx", "b1ifR025", "jLPNJQ", "Landroid/view/animation/Animation;", "e6J7pX", "()Landroid/view/animation/Animation;", "uvpAZ", "Landroid/view/animation/AnimationSet;", "fUgw8K", "()Landroid/view/animation/AnimationSet;", "LNd/Lx1jI;", "target", "", "first", "shouldDismiss", "Landroidx/constraintlayout/widget/ConstraintLayout;", "popupRoot", "fNlKEW8", "(LNd/Lx1jI;ZZLandroidx/constraintlayout/widget/ConstraintLayout;)Landroid/view/animation/AnimationSet;", "catQJwg", "(LNd/Lx1jI;ZZ)Landroid/view/animation/AnimationSet;", "d2pAT", "(LNd/Lx1jI;ZZLandroidx/constraintlayout/widget/ConstraintLayout;)V", "x1WJE9FH", "(LNd/Lx1jI;ZZ)V", "qOG2riO", "kZTVc", "pnM8H", "txnId", "z8FYmQ", "(Ljava/lang/String;)LNd/Lx1jI;", "pShAnnp", "yfybksym", "(Z)V", "showLoader", TooltipItemAddressModel.TYPE_ITEM, "eventAction", "eventLabel", "eventLabel3", "zQo6G", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "vuQglJb", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;", "l67YuttP", "msg", "loUCr", "binding", "shouldEnable", "localItem", "zHXKq7", "(Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateCollectLayoutBinding;ZLnet/one97/storefront/modal/sfcommon/Item;)V", "a3NdtE", "(Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateCollectLayoutBinding;Lnet/one97/storefront/modal/sfcommon/Item;)V", "fuOP47Cb", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "textView", "invisibleTv", "text", "pJRO5", "(Landroid/widget/TextView;Lnet/one97/storefront/modal/sfcommon/Item;Landroid/widget/TextView;Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "preCalculatedText", "rVUZ0kT", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Landroid/widget/TextView;)V", "wPmIc", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "dxmdhl6", "(Ljava/lang/Boolean;Lnet/one97/storefront/modal/sfcommon/Item;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/storefront/modal/reco/DismissRecoAction;", "dismissAction", "ut8kMkOs", "(Lnet/one97/storefront/modal/reco/DismissRecoAction;)V", "rezJjFJo", "bHQIPFRl", "xcLzV", "dJso1", "sKXAQ1t", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "getPublisherName", "()Ljava/lang/String;", "homeMetaData", "n9X1Hwmn", "onResume", "onPause", "onDestroy", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "dontInteractOnClick", "rnrPz2FW", "(ZLnet/one97/storefront/modal/sfcommon/Item;)V", "wF4dOnYr", "onBackPressed", "chatPushPaymentButtonClicked", "p2PNotificationButtonClicked", "paymentNotificationButtonClicked", "ekiPo", "hFmLjv", "cVesuPTl", "(Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/String;", "aYNvW", "finish", "jbJcSKo", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "vo5p9AUA", "Ljava/lang/Boolean;", "isClickInProgress", "gmzPK", "Lnet/one97/storefront/modal/sfcommon/Item;", "zYD7SXW6", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateCollectLayoutBinding;", "collectBinding", "xINpNt2d", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandatePaymentLayoutBinding;", "paymentBinding", "fdmP9GD", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateP2pReminderBinding;", "p2pBinding", "vskcqLTQ", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateChatPushLayoutBinding;", "chatPushBinding", "Lorg/jetbrains/annotations/NotNull;", "pz7TsV", "getPopUpType", "setPopUpType", "popUpType", "", "dNE3s", "F", "entryPivotX", "i2VlO", "entryPivotY", "zigsCJW", "exitPivotX", "ca3iT", "exitPivotY", "bBHqyf", "REMINDER_POPUP_CLOSED", "xnFvJEz", "REMINDER_CLOSED", "cOkM2", "Z", "notifyHomepageForPopupDismiss", "sRtu3PUY", "REMINDER_PAY_CLICKED", "ytgMq", "REMINDER_POPUP_ACTION", "lw3QOa", "REMINDER_POPUP_PAY", "qLTwSRg", "PAYMENT_NOTIFICATION_VIEW_DETAILS", "kEFka3", "REMINDER_DECLINED", "nhkrxQ", "REMINDER_BLOCKED", "gzG2nSGx", "PAYMENT_COLLECT_NOTIFICATION", "aunfN", "NEW_ITEM", "lxTJQA", "BILL_REMINDER_COLLAPSED_POPUP_CLICKED", "c7YX1WU9", "RECHARGE_REMINDER_POPUP_SHOWED", "unpHX", "jac3rpKK", "J", "ANIMATION_DELAY", "egwiL", "COLLECT_REQUEST_CLOSE_ANIMATION_DELAY", "hPPIn", "shouldEnableCrossButton", "tEbMphw", "dismissTime", "vzUOf", "AUTO_DISMISS_DEFAULT_TIME", "tsE7SX", "Lkotlin/Lazy;", "fl0uGCpi", "()J", "AUTO_DISMISS_TIMER", "LJn/MY3jR;", "rNBr2J6", "pWVfDNv", "()LJn/MY3jR;", "fluxManager", "Landroid/os/Handler;", "gWHlGdCk", "Landroid/os/Handler;", "autoDismissHandler", "Lnet/one97/paytm/homepage/fragment/HomeUpiMendateActivity$AAnYcst;", "mmRtg", "Lnet/one97/paytm/homepage/fragment/HomeUpiMendateActivity$AAnYcst;", "autoDismissRunnable", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateContainerLayoutBinding;", "iAc5tE", "Lnet/one97/paytm/landingpage/databinding/HomeUpiMandateContainerLayoutBinding;", "containerBinding", "", "jjhZYMmG", "Ljava/util/List;", "popupItems", "xDFeab8G", "firstCollectRequestLaunch", "kTQyJgB", "firstAnimationPlayed", "", "Lnet/one97/paytm/eventflux/EventType;", "qfNLGfG", "pubEventTypes", "AAnYcst", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeUpiMendateActivity extends PaytmActivity implements com.paytm.eventflux.sdk.JQAVH, p259id.N1vNRFSd, p231hg.MY3jR {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public HomeUpiMandateP2pReminderBinding p2pBinding;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Item item;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public HomeUpiMandateContainerLayoutBinding containerBinding;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public boolean firstAnimationPlayed;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Boolean isClickInProgress;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public HomeUpiMandateChatPushLayoutBinding chatPushBinding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public HomeUpiMandatePaymentLayoutBinding paymentBinding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public HomeUpiMandateCollectLayoutBinding collectBinding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "HomeUpiMendateActivity";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String popUpType = "chat_push";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public float entryPivotX = 0.5f;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float entryPivotY = 0.5f;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public float exitPivotX = 0.5f;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public float exitPivotY = 0.5f;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final String REMINDER_POPUP_CLOSED = "reminder_popup_closed";

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final String REMINDER_CLOSED = "reminder_closed";

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean notifyHomepageForPopupDismiss = true;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final String REMINDER_PAY_CLICKED = "reminder_pay_clicked";

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final String REMINDER_POPUP_ACTION = "reminder_popup_action";

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final String REMINDER_POPUP_PAY = "reminder_popup_pay";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final String PAYMENT_NOTIFICATION_VIEW_DETAILS = "payment_notif_view_details";

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final String REMINDER_DECLINED = "reminder_declined";

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final String REMINDER_BLOCKED = "reminder_blocked";

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final String PAYMENT_COLLECT_NOTIFICATION = "payment_collect_notification";

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final String NEW_ITEM = "new_item";

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final String BILL_REMINDER_COLLAPSED_POPUP_CLICKED = "bill_reminder_collapsed_popup_clicked";

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final String RECHARGE_REMINDER_POPUP_SHOWED = "recharge_reminder_popup_showed";

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public String storefrontUiType = "v2";

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final long ANIMATION_DELAY = 500;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final long COLLECT_REQUEST_CLOSE_ANIMATION_DELAY = 300;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean shouldEnableCrossButton = true;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public long dismissTime = -1;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final long AUTO_DISMISS_DEFAULT_TIME = 4000;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Lazy AUTO_DISMISS_TIMER = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.fragment.IMpOqqn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(HomeUpiMendateActivity.gWHlGdCk(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy fluxManager = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.fragment.PGzD6265
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeUpiMendateActivity.lCjgB6Qn(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final Handler autoDismissHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final AAnYcst autoDismissRunnable = new AAnYcst();

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public List popupItems = new ArrayList();

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean firstCollectRequestLaunch = true;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final List pubEventTypes = CollectionsKt.listOf((Object[]) new EventType[]{EventType.STOREFRONT_EVENT, EventType.HOME_EVENT});

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Runnable {
        public String njNibPNp;
        public final Set vo5p9AUA = new LinkedHashSet();

        public AAnYcst() {
        }

        public final void eszJ2B0a(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String lowerCase;
            Set set = this.vo5p9AUA;
            String str = this.njNibPNp;
            HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding = null;
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (!CollectionsKt.contains(set, lowerCase)) {
                HomeUpiMendateActivity.this.pShAnnp();
                return;
            }
            HomeUpiMendateActivity homeUpiMendateActivity = HomeUpiMendateActivity.this;
            HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding2 = homeUpiMendateActivity.chatPushBinding;
            if (homeUpiMandateChatPushLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            } else {
                homeUpiMandateChatPushLayoutBinding = homeUpiMandateChatPushLayoutBinding2;
            }
            ConstraintLayout popUpActivityLayout = homeUpiMandateChatPushLayoutBinding.popUpActivityLayout;
            Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
            homeUpiMendateActivity.wPmIc(popUpActivityLayout);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(view, info);
            info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            info.setClickable(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements IVerticalCallbackListener {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ Item eLbhX59K;

        public LNd998w(boolean z10, Item item) {
            this.aXYSYCVY = z10;
            this.eLbhX59K = item;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            HomeUpiMendateActivity.this.isClickInProgress = Boolean.FALSE;
            HomeUpiMendateActivity.this.yfybksym(this.aXYSYCVY);
            HomeUpiMendateActivity.this.loUCr("onError called for clicks from MT");
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onSuccess(Object data) {
            Intrinsics.checkNotNullParameter(data, "data");
            HomeUpiMendateActivity.this.isClickInProgress = Boolean.FALSE;
            HomeUpiMendateActivity.this.loUCr("onSuccess called for clicks from MT");
            HomeUpiMendateActivity.this.dxmdhl6(Boolean.valueOf(this.aXYSYCVY), this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ImageSpan {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Drawable drawable) {
            super(drawable);
            Intrinsics.checkNotNullParameter(drawable, "drawable");
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(paint, "paint");
            Drawable drawable = getDrawable();
            canvas.save();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            canvas.translate(f10, i13 + fontMetricsInt.ascent + (((fontMetricsInt.descent - fontMetricsInt.ascent) - drawable.getBounds().height()) / 2));
            drawable.draw(canvas);
            canvas.restore();
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            Rect bounds = getDrawable().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int iHeight = bounds.height();
                int i12 = fontMetricsInt2.descent;
                int i13 = fontMetricsInt2.ascent;
                int i14 = ((i12 - i13) - iHeight) / 2;
                fontMetricsInt.ascent = i13 + i14;
                fontMetricsInt.descent = i12 - i14;
                fontMetricsInt.top = fontMetricsInt2.top + i14;
                fontMetricsInt.bottom = fontMetricsInt2.bottom - i14;
            }
            return bounds.right;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeUpiMendateActivity.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HomeUpiMendateActivity.this.shouldEnableCrossButton = p740yc.RFQ3AA8.aXYSYCVY().sMxPLer(HomeUpiMendateActivity.this, "hm_v1_cross_enable", true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ HomeUpiMendateActivity aXYSYCVY;
        public final /* synthetic */ Ref.BooleanRef eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ TextView ivfTYNl;
        public final /* synthetic */ Ref.ObjectRef zDWsfFRp;

        public RFQ3AA8(Ref.ObjectRef objectRef, HomeUpiMendateActivity homeUpiMendateActivity, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef2, TextView textView) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = homeUpiMendateActivity;
            this.eLbhX59K = booleanRef;
            this.zDWsfFRp = objectRef2;
            this.ivfTYNl = textView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            T t10;
            Objects.toString(lNd998w);
            Ref.ObjectRef objectRef = this.eszJ2B0a;
            objectRef.element = drawable;
            HomeUpiMendateActivity homeUpiMendateActivity = this.aXYSYCVY;
            Ref.BooleanRef booleanRef = this.eLbhX59K;
            Ref.ObjectRef objectRef2 = this.zDWsfFRp;
            TextView textView = this.ivfTYNl;
            synchronized (homeUpiMendateActivity) {
                try {
                    if (!booleanRef.element && (t10 = objectRef2.element) != 0 && objectRef.element != 0) {
                        booleanRef.element = true;
                        Objects.toString(t10);
                        homeUpiMendateActivity.rVUZ0kT((Drawable) objectRef.element, (String) objectRef2.element, textView);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            if (exc != null) {
                exc.getLocalizedMessage();
            }
        }
    }

    public static final void bPMWP(HomeUpiMendateActivity homeUpiMendateActivity, View view) {
        SFJsonObject customProperties;
        SFJsonObject customProperties2;
        SFJsonObject customProperties3;
        SFJsonObject customProperties4;
        Item item = homeUpiMendateActivity.item;
        Object obj = null;
        if (((item == null || (customProperties4 = item.getCustomProperties()) == null) ? null : customProperties4.get((Object) "cta_text")) != null) {
            Item item2 = homeUpiMendateActivity.item;
            if (((item2 == null || (customProperties3 = item2.getCustomProperties()) == null) ? null : customProperties3.get((Object) SFConstants.CTA_URL)) != null) {
                p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
                Item item3 = homeUpiMendateActivity.item;
                mY3jRAXYSYCVY.checkDeepLinking(homeUpiMendateActivity, String.valueOf((item3 == null || (customProperties2 = item3.getCustomProperties()) == null) ? null : customProperties2.get((Object) SFConstants.CTA_URL)));
                Item item4 = homeUpiMendateActivity.item;
                if (item4 != null && (customProperties = item4.getCustomProperties()) != null) {
                    obj = customProperties.get("cta_text");
                }
                homeUpiMendateActivity.zQo6G(item4, "p2p_reminder_action", String.valueOf(obj), SFConstants.P2P_REMINDER);
                homeUpiMendateActivity.loUCr("paymentNotificationButtonClicked , closing popup");
                homeUpiMendateActivity.pShAnnp();
            }
        }
    }

    private final void dtqdTx() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    public static final void eYV4OT(HomeUpiMendateActivity homeUpiMendateActivity, View view) {
        homeUpiMendateActivity.bHQIPFRl(Boolean.TRUE, homeUpiMendateActivity.item);
    }

    public static final long gWHlGdCk(HomeUpiMendateActivity homeUpiMendateActivity) {
        Long lValueOf = Long.valueOf(homeUpiMendateActivity.dismissTime * ((long) 1000));
        if (homeUpiMendateActivity.dismissTime <= 0) {
            lValueOf = homeUpiMendateActivity.idA9qq();
            LogUtils.d(homeUpiMendateActivity.TAG, "AUTO_DISMISS_TIMER : picking from debug settings if possible " + lValueOf + ", " + homeUpiMendateActivity.dismissTime + " is time from BE");
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(homeUpiMendateActivity.AUTO_DISMISS_DEFAULT_TIME);
            LogUtils.d(homeUpiMendateActivity.TAG, "AUTO_DISMISS_TIMER : " + lValueOf + ", " + homeUpiMendateActivity.dismissTime + " is time from BE");
        }
        return lValueOf.longValue();
    }

    public static /* synthetic */ void h8vFiYqL(HomeUpiMendateActivity homeUpiMendateActivity, ImageView imageView, TextView textView, ImageView imageView2, Item item, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            textView = null;
        }
        if ((i10 & 4) != 0) {
            imageView2 = null;
        }
        if ((i10 & 8) != 0) {
            item = null;
        }
        homeUpiMendateActivity.ymaVJO(imageView, textView, imageView2, item);
    }

    public static final Unit j22Ow9vN() {
        return Unit.INSTANCE;
    }

    public static final void jMJwZ(HomeUpiMendateActivity homeUpiMendateActivity) {
        homeUpiMendateActivity.pnM8H();
        homeUpiMendateActivity.finish();
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                homeUpiMendateActivity.overrideActivityTransition(1, 0, 0);
            } else {
                homeUpiMendateActivity.overridePendingTransition(0, 0);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void jm5yZfKh(HomeUpiMendateActivity homeUpiMendateActivity, View view) {
        homeUpiMendateActivity.nQhc4EwB();
    }

    public static final void jpIDt(HomeUpiMendateActivity homeUpiMendateActivity) {
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = homeUpiMendateActivity.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        homeUpiMandateContainerLayoutBinding.secondPopup.getRoot().setVisibility(0);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding3;
        }
        homeUpiMandateContainerLayoutBinding2.secondPopup.getRoot().startAnimation(homeUpiMendateActivity.e6J7pX());
        homeUpiMendateActivity.firstAnimationPlayed = true;
        homeUpiMendateActivity.firstCollectRequestLaunch = false;
    }

    public static final Jn.MY3jR lCjgB6Qn(HomeUpiMendateActivity homeUpiMendateActivity) {
        return new Jn.MY3jR(homeUpiMendateActivity);
    }

    private final void mEx3H() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void oBgel(final HomeUpiMendateActivity homeUpiMendateActivity, Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2) {
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = homeUpiMendateActivity.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        homeUpiMandateContainerLayoutBinding.firstPopup.getRoot().setVisibility(8);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding3 = null;
        }
        homeUpiMandateContainerLayoutBinding3.emptyView.setVisibility(0);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding4 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding4;
        }
        HomeUpiMandateCollectLayoutBinding secondPopup = homeUpiMandateContainerLayoutBinding2.secondPopup;
        Intrinsics.checkNotNullExpressionValue(secondPopup, "secondPopup");
        homeUpiMendateActivity.zHXKq7(secondPopup, true, (Item) objectRef.element);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                HomeUpiMendateActivity.zECWbFJ(this.njNibPNp, objectRef2);
            }
        }, 300L);
    }

    public static final void oXxpXY(HomeUpiMendateActivity homeUpiMendateActivity) {
        homeUpiMendateActivity.pShAnnp();
    }

    private final Jn.MY3jR pWVfDNv() {
        return (Jn.MY3jR) this.fluxManager.getValue();
    }

    public static final void qg4zObi(HomeUpiMendateActivity homeUpiMendateActivity, View view) {
        homeUpiMendateActivity.gYrer6();
    }

    public static final Unit rpQQ1bZ() {
        return Unit.INSTANCE;
    }

    private final void showLoader(boolean first) {
        HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding;
        loUCr("showLoader");
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = null;
        if (first) {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            } else {
                homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding2;
            }
            homeUpiMandateCollectLayoutBinding = homeUpiMandateContainerLayoutBinding.firstPopup;
        } else {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            } else {
                homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding3;
            }
            homeUpiMandateCollectLayoutBinding = homeUpiMandateContainerLayoutBinding.secondPopup;
        }
        Intrinsics.checkNotNull(homeUpiMandateCollectLayoutBinding);
        homeUpiMandateCollectLayoutBinding.paymentButton.setVisibility(4);
        homeUpiMandateCollectLayoutBinding.dismissButton.setVisibility(4);
        homeUpiMandateCollectLayoutBinding.buttonLoader.setVisibility(0);
        homeUpiMandateCollectLayoutBinding.buttonLoader.playAnimation();
    }

    public static final boolean sxFvHXY(HomeUpiMendateActivity homeUpiMendateActivity, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            homeUpiMendateActivity.xcLzV();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t6vEnjR(HomeUpiMendateActivity homeUpiMendateActivity, String str, Ref.ObjectRef objectRef, TextView textView, TextView textView2, int i10, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef) {
        String strSubstring;
        T t10;
        T t11;
        String strSubstring2;
        String str2 = homeUpiMendateActivity.TAG;
        try {
            if (str.length() > 0) {
                int lineCount = textView.getLineCount();
                if (lineCount == 1 || lineCount == 2) {
                    textView2.setMaxLines(i10);
                    int iMax = Math.max(0, str.length() - 3);
                    if (iMax > 0) {
                        strSubstring = str.substring(0, iMax);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = str;
                    }
                    t10 = strSubstring + "  ";
                } else {
                    textView2.setMaxLines(i10);
                    int lineVisibleEnd = textView.getLayout().getLineVisibleEnd(i10 - 1);
                    textView2.setMaxLines(i10);
                    int iMin = Math.min(lineVisibleEnd, str.length());
                    if (iMin > 0) {
                        strSubstring2 = str.substring(0, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    } else {
                        strSubstring2 = str;
                    }
                    int iMax2 = Math.max(0, strSubstring2.length() - 7);
                    if (iMax2 <= 0 || strSubstring2.length() <= 7) {
                        t10 = strSubstring2 + "  ";
                    } else {
                        String strSubstring3 = strSubstring2.substring(0, iMax2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        t10 = strSubstring3 + p497q7.SFMiYa.ELLIPSIZE + "  ";
                    }
                }
                objectRef.element = t10;
                if (objectRef2.element == 0) {
                    textView2.setText((CharSequence) objectRef.element);
                    return;
                }
                synchronized (homeUpiMendateActivity) {
                    try {
                        if (booleanRef.element || (t11 = objectRef.element) == 0 || objectRef2.element == 0) {
                            Objects.toString(objectRef.element);
                        } else {
                            booleanRef.element = true;
                            Objects.toString(t11);
                            homeUpiMendateActivity.rVUZ0kT((Drawable) objectRef2.element, (String) objectRef.element, textView2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Exception unused) {
            textView2.setText(str);
        }
    }

    public static final void tGEOvI2(HomeUpiMendateActivity homeUpiMendateActivity) {
        homeUpiMendateActivity.oTNo2();
    }

    public static final void v5dmPkk(HomeUpiMendateActivity homeUpiMendateActivity, Ref.ObjectRef objectRef) {
        Item item = (Item) CollectionsKt.getOrNull(homeUpiMendateActivity.popupItems, 0);
        Item item2 = (Item) CollectionsKt.getOrNull(homeUpiMendateActivity.popupItems, 1);
        if (item != null && Intrinsics.areEqual(item.getmTag(), objectRef.element)) {
            homeUpiMendateActivity.dxmdhl6(Boolean.TRUE, item);
        } else if (item2 != null && Intrinsics.areEqual(item2.getmTag(), objectRef.element)) {
            homeUpiMendateActivity.dxmdhl6(Boolean.FALSE, item2);
        }
        homeUpiMendateActivity.isClickInProgress = Boolean.FALSE;
    }

    public static final void v8p4FNN(HomeUpiMendateActivity homeUpiMendateActivity) {
        homeUpiMendateActivity.pnM8H();
        homeUpiMendateActivity.finish();
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                homeUpiMendateActivity.overrideActivityTransition(1, 0, 0);
            } else {
                homeUpiMendateActivity.overridePendingTransition(0, 0);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void verQq(HomeUpiMendateActivity homeUpiMendateActivity) {
        homeUpiMendateActivity.firstAnimationPlayed = true;
        homeUpiMendateActivity.loUCr("setupPopups() onAnimationEnd : second popup visible to : " + homeUpiMendateActivity.firstCollectRequestLaunch);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = homeUpiMendateActivity.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        homeUpiMandateContainerLayoutBinding.secondPopup.getRoot().setVisibility(0);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding3 = null;
        }
        homeUpiMandateContainerLayoutBinding3.secondPopup.popUpActivityLayout.setVisibility(0);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding4 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding4;
        }
        homeUpiMandateContainerLayoutBinding2.secondPopup.getRoot().startAnimation(homeUpiMendateActivity.e6J7pX());
    }

    public static final void y2LsG(HomeUpiMendateActivity homeUpiMendateActivity, View view) {
        homeUpiMendateActivity.bHQIPFRl(Boolean.TRUE, homeUpiMendateActivity.item);
    }

    public static /* synthetic */ void yhZm6(HomeUpiMendateActivity homeUpiMendateActivity, Item item, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        homeUpiMendateActivity.zQo6G(item, str, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void zECWbFJ(HomeUpiMendateActivity homeUpiMendateActivity, Ref.ObjectRef objectRef) {
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = homeUpiMendateActivity.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        homeUpiMandateContainerLayoutBinding.firstPopup.getRoot().setVisibility(0);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding3 = null;
        }
        homeUpiMandateContainerLayoutBinding3.emptyView.setVisibility(8);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding4 = homeUpiMendateActivity.containerBinding;
        if (homeUpiMandateContainerLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding4;
        }
        HomeUpiMandateCollectLayoutBinding firstPopup = homeUpiMandateContainerLayoutBinding2.firstPopup;
        Intrinsics.checkNotNullExpressionValue(firstPopup, "firstPopup");
        homeUpiMendateActivity.zHXKq7(firstPopup, true, (Item) objectRef.element);
        homeUpiMendateActivity.oTNo2();
    }

    public final void a3NdtE(HomeUpiMandateCollectLayoutBinding binding, Item item) {
        String string;
        String str;
        String str2;
        CharSequence text;
        String string2;
        String str3;
        CharSequence text2;
        HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding = null;
        String str4 = "";
        if (item == null || !item.isMore()) {
            String str5 = item != null ? item.getmTitle() : null;
            loUCr("handlePositionBasedAccessibility : Small on " + binding + " and " + str5 + " and binding.first is " + binding.getFirst() + " and and binding.item is " + binding.getItem());
            ConstraintLayout constraintLayout = binding.popUpActivityLayout;
            if (!Intrinsics.areEqual(binding.getFirst(), Boolean.FALSE) || (text = binding.newLabel.getText()) == null || (string = text.toString()) == null) {
                string = " ";
            }
            if (item == null || (str = item.getmTitle()) == null) {
                str = "";
            }
            if (item != null && (str2 = item.getmName()) != null) {
                str4 = str2;
            }
            constraintLayout.setContentDescription(string + str + " " + str4);
        } else {
            String str6 = item != null ? item.getmTitle() : null;
            loUCr("handlePositionBasedAccessibility : Big on " + binding + " and " + str6 + " and binding.first is " + binding.getFirst() + " and and binding.item is " + binding.getItem());
            ConstraintLayout constraintLayout2 = binding.popUpActivityLayout;
            if (!Intrinsics.areEqual(binding.getFirst(), Boolean.FALSE) || (text2 = binding.newLabel.getText()) == null || (string2 = text2.toString()) == null) {
                string2 = " ";
            }
            if (item == null || (str3 = item.getmTitle()) == null) {
                str3 = "";
            }
            String str7 = item.getmName();
            if (str7 == null) {
                str7 = "";
            }
            String actualPrice = item.getActualPrice();
            if (actualPrice == null) {
                actualPrice = "";
            }
            String offerPrice = item.getOfferPrice();
            if (offerPrice == null) {
                offerPrice = "";
            }
            String itemSubtitle = item.getItemSubtitle();
            if (itemSubtitle == null) {
                itemSubtitle = "";
            }
            String longSubtitle = item.getLongSubtitle();
            constraintLayout2.setContentDescription(string2 + str3 + " " + str7 + " " + actualPrice + " " + offerPrice + " " + itemSubtitle + " " + (longSubtitle != null ? longSubtitle : ""));
        }
        HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding2 = this.collectBinding;
        if (homeUpiMandateCollectLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectBinding");
        } else {
            homeUpiMandateCollectLayoutBinding = homeUpiMandateCollectLayoutBinding2;
        }
        ConstraintLayout popUpActivityLayout = homeUpiMandateCollectLayoutBinding.popUpActivityLayout;
        Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
        lF33E(popUpActivityLayout);
    }

    public final void aDAs2Wj(View view, int startColorInt, int endColorInt) {
        float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(24);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{startColorInt, endColorInt});
        gradientDrawable.setCornerRadius(fOsx7Pl0E);
        view.setBackground(gradientDrawable);
    }

    public final String aYNvW(Item item) {
        SFJsonObject customProperties;
        if (item != null) {
            try {
                customProperties = item.getCustomProperties();
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else {
            customProperties = null;
        }
        if (customProperties != null && !customProperties.isEmpty()) {
            String strOptString = new JSONObject(customProperties).optString("bill_due", "");
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        }
        return "";
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(p740yc.RFQ3AA8.aXYSYCVY().attachBaseContext(newBase));
    }

    public final void awwDYus() {
        String str = this.popUpType;
        int iHashCode = str.hashCode();
        HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding = null;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = null;
        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding = null;
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding = null;
        if (iHashCode != -68698650) {
            if (iHashCode != 956347043) {
                if (iHashCode == 1667427594 && str.equals(SFConstants.COLLECT)) {
                    this.containerBinding = HomeUpiMandateContainerLayoutBinding.inflate(getLayoutInflater());
                    this.collectBinding = HomeUpiMandateCollectLayoutBinding.inflate(getLayoutInflater());
                    if (this.shouldEnableCrossButton) {
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding2 = null;
                        }
                        homeUpiMandateContainerLayoutBinding2.firstPopup.popupCardClose.setVisibility(0);
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding3 = null;
                        }
                        homeUpiMandateContainerLayoutBinding3.secondPopup.popupCardClose.setVisibility(0);
                    } else {
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding4 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding4 = null;
                        }
                        homeUpiMandateContainerLayoutBinding4.firstPopup.popupCardClose.setVisibility(4);
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding5 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding5 = null;
                        }
                        homeUpiMandateContainerLayoutBinding5.secondPopup.popupCardClose.setVisibility(4);
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding6 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding6 = null;
                        }
                        homeUpiMandateContainerLayoutBinding6.firstPopup.popupCardClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.VI3TfJlk
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                HomeUpiMendateActivity.xdu68(view);
                            }
                        });
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding7 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding7 = null;
                        }
                        homeUpiMandateContainerLayoutBinding7.secondPopup.popupCardClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.Gyx10a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                HomeUpiMendateActivity.cHqesYC(view);
                            }
                        });
                    }
                    HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding = this.collectBinding;
                    if (homeUpiMandateCollectLayoutBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectBinding");
                        homeUpiMandateCollectLayoutBinding = null;
                    }
                    ConstraintLayout popUpActivityLayout = homeUpiMandateCollectLayoutBinding.popUpActivityLayout;
                    Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
                    lF33E(popUpActivityLayout);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding8 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding8 = null;
                    }
                    setContentView(homeUpiMandateContainerLayoutBinding8.getRoot());
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding9 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding9 = null;
                    }
                    homeUpiMandateContainerLayoutBinding9.secondPopup.getRoot().setVisibility(4);
                    if (Build.VERSION.SDK_INT < 35) {
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding10 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding10 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = homeUpiMandateContainerLayoutBinding10.firstPopup.getRoot().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(30);
                        }
                    }
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding11 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding11 = null;
                    }
                    HomeUpiMandateCollectLayoutBinding firstPopup = homeUpiMandateContainerLayoutBinding11.firstPopup;
                    Intrinsics.checkNotNullExpressionValue(firstPopup, "firstPopup");
                    kizXFy(firstPopup);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding12 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    } else {
                        homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding12;
                    }
                    HomeUpiMandateCollectLayoutBinding secondPopup = homeUpiMandateContainerLayoutBinding.secondPopup;
                    Intrinsics.checkNotNullExpressionValue(secondPopup, "secondPopup");
                    kizXFy(secondPopup);
                    return;
                }
            } else if (str.equals(SFConstants.P2P_REMINDER)) {
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBindingInflate = HomeUpiMandateP2pReminderBinding.inflate(getLayoutInflater());
                this.p2pBinding = homeUpiMandateP2pReminderBindingInflate;
                if (homeUpiMandateP2pReminderBindingInflate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBindingInflate = null;
                }
                ConstraintLayout popUpActivityLayout2 = homeUpiMandateP2pReminderBindingInflate.popUpActivityLayout;
                Intrinsics.checkNotNullExpressionValue(popUpActivityLayout2, "popUpActivityLayout");
                lF33E(popUpActivityLayout2);
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding2 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding2 = null;
                }
                setContentView(homeUpiMandateP2pReminderBinding2.getRoot());
                if (Build.VERSION.SDK_INT < 35) {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding3 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = homeUpiMandateP2pReminderBinding3.popUpActivityLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(40);
                    }
                }
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding4 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding4 = null;
                }
                homeUpiMandateP2pReminderBinding4.setActivity(this);
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding5 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding5 = null;
                }
                homeUpiMandateP2pReminderBinding5.markPaid.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.VVpVRy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeUpiMendateActivity.bPMWP(this.njNibPNp, view);
                    }
                });
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding6 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding6 = null;
                }
                homeUpiMandateP2pReminderBinding6.upiPopupActivityContainer.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.homepage.fragment.SFMiYa
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return HomeUpiMendateActivity.sxFvHXY(this.njNibPNp, view, motionEvent);
                    }
                });
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding7 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding7 = null;
                }
                homeUpiMandateP2pReminderBinding7.popupCardClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.U080F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeUpiMendateActivity.eYV4OT(this.njNibPNp, view);
                    }
                });
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding8 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                } else {
                    homeUpiMandateP2pReminderBinding = homeUpiMandateP2pReminderBinding8;
                }
                eKMa02P(homeUpiMandateP2pReminderBinding);
                return;
            }
        } else if (str.equals(SFConstants.PAYMENT)) {
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBindingInflate = HomeUpiMandatePaymentLayoutBinding.inflate(getLayoutInflater());
            this.paymentBinding = homeUpiMandatePaymentLayoutBindingInflate;
            if (homeUpiMandatePaymentLayoutBindingInflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                homeUpiMandatePaymentLayoutBindingInflate = null;
            }
            ConstraintLayout popUpActivityLayout3 = homeUpiMandatePaymentLayoutBindingInflate.popUpActivityLayout;
            Intrinsics.checkNotNullExpressionValue(popUpActivityLayout3, "popUpActivityLayout");
            lF33E(popUpActivityLayout3);
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding2 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                homeUpiMandatePaymentLayoutBinding2 = null;
            }
            setContentView(homeUpiMandatePaymentLayoutBinding2.getRoot());
            if (Build.VERSION.SDK_INT < 35) {
                HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding3 = this.paymentBinding;
                if (homeUpiMandatePaymentLayoutBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                    homeUpiMandatePaymentLayoutBinding3 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = homeUpiMandatePaymentLayoutBinding3.popUpActivityLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.topMargin = p497q7.LNd998w.osx7Pl0E(40);
                }
            }
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding4 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
            } else {
                homeUpiMandatePaymentLayoutBinding = homeUpiMandatePaymentLayoutBinding4;
            }
            nZA6mbkU(homeUpiMandatePaymentLayoutBinding);
            return;
        }
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBindingInflate = HomeUpiMandateChatPushLayoutBinding.inflate(getLayoutInflater());
        this.chatPushBinding = homeUpiMandateChatPushLayoutBindingInflate;
        if (homeUpiMandateChatPushLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBindingInflate = null;
        }
        setContentView(homeUpiMandateChatPushLayoutBindingInflate.getRoot());
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding2 = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBinding2 = null;
        }
        homeUpiMandateChatPushLayoutBinding2.popupCardClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeUpiMendateActivity.y2LsG(this.njNibPNp, view);
            }
        });
        if (Build.VERSION.SDK_INT < 35) {
            HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding3 = this.chatPushBinding;
            if (homeUpiMandateChatPushLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
                homeUpiMandateChatPushLayoutBinding3 = null;
            }
            ViewGroup.LayoutParams layoutParams4 = homeUpiMandateChatPushLayoutBinding3.popUpActivityLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.topMargin = p497q7.LNd998w.osx7Pl0E(40);
            }
        }
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding4 = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
        } else {
            homeUpiMandateChatPushLayoutBinding = homeUpiMandateChatPushLayoutBinding4;
        }
        ncaY0ovd(homeUpiMandateChatPushLayoutBinding);
    }

    public final void b1ifR025() {
        Animation animationE6J7pX = e6J7pX();
        HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding = this.paymentBinding;
        if (homeUpiMandatePaymentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
            homeUpiMandatePaymentLayoutBinding = null;
        }
        homeUpiMandatePaymentLayoutBinding.popUpActivityLayout.startAnimation(animationE6J7pX);
    }

    public final void bHQIPFRl(Boolean first, Item localItem) {
        String str = this.popUpType;
        int iHashCode = str.hashCode();
        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding = null;
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding = null;
        if (iHashCode != 956347043) {
            if (iHashCode != 1619995553) {
                if (iHashCode == 1667427594 && str.equals(SFConstants.COLLECT) && this.shouldEnableCrossButton) {
                    yhZm6(this, localItem, this.REMINDER_CLOSED, null, null, 12, null);
                    dxmdhl6(first, localItem);
                }
            } else if (str.equals("chat_push")) {
                yhZm6(this, localItem, this.REMINDER_CLOSED, null, "chat_push", 4, null);
                HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding2 = this.chatPushBinding;
                if (homeUpiMandateChatPushLayoutBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
                } else {
                    homeUpiMandateChatPushLayoutBinding = homeUpiMandateChatPushLayoutBinding2;
                }
                ConstraintLayout popUpActivityLayout = homeUpiMandateChatPushLayoutBinding.popUpActivityLayout;
                Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
                wPmIc(popUpActivityLayout);
            }
        } else if (str.equals(SFConstants.P2P_REMINDER)) {
            yhZm6(this, localItem, "p2p_reminder_closed", null, SFConstants.P2P_REMINDER, 4, null);
            HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding2 = this.p2pBinding;
            if (homeUpiMandateP2pReminderBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
            } else {
                homeUpiMandateP2pReminderBinding = homeUpiMandateP2pReminderBinding2;
            }
            ConstraintLayout popUpActivityLayout2 = homeUpiMandateP2pReminderBinding.popUpActivityLayout;
            Intrinsics.checkNotNullExpressionValue(popUpActivityLayout2, "popUpActivityLayout");
            wPmIc(popUpActivityLayout2);
        }
        loUCr("handleCollectCloseIconClick() : closing popup reminder");
    }

    public final String cVesuPTl(Item item) {
        SFJsonObject customProperties;
        if (item != null) {
            try {
                customProperties = item.getCustomProperties();
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else {
            customProperties = null;
        }
        if (customProperties != null && !customProperties.isEmpty()) {
            String strOptString = new JSONObject(customProperties).optString("bill_amount", "");
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        }
        return "";
    }

    public final AnimationSet catQJwg(Nd.Lx1jI target, boolean first, boolean shouldDismiss) {
        LinearLayout linearLayout;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = null;
        if (first) {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            } else {
                homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding2;
            }
            linearLayout = homeUpiMandateContainerLayoutBinding.firstPopupLl;
        } else {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            } else {
                homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding3;
            }
            linearLayout = homeUpiMandateContainerLayoutBinding.secondPopupLl;
        }
        Intrinsics.checkNotNull(linearLayout);
        int[] iArr = new int[2];
        linearLayout.getLocationOnScreen(iArr);
        float f10 = iArr[0];
        float f11 = iArr[1];
        float width = linearLayout.getWidth();
        float height = linearLayout.getHeight();
        float width2 = target.getWidth() / width;
        float height2 = target.getHeight() / height;
        float x10 = target.getX() - f10;
        float y10 = target.getY() - f11;
        target.getWidth();
        target.getHeight();
        target.getX();
        target.getY();
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, width2, 1.0f, height2);
        scaleAnimation.setDuration(this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY);
        scaleAnimation.setFillAfter(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, x10, 0, 0.0f, 0, y10);
        translateAnimation.setDuration(this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY);
        translateAnimation.setFillAfter(true);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.75f);
        alphaAnimation.setDuration(this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY);
        alphaAnimation.setFillAfter(true);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setAnimationListener(new XbU7b(shouldDismiss, this));
        return animationSet;
    }

    public final void chatPushPaymentButtonClicked(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(this.popUpType, "chat_push")) {
            Item item = this.item;
            if (item != null) {
                yhZm6(this, item, this.REMINDER_POPUP_PAY, null, null, 12, null);
                DeeplLinkHandler.INSTANCE.handleDeepLink(this, item);
            }
            loUCr("chatPushPaymentButtonClicked , closing popup");
            pShAnnp();
        }
    }

    public final void d2pAT(Nd.Lx1jI model, boolean first, boolean shouldDismiss, ConstraintLayout popupRoot) {
        if (model == null) {
            pShAnnp();
        } else {
            popupRoot.startAnimation(fNlKEW8(model, first, shouldDismiss, popupRoot));
        }
    }

    public final void dJso1() {
        AnimationSet animationSetFUgw8K = fUgw8K();
        HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding = this.paymentBinding;
        if (homeUpiMandatePaymentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
            homeUpiMandatePaymentLayoutBinding = null;
        }
        homeUpiMandatePaymentLayoutBinding.popUpActivityLayout.startAnimation(animationSetFUgw8K);
        uvpAZ();
    }

    public final void dontInteractOnClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        loUCr("dontInteractOnClick inside container");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24, types: [T, java.lang.Object] */
    public final void dxmdhl6(Boolean first, Item localItem) {
        String tag;
        Item item;
        loUCr("removeCurrentPopup() : first = " + first + " , item = " + localItem);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (this.popupItems.isEmpty()) {
            tag = null;
        } else if (Intrinsics.areEqual(first, Boolean.TRUE)) {
            objectRef.element = CollectionsKt.getOrNull(this.popupItems, 0);
            objectRef2.element = CollectionsKt.getOrNull(this.popupItems, 1);
            tag = ((Item) this.popupItems.get(0)).getTag();
            this.popupItems.remove(0);
        } else if (!Intrinsics.areEqual(first, Boolean.FALSE) || this.popupItems.size() <= 1) {
            tag = null;
        } else {
            tag = ((Item) this.popupItems.get(1)).getTag();
            this.popupItems.remove(1);
        }
        Nd.Lx1jI lx1jIZ8FYmQ = z8FYmQ(tag);
        loUCr("removeCurrentPopup() : upiPopupMetricsModel for txnId (" + tag + ") is " + lx1jIZ8FYmQ);
        if (this.popupItems.isEmpty()) {
            if ((lx1jIZ8FYmQ != null ? lx1jIZ8FYmQ.getTxnId() : null) != null) {
                x1WJE9FH(lx1jIZ8FYmQ, Intrinsics.areEqual(first, Boolean.TRUE), true);
                return;
            } else {
                pShAnnp();
                return;
            }
        }
        Object obj = objectRef.element;
        Item item2 = (Item) obj;
        loUCr("removeCurrentPopup() : first = " + first + " , item = " + obj + " , isMore =  " + (item2 != null ? Boolean.valueOf(item2.isMore()) : null));
        Boolean bool = Boolean.TRUE;
        long j10 = 0;
        if (Intrinsics.areEqual(first, bool) && (item = (Item) objectRef.element) != null && item.isMore() && this.popupItems.size() == 1) {
            if ((lx1jIZ8FYmQ != null ? lx1jIZ8FYmQ.getTxnId() : null) != null) {
                x1WJE9FH(lx1jIZ8FYmQ, first.booleanValue(), false);
                j10 = this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY;
            }
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.ItX6BnZf
                @Override // java.lang.Runnable
                public final void run() {
                    HomeUpiMendateActivity.oBgel(this.njNibPNp, objectRef2, objectRef);
                }
            }, j10);
            return;
        }
        if ((lx1jIZ8FYmQ != null ? lx1jIZ8FYmQ.getTxnId() : null) != null) {
            x1WJE9FH(lx1jIZ8FYmQ, Intrinsics.areEqual(first, bool), false);
            j10 = this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                HomeUpiMendateActivity.tGEOvI2(this.njNibPNp);
            }
        }, j10);
    }

    public final Animation e6J7pX() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -500.0f, 20.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 20.0f, 0.0f);
        translateAnimation2.setDuration(100L);
        translateAnimation2.setFillAfter(true);
        translateAnimation2.setStartOffset(300L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(translateAnimation2);
        return animationSet;
    }

    public final void eKMa02P(HomeUpiMandateP2pReminderBinding viewGroup) {
        int iResolveColor$default = net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TEXT_UNIVERSAL_LIGHT, this, p229he.LNd998w.color_DFE0E2, null, 4, null);
        viewGroup.iconTv.setTextColor(iResolveColor$default);
        viewGroup.headerTv.setTextColor(iResolveColor$default);
        viewGroup.titleTv.setTextColor(iResolveColor$default);
        viewGroup.nameTv.setTextColor(iResolveColor$default);
        viewGroup.markPaid.setTextColor(iResolveColor$default);
        viewGroup.receivedPaymentButton.setTextColor(iResolveColor$default);
        viewGroup.receivedPaymentButton.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.ICON_PRIMARY_MEDIUM, this, p229he.LNd998w.color_00B8F5, null, 4, null)));
        viewGroup.receivedPaymentButton.setForeground(net.one97.paytm.utils.ROakya.SURFACE_1.setCustomForeground(this, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        viewGroup.popupCardClose.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_LIGHT, this, p229he.LNd998w.white, null, 4, null)));
        ConstraintLayout popUpActivityLayout = viewGroup.popUpActivityLayout;
        Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
        aDAs2Wj(popUpActivityLayout, net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_DARK, this, p229he.LNd998w.color_101317, null, 4, null), net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_PRIMARY_STRONG, this, p229he.LNd998w.color_023F90, null, 4, null));
    }

    public final void ekiPo(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        loUCr("paymentNotificationMoreOptionClick , opening bottom sheet");
        this.autoDismissHandler.removeCallbacks(this.autoDismissRunnable);
        net.one97.paytm.utils.VaiTyLF.MY3jR.aXYSYCVY(net.one97.paytm.utils.VaiTyLF.eszJ2B0a, this, "three_dots_clicked", "/", "notification_bottomsheet", "/", "header-notification", item.getmId(), item.getItemType(), null, null, null, 1792, null);
        Kd.W7Cnq5.INSTANCE.eszJ2B0a(item).show(getSupportFragmentManager(), "MuteNotificationBottomSheet");
    }

    public final AnimationSet fNlKEW8(Nd.Lx1jI target, boolean first, boolean shouldDismiss, ConstraintLayout popupRoot) {
        Objects.toString(target);
        int[] iArr = new int[2];
        popupRoot.getLocationOnScreen(iArr);
        float f10 = iArr[0];
        float f11 = iArr[1];
        float width = popupRoot.getWidth();
        float height = popupRoot.getHeight();
        float width2 = target.getWidth() / width;
        float height2 = target.getHeight() / height;
        float x10 = target.getX() - f10;
        float y10 = target.getY() - f11;
        target.getWidth();
        target.getHeight();
        target.getX();
        target.getY();
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, width2, 1.0f, height2);
        scaleAnimation.setDuration(this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY);
        scaleAnimation.setFillAfter(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, x10, 0, 0.0f, 0, y10);
        translateAnimation.setDuration(this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY);
        translateAnimation.setFillAfter(true);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.75f);
        alphaAnimation.setDuration(this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY);
        alphaAnimation.setFillAfter(true);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setAnimationListener(new W7Cnq5(shouldDismiss, this, target));
        return animationSet;
    }

    public final AnimationSet fUgw8K() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 20.0f);
        translateAnimation.setDuration(100L);
        translateAnimation.setFillAfter(true);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 20.0f, -500.0f);
        translateAnimation2.setDuration(300L);
        translateAnimation2.setFillAfter(true);
        translateAnimation2.setStartOffset(100L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(translateAnimation2);
        return animationSet;
    }

    @Override // android.app.Activity
    public void finish() {
        Item item;
        String uniqueId;
        super.finish();
        if (!"chat_push".equals(this.popUpType) || !this.notifyHomepageForPopupDismiss || (item = this.item) == null || (uniqueId = item.getUniqueId()) == null) {
            return;
        }
        net.one97.paytm.homepage.utils.XbU7b.eszJ2B0a.eLbhX59K(uniqueId, false);
    }

    public final long fl0uGCpi() {
        return ((Number) this.AUTO_DISMISS_TIMER.getValue()).longValue();
    }

    public final void fuOP47Cb(Item item) {
        SFJsonObject customProperties;
        if (item != null) {
            try {
                customProperties = item.getCustomProperties();
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        } else {
            customProperties = null;
        }
        if (customProperties != null && !customProperties.isEmpty()) {
            String strOptString = new JSONObject(customProperties).optString("display_api", "");
            RecoDismissalRepository recoDismissalRepository = new RecoDismissalRepository(this);
            Intrinsics.checkNotNull(strOptString);
            recoDismissalRepository.dismissRecoApi(strOptString, new Function0() { // from class: net.one97.paytm.homepage.fragment.H8UuVVi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeUpiMendateActivity.rpQQ1bZ();
                }
            }, new Function0() { // from class: net.one97.paytm.homepage.fragment.LksRT6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeUpiMendateActivity.j22Ow9vN();
                }
            });
        }
    }

    public final void gYrer6() {
        yhZm6(this, (Item) CollectionsKt.getOrNull(this.popupItems, 1), this.BILL_REMINDER_COLLAPSED_POPUP_CLICKED, null, null, 12, null);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = this.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        HomeUpiMandateCollectLayoutBinding secondPopup = homeUpiMandateContainerLayoutBinding.secondPopup;
        Intrinsics.checkNotNullExpressionValue(secondPopup, "secondPopup");
        zHXKq7(secondPopup, true, (Item) CollectionsKt.getOrNull(this.popupItems, 1));
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding3;
        }
        HomeUpiMandateCollectLayoutBinding firstPopup = homeUpiMandateContainerLayoutBinding2.firstPopup;
        Intrinsics.checkNotNullExpressionValue(firstPopup, "firstPopup");
        zHXKq7(firstPopup, false, (Item) CollectionsKt.getOrNull(this.popupItems, 0));
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + HomeUpiMendateActivity.class.getSimpleName();
    }

    @Override // p231hg.MY3jR
    public void hFmLjv() {
        try {
            pnM8H();
            if (isFinishing() || isDestroyed()) {
                return;
            }
            finish();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void hbAvDA5() {
        this.entryPivotX = getIntent().getFloatExtra("entry_pivot_x", 0.5f);
        this.entryPivotY = getIntent().getFloatExtra("entry_pivot_y", 0.5f);
        this.exitPivotX = getIntent().getFloatExtra("exit_pivot_x", 0.5f);
        this.exitPivotY = getIntent().getFloatExtra("exit_pivot_y", 0.5f);
    }

    public final Long idA9qq() {
        if (!p740yc.RFQ3AA8.eLbhX59K().rJCQt16() && !p740yc.RFQ3AA8.eLbhX59K().rjljd6i()) {
            return null;
        }
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        long jRtsRj = mY3jR.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).rtsRj("AUTO_DISMISS_TIMER", 0L, false);
        if (jRtsRj > 0) {
            return Long.valueOf(jRtsRj);
        }
        return null;
    }

    public final void jLPNJQ() {
        Animation animationE6J7pX = e6J7pX();
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBinding = null;
        }
        homeUpiMandateChatPushLayoutBinding.popUpActivityLayout.startAnimation(animationE6J7pX);
    }

    public final void jbJcSKo() {
        p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(this, "paytmmp://pay-scanqr?utm_source=scan_and_pay&utm_medium=home_bottom_nav_cta&fs=home");
        p574sp.AAnYcst.aXYSYCVY(this, "floating_nav_home", "scan_qr_clicked", "from_popup");
        finish();
    }

    public final void k1LND7E1(com.paytm.eventflux.sdk.HicDZW sfEventType, com.paytm.eventflux.sdk.GU39Hcg eventModel) {
        mEx3H();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, sfEventType, eventModel);
        dtqdTx();
    }

    public final void k5jtefQd(ArrayList list) {
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                Object obj = list.get(size);
                if (obj instanceof Nd.XbU7b) {
                    Item item = new Item();
                    Nd.XbU7b xbU7b = (Nd.XbU7b) obj;
                    item.setTag(xbU7b.getTxnId());
                    item.setmImageUrl(xbU7b.getImageUrl());
                    item.setmTitle(xbU7b.getTitle());
                    item.setmName(xbU7b.getMerchant());
                    item.setItemSubtitle(xbU7b.getAmount());
                    item.setLongSubtitle(xbU7b.getCollectText());
                    item.setCta(new ItemCTA(xbU7b.getCtaText(), null, null, null, null, null, null));
                    item.setFilter(xbU7b.getMtJson());
                    item.setImageBgColor(xbU7b.getBgColor());
                    item.setNameIntial(xbU7b.getNameIntial());
                    item.setmBrand(xbU7b.getDeclineCTAText());
                    item.setBannerId(xbU7b.getBlockCTAText());
                    item.setActualPrice(xbU7b.getUpi());
                    item.setOfferPrice(xbU7b.getAmountHeader());
                    item.getCustomProperties().put("home_sebi_verified", Boolean.valueOf(xbU7b.isSebiVerified()));
                    SFJsonObject customProperties = item.getCustomProperties();
                    String verifiedImgUrl = xbU7b.getVerifiedImgUrl();
                    if (verifiedImgUrl == null) {
                        verifiedImgUrl = "";
                    }
                    customProperties.put("home_ver_img_url", verifiedImgUrl);
                    if (xbU7b.isSebiVerified()) {
                        String verifiedImgUrl2 = xbU7b.getVerifiedImgUrl();
                        item.setmAltImageUrl(verifiedImgUrl2 != null ? verifiedImgUrl2 : "");
                    }
                    this.popupItems.add(item);
                }
                if (i10 < 0) {
                    break;
                } else {
                    size = i10;
                }
            }
        }
        loUCr("setUpCollectRequestModelList popUp type " + this.popUpType + " : list  = " + this.popupItems.size());
    }

    public final void kZTVc() {
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 20.0f);
        translateAnimation.setDuration(100L);
        translateAnimation.setFillAfter(true);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 20.0f, -500.0f);
        translateAnimation2.setDuration(300L);
        translateAnimation2.setFillAfter(true);
        translateAnimation2.setStartOffset(100L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(translateAnimation2);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        homeUpiMandateContainerLayoutBinding.firstPopup.getRoot().startAnimation(animationSet);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                HomeUpiMendateActivity.jMJwZ(this.njNibPNp);
            }
        }, 220L);
    }

    public final void kizXFy(HomeUpiMandateCollectLayoutBinding viewGroup) {
        viewGroup.newLabel.setTextColor(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TEXT_UNIVERSAL_DARK, this, p229he.LNd998w.black, null, 4, null));
        int iResolveColor$default = net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TEXT_UNIVERSAL_LIGHT, this, p229he.LNd998w.color_DFE0E2, null, 4, null);
        viewGroup.iconTv.setTextColor(iResolveColor$default);
        viewGroup.titleTv.setTextColor(iResolveColor$default);
        viewGroup.nameTv.setTextColor(iResolveColor$default);
        viewGroup.knowMoreBtn.setTextColor(iResolveColor$default);
        viewGroup.bigAmountTv.setTextColor(iResolveColor$default);
        viewGroup.mergedTextView.setTextColor(iResolveColor$default);
        viewGroup.dismissButton.setTextColor(iResolveColor$default);
        viewGroup.paymentButton.setTextColor(iResolveColor$default);
        TextView textView = viewGroup.paymentButton;
        net.one97.paytm.utils.ROakya rOakya = net.one97.paytm.utils.ROakya.ICON_PRIMARY_MEDIUM;
        int i10 = p229he.LNd998w.color_00B8F5;
        textView.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(rOakya, this, i10, null, 4, null)));
        TextView textView2 = viewGroup.paymentButton;
        net.one97.paytm.utils.ROakya rOakya2 = net.one97.paytm.utils.ROakya.SURFACE_1;
        textView2.setForeground(rOakya2.setCustomForeground(this, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        viewGroup.knowMoreBtn.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(rOakya, this, i10, null, 4, null)));
        viewGroup.knowMoreBtn.setForeground(rOakya2.setCustomForeground(this, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        viewGroup.popupCardClose.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_LIGHT, this, p229he.LNd998w.white, null, 4, null)));
        viewGroup.newLabel.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_NOTICE_STRONG, this, p229he.LNd998w.color_FED533, null, 4, null)));
        ConstraintLayout popUpActivityLayout = viewGroup.popUpActivityLayout;
        Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
        aDAs2Wj(popUpActivityLayout, net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_DARK, this, p229he.LNd998w.color_101317, null, 4, null), net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_PRIMARY_STRONG, this, p229he.LNd998w.color_023F90, null, 4, null));
    }

    public final void l67YuttP() {
        this.autoDismissHandler.removeCallbacks(this.autoDismissRunnable);
        this.autoDismissRunnable.eszJ2B0a(this.popUpType);
        this.autoDismissHandler.postDelayed(this.autoDismissRunnable, fl0uGCpi());
    }

    public final void lF33E(View view) {
        view.setAccessibilityDelegate(new GU39Hcg());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void mOqPmzTu() {
        String str = this.popUpType;
        switch (str.hashCode()) {
            case -68698650:
                if (str.equals(SFConstants.PAYMENT)) {
                    b1ifR025();
                    ngYtJ1cC();
                    return;
                }
                break;
            case 956347043:
                if (str.equals(SFConstants.P2P_REMINDER)) {
                    return;
                }
                break;
            case 1619995553:
                if (str.equals("chat_push")) {
                    jLPNJQ();
                    ngYtJ1cC();
                    return;
                }
                break;
            case 1667427594:
                if (str.equals(SFConstants.COLLECT)) {
                    qOG2riO();
                    ngYtJ1cC();
                    return;
                }
                break;
        }
        jLPNJQ();
        ngYtJ1cC();
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
    @Override // p259id.N1vNRFSd
    public void n9X1Hwmn(String homeMetaData) {
        loUCr("dismissPopup() on event flux call " + homeMetaData);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (homeMetaData != null && homeMetaData.length() != 0) {
            Intrinsics.checkNotNull(homeMetaData, "null cannot be cast to non-null type kotlin.String");
            JSONObject jSONObject = new JSONObject(homeMetaData);
            if (jSONObject.has(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)) {
                objectRef.element = jSONObject.optString(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID, "");
            }
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            runOnUiThread(new Runnable() { // from class: net.one97.paytm.homepage.fragment.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    HomeUpiMendateActivity.v5dmPkk(this.njNibPNp, objectRef);
                }
            });
            return;
        }
        loUCr("not dismissing any pop up as txn_id is null provided in flux homeMetadata " + homeMetaData);
    }

    public final void nZA6mbkU(HomeUpiMandatePaymentLayoutBinding viewGroup) {
        int iResolveColor$default = net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TEXT_UNIVERSAL_LIGHT, this, p229he.LNd998w.color_DFE0E2, null, 4, null);
        viewGroup.iconTv.setTextColor(iResolveColor$default);
        viewGroup.titleTv.setTextColor(iResolveColor$default);
        viewGroup.nameTv.setTextColor(iResolveColor$default);
        viewGroup.subTitleTv.setTextColor(iResolveColor$default);
        viewGroup.infoTv.setTextColor(iResolveColor$default);
        viewGroup.moreOptions.setBackgroundTintList(ColorStateList.valueOf(iResolveColor$default));
        viewGroup.receivedPaymentButton.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.ICON_PRIMARY_MEDIUM, this, p229he.LNd998w.color_00B8F5, null, 4, null)));
        viewGroup.receivedPaymentButton.setForeground(net.one97.paytm.utils.ROakya.SURFACE_1.setCustomForeground(this, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        viewGroup.popupCardClose.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_LIGHT, this, p229he.LNd998w.white, null, 4, null)));
        ConstraintLayout popUpActivityLayout = viewGroup.popUpActivityLayout;
        Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
        aDAs2Wj(popUpActivityLayout, net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_DARK, this, p229he.LNd998w.color_101317, null, 4, null), net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_PRIMARY_STRONG, this, p229he.LNd998w.color_023F90, null, 4, null));
    }

    public final void ncaY0ovd(HomeUpiMandateChatPushLayoutBinding viewGroup) {
        int iResolveColor$default = net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TEXT_UNIVERSAL_LIGHT, this, p229he.LNd998w.color_DFE0E2, null, 4, null);
        viewGroup.iconTv.setTextColor(iResolveColor$default);
        viewGroup.titleTv.setTextColor(iResolveColor$default);
        viewGroup.titleTv2.setTextColor(iResolveColor$default);
        viewGroup.subtitleTv.setTextColor(iResolveColor$default);
        viewGroup.nameTv.setTextColor(iResolveColor$default);
        viewGroup.markPaid.setTextColor(iResolveColor$default);
        viewGroup.receivedPaymentButton.setTextColor(iResolveColor$default);
        viewGroup.receivedPaymentButton.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.ICON_PRIMARY_MEDIUM, this, p229he.LNd998w.color_00B8F5, null, 4, null)));
        viewGroup.receivedPaymentButton.setForeground(net.one97.paytm.utils.ROakya.SURFACE_1.setCustomForeground(this, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        viewGroup.popupCardClose.setBackgroundTintList(ColorStateList.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_LIGHT, this, p229he.LNd998w.white, null, 4, null)));
        ConstraintLayout popUpActivityLayout = viewGroup.popUpActivityLayout;
        Intrinsics.checkNotNullExpressionValue(popUpActivityLayout, "popUpActivityLayout");
        aDAs2Wj(popUpActivityLayout, net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_UNIVERSAL_DARK, this, p229he.LNd998w.color_101317, null, 4, null), net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.BACKGROUND_PRIMARY_STRONG, this, p229he.LNd998w.color_023F90, null, 4, null));
    }

    public final void ngYtJ1cC() {
        Window window = getWindow();
        androidx.core.view.ZIAa4n.aXYSYCVY(window, window.getDecorView()).ivfTYNl(true);
    }

    public final void oTNo2() {
        if (this.popupItems.isEmpty()) {
            return;
        }
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding == null) {
            finish();
            return;
        }
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        Item item = homeUpiMandateContainerLayoutBinding.firstPopup.getItem();
        Object orNull = CollectionsKt.getOrNull(this.popupItems, 0);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding3 = null;
        }
        loUCr("setupPopups() ,  firstItem set " + item + " , " + orNull + " && " + homeUpiMandateContainerLayoutBinding3.secondPopup.getItem() + " , " + CollectionsKt.getOrNull(this.popupItems, 1));
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding4 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding4 = null;
        }
        Item item2 = homeUpiMandateContainerLayoutBinding4.firstPopup.getItem();
        Integer numValueOf = item2 != null ? Integer.valueOf(item2.hashCode()) : null;
        Item item3 = (Item) CollectionsKt.getOrNull(this.popupItems, 0);
        boolean zAreEqual = Intrinsics.areEqual(numValueOf, item3 != null ? Integer.valueOf(item3.hashCode()) : null);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding5 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding5 = null;
        }
        homeUpiMandateContainerLayoutBinding5.firstPopup.setItem((Item) CollectionsKt.getOrNull(this.popupItems, 0));
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding6 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding6 = null;
        }
        homeUpiMandateContainerLayoutBinding6.firstPopup.setActivity(this);
        if (!zAreEqual) {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding7 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                homeUpiMandateContainerLayoutBinding7 = null;
            }
            ImageView iconIv = homeUpiMandateContainerLayoutBinding7.firstPopup.iconIv;
            Intrinsics.checkNotNullExpressionValue(iconIv, "iconIv");
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding8 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                homeUpiMandateContainerLayoutBinding8 = null;
            }
            h8vFiYqL(this, iconIv, homeUpiMandateContainerLayoutBinding8.firstPopup.iconTv, null, (Item) CollectionsKt.getOrNull(this.popupItems, 0), 4, null);
        }
        loUCr("setupPopups() popUp type " + this.popUpType + " : popupItems size = " + this.popupItems.size());
        if (this.popupItems.size() > 1) {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding9 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                homeUpiMandateContainerLayoutBinding9 = null;
            }
            Item item4 = homeUpiMandateContainerLayoutBinding9.secondPopup.getItem();
            Integer numValueOf2 = item4 != null ? Integer.valueOf(item4.hashCode()) : null;
            Item item5 = (Item) CollectionsKt.getOrNull(this.popupItems, 1);
            boolean zAreEqual2 = Intrinsics.areEqual(numValueOf2, item5 != null ? Integer.valueOf(item5.hashCode()) : null);
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding10 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                homeUpiMandateContainerLayoutBinding10 = null;
            }
            homeUpiMandateContainerLayoutBinding10.setItem2((Item) CollectionsKt.getOrNull(this.popupItems, 1));
            yhZm6(this, null, this.PAYMENT_COLLECT_NOTIFICATION, this.NEW_ITEM, null, 8, null);
            if (!zAreEqual2) {
                HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding11 = this.containerBinding;
                if (homeUpiMandateContainerLayoutBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding11 = null;
                }
                ImageView iconIv2 = homeUpiMandateContainerLayoutBinding11.secondPopup.iconIv;
                Intrinsics.checkNotNullExpressionValue(iconIv2, "iconIv");
                HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding12 = this.containerBinding;
                if (homeUpiMandateContainerLayoutBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding12 = null;
                }
                h8vFiYqL(this, iconIv2, homeUpiMandateContainerLayoutBinding12.secondPopup.iconTv, null, (Item) CollectionsKt.getOrNull(this.popupItems, 1), 4, null);
            }
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding13 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                homeUpiMandateContainerLayoutBinding13 = null;
            }
            HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding = homeUpiMandateContainerLayoutBinding13.secondPopup;
            loUCr("setupPopups() popUp type " + this.popUpType + " : second item = " + CollectionsKt.getOrNull(this.popupItems, 1));
            homeUpiMandateCollectLayoutBinding.setItem((Item) CollectionsKt.getOrNull(this.popupItems, 1));
            homeUpiMandateCollectLayoutBinding.setActivity(this);
            loUCr("setupPopups() onAnimationEnd : second popup visible : " + this.firstCollectRequestLaunch);
            if (this.firstCollectRequestLaunch && this.popupItems.size() > 1) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeUpiMendateActivity.verQq(this.njNibPNp);
                    }
                }, this.ANIMATION_DELAY);
                this.firstCollectRequestLaunch = false;
            } else if (this.firstAnimationPlayed) {
                HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding14 = this.containerBinding;
                if (homeUpiMandateContainerLayoutBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding14 = null;
                }
                homeUpiMandateContainerLayoutBinding14.secondPopup.getRoot().setVisibility(0);
                HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding15 = this.containerBinding;
                if (homeUpiMandateContainerLayoutBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding15 = null;
                }
                homeUpiMandateContainerLayoutBinding15.secondPopup.popUpActivityLayout.setVisibility(0);
                HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding16 = this.containerBinding;
                if (homeUpiMandateContainerLayoutBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding16 = null;
                }
                homeUpiMandateContainerLayoutBinding16.secondPopup.getRoot().startAnimation(e6J7pX());
            }
        } else {
            loUCr("setupPopups() onAnimationEnd : second popup marking visibility Gone");
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding17 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                homeUpiMandateContainerLayoutBinding17 = null;
            }
            homeUpiMandateContainerLayoutBinding17.secondPopup.getRoot().setVisibility(8);
        }
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding18 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding18 = null;
        }
        HomeUpiMandateCollectLayoutBinding firstPopup = homeUpiMandateContainerLayoutBinding18.firstPopup;
        Intrinsics.checkNotNullExpressionValue(firstPopup, "firstPopup");
        zHXKq7(firstPopup, true, (Item) CollectionsKt.getOrNull(this.popupItems, 0));
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding19 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding19;
        }
        HomeUpiMandateCollectLayoutBinding secondPopup = homeUpiMandateContainerLayoutBinding2.secondPopup;
        Intrinsics.checkNotNullExpressionValue(secondPopup, "secondPopup");
        zHXKq7(secondPopup, false, (Item) CollectionsKt.getOrNull(this.popupItems, 1));
    }

    public final void oXeC8(String storefrontUiType) {
        String str;
        String str2;
        SFJsonObject customProperties;
        SFJsonObject customProperties2;
        SFJsonObject customProperties3;
        ItemCTA cta;
        ItemCTA cta2;
        SFJsonObject customProperties4;
        String string;
        SFJsonObject customProperties5;
        String string2;
        SFJsonObject customProperties6;
        String string3;
        String str3 = this.popUpType;
        int iHashCode = str3.hashCode();
        HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding = null;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = null;
        obj = null;
        Object obj = null;
        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding = null;
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding = null;
        if (iHashCode != -68698650) {
            if (iHashCode != 956347043) {
                if (iHashCode == 1667427594 && str3.equals(SFConstants.COLLECT)) {
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding2 = null;
                    }
                    homeUpiMandateContainerLayoutBinding2.firstPopup.setActivity(this);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding3 = null;
                    }
                    homeUpiMandateContainerLayoutBinding3.secondPopup.setActivity(this);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding4 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding4 = null;
                    }
                    homeUpiMandateContainerLayoutBinding4.setItem1((Item) CollectionsKt.getOrNull(this.popupItems, 0));
                    yhZm6(this, null, this.PAYMENT_COLLECT_NOTIFICATION, null, null, 12, null);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding5 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding5 = null;
                    }
                    ImageView iconIv = homeUpiMandateContainerLayoutBinding5.firstPopup.iconIv;
                    Intrinsics.checkNotNullExpressionValue(iconIv, "iconIv");
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding6 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding6 = null;
                    }
                    h8vFiYqL(this, iconIv, homeUpiMandateContainerLayoutBinding6.firstPopup.iconTv, null, (Item) CollectionsKt.getOrNull(this.popupItems, 0), 4, null);
                    Item item = (Item) CollectionsKt.getOrNull(this.popupItems, 1);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding7 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding7 = null;
                    }
                    HomeUpiMandateCollectLayoutBinding firstPopup = homeUpiMandateContainerLayoutBinding7.firstPopup;
                    Intrinsics.checkNotNullExpressionValue(firstPopup, "firstPopup");
                    zHXKq7(firstPopup, true, (Item) CollectionsKt.getOrNull(this.popupItems, 0));
                    if (item != null) {
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding8 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding8 = null;
                        }
                        homeUpiMandateContainerLayoutBinding8.setItem2(item);
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding9 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding9 = null;
                        }
                        HomeUpiMandateCollectLayoutBinding secondPopup = homeUpiMandateContainerLayoutBinding9.secondPopup;
                        Intrinsics.checkNotNullExpressionValue(secondPopup, "secondPopup");
                        zHXKq7(secondPopup, false, item);
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding10 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding10 = null;
                        }
                        homeUpiMandateContainerLayoutBinding10.secondPopup.getRoot().setVisibility(4);
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding11 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding11 = null;
                        }
                        ImageView iconIv2 = homeUpiMandateContainerLayoutBinding11.secondPopup.iconIv;
                        Intrinsics.checkNotNullExpressionValue(iconIv2, "iconIv");
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding12 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding12 = null;
                        }
                        h8vFiYqL(this, iconIv2, homeUpiMandateContainerLayoutBinding12.secondPopup.iconTv, null, (Item) CollectionsKt.getOrNull(this.popupItems, 1), 4, null);
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.ZKBAd
                            @Override // java.lang.Runnable
                            public final void run() {
                                HomeUpiMendateActivity.jpIDt(this.njNibPNp);
                            }
                        }, this.ANIMATION_DELAY);
                    } else {
                        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding13 = this.containerBinding;
                        if (homeUpiMandateContainerLayoutBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                            homeUpiMandateContainerLayoutBinding13 = null;
                        }
                        homeUpiMandateContainerLayoutBinding13.secondPopup.getRoot().setVisibility(8);
                    }
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding14 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding14 = null;
                    }
                    homeUpiMandateContainerLayoutBinding14.setActivity(this);
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding15 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding15 = null;
                    }
                    homeUpiMandateContainerLayoutBinding15.executePendingBindings();
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding16 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                        homeUpiMandateContainerLayoutBinding16 = null;
                    }
                    homeUpiMandateContainerLayoutBinding16.firstPopup.knowMoreBtn.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.EY5bX
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            HomeUpiMendateActivity.jm5yZfKh(this.njNibPNp, view);
                        }
                    });
                    HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding17 = this.containerBinding;
                    if (homeUpiMandateContainerLayoutBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    } else {
                        homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding17;
                    }
                    homeUpiMandateContainerLayoutBinding.secondPopup.knowMoreBtn.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.Qq2TyU2J
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            HomeUpiMendateActivity.qg4zObi(this.njNibPNp, view);
                        }
                    });
                    return;
                }
            } else if (str3.equals(SFConstants.P2P_REMINDER)) {
                Item item2 = this.item;
                if (item2 != null) {
                    item2.getUniqueId();
                }
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding2 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding2 = null;
                }
                ImageView iconIv3 = homeUpiMandateP2pReminderBinding2.iconIv;
                Intrinsics.checkNotNullExpressionValue(iconIv3, "iconIv");
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding3 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                    homeUpiMandateP2pReminderBinding3 = null;
                }
                ymaVJO(iconIv3, homeUpiMandateP2pReminderBinding3.iconTv, null, this.item);
                Item item3 = this.item;
                if (item3 == null || (customProperties6 = item3.getCustomProperties()) == null || (string3 = customProperties6.getString(SFAsyncDataSourceManager.DESTINATION_HEADER)) == null) {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding4 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding4 = null;
                    }
                    homeUpiMandateP2pReminderBinding4.headerTv.setVisibility(8);
                    Unit unit = Unit.INSTANCE;
                } else {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding5 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding5 = null;
                    }
                    TextView textView = homeUpiMandateP2pReminderBinding5.headerTv;
                    textView.setText(string3);
                    textView.setVisibility(0);
                }
                Item item4 = this.item;
                if (item4 == null || (customProperties5 = item4.getCustomProperties()) == null || (string2 = customProperties5.getString("title")) == null) {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding6 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding6 = null;
                    }
                    homeUpiMandateP2pReminderBinding6.titleTv.setVisibility(8);
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding7 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding7 = null;
                    }
                    TextView textView2 = homeUpiMandateP2pReminderBinding7.titleTv;
                    textView2.setText(string2);
                    textView2.setVisibility(0);
                }
                Item item5 = this.item;
                if (item5 == null || (customProperties4 = item5.getCustomProperties()) == null || (string = customProperties4.getString("subtitle")) == null) {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding8 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding8 = null;
                    }
                    homeUpiMandateP2pReminderBinding8.nameTv.setVisibility(8);
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding9 = this.p2pBinding;
                    if (homeUpiMandateP2pReminderBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                        homeUpiMandateP2pReminderBinding9 = null;
                    }
                    TextView textView3 = homeUpiMandateP2pReminderBinding9.nameTv;
                    textView3.setText(string);
                    textView3.setVisibility(0);
                }
                Item item6 = this.item;
                if ((item6 != null ? item6.getCta() : null) != null) {
                    Item item7 = this.item;
                    String label = (item7 == null || (cta2 = item7.getCta()) == null) ? null : cta2.getLabel();
                    if (label != null && label.length() != 0) {
                        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding10 = this.p2pBinding;
                        if (homeUpiMandateP2pReminderBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                            homeUpiMandateP2pReminderBinding10 = null;
                        }
                        homeUpiMandateP2pReminderBinding10.receivedPaymentButton.setVisibility(0);
                        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding11 = this.p2pBinding;
                        if (homeUpiMandateP2pReminderBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                            homeUpiMandateP2pReminderBinding11 = null;
                        }
                        TextView textView4 = homeUpiMandateP2pReminderBinding11.receivedPaymentButton;
                        Item item8 = this.item;
                        textView4.setText((item8 == null || (cta = item8.getCta()) == null) ? null : cta.getLabel());
                    }
                }
                Item item9 = this.item;
                if (((item9 == null || (customProperties3 = item9.getCustomProperties()) == null) ? null : customProperties3.get((Object) "cta_text")) != null) {
                    Item item10 = this.item;
                    if (((item10 == null || (customProperties2 = item10.getCustomProperties()) == null) ? null : customProperties2.get((Object) SFConstants.CTA_URL)) != null) {
                        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding12 = this.p2pBinding;
                        if (homeUpiMandateP2pReminderBinding12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                            homeUpiMandateP2pReminderBinding12 = null;
                        }
                        homeUpiMandateP2pReminderBinding12.markPaid.setVisibility(0);
                        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding13 = this.p2pBinding;
                        if (homeUpiMandateP2pReminderBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                            homeUpiMandateP2pReminderBinding13 = null;
                        }
                        TextView textView5 = homeUpiMandateP2pReminderBinding13.markPaid;
                        Item item11 = this.item;
                        if (item11 != null && (customProperties = item11.getCustomProperties()) != null) {
                            obj = customProperties.get((Object) "cta_text");
                        }
                        textView5.setText(String.valueOf(obj));
                        return;
                    }
                }
                HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding14 = this.p2pBinding;
                if (homeUpiMandateP2pReminderBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
                } else {
                    homeUpiMandateP2pReminderBinding = homeUpiMandateP2pReminderBinding14;
                }
                homeUpiMandateP2pReminderBinding.markPaid.setVisibility(4);
                return;
            }
        } else if (str3.equals(SFConstants.PAYMENT)) {
            ArrayList arrayList = new ArrayList();
            Item item12 = this.item;
            String str4 = "";
            if (!TextUtils.isEmpty(item12 != null ? item12.getmName() : null)) {
                Item item13 = this.item;
                if (item13 == null || (str2 = item13.getmName()) == null) {
                    str2 = "";
                }
                arrayList.add(str2);
            }
            Item item14 = this.item;
            if (!TextUtils.isEmpty(item14 != null ? item14.getmTitle() : null)) {
                Item item15 = this.item;
                if (item15 != null && (str = item15.getmTitle()) != null) {
                    str4 = str;
                }
                arrayList.add(str4);
            }
            if (!arrayList.isEmpty()) {
                String string4 = getString(p229he.JQAVH.home_from);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                arrayList.add(0, string4);
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
            Item item16 = this.item;
            if (item16 != null) {
                item16.setmName(strJoinToString$default);
            }
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding2 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                homeUpiMandatePaymentLayoutBinding2 = null;
            }
            homeUpiMandatePaymentLayoutBinding2.setItem(this.item);
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding3 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                homeUpiMandatePaymentLayoutBinding3 = null;
            }
            homeUpiMandatePaymentLayoutBinding3.setActivity(this);
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding4 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                homeUpiMandatePaymentLayoutBinding4 = null;
            }
            ImageView iconIv4 = homeUpiMandatePaymentLayoutBinding4.iconIv;
            Intrinsics.checkNotNullExpressionValue(iconIv4, "iconIv");
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding5 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
                homeUpiMandatePaymentLayoutBinding5 = null;
            }
            TextView textView6 = homeUpiMandatePaymentLayoutBinding5.iconTv;
            HomeUpiMandatePaymentLayoutBinding homeUpiMandatePaymentLayoutBinding6 = this.paymentBinding;
            if (homeUpiMandatePaymentLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBinding");
            } else {
                homeUpiMandatePaymentLayoutBinding = homeUpiMandatePaymentLayoutBinding6;
            }
            h8vFiYqL(this, iconIv4, textView6, homeUpiMandatePaymentLayoutBinding.logoIcon, null, 8, null);
            return;
        }
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding2 = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBinding2 = null;
        }
        homeUpiMandateChatPushLayoutBinding2.setItem(this.item);
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding3 = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBinding3 = null;
        }
        homeUpiMandateChatPushLayoutBinding3.setActivity(this);
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding4 = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBinding4 = null;
        }
        ImageView iconIv5 = homeUpiMandateChatPushLayoutBinding4.iconIv;
        Intrinsics.checkNotNullExpressionValue(iconIv5, "iconIv");
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding5 = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
        } else {
            homeUpiMandateChatPushLayoutBinding = homeUpiMandateChatPushLayoutBinding5;
        }
        h8vFiYqL(this, iconIv5, homeUpiMandateChatPushLayoutBinding.iconTv, null, null, 12, null);
        yhZm6(this, this.item, this.RECHARGE_REMINDER_POPUP_SHOWED, null, null, 12, null);
        fuOP47Cb(this.item);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        loUCr("onActivityResult called , " + requestCode + " , " + resultCode + " , " + (data != null ? data.getStringExtra(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID) : null));
        String stringExtra = (data != null ? data.getStringExtra(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID) : null) != null ? data.getStringExtra(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID) : "";
        if (stringExtra == null || stringExtra.length() == 0) {
            loUCr("onActivityResult called , " + requestCode + " , " + resultCode + " , " + data + " , txn_id is null, returning");
            return;
        }
        Item item = (Item) CollectionsKt.getOrNull(this.popupItems, 0);
        Item item2 = (Item) CollectionsKt.getOrNull(this.popupItems, 1);
        if (resultCode != -1) {
            loUCr("onActivityResult called , " + requestCode + " , " + resultCode + " , " + data + " , loader is hiding");
            if (item != null && Intrinsics.areEqual(item.getmTag(), stringExtra)) {
                yfybksym(true);
            } else if (item2 != null && Intrinsics.areEqual(item2.getmTag(), stringExtra)) {
                yfybksym(false);
            }
            this.isClickInProgress = Boolean.FALSE;
            return;
        }
        loUCr("onActivityResult called , " + requestCode + " , " + resultCode + " , " + data + " , result is OK, first_item " + item + " || second_item " + item2);
        if (item != null && Intrinsics.areEqual(item.getmTag(), stringExtra)) {
            dxmdhl6(Boolean.TRUE, item);
        } else if (item2 != null && Intrinsics.areEqual(item2.getmTag(), stringExtra)) {
            dxmdhl6(Boolean.FALSE, item2);
        }
        this.isClickInProgress = Boolean.FALSE;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        pShAnnp();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Serializable serializableExtra;
        Uc.AAnYcst.qLLw0g(this, p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this));
        super.onCreate(savedInstanceState);
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                overrideActivityTransition(0, 0, 0);
            } else {
                overridePendingTransition(0, 0);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        getWindow().setFlags(ConstantsKt.MINIMUM_BLOCK_SIZE, ConstantsKt.MINIMUM_BLOCK_SIZE);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        String stringExtra = getIntent().getStringExtra(GAUtil.POPUP_NAME);
        if (stringExtra != null) {
            this.popUpType = stringExtra;
        }
        this.dismissTime = getIntent().getLongExtra("reminderDismissTime", 0L);
        String stringExtra2 = getIntent().getStringExtra("storefront_ui_type");
        if (stringExtra2 == null) {
            stringExtra2 = "v2";
        }
        this.storefrontUiType = stringExtra2;
        if (SFConstants.COLLECT.equals(this.popUpType)) {
            p497q7.Lx1jI.pYrsb(this, q7.Lx1jI.AAnYcst.Restricted);
        }
        try {
            serializableExtra = getIntent().getSerializableExtra(SFConstants.ITEM_JSON);
        } catch (Exception unused) {
            serializableExtra = null;
        }
        if (serializableExtra == null) {
            pnM8H();
            finish();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new N1vNRFSd(null), 3, null);
        qH1ZRC(serializableExtra);
        awwDYus();
        hbAvDA5();
        mOqPmzTu();
        net.one97.paytm.homepage.utils.Lx1jI lx1jI = new net.one97.paytm.homepage.utils.Lx1jI(-1, "", "");
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        lx1jI.aNB31q(window);
        loUCr("HomeUpiMendateActivity popUp type " + this.popUpType);
        oXeC8(this.storefrontUiType);
        pWVfDNv().qLLw0g();
        if (Intrinsics.areEqual(this.popUpType, SFConstants.PAYMENT) || Intrinsics.areEqual(this.popUpType, "chat_push") || Intrinsics.areEqual(this.popUpType, SFConstants.P2P_REMINDER)) {
            l67YuttP();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.autoDismissHandler.removeCallbacks(this.autoDismissRunnable);
        pWVfDNv().zPJpxWz();
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        loUCr("On New Intent called");
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra(GAUtil.POPUP_NAME);
        if (stringExtra == null) {
            stringExtra = null;
        }
        loUCr("On New Intent called for " + ((Object) stringExtra));
        if (stringExtra == null || !Intrinsics.areEqual(stringExtra, SFConstants.COLLECT)) {
            return;
        }
        Serializable serializableExtra = intent.getSerializableExtra(SFConstants.ITEM_JSON);
        int size = this.popupItems.size();
        qH1ZRC(serializableExtra);
        if (size <= 1) {
            oTNo2();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getWindow().setBackgroundDrawableResource(R.color.transparent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().setBackgroundDrawableResource(R.color.transparent);
    }

    public final void p2PNotificationButtonClicked(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Item item = this.item;
        if (item != null) {
            yhZm6(this, item, "p2p_reminder_Pay", null, SFConstants.P2P_REMINDER, 4, null);
            DeeplLinkHandler.INSTANCE.handleDeepLink(this, item);
        }
        loUCr("paymentNotificationButtonClicked , closing popup");
        pShAnnp();
    }

    public final void pJRO5(final TextView textView, Item item, final TextView invisibleTv, final String text) {
        if (TextUtils.isEmpty(text) || TextUtils.isEmpty(item.getmAltImageUrl())) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        item.getmAltImageUrl();
        SFJsonObject customProperties = item.getCustomProperties();
        if (customProperties != null && !customProperties.containsKey("SPANNABLE_STRING_WITH_IMAGE")) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), item.getmAltImageUrl(), null, 2, null).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).sgCXktTD(B7.JQAVH.HIGH).uTIfLNK0(B7.N1vNRFSd.PREFER_RGB_565).gbFHS2(null, new RFQ3AA8(objectRef2, this, booleanRef, objectRef, textView));
            final int i10 = 2;
            invisibleTv.post(new Runnable() { // from class: net.one97.paytm.homepage.fragment.RkdvoZ
                @Override // java.lang.Runnable
                public final void run() {
                    HomeUpiMendateActivity.t6vEnjR(this.njNibPNp, text, objectRef, invisibleTv, textView, i10, objectRef2, booleanRef);
                }
            });
        } else {
            SFJsonObject customProperties2 = item.getCustomProperties();
            Object obj = customProperties2 != null ? customProperties2.get("SPANNABLE_STRING_WITH_IMAGE") : null;
            SpannableString spannableString = obj instanceof SpannableString ? (SpannableString) obj : null;
            textView.setText(spannableString != null ? spannableString : text);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void pShAnnp() {
        Window window = getWindow();
        androidx.core.view.ZIAa4n.aXYSYCVY(window, window.getDecorView()).ivfTYNl(false);
        String str = this.popUpType;
        switch (str.hashCode()) {
            case -68698650:
                if (str.equals(SFConstants.PAYMENT)) {
                    dJso1();
                    return;
                }
                break;
            case 956347043:
                if (str.equals(SFConstants.P2P_REMINDER)) {
                    xcLzV();
                    return;
                }
                break;
            case 1619995553:
                if (str.equals("chat_push")) {
                    sKXAQ1t();
                    return;
                }
                break;
            case 1667427594:
                if (str.equals(SFConstants.COLLECT)) {
                    kZTVc();
                    return;
                }
                break;
        }
        sKXAQ1t();
    }

    public final void paymentNotificationButtonClicked(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Item item = this.item;
        if (item != null) {
            yhZm6(this, item, this.PAYMENT_NOTIFICATION_VIEW_DETAILS, null, null, 12, null);
            DeeplLinkHandler.INSTANCE.handleDeepLink(this, item);
        }
        loUCr("paymentNotificationButtonClicked , closing popup");
        pShAnnp();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    public final void pnM8H() {
        p289jd.N1vNRFSd n1vNRFSd;
        switch (this.popUpType) {
            case "PAYMENT":
            case "p2p_reminder":
                n1vNRFSd = new p289jd.N1vNRFSd(jd.XbU7b.N1vNRFSd.aXYSYCVY, null, null, 6, null);
                break;
            case "chat_push":
                n1vNRFSd = new p289jd.N1vNRFSd(jd.XbU7b.RFQ3AA8.aXYSYCVY, null, null, 6, null);
                break;
            case "COLLECT":
                n1vNRFSd = new p289jd.N1vNRFSd(jd.XbU7b.RFQ3AA8.aXYSYCVY, null, null, 6, null);
                break;
            default:
                n1vNRFSd = new p289jd.N1vNRFSd(p289jd.XbU7b.C1474XbU7b.aXYSYCVY, null, null, 6, null);
                break;
        }
        k1LND7E1(EventType.HOME_EVENT, n1vNRFSd);
    }

    public final void qH1ZRC(Serializable model) {
        if (model instanceof ArrayList) {
            loUCr("handleModelSetup : model is Arraylist");
            k5jtefQd((ArrayList) model);
        } else if (model instanceof Item) {
            loUCr("handleModelSetup : model is Item");
            this.item = (Item) getIntent().getSerializableExtra(SFConstants.ITEM_JSON);
        }
    }

    public final void qOG2riO() {
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -100.0f, 0.0f);
        translateAnimation.setDuration(400L);
        translateAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.05f, 0.0f, 1.05f, 1, 0.5f, 0, -100.0f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.05f, 0.99f, 1.05f, 0.99f, 1, 0.5f, 0, -100.0f);
        scaleAnimation2.setDuration(50L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation2.setStartOffset(500L);
        ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.99f, 1.0f, 0.99f, 1.0f, 1, 0.5f, 0, 0.5f);
        scaleAnimation3.setDuration(50L);
        scaleAnimation3.setFillAfter(true);
        scaleAnimation3.setStartOffset(550L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(scaleAnimation2);
        animationSet.addAnimation(scaleAnimation3);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = this.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        homeUpiMandateContainerLayoutBinding.firstPopup.getRoot().startAnimation(e6J7pX());
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding3;
        }
        homeUpiMandateContainerLayoutBinding2.secondPopup.getRoot().setVisibility(4);
    }

    public final void rVUZ0kT(Drawable imageDrawable, String preCalculatedText, TextView textView) {
        SFJsonObject customProperties;
        if (imageDrawable == null || preCalculatedText == null) {
            return;
        }
        SpannableString spannableString = new SpannableString(preCalculatedText);
        int i10 = (int) (20 * getResources().getDisplayMetrics().density);
        imageDrawable.setBounds(0, 0, i10, i10);
        spannableString.setSpan(new MY3jR(imageDrawable), preCalculatedText.length() - 1, preCalculatedText.length(), 18);
        textView.setText(spannableString);
        Item item = this.item;
        if (item == null || (customProperties = item.getCustomProperties()) == null) {
            return;
        }
        customProperties.put("SPANNABLE_STRING_WITH_IMAGE", spannableString);
    }

    public final void rezJjFJo() {
        yhZm6(this, this.item, this.REMINDER_POPUP_CLOSED, null, null, 12, null);
        pShAnnp();
        loUCr("handleCloseIconClick() : closing popup reminder");
    }

    public final void rnrPz2FW(boolean first, Item item) {
        Boolean bool = this.isClickInProgress;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            this.isClickInProgress = bool2;
            yhZm6(this, item, this.REMINDER_PAY_CLICKED, null, null, 12, null);
            p740yc.RFQ3AA8.eLbhX59K().uYRSwDm(this, item != null ? item.getFilter() : null, p740yc.AAnYcst.EnumC2360AAnYcst.PAY, null);
        } else {
            loUCr("paymentButtonCLicked : first = " + first + " , click is in progress");
        }
    }

    public final void sKXAQ1t() {
        AnimationSet animationSetFUgw8K = fUgw8K();
        HomeUpiMandateChatPushLayoutBinding homeUpiMandateChatPushLayoutBinding = this.chatPushBinding;
        if (homeUpiMandateChatPushLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPushBinding");
            homeUpiMandateChatPushLayoutBinding = null;
        }
        homeUpiMandateChatPushLayoutBinding.popUpActivityLayout.startAnimation(animationSetFUgw8K);
        uvpAZ();
    }

    public final void ut8kMkOs(DismissRecoAction dismissAction) {
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        Item item = this.item;
        if (item == null) {
            return;
        }
        RecodismissalViewModel recodismissalViewModel = (RecodismissalViewModel) new androidx.lifecycle.KpPYc30(this).eszJ2B0a(RecodismissalViewModel.class);
        recodismissalViewModel.setCurrentItem(item);
        recodismissalViewModel.onDismissActionClicked(dismissAction, 0, item);
        k1LND7E1(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, null, SFConstants.SF_REFRESH_REMINDER, RecoUtils.INSTANCE.createReminderRemoveEventMetaData(item, String.valueOf(recodismissalViewModel.hashCode())), 14, null));
        yhZm6(this, item, this.REMINDER_POPUP_ACTION, dismissAction.getLabel(), null, 8, null);
        pShAnnp();
    }

    public final void uvpAZ() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                HomeUpiMendateActivity.v8p4FNN(this.njNibPNp);
            }
        }, 220L);
    }

    public final HashMap vuQglJb(Item item, String eventAction, String eventLabel, String eventLabel3) {
        HashMap map = new HashMap();
        map.put("vertical_name", "/");
        map.put("event_action", eventAction);
        if (eventLabel3 != null) {
            map.put("event_label3", eventLabel3);
        }
        if (item != null) {
            String str = item.getmId();
            if (str != null && str.length() != 0) {
                map.put("item_id", item.getmId().toString());
            }
            String itemType = item.getItemType();
            if (itemType != null && itemType.length() != 0) {
                map.put("item_type", item.getItemType().toString());
            }
            String parentId = item.getParentId();
            if (parentId != null && parentId.length() != 0) {
                map.put("view_id", item.getParentId().toString());
            }
        }
        map.put("screenName", "/");
        map.put("event_category", "header-notification");
        if (eventLabel != null) {
            map.put("event_label", eventLabel);
        }
        map.put(GAUtil.EVENT, "custom_event");
        map.put("is_dark", Boolean.valueOf(p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this)));
        return map;
    }

    public final void wF4dOnYr(boolean first, Item item) {
        Boolean bool = this.isClickInProgress;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            loUCr("dismissButtonCLicked : first = " + first + " , click is in progress");
            return;
        }
        this.isClickInProgress = bool2;
        loUCr("DismissButtonClicked : first = " + first + " , item : " + item);
        showLoader(first);
        yhZm6(this, item, this.REMINDER_DECLINED, null, null, 12, null);
        p740yc.RFQ3AA8.eLbhX59K().uYRSwDm(this, item != null ? item.getFilter() : null, p740yc.AAnYcst.EnumC2360AAnYcst.DECLINE, new LNd998w(first, item));
    }

    public final void wPmIc(ConstraintLayout popupRoot) {
        long j10;
        Intrinsics.checkNotNullParameter(popupRoot, "popupRoot");
        Item item = this.item;
        Nd.Lx1jI lx1jIZ8FYmQ = z8FYmQ(item != null ? item.getUniqueId() : null);
        if ((lx1jIZ8FYmQ != null ? lx1jIZ8FYmQ.getTxnId() : null) != null) {
            d2pAT(lx1jIZ8FYmQ, true, true, popupRoot);
            j10 = this.COLLECT_REQUEST_CLOSE_ANIMATION_DELAY;
        } else {
            j10 = 0;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.fragment.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                HomeUpiMendateActivity.oXxpXY(this.njNibPNp);
            }
        }, j10);
    }

    public final void x1WJE9FH(Nd.Lx1jI model, boolean first, boolean shouldDismiss) {
        if (model == null) {
            pShAnnp();
            return;
        }
        AnimationSet animationSetCatQJwg = catQJwg(model, first, shouldDismiss);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = null;
        if (first) {
            HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = this.containerBinding;
            if (homeUpiMandateContainerLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            } else {
                homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding2;
            }
            homeUpiMandateContainerLayoutBinding.firstPopupLl.startAnimation(animationSetCatQJwg);
            return;
        }
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding = homeUpiMandateContainerLayoutBinding3;
        }
        homeUpiMandateContainerLayoutBinding.secondPopupLl.startAnimation(animationSetCatQJwg);
    }

    public final void xcLzV() {
        AnimationSet animationSetFUgw8K = fUgw8K();
        HomeUpiMandateP2pReminderBinding homeUpiMandateP2pReminderBinding = this.p2pBinding;
        if (homeUpiMandateP2pReminderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("p2pBinding");
            homeUpiMandateP2pReminderBinding = null;
        }
        homeUpiMandateP2pReminderBinding.popUpActivityLayout.startAnimation(animationSetFUgw8K);
        uvpAZ();
    }

    public final void yfybksym(boolean first) {
        HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding != null) {
            if (first) {
                if (homeUpiMandateContainerLayoutBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding = null;
                }
                homeUpiMandateCollectLayoutBinding = homeUpiMandateContainerLayoutBinding.firstPopup;
            } else {
                if (homeUpiMandateContainerLayoutBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
                    homeUpiMandateContainerLayoutBinding = null;
                }
                homeUpiMandateCollectLayoutBinding = homeUpiMandateContainerLayoutBinding.secondPopup;
            }
            Intrinsics.checkNotNull(homeUpiMandateCollectLayoutBinding);
            loUCr("hideLoader");
            homeUpiMandateCollectLayoutBinding.paymentButton.setVisibility(0);
            homeUpiMandateCollectLayoutBinding.dismissButton.setVisibility(0);
            homeUpiMandateCollectLayoutBinding.buttonLoader.setVisibility(8);
            homeUpiMandateCollectLayoutBinding.buttonLoader.cancelAnimation();
        }
    }

    public final void ymaVJO(ImageView imageView, TextView initialsTextView, ImageView logoIcon, Item collectItem) {
        Integer numValueOf;
        if (Intrinsics.areEqual(this.popUpType, SFConstants.COLLECT)) {
            numValueOf = Integer.valueOf(p229he.XbU7b.home_bhim_placeholder);
        } else {
            numValueOf = Intrinsics.areEqual(this.popUpType, SFConstants.PAYMENT) ? null : Integer.valueOf(p229he.XbU7b.notification_pills_default);
        }
        if (collectItem == null) {
            collectItem = this.item;
        }
        if (collectItem != null) {
            if (Intrinsics.areEqual(this.popUpType, SFConstants.P2P_REMINDER)) {
                if (!TextUtils.isEmpty(collectItem.getmAltImageUrl())) {
                    if (initialsTextView != null) {
                        initialsTextView.setVisibility(8);
                    }
                    imageView.setVisibility(0);
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), collectItem.getmAltImageUrl(), null, 2, null).oZ7qYn().aB0u11(numValueOf), imageView, null, 2, null);
                } else if (TextUtils.isEmpty(collectItem.getNameIntial()) || initialsTextView == null) {
                    if (initialsTextView != null) {
                        initialsTextView.setVisibility(8);
                    }
                    imageView.setVisibility(0);
                    if (numValueOf != null) {
                        imageView.setImageResource(numValueOf.intValue());
                    }
                } else {
                    imageView.setVisibility(4);
                    initialsTextView.setVisibility(0);
                    initialsTextView.setText(collectItem.getNameIntial());
                    String nameIntial = collectItem.getNameIntial();
                    Intrinsics.checkNotNullExpressionValue(nameIntial, "getNameIntial(...)");
                    Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(nameIntial);
                    net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.eTQUrp(initialsTextView, ((Number) pairZDWsfFRp.getFirst()).intValue());
                    initialsTextView.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
                }
            } else if (!TextUtils.isEmpty(collectItem.getmImageUrl())) {
                if (initialsTextView != null) {
                    initialsTextView.setVisibility(8);
                }
                imageView.setVisibility(0);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), collectItem.getmImageUrl(), null, 2, null).oZ7qYn().aB0u11(numValueOf), imageView, null, 2, null);
            } else if (TextUtils.isEmpty(collectItem.getNameIntial()) || initialsTextView == null) {
                if (initialsTextView != null) {
                    initialsTextView.setVisibility(8);
                }
                imageView.setVisibility(0);
                if (numValueOf != null) {
                    imageView.setImageResource(numValueOf.intValue());
                }
            } else {
                imageView.setVisibility(4);
                initialsTextView.setVisibility(0);
                initialsTextView.setText(collectItem.getNameIntial());
                String nameIntial2 = collectItem.getNameIntial();
                Intrinsics.checkNotNullExpressionValue(nameIntial2, "getNameIntial(...)");
                Pair pairZDWsfFRp2 = Yc.W7Cnq5.zDWsfFRp(nameIntial2);
                net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.eTQUrp(initialsTextView, ((Number) pairZDWsfFRp2.getFirst()).intValue());
                initialsTextView.setTextColor(((Number) pairZDWsfFRp2.getSecond()).intValue());
            }
            if (Intrinsics.areEqual(this.popUpType, SFConstants.PAYMENT)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this);
                ItemCTA cta = collectItem.getCta();
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, cta != null ? cta.getIconImageUrl() : null, null, 2, null).oZ7qYn(), logoIcon, null, 2, null);
            }
        }
    }

    public final Nd.Lx1jI z8FYmQ(String txnId) {
        loUCr("getMatchingCollectModel called");
        if (txnId == null || txnId.length() == 0) {
            loUCr("getMatchingCollectModel || returning null as txnId is null");
            return null;
        }
        net.one97.paytm.homepage.utils.XbU7b xbU7b = net.one97.paytm.homepage.utils.XbU7b.eszJ2B0a;
        if (xbU7b.aXYSYCVY()) {
            return xbU7b.eszJ2B0a(txnId);
        }
        loUCr("getMatchingCollectModel || returning null as fragment is not alive");
        return null;
    }

    public final void zHXKq7(HomeUpiMandateCollectLayoutBinding binding, boolean shouldEnable, Item localItem) {
        if (localItem != null) {
            localItem.setMore(shouldEnable);
            int i10 = shouldEnable ? 0 : 8;
            int i11 = shouldEnable ? 8 : 0;
            String itemSubtitle = localItem.getItemSubtitle();
            if (itemSubtitle == null || itemSubtitle.length() == 0) {
                binding.bigAmountTv.setVisibility(8);
            } else {
                binding.bigAmountTv.setVisibility(i10);
            }
            binding.invisibleTv.setVisibility(i10);
            if (shouldEnable) {
                binding.titleTv.setTextSize(1, 20.0f);
                ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
                TextView titleTv = binding.titleTv;
                Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
                companion.setCustomFont(titleTv, binding.titleTv.getContext(), SFConstants.INTER_BOLD);
                binding.nameTv.setTextSize(1, 16.0f);
                TextView nameTv = binding.nameTv;
                Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
                companion.setCustomFont(nameTv, binding.titleTv.getContext(), SFConstants.INTER_BOLD);
            } else {
                binding.titleTv.setTextSize(1, 14.0f);
                ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
                TextView titleTv2 = binding.titleTv;
                Intrinsics.checkNotNullExpressionValue(titleTv2, "titleTv");
                companion2.setCustomFont(titleTv2, binding.titleTv.getContext(), SFConstants.INTER_REGULAR);
                binding.nameTv.setTextSize(1, 14.0f);
                TextView nameTv2 = binding.nameTv;
                Intrinsics.checkNotNullExpressionValue(nameTv2, "nameTv");
                companion2.setCustomFont(nameTv2, binding.titleTv.getContext(), SFConstants.INTER_REGULAR);
            }
            String longSubtitle = localItem.getLongSubtitle();
            if (longSubtitle == null || longSubtitle.length() == 0) {
                binding.mergedTextView.setVisibility(!shouldEnable ? 8 : 4);
            } else {
                binding.mergedTextView.setVisibility(i10);
            }
            binding.actionButtonContainer.setVisibility(i10);
            loUCr("updateViews : shouldEnable = " + shouldEnable + " for " + binding + " , visibility = " + i10);
            binding.paymentButton.setVisibility(i10);
            binding.paymentButtonView.setVisibility(i10);
            binding.knowMoreBtn.setVisibility(i11);
            binding.buttonLoader.setVisibility(8);
            binding.dismissButton.setVisibility(0);
            binding.mergedTextDividerView.setVisibility(i10);
            binding.upiIdView.setVisibility(i10);
            binding.bottomPaddingView.setVisibility(i10);
            ViewGroup.LayoutParams layoutParams = binding.popupCardClose.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(shouldEnable ? 18 : 10);
            }
            binding.nameTv.setMaxLines(2);
            if (!shouldEnable || TextUtils.isEmpty(localItem.getmAltImageUrl())) {
                binding.nameTv.setText(localItem.getmName());
            } else {
                String str = localItem.getmName() + " WW";
                binding.invisibleTv.setText(str);
                TextView nameTv3 = binding.nameTv;
                Intrinsics.checkNotNullExpressionValue(nameTv3, "nameTv");
                TextView invisibleTv = binding.invisibleTv;
                Intrinsics.checkNotNullExpressionValue(invisibleTv, "invisibleTv");
                pJRO5(nameTv3, localItem, invisibleTv, str);
            }
        }
        a3NdtE(binding, localItem);
    }

    public final void zQo6G(Item item, String eventAction, String eventLabel, String eventLabel3) {
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", vuQglJb(item, eventAction, eventLabel, eventLabel3), this);
    }

    public final void nQhc4EwB() {
        yhZm6(this, (Item) CollectionsKt.getOrNull(this.popupItems, 0), this.BILL_REMINDER_COLLAPSED_POPUP_CLICKED, null, null, 12, null);
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding = this.containerBinding;
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding2 = null;
        if (homeUpiMandateContainerLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
            homeUpiMandateContainerLayoutBinding = null;
        }
        HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding = homeUpiMandateContainerLayoutBinding.firstPopup;
        Intrinsics.checkNotNullExpressionValue(homeUpiMandateCollectLayoutBinding, COsHXoE.InXUiP);
        zHXKq7(homeUpiMandateCollectLayoutBinding, true, (Item) CollectionsKt.getOrNull(this.popupItems, 0));
        HomeUpiMandateContainerLayoutBinding homeUpiMandateContainerLayoutBinding3 = this.containerBinding;
        if (homeUpiMandateContainerLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerBinding");
        } else {
            homeUpiMandateContainerLayoutBinding2 = homeUpiMandateContainerLayoutBinding3;
        }
        HomeUpiMandateCollectLayoutBinding secondPopup = homeUpiMandateContainerLayoutBinding2.secondPopup;
        Intrinsics.checkNotNullExpressionValue(secondPopup, "secondPopup");
        zHXKq7(secondPopup, false, (Item) CollectionsKt.getOrNull(this.popupItems, 1));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Animation.AnimationListener {
        public final /* synthetic */ Nd.Lx1jI gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ HomeUpiMendateActivity vo5p9AUA;

        public W7Cnq5(boolean z10, HomeUpiMendateActivity homeUpiMendateActivity, Nd.Lx1jI lx1jI) {
            this.njNibPNp = z10;
            this.vo5p9AUA = homeUpiMendateActivity;
            this.gmzPK = lx1jI;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.njNibPNp) {
                this.vo5p9AUA.pnM8H();
                this.vo5p9AUA.notifyHomepageForPopupDismiss = false;
                this.vo5p9AUA.finish();
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        this.vo5p9AUA.overrideActivityTransition(1, 0, 0);
                    } else {
                        this.vo5p9AUA.overridePendingTransition(0, 0);
                    }
                } catch (Exception e10) {
                    String unused = this.vo5p9AUA.TAG;
                    e10.getMessage();
                }
                net.one97.paytm.homepage.utils.XbU7b.eszJ2B0a.eLbhX59K(this.gmzPK.getTxnId(), true);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Animation.AnimationListener {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ HomeUpiMendateActivity vo5p9AUA;

        public XbU7b(boolean z10, HomeUpiMendateActivity homeUpiMendateActivity) {
            this.njNibPNp = z10;
            this.vo5p9AUA = homeUpiMendateActivity;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.njNibPNp) {
                this.vo5p9AUA.pnM8H();
                this.vo5p9AUA.finish();
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        this.vo5p9AUA.overrideActivityTransition(1, 0, 0);
                    } else {
                        this.vo5p9AUA.overridePendingTransition(0, 0);
                    }
                } catch (Exception e10) {
                    String unused = this.vo5p9AUA.TAG;
                    e10.getMessage();
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public static final void cHqesYC(View view) {
    }

    public static final void xdu68(View view) {
    }

    public final void loUCr(String msg) {
    }
}
