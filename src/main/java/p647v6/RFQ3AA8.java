package p647v6;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity;
import com.paytm.utility.RoboTextView;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;
import p526r6.LNd998w;
import p526r6.N1vNRFSd;
import p526r6.XbU7b;
import p562sd.W7Cnq5;
import p617u6.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lv6/RFQ3AA8;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "v", "onClick", "(Landroid/view/View;)V", "Lu6/MY3jR;", "njNibPNp", "Lu6/MY3jR;", "mMerchant", "Lcom/paytm/utility/RoboTextView;", "vo5p9AUA", "Lcom/paytm/utility/RoboTextView;", "mInformationContent", "gmzPK", "mCancelSubscriptionTitle", "", "zYD7SXW6", "Ljava/lang/String;", "mTag", "fdmP9GD", "MY3jR", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class RFQ3AA8 extends W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RoboTextView mCancelSubscriptionTitle;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR mMerchant;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RoboTextView mInformationContent;
    public HashMap xINpNt2d;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mTag;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Runnable {
        public final /* synthetic */ View gmzPK;
        public final /* synthetic */ RoboTextView vo5p9AUA;

        public AAnYcst(RoboTextView roboTextView, View view) {
            this.vo5p9AUA = roboTextView;
            this.gmzPK = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect = new Rect();
            this.vo5p9AUA.getHitRect(rect);
            Resources resources = RFQ3AA8.this.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
            int iApplyDimension = (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics());
            rect.top -= iApplyDimension;
            rect.left -= iApplyDimension;
            rect.bottom += iApplyDimension;
            rect.right += iApplyDimension;
            this.gmzPK.setTouchDelegate(new TouchDelegate(rect, this.vo5p9AUA));
        }
    }

    /* JADX INFO: renamed from: v6.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final RFQ3AA8 eszJ2B0a(MY3jR item, String str) {
            Intrinsics.checkParameterIsNotNull(item, "item");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Bundle bundle = new Bundle();
            bundle.putSerializable(TooltipItemAddressModel.TYPE_ITEM, item);
            bundle.putString(Item.KEY_TAG, str);
            rfq3aa8.setArguments(bundle);
            return rfq3aa8;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void lF33E() {
        HashMap map = this.xINpNt2d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Resources resources;
        String string;
        Resources resources2;
        super.onActivityCreated(savedInstanceState);
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            RoboTextView roboTextView = this.mInformationContent;
            String string2 = null;
            if (roboTextView != null) {
                if (activity == null || (resources2 = activity.getResources()) == null) {
                    string = null;
                } else {
                    int i10 = N1vNRFSd.active_subscription_information_content;
                    MY3jR mY3jR = this.mMerchant;
                    String merchantName = mY3jR != null ? mY3jR.getMerchantName() : null;
                    MY3jR mY3jR2 = this.mMerchant;
                    string = resources2.getString(i10, merchantName, mY3jR2 != null ? mY3jR2.getMerchantName() : null);
                }
                roboTextView.setText(string);
            }
            RoboTextView roboTextView2 = this.mCancelSubscriptionTitle;
            if (roboTextView2 != null) {
                if (activity != null && (resources = activity.getResources()) != null) {
                    int i11 = N1vNRFSd.subscription_cancel_title;
                    MY3jR mY3jR3 = this.mMerchant;
                    string2 = resources.getString(i11, mY3jR3 != null ? mY3jR3.getMerchantName() : null);
                }
                roboTextView2.setText(string2);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkParameterIsNotNull(v10, "v");
        int id2 = v10.getId();
        if (id2 != p526r6.RFQ3AA8.btn_cancel_subscription_confirmation) {
            if (id2 == p526r6.RFQ3AA8.tv_cancel_subscription_denial || id2 == p526r6.RFQ3AA8.iv_dismiss_active_subscription_bottom_sheet) {
                dismiss();
                return;
            }
            return;
        }
        Fragment parentFragment = getParentFragment();
        FragmentActivity activity = parentFragment != null ? parentFragment.getActivity() : null;
        if (activity == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity");
        }
        ((ActiveSubscriptionActivity) activity).callEditSubscriptionAPI(SFMiYa.CANCEL_BUTTON_ORDER_SUMMARY);
        dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, XbU7b.CustomActiveSubscriptionsBottomSheetTheme);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable(TooltipItemAddressModel.TYPE_ITEM) : null;
            if (serializable == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.model.ActiveSubscriptionDetailsItem");
            }
            this.mMerchant = (MY3jR) serializable;
            Bundle arguments2 = getArguments();
            this.mTag = arguments2 != null ? arguments2.getString(Item.KEY_TAG) : null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        View viewInflate = inflater.inflate(LNd998w.layout_cancel_active_subscription, container, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(R.layou…iption, container, false)");
        Button button = (Button) viewInflate.findViewById(p526r6.RFQ3AA8.btn_cancel_subscription_confirmation);
        View viewFindViewById = viewInflate.findViewById(p526r6.RFQ3AA8.tv_cancel_subscription_denial);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "view.findViewById(R.id.t…ncel_subscription_denial)");
        RoboTextView roboTextView = (RoboTextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(p526r6.RFQ3AA8.tv_active_subscription_info_content);
        if (viewFindViewById2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.utility.RoboTextView");
        }
        this.mInformationContent = (RoboTextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(p526r6.RFQ3AA8.tv_cancel_subscription_title);
        if (viewFindViewById3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.utility.RoboTextView");
        }
        this.mCancelSubscriptionTitle = (RoboTextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(p526r6.RFQ3AA8.iv_dismiss_active_subscription_bottom_sheet);
        if (viewFindViewById4 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.ImageView");
        }
        ImageView imageView = (ImageView) viewFindViewById4;
        Object parent = roboTextView.getParent();
        if (parent == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
        View view = (View) parent;
        view.post(new AAnYcst(roboTextView, view));
        button.setOnClickListener(this);
        roboTextView.setOnClickListener(this);
        imageView.setOnClickListener(this);
        if (Intrinsics.areEqual(this.mTag, "information")) {
            View viewFindViewById5 = viewInflate.findViewById(p526r6.RFQ3AA8.cl_cancel_subscription);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "view.findViewById<View>(…d.cl_cancel_subscription)");
            viewFindViewById5.setVisibility(8);
            View viewFindViewById6 = viewInflate.findViewById(p526r6.RFQ3AA8.cl_show_subscription_information);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "view.findViewById<View>(…subscription_information)");
            viewFindViewById6.setVisibility(0);
            return viewInflate;
        }
        if (Intrinsics.areEqual(this.mTag, DirectFormItemType.CANCEL)) {
            View viewFindViewById7 = viewInflate.findViewById(p526r6.RFQ3AA8.cl_cancel_subscription);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "view.findViewById<View>(…d.cl_cancel_subscription)");
            viewFindViewById7.setVisibility(0);
            View viewFindViewById8 = viewInflate.findViewById(p526r6.RFQ3AA8.cl_show_subscription_information);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "view.findViewById<View>(…subscription_information)");
            viewFindViewById8.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        lF33E();
    }
}
