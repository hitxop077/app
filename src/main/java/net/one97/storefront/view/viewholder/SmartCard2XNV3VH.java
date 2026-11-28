package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.ItemCard2xnT1V3Binding;
import net.one97.storefront.databinding.ItemCard2xnT2V3Binding;
import net.one97.storefront.databinding.LytCard2xnChildBinding;
import net.one97.storefront.databinding.SmartCard2xnRootV3Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageStateCallback;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u0000 '2\u00020\u0001:\u0002'(B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J0\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J,\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\"\u001a\u00020 H\u0002J\u001a\u0010#\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\"\u001a\u00020 H\u0016J\u001a\u0010$\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\"\u001a\u00020 H\u0016J\u0018\u0010%\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010&\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/SmartCard2xnRootV3Binding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/SmartCard2xnRootV3Binding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "columnArrays", "", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "leftItemList", "leftRightList", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "updateAdapter", "subviewRootBinding", "Lnet/one97/storefront/databinding/LytCard2xnChildBinding;", "recyclerview", "Landroidx/recyclerview/widget/RecyclerView;", "itemList", "subViewConstants", "", "setupRecyclerView", "isPrimaryRV", "", "remapColumnPosition", "", TooltipItemAddressModel.TYPE_ITEM, "position", "handleDeepLink", "handleGAImpression", "getFinalPos", "pos", "Companion", "SmartCard2XNAdapter", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCard2XNV3VH extends ClickableRVChildViewHolder {
    private static final int T1_HEIGHT = 70;
    private static final int T1_WIDTH = 172;
    public static final String TAG = "SmartCard2XNV3VH";
    private final SmartCard2xnRootV3Binding binding;
    private List<List<Item>> columnArrays;
    private List<? extends Item> leftItemList;
    private List<? extends Item> leftRightList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<String, Integer> VIEWTYPE_MAP = MapsKt.mapOf(TuplesKt.to(SFConstants.TYPE_T1, 1), TuplesKt.to(SFConstants.TYPE_T2, 2));

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$Companion;", "", "<init>", "()V", "VIEWTYPE_MAP", "", "", "", "getVIEWTYPE_MAP", "()Ljava/util/Map;", RkpDetection.RKP_TAG, "T1_WIDTH", "T1_HEIGHT", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, Integer> getVIEWTYPE_MAP() {
            return SmartCard2XNV3VH.VIEWTYPE_MAP;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"¨\u0006%"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;", "smartCard2XNVH", "", "isPrimaryRV", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/databinding/VI3TfJlk;", "getViewDataBinding", "(Landroid/view/ViewGroup;I)Landroidx/databinding/VI3TfJlk;", "position", "getItemViewType", "(I)I", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH;", "holder", "", "onBindViewHolder", "(Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH;I)V", "getItemCount", "()I", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;", "Z", "Companion", "Card2XNChildVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SmartCard2XNAdapter extends DiffItemAdapter<Card2XNChildVH> {
        public static final int T1_VIEW = 1;
        public static final int T2_VIEW = 2;
        private final CustomAction customAction;
        private final IGAHandlerListener gaListener;
        private final boolean isPrimaryRV;
        private final SmartCard2XNV3VH smartCard2XNVH;
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001BB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010&\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J3\u0010,\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010!2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010%\u001a\u00020$2\u0006\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00102\u0006\u00101\u001a\u00020\f2\u0006\u00103\u001a\u0002022\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J)\u0010:\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u00109\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u000106¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010=R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010A¨\u0006C"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;", "smartCard2XNVH1", "", "viewType", "", "isPrimaryRV", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;IZ)V", "", "setupDynamicDimensions", "()V", "availableWidth", "calculateAndSetDimensions", "(I)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayout", "height", "setItemHeight", "(Landroidx/constraintlayout/widget/ConstraintLayout;I)V", "Landroid/view/View;", SFConstants.VIEW, "", "ratio", "setDimensionRatio", "(Landroid/view/View;Ljava/lang/String;)V", "Landroid/widget/TextView;", "tvTitle", "tvSubTitle", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "applyTitleSubtitleMaxLines", "(Landroid/widget/TextView;Landroid/widget/TextView;Lnet/one97/storefront/modal/sfcommon/Item;)V", "tvLabel", "Landroid/widget/ImageView;", "ivDot", "labelDefaultColor", "applyLabelAndDot", "(Landroid/widget/TextView;Landroid/widget/ImageView;Lnet/one97/storefront/modal/sfcommon/Item;I)V", "isTextRight", "adjustLayoutForT1", "(ZLnet/one97/storefront/modal/sfcommon/Item;)V", "isTextBottom", "Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH$IvImgAlignment;", "imgAlignment", "updateTextVerticalPositionForT2", "(ZLnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH$IvImgAlignment;Lnet/one97/storefront/modal/sfcommon/Item;)V", "Lnet/one97/storefront/modal/sfcommon/View;", "setBGImage", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;)V", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;ILnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH;", "I", "getViewType", "()I", "Z", "IvImgAlignment", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Card2XNChildVH extends ClickableRVChildViewHolder {
            public static final int $stable = 8;
            private final androidx.databinding.VI3TfJlk binding;
            private final boolean isPrimaryRV;
            private final SmartCard2XNV3VH smartCard2XNVH1;
            private final int viewType;

            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH$IvImgAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "START", "CENTER", "END", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public enum IvImgAlignment {
                START,
                CENTER,
                END;

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                public static EnumEntries<IvImgAlignment> getEntries() {
                    return $ENTRIES;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[IvImgAlignment.values().length];
                    try {
                        iArr[IvImgAlignment.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[IvImgAlignment.END.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[IvImgAlignment.CENTER.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Card2XNChildVH(androidx.databinding.VI3TfJlk binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, SmartCard2XNV3VH smartCard2XNV3VH, int i10, boolean z10) {
                super(binding, iGAHandlerListener, customAction);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.binding = binding;
                this.smartCard2XNVH1 = smartCard2XNV3VH;
                this.viewType = i10;
                this.isPrimaryRV = z10;
                binding.setVariable(BR.handler, smartCard2XNV3VH);
                setupDynamicDimensions();
                ConstraintLayout constraintLayout = binding instanceof ItemCard2xnT1V3Binding ? ((ItemCard2xnT1V3Binding) binding).accLlChild : binding instanceof ItemCard2xnT2V3Binding ? ((ItemCard2xnT2V3Binding) binding).accLlChild : null;
                if (constraintLayout != null) {
                    WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    constraintLayout.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(18)), getmCustomAction()));
                    SFPaletteUtility.setSfBgColor(constraintLayout, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.white, null, getmCustomAction()));
                }
            }

            /* JADX WARN: Failed to calculate best type for var: r5v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: androidx.constraintlayout.widget.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r5v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: androidx.constraintlayout.widget.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 androidx.constraintlayout.widget.RFQ3AA8, new type: androidx.constraintlayout.widget.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
            	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            private final void adjustLayoutForT1(boolean isTextRight, Item item) {
                androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                ItemCard2xnT1V3Binding itemCard2xnT1V3Binding = vI3TfJlk instanceof ItemCard2xnT1V3Binding ? (ItemCard2xnT1V3Binding) vI3TfJlk : null;
                if (itemCard2xnT1V3Binding == null) {
                    return;
                }
                ConstraintLayout accLlChild = itemCard2xnT1V3Binding.accLlChild;
                Intrinsics.checkNotNullExpressionValue(accLlChild, "accLlChild");
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                rfq3aa8.mTWLV(accLlChild);
                AppCompatImageView ivImg = itemCard2xnT1V3Binding.ivImg;
                Intrinsics.checkNotNullExpressionValue(ivImg, "ivImg");
                AppCompatTextView tvTitle = itemCard2xnT1V3Binding.tvTitle;
                Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                AppCompatTextView tvSubTitle = itemCard2xnT1V3Binding.tvSubTitle;
                Intrinsics.checkNotNullExpressionValue(tvSubTitle, "tvSubTitle");
                int iConvertDpToPixel = ViewUtils.convertDpToPixel(16.0f, ivImg.getContext());
                int iConvertDpToPixel2 = ViewUtils.convertDpToPixel(12.0f, ivImg.getContext());
                String str = item.getmTitle();
                boolean z10 = true;
                boolean z11 = str == null || str.length() == 0;
                String itemSubtitle = item.getItemSubtitle();
                boolean z12 = itemSubtitle == null || itemSubtitle.length() == 0;
                String str2 = item.getmImageUrl();
                if (str2 != null && str2.length() != 0) {
                    z10 = false;
                }
                rfq3aa8.uYRSwDm(ivImg.getId(), 6);
                rfq3aa8.uYRSwDm(ivImg.getId(), 7);
                rfq3aa8.uYRSwDm(tvTitle.getId(), 6);
                rfq3aa8.uYRSwDm(tvTitle.getId(), 7);
                rfq3aa8.uYRSwDm(tvSubTitle.getId(), 6);
                rfq3aa8.uYRSwDm(tvSubTitle.getId(), 7);
                rfq3aa8.uYRSwDm(tvTitle.getId(), 3);
                rfq3aa8.uYRSwDm(tvTitle.getId(), 4);
                rfq3aa8.uYRSwDm(tvSubTitle.getId(), 3);
                rfq3aa8.uYRSwDm(tvSubTitle.getId(), 4);
                if (z10) {
                    ivImg.setImageDrawable(null);
                    ivImg.setVisibility(4);
                    rfq3aa8.pXVfQS(ivImg.getId(), 4);
                } else {
                    ivImg.setVisibility(0);
                    rfq3aa8.pXVfQS(ivImg.getId(), 0);
                }
                if (isTextRight) {
                    rfq3aa8.oyaOvpOs(ivImg.getId(), 6, 0, 6, iConvertDpToPixel);
                    rfq3aa8.oyaOvpOs(tvTitle.getId(), 6, ivImg.getId(), 7, iConvertDpToPixel2);
                    rfq3aa8.oyaOvpOs(tvTitle.getId(), 7, 0, 7, iConvertDpToPixel);
                    rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 6, ivImg.getId(), 7, iConvertDpToPixel2);
                    rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 7, 0, 7, iConvertDpToPixel);
                } else {
                    rfq3aa8.oyaOvpOs(tvTitle.getId(), 6, 0, 6, iConvertDpToPixel);
                    rfq3aa8.oyaOvpOs(tvTitle.getId(), 7, ivImg.getId(), 6, iConvertDpToPixel2);
                    rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 6, 0, 6, iConvertDpToPixel);
                    rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 7, ivImg.getId(), 6, iConvertDpToPixel2);
                    rfq3aa8.oyaOvpOs(ivImg.getId(), 7, 0, 7, iConvertDpToPixel);
                }
                rfq3aa8.htsFy(ivImg.getId(), 0.5f);
                int iConvertDpToPixel3 = ViewUtils.convertDpToPixel(2.0f, ivImg.getContext());
                if (!z11 && !z12) {
                    rfq3aa8.rtsRj(tvTitle.getId(), r8, 0, r8);
                    rfq3aa8.rtsRj(tvTitle.getId(), 4, tvSubTitle.getId(), 3);
                    rfq3aa8.dhljW(tvTitle.getId(), 2);
                    rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 3, tvTitle.getId(), 4, iConvertDpToPixel3);
                    rfq3aa8.rtsRj(tvSubTitle.getId(), 4, 0, 4);
                } else if (!z11) {
                    rfq3aa8.rtsRj(tvTitle.getId(), r8, 0, r8);
                    rfq3aa8.rtsRj(tvTitle.getId(), 4, 0, 4);
                } else if (!z12) {
                    rfq3aa8.rtsRj(tvSubTitle.getId(), r8, 0, r8);
                    rfq3aa8.rtsRj(tvSubTitle.getId(), 4, 0, 4);
                }
                rfq3aa8.rjljd6i(accLlChild);
            }

            private final void applyLabelAndDot(TextView tvLabel, ImageView ivDot, Item item, int labelDefaultColor) {
                if (tvLabel != null) {
                    SFPalette.TEXT text = SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT;
                    Item.LayoutData layout = item.getLayout();
                    SFPaletteUtility.setSfTextColor(tvLabel, SFPaletteUtility.createSfTextColor(text, labelDefaultColor, layout != null ? layout.getLabelColor() : null, getmCustomAction()));
                    SFPalette.BG bg2 = SFPalette.BG.LABEL_BG_COLOR;
                    int i10 = R.color.sf_tag_bg_color;
                    Item.LayoutData layout2 = item.getLayout();
                    SFPaletteUtility.setSfBgColor(tvLabel, SFPaletteUtility.createSfBgColor(bg2, i10, layout2 != null ? layout2.getLabelBgColor() : null, getmCustomAction()));
                }
                if (ivDot != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    SFPalette.BG bg3 = SFPalette.BG.BG_TRANSPARENT;
                    int i11 = R.color.transparent;
                    SFJsonObject customProperties = item.getCustomProperties();
                    ivDot.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg3, i11, customProperties != null ? customProperties.getString(SFConstants.DOT_BLINK_COLOR) : null, getmCustomAction()), false, 4, null)));
                }
            }

            private final void applyTitleSubtitleMaxLines(TextView tvTitle, TextView tvSubTitle, Item item) {
                String str = item.getmTitle();
                if (str == null || str.length() == 0) {
                    if (tvSubTitle != null) {
                        tvSubTitle.setMaxLines(2);
                    }
                } else {
                    String itemSubtitle = item.getItemSubtitle();
                    if ((itemSubtitle == null || itemSubtitle.length() == 0) && tvTitle != null) {
                        tvTitle.setMaxLines(2);
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void bindItem$lambda$9$lambda$8(Card2XNChildVH card2XNChildVH, View view, Item item, int i10, Item item2) {
                SmartCard2xnRootV3Binding smartCard2xnRootV3Binding;
                LytCard2xnChildBinding lytCard2xnChildBinding;
                RecyclerView recyclerView;
                SmartCard2xnRootV3Binding smartCard2xnRootV3Binding2;
                LytCard2xnChildBinding lytCard2xnChildBinding2;
                RecyclerView recyclerView2;
                int measuredWidth = card2XNChildVH.binding.getRoot().getMeasuredWidth();
                if (measuredWidth <= 0) {
                    SmartCard2XNV3VH smartCard2XNV3VH = card2XNChildVH.smartCard2XNVH1;
                    measuredWidth = (smartCard2XNV3VH == null || (smartCard2xnRootV3Binding2 = smartCard2XNV3VH.binding) == null || (lytCard2xnChildBinding2 = smartCard2xnRootV3Binding2.llLeft) == null || (recyclerView2 = lytCard2xnChildBinding2.recyclerview) == null) ? 0 : recyclerView2.getWidth();
                    if (measuredWidth <= 0) {
                        SmartCard2XNV3VH smartCard2XNV3VH2 = card2XNChildVH.smartCard2XNVH1;
                        measuredWidth = (smartCard2XNV3VH2 == null || (smartCard2xnRootV3Binding = smartCard2XNV3VH2.binding) == null || (lytCard2xnChildBinding = smartCard2xnRootV3Binding.llRight) == null || (recyclerView = lytCard2xnChildBinding.recyclerview) == null) ? 0 : recyclerView.getWidth();
                    }
                }
                if (measuredWidth > 0) {
                    card2XNChildVH.calculateAndSetDimensions(measuredWidth);
                }
                if (view != null) {
                    card2XNChildVH.setBGImage(item2, view);
                }
                item.getmTitle();
                card2XNChildVH.binding.getRoot().getMeasuredWidth();
                card2XNChildVH.binding.getRoot().getMeasuredHeight();
                Objects.toString(view);
            }

            private final void calculateAndSetDimensions(int availableWidth) {
                int i10 = (availableWidth * 70) / SmartCard2XNV3VH.T1_WIDTH;
                int iConvertDpToPixel = (i10 * 2) + ViewUtils.convertDpToPixel(8.0f, this.binding.getRoot().getContext());
                int i11 = this.viewType;
                if (i11 == 1) {
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                    Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCard2xnT1V3Binding");
                    setItemHeight(((ItemCard2xnT1V3Binding) vI3TfJlk).accLlChild, i10);
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    androidx.databinding.VI3TfJlk vI3TfJlk2 = this.binding;
                    Intrinsics.checkNotNull(vI3TfJlk2, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCard2xnT2V3Binding");
                    setItemHeight(((ItemCard2xnT2V3Binding) vI3TfJlk2).accLlChild, iConvertDpToPixel);
                }
            }

            private final void setBGImage(final Item item, View view) {
                AppCompatImageView appCompatImageView;
                if (this.viewType == 1) {
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                    Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCard2xnT1V3Binding");
                    appCompatImageView = ((ItemCard2xnT1V3Binding) vI3TfJlk).groupImageView;
                } else {
                    androidx.databinding.VI3TfJlk vI3TfJlk2 = this.binding;
                    Intrinsics.checkNotNull(vI3TfJlk2, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCard2xnT2V3Binding");
                    appCompatImageView = ((ItemCard2xnT2V3Binding) vI3TfJlk2).groupImageView;
                }
                final AppCompatImageView appCompatImageView2 = appCompatImageView;
                Intrinsics.checkNotNull(appCompatImageView2);
                Object orDefault = item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
                MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
                item.getmTitle();
                view.isCacheResponse();
                if (item.getmAltImageUrl() != null) {
                    String str = item.getmAltImageUrl();
                    Intrinsics.checkNotNullExpressionValue(str, "getmAltImageUrl(...)");
                    if (str.length() != 0) {
                        item.getmTitle();
                        ImageUtility imageUtility = ImageUtility.getInstance();
                        String str2 = item.getmAltImageUrl();
                        Context context = getContext();
                        String verticalName = item.getVerticalName();
                        final String str3 = item.getmAltImageUrl();
                        final CJRCommonNetworkCall.VerticalId verticalId = view.verticalId;
                        imageUtility.loadImageWithPlaceHolder(appCompatImageView2, str2, 0, false, context, verticalName, null, new ImageStateCallback<Drawable>(appCompatImageView2, this, str3, verticalId) { // from class: net.one97.storefront.view.viewholder.SmartCard2XNV3VH$SmartCard2XNAdapter$Card2XNChildVH$setBGImage$1
                            final /* synthetic */ AppCompatImageView $bgImageView;
                            final /* synthetic */ SmartCard2XNV3VH.SmartCard2XNAdapter.Card2XNChildVH this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(this.$item, str3, verticalId);
                                this.$bgImageView = appCompatImageView2;
                                this.this$0 = this;
                            }

                            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
                            public void onError(Exception exception) {
                                super.onError(exception);
                                this.$item.getmTitle();
                                this.$bgImageView.setVisibility(4);
                            }

                            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
                            public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                                super.onSuccess(resource, dataSource);
                                this.$item.getmTitle();
                                this.$bgImageView.setVisibility(0);
                                Context context2 = this.this$0.getContext();
                                if (context2 != null) {
                                    this.$bgImageView.setForeground(WidgetUtil.INSTANCE.setCustomForeground(context2, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(8)), this.this$0.getmCustomAction()));
                                }
                            }
                        }, metaDetails);
                        return;
                    }
                }
                item.getmTitle();
                appCompatImageView2.setVisibility(4);
            }

            private final void setDimensionRatio(android.view.View view, String ratio) {
                ViewParent parent = view.getParent();
                ConstraintLayout constraintLayout = parent instanceof ConstraintLayout ? (ConstraintLayout) parent : null;
                if (constraintLayout != null) {
                    androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                    rfq3aa8.mTWLV(constraintLayout);
                    rfq3aa8.gOqrBax(view.getId(), ratio);
                    rfq3aa8.rjljd6i(constraintLayout);
                }
            }

            private final void setItemHeight(ConstraintLayout constraintLayout, int height) {
                if (constraintLayout != null) {
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    layoutParams.height = height;
                    constraintLayout.setLayoutParams(layoutParams);
                    constraintLayout.requestLayout();
                }
            }

            private final void setupDynamicDimensions() {
                this.binding.getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.SSStvurU
                    @Override // java.lang.Runnable
                    public final void run() {
                        SmartCard2XNV3VH.SmartCard2XNAdapter.Card2XNChildVH.setupDynamicDimensions$lambda$1(this.njNibPNp);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void setupDynamicDimensions$lambda$1(Card2XNChildVH card2XNChildVH) {
                SmartCard2xnRootV3Binding smartCard2xnRootV3Binding;
                android.view.View root;
                SmartCard2XNV3VH smartCard2XNV3VH = card2XNChildVH.smartCard2XNVH1;
                int width = (smartCard2XNV3VH == null || (smartCard2xnRootV3Binding = smartCard2XNV3VH.binding) == null || (root = smartCard2xnRootV3Binding.getRoot()) == null) ? 0 : root.getWidth();
                if (width <= 0) {
                    width = card2XNChildVH.binding.getRoot().getMeasuredWidth();
                }
                if (width <= 0) {
                    width = card2XNChildVH.binding.getRoot().getWidth();
                }
                if (width > 0) {
                    card2XNChildVH.calculateAndSetDimensions(width);
                    return;
                }
                int i10 = card2XNChildVH.viewType;
                if (i10 == 1) {
                    androidx.databinding.VI3TfJlk vI3TfJlk = card2XNChildVH.binding;
                    Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCard2xnT1V3Binding");
                    ConstraintLayout accLlChild = ((ItemCard2xnT1V3Binding) vI3TfJlk).accLlChild;
                    Intrinsics.checkNotNullExpressionValue(accLlChild, "accLlChild");
                    card2XNChildVH.setDimensionRatio(accLlChild, SFConstants.CARD_2XN_RATION_T1_V3);
                    return;
                }
                if (i10 == 2) {
                    androidx.databinding.VI3TfJlk vI3TfJlk2 = card2XNChildVH.binding;
                    Intrinsics.checkNotNull(vI3TfJlk2, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCard2xnT2V3Binding");
                    ConstraintLayout accLlChild2 = ((ItemCard2xnT2V3Binding) vI3TfJlk2).accLlChild;
                    Intrinsics.checkNotNullExpressionValue(accLlChild2, "accLlChild");
                    card2XNChildVH.setDimensionRatio(accLlChild2, SFConstants.CARD_2XN_RATION_T2_V3);
                }
            }

            private final void updateTextVerticalPositionForT2(boolean isTextBottom, IvImgAlignment imgAlignment, Item item) {
                int i10;
                float f10;
                float f11;
                int i11;
                androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                ItemCard2xnT2V3Binding itemCard2xnT2V3Binding = vI3TfJlk instanceof ItemCard2xnT2V3Binding ? (ItemCard2xnT2V3Binding) vI3TfJlk : null;
                if (itemCard2xnT2V3Binding == null) {
                    return;
                }
                ConstraintLayout accLlChild = itemCard2xnT2V3Binding.accLlChild;
                Intrinsics.checkNotNullExpressionValue(accLlChild, "accLlChild");
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                rfq3aa8.mTWLV(accLlChild);
                AppCompatImageView ivImg = itemCard2xnT2V3Binding.ivImg;
                Intrinsics.checkNotNullExpressionValue(ivImg, "ivImg");
                AppCompatTextView tvTitle = itemCard2xnT2V3Binding.tvTitle;
                Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                AppCompatTextView tvSubTitle = itemCard2xnT2V3Binding.tvSubTitle;
                Intrinsics.checkNotNullExpressionValue(tvSubTitle, "tvSubTitle");
                int iConvertDpToPixel = ViewUtils.convertDpToPixel(16.0f, ivImg.getContext());
                int iConvertDpToPixel2 = ViewUtils.convertDpToPixel(18.0f, ivImg.getContext());
                int iConvertDpToPixel3 = ViewUtils.convertDpToPixel(2.0f, ivImg.getContext());
                int iConvertDpToPixel4 = ViewUtils.convertDpToPixel(8.0f, ivImg.getContext());
                String str = item.getmTitle();
                boolean z10 = str == null || str.length() == 0;
                String itemSubtitle = item.getItemSubtitle();
                boolean z11 = itemSubtitle == null || itemSubtitle.length() == 0;
                rfq3aa8.uYRSwDm(tvTitle.getId(), 3);
                rfq3aa8.uYRSwDm(tvTitle.getId(), 4);
                rfq3aa8.uYRSwDm(tvSubTitle.getId(), 3);
                rfq3aa8.uYRSwDm(tvSubTitle.getId(), 4);
                rfq3aa8.uYRSwDm(ivImg.getId(), 3);
                rfq3aa8.uYRSwDm(ivImg.getId(), 4);
                rfq3aa8.uYRSwDm(ivImg.getId(), 6);
                rfq3aa8.uYRSwDm(ivImg.getId(), 7);
                if (isTextBottom) {
                    i10 = 3;
                    rfq3aa8.oyaOvpOs(ivImg.getId(), 3, 0, 3, iConvertDpToPixel2);
                    if (z10 || z11) {
                        f10 = 1.0f;
                        if (!z10) {
                            rfq3aa8.oyaOvpOs(tvTitle.getId(), 3, ivImg.getId(), 4, iConvertDpToPixel4);
                            i11 = iConvertDpToPixel;
                            rfq3aa8.oyaOvpOs(tvTitle.getId(), 4, 0, 4, i11);
                            rfq3aa8.htsFy(tvTitle.getId(), 1.0f);
                        } else if (z11) {
                            i11 = iConvertDpToPixel;
                        } else {
                            rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 3, ivImg.getId(), 4, iConvertDpToPixel4);
                            i11 = iConvertDpToPixel;
                            rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 4, 0, 4, i11);
                            rfq3aa8.htsFy(tvSubTitle.getId(), 1.0f);
                        }
                    } else {
                        rfq3aa8.oyaOvpOs(tvTitle.getId(), 3, ivImg.getId(), 4, iConvertDpToPixel4);
                        rfq3aa8.rtsRj(tvTitle.getId(), 4, tvSubTitle.getId(), 3);
                        rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 3, tvTitle.getId(), 4, iConvertDpToPixel3);
                        i11 = iConvertDpToPixel;
                        rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 4, 0, 4, i11);
                        f10 = 1.0f;
                        rfq3aa8.htsFy(tvTitle.getId(), 1.0f);
                    }
                    f11 = 0.0f;
                } else {
                    i10 = 3;
                    f10 = 1.0f;
                    if (z10 || z11) {
                        f11 = 0.0f;
                        if (z10) {
                            i11 = iConvertDpToPixel;
                            if (!z11) {
                                rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 3, 0, 3, i11);
                                rfq3aa8.rtsRj(tvSubTitle.getId(), 4, ivImg.getId(), 3);
                                rfq3aa8.htsFy(tvSubTitle.getId(), 0.0f);
                            }
                        } else {
                            i11 = iConvertDpToPixel;
                            rfq3aa8.oyaOvpOs(tvTitle.getId(), 3, 0, 3, i11);
                            rfq3aa8.rtsRj(tvTitle.getId(), 4, ivImg.getId(), 3);
                            rfq3aa8.htsFy(tvTitle.getId(), 0.0f);
                        }
                    } else {
                        rfq3aa8.oyaOvpOs(tvTitle.getId(), 3, 0, 3, iConvertDpToPixel);
                        rfq3aa8.rtsRj(tvTitle.getId(), 4, tvSubTitle.getId(), 3);
                        rfq3aa8.htsFy(tvTitle.getId(), 0.0f);
                        rfq3aa8.oyaOvpOs(tvSubTitle.getId(), 3, tvTitle.getId(), 4, iConvertDpToPixel3);
                        rfq3aa8.rtsRj(tvSubTitle.getId(), 4, ivImg.getId(), 3);
                        i11 = iConvertDpToPixel;
                        f11 = 0.0f;
                    }
                    rfq3aa8.oyaOvpOs(ivImg.getId(), 4, 0, 4, i11);
                }
                rfq3aa8.oyaOvpOs(ivImg.getId(), 6, 0, 6, i11);
                rfq3aa8.oyaOvpOs(ivImg.getId(), 7, 0, 7, i11);
                int i12 = WhenMappings.$EnumSwitchMapping$0[imgAlignment.ordinal()];
                if (i12 == 1) {
                    rfq3aa8.kOOHmYh(ivImg.getId(), f11);
                } else if (i12 == 2) {
                    rfq3aa8.kOOHmYh(ivImg.getId(), f10);
                } else {
                    if (i12 != i10) {
                        throw new NoWhenBranchMatchedException();
                    }
                    rfq3aa8.kOOHmYh(ivImg.getId(), 0.5f);
                }
                rfq3aa8.rjljd6i(accLlChild);
            }

            /* JADX WARN: Code duplicated, block: B:97:0x0198  */
            public final void bindItem(final Item item, final int position, final View view) {
                IvImgAlignment ivImgAlignment;
                AppCompatTextView appCompatTextView;
                AppCompatTextView appCompatTextView2;
                AppCompatTextView appCompatTextView3;
                AppCompatTextView appCompatTextView4;
                if (item != null) {
                    Item.LayoutData layout = item.getLayout();
                    Pair<String, String> pairResolve = SmartCard2XNImageResolver.resolve(layout != null ? layout.getBgColor() : null, item.getmImageUrl(), item.getmAltImageUrl());
                    String strComponent1 = pairResolve.component1();
                    String strComponent2 = pairResolve.component2();
                    item.setmImageUrl(strComponent1);
                    item.setmAltImageUrl(strComponent2);
                    item.getStateMap().put(SFConstants.IS_PRIMARY_ITEM, Boolean.valueOf(this.isPrimaryRV));
                    item.setGparentPos(view != null ? view.getParentPos() : null);
                    this.binding.setVariable(BR.item, item);
                    this.binding.setVariable(BR.view, view);
                    this.binding.setVariable(BR.position, Integer.valueOf(position));
                    this.binding.executePendingBindings();
                    WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                    android.view.View root = this.binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    SFPalette.BG bg2 = SFPalette.BG.ITEM_BG_COLOR;
                    int i10 = R.color.white;
                    Item.LayoutData layout2 = item.getLayout();
                    SFBgColor sFBgColorCreateSfBgColor = SFPaletteUtility.createSfBgColor(bg2, i10, layout2 != null ? layout2.getBgColor() : null, getmCustomAction());
                    SFPalette.BORDER border = SFPalette.BORDER.ITEM_BORDER;
                    int i11 = R.color.transparent;
                    Item.LayoutData layout3 = item.getLayout();
                    WidgetUtil.updateContainerBackground$default(widgetUtil, root, sFBgColorCreateSfBgColor, SFPaletteUtility.createSfBorderColor(border, i11, layout3 != null ? layout3.getBorderColor() : null, getmCustomAction()), (Integer) null, 8, (Object) null);
                    boolean z10 = true;
                    if (Intrinsics.areEqual(item.getItemType(), SFConstants.TYPE_T1)) {
                        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                        ItemCard2xnT1V3Binding itemCard2xnT1V3Binding = vI3TfJlk instanceof ItemCard2xnT1V3Binding ? (ItemCard2xnT1V3Binding) vI3TfJlk : null;
                        SFJsonObject customProperties = item.getCustomProperties();
                        String string = customProperties != null ? customProperties.getString(SFConstants.TEXT_ALIGNMENT) : null;
                        if (string != null && !StringsKt.isBlank(string) && !StringsKt.equals(SFConstants.RIGHT, string, true)) {
                            z10 = false;
                        }
                        adjustLayoutForT1(z10, item);
                        applyTitleSubtitleMaxLines(itemCard2xnT1V3Binding != null ? itemCard2xnT1V3Binding.tvTitle : null, itemCard2xnT1V3Binding != null ? itemCard2xnT1V3Binding.tvSubTitle : null, item);
                        if (itemCard2xnT1V3Binding != null && (appCompatTextView4 = itemCard2xnT1V3Binding.tvTitle) != null) {
                            SFPalette.TEXT text = SFPalette.TEXT.ITEM_TITLE_COLOR;
                            Item.LayoutData layout4 = item.getLayout();
                            setTextColor(appCompatTextView4, text, layout4 != null ? layout4.getTitleTextColor() : null, R.color.color_414244);
                        }
                        if (itemCard2xnT1V3Binding != null && (appCompatTextView3 = itemCard2xnT1V3Binding.tvSubTitle) != null) {
                            SFPalette.TEXT text2 = SFPalette.TEXT.ITEM_SUBTITLE_COLOR;
                            Item.LayoutData layout5 = item.getLayout();
                            setTextColor(appCompatTextView3, text2, layout5 != null ? layout5.getNameTextColor() : null, R.color.color_7E7E7E);
                        }
                        applyLabelAndDot(itemCard2xnT1V3Binding != null ? itemCard2xnT1V3Binding.tvLabel : null, itemCard2xnT1V3Binding != null ? itemCard2xnT1V3Binding.ivDot : null, item, R.color.sf_white);
                    } else if (Intrinsics.areEqual(item.getItemType(), SFConstants.TYPE_T2)) {
                        androidx.databinding.VI3TfJlk vI3TfJlk2 = this.binding;
                        ItemCard2xnT2V3Binding itemCard2xnT2V3Binding = vI3TfJlk2 instanceof ItemCard2xnT2V3Binding ? (ItemCard2xnT2V3Binding) vI3TfJlk2 : null;
                        SFJsonObject customProperties2 = item.getCustomProperties();
                        String string2 = customProperties2 != null ? customProperties2.getString(SFConstants.IMAGE_POS) : null;
                        if (string2 == null) {
                            ivImgAlignment = IvImgAlignment.START;
                        } else {
                            int iHashCode = string2.hashCode();
                            if (iHashCode != -1364013995) {
                                if (iHashCode != 3317767) {
                                    if (iHashCode == 108511772 && string2.equals(SFConstants.RIGHT)) {
                                        ivImgAlignment = IvImgAlignment.END;
                                    } else {
                                        ivImgAlignment = IvImgAlignment.START;
                                    }
                                } else if (string2.equals(SFConstants.LEFT)) {
                                    ivImgAlignment = IvImgAlignment.START;
                                } else {
                                    ivImgAlignment = IvImgAlignment.START;
                                }
                            } else if (string2.equals(SFConstants.CENTER)) {
                                ivImgAlignment = IvImgAlignment.CENTER;
                            } else {
                                ivImgAlignment = IvImgAlignment.START;
                            }
                        }
                        SFJsonObject customProperties3 = item.getCustomProperties();
                        updateTextVerticalPositionForT2(!StringsKt.equals(SFConstants.TOP, customProperties3 != null ? customProperties3.getString(SFConstants.TEXT_ALIGNMENT) : null, true), ivImgAlignment, item);
                        applyTitleSubtitleMaxLines(itemCard2xnT2V3Binding != null ? itemCard2xnT2V3Binding.tvTitle : null, itemCard2xnT2V3Binding != null ? itemCard2xnT2V3Binding.tvSubTitle : null, item);
                        if (itemCard2xnT2V3Binding != null && (appCompatTextView2 = itemCard2xnT2V3Binding.tvTitle) != null) {
                            SFPalette.TEXT text3 = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
                            Item.LayoutData layout6 = item.getLayout();
                            setTextColor(appCompatTextView2, text3, layout6 != null ? layout6.getTitleTextColor() : null, R.color.color_282828);
                        }
                        if (itemCard2xnT2V3Binding != null && (appCompatTextView = itemCard2xnT2V3Binding.tvSubTitle) != null) {
                            SFPalette.TEXT text4 = SFPalette.TEXT.ITEM_SUBTITLE_COLOR;
                            Item.LayoutData layout7 = item.getLayout();
                            setTextColor(appCompatTextView, text4, layout7 != null ? layout7.getNameTextColor() : null, R.color.color_7E7E7E);
                        }
                        applyLabelAndDot(itemCard2xnT2V3Binding != null ? itemCard2xnT2V3Binding.tvLabel : null, itemCard2xnT2V3Binding != null ? itemCard2xnT2V3Binding.ivDot : null, item, R.color.color_text_101010);
                    }
                    SmartCard2XNV3VH smartCard2XNV3VH = this.smartCard2XNVH1;
                    if (smartCard2XNV3VH != null) {
                        smartCard2XNV3VH.handleGAImpression(item, position);
                    }
                    this.binding.getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.IY86dI
                        @Override // java.lang.Runnable
                        public final void run() {
                            SmartCard2XNV3VH.SmartCard2XNAdapter.Card2XNChildVH.bindItem$lambda$9$lambda$8(this.njNibPNp, view, item, position, item);
                        }
                    });
                }
            }

            public final int getViewType() {
                return this.viewType;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartCard2XNAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction, SmartCard2XNV3VH smartCard2XNVH, boolean z10) {
            super(null, 1, null);
            Intrinsics.checkNotNullParameter(smartCard2XNVH, "smartCard2XNVH");
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
            this.smartCard2XNVH = smartCard2XNVH;
            this.isPrimaryRV = z10;
        }

        private final androidx.databinding.VI3TfJlk getViewDataBinding(ViewGroup parent, int viewType) {
            int i10 = (viewType == 1 || viewType != 2) ? R.layout.item_card_2xn_t1_v3 : R.layout.item_card_2xn_t2_v3;
            androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, i10);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return viewBinding;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            Item item = (Item) CollectionsKt.getOrNull(getItems(), position);
            if (StringsKt.equals(SFConstants.TYPE_T1, item != null ? item.getItemType() : null, true)) {
                return 1;
            }
            return StringsKt.equals(SFConstants.TYPE_T2, item != null ? item.getItemType() : null, true) ? 2 : 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(Card2XNChildVH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Item item = (Item) CollectionsKt.getOrNull(getItems(), position);
            getItemCount();
            Objects.toString(item);
            holder.bindItem(item, position, getView());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public Card2XNChildVH onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            parent.getMeasuredWidth();
            return new Card2XNChildVH(getViewDataBinding(parent, viewType), this.gaListener, this.customAction, this.smartCard2XNVH, viewType, this.isPrimaryRV);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartCard2XNV3VH(SmartCard2xnRootV3Binding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        RecyclerView recyclerview = binding.llLeft.recyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerview, "recyclerview");
        setupRecyclerView(recyclerview, iGAHandlerListener, customAction, true);
        RecyclerView recyclerview2 = binding.llRight.recyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerview2, "recyclerview");
        setupRecyclerView(recyclerview2, iGAHandlerListener, customAction, false);
        binding.setHandler(this);
        this.columnArrays = new ArrayList();
    }

    private final int remapColumnPosition(Item item, int position) {
        List<? extends Item> list;
        if (item == null) {
            return position;
        }
        List<? extends Item> list2 = this.leftItemList;
        int size = list2 != null ? list2.size() : 0;
        List<? extends Item> list3 = this.leftRightList;
        item.setItemListSize(size + (list3 != null ? list3.size() : 0));
        return (!Intrinsics.areEqual(item.getStateMap().get(SFConstants.IS_PRIMARY_ITEM), Boolean.FALSE) || (list = this.leftItemList) == null || list.isEmpty()) ? position : position + list.size();
    }

    private final void setupRecyclerView(RecyclerView recyclerview, IGAHandlerListener gaListener, CustomAction customAction, boolean isPrimaryRV) {
        recyclerview.setLayoutManager(new LinearLayoutManager(this.binding.getRoot().getContext(), 1, false));
        recyclerview.setAdapter(new SmartCard2XNAdapter(gaListener, customAction, this, isPrimaryRV));
        recyclerview.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SmartCard2XNV3VH.setupRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) < state.aXYSYCVY() - 1) {
                    outRect.bottom = ViewUtils.convertDpToPixel(8.0f, SmartCard2XNV3VH.this.getContext());
                }
            }
        });
    }

    private final void updateAdapter(LytCard2xnChildBinding subviewRootBinding, RecyclerView recyclerview, List<? extends Item> itemList, String subViewConstants) {
        Objects.toString(itemList);
        List<? extends Item> list = itemList;
        if (list == null || list.isEmpty()) {
            subviewRootBinding.getRoot().setVisibility(4);
            return;
        }
        subviewRootBinding.getRoot().setVisibility(0);
        RecyclerView.GU39Hcg adapter = recyclerview.getAdapter();
        SmartCard2XNAdapter smartCard2XNAdapter = adapter instanceof SmartCard2XNAdapter ? (SmartCard2XNAdapter) adapter : null;
        if (smartCard2XNAdapter != null) {
            DiffItemAdapter.updateItems$default(smartCard2XNAdapter, itemList, this.binding.getView(), null, 4, null);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (view != null) {
            this.binding.setView(view);
            view.getTitle();
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            AppCompatTextView tvViewTitle = this.binding.tvViewTitle;
            Intrinsics.checkNotNullExpressionValue(tvViewTitle, "tvViewTitle");
            homeRevampV3.setTitleStyle(tvViewTitle, getmCustomAction());
            Object obj = view.getStateMap().get(SFConstants.COLUMN_ARRAY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.List<net.one97.storefront.modal.sfcommon.Item>>");
            List<List<Item>> listAsMutableList = TypeIntrinsics.asMutableList(obj);
            this.columnArrays = listAsMutableList;
            this.leftItemList = (List) CollectionsKt.getOrNull(listAsMutableList, 0);
            this.leftRightList = (List) CollectionsKt.getOrNull(this.columnArrays, 1);
            LytCard2xnChildBinding llLeft = this.binding.llLeft;
            Intrinsics.checkNotNullExpressionValue(llLeft, "llLeft");
            RecyclerView recyclerview = this.binding.llLeft.recyclerview;
            Intrinsics.checkNotNullExpressionValue(recyclerview, "recyclerview");
            updateAdapter(llLeft, recyclerview, this.leftItemList, SFConstants.LEFT_ITEM_LIST);
            LytCard2xnChildBinding llRight = this.binding.llRight;
            Intrinsics.checkNotNullExpressionValue(llRight, "llRight");
            RecyclerView recyclerview2 = this.binding.llRight.recyclerview;
            Intrinsics.checkNotNullExpressionValue(recyclerview2, "recyclerview");
            updateAdapter(llRight, recyclerview2, this.leftRightList, SFConstants.RIGHT_ITEM_LIST);
            this.binding.executePendingBindings();
        }
    }

    public final int getFinalPos(Item item, int pos) {
        return remapColumnPosition(item, pos);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleDeepLink(Item item, int position) {
        if (item != null) {
            super.handleDeepLink(item, remapColumnPosition(item, position));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void handleGAImpression(Item item, int position) {
        if (item != null) {
            super.handleGAImpression(item, remapColumnPosition(item, position));
        }
    }
}
