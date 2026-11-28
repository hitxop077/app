package net.one97.paytm.v2.features.cashbacklanding.ui;

import Jk.lHPv.dmEsJK;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.GoldCoinShareConfigStore;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.TopOfferViewModel;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
import net.one97.paytm.v2.features.scratchcard.v2.V2ScratchCardCarouselActivity;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.fragment.FJRCashbackFragmentV2;
import net.one97.paytm.vipcashback.pps.activity.V4ScratchCardCarouselActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.widget.WrapLinearLayoutManager;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPerfEntrymodel;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.PerfCustomizationListener;
import net.one97.storefront.widgets.callback.SFListener;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\t*\u0002é\u0001\b\u0007\u0018\u0000 í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006î\u0001ï\u0001ð\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u0006J\u0019\u0010/\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u0010\u001bJ\u000f\u00100\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u0010\u0006J!\u00103\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J3\u00109\u001a\u00020\u000f2\"\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020605j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u000206`7H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000fH\u0002¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u000fH\u0002¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\u000fH\u0002¢\u0006\u0004\b=\u0010\u0006J\u000f\u0010>\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010\u0006J-\u0010E\u001a\u0004\u0018\u00010\r2\u0006\u0010@\u001a\u00020?2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u00020\u000f2\b\u0010G\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\r2\b\u0010G\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u000f¢\u0006\u0004\bO\u0010\u0006J\u0015\u0010Q\u001a\u00020\u000f2\u0006\u0010P\u001a\u000201¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u000f¢\u0006\u0004\bS\u0010\u0006J\r\u0010T\u001a\u00020\u000f¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\u000fH\u0016¢\u0006\u0004\bU\u0010\u0006J\r\u0010V\u001a\u000201¢\u0006\u0004\bV\u0010WJ)\u0010\\\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u00182\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u000fH\u0016¢\u0006\u0004\b^\u0010\u0006J\r\u0010_\u001a\u00020\u000f¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\u000fH\u0016¢\u0006\u0004\b`\u0010\u0006J\u0011\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bb\u0010cJ\u0015\u0010f\u001a\b\u0012\u0004\u0012\u00020e0dH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u0018H\u0016¢\u0006\u0004\bi\u0010\u001bJ\u000f\u0010j\u001a\u00020\u000fH\u0016¢\u0006\u0004\bj\u0010\u0006J%\u0010n\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020\u00182\f\u0010m\u001a\b\u0012\u0004\u0012\u00020l0dH\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u0018H\u0016¢\u0006\u0004\bp\u0010\u001bJ!\u0010r\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u00182\b\u0010q\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\br\u0010sJ%\u0010v\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020e2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020e0dH\u0016¢\u0006\u0004\bv\u0010wJ/\u0010v\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020e2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020e0d2\b\u0010y\u001a\u0004\u0018\u00010xH\u0016¢\u0006\u0004\bv\u0010zJd\u0010\u0083\u0001\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010|\u001a\u0004\u0018\u00010{2\b\u0010}\u001a\u0004\u0018\u00010{2\u001b\u0010\u0080\u0001\u001a\u0016\u0012\u0004\u0012\u00020{\u0018\u00010~j\n\u0012\u0004\u0012\u00020{\u0018\u0001`\u007f2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010{2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0095\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0098\u0001\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010 \u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R,\u0010¨\u0001\u001a\u0005\u0018\u00010¡\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R,\u0010°\u0001\u001a\u0005\u0018\u00010©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010¸\u0001\u001a\u00030±\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R=\u0010¿\u0001\u001a\u0016\u0012\u0004\u0012\u00020{\u0018\u00010~j\n\u0012\u0004\u0012\u00020{\u0018\u0001`\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010Ç\u0001\u001a\u00030À\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R'\u0010Ë\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÈ\u0001\u0010\u0094\u0001\u001a\u0005\bÉ\u0001\u0010W\"\u0005\bÊ\u0001\u0010RR(\u0010Ñ\u0001\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0005\bÐ\u0001\u0010\u001eR*\u0010Ù\u0001\u001a\u00030Ò\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b×\u0001\u0010Ø\u0001R\u0017\u0010Ü\u0001\u001a\u00020{8\u0002X\u0082D¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0017\u0010Þ\u0001\u001a\u00020{8\u0002X\u0082D¢\u0006\b\n\u0006\bÝ\u0001\u0010Û\u0001R\u0019\u0010á\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R,\u0010è\u0001\u001a\u0012\u0012\r\u0012\u000b ã\u0001*\u0004\u0018\u00010Z0Z0â\u00018\u0006¢\u0006\u0010\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010ì\u0001\u001a\u00030é\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001¨\u0006ñ\u0001"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/ui/SFMiYa;", "Lsd/HicDZW;", "Lnet/one97/storefront/widgets/callback/SFListener;", "Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "manager", "Landroid/view/View;", "preInflateView", "", "aDAs2Wj", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Landroid/view/View;)V", "dtqdTx", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/Context;)V", "initAdapter", "yuVF0a", "(Landroid/content/Context;)V", "awwDYus", "", "surface4", "nZA6mbkU", "(I)V", "shimmerRoot", "eYV4OT", "(Landroid/view/View;)V", SFConstants.VIEW, "color", "zLvhw", "(Landroid/view/View;I)V", "titleColor", "messageColor", "sxFvHXY", "(III)V", "xdu68", "b2Rm3GCi", "y2LsG", "l67YuttP", "zqnm7T", "nixfT0", "zHXKq7", "position", "egPsQi", "kNsovV", "", "isFromObserver", "k5jtefQd", "(Landroidx/appcompat/app/AppCompatActivity;Z)V", "Ljava/util/LinkedHashMap;", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "sfWidgets", "handleNonRVWidgets", "(Ljava/util/LinkedHashMap;)V", "r3XKhbvb", "l9JoL", "hTBFqFPh", "aIDER", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceSstoreFrontAdaptertate", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "getPreLayoutManager", "()Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "bbm3Ae8Q", "isInternetError", "eeNMl", "(Z)V", "gOqrBax", "hKDYFgjB", "onResume", "onBackPressed", "()Z", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "cHqesYC", "onDestroy", "Landroidx/recyclerview/widget/RecyclerView;", "getAttachedRV", "()Landroidx/recyclerview/widget/RecyclerView;", "", "", "getModelList", "()Ljava/util/List;", "pos", "notifyModelChanged", "notifyModelListChanged", "positionStart", "Lnet/one97/storefront/modal/sfcommon/View;", "payload", "notifyModelRangeInserted", "(ILjava/util/List;)V", "notifyModelRemoved", "model", "notifyModelRemovedWithModel", "(ILjava/lang/Object;)V", "oldObj", "newObj", "performModelReplaceWithList", "(Ljava/lang/Object;Ljava/util/List;)V", "Ljava/lang/Runnable;", "callback", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Runnable;)V", "", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "vo5p9AUA", "Landroid/content/Context;", "mContext", "Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "gmzPK", "Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "scratchCardViewModel", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/IMpOqqn;", "zYD7SXW6", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/IMpOqqn;", "storeFrontAdapter", "xINpNt2d", "I", "topPadding", "fdmP9GD", "Z", "isScratchCardScratched", "vskcqLTQ", "Landroidx/recyclerview/widget/RecyclerView;", "storefrontList", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "pz7TsV", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "swipeRefresh", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "dNE3s", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmer", "Lnet/one97/storefront/client/SFContainer;", "i2VlO", "Lnet/one97/storefront/client/SFContainer;", "getSfInstance", "()Lnet/one97/storefront/client/SFContainer;", "setSfInstance", "(Lnet/one97/storefront/client/SFContainer;)V", "sfInstance", "Lnet/one97/storefront/client/SFContainerModel;", "zigsCJW", "Lnet/one97/storefront/client/SFContainerModel;", "getSfcontainerModel", "()Lnet/one97/storefront/client/SFContainerModel;", "setSfcontainerModel", "(Lnet/one97/storefront/client/SFContainerModel;)V", "sfcontainerModel", "Lnet/one97/storefront/widgets/callback/CustomAction;", "ca3iT", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "customAction", "bBHqyf", "Ljava/util/ArrayList;", "verQq", "()Ljava/util/ArrayList;", "setRefreshStateWidgetList", "(Ljava/util/ArrayList;)V", "refreshStateWidgetList", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "xnFvJEz", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "getPreInflateGAListener", "()Lnet/one97/storefront/common/StoreFrontGAHandler;", "setPreInflateGAListener", "(Lnet/one97/storefront/common/StoreFrontGAHandler;)V", "preInflateGAListener", "cOkM2", "getShouldMigrateForJankChanges", "setShouldMigrateForJankChanges", "shouldMigrateForJankChanges", "sRtu3PUY", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "mView", "Ltp/RFQ3AA8;", "ytgMq", "Ltp/RFQ3AA8;", "rVUZ0kT", "()Ltp/RFQ3AA8;", "gPR8wSDL", "(Ltp/RFQ3AA8;)V", "cashbackLandingInjector", "lw3QOa", "Ljava/lang/String;", "SCRATCHCARD_COUNT", "qLTwSRg", "HAS_NEXT", "kEFka3", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "performanceManager", "Lby9d0b1/AAnYcst;", "kotlin.jvm.PlatformType", "nhkrxQ", "Lby9d0b1/AAnYcst;", "getStartForResult", "()Lby9d0b1/AAnYcst;", "startForResult", "net/one97/paytm/v2/features/cashbacklanding/ui/SFMiYa$XbU7b", "gzG2nSGx", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/SFMiYa$XbU7b;", "sfDataObserver", "aunfN", "MY3jR", "AAnYcst", "RFQ3AA8", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa extends p562sd.HicDZW implements SFListener, PerfCustomizationListener, net.one97.paytm.referral.utility.AAnYcst {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int lxTJQA = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ArrayList refreshStateWidgetList;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ShimmerFrameLayout shimmer;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isScratchCardScratched;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ScratchCardViewModel scratchCardViewModel;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final XbU7b sfDataObserver;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public SFContainer sfInstance;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public SFPreInflateLayoutManager performanceManager;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst startForResult;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public SwipeRefreshLayout swipeRefresh;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public View mView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public RecyclerView storefrontList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int topPadding;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public p605tp.RFQ3AA8 cashbackLandingInjector;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public IMpOqqn storeFrontAdapter;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public SFContainerModel sfcontainerModel;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CustomAction customAction = new CustomAction.Builder().hostPerfHelper(this).hostSFListener(this).build();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public StoreFrontGAHandler preInflateGAListener = new LNd998w();

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean shouldMigrateForJankChanges = true;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final String SCRATCHCARD_COUNT = "scratch_card_count";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final String HAS_NEXT = "has_next";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final net.one97.storefront.modal.sfcommon.View eszJ2B0a;

        public AAnYcst(net.one97.storefront.modal.sfcommon.View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.eszJ2B0a = view;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final net.one97.storefront.modal.sfcommon.View eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ScratchCardViewObj(view=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends StoreFrontGAHandler {
        public LNd998w() {
        }

        @Override // net.one97.storefront.listeners.IClientListener
        public int getClient() {
            return 1006;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            return "/cashback-landing";
        }

        @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAClickListener
        public void onItemClick(Item item, int i10, boolean z10) {
            super.onItemClick(item, i10, z10);
            ArrayList refreshStateWidgetList = SFMiYa.this.getRefreshStateWidgetList();
            if (refreshStateWidgetList != null) {
                if (CollectionsKt.contains(refreshStateWidgetList, item != null ? item.getParentType() : null)) {
                    net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
                }
            }
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            return zkhTrzmEWKTQ.rRGImXI;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbacklanding.ui.SFMiYa$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMiYa eszJ2B0a(AppCompatActivity activity, Context context, FragmentManager manager, View view) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(manager, "manager");
            SFMiYa sFMiYa = new SFMiYa();
            sFMiYa.aDAs2Wj(activity, context, manager, view);
            return sFMiYa;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RecyclerView.AXWzg4r {
        public N1vNRFSd() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            RecyclerView recyclerView2 = SFMiYa.this.storefrontList;
            RecyclerView recyclerView3 = null;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
                recyclerView2 = null;
            }
            recyclerView2.computeVerticalScrollOffset();
            if (SFMiYa.this.getParentFragment() instanceof FJRCashbackFragmentV2) {
                RecyclerView recyclerView4 = SFMiYa.this.storefrontList;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
                } else {
                    recyclerView3 = recyclerView4;
                }
                if (recyclerView3.computeVerticalScrollOffset() <= SFMiYa.this.topPadding) {
                    Fragment parentFragment = SFMiYa.this.getParentFragment();
                    Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.vipcashback.fragment.FJRCashbackFragmentV2");
                    ((FJRCashbackFragmentV2) parentFragment).oBgel(false);
                } else {
                    Fragment parentFragment2 = SFMiYa.this.getParentFragment();
                    Intrinsics.checkNotNull(parentFragment2, "null cannot be cast to non-null type net.one97.paytm.vipcashback.fragment.FJRCashbackFragmentV2");
                    ((FJRCashbackFragmentV2) parentFragment2).oBgel(true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final net.one97.storefront.modal.sfcommon.View eszJ2B0a;

        public RFQ3AA8(net.one97.storefront.modal.sfcommon.View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.eszJ2B0a = view;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final net.one97.storefront.modal.sfcommon.View eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "TopOfferForYouViewObj(view=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements VaiTyLF {
        @Override // androidx.lifecycle.VaiTyLF
        public PNhZ1c getViewModelStore() {
            return new PNhZ1c();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SFDataObserver {
        public XbU7b() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            ConstraintLayout constraintLayout;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            SFMiYa.this.l9JoL();
            RecyclerView recyclerView = SFMiYa.this.storefrontList;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
                recyclerView = null;
            }
            recyclerView.setVisibility(0);
            View mView = SFMiYa.this.getMView();
            if (mView == null || (constraintLayout = (ConstraintLayout) mView.findViewById(Mp.W7Cnq5.cashbackErrorLayout)) == null || 8 != constraintLayout.getVisibility()) {
                return;
            }
            SFMiYa.this.handleNonRVWidgets(data.getSfWidgets());
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            super.onSanitizationFailure(requestType, th2);
            SFMiYa.this.eeNMl(false);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0084  */
        /* JADX WARN: Code duplicated, block: B:26:0x008e  */
        /* JADX WARN: Code duplicated, block: B:65:0x0099 A[SYNTHETIC] */
        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            SFJsonObject propertiesMap;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            ArrayList arrayList = new ArrayList();
            SwipeRefreshLayout swipeRefreshLayout = null;
            if (data.getRvWidgets() != null) {
                SFMiYa sFMiYa = SFMiYa.this;
                int size = data.getRvWidgets().size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (!data.getRvWidgets().get(i10).getType().equals(ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD)) {
                        net.one97.storefront.modal.sfcommon.View view = (net.one97.storefront.modal.sfcommon.View) CollectionsKt.getOrNull(data.getRvWidgets(), i10);
                        if (StringsKt.equals$default(view != null ? view.getType() : null, "custom", false, 2, null)) {
                            net.one97.storefront.modal.sfcommon.View view2 = (net.one97.storefront.modal.sfcommon.View) CollectionsKt.getOrNull(data.getRvWidgets(), i10);
                            if (Intrinsics.areEqual((view2 == null || (propertiesMap = view2.getPropertiesMap()) == null) ? null : propertiesMap.get((Object) "custom_type"), "cb-top-offers")) {
                                if (p497q7.LNd998w.iQPti(sFMiYa.mContext)) {
                                    arrayList.add(data.getRvWidgets().get(i10));
                                }
                            }
                        }
                        arrayList.add(data.getRvWidgets().get(i10));
                    } else if (p497q7.LNd998w.iQPti(sFMiYa.mContext)) {
                        arrayList.add(data.getRvWidgets().get(i10));
                    }
                }
            }
            int size2 = arrayList.size();
            boolean z10 = false;
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj = arrayList.get(i11);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (obj instanceof net.one97.storefront.modal.sfcommon.View) {
                    net.one97.storefront.modal.sfcommon.View view3 = (net.one97.storefront.modal.sfcommon.View) obj;
                    if (view3.getType().equals(ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD)) {
                        arrayList.set(i11, new AAnYcst(view3));
                    } else {
                        EY5bX eY5bX = EY5bX.eszJ2B0a;
                        if (eY5bX.aXYSYCVY(view3.getType())) {
                            eY5bX.eszJ2B0a(view3.getPropertiesMap());
                            z10 = true;
                        } else if (view3.getType().equals("custom") && Intrinsics.areEqual(view3.getPropertiesMap().get((Object) "custom_type"), "cb-top-offers")) {
                            arrayList.set(i11, new RFQ3AA8(view3));
                        }
                    }
                }
            }
            if (EY5bX.eszJ2B0a.ivfTYNl(z10)) {
                arrayList.add("footer");
            }
            GoldCoinShareConfigStore.INSTANCE.applyFromStorefrontWidgets(data.getRvWidgets());
            IMpOqqn iMpOqqn = SFMiYa.this.storeFrontAdapter;
            if (iMpOqqn != null) {
                iMpOqqn.supclA(arrayList, SFMiYa.this.isScratchCardScratched);
            }
            data.setRenderList(arrayList);
            SwipeRefreshLayout swipeRefreshLayout2 = SFMiYa.this.swipeRefresh;
            if (swipeRefreshLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                swipeRefreshLayout2 = null;
            }
            swipeRefreshLayout2.setEnabled(true);
            SwipeRefreshLayout swipeRefreshLayout3 = SFMiYa.this.swipeRefresh;
            if (swipeRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            } else {
                swipeRefreshLayout = swipeRefreshLayout3;
            }
            swipeRefreshLayout.setRefreshing(false);
            SFMiYa.this.isScratchCardScratched = false;
            IMpOqqn iMpOqqn2 = SFMiYa.this.storeFrontAdapter;
            if (iMpOqqn2 != null) {
                iMpOqqn2.baBvqf(false);
            }
        }
    }

    public SFMiYa() {
        HashMap map = new HashMap();
        map.put(ViewHolderFactory.TYPE_BANNER_3, new SFPerfEntrymodel(1, 3, 0, 4, null));
        map.put(ViewHolderFactory.LAYOUT_2X2, new SFPerfEntrymodel(1, 3, 0, 4, null));
        map.put(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, new SFPerfEntrymodel(3, 20, 0));
        this.performanceManager = new SFPreInflateLayoutManager(map);
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.Bv3FS
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                SFMiYa.o5jRF(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.startForResult = aAnYcstRegisterForActivityResult;
        this.sfDataObserver = new XbU7b();
    }

    public static final void bPMWP(SFMiYa sFMiYa, View view) {
        sFMiYa.bbm3Ae8Q();
    }

    public static /* synthetic */ void eLTtT(SFMiYa sFMiYa, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        sFMiYa.egPsQi(i10);
    }

    public static final Unit iQdQxA(SFMiYa sFMiYa, int i10) {
        sFMiYa.egPsQi(i10);
        return Unit.INSTANCE;
    }

    public static final void ii763sXT(SFMiYa sFMiYa, Boolean bool) {
        if (bool.booleanValue()) {
            sFMiYa.isScratchCardScratched = true;
            SFContainer sFContainer = sFMiYa.sfInstance;
            if (sFContainer != null) {
                SFContainer.DefaultImpls.refreshStorefront$default(sFContainer, null, "cashback", null, null, 13, null);
            }
        }
    }

    public static final void o5jRF(SFMiYa sFMiYa, ActivityResult result) {
        androidx.lifecycle.AfGFIA isRefreshCallBack;
        androidx.lifecycle.AfGFIA isRefreshCallBack2;
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intent data = result.getData();
        Object obj = (data == null || (extras2 = data.getExtras()) == null) ? null : extras2.get("totalScratchedCard");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        boolean z10 = false;
        int iIntValue = num != null ? num.intValue() : 0;
        Intent data2 = result.getData();
        if (data2 != null && (extras = data2.getExtras()) != null && extras.getBoolean("isSpinWheelEventReceived")) {
            z10 = true;
        }
        if (iIntValue != 0 || z10) {
            if (!Tp.N1vNRFSd.eszJ2B0a.yiLiUsMh()) {
                ScratchCardViewModel scratchCardViewModel = sFMiYa.scratchCardViewModel;
                if (scratchCardViewModel == null || (isRefreshCallBack = scratchCardViewModel.getIsRefreshCallBack()) == null) {
                    return;
                }
                isRefreshCallBack.setValue(Boolean.TRUE);
                return;
            }
            IMpOqqn iMpOqqn = sFMiYa.storeFrontAdapter;
            if (iMpOqqn != null) {
                iMpOqqn.cn2fu(sFMiYa.scratchCardViewModel);
            }
            IMpOqqn iMpOqqn2 = sFMiYa.storeFrontAdapter;
            if (iMpOqqn2 != null) {
                iMpOqqn2.baBvqf(true);
            }
            sFMiYa.isScratchCardScratched = true;
            CommonUtility.eszJ2B0a.zPJpxWz();
            ScratchCardViewModel scratchCardViewModel2 = sFMiYa.scratchCardViewModel;
            if (scratchCardViewModel2 == null || (isRefreshCallBack2 = scratchCardViewModel2.getIsRefreshCallBack()) == null) {
                return;
            }
            isRefreshCallBack2.setValue(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void oTNo2(SFMiYa sFMiYa, AppCompatActivity appCompatActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        sFMiYa.k5jtefQd(appCompatActivity, z10);
    }

    public static final void ujRx4Hw0(SFMiYa sFMiYa, Pair pair) {
        if (sFMiYa.isResumed()) {
            CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
            Context contextRequireContext = sFMiYa.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C6.AAnYcst pref = companion.getPref(contextRequireContext);
            pref.eTQUrp(sFMiYa.SCRATCHCARD_COUNT, ((Number) pair.getFirst()).intValue(), false);
            pref.eImdmIyv(sFMiYa.HAS_NEXT, ((Boolean) pair.getSecond()).booleanValue(), false);
            net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = new net.one97.paytm.vipcashback.helper.H8UuVVi();
            FragmentActivity fragmentActivityRequireActivity = sFMiYa.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst aAnYcst = new net.one97.paytm.vipcashback.helper.H8UuVVi.AAnYcst(h8UuVVi.yiLiUsMh(fragmentActivityRequireActivity));
            C6.AAnYcst.jAM6dcNA(pref, sFMiYa.SCRATCHCARD_COUNT, -1, false, 4, null);
            aAnYcst.toString();
            net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.eLbhX59K();
        }
        if (((Number) pair.getFirst()).intValue() > 0) {
            FragmentActivity activity = sFMiYa.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            sFMiYa.k5jtefQd((AppCompatActivity) activity, true);
        }
    }

    public static final Unit wfoNLtWI(SFMiYa sFMiYa, ScratchCard it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        eLTtT(sFMiYa, 0, 1, null);
        return Unit.INSTANCE;
    }

    public static final void xUx1Ru(SFMiYa sFMiYa) {
        sFMiYa.gOqrBax();
    }

    public final void aDAs2Wj(AppCompatActivity activity, Context context, FragmentManager manager, View preInflateView) {
        this.shouldMigrateForJankChanges = Tp.N1vNRFSd.eszJ2B0a.iH2Sq1o7("jank_migration_allowed_cashback", true);
        if (preInflateView == null) {
            preInflateView = LayoutInflater.from(context).inflate(Mp.GU39Hcg.fragment_scratchcard_home, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(preInflateView, "inflate(...)");
        }
        setMView(preInflateView);
        RecyclerView recyclerView = (RecyclerView) getMView().findViewById(Mp.W7Cnq5.storefrontList);
        this.storefrontList = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        recyclerView.setItemAnimator(null);
        if (this.shouldMigrateForJankChanges) {
            dtqdTx(activity, context);
            initAdapter();
            yuVF0a(context);
        }
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        if (iMpOqqn != null) {
            iMpOqqn.setContext(context);
        }
        oTNo2(this, activity, false, 2, null);
    }

    public final void aIDER() {
        this.refreshStateWidgetList = CollectionsKt.arrayListOf(ViewHolderFactory.TYPE_CAROUSEL_4, ViewHolderFactory.TYPE_H1_BANNER, ViewHolderFactory.LAYOUT_2X2, ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, ViewHolderFactory.CASHBACK_ACTIVE_OFFER, ViewHolderFactory.TYPE_CAROUSEL_LOCKED_CARD, ViewHolderFactory.TYPE_CASHBACK_OFFER_WIDGET, ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON, ViewHolderFactory.TYPE_LIST_SMALL_TI, ViewHolderFactory.TYPE_CAROUSEL_BS1, ViewHolderFactory.TYPE_ITEM_TABBED, "custom", ViewHolderFactory.TYPE_THIN_SMALL_BANNER, ViewHolderFactory.TYPE_BANNER_2, ViewHolderFactory.CASHBACK_CARD_CAROUSEL, ViewHolderFactory.TYPE_BANNER_3, ViewHolderFactory.TYPE_COMBO_CAROUSEL, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2, ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT, ViewHolderFactory.TYPE_CAROUSEL_TOI, ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE, ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_V2, ViewHolderFactory.OFFER_CARD_CAROUSEL, ViewHolderFactory.THIN_SMALL_V2, "promo-widget", ViewHolderFactory.TYPE_PORTRAIT_3XN, "carousel-list-small", "thin-banner", ViewHolderFactory.TYPE_PORTRAIT_CARD_CAROUSEL);
    }

    public final void awwDYus() {
        View viewFindViewById;
        Fragment parentFragment = getParentFragment();
        ShimmerFrameLayout shimmerFrameLayout = null;
        FJRCashbackFragmentV2 fJRCashbackFragmentV2 = parentFragment instanceof FJRCashbackFragmentV2 ? (FJRCashbackFragmentV2) parentFragment : null;
        if (fJRCashbackFragmentV2 == null) {
            return;
        }
        boolean zIsDarkModeEnabled = false;
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                zIsDarkModeEnabled = hicDZWELbhX59K.isDarkModeEnabled();
            }
        } catch (Exception unused) {
        }
        if (!zIsDarkModeEnabled) {
            xdu68();
        }
        View view = fJRCashbackFragmentV2.getView();
        if (view == null) {
            return;
        }
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        RecyclerView recyclerView = this.storefrontList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        int iELbhX59K = xbU7b.eLbhX59K(recyclerView, Mp.RFQ3AA8.surface4);
        RecyclerView recyclerView2 = this.storefrontList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView2 = null;
        }
        int iELbhX59K2 = xbU7b.eLbhX59K(recyclerView2, Mp.RFQ3AA8.textNeutralStrong);
        RecyclerView recyclerView3 = this.storefrontList;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView3 = null;
        }
        int iELbhX59K3 = xbU7b.eLbhX59K(recyclerView3, Mp.RFQ3AA8.textNeutralMedium);
        RecyclerView recyclerView4 = this.storefrontList;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView4 = null;
        }
        recyclerView4.setBackgroundColor(iELbhX59K);
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        if (swipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout = null;
        }
        swipeRefreshLayout.setBackgroundColor(iELbhX59K);
        getMView().setBackgroundColor(iELbhX59K);
        View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.headerLayout);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(iELbhX59K);
        }
        View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.header_parent);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundColor(iELbhX59K);
        }
        View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.landingFragLayout);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackgroundColor(iELbhX59K);
        }
        View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.fragmentContainer);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setBackgroundColor(iELbhX59K);
        }
        TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.fragmentHeading);
        if (textView != null) {
            textView.setTextColor(iELbhX59K2);
        }
        ImageView imageView = (ImageView) view.findViewById(Mp.W7Cnq5.backArrow);
        if (imageView != null) {
            imageView.setColorFilter(iELbhX59K2);
        }
        sxFvHXY(iELbhX59K, iELbhX59K2, iELbhX59K3);
        nZA6mbkU(iELbhX59K);
        if (fJRCashbackFragmentV2.lF33E()) {
            Fragment parentFragment2 = fJRCashbackFragmentV2.getParentFragment();
            View view2 = parentFragment2 != null ? parentFragment2.getView() : null;
            if (view2 != null) {
                view2.setBackgroundColor(iELbhX59K);
            }
            if (view2 != null && (viewFindViewById = view2.findViewById(Mp.W7Cnq5.cashbackHomeStatusBarBackground)) != null) {
                viewFindViewById.setBackgroundColor(iELbhX59K);
            }
        }
        ShimmerFrameLayout shimmerFrameLayout2 = this.shimmer;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
        } else {
            shimmerFrameLayout = shimmerFrameLayout2;
        }
        eYV4OT(shimmerFrameLayout);
    }

    public final void b2Rm3GCi() {
        int iELbhX59K;
        if (this.mView == null) {
            return;
        }
        boolean zIsDarkModeEnabled = false;
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                zIsDarkModeEnabled = hicDZWELbhX59K.isDarkModeEnabled();
            }
        } catch (Exception unused) {
        }
        if (zIsDarkModeEnabled) {
            try {
                iELbhX59K = Yc.XbU7b.eszJ2B0a.eLbhX59K(getMView(), Mp.RFQ3AA8.surface4);
            } catch (Exception unused2) {
                iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(getMView().getContext(), Mp.LNd998w.color_101010);
            }
            getMView().setBackgroundColor(iELbhX59K);
        }
    }

    public final void bbm3Ae8Q() {
        ConstraintLayout constraintLayout;
        View mView = getMView();
        if (mView == null || (constraintLayout = (ConstraintLayout) mView.findViewById(Mp.W7Cnq5.cashbackErrorLayout)) == null || constraintLayout.getVisibility() != 0 || !p497q7.Lx1jI.eGN7m5(getActivity())) {
            return;
        }
        l67YuttP();
        if (this.sfInstance == null) {
            hTBFqFPh();
        } else {
            gOqrBax();
        }
    }

    public final void cHqesYC() {
        SFContainer sFContainer = this.sfInstance;
        if (sFContainer != null) {
            SFContainer.DefaultImpls.deAttachObserver$default(sFContainer, this.sfDataObserver, false, 2, null);
        }
    }

    public final void dtqdTx(AppCompatActivity activity, Context context) {
        tp.GU39Hcg.MY3jR mY3jREszJ2B0a = p605tp.GU39Hcg.eszJ2B0a().ivfTYNl(new p635up.XbU7b()).dUI84(new p635up.SFMiYa(this)).eszJ2B0a(new p752yp.MY3jR(activity));
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        gPR8wSDL(mY3jREszJ2B0a.zDWsfFRp(new p752yp.JQAVH(applicationContext)).eLbhX59K(new p635up.MY3jR(Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i())).osx7Pl0E(new Cp.MY3jR(activity)).aXYSYCVY());
    }

    public final void eYV4OT(View shimmerRoot) {
        if (shimmerRoot == null) {
            return;
        }
        boolean zIsDarkModeEnabled = false;
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                zIsDarkModeEnabled = hicDZWELbhX59K.isDarkModeEnabled();
            }
        } catch (Exception unused) {
        }
        if (zIsDarkModeEnabled) {
            try {
                Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                int iELbhX59K = xbU7b.eLbhX59K(shimmerRoot, Mp.RFQ3AA8.surface4);
                int iELbhX59K2 = xbU7b.eLbhX59K(shimmerRoot, Mp.RFQ3AA8.surface2);
                shimmerRoot.setBackgroundColor(iELbhX59K);
                zLvhw(shimmerRoot, iELbhX59K2);
            } catch (Exception unused2) {
            }
        }
    }

    public final void eeNMl(boolean isInternetError) {
        ImageView imageView = (ImageView) getMView().findViewById(Mp.W7Cnq5.cashback_no_network_img);
        if (isInternetError) {
            imageView.setVisibility(0);
            Context context = getContext();
            if (context != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(Mp.XbU7b.cashback_no_network), null, 2, null), imageView, null, 2, null);
            }
        } else {
            imageView.setVisibility(4);
            ((TextView) getMView().findViewById(Mp.W7Cnq5.cashback_no_network_title)).setVisibility(8);
            ((TextView) getMView().findViewById(Mp.W7Cnq5.cashback_no_network_msg)).setText(getString(Mp.HicDZW.cashback_something_went_wrong_common_error));
        }
        ((ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.cashbackErrorLayout)).setVisibility(0);
        awwDYus();
    }

    public final void egPsQi(int position) {
        Intent intent;
        if (Tp.N1vNRFSd.eszJ2B0a.yiLiUsMh()) {
            DealOfferViewModel dealOfferViewModelIvfTYNl = rVUZ0kT().ivfTYNl();
            dealOfferViewModelIvfTYNl.zDWsfFRp(position);
            dealOfferViewModelIvfTYNl.eGN7m5();
            ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
            if (scratchCardViewModel != null) {
                scratchCardViewModel.lAA5v0F();
            }
            CommonUtility.eszJ2B0a.cNOKsX(requireActivity().getViewModelStore());
            intent = new Intent(requireContext(), (Class<?>) V4ScratchCardCarouselActivity.class);
            intent.putExtra("is_pps_flow", false);
            intent.putExtra("pps_item_position", position);
            intent.putExtra("finishOnGoldClick", false);
            intent.putExtra("flow_key", "cashback_landing_flow");
        } else {
            CommonUtility.eszJ2B0a.ajI4U(rVUZ0kT().ivfTYNl());
            intent = new Intent(requireContext(), (Class<?>) V2ScratchCardCarouselActivity.class);
            intent.putExtra("flow_key", "cashback_landing_flow");
        }
        this.startForResult.aXYSYCVY(intent);
    }

    public final void gPR8wSDL(p605tp.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.cashbackLandingInjector = rfq3aa8;
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    /* JADX INFO: renamed from: getAttachedRV */
    public RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.storefrontList;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
        return null;
    }

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public List getModelList() {
        List<Object> currentList;
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        return (iMpOqqn == null || (currentList = iMpOqqn.getCurrentList()) == null) ? new ArrayList() : currentList;
    }

    @Override // net.one97.storefront.widgets.callback.PerfCustomizationListener
    /* JADX INFO: renamed from: getPreLayoutManager, reason: from getter */
    public SFPreInflateLayoutManager getPerformanceManager() {
        return this.performanceManager;
    }

    public final void hKDYFgjB() {
        RecyclerView recyclerView = this.storefrontList;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() != null) {
            RecyclerView recyclerView3 = this.storefrontList;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            } else {
                recyclerView2 = recyclerView3;
            }
            recyclerView2.smoothScrollToPosition(0);
        }
    }

    public final void hTBFqFPh() {
        RecyclerView recyclerView;
        SFContainer sFContainerAttachObserver$default;
        if (!p497q7.Lx1jI.eGN7m5(getActivity())) {
            eeNMl(true);
            return;
        }
        EY5bX eY5bX = EY5bX.eszJ2B0a;
        VRequestModel vRequestModel = new VRequestModel(null, eY5bX.eLbhX59K(), null, null, new MetaDetails("CASHBACK"), 13, null);
        vRequestModel.setHomeExpEnabled(true);
        vRequestModel.setPaytmColorsSupported(eY5bX.zDWsfFRp());
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(getContext(), false);
        this.sfcontainerModel = new SFContainerModel(Tp.N1vNRFSd.eszJ2B0a.kuaYnerb() + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(getContext()) + strELbhX59K, "CASHBACK", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, vRequestModel, 24, (DefaultConstructorMarker) null);
        SFManager.Companion companion = SFManager.INSTANCE;
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        SFContainerModel sFContainerModel = this.sfcontainerModel;
        Intrinsics.checkNotNull(sFContainerModel);
        SFContainer companion2 = companion.getInstance(w7Cnq5, sFContainerModel);
        this.sfInstance = companion2;
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        if (iMpOqqn == null || companion2 == null) {
            return;
        }
        RecyclerView recyclerView2 = this.storefrontList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        } else {
            recyclerView = recyclerView2;
        }
        SFContainer lifecycleComponents = companion2.setLifecycleComponents(new SFLifeCycleDataModel(this, recyclerView, iMpOqqn, this.preInflateGAListener, this.customAction, (IGAEnableListener) null, 32, (DefaultConstructorMarker) null));
        if (lifecycleComponents == null || (sFContainerAttachObserver$default = SFContainer.DefaultImpls.attachObserver$default(lifecycleComponents, this.sfDataObserver, false, 2, null)) == null) {
            return;
        }
        SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainerAttachObserver$default, CommonMethods.eszJ2B0a.gOqrBax(), null, 2, null);
    }

    public final void handleNonRVWidgets(LinkedHashMap sfWidgets) {
        SFWidget widget;
        if (sfWidgets.get(112) != null) {
            IWidgetProvider iWidgetProvider = (IWidgetProvider) sfWidgets.get(112);
            widget = iWidgetProvider != null ? iWidgetProvider.getWidget(getActivity(), null) : null;
            if (widget != null) {
                widget.showWidget(new HashMap<>());
                return;
            }
            return;
        }
        if (sfWidgets.get(101) != null) {
            IWidgetProvider iWidgetProvider2 = (IWidgetProvider) sfWidgets.get(101);
            widget = iWidgetProvider2 != null ? iWidgetProvider2.getWidget(getActivity(), null) : null;
            if (widget != null) {
                widget.showWidget(new HashMap<>());
                return;
            }
            return;
        }
        if (sfWidgets.get(111) != null) {
            IWidgetProvider iWidgetProvider3 = (IWidgetProvider) sfWidgets.get(111);
            widget = iWidgetProvider3 != null ? iWidgetProvider3.getWidget(getActivity(), null) : null;
            if (widget != null) {
                widget.showWidget(new HashMap<>());
            }
        }
    }

    public final void initAdapter() {
        IMpOqqn iMpOqqnDUI84 = rVUZ0kT().dUI84();
        this.storeFrontAdapter = iMpOqqnDUI84;
        if (iMpOqqnDUI84 != null) {
            iMpOqqnDUI84.bzHsCEa(this.customAction);
        }
        p605tp.RFQ3AA8 rfq3aa8RVUZ0kT = rVUZ0kT();
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        Intrinsics.checkNotNull(iMpOqqn);
        rfq3aa8RVUZ0kT.oZ7qYn(iMpOqqn);
    }

    public final void k5jtefQd(AppCompatActivity activity, boolean isFromObserver) {
        String stringExtra;
        if (activity instanceof AJRVIPCashBackActivity) {
            AJRVIPCashBackActivity aJRVIPCashBackActivity = (AJRVIPCashBackActivity) activity;
            if (!TextUtils.isEmpty(aJRVIPCashBackActivity.i2VlO())) {
                IMpOqqn iMpOqqn = this.storeFrontAdapter;
                if (iMpOqqn != null) {
                    String strI2VlO = aJRVIPCashBackActivity.i2VlO();
                    if (strI2VlO == null) {
                        strI2VlO = "";
                    }
                    iMpOqqn.akPTh9t(strI2VlO);
                }
                aJRVIPCashBackActivity.sRtu3PUY();
            }
            Intent intent = aJRVIPCashBackActivity.getIntent();
            if (intent == null || (stringExtra = intent.getStringExtra("ids")) == null) {
                return;
            }
            Intent intent2 = aJRVIPCashBackActivity.getIntent();
            if (Intrinsics.areEqual(intent2 != null ? intent2.getStringExtra("screen") : null, "allscratchcards")) {
                if (!isFromObserver) {
                    IMpOqqn iMpOqqn2 = this.storeFrontAdapter;
                    if (iMpOqqn2 != null) {
                        iMpOqqn2.pXVfQS(stringExtra);
                        return;
                    }
                    return;
                }
                eLTtT(this, 0, 1, null);
                Intent intent3 = aJRVIPCashBackActivity.getIntent();
                if (intent3 != null) {
                    intent3.removeExtra("ids");
                }
            }
        }
    }

    public final void kNsovV() {
        RecyclerView recyclerView = this.storefrontList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        recyclerView.setOnScrollListener(new N1vNRFSd());
    }

    public final void l67YuttP() {
        ((ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.cashbackErrorLayout)).setVisibility(8);
    }

    public final void l9JoL() {
        ShimmerFrameLayout shimmerFrameLayout = this.shimmer;
        ShimmerFrameLayout shimmerFrameLayout2 = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        ShimmerFrameLayout shimmerFrameLayout3 = this.shimmer;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
        } else {
            shimmerFrameLayout2 = shimmerFrameLayout3;
        }
        shimmerFrameLayout2.setVisibility(8);
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.njNibPNp.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final void nZA6mbkU(int surface4) {
        View viewFindViewById;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        if (window != null) {
            window.setStatusBarColor(surface4);
        }
        AJRCashBackBaseActivity aJRCashBackBaseActivity = activity instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity : null;
        if (aJRCashBackBaseActivity == null || (viewFindViewById = aJRCashBackBaseActivity.findViewById(aJRCashBackBaseActivity.getStatusBarId())) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(surface4);
    }

    public final void nixfT0() {
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        if (iMpOqqn == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : iMpOqqn.getCurrentList()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            boolean z10 = obj instanceof net.one97.storefront.modal.sfcommon.View;
            net.one97.storefront.modal.sfcommon.View view = z10 ? (net.one97.storefront.modal.sfcommon.View) obj : null;
            Object externalConfig = view != null ? view.getExternalConfig() : null;
            Map map = externalConfig instanceof Map ? (Map) externalConfig : null;
            if (z10) {
                net.one97.storefront.modal.sfcommon.View view2 = (net.one97.storefront.modal.sfcommon.View) obj;
                if (view2.getPropertiesMap().getBoolean("reset_on_resume") && map != null) {
                    view2.setRequireExternalItems(true);
                    view2.setExternalState(net.one97.storefront.modal.sfcommon.View.ExternalProcessingState.NONE);
                    iMpOqqn.notifyItemChanged(i10);
                }
            }
            i10 = i11;
        }
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelRangeInserted(int positionStart, List payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 100) {
            gOqrBax();
        }
    }

    public final boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity;
        super.onCreate(savedInstanceState);
        if (this.cashbackLandingInjector == null && (activity = getActivity()) != null) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            aDAs2Wj(appCompatActivity, contextRequireContext, supportFragmentManager, null);
        }
        CommonUtility.eszJ2B0a.ax4dV(false);
        zHXKq7();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceSstoreFrontAdaptertate) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mContext = requireContext();
        b2Rm3GCi();
        return getMView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        cHqesYC();
        this.sfInstance = null;
        this.sfcontainerModel = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        CommonUtility.eszJ2B0a.zPJpxWz();
        super.onDestroyView();
        RecyclerView recyclerView = this.storefrontList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        recyclerView.setAdapter(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        nixfT0();
        if (net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eszJ2B0a()) {
            gOqrBax();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.swipeRefresh = (SwipeRefreshLayout) view.findViewById(Mp.W7Cnq5.swipeRefresh);
        this.shimmer = (ShimmerFrameLayout) view.findViewById(Mp.W7Cnq5.parent_shimmer);
        CommonUtility.eszJ2B0a.oZ7qYn();
        r3XKhbvb();
        awwDYus();
        if (!this.shouldMigrateForJankChanges) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            yuVF0a(contextRequireContext);
        }
        hTBFqFPh();
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        SwipeRefreshLayout swipeRefreshLayout2 = null;
        if (swipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            swipeRefreshLayout = null;
        }
        swipeRefreshLayout.setColorSchemeResources(Mp.LNd998w.cashback_paytm_blue);
        SwipeRefreshLayout swipeRefreshLayout3 = this.swipeRefresh;
        if (swipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
        } else {
            swipeRefreshLayout2 = swipeRefreshLayout3;
        }
        swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.JQAVH() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.W7Cnq5
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.JQAVH
            public final void gOqrBax() {
                SFMiYa.xUx1Ru(this.njNibPNp);
            }
        });
        kNsovV();
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-landing", "cashback", getContext());
        this.topPadding = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_30dp);
        y2LsG();
        aIDER();
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void performModelReplaceWithList(Object oldObj, List newObj) {
        Intrinsics.checkNotNullParameter(oldObj, "oldObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
    }

    public final void r3XKhbvb() {
        ShimmerFrameLayout shimmerFrameLayout = this.shimmer;
        ShimmerFrameLayout shimmerFrameLayout2 = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.setVisibility(0);
        ShimmerFrameLayout shimmerFrameLayout3 = this.shimmer;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
            shimmerFrameLayout3 = null;
        }
        eYV4OT(shimmerFrameLayout3);
        ShimmerFrameLayout shimmerFrameLayout4 = this.shimmer;
        if (shimmerFrameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
        } else {
            shimmerFrameLayout2 = shimmerFrameLayout4;
        }
        shimmerFrameLayout2.yxejkub();
    }

    public final p605tp.RFQ3AA8 rVUZ0kT() {
        p605tp.RFQ3AA8 rfq3aa8 = this.cashbackLandingInjector;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cashbackLandingInjector");
        return null;
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final void sxFvHXY(int surface4, int titleColor, int messageColor) {
        TextView textView;
        TextView textView2;
        View viewFindViewById;
        View viewFindViewById2;
        View mView = getMView();
        if (mView != null && (viewFindViewById2 = mView.findViewById(Mp.W7Cnq5.cashbackErrorScreen)) != null) {
            viewFindViewById2.setBackgroundColor(surface4);
        }
        View mView2 = getMView();
        if (mView2 != null && (viewFindViewById = mView2.findViewById(Mp.W7Cnq5.cashbackErrorLayout)) != null) {
            viewFindViewById.setBackgroundColor(surface4);
        }
        View mView3 = getMView();
        if (mView3 != null && (textView2 = (TextView) mView3.findViewById(Mp.W7Cnq5.cashback_no_network_title)) != null) {
            textView2.setTextColor(titleColor);
        }
        View mView4 = getMView();
        if (mView4 != null && (textView = (TextView) mView4.findViewById(Mp.W7Cnq5.cashback_no_network_msg)) != null) {
            textView.setTextColor(messageColor);
        }
        xdu68();
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void updateCache() {
        SFListener.DefaultImpls.updateCache(this);
    }

    /* JADX INFO: renamed from: verQq, reason: from getter */
    public final ArrayList getRefreshStateWidgetList() {
        return this.refreshStateWidgetList;
    }

    public final void xdu68() {
        TextView textView;
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K;
        try {
            hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        } catch (Exception unused) {
        }
        int i10 = hicDZWELbhX59K != null ? hicDZWELbhX59K.isDarkModeEnabled() : false ? Mp.LNd998w.color_006FBF : Mp.LNd998w.color_004299;
        View mView = getMView();
        if (mView == null || (textView = (TextView) mView.findViewById(Mp.W7Cnq5.cashback_retry_network)) == null) {
            return;
        }
        textView.setBackgroundTintList(null);
        float f10 = textView.getResources().getDisplayMetrics().density * 30.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f10);
        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), i10));
        textView.setBackground(gradientDrawable);
        textView.setTextColor(-1);
    }

    public final void y2LsG() {
        ((TextView) getMView().findViewById(Mp.W7Cnq5.cashback_retry_network)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.bPMWP(this.njNibPNp, view);
            }
        });
    }

    public final void yuVF0a(Context context) {
        RecyclerView recyclerView = this.storefrontList;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(context));
        RecyclerView recyclerView3 = this.storefrontList;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(this.storeFrontAdapter);
    }

    public final void zHXKq7() {
        DealOfferViewModel dealOfferViewModelRrOpSI;
        androidx.lifecycle.AfGFIA scratchCardListEvent;
        GameCampainViewModel gameCampainViewModelANB31q;
        TopOfferViewModel topOfferViewModelYiLiUsMh;
        DealOfferViewModel dealOfferViewModelRrOpSI2;
        CashbackOfferViewModel cashbackOfferViewModelYdGaB1bU;
        androidx.lifecycle.AfGFIA isRefreshCallBack;
        FragmentActivity activity;
        if (!this.shouldMigrateForJankChanges && (activity = getActivity()) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            dtqdTx((AppCompatActivity) activity, contextRequireContext);
            initAdapter();
        }
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        if (iMpOqqn != null) {
            iMpOqqn.dhljW(new Function1() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SFMiYa.wfoNLtWI(this.njNibPNp, (ScratchCard) obj);
                }
            });
        }
        IMpOqqn iMpOqqn2 = this.storeFrontAdapter;
        if (iMpOqqn2 != null) {
            iMpOqqn2.zlPyDfl(new Function1() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SFMiYa.iQdQxA(this.njNibPNp, ((Integer) obj).intValue());
                }
            });
        }
        ScratchCardViewModel scratchCardViewModelAXYSYCVY = rVUZ0kT().aXYSYCVY();
        this.scratchCardViewModel = scratchCardViewModelAXYSYCVY;
        if (scratchCardViewModelAXYSYCVY != null) {
            rVUZ0kT().eszJ2B0a(scratchCardViewModelAXYSYCVY);
            IMpOqqn iMpOqqn3 = this.storeFrontAdapter;
            if (iMpOqqn3 != null) {
                iMpOqqn3.htsFy(scratchCardViewModelAXYSYCVY);
            }
        }
        ScratchCardViewModel scratchCardViewModel = this.scratchCardViewModel;
        if (scratchCardViewModel != null && (isRefreshCallBack = scratchCardViewModel.getIsRefreshCallBack()) != null) {
            isRefreshCallBack.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.JQAVH
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    SFMiYa.ii763sXT(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        IMpOqqn iMpOqqn4 = this.storeFrontAdapter;
        if (iMpOqqn4 != null && (cashbackOfferViewModelYdGaB1bU = iMpOqqn4.ydGaB1bU()) != null) {
            rVUZ0kT().zDWsfFRp(cashbackOfferViewModelYdGaB1bU);
        }
        IMpOqqn iMpOqqn5 = this.storeFrontAdapter;
        if (iMpOqqn5 != null && (dealOfferViewModelRrOpSI2 = iMpOqqn5.rrOpSI()) != null) {
            rVUZ0kT().eLbhX59K(dealOfferViewModelRrOpSI2);
        }
        IMpOqqn iMpOqqn6 = this.storeFrontAdapter;
        if (iMpOqqn6 != null && (topOfferViewModelYiLiUsMh = iMpOqqn6.yiLiUsMh()) != null) {
            rVUZ0kT().rjljd6i(topOfferViewModelYiLiUsMh);
        }
        IMpOqqn iMpOqqn7 = this.storeFrontAdapter;
        if (iMpOqqn7 != null && (gameCampainViewModelANB31q = iMpOqqn7.aNB31q()) != null) {
            rVUZ0kT().osx7Pl0E(gameCampainViewModelANB31q);
        }
        IMpOqqn iMpOqqn8 = this.storeFrontAdapter;
        if (iMpOqqn8 == null || (dealOfferViewModelRrOpSI = iMpOqqn8.rrOpSI()) == null || (scratchCardListEvent = dealOfferViewModelRrOpSI.getScratchCardListEvent()) == null) {
            return;
        }
        scratchCardListEvent.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.Lx1jI
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SFMiYa.ujRx4Hw0(this.njNibPNp, (Pair) obj);
            }
        });
    }

    public final void zLvhw(View view, int color) {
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
                zLvhw(childAt, color);
            }
        }
    }

    public final void zqnm7T() {
        net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(false);
    }

    public final void gOqrBax() {
        CommonUtility.eszJ2B0a.oZ7qYn();
        zqnm7T();
        this.isScratchCardScratched = false;
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        String str = dmEsJK.efDHtiXOmgZPo;
        if (swipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            swipeRefreshLayout = null;
        }
        swipeRefreshLayout.setEnabled(false);
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeRefresh;
        if (swipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            swipeRefreshLayout2 = null;
        }
        swipeRefreshLayout2.setRefreshing(true);
        RecyclerView recyclerView = this.storefrontList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storefrontList");
            recyclerView = null;
        }
        recyclerView.setVisibility(4);
        r3XKhbvb();
        IMpOqqn iMpOqqn = this.storeFrontAdapter;
        if (iMpOqqn != null) {
            iMpOqqn.jNLC3lHE(true);
        }
        SFContainer sFContainer = this.sfInstance;
        if (sFContainer != null) {
            SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainer, CommonMethods.eszJ2B0a.gOqrBax(), null, 2, null);
        }
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void performModelReplaceWithList(Object oldObj, List newObj, Runnable callback) {
        Intrinsics.checkNotNullParameter(oldObj, "oldObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelListChanged() {
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelChanged(int pos) {
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelRemoved(int pos) {
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelRemovedWithModel(int pos, Object model) {
    }
}
