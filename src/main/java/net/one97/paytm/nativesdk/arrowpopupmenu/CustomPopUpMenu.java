package net.one97.paytm.nativesdk.arrowpopupmenu;

import Kc.AAnYcst;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.arrowpopupmenu.CustomPopUpMenu;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0016\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0003FGHB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010$\u001a\u00020%2\b\b\u0001\u0010&\u001a\u00020\bH\u0002J\u0010\u0010'\u001a\u00020%2\b\b\u0001\u0010(\u001a\u00020\bJ\u0010\u0010)\u001a\u00020%2\b\b\u0001\u0010(\u001a\u00020\bJ\u0010\u0010*\u001a\u00020%2\b\b\u0001\u0010+\u001a\u00020\bJ\u0010\u0010,\u001a\u00020%2\b\b\u0001\u0010#\u001a\u00020\bJ\u000e\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000bJ\u0010\u0010/\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u00010\u001bJ\u001f\u00101\u001a\u00020%2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020 03\"\u00020 ¢\u0006\u0002\u00104J\u000e\u00101\u001a\u00020%2\u0006\u00105\u001a\u00020 J\u0018\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\u000fH\u0002J\u0010\u00109\u001a\u00020\u000f2\u0006\u00105\u001a\u00020 H\u0002J\u0016\u00101\u001a\u00020%2\u0006\u00107\u001a\u00020\b2\u0006\u00105\u001a\u00020 J\u000e\u0010:\u001a\u00020 2\u0006\u0010;\u001a\u00020\bJ\u000e\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020\bJ\u0010\u0010<\u001a\u00020 2\b\u00105\u001a\u0004\u0018\u00010 J\u0010\u0010>\u001a\u0004\u0018\u00010 2\u0006\u0010=\u001a\u00020\bJ\u000e\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020\u000fJ\u001a\u0010A\u001a\u00020%2\b\b\u0001\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\bH\u0002J\u0010\u0010D\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u00010\u001dJ\b\u0010E\u001a\u00020%H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lnet/one97/paytm/nativesdk/arrowpopupmenu/CustomPopUpMenu;", "Lnet/one97/paytm/nativesdk/arrowpopupmenu/PopupWindows;", "Landroid/widget/PopupWindow$OnDismissListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "shadowSize", "", "shadowColor", "enabledDivider", "", "windowManager", "Landroid/view/WindowManager;", "rootView", "Landroid/view/View;", "arrowUp", "arrowDown", "inflater", "Landroid/view/LayoutInflater;", "resource", "Landroid/content/res/Resources;", "track", "Landroid/widget/LinearLayout;", "scroller", "Landroid/view/ViewGroup;", "mItemClickListener", "Lnet/one97/paytm/nativesdk/arrowpopupmenu/CustomPopUpMenu$OnActionItemClickListener;", "dismissListener", "Lnet/one97/paytm/nativesdk/arrowpopupmenu/CustomPopUpMenu$OnDismissListener;", "actionItems", "", "Lnet/one97/paytm/nativesdk/arrowpopupmenu/ActionItem;", "didAction", "rootWidth", "textColor", "setRootView", "", "id", "setColor", "popupColor", "setColorRes", "setTextColorRes", "textColorRes", "setTextColor", "setEnabledDivider", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setOnActionItemClickListener", "listener", "addActionItem", "actions", "", "([Lnet/one97/paytm/nativesdk/arrowpopupmenu/ActionItem;)V", "action", "addActionView", "position", "actionView", "createViewFrom", "getActionItem", "index", "remove", "actionId", "getActionItemById", "show", "anchor", "showArrow", "whichArrow", "requestedX", "setOnDismissListener", "onDismiss", "OnActionItemClickListener", "OnDismissListener", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomPopUpMenu extends PopupWindows implements PopupWindow.OnDismissListener {
    private static int defaultColor;
    private final List<ActionItem> actionItems;
    private View arrowDown;
    private View arrowUp;
    private boolean didAction;
    private OnDismissListener dismissListener;
    private boolean enabledDivider;
    private final LayoutInflater inflater;
    private OnActionItemClickListener mItemClickListener;
    private final Resources resource;
    private View rootView;
    private int rootWidth;
    private ViewGroup scroller;
    private final int shadowColor;
    private final int shadowSize;
    private int textColor;
    private LinearLayout track;
    private final WindowManager windowManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static int defaultTextColor = R.color.pg_text_neutral_strong;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/arrowpopupmenu/CustomPopUpMenu$Companion;", "", "<init>", "()V", "defaultColor", "", "defaultTextColor", "setDefaultTextColor", "", "setDefaultColor", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void setDefaultColor(int defaultColor) {
            CustomPopUpMenu.defaultColor = defaultColor;
        }

        public final void setDefaultTextColor(int defaultTextColor) {
            CustomPopUpMenu.defaultTextColor = defaultTextColor;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/arrowpopupmenu/CustomPopUpMenu$OnActionItemClickListener;", "", "onItemClick", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/paytm/nativesdk/arrowpopupmenu/ActionItem;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnActionItemClickListener {
        void onItemClick(ActionItem item);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/arrowpopupmenu/CustomPopUpMenu$OnDismissListener;", "", "onDismiss", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnDismissListener {
        void onDismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPopUpMenu(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.actionItems = new ArrayList();
        this.textColor = defaultTextColor;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.inflater = (LayoutInflater) systemService;
        Object systemService2 = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService2;
        Resources resources = context.getResources();
        this.resource = resources;
        this.shadowSize = resources.getDimensionPixelSize(R.dimen.dimen_1dp);
        this.shadowColor = SafeColors.color(context, AAnYcst.overlayWeak, R.color.pg_pop_up_shadow_color);
        setRootView(R.layout.pg_custom_pop_up_menu);
    }

    private final void addActionView(int position, View actionView) {
        if (this.enabledDivider && position != 0) {
            position *= 2;
            View view = new View(getContext());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, this.resource.getDimensionPixelOffset(R.dimen.dimen_1dp));
            LinearLayout linearLayout = this.track;
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.addView(view, position - 1, layoutParams);
        }
        LinearLayout linearLayout2 = this.track;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.addView(actionView, position);
    }

    private final View createViewFrom(final ActionItem action) {
        View viewInflate = this.inflater.inflate(R.layout.pg_pop_up_item, (ViewGroup) this.track, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setTextColor(this.textColor == defaultTextColor ? SafeColors.color(getContext(), AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong) : RFQ3AA8.eLbhX59K(getContext(), this.textColor));
        textView.setText(action.getTitle());
        textView.setId(action.getActionId());
        textView.setOnClickListener(new View.OnClickListener() { // from class: Wf.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPopUpMenu.createViewFrom$lambda$0(action, this, view);
            }
        });
        textView.setFocusable(true);
        textView.setClickable(true);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewFrom$lambda$0(ActionItem actionItem, CustomPopUpMenu customPopUpMenu, View view) {
        actionItem.setSelected(true);
        OnActionItemClickListener onActionItemClickListener = customPopUpMenu.mItemClickListener;
        if (onActionItemClickListener != null) {
            Intrinsics.checkNotNull(onActionItemClickListener);
            onActionItemClickListener.onItemClick(actionItem);
        }
        customPopUpMenu.didAction = true;
        customPopUpMenu.dismiss();
    }

    private final void setRootView(int id2) {
        View view = null;
        View viewInflate = this.inflater.inflate(id2, (ViewGroup) null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewFindViewById = view2.findViewById(R.id.tracks);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.track = linearLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setOrientation(1);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        this.arrowDown = view3.findViewById(R.id.arrow_down);
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.arrowUp = view4.findViewById(R.id.arrow_up);
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        View viewFindViewById2 = view5.findViewById(R.id.scroller);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
        this.scroller = (ViewGroup) viewFindViewById2;
        View view6 = this.rootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view6;
        }
        setContentView(view);
        int iColor = defaultColor;
        if (iColor == 0) {
            iColor = SafeColors.color(getContext(), AAnYcst.surface1, R.color.pg_surface_1);
        }
        setColor(iColor);
    }

    private final void showArrow(int whichArrow, int requestedX) {
        int i10 = R.id.arrow_up;
        View view = whichArrow == i10 ? this.arrowUp : this.arrowDown;
        View view2 = whichArrow == i10 ? this.arrowDown : this.arrowUp;
        View view3 = this.arrowUp;
        Intrinsics.checkNotNull(view3);
        int measuredWidth = view3.getMeasuredWidth();
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = requestedX - (measuredWidth / 2);
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(8);
    }

    public final void addActionItem(ActionItem... actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        for (ActionItem actionItem : actions) {
            addActionItem(actionItem);
        }
    }

    public final ActionItem getActionItem(int index) {
        return this.actionItems.get(index);
    }

    public final ActionItem getActionItemById(int actionId) {
        for (ActionItem actionItem : this.actionItems) {
            if (actionItem.getActionId() == actionId) {
                return actionItem;
            }
        }
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        OnDismissListener onDismissListener;
        if (this.didAction || (onDismissListener = this.dismissListener) == null) {
            return;
        }
        Intrinsics.checkNotNull(onDismissListener);
        onDismissListener.onDismiss();
    }

    public final ActionItem remove(int actionId) {
        return remove(getActionItemById(actionId));
    }

    public final void setColor(int popupColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(popupColor);
        gradientDrawable.setStroke(this.shadowSize, this.shadowColor);
        gradientDrawable.setCornerRadius(this.resource.getDimension(R.dimen.dimen_8dp));
        View view = this.arrowDown;
        Intrinsics.checkNotNull(view);
        view.setBackground(new ArrowDrawable(2, popupColor, this.shadowSize, this.shadowColor));
        View view2 = this.arrowUp;
        Intrinsics.checkNotNull(view2);
        view2.setBackground(new ArrowDrawable(1, popupColor, this.shadowSize, this.shadowColor));
        ViewGroup viewGroup = this.scroller;
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.setBackground(gradientDrawable);
    }

    public final void setColorRes(int popupColor) {
        setColor(RFQ3AA8.eLbhX59K(getContext(), popupColor));
    }

    public final void setEnabledDivider(boolean enabled) {
        this.enabledDivider = enabled;
    }

    public final void setOnActionItemClickListener(OnActionItemClickListener listener) {
        this.mItemClickListener = listener;
    }

    public final void setOnDismissListener(OnDismissListener listener) {
        setOnDismissListener(this);
        this.dismissListener = listener;
    }

    public final void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public final void setTextColorRes(int textColorRes) {
        setTextColor(RFQ3AA8.eLbhX59K(getContext(), textColorRes));
    }

    public final void show(View anchor) {
        int iCenterX;
        int iCenterX2;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (getContext() == null) {
            throw new IllegalStateException("Why context is null? It shouldn't be.");
        }
        preShow();
        this.didAction = false;
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], anchor.getWidth() + i10, iArr[1] + anchor.getHeight());
        View view = this.rootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.measure(-2, -2);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        int measuredHeight = view3.getMeasuredHeight();
        if (this.rootWidth == 0) {
            View view4 = this.rootView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view2 = view4;
            }
            this.rootWidth = view2.getMeasuredWidth();
        }
        Object systemService = getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        int i13 = rect.left;
        int i14 = this.rootWidth;
        if (i13 + i14 > i11) {
            iCenterX = i13 - (i14 - anchor.getWidth());
            if (iCenterX < 0) {
                iCenterX = 0;
            }
            iCenterX2 = rect.centerX();
        } else {
            iCenterX = anchor.getWidth() > this.rootWidth ? rect.centerX() - (this.rootWidth / 2) : rect.left;
            iCenterX2 = rect.centerX();
        }
        int i15 = iCenterX2 - iCenterX;
        int i16 = rect.top;
        int i17 = rect.bottom;
        int i18 = i12 - (i17 - 800);
        boolean z10 = i16 > i18;
        if (z10) {
            if (measuredHeight > i16) {
                ViewGroup viewGroup = this.scroller;
                Intrinsics.checkNotNull(viewGroup);
                viewGroup.getLayoutParams().height = i16 - anchor.getHeight();
                i17 = 15;
            } else {
                i17 = i16 - measuredHeight;
            }
        } else if (measuredHeight > i18) {
            ViewGroup viewGroup2 = this.scroller;
            Intrinsics.checkNotNull(viewGroup2);
            viewGroup2.getLayoutParams().height = i18;
        }
        showArrow(z10 ? R.id.arrow_down : R.id.arrow_up, i15);
        getMWindow().showAtLocation(anchor, 0, iCenterX, i17);
    }

    public final ActionItem remove(ActionItem action) {
        int iIndexOf = CollectionsKt.indexOf((List<? extends ActionItem>) this.actionItems, action);
        if (iIndexOf == -1) {
            throw new RuntimeException("Not found action");
        }
        if (this.enabledDivider) {
            int i10 = iIndexOf * 2;
            LinearLayout linearLayout = this.track;
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.removeViewAt(i10);
            LinearLayout linearLayout2 = this.track;
            Intrinsics.checkNotNull(linearLayout2);
            linearLayout2.removeViewAt(iIndexOf == 0 ? 0 : i10 - 1);
        } else {
            LinearLayout linearLayout3 = this.track;
            Intrinsics.checkNotNull(linearLayout3);
            linearLayout3.removeViewAt(iIndexOf);
        }
        return this.actionItems.remove(iIndexOf);
    }

    public final void addActionItem(ActionItem action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int size = this.actionItems.size();
        this.actionItems.add(action);
        addActionView(size, createViewFrom(action));
    }

    public final void addActionItem(int position, ActionItem action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionItems.add(position, action);
        addActionView(position, createViewFrom(action));
    }
}
