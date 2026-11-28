package net.one97.paytm.moneytransfer.toself.view;

import Jk.lHPv.dmEsJK;
import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Future;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.base.viewmodel.SharedSFBannerViewModel;
import net.one97.paytm.moneytransfer.databinding.FragmentToSelfBinding;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.toself.viewmodel.ToSelfAnalyticsViewModel;
import net.one97.paytm.moneytransfer.toself.viewmodel.ToSelfViewModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.O0DWnU;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFFragment;
import org.json.JSONObject;
import org.json.JSONTokener;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Ô\u00012\u00020\u00012\u00020\u0002:\u0002Õ\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J+\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001aJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u0004J'\u0010'\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\u0004J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\n2\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\u0004J\u0011\u0010<\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b<\u00101J+\u0010@\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010/2\u0006\u0010>\u001a\u00020\u00052\b\b\u0002\u0010?\u001a\u00020\u0007H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bC\u0010,J\u000f\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\u0004J\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0011\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bJ\u0010KJ\u0011\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\nH\u0002¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010P\u001a\u00020\nH\u0002¢\u0006\u0004\bP\u0010\u0004J\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020LH\u0016¢\u0006\u0004\bR\u0010SJ-\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010U\u001a\u00020T2\b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u00020\n2\u0006\u0010]\u001a\u00020Z2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\b^\u0010_J\u001f\u0010`\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b`\u0010aJ'\u0010c\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\nH\u0016¢\u0006\u0004\be\u0010\u0004J\r\u0010f\u001a\u00020\n¢\u0006\u0004\bf\u0010\u0004J\u001f\u0010g\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bg\u0010aJ\u000f\u0010h\u001a\u00020\nH\u0016¢\u0006\u0004\bh\u0010\u0004J)\u0010m\u001a\u00020\n2\u0006\u0010i\u001a\u00020$2\u0006\u0010j\u001a\u00020$2\b\u0010l\u001a\u0004\u0018\u00010kH\u0017¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\nH\u0016¢\u0006\u0004\bo\u0010\u0004J\u001f\u0010p\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bp\u0010aJ\u001f\u0010q\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bq\u0010aJ\u0019\u0010t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010s\u0018\u00010rH\u0016¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\nH\u0016¢\u0006\u0004\by\u0010\u0004J\u0015\u0010{\u001a\u00020\n2\u0006\u0010z\u001a\u00020\u0007¢\u0006\u0004\b{\u0010|R'\u0010\u0084\u0001\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0097\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0099\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0096\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009e\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0096\u0001R\u0017\u0010 \u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0096\u0001R\u0017\u0010¢\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\b¡\u0001\u0010\u0096\u0001R\u0017\u0010¤\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\b£\u0001\u0010\u0096\u0001R\u0019\u0010¦\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u0096\u0001R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0019\u0010«\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010ª\u0001R\u0019\u0010¯\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010ª\u0001R\u001b\u0010²\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010´\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010ª\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010ª\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0017\u0010¼\u0001\u001a\u00020\u00058\u0002X\u0082D¢\u0006\b\n\u0006\b»\u0001\u0010\u009b\u0001R'\u0010Á\u0001\u001a\u0012\u0012\r\u0012\u000b ¾\u0001*\u0004\u0018\u00010k0k0½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R \u0010Ê\u0001\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R \u0010Í\u0001\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0001\u0010Ç\u0001\u001a\u0006\bÌ\u0001\u0010É\u0001R'\u0010Ï\u0001\u001a\u0012\u0012\r\u0012\u000b ¾\u0001*\u0004\u0018\u00010k0k0½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010À\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001¨\u0006Ö\u0001"}, d2 = {"Lnet/one97/paytm/moneytransfer/toself/view/Jg4Z0Io9;", "LKe/MY3jR;", "Lnet/one97/paytm/moneytransfer/toself/view/RFQ3AA8$RFQ3AA8;", "<init>", "()V", "", "gtmKey", "", "b2Rm3GCi", "(Ljava/lang/String;)Z", "", "pI1P8L2", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "aDAs2Wj", "()Ljava/util/HashMap;", "zLvhw", "yCg4C59z", "Landroidx/recyclerview/widget/RecyclerView;", "selfAccountList", "nXpFZpm", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lnet/one97/paytm/moneytransfer/databinding/FragmentToSelfBinding;", "binding", "hmKWj3", "(Lnet/one97/paytm/moneytransfer/databinding/FragmentToSelfBinding;)V", "oUtADv", "LNf/AAnYcst;", "bank", "r3XKhbvb", "(Lnet/one97/paytm/moneytransfer/databinding/FragmentToSelfBinding;LNf/AAnYcst;)V", "iQdQxA", "ii763sXT", "cHqesYC", "showWithoutReEnter", "", "position", "bankAccount", "ydWkWRd", "(ZILNf/AAnYcst;)V", "o5jRF", "featureType", "hKDYFgjB", "(Ljava/lang/String;)V", "k3ZBqHt3", "bnJzqfq", "Lorg/json/JSONObject;", "ncaY0ovd", "()Lorg/json/JSONObject;", "customMessage", "flow", "jMuFaJ", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/AAnYcst;", "zHXKq7", "()Lnet/one97/paytm/pluginupi/AAnYcst;", "rVUZ0kT", "qCGxj", "lJbmTkk", "y2LsG", "jsonObj", "key", "defaultValue", "verQq", "(Lorg/json/JSONObject;Ljava/lang/String;Z)Z", "message", "nixfT0", "yx4qN1St", "Lnet/one97/paytm/eventflux/model/UpiProfileEventFluxModel;", "model", "zqnm7T", "(Lnet/one97/paytm/eventflux/model/UpiProfileEventFluxModel;)V", "Landroidx/fragment/app/FragmentActivity;", "oTNo2", "()Landroidx/fragment/app/FragmentActivity;", "Landroid/content/Context;", "dtqdTx", "()Landroid/content/Context;", "hYBrF", "bbm3Ae8Q", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "jpIDt", "(LNf/AAnYcst;I)V", "cameFromError", "vzUOf", "(LNf/AAnYcst;ZI)V", "dUMDR3", "ag50RLn1", "gGesuy64", "bPMWP", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "hob1ko", "csdTuPIG", "Lkotlinx/coroutines/ZTkvew3;", "Landroid/graphics/Bitmap;", "hdY4U1I", "()Lkotlinx/coroutines/ZTkvew3;", "Landroidx/lifecycle/O5Z56VT6;", "pnM8H", "()Landroidx/lifecycle/O5Z56VT6;", "onDestroyView", "bannerDataVisible", "vpxfL5", "(Z)V", "LCe/N1vNRFSd;", "vo5p9AUA", "LCe/N1vNRFSd;", "wfoNLtWI", "()LCe/N1vNRFSd;", "setViewModelFactory", "(LCe/N1vNRFSd;)V", "viewModelFactory", "Lnet/one97/paytm/moneytransfer/toself/viewmodel/ToSelfViewModel;", "gmzPK", "Lnet/one97/paytm/moneytransfer/toself/viewmodel/ToSelfViewModel;", "toSelfViewModel", "Lnet/one97/paytm/moneytransfer/base/viewmodel/SharedSFBannerViewModel;", "zYD7SXW6", "Lnet/one97/paytm/moneytransfer/base/viewmodel/SharedSFBannerViewModel;", "bannerSharedViewModel", "Lnet/one97/paytm/moneytransfer/toself/viewmodel/ToSelfAnalyticsViewModel;", "xINpNt2d", "Lnet/one97/paytm/moneytransfer/toself/viewmodel/ToSelfAnalyticsViewModel;", "toSelfAnalyticsViewModel", "Lnet/one97/paytm/moneytransfer/toself/view/RFQ3AA8;", "fdmP9GD", "Lnet/one97/paytm/moneytransfer/toself/view/RFQ3AA8;", "toSelfadapter", "vskcqLTQ", "I", "CHECK_BAL_DEVICE_BINDING_REQ_CODE", "pz7TsV", "ADD_NEW_BANK_DEVICE_BINDING_REQ_CODE", "dNE3s", "Ljava/lang/String;", "selectedBankAccountAccRefId", "i2VlO", "ADD_BANK_REQUEST_CODE", "zigsCJW", "LINK_BANK_ACCOUNT_REQUEST_CODE", "ca3iT", "UPI_REACTIVATION_REQUEST_CODE", "bBHqyf", "FETCH_PROFILE_REQUEST_CODE", "xnFvJEz", "noOfBankAccounts", "cOkM2", "Lnet/one97/paytm/moneytransfer/databinding/FragmentToSelfBinding;", "sRtu3PUY", "Z", "allowPPBLFetchBalance", "ytgMq", "allowFlowToEas", "lw3QOa", "getPPBLfromCasa", "qLTwSRg", "Ljava/lang/Integer;", "freezeInfoBackground", "kEFka3", "gtmShowCreditFreeze", "nhkrxQ", "refreshRequired", "Lkotlinx/coroutines/IDClkQ0;", "gzG2nSGx", "Lkotlinx/coroutines/IDClkQ0;", "profileEventSubscriberJob", "aunfN", RkpDetection.RKP_TAG, "Lby9d0b1/AAnYcst;", "kotlin.jvm.PlatformType", "lxTJQA", "Lby9d0b1/AAnYcst;", "startForResult", "Lnet/one97/storefront/view/fragment/SFFragment;", "c7YX1WU9", "Lnet/one97/storefront/view/fragment/SFFragment;", "sfFragment", "unpHX", "Lkotlin/Lazy;", "ujRx4Hw0", "()Z", "isBannerEnabled", "jac3rpKK", "eLTtT", "isThreeDotsMenuEnabled", "egwiL", "startForSetPinResult", "LPj/AAnYcst;", "hPPIn", "LPj/AAnYcst;", "toSelfFlowTrace", "tEbMphw", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Jg4Z0Io9 extends Ke.MY3jR implements net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8 {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vzUOf = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public SFFragment sfFragment;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public FragmentToSelfBinding binding;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String selectedBankAccountAccRefId;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst startForSetPinResult;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 toSelfadapter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ToSelfViewModel toSelfViewModel;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public IDClkQ0 profileEventSubscriberJob;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public Pj.AAnYcst toSelfFlowTrace;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy isThreeDotsMenuEnabled;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean gtmShowCreditFreeze;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst startForResult;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean refreshRequired;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Integer freezeInfoBackground;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy isBannerEnabled;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Ce.N1vNRFSd viewModelFactory;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ToSelfAnalyticsViewModel toSelfAnalyticsViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public int noOfBankAccounts;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SharedSFBannerViewModel bannerSharedViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final int CHECK_BAL_DEVICE_BINDING_REQ_CODE = 1000;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final int ADD_NEW_BANK_DEVICE_BINDING_REQ_CODE = 1001;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final int ADD_BANK_REQUEST_CODE = 2000;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final int LINK_BANK_ACCOUNT_REQUEST_CODE = 2001;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final int UPI_REACTIVATION_REQUEST_CODE = 2002;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final int FETCH_PROFILE_REQUEST_CODE = 3000;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean allowPPBLFetchBalance = true;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean allowFlowToEas = true;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean getPPBLfromCasa = true;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ge.AAnYcst.values().length];
            try {
                iArr[Ge.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ge.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ge.AAnYcst.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public GU39Hcg(Function1 function) {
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
    public static final class HicDZW implements net.one97.paytm.upi.common.util.Bv3FS.AAnYcst {
        public final /* synthetic */ Nf.AAnYcst aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;

        public HicDZW(Nf.AAnYcst aAnYcst, int i10) {
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = i10;
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
            Jg4Z0Io9.this.vzUOf(this.aXYSYCVY, true, this.eLbhX59K);
            Je.MY3jR.eszJ2B0a(Jg4Z0Io9.this.getContext(), "mt_p2p_new_v99", "reset_mpin", "/mt_p2p_to_self_account", "", "");
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            Jg4Z0Io9.this.jpIDt(this.aXYSYCVY, this.eLbhX59K);
            Je.MY3jR.eszJ2B0a(Jg4Z0Io9.this.getContext(), "mt_p2p_new_v99", "UPI_pin_reentered", "/mt_p2p_to_self_account", "", "");
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
            net.one97.paytm.upi.common.util.Bv3FS.AAnYcst.MY3jR.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements UPICheckBalanceWrapper.UPICheckBalanceListener {
        public final /* synthetic */ Nf.AAnYcst gmzPK;
        public final /* synthetic */ int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.values().length];
                try {
                    iArr[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public LNd998w(int i10, Nf.AAnYcst aAnYcst) {
            this.vo5p9AUA = i10;
            this.gmzPK = aAnYcst;
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
            Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
            if (Jg4Z0Io9.this.isAdded()) {
                int i10 = MY3jR.eszJ2B0a[errorUPI.ordinal()];
                if (i10 == 1) {
                    Jg4Z0Io9.this.ydWkWRd(false, this.vo5p9AUA, this.gmzPK);
                } else if (i10 != 2) {
                    ZTkvew3.m7KrVcu(Jg4Z0Io9.this.getActivity(), errorUPI);
                } else {
                    Jg4Z0Io9.this.ydWkWRd(true, this.vo5p9AUA, this.gmzPK);
                }
                Je.MY3jR.eszJ2B0a(Jg4Z0Io9.this.getContext(), "mt_p2p_new_v99", "balance_check_not_completed", "/mt_p2p_to_self_account", errorUPI.name(), "");
                net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = Jg4Z0Io9.this.toSelfadapter;
                if (rfq3aa8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
                    rfq3aa8 = null;
                }
                rfq3aa8.jdF33N(false);
            }
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onFetchBalanceSuccess(String str, String str2, String accountType) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            if (Jg4Z0Io9.this.isAdded()) {
                String str3 = null;
                if (str2 != null) {
                    Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
                    net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = jg4Z0Io9.toSelfadapter;
                    if (rfq3aa8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
                        rfq3aa8 = null;
                    }
                    String str4 = jg4Z0Io9.selectedBankAccountAccRefId;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectedBankAccountAccRefId");
                        str4 = null;
                    }
                    rfq3aa8.nyeBEo(str4, str2);
                }
                ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = Jg4Z0Io9.this.toSelfAnalyticsViewModel;
                if (toSelfAnalyticsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
                    toSelfAnalyticsViewModel = null;
                }
                String str5 = Jg4Z0Io9.this.selectedBankAccountAccRefId;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedBankAccountAccRefId");
                } else {
                    str3 = str5;
                }
                toSelfAnalyticsViewModel.wsnPLH(str3, this.vo5p9AUA);
            }
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestEnd() {
            net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = Jg4Z0Io9.this.toSelfadapter;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
                rfq3aa8 = null;
            }
            rfq3aa8.jdF33N(false);
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestStart() {
            net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = Jg4Z0Io9.this.toSelfadapter;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
                rfq3aa8 = null;
            }
            rfq3aa8.jdF33N(true);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.toself.view.Jg4Z0Io9$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Jg4Z0Io9 eszJ2B0a() {
            return new Jg4Z0Io9();
        }

        public Companion() {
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
            return Jg4Z0Io9.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Jg4Z0Io9.this.rVUZ0kT();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Jg4Z0Io9.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Future futureXAepMXB;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = Jg4Z0Io9.this.getContext();
            if (context == null || (futureXAepMXB = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.xAepMXB(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).bJd1xA("TPAP_MONEYTRANSFER", "/mt_p2p_to_self_account"), UhFXwfhx.pOWyalWZ.q1ORKN().utI2b6(), null, 2, null).zPJpxWz(Boxing.boxInt(net.one97.paytm.moneytransfer.NUIvmoc.thunder_upi_lite)), 0, 0, 3, null)) == null) {
                return null;
            }
            return (Bitmap) futureXAepMXB.get();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Ve.RFQ3AA8.AAnYcst {
        public W7Cnq5() {
        }

        @Override // Ve.RFQ3AA8.AAnYcst
        public void eszJ2B0a(com.paytm.eventflux.sdk.GU39Hcg eventFluxModel, com.paytm.eventflux.sdk.HicDZW hicDZW) {
            Intrinsics.checkNotNullParameter(eventFluxModel, "eventFluxModel");
            if (eventFluxModel instanceof UpiProfileEventFluxModel) {
                Jg4Z0Io9.this.nixfT0("onProfileUpdated() called");
                Jg4Z0Io9.this.zqnm7T((UpiProfileEventFluxModel) eventFluxModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements B7.RFQ3AA8 {
        public final /* synthetic */ Nf.AAnYcst aXYSYCVY;
        public final /* synthetic */ FragmentToSelfBinding eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ SpannableString zDWsfFRp;

        public XbU7b(Context context, Nf.AAnYcst aAnYcst, FragmentToSelfBinding fragmentToSelfBinding, SpannableString spannableString, String str) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = fragmentToSelfBinding;
            this.zDWsfFRp = spannableString;
            this.ivfTYNl = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable == null) {
                drawable = fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank);
            }
            if (drawable == null || this.aXYSYCVY.getTitleOfAccount() == null) {
                return;
            }
            Context context = this.eLbhX59K.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i10 = net.one97.paytm.moneytransfer.Gyx10a.dimen_16dp;
            int iAXYSYCVY = ExtensionsKt.aXYSYCVY(context, i10);
            Context context2 = this.eLbhX59K.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable.setBounds(0, 0, iAXYSYCVY, ExtensionsKt.aXYSYCVY(context2, i10));
            this.zDWsfFRp.setSpan(new Of.MY3jR(drawable), StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null) - 2, StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null) - 1, 17);
            this.zDWsfFRp.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null) + this.aXYSYCVY.getTitleOfAccount().length(), 0);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank);
            if (drawableOsx7Pl0E == null || this.aXYSYCVY.getTitleOfAccount() == null) {
                return;
            }
            Context context = this.eLbhX59K.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i10 = net.one97.paytm.moneytransfer.Gyx10a.dimen_16dp;
            int iAXYSYCVY = ExtensionsKt.aXYSYCVY(context, i10);
            Context context2 = this.eLbhX59K.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawableOsx7Pl0E.setBounds(0, 0, iAXYSYCVY, ExtensionsKt.aXYSYCVY(context2, i10));
            this.zDWsfFRp.setSpan(new Of.MY3jR(drawableOsx7Pl0E), StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null) - 2, StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null) - 1, 17);
            this.zDWsfFRp.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) this.ivfTYNl, this.aXYSYCVY.getTitleOfAccount(), 0, false, 6, (Object) null) + this.aXYSYCVY.getTitleOfAccount().length(), 0);
        }
    }

    public Jg4Z0Io9() {
        Context context = getContext();
        this.freezeInfoBackground = context != null ? Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.moneytransfer.VI3TfJlk.color_ffebef)) : null;
        this.TAG = "MTSELF";
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.moneytransfer.toself.view.Gyx10a
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                Jg4Z0Io9.s6YWl(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.startForResult = aAnYcstRegisterForActivityResult;
        this.isBannerEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.toself.view.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(Jg4Z0Io9.egPsQi(this.njNibPNp));
            }
        });
        this.isThreeDotsMenuEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.toself.view.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(Jg4Z0Io9.xUx1Ru(this.njNibPNp));
            }
        });
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult2 = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.moneytransfer.toself.view.AXWzg4r
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                Jg4Z0Io9.gqSXcI(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult2, "registerForActivityResult(...)");
        this.startForSetPinResult = aAnYcstRegisterForActivityResult2;
    }

    public static final void aIDER(Jg4Z0Io9 jg4Z0Io9, View view) {
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = jg4Z0Io9.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.q621agW(Ac.RFQ3AA8.GTM_BACK_BUTTON);
        FragmentActivity activity = jg4Z0Io9.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        jg4Z0Io9.toSelfFlowTrace = null;
    }

    public static final Unit bglEEIR(FragmentToSelfBinding fragmentToSelfBinding, Jg4Z0Io9 jg4Z0Io9, Ge.MY3jR mY3jR) {
        Object next;
        ZKBAd isBannerShown;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()];
        if (i10 == 1) {
            FrameLayout root = fragmentToSelfBinding.selfShimmerLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
            List arrayList = (List) mY3jR.eszJ2B0a();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = jg4Z0Io9.toSelfAnalyticsViewModel;
            if (toSelfAnalyticsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
                toSelfAnalyticsViewModel = null;
            }
            toSelfAnalyticsViewModel.hk3cm(arrayList.size());
            arrayList.size();
            if (arrayList.size() == 0) {
                jg4Z0Io9.oUtADv(fragmentToSelfBinding);
            } else {
                boolean zAreEqual = false;
                if (arrayList.size() == 1) {
                    jg4Z0Io9.r3XKhbvb(fragmentToSelfBinding, (Nf.AAnYcst) arrayList.get(0));
                } else {
                    LinearLayout listHolder = fragmentToSelfBinding.listHolder;
                    Intrinsics.checkNotNullExpressionValue(listHolder, "listHolder");
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(listHolder);
                    TextView textView = fragmentToSelfBinding.tvPageName;
                    Context context = jg4Z0Io9.getContext();
                    textView.setText(context != null ? context.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_self_transfer_title_v2) : null);
                    TextView emptyLayoutTitle = fragmentToSelfBinding.emptyLayoutTitle;
                    Intrinsics.checkNotNullExpressionValue(emptyLayoutTitle, "emptyLayoutTitle");
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(emptyLayoutTitle);
                    PaytmButtonV3 btnAddBank = fragmentToSelfBinding.btnAddBank;
                    Intrinsics.checkNotNullExpressionValue(btnAddBank, "btnAddBank");
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(btnAddBank);
                    ImageView emptyImageView = fragmentToSelfBinding.emptyImageView;
                    Intrinsics.checkNotNullExpressionValue(emptyImageView, "emptyImageView");
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(emptyImageView);
                    jg4Z0Io9.noOfBankAccounts = arrayList.size();
                    net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = jg4Z0Io9.toSelfadapter;
                    if (rfq3aa8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
                        rfq3aa8 = null;
                    }
                    rfq3aa8.c1pvtY(arrayList);
                    SharedSFBannerViewModel sharedSFBannerViewModel = jg4Z0Io9.bannerSharedViewModel;
                    if (sharedSFBannerViewModel != null && (isBannerShown = sharedSFBannerViewModel.getIsBannerShown()) != null) {
                        zAreEqual = Intrinsics.areEqual(isBannerShown.getValue(), Boolean.TRUE);
                    }
                    jg4Z0Io9.vpxfL5(zAreEqual);
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((Nf.AAnYcst) next).getType() != 4);
                    Nf.AAnYcst aAnYcst = (Nf.AAnYcst) next;
                    if (aAnYcst != null) {
                        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel2 = jg4Z0Io9.toSelfAnalyticsViewModel;
                        if (toSelfAnalyticsViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
                            toSelfAnalyticsViewModel2 = null;
                        }
                        Nf.MY3jR liteItem = aAnYcst.getLiteItem();
                        Ae.AAnYcst.N1vNRFSd toSelfUpiLiteState = liteItem != null ? liteItem.getToSelfUpiLiteState() : null;
                        Nf.MY3jR liteItem2 = aAnYcst.getLiteItem();
                        toSelfAnalyticsViewModel2.vY04b(toSelfUpiLiteState, liteItem2 != null ? liteItem2.getLiteBalanceString() : null);
                    }
                }
            }
        } else if (i10 == 2) {
            jg4Z0Io9.iQdQxA(fragmentToSelfBinding);
            FrameLayout root2 = fragmentToSelfBinding.selfShimmerLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root2);
        } else if (i10 == 3) {
            jg4Z0Io9.ii763sXT(fragmentToSelfBinding);
        }
        return Unit.INSTANCE;
    }

    public static final HTDmd eeNMl(View v10, HTDmd insets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = insets.osx7Pl0E(HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = insets.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E2, "getInsets(...)");
        int iMax = Math.max(n1vNRFSdOsx7Pl0E.zDWsfFRp, n1vNRFSdOsx7Pl0E2.zDWsfFRp);
        v10.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, iMax);
        return insets;
    }

    public static final boolean egPsQi(Jg4Z0Io9 jg4Z0Io9) {
        return jg4Z0Io9.b2Rm3GCi(UhFXwfhx.pOWyalWZ.qLLw0g());
    }

    public static final void gPR8wSDL(Jg4Z0Io9 jg4Z0Io9, View view) {
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = jg4Z0Io9.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.vZ7b2();
        SFFragment sFFragment = jg4Z0Io9.sfFragment;
        if (sFFragment == null || sFFragment == null) {
            return;
        }
        sFFragment.showMenuItems();
    }

    public static final void gqSXcI(Jg4Z0Io9 jg4Z0Io9, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            jg4Z0Io9.rVUZ0kT();
        }
    }

    public static final p023ak.AAnYcst hTBFqFPh() {
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        return new ak.AAnYcst.MY3jR(new BankLinkingMetaData(mY3jR.q1ORKN().k5jtefQd(), mY3jR.q1ORKN().oTNo2(), "TO_SELF", "upi_settings_lap_heading", "upi_settings_lap_subheading", false, 32, null));
    }

    private final void jMuFaJ(String customMessage, String flow) {
        Context context = getContext();
        if (context != null) {
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(SvaBAkIt.aXYSYCVY.eLbhX59K(), context, customMessage, "mt_to_self", flow, null, 16, null);
        }
    }

    public static final Unit k5jtefQd(Jg4Z0Io9 jg4Z0Io9, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            ToSelfViewModel toSelfViewModel = jg4Z0Io9.toSelfViewModel;
            ToSelfViewModel toSelfViewModel2 = null;
            if (toSelfViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                toSelfViewModel = null;
            }
            toSelfViewModel.mO2eijT(((p023ak.MY3jR) ((GMtmhHQ.AAnYcst) it2).eLbhX59K()).qLLw0g());
            ToSelfViewModel toSelfViewModel3 = jg4Z0Io9.toSelfViewModel;
            if (toSelfViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                toSelfViewModel3 = null;
            }
            if (toSelfViewModel3.getIsUpiUser()) {
                FragmentActivity activity = jg4Z0Io9.getActivity();
                if (activity != null) {
                    ToSelfViewModel toSelfViewModel4 = jg4Z0Io9.toSelfViewModel;
                    if (toSelfViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                    } else {
                        toSelfViewModel2 = toSelfViewModel4;
                    }
                    toSelfViewModel2.vY04b(activity, jg4Z0Io9.zHXKq7());
                }
            } else {
                FragmentToSelfBinding fragmentToSelfBinding = jg4Z0Io9.binding;
                if (fragmentToSelfBinding != null) {
                    jg4Z0Io9.oUtADv(fragmentToSelfBinding);
                }
            }
        } else {
            FragmentToSelfBinding fragmentToSelfBinding2 = jg4Z0Io9.binding;
            if (fragmentToSelfBinding2 != null) {
                jg4Z0Io9.oUtADv(fragmentToSelfBinding2);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void kNsovV(Jg4Z0Io9 jg4Z0Io9, View view) {
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = jg4Z0Io9.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.pRC4y();
        QChIE25g.zDWsfFRp().ivfTYNl().egsKh(jg4Z0Io9.getActivity(), "paytmmp://cst_flow?featuretype=vertical_detail&verticalId=5");
    }

    public static /* synthetic */ boolean l67YuttP(Jg4Z0Io9 jg4Z0Io9, JSONObject jSONObject, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return jg4Z0Io9.verQq(jSONObject, str, z10);
    }

    public static final Unit l9JoL(Jg4Z0Io9 jg4Z0Io9, p023ak.MY3jR it2) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(it2, "it");
        p023ak.AAnYcst aAnYcstOZ7qYn = it2.oZ7qYn();
        if (Intrinsics.areEqual(aAnYcstOZ7qYn, ak.AAnYcst.RFQ3AA8.eszJ2B0a) || Intrinsics.areEqual(aAnYcstOZ7qYn, new ak.AAnYcst.MY3jR(null, 1, null))) {
            Wn.VVpVRy.osx7Pl0E(Wn.VVpVRy.eszJ2B0a, null, jg4Z0Io9, 35, new Function0() { // from class: net.one97.paytm.moneytransfer.toself.view.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.hTBFqFPh();
                }
            }, jg4Z0Io9.startForResult, "to_self_screen", "select_bank", 1, null);
        } else if (Intrinsics.areEqual(aAnYcstOZ7qYn, new p023ak.AAnYcst.C0276AAnYcst(false, false, false, null, 15, null)) && (activity = jg4Z0Io9.getActivity()) != null) {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.z3luKc(activity, new net.one97.paytm.pluginupi.AAnYcst("to_self_screen", "to_self_flow", "money_transfer", null, Boolean.FALSE, null, 32, null), null, null, jg4Z0Io9.startForResult);
        }
        return Unit.INSTANCE;
    }

    private final FragmentActivity oTNo2() {
        try {
            return requireActivity();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Unit qi41xwp(Jg4Z0Io9 jg4Z0Io9, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        jg4Z0Io9.vpxfL5(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final void s6YWl(Jg4Z0Io9 jg4Z0Io9, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            jg4Z0Io9.rVUZ0kT();
        }
    }

    public static final boolean xUx1Ru(Jg4Z0Io9 jg4Z0Io9) {
        return jg4Z0Io9.b2Rm3GCi(UhFXwfhx.pOWyalWZ.zPJpxWz());
    }

    public static final void yuVF0a(Jg4Z0Io9 jg4Z0Io9, View view) {
        jg4Z0Io9.cHqesYC();
        jg4Z0Io9.ag50RLn1();
    }

    private final void yx4qN1St() {
        nixfT0("registerEventSubscribers() called");
        IDClkQ0 iDClkQ0 = this.profileEventSubscriberJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.profileEventSubscriberJob = Ve.RFQ3AA8.vo5p9AUA.eszJ2B0a().osx7Pl0E(new W7Cnq5());
    }

    public final HashMap aDAs2Wj() {
        HashMap map = new HashMap();
        map.put("actionEvent", "Navigate");
        map.put("category", "ToSelf");
        map.put("screenName", "SelfAccount");
        return map;
    }

    public final void ag50RLn1() {
        Context contextDtqdTx = dtqdTx();
        if (contextDtqdTx == null) {
            nixfT0("ToSelfFragment startAddBankDeeplink() : activity is null");
            o5jRF();
            return;
        }
        String strM9CVKvQy = UhFXwfhx.pOWyalWZ.q1ORKN().m9CVKvQy();
        if (strM9CVKvQy.length() <= 0) {
            o5jRF();
            return;
        }
        GlDZha1l glDZha1l = GlDZha1l.eszJ2B0a;
        SvaBAkIt.aXYSYCVY.eLbhX59K().checkDeepLinking(contextDtqdTx, strM9CVKvQy + "&source=" + glDZha1l.jNLC3lHE() + "&srcVal=" + glDZha1l.jNLC3lHE());
    }

    public final boolean b2Rm3GCi(String gtmKey) {
        Context contextDtqdTx = dtqdTx();
        if (contextDtqdTx != null) {
            return ECK8f.eszJ2B0a.zDWsfFRp(contextDtqdTx, gtmKey);
        }
        return false;
    }

    public void bPMWP() {
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        rfq3aa8ELbhX59K.checkDeepLinking(contextRequireContext, "paytmmp://payment_bank?featuretype=bank_landing");
    }

    public final void bbm3Ae8Q() {
        FrameLayout frameLayout;
        ujRx4Hw0();
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        mY3jR.qLLw0g();
        if (ujRx4Hw0() || eLTtT()) {
            String strDJso1 = mY3jR.q1ORKN().dJso1();
            FragmentToSelfBinding fragmentToSelfBinding = this.binding;
            if (fragmentToSelfBinding == null || (frameLayout = fragmentToSelfBinding.sfFrame) == null) {
                return;
            }
            this.sfFragment = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", "paytmmp://sflandingslider?url=" + strDJso1);
            SFFragment sFFragment = this.sfFragment;
            if (sFFragment != null) {
                sFFragment.setArguments(bundle);
            }
            Je.GU39Hcg.eTQUrp(frameLayout.getId(), this.sfFragment, "sfBanner", getChildFragmentManager());
        }
    }

    public final void bnJzqfq() {
        boolean z10;
        boolean z11;
        JSONObject jSONObjectNcaY0ovd = ncaY0ovd();
        boolean z12 = false;
        if (jSONObjectNcaY0ovd != null) {
            try {
                z10 = jSONObjectNcaY0ovd.getBoolean("mt_self_transfer_show_savings_or_current_account_type_info");
            } catch (Exception unused) {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (jSONObjectNcaY0ovd != null) {
            try {
                z11 = jSONObjectNcaY0ovd.getBoolean("mt_self_transfer_show_other_bank_branch_address_info");
            } catch (Exception unused2) {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        if (jSONObjectNcaY0ovd != null) {
            try {
                z12 = jSONObjectNcaY0ovd.getBoolean("mt_self_transfer_show_account_verified_name_info");
            } catch (Exception unused3) {
            }
        }
        net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = this.toSelfadapter;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
            rfq3aa8 = null;
        }
        rfq3aa8.eTQUrp(z10, z11, z12);
    }

    public final void cHqesYC() {
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = this.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.hdY4U1I(this.noOfBankAccounts);
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public void csdTuPIG(Nf.AAnYcst bankAccount, int position) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = this.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.ueK9oLv();
        k3ZBqHt3();
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public void dUMDR3() {
        cHqesYC();
        ag50RLn1();
    }

    public final Context dtqdTx() {
        try {
            return requireContext();
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean eLTtT() {
        return ((Boolean) this.isThreeDotsMenuEnabled.getValue()).booleanValue();
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public void gGesuy64(Nf.AAnYcst bankAccount, int position) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModelIQPti = new BeneficiaryContactPaymentModel().iQPti(bankAccount, getContext() != null ? p497q7.Lx1jI.k3b39g5(getContext()) : "");
        zLvhw();
        net.one97.paytm.moneytransfer.eas.helper.LNd998w lNd998w = net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.zDWsfFRp(lNd998w, fragmentActivityRequireActivity, beneficiaryContactPaymentModelIQPti, net.one97.paytm.upi.transaction.common.models.GU39Hcg.VVpVRy.INSTANCE, UpiUtilsKT.eszJ2B0a.ceTXybVl("to_self", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "to_self"), new Pair("event_label4", "p2p::self"))), null, false, 48, null);
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = this.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        String titleOfAccount = bankAccount.getTitleOfAccount();
        toSelfAnalyticsViewModel.i8UtiT(titleOfAccount != null ? titleOfAccount : "", position);
    }

    public final void hKDYFgjB(String featureType) {
        Intent intent = new Intent(getContext(), (Class<?>) ToSelfActivity.class);
        DeepLinkData deepLinkData = new DeepLinkData();
        deepLinkData.setMFeatureType(featureType);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        startActivity(intent);
    }

    public final void hYBrF() {
        ImageView imageView;
        eLTtT();
        UhFXwfhx.pOWyalWZ.zPJpxWz();
        FragmentToSelfBinding fragmentToSelfBinding = this.binding;
        if (fragmentToSelfBinding == null || (imageView = fragmentToSelfBinding.menuButton) == null) {
            return;
        }
        if (eLTtT()) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(imageView);
        } else {
            p331ko.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
        }
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public kotlinx.coroutines.ZTkvew3 hdY4U1I() {
        try {
            return kotlinx.coroutines.Lx1jI.aXYSYCVY(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new RFQ3AA8(null), 2, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void hmKWj3(final FragmentToSelfBinding binding) {
        ZKBAd isBannerShown;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.toSelfViewModel = (ToSelfViewModel) new KpPYc30(fragmentActivityRequireActivity, wfoNLtWI()).eszJ2B0a(ToSelfViewModel.class);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.bannerSharedViewModel = (SharedSFBannerViewModel) new KpPYc30(activity).eszJ2B0a(SharedSFBannerViewModel.class);
        }
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = (ToSelfAnalyticsViewModel) new KpPYc30(this).eszJ2B0a(ToSelfAnalyticsViewModel.class);
        this.toSelfAnalyticsViewModel = toSelfAnalyticsViewModel;
        ToSelfViewModel toSelfViewModel = null;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.setCategory(Eu8HaRy.eszJ2B0a.f4bPf());
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel2 = this.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel2 = null;
        }
        toSelfAnalyticsViewModel2.setScreenName(GlDZha1l.eszJ2B0a.bzHsCEa());
        rVUZ0kT();
        ToSelfViewModel toSelfViewModel2 = this.toSelfViewModel;
        if (toSelfViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
        } else {
            toSelfViewModel = toSelfViewModel2;
        }
        toSelfViewModel.getBankUiModelList().observe(getViewLifecycleOwner(), new GU39Hcg(new Function1() { // from class: net.one97.paytm.moneytransfer.toself.view.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Jg4Z0Io9.bglEEIR(binding, this, (Ge.MY3jR) obj);
            }
        }));
        SharedSFBannerViewModel sharedSFBannerViewModel = this.bannerSharedViewModel;
        if (sharedSFBannerViewModel == null || (isBannerShown = sharedSFBannerViewModel.getIsBannerShown()) == null) {
            return;
        }
        isBannerShown.observe(getViewLifecycleOwner(), new GU39Hcg(new Function1() { // from class: net.one97.paytm.moneytransfer.toself.view.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Jg4Z0Io9.qi41xwp(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public void hob1ko(Nf.AAnYcst bankAccount, int position) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = this.toSelfAnalyticsViewModel;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        toSelfAnalyticsViewModel.n40GqHTQ();
        k3ZBqHt3();
    }

    public final void iQdQxA(FragmentToSelfBinding binding) {
        LinearLayout listHolder = binding.listHolder;
        Intrinsics.checkNotNullExpressionValue(listHolder, "listHolder");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(listHolder);
        TextView emptyLayoutTitle = binding.emptyLayoutTitle;
        Intrinsics.checkNotNullExpressionValue(emptyLayoutTitle, "emptyLayoutTitle");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(emptyLayoutTitle);
        ImageView emptyImageView = binding.emptyImageView;
        Intrinsics.checkNotNullExpressionValue(emptyImageView, "emptyImageView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(emptyImageView);
        binding.emptyLayoutTitle.setText(net.one97.paytm.moneytransfer.XR9Xco.mt_fetch_account_details_error);
    }

    public final void ii763sXT(FragmentToSelfBinding binding) {
        LinearLayout listHolder = binding.listHolder;
        Intrinsics.checkNotNullExpressionValue(listHolder, "listHolder");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(listHolder);
        TextView emptyLayoutTitle = binding.emptyLayoutTitle;
        Intrinsics.checkNotNullExpressionValue(emptyLayoutTitle, "emptyLayoutTitle");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(emptyLayoutTitle);
        ImageView emptyImageView = binding.emptyImageView;
        Intrinsics.checkNotNullExpressionValue(emptyImageView, "emptyImageView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(emptyImageView);
        PaytmButtonV3 btnAddBank = binding.btnAddBank;
        Intrinsics.checkNotNullExpressionValue(btnAddBank, "btnAddBank");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(btnAddBank);
        FrameLayout root = binding.selfShimmerLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public void jpIDt(Nf.AAnYcst bankAccount, int position) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        String accRefId = bankAccount.getAccRefId();
        if (accRefId == null || StringsKt.isBlank(accRefId)) {
            return;
        }
        this.selectedBankAccountAccRefId = accRefId;
        net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        gU39Hcg.oZ7qYn(accRefId, activity, 0, zHXKq7(), new LNd998w(position, bankAccount));
        ToSelfAnalyticsViewModel toSelfAnalyticsViewModel = this.toSelfAnalyticsViewModel;
        String str = null;
        if (toSelfAnalyticsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfAnalyticsViewModel");
            toSelfAnalyticsViewModel = null;
        }
        String str2 = this.selectedBankAccountAccRefId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBankAccountAccRefId");
        } else {
            str = str2;
        }
        toSelfAnalyticsViewModel.mdZSo(str, position);
    }

    public final void k3ZBqHt3() {
        this.refreshRequired = true;
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        rfq3aa8ELbhX59K.checkDeepLinking(contextRequireContext, UhFXwfhx.pOWyalWZ.q1ORKN().sKXAQ1t());
    }

    public final void lJbmTkk() {
        net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = this.toSelfadapter;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
            rfq3aa8 = null;
        }
        Context context = getContext();
        rfq3aa8.wtGiK9b(context != null ? Integer.valueOf(Yc.XbU7b.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.moneytransfer.U080F.backgroundNegativeWeak, getResources().getColor(net.one97.paytm.moneytransfer.VI3TfJlk.ultra_background_negative_weak))) : null, this.allowFlowToEas, this.gtmShowCreditFreeze);
    }

    public final void nXpFZpm(RecyclerView selfAccountList) {
        net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = new net.one97.paytm.moneytransfer.toself.view.RFQ3AA8(CollectionsKt.emptyList(), this);
        this.toSelfadapter = rfq3aa8;
        selfAccountList.setAdapter(rfq3aa8);
        selfAccountList.setLayoutManager(new LinearLayoutManager(requireContext()));
        bnJzqfq();
        lJbmTkk();
        net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa9 = this.toSelfadapter;
        if (rfq3aa9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
            rfq3aa9 = null;
        }
        rfq3aa9.eImdmIyv();
    }

    public final JSONObject ncaY0ovd() {
        try {
            Object objNextValue = new JSONTokener(StringsKt.replace$default(StringsKt.replace$default(UhFXwfhx.pOWyalWZ.q1ORKN().mmRtg(), "\\", "", false, 4, (Object) null), "\n", "", false, 4, (Object) null)).nextValue();
            Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objNextValue;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            jMuFaJ(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, "json_parsing_crash");
            return null;
        }
    }

    public final void o5jRF() {
        if (p497q7.LNd998w.dhljW(getContext())) {
            Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, null, this, new Function1() { // from class: net.one97.paytm.moneytransfer.toself.view.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Jg4Z0Io9.l9JoL(this.njNibPNp, (p023ak.MY3jR) obj);
                }
            }, 1, null);
        } else {
            Je.GU39Hcg.gA0EO(getActivity());
        }
    }

    public final void oUtADv(FragmentToSelfBinding binding) {
        LinearLayout listHolder = binding.listHolder;
        Intrinsics.checkNotNullExpressionValue(listHolder, "listHolder");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(listHolder);
        TextView textView = binding.tvPageName;
        Context context = getContext();
        textView.setText(context != null ? context.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_self_transfer_title_v2) : null);
        TextView emptyLayoutTitle = binding.emptyLayoutTitle;
        Intrinsics.checkNotNullExpressionValue(emptyLayoutTitle, "emptyLayoutTitle");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(emptyLayoutTitle);
        binding.emptyLayoutTitle.setText(net.one97.paytm.moneytransfer.XR9Xco.mt_self_no_bank_linked);
        ImageView emptyImageView = binding.emptyImageView;
        Intrinsics.checkNotNullExpressionValue(emptyImageView, "emptyImageView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(emptyImageView);
        PaytmButtonV3 btnAddBank = binding.btnAddBank;
        Intrinsics.checkNotNullExpressionValue(btnAddBank, "btnAddBank");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(btnAddBank);
        binding.btnAddBank.setText(binding.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_add_bank_account));
        FrameLayout root = binding.selfShimmerLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentActivity activity;
        FragmentActivity activity2;
        FragmentActivity activity3;
        FragmentActivity activity4;
        super.onActivityResult(requestCode, resultCode, data);
        Unit unit = Unit.INSTANCE;
        Objects.toString(data);
        if (requestCode == this.ADD_NEW_BANK_DEVICE_BINDING_REQ_CODE && resultCode == -1) {
            ag50RLn1();
            return;
        }
        ToSelfViewModel toSelfViewModel = null;
        ToSelfViewModel toSelfViewModel2 = null;
        net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa8 = null;
        ToSelfViewModel toSelfViewModel3 = null;
        ToSelfViewModel toSelfViewModel4 = null;
        ToSelfViewModel toSelfViewModel5 = null;
        ToSelfViewModel toSelfViewModel6 = null;
        if (requestCode == 34 && resultCode == -1) {
            FragmentActivity activity5 = getActivity();
            if (activity5 != null) {
                ToSelfViewModel toSelfViewModel7 = this.toSelfViewModel;
                if (toSelfViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                } else {
                    toSelfViewModel2 = toSelfViewModel7;
                }
                toSelfViewModel2.vY04b(activity5, zHXKq7());
                return;
            }
            return;
        }
        if (requestCode == 7231 && resultCode == -1) {
            Intrinsics.checkNotNull(data);
            String stringExtra = data.getStringExtra("action");
            if (Intrinsics.areEqual(stringExtra, "link_accounr")) {
                if (p497q7.LNd998w.dhljW(getContext())) {
                    UpiPluginBankLAPActivity.Companion.osx7Pl0E(UpiPluginBankLAPActivity.INSTANCE, this, 31, "to_self_screen", null, null, false, null, false, false, false, null, 2040, null);
                    return;
                } else {
                    Je.GU39Hcg.gA0EO(getActivity());
                    return;
                }
            }
            if (Intrinsics.areEqual(stringExtra, "finish_calling")) {
                FragmentActivity activity6 = getActivity();
                if (activity6 != null) {
                    activity6.finish();
                    return;
                }
                return;
            }
            Serializable serializableExtra = data.getSerializableExtra("bank_account");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.String");
            String str = (String) serializableExtra;
            net.one97.paytm.moneytransfer.toself.view.RFQ3AA8 rfq3aa9 = this.toSelfadapter;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toSelfadapter");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            rfq3aa8.mK94T(str);
            return;
        }
        if (requestCode == 10 && resultCode == -1) {
            rVUZ0kT();
            return;
        }
        if (requestCode == 113 && resultCode == -1) {
            FragmentActivity activity7 = getActivity();
            if (activity7 != null) {
                activity7.finish();
                return;
            }
            return;
        }
        if (requestCode == this.ADD_BANK_REQUEST_CODE && resultCode == -1) {
            hKDYFgjB("money_transfer_self");
            return;
        }
        if (requestCode == this.LINK_BANK_ACCOUNT_REQUEST_CODE && resultCode == -1) {
            if (data != null) {
                if (Intrinsics.areEqual(data.getStringExtra("result"), "action_link_account")) {
                    bPMWP();
                    return;
                }
                if ((Intrinsics.areEqual(data.getStringExtra("result"), "back") || Intrinsics.areEqual(data.getStringExtra("result"), "skip") || Intrinsics.areEqual(data.getStringExtra("result"), "success")) && (activity4 = getActivity()) != null) {
                    ToSelfViewModel toSelfViewModel8 = this.toSelfViewModel;
                    if (toSelfViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                    } else {
                        toSelfViewModel3 = toSelfViewModel8;
                    }
                    toSelfViewModel3.vY04b(activity4, zHXKq7());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 1213 && resultCode == -1) {
            if (!(data != null ? data.getBooleanExtra("close_activity", false) : false) || (activity3 = getActivity()) == null) {
                return;
            }
            activity3.finish();
            return;
        }
        if (requestCode == 352 && resultCode == -1) {
            FragmentActivity activity8 = getActivity();
            if (activity8 != null) {
                ToSelfViewModel toSelfViewModel9 = this.toSelfViewModel;
                if (toSelfViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                } else {
                    toSelfViewModel4 = toSelfViewModel9;
                }
                toSelfViewModel4.vY04b(activity8, zHXKq7());
                return;
            }
            return;
        }
        if (requestCode == this.FETCH_PROFILE_REQUEST_CODE && resultCode == -1) {
            FragmentActivity activity9 = getActivity();
            if (activity9 != null) {
                ToSelfViewModel toSelfViewModel10 = this.toSelfViewModel;
                if (toSelfViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                } else {
                    toSelfViewModel5 = toSelfViewModel10;
                }
                toSelfViewModel5.vY04b(activity9, zHXKq7());
                return;
            }
            return;
        }
        if (requestCode != 35 || resultCode != -1) {
            if (requestCode == this.UPI_REACTIVATION_REQUEST_CODE && resultCode == -1 && (activity = getActivity()) != null) {
                ToSelfViewModel toSelfViewModel11 = this.toSelfViewModel;
                if (toSelfViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
                } else {
                    toSelfViewModel = toSelfViewModel11;
                }
                toSelfViewModel.vY04b(activity, zHXKq7());
                return;
            }
            return;
        }
        if (data == null || Intrinsics.areEqual(data.getStringExtra("result"), "failure") || Intrinsics.areEqual(data.getStringExtra("result"), "skip") || Intrinsics.areEqual(data.getStringExtra("result"), "back") || (activity2 = getActivity()) == null) {
            return;
        }
        ToSelfViewModel toSelfViewModel12 = this.toSelfViewModel;
        if (toSelfViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toSelfViewModel");
        } else {
            toSelfViewModel6 = toSelfViewModel12;
        }
        toSelfViewModel6.vY04b(activity2, zHXKq7());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Je.LNd998w.aXYSYCVY().eLbhX59K(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.fragment_to_self, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        IDClkQ0 iDClkQ0 = this.profileEventSubscriberJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.refreshRequired) {
            rVUZ0kT();
            this.refreshRequired = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TextView textView;
        PaytmButtonV3 paytmButtonV3;
        ImageView imageView;
        TextView textView2;
        TextView textView3;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        B7egvu.oG3PNj(view, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.moneytransfer.toself.view.GU39Hcg
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view2, HTDmd hTDmd) {
                return Jg4Z0Io9.eeNMl(view2, hTDmd);
            }
        });
        FragmentActivity fragmentActivityOTNo2 = oTNo2();
        if (fragmentActivityOTNo2 != null) {
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(fragmentActivityOTNo2);
        }
        pI1P8L2();
        this.binding = FragmentToSelfBinding.bind(view);
        bbm3Ae8Q();
        qCGxj();
        FragmentToSelfBinding fragmentToSelfBinding = this.binding;
        if (fragmentToSelfBinding != null) {
            hmKWj3(fragmentToSelfBinding);
            RecyclerView selfAccountList = fragmentToSelfBinding.selfAccountList;
            Intrinsics.checkNotNullExpressionValue(selfAccountList, "selfAccountList");
            nXpFZpm(selfAccountList);
        }
        yCg4C59z();
        yx4qN1St();
        FragmentToSelfBinding fragmentToSelfBinding2 = this.binding;
        if (fragmentToSelfBinding2 != null && (imageView2 = fragmentToSelfBinding2.menuButton) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Jg4Z0Io9.gPR8wSDL(this.njNibPNp, view2);
                }
            });
        }
        if (UhFXwfhx.pOWyalWZ.q1ORKN().bPMWP()) {
            FragmentToSelfBinding fragmentToSelfBinding3 = this.binding;
            if (fragmentToSelfBinding3 != null && (textView3 = fragmentToSelfBinding3.helpButton) != null) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(textView3);
            }
        } else {
            FragmentToSelfBinding fragmentToSelfBinding4 = this.binding;
            if (fragmentToSelfBinding4 != null && (textView = fragmentToSelfBinding4.helpButton) != null) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(textView);
            }
        }
        FragmentToSelfBinding fragmentToSelfBinding5 = this.binding;
        if (fragmentToSelfBinding5 != null && (textView2 = fragmentToSelfBinding5.helpButton) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Jg4Z0Io9.kNsovV(this.njNibPNp, view2);
                }
            });
        }
        FragmentToSelfBinding fragmentToSelfBinding6 = this.binding;
        if (fragmentToSelfBinding6 != null && (imageView = fragmentToSelfBinding6.backButton) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Jg4Z0Io9.aIDER(this.njNibPNp, view2);
                }
            });
        }
        FragmentToSelfBinding fragmentToSelfBinding7 = this.binding;
        if (fragmentToSelfBinding7 != null && (paytmButtonV3 = fragmentToSelfBinding7.btnAddBank) != null) {
            paytmButtonV3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Jg4Z0Io9.yuVF0a(this.njNibPNp, view2);
                }
            });
        }
        UpiUtilsKT.zDWsfFRp(getActivity(), "to_self");
        net.one97.paytm.upi.common.util.U080F u080f = net.one97.paytm.upi.common.util.U080F.eszJ2B0a;
        FragmentToSelfBinding fragmentToSelfBinding8 = this.binding;
        O0DWnU o0DWnU = fragmentToSelfBinding8 != null ? fragmentToSelfBinding8.logoContainer : null;
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        u080f.qLLw0g(o0DWnU, "to_self", zBooleanValue, contextRequireContext);
    }

    public final void pI1P8L2() {
        Pj.AAnYcst aAnYcst = new Pj.AAnYcst(aDAs2Wj(), "self");
        this.toSelfFlowTrace = aAnYcst;
        aAnYcst.startTrace();
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public androidx.lifecycle.O5Z56VT6 pnM8H() {
        return IMpOqqn.eszJ2B0a(this);
    }

    public final void qCGxj() {
        String string;
        Integer num;
        JSONObject jSONObjectY2LsG = y2LsG();
        this.allowPPBLFetchBalance = l67YuttP(this, jSONObjectY2LsG, "mt_to_self_ppbl_enable_automatic_fetch_balance", false, 4, null);
        this.getPPBLfromCasa = l67YuttP(this, jSONObjectY2LsG, "mt_to_self_get_ppbl_from_casa", false, 4, null);
        this.allowFlowToEas = l67YuttP(this, jSONObjectY2LsG, "mt_to_self_proceed_to_eas", false, 4, null);
        this.gtmShowCreditFreeze = verQq(jSONObjectY2LsG, "mt_to_self_show_freeze_banner", false);
        Integer numValueOf = null;
        if (jSONObjectY2LsG != null) {
            try {
                string = jSONObjectY2LsG.getString("mt_to_self_freeze_info_background");
            } catch (Exception unused) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(string));
            } catch (Exception unused2) {
                num = this.freezeInfoBackground;
            }
        }
        num = numValueOf;
        this.freezeInfoBackground = num;
    }

    public final void r3XKhbvb(FragmentToSelfBinding binding, Nf.AAnYcst bank) {
        int i10;
        int i11;
        Object obj;
        int i12;
        boolean z10;
        StyleSpan styleSpan;
        LinearLayout listHolder = binding.listHolder;
        Intrinsics.checkNotNullExpressionValue(listHolder, "listHolder");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(listHolder);
        TextView textView = binding.tvPageName;
        Context context = getContext();
        textView.setText(context != null ? context.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_self_transfer_title_v2) : null);
        TextView emptyLayoutTitle = binding.emptyLayoutTitle;
        Intrinsics.checkNotNullExpressionValue(emptyLayoutTitle, "emptyLayoutTitle");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(emptyLayoutTitle);
        String string = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_self_one_bank_linked, "  " + bank.getTitleOfAccount());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        p078cf.GU39Hcg gU39Hcg = p078cf.GU39Hcg.eszJ2B0a;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String ifsc = bank.getIfsc();
        if (ifsc == null || ifsc.length() == 0) {
            i10 = 0;
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank);
            if (drawableOsx7Pl0E != null && bank.getTitleOfAccount() != null) {
                Context context3 = binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int i13 = net.one97.paytm.moneytransfer.Gyx10a.dimen_16dp;
                int iAXYSYCVY = ExtensionsKt.aXYSYCVY(context3, i13);
                Context context4 = binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                drawableOsx7Pl0E.setBounds(0, 0, iAXYSYCVY, ExtensionsKt.aXYSYCVY(context4, i13));
                i11 = 6;
                obj = null;
                i12 = 0;
                z10 = false;
                spannableString.setSpan(new Of.MY3jR(drawableOsx7Pl0E), StringsKt.indexOf$default((CharSequence) string, bank.getTitleOfAccount(), 0, false, 6, (Object) null) - 2, StringsKt.indexOf$default((CharSequence) string, bank.getTitleOfAccount(), 0, false, 6, (Object) null) - 1, 17);
                styleSpan = new StyleSpan(1);
                spannableString.setSpan(styleSpan, StringsKt.indexOf$default(string, bank.getTitleOfAccount(), i12, z10, i11, obj), StringsKt.indexOf$default(string, bank.getTitleOfAccount(), i12, z10, i11, obj) + bank.getTitleOfAccount().length(), i10);
            }
        } else if (StringsKt.contains$default((CharSequence) ifsc, (CharSequence) "ICIC", false, 2, (Object) null)) {
            Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, net.one97.paytm.moneytransfer.NUIvmoc.icici_bank_logo);
            if (drawableOsx7Pl0E2 != null && bank.getTitleOfAccount() != null) {
                Context context5 = binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                int i14 = net.one97.paytm.moneytransfer.Gyx10a.dimen_16dp;
                int iAXYSYCVY2 = ExtensionsKt.aXYSYCVY(context5, i14);
                Context context6 = binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                drawableOsx7Pl0E2.setBounds(0, 0, iAXYSYCVY2, ExtensionsKt.aXYSYCVY(context6, i14));
                Of.MY3jR mY3jR = new Of.MY3jR(drawableOsx7Pl0E2);
                i10 = 0;
                i11 = 6;
                obj = null;
                i12 = 0;
                z10 = false;
                spannableString.setSpan(mY3jR, StringsKt.indexOf$default((CharSequence) string, bank.getTitleOfAccount(), 0, false, 6, (Object) null) - 2, StringsKt.indexOf$default((CharSequence) string, bank.getTitleOfAccount(), 0, false, 6, (Object) null) - 1, 17);
                styleSpan = new StyleSpan(1);
                spannableString.setSpan(styleSpan, StringsKt.indexOf$default(string, bank.getTitleOfAccount(), i12, z10, i11, obj), StringsKt.indexOf$default(string, bank.getTitleOfAccount(), i12, z10, i11, obj) + bank.getTitleOfAccount().length(), i10);
            }
        } else if (StringsKt.equals(ifsc, "UPI", true)) {
            Drawable drawableOsx7Pl0E3 = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, net.one97.paytm.moneytransfer.NUIvmoc.ic_bhim);
            if (drawableOsx7Pl0E3 != null && bank.getTitleOfAccount() != null) {
                Context context7 = binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                int i15 = net.one97.paytm.moneytransfer.Gyx10a.dimen_16dp;
                int iAXYSYCVY3 = ExtensionsKt.aXYSYCVY(context7, i15);
                Context context8 = binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                drawableOsx7Pl0E3.setBounds(0, 0, iAXYSYCVY3, ExtensionsKt.aXYSYCVY(context8, i15));
                Of.MY3jR mY3jR2 = new Of.MY3jR(drawableOsx7Pl0E3);
                i10 = 0;
                i11 = 6;
                obj = null;
                i12 = 0;
                z10 = false;
                spannableString.setSpan(mY3jR2, StringsKt.indexOf$default((CharSequence) string, bank.getTitleOfAccount(), 0, false, 6, (Object) null) - 2, StringsKt.indexOf$default((CharSequence) string, bank.getTitleOfAccount(), 0, false, 6, (Object) null) - 1, 17);
                styleSpan = new StyleSpan(1);
                spannableString.setSpan(styleSpan, StringsKt.indexOf$default(string, bank.getTitleOfAccount(), i12, z10, i11, obj), StringsKt.indexOf$default(string, bank.getTitleOfAccount(), i12, z10, i11, obj) + bank.getTitleOfAccount().length(), i10);
            }
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context2);
            if (!URLUtil.isValidUrl(ifsc)) {
                ifsc = net.one97.paytm.pluginupi.common.utils.Gyx10a.uYRSwDm(context2, ifsc);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, ifsc, null, 2, null), null, new XbU7b(context2, bank, binding, spannableString, string), 1, null);
        }
        binding.emptyLayoutTitle.setText(spannableString, TextView.BufferType.SPANNABLE);
        binding.emptyLayoutTitle.setContentDescription(spannableString.toString());
        PaytmButtonV3 btnAddBank = binding.btnAddBank;
        Intrinsics.checkNotNullExpressionValue(btnAddBank, "btnAddBank");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(btnAddBank);
        binding.btnAddBank.setText(binding.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_add_new_bank_account));
        ImageView emptyImageView = binding.emptyImageView;
        Intrinsics.checkNotNullExpressionValue(emptyImageView, "emptyImageView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(emptyImageView);
    }

    public final void rVUZ0kT() {
        FrameLayout frameLayout;
        Context context = getContext();
        if (context != null) {
            FragmentToSelfBinding fragmentToSelfBinding = this.binding;
            if (fragmentToSelfBinding != null && (frameLayout = fragmentToSelfBinding.sfFrame) != null) {
                p331ko.MY3jR.eszJ2B0a.eszJ2B0a(frameLayout);
            }
            this.noOfBankAccounts = 0;
            net.one97.paytm.pluginupi.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a, context, zHXKq7(), false, new Function1() { // from class: net.one97.paytm.moneytransfer.toself.view.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Jg4Z0Io9.k5jtefQd(this.njNibPNp, (GMtmhHQ) obj);
                }
            }, 4, null);
        }
    }

    public final boolean ujRx4Hw0() {
        return ((Boolean) this.isBannerEnabled.getValue()).booleanValue();
    }

    public final boolean verQq(JSONObject jsonObj, String key, boolean defaultValue) {
        if (jsonObj != null) {
            try {
                return jsonObj.getBoolean(key);
            } catch (Exception unused) {
            }
        }
        return defaultValue;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    public final void vpxfL5(boolean bannerDataVisible) {
        boolean z10;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        if (bannerDataVisible) {
            hYBrF();
        }
        if (ujRx4Hw0() && bannerDataVisible) {
            z10 = this.noOfBankAccounts > 1;
        }
        ujRx4Hw0();
        if (z10) {
            FragmentToSelfBinding fragmentToSelfBinding = this.binding;
            if (fragmentToSelfBinding == null || (frameLayout2 = fragmentToSelfBinding.sfFrame) == null) {
                return;
            }
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(frameLayout2);
            return;
        }
        FragmentToSelfBinding fragmentToSelfBinding2 = this.binding;
        if (fragmentToSelfBinding2 == null || (frameLayout = fragmentToSelfBinding2.sfFrame) == null) {
            return;
        }
        p331ko.MY3jR.eszJ2B0a.eszJ2B0a(frameLayout);
    }

    @Override // net.one97.paytm.moneytransfer.toself.view.RFQ3AA8.InterfaceC1688RFQ3AA8
    public void vzUOf(Nf.AAnYcst bankAccount, boolean cameFromError, int position) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        String accRefId = bankAccount.getAccRefId();
        if (accRefId != null) {
            net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            gU39Hcg.nyeBEo(accRefId, activity, zHXKq7(), this.startForSetPinResult);
        }
    }

    public final Ce.N1vNRFSd wfoNLtWI() {
        Ce.N1vNRFSd n1vNRFSd = this.viewModelFactory;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final JSONObject y2LsG() {
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        mY3jR.q1ORKN().iAc5tE();
        try {
            Object objNextValue = new JSONTokener(StringsKt.replace$default(StringsKt.replace$default(mY3jR.q1ORKN().iAc5tE(), "\\", "", false, 4, (Object) null), "\n", "", false, 4, (Object) null)).nextValue();
            Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objNextValue;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            jMuFaJ(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, "json_parsing_crash");
            return null;
        }
    }

    public final void yCg4C59z() {
        net.one97.paytm.moneytransfer.databinding.N1vNRFSd n1vNRFSd;
        TextView textView;
        TextView textView2;
        FragmentToSelfBinding fragmentToSelfBinding = this.binding;
        if (fragmentToSelfBinding != null && (textView2 = fragmentToSelfBinding.cardLabel) != null) {
            Context contextDtqdTx = dtqdTx();
            textView2.setText(contextDtqdTx != null ? contextDtqdTx.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_self_transfer_subtitle) : null);
            ExtensionsKt.c1pvtY(textView2, UhFXwfhx.pOWyalWZ.q1ORKN().sxFvHXY());
        }
        FragmentToSelfBinding fragmentToSelfBinding2 = this.binding;
        if (fragmentToSelfBinding2 == null || (n1vNRFSd = fragmentToSelfBinding2.selfShimmerLayout) == null || (textView = n1vNRFSd.gmzPK) == null) {
            return;
        }
        Context contextDtqdTx2 = dtqdTx();
        textView.setText(contextDtqdTx2 != null ? contextDtqdTx2.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_self_transfer_subtitle) : null);
        ExtensionsKt.c1pvtY(textView, UhFXwfhx.pOWyalWZ.q1ORKN().sxFvHXY());
    }

    public final void ydWkWRd(boolean showWithoutReEnter, int position, Nf.AAnYcst bankAccount) {
        if (isAdded()) {
            net.one97.paytm.upi.common.util.Bv3FS.Companion companion = net.one97.paytm.upi.common.util.Bv3FS.INSTANCE;
            HicDZW hicDZW = new HicDZW(bankAccount, position);
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            companion.eszJ2B0a(hicDZW, childFragmentManager, showWithoutReEnter);
        }
    }

    public final net.one97.paytm.pluginupi.AAnYcst zHXKq7() {
        GlDZha1l glDZha1l = GlDZha1l.eszJ2B0a;
        return new net.one97.paytm.pluginupi.AAnYcst(glDZha1l.bzHsCEa(), "to_self_flow", "money_transfer", glDZha1l.bzHsCEa(), null, null, 48, null);
    }

    public final void zLvhw() {
        Pj.AAnYcst aAnYcst = this.toSelfFlowTrace;
        if (aAnYcst != null) {
            aAnYcst.stopTrace();
        }
        Pj.AAnYcst aAnYcst2 = this.toSelfFlowTrace;
        if (aAnYcst2 != null) {
            Pj.RFQ3AA8.eszJ2B0a.osx7Pl0E(aAnYcst2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zqnm7T(UpiProfileEventFluxModel model) {
        nixfT0("onProfileDataEvent() called");
        ProfileState profileState = model.getProfileState();
        String accRefId = model.getAccRefId();
        ProfileState.BankAccountAdded bankAccountAdded = profileState instanceof ProfileState.BankAccountAdded ? (ProfileState.BankAccountAdded) profileState : null;
        nixfT0("ProfileState : " + profileState + dmEsJK.yLwmp + accRefId + " \n| isBankAccountAdded : " + (bankAccountAdded != null ? Boolean.valueOf(bankAccountAdded.getValue()) : null) + ")");
        if (bankAccountAdded == null || dtqdTx() == null || !bankAccountAdded.getValue()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.eLbhX59K(), null, new N1vNRFSd(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nixfT0(String message) {
    }
}
