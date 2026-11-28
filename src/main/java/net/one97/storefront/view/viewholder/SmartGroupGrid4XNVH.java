package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFReminderFluxActions;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.Lyt4xnGridBinding;
import net.one97.storefront.databinding.LytInputCtaBinding;
import net.one97.storefront.databinding.LytViewAllBottomBinding;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.BottomViewAllCtaHelper;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.Footer2Helper;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.adapter.ChipViewAdapter;
import net.one97.storefront.view.adapter.SmartGroupGridAdapter;
import net.one97.storefront.view.decoration.GridI4xnDecoration;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SmartGroupGrid4XNVH extends ClickableRVChildViewHolder implements androidx.lifecycle.XR9Xco, SFReminderFluxActions, com.paytm.eventflux.sdk.JQAVH {
    private static final String CONFIG_SHIMMER_ACTIVE = "config_shimmer_active";
    private static final String CONFIG_SHIMMER_PENDING_HIDE = "config_shimmer_pending_hide";
    private String TAG_4XN;
    public androidx.databinding.Gyx10a accExpandGroup;
    public SmartGroupGridAdapter adapter;
    public androidx.databinding.VI3TfJlk binding;
    private LytViewAllBottomBinding bottomViewAllBinding;
    public ChipViewAdapter chipAdapter;
    private ShimmerFrameLayout configShimmerFrame;
    private View configShimmerRoot;
    private View configShimmerSkeleton;
    private ViewStub configShimmerStub;
    public Context context;
    private SFConstants.FooterType currentFooterType;
    public CustomAction customAction;
    private ComposeView footer2ComposeView;
    private ViewStub footer2ViewStub;
    private ComposeView footerComposeView;
    private ViewStub footerViewStub;
    public LytInputCtaBinding inputCtaBinding;
    public IGAHandlerListener listener;
    public net.one97.storefront.modal.sfcommon.View mView;
    private final List<com.paytm.eventflux.sdk.HicDZW> pubEventTypes;
    protected ArrayList<Item> reminderItemList;
    private SFFluxManager sfFluxManager;
    private SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding;
    final SmartRemainderListener smartRemainderListener;
    public Drawable widgetBg;
    public int widgetType;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$androidx$lifecycle$Lifecycle$Event;

        static {
            int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
            $SwitchMap$androidx$lifecycle$Lifecycle$Event = iArr;
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$lifecycle$Lifecycle$Event[androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$lifecycle$Lifecycle$Event[androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SmartGroupGrid4XNVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.reminderItemList = new ArrayList<>();
        this.accExpandGroup = null;
        this.smartGroupGrid4xnRvBinding = null;
        this.sfFluxManager = new SFFluxManager(this);
        this.footerViewStub = null;
        this.footerComposeView = null;
        this.currentFooterType = SFConstants.FooterType.NONE;
        this.footer2ViewStub = null;
        this.footer2ComposeView = null;
        this.bottomViewAllBinding = null;
        this.TAG_4XN = SmartGroupGrid4XNVH.class.getSimpleName();
        this.smartRemainderListener = new SmartRemainderListener() { // from class: net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH.3
            @Override // net.one97.storefront.view.actions.SmartRemainderListener
            public void updateAdapter(int i10) {
                ArrayList<Item> arrayList = SmartGroupGrid4XNVH.this.reminderItemList;
                if (arrayList == null || arrayList.size() <= i10) {
                    return;
                }
                Item item = arrayList.get(i10);
                Iterator<Item> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (Objects.equals(it2.next().getUniqueId(), item.getUniqueId())) {
                        it2.remove();
                        break;
                    }
                }
                SmartGroupGrid4XNVH.this.postRefreshReminderEventflux(item);
            }
        };
        this.pubEventTypes = Arrays.asList(EventType.STOREFRONT_EVENT);
    }

    private void apply4xnFooter2AndBottomLayout(net.one97.storefront.modal.sfcommon.View view) {
        ViewStub viewStub;
        ComposeView composeView;
        if (this.smartGroupGrid4xnRvBinding == null) {
            return;
        }
        if ("v1".equalsIgnoreCase(getStorefrontUIType())) {
            Footer2Helper footer2Helper = Footer2Helper.INSTANCE;
            net.one97.storefront.modal.sfcommon.View viewFindSubViewByType = footer2Helper.findSubViewByType(view, ViewHolderFactory.SMART_ICON_TICKER);
            if (viewFindSubViewByType == null || viewFindSubViewByType.getItems() == null || viewFindSubViewByType.getItems().isEmpty()) {
                ComposeView composeView2 = this.footer2ComposeView;
                if (composeView2 != null) {
                    composeView2.setVisibility(8);
                }
            } else {
                viewFindSubViewByType.setParentPos(String.valueOf(getAdapterPosition() + 1));
                if (this.footer2ComposeView == null && (viewStub = this.footer2ViewStub) != null) {
                    this.footer2ComposeView = footer2Helper.inflateFooter2Stub(viewStub);
                    this.footer2ViewStub = null;
                }
                if (this.footer2ComposeView != null) {
                    RecyclerView recyclerView = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
                    boolean z10 = recyclerView != null && recyclerView.getVisibility() == 0;
                    ComposeView composeView3 = this.footerComposeView;
                    boolean z11 = composeView3 != null && composeView3.getVisibility() == 0;
                    ComposeView composeView4 = this.footer2ComposeView;
                    SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding;
                    footer2Helper.updateFooter2Constraint4xn(composeView4, smartGroupGrid4xnRvBinding.accLlParent, this.context, z10, smartGroupGrid4xnRvBinding.accFooterViewChipRV, z11, this.footerComposeView, R.id.acc_expandGroup);
                    footer2Helper.setupFooter2Content(this.footer2ComposeView, this, viewFindSubViewByType, getmCustomAction());
                }
            }
        } else {
            ComposeView composeView5 = this.footer2ComposeView;
            if (composeView5 != null) {
                composeView5.setVisibility(8);
            }
        }
        ComposeView composeView6 = this.footer2ComposeView;
        boolean z12 = composeView6 != null && composeView6.getVisibility() == 0;
        RecyclerView recyclerView2 = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
        boolean z13 = recyclerView2 != null && recyclerView2.getVisibility() == 0;
        ComposeView composeView7 = this.footerComposeView;
        boolean z14 = composeView7 != null && composeView7.getVisibility() == 0;
        boolean zIsBottomViewAllVisible = isBottomViewAllVisible();
        boolean z15 = (!z13 || z12 || zIsBottomViewAllVisible) ? false : true;
        boolean z16 = (!z14 || z12 || zIsBottomViewAllVisible) ? false : true;
        androidx.databinding.Gyx10a gyx10a = this.accExpandGroup;
        if (gyx10a != null && gyx10a.dUI84() != null) {
            View root = this.accExpandGroup.dUI84().getRoot();
            if (root.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) root.getLayoutParams();
                if (!z13 && !z14 && !z12) {
                    layoutParams.qLLw0g = -1;
                    layoutParams.q1ORKN = R.id.gl_bottom;
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                } else if (z12 && this.footer2ComposeView != null) {
                    layoutParams.q1ORKN = -1;
                    layoutParams.qLLw0g = R.id.footer2_compose_view;
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                } else if (!z14 || (composeView = this.footerComposeView) == null) {
                    layoutParams.q1ORKN = -1;
                    layoutParams.qLLw0g = R.id.acc_footerViewChipRV;
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                } else {
                    layoutParams.q1ORKN = -1;
                    layoutParams.qLLw0g = composeView.getId();
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                }
                root.setLayoutParams(layoutParams);
            }
        }
        RecyclerView recyclerView3 = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
        if (recyclerView3 != null && (recyclerView3.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) recyclerView3.getLayoutParams();
            int visibility = recyclerView3.getVisibility();
            if ((visibility == 0 || visibility == 4) && z15) {
                layoutParams2.q1ORKN = R.id.gl_bottom;
                layoutParams2.qLLw0g = -1;
            } else {
                layoutParams2.q1ORKN = -1;
                layoutParams2.qLLw0g = -1;
            }
            recyclerView3.setLayoutParams(layoutParams2);
        }
        ComposeView composeView8 = this.footerComposeView;
        if (composeView8 != null && (composeView8.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.footerComposeView.getLayoutParams();
            layoutParams3.q1ORKN = z16 ? R.id.gl_bottom : -1;
            this.footerComposeView.setLayoutParams(layoutParams3);
        }
        applyBottomViewAllAnchor(zIsBottomViewAllVisible, z12, z14, z13);
        if (!zIsBottomViewAllVisible || !z12 || this.footer2ComposeView == null || getBottomViewAllContainer() == null) {
            return;
        }
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(16);
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.footer2ComposeView.getLayoutParams();
        layoutParams4.zPJpxWz = getBottomViewAllContainer().getId();
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = iOsx7Pl0E;
        layoutParams4.q1ORKN = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = 0;
        this.footer2ComposeView.setLayoutParams(layoutParams4);
    }

    private void applyBottomViewAllAnchor(boolean z10, boolean z11, boolean z12, boolean z13) {
        int id2;
        ComposeView composeView;
        if (z10 && getBottomViewAllContainer() != null && (getBottomViewAllContainer().getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            if (!z12 || (composeView = this.footerComposeView) == null) {
                id2 = z13 ? R.id.acc_footerViewChipRV : R.id.acc_expandGroup;
            } else {
                id2 = composeView.getId();
            }
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(16);
            if (!z11 || this.footer2ComposeView == null) {
                BottomViewAllCtaHelper.anchorBelowAndOwnParentBottom(getBottomViewAllContainer(), id2, iOsx7Pl0E);
            } else {
                BottomViewAllCtaHelper.anchorBetween(getBottomViewAllContainer(), id2, this.footer2ComposeView.getId(), iOsx7Pl0E);
            }
        }
    }

    private void clearConfigShimmerFlags(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            view.getStateMap().remove(CONFIG_SHIMMER_ACTIVE);
            view.getStateMap().remove(CONFIG_SHIMMER_PENDING_HIDE);
        }
    }

    private void closeCountText(int i10) {
        LogUtils.d(this.TAG_4XN, "count " + i10);
        if (i10 == 0) {
            this.customAction.getSfListener().notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), this.mView);
        }
    }

    private Item constructItem(String str) {
        Item item = new Item();
        item.setUrlType("embed");
        item.setmUrl(str);
        return item;
    }

    private void createFooterComposeView(net.one97.storefront.modal.sfcommon.View view, boolean z10, SmartRemainderListener smartRemainderListener) {
        ViewStub viewStub;
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding;
        if (smartGroupGrid4xnRvBinding != null) {
            RecyclerView recyclerView = smartGroupGrid4xnRvBinding.accFooterViewChipRV;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            if (this.footerComposeView == null && (viewStub = this.footerViewStub) != null) {
                try {
                    viewStub.setLayoutResource(R.layout.footer_compose_view);
                    View viewInflate = this.footerViewStub.inflate();
                    this.footerViewStub = null;
                    if (viewInflate instanceof ComposeView) {
                        this.footerComposeView = (ComposeView) viewInflate;
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, ViewUtils.convertDpToPixel(56.0f, this.context));
                        layoutParams.zPJpxWz = R.id.acc_expandGroup;
                        layoutParams.q1ORKN = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ViewUtils.convertDpToPixel(16.0f, this.context);
                        this.footerComposeView.setLayoutParams(layoutParams);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
            ComposeView composeView = this.footerComposeView;
            if (composeView != null) {
                composeView.setVisibility(0);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(view.getItems());
                new BillReminderComposeManager(this, view, arrayList, z10, smartRemainderListener).setupComposeView(this.footerComposeView, getmCustomAction());
            }
        }
    }

    private void createFooterView() {
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding;
        if (smartGroupGrid4xnRvBinding == null || smartGroupGrid4xnRvBinding.accFooterViewChipRV == null) {
            return;
        }
        ChipViewAdapter chipViewAdapter = new ChipViewAdapter(this.smartRemainderListener, this.listener, this.customAction, true);
        this.chipAdapter = chipViewAdapter;
        this.smartGroupGrid4xnRvBinding.accFooterViewChipRV.setAdapter(chipViewAdapter);
        this.smartGroupGrid4xnRvBinding.accFooterViewChipRV.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH.1
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
                super.getItemOffsets(rect, view, recyclerView, iMpOqqn);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition == -1) {
                    return;
                }
                int itemCount = recyclerView.getAdapter().getItemCount();
                if (itemCount <= 0 || childAdapterPosition != itemCount - 1) {
                    rect.right = p497q7.LNd998w.osx7Pl0E(12);
                }
            }
        });
        RecyclerView.VI3TfJlk layoutManager = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            CustomActionHelper.INSTANCE.configurePooling(this.smartGroupGrid4xnRvBinding.accFooterViewChipRV, (LinearLayoutManager) layoutManager, this.customAction, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, false);
        }
    }

    private void deferConfigShimmerHide() {
        RecyclerView gridRv = getGridRv();
        if (gridRv != null) {
            gridRv.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.W4ATocO
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$deferConfigShimmerHide$2();
                }
            });
            return;
        }
        hideConfigShimmerNow();
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        if (view != null) {
            clearConfigShimmerFlags(view);
        }
    }

    private void disableButtonForSomeTime() {
        LytInputCtaBinding lytInputCtaBinding = this.inputCtaBinding;
        if (lytInputCtaBinding != null) {
            lytInputCtaBinding.accInputCtaHeight.setEnabled(false);
            new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.GOEop
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$disableButtonForSomeTime$5();
                }
            }, 2000L);
        }
    }

    private void ensureConfigShimmerInflated() {
        ViewStub viewStub;
        if (this.configShimmerRoot == null && (viewStub = this.configShimmerStub) != null) {
            View viewInflate = viewStub.inflate();
            this.configShimmerRoot = viewInflate;
            this.configShimmerStub = null;
            this.configShimmerFrame = (ShimmerFrameLayout) viewInflate.findViewById(R.id.config_shimmer_frame);
            this.configShimmerSkeleton = this.configShimmerRoot.findViewById(R.id.config_shimmer_skeleton);
            setupConfigShimmerPalette();
        }
    }

    private void fireRecentTabGa(Item item, String str, String str2, net.one97.storefront.modal.sfcommon.View view) {
        if (this.listener != null) {
            item.getStateMap().put(SFConstants.FLAVOUR_KEY, CustomActionHelper.INSTANCE.getFlavour(this.customAction));
            this.listener.onItemClick(item, 0, true);
            return;
        }
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        Context context = this.context;
        if (TextUtils.isEmpty(str2)) {
            str2 = "_clicked";
        }
        communicationListener.sendCustomGTMEvents(context, str, str2, String.valueOf(view.getId()), null, "/", this.context.getString(R.string.verticalId));
    }

    private RecyclerView getGridRv() {
        androidx.databinding.Gyx10a gyx10a = this.accExpandGroup;
        if (gyx10a != null && gyx10a.zPJpxWz()) {
            androidx.databinding.VI3TfJlk vI3TfJlkDUI84 = this.accExpandGroup.dUI84();
            if (vI3TfJlkDUI84 instanceof Lyt4xnGridBinding) {
                return ((Lyt4xnGridBinding) vI3TfJlkDUI84).accGridRv;
            }
        }
        return null;
    }

    public static boolean hasScrollTickerFooterSubView(net.one97.storefront.modal.sfcommon.View view) {
        return Footer2Helper.INSTANCE.findSubViewByType(view, "smart-icon-scroll-ticker") != null;
    }

    private void hideConfigShimmerNow() {
        View view = this.configShimmerRoot;
        if (view != null && view.getVisibility() != 8) {
            ShimmerFrameLayout shimmerFrameLayout = this.configShimmerFrame;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.mTWLV();
            }
            this.configShimmerRoot.setVisibility(8);
        }
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding;
        if (smartGroupGrid4xnRvBinding != null) {
            if (smartGroupGrid4xnRvBinding.quickMoney.getVisibility() == 4) {
                this.smartGroupGrid4xnRvBinding.quickMoney.setVisibility(0);
            }
            if (this.smartGroupGrid4xnRvBinding.accTextRightContainer.getVisibility() == 4) {
                this.smartGroupGrid4xnRvBinding.accTextRightContainer.setVisibility(0);
            }
        }
        setGridRvVisibilityAndHeight(0, -2);
    }

    private boolean isBottomViewAllVisible() {
        return getBottomViewAllContainer() != null && getBottomViewAllContainer().getVisibility() == 0;
    }

    private boolean isConfigShimmerActive(net.one97.storefront.modal.sfcommon.View view) {
        return view != null && Boolean.TRUE.equals(view.getStateMap().get(CONFIG_SHIMMER_ACTIVE));
    }

    public static boolean isUpiSuggestionExternalConfig(net.one97.storefront.modal.sfcommon.View view) {
        Object objOpt;
        if (view == null) {
            return false;
        }
        Object externalConfig = view.getExternalConfig();
        if (!(externalConfig instanceof Map)) {
            if (externalConfig instanceof JSONObject) {
                objOpt = ((JSONObject) externalConfig).opt("method");
            }
        }
        objOpt = ((Map) externalConfig).get("method");
        return objOpt != null && SFConstants.UPI_SUGGESTION.equalsIgnoreCase(String.valueOf(objOpt));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deferConfigShimmerHide$2() {
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Object obj = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        Objects.toString(view != null ? view.getStateMap().get(CONFIG_SHIMMER_PENDING_HIDE) : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 != null) {
            obj = view2.getStateMap().get(CONFIG_SHIMMER_PENDING_HIDE);
        }
        Objects.toString(obj);
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        if (view3 == null || !Boolean.TRUE.equals(view3.getStateMap().get(CONFIG_SHIMMER_PENDING_HIDE))) {
            return;
        }
        hideConfigShimmerNow();
        clearConfigShimmerFlags(this.mView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$disableButtonForSomeTime$5() {
        this.inputCtaBinding.accInputCtaHeight.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SFBaseViewHolder lambda$initiateChildPreInflation$6(int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
        return new SmartGroupItemVH(vI3TfJlk, getIgaHandlerListener(), this.customAction, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshReminder$7() {
        RecyclerView recyclerView = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVPAOnRightContainer$3(Item item, View view) {
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(view.getContext(), this.customAction), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVPAOnRightContainer$4(View view) {
        Item item = new Item();
        item.setmTitle(getRecentImage().getContext().getString(R.string.jr_upi_id_copied));
        item.setmUrl("paytmmp://clipboard");
        DeeplLinkHandler.INSTANCE.handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(view.getContext(), this.customAction), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$widgetInitialization$0(int i10, CustomAction customAction, int i11, ViewStub viewStub, View view) {
        setGridBinding(i10, this.accExpandGroup.dUI84(), this.listener, customAction, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$widgetInitialization$1(ViewStub viewStub, View view) {
        setupInputCTABinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postRefreshReminderEventflux(Item item) {
        if (CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), this.customAction) != null) {
            postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, null, SFConstants.SF_REFRESH_REMINDER, RecoUtils.createReminderRemoveEventMetaData(item, String.valueOf(hashCode()))));
        }
    }

    private void registerFluxManager() {
        this.sfFluxManager.subscribe();
    }

    private void setGridRvVisibilityAndHeight(int i10, int i11) {
        RecyclerView gridRv = getGridRv();
        if (gridRv == null) {
            return;
        }
        gridRv.setVisibility(i10);
        ViewGroup.LayoutParams layoutParams = gridRv.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i11;
            gridRv.setLayoutParams(layoutParams);
        }
    }

    private void setLayoutManager(RecyclerView recyclerView, int i10) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, i10);
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.LAYOUT_SMART_CARD_4XN) == this.widgetType) {
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.AAnYcst() { // from class: net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH.2
                @Override // androidx.recyclerview.widget.GridLayoutManager.AAnYcst
                public int getSpanSize(int i11) {
                    Item item = SmartGroupGrid4XNVH.this.adapter.getItems().get(i11);
                    SFUtils sFUtils = SFUtils.INSTANCE;
                    if (sFUtils.getSpanFromStateMap(item) == null || !(sFUtils.getSpanFromStateMap(item) instanceof Integer)) {
                        return 3;
                    }
                    return ((Integer) item.getStateMap().get(SFConstants.SPAN_SIZE)).intValue();
                }
            });
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        CustomActionHelper.INSTANCE.configurePooling(recyclerView, gridLayoutManager, this.customAction, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00d2  */
    private void setVPAOnRightContainer(Item item, net.one97.storefront.modal.sfcommon.View view) {
        final Item item2;
        String str;
        if (item.getLayout() == null) {
            getAccTextRightContainer().setVisibility(8);
            return;
        }
        view.getViewTab().getType();
        getAccTextRightContainer().setVisibility(0);
        getAccTextRightContainer().setClickable(false);
        if (TextUtils.isEmpty(item.getLayout().getmLabel())) {
            item2 = item;
        } else {
            if (TextUtils.isEmpty(item.getmName())) {
                str = item.getLayout().getmLabel();
            } else {
                str = item.getmName() + " " + item.getLayout().getmLabel();
            }
            this.smartGroupGrid4xnRvBinding.rightTextView.setVisibility(0);
            this.smartGroupGrid4xnRvBinding.rightTextView.setText(str);
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            TextView textView = this.smartGroupGrid4xnRvBinding.rightTextView;
            companion.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
            if (TextUtils.isEmpty(item.getLayout().getTextColor())) {
                setTextColor(this.smartGroupGrid4xnRvBinding.rightTextView, SFPalette.TEXT.VIEW_TAB_COLOR, item.getLayout().getTextColor(), getViewTabFallbackColor());
            } else {
                setTextColor(this.smartGroupGrid4xnRvBinding.rightTextView, SFPalette.TEXT.VIEW_TAB_COLOR, item.getLayout().getTextColor(), getViewTabFallbackColor());
            }
            if (item.getUrl() == null || item.getUrl() == null) {
                item2 = item;
            } else {
                item2 = item;
                this.smartGroupGrid4xnRvBinding.rightTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.HdNpBP
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.njNibPNp.lambda$setVPAOnRightContainer$3(item2, view2);
                    }
                });
            }
        }
        if (item2.getmImageUrl() == null) {
            getRecentImage().setVisibility(8);
            return;
        }
        TextView textView2 = this.smartGroupGrid4xnRvBinding.rightTextView;
        textView2.setPadding(textView2.getPaddingLeft(), this.smartGroupGrid4xnRvBinding.rightTextView.getPaddingTop(), this.smartGroupGrid4xnRvBinding.rightTextView.getPaddingRight() + ViewUtils.convertDpToPixel(2.0f, this.smartGroupGrid4xnRvBinding.rightTextView.getContext()), this.smartGroupGrid4xnRvBinding.rightTextView.getPaddingBottom());
        AppCompatImageView recentImage = getRecentImage();
        recentImage.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = recentImage.getLayoutParams();
        layoutParams.width = ViewUtils.convertDpToPixel(16.0f, this.context);
        layoutParams.height = ViewUtils.convertDpToPixel(16.0f, this.context);
        recentImage.setLayoutParams(layoutParams);
        recentImage.setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(recentImage.getContext(), R.string.sf_description_copy_upi));
        ClickableRVChildViewHolder.setImageUrl(recentImage, item2.getmImageUrl(), 0, false, true, CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction) ? R.drawable.sf_smart_grid_placeholder_dark : R.drawable.picasso_default_placeholder, this.context, false, this.customAction, true);
        getRecentImage().setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.HjFhl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.lambda$setVPAOnRightContainer$4(view2);
            }
        });
    }

    private void setupConfigShimmerPalette() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        SFPalette.BG bg2 = SFPalette.BG.SHIMMER_PILL_COLOR_NEW;
        int i10 = R.color.sf_white;
        int iResolveColor = SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, getmCustomAction()));
        int iResolveColor2 = SFPaletteUtility.resolveColor(this.context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR_NEW, i10, null, getmCustomAction()));
        View view = this.configShimmerSkeleton;
        if (view != null) {
            view.setBackgroundTintList(null);
            this.configShimmerSkeleton.setBackgroundResource(R.drawable.sf_4xn_shimmer_light);
            this.configShimmerSkeleton.setBackgroundTintList(ColorStateList.valueOf(iResolveColor));
        }
        ShimmerFrameLayout shimmerFrameLayout = this.configShimmerFrame;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setBackgroundTintList(null);
            this.configShimmerFrame.setBackgroundTintList(ColorStateList.valueOf(iResolveColor2));
        }
    }

    private void setupInputCTABinding() {
        LytInputCtaBinding lytInputCtaBinding = (LytInputCtaBinding) getInputCta().dUI84();
        this.inputCtaBinding = lytInputCtaBinding;
        WidgetUtil.INSTANCE.updateContainerBackground(lytInputCtaBinding.getRoot(), "#40101010", SFConstants.SF_TRANSPARENT_COLOR_CONSTANT, 2);
    }

    private void showConfigShimmer(net.one97.storefront.modal.sfcommon.View view) {
        ensureConfigShimmerInflated();
        if (this.configShimmerRoot == null) {
            return;
        }
        if (view != null) {
            view.getStateMap().put(CONFIG_SHIMMER_ACTIVE, Boolean.TRUE);
        }
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding;
        if (smartGroupGrid4xnRvBinding != null) {
            smartGroupGrid4xnRvBinding.quickMoney.setVisibility(4);
            this.smartGroupGrid4xnRvBinding.accTextRightContainer.setVisibility(4);
        }
        setGridRvVisibilityAndHeight(4, p497q7.LNd998w.osx7Pl0E(Constants.ACTION_UID_VIEWER));
        this.configShimmerRoot.setVisibility(0);
        this.configShimmerRoot.bringToFront();
        ShimmerFrameLayout shimmerFrameLayout = this.configShimmerFrame;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.yxejkub();
        }
    }

    private void stopFooterShimmer() {
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding;
        ShimmerFrameLayout shimmerFrameLayout;
        if (this.binding == null || (smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding) == null || (shimmerFrameLayout = smartGroupGrid4xnRvBinding.accFooterShimmer) == null) {
            return;
        }
        shimmerFrameLayout.setVisibility(8);
        this.smartGroupGrid4xnRvBinding.accFooterShimmer.mTWLV();
    }

    private void unregisterFluxManager() {
        this.sfFluxManager.stopSubscribe();
    }

    private void updateTitleTextColor(net.one97.storefront.modal.sfcommon.View view) {
        if (WidgetUtil.INSTANCE.isBgGradientPresent(view)) {
            SFPaletteUtility.setSfTextColor(this.smartGroupGrid4xnRvBinding.quickMoney, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TEXT_UNIVERSAL_LIGHT, R.color.color_ffffff, null, this.customAction));
        } else {
            SFPaletteUtility.setSfTextColor(this.smartGroupGrid4xnRvBinding.quickMoney, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_141414, null, this.customAction));
        }
    }

    public void apply4xnTitleVisibilityAndSpacing(net.one97.storefront.modal.sfcommon.View view) {
        if (this.smartGroupGrid4xnRvBinding == null) {
            return;
        }
        View root = null;
        boolean zHasRenderable4xnTitle = HomeRevampV3.hasRenderable4xnTitle(view != null ? view.getTitle() : null);
        boolean z10 = (view == null || view.getViewTab() == null || view.getViewTab().getType() == null) ? false : true;
        boolean z11 = z10 && !(z10 && "bottom".equalsIgnoreCase(view.getViewTab().getPosition())) && zHasRenderable4xnTitle;
        TextView textView = this.smartGroupGrid4xnRvBinding.quickMoney;
        if (textView != null) {
            if (zHasRenderable4xnTitle) {
                textView.setText(view.getTitle());
                textView.setVisibility(0);
            } else {
                textView.setText("");
                textView.setVisibility(8);
            }
        }
        if (getGlTop() != null) {
            if (!zHasRenderable4xnTitle && !z11 && (view == null || StringUtils.isEmpty(view.getSubtitle()))) {
                getGlTop().setGuidelineBegin(0);
            } else if (view == null || !"v2".equals(getStorefrontUIType())) {
                getGlTop().setGuidelineBegin(HomeRevampV3.INSTANCE.getSPACE_TITLE_TOP());
            } else {
                getGlTop().setGuidelineBegin((int) WidgetUtil.INSTANCE.getWTopBottomPaddingV2());
            }
        }
        LinearLayout linearLayout = this.smartGroupGrid4xnRvBinding.accTextRightContainer;
        if (linearLayout != null && (linearLayout.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) linearLayout.getLayoutParams();
            if (zHasRenderable4xnTitle || !z11) {
                layoutParams.zPJpxWz = -1;
                int i10 = R.id.quick_money;
                layoutParams.rjljd6i = i10;
                layoutParams.q1ORKN = i10;
                layoutParams.rtsRj = i10;
            } else {
                layoutParams.rjljd6i = -1;
                layoutParams.q1ORKN = -1;
                layoutParams.rtsRj = -1;
                layoutParams.zPJpxWz = R.id.gl_top;
            }
            linearLayout.setLayoutParams(layoutParams);
        }
        boolean z12 = ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN) == this.widgetType;
        androidx.databinding.Gyx10a gyx10a = this.accExpandGroup;
        if (gyx10a != null && gyx10a.zPJpxWz() && this.accExpandGroup.dUI84() != null) {
            root = this.accExpandGroup.dUI84().getRoot();
        }
        if (!zHasRenderable4xnTitle && z11 && root != null && (root.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) root.getLayoutParams();
            layoutParams2.zPJpxWz = R.id.acc_text_right_container;
            layoutParams2.c1pvtY = p497q7.LNd998w.osx7Pl0E(16);
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = p497q7.LNd998w.osx7Pl0E(12);
            root.setLayoutParams(layoutParams2);
            return;
        }
        if (root == null || !(root.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            HomeRevampV3.applySmartIcon4xnTitleGoneSpacing(root, getGridRv(), zHasRenderable4xnTitle, z12, false);
            return;
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) root.getLayoutParams();
        layoutParams3.zPJpxWz = R.id.quick_money;
        root.setLayoutParams(layoutParams3);
        HomeRevampV3.applySmartIcon4xnTitleGoneSpacing(root, getGridRv(), zHasRenderable4xnTitle, z12, false);
    }

    public int defaultPillBgColor() {
        return R.color.widget_bg_color_regular;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        net.one97.storefront.modal.sfcommon.View view2;
        super.doBinding(view);
        this.mView = view;
        this.reminderItemList.clear();
        view.setGaData(getGAData());
        this.smartGroupGrid4xnRvBinding.setView(view);
        List<Item> items = view.getItems();
        if (items != null) {
            items.size();
        }
        isConfigShimmerActive(view);
        Boolean.TRUE.equals(view.getStateMap().get(CONFIG_SHIMMER_PENDING_HIDE));
        if (items != null) {
            items.size();
        }
        isConfigShimmerActive(view);
        setAdapterData(items, view);
        boolean z10 = ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equalsIgnoreCase(view.getType()) && HomeRevampV3.isSmartCard4xnV1New(getStorefrontUIType(), getmCustomAction());
        if (z10) {
            this.smartGroupGrid4xnRvBinding.glBottom.setGuidelineEnd(0);
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            HomeRevampV3.applySmartCard4xnRootChrome(this.smartGroupGrid4xnRvBinding.accLlParent, view, getmCustomAction());
            RecyclerView gridRv = getGridRv();
            if (gridRv != null && (gridRv.getLayoutManager() instanceof GridLayoutManager)) {
                HomeRevampV3.ensureSmartCard4xnItemDecoration(gridRv, ((GridLayoutManager) gridRv.getLayoutManager()).getSpanCount());
            }
            view2 = view;
        } else {
            this.smartGroupGrid4xnRvBinding.glBottom.setGuidelineEnd(p497q7.LNd998w.osx7Pl0E(16));
            view2 = view;
            WidgetUtil.INSTANCE.updateContainerBackGround(view2, this.context, this.smartGroupGrid4xnRvBinding.accLlParent, R.color.sf_white, getmCustomAction());
        }
        handleHeaderContainerAndInputCTA(view2);
        updateHeader4xn(view2);
        updateFooterView(view2);
        apply4xnFooter2AndBottomLayout(view2);
        if (z10) {
            HomeRevampV3 homeRevampV4 = HomeRevampV3.INSTANCE;
            HomeRevampV3.applySmartCard4xnRoot(this.smartGroupGrid4xnRvBinding.accLlParent, getGridRv(), this.smartGroupGrid4xnRvBinding.quickMoney, getmCustomAction(), view2);
        }
        if (!z10) {
            WidgetUtil.INSTANCE.updateViewGroupTopBottomMargin(view2.getmMetaLayout(), this.smartGroupGrid4xnRvBinding.accLlParent, this.context, HomeRevampV3.INSTANCE.getTOP_BOTTOM_MARGIN_V3());
        }
        updateTitleTextColor(view2);
        if (!z10) {
            apply4xnTitleVisibilityAndSpacing(view2);
        }
        if (isConfigShimmerActive(view2)) {
            if (this.smartGroupGrid4xnRvBinding != null) {
                if (HomeRevampV3.hasRenderable4xnTitle(view2.getTitle())) {
                    this.smartGroupGrid4xnRvBinding.quickMoney.setVisibility(4);
                } else {
                    this.smartGroupGrid4xnRvBinding.quickMoney.setVisibility(8);
                }
                if (this.smartGroupGrid4xnRvBinding.accTextRightContainer.getVisibility() != 8) {
                    this.smartGroupGrid4xnRvBinding.accTextRightContainer.setVisibility(4);
                }
            }
            setGridRvVisibilityAndHeight(4, p497q7.LNd998w.osx7Pl0E(Constants.ACTION_UID_VIEWER));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doRebinding(Bundle bundle, net.one97.storefront.modal.sfcommon.View view, SFBaseViewHolder.IParentListProvider iParentListProvider) {
        LogUtils.d("4xn", "Re-bind called for 4xn widget");
        super.doRebinding(bundle, view, iParentListProvider);
    }

    public boolean ensureBottomViewAllInflated(net.one97.storefront.modal.sfcommon.View view) {
        LytViewAllBottomBinding lytViewAllBottomBindingEnsureInflated = BottomViewAllCtaHelper.ensureInflated(getBottomViewAllStub(), this.bottomViewAllBinding, view, this);
        if (lytViewAllBottomBindingEnsureInflated == null) {
            return false;
        }
        this.bottomViewAllBinding = lytViewAllBottomBindingEnsureInflated;
        return true;
    }

    public LinearLayout getAccTextRightContainer() {
        return this.smartGroupGrid4xnRvBinding.accTextRightContainer;
    }

    public ConstraintLayout getBottomViewAllContainer() {
        LytViewAllBottomBinding lytViewAllBottomBinding = this.bottomViewAllBinding;
        if (lytViewAllBottomBinding != null) {
            return lytViewAllBottomBinding.accViewAllBottomContainer;
        }
        return null;
    }

    public ImageView getBottomViewAllIcon() {
        LytViewAllBottomBinding lytViewAllBottomBinding = this.bottomViewAllBinding;
        if (lytViewAllBottomBinding != null) {
            return lytViewAllBottomBinding.viewAllBottomIcon;
        }
        return null;
    }

    public androidx.databinding.Gyx10a getBottomViewAllStub() {
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding;
        if (smartGroupGrid4xnRvBinding != null) {
            return smartGroupGrid4xnRvBinding.accViewAllBottomContainer;
        }
        return null;
    }

    public TextView getBottomViewAllText() {
        LytViewAllBottomBinding lytViewAllBottomBinding = this.bottomViewAllBinding;
        if (lytViewAllBottomBinding != null) {
            return lytViewAllBottomBinding.viewAllBottomText;
        }
        return null;
    }

    public ImageView getCTAImageView() {
        return this.smartGroupGrid4xnRvBinding.viewTabImage;
    }

    public Guideline getGlTop() {
        return this.smartGroupGrid4xnRvBinding.glTop;
    }

    public int getGridLayout() {
        return R.layout.lyt_4xn_grid;
    }

    public final androidx.databinding.Gyx10a getGridStub() {
        return this.accExpandGroup;
    }

    public LytInputCtaBinding getInputCTABinding() {
        return this.inputCtaBinding;
    }

    public androidx.databinding.Gyx10a getInputCta() {
        return null;
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "";
    }

    public AppCompatImageView getRecentImage() {
        return this.smartGroupGrid4xnRvBinding.rightIcon;
    }

    public View getUiView() {
        return null;
    }

    public int getViewTabFallbackColor() {
        return R.color.blue;
    }

    public void handleHeaderContainerAndInputCTA(net.one97.storefront.modal.sfcommon.View view) {
        if (getRecentImage() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getRecentImage().getLayoutParams();
        boolean z10 = layoutParams.width > 0 && layoutParams.height > 0;
        Properties properties = view.getProperties();
        if (properties != null) {
            if (properties.getInputProperties() != null && properties.getInputProperties().size() > 0 && getInputCTABinding() != null) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                View root = getInputCTABinding().getRoot();
                SFPalette.BG bg2 = SFPalette.BG.VIEW_TAB_BG_COLOR;
                int i10 = R.color.transparent_bg;
                widgetUtil.updateContainerBackground(root, SFPaletteUtility.createSfBgColor(bg2, i10, properties.getInputPropertyBorderColor(), getmCustomAction()), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_TAB_BORDER_COLOR, i10, properties.getInputBGColor(), getmCustomAction()), (Integer) 1);
                getInputCTABinding().setView(view);
                getInputCTABinding().setHandler(this);
                getInputCTABinding().executePendingBindings();
                getInputCTABinding().getRoot().setVisibility(0);
                updateMarginForInputCta();
            } else if (getInputCTABinding() != null) {
                getInputCTABinding().getRoot().setVisibility(8);
            }
        } else if (getInputCTABinding() != null) {
            getInputCTABinding().getRoot().setVisibility(8);
        }
        if (!z10) {
            layoutParams.height = 0;
            layoutParams.width = 0;
            getRecentImage().setLayoutParams(layoutParams);
        }
        this.binding.executePendingBindings();
        if (view.getExternalState() == net.one97.storefront.modal.sfcommon.View.ExternalProcessingState.NONE) {
            stopShimmer(view);
        }
        setTitleViewImportantForAccessibility(view.getProperties());
        setGAData(view.getGaData());
    }

    public void handleInputPropertyClick(net.one97.storefront.modal.sfcommon.View view) {
        LytInputCtaBinding lytInputCtaBinding;
        disableButtonForSomeTime();
        if (view.getProperties() != null) {
            String inputPropertyUrl = view.getProperties().getInputPropertyUrl();
            if (TextUtils.isEmpty(inputPropertyUrl) || (lytInputCtaBinding = this.inputCtaBinding) == null) {
                return;
            }
            String string = lytInputCtaBinding.txvCta.getText().toString();
            Item itemConstructItem = constructItem(inputPropertyUrl);
            itemConstructItem.setParentType(view.getTitle());
            itemConstructItem.setType(view.getType());
            itemConstructItem.setmId(view.getId() + string);
            itemConstructItem.setmName("input_box");
            itemConstructItem.setTag(String.valueOf(view.getId()));
            itemConstructItem.setAddedtoGA(Boolean.TRUE);
            itemConstructItem.setMore(true);
            itemConstructItem.setStorefrontUiType(view.getStorefrontUiType());
            Item expIds = SFUtils.INSTANCE.setExpIds(itemConstructItem, view);
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink((Activity) getContext(), expIds);
            fireRecentTabGa(expIds, view.getTitle(), "input_box", view);
        }
    }

    public void handleTitleClick(net.one97.storefront.modal.sfcommon.View view) {
        if (view.getProperties() != null) {
            Properties properties = view.getProperties();
            String titleUrl = !TextUtils.isEmpty(properties.getTitleUrl()) ? properties.getTitleUrl() : "";
            if (TextUtils.isEmpty(titleUrl)) {
                return;
            }
            Item itemConstructItem = constructItem(titleUrl);
            itemConstructItem.setParentType(view.getTitle());
            itemConstructItem.setType(view.getType());
            itemConstructItem.setmId(view.getId() + properties.getTabName());
            itemConstructItem.setmName("widget_header");
            itemConstructItem.setTag(String.valueOf(view.getId()));
            itemConstructItem.setStorefrontUiType(view.getStorefrontUiType());
            itemConstructItem.setAddedtoGA(Boolean.TRUE);
            itemConstructItem.setMore(true);
            Item expIds = SFUtils.INSTANCE.setExpIds(itemConstructItem, view);
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), this.customAction), expIds);
            fireRecentTabGa(expIds, view.getTitle(), properties.getTabName(), view);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void initiateChildPreInflation(String str) {
        try {
            if (this.accExpandGroup.dUI84() instanceof Lyt4xnGridBinding) {
                prepareChildPool(((Lyt4xnGridBinding) this.accExpandGroup.dUI84()).accGridRv, str, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.VvllXs
                    @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
                    public final SFBaseViewHolder getItemVH(int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
                        return this.eszJ2B0a.lambda$initiateChildPreInflation$6(i10, vI3TfJlk);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public boolean isScrollTickerFooterConfig(net.one97.storefront.modal.sfcommon.View view) {
        return hasScrollTickerFooterSubView(view);
    }

    public boolean isUpiSuggestionConfig(net.one97.storefront.modal.sfcommon.View view) {
        return isUpiSuggestionExternalConfig(view);
    }

    public void makeChangesForHomeRevampV3(Guideline guideline, Guideline guideline2, int i10, TextView textView, ConstraintLayout constraintLayout) {
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        guideline.setGuidelineBegin(homeRevampV3.getSPACE_TITLE_TOP());
        guideline2.setGuidelineEnd(p497q7.LNd998w.osx7Pl0E(16));
        homeRevampV3.setTitleStyle(textView, getmCustomAction());
        RecyclerView recyclerView = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), 0, this.smartGroupGrid4xnRvBinding.accFooterViewChipRV.getPaddingRight(), 0);
        ((ViewGroup.MarginLayoutParams) this.smartGroupGrid4xnRvBinding.accFooterViewChipRV.getLayoutParams()).topMargin = (int) this.context.getResources().getDimension(R.dimen.dimen_16dp);
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        int i10 = AnonymousClass4.$SwitchMap$androidx$lifecycle$Lifecycle$Event[mY3jR.ordinal()];
        if (i10 == 1) {
            LytInputCtaBinding lytInputCtaBinding = this.inputCtaBinding;
            if (lytInputCtaBinding != null) {
                lytInputCtaBinding.txvCta.resume();
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            rkdvoZ.getLifecycle().zDWsfFRp(this);
        } else {
            LytInputCtaBinding lytInputCtaBinding2 = this.inputCtaBinding;
            if (lytInputCtaBinding2 != null) {
                lytInputCtaBinding2.txvCta.pause();
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder sFBaseViewHolder, net.one97.storefront.modal.sfcommon.View view) {
        super.onViewAttachedToWindow(sFBaseViewHolder, view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder sFBaseViewHolder, net.one97.storefront.modal.sfcommon.View view) {
        ComposeView composeView;
        ComposeView composeView2;
        super.onViewDetachedFromWindow(sFBaseViewHolder, view);
        unregisterFluxManager();
        if (this.smartGroupGrid4xnRvBinding != null && (composeView2 = this.footerComposeView) != null) {
            composeView2.disposeComposition();
        }
        if (this.smartGroupGrid4xnRvBinding == null || (composeView = this.footer2ComposeView) == null) {
            return;
        }
        composeView.disposeComposition();
    }

    public void postEvent(com.paytm.eventflux.sdk.HicDZW hicDZW, SFEventModel sFEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, hicDZW, sFEventModel);
        unRegisterPublisher();
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String str) {
        LogUtils.d(this.TAG_4XN, "refreshReminder " + this.chipAdapter + " chipAdapter.getItems() " + this.chipAdapter.getItems() + " chipAdapter.getView() " + this.chipAdapter.getView());
        ChipViewAdapter chipViewAdapter = this.chipAdapter;
        if (chipViewAdapter == null || chipViewAdapter.getItems().isEmpty() || this.chipAdapter.getView() == null) {
            LogUtils.d(this.TAG_4XN, "chipAdapter.getView() is null ");
            return;
        }
        ArrayList<Item> arrayList = new ArrayList<>();
        arrayList.addAll(this.chipAdapter.getItems());
        LogUtils.d(this.TAG_4XN, "refreshReminder org list " + arrayList.size());
        ArrayList<Item> filteredItemList = new RecoUtils().getFilteredItemList(arrayList);
        LogUtils.d(this.TAG_4XN, "refreshReminder filtered list " + filteredItemList.size());
        if (filteredItemList.isEmpty()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.view.viewholder.OSWQdga
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$refreshReminder$7();
                }
            });
        }
        ChipViewAdapter chipViewAdapter2 = this.chipAdapter;
        chipViewAdapter2.setItems(filteredItemList, chipViewAdapter2.getView());
    }

    public void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String str, Function1<? super Boolean, Unit> function1) {
        ChipViewAdapter chipViewAdapter = this.chipAdapter;
        if (chipViewAdapter == null || chipViewAdapter.getView() == null) {
            LogUtils.d(this.TAG_4XN, "chipAdapter.getView() is null ");
            return;
        }
        LogUtils.d(this.TAG_4XN, "removeReminder before remove size " + this.reminderItemList.size());
        Iterator<Item> it2 = this.reminderItemList.iterator();
        while (it2.hasNext()) {
            Item next = it2.next();
            LogUtils.d(this.TAG_4XN, "removeReminder uniqueId " + str + " title " + this.chipAdapter.getView().getTitle() + " item.getUniqueId() " + next.getUniqueId());
            if (Objects.equals(next.getUniqueId(), str)) {
                it2.remove();
            }
        }
        LogUtils.d(this.TAG_4XN, "removeReminder after remove size " + this.reminderItemList.size());
        ChipViewAdapter chipViewAdapter2 = this.chipAdapter;
        chipViewAdapter2.setItems(this.reminderItemList, chipViewAdapter2.getView());
    }

    public void setAdapter4XN(int i10, RecyclerView recyclerView, int i11) {
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.LAYOUT_SMART_CARD_4XN) != i11) {
            GridI4xnDecoration gridI4xnDecorationGridItemDecoration = HomeRevampV3.gridItemDecoration(this.context);
            recyclerView.addItemDecoration(gridI4xnDecorationGridItemDecoration);
            gridI4xnDecorationGridItemDecoration.setSpanCount(i10);
        }
        SmartGroupGridAdapter smartGroupGridAdapter = new SmartGroupGridAdapter(new ArrayList(), null, this.listener, this.customAction, i11);
        this.adapter = smartGroupGridAdapter;
        smartGroupGridAdapter.setHasStableIds(true);
        recyclerView.setAdapter(this.adapter);
        setLayoutManager(recyclerView, i10);
        recyclerView.setItemAnimator(null);
    }

    public void setAdapterData(List<Item> list, net.one97.storefront.modal.sfcommon.View view) {
        if (getGlTop() != null) {
            if (StringUtils.isEmpty(view.getTitle()) && StringUtils.isEmpty(view.getSubtitle())) {
                getGlTop().setGuidelineBegin(0);
            } else if ("v2".equals(getStorefrontUIType())) {
                getGlTop().setGuidelineBegin((int) WidgetUtil.INSTANCE.getWTopBottomPaddingV2());
            } else if (HomeRevampV3.isSmartCard4xnV1New(getStorefrontUIType(), getmCustomAction()) && ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equalsIgnoreCase(view.getType())) {
                getGlTop().setGuidelineBegin(0);
            } else {
                getGlTop().setGuidelineBegin(HomeRevampV3.INSTANCE.getSPACE_TITLE_TOP());
            }
        }
        SmartGroupGridAdapter smartGroupGridAdapter = this.adapter;
        if (smartGroupGridAdapter != null) {
            smartGroupGridAdapter.setItems(list, view);
        }
    }

    public void setGridBinding(int i10, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i11) {
        RecyclerView recyclerView = ((Lyt4xnGridBinding) vI3TfJlk).accGridRv;
        setAdapter4XN(i10, recyclerView, i11);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        int iTITLE_GRID_SPACING = homeRevampV3.TITLE_GRID_SPACING();
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN) == i11) {
            iTITLE_GRID_SPACING = homeRevampV3.getSPACE_GRID_TITLE_TOP_INPUT_4XN();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) recyclerView.getLayoutParams();
        marginLayoutParams.leftMargin = homeRevampV3.getGRID_CONTENT_H_MARGIN();
        marginLayoutParams.rightMargin = homeRevampV3.getGRID_CONTENT_H_MARGIN();
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.topMargin = iTITLE_GRID_SPACING;
    }

    public void setTitleViewImportantForAccessibility(Properties properties) {
        if (getUiView() != null) {
            if (properties == null || TextUtils.isEmpty(properties.getTitleUrl())) {
                getUiView().setImportantForAccessibility(2);
            } else {
                getUiView().setImportantForAccessibility(1);
            }
        }
    }

    public void setWidgetContainerMargin(RecyclerView recyclerView, float f10, float f11, float f12, float f13) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) recyclerView.getLayoutParams();
        layoutParams.setMargins((int) f10, (int) f11, (int) f12, (int) f13);
        recyclerView.setLayoutParams(layoutParams);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding;
        ShimmerFrameLayout shimmerFrameLayout;
        boolean z10 = view.getStateMap().containsKey(SFConstants.SHOW_SHIMMER) && Boolean.TRUE.equals(view.getStateMap().get(SFConstants.SHOW_SHIMMER));
        isUpiSuggestionConfig(view);
        isScrollTickerFooterConfig(view);
        isConfigShimmerActive(view);
        isUpiSuggestionConfig(view);
        isConfigShimmerActive(view);
        if (!z10) {
            clearConfigShimmerFlags(view);
            hideConfigShimmerNow();
            return;
        }
        if (isUpiSuggestionConfig(view)) {
            stopFooterShimmer();
            showConfigShimmer(view);
        } else if (!isScrollTickerFooterConfig(view) || (smartGroupGrid4xnRvBinding = this.smartGroupGrid4xnRvBinding) == null || (shimmerFrameLayout = smartGroupGrid4xnRvBinding.accFooterShimmer) == null) {
            stopFooterShimmer();
        } else {
            shimmerFrameLayout.setVisibility(0);
            this.smartGroupGrid4xnRvBinding.accFooterShimmer.yxejkub();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        stopFooterShimmer();
        Objects.toString(view != null ? view.getStateMap().get(SFConstants.SHOW_SHIMMER) : null);
        isConfigShimmerActive(view);
        isConfigShimmerActive(view);
        if (view != null) {
            view.getStateMap().put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
        }
        if (!isConfigShimmerActive(view)) {
            hideConfigShimmerNow();
            return;
        }
        if (view != null) {
            view.getStateMap().put(CONFIG_SHIMMER_PENDING_HIDE, Boolean.TRUE);
        }
        deferConfigShimmerHide();
    }

    public void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    public void updateBottomViewAll(net.one97.storefront.modal.sfcommon.View view) {
        ViewTab viewTab = view.getViewTab();
        if (!BottomViewAllCtaHelper.shouldShow(viewTab)) {
            BottomViewAllCtaHelper.hide(getBottomViewAllContainer());
        } else {
            if (!ensureBottomViewAllInflated(view) || getBottomViewAllContainer() == null) {
                return;
            }
            BottomViewAllCtaHelper.bind(this.bottomViewAllBinding, viewTab, this.context, this.customAction);
        }
    }

    public void updateContainerAsPill(boolean z10) {
        ViewGroup.LayoutParams layoutParams = getAccTextRightContainer().getLayoutParams();
        if (z10) {
            layoutParams.height = ViewUtils.convertDpToPixel(24.0f, getContext());
        } else {
            layoutParams.height = -2;
            getAccTextRightContainer().setPadding(0, 0, 0, 0);
        }
    }

    public void updateFooterView(net.one97.storefront.modal.sfcommon.View view) {
        view.isCacheResponse();
        net.one97.storefront.modal.sfcommon.View viewFindSubViewByType = Footer2Helper.INSTANCE.findSubViewByType(view, "smart-icon-scroll-ticker");
        boolean z10 = (viewFindSubViewByType == null || viewFindSubViewByType.getItems() == null || viewFindSubViewByType.getItems().isEmpty()) ? false : true;
        boolean z11 = view.getStateMap().containsKey(SFConstants.SHOW_SHIMMER) && ((Boolean) view.getStateMap().get(SFConstants.SHOW_SHIMMER)).booleanValue();
        if (!z10) {
            RecyclerView recyclerView = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            ComposeView composeView = this.footerComposeView;
            if (composeView != null) {
                composeView.setVisibility(8);
                return;
            }
            return;
        }
        Item item = null;
        if (z11) {
            RecyclerView recyclerView2 = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(4);
            }
            ComposeView composeView2 = this.footerComposeView;
            if (composeView2 != null) {
                composeView2.setVisibility(4);
            }
            this.chipAdapter.setItems(null, viewFindSubViewByType);
            this.reminderItemList.addAll(viewFindSubViewByType.mItems);
            return;
        }
        viewFindSubViewByType.isCacheResponse();
        viewFindSubViewByType.setParentPos(String.valueOf(getAdapterPosition() + 1));
        if (viewFindSubViewByType.mItems != null && view.getViewTab() != null && view.getViewTab().getType() != null && "metadata".equals(view.getViewTab().getType().toLowerCase(Locale.ROOT))) {
            List<Item> list = viewFindSubViewByType.mItems;
            for (int size = list.size() - 1; size >= 0; size--) {
                Item item2 = list.get(size);
                Objects.toString(item2.getCta());
                if (SFConstants.UPI_LITE_PRIMARY_VPA.equals(item2.getTag())) {
                    list.remove(size);
                    item = item2;
                    break;
                }
            }
            if (item != null) {
                setVPAOnRightContainer(item, view);
            }
        }
        this.reminderItemList.addAll(viewFindSubViewByType.mItems);
        if (SFUtils.isReminderAnimationAllowed(viewFindSubViewByType)) {
            RecyclerView recyclerView3 = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            ComposeView composeView3 = this.footerComposeView;
            if (composeView3 != null) {
                composeView3.setVisibility(0);
            }
            createFooterComposeView(viewFindSubViewByType, view.isCacheResponse(), this.smartRemainderListener);
            return;
        }
        RecyclerView recyclerView4 = this.smartGroupGrid4xnRvBinding.accFooterViewChipRV;
        if (recyclerView4 != null) {
            recyclerView4.setVisibility(0);
        }
        ComposeView composeView4 = this.footerComposeView;
        if (composeView4 != null) {
            composeView4.setVisibility(8);
        }
        this.chipAdapter.setItems(viewFindSubViewByType.mItems, viewFindSubViewByType);
    }

    public void updateHeader4xn(net.one97.storefront.modal.sfcommon.View view) {
        if (view.getViewTab() != null && "bottom".equalsIgnoreCase(view.getViewTab().getPosition())) {
            getAccTextRightContainer().setVisibility(8);
            updateBottomViewAll(view);
        }
        if (getBottomViewAllContainer() != null) {
            getBottomViewAllContainer().setVisibility(8);
        }
        if (view.getViewTab() == null || view.getViewTab().getType() == null || TextUtils.isEmpty(view.getTitle())) {
            getAccTextRightContainer().setVisibility(8);
            return;
        }
        view.getViewTab().getType();
        getAccTextRightContainer().setVisibility(0);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.resetViewTabCtaImageLayout(getCTAImageView(), 24);
        if (ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equalsIgnoreCase(view.getType())) {
            getCTAImageView().setVisibility(8);
            this.smartGroupGrid4xnRvBinding.rightTextView.setVisibility(8);
            getRecentImage().setVisibility(8);
        }
        String lowerCase = view.getViewTab().getType().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "metadata":
                String vpaFromMeta = SFUtils.getVpaFromMeta(view.getPageMeta());
                Item item = new Item();
                item.setmName(view.getViewTab().getLabel());
                Item.LayoutData layoutData = new Item.LayoutData();
                layoutData.setmLabel(vpaFromMeta);
                layoutData.setTextColor(view.getViewTab().getTextColour());
                item.setLayout(layoutData);
                item.setUrl(view.getViewTab().getUrl());
                item.setmImageUrl(view.getViewTab().getImageUrl());
                setVPAOnRightContainer(item, view);
                break;
            case "text":
                if (TextUtils.isEmpty(view.getViewTab().getLabel())) {
                    getAccTextRightContainer().setVisibility(8);
                    break;
                } else {
                    ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
                    TextView textView = this.smartGroupGrid4xnRvBinding.rightTextView;
                    companion.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
                    this.smartGroupGrid4xnRvBinding.rightTextView.setVisibility(0);
                    this.smartGroupGrid4xnRvBinding.rightTextView.setText(view.getViewTab().getLabel());
                    if (TextUtils.isEmpty(view.getViewTab().getTextColour())) {
                        setTextColor(this.smartGroupGrid4xnRvBinding.rightTextView, SFPalette.TEXT.VIEW_TAB_COLOR, view.getViewTab().getTextColour(), getViewTabFallbackColor());
                    } else {
                        setTextColor(this.smartGroupGrid4xnRvBinding.rightTextView, SFPalette.TEXT.VIEW_TAB_COLOR, view.getViewTab().getTextColour(), getViewTabFallbackColor());
                    }
                    if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                        getRecentImage().setVisibility(8);
                    } else {
                        getRecentImage().setVisibility(0);
                        ImageUtility.getInstance().loadImageWithPlaceHolder(getRecentImage(), view.getViewTab().getImageUrl(), 0, false, this.context, view.getVerticalName(), WidgetUtil.getFallbackDrawable(this.context, this.customAction), null, null);
                        getRecentImage().setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(this.context, R.string.sf_more_options_accsblty));
                    }
                    if (getAccTextRightContainer().getBackground() == null) {
                        getAccTextRightContainer().setBackground(this.widgetBg);
                    }
                    widgetUtil.updateContainerBackground((View) getAccTextRightContainer(), SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_TAB_BG_COLOR, defaultPillBgColor(), view.getViewTab().getBgColor(), this.customAction), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_TAB_BORDER_COLOR, R.color.transparent_bg, view.getViewTab().getBorderColor(), this.customAction), (Integer) 1);
                    getAccTextRightContainer().setForeground(widgetUtil.setCustomForeground(this.context, null, this.customAction));
                    getAccTextRightContainer().setClickable(!TextUtils.isEmpty(view.getViewTab().getUrl()));
                    if (TextUtils.isEmpty(view.getViewTab().getBgColor()) && TextUtils.isEmpty(view.getViewTab().getBorderColor())) {
                        updateContainerAsPill(false);
                    } else {
                        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
                        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(8);
                        if (!TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                            iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(4);
                        }
                        getAccTextRightContainer().setPadding(iOsx7Pl0E, getAccTextRightContainer().getPaddingTop(), iOsx7Pl0E2, getAccTextRightContainer().getPaddingBottom());
                        updateContainerAsPill(true);
                    }
                    break;
                }
                break;
            case "image":
                if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                    getAccTextRightContainer().setVisibility(8);
                } else {
                    getCTAImageView().setVisibility(0);
                    ClickableRVChildViewHolder.setImageUrl(getCTAImageView(), view.getViewTab().getImageUrl(), 0, false, true, CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction) ? R.drawable.sf_rounded_oval_shape_dark : R.drawable.picasso_default_placeholder, this.context, false, this.customAction, true);
                    getCTAImageView().setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(this.context, R.string.sf_more_options_accsblty));
                    getAccTextRightContainer().setClickable(true ^ TextUtils.isEmpty(view.getViewTab().getUrl()));
                }
                getRecentImage().setVisibility(8);
                break;
            case "big_image":
                if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                    getAccTextRightContainer().setVisibility(8);
                } else {
                    getCTAImageView().setVisibility(0);
                    widgetUtil.applyViewTabBigImageDimensions(getCTAImageView());
                    ClickableRVChildViewHolder.setImageUrl(getCTAImageView(), view.getViewTab().getImageUrl(), 0, false, true, CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction) ? R.drawable.sf_rounded_oval_shape_dark : R.drawable.picasso_default_placeholder, this.context, false, this.customAction, true);
                    getCTAImageView().setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(this.context, R.string.sf_more_options_accsblty));
                    getAccTextRightContainer().setClickable(true ^ TextUtils.isEmpty(view.getViewTab().getUrl()));
                }
                getRecentImage().setVisibility(8);
                break;
            default:
                getAccTextRightContainer().setVisibility(8);
                break;
        }
    }

    public void widgetInitialization(IGAHandlerListener iGAHandlerListener, final CustomAction customAction, final int i10, boolean z10, boolean z11, final int i11, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, ConstraintLayout constraintLayout) {
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        this.listener = iGAHandlerListener;
        this.customAction = customAction;
        this.widgetType = i11;
        this.context = this.binding.getRoot().getContext();
        enableItemClick();
        WidgetUtil.INSTANCE.setBorderColor(null, this.context, constraintLayout, R.color.sf_white, customAction);
        this.widgetBg = fc6oya3h.RFQ3AA8.osx7Pl0E(this.context, R.drawable.widget_border);
        if (getGridStub() != null) {
            getGridStub().rjljd6i().setLayoutResource(getGridLayout());
            getGridStub().q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.QtOdFx9
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view) {
                    this.eszJ2B0a.lambda$widgetInitialization$0(i10, customAction, i11, viewStub, view);
                }
            });
            getGridStub().rjljd6i().setVisibility(0);
        }
        if (!z11 || getInputCta() == null) {
            return;
        }
        getInputCta().q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.H6jfjr
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                this.eszJ2B0a.lambda$widgetInitialization$1(viewStub, view);
            }
        });
        getInputCta().rjljd6i().setVisibility(0);
        if (customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null) {
            return;
        }
        lifeCycleOwner.getLifecycle().eszJ2B0a(this);
    }

    public SmartGroupGrid4XNVH(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10) {
        this(viewGroup, vI3TfJlk, iGAHandlerListener, customAction, i10, z10, false, -1);
    }

    public SmartGroupGrid4XNVH(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10, boolean z11, int i11) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.reminderItemList = new ArrayList<>();
        this.accExpandGroup = null;
        this.smartGroupGrid4xnRvBinding = null;
        this.sfFluxManager = new SFFluxManager(this);
        this.footerViewStub = null;
        this.footerComposeView = null;
        this.currentFooterType = SFConstants.FooterType.NONE;
        this.footer2ViewStub = null;
        this.footer2ComposeView = null;
        this.bottomViewAllBinding = null;
        this.TAG_4XN = SmartGroupGrid4XNVH.class.getSimpleName();
        this.smartRemainderListener = new SmartRemainderListener() { // from class: net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH.3
            @Override // net.one97.storefront.view.actions.SmartRemainderListener
            public void updateAdapter(int i12) {
                ArrayList<Item> arrayList = SmartGroupGrid4XNVH.this.reminderItemList;
                if (arrayList == null || arrayList.size() <= i12) {
                    return;
                }
                Item item = arrayList.get(i12);
                Iterator<Item> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (Objects.equals(it2.next().getUniqueId(), item.getUniqueId())) {
                        it2.remove();
                        break;
                    }
                }
                SmartGroupGrid4XNVH.this.postRefreshReminderEventflux(item);
            }
        };
        this.pubEventTypes = Arrays.asList(EventType.STOREFRONT_EVENT);
        this.binding = vI3TfJlk;
        registerFluxManager();
        if (vI3TfJlk instanceof SmartGroupGrid4xnRvBinding) {
            SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding = (SmartGroupGrid4xnRvBinding) vI3TfJlk;
            this.smartGroupGrid4xnRvBinding = smartGroupGrid4xnRvBinding;
            this.accExpandGroup = smartGroupGrid4xnRvBinding.accExpandGroup;
            this.footerViewStub = smartGroupGrid4xnRvBinding.footerViewStub.rjljd6i();
            this.footer2ViewStub = this.smartGroupGrid4xnRvBinding.footer2ViewStub.rjljd6i();
            androidx.databinding.Gyx10a gyx10a = this.smartGroupGrid4xnRvBinding.configShimmerStub;
            if (gyx10a != null) {
                this.configShimmerStub = gyx10a.rjljd6i();
            }
            SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding2 = this.smartGroupGrid4xnRvBinding;
            widgetInitialization(iGAHandlerListener, customAction, i10, z10, z11, i11, smartGroupGrid4xnRvBinding2.glTop, smartGroupGrid4xnRvBinding2.glBottom, smartGroupGrid4xnRvBinding2.glStart, smartGroupGrid4xnRvBinding2.glEnd, smartGroupGrid4xnRvBinding2.accLlParent);
            createFooterView();
            SmartGroupGrid4xnRvBinding smartGroupGrid4xnRvBinding3 = this.smartGroupGrid4xnRvBinding;
            makeChangesForHomeRevampV3(smartGroupGrid4xnRvBinding3.glTop, smartGroupGrid4xnRvBinding3.glBottom, this.widgetType, smartGroupGrid4xnRvBinding3.quickMoney, smartGroupGrid4xnRvBinding3.accLlParent);
        }
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.LAYOUT_SMART_CARD_4XN) == i11 && (this.binding instanceof SmartGroupGrid4xnRvBinding)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.accExpandGroup.dUI84().getRoot().getLayoutParams();
            marginLayoutParams.leftMargin = p497q7.LNd998w.osx7Pl0E(3);
            marginLayoutParams.rightMargin = p497q7.LNd998w.osx7Pl0E(3);
            marginLayoutParams.bottomMargin = p497q7.LNd998w.osx7Pl0E(0);
            this.accExpandGroup.dUI84().getRoot().setLayoutParams(marginLayoutParams);
        }
    }

    public void updateMarginForInputCta() {
    }
}
