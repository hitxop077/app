package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.SfLayoutInfoBar2xBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.util.UpiLiteUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJO\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010'\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010&\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J\u007f\u00100\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b5\u00104J\u001f\u00106\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107J1\u00109\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0017H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010>J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020@2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010BJ\u0017\u0010D\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\u000eJ\u0017\u0010E\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010\u000eJ7\u0010I\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010F\u001a\u00020!2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\fH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\bM\u0010\u000eJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u001f\u0010T\u001a\u00020\f2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020QH\u0016¢\u0006\u0004\bT\u0010UJ\u0019\u0010X\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0017H\u0016¢\u0006\u0004\bZ\u0010<J\u000f\u0010[\u001a\u00020!H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b]\u0010\u000eJ\u0017\u0010^\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b^\u0010\u000eJ\u0017\u0010_\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b_\u0010\u000eJ\u0019\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020!H\u0016¢\u0006\u0004\be\u0010\\J\u0011\u0010f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\bf\u0010gJ\u0011\u0010h\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bh\u0010iJ\u0011\u0010j\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bj\u0010kJ\u0011\u0010l\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bl\u0010kJ\u0011\u0010m\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bm\u0010nJ\u0011\u0010o\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bo\u0010pJ\u0011\u0010q\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bq\u0010iJ\u0011\u0010r\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\br\u0010nJ\u0011\u0010s\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bs\u0010iJ\u0011\u0010t\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bt\u0010uJ\u0011\u0010v\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bv\u0010nJ\u0011\u0010w\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\bw\u0010xJ\u0011\u0010y\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\by\u0010kJ\u0011\u0010z\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bz\u0010nJ\u0011\u0010{\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b{\u0010nJ\u0011\u0010|\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b|\u0010xJ\u0011\u0010}\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b}\u0010nJ\u0011\u0010~\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b~\u0010iJ\u0012\u0010\u007f\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0013\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0005\b\u0081\u0001\u0010iJ%\u0010\u0083\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020\u001bH\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0087\u0001J3\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u000202H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J+\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0007\u0010\u0082\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008b\u0001J*\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008c\u0001J%\u0010\u008e\u0001\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u008d\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010`2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0090\u0001\u0010bR\u0019\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010gR\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0093\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0017\u0010\u0096\u0001\u001a\u00020!8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u0098\u0001\u001a\u00020!8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0097\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0017\u0010\u009b\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0097\u0001R!\u0010¡\u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R#\u0010©\u0001\u001a\u0005\u0018\u00010¥\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0001\u0010\u009e\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R#\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010\u009e\u0001\u001a\u0006\b«\u0001\u0010¨\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lnet/one97/storefront/view/viewholder/InfoBar2xVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "updateAccessibility", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "updateWidgetBg", "updateData", "Landroid/widget/TextView;", "label", "Landroid/widget/ImageView;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "pos", "Landroid/widget/ViewFlipper;", "leftViewFlipper", "Landroid/view/ViewGroup;", "accessibilityViewGroup", "setItemDataForLeftSide", "(Landroid/widget/TextView;Landroid/widget/ImageView;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/Item;ILandroid/widget/ViewFlipper;Landroid/view/ViewGroup;)V", "viewId", "viewFlipper", "", "title", "color", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "verticalName", "storefrontUIType", "createViewFlipperChild", "(ILandroid/widget/ViewFlipper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/ViewSwitcher;", "flipViewer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "flipLayout", "flipLabel", "flipIcon", "flipChevron", "setItemDataForRightSide", "(Landroid/widget/TextView;Landroid/widget/ImageView;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/Item;ILandroid/widget/ViewSwitcher;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/ViewGroup;)V", "", "shouldAnimateLeftSideItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "shouldAnimateRightSideItem", "setIcon", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/widget/ImageView;)V", "labelText", "setLabelText", "(Landroid/widget/TextView;Lnet/one97/storefront/modal/sfcommon/Item;ILjava/lang/String;)V", "defaultLabelColor", "()I", "setUpLeftSideAddMoneyAnimation", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/Item;)V", "setUpRightSideVpaAnimation", "Ljava/lang/Runnable;", "createRightSideAnimationRunnable", "(Lnet/one97/storefront/modal/sfcommon/View;)Ljava/lang/Runnable;", "createRightSideFlickerAnimationRunnable", "repeatRightSideSwitchAnimation", "repeatRightSideBlinkAnimation", "eventAction", "eventLabel", "eventLabel2", "sendCustomEvent", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "updateWidgetForDarkType", "()V", "doBinding", "", "getRadius", "()F", "Landroid/graphics/drawable/GradientDrawable;", "shape", "gd", "setBG", "(Landroid/graphics/drawable/GradientDrawable;Landroid/graphics/drawable/GradientDrawable;)V", "Lnet/one97/storefront/modal/sfcommon/MetaLayout;", "it", "updateWidget", "(Lnet/one97/storefront/modal/sfcommon/MetaLayout;)V", "getDefaultBgColor", "getEventAction", "()Ljava/lang/String;", "startShimmer", "stopShimmer", "inValidConfig", "Landroid/view/View;", "getWidgetView", "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View;", "handleInfoBarCTAClick", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "getClickEventName", "getBinding", "()Landroidx/databinding/VI3TfJlk;", "getChildOne", "()Landroid/view/ViewGroup;", "getLabel", "()Landroid/widget/TextView;", "getLabelTwo", "getIcon", "()Landroid/widget/ImageView;", "getViewFlipperLeft", "()Landroid/widget/ViewFlipper;", "getLlChildOne", "getLlIconTwo", "getLlChildTwo", "getViewSwitcherFlipTwo", "()Landroid/widget/ViewSwitcher;", "getIconTwo", "getFlipLlChildTwo", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "getFlipLabelTwo", "getChevronTwo", "getIconTwoRight", "getFlipChildTwo", "getFlipIconTwo", "getParentViewGroup", "getDivider", "()Landroid/view/View;", "getLLRoot", "viewGroup", "setPillBG", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/view/ViewGroup;)V", "updateForeground", "(Landroid/widget/TextView;)V", "(Landroid/view/ViewGroup;)V", SFConstants.LEFT, "settingClick", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/widget/TextView;IZ)V", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/view/ViewGroup;I)V", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/widget/ViewFlipper;I)V", "position", "fireOmAdsPromotionImpression", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "getWidgetViewForTooltip", "Landroidx/databinding/VI3TfJlk;", "getViewBinding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "isShimmer", "Landroid/view/View;", "FIRST_TIME_RIGHT_SIDE_ANIMATION", "Ljava/lang/String;", "RIGHT_ANIMATION_COUNT", "MAX_ITERATIONS", "I", RkpDetection.RKP_TAG, "Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getHandler", "()Landroid/os/Handler;", "handler", "Lnet/one97/storefront/databinding/SfLayoutInfoBar2xBinding;", "binding", "Lnet/one97/storefront/databinding/SfLayoutInfoBar2xBinding;", "Landroid/view/animation/Animation;", "inAnimation$delegate", "getInAnimation", "()Landroid/view/animation/Animation;", "inAnimation", "outAnimation$delegate", "getOutAnimation", "outAnimation", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class InfoBar2xVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final String FIRST_TIME_RIGHT_SIDE_ANIMATION;
    private int MAX_ITERATIONS;
    private final String RIGHT_ANIMATION_COUNT;
    private final String TAG;
    private SfLayoutInfoBar2xBinding binding;
    private final CustomAction customAction;

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    private final Lazy handler;

    /* JADX INFO: renamed from: inAnimation$delegate, reason: from kotlin metadata */
    private final Lazy inAnimation;
    private View isShimmer;

    /* JADX INFO: renamed from: outAnimation$delegate, reason: from kotlin metadata */
    private final Lazy outAnimation;
    private final androidx.databinding.VI3TfJlk viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoBar2xVH(androidx.databinding.VI3TfJlk viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.customAction = customAction;
        this.FIRST_TIME_RIGHT_SIDE_ANIMATION = "firstTimeRightSideAnimation";
        this.RIGHT_ANIMATION_COUNT = "rightAnimationCount";
        this.MAX_ITERATIONS = 4;
        String simpleName = InfoBar2xVH.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
        this.handler = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InfoBar2xVH.handler_delegate$lambda$0();
            }
        });
        if (viewBinding instanceof SfLayoutInfoBar2xBinding) {
            this.binding = (SfLayoutInfoBar2xBinding) viewBinding;
        }
        this.inAnimation = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InfoBar2xVH.inAnimation_delegate$lambda$33(this.njNibPNp);
            }
        });
        this.outAnimation = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InfoBar2xVH.outAnimation_delegate$lambda$35(this.njNibPNp);
            }
        });
    }

    private final Runnable createRightSideAnimationRunnable(final net.one97.storefront.modal.sfcommon.View view) {
        return new Runnable() { // from class: net.one97.storefront.view.viewholder.QChIE25g
            @Override // java.lang.Runnable
            public final void run() {
                InfoBar2xVH.createRightSideAnimationRunnable$lambda$36(this.njNibPNp, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRightSideAnimationRunnable$lambda$36(InfoBar2xVH infoBar2xVH, net.one97.storefront.modal.sfcommon.View view) {
        if (infoBar2xVH.viewBinding != null) {
            ViewSwitcher viewSwitcherFlipTwo = infoBar2xVH.getViewSwitcherFlipTwo();
            if (viewSwitcherFlipTwo != null) {
                viewSwitcherFlipTwo.showNext();
            }
            Object obj = view.getStateMap().get(infoBar2xVH.FIRST_TIME_RIGHT_SIDE_ANIMATION);
            if (!Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                infoBar2xVH.repeatRightSideBlinkAnimation(view);
                return;
            }
            ConstraintLayout flipChildTwo = infoBar2xVH.getFlipChildTwo();
            if (flipChildTwo != null) {
                flipChildTwo.setVisibility(8);
            }
            ConstraintLayout flipChildTwo2 = infoBar2xVH.getFlipChildTwo();
            if (flipChildTwo2 != null) {
                flipChildTwo2.setClickable(false);
            }
        }
    }

    private final Runnable createRightSideFlickerAnimationRunnable(final net.one97.storefront.modal.sfcommon.View view) {
        return new Runnable() { // from class: net.one97.storefront.view.viewholder.CWlPQz9u
            @Override // java.lang.Runnable
            public final void run() {
                InfoBar2xVH.createRightSideFlickerAnimationRunnable$lambda$38(this.njNibPNp, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRightSideFlickerAnimationRunnable$lambda$38(InfoBar2xVH infoBar2xVH, net.one97.storefront.modal.sfcommon.View view) {
        Context context;
        if (infoBar2xVH.viewBinding != null && (context = infoBar2xVH.getContext()) != null) {
            HashMap<Object, Object> stateMap = view.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(infoBar2xVH.FIRST_TIME_RIGHT_SIDE_ANIMATION, Boolean.TRUE);
            ViewSwitcher viewSwitcherFlipTwo = infoBar2xVH.getViewSwitcherFlipTwo();
            Integer numValueOf = viewSwitcherFlipTwo != null ? Integer.valueOf(viewSwitcherFlipTwo.getDisplayedChild()) : null;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.sf_blink_anim);
            if (numValueOf != null && numValueOf.intValue() == 1) {
                TextView flipLabelTwo = infoBar2xVH.getFlipLabelTwo();
                if (flipLabelTwo != null) {
                    flipLabelTwo.startAnimation(animationLoadAnimation);
                }
                ImageView flipIconTwo = infoBar2xVH.getFlipIconTwo();
                if (flipIconTwo != null) {
                    flipIconTwo.startAnimation(animationLoadAnimation);
                }
            } else {
                TextView flipLabelTwo2 = infoBar2xVH.getFlipLabelTwo();
                if (flipLabelTwo2 != null) {
                    flipLabelTwo2.clearAnimation();
                }
                ImageView flipIconTwo2 = infoBar2xVH.getFlipIconTwo();
                if (flipIconTwo2 != null) {
                    flipIconTwo2.clearAnimation();
                }
            }
        }
        infoBar2xVH.repeatRightSideSwitchAnimation(view);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    private final void createViewFlipperChild(int viewId, ViewFlipper viewFlipper, String title, String color, String imageUrl, String verticalName, String storefrontUIType) {
        MetaDetails metaDetails;
        Object next;
        Object next2;
        ISFContainerDataProvider isfContainerDataProvider;
        if (viewFlipper != null) {
            viewFlipper.getChildCount();
        }
        LinearLayout linearLayout = viewFlipper != null ? (LinearLayout) viewFlipper.findViewById(viewId) : null;
        CustomAction customAction = this.customAction;
        if ((customAction != null ? customAction.getIsfContainerDataProvider() : null) == null) {
            metaDetails = null;
        } else {
            ISFContainerDataProvider isfContainerDataProvider2 = this.customAction.getIsfContainerDataProvider();
            if ((isfContainerDataProvider2 != null ? isfContainerDataProvider2.getMetaDetails() : null) == null || (isfContainerDataProvider = this.customAction.getIsfContainerDataProvider()) == null) {
                metaDetails = null;
            } else {
                metaDetails = isfContainerDataProvider.getMetaDetails();
            }
        }
        if (linearLayout != null) {
            Iterator it2 = androidx.core.view.D4KLUvX.aXYSYCVY(linearLayout).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                View view = (View) next;
                if ((view instanceof TextView) && Intrinsics.areEqual(((TextView) view).getTag(), SFConstants.DYNAMIC_TEXTVIEW)) {
                    break;
                }
            }
            TextView textView = next instanceof TextView ? (TextView) next : null;
            if (textView != null) {
                textView.setText(title);
            }
            if (textView != null) {
                textView.setTextColor(SFSColorUtils.getParsedColor(color, getContext(), defaultLabelColor()));
            }
            Iterator it3 = androidx.core.view.D4KLUvX.aXYSYCVY(linearLayout).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                View view2 = (View) next2;
                if ((view2 instanceof SFBaseImageView) && Intrinsics.areEqual(((SFBaseImageView) view2).getTag(), SFConstants.DYNAMIC_IMAGEVIEW)) {
                    break;
                }
            }
            SFBaseImageView sFBaseImageView = next2 instanceof SFBaseImageView ? (SFBaseImageView) next2 : null;
            if (sFBaseImageView != null) {
                ImageUtility.getInstance().loadImageWithOutCornerRadius(sFBaseImageView, imageUrl, false, getContext(), verticalName, metaDetails);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.setId(viewId);
        linearLayout2.setOrientation(0);
        linearLayout2.setImportantForAccessibility(2);
        updateForeground(linearLayout2);
        linearLayout2.setGravity(8388611);
        linearLayout2.setGravity(16);
        TextView textView2 = new TextView(getContext());
        textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textView2.setTag(SFConstants.DYNAMIC_TEXTVIEW);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setClickable(false);
        textView2.setImportantForAccessibility(2);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 12.0f);
        textView2.setVisibility(0);
        textView2.setText(title);
        ExtensionUtils.INSTANCE.setCustomFont(textView2, textView2.getContext(), SFConstants.INTER_MEDIUM);
        textView2.setTextColor(SFSColorUtils.getParsedColor(color, textView2.getContext(), defaultLabelColor()));
        linearLayout2.addView(textView2);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageView sFBaseImageView2 = new SFBaseImageView(context, null);
        Resources resources = sFBaseImageView2.getResources();
        int i10 = R.dimen.dimen_16dp;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(resources.getDimensionPixelSize(i10), sFBaseImageView2.getResources().getDimensionPixelSize(i10));
        layoutParams.setMargins(p497q7.LNd998w.osx7Pl0E(6), layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
        sFBaseImageView2.setTag(SFConstants.DYNAMIC_IMAGEVIEW);
        sFBaseImageView2.setLayoutParams(layoutParams);
        sFBaseImageView2.setVisibility(0);
        sFBaseImageView2.setFocusable(false);
        sFBaseImageView2.setImportantForAccessibility(2);
        if (!TextUtils.isEmpty(imageUrl)) {
            ImageUtility.getInstance().loadImageWithOutCornerRadius(sFBaseImageView2, imageUrl, false, getContext(), verticalName, metaDetails);
            linearLayout2.addView(sFBaseImageView2);
        }
        if (viewFlipper != null) {
            viewFlipper.addView(linearLayout2);
        }
    }

    private final int defaultLabelColor() {
        return R.color.title_color_regular;
    }

    private final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    private final Animation getInAnimation() {
        return (Animation) this.inAnimation.getValue();
    }

    private final Animation getOutAnimation() {
        return (Animation) this.outAnimation.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler handler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Animation inAnimation_delegate$lambda$33(InfoBar2xVH infoBar2xVH) {
        Context context = infoBar2xVH.getContext();
        if (context != null) {
            return AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_in);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Animation outAnimation_delegate$lambda$35(InfoBar2xVH infoBar2xVH) {
        Context context = infoBar2xVH.getContext();
        if (context != null) {
            return AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_out);
        }
        return null;
    }

    private final void repeatRightSideBlinkAnimation(net.one97.storefront.modal.sfcommon.View view) {
        getHandler().postDelayed(createRightSideFlickerAnimationRunnable(view), 250L);
    }

    private final void repeatRightSideSwitchAnimation(net.one97.storefront.modal.sfcommon.View view) {
        getHandler().postDelayed(createRightSideAnimationRunnable(view), 1750L);
    }

    private final void sendCustomEvent(Item item, String eventAction, String eventLabel, String eventLabel2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", eventAction);
        if (eventLabel != null) {
            map.put("event_label", eventLabel);
        }
        if (eventLabel2 != null) {
            map.put("event_label2", eventLabel2);
        }
        map.put("vertical_name", item.getVerticalName());
        map.put("screenName", item.getScreenName());
        map.put("view_id", item.getParentId());
        map.put("item_id", item.getmId());
        map.put(GAUtil.EVENT, "custom_event");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, getContext());
    }

    public static /* synthetic */ void sendCustomEvent$default(InfoBar2xVH infoBar2xVH, Item item, String str, String str2, String str3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCustomEvent");
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        infoBar2xVH.sendCustomEvent(item, str, str2, str3);
    }

    private final void setIcon(Item item, ImageView icon) {
        String str = item.getmImageUrl();
        if (str == null || str.length() == 0) {
            icon.setVisibility(8);
            return;
        }
        Object orDefault = item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        ImageUtility.getInstance().loadImageWithOutCornerRadius(icon, item.getmImageUrl(), false, getContext(), item.getVerticalName(), orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null);
        icon.setVisibility(0);
    }

    private final void setItemDataForLeftSide(TextView label, ImageView icon, net.one97.storefront.modal.sfcommon.View view, Item item, int pos, ViewFlipper leftViewFlipper, ViewGroup accessibilityViewGroup) {
        String str;
        StringBuilder sb2;
        ViewFlipper viewFlipper;
        InfoBar2xVH infoBar2xVH = this;
        Item.LayoutData layout = item.getLayout();
        String str2 = layout != null ? layout.getmLabel() : null;
        label.setVisibility(0);
        String string = item.getmName() + " " + str2;
        if (infoBar2xVH.shouldAnimateLeftSideItem(item)) {
            ImageView iconTwoRight = infoBar2xVH.getIconTwoRight();
            if (iconTwoRight != null) {
                iconTwoRight.setVisibility(8);
            }
            boolean zCheckLowBalanceAnimationFlag = SFUtils.checkLowBalanceAnimationFlag(item);
            boolean zCheckAddMoneyAnimationFlag = SFUtils.checkAddMoneyAnimationFlag(item);
            String textColorBasedOnAnimationFlags = new UpiLiteUtils().getTextColorBasedOnAnimationFlags(item, zCheckLowBalanceAnimationFlag, zCheckAddMoneyAnimationFlag);
            String str3 = item.getmAltImageUrl();
            String verticalName = item.getVerticalName();
            String storefrontUIType = infoBar2xVH.getStorefrontUIType();
            Intrinsics.checkNotNullExpressionValue(storefrontUIType, "getStorefrontUIType(...)");
            infoBar2xVH.createViewFlipperChild(1, leftViewFlipper, str2, textColorBasedOnAnimationFlags, str3, verticalName, storefrontUIType);
            String str4 = str2;
            label.setText(item.getmName() + " ");
            Item.LayoutData layout2 = item.getLayout();
            label.setTextColor(SFSColorUtils.getParsedColor(layout2 != null ? layout2.getTextColor() : null, getContext(), defaultLabelColor()));
            StringBuilder sb3 = new StringBuilder(item.getmName() + " " + str4);
            if (zCheckLowBalanceAnimationFlag) {
                String itemSubtitle = item.getItemSubtitle();
                Item.LayoutData layout3 = item.getLayout();
                String nameTextColor = layout3 != null ? layout3.getNameTextColor() : null;
                ItemCTA cta = item.getCta();
                String iconImageUrl = cta != null ? cta.getIconImageUrl() : null;
                String verticalName2 = item.getVerticalName();
                String storefrontUIType2 = getStorefrontUIType();
                Intrinsics.checkNotNullExpressionValue(storefrontUIType2, "getStorefrontUIType(...)");
                sb2 = sb3;
                createViewFlipperChild(3, leftViewFlipper, itemSubtitle, nameTextColor, iconImageUrl, verticalName2, storefrontUIType2);
                sb2.append(" " + item.getItemSubtitle());
            } else {
                sb2 = sb3;
            }
            if (zCheckAddMoneyAnimationFlag) {
                String label2 = item.getCta().getLabel();
                ItemCTA cta2 = item.getCta();
                String labelTextColor = cta2 != null ? cta2.getLabelTextColor() : null;
                String iconImageUrl2 = item.getCta().getIconImageUrl();
                String verticalName3 = item.getVerticalName();
                String storefrontUIType3 = getStorefrontUIType();
                Intrinsics.checkNotNullExpressionValue(storefrontUIType3, "getStorefrontUIType(...)");
                infoBar2xVH = this;
                viewFlipper = leftViewFlipper;
                infoBar2xVH.createViewFlipperChild(2, viewFlipper, label2, labelTextColor, iconImageUrl2, verticalName3, storefrontUIType3);
                sb2.append(" " + item.getCta().getLabel());
            } else {
                infoBar2xVH = this;
                viewFlipper = leftViewFlipper;
            }
            string = sb2.toString();
            if (viewFlipper != null) {
                viewFlipper.setVisibility(0);
            }
            infoBar2xVH.MAX_ITERATIONS = new UpiLiteUtils().updateIterationCount(zCheckAddMoneyAnimationFlag, zCheckLowBalanceAnimationFlag, item);
            infoBar2xVH.setUpLeftSideAddMoneyAnimation(view, item);
            infoBar2xVH.sendCustomEvent(item, infoBar2xVH.getEventAction(), zCheckAddMoneyAnimationFlag ? "add_money" : null, zCheckLowBalanceAnimationFlag ? GAUtil.LOW_BALANCE : null);
            if (viewFlipper != null) {
                infoBar2xVH.settingClick(item, viewFlipper, pos);
            }
            str = str4;
        } else {
            String str5 = str2;
            if (leftViewFlipper != null) {
                leftViewFlipper.setVisibility(8);
            }
            updateForeground(label);
            str = str5;
            infoBar2xVH.setLabelText(label, item, pos, str);
            if (TextUtils.isEmpty(item.getmAltImageUrl())) {
                ImageView iconTwoRight2 = infoBar2xVH.getIconTwoRight();
                if (iconTwoRight2 != null) {
                    iconTwoRight2.setVisibility(8);
                }
            } else {
                ImageView iconTwoRight3 = infoBar2xVH.getIconTwoRight();
                if (iconTwoRight3 != null) {
                    iconTwoRight3.setVisibility(0);
                }
                Object orDefault = item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
                ImageUtility.getInstance().loadImageWithOutCornerRadius(infoBar2xVH.getIconTwoRight(), item.getmAltImageUrl(), false, infoBar2xVH.getContext(), item.getVerticalName(), orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null);
            }
        }
        infoBar2xVH.settingClick(item, label, pos, true);
        CommonViewBindings.setAccessibilityItemContentDescription(accessibilityViewGroup, item, string, str);
        infoBar2xVH.setIcon(item, icon);
        infoBar2xVH.handleGAImpression(item, pos);
    }

    public static /* synthetic */ void setItemDataForLeftSide$default(InfoBar2xVH infoBar2xVH, TextView textView, ImageView imageView, net.one97.storefront.modal.sfcommon.View view, Item item, int i10, ViewFlipper viewFlipper, ViewGroup viewGroup, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setItemDataForLeftSide");
        }
        if ((i11 & 32) != 0) {
            viewFlipper = null;
        }
        if ((i11 & 64) != 0) {
            viewGroup = null;
        }
        infoBar2xVH.setItemDataForLeftSide(textView, imageView, view, item, i10, viewFlipper, viewGroup);
    }

    private final void setItemDataForRightSide(TextView label, ImageView icon, net.one97.storefront.modal.sfcommon.View view, Item item, int pos, ViewSwitcher flipViewer, ConstraintLayout flipLayout, TextView flipLabel, ImageView flipIcon, ImageView flipChevron, ViewGroup accessibilityViewGroup) {
        Item.LayoutData layout = item.getLayout();
        String str = layout != null ? layout.getmLabel() : null;
        setLabelText(label, item, pos, str);
        settingClick(item, label, pos, false);
        CommonViewBindings.setAccessibilityItemContentDescription(accessibilityViewGroup, item, item.getmName() + " " + str, str);
        Object orDefault = item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
        if (shouldAnimateRightSideItem(item)) {
            if (flipLayout != null) {
                flipLayout.setVisibility(0);
            }
            if (flipLayout != null) {
                flipLayout.setClickable(true);
            }
            ItemCTA cta = item.getCta();
            if (flipLabel != null) {
                flipLabel.setText(cta.getLabel());
            }
            if (flipLabel != null) {
                flipLabel.setTextColor(SFSColorUtils.getParsedColor(cta.getLabelTextColor(), getContext(), defaultLabelColor()));
            }
            String imageUrl = cta.getImageUrl();
            if (imageUrl != null && imageUrl.length() != 0) {
                ImageUtility.getInstance().loadImageWithOutCornerRadius(flipIcon, cta.getImageUrl(), false, getContext(), item.getVerticalName(), metaDetails);
                if (flipIcon != null) {
                    flipIcon.setVisibility(0);
                }
            } else if (flipIcon != null) {
                flipIcon.setVisibility(8);
            }
            String iconImageUrl = cta.getIconImageUrl();
            if (iconImageUrl != null && iconImageUrl.length() != 0) {
                ImageUtility.getInstance().loadImageWithOutCornerRadius(flipChevron, cta.getIconImageUrl(), false, getContext(), item.getVerticalName(), metaDetails);
                if (flipChevron != null) {
                    flipChevron.setVisibility(0);
                }
            } else if (flipChevron != null) {
                flipChevron.setVisibility(8);
            }
            if (flipLayout != null) {
                settingClick(item, flipLayout, pos);
            }
            if (flipLabel != null) {
                flipLabel.setContentDescription(item.getCta().getLabel());
            }
            setUpRightSideVpaAnimation(view, item);
            if (flipLabel != null) {
                updateForeground(flipLabel);
            }
        } else {
            if (flipLayout != null) {
                flipLayout.setVisibility(8);
            }
            if (flipLayout != null) {
                flipLayout.setClickable(false);
            }
            if (flipViewer != null) {
                flipViewer.setTag("");
            }
        }
        setIcon(item, icon);
        handleGAImpression(item, pos);
        updateForeground(label);
    }

    public static /* synthetic */ void setItemDataForRightSide$default(InfoBar2xVH infoBar2xVH, TextView textView, ImageView imageView, net.one97.storefront.modal.sfcommon.View view, Item item, int i10, ViewSwitcher viewSwitcher, ConstraintLayout constraintLayout, TextView textView2, ImageView imageView2, ImageView imageView3, ViewGroup viewGroup, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setItemDataForRightSide");
        }
        if ((i11 & 32) != 0) {
            viewSwitcher = null;
        }
        if ((i11 & 64) != 0) {
            constraintLayout = null;
        }
        if ((i11 & 128) != 0) {
            textView2 = null;
        }
        if ((i11 & 256) != 0) {
            imageView2 = null;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            imageView3 = null;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            viewGroup = null;
        }
        infoBar2xVH.setItemDataForRightSide(textView, imageView, view, item, i10, viewSwitcher, constraintLayout, textView2, imageView2, imageView3, viewGroup);
    }

    private final void setLabelText(TextView label, Item item, int pos, String labelText) {
        label.setText("");
        String str = item.getmName();
        if (str != null && str.length() != 0) {
            SpannableString spannableString = new SpannableString(item.getmName());
            Item.LayoutData layout = item.getLayout();
            spannableString.setSpan(new ForegroundColorSpan(SFSColorUtils.getParsedColor(layout != null ? layout.getTextColor() : null, getContext(), defaultLabelColor())), 0, spannableString.length(), 33);
            label.append(spannableString);
        }
        if (labelText == null || labelText.length() == 0) {
            return;
        }
        SpannableString spannableString2 = new SpannableString(" " + labelText);
        Item.LayoutData layout2 = item.getLayout();
        spannableString2.setSpan(new ForegroundColorSpan(SFSColorUtils.getParsedColor(layout2 != null ? layout2.getLabelColor() : null, getContext(), defaultLabelColor())), 0, spannableString2.length(), 33);
        label.append(spannableString2);
    }

    private final void setUpLeftSideAddMoneyAnimation(final net.one97.storefront.modal.sfcommon.View view, Item item) {
        if (this.viewBinding != null) {
            ViewFlipper viewFlipperLeft = getViewFlipperLeft();
            if (Intrinsics.areEqual(viewFlipperLeft != null ? viewFlipperLeft.getTag() : null, SFConstants.IS_ANIMATING)) {
                return;
            }
            ViewFlipper viewFlipperLeft2 = getViewFlipperLeft();
            if (viewFlipperLeft2 != null) {
                viewFlipperLeft2.setTag(SFConstants.IS_ANIMATING);
            }
            getHandler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.ECK8f
                @Override // java.lang.Runnable
                public final void run() {
                    InfoBar2xVH.setUpLeftSideAddMoneyAnimation$lambda$28(this.njNibPNp);
                }
            }, 250L);
            Animation inAnimation = getInAnimation();
            if (inAnimation != null) {
                inAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.view.viewholder.InfoBar2xVH.setUpLeftSideAddMoneyAnimation.2
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        Object obj = view.getStateMap().get(this.RIGHT_ANIMATION_COUNT);
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = (num != null ? num.intValue() : 0) + 1;
                        String unused = this.TAG;
                        if (this.getViewBinding() != null && this.MAX_ITERATIONS <= iIntValue) {
                            String unused2 = this.TAG;
                            ViewFlipper viewFlipperLeft3 = this.getViewFlipperLeft();
                            if (viewFlipperLeft3 != null) {
                                viewFlipperLeft3.stopFlipping();
                            }
                        }
                        HashMap<Object, Object> stateMap = view.getStateMap();
                        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                        stateMap.put(this.RIGHT_ANIMATION_COUNT, Integer.valueOf(iIntValue));
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
            }
            getHandler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.ZTkvew3
                @Override // java.lang.Runnable
                public final void run() {
                    InfoBar2xVH.setUpLeftSideAddMoneyAnimation$lambda$29(this.njNibPNp);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLeftSideAddMoneyAnimation$lambda$28(InfoBar2xVH infoBar2xVH) {
        String str = infoBar2xVH.TAG;
        if (infoBar2xVH.getContext() != null) {
            ViewFlipper viewFlipperLeft = infoBar2xVH.getViewFlipperLeft();
            if (viewFlipperLeft != null) {
                viewFlipperLeft.setInAnimation(infoBar2xVH.getInAnimation());
            }
            ViewFlipper viewFlipperLeft2 = infoBar2xVH.getViewFlipperLeft();
            if (viewFlipperLeft2 != null) {
                viewFlipperLeft2.setOutAnimation(infoBar2xVH.getOutAnimation());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLeftSideAddMoneyAnimation$lambda$29(InfoBar2xVH infoBar2xVH) {
        ViewFlipper viewFlipperLeft = infoBar2xVH.getViewFlipperLeft();
        if (viewFlipperLeft != null) {
            viewFlipperLeft.setDisplayedChild(1);
        }
        ViewFlipper viewFlipperLeft2 = infoBar2xVH.getViewFlipperLeft();
        if (viewFlipperLeft2 != null) {
            viewFlipperLeft2.setFlipInterval(2000);
        }
        ViewFlipper viewFlipperLeft3 = infoBar2xVH.getViewFlipperLeft();
        if (viewFlipperLeft3 != null) {
            viewFlipperLeft3.startFlipping();
        }
    }

    private final void setUpRightSideVpaAnimation(net.one97.storefront.modal.sfcommon.View view, Item item) {
        String str;
        Item.LayoutData layout;
        if (this.viewBinding != null) {
            ViewSwitcher viewSwitcherFlipTwo = getViewSwitcherFlipTwo();
            if (!Intrinsics.areEqual(viewSwitcherFlipTwo != null ? viewSwitcherFlipTwo.getTag() : null, SFConstants.IS_ANIMATING)) {
                ViewSwitcher viewSwitcherFlipTwo2 = getViewSwitcherFlipTwo();
                if (viewSwitcherFlipTwo2 != null) {
                    viewSwitcherFlipTwo2.setTag(SFConstants.IS_ANIMATING);
                }
                ViewSwitcher viewSwitcherFlipTwo3 = getViewSwitcherFlipTwo();
                if (viewSwitcherFlipTwo3 != null) {
                    viewSwitcherFlipTwo3.setDisplayedChild(0);
                }
                getHandler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.YcaGN
                    @Override // java.lang.Runnable
                    public final void run() {
                        InfoBar2xVH.setUpRightSideVpaAnimation$lambda$31(this.njNibPNp);
                    }
                }, 250L);
                String eventAction = getEventAction();
                if (item == null || (layout = item.getLayout()) == null || (str = layout.getmLabel()) == null) {
                    str = "";
                }
                sendCustomEvent$default(this, item, eventAction, str, null, 8, null);
                getHandler().postDelayed(createRightSideAnimationRunnable(view), SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
                return;
            }
        }
        ConstraintLayout flipChildTwo = getFlipChildTwo();
        if (flipChildTwo != null) {
            flipChildTwo.setVisibility(8);
        }
        ConstraintLayout flipChildTwo2 = getFlipChildTwo();
        if (flipChildTwo2 != null) {
            flipChildTwo2.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpRightSideVpaAnimation$lambda$31(InfoBar2xVH infoBar2xVH) {
        if (infoBar2xVH.getContext() != null) {
            ViewSwitcher viewSwitcherFlipTwo = infoBar2xVH.getViewSwitcherFlipTwo();
            if (viewSwitcherFlipTwo != null) {
                viewSwitcherFlipTwo.setInAnimation(infoBar2xVH.getInAnimation());
            }
            ViewSwitcher viewSwitcherFlipTwo2 = infoBar2xVH.getViewSwitcherFlipTwo();
            if (viewSwitcherFlipTwo2 != null) {
                viewSwitcherFlipTwo2.setOutAnimation(infoBar2xVH.getOutAnimation());
            }
        }
    }

    private final boolean shouldAnimateLeftSideItem(Item item) {
        return !item.isCacheResponse() && Intrinsics.areEqual(item.getStateMap().get(SFConstants.SHOW_ANIMATION), Boolean.TRUE);
    }

    private final boolean shouldAnimateRightSideItem(Item item) {
        String label;
        return (item.isCacheResponse() || item.getCta() == null || (label = item.getCta().getLabel()) == null || label.length() == 0 || !Intrinsics.areEqual(item.getStateMap().get(SFConstants.SHOW_ANIMATION), Boolean.TRUE)) ? false : true;
    }

    private final void updateAccessibility(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            if (view.getAccessibility() != null && view.getAccessibility().getAccessibilityLabel() != null) {
                String accessibilityLabel = view.getAccessibility().getAccessibilityLabel();
                Intrinsics.checkNotNullExpressionValue(accessibilityLabel, "getAccessibilityLabel(...)");
                if (accessibilityLabel.length() != 0) {
                    String accessibilityLabel2 = view.getAccessibility().getAccessibilityLabel();
                    ViewGroup parentViewGroup = getParentViewGroup();
                    if (parentViewGroup != null) {
                        parentViewGroup.setContentDescription(accessibilityLabel2);
                        return;
                    }
                    return;
                }
            }
            ViewGroup parentViewGroup2 = getParentViewGroup();
            if (parentViewGroup2 != null) {
                parentViewGroup2.setContentDescription(view.getTitle());
            }
        }
    }

    private final void updateData(net.one97.storefront.modal.sfcommon.View view) {
        ImageView iconTwo;
        ImageView icon;
        ImageView icon2;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (items.isEmpty() || !Intrinsics.areEqual(view.getStateMap().get(SFConstants.SHOW_SHIMMER), Boolean.FALSE)) {
            return;
        }
        ViewGroup lLRoot = getLLRoot();
        if (lLRoot != null) {
            lLRoot.setVisibility(0);
        }
        ViewGroup parentViewGroup = getParentViewGroup();
        if (parentViewGroup != null) {
            parentViewGroup.setVisibility(0);
        }
        if (view.getItems().size() == 1) {
            View divider = getDivider();
            if (divider != null) {
                divider.setVisibility(8);
            }
            Item item = view.getItems().get(0);
            if (item != null) {
                ViewGroup childOne = getChildOne();
                if (childOne != null) {
                    childOne.setVisibility(0);
                }
                TextView label = getLabel();
                if (label != null) {
                    label.setVisibility(0);
                }
                TextView labelTwo = getLabelTwo();
                if (labelTwo != null) {
                    labelTwo.setVisibility(8);
                }
                TextView labelTwo2 = getLabelTwo();
                if (labelTwo2 != null) {
                    labelTwo2.setVisibility(8);
                }
                TextView label2 = getLabel();
                if (label2 != null && (icon2 = getIcon()) != null) {
                    setItemDataForLeftSide(label2, icon2, view, item, 0, getViewFlipperLeft(), getLlChildOne());
                }
                setPillBG(item, getLlChildOne());
                return;
            }
            return;
        }
        if (view.getItems().size() > 1) {
            View divider2 = getDivider();
            if (divider2 != null) {
                divider2.setVisibility(0);
            }
            Item item2 = view.getItems().get(0);
            if (item2 != null) {
                item2.setPosition(0);
                item2.setParentPosition(getGAData());
                item2.getmName();
                item2.getParentBindPosition();
                handleTooltipForItem(item2, 0);
                TextView label3 = getLabel();
                if (label3 != null) {
                    label3.setVisibility(0);
                }
                ViewGroup llChildOne = getLlChildOne();
                if (llChildOne != null) {
                    llChildOne.setVisibility(0);
                }
                ImageView llIconTwo = getLlIconTwo();
                if (llIconTwo != null) {
                    llIconTwo.setVisibility(0);
                }
                TextView label4 = getLabel();
                if (label4 != null && (icon = getIcon()) != null) {
                    setItemDataForLeftSide(label4, icon, view, item2, 0, getViewFlipperLeft(), getChildOne());
                }
                setPillBG(item2, getLlChildOne());
            }
            Item item3 = view.getItems().get(1);
            if (item3 != null) {
                item3.setPosition(1);
                item3.setParentPosition(getGAData());
                item3.getmName();
                item3.getParentBindPosition();
                handleTooltipForItem(item3, 1);
                TextView labelTwo3 = getLabelTwo();
                if (labelTwo3 != null) {
                    labelTwo3.setVisibility(0);
                }
                ViewGroup llChildTwo = getLlChildTwo();
                if (llChildTwo != null) {
                    llChildTwo.setVisibility(0);
                }
                ViewSwitcher viewSwitcherFlipTwo = getViewSwitcherFlipTwo();
                if (viewSwitcherFlipTwo != null) {
                    viewSwitcherFlipTwo.setVisibility(0);
                }
                TextView labelTwo4 = getLabelTwo();
                if (labelTwo4 != null && (iconTwo = getIconTwo()) != null) {
                    setItemDataForRightSide(labelTwo4, iconTwo, view, item3, 1, getViewSwitcherFlipTwo(), getFlipLlChildTwo(), getFlipLabelTwo(), getFlipIconTwo(), getChevronTwo(), getViewSwitcherFlipTwo());
                }
                setPillBG(item3, getViewSwitcherFlipTwo());
            }
        }
    }

    private final void updateWidgetBg(net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (items.isEmpty()) {
            return;
        }
        MetaLayout metaLayout = view.getmMetaLayout();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float radius = getRadius();
        gradientDrawable.setCornerRadii(new float[]{radius, radius, radius, radius, radius, radius, radius, radius});
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), getDefaultBgColor());
        Context context = getContext();
        int i10 = R.color.transparent;
        int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context, i10);
        String bgColor = metaLayout != null ? metaLayout.getBgColor() : null;
        if (bgColor != null && bgColor.length() != 0) {
            iELbhX59K = SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getBgColor() : null, getContext(), getDefaultBgColor());
        }
        String str = metaLayout != null ? metaLayout.getmBoundaryColor() : null;
        if (str != null && str.length() != 0) {
            iELbhX59K2 = SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getmBoundaryColor() : null, getContext(), i10);
        }
        gradientDrawable.setColor(iELbhX59K);
        gradientDrawable.setStroke(2, iELbhX59K2);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, context2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        if (gradientColorArray != null) {
            gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, gradientColorArray);
        }
        GradientDrawable gradientDrawable3 = gradientDrawable2;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        WidgetUtil.setTopAndBottomRadius$default(widgetUtil, view, context3, gradientDrawable3, null, 8, null);
        setBG(gradientDrawable, gradientDrawable3);
        updateWidget(metaLayout);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        updateWidgetBg(view);
        this.viewBinding.executePendingBindings();
        updateData(view);
        updateAccessibility(view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void fireOmAdsPromotionImpression(Item item, int position) {
        ImageView iconTwo;
        if (position != 0) {
            if (position == 1 && (iconTwo = getIconTwo()) != null) {
                SfAdsManager.INSTANCE.submitItemForSfOmSDK(iconTwo, item, getmCustomAction());
                return;
            }
            return;
        }
        ImageView icon = getIcon();
        if (icon != null) {
            SfAdsManager.INSTANCE.submitItemForSfOmSDK(icon, item, getmCustomAction());
        }
    }

    public androidx.databinding.VI3TfJlk getBinding() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
        if (vI3TfJlk instanceof SfLayoutInfoBar2xBinding) {
            return (SfLayoutInfoBar2xBinding) vI3TfJlk;
        }
        return null;
    }

    public ImageView getChevronTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.flipChevronTwo;
        }
        return null;
    }

    public ViewGroup getChildOne() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.llChildOne;
        }
        return null;
    }

    public String getClickEventName() {
        return GAUtil.SECONDARY_CLICK;
    }

    public int getDefaultBgColor() {
        return R.color.color_f8fdff;
    }

    public View getDivider() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.divider;
        }
        return null;
    }

    public String getEventAction() {
        return GAUtil.INFO_BAR_ANIMATION_PLAYED;
    }

    public ConstraintLayout getFlipChildTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.flipLlChildTwo;
        }
        return null;
    }

    public ImageView getFlipIconTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.flipIconTwo;
        }
        return null;
    }

    public TextView getFlipLabelTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.flipLabelTwo;
        }
        return null;
    }

    public ConstraintLayout getFlipLlChildTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.flipLlChildTwo;
        }
        return null;
    }

    public ImageView getIcon() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.icon;
        }
        return null;
    }

    public ImageView getIconTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.iconTwo;
        }
        return null;
    }

    public ImageView getIconTwoRight() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.iconTwoRight;
        }
        return null;
    }

    public ViewGroup getLLRoot() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.llRoot;
        }
        return null;
    }

    public TextView getLabel() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.label;
        }
        return null;
    }

    public TextView getLabelTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.labelTwo;
        }
        return null;
    }

    public ViewGroup getLlChildOne() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.llChildOne;
        }
        return null;
    }

    public ViewGroup getLlChildTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.llChildTwo;
        }
        return null;
    }

    public ImageView getLlIconTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.iconTwo;
        }
        return null;
    }

    public ViewGroup getParentViewGroup() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.accLlParent;
        }
        return null;
    }

    public float getRadius() {
        Float DIMEN_8_F = SFConstants.DIMEN_8_F;
        Intrinsics.checkNotNullExpressionValue(DIMEN_8_F, "DIMEN_8_F");
        return ViewUtils.convertDpToPixel(DIMEN_8_F.floatValue(), getContext());
    }

    public final androidx.databinding.VI3TfJlk getViewBinding() {
        return this.viewBinding;
    }

    public ViewFlipper getViewFlipperLeft() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.viewFlipperLeft;
        }
        return null;
    }

    public ViewSwitcher getViewSwitcherFlipTwo() {
        SfLayoutInfoBar2xBinding sfLayoutInfoBar2xBinding = this.binding;
        if (sfLayoutInfoBar2xBinding != null) {
            return sfLayoutInfoBar2xBinding.flipTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return getParentViewGroup();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getPosition() == 0 ? getChildOne() : getLlChildTwo();
    }

    public final void handleInfoBarCTAClick(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            if (item.getCta() == null || StringUtils.isEmpty(item.getCta().getUrl())) {
                return;
            }
            try {
                sendCustomEvent$default(this, item, getClickEventName(), null, null, 12, null);
                Item item2 = new Item();
                item2.setUrlType("embed");
                item2.setmUrl(item.getCta().getUrl());
                SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), item2);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        LogUtils.printStackTrace(e);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void inValidConfig(net.one97.storefront.modal.sfcommon.View view) {
        SFListener sfListener;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getItems().isEmpty()) {
            ViewGroup lLRoot = getLLRoot();
            if (lLRoot != null) {
                lLRoot.setVisibility(8);
            }
            ViewGroup parentViewGroup = getParentViewGroup();
            if (parentViewGroup != null) {
                parentViewGroup.setVisibility(8);
            }
            CustomAction customAction = this.customAction;
            if (customAction == null || (sfListener = customAction.getSfListener()) == null) {
                return;
            }
            sfListener.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), view);
        }
    }

    public void setBG(GradientDrawable shape, GradientDrawable gd2) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(gd2, "gd");
        ViewGroup parentViewGroup = getParentViewGroup();
        if (parentViewGroup != null) {
            parentViewGroup.setBackground(shape);
        }
        ViewGroup lLRoot = getLLRoot();
        if (lLRoot != null) {
            lLRoot.setBackground(gd2);
        }
    }

    public void setPillBG(Item item, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public void settingClick(final Item item, TextView label, final int pos, boolean left) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        label.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.UvR31Td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.handleDeepLink(item, pos);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        if (this.viewBinding == null || getParentViewGroup() == null || getLLRoot() == null || getParentViewGroup() == null) {
            return;
        }
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            ViewGroup lLRoot = getLLRoot();
            if (lLRoot != null) {
                lLRoot.setVisibility(0);
            }
            ViewGroup parentViewGroup = getParentViewGroup();
            if (parentViewGroup != null) {
                parentViewGroup.setVisibility(0);
            }
            if (this.isShimmer == null) {
                this.isShimmer = LayoutInflater.from(getContext()).inflate(R.layout.sf_upi_config_shimmer, (ViewGroup) null, false);
            } else {
                ViewGroup parentViewGroup2 = getParentViewGroup();
                Intrinsics.checkNotNull(parentViewGroup2, "null cannot be cast to non-null type android.view.ViewGroup");
                parentViewGroup2.removeView(this.isShimmer);
            }
            View view2 = this.isShimmer;
            ShimmerFrameLayout shimmerFrameLayout = view2 != null ? (ShimmerFrameLayout) view2.findViewById(R.id.shimmer_parent2) : null;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.yxejkub();
                if ("v1".equals(getStorefrontUIType()) || "v2".equals(getStorefrontUIType())) {
                    View view3 = this.isShimmer;
                    if (view3 != null && (viewFindViewById = view3.findViewById(R.id.shimmer_imageview)) != null) {
                        viewFindViewById.setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.sf_new_white)));
                    }
                    View view4 = this.isShimmer;
                    if (view4 != null) {
                        view4.setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_EBF2FB)));
                    }
                }
                ViewGroup parentViewGroup3 = getParentViewGroup();
                Intrinsics.checkNotNull(parentViewGroup3, "null cannot be cast to non-null type android.view.ViewGroup");
                parentViewGroup3.addView(this.isShimmer);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        if (this.viewBinding == null || getParentViewGroup() == null || getParentViewGroup() == null || (view2 = this.isShimmer) == null) {
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout = view2 != null ? (ShimmerFrameLayout) view2.findViewById(R.id.shimmer_parent2) : null;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.mTWLV();
            ViewGroup parentViewGroup = getParentViewGroup();
            Intrinsics.checkNotNull(parentViewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
            parentViewGroup.removeView(this.isShimmer);
        }
    }

    public void updateForeground(TextView label) {
        Intrinsics.checkNotNullParameter(label, "label");
        label.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple_8dp_radius));
    }

    public void updateWidget(MetaLayout it2) {
        ViewGroup parentViewGroup = getParentViewGroup();
        ViewGroup.LayoutParams layoutParams = parentViewGroup != null ? parentViewGroup.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = ((it2 != null ? Float.valueOf(it2.getTopMargin()) : null) == null || it2.getTopMargin() == -1.0f) ? (int) WidgetUtil.INSTANCE.getWTopBottomMarginV2() : ViewUtils.convertDpToPixel(it2.getTopMargin(), getContext());
        marginLayoutParams.bottomMargin = ((it2 != null ? Float.valueOf(it2.getBottomMargin()) : null) == null || it2.getBottomMargin() == -1.0f) ? (int) WidgetUtil.INSTANCE.getWTopBottomMarginV2() : ViewUtils.convertDpToPixel(it2.getBottomMargin(), getContext());
    }

    public void updateWidgetForDarkType() {
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.sf_rounded_oval_shape_white);
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.sf_color_dark_surface_3);
        if (drawableAXYSYCVY != null) {
            drawableAXYSYCVY.setColorFilter(iELbhX59K, PorterDuff.Mode.SRC_IN);
        }
        ViewGroup parentViewGroup = getParentViewGroup();
        if (parentViewGroup != null) {
            parentViewGroup.setBackground(drawableAXYSYCVY);
        }
        View divider = getDivider();
        if (divider != null) {
            divider.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.color.border_neutral_weak_dark));
        }
    }

    public void settingClick(final Item item, ViewGroup viewGroup, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.handleInfoBarCTAClick(item);
            }
        });
    }

    public void settingClick(final Item item, ViewFlipper viewFlipper, final int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewFlipper, "viewFlipper");
        viewFlipper.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.QLaNltKD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.handleDeepLink(item, pos);
            }
        });
    }

    public void updateForeground(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        viewGroup.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple_8dp_radius));
    }
}
