package net.one97.storefront.view.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmBrandBandView;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FireGAEventPlugin;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.internal.SFCartFluxActions;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.InfiniteGridCustomRecyclerview;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.databinding.SfLytTabbed1FragmentBinding;
import net.one97.storefront.listeners.GridRVOnTouchListener;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.listeners.IOnReloadComponent;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.listeners.InfiniteGridRVAdapterListener;
import net.one97.storefront.listeners.OnChildFragmentRVScrollListener;
import net.one97.storefront.listeners.RVScrollDispatchListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFrontEndFilter;
import net.one97.storefront.modal.grid.CJRGrid;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.FilterWidgetUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.InfiniteScrollListener;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheResponseUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.Tabbed1ListingAdapter;
import net.one97.storefront.view.adapter.Tabbed1SortingAdapter;
import net.one97.storefront.view.decoration.ItemOffsetDecoration;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewmodel.SFTabbed1ViewModel;
import net.one97.storefront.widgets.callback.ActivityListener;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ²\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002²\u0002B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ'\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b#\u0010\u001cJ\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010\u001cJ\u0019\u0010&\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b*\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b+\u0010)J\u0011\u0010,\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b,\u0010)J\u0011\u0010-\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b-\u0010)J\u0011\u0010.\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b.\u0010)J\u000f\u0010/\u001a\u00020\u001fH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001fH\u0002¢\u0006\u0004\b4\u00100J\u000f\u00105\u001a\u000201H\u0002¢\u0006\u0004\b5\u00103J\u0019\u00106\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u000bH\u0002¢\u0006\u0004\b<\u0010\nJ\u0017\u0010>\u001a\u00020\u000b2\u0006\u0010=\u001a\u000201H\u0002¢\u0006\u0004\b>\u0010?J\u0011\u0010@\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b@\u0010)J-\u0010F\u001a\u00020\u000b2\b\u0010B\u001a\u0004\u0018\u00010A2\u0014\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u000b2\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u001d¢\u0006\u0004\bQ\u00107J-\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010S\u001a\u00020R2\b\u0010U\u001a\u0004\u0018\u00010T2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bY\u0010ZJ\u0015\u0010]\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J!\u0010_\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020X2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\b_\u0010`J\u001f\u0010c\u001a\u00020\u000b2\u0006\u0010a\u001a\u0002012\b\b\u0002\u0010b\u001a\u000201¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u0019¢\u0006\u0004\bf\u0010\u001cJ\u0017\u0010g\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u0019H\u0007¢\u0006\u0004\bg\u0010\u001cJ#\u0010h\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010e\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\u000b2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bj\u0010;J)\u0010o\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\u001f2\u0006\u0010l\u001a\u00020\u001f2\b\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u000b2\u0006\u0010=\u001a\u000201H\u0016¢\u0006\u0004\bq\u0010?J\u0011\u0010r\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\br\u0010)J\u0019\u0010u\u001a\u00020\u000b2\b\u0010t\u001a\u0004\u0018\u00010sH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u000201H\u0016¢\u0006\u0004\bw\u00103J\u000f\u0010x\u001a\u000201H\u0016¢\u0006\u0004\bx\u00103J!\u0010z\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010s2\u0006\u0010y\u001a\u00020\u001fH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\u000bH\u0016¢\u0006\u0004\b|\u0010\nJ\u000f\u0010}\u001a\u00020\u000bH\u0016¢\u0006\u0004\b}\u0010\nJ\u000f\u0010~\u001a\u000201H\u0016¢\u0006\u0004\b~\u00103J\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0082\u0001\u0010\nJ\u0011\u0010\u0083\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0083\u0001\u0010\nJ\u0011\u0010\u0084\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0084\u0001\u0010\nJ\u0011\u0010\u0085\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0085\u0001\u0010\nJ\u0013\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0005\b\u0086\u0001\u0010)J \u0010\u0089\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020X0\u0088\u00010\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0017\u0010\u0090\u0001\u001a\u00020\u00118\u0002X\u0082D¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0017\u0010\u0091\u0001\u001a\u00020\u00118\u0002X\u0082D¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008f\u0001R\u0017\u0010\u0092\u0001\u001a\u00020\u00118\u0002X\u0082D¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008f\u0001R,\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R,\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¡\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¡\u0001\u0010\u008f\u0001\u001a\u0005\b¢\u0001\u0010)\"\u0006\b£\u0001\u0010¤\u0001R(\u0010¥\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u00100\"\u0006\b¨\u0001\u0010©\u0001R(\u0010ª\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bª\u0001\u0010¦\u0001\u001a\u0005\b«\u0001\u00100\"\u0006\b¬\u0001\u0010©\u0001R*\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010\u008f\u0001\u001a\u0005\b®\u0001\u0010)\"\u0006\b¯\u0001\u0010¤\u0001R*\u0010°\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b°\u0001\u0010\u008f\u0001\u001a\u0005\b±\u0001\u0010)\"\u0006\b²\u0001\u0010¤\u0001R*\u0010³\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010\u008f\u0001\u001a\u0005\b´\u0001\u0010)\"\u0006\bµ\u0001\u0010¤\u0001R*\u0010¶\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¶\u0001\u0010\u008f\u0001\u001a\u0005\b·\u0001\u0010)\"\u0006\b¸\u0001\u0010¤\u0001R*\u0010¹\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010\u008f\u0001\u001a\u0005\bº\u0001\u0010)\"\u0006\b»\u0001\u0010¤\u0001R+\u0010¼\u0001\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¼\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0005\bÄ\u0001\u00107R(\u0010Å\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÅ\u0001\u0010¦\u0001\u001a\u0005\bÆ\u0001\u00100\"\u0006\bÇ\u0001\u0010©\u0001R(\u0010È\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÈ\u0001\u0010¦\u0001\u001a\u0005\bÉ\u0001\u00100\"\u0006\bÊ\u0001\u0010©\u0001R$\u0010Ì\u0001\u001a\u000b Ë\u0001*\u0004\u0018\u00010\u00110\u00118\u0006¢\u0006\u000f\n\u0006\bÌ\u0001\u0010\u008f\u0001\u001a\u0005\bÍ\u0001\u0010)R(\u0010Î\u0001\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0005\bÒ\u0001\u0010\u001cR'\u0010Ó\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0005\bÕ\u0001\u00103\"\u0005\bÖ\u0001\u0010?R*\u0010×\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b×\u0001\u0010\u008f\u0001\u001a\u0005\bØ\u0001\u0010)\"\u0006\bÙ\u0001\u0010¤\u0001R'\u0010Ú\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÚ\u0001\u0010Ô\u0001\u001a\u0005\bÛ\u0001\u00103\"\u0005\bÜ\u0001\u0010?RG\u0010ß\u0001\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020D0Ý\u0001j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020D`Þ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R+\u0010å\u0001\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R,\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R\u001d\u0010ó\u0001\u001a\u00030ò\u00018\u0006¢\u0006\u0010\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001R*\u0010÷\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b÷\u0001\u0010Á\u0001\u001a\u0006\bø\u0001\u0010Ã\u0001\"\u0005\bù\u0001\u00107R(\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010Ï\u0001\u001a\u0006\bú\u0001\u0010Ñ\u0001\"\u0005\bû\u0001\u0010\u001cR4\u0010ý\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010s\u0018\u00010ü\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0006\b\u0081\u0002\u0010\u0082\u0002R'\u0010\u0083\u0002\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0083\u0002\u0010Ô\u0001\u001a\u0005\b\u0084\u0002\u00103\"\u0005\b\u0085\u0002\u0010?R'\u0010\u0086\u0002\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0086\u0002\u0010Ô\u0001\u001a\u0005\b\u0087\u0002\u00103\"\u0005\b\u0088\u0002\u0010?R(\u0010\u0089\u0002\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0089\u0002\u0010¦\u0001\u001a\u0005\b\u008a\u0002\u00100\"\u0006\b\u008b\u0002\u0010©\u0001R*\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010Á\u0001\u001a\u0006\b\u008d\u0002\u0010Ã\u0001\"\u0005\b\u008e\u0002\u00107R(\u0010I\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bI\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0005\b\u0092\u0002\u0010KR(\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bM\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002\"\u0005\b\u0096\u0002\u0010OR'\u0010\u0097\u0002\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0097\u0002\u0010Ô\u0001\u001a\u0005\b\u0098\u0002\u00103\"\u0005\b\u0099\u0002\u0010?R\u001f\u0010\u009d\u0002\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0005\b\u009c\u0002\u00100R!\u0010¢\u0002\u001a\u00030\u009e\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010\u009b\u0002\u001a\u0006\b \u0002\u0010¡\u0002R\"\u0010¦\u0002\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0002\u0010\u009b\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002R'\u0010§\u0002\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b§\u0002\u0010Ô\u0001\u001a\u0005\b¨\u0002\u00103\"\u0005\b©\u0002\u0010?R(\u0010ª\u0002\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bª\u0002\u0010¦\u0001\u001a\u0005\b«\u0002\u00100\"\u0006\b¬\u0002\u0010©\u0001R\u001d\u0010®\u0002\u001a\u00030\u00ad\u00028\u0006¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002¨\u0006³\u0002"}, d2 = {"Lnet/one97/storefront/view/fragment/SFTabbed1Fragment;", "Lsd/HicDZW;", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "Lnet/one97/storefront/listeners/IOnReloadComponent;", "Lnet/one97/storefront/listeners/RVScrollDispatchListener;", "Lnet/one97/storefront/widgets/callback/ActivityListener;", "Lnet/one97/storefront/client/internal/SFCartFluxActions;", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "<init>", "()V", "", "setCTA", "showFilterOrNot", "loadData", "handleAccessibility", "setFooter", "", "url", "Landroid/widget/TextView;", "textView", "alignment", "loadCtaImage", "(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;)V", "checkBlueStripToBeShown", "Lnet/one97/storefront/modal/grid/CJRGrid;", "grid", "handleSuccessResponse", "(Lnet/one97/storefront/modal/grid/CJRGrid;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "getFirstVisibleIndex", "(Landroidx/recyclerview/widget/RecyclerView;)I", "cjrGrid", "handleLoadMore", "setFilterRecyclerview", "type", "getGridSpan", "(Ljava/lang/String;)I", "getUserTierFromItem", "()Ljava/lang/String;", "getTabNameFromItem", "getTabIdFromItem", "getTabRequestIdFromItem", "getTabBannerIdFromItem", "getUrl", "getPosition", "()I", "", "getIsSingleTab", "()Z", "getPos", "getFloatingNavPresent", "setTouchListener", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "sortingItem", "fireSelectedSortingImpression", "(Lnet/one97/storefront/modal/grid/CJRSortingKeys;)V", "removeExistingSortingParameters", "isVisibleToUser", "onSFChildFragmentChange", "(Z)V", "getRenderUrl", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaHandlerListener", "", "", H5FireGAEventPlugin.KEY_GA_DATA, "setGAData", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Ljava/util/Map;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "setSfView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "setSfItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "rv", "setParentRV", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "getRetryBackground", "(Landroid/content/Context;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "isLoadMore", "isFromRetry", "hitApi", "(ZZ)V", "gridResponse", "setInfiniteGridRecyclerview", "setupGAData", "onGridUpdate", "(Ljava/lang/String;Lnet/one97/storefront/modal/grid/CJRGrid;)V", "onSortingSelected", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "setUserVisibleHint", "getViewType", "Lnet/one97/storefront/modal/grid/CJRGridProduct;", "product", "onVariantClick", "(Lnet/one97/storefront/modal/grid/CJRGridProduct;)V", "showAddToCart", "shouldShowProductPrice", "position", "fireGridProductImpression", "(Lnet/one97/storefront/modal/grid/CJRGridProduct;I)V", "onReload", "onDispatchScroll", "isDispatchRequired", "Landroid/app/Activity;", "getHostActivity", "()Landroid/app/Activity;", "startCartUpdate", "failedCartUpdate", "successCartUpdate", "updateSF", "getStorefrontUIType", "Lkotlin/Function0;", "", "getPageObstructions", "()Lkotlin/jvm/functions/Function0;", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "getTooltipManager", "()Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "KEY_URL$1", "Ljava/lang/String;", "KEY_URL", "KEY_POSITION", "KEY_POS", "Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;", "mViewModel", "Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;", "getMViewModel", "()Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;", "setMViewModel", "(Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;)V", "Lnet/one97/storefront/databinding/SfLytTabbed1FragmentBinding;", "mFragmentBinding", "Lnet/one97/storefront/databinding/SfLytTabbed1FragmentBinding;", "getMFragmentBinding", "()Lnet/one97/storefront/databinding/SfLytTabbed1FragmentBinding;", "setMFragmentBinding", "(Lnet/one97/storefront/databinding/SfLytTabbed1FragmentBinding;)V", "mUrl", "getMUrl", "setMUrl", "(Ljava/lang/String;)V", "mPosition", "I", "getMPosition", "setMPosition", "(I)V", "mPos", "getMPos", "setMPos", "userTier", "getUserTier", "setUserTier", "tabName", "getTabName", "setTabName", "tabId", "getTabId", "setTabId", "tabRequestId", "getTabRequestId", "setTabRequestId", "tabBannerId", "getTabBannerId", "setTabBannerId", "isFloatingNavPresent", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setFloatingNavPresent", "(Ljava/lang/Boolean;)V", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "pageCount", "getPageCount", "setPageCount", "dY", "getDY", "setDY", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "getTAG", "cacheCjrGrid", "Lnet/one97/storefront/modal/grid/CJRGrid;", "getCacheCjrGrid", "()Lnet/one97/storefront/modal/grid/CJRGrid;", "setCacheCjrGrid", "mIsFromNetwork", "Z", "getMIsFromNetwork", "setMIsFromNetwork", "gridViewType", "getGridViewType", "setGridViewType", "addToCart", "getAddToCart", "setAddToCart", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mGAData", "Ljava/util/HashMap;", "getMGAData", "()Ljava/util/HashMap;", "setMGAData", "(Ljava/util/HashMap;)V", "mGAHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getMGAHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "setMGAHandlerListener", "(Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/client/internal/SFFluxManager;", "sfFluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "getSfFluxManager", "()Lnet/one97/storefront/client/internal/SFFluxManager;", "filterRecyclerView", "getFilterRecyclerView", "setFilterRecyclerView", "getGrid", "setGrid", "", "list", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "shouldShowFilterRV", "getShouldShowFilterRV", "setShouldShowFilterRV", "extraSpaceRequired", "getExtraSpaceRequired", "setExtraSpaceRequired", "totalPagination", "getTotalPagination", "setTotalPagination", "parentRecyclerView", "getParentRecyclerView", "setParentRecyclerView", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "Lnet/one97/storefront/modal/sfcommon/Item;", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "setItem", "singleTab", "getSingleTab", "setSingleTab", "dpToPx$delegate", "Lkotlin/Lazy;", "getDpToPx", "dpToPx", "Lnet/one97/storefront/view/decoration/ItemOffsetDecoration;", "itemDecoration$delegate", "getItemDecoration", "()Lnet/one97/storefront/view/decoration/ItemOffsetDecoration;", "itemDecoration", "addDecoration$delegate", "getAddDecoration", "()Lkotlin/Unit;", "addDecoration", "flag", "getFlag", "setFlag", "finalCount", "getFinalCount", "setFinalCount", "Lnet/one97/storefront/utils/InfiniteScrollListener;", "mInfiniteScrollListener", "Lnet/one97/storefront/utils/InfiniteScrollListener;", "getMInfiniteScrollListener", "()Lnet/one97/storefront/utils/InfiniteScrollListener;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1Fragment extends p562sd.HicDZW implements IGridResponseUpdateListener, InfiniteGridRVAdapterListener, IOnReloadComponent, RVScrollDispatchListener, ActivityListener, SFCartFluxActions, ISFContainerDataProvider {
    public static final String KEY_SINGLE_TAB = "single_tab";
    public static final String KEY_URL = "url";
    public static final String TAB_BANNER_ID = "tab_banner_id";
    public static final String TAB_ID = "tab_id";
    public static final String TAB_NAME = "tab_name";
    public static final String TAB_REQUEST_ID = "tab_request_id";
    public static final String USER_TIER = "user_tier";
    private boolean addToCart;
    private CustomAction customAction;
    private int dY;
    private boolean extraSpaceRequired;
    private RecyclerView filterRecyclerView;
    private int finalCount;
    private boolean flag;
    private CJRGrid grid;
    private String gridViewType;
    private Item item;
    private List<CJRGridProduct> list;
    private SfLytTabbed1FragmentBinding mFragmentBinding;
    private IGAHandlerListener mGAHandlerListener;
    private boolean mIsFromNetwork;
    private int mPosition;
    private String mUrl;
    private SFTabbed1ViewModel mViewModel;
    private RecyclerView parentRecyclerView;
    private RecyclerView recyclerView;
    private boolean shouldShowFilterRV;
    private boolean singleTab;
    private String tabBannerId;
    private String tabId;
    private String tabName;
    private String tabRequestId;
    private String userTier;
    private View view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: KEY_URL$1, reason: from kotlin metadata */
    private final String KEY_URL = "url";
    private final String KEY_POSITION = "position";
    private final String KEY_POS = "pos";
    private int mPos = -1;
    private Boolean isFloatingNavPresent = Boolean.FALSE;
    private int pageCount = 1;
    private final String TAG = SFTabbed1Fragment.class.getSimpleName();
    private CJRGrid cacheCjrGrid = new CJRGrid();
    private HashMap<String, Object> mGAData = new HashMap<>();
    private final SFFluxManager sfFluxManager = new SFFluxManager(this);
    private int totalPagination = -1;

    /* JADX INFO: renamed from: dpToPx$delegate, reason: from kotlin metadata */
    private final Lazy dpToPx = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.fragment.UjGBKKw
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(SFTabbed1Fragment.dpToPx_delegate$lambda$0(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: itemDecoration$delegate, reason: from kotlin metadata */
    private final Lazy itemDecoration = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.fragment.QChIE25g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFTabbed1Fragment.itemDecoration_delegate$lambda$1(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: addDecoration$delegate, reason: from kotlin metadata */
    private final Lazy addDecoration = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.fragment.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFTabbed1Fragment.addDecoration_delegate$lambda$2(this.njNibPNp);
        }
    });
    private final InfiniteScrollListener mInfiniteScrollListener = new InfiniteScrollListener() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment$mInfiniteScrollListener$1
        private final boolean hasMoreData() {
            if (this.this$0.getCacheCjrGrid() == null) {
                return true;
            }
            CJRGrid cacheCjrGrid = this.this$0.getCacheCjrGrid();
            return cacheCjrGrid != null ? cacheCjrGrid.getHasMore() : false;
        }

        @Override // net.one97.storefront.utils.InfiniteScrollListener
        public boolean hasMore() {
            return hasMoreData();
        }

        @Override // net.one97.storefront.utils.InfiniteScrollListener
        public boolean isRequesting() {
            SFTabbed1ViewModel mViewModel = this.this$0.getMViewModel();
            return mViewModel != null && mViewModel.getRequesting();
        }

        @Override // net.one97.storefront.utils.InfiniteScrollListener
        public void onLoadMore() {
            this.this$0.setPageCount(this.this$0.getPageCount() + 1);
            SFTabbed1Fragment sFTabbed1Fragment = this.this$0;
            sFTabbed1Fragment.setMUrl(UrlUtils.getUpdatedUrl(sFTabbed1Fragment.getMUrl(), "page_count", String.valueOf(this.this$0.getPageCount())));
            SFTabbed1Fragment.hitApi$default(this.this$0, true, false, 2, null);
        }

        @Override // net.one97.storefront.utils.InfiniteScrollListener, androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/fragment/SFTabbed1Fragment$Companion;", "", "<init>", "()V", "USER_TIER", "", "KEY_URL", Ac.RFQ3AA8.GTM_KEY_TAB_NAME, "KEY_SINGLE_TAB", "TAB_ID", "TAB_REQUEST_ID", "TAB_BANNER_ID", "getInstance", "Lnet/one97/storefront/view/fragment/SFTabbed1Fragment;", "url", "adapterPosition", "", "showProductPrice", "", "userTier", "pos", "tabName", "tabId", "tabRequestId", "tabBannerId", "singleTab", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFTabbed1Fragment getInstance(String url, int adapterPosition, boolean showProductPrice, String userTier, int pos, String tabName, String tabId, String tabRequestId, String tabBannerId, boolean singleTab) {
            SFTabbed1Fragment sFTabbed1Fragment = new SFTabbed1Fragment();
            Bundle bundle = new Bundle();
            bundle.putString("url", url);
            bundle.putString(SFTabbed1Fragment.USER_TIER, userTier);
            bundle.putString(SFTabbed1Fragment.TAB_NAME, tabName);
            bundle.putString(SFTabbed1Fragment.TAB_ID, tabId);
            bundle.putString(SFTabbed1Fragment.TAB_REQUEST_ID, tabRequestId);
            bundle.putString(SFTabbed1Fragment.TAB_BANNER_ID, tabBannerId);
            bundle.putInt("position", adapterPosition);
            bundle.putBoolean(SFTabbed1Fragment.KEY_SINGLE_TAB, singleTab);
            bundle.putInt("pos", pos);
            bundle.putBoolean(SFConstants.SHOW_GRID_PRODUCT_PRICE, showProductPrice);
            sFTabbed1Fragment.setArguments(bundle);
            return sFTabbed1Fragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addDecoration_delegate$lambda$2(SFTabbed1Fragment sFTabbed1Fragment) {
        RecyclerView recyclerView = sFTabbed1Fragment.recyclerView;
        if (recyclerView == null) {
            return null;
        }
        recyclerView.addItemDecoration(sFTabbed1Fragment.getItemDecoration());
        return Unit.INSTANCE;
    }

    private final void checkBlueStripToBeShown() {
        PaytmBrandBandView paytmBrandBandView;
        SFJsonObject propertiesMap;
        PaytmBrandBandView paytmBrandBandView2;
        View view = this.view;
        if (view == null || (propertiesMap = view.getPropertiesMap()) == null || !propertiesMap.getBoolean("blue_footer")) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding == null || (paytmBrandBandView = sfLytTabbed1FragmentBinding.accBlueStrip) == null) {
                return;
            }
            paytmBrandBandView.setVisibility(8);
            return;
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding2 == null || (paytmBrandBandView2 = sfLytTabbed1FragmentBinding2.accBlueStrip) == null) {
            return;
        }
        paytmBrandBandView2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int dpToPx_delegate$lambda$0(SFTabbed1Fragment sFTabbed1Fragment) {
        return PriceRangeSeekBar.dpToPx(sFTabbed1Fragment.getActivity(), 6);
    }

    private final void fireSelectedSortingImpression(CJRSortingKeys sortingItem) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", "sort_" + sortingItem.getName() + "_clicked");
        View view = this.view;
        if (view != null) {
            map.put("vertical_name", view.getVerticalName());
            Object id2 = view.getId();
            if (id2 == null) {
                id2 = "";
            }
            map.put("view_id", id2);
            String gaKey = view.getGaKey();
            if (gaKey == null) {
                gaKey = "";
            }
            map.put("screenName", gaKey);
            map.put("event_category", view.getType());
        }
        String str = this.tabName;
        if (str == null) {
            str = "";
        }
        map.put("title", str);
        String str2 = this.tabId;
        if (str2 == null) {
            str2 = "";
        }
        map.put("id", str2);
        String str3 = this.tabRequestId;
        if (str3 == null) {
            str3 = "";
        }
        map.put("request_id", str3);
        String str4 = this.tabBannerId;
        map.put("bannerId", str4 != null ? str4 : "");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final Unit getAddDecoration() {
        return (Unit) this.addDecoration.getValue();
    }

    private final int getDpToPx() {
        return ((Number) this.dpToPx.getValue()).intValue();
    }

    private final int getFirstVisibleIndex(RecyclerView recyclerView) {
        if (recyclerView == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return -1;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(linearLayoutManager);
        return linearLayoutManager.findFirstVisibleItemPosition();
    }

    private final boolean getFloatingNavPresent() {
        SFJsonObject propertiesMap;
        View view = this.view;
        if (view == null || (propertiesMap = view.getPropertiesMap()) == null) {
            return false;
        }
        return propertiesMap.getBoolean(SFConstants.SPACE_REQUIRED);
    }

    private final int getGridSpan(String type) {
        return Intrinsics.areEqual(type, "GRID") ? 2 : 1;
    }

    private final boolean getIsSingleTab() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(KEY_SINGLE_TAB)) {
            return false;
        }
        return arguments.getBoolean(KEY_SINGLE_TAB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList getPageObstructions$lambda$12() {
        return new ArrayList();
    }

    private final int getPos() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(this.KEY_POS)) {
            return -1;
        }
        return arguments.getInt(this.KEY_POS);
    }

    private final int getPosition() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(this.KEY_POSITION)) {
            return -1;
        }
        return arguments.getInt(this.KEY_POSITION);
    }

    private final String getRenderUrl() {
        CJRGrid cJRGrid = this.cacheCjrGrid;
        if (cJRGrid == null) {
            return "";
        }
        Intrinsics.checkNotNull(cJRGrid);
        return cJRGrid.getRenderUrl();
    }

    private final String getTabBannerIdFromItem() {
        Bundle arguments = getArguments();
        return (arguments == null || !arguments.containsKey(TAB_BANNER_ID)) ? "" : arguments.getString(TAB_BANNER_ID);
    }

    private final String getTabIdFromItem() {
        Bundle arguments = getArguments();
        return (arguments == null || !arguments.containsKey(TAB_ID)) ? "" : arguments.getString(TAB_ID);
    }

    private final String getTabNameFromItem() {
        Bundle arguments = getArguments();
        return (arguments == null || !arguments.containsKey(TAB_NAME)) ? "" : arguments.getString(TAB_NAME);
    }

    private final String getTabRequestIdFromItem() {
        Bundle arguments = getArguments();
        return (arguments == null || !arguments.containsKey(TAB_REQUEST_ID)) ? "" : arguments.getString(TAB_REQUEST_ID);
    }

    private final String getUrl() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(this.KEY_URL) || (string = arguments.getString(this.KEY_URL)) == null || string.length() == 0) {
            return "";
        }
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.String");
        return UrlUtils.appendGridQueryParameter(UrlUtils.appendGridQueryParameter(UrlUtils.appendGridQueryParameter(UrlUtils.appendChildSiteId(communicationListener.getDefaultParams(activity, string)), LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LANG_ID, SFArtifact.getInstance().getCommunicationListener().getLangId(getActivity())), "page_count", 1), "items_per_page", 16);
    }

    private final String getUserTierFromItem() {
        Bundle arguments = getArguments();
        return (arguments == null || !arguments.containsKey(USER_TIER)) ? "0" : arguments.getString(USER_TIER);
    }

    private final void handleAccessibility() {
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        TextView textView = sfLytTabbed1FragmentBinding != null ? sfLytTabbed1FragmentBinding.noNwText : null;
        Intrinsics.checkNotNull(textView);
        B7egvu.iQPti(textView, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment.handleAccessibility.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(android.view.View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.ajI4U(n61oxo9k.LksRT6.MY3jR.rjljd6i);
                info.u4hrVG5i(false);
            }
        });
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        LinearLayout linearLayout = sfLytTabbed1FragmentBinding2 != null ? sfLytTabbed1FragmentBinding2.noResultAvailableLL : null;
        Intrinsics.checkNotNull(linearLayout);
        B7egvu.iQPti(linearLayout, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment.handleAccessibility.2
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(android.view.View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.ajI4U(n61oxo9k.LksRT6.MY3jR.rjljd6i);
                info.u4hrVG5i(false);
            }
        });
    }

    private final void handleLoadMore(CJRGrid cjrGrid) {
        RecyclerView.GU39Hcg adapter;
        List<CJRGridProduct> list;
        if (cjrGrid != null) {
            List<CJRGridProduct> list2 = this.list;
            int size = list2 != null ? list2.size() : 0;
            if (cjrGrid.getGridLayout() != null && (list = this.list) != null) {
                List<CJRGridProduct> gridLayout = cjrGrid.getGridLayout();
                Intrinsics.checkNotNullExpressionValue(gridLayout, "getGridLayout(...)");
                list.addAll(gridLayout);
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyItemRangeChanged(size, cjrGrid.getGridLayout().size());
        }
    }

    private final void handleSuccessResponse(CJRGrid grid) {
        if (grid == null) {
            return;
        }
        LogUtils.d(this.TAG, "handleSuccessResponse: " + grid.getHasMore());
        this.cacheCjrGrid = grid;
        List<CJRFrontEndFilter> frontEndFilterList = grid.getFrontEndFilterList();
        List<CJRFilterItem> filterList = grid.getFilterList();
        this.finalCount = Integer.parseInt(grid.getSearchTotalCount());
        List<CJRFilterItem> VALID_FILTER_ITEMS = FilterWidgetUtils.VALID_FILTER_ITEMS;
        Intrinsics.checkNotNullExpressionValue(VALID_FILTER_ITEMS, "VALID_FILTER_ITEMS");
        filterList.retainAll(VALID_FILTER_ITEMS);
        List<CJRSortingKeys> sortingKeys = grid.getSortingKeys();
        this.list = grid.getGridLayout();
        FilterWidgetUtils.appendSortFilter(filterList, sortingKeys);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (!fragmentActivityRequireActivity.isFinishing()) {
            if (frontEndFilterList == null || frontEndFilterList.size() <= 0) {
                frontEndFilterList = null;
            }
            FilterWidgetUtils.getCategoryDisplayName(fragmentActivityRequireActivity, frontEndFilterList);
        }
        List<CJRGridProduct> list = this.list;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() >= 0) {
                setInfiniteGridRecyclerview(grid);
                if (!this.shouldShowFilterRV) {
                    RecyclerView recyclerView = this.filterRecyclerView;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(8);
                        return;
                    }
                    return;
                }
                setFilterRecyclerview(grid);
                RecyclerView recyclerView2 = this.filterRecyclerView;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
            }
        }
    }

    public static /* synthetic */ void hitApi$default(SFTabbed1Fragment sFTabbed1Fragment, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        sFTabbed1Fragment.hitApi(z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hitApi$lambda$7$lambda$6(SFTabbed1Fragment sFTabbed1Fragment, boolean z10, CJRGrid cJRGrid) {
        SFBaseImageView sFBaseImageView;
        PaytmBrandBandView paytmBrandBandView;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        SFBaseImageView sFBaseImageView2;
        LottieAnimationView lottieAnimationView;
        InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview;
        RecyclerView.GU39Hcg adapter = null;
        if ((cJRGrid != null ? cJRGrid.getSearchTotalCount() : null) != null) {
            int i10 = Integer.parseInt(cJRGrid != null ? cJRGrid.getSearchTotalCount() : null);
            int i11 = i10 % 16 == 0 ? i10 / 16 : (i10 / 16) + 1;
            sFTabbed1Fragment.totalPagination = i11;
            if ((i11 != -1 && i11 == sFTabbed1Fragment.pageCount) || (cJRGrid != null && !cJRGrid.getHasMore())) {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = sFTabbed1Fragment.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding != null && (infiniteGridCustomRecyclerview = sfLytTabbed1FragmentBinding.gridTabsContainer) != null) {
                    adapter = infiniteGridCustomRecyclerview.getAdapter();
                }
                if (adapter instanceof Tabbed1ListingAdapter) {
                    ((Tabbed1ListingAdapter) adapter).setExtraSpaceRequired(true);
                }
            }
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = sFTabbed1Fragment.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding2 != null && (lottieAnimationView = sfLytTabbed1FragmentBinding2.progressLoader) != null) {
            lottieAnimationView.setVisibility(8);
        }
        sFTabbed1Fragment.addToCart = cJRGrid != null && cJRGrid.getAddToCart() == 1;
        if (cJRGrid != null) {
            sFTabbed1Fragment.mIsFromNetwork = true;
            if (z10) {
                sFTabbed1Fragment.handleLoadMore(cJRGrid);
            } else if (!Intrinsics.areEqual(cJRGrid, sFTabbed1Fragment.cacheCjrGrid)) {
                sFTabbed1Fragment.handleSuccessResponse(cJRGrid);
            }
        } else {
            LogUtils.e(sFTabbed1Fragment.TAG, "Failed to load data");
            if (CustomActionHelper.INSTANCE.isDarkModeEnabled(sFTabbed1Fragment.customAction)) {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding3 = sFTabbed1Fragment.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding3 != null && (sFBaseImageView2 = sfLytTabbed1FragmentBinding3.ivNoData) != null) {
                    sFBaseImageView2.setImageResource(R.drawable.sf_no_data_dark);
                }
            } else {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding4 = sFTabbed1Fragment.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding4 != null && (sFBaseImageView = sfLytTabbed1FragmentBinding4.ivNoData) != null) {
                    sFBaseImageView.setImageResource(R.drawable.sf_no_internet);
                }
            }
            if (z10) {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding5 = sFTabbed1Fragment.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding5 != null && (linearLayout = sfLytTabbed1FragmentBinding5.noResultAvailableLL) != null) {
                    linearLayout.setVisibility(8);
                }
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding6 = sFTabbed1Fragment.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding6 != null && (paytmBrandBandView = sfLytTabbed1FragmentBinding6.accBlueStrip) != null) {
                    paytmBrandBandView.setVisibility(8);
                }
            } else {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding7 = sFTabbed1Fragment.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding7 != null && (linearLayout2 = sfLytTabbed1FragmentBinding7.noResultAvailableLL) != null) {
                    linearLayout2.setVisibility(0);
                }
                sFTabbed1Fragment.checkBlueStripToBeShown();
            }
        }
        if (cJRGrid != null) {
            sFTabbed1Fragment.cacheCjrGrid = cJRGrid;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemOffsetDecoration itemDecoration_delegate$lambda$1(SFTabbed1Fragment sFTabbed1Fragment) {
        return new ItemOffsetDecoration(sFTabbed1Fragment.getDpToPx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCtaImage(String url, final TextView textView, final String alignment) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null), null, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment.loadCtaImage.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exception) {
                TextView textView2 = textView;
                textView2.setCompoundDrawablesWithIntrinsicBounds(fc6oya3h.RFQ3AA8.osx7Pl0E(textView2.getContext(), R.drawable.sf_ic_tab1_back_to_top_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                if (resource != null) {
                    SFTabbed1Fragment sFTabbed1Fragment = this;
                    String str = alignment;
                    TextView textView2 = textView;
                    Bitmap bitmap = ((BitmapDrawable) resource).getBitmap();
                    Intrinsics.checkNotNull(bitmap);
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, PriceRangeSeekBar.pxToDp(sFTabbed1Fragment.getContext(), 116), PriceRangeSeekBar.pxToDp(sFTabbed1Fragment.getContext(), 116), true);
                    Resources resources = sFTabbed1Fragment.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapCreateScaledBitmap);
                    if (StringsKt.equals(str, SFConstants.RIGHT, true)) {
                        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, bitmapDrawable, (Drawable) null);
                    } else {
                        textView2.setCompoundDrawablesWithIntrinsicBounds(bitmapDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
                    }
                }
            }
        }, 1, null);
    }

    private final void loadData() {
        LinearLayout linearLayout;
        PaytmBrandBandView paytmBrandBandView;
        SFBaseImageView sFBaseImageView;
        LinearLayout linearLayout2;
        SFBaseImageView sFBaseImageView2;
        LottieAnimationView lottieAnimationView;
        if (p497q7.LNd998w.dhljW(getContext())) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding != null && (paytmBrandBandView = sfLytTabbed1FragmentBinding.accBlueStrip) != null) {
                paytmBrandBandView.setVisibility(8);
            }
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding2 != null && (linearLayout = sfLytTabbed1FragmentBinding2.noNetworkLL) != null) {
                linearLayout.setVisibility(8);
            }
            setFooter();
            showFilterOrNot();
            SFCacheResponseUtils.getInstance().loadFromCache(this.mUrl, new SFNetworkService.IResponseListener() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment.loadData.1
                @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
                public void onError(VolleyError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    LogUtils.printStackTrace(error);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x0044  */
                @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
                public void onSuccess(String stringData, JsonObject response) {
                    boolean z10;
                    TextView textView;
                    Intrinsics.checkNotNullParameter(stringData, "stringData");
                    Intrinsics.checkNotNullParameter(response, "response");
                    SfLytTabbed1FragmentBinding mFragmentBinding = SFTabbed1Fragment.this.getMFragmentBinding();
                    if (mFragmentBinding != null && (textView = mFragmentBinding.viewName) != null) {
                        textView.setVisibility(0);
                    }
                    try {
                        SFTabbed1Fragment.this.setCacheCjrGrid((CJRGrid) new Gson().fromJson(stringData, CJRGrid.class));
                        SFTabbed1Fragment sFTabbed1Fragment = SFTabbed1Fragment.this;
                        if (sFTabbed1Fragment.getCacheCjrGrid() != null) {
                            z10 = true;
                            if (SFTabbed1Fragment.this.getCacheCjrGrid().getAddToCart() != 1) {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                        sFTabbed1Fragment.setAddToCart(z10);
                        SFTabbed1Fragment.this.setMIsFromNetwork(false);
                        SFTabbed1Fragment sFTabbed1Fragment2 = SFTabbed1Fragment.this;
                        sFTabbed1Fragment2.setInfiniteGridRecyclerview(sFTabbed1Fragment2.getCacheCjrGrid());
                    } catch (Exception e10) {
                        LogUtils.printStackTrace(e10);
                    }
                }
            });
        } else {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding3 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding3 != null && (lottieAnimationView = sfLytTabbed1FragmentBinding3.progressLoader) != null) {
                lottieAnimationView.setVisibility(8);
            }
            if (CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction)) {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding4 = this.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding4 != null && (sFBaseImageView2 = sfLytTabbed1FragmentBinding4.ivNoInternet) != null) {
                    sFBaseImageView2.setImageResource(R.drawable.ic_no_internet_dark);
                }
            } else {
                SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding5 = this.mFragmentBinding;
                if (sfLytTabbed1FragmentBinding5 != null && (sFBaseImageView = sfLytTabbed1FragmentBinding5.ivNoInternet) != null) {
                    sFBaseImageView.setImageResource(R.drawable.ic_no_internet_light);
                }
            }
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding6 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding6 != null && (linearLayout2 = sfLytTabbed1FragmentBinding6.noNetworkLL) != null) {
                linearLayout2.setVisibility(0);
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            getRetryBackground(contextRequireContext);
            checkBlueStripToBeShown();
        }
        handleAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(SFTabbed1Fragment sFTabbed1Fragment, android.view.View view) {
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        sFTabbed1Fragment.hitApi(false, true);
    }

    private final void onSFChildFragmentChange(boolean isVisibleToUser) {
        if (!isVisibleToUser || getView() == null) {
            return;
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        int firstVisibleIndex = getFirstVisibleIndex(sfLytTabbed1FragmentBinding != null ? sfLytTabbed1FragmentBinding.gridTabsContainer : null);
        if (firstVisibleIndex <= -1 || !(getParentFragment() instanceof OnChildFragmentRVScrollListener)) {
            return;
        }
        androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.storefront.listeners.OnChildFragmentRVScrollListener");
        ((OnChildFragmentRVScrollListener) parentFragment).onChildFragmentChange(false, firstVisibleIndex == 0);
    }

    private final void removeExistingSortingParameters() {
        for (String str : SFConstants.PARAMETERS_SORTING) {
            String str2 = this.mUrl;
            if (str2 != null) {
                Intrinsics.checkNotNull(str);
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                    this.mUrl = UrlUtils.getUpdatedUrl(this.mUrl, str, "");
                }
            }
        }
    }

    private final void setCTA() {
        LinearLayout linearLayout;
        Resources resources;
        LinearLayout linearLayout2;
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        ViewGroup.LayoutParams layoutParams = (sfLytTabbed1FragmentBinding == null || (linearLayout2 = sfLytTabbed1FragmentBinding.tab1Cta) == null) ? null : linearLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Context context = getContext();
        marginLayoutParams.bottomMargin = (context == null || (resources = context.getResources()) == null) ? 0 : (int) resources.getDimension(R.dimen.dimen_95dp);
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding2 == null || (linearLayout = sfLytTabbed1FragmentBinding2.tab1Cta) == null) {
            return;
        }
        linearLayout.setLayoutParams(marginLayoutParams);
    }

    private final void setFilterRecyclerview(CJRGrid grid) {
        this.grid = grid;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        Intrinsics.checkNotNull(sfLytTabbed1FragmentBinding);
        RecyclerView recyclerView = sfLytTabbed1FragmentBinding.filterContainer;
        this.filterRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.filterRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(activity, 0, false));
        }
        CustomAction customAction = this.customAction;
        Tabbed1SortingAdapter tabbed1SortingAdapter = customAction != null ? new Tabbed1SortingAdapter(this, getActivity(), grid, this.mUrl, getUrl(), customAction, this.view, this.tabName, this.tabId, this.tabRequestId, this.tabBannerId) : null;
        RecyclerView recyclerView3 = this.filterRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(tabbed1SortingAdapter);
        }
        CommonColorBindings.tabbed1WidgetBackground(this.filterRecyclerView, this.customAction);
        CommonViewBindings.stopRowAndColumnCallouts(this.filterRecyclerView);
    }

    private final void setFooter() {
        ItemCTA cta;
        Item item = this.item;
        String label = (item == null || (cta = item.getCta()) == null) ? null : cta.getLabel();
        if (label == null || label.length() == 0) {
            return;
        }
        SFTabbed1Fragment$setFooter$scrollListener$1 sFTabbed1Fragment$setFooter$scrollListener$1 = new SFTabbed1Fragment$setFooter$scrollListener$1(this);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(sFTabbed1Fragment$setFooter$scrollListener$1);
        }
    }

    private final void setTouchListener(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(new GridRVOnTouchListener(this.mPosition));
        }
    }

    private final void showFilterOrNot() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        SFJsonObject viewPropertiesMap;
        Item item = this.item;
        if (Intrinsics.areEqual((item == null || (viewPropertiesMap = item.getViewPropertiesMap()) == null) ? null : Boolean.valueOf(viewPropertiesMap.getBooleanWithDefValue("show_sort_and_filter", true)), Boolean.FALSE)) {
            this.shouldShowFilterRV = false;
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding == null || (recyclerView2 = sfLytTabbed1FragmentBinding.filterContainer) == null) {
                return;
            }
            recyclerView2.setVisibility(8);
            return;
        }
        this.shouldShowFilterRV = true;
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding2 == null || (recyclerView = sfLytTabbed1FragmentBinding2.filterContainer) == null) {
            return;
        }
        recyclerView.setVisibility(0);
    }

    @Override // net.one97.storefront.listeners.InfiniteGridRVAdapterListener
    public void fireGridProductImpression(CJRGridProduct item, int position) {
        IGAHandlerListener iGAHandlerListener = this.mGAHandlerListener;
        if (iGAHandlerListener == null) {
            GaHandler.getInstance().fireInfiniteGridProductImpression(item, position);
        } else {
            Intrinsics.checkNotNull(iGAHandlerListener);
            iGAHandlerListener.fireInfiniteGridProductImpression(item, position);
        }
    }

    public final boolean getAddToCart() {
        return this.addToCart;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public HashMap<String, Integer> getBundledIconMap() {
        return ISFContainerDataProvider.DefaultImpls.getBundledIconMap(this);
    }

    public final CJRGrid getCacheCjrGrid() {
        return this.cacheCjrGrid;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final int getDY() {
        return this.dY;
    }

    public final boolean getExtraSpaceRequired() {
        return this.extraSpaceRequired;
    }

    public final RecyclerView getFilterRecyclerView() {
        return this.filterRecyclerView;
    }

    public final int getFinalCount() {
        return this.finalCount;
    }

    public final boolean getFlag() {
        return this.flag;
    }

    public final CJRGrid getGrid() {
        return this.grid;
    }

    public final String getGridViewType() {
        return this.gridViewType;
    }

    @Override // net.one97.storefront.widgets.callback.ActivityListener
    public Activity getHostActivity() {
        return getActivity();
    }

    public final Item getItem() {
        return this.item;
    }

    public final ItemOffsetDecoration getItemDecoration() {
        return (ItemOffsetDecoration) this.itemDecoration.getValue();
    }

    public final List<CJRGridProduct> getList() {
        return this.list;
    }

    public final SfLytTabbed1FragmentBinding getMFragmentBinding() {
        return this.mFragmentBinding;
    }

    public final HashMap<String, Object> getMGAData() {
        return this.mGAData;
    }

    public final IGAHandlerListener getMGAHandlerListener() {
        return this.mGAHandlerListener;
    }

    public final InfiniteScrollListener getMInfiniteScrollListener() {
        return this.mInfiniteScrollListener;
    }

    public final boolean getMIsFromNetwork() {
        return this.mIsFromNetwork;
    }

    public final int getMPos() {
        return this.mPos;
    }

    public final int getMPosition() {
        return this.mPosition;
    }

    public final String getMUrl() {
        return this.mUrl;
    }

    public final SFTabbed1ViewModel getMViewModel() {
        return this.mViewModel;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public MetaDetails getMetaDetails() {
        return ISFContainerDataProvider.DefaultImpls.getMetaDetails(this);
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public Function0<List<android.view.View>> getPageObstructions() {
        return new Function0() { // from class: net.one97.storefront.view.fragment.I1KGSb0S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFTabbed1Fragment.getPageObstructions$lambda$12();
            }
        };
    }

    public final RecyclerView getParentRecyclerView() {
        return this.parentRecyclerView;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final void getRetryBackground(Context context) {
        SFBaseImageView sFBaseImageView;
        TextView textView;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.sf_button_background);
        Intrinsics.checkNotNull(drawableOsx7Pl0E, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableOsx7Pl0E;
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_COLOR, R.color.color_00B8F5, null, this.customAction), false, 4, null);
        gradientDrawable.clearColorFilter();
        try {
            gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.white, null, this.customAction), false, 4, null));
            gradientDrawable.setStroke(PriceRangeSeekBar.dpToPx(context, 1), iResolveColor$default);
        } catch (Exception e10) {
            WidgetUtil.INSTANCE.getTAG();
            e10.getMessage();
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding != null && (linearLayout = sfLytTabbed1FragmentBinding.retryButton) != null) {
            linearLayout.setBackground(gradientDrawable);
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding2 != null && (textView = sfLytTabbed1FragmentBinding2.retryText) != null) {
            textView.setTextColor(iResolveColor$default);
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding3 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding3 == null || (sFBaseImageView = sfLytTabbed1FragmentBinding3.retryIcon) == null) {
            return;
        }
        sFBaseImageView.setBackgroundTintList(ColorStateList.valueOf(iResolveColor$default));
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: getSFFlavour */
    public String getSfFlavour() {
        return ISFContainerDataProvider.DefaultImpls.getSFFlavour(this);
    }

    public final SFFluxManager getSfFluxManager() {
        return this.sfFluxManager;
    }

    public final boolean getShouldShowFilterRV() {
        return this.shouldShowFilterRV;
    }

    public final boolean getSingleTab() {
        return this.singleTab;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public String getStorefrontUIType() {
        return "v2";
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getTabBannerId() {
        return this.tabBannerId;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabRequestId() {
        return this.tabRequestId;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public ITooltipManager getTooltipManager() {
        return new ITooltipManager() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment.getTooltipManager.1
            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public boolean fetchWalkthroughRunningStatus() {
                return false;
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void setTooltipViewProvider(TooltipViewProvider tooltipViewProvider) {
                Intrinsics.checkNotNullParameter(tooltipViewProvider, "tooltipViewProvider");
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void enableTooltipFromVertical() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void hideCurrentTooltip() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void resetWalkthroughFromVertical() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void updateTooltipOnUpdate(int position) {
            }
        };
    }

    public final int getTotalPagination() {
        return this.totalPagination;
    }

    public final String getUserTier() {
        return this.userTier;
    }

    public final View getView() {
        return this.view;
    }

    @Override // net.one97.storefront.listeners.InfiniteGridRVAdapterListener
    public String getViewType() {
        if (TextUtils.isEmpty(this.gridViewType)) {
            return "DEALSGRID";
        }
        CJRGrid cJRGrid = this.grid;
        if (cJRGrid != null) {
            return cJRGrid.getViewType();
        }
        return null;
    }

    public final void hitApi(final boolean isLoadMore, boolean isFromRetry) {
        SFTabbed1ViewModel sFTabbed1ViewModel;
        androidx.lifecycle.ZKBAd zKBAdFetchGridResponse;
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (TextUtils.isEmpty(this.mUrl)) {
            return;
        }
        if (!p497q7.LNd998w.dhljW(getContext())) {
            if (isLoadMore) {
                return;
            }
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding2 != null && (linearLayout2 = sfLytTabbed1FragmentBinding2.noNetworkLL) != null) {
                linearLayout2.setVisibility(0);
            }
            checkBlueStripToBeShown();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            getRetryBackground(contextRequireContext);
            return;
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding3 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding3 != null && (linearLayout = sfLytTabbed1FragmentBinding3.noNetworkLL) != null) {
            linearLayout.setVisibility(8);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding4 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding4 != null && (lottieAnimationView2 = sfLytTabbed1FragmentBinding4.progressLoader) != null) {
            lottieAnimationView2.setAnimation("Payments-Loader.json");
        }
        if (isFromRetry && (sfLytTabbed1FragmentBinding = this.mFragmentBinding) != null && (lottieAnimationView = sfLytTabbed1FragmentBinding.progressLoader) != null) {
            lottieAnimationView.setVisibility(0);
        }
        String str = this.mUrl;
        if (str == null || (sFTabbed1ViewModel = this.mViewModel) == null || (zKBAdFetchGridResponse = sFTabbed1ViewModel.fetchGridResponse(fragmentActivityRequireActivity, str, this.mPos)) == null) {
            return;
        }
        zKBAdFetchGridResponse.observe(getViewLifecycleOwner(), new SFTabbed1Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.view.fragment.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFTabbed1Fragment.hitApi$lambda$7$lambda$6(this.njNibPNp, isLoadMore, (CJRGrid) obj);
            }
        }));
    }

    @Override // net.one97.storefront.listeners.RVScrollDispatchListener
    public boolean isDispatchRequired() {
        InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview;
        InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview2;
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        RecyclerView.VI3TfJlk layoutManager = null;
        if (((sfLytTabbed1FragmentBinding == null || (infiniteGridCustomRecyclerview2 = sfLytTabbed1FragmentBinding.gridTabsContainer) == null) ? null : infiniteGridCustomRecyclerview2.getLayoutManager()) instanceof LinearLayoutManager) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding2 != null && (infiniteGridCustomRecyclerview = sfLytTabbed1FragmentBinding2.gridTabsContainer) != null) {
                layoutManager = infiniteGridCustomRecyclerview.getLayoutManager();
            }
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition == 0) {
                return false;
            }
            if (iFindFirstCompletelyVisibleItemPosition > 0 || iFindLastVisibleItemPosition > 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: isFloatingNavPresent, reason: from getter */
    public final Boolean getIsFloatingNavPresent() {
        return this.isFloatingNavPresent;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public boolean isHomeExperimentEnabled() {
        return ISFContainerDataProvider.DefaultImpls.isHomeExperimentEnabled(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmColorSupported */
    public boolean get$isDarkMode() {
        return ISFContainerDataProvider.DefaultImpls.isPaytmColorSupported(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmDarkEnabled */
    public boolean get$isDark() {
        return ISFContainerDataProvider.DefaultImpls.isPaytmDarkEnabled(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (data != null) {
            if (requestCode != 122 || resultCode != -1) {
                super.onActivityResult(requestCode, resultCode, data);
                return;
            }
            if (data.getSerializableExtra(SFConstants.INTENT_KEY_GRID_DATA) != null) {
                CJRGrid cJRGrid = (CJRGrid) data.getSerializableExtra(SFConstants.INTENT_KEY_GRID_DATA);
                String stringExtra = data.getStringExtra(SFConstants.INTENT_KEY_GRID_URL);
                Intrinsics.checkNotNull(stringExtra);
                this.mUrl = stringExtra.length() == 0 ? getUrl() : data.getStringExtra(SFConstants.INTENT_KEY_GRID_URL);
                this.pageCount = 1;
                handleSuccessResponse(cJRGrid);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = (SfLytTabbed1FragmentBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.sf_lyt_tabbed1_fragment, container, false);
        this.mFragmentBinding = sfLytTabbed1FragmentBinding;
        if (sfLytTabbed1FragmentBinding != null) {
            sfLytTabbed1FragmentBinding.setCustomAction(this.customAction);
        }
        showFilterOrNot();
        this.mViewModel = (SFTabbed1ViewModel) new KpPYc30(this).eszJ2B0a(SFTabbed1ViewModel.class);
        this.mUrl = getUrl();
        this.mPosition = getPosition();
        this.mPos = getPos();
        this.singleTab = getIsSingleTab();
        this.userTier = getUserTierFromItem();
        this.tabName = getTabNameFromItem();
        this.tabId = getTabIdFromItem();
        this.tabRequestId = getTabRequestIdFromItem();
        this.tabBannerId = getTabBannerIdFromItem();
        Boolean boolValueOf = Boolean.valueOf(getFloatingNavPresent());
        this.isFloatingNavPresent = boolValueOf;
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            setCTA();
        }
        loadData();
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        this.recyclerView = sfLytTabbed1FragmentBinding2 != null ? sfLytTabbed1FragmentBinding2.gridTabsContainer : null;
        hitApi$default(this, false, false, 2, null);
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding3 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding3 != null && (linearLayout = sfLytTabbed1FragmentBinding3.retryButton) != null) {
            linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.fragment.O0DWnU
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    SFTabbed1Fragment.onCreateView$lambda$3(this.njNibPNp, view);
                }
            });
        }
        SFUtils sFUtils = SFUtils.INSTANCE;
        CustomAction customAction = this.customAction;
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, recyclerView, null, null, 12, null);
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding4 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding4 != null) {
            return sfLytTabbed1FragmentBinding4.getRoot();
        }
        return null;
    }

    @Override // net.one97.storefront.listeners.RVScrollDispatchListener
    public void onDispatchScroll() {
        InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview;
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding == null || (infiniteGridCustomRecyclerview = sfLytTabbed1FragmentBinding.gridTabsContainer) == null) {
            return;
        }
        infiniteGridCustomRecyclerview.smoothScrollToPosition(0);
    }

    @Override // net.one97.storefront.listeners.IGridResponseUpdateListener
    public void onGridUpdate(String url, CJRGrid gridResponse) {
        this.mUrl = url;
        handleSuccessResponse(gridResponse);
    }

    @Override // net.one97.storefront.listeners.IOnReloadComponent
    public void onReload() {
        hitApi$default(this, false, false, 2, null);
    }

    @Override // net.one97.storefront.listeners.IGridResponseUpdateListener
    public void onSortingSelected(CJRSortingKeys sortingItem) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(sortingItem, "sortingItem");
        fireSelectedSortingImpression(sortingItem);
        String str = sortingItem.getDefault();
        if (str != null) {
            List<String> listSplit = new Regex(p497q7.SFMiYa.EQUAL_TO).split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    } else if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (strArr.length >= 2) {
                removeExistingSortingParameters();
                String updatedUrl = UrlUtils.getUpdatedUrl(this.mUrl, strArr[0], strArr[1]);
                this.mUrl = updatedUrl;
                this.pageCount = 1;
                this.mUrl = UrlUtils.getUpdatedUrl(updatedUrl, "page_count", String.valueOf(1));
                hitApi$default(this, false, false, 2, null);
            }
        }
    }

    @Override // net.one97.storefront.listeners.InfiniteGridRVAdapterListener
    public void onVariantClick(CJRGridProduct product) {
        ViewUtils.performVariantClick(getChildFragmentManager(), this.mUrl, getRenderUrl(), StringUtils.isList(getViewType()), product);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view, Bundle savedInstanceState) {
        InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setFooter();
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding == null || (infiniteGridCustomRecyclerview = sfLytTabbed1FragmentBinding.gridTabsContainer) == null) {
            return;
        }
        infiniteGridCustomRecyclerview.addOnScrollListener(this.mInfiniteScrollListener);
    }

    public final void setAddToCart(boolean z10) {
        this.addToCart = z10;
    }

    public final void setCacheCjrGrid(CJRGrid cJRGrid) {
        Intrinsics.checkNotNullParameter(cJRGrid, "<set-?>");
        this.cacheCjrGrid = cJRGrid;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setDY(int i10) {
        this.dY = i10;
    }

    public final void setExtraSpaceRequired(boolean z10) {
        this.extraSpaceRequired = z10;
    }

    public final void setFilterRecyclerView(RecyclerView recyclerView) {
        this.filterRecyclerView = recyclerView;
    }

    public final void setFinalCount(int i10) {
        this.finalCount = i10;
    }

    public final void setFlag(boolean z10) {
        this.flag = z10;
    }

    public final void setFloatingNavPresent(Boolean bool) {
        this.isFloatingNavPresent = bool;
    }

    public final void setGAData(IGAHandlerListener gaHandlerListener, Map<String, ? extends Object> gaData) {
        this.mGAHandlerListener = gaHandlerListener;
        if (gaData != null) {
            this.mGAData = new HashMap<>(gaData);
        }
    }

    public final void setGrid(CJRGrid cJRGrid) {
        this.grid = cJRGrid;
    }

    public final void setGridViewType(String str) {
        this.gridViewType = str;
    }

    public final void setInfiniteGridRecyclerview(CJRGrid gridResponse) {
        PaytmBrandBandView paytmBrandBandView;
        PaytmBrandBandView paytmBrandBandView2;
        LinearLayout linearLayout;
        SFBaseImageView sFBaseImageView;
        PaytmBrandBandView paytmBrandBandView3;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        SFBaseImageView sFBaseImageView2;
        SFJsonObject propertiesMap;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Intrinsics.checkNotNullParameter(gridResponse, "gridResponse");
        List<CJRGridProduct> gridLayout = gridResponse.getGridLayout();
        setupGAData(gridResponse);
        int gridSpan = getGridSpan(gridResponse.getViewType());
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding = this.mFragmentBinding;
        ViewGroup.LayoutParams layoutParams = (sfLytTabbed1FragmentBinding == null || (frameLayout2 = sfLytTabbed1FragmentBinding.gridTabsContainerFrame) == null) ? null : frameLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iDpToPx = PriceRangeSeekBar.dpToPx(requireContext(), 12);
        if (Intrinsics.areEqual(gridResponse.getViewType(), "GRID")) {
            marginLayoutParams.setMarginEnd(iDpToPx);
            marginLayoutParams.setMarginStart(iDpToPx);
        } else {
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.setMarginStart(0);
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding2 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding2 != null && (frameLayout = sfLytTabbed1FragmentBinding2.gridTabsContainerFrame) != null) {
            frameLayout.setLayoutParams(marginLayoutParams);
        }
        int i10 = Integer.parseInt(gridResponse.getSearchTotalCount());
        int i11 = i10 % 16 == 0 ? i10 / 16 : (i10 / 16) + 1;
        this.totalPagination = i11;
        if (i11 <= this.pageCount) {
            this.extraSpaceRequired = true;
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager((Context) getActivity(), gridSpan, 1, false));
        }
        RecyclerView recyclerView2 = this.recyclerView;
        HashMap<String, Object> map = this.mGAData;
        CustomAction customAction = this.customAction;
        String str = this.userTier;
        String viewType = gridResponse.getViewType();
        Item item = this.item;
        boolean z10 = this.extraSpaceRequired;
        Boolean bool = this.isFloatingNavPresent;
        Tabbed1ListingAdapter tabbed1ListingAdapter = new Tabbed1ListingAdapter(recyclerView2, gridLayout, map, customAction, str, viewType, item, z10, bool != null ? bool.booleanValue() : false, this.mGAHandlerListener, this.singleTab, this.view, i10);
        View view = this.view;
        if (view == null || (propertiesMap = view.getPropertiesMap()) == null || !propertiesMap.getBoolean("blue_footer")) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding3 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding3 != null && (paytmBrandBandView = sfLytTabbed1FragmentBinding3.accBlueStrip) != null) {
                paytmBrandBandView.setVisibility(8);
            }
        } else {
            RecyclerView recyclerView3 = this.recyclerView;
            Intrinsics.checkNotNull(recyclerView3);
            recyclerView3.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.fragment.SFTabbed1Fragment.setInfiniteGridRecyclerview.1
                @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
                public void onScrolled(RecyclerView recyclerView4, int dx, int dy) {
                    PaytmBrandBandView paytmBrandBandView4;
                    PaytmBrandBandView paytmBrandBandView5;
                    Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                    super.onScrolled(recyclerView4, dx, dy);
                    RecyclerView.VI3TfJlk layoutManager = recyclerView4.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition()) : null;
                    SFTabbed1Fragment.this.getFinalCount();
                    int finalCount = SFTabbed1Fragment.this.getFinalCount() - 1;
                    if (numValueOf == null || numValueOf.intValue() != finalCount) {
                        int finalCount2 = SFTabbed1Fragment.this.getFinalCount();
                        if (numValueOf == null || numValueOf.intValue() != finalCount2) {
                            SfLytTabbed1FragmentBinding mFragmentBinding = SFTabbed1Fragment.this.getMFragmentBinding();
                            if (mFragmentBinding == null || (paytmBrandBandView4 = mFragmentBinding.accBlueStrip) == null) {
                                return;
                            }
                            paytmBrandBandView4.setVisibility(8);
                            return;
                        }
                    }
                    SfLytTabbed1FragmentBinding mFragmentBinding2 = SFTabbed1Fragment.this.getMFragmentBinding();
                    if (mFragmentBinding2 == null || (paytmBrandBandView5 = mFragmentBinding2.accBlueStrip) == null) {
                        return;
                    }
                    paytmBrandBandView5.setVisibility(0);
                }
            });
        }
        tabbed1ListingAdapter.setAdapterListener(this);
        if (Intrinsics.areEqual(gridResponse.getViewType(), "GRID")) {
            getAddDecoration();
        } else {
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 != null) {
                recyclerView4.removeItemDecoration(getItemDecoration());
            }
        }
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(tabbed1ListingAdapter);
        }
        RecyclerView recyclerView6 = this.recyclerView;
        if (recyclerView6 != null) {
            recyclerView6.setNestedScrollingEnabled(false);
        }
        setTouchListener(this.recyclerView);
        List<CJRGridProduct> list = this.list;
        if (list == null || !list.isEmpty()) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding4 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding4 != null && (linearLayout = sfLytTabbed1FragmentBinding4.noResultAvailableLL) != null) {
                linearLayout.setVisibility(8);
            }
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding5 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding5 != null && (paytmBrandBandView2 = sfLytTabbed1FragmentBinding5.accBlueStrip) != null) {
                paytmBrandBandView2.setVisibility(8);
            }
            setFooter();
            return;
        }
        if (CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction)) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding6 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding6 != null && (sFBaseImageView2 = sfLytTabbed1FragmentBinding6.ivNoData) != null) {
                sFBaseImageView2.setImageResource(R.drawable.sf_no_data_dark);
            }
        } else {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding7 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding7 != null && (sFBaseImageView = sfLytTabbed1FragmentBinding7.ivNoData) != null) {
                sFBaseImageView.setImageResource(R.drawable.sf_no_internet);
            }
        }
        if (gridResponse.getHasMore()) {
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding8 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding8 != null && (linearLayout2 = sfLytTabbed1FragmentBinding8.noResultAvailableLL) != null) {
                linearLayout2.setVisibility(8);
            }
            SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding9 = this.mFragmentBinding;
            if (sfLytTabbed1FragmentBinding9 == null || (paytmBrandBandView3 = sfLytTabbed1FragmentBinding9.accBlueStrip) == null) {
                return;
            }
            paytmBrandBandView3.setVisibility(8);
            return;
        }
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding10 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding10 != null && (linearLayout4 = sfLytTabbed1FragmentBinding10.noResultAvailableLL) != null) {
            linearLayout4.setVisibility(0);
        }
        checkBlueStripToBeShown();
        SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding11 = this.mFragmentBinding;
        if (sfLytTabbed1FragmentBinding11 == null || (linearLayout3 = sfLytTabbed1FragmentBinding11.tab1Cta) == null) {
            return;
        }
        linearLayout3.setVisibility(8);
    }

    public final void setItem(Item item) {
        this.item = item;
    }

    public final void setList(List<CJRGridProduct> list) {
        this.list = list;
    }

    public final void setMFragmentBinding(SfLytTabbed1FragmentBinding sfLytTabbed1FragmentBinding) {
        this.mFragmentBinding = sfLytTabbed1FragmentBinding;
    }

    public final void setMGAData(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mGAData = map;
    }

    public final void setMGAHandlerListener(IGAHandlerListener iGAHandlerListener) {
        this.mGAHandlerListener = iGAHandlerListener;
    }

    public final void setMIsFromNetwork(boolean z10) {
        this.mIsFromNetwork = z10;
    }

    public final void setMPos(int i10) {
        this.mPos = i10;
    }

    public final void setMPosition(int i10) {
        this.mPosition = i10;
    }

    public final void setMUrl(String str) {
        this.mUrl = str;
    }

    public final void setMViewModel(SFTabbed1ViewModel sFTabbed1ViewModel) {
        this.mViewModel = sFTabbed1ViewModel;
    }

    public final void setPageCount(int i10) {
        this.pageCount = i10;
    }

    public final void setParentRV(RecyclerView rv) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.parentRecyclerView = rv;
    }

    public final void setParentRecyclerView(RecyclerView recyclerView) {
        this.parentRecyclerView = recyclerView;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setSfItem(Item item) {
        this.item = item;
    }

    public final void setSfView(View view) {
        this.view = view;
    }

    public final void setShouldShowFilterRV(boolean z10) {
        this.shouldShowFilterRV = z10;
    }

    public final void setSingleTab(boolean z10) {
        this.singleTab = z10;
    }

    public final void setTabBannerId(String str) {
        this.tabBannerId = str;
    }

    public final void setTabId(String str) {
        this.tabId = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setTabRequestId(String str) {
        this.tabRequestId = str;
    }

    public final void setTotalPagination(int i10) {
        this.totalPagination = i10;
    }

    public final void setUserTier(String str) {
        this.userTier = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        onSFChildFragmentChange(isVisibleToUser);
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final void setupGAData(CJRGrid gridResponse) {
        Intrinsics.checkNotNullParameter(gridResponse, "gridResponse");
        if (this.mGAData == null) {
            this.mGAData = new HashMap<>();
        }
        this.mGAData.put(GAUtil.KEY_FILTER_AVAILABLE, (gridResponse.getFilterList() == null || gridResponse.getFilterList().isEmpty()) ? "no" : "yes");
        if (gridResponse.getmID() != null) {
            this.mGAData.put("list_id_type", gridResponse.getmID());
        }
        if (gridResponse.getExperiment() != null) {
            this.mGAData.put(GAUtil.KEY_TABBED_GRID_EXPERIMENT, gridResponse.getExperiment());
        }
    }

    @Override // net.one97.storefront.listeners.InfiniteGridRVAdapterListener
    public boolean shouldShowProductPrice() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments != null ? arguments.getBoolean(SFConstants.SHOW_GRID_PRODUCT_PRICE, true) : false) {
                return true;
            }
        }
        return false;
    }

    @Override // net.one97.storefront.listeners.InfiniteGridRVAdapterListener
    public boolean showAddToCart() {
        return this.addToCart;
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void failedCartUpdate() {
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void startCartUpdate() {
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void successCartUpdate() {
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void updateSF() {
    }
}
