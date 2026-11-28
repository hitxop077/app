package net.one97.paytm.v2.features.scratchcard.v2;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.D4KLUvX;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.Data;
import net.one97.paytm.common.entity.vipcashback.GratificationDataModel;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardFluxModel;
import net.one97.paytm.common.entity.vipcashback.ScratchCardSectionListData;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.v2.utils.StatusBarBaseActivity;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.fragment.Db8eU7XV;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.view.CustomScratchableRelativeLayout;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 Õ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Ö\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\r0!j\b\u0012\u0004\u0012\u00020\r`\"2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010\u001eJ\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\u0006J;\u00104\u001a\u00020\u00072\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u001a\u00103\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010!j\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\"H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b:\u00109J\u0017\u0010;\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b;\u00109J\u0017\u0010<\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b<\u00109J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0006J\u001f\u0010A\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u000206H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00072\u0006\u0010@\u001a\u000206H\u0002¢\u0006\u0004\bC\u00109J\u0017\u0010D\u001a\u00020\u00072\u0006\u0010@\u001a\u000206H\u0002¢\u0006\u0004\bD\u00109J\u0017\u0010E\u001a\u00020\u00072\u0006\u0010@\u001a\u000206H\u0002¢\u0006\u0004\bE\u00109J'\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\r0!j\b\u0012\u0004\u0012\u00020\r`\"2\u0006\u0010@\u001a\u000206H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0006J'\u0010J\u001a\u00020\u00072\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\r0!j\b\u0012\u0004\u0012\u00020\r`\"H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0006J\u0017\u0010O\u001a\u00020\u00072\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJE\u0010V\u001a\u00020\u00072\u0006\u0010R\u001a\u00020Q2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0!2\u0006\u0010T\u001a\u00020\r2\u0006\u0010U\u001a\u00020\rH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0007H\u0002¢\u0006\u0004\bX\u0010\u0006J\u000f\u0010Y\u001a\u00020\u0007H\u0002¢\u0006\u0004\bY\u0010\u0006J\u0019\u0010[\u001a\u0004\u0018\u00010\u001b2\u0006\u0010Z\u001a\u00020\u001bH\u0002¢\u0006\u0004\b[\u0010\\J\u0019\u0010_\u001a\u00020\u00072\b\u0010^\u001a\u0004\u0018\u00010]H\u0014¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH\u0014¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\u0007¢\u0006\u0004\bd\u0010\u0006J\u0019\u0010f\u001a\u00020\u00072\b\u0010e\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0007H\u0016¢\u0006\u0004\bh\u0010\u0006J\u0017\u0010j\u001a\u00020\u00072\u0006\u0010i\u001a\u00020QH\u0014¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u0007¢\u0006\u0004\bl\u0010\u0006J\u000f\u0010m\u001a\u00020\u0007H\u0017¢\u0006\u0004\bm\u0010\u0006J\u000f\u0010n\u001a\u00020\u0007H\u0014¢\u0006\u0004\bn\u0010\u0006J\u000f\u0010o\u001a\u00020\u0007H\u0014¢\u0006\u0004\bo\u0010\u0006J\u000f\u0010p\u001a\u00020\u0007H\u0014¢\u0006\u0004\bp\u0010\u0006J\r\u0010q\u001a\u00020\u0007¢\u0006\u0004\bq\u0010\u0006J\u0017\u0010s\u001a\u0004\u0018\u00010>2\u0006\u0010r\u001a\u00020\r¢\u0006\u0004\bs\u0010tJ^\u0010u\u001a\u00020\u00072\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u00101\u001a\u0004\u0018\u00010\r2\b\u00102\u001a\u0004\u0018\u00010\r2\u001a\u00103\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010!j\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\"2\b\u0010T\u001a\u0004\u0018\u00010\r2\b\u0010U\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\bu\u0010WR\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR&\u0010|\u001a\u0012\u0012\u0004\u0012\u0002060!j\b\u0012\u0004\u0012\u000206`\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u008b\u0001\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008d\u0001\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u0019\u0010\u008f\u0001\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u001a\u0010\u0097\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0092\u0001R\u001a\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010 \u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009d\u0001R\u0019\u0010£\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¦\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010¨\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¥\u0001R\u0019\u0010ª\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¢\u0001R\u0019\u0010¬\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¢\u0001R*\u0010´\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R*\u0010¼\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R^\u0010Ä\u0001\u001aI\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0012\u0018\u0012\u0016\u0018\u00010¾\u0001¢\u0006\u000e\b¿\u0001\u0012\t\bÀ\u0001\u0012\u0004\b\b(?\u0012\u0018\u0012\u0016\u0018\u000106¢\u0006\u000f\b¿\u0001\u0012\n\bÀ\u0001\u0012\u0005\b\b(Á\u0001\u0012\u0004\u0012\u00020\u00070½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R>\u0010Ë\u0001\u001a$\u0012\u0019\u0012\u0017\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030Æ\u0001\u0012\u0004\u0012\u00020\u00070Å\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001a\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R(\u0010Ô\u0001\u001a\u00020>8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÐ\u0001\u0010\u008a\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0005\bÓ\u0001\u0010g¨\u0006×\u0001"}, d2 = {"Lnet/one97/paytm/v2/features/scratchcard/v2/V2ScratchCardCarouselActivity;", "Lnet/one97/paytm/v2/utils/StatusBarBaseActivity;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/v2/features/scratchcard/v2/O0DWnU$AAnYcst;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "", "hbAvDA5", "eLTtT", "verQq", "uvpAZ", "k5jtefQd", "", "originalRedemptionType", "", "eKMa02P", "(Ljava/lang/String;)Z", "dtqdTx", "awwDYus", "", "colorArray", "", "radiiArray", "zHXKq7", "([I[F)V", "ii763sXT", "", "position", "bHQIPFRl", "(I)V", "index", "scratchCardEvent", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "oXeC8", "(ILjava/lang/String;)Ljava/util/ArrayList;", "isSmoothScroll", "v8p4FNN", "(IZ)V", "deeplink", "qg4zObi", "(Ljava/lang/String;)V", "iQdQxA", "qH1ZRC", "bPMWP", "aYNvW", "xdu68", "h8vFiYqL", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "labels", "rVUZ0kT", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "scratchCardData", "cHqesYC", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "nQhc4EwB", "gYrer6", "dJso1", "pnM8H", "Landroid/view/View;", SFConstants.VIEW, "mCardInfo", "jMJwZ", "(Landroid/view/View;Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "kZTVc", "sKXAQ1t", "sxFvHXY", "jm5yZfKh", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)Ljava/util/ArrayList;", "lCjgB6Qn", "xUx1Ru", "jbJcSKo", "(Ljava/util/ArrayList;)V", "zECWbFJ", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardFluxModel;", "scratchCardFluxModel", "xcLzV", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardFluxModel;)V", "Landroid/content/Context;", "context", "eventLabels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "aIDER", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "eYV4OT", "y2LsG", "fromIndex", "idA9qq", "(I)Ljava/lang/Integer;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "ujRx4Hw0", "v", "onClick", "(Landroid/view/View;)V", "onLoadMore", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "fl0uGCpi", "onBackPressed", "onPause", "onResume", "onDestroy", "kizXFy", "scratchCardId", "z8FYmQ", "(Ljava/lang/String;)Landroid/view/View;", "mnnFu", "Lnet/one97/paytm/v2/features/scratchcard/v2/O0DWnU;", "zYD7SXW6", "Lnet/one97/paytm/v2/features/scratchcard/v2/O0DWnU;", "scratchCardCarouselAdapter", "xINpNt2d", "Ljava/util/ArrayList;", "scratchCardList", "Landroidx/viewpager2/widget/ViewPager2;", "fdmP9GD", "Landroidx/viewpager2/widget/ViewPager2;", "rvCarousel", "Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "vskcqLTQ", "Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "scratchCardViewModel", "Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/DealOfferViewModel;", "pz7TsV", "Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/DealOfferViewModel;", "dealOfferViewModel", "dNE3s", "Landroid/view/View;", "cashbackWonView", "i2VlO", "cashbackPointsView", "zigsCJW", "cashbackVouchersView", "Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "ca3iT", "Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "cashbackWonCount", "bBHqyf", "cashbackPointsCount", "xnFvJEz", "cashbackVoucherCount", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cOkM2", "Landroidx/constraintlayout/widget/ConstraintLayout;", "topHeaderSection", "sRtu3PUY", "Ljava/lang/String;", "SCRATCHCARD_COUNT", "ytgMq", "HAS_NEXT", "lw3QOa", "Z", "isPaginationNeeded", "qLTwSRg", "I", "currentVisibleCardPosition", "kEFka3", "scratchcardCount", "nhkrxQ", "isApiOrAnimationWorking", "gzG2nSGx", "isSpinWheelEventReceived", "Landroidx/viewpager2/widget/ViewPager2$Lx1jI;", "aunfN", "Landroidx/viewpager2/widget/ViewPager2$Lx1jI;", "jpIDt", "()Landroidx/viewpager2/widget/ViewPager2$Lx1jI;", "wfoNLtWI", "(Landroidx/viewpager2/widget/ViewPager2$Lx1jI;)V", "pageTransformer", "", "lxTJQA", "F", "getPageTranslationX", "()F", "setPageTranslationX", "(F)V", "pageTranslationX", "Lkotlin/Function4;", "Landroid/view/ViewGroup;", "Lkotlin/ParameterName;", "name", TooltipItemAddressModel.TYPE_ITEM, "c7YX1WU9", "Lkotlin/jvm/functions/Function4;", "itemCallback", "Lkotlin/Function1;", "LZp/AAnYcst;", "unpHX", "Lkotlin/jvm/functions/Function1;", "mOqPmzTu", "()Lkotlin/jvm/functions/Function1;", "headerItemCallbackListener", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "jac3rpKK", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "egwiL", "pWVfDNv", "()Landroid/view/View;", "setBackgroundForBottomSheetView", "backgroundForBottomSheetView", "hPPIn", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V2ScratchCardCarouselActivity extends StatusBarBaseActivity implements View.OnClickListener, O0DWnU.AAnYcst, net.one97.paytm.referral.utility.AAnYcst {
    public static final int tEbMphw = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public ViewPager2.Lx1jI pageTransformer;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public CounterAnimationTextView cashbackPointsCount;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ConstraintLayout topHeaderSection;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CounterAnimationTextView cashbackWonCount;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public View cashbackWonView;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public View backgroundForBottomSheetView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ViewPager2 rvCarousel;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean isSpinWheelEventReceived;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public View cashbackPointsView;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public BottomSheetDialog bottomSheetDialog;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public int scratchcardCount;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean isPaginationNeeded;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public float pageTranslationX;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean isApiOrAnimationWorking;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public DealOfferViewModel dealOfferViewModel;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public int currentVisibleCardPosition;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ScratchCardViewModel scratchCardViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public CounterAnimationTextView cashbackVoucherCount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public O0DWnU scratchCardCarouselAdapter;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public View cashbackVouchersView;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR gmzPK = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList scratchCardList = new ArrayList();

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final String SCRATCHCARD_COUNT = "scratch_card_count";

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final String HAS_NEXT = "has_next";

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Function4 itemCallback = new Function4() { // from class: net.one97.paytm.v2.features.scratchcard.v2.GU39Hcg
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return V2ScratchCardCarouselActivity.nZA6mbkU(this.njNibPNp, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (ViewGroup) obj3, (ScratchCardData) obj4);
        }
    };

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Function1 headerItemCallbackListener = new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.HicDZW
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return V2ScratchCardCarouselActivity.rezJjFJo(this.njNibPNp, (Zp.AAnYcst) obj);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ ScratchCardFluxModel $scratchCardFluxModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ScratchCardFluxModel scratchCardFluxModel, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$scratchCardFluxModel = scratchCardFluxModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return V2ScratchCardCarouselActivity.this.new AAnYcst(this.$scratchCardFluxModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(V2ScratchCardCarouselActivity.this);
                if (Intrinsics.areEqual(pref.bsO5Vo("spin_wheel_caching_key", "", false), "")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(this.$scratchCardFluxModel.getUniqueId(), ZQB7k.eszJ2B0a.ivfTYNl());
                    pref.wtGiK9b("spin_wheel_caching_key", jSONObject.toString(), false);
                } else {
                    String strBsO5Vo = pref.bsO5Vo("spin_wheel_caching_key", "", false);
                    JSONObject jSONObject2 = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : null;
                    if (jSONObject2 != null && (!jSONObject2.has(this.$scratchCardFluxModel.getUniqueId()))) {
                        jSONObject2.put(this.$scratchCardFluxModel.getUniqueId(), ZQB7k.eszJ2B0a.ivfTYNl());
                        pref.wtGiK9b("spin_wheel_caching_key", jSONObject2.toString(), false);
                    }
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$eventLabels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, null, this.$screenName, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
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
    public static final class W7Cnq5 extends ViewPager2.HicDZW {
        public W7Cnq5() {
        }

        public static final void eLbhX59K(ScratchCardData scratchCardData, int i10) {
            net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a.q1ORKN(scratchCardData.unlocksAtTime, i10, scratchCardData.lockedCardView, scratchCardData);
        }

        public static final void zDWsfFRp(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, ScratchCardData scratchCardData, int i10) {
            String scratchCardId = scratchCardData.scratchCardId;
            Intrinsics.checkNotNullExpressionValue(scratchCardId, "scratchCardId");
            View viewZ8FYmQ = v2ScratchCardCarouselActivity.z8FYmQ(scratchCardId);
            net.one97.paytm.vipcashback.utils.EY5bX.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a;
            String expireAt = scratchCardData.expireAt;
            Intrinsics.checkNotNullExpressionValue(expireAt, "expireAt");
            mY3jR.q1ORKN(Long.valueOf(Long.parseLong(expireAt)), i10, viewZ8FYmQ, scratchCardData);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrollStateChanged(int i10) {
            super.onPageScrollStateChanged(i10);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(final int i10) {
            String str;
            Zp.AAnYcst aAnYcst;
            Object fourth;
            Zp.AAnYcst aAnYcst2;
            Object fourth2;
            Zp.AAnYcst aAnYcst3;
            Object fourth3;
            super.onPageSelected(i10);
            net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a.aXYSYCVY();
            if (V2ScratchCardCarouselActivity.this.scratchCardList.size() == 0) {
                return;
            }
            Object obj = V2ScratchCardCarouselActivity.this.scratchCardList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final ScratchCardData scratchCardData = (ScratchCardData) obj;
            ScratchCardViewModel scratchCardViewModel = null;
            if (scratchCardData.isLockedCard) {
                ViewPager2 viewPager2 = V2ScratchCardCarouselActivity.this.rvCarousel;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                    viewPager2 = null;
                }
                viewPager2.post(new Runnable() { // from class: net.one97.paytm.v2.features.scratchcard.v2.I1KGSb0S
                    @Override // java.lang.Runnable
                    public final void run() {
                        V2ScratchCardCarouselActivity.W7Cnq5.eLbhX59K(scratchCardData, i10);
                    }
                });
            } else if (scratchCardData.showExpiryTimer && !scratchCardData.isCardScratched) {
                ViewPager2 viewPager3 = V2ScratchCardCarouselActivity.this.rvCarousel;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                    viewPager3 = null;
                }
                final V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity = V2ScratchCardCarouselActivity.this;
                viewPager3.post(new Runnable() { // from class: net.one97.paytm.v2.features.scratchcard.v2.UjGBKKw
                    @Override // java.lang.Runnable
                    public final void run() {
                        V2ScratchCardCarouselActivity.W7Cnq5.zDWsfFRp(v2ScratchCardCarouselActivity, scratchCardData, i10);
                    }
                });
            }
            ScratchCardViewModel scratchCardViewModel2 = V2ScratchCardCarouselActivity.this.scratchCardViewModel;
            if (scratchCardViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel2 = null;
            }
            androidx.lifecycle.AfGFIA cashbackVouchersHighlight = scratchCardViewModel2.getCashbackVouchersHighlight();
            if (cashbackVouchersHighlight != null && (aAnYcst3 = (Zp.AAnYcst) cashbackVouchersHighlight.getValue()) != null && (fourth3 = aAnYcst3.getFourth()) != null) {
                V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity2 = V2ScratchCardCarouselActivity.this;
                if (((Boolean) fourth3).booleanValue()) {
                    ScratchCardViewModel scratchCardViewModel3 = v2ScratchCardCarouselActivity2.scratchCardViewModel;
                    if (scratchCardViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                        scratchCardViewModel3 = null;
                    }
                    scratchCardViewModel3.getCashbackVouchersHighlight().setValue(new Zp.AAnYcst("", 0, 0, Boolean.FALSE, v2ScratchCardCarouselActivity2.scratchCardList.get(i10)));
                }
            }
            ScratchCardViewModel scratchCardViewModel4 = V2ScratchCardCarouselActivity.this.scratchCardViewModel;
            if (scratchCardViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel4 = null;
            }
            androidx.lifecycle.AfGFIA cashbackPointsHighlight = scratchCardViewModel4.getCashbackPointsHighlight();
            if (cashbackPointsHighlight != null && (aAnYcst2 = (Zp.AAnYcst) cashbackPointsHighlight.getValue()) != null && (fourth2 = aAnYcst2.getFourth()) != null) {
                V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity3 = V2ScratchCardCarouselActivity.this;
                if (((Boolean) fourth2).booleanValue()) {
                    ScratchCardViewModel scratchCardViewModel5 = v2ScratchCardCarouselActivity3.scratchCardViewModel;
                    if (scratchCardViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                        scratchCardViewModel5 = null;
                    }
                    scratchCardViewModel5.getCashbackPointsHighlight().setValue(new Zp.AAnYcst("", 0, 0, Boolean.FALSE, v2ScratchCardCarouselActivity3.scratchCardList.get(i10)));
                }
            }
            ScratchCardViewModel scratchCardViewModel6 = V2ScratchCardCarouselActivity.this.scratchCardViewModel;
            if (scratchCardViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel6 = null;
            }
            androidx.lifecycle.AfGFIA cashbackWonHighlight = scratchCardViewModel6.getCashbackWonHighlight();
            if (cashbackWonHighlight != null && (aAnYcst = (Zp.AAnYcst) cashbackWonHighlight.getValue()) != null && (fourth = aAnYcst.getFourth()) != null) {
                V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity4 = V2ScratchCardCarouselActivity.this;
                if (((Boolean) fourth).booleanValue()) {
                    ScratchCardViewModel scratchCardViewModel7 = v2ScratchCardCarouselActivity4.scratchCardViewModel;
                    if (scratchCardViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    } else {
                        scratchCardViewModel = scratchCardViewModel7;
                    }
                    scratchCardViewModel.getCashbackWonHighlight().setValue(new Zp.AAnYcst("", 0, 0, Boolean.FALSE, v2ScratchCardCarouselActivity4.scratchCardList.get(i10)));
                }
            }
            V2ScratchCardCarouselActivity.this.bHQIPFRl(i10);
            ((ScratchCardData) V2ScratchCardCarouselActivity.this.scratchCardList.get(i10)).isCardViewedInCarousel = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(((ScratchCardData) V2ScratchCardCarouselActivity.this.scratchCardList.get(i10)).isCardScratched ? "scratched" : "unscratched");
            String str2 = "";
            arrayList.add("");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            arrayList.add(sb2.toString());
            if (V2ScratchCardCarouselActivity.this.currentVisibleCardPosition < i10) {
                arrayList.add("");
                ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(V2ScratchCardCarouselActivity.this.scratchCardList, i10);
                if (scratchCardData2 != null && (str = scratchCardData2.type) != null) {
                    str2 = str;
                }
                arrayList.add(str2);
                V2ScratchCardCarouselActivity.this.rVUZ0kT("cashback_offers", "scratch_card_left_swipe", arrayList);
            } else if (V2ScratchCardCarouselActivity.this.currentVisibleCardPosition > i10) {
                V2ScratchCardCarouselActivity.this.rVUZ0kT("cashback_offers", "scratch_card_right_swipe", arrayList);
            }
            if (V2ScratchCardCarouselActivity.this.currentVisibleCardPosition != i10 && !((ScratchCardData) V2ScratchCardCarouselActivity.this.scratchCardList.get(i10)).isCardScratched) {
                V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity5 = V2ScratchCardCarouselActivity.this;
                v2ScratchCardCarouselActivity5.rVUZ0kT("cashback_offers", "scratch_card_viewed", v2ScratchCardCarouselActivity5.oXeC8(i10, "scratch_card_viewed"));
            }
            V2ScratchCardCarouselActivity.this.currentVisibleCardPosition = i10;
        }
    }

    public static final void a3NdtE(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, ArrayList arrayList) {
        v2ScratchCardCarouselActivity.scratchCardList = arrayList;
        v2ScratchCardCarouselActivity.hbAvDA5();
        DealOfferViewModel dealOfferViewModel = v2ScratchCardCarouselActivity.dealOfferViewModel;
        if (dealOfferViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel = null;
        }
        v2ScratchCardCarouselActivity.bPMWP(dealOfferViewModel.getItemClickPosition());
    }

    public static final Unit aDAs2Wj(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Zp.AAnYcst aAnYcst) {
        v2ScratchCardCarouselActivity.awwDYus();
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = aAnYcst.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        CounterAnimationTextView counterAnimationTextView = null;
        if (((Boolean) fourth).booleanValue()) {
            Object second = aAnYcst.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) second).intValue();
            Ref.IntRef intRef = new Ref.IntRef();
            Object third = aAnYcst.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
            intRef.element = ((Integer) third).intValue();
            int i10 = Mp.LNd998w.color_00B8F5;
            v2ScratchCardCarouselActivity.zHXKq7(new int[]{v2ScratchCardCarouselActivity.getColor(i10), v2ScratchCardCarouselActivity.getColor(i10)}, new float[]{25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f});
            View view = v2ScratchCardCarouselActivity.cashbackWonView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
                view = null;
            }
            view.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(v2ScratchCardCarouselActivity, Mp.XbU7b.cashback_gradient_border));
            CounterAnimationTextView counterAnimationTextView2 = v2ScratchCardCarouselActivity.cashbackWonCount;
            if (counterAnimationTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
                counterAnimationTextView2 = null;
            }
            counterAnimationTextView2.setTextColor(v2ScratchCardCarouselActivity.getColor(i10));
            CounterAnimationTextView counterAnimationTextView3 = v2ScratchCardCarouselActivity.cashbackWonCount;
            if (counterAnimationTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
                counterAnimationTextView3 = null;
            }
            counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(true).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, intRef.element);
            CounterAnimationTextView counterAnimationTextView4 = v2ScratchCardCarouselActivity.cashbackWonCount;
            if (counterAnimationTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
            } else {
                counterAnimationTextView = counterAnimationTextView4;
            }
            counterAnimationTextView.jAM6dcNA(v2ScratchCardCarouselActivity.new XbU7b(intRef));
            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "CASHBACK", String.valueOf(intRef.element), false, 4, null);
        } else {
            View view2 = v2ScratchCardCarouselActivity.cashbackWonView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
                view2 = null;
            }
            view2.setBackground(CommonMethods.eszJ2B0a.oqgjooY(v2ScratchCardCarouselActivity, Mp.LNd998w.color_15304F, 20.0f, 20.0f));
            CounterAnimationTextView counterAnimationTextView5 = v2ScratchCardCarouselActivity.cashbackWonCount;
            if (counterAnimationTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
            } else {
                counterAnimationTextView = counterAnimationTextView5;
            }
            counterAnimationTextView.setTextColor(v2ScratchCardCarouselActivity.getColor(Mp.LNd998w.white));
        }
        return Unit.INSTANCE;
    }

    private final void aIDER(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new GU39Hcg(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }

    public static final void b2Rm3GCi(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setDraggable(false);
            bottomSheetBehaviorFrom.setPeekHeight(0);
            viewFindViewById.getLayoutParams().height = -2;
        }
    }

    public static final void bbm3Ae8Q(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, ArrayList arrayList, View view) {
        ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.lLajV96G();
        v2ScratchCardCarouselActivity.lCjgB6Qn();
        v2ScratchCardCarouselActivity.mnnFu(v2ScratchCardCarouselActivity, "bottomsheet_widget", "exit_clicked", arrayList, "/bottomsheet", "cashback");
    }

    public static final void cVesuPTl(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity) {
        v2ScratchCardCarouselActivity.isApiOrAnimationWorking = false;
        ViewPager2 viewPager2 = v2ScratchCardCarouselActivity.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.setUserInputEnabled(true);
    }

    public static final void catQJwg(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Boolean bool) {
        v2ScratchCardCarouselActivity.scratchcardCount++;
        C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(v2ScratchCardCarouselActivity);
        pref.eTQUrp(v2ScratchCardCarouselActivity.SCRATCHCARD_COUNT, C6.AAnYcst.jAM6dcNA(pref, v2ScratchCardCarouselActivity.SCRATCHCARD_COUNT, -1, false, 4, null) - 1, false);
        net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst aAnYcst = new net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst(new net.one97.paytm.vipcashback.helper.H8UuVVi().yiLiUsMh(v2ScratchCardCarouselActivity));
        C6.AAnYcst.jAM6dcNA(pref, v2ScratchCardCarouselActivity.SCRATCHCARD_COUNT, -1, false, 4, null);
        aAnYcst.toString();
        net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.eLbhX59K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit dxmdhl6(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Ref.IntRef intRef, Ref.ObjectRef objectRef) {
        ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.p9kPGd(intRef.element, (ScratchCardData) objectRef.element);
        T t10 = objectRef.element;
        v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "promo_deal_requested", CollectionsKt.arrayListOf("", ((ScratchCardData) t10).originalRedeemptionType, "", "", ((ScratchCardData) t10).type));
        return Unit.INSTANCE;
    }

    public static final void egPsQi(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, View page, float f10) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setTranslationX((-v2ScratchCardCarouselActivity.pageTranslationX) * f10);
    }

    public static final Unit ekiPo(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, CashBackTxnOrderStatus cashBackTxnOrderStatus) {
        int currentCardPosition = cashBackTxnOrderStatus != null ? cashBackTxnOrderStatus.getCurrentCardPosition() : -1;
        if (currentCardPosition != -1) {
            Object obj = v2ScratchCardCarouselActivity.scratchCardList.get(currentCardPosition);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ScratchCardData scratchCardData = (ScratchCardData) obj;
            String str = scratchCardData.originalRedeemptionType;
            if (str == null) {
                str = "";
            }
            v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "promo_request_failed", CollectionsKt.arrayListOf("", str, "", "", scratchCardData.type));
        }
        return Unit.INSTANCE;
    }

    public static final void fNlKEW8(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Pair pair) {
        if (v2ScratchCardCarouselActivity.isPaginationNeeded) {
            C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(v2ScratchCardCarouselActivity);
            pref.eTQUrp(v2ScratchCardCarouselActivity.SCRATCHCARD_COUNT, ((Number) pair.getFirst()).intValue() - v2ScratchCardCarouselActivity.scratchcardCount, false);
            pref.eImdmIyv(v2ScratchCardCarouselActivity.HAS_NEXT, ((Boolean) pair.getSecond()).booleanValue(), false);
            net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst aAnYcst = new net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst(new net.one97.paytm.vipcashback.helper.H8UuVVi().yiLiUsMh(v2ScratchCardCarouselActivity));
            C6.AAnYcst.jAM6dcNA(pref, v2ScratchCardCarouselActivity.SCRATCHCARD_COUNT, -1, false, 4, null);
            aAnYcst.toString();
            net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.eLbhX59K();
        }
        v2ScratchCardCarouselActivity.isPaginationNeeded = false;
    }

    public static final void gPR8wSDL(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, View view) {
        ArrayList arrayList = new ArrayList();
        ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
        ScratchCardViewModel scratchCardViewModel2 = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        arrayList.add(scratchCardViewModel.getSfExitBsSubtitle());
        ScratchCardViewModel scratchCardViewModel3 = v2ScratchCardCarouselActivity.scratchCardViewModel;
        if (scratchCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        } else {
            scratchCardViewModel2 = scratchCardViewModel3;
        }
        arrayList.add(String.valueOf(scratchCardViewModel2.getExitUnscratchedScCount()));
        arrayList.add("transparent screen click");
        v2ScratchCardCarouselActivity.jbJcSKo(arrayList);
    }

    public static final boolean kNsovV(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
        ScratchCardViewModel scratchCardViewModel2 = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        arrayList.add(scratchCardViewModel.getSfExitBsSubtitle());
        ScratchCardViewModel scratchCardViewModel3 = v2ScratchCardCarouselActivity.scratchCardViewModel;
        if (scratchCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        } else {
            scratchCardViewModel2 = scratchCardViewModel3;
        }
        arrayList.add(String.valueOf(scratchCardViewModel2.getExitUnscratchedScCount()));
        arrayList.add(YiyAhAFssd.nypkf);
        v2ScratchCardCarouselActivity.jbJcSKo(arrayList);
        return false;
    }

    public static final Unit l67YuttP(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Zp.AAnYcst aAnYcst) {
        v2ScratchCardCarouselActivity.awwDYus();
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = aAnYcst.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        CounterAnimationTextView counterAnimationTextView = null;
        if (((Boolean) fourth).booleanValue()) {
            Object second = aAnYcst.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) second).intValue();
            Object third = aAnYcst.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) third).intValue();
            int i10 = Mp.LNd998w.color_00B8F5;
            v2ScratchCardCarouselActivity.zHXKq7(new int[]{v2ScratchCardCarouselActivity.getColor(i10), v2ScratchCardCarouselActivity.getColor(i10)}, new float[]{25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f});
            View view = v2ScratchCardCarouselActivity.cashbackVouchersView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVouchersView");
                view = null;
            }
            view.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(v2ScratchCardCarouselActivity, Mp.XbU7b.cashback_gradient_border));
            CounterAnimationTextView counterAnimationTextView2 = v2ScratchCardCarouselActivity.cashbackVoucherCount;
            if (counterAnimationTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
                counterAnimationTextView2 = null;
            }
            counterAnimationTextView2.setTextColor(v2ScratchCardCarouselActivity.getColor(i10));
            CounterAnimationTextView counterAnimationTextView3 = v2ScratchCardCarouselActivity.cashbackVoucherCount;
            if (counterAnimationTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
                counterAnimationTextView3 = null;
            }
            counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
            CounterAnimationTextView counterAnimationTextView4 = v2ScratchCardCarouselActivity.cashbackVoucherCount;
            if (counterAnimationTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
            } else {
                counterAnimationTextView = counterAnimationTextView4;
            }
            counterAnimationTextView.jAM6dcNA(new N1vNRFSd());
            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "MY_VOUCHER", String.valueOf(iIntValue2), false, 4, null);
        } else {
            View view2 = v2ScratchCardCarouselActivity.cashbackVouchersView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVouchersView");
                view2 = null;
            }
            view2.setBackground(CommonMethods.eszJ2B0a.oqgjooY(v2ScratchCardCarouselActivity, Mp.LNd998w.color_15304F, 20.0f, 20.0f));
            CounterAnimationTextView counterAnimationTextView5 = v2ScratchCardCarouselActivity.cashbackVoucherCount;
            if (counterAnimationTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
            } else {
                counterAnimationTextView = counterAnimationTextView5;
            }
            counterAnimationTextView.setTextColor(v2ScratchCardCarouselActivity.getColor(Mp.LNd998w.white));
        }
        return Unit.INSTANCE;
    }

    public static final void lF33E(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, CJRCommonNetworkCall cJRCommonNetworkCall) {
        if (cJRCommonNetworkCall == null) {
            return;
        }
        CommonMethods.eszJ2B0a.pwNLHN6(v2ScratchCardCarouselActivity, cJRCommonNetworkCall, false);
    }

    public static final Unit loUCr(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, CashbackAllCards cashbackAllCards) {
        int i10 = cashbackAllCards != null ? cashbackAllCards.currentCardPosition : -1;
        if (i10 != -1 && i10 < v2ScratchCardCarouselActivity.scratchCardList.size()) {
            Object obj = v2ScratchCardCarouselActivity.scratchCardList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ScratchCardData scratchCardData = (ScratchCardData) obj;
            String str = scratchCardData.originalRedeemptionType;
            if (str == null) {
                str = "";
            }
            v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "ads_request_failed", CollectionsKt.arrayListOf("", str, "", "", scratchCardData.type));
        }
        return Unit.INSTANCE;
    }

    public static final void mEx3H(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, NetworkCustomError networkCustomError) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        CommonMethods.Companion.e13FQ6(companion, networkCustomError, v2ScratchCardCarouselActivity, Boolean.FALSE, null, 8, null);
    }

    public static final Unit nZA6mbkU(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, int i10, int i11, ViewGroup viewGroup, ScratchCardData scratchCardData) {
        View viewQLLw0g;
        CustomScratchableRelativeLayout customScratchableRelativeLayout;
        if (i10 == 1) {
            ScratchCardViewModel scratchCardViewModel = null;
            try {
                Iterator it2 = v2ScratchCardCarouselActivity.scratchCardList.iterator();
                int i12 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i12 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((ScratchCardData) it2.next()).scratchCardId, scratchCardData != null ? scratchCardData.scratchCardId : null)) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().logNonFatalExceptionFromCashback("Invalid index found after triggering scratching api");
                } else {
                    i11 = i12;
                }
            } catch (Exception unused) {
            }
            if (i11 < v2ScratchCardCarouselActivity.scratchCardList.size()) {
                Object obj = v2ScratchCardCarouselActivity.scratchCardList.get(i11);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ScratchCardData scratchCardData2 = (ScratchCardData) obj;
                String str = scratchCardData2.scratchCardId;
                if (str != null) {
                    if (StringsKt.equals("Paytm.Ads", scratchCardData2.type, true)) {
                        ScratchCardViewModel scratchCardViewModel2 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                        if (scratchCardViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                        } else {
                            scratchCardViewModel = scratchCardViewModel2;
                        }
                        scratchCardViewModel.t6NhO2(i11, scratchCardData2, "OLD_SCRATCH_CARD_FLOW");
                    } else {
                        ScratchCardViewModel scratchCardViewModel3 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                        if (scratchCardViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                        } else {
                            scratchCardViewModel = scratchCardViewModel3;
                        }
                        scratchCardViewModel.vOPeUOp(str, i11, scratchCardData2, "OLD_SCRATCH_CARD_FLOW");
                    }
                    v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "scratch_card_scratched", v2ScratchCardCarouselActivity.oXeC8(i11, "scratch_card_scratched"));
                }
                net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g = scratchCardData2.progress;
                if (qChIE25g != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null && "COLLECTIBLE".equals(scratchCardData2.originalRedeemptionType) && (customScratchableRelativeLayout = (CustomScratchableRelativeLayout) viewQLLw0g.findViewById(Mp.W7Cnq5.scratch_view)) != null) {
                    customScratchableRelativeLayout.eLbhX59K();
                }
                v2ScratchCardCarouselActivity.pnM8H();
            } else {
                Ac.HicDZW.zDWsfFRp(new Exception("Index out of bound in scratch card list"));
            }
        } else if (i10 == 4 && i11 != v2ScratchCardCarouselActivity.currentVisibleCardPosition && i11 < v2ScratchCardCarouselActivity.scratchCardList.size()) {
            v2ScratchCardCarouselActivity.v8p4FNN(i11, true);
        }
        return Unit.INSTANCE;
    }

    public static final boolean ncaY0ovd(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final void ngYtJ1cC(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, ScratchCardData scratchCardData) {
        View viewQLLw0g;
        if (scratchCardData == null) {
            return;
        }
        scratchCardData.isCardViewedInCarousel = true;
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g = scratchCardData.progress;
        if (qChIE25g == null || (viewQLLw0g = qChIE25g.qLLw0g()) == null) {
            return;
        }
        Db8eU7XV.eszJ2B0a.bzHsCEa(v2ScratchCardCarouselActivity, viewQLLw0g, scratchCardData, v2ScratchCardCarouselActivity.headerItemCallbackListener);
    }

    public static final void nixfT0(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, View view) {
        ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
        ScratchCardViewModel scratchCardViewModel2 = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.lLajV96G();
        ArrayList arrayList = new ArrayList();
        ScratchCardViewModel scratchCardViewModel3 = v2ScratchCardCarouselActivity.scratchCardViewModel;
        if (scratchCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel3 = null;
        }
        arrayList.add(scratchCardViewModel3.getSfExitBsSubtitle());
        ScratchCardViewModel scratchCardViewModel4 = v2ScratchCardCarouselActivity.scratchCardViewModel;
        if (scratchCardViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        } else {
            scratchCardViewModel2 = scratchCardViewModel4;
        }
        arrayList.add(String.valueOf(scratchCardViewModel2.getExitUnscratchedScCount()));
        arrayList.add("cta click");
        v2ScratchCardCarouselActivity.jbJcSKo(arrayList);
        v2ScratchCardCarouselActivity.y2LsG();
    }

    public static final void oBgel(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, ScratchCardData scratchCardData) {
        Intrinsics.checkNotNull(scratchCardData);
        v2ScratchCardCarouselActivity.gYrer6(scratchCardData);
        if (scratchCardData.voucherSavedState == 0) {
            Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            mY3jR.rrOpSI(v2ScratchCardCarouselActivity, "cashback_offers", "unlike_ads_deal_failed", Db8eU7XV.MY3jR.d3penA(mY3jR, scratchCardData, false, 2, null));
        }
    }

    public static final Unit oTNo2(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Zp.AAnYcst aAnYcst) {
        v2ScratchCardCarouselActivity.awwDYus();
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = aAnYcst.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) fourth).booleanValue();
        Object first = aAnYcst.getFirst();
        CounterAnimationTextView counterAnimationTextView = null;
        String str = first instanceof String ? (String) first : null;
        if (str == null) {
            str = "";
        }
        if (zBooleanValue && v2ScratchCardCarouselActivity.eKMa02P(str)) {
            Object second = aAnYcst.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) second).intValue();
            Object third = aAnYcst.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) third).intValue();
            int i10 = Mp.LNd998w.color_00B8F5;
            v2ScratchCardCarouselActivity.zHXKq7(new int[]{v2ScratchCardCarouselActivity.getColor(i10), v2ScratchCardCarouselActivity.getColor(i10)}, new float[]{25.0f, 25.0f, 25.0f, 25.0f, 0.0f, 0.0f, 0.0f, 0.0f});
            View view = v2ScratchCardCarouselActivity.cashbackPointsView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsView");
                view = null;
            }
            view.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(v2ScratchCardCarouselActivity, Mp.XbU7b.cashback_gradient_border));
            TextView textView = (TextView) v2ScratchCardCarouselActivity.findViewById(Mp.W7Cnq5.cashback_points_redeem_now);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{v2ScratchCardCarouselActivity.getColor(i10), v2ScratchCardCarouselActivity.getColor(i10)});
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 25.0f, 25.0f, 25.0f, 25.0f});
            textView.setText(v2ScratchCardCarouselActivity.getString(CommonUtility.eszJ2B0a.jNLC3lHE() ? Mp.HicDZW.lbl_gold_convert : Mp.HicDZW.lbl_redeem_now));
            textView.setVisibility(0);
            textView.setBackground(gradientDrawable);
            CounterAnimationTextView counterAnimationTextView2 = v2ScratchCardCarouselActivity.cashbackPointsCount;
            if (counterAnimationTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
                counterAnimationTextView2 = null;
            }
            counterAnimationTextView2.setTextColor(v2ScratchCardCarouselActivity.getColor(i10));
            CounterAnimationTextView counterAnimationTextView3 = v2ScratchCardCarouselActivity.cashbackPointsCount;
            if (counterAnimationTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
                counterAnimationTextView3 = null;
            }
            counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
            CounterAnimationTextView counterAnimationTextView4 = v2ScratchCardCarouselActivity.cashbackPointsCount;
            if (counterAnimationTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
            } else {
                counterAnimationTextView = counterAnimationTextView4;
            }
            counterAnimationTextView.jAM6dcNA(new LNd998w());
            if (Intrinsics.areEqual(str, "COINS")) {
                Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_FIRST_COINS", String.valueOf(iIntValue2), false, 4, null);
            } else if (Intrinsics.areEqual(str, "GOLDCOINS")) {
                Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_GOLD_COINS", String.valueOf(iIntValue2), false, 4, null);
            }
        } else {
            View view2 = v2ScratchCardCarouselActivity.cashbackPointsView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsView");
                view2 = null;
            }
            view2.setBackground(CommonMethods.eszJ2B0a.oqgjooY(v2ScratchCardCarouselActivity, Mp.LNd998w.color_15304F, 20.0f, 20.0f));
            ((TextView) v2ScratchCardCarouselActivity.findViewById(Mp.W7Cnq5.cashback_points_redeem_now)).setVisibility(8);
            CounterAnimationTextView counterAnimationTextView5 = v2ScratchCardCarouselActivity.cashbackPointsCount;
            if (counterAnimationTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
            } else {
                counterAnimationTextView = counterAnimationTextView5;
            }
            counterAnimationTextView.setTextColor(v2ScratchCardCarouselActivity.getColor(Mp.LNd998w.white));
        }
        return Unit.INSTANCE;
    }

    public static final void oXxpXY(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, ScratchCardData scratchCardData) {
        Intrinsics.checkNotNull(scratchCardData);
        v2ScratchCardCarouselActivity.dJso1(scratchCardData);
        if (scratchCardData.voucherSavedState == 0) {
            Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            mY3jR.rrOpSI(v2ScratchCardCarouselActivity, "cashback_offers", "ads_fulfillment_failed", Db8eU7XV.MY3jR.d3penA(mY3jR, scratchCardData, false, 2, null));
        }
    }

    public static final void pShAnnp(net.one97.paytm.vipcashback.fragment.LNd998w lNd998w) {
        if (lNd998w.isAdded()) {
            lNd998w.dismissAllowingStateLoss();
        }
    }

    private final void qH1ZRC() {
        androidx.lifecycle.AfGFIA afGFIAAXYSYCVY;
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.f4bPf() == null) {
            net.one97.paytm.vipcashback.utils.ItX6BnZf.njNibPNp.osx7Pl0E();
            Ac.HicDZW.zDWsfFRp(new Exception("CommonUtility.getLandingDealOfferViewModel() data was not found"));
            xdu68();
            return;
        }
        DealOfferViewModel dealOfferViewModelF4bPf = commonUtility.f4bPf();
        if (dealOfferViewModelF4bPf != null) {
            this.dealOfferViewModel = dealOfferViewModelF4bPf;
        }
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        ScratchCardViewModel scratchCardViewModel2 = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        DealOfferViewModel dealOfferViewModel = this.dealOfferViewModel;
        if (dealOfferViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel = null;
        }
        scratchCardViewModel.uahdTd(dealOfferViewModel.getDealIdsList());
        ScratchCardViewModel scratchCardViewModel3 = this.scratchCardViewModel;
        if (scratchCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel3 = null;
        }
        DealOfferViewModel dealOfferViewModel2 = this.dealOfferViewModel;
        if (dealOfferViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel2 = null;
        }
        scratchCardViewModel3.aVvcBYIN(null, dealOfferViewModel2.getData(), CommonMethods.eszJ2B0a.zlPyDfl());
        ScratchCardViewModel scratchCardViewModel4 = this.scratchCardViewModel;
        if (scratchCardViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel4 = null;
        }
        scratchCardViewModel4.rFPiQv6().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.AAnYcst
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                V2ScratchCardCarouselActivity.a3NdtE(this.njNibPNp, (ArrayList) obj);
            }
        });
        ScratchCardViewModel scratchCardViewModel5 = this.scratchCardViewModel;
        if (scratchCardViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel5 = null;
        }
        scratchCardViewModel5.get_scratchCardSingle().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.EY5bX
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                V2ScratchCardCarouselActivity.ngYtJ1cC(this.njNibPNp, (ScratchCardData) obj);
            }
        });
        DealOfferViewModel dealOfferViewModel3 = this.dealOfferViewModel;
        if (dealOfferViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel3 = null;
        }
        Jp.MY3jR basicObservable = dealOfferViewModel3.getBasicObservable();
        if (basicObservable != null && (afGFIAAXYSYCVY = basicObservable.aXYSYCVY()) != null) {
            afGFIAAXYSYCVY.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.Qq2TyU2J
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    V2ScratchCardCarouselActivity.yfybksym(this.njNibPNp, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel6 = this.scratchCardViewModel;
        if (scratchCardViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel6 = null;
        }
        scratchCardViewModel6.getAdsFailureCallback().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.loUCr(this.njNibPNp, (CashbackAllCards) obj);
            }
        }));
        ScratchCardViewModel scratchCardViewModel7 = this.scratchCardViewModel;
        if (scratchCardViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel7 = null;
        }
        scratchCardViewModel7.getAdsSuccessCallback().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.ut8kMkOs(this.njNibPNp, (CashbackAllCards) obj);
            }
        }));
        ScratchCardViewModel scratchCardViewModel8 = this.scratchCardViewModel;
        if (scratchCardViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel8 = null;
        }
        scratchCardViewModel8.getPromoMergeCardSuccessCallback().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.rnrPz2FW(this.njNibPNp, (CashBackTxnOrderStatus) obj);
            }
        }));
        ScratchCardViewModel scratchCardViewModel9 = this.scratchCardViewModel;
        if (scratchCardViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel9 = null;
        }
        scratchCardViewModel9.getPromoMergeFailureCallback().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.ekiPo(this.njNibPNp, (CashBackTxnOrderStatus) obj);
            }
        }));
        ScratchCardViewModel scratchCardViewModel10 = this.scratchCardViewModel;
        if (scratchCardViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel10 = null;
        }
        androidx.lifecycle.AfGFIA afGFIA = scratchCardViewModel10.get_scratchingDoneEvent();
        if (afGFIA != null) {
            afGFIA.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.N1vNRFSd
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    V2ScratchCardCarouselActivity.catQJwg(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        DealOfferViewModel dealOfferViewModel4 = this.dealOfferViewModel;
        if (dealOfferViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel4 = null;
        }
        androidx.lifecycle.AfGFIA scratchCardListEvent = dealOfferViewModel4.getScratchCardListEvent();
        if (scratchCardListEvent != null) {
            scratchCardListEvent.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.XbU7b
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    V2ScratchCardCarouselActivity.fNlKEW8(this.njNibPNp, (Pair) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel11 = this.scratchCardViewModel;
        if (scratchCardViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel11 = null;
        }
        scratchCardViewModel11.getFailureHandling().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                V2ScratchCardCarouselActivity.k1LND7E1((Boolean) obj);
            }
        });
        ScratchCardViewModel scratchCardViewModel12 = this.scratchCardViewModel;
        if (scratchCardViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel12 = null;
        }
        androidx.lifecycle.ZKBAd zKBAdRjEcYLh = scratchCardViewModel12.rjEcYLh();
        if (zKBAdRjEcYLh != null) {
            zKBAdRjEcYLh.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.VVpVRy
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    V2ScratchCardCarouselActivity.mEx3H(this.njNibPNp, (NetworkCustomError) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel13 = this.scratchCardViewModel;
        if (scratchCardViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel13 = null;
        }
        androidx.lifecycle.AfGFIA showNetworkError = scratchCardViewModel13.getShowNetworkError();
        if (showNetworkError != null) {
            showNetworkError.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.H8UuVVi
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    V2ScratchCardCarouselActivity.lF33E(this.njNibPNp, (CJRCommonNetworkCall) obj);
                }
            });
        }
        final net.one97.paytm.vipcashback.utils.Qq2TyU2J qq2TyU2J = new net.one97.paytm.vipcashback.utils.Qq2TyU2J(this);
        ScratchCardViewModel scratchCardViewModel14 = this.scratchCardViewModel;
        if (scratchCardViewModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel14 = null;
        }
        androidx.lifecycle.AfGFIA adsApiTriggered = scratchCardViewModel14.getAdsApiTriggered();
        if (adsApiTriggered != null) {
            adsApiTriggered.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.ItX6BnZf
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    V2ScratchCardCarouselActivity.wPmIc(this.njNibPNp, qq2TyU2J, (Pair) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel15 = this.scratchCardViewModel;
        if (scratchCardViewModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel15 = null;
        }
        scratchCardViewModel15.getDealAcceptanceApiResponse().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.GMtmhHQ
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                V2ScratchCardCarouselActivity.oXxpXY(this.njNibPNp, (ScratchCardData) obj);
            }
        });
        ScratchCardViewModel scratchCardViewModel16 = this.scratchCardViewModel;
        if (scratchCardViewModel16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        } else {
            scratchCardViewModel2 = scratchCardViewModel16;
        }
        scratchCardViewModel2.getDealRejectionApiResponse().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.v2.features.scratchcard.v2.ZKBAd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                V2ScratchCardCarouselActivity.oBgel(this.njNibPNp, (ScratchCardData) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    public static final Unit rezJjFJo(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, Zp.AAnYcst data) {
        int i10;
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g;
        View viewQLLw0g;
        ScratchCardData scratchCardData;
        Intrinsics.checkNotNullParameter(data, "data");
        ScratchCardData scratchCardData2 = (ScratchCardData) data.getFifth();
        Object second = data.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
        ((Integer) second).getClass();
        Object first = data.getFirst();
        ScratchCardData scratchCardData3 = null;
        if (!Intrinsics.areEqual(first, "COLLECTIBLE")) {
            Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
            if (Intrinsics.areEqual(first, mY3jR.ivfTYNl())) {
                if (scratchCardData2 == null || !scratchCardData2.addToMyVoucher) {
                    ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
                    if (scratchCardViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                        scratchCardViewModel = null;
                    }
                    scratchCardViewModel.getCashbackVouchersHighlight().setValue(data);
                }
            } else if (Intrinsics.areEqual(first, "deal_do_not_want_clicked")) {
                Object fifth = data.getFifth();
                Intrinsics.checkNotNull(fifth, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.ScratchCardData");
                v2ScratchCardCarouselActivity.nQhc4EwB((ScratchCardData) fifth);
            } else if (Intrinsics.areEqual(first, "deal_save_to_my_voucher_clicked")) {
                Object fifth2 = data.getFifth();
                Intrinsics.checkNotNull(fifth2, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.ScratchCardData");
                v2ScratchCardCarouselActivity.cHqesYC((ScratchCardData) fifth2);
            } else if (Intrinsics.areEqual(first, mY3jR.zDWsfFRp()) || Intrinsics.areEqual(first, "MGV")) {
                ScratchCardViewModel scratchCardViewModel2 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                if (scratchCardViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    scratchCardViewModel2 = null;
                }
                scratchCardViewModel2.getCashbackVouchersHighlight().setValue(data);
            } else if (Intrinsics.areEqual(first, "COINS") || Intrinsics.areEqual(first, "GOLDCOINS")) {
                ScratchCardViewModel scratchCardViewModel3 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                if (scratchCardViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    scratchCardViewModel3 = null;
                }
                scratchCardViewModel3.getCashbackPointsHighlight().setValue(data);
            } else {
                ScratchCardViewModel scratchCardViewModel4 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                if (scratchCardViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    scratchCardViewModel4 = null;
                }
                scratchCardViewModel4.getCashbackWonHighlight().setValue(data);
            }
        }
        if (data.getFifth() != null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Object first2 = data.getFirst();
            Intrinsics.checkNotNull(first2, "null cannot be cast to non-null type kotlin.String");
            if (companion.rCZ0V((String) first2)) {
                Object fifth3 = data.getFifth();
                Intrinsics.checkNotNull(fifth3, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.ScratchCardData");
                if (((ScratchCardData) fifth3).isCardViewed) {
                    int i11 = 0;
                    i10 = -1;
                    ScratchCardData scratchCardData4 = null;
                    for (Object obj : v2ScratchCardCarouselActivity.scratchCardList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ScratchCardData scratchCardData5 = (ScratchCardData) obj;
                        String str = (scratchCardData5 == null || (scratchCardData = scratchCardData5.childScratchCardDataItem) == null) ? null : scratchCardData.scratchCardId;
                        Object fifth4 = data.getFifth();
                        Intrinsics.checkNotNull(fifth4, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.ScratchCardData");
                        if (Intrinsics.areEqual(str, ((ScratchCardData) fifth4).scratchCardId)) {
                            i10 = i11;
                            scratchCardData4 = scratchCardData5;
                        }
                        i11 = i12;
                    }
                    scratchCardData3 = scratchCardData4;
                } else {
                    i10 = -1;
                }
            } else {
                i10 = -1;
            }
        } else {
            i10 = -1;
        }
        if (i10 != -1 && scratchCardData3 != null && (qChIE25g = scratchCardData3.progress) != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null) {
            Intrinsics.checkNotNull(scratchCardData3);
            v2ScratchCardCarouselActivity.jMJwZ(viewQLLw0g, scratchCardData3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    public static final Unit rnrPz2FW(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, CashBackTxnOrderStatus cashBackTxnOrderStatus) {
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g;
        View viewQLLw0g;
        ArrayList<GratificationDataModel> gratificationDataModel;
        ScratchCardViewModel scratchCardViewModel = null;
        if (cashBackTxnOrderStatus.getData() == null) {
            v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "promo_deal_not_obtained", null);
        } else {
            Data data = cashBackTxnOrderStatus.getData();
            ArrayList<GratificationDataModel> gratificationDataModel2 = data != null ? data.getGratificationDataModel() : null;
            if (gratificationDataModel2 == null || gratificationDataModel2.isEmpty()) {
                v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "promo_deal_not_obtained", null);
            } else {
                Data data2 = cashBackTxnOrderStatus.getData();
                if (((data2 == null || (gratificationDataModel = data2.getGratificationDataModel()) == null) ? 0 : gratificationDataModel.size()) > 0) {
                    ScratchCardViewModel scratchCardViewModel2 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                    if (scratchCardViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    } else {
                        scratchCardViewModel = scratchCardViewModel2;
                    }
                    Intrinsics.checkNotNull(cashBackTxnOrderStatus);
                    ArrayList arrayListROicYIrx = scratchCardViewModel.rOicYIrx(cashBackTxnOrderStatus);
                    if (!arrayListROicYIrx.isEmpty()) {
                        Object obj = arrayListROicYIrx.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        ScratchCardData scratchCardData = (ScratchCardData) obj;
                        if (cashBackTxnOrderStatus.getCurrentCardPosition() < v2ScratchCardCarouselActivity.scratchCardList.size()) {
                            Object obj2 = v2ScratchCardCarouselActivity.scratchCardList.get(cashBackTxnOrderStatus.getCurrentCardPosition());
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            ScratchCardData scratchCardData2 = (ScratchCardData) obj2;
                            v2ScratchCardCarouselActivity.scratchCardList.remove(cashBackTxnOrderStatus.getCurrentCardPosition());
                            scratchCardData.childScratchCardDataItem = scratchCardData2;
                            scratchCardData.progress = scratchCardData2.progress;
                            scratchCardData.isCardScratched = scratchCardData2.isCardScratched;
                            scratchCardData.isCardViewed = scratchCardData2.isCardViewed;
                            v2ScratchCardCarouselActivity.scratchCardList.add(cashBackTxnOrderStatus.getCurrentCardPosition(), scratchCardData);
                            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                            if (commonUtility.gA0EO()) {
                                commonUtility.zDWsfFRp(scratchCardData.scratchCardId);
                            }
                            v2ScratchCardCarouselActivity.sxFvHXY(scratchCardData);
                            if (scratchCardData.isCardViewed && (qChIE25g = scratchCardData.progress) != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null) {
                                v2ScratchCardCarouselActivity.jMJwZ(viewQLLw0g, scratchCardData);
                            }
                        }
                    }
                } else {
                    v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "promo_deal_not_obtained", null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit tGEOvI2(final V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, final ScratchCardFluxModel scratchCardFluxModel) {
        Intrinsics.checkNotNullParameter(scratchCardFluxModel, "scratchCardFluxModel");
        String status = scratchCardFluxModel.getStatus();
        if (Intrinsics.areEqual(status, "incomplete")) {
            v2ScratchCardCarouselActivity.isSpinWheelEventReceived = true;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String uniqueId = scratchCardFluxModel.getUniqueId();
            if (uniqueId == null) {
                uniqueId = "";
            }
            companion.pv6OM(v2ScratchCardCarouselActivity, "cashback_offers", "/cashback-landing", "spin_banner_incomplete", CollectionsKt.arrayListOf("", uniqueId));
        } else if (Intrinsics.areEqual(status, "complete")) {
            DealOfferViewModel dealOfferViewModel = v2ScratchCardCarouselActivity.dealOfferViewModel;
            if (dealOfferViewModel != null) {
                DealOfferViewModel dealOfferViewModel2 = dealOfferViewModel;
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                DealOfferViewModel dealOfferViewModel3 = null;
                if (dealOfferViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                    dealOfferViewModel2 = null;
                }
                String uniqueId2 = scratchCardFluxModel.getUniqueId();
                if (uniqueId2 == null) {
                    uniqueId2 = "";
                }
                String strFxjjp3L = dealOfferViewModel2.fxjjp3L(uniqueId2);
                String uniqueId3 = scratchCardFluxModel.getUniqueId();
                companion2.pv6OM(v2ScratchCardCarouselActivity, "cashback_offers", "/cashback-landing", "spin_banner_completed", CollectionsKt.arrayListOf(strFxjjp3L, uniqueId3 != null ? uniqueId3 : ""));
                v2ScratchCardCarouselActivity.xcLzV(scratchCardFluxModel);
                DealOfferViewModel dealOfferViewModel4 = v2ScratchCardCarouselActivity.dealOfferViewModel;
                if (dealOfferViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                } else {
                    dealOfferViewModel3 = dealOfferViewModel4;
                }
                dealOfferViewModel3.rJZoEBN(scratchCardFluxModel.getUniqueId(), scratchCardFluxModel.getStatus());
                v2ScratchCardCarouselActivity.isSpinWheelEventReceived = true;
                v2ScratchCardCarouselActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.v2.features.scratchcard.v2.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        V2ScratchCardCarouselActivity.zQo6G(this.njNibPNp, scratchCardFluxModel);
                    }
                });
            } else {
                Ac.HicDZW.zDWsfFRp(new Exception("Completed event received with null dealOfferViewModel"));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ut8kMkOs(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, CashbackAllCards cashbackAllCards) {
        ArrayList<ScratchCard> scratchCardList;
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g;
        View viewQLLw0g;
        ScratchCardSectionListData scratchCardSectionListData = cashbackAllCards.data;
        ScratchCardViewModel scratchCardViewModel = null;
        if (scratchCardSectionListData == null || (scratchCardList = scratchCardSectionListData.getScratchCardList()) == null || scratchCardList.isEmpty()) {
            v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "ads_deal_not_obtained", null);
        } else {
            ArrayList<ScratchCard> scratchCardList2 = cashbackAllCards.data.getScratchCardList();
            ScratchCard scratchCard = scratchCardList2 != null ? scratchCardList2.get(0) : null;
            if (scratchCard != null) {
                ScratchCardViewModel scratchCardViewModel2 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                if (scratchCardViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                } else {
                    scratchCardViewModel = scratchCardViewModel2;
                }
                ScratchCardData scratchCardDataJcL6PiUV = scratchCardViewModel.jcL6PiUV(scratchCard);
                if (scratchCardDataJcL6PiUV != null && cashbackAllCards.currentCardPosition < v2ScratchCardCarouselActivity.scratchCardList.size()) {
                    Object obj = v2ScratchCardCarouselActivity.scratchCardList.get(cashbackAllCards.currentCardPosition);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    ScratchCardData scratchCardData = (ScratchCardData) obj;
                    v2ScratchCardCarouselActivity.scratchCardList.remove(cashbackAllCards.currentCardPosition);
                    scratchCardDataJcL6PiUV.childScratchCardDataItem = scratchCardData;
                    scratchCardDataJcL6PiUV.progress = scratchCardData.progress;
                    scratchCardDataJcL6PiUV.isCardScratched = scratchCardData.isCardScratched;
                    scratchCardDataJcL6PiUV.isCardViewed = scratchCardData.isCardViewed;
                    v2ScratchCardCarouselActivity.scratchCardList.add(cashbackAllCards.currentCardPosition, scratchCardDataJcL6PiUV);
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    if (commonUtility.gA0EO()) {
                        commonUtility.zDWsfFRp(scratchCardDataJcL6PiUV.scratchCardId);
                    }
                    v2ScratchCardCarouselActivity.sKXAQ1t(scratchCardDataJcL6PiUV);
                    if (scratchCardDataJcL6PiUV.isCardViewed && (qChIE25g = scratchCardDataJcL6PiUV.progress) != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null) {
                        v2ScratchCardCarouselActivity.jMJwZ(viewQLLw0g, scratchCardDataJcL6PiUV);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, java.lang.Object] */
    public static final void wPmIc(final V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, net.one97.paytm.vipcashback.utils.Qq2TyU2J qq2TyU2J, Pair pair) {
        if (pair == null) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = ((Number) pair.getFirst()).intValue();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? second = pair.getSecond();
        objectRef.element = second;
        if (!((ScratchCardData) second).isBetterLuck && !((ScratchCardData) second).luckyDraw.booleanValue()) {
            T t10 = objectRef.element;
            if (!((ScratchCardData) t10).isAssured) {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                String originalRedeemptionType = ((ScratchCardData) t10).originalRedeemptionType;
                Intrinsics.checkNotNullExpressionValue(originalRedeemptionType, "originalRedeemptionType");
                if (companion.rCZ0V(originalRedeemptionType) && StringsKt.equals("Paytm.Ads", ((ScratchCardData) objectRef.element).type, true)) {
                    T t11 = objectRef.element;
                    v2ScratchCardCarouselActivity.rVUZ0kT("cashback_offers", "ads_deal_requested", CollectionsKt.arrayListOf("", ((ScratchCardData) t11).originalRedeemptionType, "", "", ((ScratchCardData) t11).type));
                    ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
                    if (scratchCardViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                        scratchCardViewModel = null;
                    }
                    ScratchCardViewModel scratchCardViewModel2 = scratchCardViewModel;
                    int i10 = intRef.element;
                    T t12 = objectRef.element;
                    String str = ((ScratchCardData) t12).txnId;
                    String str2 = str == null ? "" : str;
                    String str3 = ((ScratchCardData) t12).txnSource;
                    String str4 = str3 == null ? "" : str3;
                    String str5 = ((ScratchCardData) t12).type;
                    String str6 = str5 == null ? "" : str5;
                    String str7 = ((ScratchCardData) t12).gratification_id;
                    String str8 = str7 == null ? "" : str7;
                    String str9 = ((ScratchCardData) t12).originalRedeemptionType;
                    scratchCardViewModel2.um2Aw(i10, str2, str4, str6, str8, str9 == null ? "" : str9);
                    return;
                }
            }
        }
        T t13 = objectRef.element;
        if (((ScratchCardData) t13).isBetterLuck || ((ScratchCardData) t13).luckyDraw.booleanValue()) {
            return;
        }
        T t14 = objectRef.element;
        if (!((ScratchCardData) t14).isAssured && StringsKt.equals("SUPERCASH", ((ScratchCardData) t14).type, true) && "GOLDCOINS".equals(((ScratchCardData) objectRef.element).originalRedeemptionType)) {
            qq2TyU2J.eLbhX59K("merge_deal_promo", Tp.N1vNRFSd.eszJ2B0a.aXYSYCVY(), new Function0() { // from class: net.one97.paytm.v2.features.scratchcard.v2.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V2ScratchCardCarouselActivity.dxmdhl6(this.njNibPNp, intRef, objectRef);
                }
            });
        }
    }

    public static final void yfybksym(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.vipcashback.ScratchCard>");
            ArrayList arrayList = (ArrayList) objEszJ2B0a;
            if (arrayList.size() > 0) {
                ScratchCardViewModel scratchCardViewModel = v2ScratchCardCarouselActivity.scratchCardViewModel;
                O0DWnU o0DWnU = null;
                if (scratchCardViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    scratchCardViewModel = null;
                }
                scratchCardViewModel.ytuWpJ(arrayList);
                ScratchCardViewModel scratchCardViewModel2 = v2ScratchCardCarouselActivity.scratchCardViewModel;
                if (scratchCardViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                    scratchCardViewModel2 = null;
                }
                ArrayList arrayListNuVNgEgU = scratchCardViewModel2.nuVNgEgU();
                if (arrayListNuVNgEgU != null) {
                    int size = arrayListNuVNgEgU.size();
                    O0DWnU o0DWnU2 = v2ScratchCardCarouselActivity.scratchCardCarouselAdapter;
                    if (o0DWnU2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                    } else {
                        o0DWnU = o0DWnU2;
                    }
                    o0DWnU.notifyItemInserted(size);
                }
            }
        }
    }

    public static final boolean yhZm6(ScratchCardFluxModel scratchCardFluxModel, ScratchCardData it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = it2.refrenceId;
        if (str == null) {
            str = "";
        }
        return Intrinsics.areEqual(str, scratchCardFluxModel.getUniqueId());
    }

    public static final void ymaVJO(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, int i10) {
        View view;
        FrameLayout frameLayout;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        FrameLayout frameLayout3;
        ViewPager2 viewPager2 = v2ScratchCardCarouselActivity.rvCarousel;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        View viewEszJ2B0a = D4KLUvX.eszJ2B0a(viewPager2, 0);
        Intrinsics.checkNotNull(viewEszJ2B0a, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = ((RecyclerView) viewEszJ2B0a).findViewHolderForAdapterPosition(i10);
        ViewPager2 viewPager4 = v2ScratchCardCarouselActivity.rvCarousel;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager4 = null;
        }
        View viewEszJ2B0a2 = D4KLUvX.eszJ2B0a(viewPager4, 0);
        Intrinsics.checkNotNull(viewEszJ2B0a2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition2 = ((RecyclerView) viewEszJ2B0a2).findViewHolderForAdapterPosition(i10 - 1);
        ViewPager2 viewPager5 = v2ScratchCardCarouselActivity.rvCarousel;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
        } else {
            viewPager3 = viewPager5;
        }
        View viewEszJ2B0a3 = D4KLUvX.eszJ2B0a(viewPager3, 0);
        Intrinsics.checkNotNull(viewEszJ2B0a3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition3 = ((RecyclerView) viewEszJ2B0a3).findViewHolderForAdapterPosition(i10 + 1);
        if (gMtmhHQFindViewHolderForAdapterPosition2 != null && (view3 = gMtmhHQFindViewHolderForAdapterPosition2.itemView) != null && (frameLayout3 = (FrameLayout) view3.findViewById(Mp.W7Cnq5.v2_hide_scratch)) != null) {
            frameLayout3.setVisibility(0);
        }
        if (gMtmhHQFindViewHolderForAdapterPosition3 != null && (view2 = gMtmhHQFindViewHolderForAdapterPosition3.itemView) != null && (frameLayout2 = (FrameLayout) view2.findViewById(Mp.W7Cnq5.v2_hide_scratch)) != null) {
            frameLayout2.setVisibility(0);
        }
        if (gMtmhHQFindViewHolderForAdapterPosition == null || (view = gMtmhHQFindViewHolderForAdapterPosition.itemView) == null || (frameLayout = (FrameLayout) view.findViewById(Mp.W7Cnq5.v2_hide_scratch)) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public static final void zQo6G(V2ScratchCardCarouselActivity v2ScratchCardCarouselActivity, final ScratchCardFluxModel scratchCardFluxModel) {
        O0DWnU o0DWnU = v2ScratchCardCarouselActivity.scratchCardCarouselAdapter;
        if (o0DWnU != null) {
            ScratchCardViewModel scratchCardViewModel = null;
            if (o0DWnU == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                o0DWnU = null;
            }
            o0DWnU.jAM6dcNA(scratchCardFluxModel, v2ScratchCardCarouselActivity);
            ScratchCardViewModel scratchCardViewModel2 = v2ScratchCardCarouselActivity.scratchCardViewModel;
            if (scratchCardViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            } else {
                scratchCardViewModel = scratchCardViewModel2;
            }
            scratchCardViewModel.qIyFhFZs(scratchCardFluxModel);
            ArrayList arrayList = v2ScratchCardCarouselActivity.scratchCardList;
            final Function1 function1 = new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.IMpOqqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(V2ScratchCardCarouselActivity.yhZm6(scratchCardFluxModel, (ScratchCardData) obj));
                }
            };
            arrayList.removeIf(new Predicate() { // from class: net.one97.paytm.v2.features.scratchcard.v2.PGzD6265
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return V2ScratchCardCarouselActivity.ncaY0ovd(function1, obj);
                }
            });
            if (v2ScratchCardCarouselActivity.scratchCardList.size() == 0) {
                v2ScratchCardCarouselActivity.lCjgB6Qn();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aYNvW() {
        if (this.scratchCardList.size() > 1) {
            DealOfferViewModel dealOfferViewModel = this.dealOfferViewModel;
            DealOfferViewModel dealOfferViewModel2 = null;
            if (dealOfferViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                dealOfferViewModel = null;
            }
            DealOfferViewModel dealOfferViewModel3 = this.dealOfferViewModel;
            if (dealOfferViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            } else {
                dealOfferViewModel2 = dealOfferViewModel3;
            }
            Pair pairT6NhO2 = dealOfferViewModel.t6NhO2(dealOfferViewModel2.getPreviousList());
            rVUZ0kT("cashback_offers", "SC_carousel_viewed", CollectionsKt.arrayListOf("", "", "", pairT6NhO2.getFirst(), "", String.valueOf(((Number) pairT6NhO2.getSecond()).intValue())));
        }
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper baseContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBaseContext(newBase);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        super.attachBaseContext(baseContext);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    public final void awwDYus() {
        ConstraintLayout constraintLayout = this.topHeaderSection;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topHeaderSection");
            constraintLayout = null;
        }
        if (constraintLayout.getVisibility() == 0) {
            return;
        }
        ConstraintLayout constraintLayout3 = this.topHeaderSection;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topHeaderSection");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        constraintLayout2.setVisibility(0);
    }

    public final void bHQIPFRl(final int position) {
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.post(new Runnable() { // from class: net.one97.paytm.v2.features.scratchcard.v2.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                V2ScratchCardCarouselActivity.ymaVJO(this.njNibPNp, position);
            }
        });
    }

    public final void bPMWP(int position) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ArrayList arrayList = this.scratchCardList;
        if (arrayList == null || position >= arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(((ScratchCardData) this.scratchCardList.get(position)).originalRedeemptionType);
        String str8 = "";
        if (((ScratchCardData) this.scratchCardList.get(position)).luckyDraw.booleanValue()) {
            str = "lucky_draw_scratchcard";
        } else if (((ScratchCardData) this.scratchCardList.get(position)).isBetterLuck) {
            str = "better_luck";
        } else if (((ScratchCardData) this.scratchCardList.get(position)).isLockedCard) {
            str = "locked_scratchcard";
        } else if (((ScratchCardData) this.scratchCardList.get(position)).isGoldCard) {
            str = "gold_scratchcard";
        } else {
            ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
            if (scratchCardData == null || !scratchCardData.isCustomType) {
                str = "scratchcard";
            } else {
                str = ((ScratchCardData) this.scratchCardList.get(position)).refrenceId;
                if (str == null) {
                    str = "";
                }
            }
        }
        ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
        if (scratchCardData2 != null && scratchCardData2.showExpiryTimer) {
            str = str + "_flashdeal";
        }
        arrayList2.add(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(position);
        arrayList2.add(sb2.toString());
        if (TextUtils.isEmpty(((ScratchCardData) this.scratchCardList.get(position)).groupId)) {
            arrayList2.add("");
        } else {
            arrayList2.add(((ScratchCardData) this.scratchCardList.get(position)).groupId);
        }
        arrayList2.add(((ScratchCardData) this.scratchCardList.get(position)).type);
        ArrayList arrayList3 = this.scratchCardList;
        int i10 = 0;
        if (arrayList3 == null || !arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((ScratchCardData) it2.next()).originalRedeemptionType, "SPIN_THE_WHEEL") && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        arrayList2.add(String.valueOf(i10));
        ScratchCardData scratchCardData3 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
        if (Intrinsics.areEqual(scratchCardData3 != null ? scratchCardData3.originalRedeemptionType : null, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl())) {
            ScratchCardData scratchCardData4 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
            if (scratchCardData4 == null || (str5 = scratchCardData4.dealId) == null) {
                str5 = "";
            }
            arrayList2.add(str5);
            ScratchCardData scratchCardData5 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
            if (scratchCardData5 == null || (str6 = scratchCardData5.dealBrand) == null) {
                str6 = "";
            }
            arrayList2.add(str6);
            ScratchCardData scratchCardData6 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
            if (scratchCardData6 != null && (str7 = scratchCardData6.voucher_brand_description) != null) {
                str8 = str7;
            }
            arrayList2.add(str8);
            ScratchCardData scratchCardData7 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
            if (scratchCardData7 != null && scratchCardData7.showExpiryTimer) {
                arrayList2.add("flashdeal");
            }
        } else {
            ScratchCardData scratchCardData8 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
            if (Intrinsics.areEqual("MGV", scratchCardData8 != null ? scratchCardData8.originalRedeemptionType : null)) {
                ScratchCardData scratchCardData9 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
                if (scratchCardData9 == null || (str3 = scratchCardData9.dealId) == null) {
                    str3 = "";
                }
                arrayList2.add(str3);
                ScratchCardData scratchCardData10 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
                if (scratchCardData10 == null || (str4 = scratchCardData10.dealBrand) == null) {
                    str4 = "";
                }
                arrayList2.add(str4);
                arrayList2.add("");
                ScratchCardData scratchCardData11 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
                if (scratchCardData11 != null && scratchCardData11.showExpiryTimer) {
                    arrayList2.add("flashdeal");
                }
            } else {
                ScratchCardData scratchCardData12 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
                if (Intrinsics.areEqual("SUPERCASH_GAME", scratchCardData12 != null ? scratchCardData12.originalRedeemptionType : null)) {
                    arrayList2.add("");
                    arrayList2.add("");
                    ScratchCardData scratchCardData13 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
                    if (scratchCardData13 != null && (str2 = scratchCardData13.dealBrand) != null) {
                        str8 = str2;
                    }
                    arrayList2.add(str8);
                    ScratchCardData scratchCardData14 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, position);
                    if (scratchCardData14 != null && scratchCardData14.showExpiryTimer) {
                        arrayList2.add("flashdeal");
                    }
                }
            }
        }
        rVUZ0kT("cashback_offers", "scratch_card_tapped", arrayList2);
    }

    public final void cHqesYC(ScratchCardData scratchCardData) {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.rGuJugJ(scratchCardData);
        Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
        mY3jR.rrOpSI(this, "cashback_offers", "ads_fulfillment_initiated", Db8eU7XV.MY3jR.d3penA(mY3jR, scratchCardData, false, 2, null));
    }

    public final void dJso1(ScratchCardData scratchCardData) {
        String str;
        String str2;
        String str3;
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g;
        View viewQLLw0g;
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g2;
        View viewQLLw0g2;
        Iterator it2 = this.scratchCardList.iterator();
        int i10 = -1;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ScratchCardData scratchCardData2 = (ScratchCardData) next;
            if (Intrinsics.areEqual(scratchCardData2 != null ? scratchCardData2.scratchCardId : null, scratchCardData.scratchCardId)) {
                i10 = i11;
            }
            i11 = i12;
        }
        if (i10 == -1) {
            return;
        }
        if (scratchCardData.voucherSavedState == 0) {
            ((ScratchCardData) this.scratchCardList.get(i10)).voucherSavedState = 0;
            ScratchCardData scratchCardData3 = (ScratchCardData) this.scratchCardList.get(i10);
            if (scratchCardData3 == null || (qChIE25g2 = scratchCardData3.progress) == null || (viewQLLw0g2 = qChIE25g2.qLLw0g()) == null) {
                return;
            }
            Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Object obj = this.scratchCardList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            mY3jR.rCZ0V(viewQLLw0g2, (ScratchCardData) obj, this.headerItemCallbackListener);
            return;
        }
        ((ScratchCardData) this.scratchCardList.get(i10)).voucherSavedState = scratchCardData.voucherSavedState;
        if (scratchCardData.voucherSavedState == 1) {
            ScratchCardData scratchCardData4 = (ScratchCardData) this.scratchCardList.get(i10);
            if (scratchCardData4 != null && (qChIE25g = scratchCardData4.progress) != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null) {
                Db8eU7XV.MY3jR mY3jR2 = Db8eU7XV.eszJ2B0a;
                Object obj2 = this.scratchCardList.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                mY3jR2.zgyCN88q(viewQLLw0g, (ScratchCardData) obj2, this.headerItemCallbackListener);
            }
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            int i13 = Integer.parseInt(commonUtility.aNB31q());
            ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
            if (scratchCardViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel = null;
            }
            androidx.lifecycle.AfGFIA cashbackVouchersHighlight = scratchCardViewModel.getCashbackVouchersHighlight();
            String strELbhX59K = Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.eLbhX59K();
            Integer numValueOf = Integer.valueOf(i13);
            int i14 = i13 + 1;
            cashbackVouchersHighlight.setValue(new Zp.AAnYcst(strELbhX59K, numValueOf, Integer.valueOf(i14), Boolean.TRUE, scratchCardData));
            commonUtility.aB0u11(String.valueOf(i14));
            Db8eU7XV.MY3jR mY3jR3 = Db8eU7XV.eszJ2B0a;
            mY3jR3.rrOpSI(this, "cashback_offers", "ads_fulfillment_success", Db8eU7XV.MY3jR.d3penA(mY3jR3, scratchCardData, false, 2, null));
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            ScratchCardData scratchCardData5 = (ScratchCardData) this.scratchCardList.get(i10);
            String str4 = "";
            if (scratchCardData5 == null || (str = scratchCardData5.clientId) == null) {
                str = "";
            }
            ScratchCardData scratchCardData6 = (ScratchCardData) this.scratchCardList.get(i10);
            if (scratchCardData6 == null || (str2 = scratchCardData6.clientReferenceId) == null) {
                str2 = "";
            }
            ScratchCardData scratchCardData7 = (ScratchCardData) this.scratchCardList.get(i10);
            if (scratchCardData7 != null && (str3 = scratchCardData7.dealId) != null) {
                str4 = str3;
            }
            String strHOK23P5 = companion.hOK23P5(str, str2, str4);
            if (strHOK23P5 != null) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(this, strHOK23P5);
            }
        }
    }

    public final void dtqdTx() {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.getCashbackWonHighlight().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.aDAs2Wj(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        }));
    }

    public final boolean eKMa02P(String originalRedemptionType) {
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.jNLC3lHE() && Intrinsics.areEqual("GOLDCOINS", originalRedemptionType)) {
            return true;
        }
        return !commonUtility.jNLC3lHE() && Intrinsics.areEqual("COINS", originalRedemptionType);
    }

    public final void eLTtT() {
        ii763sXT();
        dtqdTx();
        k5jtefQd();
        verQq();
    }

    public final void eYV4OT() {
        int i10;
        ArrayList<ScratchCardData> arrayList = this.scratchCardList;
        if (arrayList != null) {
            i10 = 0;
            for (ScratchCardData scratchCardData : arrayList) {
                if (!scratchCardData.isCustomType && !scratchCardData.isCardScratched && !scratchCardData.isLockedCard) {
                    i10++;
                }
            }
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            C6.AAnYcst launchPref = CashbackPreferenceUtility.INSTANCE.getLaunchPref(this);
            launchPref.oZ7qYn("ads_reserved_card_status", false);
            launchPref.oZ7qYn("ads_reserved_card_timestamp", false);
        }
    }

    public final void fl0uGCpi() {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.v2.features.scratchcard.v2.U080F
            @Override // java.lang.Runnable
            public final void run() {
                V2ScratchCardCarouselActivity.cVesuPTl(this.njNibPNp);
            }
        }, 1200L);
    }

    public final void gYrer6(ScratchCardData scratchCardData) {
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g;
        View viewQLLw0g;
        net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g2;
        View viewQLLw0g2;
        Iterator it2 = this.scratchCardList.iterator();
        int i10 = -1;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ScratchCardData scratchCardData2 = (ScratchCardData) next;
            if (Intrinsics.areEqual(scratchCardData2 != null ? scratchCardData2.scratchCardId : null, scratchCardData.scratchCardId)) {
                i10 = i11;
            }
            i11 = i12;
        }
        if (i10 == -1) {
            return;
        }
        if (scratchCardData.voucherSavedState == 0) {
            ((ScratchCardData) this.scratchCardList.get(i10)).voucherSavedState = 0;
            ScratchCardData scratchCardData3 = (ScratchCardData) this.scratchCardList.get(i10);
            if (scratchCardData3 == null || (qChIE25g2 = scratchCardData3.progress) == null || (viewQLLw0g2 = qChIE25g2.qLLw0g()) == null) {
                return;
            }
            Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Object obj = this.scratchCardList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            mY3jR.rCZ0V(viewQLLw0g2, (ScratchCardData) obj, this.headerItemCallbackListener);
            return;
        }
        ((ScratchCardData) this.scratchCardList.get(i10)).voucherSavedState = scratchCardData.voucherSavedState;
        if (scratchCardData.voucherSavedState == 2) {
            Db8eU7XV.MY3jR mY3jR2 = Db8eU7XV.eszJ2B0a;
            mY3jR2.rrOpSI(this, "cashback_offers", "unlike_ads_deal_success", Db8eU7XV.MY3jR.d3penA(mY3jR2, scratchCardData, false, 2, null));
            ScratchCardData scratchCardData4 = (ScratchCardData) this.scratchCardList.get(i10);
            if (scratchCardData4 != null && (qChIE25g = scratchCardData4.progress) != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null) {
                Object obj2 = this.scratchCardList.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                mY3jR2.pGHyP(viewQLLw0g, (ScratchCardData) obj2, this.headerItemCallbackListener);
            }
            final net.one97.paytm.vipcashback.fragment.LNd998w lNd998w = new net.one97.paytm.vipcashback.fragment.LNd998w();
            lNd998w.setCancelable(false);
            lNd998w.show(getSupportFragmentManager(), (String) null);
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.v2.features.scratchcard.v2.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    V2ScratchCardCarouselActivity.pShAnnp(lNd998w);
                }
            }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
            mY3jR2.rrOpSI(this, "cashback_offers", "unlike_thanks_shown", Db8eU7XV.MY3jR.d3penA(mY3jR2, scratchCardData, false, 2, null));
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public final void h8vFiYqL() {
        tp.LNd998w.MY3jR mY3jREszJ2B0a = p605tp.LNd998w.eszJ2B0a().ivfTYNl(new p635up.XbU7b()).eszJ2B0a(new p752yp.MY3jR(this));
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        p605tp.MY3jR mY3jRAXYSYCVY = mY3jREszJ2B0a.zDWsfFRp(new p752yp.JQAVH(applicationContext)).eLbhX59K(new p635up.MY3jR(Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i())).aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "build(...)");
        ScratchCardViewModel scratchCardViewModelAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY();
        this.scratchCardViewModel = scratchCardViewModelAXYSYCVY;
        if (scratchCardViewModelAXYSYCVY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModelAXYSYCVY = null;
        }
        mY3jRAXYSYCVY.eszJ2B0a(scratchCardViewModelAXYSYCVY);
    }

    public final void hbAvDA5() {
        this.rvCarousel = (ViewPager2) findViewById(Mp.W7Cnq5.rvCarousel);
        this.scratchCardCarouselAdapter = new O0DWnU(this.scratchCardList, this.itemCallback, this, this);
        int i10 = Mp.W7Cnq5.back_arrow;
        ((ImageView) findViewById(i10)).setOnClickListener(this);
        ((ImageView) findViewById(i10)).setColorFilter(getColor(Mp.LNd998w.white));
        net.one97.paytm.vipcashback.utils.RNKsLmd rNKsLmd = net.one97.paytm.vipcashback.utils.RNKsLmd.eszJ2B0a;
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        DealOfferViewModel dealOfferViewModel = null;
        net.one97.paytm.vipcashback.utils.RNKsLmd.eLbhX59K(rNKsLmd, viewFindViewById, 0, 2, null);
        ujRx4Hw0();
        eLTtT();
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        O0DWnU o0DWnU = this.scratchCardCarouselAdapter;
        if (o0DWnU == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
            o0DWnU = null;
        }
        viewPager2.setAdapter(o0DWnU);
        ViewPager2 viewPager3 = this.rvCarousel;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager3 = null;
        }
        viewPager3.setOffscreenPageLimit(1);
        ViewPager2 viewPager4 = this.rvCarousel;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager4 = null;
        }
        DealOfferViewModel dealOfferViewModel2 = this.dealOfferViewModel;
        if (dealOfferViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
        } else {
            dealOfferViewModel = dealOfferViewModel2;
        }
        viewPager4.setCurrentItem(dealOfferViewModel.getItemClickPosition(), false);
        aYNvW();
    }

    public final void iQdQxA() {
        if (getWindow() != null) {
            getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.color_11273F));
        }
        setRequestedOrientation(Build.VERSION.SDK_INT == 26 ? -1 : 1);
    }

    public final Integer idA9qq(int fromIndex) {
        ScratchCardData scratchCardData;
        while (fromIndex < this.scratchCardList.size()) {
            ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, fromIndex);
            if (scratchCardData2 != null && !scratchCardData2.isCardScratched && (scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, fromIndex)) != null && scratchCardData.isScratchCard) {
                return Integer.valueOf(fromIndex);
            }
            fromIndex++;
        }
        return null;
    }

    public final void ii763sXT() {
        this.cashbackWonView = findViewById(Mp.W7Cnq5.cashback_won);
        this.cashbackPointsView = findViewById(Mp.W7Cnq5.cashback_points);
        this.cashbackVouchersView = findViewById(Mp.W7Cnq5.cashback_vouchers);
        View view = this.cashbackWonView;
        ConstraintLayout constraintLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
            view = null;
        }
        view.setOnClickListener(this);
        View view2 = this.cashbackPointsView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsView");
            view2 = null;
        }
        view2.setOnClickListener(this);
        View view3 = this.cashbackVouchersView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVouchersView");
            view3 = null;
        }
        view3.setOnClickListener(this);
        this.topHeaderSection = (ConstraintLayout) findViewById(Mp.W7Cnq5.top_header_section);
        View view4 = this.cashbackWonView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
            view4 = null;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        int i10 = Mp.LNd998w.color_15304F;
        view4.setBackground(companion.oqgjooY(this, i10, 20.0f, 20.0f));
        View view5 = this.cashbackPointsView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsView");
            view5 = null;
        }
        view5.setBackground(companion.oqgjooY(this, i10, 20.0f, 20.0f));
        View view6 = this.cashbackVouchersView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVouchersView");
            view6 = null;
        }
        view6.setBackground(companion.oqgjooY(this, i10, 20.0f, 20.0f));
        ((TextView) findViewById(Mp.W7Cnq5.cashback_won_text)).setText(getString(Mp.HicDZW.cashback_won));
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.cashback_points_text);
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        textView.setText(getString(commonUtility.jNLC3lHE() ? Mp.HicDZW.v2_gold_coin : Mp.HicDZW.v2_cashback_points));
        ((TextView) findViewById(Mp.W7Cnq5.cashback_voucher_text)).setText(getString(Mp.HicDZW.vouchers));
        ((ImageView) findViewById(Mp.W7Cnq5.cashback_won_image)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, Mp.XbU7b.ic_cashback_won));
        ((ImageView) findViewById(Mp.W7Cnq5.cashback_points_image)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, commonUtility.jNLC3lHE() ? Mp.XbU7b.cashback_v2_goldcoins : Mp.XbU7b.ic_cashback_points));
        ((ImageView) findViewById(Mp.W7Cnq5.cashback_voucher_image)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, Mp.XbU7b.ic_my_vouchers));
        CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.cashback_won_count);
        this.cashbackWonCount = counterAnimationTextView;
        if (counterAnimationTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
            counterAnimationTextView = null;
        }
        counterAnimationTextView.setText("₹" + p682wc.LNd998w.eszJ2B0a(Double.parseDouble(commonUtility.nyeBEo())));
        CounterAnimationTextView counterAnimationTextView2 = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.cashback_points_count);
        this.cashbackPointsCount = counterAnimationTextView2;
        if (counterAnimationTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
            counterAnimationTextView2 = null;
        }
        counterAnimationTextView2.setText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(commonUtility.jNLC3lHE() ? commonUtility.z3luKc() : commonUtility.eImdmIyv())));
        CounterAnimationTextView counterAnimationTextView3 = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.cashback_voucher_count);
        this.cashbackVoucherCount = counterAnimationTextView3;
        if (counterAnimationTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
            counterAnimationTextView3 = null;
        }
        counterAnimationTextView3.setText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(commonUtility.aNB31q())));
        View view7 = this.cashbackWonView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
            view7 = null;
        }
        view7.setContentDescription(getString(Mp.HicDZW.accessibility_cashback_won_value, commonUtility.nyeBEo()));
        View view8 = this.cashbackPointsView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsView");
            view8 = null;
        }
        view8.setContentDescription(commonUtility.jNLC3lHE() ? getString(Mp.HicDZW.accessibility_gold_coins_value, commonUtility.z3luKc()) : getString(Mp.HicDZW.accessibility_cashback_points_value, commonUtility.eImdmIyv()));
        View view9 = this.cashbackVouchersView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVouchersView");
            view9 = null;
        }
        view9.setContentDescription(getString(Mp.HicDZW.accessibility_my_vouchers_value, commonUtility.aNB31q()));
        net.one97.paytm.vipcashback.utils.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.vipcashback.utils.Jg4Z0Io9.eszJ2B0a;
        ConstraintLayout constraintLayout2 = this.topHeaderSection;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topHeaderSection");
        } else {
            constraintLayout = constraintLayout2;
        }
        jg4Z0Io9.sMxPLer(constraintLayout);
    }

    public final void jMJwZ(View view, ScratchCardData mCardInfo) {
        kZTVc(mCardInfo);
        Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
        Intrinsics.checkNotNull(mCardInfo);
        mY3jR.sMxPLer(view, this, mCardInfo, this.headerItemCallbackListener);
    }

    public final void jbJcSKo(ArrayList labels) {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        BottomSheetDialog bottomSheetDialog = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.lLajV96G();
        pWVfDNv().setVisibility(4);
        BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            bottomSheetDialog = bottomSheetDialog2;
        }
        bottomSheetDialog.dismiss();
        mnnFu(this, "bottomsheet_widget", "claim_more_rewards_clicked", labels, "/bottomsheet", "cashback");
    }

    public final ArrayList jm5yZfKh(ScratchCardData mCardInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mCardInfo.dealBrand);
        String str = mCardInfo.dealId;
        if (str == null) {
            str = "";
        }
        arrayList.add(str);
        arrayList.add(mCardInfo.dealValue);
        return arrayList;
    }

    public final ViewPager2.Lx1jI jpIDt() {
        ViewPager2.Lx1jI lx1jI = this.pageTransformer;
        if (lx1jI != null) {
            return lx1jI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageTransformer");
        return null;
    }

    public final void k5jtefQd() {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.getCashbackPointsHighlight().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.oTNo2(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        }));
    }

    public final void kZTVc(ScratchCardData mCardInfo) {
        ArrayList arrayListJm5yZfKh = jm5yZfKh(mCardInfo);
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        String str = mCardInfo.voucher_brand_description;
        arrayListJm5yZfKh.add(str != null ? str : "");
        Unit unit = Unit.INSTANCE;
        aIDER(this, "cashback_offers", "ads_deal_viewed", arrayListJm5yZfKh, "/cashback-landing", "cashback");
    }

    public final void kizXFy() {
        ViewPager2 viewPager2 = this.rvCarousel;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        O0DWnU o0DWnU = this.scratchCardCarouselAdapter;
        if (o0DWnU == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
            o0DWnU = null;
        }
        viewPager2.setAdapter(o0DWnU);
        ViewPager2 viewPager4 = this.rvCarousel;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
        } else {
            viewPager3 = viewPager4;
        }
        viewPager3.setCurrentItem(this.currentVisibleCardPosition, false);
    }

    public final void lCjgB6Qn() {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        DealOfferViewModel dealOfferViewModel = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        if (scratchCardViewModel.vX83xAS8()) {
            xUx1Ru();
            return;
        }
        net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a.eLbhX59K();
        DealOfferViewModel dealOfferViewModel2 = this.dealOfferViewModel;
        if (dealOfferViewModel2 != null) {
            if (dealOfferViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                dealOfferViewModel2 = null;
            }
            if (dealOfferViewModel2.getData() != null) {
                DealOfferViewModel dealOfferViewModel3 = this.dealOfferViewModel;
                if (dealOfferViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                } else {
                    dealOfferViewModel = dealOfferViewModel3;
                }
                dealOfferViewModel.o8XBpFs();
            }
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (ScratchCardData scratchCardData : this.scratchCardList) {
            boolean z10 = scratchCardData.isCardScratched;
            if (z10) {
                i11++;
            }
            if (scratchCardData.isCardViewedInCarousel) {
                i10++;
            }
            boolean z11 = scratchCardData.isCustomType;
            if (!z11) {
                i12++;
            }
            if (z10 && !z11) {
                i13++;
            }
        }
        ArrayList arrayList = new ArrayList();
        int size = this.scratchCardList.size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(size);
        arrayList.add(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i10);
        arrayList.add(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(i11);
        arrayList.add(sb4.toString());
        rVUZ0kT("cashback_offers", "SC_Scratch_interaction", arrayList);
        if (i12 == i13 && i13 > 0) {
            CommonUtility.eszJ2B0a.pfHToxF(0);
            net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.ivfTYNl();
        }
        if (i11 > 0 || this.isSpinWheelEventReceived) {
            Intent intent = new Intent();
            intent.putExtra("totalScratchedCard", i11);
            intent.putExtra("isSpinWheelEventReceived", this.isSpinWheelEventReceived);
            setResult(-1, intent);
        }
        this.isSpinWheelEventReceived = false;
        finish();
    }

    /* JADX INFO: renamed from: mOqPmzTu, reason: from getter */
    public final Function1 getHeaderItemCallbackListener() {
        return this.headerItemCallbackListener;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.gmzPK.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final void nQhc4EwB(ScratchCardData scratchCardData) {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.cS1hSU(scratchCardData);
        Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
        mY3jR.rrOpSI(this, "cashback_offers", "unlike_ads_deal_hit", Db8eU7XV.MY3jR.d3penA(mY3jR, scratchCardData, false, 2, null));
    }

    public final ArrayList oXeC8(int index, String scratchCardEvent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList = new ArrayList();
        if (this.scratchCardList.size() > index) {
            arrayList.add(((ScratchCardData) this.scratchCardList.get(index)).originalRedeemptionType);
            String str9 = "";
            if (((ScratchCardData) this.scratchCardList.get(index)).luckyDraw.booleanValue()) {
                str = "lucky_draw_scratchcard";
            } else if (((ScratchCardData) this.scratchCardList.get(index)).isBetterLuck) {
                str = "better_luck";
            } else if (((ScratchCardData) this.scratchCardList.get(index)).isLockedCard) {
                str = "locked_scratchcard";
            } else if (((ScratchCardData) this.scratchCardList.get(index)).isGoldCard) {
                str = "gold_scratchcard";
            } else {
                ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData == null || !scratchCardData.isCustomType) {
                    str = "scratchcard";
                } else {
                    str = ((ScratchCardData) this.scratchCardList.get(index)).refrenceId;
                    if (str == null) {
                        str = "";
                    }
                }
            }
            ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
            if (scratchCardData2 != null && scratchCardData2.showExpiryTimer) {
                str = str + "_flashdeal";
            }
            arrayList.add(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(index);
            arrayList.add(sb2.toString());
            String str10 = ((ScratchCardData) this.scratchCardList.get(index)).groupId;
            if (str10 == null || StringsKt.isBlank(str10) || !Intrinsics.areEqual(scratchCardEvent, "scratch_card_scratched")) {
                arrayList.add("");
            } else {
                arrayList.add(((ScratchCardData) this.scratchCardList.get(index)).groupId);
            }
            ScratchCardData scratchCardData3 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
            if (scratchCardData3 == null || (str2 = scratchCardData3.type) == null) {
                str2 = "";
            }
            arrayList.add(str2);
            ArrayList arrayList2 = this.scratchCardList;
            int i10 = 0;
            if (arrayList2 == null || !arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (!Intrinsics.areEqual(((ScratchCardData) it2.next()).originalRedeemptionType, "SPIN_THE_WHEEL") && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            arrayList.add(String.valueOf(i10));
            ScratchCardData scratchCardData4 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
            if (Intrinsics.areEqual(scratchCardData4 != null ? scratchCardData4.originalRedeemptionType : null, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl())) {
                ScratchCardData scratchCardData5 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData5 == null || (str6 = scratchCardData5.dealId) == null) {
                    str6 = "";
                }
                arrayList.add(str6);
                ScratchCardData scratchCardData6 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData6 == null || (str7 = scratchCardData6.dealBrand) == null) {
                    str7 = "";
                }
                arrayList.add(str7);
                ScratchCardData scratchCardData7 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData7 != null && (str8 = scratchCardData7.voucher_brand_description) != null) {
                    str9 = str8;
                }
                arrayList.add(str9);
                return arrayList;
            }
            ScratchCardData scratchCardData8 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
            if (Intrinsics.areEqual("MGV", scratchCardData8 != null ? scratchCardData8.originalRedeemptionType : null)) {
                ScratchCardData scratchCardData9 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData9 == null || (str4 = scratchCardData9.dealId) == null) {
                    str4 = "";
                }
                arrayList.add(str4);
                ScratchCardData scratchCardData10 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData10 == null || (str5 = scratchCardData10.dealBrand) == null) {
                    str5 = "";
                }
                arrayList.add(str5);
                arrayList.add("");
                return arrayList;
            }
            ScratchCardData scratchCardData11 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
            if (Intrinsics.areEqual("SUPERCASH_GAME", scratchCardData11 != null ? scratchCardData11.originalRedeemptionType : null)) {
                arrayList.add("");
                arrayList.add("");
                ScratchCardData scratchCardData12 = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, index);
                if (scratchCardData12 != null && (str3 = scratchCardData12.dealBrand) != null) {
                    str9 = str3;
                }
                arrayList.add(str9);
            }
        }
        return arrayList;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lCjgB6Qn();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        if (v10 != null) {
            int id2 = v10.getId();
            if (id2 == Mp.W7Cnq5.cashback_won) {
                rVUZ0kT("cashback_offers", "SC_cashback_won_clicked", null);
                qg4zObi(CommonUtility.eszJ2B0a.eTQUrp());
                return;
            }
            if (id2 == Mp.W7Cnq5.cashback_points) {
                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                rVUZ0kT("cashback_offers", commonUtility.jNLC3lHE() ? "SC_gold_points_won_clicked" : "SC_points_won_clicked", null);
                qg4zObi(commonUtility.jNLC3lHE() ? commonUtility.fk0tr() : commonUtility.mK94T());
            } else if (id2 == Mp.W7Cnq5.cashback_vouchers) {
                rVUZ0kT("cashback_offers", "SC_vouchers_won_clicked", null);
                qg4zObi(CommonUtility.eszJ2B0a.ydGaB1bU());
            } else if (id2 == Mp.W7Cnq5.back_arrow) {
                lCjgB6Qn();
            }
        }
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        h8vFiYqL();
        super.onCreate(savedInstanceState);
        iQdQxA();
        kbvYIwF(Mp.LNd998w.color_11273F);
        setContentView(Mp.GU39Hcg.v2_activity_scratch_card_carousel);
        qH1ZRC();
        zECWbFJ();
        uvpAZ();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        BottomSheetDialog bottomSheetDialog = this.bottomSheetDialog;
        DealOfferViewModel dealOfferViewModel = null;
        if (bottomSheetDialog != null) {
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            if (bottomSheetDialog.isShowing()) {
                BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
                if (bottomSheetDialog2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                    bottomSheetDialog2 = null;
                }
                bottomSheetDialog2.dismiss();
            }
        }
        eYV4OT();
        net.one97.paytm.vipcashback.utils.ItX6BnZf.njNibPNp.osx7Pl0E();
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel != null) {
            if (scratchCardViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel = null;
            }
            scratchCardViewModel.uahdTd("");
        }
        DealOfferViewModel dealOfferViewModel2 = this.dealOfferViewModel;
        if (dealOfferViewModel2 != null) {
            if (dealOfferViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            } else {
                dealOfferViewModel = dealOfferViewModel2;
            }
            dealOfferViewModel.jcL6PiUV("");
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.v2.features.scratchcard.v2.O0DWnU.AAnYcst
    public void onLoadMore() {
        DealOfferViewModel dealOfferViewModel = this.dealOfferViewModel;
        DealOfferViewModel dealOfferViewModel2 = null;
        if (dealOfferViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel = null;
        }
        if (dealOfferViewModel.lAA5v0F()) {
            DealOfferViewModel dealOfferViewModel3 = this.dealOfferViewModel;
            if (dealOfferViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                dealOfferViewModel3 = null;
            }
            if (dealOfferViewModel3.zY0gbzI()) {
                return;
            }
            DealOfferViewModel dealOfferViewModel4 = this.dealOfferViewModel;
            if (dealOfferViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            } else {
                dealOfferViewModel2 = dealOfferViewModel4;
            }
            dealOfferViewModel2.kuaYnerb();
            this.isPaginationNeeded = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            arrayList.add("");
            int size = ((this.scratchCardList.size() / 20) + (this.scratchCardList.size() % 20 == 0 ? 0 : 1)) - 1;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(size);
            arrayList.add(sb2.toString());
            rVUZ0kT("cashback_offers", "SC_carousel_next", arrayList);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a.aXYSYCVY();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.scratchCardList.size() <= 0 || this.currentVisibleCardPosition >= this.scratchCardList.size()) {
            return;
        }
        Object obj = this.scratchCardList.get(this.currentVisibleCardPosition);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ScratchCardData scratchCardData = (ScratchCardData) obj;
        if (scratchCardData.isLockedCard) {
            net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a.q1ORKN(scratchCardData.unlocksAtTime, this.currentVisibleCardPosition, scratchCardData.lockedCardView, scratchCardData);
            return;
        }
        if (!scratchCardData.showExpiryTimer || scratchCardData.isCardScratched) {
            return;
        }
        net.one97.paytm.vipcashback.utils.EY5bX.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a;
        String expireAt = scratchCardData.expireAt;
        Intrinsics.checkNotNullExpressionValue(expireAt, "expireAt");
        Long lValueOf = Long.valueOf(Long.parseLong(expireAt));
        int i10 = this.currentVisibleCardPosition;
        String scratchCardId = scratchCardData.scratchCardId;
        Intrinsics.checkNotNullExpressionValue(scratchCardId, "scratchCardId");
        mY3jR.q1ORKN(lValueOf, i10, z8FYmQ(scratchCardId), scratchCardData);
    }

    public final View pWVfDNv() {
        View view = this.backgroundForBottomSheetView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backgroundForBottomSheetView");
        return null;
    }

    public final void pnM8H() {
        this.isApiOrAnimationWorking = true;
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.setUserInputEnabled(false);
        fl0uGCpi();
    }

    public final void qg4zObi(String deeplink) {
        if (deeplink == null || deeplink.length() == 0) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(this, deeplink);
    }

    public final void rVUZ0kT(String eventCategory, String eventAction, ArrayList labels) {
        if (labels == null) {
            labels = new ArrayList();
        }
        aIDER(this, eventCategory, eventAction, labels, "/cashback-landing", "cashback");
    }

    public final void sKXAQ1t(ScratchCardData mCardInfo) {
        ArrayList arrayListJm5yZfKh = jm5yZfKh(mCardInfo);
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add(mCardInfo.type);
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        String str = mCardInfo.voucher_brand_description;
        arrayListJm5yZfKh.add(str != null ? str : "");
        Unit unit = Unit.INSTANCE;
        aIDER(this, "cashback_offers", "ads_deal_obtained", arrayListJm5yZfKh, "/cashback-landing", "cashback");
    }

    public final void setBackgroundForBottomSheetView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.backgroundForBottomSheetView = view;
    }

    public final void sxFvHXY(ScratchCardData mCardInfo) {
        ArrayList arrayListJm5yZfKh = jm5yZfKh(mCardInfo);
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add(mCardInfo.type);
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        arrayListJm5yZfKh.add("");
        String str = mCardInfo.voucher_brand_description;
        arrayListJm5yZfKh.add(str != null ? str : "");
        Unit unit = Unit.INSTANCE;
        aIDER(this, "cashback_offers", "promo_deal_obtained", arrayListJm5yZfKh, "/cashback-landing", "cashback");
    }

    public final void ujRx4Hw0() {
        this.pageTranslationX = ((float) (((double) (Resources.getSystem().getDisplayMetrics().widthPixels - net.one97.paytm.vipcashback.utils.Jg4Z0Io9.eszJ2B0a.ivfTYNl())) * 0.85d)) + 0;
        wfoNLtWI(new ViewPager2.Lx1jI() { // from class: net.one97.paytm.v2.features.scratchcard.v2.NUIvmoc
            @Override // androidx.viewpager2.widget.ViewPager2.Lx1jI
            public final void transformPage(View view, float f10) {
                V2ScratchCardCarouselActivity.egPsQi(this.eszJ2B0a, view, f10);
            }
        });
        ViewPager2 viewPager2 = this.rvCarousel;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.setPageTransformer(jpIDt());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.scratchCardList;
        DealOfferViewModel dealOfferViewModel = this.dealOfferViewModel;
        if (dealOfferViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel = null;
        }
        ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(arrayList2, dealOfferViewModel.getItemClickPosition());
        arrayList.add((scratchCardData == null || !scratchCardData.isCardScratched) ? "unscratched" : "scratched");
        arrayList.add("");
        DealOfferViewModel dealOfferViewModel2 = this.dealOfferViewModel;
        if (dealOfferViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel2 = null;
        }
        int itemClickPosition = dealOfferViewModel2.getItemClickPosition();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(itemClickPosition);
        arrayList.add(sb2.toString());
        ArrayList arrayList3 = this.scratchCardList;
        DealOfferViewModel dealOfferViewModel3 = this.dealOfferViewModel;
        if (dealOfferViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel3 = null;
        }
        ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(arrayList3, dealOfferViewModel3.getItemClickPosition());
        if (scratchCardData2 != null) {
            scratchCardData2.isCardViewedInCarousel = true;
        }
        DealOfferViewModel dealOfferViewModel4 = this.dealOfferViewModel;
        if (dealOfferViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel4 = null;
        }
        rVUZ0kT("cashback_offers", "scratch_card_viewed", oXeC8(dealOfferViewModel4.getItemClickPosition(), "scratch_card_viewed"));
        ViewPager2 viewPager4 = this.rvCarousel;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
        } else {
            viewPager3 = viewPager4;
        }
        viewPager3.zPJpxWz(new W7Cnq5());
    }

    public final void uvpAZ() {
        if (p497q7.Lx1jI.eGN7m5(this)) {
            String strOZ7qYn = Tp.N1vNRFSd.eszJ2B0a.oZ7qYn();
            String strELbhX59K = p497q7.Bv3FS.eLbhX59K(this, false);
            SFContainer companion = SFManager.INSTANCE.getInstance(this, new SFContainerModel(strOZ7qYn + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(this) + strELbhX59K, "CASHBACK", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null));
            ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
            if (scratchCardViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel = null;
            }
            companion.attachObserver(scratchCardViewModel.getSfDataObserver(), false);
            SFContainer.DefaultImpls.getStoreFrontReponse$default(companion, CommonMethods.eszJ2B0a.gOqrBax(), null, 2, null);
        }
    }

    public final void v8p4FNN(int position, boolean isSmoothScroll) {
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(position, isSmoothScroll);
    }

    public final void verQq() {
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.getCashbackVouchersHighlight().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V2ScratchCardCarouselActivity.l67YuttP(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        }));
    }

    public final void wfoNLtWI(ViewPager2.Lx1jI lx1jI) {
        Intrinsics.checkNotNullParameter(lx1jI, "<set-?>");
        this.pageTransformer = lx1jI;
    }

    public final void xUx1Ru() {
        setBackgroundForBottomSheetView(findViewById(Mp.W7Cnq5.backgroundForExitBottomSheet));
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        ScratchCardViewModel scratchCardViewModel2 = null;
        if (scratchCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel = null;
        }
        scratchCardViewModel.mVdmkF();
        ScratchCardViewModel scratchCardViewModel3 = this.scratchCardViewModel;
        if (scratchCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel3 = null;
        }
        if (scratchCardViewModel3.getSfSelectedTag() == 0) {
            ScratchCardViewModel scratchCardViewModel4 = this.scratchCardViewModel;
            if (scratchCardViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            } else {
                scratchCardViewModel2 = scratchCardViewModel4;
            }
            scratchCardViewModel2.lLajV96G();
            lCjgB6Qn();
            return;
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this, Mp.JQAVH.TransparentBottomSheet);
        this.bottomSheetDialog = bottomSheetDialog;
        bottomSheetDialog.setCancelable(false);
        View viewInflate = getLayoutInflater().inflate(Mp.GU39Hcg.fragment_carousel_back_action, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.AXWzg4r
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                V2ScratchCardCarouselActivity.b2Rm3GCi(dialogInterface);
            }
        });
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(Mp.W7Cnq5.ivTopLottieIcon);
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("cashback_gift_box.json");
            lottieAnimationView.playAnimation();
        }
        TextView textView = (TextView) viewInflate.findViewById(Mp.W7Cnq5.tvTitle);
        if (textView != null) {
            ScratchCardViewModel scratchCardViewModel5 = this.scratchCardViewModel;
            if (scratchCardViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel5 = null;
            }
            textView.setText(Html.fromHtml(scratchCardViewModel5.getSfExitBsTitle(), 63));
        }
        TextView textView2 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.tvSubtitle);
        if (textView2 != null) {
            ScratchCardViewModel scratchCardViewModel6 = this.scratchCardViewModel;
            if (scratchCardViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel6 = null;
            }
            textView2.setText(Html.fromHtml(scratchCardViewModel6.getSfExitBsSubtitle(), 63));
        }
        TextView textView3 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.tvUnlockCta);
        if (textView3 != null) {
            ScratchCardViewModel scratchCardViewModel7 = this.scratchCardViewModel;
            if (scratchCardViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel7 = null;
            }
            String strHLnhOuCL = scratchCardViewModel7.hLnhOuCL();
            if (strHLnhOuCL.length() == 0) {
                strHLnhOuCL = fc6oya3h.RFQ3AA8.qLLw0g(this, Mp.HicDZW.cashback_unlock_more_rewards_cta);
                Intrinsics.checkNotNullExpressionValue(strHLnhOuCL, "getString(...)");
            }
            textView3.setText(strHLnhOuCL);
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            ScratchCardViewModel scratchCardViewModel8 = this.scratchCardViewModel;
            if (scratchCardViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel8 = null;
            }
            textView3.setTextColor(commonUtility.wtGiK9b(scratchCardViewModel8.kD6QDVn(), SFConstants.SF_WHITE_COLOR_CONSTANT));
        }
        TextView textView4 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.bExitCta);
        ScratchCardViewModel scratchCardViewModel9 = this.scratchCardViewModel;
        if (scratchCardViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel9 = null;
        }
        String strGUh8W = scratchCardViewModel9.gUh8W();
        if (strGUh8W.length() == 0) {
            strGUh8W = fc6oya3h.RFQ3AA8.qLLw0g(this, Mp.HicDZW.cashback_exit_from_now);
            Intrinsics.checkNotNullExpressionValue(strGUh8W, "getString(...)");
        }
        textView4.setText(strGUh8W);
        CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
        ScratchCardViewModel scratchCardViewModel10 = this.scratchCardViewModel;
        if (scratchCardViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel10 = null;
        }
        textView4.setTextColor(commonUtility2.wtGiK9b(scratchCardViewModel10.kYt7w(), "#00b8f5"));
        final ArrayList arrayList = new ArrayList();
        ScratchCardViewModel scratchCardViewModel11 = this.scratchCardViewModel;
        if (scratchCardViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel11 = null;
        }
        arrayList.add(scratchCardViewModel11.getSfExitBsSubtitle());
        ScratchCardViewModel scratchCardViewModel12 = this.scratchCardViewModel;
        if (scratchCardViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel12 = null;
        }
        arrayList.add(String.valueOf(scratchCardViewModel12.getExitUnscratchedScCount()));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                V2ScratchCardCarouselActivity.bbm3Ae8Q(this.njNibPNp, arrayList, view);
            }
        });
        CardView cardView = (CardView) viewInflate.findViewById(Mp.W7Cnq5.bUnlockCta);
        ScratchCardViewModel scratchCardViewModel13 = this.scratchCardViewModel;
        if (scratchCardViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel13 = null;
        }
        cardView.setCardBackgroundColor(commonUtility2.wtGiK9b(scratchCardViewModel13.cSLNcU(), "#00b8f5"));
        cardView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                V2ScratchCardCarouselActivity.nixfT0(this.njNibPNp, view);
            }
        });
        viewInflate.findViewById(Mp.W7Cnq5.rootCarouselBackContent).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                V2ScratchCardCarouselActivity.zqnm7T(view);
            }
        });
        viewInflate.findViewById(Mp.W7Cnq5.carouselBackNegativeArea).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                V2ScratchCardCarouselActivity.gPR8wSDL(this.njNibPNp, view);
            }
        });
        BottomSheetDialog bottomSheetDialog3 = this.bottomSheetDialog;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog3 = null;
        }
        bottomSheetDialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.RkdvoZ
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return V2ScratchCardCarouselActivity.kNsovV(this.njNibPNp, dialogInterface, i10, keyEvent);
            }
        });
        CardView cardView2 = (CardView) viewInflate.findViewById(Mp.W7Cnq5.topCornerCard);
        if (cardView2 != null) {
            ScratchCardViewModel scratchCardViewModel14 = this.scratchCardViewModel;
            if (scratchCardViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel14 = null;
            }
            cardView2.setCardBackgroundColor(commonUtility2.wtGiK9b(scratchCardViewModel14.mnnFu(), "#FFFFFF"));
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(Mp.W7Cnq5.llbackDetails);
        if (linearLayout != null) {
            ScratchCardViewModel scratchCardViewModel15 = this.scratchCardViewModel;
            if (scratchCardViewModel15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
                scratchCardViewModel15 = null;
            }
            linearLayout.setBackgroundColor(commonUtility2.wtGiK9b(scratchCardViewModel15.mnnFu(), "#FFFFFF"));
        }
        BottomSheetDialog bottomSheetDialog4 = this.bottomSheetDialog;
        if (bottomSheetDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog4 = null;
        }
        bottomSheetDialog4.setContentView(viewInflate);
        pWVfDNv().setVisibility(0);
        BottomSheetDialog bottomSheetDialog5 = this.bottomSheetDialog;
        if (bottomSheetDialog5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog5 = null;
        }
        bottomSheetDialog5.show();
        ArrayList arrayList2 = new ArrayList();
        ScratchCardViewModel scratchCardViewModel16 = this.scratchCardViewModel;
        if (scratchCardViewModel16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
            scratchCardViewModel16 = null;
        }
        arrayList2.add(scratchCardViewModel16.getSfExitBsSubtitle());
        ScratchCardViewModel scratchCardViewModel17 = this.scratchCardViewModel;
        if (scratchCardViewModel17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        } else {
            scratchCardViewModel2 = scratchCardViewModel17;
        }
        arrayList2.add(String.valueOf(scratchCardViewModel2.getExitUnscratchedScCount()));
        mnnFu(this, "bottomsheet_widget", "bottomsheet_widget_impression", arrayList2, "/bottomsheet", "cashback");
    }

    public final void xcLzV(ScratchCardFluxModel scratchCardFluxModel) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new AAnYcst(scratchCardFluxModel, null), 2, null);
    }

    public final void xdu68() {
        Intent intent = new Intent(this, (Class<?>) AJRVIPCashBackActivity.class);
        intent.putExtra("screen", "homescreen");
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        startActivity(intent);
        finish();
    }

    public final void y2LsG() {
        ViewPager2 viewPager2 = this.rvCarousel;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        int currentItem = viewPager2.getCurrentItem();
        ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(this.scratchCardList, currentItem);
        if (scratchCardData == null || scratchCardData.isCardScratched || scratchCardData.isCustomType || scratchCardData.isLockedCard) {
            Integer numIdA9qq = idA9qq(currentItem + 1);
            if (numIdA9qq == null) {
                numIdA9qq = idA9qq(0);
            }
            if (numIdA9qq != null) {
                int iIntValue = numIdA9qq.intValue();
                ViewPager2 viewPager4 = this.rvCarousel;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                } else {
                    viewPager3 = viewPager4;
                }
                viewPager3.setCurrentItem(iIntValue, true);
            }
        }
    }

    public final View z8FYmQ(String scratchCardId) {
        Intrinsics.checkNotNullParameter(scratchCardId, "scratchCardId");
        try {
            ViewPager2 viewPager2 = this.rvCarousel;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                viewPager2 = null;
            }
            if (viewPager2.getCurrentItem() >= 0) {
                ViewPager2 viewPager3 = this.rvCarousel;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                    viewPager3 = null;
                }
                if (viewPager3.getCurrentItem() < this.scratchCardList.size()) {
                    ArrayList arrayList = this.scratchCardList;
                    ViewPager2 viewPager4 = this.rvCarousel;
                    if (viewPager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                        viewPager4 = null;
                    }
                    ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(arrayList, viewPager4.getCurrentItem());
                    if (Intrinsics.areEqual(scratchCardId, scratchCardData != null ? scratchCardData.scratchCardId : null)) {
                        ViewPager2 viewPager5 = this.rvCarousel;
                        if (viewPager5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                            viewPager5 = null;
                        }
                        View childAt = viewPager5.getChildAt(0);
                        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                        RecyclerView.VI3TfJlk layoutManager = ((RecyclerView) childAt).getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        ViewPager2 viewPager6 = this.rvCarousel;
                        if (viewPager6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
                            viewPager6 = null;
                        }
                        return linearLayoutManager.findViewByPosition(viewPager6.getCurrentItem());
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void zECWbFJ() {
        try {
            net.one97.paytm.vipcashback.utils.ItX6BnZf.njNibPNp.eLbhX59K(new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V2ScratchCardCarouselActivity.tGEOvI2(this.njNibPNp, (ScratchCardFluxModel) obj);
                }
            });
        } catch (Exception unused) {
            Ac.HicDZW.zDWsfFRp(new Exception("Exception in initializeFluxSubscriber"));
        }
    }

    public final void zHXKq7(int[] colorArray, float[] radiiArray) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, Mp.XbU7b.cashback_gradient_border);
        Intrinsics.checkNotNull(drawableOsx7Pl0E, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) drawableOsx7Pl0E).findDrawableByLayerId(Mp.W7Cnq5.gradientDrawableBorder);
        Intrinsics.checkNotNull(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId;
        if (Build.VERSION.SDK_INT > 29) {
            gradientDrawable.setColors(colorArray, null);
        } else {
            gradientDrawable.setColors(colorArray);
        }
        gradientDrawable.setCornerRadii(radiiArray);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements CounterAnimationTextView.AAnYcst {
        public final /* synthetic */ Ref.IntRef aXYSYCVY;

        public XbU7b(Ref.IntRef intRef) {
            this.aXYSYCVY = intRef;
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
            String string = V2ScratchCardCarouselActivity.this.getString(Mp.HicDZW.accessibility_cashback_won_value, String.valueOf(this.aXYSYCVY.element));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            View view = V2ScratchCardCarouselActivity.this.cashbackWonView;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
                view = null;
            }
            view.setContentDescription(string);
            View view3 = V2ScratchCardCarouselActivity.this.cashbackWonView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonView");
            } else {
                view2 = view3;
            }
            view2.announceForAccessibility(string);
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    public static final void k1LND7E1(Boolean bool) {
    }

    public static final void zqnm7T(View view) {
    }
}
