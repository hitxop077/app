package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFReminderFluxActions;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemBorderCardRootRvV1Binding;
import net.one97.storefront.databinding.LytCustomSeekbarBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.Footer2Helper;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ScrollIndicatorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.adapter.ChipViewAdapter;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.adapter.SimpleCarouselRVAdapter;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B;\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u001eJ\u0019\u0010!\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010)J\u0019\u0010+\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b+\u0010\"J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010)J)\u00104\u001a\u00020\u001a2\b\u00100\u001a\u0004\u0018\u00010\u00182\u0006\u00101\u001a\u00020\u00152\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u00020\u001a2\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J7\u0010A\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\rH\u0002¢\u0006\u0004\bE\u0010DJ\u001f\u0010G\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\u00152\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\bG\u0010HJ7\u0010J\u001a\u00020\u001a2\u0006\u0010I\u001a\u0002062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0015H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\bN\u0010\"J#\u0010P\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010OH\u0014¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u001aH\u0016¢\u0006\u0004\bR\u0010)J!\u0010U\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020S2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bU\u0010VJ+\u0010Z\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020\u000f2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0XH\u0016¢\u0006\u0004\bZ\u0010[J\u0019\u0010]\u001a\u00020\u001a2\b\u0010\\\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\u001a¢\u0006\u0004\b_\u0010)J\r\u0010`\u001a\u00020\u001a¢\u0006\u0004\b`\u0010)J!\u0010e\u001a\u00020\u001a2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u000fH\u0016¢\u0006\u0004\bg\u0010hJ7\u0010j\u001a\u00020i2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\bl\u0010\"J\u0017\u0010m\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bm\u0010\"J!\u0010n\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020S2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bn\u0010VJ\u0017\u0010o\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bo\u0010\"J\u0017\u0010p\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bp\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010q\u001a\u0004\br\u0010sR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010uR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010vR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010wR$\u0010y\u001a\u0004\u0018\u00010x8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R+\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R,\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R0\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u0002060\u008d\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u0099\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009d\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009d\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0098\u0001R!\u0010¢\u0001\u001a\u000b ¡\u0001*\u0004\u0018\u00010\u000f0\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010wR\u0018\u0010¤\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010¨\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020a0©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001¨\u0006¬\u0001"}, d2 = {"Lnet/one97/storefront/view/viewholder/SimpleCarouselVHWithIndicator;", "Lnet/one97/storefront/view/viewholder/SimpleCarouselWidgetVH;", "Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Lcom/paytm/eventflux/sdk/JQAVH;", "Lnet/one97/storefront/view/viewholder/SFReminderCapable;", "Landroid/view/ViewGroup;", "parent", "Lnet/one97/storefront/databinding/ItemBorderCardRootRvV1Binding;", "mBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "widgetType", "", "storefrontUiType", "<init>", "(Landroid/view/ViewGroup;Lnet/one97/storefront/databinding/ItemBorderCardRootRvV1Binding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILjava/lang/String;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "updateIndicator", "(Landroidx/recyclerview/widget/RecyclerView;)Z", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "computeIndicator", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/modal/sfcommon/View;)V", "setupVHForHomeRevampV3", "(Lnet/one97/storefront/databinding/ItemBorderCardRootRvV1Binding;)V", "binding", "updateWidgetForV2", "handleSubView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/utils/SFConstants$FooterType;", "type", "inflateFooter", "(Lnet/one97/storefront/utils/SFConstants$FooterType;)V", "switchFooterType", "hideFooterSubView", "()V", "restoreCarouselStateWhenFooter2Absent", "updateFooter2View", "", "getBottomMargin", "()F", "createFooterView", "subView", "isCacheResponse", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "smartRemainderListener", "createFooterComposeView", "(Lnet/one97/storefront/modal/sfcommon/View;ZLnet/one97/storefront/view/actions/SmartRemainderListener;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "postRefreshReminderEventflux", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/TextView;", "textView", "Landroid/widget/ImageView;", "imageView", "imageViewBig", "updateViewTabHeader", "(Lnet/one97/storefront/modal/sfcommon/View;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V", "defaultPillBgColor", "()I", "getViewTabFallbackColor", "flag", "updateContainerAsPill", "(ZLandroid/widget/LinearLayout;)V", "primaryVpaItem", "setVPAOnRightContainer", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/ImageView;)V", "isCarouselTicker", "()Z", "doBinding", "Landroidx/databinding/VI3TfJlk;", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/databinding/VI3TfJlk;)V", "resetWidgetState", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "onViewAttachedToWindow", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/View;)V", "uniqueId", "Lkotlin/Function1;", "callback", "removeReminder", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "data", "refreshReminder", "(Ljava/lang/String;)V", "registerPublisher", "unRegisterPublisher", "Lcom/paytm/eventflux/sdk/HicDZW;", "sfEventType", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "postEvent", "(Lcom/paytm/eventflux/sdk/HicDZW;Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "getPublisherName", "()Ljava/lang/String;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "getItemAdapter", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAHandlerListener;ILjava/lang/String;)Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "updateAdapter", "removeWidget", "onViewDetachedFromWindow", "startShimmer", "stopShimmer", "Lnet/one97/storefront/databinding/ItemBorderCardRootRvV1Binding;", "getMBinding", "()Lnet/one97/storefront/databinding/ItemBorderCardRootRvV1Binding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "I", "Ljava/lang/String;", "Landroid/widget/SeekBar;", "customSeekbar", "Landroid/widget/SeekBar;", "getCustomSeekbar", "()Landroid/widget/SeekBar;", "setCustomSeekbar", "(Landroid/widget/SeekBar;)V", "Lnet/one97/storefront/databinding/LytCustomSeekbarBinding;", "lytCustomSeekbarBinding", "Lnet/one97/storefront/databinding/LytCustomSeekbarBinding;", "getLytCustomSeekbarBinding", "()Lnet/one97/storefront/databinding/LytCustomSeekbarBinding;", "setLytCustomSeekbarBinding", "(Lnet/one97/storefront/databinding/LytCustomSeekbarBinding;)V", "Lnet/one97/storefront/view/adapter/ChipViewAdapter;", "chipAdapter", "Lnet/one97/storefront/view/adapter/ChipViewAdapter;", "getChipAdapter", "()Lnet/one97/storefront/view/adapter/ChipViewAdapter;", "setChipAdapter", "(Lnet/one97/storefront/view/adapter/ChipViewAdapter;)V", "Ljava/util/ArrayList;", "reminderItemList", "Ljava/util/ArrayList;", "getReminderItemList", "()Ljava/util/ArrayList;", "setReminderItemList", "(Ljava/util/ArrayList;)V", "footerRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/compose/ui/platform/ComposeView;", "footerComposeView", "Landroidx/compose/ui/platform/ComposeView;", "currentFooterType", "Lnet/one97/storefront/utils/SFConstants$FooterType;", "Landroidx/databinding/Gyx10a;", "footerViewStubProxyRV", "Landroidx/databinding/Gyx10a;", "footerViewStubProxyCompose", "footer2ViewStubProxy", "footer2ComposeView", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Lnet/one97/storefront/view/viewholder/ISFReminderHelper;", "reminderHelper", "Lnet/one97/storefront/view/viewholder/ISFReminderHelper;", "currentView", "Lnet/one97/storefront/modal/sfcommon/View;", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "", "pubEventTypes", "Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleCarouselVHWithIndicator extends SimpleCarouselWidgetVH implements SFReminderFluxActions, com.paytm.eventflux.sdk.JQAVH, SFReminderCapable {
    public static final int $stable = 8;
    private String TAG;
    private ChipViewAdapter chipAdapter;
    private SFConstants.FooterType currentFooterType;
    private View currentView;
    private final CustomAction customAction;
    private SeekBar customSeekbar;
    private ComposeView footer2ComposeView;
    private androidx.databinding.Gyx10a footer2ViewStubProxy;
    private ComposeView footerComposeView;
    private RecyclerView footerRecyclerView;
    private androidx.databinding.Gyx10a footerViewStubProxyCompose;
    private androidx.databinding.Gyx10a footerViewStubProxyRV;
    private final IGAHandlerListener gaListener;
    private LytCustomSeekbarBinding lytCustomSeekbarBinding;
    private final ItemBorderCardRootRvV1Binding mBinding;
    private final List<com.paytm.eventflux.sdk.HicDZW> pubEventTypes;
    private final ISFReminderHelper reminderHelper;
    private ArrayList<Item> reminderItemList;
    private final SmartRemainderListener smartRemainderListener;
    private final String storefrontUiType;
    private final int widgetType;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SFConstants.FooterType.values().length];
            try {
                iArr[SFConstants.FooterType.COMPOSE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SFConstants.FooterType.RECYCLER_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SFConstants.FooterType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCarouselVHWithIndicator(ViewGroup parent, ItemBorderCardRootRvV1Binding mBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String storefrontUiType) {
        final int iOsx7Pl0E;
        super(parent, mBinding, iGAHandlerListener, customAction, i10, storefrontUiType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mBinding, "mBinding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.mBinding = mBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.widgetType = i10;
        this.storefrontUiType = storefrontUiType;
        this.reminderItemList = new ArrayList<>();
        this.currentFooterType = SFConstants.FooterType.NONE;
        this.TAG = SimpleCarouselVHWithIndicator.class.getSimpleName();
        ISFReminderHelper reminderHelper = RecoUtils.INSTANCE.getReminderHelper(this);
        this.reminderHelper = reminderHelper;
        ViewStub viewStubRjljd6i = mBinding.customSeekbarStub.rjljd6i();
        if (viewStubRjljd6i != null) {
            viewStubRjljd6i.inflate();
        }
        androidx.databinding.VI3TfJlk vI3TfJlkDUI84 = mBinding.customSeekbarStub.dUI84();
        Intrinsics.checkNotNull(vI3TfJlkDUI84, "null cannot be cast to non-null type net.one97.storefront.databinding.LytCustomSeekbarBinding");
        LytCustomSeekbarBinding lytCustomSeekbarBinding = (LytCustomSeekbarBinding) vI3TfJlkDUI84;
        this.lytCustomSeekbarBinding = lytCustomSeekbarBinding;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        SeekBar seekBar = lytCustomSeekbarBinding != null ? lytCustomSeekbarBinding.customSeekbar : null;
        this.customSeekbar = seekBar;
        if (seekBar != null) {
            seekBar.setEnabled(false);
        }
        SeekBar seekBar2 = this.customSeekbar;
        if (seekBar2 != null) {
            seekBar2.setVisibility(8);
        }
        ScrollIndicatorUtils.INSTANCE.setSeekBarColors(this.customSeekbar, resolveColorInVH(SFPalette.BG.SCROLL_INDICATOR_THUMB_COLOR, (String) null, R.color.white), resolveColorInVH(SFPalette.BG.SCROLL_INDICATOR_BG_COLOR, (String) null, R.color.color_D8E7F7));
        mBinding.accRvThinBanner.setOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.SimpleCarouselVHWithIndicator.1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                LogUtils.d(SimpleCarouselVHWithIndicator.this.TAG, "onScrolled: dx=" + dx + ", dy=" + dy);
                ScrollIndicatorUtils.INSTANCE.updateIndicator(recyclerView, SimpleCarouselVHWithIndicator.this.getCustomSeekbar());
            }
        });
        SFUtils sFUtils = SFUtils.INSTANCE;
        RecyclerView accRvThinBanner = mBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, accRvThinBanner, null, null, 12, null);
        if (StringsKt.equals("v1", storefrontUiType, true)) {
            if (isCarouselTicker()) {
                ViewGroup.LayoutParams layoutParams = mBinding.viewName.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart(ViewUtils.convertDpToPixel(16.0f, getContext()));
                    marginLayoutParams2.setMarginEnd(ViewUtils.convertDpToPixel(16.0f, getContext()));
                }
                ViewGroup.LayoutParams layoutParams2 = mBinding.accTextRightContainer.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.setMarginEnd(ViewUtils.convertDpToPixel(16.0f, getContext()));
                }
                ViewGroup.LayoutParams layoutParams3 = mBinding.subtitle.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.setMarginStart(ViewUtils.convertDpToPixel(16.0f, getContext()));
                    marginLayoutParams4.setMarginEnd(ViewUtils.convertDpToPixel(16.0f, getContext()));
                }
                ViewGroup.LayoutParams layoutParams4 = mBinding.accRvThinBanner.getLayoutParams();
                marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = ViewUtils.convertDpToPixel(9.0f, getContext());
                    marginLayoutParams.bottomMargin = ViewUtils.convertDpToPixel(0.0f, getContext());
                }
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                RecyclerView accRvThinBanner2 = mBinding.accRvThinBanner;
                Intrinsics.checkNotNullExpressionValue(accRvThinBanner2, "accRvThinBanner");
                Resources resources = mBinding.getRoot().getContext().getResources();
                int i11 = R.dimen.dimen_16dp;
                widgetUtil.setWidgetContainerPadding(accRvThinBanner2, resources.getDimension(i11), -1.0f, mBinding.getRoot().getContext().getResources().getDimension(i11), mBinding.getRoot().getContext().getResources().getDimension(R.dimen.dimen_0dp));
                createFooterView();
                setupVHForHomeRevampV3(mBinding);
            } else {
                setupVHForHomeRevampV3(mBinding);
                RecyclerView recyclerView = mBinding.accRvThinBanner;
                ViewGroup.LayoutParams layoutParams5 = recyclerView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                if (marginLayoutParams5 != null) {
                    marginLayoutParams5.topMargin = ViewUtils.convertDpToPixel(9.0f, getContext());
                    marginLayoutParams5.bottomMargin = ViewUtils.convertDpToPixel(0.0f, getContext());
                    marginLayoutParams = marginLayoutParams5;
                }
                recyclerView.setLayoutParams(marginLayoutParams);
                WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
                ConstraintLayout accClParent = mBinding.accClParent;
                Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
                widgetUtil2.setWidgetContainerPadding(accClParent, -1.0f, mBinding.getRoot().getContext().getResources().getDimension(R.dimen.dimen_0dp), -1.0f, -1.0f);
            }
        } else if (StringsKt.equals("v2", storefrontUiType, true)) {
            updateWidgetForV2(mBinding);
        }
        if (isCarouselTicker()) {
            Object obj = this.adapter;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.storefront.view.viewholder.SFReminderAdapter");
            reminderHelper.registerAdapter((SFReminderAdapter) obj);
            iOsx7Pl0E = StringsKt.equals("v1", storefrontUiType, true) ? p497q7.LNd998w.osx7Pl0E(16) : ViewUtils.convertDpToPixel(30.0f, getContext());
        } else {
            iOsx7Pl0E = StringsKt.equals("v1", storefrontUiType, true) ? p497q7.LNd998w.osx7Pl0E(8) : p497q7.LNd998w.osx7Pl0E(4);
        }
        mBinding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SimpleCarouselVHWithIndicator.7
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent2.getChildAdapterPosition(view);
                if (childAdapterPosition != -1) {
                    RecyclerView.GU39Hcg adapter = parent2.getAdapter();
                    if (adapter == null || childAdapterPosition != adapter.getItemCount() - 1) {
                        outRect.right = iOsx7Pl0E;
                    }
                }
            }
        });
        this.footerViewStubProxyRV = mBinding.footerViewStubRv;
        this.footerViewStubProxyCompose = mBinding.footerViewStubCompose;
        this.footer2ViewStubProxy = mBinding.footer2ViewStub;
        this.smartRemainderListener = new SimpleCarouselVHWithIndicator$smartRemainderListener$1(this);
        this.pubEventTypes = CollectionsKt.listOf(EventType.STOREFRONT_EVENT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void computeIndicator(RecyclerView recyclerView, View view) {
        boolean zBooleanValue;
        SeekBar seekBar = this.customSeekbar;
        Integer numValueOf = seekBar != null ? Integer.valueOf(seekBar.getVisibility()) : null;
        LogUtils.d(this.TAG, "VH computeIndicator called " + this + " prev visi = " + numValueOf);
        boolean zUpdateIndicator = updateIndicator(recyclerView);
        if (zUpdateIndicator) {
            zBooleanValue = CommonViewBindings.setScrollerVisibility(this.customSeekbar, view, this.customAction).booleanValue();
        } else {
            SeekBar seekBar2 = this.customSeekbar;
            if (seekBar2 != null) {
                seekBar2.setVisibility(8);
            }
            zBooleanValue = false;
        }
        if (isCarouselTicker() && StringsKt.equals("v1", this.storefrontUiType, true) && zUpdateIndicator && zBooleanValue) {
            LogUtils.d(this.TAG, "setting bottom padding to 0 for seekbar visible case");
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ConstraintLayout accClParent = this.mBinding.accClParent;
            Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
            Resources resources = this.mBinding.getRoot().getContext().getResources();
            int i10 = R.dimen.dimen_0dp;
            widgetUtil.setWidgetContainerPadding(accClParent, resources.getDimension(i10), this.mBinding.getRoot().getContext().getResources().getDimension(i10), this.mBinding.getRoot().getContext().getResources().getDimension(i10), this.mBinding.getRoot().getContext().getResources().getDimension(i10));
            return;
        }
        RecyclerView recyclerView2 = this.footerRecyclerView;
        if (recyclerView2 == null || recyclerView2.getVisibility() != 0) {
            ComposeView composeView = this.footerComposeView;
            if (composeView == null || composeView.getVisibility() != 0) {
                ComposeView composeView2 = this.footer2ComposeView;
                if (composeView2 == null || composeView2.getVisibility() != 0) {
                    float bottomMargin = getBottomMargin();
                    LogUtils.d(this.TAG, "setting bottom padding to " + bottomMargin + " for compute indicator case " + this);
                    WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
                    ConstraintLayout accClParent2 = this.mBinding.accClParent;
                    Intrinsics.checkNotNullExpressionValue(accClParent2, "accClParent");
                    widgetUtil2.setWidgetContainerPadding(accClParent2, -1.0f, -1.0f, -1.0f, bottomMargin);
                }
            }
        }
    }

    private final void createFooterComposeView(View subView, boolean isCacheResponse, SmartRemainderListener smartRemainderListener) {
        if (subView == null || this.mBinding == null || this.footerComposeView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.reminderItemList);
        BillReminderComposeManager billReminderComposeManager = new BillReminderComposeManager(this, subView, arrayList, isCacheResponse, smartRemainderListener);
        ComposeView composeView = this.footerComposeView;
        Intrinsics.checkNotNull(composeView);
        billReminderComposeManager.setupComposeView(composeView, getmCustomAction());
    }

    private final void createFooterView() {
        ViewGroup.LayoutParams layoutParams;
        ChipViewAdapter chipViewAdapter = new ChipViewAdapter(null, this.gaListener, this.customAction, true);
        this.chipAdapter = chipViewAdapter;
        RecyclerView recyclerView = this.footerRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(chipViewAdapter);
        }
        RecyclerView recyclerView2 = this.footerRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SimpleCarouselVHWithIndicator.createFooterView.1
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == -1) {
                        return;
                    }
                    RecyclerView.GU39Hcg adapter = parent.getAdapter();
                    Intrinsics.checkNotNull(adapter);
                    int itemCount = adapter.getItemCount();
                    if (itemCount <= 0 || childAdapterPosition != itemCount - 1) {
                        if (StringsKt.equals("v1", SimpleCarouselVHWithIndicator.this.storefrontUiType, true)) {
                            outRect.right = p497q7.LNd998w.osx7Pl0E(12);
                        } else {
                            outRect.right = (int) WidgetUtil.INSTANCE.getItemLeftMargin();
                        }
                    }
                }
            });
        }
        if (StringsKt.equals("v1", this.storefrontUiType, true)) {
            RecyclerView recyclerView3 = this.footerRecyclerView;
            ViewGroup.LayoutParams layoutParams2 = recyclerView3 != null ? recyclerView3.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(24);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = HomeRevampV3.INSTANCE.getSPACE_WIDGET_PADDING_BOTTOM();
            }
            RecyclerView recyclerView4 = this.footerRecyclerView;
            if (recyclerView4 != null) {
                recyclerView4.setLayoutParams(marginLayoutParams);
            }
            RecyclerView recyclerView5 = this.footerRecyclerView;
            if (recyclerView5 != null && (layoutParams = recyclerView5.getLayoutParams()) != null) {
                layoutParams.height = -2;
            }
            RecyclerView recyclerView6 = this.footerRecyclerView;
            if (recyclerView6 != null) {
                recyclerView6.setPadding(p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(0));
            }
            ComposeView composeView = this.footerComposeView;
            ViewGroup.LayoutParams layoutParams3 = composeView != null ? composeView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(24);
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = HomeRevampV3.INSTANCE.getSPACE_WIDGET_PADDING_BOTTOM();
            }
            ComposeView composeView2 = this.footerComposeView;
            if (composeView2 != null) {
                composeView2.setLayoutParams(marginLayoutParams2);
            }
        }
    }

    private final int defaultPillBgColor() {
        return R.color.widget_bg_color_regular;
    }

    private final float getBottomMargin() {
        Resources resources = this.mBinding.getRoot().getContext().getResources();
        if (!StringsKt.equals("v1", this.storefrontUiType, true)) {
            return resources.getDimension(R.dimen.dimen_6dp);
        }
        SeekBar seekBar = this.customSeekbar;
        return (seekBar == null || seekBar.getVisibility() != 0) ? resources.getDimension(R.dimen.dimen_16dp) : resources.getDimension(R.dimen.dimen_0dp);
    }

    private final int getViewTabFallbackColor() {
        return R.color.blue;
    }

    private final void handleSubView(View view) {
        List<Item> list;
        View viewFindSubViewByType = Footer2Helper.INSTANCE.findSubViewByType(view, "smart-icon-scroll-ticker");
        if (viewFindSubViewByType == null || viewFindSubViewByType.getItems() == null || viewFindSubViewByType.getItems().isEmpty()) {
            hideFooterSubView();
            return;
        }
        if (viewFindSubViewByType != null) {
            viewFindSubViewByType.isCacheResponse();
        }
        if (viewFindSubViewByType != null) {
            viewFindSubViewByType.setParentPos(String.valueOf(getAdapterPosition() + 1));
        }
        if (viewFindSubViewByType != null && (list = viewFindSubViewByType.mItems) != null) {
            list.size();
        }
        RecoUtils recoUtils = new RecoUtils();
        List<Item> list2 = viewFindSubViewByType != null ? viewFindSubViewByType.mItems : null;
        ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(recoUtils, list2 instanceof ArrayList ? (ArrayList) list2 : null, false, 2, null);
        filteredItemList$default.size();
        if (filteredItemList$default.isEmpty()) {
            filteredItemList$default.size();
            hideFooterSubView();
            return;
        }
        this.reminderItemList.addAll(filteredItemList$default);
        SFConstants.FooterType footerType = SFUtils.isReminderAnimationAllowed(viewFindSubViewByType) ? SFConstants.FooterType.COMPOSE_VIEW : SFConstants.FooterType.RECYCLER_VIEW;
        switchFooterType(footerType);
        int i10 = WhenMappings.$EnumSwitchMapping$0[footerType.ordinal()];
        if (i10 == 1) {
            createFooterComposeView(viewFindSubViewByType, view != null && view.isCacheResponse(), this.smartRemainderListener);
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ChipViewAdapter chipViewAdapter = this.chipAdapter;
            if (chipViewAdapter != null) {
                chipViewAdapter.setItems(viewFindSubViewByType != null ? viewFindSubViewByType.mItems : null, viewFindSubViewByType);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFooterSubView() {
        RecyclerView recyclerView = this.footerRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        ComposeView composeView = this.footerComposeView;
        if (composeView != null) {
            composeView.setVisibility(8);
        }
        this.currentFooterType = SFConstants.FooterType.NONE;
        float bottomMargin = getBottomMargin();
        LogUtils.d(this.TAG, "setting bottom padding to " + bottomMargin + " for footer case hideFooter method: " + this);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent = this.mBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent, -1.0f, -1.0f, -1.0f, bottomMargin);
    }

    private final void inflateFooter(SFConstants.FooterType type) {
        ViewStub viewStubRjljd6i;
        ViewStub viewStubRjljd6i2;
        ViewStub viewStubRjljd6i3;
        ViewStub viewStubRjljd6i4;
        androidx.databinding.Gyx10a gyx10a = this.footerViewStubProxyRV;
        androidx.databinding.Gyx10a gyx10a2 = this.footerViewStubProxyCompose;
        Objects.toString(type);
        Objects.toString(gyx10a);
        Objects.toString(gyx10a2);
        RecyclerView recyclerView = this.footerRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        ComposeView composeView = this.footerComposeView;
        if (composeView != null) {
            composeView.setVisibility(8);
        }
        try {
            int i10 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (this.footerRecyclerView == null) {
                    androidx.databinding.Gyx10a gyx10a3 = this.footerViewStubProxyRV;
                    if ((gyx10a3 != null ? gyx10a3.rjljd6i() : null) != null) {
                        androidx.databinding.Gyx10a gyx10a4 = this.footerViewStubProxyRV;
                        if (gyx10a4 != null && (viewStubRjljd6i4 = gyx10a4.rjljd6i()) != null) {
                            viewStubRjljd6i4.setLayoutResource(R.layout.footer_recycler_view);
                        }
                        androidx.databinding.Gyx10a gyx10a5 = this.footerViewStubProxyRV;
                        android.view.View viewInflate = (gyx10a5 == null || (viewStubRjljd6i3 = gyx10a5.rjljd6i()) == null) ? null : viewStubRjljd6i3.inflate();
                        RecyclerView recyclerView2 = viewInflate instanceof RecyclerView ? (RecyclerView) viewInflate : null;
                        this.footerRecyclerView = recyclerView2;
                        Objects.toString(recyclerView2);
                        createFooterView();
                        this.footerViewStubProxyRV = null;
                    }
                }
            } else if (this.footerComposeView == null) {
                androidx.databinding.Gyx10a gyx10a6 = this.footerViewStubProxyCompose;
                if ((gyx10a6 != null ? gyx10a6.rjljd6i() : null) != null) {
                    androidx.databinding.Gyx10a gyx10a7 = this.footerViewStubProxyCompose;
                    if (gyx10a7 != null && (viewStubRjljd6i2 = gyx10a7.rjljd6i()) != null) {
                        viewStubRjljd6i2.setLayoutResource(R.layout.footer_compose_view);
                    }
                    androidx.databinding.Gyx10a gyx10a8 = this.footerViewStubProxyCompose;
                    android.view.View viewInflate2 = (gyx10a8 == null || (viewStubRjljd6i = gyx10a8.rjljd6i()) == null) ? null : viewStubRjljd6i.inflate();
                    ComposeView composeView2 = viewInflate2 instanceof ComposeView ? (ComposeView) viewInflate2 : null;
                    this.footerComposeView = composeView2;
                    Objects.toString(composeView2);
                    this.footerViewStubProxyCompose = null;
                    ComposeView composeView3 = this.footerComposeView;
                    ViewGroup.LayoutParams layoutParams = composeView3 != null ? composeView3.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(24);
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.bottomMargin = HomeRevampV3.INSTANCE.getSPACE_WIDGET_PADDING_BOTTOM();
                    }
                    ComposeView composeView4 = this.footerComposeView;
                    if (composeView4 != null) {
                        composeView4.setLayoutParams(marginLayoutParams);
                    }
                }
            }
            this.currentFooterType = type;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final boolean isCarouselTicker() {
        return this.widgetType == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_CAROUSEL_TICKER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postRefreshReminderEventflux(Item item) {
        if (CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction) != null) {
            postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, null, SFConstants.SF_REFRESH_REMINDER, RecoUtils.INSTANCE.createReminderRemoveEventMetaData(item, String.valueOf(hashCode()))));
        }
    }

    public static /* synthetic */ void postRefreshReminderEventflux$default(SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator, Item item, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            item = null;
        }
        simpleCarouselVHWithIndicator.postRefreshReminderEventflux(item);
    }

    private final void restoreCarouselStateWhenFooter2Absent() {
        boolean z10;
        boolean z11;
        Footer2Helper footer2Helper = Footer2Helper.INSTANCE;
        ConstraintLayout accClParent = this.mBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        int i10 = R.id.gl_bottom;
        RecyclerView recyclerView = this.footerRecyclerView;
        boolean z12 = false;
        if (recyclerView == null || recyclerView.getVisibility() != 0) {
            z10 = true;
            z11 = false;
        } else {
            z11 = true;
            z10 = true;
        }
        RecyclerView recyclerView2 = this.footerRecyclerView;
        ComposeView composeView = this.footerComposeView;
        if (composeView != null && composeView.getVisibility() == 0) {
            z12 = z10;
        }
        footer2Helper.restoreCarouselPrimaryFooterBottomToGlBottom(accClParent, i10, z11, recyclerView2, z12, this.footerComposeView);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent2 = this.mBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent2, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent2, -1.0f, -1.0f, -1.0f, getBottomMargin());
    }

    private final void setVPAOnRightContainer(final Item primaryVpaItem, View view, LinearLayout container, TextView textView, final ImageView imageView) {
        if (primaryVpaItem.getLayout() == null) {
            container.setVisibility(8);
            return;
        }
        view.getViewTab().getType();
        container.setVisibility(0);
        container.setClickable(false);
        if (!TextUtils.isEmpty(primaryVpaItem.getLayout().getmLabel())) {
            String str = primaryVpaItem.getmName() + " " + primaryVpaItem.getLayout().getmLabel();
            textView.setVisibility(0);
            textView.setText(str);
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
            SFPalette.TEXT text = SFPalette.TEXT.VIEW_TAB_COLOR;
            Item.LayoutData layout = primaryVpaItem.getLayout();
            setTextColor(textView, text, layout != null ? layout.getTextColor() : null, getViewTabFallbackColor());
            if (primaryVpaItem.getUrl() != null && primaryVpaItem.getUrl() != null) {
                textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.T7aDR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view2) {
                        SimpleCarouselVHWithIndicator.setVPAOnRightContainer$lambda$18(this.njNibPNp, primaryVpaItem, view2);
                    }
                });
            }
        }
        if (primaryVpaItem.getmImageUrl() == null) {
            imageView.setVisibility(8);
            return;
        }
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight() + ViewUtils.convertDpToPixel(2.0f, textView.getContext()), textView.getPaddingBottom());
        imageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = ViewUtils.convertDpToPixel(16.0f, getContext());
        layoutParams.height = ViewUtils.convertDpToPixel(16.0f, getContext());
        imageView.setLayoutParams(layoutParams);
        imageView.setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(imageView.getContext(), R.string.sf_description_copy_upi));
        ClickableRVChildViewHolder.setImageUrl(imageView, primaryVpaItem.getmImageUrl(), 0, false, true, R.drawable.picasso_default_placeholder, getContext(), false, this.customAction, true);
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.Acgsei
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                SimpleCarouselVHWithIndicator.setVPAOnRightContainer$lambda$19(imageView, this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVPAOnRightContainer$lambda$18(SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator, Item item, android.view.View view) {
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(view.getContext(), simpleCarouselVHWithIndicator.customAction), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVPAOnRightContainer$lambda$19(ImageView imageView, SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator, android.view.View view1) {
        Intrinsics.checkNotNullParameter(view1, "view1");
        Item item = new Item();
        item.setmTitle(imageView.getContext().getString(R.string.jr_upi_id_copied));
        item.setmUrl("paytmmp://clipboard");
        DeeplLinkHandler.Companion companion = DeeplLinkHandler.INSTANCE;
        Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(view1.getContext(), simpleCarouselVHWithIndicator.customAction);
        Intrinsics.checkNotNull(hostActivity);
        companion.handleDeepLink(hostActivity, item);
    }

    private final void setupVHForHomeRevampV3(ItemBorderCardRootRvV1Binding mBinding) {
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        SFRobotoTextView viewName = mBinding.viewName;
        Intrinsics.checkNotNullExpressionValue(viewName, "viewName");
        homeRevampV3.setTitleStyle(viewName, this.customAction);
        ViewGroup.LayoutParams layoutParams = mBinding.viewName.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(homeRevampV3.getSPACE_TITLE_START());
            marginLayoutParams.setMarginEnd(homeRevampV3.getSPACE_TITLE_START());
            marginLayoutParams.topMargin = homeRevampV3.getSPACE_TITLE_TOP();
        }
        ViewGroup.LayoutParams layoutParams2 = mBinding.subtitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginStart(homeRevampV3.getSPACE_TITLE_START());
            marginLayoutParams2.setMarginEnd(homeRevampV3.getSPACE_TITLE_START());
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        RecyclerView accRvThinBanner = mBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        widgetUtil.setWidgetContainerPadding(accRvThinBanner, homeRevampV3.getSPACE_TITLE_START(), -1.0f, homeRevampV3.getSPACE_TITLE_START(), mBinding.getRoot().getContext().getResources().getDimension(R.dimen.dimen_0dp));
    }

    private final void switchFooterType(SFConstants.FooterType type) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i10 == 1) {
            ComposeView composeView = this.footerComposeView;
            if (composeView == null) {
                inflateFooter(type);
            } else {
                if (composeView != null) {
                    composeView.setVisibility(0);
                }
                RecyclerView recyclerView = this.footerRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
            }
        } else if (i10 == 2) {
            RecyclerView recyclerView2 = this.footerRecyclerView;
            if (recyclerView2 == null) {
                inflateFooter(type);
            } else {
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                ComposeView composeView2 = this.footerComposeView;
                if (composeView2 != null) {
                    composeView2.setVisibility(8);
                }
            }
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            RecyclerView recyclerView3 = this.footerRecyclerView;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            ComposeView composeView3 = this.footerComposeView;
            if (composeView3 != null) {
                composeView3.setVisibility(8);
            }
        }
        this.currentFooterType = type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAdapter$lambda$20(SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator, View view) {
        RecyclerView recyclerView = simpleCarouselVHWithIndicator.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        simpleCarouselVHWithIndicator.computeIndicator(recyclerView, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAdapter$lambda$22$lambda$21(SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator, View view) {
        RecyclerView recyclerView = simpleCarouselVHWithIndicator.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        simpleCarouselVHWithIndicator.computeIndicator(recyclerView, view);
    }

    private final void updateContainerAsPill(boolean flag, LinearLayout container) {
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (flag) {
            layoutParams.height = ViewUtils.convertDpToPixel(24.0f, getContext());
        } else {
            layoutParams.height = -2;
            container.setPadding(0, 0, 0, 0);
        }
    }

    private final void updateFooter2View(View view) {
        List<Item> items;
        if ((view != null ? view.getSubViews() : null) == null || !StringsKt.equals("v1", this.storefrontUiType, true)) {
            ComposeView composeView = this.footer2ComposeView;
            if (composeView != null) {
                composeView.setVisibility(8);
            }
            restoreCarouselStateWhenFooter2Absent();
            return;
        }
        Footer2Helper footer2Helper = Footer2Helper.INSTANCE;
        View viewFindSubViewByType = footer2Helper.findSubViewByType(view, ViewHolderFactory.SMART_ICON_TICKER);
        if (viewFindSubViewByType == null || (items = viewFindSubViewByType.getItems()) == null || items.isEmpty()) {
            ComposeView composeView2 = this.footer2ComposeView;
            if (composeView2 != null) {
                composeView2.setVisibility(8);
            }
            restoreCarouselStateWhenFooter2Absent();
            return;
        }
        viewFindSubViewByType.setParentPos(String.valueOf(getAdapterPosition() + 1));
        if (this.footer2ComposeView == null) {
            androidx.databinding.Gyx10a gyx10a = this.footer2ViewStubProxy;
            if ((gyx10a != null ? gyx10a.rjljd6i() : null) != null) {
                androidx.databinding.Gyx10a gyx10a2 = this.footer2ViewStubProxy;
                this.footer2ComposeView = footer2Helper.inflateFooter2Stub(gyx10a2 != null ? gyx10a2.rjljd6i() : null);
                this.footer2ViewStubProxy = null;
            }
        }
        ComposeView composeView3 = this.footer2ComposeView;
        if (composeView3 == null) {
            restoreCarouselStateWhenFooter2Absent();
            return;
        }
        RecyclerView recyclerView = this.footerRecyclerView;
        boolean z10 = recyclerView != null && recyclerView.getVisibility() == 0;
        ComposeView composeView4 = this.footerComposeView;
        boolean z11 = composeView4 != null && composeView4.getVisibility() == 0;
        ConstraintLayout accClParent = this.mBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        Context context = this.mBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        footer2Helper.updateFooter2ConstraintCarousel(composeView3, accClParent, context, z10, this.footerRecyclerView, z11, this.footerComposeView, R.id.acc_rvThinBanner, R.id.gl_bottom);
        footer2Helper.setupFooter2Content(composeView3, this, viewFindSubViewByType, getmCustomAction());
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent2 = this.mBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent2, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent2, -1.0f, -1.0f, -1.0f, 0.0f);
    }

    private final boolean updateIndicator(RecyclerView recyclerView) {
        return ScrollIndicatorUtils.INSTANCE.updateIndicator(recyclerView, this.customSeekbar);
    }

    private final void updateWidgetForV2(final ItemBorderCardRootRvV1Binding binding) {
        ViewStub viewStubRjljd6i;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent = binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        ConstraintLayout accClParent2 = binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent2, "accClParent");
        widgetUtil.setWidgetContainerMargin(accClParent2, 0.0f, 0.0f, 0.0f, 0.0f);
        ViewGroup.LayoutParams layoutParams = binding.view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = ((int) widgetUtil.getWTopBottomMarginV2()) * 2;
        RecyclerView recyclerView = binding.accRvThinBanner;
        recyclerView.setPadding((int) widgetUtil.getWLeftRightMarginV2(), recyclerView.getPaddingTop(), (int) widgetUtil.getWLeftRightMarginV2(), recyclerView.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams2 = binding.subtitle.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.setMarginStart(((int) widgetUtil.getWLeftRightMarginV2()) * 2);
            layoutParams3.setMarginEnd((int) widgetUtil.getWLeftRightMarginV2());
        }
        binding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.Rdh1Vb
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, android.view.View view) {
                SimpleCarouselVHWithIndicator.updateWidgetForV2$lambda$10(binding, viewStub, view);
            }
        });
        androidx.databinding.Gyx10a headerViewStub = binding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() == null || headerViewStub.zPJpxWz() || (viewStubRjljd6i = headerViewStub.rjljd6i()) == null) {
            return;
        }
        viewStubRjljd6i.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWidgetForV2$lambda$10(ItemBorderCardRootRvV1Binding itemBorderCardRootRvV1Binding, ViewStub viewStub, android.view.View view) {
        ViewGroup.LayoutParams layoutParams = itemBorderCardRootRvV1Binding.view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.zPJpxWz = viewStub.getId();
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        int iConvertDpToPixel;
        HashMap<Object, Object> stateMap;
        super.doBinding(view);
        this.currentView = view;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(SFConstants.SHOW_SHIMMER);
        if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
            List<Item> items = view != null ? view.getItems() : null;
            if ((items == null || items.isEmpty()) && isCarouselTicker()) {
                getAdapterPosition();
                return;
            }
        }
        List<Item> items2 = view != null ? view.getItems() : null;
        if ((items2 == null || items2.isEmpty()) && isCarouselTicker()) {
            removeWidgetIfCountIsZero(0, getAbsoluteAdapterPosition(), view);
        }
        ItemBorderCardRootRvV1Binding itemBorderCardRootRvV1Binding = this.mBinding;
        if (itemBorderCardRootRvV1Binding == null || itemBorderCardRootRvV1Binding == null || !isCarouselTicker()) {
            if (StringsKt.equals("v2", this.storefrontUiType, true)) {
                this.mBinding.accTextRightContainer.setVisibility(8);
            } else if (view != null) {
                LinearLayout accTextRightContainer = this.mBinding.accTextRightContainer;
                Intrinsics.checkNotNullExpressionValue(accTextRightContainer, "accTextRightContainer");
                TextView rightTextView = this.mBinding.rightTextView;
                Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
                SFBaseImageView rightIcon = this.mBinding.rightIcon;
                Intrinsics.checkNotNullExpressionValue(rightIcon, "rightIcon");
                SFBaseImageView viewTabImage = this.mBinding.viewTabImage;
                Intrinsics.checkNotNullExpressionValue(viewTabImage, "viewTabImage");
                updateViewTabHeader(view, accTextRightContainer, rightTextView, rightIcon, viewTabImage);
            }
            hideFooterSubView();
        } else {
            this.reminderItemList.clear();
            if ((view != null ? view.getExternalConfig() : null) instanceof Map) {
                Object externalConfig = view.getExternalConfig();
                Map map = externalConfig instanceof Map ? (Map) externalConfig : null;
                Object orDefault = map != null ? map.getOrDefault("max_items", 0) : null;
                Double d10 = orDefault instanceof Double ? (Double) orDefault : null;
                int iDoubleValue = d10 != null ? (int) d10.doubleValue() : 0;
                if (iDoubleValue >= 1) {
                    HashMap<Object, Object> stateMap2 = view.getStateMap();
                    Object orDefault2 = stateMap2 != null ? stateMap2.getOrDefault(SFConstants.SHOW_SHIMMER, Boolean.FALSE) : null;
                    if (Intrinsics.areEqual(orDefault2 instanceof Boolean ? (Boolean) orDefault2 : null, Boolean.FALSE) && view.getItems().size() > iDoubleValue) {
                        view.getItems().subList(iDoubleValue, view.getItems().size()).clear();
                    }
                }
            }
            getAdapterPosition();
            if (StringsKt.equals("v1", this.storefrontUiType, true)) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ConstraintLayout accClParent = this.mBinding.accClParent;
                Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
                widgetUtil.updateContainerBackGround(view, context, accClParent, R.color.sf_white, getmCustomAction());
                ViewGroup.LayoutParams layoutParams = this.mBinding.accRvThinBanner.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    if (TextUtils.isEmpty(view != null ? view.getTitle() : null)) {
                        iConvertDpToPixel = ViewUtils.convertDpToPixel(8.0f, getContext());
                    } else {
                        iConvertDpToPixel = (!isCarouselTicker() || StringsKt.equals("v1", this.storefrontUiType, true)) ? ViewUtils.convertDpToPixel(5.0f, getContext()) : ViewUtils.convertDpToPixel(5.0f, getContext());
                    }
                    marginLayoutParams.topMargin = iConvertDpToPixel;
                }
                handleSubView(view);
                if (view != null) {
                    LinearLayout accTextRightContainer2 = this.mBinding.accTextRightContainer;
                    Intrinsics.checkNotNullExpressionValue(accTextRightContainer2, "accTextRightContainer");
                    TextView rightTextView2 = this.mBinding.rightTextView;
                    Intrinsics.checkNotNullExpressionValue(rightTextView2, "rightTextView");
                    SFBaseImageView rightIcon2 = this.mBinding.rightIcon;
                    Intrinsics.checkNotNullExpressionValue(rightIcon2, "rightIcon");
                    SFBaseImageView viewTabImage2 = this.mBinding.viewTabImage;
                    Intrinsics.checkNotNullExpressionValue(viewTabImage2, "viewTabImage");
                    updateViewTabHeader(view, accTextRightContainer2, rightTextView2, rightIcon2, viewTabImage2);
                }
            } else {
                this.mBinding.accTextRightContainer.setVisibility(8);
                hideFooterSubView();
            }
            if (this.reminderHelper.isReminderListEmpty()) {
                removeWidgetIfCountIsZero(0, getAbsoluteAdapterPosition(), view);
                return;
            }
        }
        updateFooter2View(view);
    }

    public final ChipViewAdapter getChipAdapter() {
        return this.chipAdapter;
    }

    public final SeekBar getCustomSeekbar() {
        return this.customSeekbar;
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public SFItemRVAdapter getItemAdapter(RecyclerView recyclerView, CustomAction customAction, IGAHandlerListener gaListener, int widgetType, String storefrontUiType) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        Intrinsics.checkNotNullParameter(gaListener, "gaListener");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        recyclerView.setItemAnimator(null);
        return new SimpleCarouselRVAdapter(null, new ArrayList(), gaListener, null, customAction, storefrontUiType, widgetType);
    }

    public final LytCustomSeekbarBinding getLytCustomSeekbarBinding() {
        return this.lytCustomSeekbarBinding;
    }

    public final ItemBorderCardRootRvV1Binding getMBinding() {
        return this.mBinding;
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + SimpleCarouselVHWithIndicator.class.getSimpleName();
    }

    public final ArrayList<Item> getReminderItemList() {
        return this.reminderItemList;
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (view != null) {
            view.getTitle();
        }
        super.onViewAttachedToWindow(holder, view);
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, view);
        this.reminderHelper.cleanup();
        ComposeView composeView = this.footer2ComposeView;
        if (composeView != null) {
            composeView.disposeComposition();
        }
    }

    public final void postEvent(com.paytm.eventflux.sdk.HicDZW sfEventType, SFEventModel sfEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        Intrinsics.checkNotNull(sfEventType);
        n1vNRFSd.uTIfLNK0(this, sfEventType, sfEventModel);
        unRegisterPublisher();
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String data) {
        List<Item> items;
        String str = this.TAG;
        ChipViewAdapter chipViewAdapter = this.chipAdapter;
        Intrinsics.checkNotNull(chipViewAdapter);
        List<Item> items2 = chipViewAdapter.getItems();
        ChipViewAdapter chipViewAdapter2 = this.chipAdapter;
        Intrinsics.checkNotNull(chipViewAdapter2);
        LogUtils.d(str, "refreshReminder " + chipViewAdapter + " chipAdapter.getItems() " + items2 + " chipAdapter.getView() " + chipViewAdapter2.getView());
        ChipViewAdapter chipViewAdapter3 = this.chipAdapter;
        if (chipViewAdapter3 != null && chipViewAdapter3 != null && (items = chipViewAdapter3.getItems()) != null && (!items.isEmpty())) {
            ChipViewAdapter chipViewAdapter4 = this.chipAdapter;
            if ((chipViewAdapter4 != null ? chipViewAdapter4.getView() : null) != null) {
                ArrayList arrayList = new ArrayList();
                ChipViewAdapter chipViewAdapter5 = this.chipAdapter;
                Intrinsics.checkNotNull(chipViewAdapter5);
                arrayList.addAll(chipViewAdapter5.getItems());
                LogUtils.d(this.TAG, "refreshReminder org list " + arrayList.size());
                ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(new RecoUtils(), arrayList, false, 2, null);
                LogUtils.d(this.TAG, "refreshReminder filtered list " + filteredItemList$default.size());
                if (filteredItemList$default.isEmpty()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.view.viewholder.IeqQhX
                        @Override // java.lang.Runnable
                        public final void run() {
                            SimpleCarouselVHWithIndicator.refreshReminder$lambda$14();
                        }
                    });
                }
                ChipViewAdapter chipViewAdapter6 = this.chipAdapter;
                Intrinsics.checkNotNull(chipViewAdapter6);
                ChipViewAdapter chipViewAdapter7 = this.chipAdapter;
                Intrinsics.checkNotNull(chipViewAdapter7);
                chipViewAdapter6.setItems(filteredItemList$default, chipViewAdapter7.getView());
                return;
            }
        }
        LogUtils.d(this.TAG, "chipAdapter.getView() is null ");
    }

    public final void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String uniqueId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ChipViewAdapter chipViewAdapter = this.chipAdapter;
        Intrinsics.checkNotNull(chipViewAdapter);
        if (chipViewAdapter.getView() == null) {
            LogUtils.d(this.TAG, "chipAdapter.getView() is null ");
            return;
        }
        LogUtils.d(this.TAG, "removeReminder before remove size " + this.reminderItemList.size());
        Iterator<Item> it2 = this.reminderItemList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Item next = it2.next();
            String str = this.TAG;
            ChipViewAdapter chipViewAdapter2 = this.chipAdapter;
            Intrinsics.checkNotNull(chipViewAdapter2);
            View view = chipViewAdapter2.getView();
            Intrinsics.checkNotNull(view);
            LogUtils.d(str, "removeReminder uniqueId " + uniqueId + " title " + view.getTitle() + " item.getUniqueId() " + next.getUniqueId());
            if (Intrinsics.areEqual(next.getUniqueId(), uniqueId)) {
                it2.remove();
            }
        }
        LogUtils.d(this.TAG, "removeReminder after remove size " + this.reminderItemList.size());
        ChipViewAdapter chipViewAdapter3 = this.chipAdapter;
        Intrinsics.checkNotNull(chipViewAdapter3);
        ArrayList<Item> arrayList = this.reminderItemList;
        ChipViewAdapter chipViewAdapter4 = this.chipAdapter;
        Intrinsics.checkNotNull(chipViewAdapter4);
        chipViewAdapter3.setItems(arrayList, chipViewAdapter4.getView());
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderCapable
    public void removeWidget(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        removeWidgetIfCountIsZero(this.reminderHelper.getFilteredReminderItems().size(), getAbsoluteAdapterPosition(), view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void resetWidgetState() {
        SFItemRVAdapter sFItemRVAdapter;
        if (this.recyclerView == null || (sFItemRVAdapter = this.adapter) == null || sFItemRVAdapter.getItemCount() <= 0) {
            return;
        }
        resetRecyclerViewState(this.recyclerView);
    }

    public final void setChipAdapter(ChipViewAdapter chipViewAdapter) {
        this.chipAdapter = chipViewAdapter;
    }

    public final void setCustomSeekbar(SeekBar seekBar) {
        this.customSeekbar = seekBar;
    }

    public final void setLytCustomSeekbarBinding(LytCustomSeekbarBinding lytCustomSeekbarBinding) {
        this.lytCustomSeekbarBinding = lytCustomSeekbarBinding;
    }

    public final void setReminderItemList(ArrayList<Item> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.reminderItemList = arrayList;
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        ItemBorderCardRootRvV1Binding itemBorderCardRootRvV1Binding;
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
            List<Item> items = view.getItems();
            if ((items != null && !items.isEmpty()) || (itemBorderCardRootRvV1Binding = this.mBinding) == null || itemBorderCardRootRvV1Binding.getRoot() == null) {
                return;
            }
            this.mBinding.shimmerParent.setVisibility(0);
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.mBinding.shimmerImageview.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_E7F1F8), (96 & 4) != 0 ? 0 : HomeRevampV3.getWIDGET_CORNER_RADIUS(), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            ShimmerFrameLayout shimmerFrameLayout = this.mBinding.shimmerParent;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            shimmerFrameLayout.setBackground(widgetUtil.getCustomBackground(context2, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.transparent) : fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.white), (96 & 4) != 0 ? 0 : HomeRevampV3.getWIDGET_CORNER_RADIUS(), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            this.mBinding.accClParent.setPadding(-1, 0, -1, 0);
            this.mBinding.shimmerParent.yxejkub();
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mBinding.shimmerParent.setVisibility(8);
        this.mBinding.shimmerParent.mTWLV();
    }

    public final void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void updateAdapter(final View view) {
        if (!isCarouselTicker() || view == null) {
            if (view != null) {
                this.recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.NkLCk
                    @Override // java.lang.Runnable
                    public final void run() {
                        SimpleCarouselVHWithIndicator.updateAdapter$lambda$22$lambda$21(this.njNibPNp, view);
                    }
                });
            }
            super.updateAdapter(view);
            return;
        }
        this.currentView = view;
        ISFReminderHelper iSFReminderHelper = this.reminderHelper;
        iSFReminderHelper.updateView(view);
        ArrayList<Item> filteredReminderItems = iSFReminderHelper.getFilteredReminderItems();
        if (view.getExternalConfig() instanceof Map) {
            Object externalConfig = view.getExternalConfig();
            Map map = externalConfig instanceof Map ? (Map) externalConfig : null;
            Object orDefault = map != null ? map.getOrDefault("max_items", 0) : null;
            Double d10 = orDefault instanceof Double ? (Double) orDefault : null;
            int iDoubleValue = d10 != null ? (int) d10.doubleValue() : 0;
            if (iDoubleValue >= 1) {
                HashMap<Object, Object> stateMap = view.getStateMap();
                Object orDefault2 = stateMap != null ? stateMap.getOrDefault(SFConstants.SHOW_SHIMMER, Boolean.FALSE) : null;
                if (Intrinsics.areEqual(orDefault2 instanceof Boolean ? (Boolean) orDefault2 : null, Boolean.FALSE) && filteredReminderItems.size() > iDoubleValue) {
                    filteredReminderItems.subList(iDoubleValue, filteredReminderItems.size()).clear();
                }
            }
        }
        this.adapter.setData(view, filteredReminderItems, view.getId());
        Object orDefault3 = view.getStateMap().getOrDefault(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
        if (Intrinsics.areEqual(orDefault3 instanceof Boolean ? (Boolean) orDefault3 : null, Boolean.TRUE)) {
            return;
        }
        this.recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.JYfojWs
            @Override // java.lang.Runnable
            public final void run() {
                SimpleCarouselVHWithIndicator.updateAdapter$lambda$20(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void updateView(View view, androidx.databinding.VI3TfJlk binding) {
        super.updateView(view, binding);
        LytCustomSeekbarBinding lytCustomSeekbarBinding = this.lytCustomSeekbarBinding;
        if (lytCustomSeekbarBinding != null) {
            lytCustomSeekbarBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        }
        LytCustomSeekbarBinding lytCustomSeekbarBinding2 = this.lytCustomSeekbarBinding;
        if (lytCustomSeekbarBinding2 != null) {
            lytCustomSeekbarBinding2.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, this.customAction);
        }
        onViewAttachedToWindow(this, view);
    }

    private final void updateViewTabHeader(View view, LinearLayout container, TextView textView, ImageView imageView, ImageView imageViewBig) {
        int i10;
        ImageView imageView2;
        int i11;
        GradientDrawable widgetBackground;
        int i12;
        int i13;
        if (view.getViewTab() == null || view.getViewTab().getType() == null) {
            return;
        }
        view.getViewTab().getType();
        container.setVisibility(0);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        container.setForeground(widgetUtil.setCustomForeground(context, null, this.customAction));
        if (StringsKt.equals("v1", this.storefrontUiType, true)) {
            ExtensionUtils.INSTANCE.setCustomFont(textView, getContext(), gVZkz.zaYMvzQEd);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = p497q7.LNd998w.osx7Pl0E(16);
                layoutParams.height = p497q7.LNd998w.osx7Pl0E(16);
            } else {
                layoutParams = null;
            }
            imageView.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(p497q7.LNd998w.osx7Pl0E(2));
            } else {
                marginLayoutParams = null;
            }
            textView.setLayoutParams(marginLayoutParams);
        }
        widgetUtil.resetViewTabCtaImageLayout(imageViewBig, 24);
        String type = view.getViewTab().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = type.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -450004177:
                i10 = 8;
                if (lowerCase.equals("metadata")) {
                    String vpaFromMeta = SFUtils.getVpaFromMeta(view.getPageMeta());
                    Item item = new Item();
                    item.setmName(view.getViewTab().getLabel());
                    Item.LayoutData layoutData = new Item.LayoutData();
                    layoutData.setmLabel(vpaFromMeta);
                    layoutData.setTextColor(view.getViewTab().getTextColour());
                    item.setLayout(layoutData);
                    item.setUrl(view.getViewTab().getUrl());
                    item.setmImageUrl(view.getViewTab().getImageUrl());
                    setVPAOnRightContainer(item, view, container, textView, imageView);
                    imageViewBig.setVisibility(8);
                    return;
                }
                container.setVisibility(i10);
            case 3556653:
                if (!lowerCase.equals("text")) {
                    i10 = 8;
                    container.setVisibility(i10);
                }
                if (TextUtils.isEmpty(view.getViewTab().getLabel())) {
                    imageView2 = imageViewBig;
                    i11 = 8;
                    container.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(view.getViewTab().getLabel());
                    SFPalette.TEXT text = SFPalette.TEXT.VIEW_TAB_COLOR;
                    ViewTab viewTab = view.getViewTab();
                    setTextColor(textView, text, viewTab != null ? viewTab.getTextColour() : null, getViewTabFallbackColor());
                    if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                        imageView2 = imageViewBig;
                        i11 = 8;
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        ImageUtility imageUtility = ImageUtility.getInstance();
                        String imageUrl = view.getViewTab().getImageUrl();
                        Context context2 = getContext();
                        String verticalName = view.getVerticalName();
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        CustomAction customAction = this.customAction;
                        Intrinsics.checkNotNull(customAction);
                        imageView2 = imageViewBig;
                        i11 = 8;
                        imageUtility.loadImageWithPlaceHolder(imageView, imageUrl, 0, false, context2, verticalName, WidgetUtil.getFallbackDrawable(context3, customAction), null, null);
                        imageView.setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(getContext(), R.string.sf_more_options_accsblty));
                    }
                    SFPalette.BG bg2 = SFPalette.BG.VIEW_TAB_BG_COLOR;
                    ViewTab viewTab2 = view.getViewTab();
                    int iResolveColorInVH = resolveColorInVH(bg2, viewTab2 != null ? viewTab2.getBgColor() : null, defaultPillBgColor());
                    Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.widget_border);
                    if (drawableOsx7Pl0E != null) {
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        widgetBackground = widgetUtil.setWidgetBackground(context4, iResolveColorInVH, drawableOsx7Pl0E);
                    } else {
                        widgetBackground = null;
                    }
                    container.setBackground(widgetBackground);
                    if (container.getBackground() instanceof GradientDrawable) {
                        SFPaletteUtility.setSfBorderColor(container, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_TAB_BORDER_COLOR, R.color.transparent, view.getViewTab().getBorderColor(), getmCustomAction()), Float.valueOf(1.0f));
                    }
                    container.setClickable(!TextUtils.isEmpty(view.getViewTab().getUrl()));
                    if (TextUtils.isEmpty(view.getViewTab().getBgColor()) && TextUtils.isEmpty(view.getViewTab().getBorderColor())) {
                        updateContainerAsPill(false, container);
                    } else {
                        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(i11);
                        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(i11);
                        if (!TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                            iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(4);
                        }
                        container.setPadding(iOsx7Pl0E, container.getPaddingTop(), iOsx7Pl0E2, container.getPaddingBottom());
                        updateContainerAsPill(true, container);
                    }
                }
                imageView2.setVisibility(i11);
                return;
            case 100313435:
                if (!lowerCase.equals("image")) {
                    i10 = 8;
                    container.setVisibility(i10);
                }
                if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                    i12 = 8;
                    container.setVisibility(8);
                } else {
                    imageViewBig.setVisibility(0);
                    i12 = 8;
                    ClickableRVChildViewHolder.setImageUrl(imageViewBig, view.getViewTab().getImageUrl(), 0, false, true, R.drawable.picasso_default_placeholder, getContext(), false, this.customAction, true);
                    imageViewBig.setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(getContext(), R.string.sf_more_options_accsblty));
                    container.setClickable(true ^ TextUtils.isEmpty(view.getViewTab().getUrl()));
                }
                imageView.setVisibility(i12);
                textView.setVisibility(i12);
                return;
            case 1313261916:
                if (lowerCase.equals(SFConstants.TYPE_BIG_IMAGE)) {
                    if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                        i13 = 8;
                        container.setVisibility(8);
                    } else {
                        imageViewBig.setVisibility(0);
                        widgetUtil.applyViewTabBigImageDimensions(imageViewBig);
                        i13 = 8;
                        ClickableRVChildViewHolder.setImageUrl(imageViewBig, view.getViewTab().getImageUrl(), 0, false, true, R.drawable.picasso_default_placeholder, getContext(), false, this.customAction, true);
                        imageViewBig.setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(getContext(), R.string.sf_more_options_accsblty));
                        container.setClickable(true ^ TextUtils.isEmpty(view.getViewTab().getUrl()));
                    }
                    imageView.setVisibility(i13);
                    textView.setVisibility(i13);
                    return;
                }
                break;
        }
        i10 = 8;
        container.setVisibility(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshReminder$lambda$14() {
    }
}
