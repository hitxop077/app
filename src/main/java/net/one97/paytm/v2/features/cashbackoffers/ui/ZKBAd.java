package net.one97.paytm.v2.features.cashbackoffers.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.navigation.internal.BX.meAnPBps;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CampaignData;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CategoryOfferListViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.VoucherViewModel;
import net.one97.paytm.v2.features.cashbackoffers.viewModel.OffersViewModel;
import net.one97.paytm.v2.features.scratchcard.v2.V2ScratchCardCarouselActivity;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u0081\u00022\u00020\u00012\u00020\u0002:\u0002\u0082\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0004J-\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010\u0004J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010;J)\u0010@\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bB\u0010CJ+\u0010I\u001a\u00020\u00072\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020D0G¢\u0006\u0004\bI\u0010JJC\u0010N\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020D0G2\u0006\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020D¢\u0006\u0004\bN\u0010OR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010l\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010Q\u001a\u0004\bi\u0010j\"\u0004\bk\u0010;R\u0016\u0010o\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010nR\u0016\u0010u\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010fR\"\u0010{\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010n\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0016\u0010}\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010nR*\u0010\u0085\u0001\u001a\u0004\u0018\u00010~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R,\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010fR\u0018\u0010\u0091\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010QR\u0018\u0010\u0093\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010QR\u001f\u0010\u0097\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010jR\u0018\u0010\u0099\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010QR\u0018\u0010\u009b\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010QR\u0018\u0010\u009d\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010QR\u001f\u0010 \u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009e\u0001\u0010\u0095\u0001\u001a\u0005\b\u009f\u0001\u0010jR\u001f\u0010£\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¡\u0001\u0010\u0095\u0001\u001a\u0005\b¢\u0001\u0010jR\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R)\u0010°\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010¬\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¸\u0001\u001a\u00030µ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001a\u0010¾\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b½\u0001\u0010³\u0001R\u001a\u0010Â\u0001\u001a\u00030¿\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001a\u0010È\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÇ\u0001\u0010»\u0001R\u001a\u0010Ì\u0001\u001a\u00030É\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001a\u0010Ó\u0001\u001a\u00030Ð\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001a\u0010×\u0001\u001a\u00030Ô\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001a\u0010Ù\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bØ\u0001\u0010»\u0001R\u001a\u0010Ý\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001a\u0010ß\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010Ü\u0001R\u001a\u0010á\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010Ü\u0001R\u001a\u0010ã\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bâ\u0001\u0010Ü\u0001R\u001a\u0010å\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010Ü\u0001R\u001a\u0010ç\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bæ\u0001\u0010Ü\u0001R\u0019\u00101\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bè\u0001\u0010»\u0001R\u001a\u0010ê\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bé\u0001\u0010Ü\u0001R\u001a\u0010ì\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bë\u0001\u0010³\u0001R\u001a\u0010î\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bí\u0001\u0010Ü\u0001R\u001a\u0010ð\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bï\u0001\u0010³\u0001R\u0019\u0010ò\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bñ\u0001\u0010Î\u0001R \u0010ö\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R \u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010õ\u0001R\u001a\u0010ü\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001¨\u0006\u0083\u0002"}, d2 = {"Lnet/one97/paytm/v2/features/cashbackoffers/ui/ZKBAd;", "Lsd/HicDZW;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$JQAVH;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initUI", "(Landroid/view/View;)V", "gqSXcI", "Landroid/content/Context;", "contextOfView", "oUtADv", "(Landroid/content/Context;)V", "", "offerType", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/MY3jR;", "egPsQi", "(I)Lnet/one97/paytm/v2/features/cashbacklanding/ui/MY3jR;", "hKDYFgjB", "ii763sXT", "wfoNLtWI", "zHXKq7", "iQdQxA", "shimmerRoot", "ujRx4Hw0", "color", "yhHcx", "(Landroid/view/View;I)V", "", "qCGxj", "()Z", "attr", "fallbackColorRes", "k3ZBqHt3", "(Landroid/view/View;II)I", "aI4k8", "r3XKhbvb", "m4NIP", "hjl7J", "hasMorePages", "oc8Tbfa", "(Z)V", "pI1P8L2", "fXhhr6w", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "gOqrBax", "isVisible", "xpUQKT", "(I)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "jMuFaJ", "()Ljava/lang/Boolean;", "", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "eventLabels", "fHcjTPEy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "context", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mCGnzV2j", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "njNibPNp", "I", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;", "vo5p9AUA", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;", "nixfT0", "()Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;", "qxaeMne0", "(Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;)V", "mAdapter", "gmzPK", "Ljava/lang/Integer;", "cardWidth", "Lzp/MY3jR;", "zYD7SXW6", "Lzp/MY3jR;", "aIDER", "()Lzp/MY3jR;", "setViewModel", "(Lzp/MY3jR;)V", "viewModel", "xINpNt2d", "Z", "isLoading", "fdmP9GD", "yuVF0a", "()I", "setVisibleThreshold", "visibleThreshold", "vskcqLTQ", "Ljava/lang/String;", "offerTag", "pz7TsV", "headerUrl", "dNE3s", "mAmount", "i2VlO", "offerActivated", "zigsCJW", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "className", "ca3iT", SearchTransactionHistory.EXTRA_PAGE_TITLE, "LHp/XbU7b;", "bBHqyf", "LHp/XbU7b;", "zqnm7T", "()LHp/XbU7b;", "ot8ywK", "(LHp/XbU7b;)V", "scratchableCardController", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "xnFvJEz", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "getScrollListener", "()Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "setScrollListener", "(Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;)V", "scrollListener", "cOkM2", "isClickInProcess", "sRtu3PUY", "collapsedToolbarHeight", "ytgMq", "expandToolbarHeight", "lw3QOa", "Lkotlin/Lazy;", "gPR8wSDL", "tollBarHeightDiff", "qLTwSRg", "singleHeadingTextSizeExpandState", "kEFka3", "singleHeadingTextSizeCollapsedState", "nhkrxQ", "headerTitleTextSizeExpandState", "gzG2nSGx", "bbm3Ae8Q", "headerTittleTextSizeDiff", "aunfN", "kNsovV", "translationX", "Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "lxTJQA", "Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "scratchCardViewModel", "Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/CategoryOfferListViewModel;", "c7YX1WU9", "Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/CategoryOfferListViewModel;", "categoryOfferListViewModel", "Lkotlin/Function1;", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "unpHX", "Lkotlin/jvm/functions/Function1;", "mOpenScratchCard", "Landroid/widget/ImageView;", "jac3rpKK", "Landroid/widget/ImageView;", "backArrowOffer", "Lcom/google/android/material/appbar/AppBarLayout;", "egwiL", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "hPPIn", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mainToolbar", "tEbMphw", "reedemRightArrowToolbar", "Landroidx/recyclerview/widget/RecyclerView;", "vzUOf", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "tsE7SX", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "swipeRefresh", "rNBr2J6", "noNetwork", "Landroid/widget/LinearLayout;", "gWHlGdCk", "Landroid/widget/LinearLayout;", "layoutNoData", "mmRtg", "Landroid/view/View;", "layoutCashbackWonNoData", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "iAc5tE", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "offerShimmerLayout", "Lcom/airbnb/lottie/LottieAnimationView;", "jjhZYMmG", "Lcom/airbnb/lottie/LottieAnimationView;", "loadMoreLoader", "xDFeab8G", "offerListHeaderLayout", "Landroid/widget/TextView;", "kTQyJgB", "Landroid/widget/TextView;", "singleHeading", "qfNLGfG", "singleHeadingToolbar", "iKLSkMU1", "headerTitle", "pl7gz", "amountHeading", "dUMDR3", "ruppeSymbol", "utI2b6", "rupeeToolbar", "qIFPdAS", "rIHX3", "reedem", "rVVCuD", "reedemRightArrow", "jG3Kcwxd", "reedemToolbar", "pLwVUFgf", "headerImage", "x7Pg0Y", "inflatedView", "Ljava/util/Stack;", "lMYBjm1Z", "Ljava/util/Stack;", "customViewObj", "fhDfH", "headerViewObj", "Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/DealOfferViewModel;", "xKNXp", "Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/DealOfferViewModel;", "dealOfferViewModel", "Landroid/os/Handler;", "w8CBmK", "Landroid/os/Handler;", "offerClickHandler", "yTL1Gt", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ZKBAd extends p562sd.HicDZW implements SwipeRefreshLayout.JQAVH {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Hp.XbU7b scratchableCardController;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public CategoryOfferListViewModel categoryOfferListViewModel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isClickInProcess;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String mAmount;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public TextView ruppeSymbol;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public LinearLayout layoutNoData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Integer cardWidth;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public ConstraintLayout mainToolbar;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean offerActivated;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public ShimmerFrameLayout offerShimmerLayout;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public TextView headerTitle;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public TextView reedemToolbar;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public ImageView backArrowOffer;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public LottieAnimationView loadMoreLoader;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public int singleHeadingTextSizeCollapsedState;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public TextView singleHeading;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public ScratchCardViewModel scratchCardViewModel;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public View layoutCashbackWonNoData;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int headerTitleTextSizeExpandState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int offerType;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public ImageView headerImage;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public TextView amountHeading;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public ConstraintLayout container;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public int singleHeadingTextSizeExpandState;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public TextView singleHeadingToolbar;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public TextView reedem;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public ConstraintLayout noNetwork;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public ImageView reedemRightArrow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public int collapsedToolbarHeight;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ImageView reedemRightArrowToolbar;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public SwipeRefreshLayout swipeRefresh;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Function1 mOpenScratchCard;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public TextView rupeeToolbar;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst mAdapter;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public View inflatedView;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public ConstraintLayout offerListHeaderLayout;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isLoading;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public DealOfferViewModel dealOfferViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public RecyclerView.AXWzg4r scrollListener;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public int expandToolbarHeight;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public p781zp.MY3jR viewModel;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cYUiV = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int visibleThreshold = 5;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String offerTag = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String headerUrl = "";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String className = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String pageTitle = "";

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy tollBarHeightDiff = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.ItX6BnZf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(ZKBAd.gVPJ4(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy headerTittleTextSizeDiff = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.GMtmhHQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(ZKBAd.eeNMl(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy translationX = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(ZKBAd.bdisc7a(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public Stack customViewObj = new Stack();

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public Stack headerViewObj = new Stack();

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public final Handler offerClickHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public final /* synthetic */ by9d0b1.AAnYcst vo5p9AUA;

        public AAnYcst(by9d0b1.AAnYcst aAnYcst) {
            this.vo5p9AUA = aAnYcst;
        }

        public void eszJ2B0a(ScratchCard scratchCard) {
            Window window;
            Intrinsics.checkNotNullParameter(scratchCard, "scratchCard");
            if (ZKBAd.this.offerType == Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i()) {
                Intent intent = new Intent(new Intent(ZKBAd.this.requireContext(), (Class<?>) V2ScratchCardCarouselActivity.class));
                intent.putExtra("flow_key", "view_all");
                this.vo5p9AUA.aXYSYCVY(intent);
                return;
            }
            FragmentActivity activity = ZKBAd.this.getActivity();
            View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
            Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ZKBAd zKBAd = ZKBAd.this;
            FragmentActivity activity2 = ZKBAd.this.getActivity();
            Intrinsics.checkNotNull(activity2);
            int i10 = ZKBAd.this.offerType;
            ScratchCardViewModel scratchCardViewModel = ZKBAd.this.scratchCardViewModel;
            Intrinsics.checkNotNull(scratchCardViewModel);
            zKBAd.ot8ywK(new Hp.XbU7b((ViewGroup) decorView, activity2, i10, scratchCardViewModel));
            Hp.XbU7b scratchableCardController = ZKBAd.this.getScratchableCardController();
            if (scratchableCardController != null) {
                scratchableCardController.rjljd6i(scratchCard);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((ScratchCard) obj);
            return Unit.INSTANCE;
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
    public static final class LNd998w extends RecyclerView.AXWzg4r {
        public final /* synthetic */ ZKBAd aXYSYCVY;
        public final /* synthetic */ LinearLayoutManager eszJ2B0a;

        public LNd998w(LinearLayoutManager linearLayoutManager, ZKBAd zKBAd) {
            this.eszJ2B0a = linearLayoutManager;
            this.aXYSYCVY = zKBAd;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            int itemCount = this.eszJ2B0a.getItemCount();
            int iFindLastVisibleItemPosition = this.eszJ2B0a.findLastVisibleItemPosition();
            boolean z10 = iFindLastVisibleItemPosition == itemCount + (-1);
            if ((i10 > 0 || i11 > 0 || z10) && !this.aXYSYCVY.isLoading && itemCount <= iFindLastVisibleItemPosition + this.aXYSYCVY.getVisibleThreshold()) {
                this.aXYSYCVY.isLoading = true;
                p781zp.MY3jR viewModel = this.aXYSYCVY.getViewModel();
                if (viewModel != null) {
                    viewModel.kuaYnerb();
                }
                ArrayList arrayList = new ArrayList();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(itemCount / 10);
                arrayList.add(sb2.toString());
                this.aXYSYCVY.fHcjTPEy("cashback_offers", "active_offer_viewall_scrolled", arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbackoffers.ui.ZKBAd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd eszJ2B0a(Intent intent, Context context) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundle = new Bundle();
            bundle.putInt("offer_type_card", intent.getIntExtra("offer_type_card", 0));
            bundle.putString("header_image_url", intent.getStringExtra("header_image_url"));
            bundle.putString("activityName", intent.getStringExtra("activityName"));
            bundle.putString(p497q7.SFMiYa.CASHBACK_OFFER_TAG, intent.getStringExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG));
            bundle.putString("titleName", intent.getStringExtra("titleName"));
            ZKBAd zKBAd = new ZKBAd();
            zKBAd.setArguments(bundle);
            zKBAd.inflatedView = LayoutInflater.from(context).inflate(Mp.GU39Hcg.fragment_cashback_offer_list, (ViewGroup) null);
            return zKBAd;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd {
        public N1vNRFSd() {
        }

        public static final Unit aXYSYCVY(ZKBAd zKBAd, Intent intent, boolean z10) {
            if (intent != null) {
                zKBAd.startActivityForResult(intent, z10 ? 106 : 105);
                FragmentActivity activity = zKBAd.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                activity.overridePendingTransition(Mp.MY3jR.cashback_activity_fade_in, Mp.MY3jR.cashback_activity_fade_out);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object obj) {
            if (obj != null) {
                final ZKBAd zKBAd = ZKBAd.this;
                if (obj instanceof ScratchCard) {
                    Function1 function1 = zKBAd.mOpenScratchCard;
                    if (function1 != null) {
                        function1.invoke(obj);
                        return;
                    }
                    return;
                }
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                FragmentActivity activity = zKBAd.getActivity();
                Intrinsics.checkNotNull(activity);
                companion.u4hrVG5i("net.one97.paytm.v2.features.cashbackoffers.ui.OfferListActivity", activity, obj, new Function2() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.EY5bX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ZKBAd.N1vNRFSd.aXYSYCVY(zKBAd, (Intent) obj2, ((Boolean) obj3).booleanValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.AXWzg4r {
        public final /* synthetic */ ZKBAd aXYSYCVY;
        public final /* synthetic */ GridLayoutManager eszJ2B0a;

        public RFQ3AA8(GridLayoutManager gridLayoutManager, ZKBAd zKBAd) {
            this.eszJ2B0a = gridLayoutManager;
            this.aXYSYCVY = zKBAd;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i10 > 0 || i11 > 0) {
                int itemCount = this.eszJ2B0a.getItemCount();
                int iFindLastVisibleItemPosition = this.eszJ2B0a.findLastVisibleItemPosition();
                if (this.aXYSYCVY.isLoading || itemCount > iFindLastVisibleItemPosition + this.aXYSYCVY.getVisibleThreshold()) {
                    return;
                }
                this.aXYSYCVY.isLoading = true;
                p781zp.MY3jR viewModel = this.aXYSYCVY.getViewModel();
                if (viewModel != null) {
                    viewModel.kuaYnerb();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ LayoutInflater $mInflater;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(LayoutInflater layoutInflater, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$mInflater = layoutInflater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ZKBAd.this.new W7Cnq5(this.$mInflater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (int i10 = 0; i10 < 2; i10++) {
                Stack stack = ZKBAd.this.headerViewObj;
                LayoutInflater layoutInflater = this.$mInflater;
                int i11 = Mp.GU39Hcg.date_headling_layout;
                RecyclerView recyclerView = ZKBAd.this.recyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                stack.push(layoutInflater.inflate(i11, (ViewGroup) recyclerView, false));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ LayoutInflater $mInflater;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(LayoutInflater layoutInflater, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$mInflater = layoutInflater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ZKBAd.this.new XbU7b(this.$mInflater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (int i10 = 0; i10 < 8; i10++) {
                Stack stack = ZKBAd.this.customViewObj;
                LayoutInflater layoutInflater = this.$mInflater;
                int i11 = Mp.GU39Hcg.cashback_points_list_item;
                RecyclerView recyclerView = ZKBAd.this.recyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                stack.push(layoutInflater.inflate(i11, (ViewGroup) recyclerView, false));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void ag50RLn1(ZKBAd zKBAd, String str, String str2, Pair pair) {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context contextRequireContext = zKBAd.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C6.AAnYcst pref = companion.getPref(contextRequireContext);
        pref.eTQUrp(str, ((Number) pair.getFirst()).intValue(), false);
        pref.eImdmIyv(str2, ((Boolean) pair.getSecond()).booleanValue(), false);
        net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = new net.one97.paytm.vipcashback.helper.H8UuVVi();
        FragmentActivity fragmentActivityRequireActivity = zKBAd.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst aAnYcst = new net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst(h8UuVVi.yiLiUsMh(fragmentActivityRequireActivity));
        C6.AAnYcst.jAM6dcNA(pref, str, -1, false, 4, null);
        aAnYcst.toString();
        net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.eLbhX59K();
    }

    public static final Unit b2Rm3GCi(ZKBAd zKBAd, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Integer num = zKBAd.cardWidth;
        Intrinsics.checkNotNull(num);
        layoutParams.width = num.intValue();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Integer num2 = zKBAd.cardWidth;
        Intrinsics.checkNotNull(num2);
        layoutParams2.height = (int) (((double) num2.intValue()) * 1.16d);
        return Unit.INSTANCE;
    }

    public static final int bdisc7a(ZKBAd zKBAd) {
        return zKBAd.getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_40dp);
    }

    public static final void bglEEIR(ZKBAd zKBAd, Boolean bool) {
        if (zKBAd.isResumed()) {
            LottieAnimationView lottieAnimationView = null;
            if (bool.booleanValue()) {
                LottieAnimationView lottieAnimationView2 = zKBAd.loadMoreLoader;
                if (lottieAnimationView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadMoreLoader");
                } else {
                    lottieAnimationView = lottieAnimationView2;
                }
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
                return;
            }
            LottieAnimationView lottieAnimationView3 = zKBAd.loadMoreLoader;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadMoreLoader");
            } else {
                lottieAnimationView = lottieAnimationView3;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        }
    }

    public static final void bnJzqfq(ZKBAd zKBAd, CampaignData campaignData) {
        CampaignData.Data data;
        String bg_color;
        String title_text_color;
        if (campaignData == null || (data = campaignData.getData()) == null) {
            return;
        }
        String title = data.getTitle();
        RecyclerView recyclerView = null;
        if (title != null && title.length() != 0) {
            TextView textView = zKBAd.headerTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView = null;
            }
            textView.setText(title);
        }
        CampaignData.TagViewLayoutModel tagViewLayoutModel = data.getTagViewLayoutModel();
        if (tagViewLayoutModel != null && (title_text_color = tagViewLayoutModel.getTitle_text_color()) != null && title_text_color.length() != 0 && !zKBAd.qCGxj()) {
            TextView textView2 = zKBAd.headerTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView2 = null;
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(title_text_color));
            }
        }
        CampaignData.TagViewLayoutModel tagViewLayoutModel2 = data.getTagViewLayoutModel();
        if (tagViewLayoutModel2 == null || (bg_color = tagViewLayoutModel2.getBg_color()) == null || bg_color.length() == 0 || zKBAd.qCGxj()) {
            return;
        }
        ConstraintLayout constraintLayout = zKBAd.container;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundColor(Color.parseColor(bg_color));
        RecyclerView recyclerView2 = zKBAd.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.setBackgroundColor(Color.parseColor(bg_color));
    }

    public static final Unit eLTtT(ZKBAd zKBAd, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        RecyclerView recyclerView = zKBAd.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        layoutParams.width = recyclerView.getWidth();
        return Unit.INSTANCE;
    }

    public static final int eeNMl(ZKBAd zKBAd) {
        return zKBAd.headerTitleTextSizeExpandState - zKBAd.singleHeadingTextSizeCollapsedState;
    }

    private final net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR egPsQi(int offerType) {
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (offerType == mY3jR.dUI84()) {
            return new net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZKBAd.eLTtT(this.njNibPNp, (View) obj);
                }
            });
        }
        this.cardWidth = Integer.valueOf((getResources().getDisplayMetrics().widthPixels - getResources().getDimensionPixelSize(Kc.LNd998w.dimen_88dp)) / 2);
        if (mY3jR.aXYSYCVY() != offerType && mY3jR.ivfTYNl() != offerType) {
            return new net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.U080F
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZKBAd.b2Rm3GCi(this.njNibPNp, (View) obj);
                }
            });
        }
        this.cardWidth = Integer.valueOf((getResources().getDisplayMetrics().widthPixels - getResources().getDimensionPixelSize(Kc.LNd998w.dimen_72dp)) / 2);
        return new net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZKBAd.xUx1Ru(this.njNibPNp, (View) obj);
            }
        });
    }

    public static final int gVPJ4(ZKBAd zKBAd) {
        return zKBAd.expandToolbarHeight - zKBAd.collapsedToolbarHeight;
    }

    private final void gqSXcI() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new XbU7b(layoutInflaterFrom, null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new W7Cnq5(layoutInflaterFrom, null), 3, null);
    }

    public static final void hTBFqFPh(String str, ZKBAd zKBAd, View view) {
        if (str != null) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(zKBAd.getContext(), str);
        }
    }

    public static final Unit hYBrF(final ZKBAd zKBAd, int i10, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (zKBAd.isClickInProcess) {
            return Unit.INSTANCE;
        }
        zKBAd.isClickInProcess = true;
        zKBAd.offerClickHandler.postDelayed(new Runnable() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.vpxfL5(this.njNibPNp);
            }
        }, 200L);
        p781zp.MY3jR mY3jR = zKBAd.viewModel;
        androidx.lifecycle.ZKBAd zKBAdZDWsfFRp = mY3jR != null ? mY3jR.zDWsfFRp(i10) : null;
        if (zKBAdZDWsfFRp != null) {
            zKBAdZDWsfFRp.observe(zKBAd.getViewLifecycleOwner(), zKBAd.new N1vNRFSd());
        }
        return Unit.INSTANCE;
    }

    public static final void hmKWj3(Ref.IntRef intRef, GridLayoutManager gridLayoutManager, ZKBAd zKBAd, AppBarLayout appBarLayout, int i10) {
        if (i10 == 0) {
            intRef.element = 0;
        }
        if (i10 < intRef.element || (i10 == 0 && gridLayoutManager.getItemCount() < 8)) {
            int itemCount = gridLayoutManager.getItemCount();
            int iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            if (!zKBAd.isLoading && itemCount <= iFindLastVisibleItemPosition + zKBAd.visibleThreshold && !zKBAd.isResumed()) {
                zKBAd.isLoading = true;
                p781zp.MY3jR mY3jR = zKBAd.viewModel;
                if (mY3jR != null) {
                    mY3jR.kuaYnerb();
                }
            }
            intRef.element = i10;
        }
    }

    private final int k3ZBqHt3(View view, int attr, int fallbackColorRes) {
        try {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(view.getContext(), Kc.Lx1jI.Theme_Paytm_Dark_Translucent_v3);
            TypedValue typedValue = new TypedValue();
            if (!contextThemeWrapper.getTheme().resolveAttribute(attr, typedValue, true)) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), fallbackColorRes);
            }
            int i10 = typedValue.resourceId;
            return i10 != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(contextThemeWrapper, i10) : typedValue.data;
        } catch (Exception unused) {
            return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), fallbackColorRes);
        }
    }

    public static final void l9JoL(String str, ZKBAd zKBAd, View view) {
        if (str != null) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(zKBAd.getContext(), str);
        }
    }

    public static final void lJbmTkk(final ZKBAd zKBAd, View view, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        zKBAd.isLoading = false;
        if (zKBAd.isResumed()) {
            View view2 = null;
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                SwipeRefreshLayout swipeRefreshLayout = zKBAd.swipeRefresh;
                if (swipeRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout = null;
                }
                swipeRefreshLayout.setRefreshing(false);
                SwipeRefreshLayout swipeRefreshLayout2 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout2 = null;
                }
                swipeRefreshLayout2.setEnabled(true);
                SwipeRefreshLayout swipeRefreshLayout3 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout3 = null;
                }
                swipeRefreshLayout3.setRefreshing(false);
                ConstraintLayout constraintLayout = zKBAd.noNetwork;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(8);
                zKBAd.r3XKhbvb();
                SwipeRefreshLayout swipeRefreshLayout4 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout4 = null;
                }
                swipeRefreshLayout4.setVisibility(0);
                RecyclerView recyclerView = zKBAd.recyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    view2 = recyclerView;
                }
                view2.setVisibility(0);
                zKBAd.hjl7J();
                zKBAd.nixfT0().zPJpxWz(zKBAd.customViewObj, zKBAd.headerViewObj);
                zKBAd.nixfT0().uTIfLNK0(zKBAd.offerType);
                net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcstNixfT0 = zKBAd.nixfT0();
                Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.v2.features.cashbacklanding.model.CashbackOffer>");
                aAnYcstNixfT0.rjljd6i((ArrayList) objEszJ2B0a);
                zKBAd.fXhhr6w();
                if (zKBAd.offerType == Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
                    zKBAd.wfoNLtWI();
                    return;
                }
                return;
            }
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                SwipeRefreshLayout swipeRefreshLayout5 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout5 = null;
                }
                swipeRefreshLayout5.setRefreshing(false);
                zKBAd.r3XKhbvb();
                SwipeRefreshLayout swipeRefreshLayout6 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout6 = null;
                }
                swipeRefreshLayout6.setVisibility(0);
                RecyclerView recyclerView2 = zKBAd.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                if (recyclerView2.getVisibility() == 0) {
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    Context contextRequireContext = zKBAd.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    companion.h50zL1N(contextRequireContext, new Function0() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZKBAd.nXpFZpm(this.njNibPNp);
                        }
                    });
                } else {
                    zKBAd.hjl7J();
                    SwipeRefreshLayout swipeRefreshLayout7 = zKBAd.swipeRefresh;
                    if (swipeRefreshLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                        swipeRefreshLayout7 = null;
                    }
                    swipeRefreshLayout7.setEnabled(true);
                    zKBAd.xpUQKT(0);
                }
                ShimmerFrameLayout shimmerFrameLayout = zKBAd.offerShimmerLayout;
                if (shimmerFrameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                    shimmerFrameLayout = null;
                }
                shimmerFrameLayout.mTWLV();
                ShimmerFrameLayout shimmerFrameLayout2 = zKBAd.offerShimmerLayout;
                if (shimmerFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                } else {
                    view2 = shimmerFrameLayout2;
                }
                view2.setVisibility(8);
                return;
            }
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                SwipeRefreshLayout swipeRefreshLayout8 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout8 = null;
                }
                swipeRefreshLayout8.setRefreshing(false);
                SwipeRefreshLayout swipeRefreshLayout9 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout9 = null;
                }
                swipeRefreshLayout9.setEnabled(true);
                SwipeRefreshLayout swipeRefreshLayout10 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout10 = null;
                }
                swipeRefreshLayout10.setVisibility(0);
                zKBAd.hjl7J();
                ShimmerFrameLayout shimmerFrameLayout3 = (ShimmerFrameLayout) view.findViewById(Mp.W7Cnq5.storefrontShimmerLayout);
                if (shimmerFrameLayout3 != null) {
                    shimmerFrameLayout3.mTWLV();
                }
                if (zKBAd.getActivity() != null) {
                    CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                    NetworkCustomError networkCustomErrorEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    FragmentActivity activity = zKBAd.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    CommonMethods.Companion.e13FQ6(companion2, networkCustomErrorEszJ2B0a, (AppCompatActivity) activity, null, null, 12, null);
                }
                ConstraintLayout constraintLayout2 = zKBAd.noNetwork;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                    constraintLayout2 = null;
                }
                constraintLayout2.setVisibility(8);
                zKBAd.r3XKhbvb();
                ShimmerFrameLayout shimmerFrameLayout4 = zKBAd.offerShimmerLayout;
                if (shimmerFrameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                    shimmerFrameLayout4 = null;
                }
                shimmerFrameLayout4.mTWLV();
                ShimmerFrameLayout shimmerFrameLayout5 = zKBAd.offerShimmerLayout;
                if (shimmerFrameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                } else {
                    view2 = shimmerFrameLayout5;
                }
                view2.setVisibility(8);
                return;
            }
            if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w)) {
                boolean z10 = xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst;
                return;
            }
            SwipeRefreshLayout swipeRefreshLayout11 = zKBAd.swipeRefresh;
            if (swipeRefreshLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout11 = null;
            }
            swipeRefreshLayout11.setRefreshing(false);
            SwipeRefreshLayout swipeRefreshLayout12 = zKBAd.swipeRefresh;
            if (swipeRefreshLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout12 = null;
            }
            swipeRefreshLayout12.setEnabled(true);
            zKBAd.hjl7J();
            ShimmerFrameLayout shimmerFrameLayout6 = (ShimmerFrameLayout) view.findViewById(Mp.W7Cnq5.storefrontShimmerLayout);
            if (shimmerFrameLayout6 != null) {
                shimmerFrameLayout6.mTWLV();
            }
            RecyclerView recyclerView3 = zKBAd.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
            if (zKBAd.offerType == Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
                SwipeRefreshLayout swipeRefreshLayout13 = zKBAd.swipeRefresh;
                if (swipeRefreshLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout13 = null;
                }
                swipeRefreshLayout13.setVisibility(8);
            }
            ConstraintLayout constraintLayout3 = zKBAd.noNetwork;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                constraintLayout3 = null;
            }
            constraintLayout3.setVisibility(8);
            zKBAd.m4NIP(view);
            ShimmerFrameLayout shimmerFrameLayout7 = zKBAd.offerShimmerLayout;
            if (shimmerFrameLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                shimmerFrameLayout7 = null;
            }
            shimmerFrameLayout7.mTWLV();
            ShimmerFrameLayout shimmerFrameLayout8 = zKBAd.offerShimmerLayout;
            if (shimmerFrameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            } else {
                view2 = shimmerFrameLayout8;
            }
            view2.setVisibility(8);
        }
    }

    public static final Unit nXpFZpm(ZKBAd zKBAd) {
        FragmentActivity activity = zKBAd.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void o5jRF(String str, ZKBAd zKBAd, View view) {
        if (str != null) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(zKBAd.getContext(), str);
        }
    }

    private final boolean qCGxj() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void qi41xwp(ZKBAd zKBAd, String str) {
        String strK1RnCK1W;
        if (str == null || str.length() <= 0) {
            return;
        }
        zKBAd.mAmount = str.toString();
        TextView textView = zKBAd.amountHeading;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
            textView = null;
        }
        Integer numValueOf = Integer.valueOf(zKBAd.offerType);
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (numValueOf.equals(Integer.valueOf(mY3jR.osx7Pl0E()))) {
            TextView textView3 = zKBAd.ruppeSymbol;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ruppeSymbol");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = zKBAd.rupeeToolbar;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rupeeToolbar");
                textView4 = null;
            }
            textView4.setVisibility(0);
            strK1RnCK1W = CommonMethods.eszJ2B0a.k1RnCK1W(str.toString());
        } else {
            strK1RnCK1W = CommonMethods.eszJ2B0a.k1RnCK1W(str.toString());
        }
        textView.setText(strK1RnCK1W);
        TextView textView5 = zKBAd.amountHeading;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
            textView5 = null;
        }
        textView5.setVisibility(0);
        TextView textView6 = zKBAd.singleHeading;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
            textView6 = null;
        }
        textView6.setVisibility(0);
        if (zKBAd.offerType == mY3jR.osx7Pl0E()) {
            TextView textView7 = zKBAd.singleHeadingToolbar;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView7 = null;
            }
            TextView textView8 = zKBAd.amountHeading;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                textView8 = null;
            }
            CharSequence text = textView8.getText();
            textView7.setText(((Object) text) + " " + zKBAd.getResources().getString(Mp.HicDZW.cashback_won));
        }
        if (zKBAd.offerType == mY3jR.oZ7qYn()) {
            TextView textView9 = zKBAd.singleHeadingToolbar;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView9 = null;
            }
            TextView textView10 = zKBAd.amountHeading;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
            } else {
                textView2 = textView10;
            }
            CharSequence text2 = textView2.getText();
            textView9.setText(((Object) text2) + " " + zKBAd.getResources().getString(Mp.HicDZW.points_won));
        }
    }

    public static final void s6YWl(ZKBAd zKBAd, View view) {
        if (zKBAd.className.length() <= 0 || !zKBAd.offerActivated) {
            FragmentActivity activity = zKBAd.getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        FragmentActivity activity2 = zKBAd.getActivity();
        if (activity2 != null) {
            CommonMethods.eszJ2B0a.e0iijGfH(zKBAd.className, activity2);
        }
    }

    private final void ujRx4Hw0(View shimmerRoot) {
        if (shimmerRoot == null || !qCGxj()) {
            return;
        }
        try {
            int iK3ZBqHt3 = k3ZBqHt3(shimmerRoot, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
            int iK3ZBqHt4 = k3ZBqHt3(shimmerRoot, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d);
            shimmerRoot.setBackgroundColor(iK3ZBqHt3);
            yhHcx(shimmerRoot, iK3ZBqHt4);
        } catch (Exception unused) {
        }
    }

    public static final void vpxfL5(ZKBAd zKBAd) {
        zKBAd.isClickInProcess = false;
    }

    public static final Unit xUx1Ru(ZKBAd zKBAd, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Integer num = zKBAd.cardWidth;
        Intrinsics.checkNotNull(num);
        layoutParams.width = num.intValue();
        view.getLayoutParams().height = zKBAd.getResources().getDimensionPixelSize(Mp.N1vNRFSd.dimen_178dp);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, net.one97.paytm.v2.features.cashbackoffers.ui.VI3TfJlk] */
    public static final void yCg4C59z(final ZKBAd zKBAd, Ref.ObjectRef objectRef, final Ref.IntRef intRef, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        zKBAd.oc8Tbfa(bool.booleanValue());
        RecyclerView recyclerView = null;
        if (!bool.booleanValue()) {
            AppBarLayout.N1vNRFSd n1vNRFSd = (AppBarLayout.N1vNRFSd) objectRef.element;
            if (n1vNRFSd != null) {
                AppBarLayout appBarLayout = zKBAd.appBarLayout;
                if (appBarLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                    appBarLayout = null;
                }
                if (appBarLayout != null) {
                    appBarLayout.bsO5Vo(n1vNRFSd);
                }
                objectRef.element = null;
            }
            RecyclerView.AXWzg4r aXWzg4r = zKBAd.scrollListener;
            if (aXWzg4r != null) {
                RecyclerView recyclerView2 = zKBAd.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                recyclerView2.removeOnScrollListener(aXWzg4r);
                zKBAd.scrollListener = null;
                return;
            }
            return;
        }
        if (zKBAd.scrollListener == null) {
            RecyclerView recyclerView3 = zKBAd.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            if (recyclerView3.getLayoutManager() instanceof GridLayoutManager) {
                RecyclerView recyclerView4 = zKBAd.recyclerView;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView4 = null;
                }
                RecyclerView.VI3TfJlk layoutManager = recyclerView4.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                if (objectRef.element == 0) {
                    ?? r10 = new AppBarLayout.N1vNRFSd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.VI3TfJlk
                        @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
                        public final void onOffsetChanged(AppBarLayout appBarLayout2, int i10) {
                            ZKBAd.hmKWj3(intRef, gridLayoutManager, zKBAd, appBarLayout2, i10);
                        }
                    };
                    objectRef.element = r10;
                    AppBarLayout.N1vNRFSd n1vNRFSd2 = (AppBarLayout.N1vNRFSd) r10;
                    AppBarLayout appBarLayout2 = zKBAd.appBarLayout;
                    if (appBarLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                        appBarLayout2 = null;
                    }
                    appBarLayout2.zDWsfFRp(n1vNRFSd2);
                }
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(gridLayoutManager, zKBAd);
                zKBAd.scrollListener = rfq3aa8;
                RecyclerView recyclerView5 = zKBAd.recyclerView;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView5;
                }
                recyclerView.addOnScrollListener(rfq3aa8);
                return;
            }
        }
        if (zKBAd.scrollListener == null) {
            RecyclerView recyclerView6 = zKBAd.recyclerView;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView6 = null;
            }
            if (recyclerView6.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView recyclerView7 = zKBAd.recyclerView;
                if (recyclerView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView7 = null;
                }
                RecyclerView.VI3TfJlk layoutManager2 = recyclerView7.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LNd998w lNd998w = new LNd998w((LinearLayoutManager) layoutManager2, zKBAd);
                zKBAd.scrollListener = lNd998w;
                RecyclerView recyclerView8 = zKBAd.recyclerView;
                if (recyclerView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView8;
                }
                recyclerView.addOnScrollListener(lNd998w);
            }
        }
    }

    public static final void ydWkWRd(Ref.BooleanRef booleanRef, ZKBAd zKBAd, AppBarLayout appBarLayout, int i10) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        float fAbs = Math.abs(i10) / zKBAd.gPR8wSDL();
        float fAbs2 = 1 - ((Math.abs(i10) * 3) / zKBAd.gPR8wSDL());
        int i11 = zKBAd.offerType;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        ImageView imageView = null;
        if (i11 != mY3jR.aXYSYCVY() && i11 != mY3jR.ivfTYNl() && i11 != mY3jR.dUI84() && i11 != mY3jR.rjljd6i()) {
            TextView textView = zKBAd.headerTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView = null;
            }
            textView.setTextSize((zKBAd.headerTitleTextSizeExpandState - ((zKBAd.bbm3Ae8Q() / zKBAd.gPR8wSDL()) * Math.abs(i10))) / zKBAd.getResources().getDisplayMetrics().scaledDensity);
            TextView textView2 = zKBAd.headerTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView2 = null;
            }
            textView2.setTranslationX(zKBAd.kNsovV() * (Math.abs(i10) / zKBAd.gPR8wSDL()));
            if (Math.abs(i10) == appBarLayout.getTotalScrollRange()) {
                TextView textView3 = zKBAd.headerTitle;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView3 = null;
                }
                textView3.setTranslationX((zKBAd.kNsovV() * (Math.abs(i10) / zKBAd.gPR8wSDL())) - zKBAd.getResources().getDimension(Mp.N1vNRFSd.dimen_10dp));
                TextView textView4 = zKBAd.headerTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView4 = null;
                }
                ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
                if (layoutParams != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = zKBAd.getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_22dp);
                }
            }
            if (i10 == 0) {
                TextView textView5 = zKBAd.headerTitle;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView5 = null;
                }
                if (textView5.getLayoutParams() != null) {
                    TextView textView6 = zKBAd.headerTitle;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                        textView6 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = textView6.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = zKBAd.getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_14dp);
                }
            }
        }
        TextView textView7 = zKBAd.ruppeSymbol;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ruppeSymbol");
            textView7 = null;
        }
        textView7.setAlpha(fAbs2);
        TextView textView8 = zKBAd.amountHeading;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
            textView8 = null;
        }
        textView8.setAlpha(fAbs2);
        TextView textView9 = zKBAd.singleHeading;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
            textView9 = null;
        }
        textView9.setAlpha(fAbs2);
        TextView textView10 = zKBAd.reedem;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedem");
            textView10 = null;
        }
        textView10.setAlpha(fAbs2);
        ImageView imageView2 = zKBAd.reedemRightArrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrow");
            imageView2 = null;
        }
        imageView2.setAlpha(fAbs2);
        TextView textView11 = zKBAd.singleHeadingToolbar;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
            textView11 = null;
        }
        textView11.setAlpha(fAbs);
        TextView textView12 = zKBAd.rupeeToolbar;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rupeeToolbar");
            textView12 = null;
        }
        textView12.setAlpha(fAbs);
        TextView textView13 = zKBAd.reedemToolbar;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedemToolbar");
            textView13 = null;
        }
        textView13.setAlpha(fAbs);
        ImageView imageView3 = zKBAd.reedemRightArrowToolbar;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrowToolbar");
        } else {
            imageView = imageView3;
        }
        imageView.setAlpha(fAbs);
        booleanRef.element = false;
    }

    private final void yhHcx(View view, int color) {
        if (!(view instanceof ShimmerFrameLayout) && view.getBackground() != null) {
            float dimension = getResources().getDimension(Mp.N1vNRFSd.dimen_10dp);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(color);
            view.setBackground(gradientDrawable);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                yhHcx(childAt, color);
            }
        }
    }

    public static final void yx4qN1St(ZKBAd zKBAd, ActivityResult result) {
        Object obj;
        Bundle extras;
        Intrinsics.checkNotNullParameter(result, "result");
        Intent data = result.getData();
        if (data == null || (extras = data.getExtras()) == null || (obj = extras.get("totalScratchedCard")) == null) {
            obj = 0;
        }
        if (Intrinsics.areEqual(obj, (Object) 0)) {
            return;
        }
        zKBAd.gOqrBax();
    }

    public static final void zLvhw(String str, ZKBAd zKBAd, View view) {
        if (str != null) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(zKBAd.getContext(), str);
        }
    }

    public final void aI4k8() {
        int iELbhX59K;
        View view = this.layoutCashbackWonNoData;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.cashbackWonEmptyIconContainer);
        if (qCGxj()) {
            View view3 = this.layoutCashbackWonNoData;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
            } else {
                view2 = view3;
            }
            iELbhX59K = k3ZBqHt3(view2, Mp.RFQ3AA8.surface2, Mp.LNd998w.cashback_FAFAFA);
        } else {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.cashback_FAFAFA);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(iELbhX59K);
        viewFindViewById.setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: aIDER, reason: from getter */
    public final p781zp.MY3jR getViewModel() {
        return this.viewModel;
    }

    public final int bbm3Ae8Q() {
        return ((Number) this.headerTittleTextSizeDiff.getValue()).intValue();
    }

    public final void fHcjTPEy(String eventCategory, String eventAction, ArrayList eventLabels) {
        Context context;
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabels, "eventLabels");
        if (this.offerType != Zp.RFQ3AA8.AAnYcst.eszJ2B0a.dUI84() || (context = getContext()) == null) {
            return;
        }
        mCGnzV2j(context, eventCategory, eventAction, eventLabels, "/cashback-offers", "cashback");
    }

    public final void fXhhr6w() {
        if (this.offerType != Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
            return;
        }
        p781zp.MY3jR mY3jR = this.viewModel;
        DealOfferViewModel dealOfferViewModel = mY3jR instanceof DealOfferViewModel ? (DealOfferViewModel) mY3jR : null;
        if (dealOfferViewModel == null) {
            return;
        }
        oc8Tbfa(dealOfferViewModel.lAA5v0F());
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.JQAVH
    public void gOqrBax() {
        RecyclerView.AXWzg4r aXWzg4r = this.scrollListener;
        if (aXWzg4r != null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.removeOnScrollListener(aXWzg4r);
            this.scrollListener = null;
        }
        pI1P8L2();
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (!Integer.valueOf(mY3jR.rjljd6i()).equals(Integer.valueOf(this.offerType))) {
            p781zp.MY3jR mY3jR2 = this.viewModel;
            if (mY3jR2 != null) {
                mY3jR2.ajI4U(this.offerTag);
                return;
            }
            return;
        }
        p781zp.MY3jR mY3jR3 = this.viewModel;
        if (mY3jR3 != null) {
            int iRjljd6i = mY3jR.rjljd6i();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iRjljd6i);
            mY3jR3.ajI4U(sb2.toString());
        }
    }

    public final int gPR8wSDL() {
        return ((Number) this.tollBarHeightDiff.getValue()).intValue();
    }

    public final void hKDYFgjB() {
        SwipeRefreshLayout swipeRefreshLayout;
        AfGFIA campaignData;
        TextView textView;
        TextView textView2;
        ShimmerFrameLayout shimmerFrameLayout = this.offerShimmerLayout;
        SwipeRefreshLayout swipeRefreshLayout2 = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            shimmerFrameLayout = null;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) shimmerFrameLayout.findViewById(Mp.W7Cnq5.gridLayout);
        ShimmerFrameLayout shimmerFrameLayout2 = this.offerShimmerLayout;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            shimmerFrameLayout2 = null;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) shimmerFrameLayout2.findViewById(Mp.W7Cnq5.listLayout);
        int i10 = this.offerType;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (i10 == mY3jR.osx7Pl0E() || this.offerType == mY3jR.oZ7qYn()) {
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                Unit unit = Unit.INSTANCE;
            }
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
                Unit unit3 = Unit.INSTANCE;
            }
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
                Unit unit4 = Unit.INSTANCE;
            }
        }
        ShimmerFrameLayout shimmerFrameLayout3 = this.offerShimmerLayout;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            shimmerFrameLayout3 = null;
        }
        shimmerFrameLayout3.yxejkub();
        Unit unit5 = Unit.INSTANCE;
        ShimmerFrameLayout shimmerFrameLayout4 = this.offerShimmerLayout;
        if (shimmerFrameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            shimmerFrameLayout4 = null;
        }
        shimmerFrameLayout4.setVisibility(0);
        ShimmerFrameLayout shimmerFrameLayout5 = this.offerShimmerLayout;
        if (shimmerFrameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            shimmerFrameLayout5 = null;
        }
        ujRx4Hw0(shimmerFrameLayout5);
        if (Integer.valueOf(mY3jR.rjljd6i()).equals(Integer.valueOf(this.offerType))) {
            p781zp.MY3jR mY3jR2 = this.viewModel;
            if (mY3jR2 != null) {
                int iRjljd6i = mY3jR.rjljd6i();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iRjljd6i);
                mY3jR2.g6RGH0(sb2.toString());
            }
        } else {
            p781zp.MY3jR mY3jR3 = this.viewModel;
            if (mY3jR3 != null) {
                mY3jR3.g6RGH0(this.offerTag);
            }
        }
        int i11 = this.offerType;
        if (i11 == mY3jR.eLbhX59K() || i11 == mY3jR.zDWsfFRp() || i11 == mY3jR.eszJ2B0a()) {
            TextView textView3 = this.singleHeading;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.headerTitle;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView4 = null;
            }
            textView4.setVisibility(8);
            ImageView imageView = this.backArrowOffer;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                imageView = null;
            }
            imageView.setVisibility(8);
            ImageView imageView2 = this.headerImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            TextView textView5 = this.amountHeading;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                textView5 = null;
            }
            textView5.setVisibility(8);
            TextView textView6 = this.singleHeadingToolbar;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView6 = null;
            }
            textView6.setVisibility(8);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(Mp.N1vNRFSd.dimen_28dp);
            SwipeRefreshLayout swipeRefreshLayout3 = this.swipeRefresh;
            if (swipeRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout3 = null;
            }
            ViewGroup.LayoutParams layoutParams = swipeRefreshLayout3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            SwipeRefreshLayout swipeRefreshLayout4 = this.swipeRefresh;
            if (swipeRefreshLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout = null;
            } else {
                swipeRefreshLayout = swipeRefreshLayout4;
            }
            swipeRefreshLayout.setLayoutParams(marginLayoutParams);
        } else if (i11 == mY3jR.osx7Pl0E()) {
            TextView textView7 = this.singleHeading;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView7 = null;
            }
            textView7.setText(requireContext().getString(Mp.HicDZW.cashback_won));
            TextView textView8 = this.singleHeading;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView8 = null;
            }
            textView8.setTextColor(Color.parseColor("#FFFFFF"));
            TextView textView9 = this.amountHeading;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                textView9 = null;
            }
            textView9.setTextColor(Color.parseColor("#FFFFFF"));
            TextView textView10 = this.singleHeadingToolbar;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView10 = null;
            }
            textView10.setTextColor(Color.parseColor("#FFFFFF"));
            Context contextRequireContext = requireContext();
            int i12 = Mp.LNd998w.color_004299;
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext, i12);
            ImageView imageView3 = this.headerImage;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                imageView3 = null;
            }
            imageView3.setBackgroundColor(iELbhX59K);
            FragmentActivity activity = getActivity();
            AJRCashBackBaseActivity aJRCashBackBaseActivity = activity instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity : null;
            if (aJRCashBackBaseActivity != null) {
                aJRCashBackBaseActivity.kbvYIwF(i12);
            }
            SwipeRefreshLayout swipeRefreshLayout5 = this.swipeRefresh;
            if (swipeRefreshLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout5 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = swipeRefreshLayout5.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.setMargins(0, 0, 0, 0);
            SwipeRefreshLayout swipeRefreshLayout6 = this.swipeRefresh;
            if (swipeRefreshLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            } else {
                swipeRefreshLayout2 = swipeRefreshLayout6;
            }
            swipeRefreshLayout2.setLayoutParams(marginLayoutParams2);
            wfoNLtWI();
        } else if (i11 == mY3jR.oZ7qYn()) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR4 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR4.eszJ2B0a(contextRequireContext2), Integer.valueOf(Mp.XbU7b.arrow_with_tail_left), null, 2, null);
            ImageView imageView4 = this.backArrowOffer;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                imageView4 = null;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, imageView4, null, 2, null);
            ImageView imageView5 = this.backArrowOffer;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                imageView5 = null;
            }
            if (imageView5.getContext() != null) {
                ImageView imageView6 = this.backArrowOffer;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                    imageView6 = null;
                }
                if (imageView6 != null) {
                    ImageView imageView7 = this.backArrowOffer;
                    if (imageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                        imageView7 = null;
                    }
                    imageView6.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView7.getContext(), Mp.LNd998w.color_D5A55D));
                }
            }
            TextView textView11 = this.amountHeading;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                textView11 = null;
            }
            textView11.setTextColor(Color.parseColor("#D5A55D"));
            TextView textView12 = this.singleHeading;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView12 = null;
            }
            textView12.setText(requireContext().getString(Mp.HicDZW.jr_pc_paytm_coins));
            TextView textView13 = this.rupeeToolbar;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rupeeToolbar");
                textView13 = null;
            }
            textView13.setVisibility(8);
            TextView textView14 = this.singleHeading;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView14 = null;
            }
            textView14.setTextColor(Color.parseColor("#D5A55D"));
            TextView textView15 = this.reedem;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedem");
                textView15 = null;
            }
            textView15.setVisibility(0);
            ImageView imageView8 = this.reedemRightArrow;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrow");
                imageView8 = null;
            }
            imageView8.setVisibility(0);
            final String strYxejkub = Tp.N1vNRFSd.eszJ2B0a.yxejkub();
            TextView textView16 = this.reedem;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedem");
                textView16 = null;
            }
            textView16.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZKBAd.o5jRF(strYxejkub, this, view);
                }
            });
            ImageView imageView9 = this.reedemRightArrow;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrow");
                imageView9 = null;
            }
            imageView9.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZKBAd.l9JoL(strYxejkub, this, view);
                }
            });
            TextView textView17 = this.singleHeadingToolbar;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView17 = null;
            }
            textView17.setTextColor(Color.parseColor("#D5A55D"));
            TextView textView18 = this.reedemToolbar;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedemToolbar");
                textView18 = null;
            }
            textView18.setVisibility(0);
            ImageView imageView10 = this.reedemRightArrowToolbar;
            if (imageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrowToolbar");
                imageView10 = null;
            }
            imageView10.setVisibility(0);
            TextView textView19 = this.reedemToolbar;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedemToolbar");
                textView19 = null;
            }
            textView19.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZKBAd.hTBFqFPh(strYxejkub, this, view);
                }
            });
            ImageView imageView11 = this.reedemRightArrowToolbar;
            if (imageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrowToolbar");
                imageView11 = null;
            }
            imageView11.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.JmXmcSi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZKBAd.zLvhw(strYxejkub, this, view);
                }
            });
            ImageView imageView12 = this.headerImage;
            if (imageView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                imageView12 = null;
            }
            imageView12.setBackgroundColor(getResources().getColor(Mp.LNd998w.color_191e33));
            SwipeRefreshLayout swipeRefreshLayout7 = this.swipeRefresh;
            if (swipeRefreshLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout7 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = swipeRefreshLayout7.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams3.setMargins(0, 0, 0, 0);
            SwipeRefreshLayout swipeRefreshLayout8 = this.swipeRefresh;
            if (swipeRefreshLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            } else {
                swipeRefreshLayout2 = swipeRefreshLayout8;
            }
            swipeRefreshLayout2.setLayoutParams(marginLayoutParams3);
        } else if (i11 == mY3jR.dUI84() || i11 == mY3jR.rjljd6i()) {
            TextView textView20 = this.singleHeading;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView20 = null;
            }
            textView20.setVisibility(8);
            TextView textView21 = this.amountHeading;
            if (textView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                textView21 = null;
            }
            textView21.setVisibility(8);
            TextView textView22 = this.headerTitle;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView22 = null;
            }
            textView22.setVisibility(0);
            FragmentActivity activity2 = getActivity();
            AJRCashBackBaseActivity aJRCashBackBaseActivity2 = activity2 instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity2 : null;
            if (aJRCashBackBaseActivity2 != null) {
                aJRCashBackBaseActivity2.nimiGA(Kc.RFQ3AA8.color_002d90);
            }
            ConstraintLayout constraintLayout3 = this.container;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                constraintLayout3 = null;
            }
            Resources resources = getResources();
            int i13 = Mp.LNd998w.cashback_FAFAFA;
            constraintLayout3.setBackgroundColor(resources.getColor(i13));
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setBackgroundColor(getResources().getColor(i13));
            if (this.offerType == mY3jR.dUI84()) {
                ConstraintLayout constraintLayout4 = this.container;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout4 = null;
                }
                Context contextRequireContext3 = requireContext();
                int i14 = Mp.LNd998w.white;
                constraintLayout4.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext3, i14));
                RecyclerView recyclerView2 = this.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                recyclerView2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i14));
                int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(Mp.N1vNRFSd.dimen_16dp);
                SwipeRefreshLayout swipeRefreshLayout9 = this.swipeRefresh;
                if (swipeRefreshLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout9 = null;
                }
                ViewGroup.LayoutParams layoutParams4 = swipeRefreshLayout9.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
                layoutParams5.setMargins(dimensionPixelOffset2, dimensionPixelOffset2 / 4, dimensionPixelOffset2, 0);
                SwipeRefreshLayout swipeRefreshLayout10 = this.swipeRefresh;
                if (swipeRefreshLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout10 = null;
                }
                swipeRefreshLayout10.setLayoutParams(layoutParams5);
            } else {
                int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(Mp.N1vNRFSd.dimen_26dp);
                SwipeRefreshLayout swipeRefreshLayout11 = this.swipeRefresh;
                if (swipeRefreshLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout11 = null;
                }
                ViewGroup.LayoutParams layoutParams6 = swipeRefreshLayout11.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
                layoutParams7.setMargins(dimensionPixelOffset3, 0, dimensionPixelOffset3, 0);
                SwipeRefreshLayout swipeRefreshLayout12 = this.swipeRefresh;
                if (swipeRefreshLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout12 = null;
                }
                swipeRefreshLayout12.setLayoutParams(layoutParams7);
            }
            TextView textView23 = this.headerTitle;
            if (textView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView23 = null;
            }
            ViewGroup.LayoutParams layoutParams8 = textView23.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams8;
            layoutParams9.setMargins(getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_48dp), 0, 0, getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_16dp));
            ConstraintLayout constraintLayout5 = this.offerListHeaderLayout;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
                constraintLayout5 = null;
            }
            layoutParams9.q1ORKN = constraintLayout5.getId();
            TextView textView24 = this.headerTitle;
            if (textView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView24 = null;
            }
            textView24.setLayoutParams(layoutParams9);
            TextView textView25 = this.headerTitle;
            if (textView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView25 = null;
            }
            textView25.setTextSize(2, 16.0f);
            String str = this.pageTitle;
            if (str != null && str.length() != 0) {
                TextView textView26 = this.headerTitle;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView26 = null;
                }
                textView26.setText(this.pageTitle);
            }
            Context context = getContext();
            if (context != null) {
                ImageView imageView13 = this.backArrowOffer;
                if (imageView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                    imageView13 = null;
                }
                imageView13.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.black), PorterDuff.Mode.MULTIPLY);
            }
            TextView textView27 = this.singleHeadingToolbar;
            if (textView27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView27 = null;
            }
            textView27.setVisibility(8);
            AppBarLayout appBarLayout = this.appBarLayout;
            if (appBarLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout = null;
            }
            appBarLayout.setExpanded(false, false);
            AppBarLayout appBarLayout2 = this.appBarLayout;
            if (appBarLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout2 = null;
            }
            appBarLayout2.setActivated(true);
            AppBarLayout appBarLayout3 = this.appBarLayout;
            if (appBarLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout3 = null;
            }
            ViewGroup.LayoutParams layoutParams10 = appBarLayout3.getLayoutParams();
            if (layoutParams10 != null) {
                layoutParams10.height = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_56dp);
            }
            Context context2 = getContext();
            if (context2 != null) {
                ImageView imageView14 = this.headerImage;
                if (imageView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                    imageView14 = null;
                }
                if (imageView14 != null) {
                    imageView14.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, Mp.LNd998w.white));
                }
                TextView textView28 = this.headerTitle;
                if (textView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView28 = null;
                }
                if (textView28 != null) {
                    textView28.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, Mp.LNd998w.black));
                }
            }
            TextView textView29 = this.headerTitle;
            if (textView29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView = null;
            } else {
                textView = textView29;
            }
            textView.setSingleLine();
            ii763sXT();
        } else if (i11 == mY3jR.aXYSYCVY() || i11 == mY3jR.ivfTYNl()) {
            FragmentActivity activity3 = getActivity();
            AJRCashBackBaseActivity aJRCashBackBaseActivity3 = activity3 instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity3 : null;
            if (aJRCashBackBaseActivity3 != null) {
                aJRCashBackBaseActivity3.kbvYIwF(Kc.RFQ3AA8.color_002d90);
            }
            TextView textView30 = this.singleHeading;
            if (textView30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                textView30 = null;
            }
            textView30.setVisibility(8);
            TextView textView31 = this.amountHeading;
            if (textView31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                textView31 = null;
            }
            textView31.setVisibility(8);
            TextView textView32 = this.headerTitle;
            if (textView32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView32 = null;
            }
            textView32.setVisibility(0);
            ConstraintLayout constraintLayout6 = this.container;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                constraintLayout6 = null;
            }
            Resources resources2 = getResources();
            int i15 = Mp.LNd998w.cashback_FAFAFA;
            constraintLayout6.setBackgroundColor(resources2.getColor(i15));
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setBackgroundColor(getResources().getColor(i15));
            int dimensionPixelOffset4 = getResources().getDimensionPixelOffset(Mp.N1vNRFSd.dimen_26dp);
            SwipeRefreshLayout swipeRefreshLayout13 = this.swipeRefresh;
            if (swipeRefreshLayout13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout13 = null;
            }
            ViewGroup.LayoutParams layoutParams11 = swipeRefreshLayout13.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams11, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams12 = (ConstraintLayout.LayoutParams) layoutParams11;
            layoutParams12.setMargins(dimensionPixelOffset4, 0, dimensionPixelOffset4, 0);
            SwipeRefreshLayout swipeRefreshLayout14 = this.swipeRefresh;
            if (swipeRefreshLayout14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout14 = null;
            }
            swipeRefreshLayout14.setLayoutParams(layoutParams12);
            TextView textView33 = this.headerTitle;
            if (textView33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView33 = null;
            }
            ViewGroup.LayoutParams layoutParams13 = textView33.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams13, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams14 = (ConstraintLayout.LayoutParams) layoutParams13;
            layoutParams14.setMargins(getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_48dp), 0, 0, getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_14dp));
            ConstraintLayout constraintLayout7 = this.offerListHeaderLayout;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
                constraintLayout7 = null;
            }
            layoutParams14.q1ORKN = constraintLayout7.getId();
            TextView textView34 = this.headerTitle;
            if (textView34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView34 = null;
            }
            textView34.setLayoutParams(layoutParams14);
            TextView textView35 = this.headerTitle;
            if (textView35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView35 = null;
            }
            textView35.setTextSize(2, 16.0f);
            TextView textView36 = this.headerTitle;
            if (textView36 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView36 = null;
            }
            textView36.setText(this.offerTag);
            Context context3 = getContext();
            if (context3 != null) {
                ImageView imageView15 = this.backArrowOffer;
                if (imageView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                    imageView15 = null;
                }
                imageView15.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context3, Mp.LNd998w.black), PorterDuff.Mode.MULTIPLY);
            }
            TextView textView37 = this.singleHeadingToolbar;
            if (textView37 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                textView37 = null;
            }
            textView37.setVisibility(8);
            AppBarLayout appBarLayout4 = this.appBarLayout;
            if (appBarLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout4 = null;
            }
            appBarLayout4.setExpanded(false, false);
            AppBarLayout appBarLayout5 = this.appBarLayout;
            if (appBarLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout5 = null;
            }
            appBarLayout5.setActivated(true);
            AppBarLayout appBarLayout6 = this.appBarLayout;
            if (appBarLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout6 = null;
            }
            appBarLayout6.getLayoutParams().height = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_56dp);
            Context context4 = getContext();
            if (context4 != null) {
                ImageView imageView16 = this.headerImage;
                if (imageView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                    imageView16 = null;
                }
                imageView16.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context4, Mp.LNd998w.white));
                TextView textView38 = this.headerTitle;
                if (textView38 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView38 = null;
                }
                textView38.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context4, Mp.LNd998w.black));
            }
            TextView textView39 = this.headerTitle;
            if (textView39 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                textView2 = null;
            } else {
                textView2 = textView39;
            }
            textView2.setSingleLine();
            ii763sXT();
        }
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.Jg4Z0Io9
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                ZKBAd.yx4qN1St(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.mOpenScratchCard = new AAnYcst(aAnYcstRegisterForActivityResult);
        CategoryOfferListViewModel categoryOfferListViewModel = this.categoryOfferListViewModel;
        if (categoryOfferListViewModel == null || (campaignData = categoryOfferListViewModel.getCampaignData()) == null) {
            return;
        }
        campaignData.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.XR9Xco
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ZKBAd.bnJzqfq(this.njNibPNp, (CampaignData) obj);
            }
        });
    }

    public final void hjl7J() {
        ShimmerFrameLayout shimmerFrameLayout = this.offerShimmerLayout;
        ShimmerFrameLayout shimmerFrameLayout2 = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        ShimmerFrameLayout shimmerFrameLayout3 = this.offerShimmerLayout;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
        } else {
            shimmerFrameLayout2 = shimmerFrameLayout3;
        }
        shimmerFrameLayout2.setVisibility(8);
    }

    public final void iQdQxA() {
        if (qCGxj()) {
            try {
                ConstraintLayout constraintLayout = this.noNetwork;
                ConstraintLayout constraintLayout2 = null;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                    constraintLayout = null;
                }
                int iK3ZBqHt3 = k3ZBqHt3(constraintLayout, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
                ConstraintLayout constraintLayout3 = this.noNetwork;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                    constraintLayout3 = null;
                }
                int iK3ZBqHt4 = k3ZBqHt3(constraintLayout3, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
                ConstraintLayout constraintLayout4 = this.noNetwork;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                    constraintLayout4 = null;
                }
                constraintLayout4.setBackgroundColor(iK3ZBqHt3);
                ConstraintLayout constraintLayout5 = this.noNetwork;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                } else {
                    constraintLayout2 = constraintLayout5;
                }
                TextView textView = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.lblNoInternet);
                if (textView != null) {
                    textView.setTextColor(iK3ZBqHt4);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void ii763sXT() {
        View viewFindViewById;
        Window window;
        if (qCGxj()) {
            try {
                ConstraintLayout constraintLayout = this.container;
                ShimmerFrameLayout shimmerFrameLayout = null;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout = null;
                }
                int iK3ZBqHt3 = k3ZBqHt3(constraintLayout, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
                ConstraintLayout constraintLayout2 = this.container;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout2 = null;
                }
                int iK3ZBqHt4 = k3ZBqHt3(constraintLayout2, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
                ConstraintLayout constraintLayout3 = this.container;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout3 = null;
                }
                int iK3ZBqHt5 = k3ZBqHt3(constraintLayout3, Mp.RFQ3AA8.textNeutralMedium, Mp.LNd998w.color_8ba6c1);
                ConstraintLayout constraintLayout4 = this.container;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout4 = null;
                }
                constraintLayout4.setBackgroundColor(iK3ZBqHt3);
                RecyclerView recyclerView = this.recyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                recyclerView.setBackgroundColor(iK3ZBqHt3);
                ImageView imageView = this.headerImage;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                    imageView = null;
                }
                imageView.setBackgroundColor(iK3ZBqHt3);
                ConstraintLayout constraintLayout5 = this.offerListHeaderLayout;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
                    constraintLayout5 = null;
                }
                constraintLayout5.setBackgroundColor(iK3ZBqHt3);
                TextView textView = this.headerTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
                    textView = null;
                }
                textView.setTextColor(iK3ZBqHt4);
                ImageView imageView2 = this.backArrowOffer;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                    imageView2 = null;
                }
                imageView2.setColorFilter(iK3ZBqHt4);
                LinearLayout linearLayout = this.layoutNoData;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutNoData");
                    linearLayout = null;
                }
                TextView textView2 = (TextView) linearLayout.findViewById(Mp.W7Cnq5.noOfferTV);
                if (textView2 != null) {
                    textView2.setTextColor(iK3ZBqHt5);
                }
                FragmentActivity activity = getActivity();
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.setStatusBarColor(iK3ZBqHt3);
                }
                FragmentActivity activity2 = getActivity();
                AJRCashBackBaseActivity aJRCashBackBaseActivity = activity2 instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity2 : null;
                if (aJRCashBackBaseActivity != null && (viewFindViewById = aJRCashBackBaseActivity.findViewById(aJRCashBackBaseActivity.getStatusBarId())) != null) {
                    viewFindViewById.setBackgroundColor(iK3ZBqHt3);
                }
                ShimmerFrameLayout shimmerFrameLayout2 = this.offerShimmerLayout;
                if (shimmerFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                } else {
                    shimmerFrameLayout = shimmerFrameLayout2;
                }
                ujRx4Hw0(shimmerFrameLayout);
            } catch (Exception unused) {
            }
        }
    }

    public final void initUI(View view) {
        this.backArrowOffer = (ImageView) view.findViewById(Mp.W7Cnq5.backArrowOffer);
        this.appBarLayout = (AppBarLayout) view.findViewById(Mp.W7Cnq5.appBarLayout);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.mainToolbar);
        this.mainToolbar = constraintLayout;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainToolbar");
            constraintLayout = null;
        }
        this.reedemRightArrowToolbar = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.reedemRightArrowToolbar);
        this.recyclerView = (RecyclerView) view.findViewById(Mp.W7Cnq5.recyclerView);
        this.swipeRefresh = (SwipeRefreshLayout) view.findViewById(Mp.W7Cnq5.swipeRefresh);
        this.layoutNoData = (LinearLayout) view.findViewById(Mp.W7Cnq5.layoutNoData);
        this.layoutCashbackWonNoData = view.findViewById(Mp.W7Cnq5.layoutCashbackWonNoData);
        aI4k8();
        this.offerShimmerLayout = (ShimmerFrameLayout) view.findViewById(Mp.W7Cnq5.shimmer_parent);
        this.loadMoreLoader = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.loadMoreLoader);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.offer_list_header_layout);
        this.offerListHeaderLayout = constraintLayout3;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
            constraintLayout3 = null;
        }
        this.singleHeading = (TextView) constraintLayout3.findViewById(Mp.W7Cnq5.singleHeading);
        ConstraintLayout constraintLayout4 = this.mainToolbar;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainToolbar");
            constraintLayout4 = null;
        }
        this.singleHeadingToolbar = (TextView) constraintLayout4.findViewById(Mp.W7Cnq5.singleHeadingToolbar);
        ConstraintLayout constraintLayout5 = this.offerListHeaderLayout;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
            constraintLayout5 = null;
        }
        this.headerTitle = (TextView) constraintLayout5.findViewById(Mp.W7Cnq5.headerTitle);
        ConstraintLayout constraintLayout6 = this.offerListHeaderLayout;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
            constraintLayout6 = null;
        }
        this.amountHeading = (TextView) constraintLayout6.findViewById(Mp.W7Cnq5.amountHeading);
        ConstraintLayout constraintLayout7 = this.offerListHeaderLayout;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
            constraintLayout7 = null;
        }
        this.ruppeSymbol = (TextView) constraintLayout7.findViewById(Mp.W7Cnq5.ruppeSymbol);
        ConstraintLayout constraintLayout8 = this.mainToolbar;
        if (constraintLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainToolbar");
            constraintLayout8 = null;
        }
        this.rupeeToolbar = (TextView) constraintLayout8.findViewById(Mp.W7Cnq5.rupeeToolbar);
        this.container = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.container);
        ConstraintLayout constraintLayout9 = this.offerListHeaderLayout;
        if (constraintLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
            constraintLayout9 = null;
        }
        this.reedem = (TextView) constraintLayout9.findViewById(Mp.W7Cnq5.reedem);
        ConstraintLayout constraintLayout10 = this.offerListHeaderLayout;
        if (constraintLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
            constraintLayout10 = null;
        }
        this.reedemRightArrow = (ImageView) constraintLayout10.findViewById(Mp.W7Cnq5.reedemRightArrow);
        ConstraintLayout constraintLayout11 = this.mainToolbar;
        if (constraintLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainToolbar");
            constraintLayout11 = null;
        }
        this.reedemToolbar = (TextView) constraintLayout11.findViewById(Mp.W7Cnq5.reedemToolbar);
        ConstraintLayout constraintLayout12 = this.offerListHeaderLayout;
        if (constraintLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
        } else {
            constraintLayout2 = constraintLayout12;
        }
        this.headerImage = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.headerImage);
        this.noNetwork = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.no_network);
    }

    public final Boolean jMuFaJ() {
        Hp.XbU7b xbU7b = this.scratchableCardController;
        if (xbU7b == null) {
            return Boolean.FALSE;
        }
        if (xbU7b != null) {
            xbU7b.mTWLV();
        }
        this.scratchableCardController = null;
        return Boolean.TRUE;
    }

    public final int kNsovV() {
        return ((Number) this.translationX.getValue()).intValue();
    }

    public final void m4NIP(View view) {
        int i10 = this.offerType;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        View view2 = null;
        if (i10 == mY3jR.osx7Pl0E()) {
            LinearLayout linearLayout = this.layoutNoData;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoData");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            View view3 = this.layoutCashbackWonNoData;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.layoutCashbackWonNoData;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
            } else {
                view2 = view4;
            }
            view2.bringToFront();
            wfoNLtWI();
            return;
        }
        View view5 = this.layoutCashbackWonNoData;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
            view5 = null;
        }
        view5.setVisibility(8);
        LinearLayout linearLayout2 = this.layoutNoData;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutNoData");
        } else {
            view2 = linearLayout2;
        }
        view2.setVisibility(0);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(Mp.W7Cnq5.layoutNoData);
        TextView textView = (TextView) linearLayout3.findViewById(Mp.W7Cnq5.noOfferTV);
        ImageView imageView = (ImageView) linearLayout3.findViewById(Mp.W7Cnq5.noOfferImage);
        textView.getPaint().setFakeBoldText(false);
        if (qCGxj()) {
            Intrinsics.checkNotNull(textView);
            textView.setTextColor(k3ZBqHt3(textView, Mp.RFQ3AA8.textNeutralMedium, Mp.LNd998w.color_8ba6c1));
            imageView.setImageResource(Mp.XbU7b.ic_no_offers_dark);
            ii763sXT();
        } else {
            textView.setTextColor(Color.parseColor("#86a0c2"));
            imageView.setImageResource(Mp.XbU7b.ic_no_offers);
        }
        int i11 = this.offerType;
        if (i11 == mY3jR.eLbhX59K()) {
            textView.setText(getResources().getString(Mp.HicDZW.no_active_voucher));
            return;
        }
        if (i11 == mY3jR.oZ7qYn()) {
            textView.setText(getResources().getString(Mp.HicDZW.no_active_points));
            return;
        }
        if (i11 == mY3jR.eszJ2B0a()) {
            textView.setText(getResources().getString(Mp.HicDZW.no_active_deals));
            return;
        }
        if (i11 == mY3jR.dUI84()) {
            textView.setText(getResources().getString(Mp.HicDZW.no_active_scratch_card));
            return;
        }
        if (i11 == mY3jR.aXYSYCVY() || i11 == mY3jR.ivfTYNl()) {
            textView.setText(getResources().getString(Mp.HicDZW.no_active_offer));
        } else if (i11 == mY3jR.zDWsfFRp()) {
            textView.setText(getResources().getString(Mp.HicDZW.no_voucher_text));
        }
    }

    public final net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst nixfT0() {
        net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcst = this.mAdapter;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final void oUtADv(Context contextOfView) {
        int i10 = this.offerType;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (i10 == mY3jR.rjljd6i() || this.offerType == mY3jR.dUI84()) {
            ArrayList arrayList = new ArrayList();
            int i11 = this.offerType;
            if (i11 == mY3jR.rjljd6i()) {
                arrayList.add("SC_View_All");
            } else if (i11 == mY3jR.dUI84()) {
                arrayList.add("Active_Offers_View_All");
            }
            mCGnzV2j(contextOfView, "cashback_offers", "screenview", arrayList, "/cashback-offers", "cashback");
        }
    }

    public final void oc8Tbfa(boolean hasMorePages) {
        if (this.offerType != Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
            return;
        }
        net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcstNixfT0 = nixfT0();
        net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8 rfq3aa8 = aAnYcstNixfT0 instanceof net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8 ? (net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8) aAnYcstNixfT0 : null;
        if (rfq3aa8 != null) {
            rfq3aa8.mK94T(!hasMorePages);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 105) {
            this.offerActivated = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.inflatedView == null) {
            this.inflatedView = LayoutInflater.from(getContext()).inflate(Mp.GU39Hcg.fragment_cashback_offer_list, container, false);
        }
        View view = this.inflatedView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inflatedView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        androidx.lifecycle.ZKBAd zKBAdXtDvlagA;
        androidx.lifecycle.ZKBAd zKBAdIvfTYNl;
        androidx.lifecycle.ZKBAd zKBAdU4hrVG5i;
        String string4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI(view);
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.white);
        TextView textView = this.ruppeSymbol;
        DealOfferViewModel dealOfferViewModel = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ruppeSymbol");
            textView = null;
        }
        textView.setTextColor(iELbhX59K);
        TextView textView2 = this.reedemToolbar;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedemToolbar");
            textView2 = null;
        }
        textView2.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), Mp.XbU7b.offer_list_reedem_button_bg));
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext), Integer.valueOf(Mp.XbU7b.arrow_with_tail_left), null, 2, null);
        ImageView imageView = this.backArrowOffer;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
            imageView = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, imageView, null, 2, null);
        ImageView imageView2 = this.backArrowOffer;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
            imageView2 = null;
        }
        imageView2.setColorFilter(iELbhX59K);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext2), Integer.valueOf(Mp.XbU7b.arrow_right), null, 2, null);
        ImageView imageView3 = this.reedemRightArrowToolbar;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrowToolbar");
            imageView3 = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2, imageView3, null, 2, null);
        ImageView imageView4 = this.reedemRightArrowToolbar;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reedemRightArrowToolbar");
            imageView4 = null;
        }
        imageView4.setColorFilter(iELbhX59K);
        this.collapsedToolbarHeight = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_64dp);
        this.expandToolbarHeight = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_160dp);
        this.singleHeadingTextSizeExpandState = getResources().getDimensionPixelSize(Kc.LNd998w.dimen_20sp);
        this.singleHeadingTextSizeCollapsedState = getResources().getDimensionPixelSize(Kc.LNd998w.dimen_16sp);
        this.headerTitleTextSizeExpandState = getResources().getDimensionPixelSize(Mp.N1vNRFSd.dimen_32sp);
        ImageView imageView5 = this.backArrowOffer;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
            imageView5 = null;
        }
        net.one97.paytm.vipcashback.utils.RNKsLmd.eLbhX59K(net.one97.paytm.vipcashback.utils.RNKsLmd.eszJ2B0a, imageView5, 0, 2, null);
        Unit unit = Unit.INSTANCE;
        ImageView imageView6 = this.backArrowOffer;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
            imageView6 = null;
        }
        imageView6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ZKBAd.s6YWl(this.njNibPNp, view2);
            }
        });
        Bundle arguments = getArguments();
        this.offerType = arguments != null ? arguments.getInt("offer_type_card") : 0;
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString(p497q7.SFMiYa.CASHBACK_OFFER_TAG)) == null) {
            string = "";
        }
        this.offerTag = string;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("activityName")) == null) {
            string2 = "";
        }
        this.className = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string3 = arguments4.getString("titleName")) == null) {
            string3 = "";
        }
        this.pageTitle = string3;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        oUtADv(context);
        String str2 = this.offerTag;
        if (str2 != null && str2.length() > 0) {
            int i10 = this.offerType;
            Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR2 = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
            if (i10 != mY3jR2.ivfTYNl()) {
                this.offerType = mY3jR2.aXYSYCVY();
                ArrayList arrayList = new ArrayList();
                String str3 = this.offerTag;
                if (str3 != null) {
                    arrayList.add(str3);
                }
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                mCGnzV2j(context2, "cashback_offers", pdEt.Vfwyfub, arrayList, "/cashback-offers", "cashback");
            }
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string4 = arguments5.getString("header_image_url")) != null) {
            str = string4;
        }
        this.headerUrl = str;
        net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR mY3jREgPsQi = egPsQi(this.offerType);
        xp.AAnYcst.MY3jR mY3jRDUI84 = p723xp.AAnYcst.eszJ2B0a().dUI84(new p752yp.Bv3FS(this));
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        xp.AAnYcst.MY3jR mY3jRAXYSYCVY = mY3jRDUI84.osx7Pl0E(new p752yp.JQAVH(contextRequireContext3)).oZ7qYn(new p752yp.VI3TfJlk()).zDWsfFRp(new p752yp.XbU7b(this.offerType)).ivfTYNl(new p752yp.RkdvoZ(this.offerType)).aXYSYCVY(new p752yp.RFQ3AA8(mY3jREgPsQi, this.offerType));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        p723xp.MY3jR mY3jRELbhX59K = mY3jRAXYSYCVY.eszJ2B0a(new p752yp.MY3jR((AppCompatActivity) fragmentActivityRequireActivity)).eLbhX59K();
        p694wp.MY3jR mY3jRDUI85 = mY3jRELbhX59K.dUI84();
        qxaeMne0(mY3jRELbhX59K.ivfTYNl());
        ScratchCardViewModel scratchCardViewModelAXYSYCVY = mY3jRELbhX59K.aXYSYCVY();
        this.scratchCardViewModel = scratchCardViewModelAXYSYCVY;
        if (scratchCardViewModelAXYSYCVY != null) {
            mY3jRELbhX59K.eszJ2B0a(scratchCardViewModelAXYSYCVY);
        }
        this.viewModel = mY3jRDUI85.eszJ2B0a();
        int i11 = this.offerType;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR3 = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (i11 == mY3jR3.eLbhX59K() || i11 == mY3jR3.zDWsfFRp()) {
            p781zp.MY3jR mY3jREszJ2B0a = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a, AKXHYEfN.YlQMbmyp);
            mY3jRELbhX59K.osx7Pl0E((VoucherViewModel) mY3jREszJ2B0a);
            AppBarLayout appBarLayout = this.appBarLayout;
            if (appBarLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout = null;
            }
            appBarLayout.setVisibility(8);
            ConstraintLayout constraintLayout = this.mainToolbar;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainToolbar");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
        } else if (i11 == mY3jR3.osx7Pl0E() || i11 == mY3jR3.oZ7qYn() || i11 == mY3jR3.rjljd6i()) {
            p781zp.MY3jR mY3jREszJ2B0a2 = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a2, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel");
            DealOfferViewModel dealOfferViewModel2 = (DealOfferViewModel) mY3jREszJ2B0a2;
            this.dealOfferViewModel = dealOfferViewModel2;
            if (dealOfferViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
                dealOfferViewModel2 = null;
            }
            mY3jRELbhX59K.eLbhX59K(dealOfferViewModel2);
        } else if (i11 == mY3jR3.eszJ2B0a()) {
            p781zp.MY3jR mY3jREszJ2B0a3 = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a3, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel");
            mY3jRELbhX59K.eLbhX59K((DealOfferViewModel) mY3jREszJ2B0a3);
            AppBarLayout appBarLayout2 = this.appBarLayout;
            if (appBarLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout2 = null;
            }
            appBarLayout2.setVisibility(8);
            ConstraintLayout constraintLayout2 = this.mainToolbar;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainToolbar");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(8);
        } else if (i11 == mY3jR3.dUI84()) {
            p781zp.MY3jR mY3jREszJ2B0a4 = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a4, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel");
            mY3jRELbhX59K.zDWsfFRp((CashbackOfferViewModel) mY3jREszJ2B0a4);
        } else if (i11 == mY3jR3.aXYSYCVY()) {
            p781zp.MY3jR mY3jREszJ2B0a5 = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a5, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.CategoryOfferListViewModel");
            this.categoryOfferListViewModel = (CategoryOfferListViewModel) mY3jREszJ2B0a5;
            p781zp.MY3jR mY3jREszJ2B0a6 = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a6, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.CategoryOfferListViewModel");
            mY3jRELbhX59K.rjljd6i((CategoryOfferListViewModel) mY3jREszJ2B0a6);
        } else if (i11 == mY3jR3.ivfTYNl()) {
            p781zp.MY3jR mY3jREszJ2B0a7 = mY3jRDUI85.eszJ2B0a();
            Intrinsics.checkNotNull(mY3jREszJ2B0a7, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbackoffers.viewModel.OffersViewModel");
            mY3jRELbhX59K.oZ7qYn((OffersViewModel) mY3jREszJ2B0a7);
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        int i12 = this.offerType;
        RecyclerView.VI3TfJlk linearLayoutManager = (i12 == mY3jR3.osx7Pl0E() || i12 == mY3jR3.oZ7qYn() || i12 == mY3jR3.dUI84()) ? new LinearLayoutManager(getContext()) : new GridLayoutManager(getContext(), 2);
        recyclerView.setLayoutManager(linearLayoutManager);
        gqSXcI();
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        if (swipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout = null;
        }
        swipeRefreshLayout.setOnRefreshListener(this);
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeRefresh;
        if (swipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout2 = null;
        }
        swipeRefreshLayout2.setRefreshing(false);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(nixfT0());
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setVisibility(8);
        if (this.offerType == mY3jR3.aXYSYCVY() || this.offerType == mY3jR3.ivfTYNl()) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_4dp);
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView4 = null;
            }
            recyclerView4.addItemDecoration(new p241hq.RFQ3AA8(dimensionPixelOffset, 25, dimensionPixelOffset, 0, true, 50));
        } else if (this.offerType == mY3jR3.dUI84()) {
            AppBarLayout appBarLayout3 = this.appBarLayout;
            if (appBarLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout3 = null;
            }
            appBarLayout3.setOutlineProvider(null);
            int dimensionPixelSize = getResources().getDimensionPixelSize(Kc.LNd998w.dimen_6dp);
            RecyclerView recyclerView5 = this.recyclerView;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView5 = null;
            }
            recyclerView5.addItemDecoration(new p241hq.RFQ3AA8(0, dimensionPixelSize, 0, dimensionPixelSize, false, 0));
        } else if (this.offerType != mY3jR3.osx7Pl0E() && this.offerType != mY3jR3.oZ7qYn()) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(Kc.LNd998w.dimen_22dp);
            int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_8dp);
            RecyclerView recyclerView6 = this.recyclerView;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView6 = null;
            }
            recyclerView6.addItemDecoration(new p241hq.RFQ3AA8(dimensionPixelOffset2, dimensionPixelSize2, dimensionPixelOffset2, 0, true, 50));
        }
        mY3jRDUI85.eszJ2B0a().pCNha().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.AXWzg4r
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ZKBAd.lJbmTkk(this.njNibPNp, view, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        p781zp.MY3jR mY3jR4 = this.viewModel;
        if (mY3jR4 != null && (zKBAdU4hrVG5i = mY3jR4.u4hrVG5i()) != null) {
            zKBAdU4hrVG5i.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.H8UuVVi
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZKBAd.yCg4C59z(this.njNibPNp, objectRef, intRef, (Boolean) obj);
                }
            });
        }
        p781zp.MY3jR mY3jR5 = this.viewModel;
        if (mY3jR5 != null && (zKBAdIvfTYNl = mY3jR5.ivfTYNl()) != null) {
            zKBAdIvfTYNl.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.LksRT6
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZKBAd.bglEEIR(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        p781zp.MY3jR mY3jR6 = this.viewModel;
        if (mY3jR6 != null && (zKBAdXtDvlagA = mY3jR6.xtDvlagA()) != null) {
            zKBAdXtDvlagA.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.RkdvoZ
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZKBAd.qi41xwp(this.njNibPNp, (String) obj);
                }
            });
        }
        hKDYFgjB();
        nixfT0().q1ORKN(new Function2() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.IMpOqqn
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ZKBAd.hYBrF(this.njNibPNp, ((Integer) obj).intValue(), (String) obj2);
            }
        });
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        AppBarLayout appBarLayout4 = this.appBarLayout;
        if (appBarLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout4 = null;
        }
        appBarLayout4.zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.PGzD6265
            @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
            public final void onOffsetChanged(AppBarLayout appBarLayout5, int i13) {
                ZKBAd.ydWkWRd(booleanRef, this, appBarLayout5, i13);
            }
        });
        DealOfferViewModel dealOfferViewModel3 = this.dealOfferViewModel;
        if (dealOfferViewModel3 == null) {
            if (mY3jRDUI85.eszJ2B0a() instanceof DealOfferViewModel) {
                this.dealOfferViewModel = (DealOfferViewModel) mY3jRDUI85.eszJ2B0a();
                return;
            }
            return;
        }
        if (dealOfferViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
            dealOfferViewModel3 = null;
        }
        mY3jRELbhX59K.eLbhX59K(dealOfferViewModel3);
        DealOfferViewModel dealOfferViewModel4 = this.dealOfferViewModel;
        if (dealOfferViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
        } else {
            dealOfferViewModel = dealOfferViewModel4;
        }
        AfGFIA scratchCardListEvent = dealOfferViewModel.getScratchCardListEvent();
        if (scratchCardListEvent != null) {
            final String str4 = "scratch_card_count";
            final String str5 = "has_next";
            scratchCardListEvent.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.AliKj1I
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZKBAd.ag50RLn1(this.njNibPNp, str4, str5, (Pair) obj);
                }
            });
        }
    }

    public final void ot8ywK(Hp.XbU7b xbU7b) {
        this.scratchableCardController = xbU7b;
    }

    public final void pI1P8L2() {
        if (this.offerType != Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
            return;
        }
        net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcstNixfT0 = nixfT0();
        net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8 rfq3aa8 = aAnYcstNixfT0 instanceof net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8 ? (net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8) aAnYcstNixfT0 : null;
        if (rfq3aa8 != null) {
            rfq3aa8.mK94T(false);
        }
    }

    public final void qxaeMne0(net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.mAdapter = aAnYcst;
    }

    public final void r3XKhbvb() {
        LinearLayout linearLayout = this.layoutNoData;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutNoData");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        View view2 = this.layoutCashbackWonNoData;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void wfoNLtWI() {
        Window window;
        if (qCGxj()) {
            try {
                ConstraintLayout constraintLayout = this.container;
                ShimmerFrameLayout shimmerFrameLayout = null;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout = null;
                }
                int iK3ZBqHt3 = k3ZBqHt3(constraintLayout, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
                Context contextRequireContext = requireContext();
                int i10 = Mp.LNd998w.color_006FBF;
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext, i10);
                ConstraintLayout constraintLayout2 = this.container;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    constraintLayout2 = null;
                }
                constraintLayout2.setBackgroundColor(iK3ZBqHt3);
                RecyclerView recyclerView = this.recyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                recyclerView.setBackgroundColor(iK3ZBqHt3);
                SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
                if (swipeRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    swipeRefreshLayout = null;
                }
                swipeRefreshLayout.setBackgroundColor(iK3ZBqHt3);
                ConstraintLayout constraintLayout3 = this.noNetwork;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
                    constraintLayout3 = null;
                }
                constraintLayout3.setBackgroundColor(iK3ZBqHt3);
                ImageView imageView = this.headerImage;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerImage");
                    imageView = null;
                }
                imageView.setBackgroundColor(iELbhX59K);
                ConstraintLayout constraintLayout4 = this.offerListHeaderLayout;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerListHeaderLayout");
                    constraintLayout4 = null;
                }
                constraintLayout4.setBackgroundColor(iELbhX59K);
                TextView textView = this.singleHeading;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("singleHeading");
                    textView = null;
                }
                textView.setTextColor(-1);
                TextView textView2 = this.amountHeading;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("amountHeading");
                    textView2 = null;
                }
                textView2.setTextColor(-1);
                TextView textView3 = this.singleHeadingToolbar;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("singleHeadingToolbar");
                    textView3 = null;
                }
                textView3.setTextColor(-1);
                ImageView imageView2 = this.backArrowOffer;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backArrowOffer");
                    imageView2 = null;
                }
                imageView2.setColorFilter(-1);
                FragmentActivity activity = getActivity();
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.setStatusBarColor(iELbhX59K);
                }
                FragmentActivity activity2 = getActivity();
                AJRCashBackBaseActivity aJRCashBackBaseActivity = activity2 instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity2 : null;
                if (aJRCashBackBaseActivity != null) {
                    aJRCashBackBaseActivity.kbvYIwF(i10);
                    View viewFindViewById = aJRCashBackBaseActivity.findViewById(aJRCashBackBaseActivity.getStatusBarId());
                    if (viewFindViewById != null) {
                        viewFindViewById.setBackgroundColor(iELbhX59K);
                    }
                }
                zHXKq7();
                iQdQxA();
                ShimmerFrameLayout shimmerFrameLayout2 = this.offerShimmerLayout;
                if (shimmerFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offerShimmerLayout");
                } else {
                    shimmerFrameLayout = shimmerFrameLayout2;
                }
                ujRx4Hw0(shimmerFrameLayout);
            } catch (Exception unused) {
            }
        }
    }

    public void xpUQKT(int isVisible) {
        ConstraintLayout constraintLayout = this.noNetwork;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(isVisible);
        ConstraintLayout constraintLayout2 = this.noNetwork;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
            constraintLayout2 = null;
        }
        ImageView imageView = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.imgError);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(Mp.XbU7b.ic_group), null, 2, null), imageView, null, 2, null);
        if (isVisible == 0) {
            if (this.offerType == Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
                wfoNLtWI();
            } else {
                iQdQxA();
            }
        }
    }

    /* JADX INFO: renamed from: yuVF0a, reason: from getter */
    public final int getVisibleThreshold() {
        return this.visibleThreshold;
    }

    public final void zHXKq7() {
        if (qCGxj()) {
            try {
                View view = this.layoutCashbackWonNoData;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                    view = null;
                }
                int iK3ZBqHt3 = k3ZBqHt3(view, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
                View view3 = this.layoutCashbackWonNoData;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                    view3 = null;
                }
                int iK3ZBqHt4 = k3ZBqHt3(view3, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d);
                View view4 = this.layoutCashbackWonNoData;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                    view4 = null;
                }
                int iK3ZBqHt5 = k3ZBqHt3(view4, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
                View view5 = this.layoutCashbackWonNoData;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                    view5 = null;
                }
                view5.setBackgroundColor(iK3ZBqHt3);
                View view6 = this.layoutCashbackWonNoData;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                    view6 = null;
                }
                TextView textView = (TextView) view6.findViewById(Mp.W7Cnq5.cashbackWonEmptyMessage);
                if (textView != null) {
                    textView.setTextColor(iK3ZBqHt5);
                }
                View view7 = this.layoutCashbackWonNoData;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                    view7 = null;
                }
                View viewFindViewById = view7.findViewById(Mp.W7Cnq5.cashbackWonEmptyIconContainer);
                if (viewFindViewById != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(iK3ZBqHt4);
                    viewFindViewById.setBackground(gradientDrawable);
                }
                View view8 = this.layoutCashbackWonNoData;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutCashbackWonNoData");
                } else {
                    view2 = view8;
                }
                view2.bringToFront();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: zqnm7T, reason: from getter */
    public final Hp.XbU7b getScratchableCardController() {
        return this.scratchableCardController;
    }

    public final void mCGnzV2j(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventCategory, meAnPBps.AUT);
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabels, "eventLabels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new GU39Hcg(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }
}
